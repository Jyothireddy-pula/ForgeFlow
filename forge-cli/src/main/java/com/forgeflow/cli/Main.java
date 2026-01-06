
package com.forgeflow.cli;

import picocli.CommandLine;
import picocli.CommandLine.Command;

@Command(name="forge",
  subcommands={ProjectCommand.class},
  description="ForgeFlow CLI")
public class Main implements Runnable {
  public static void main(String[] args) {
    new CommandLine(new Main()).execute(args);
  }
  public void run() {
    System.out.println("Use: forge project init --name <app>");
  }
}
