package com.googlecode.mp4parser.util;

import java.util.logging.Level;

/* loaded from: classes41.dex */
public class JuliLogger extends Logger {
    public java.util.logging.Logger logger;

    @Override // com.googlecode.mp4parser.util.Logger
    public void logDebug(String str) {
        this.logger.log(Level.FINE, str);
    }

    @Override // com.googlecode.mp4parser.util.Logger
    public void logError(String str) {
        this.logger.log(Level.SEVERE, str);
    }

    @Override // com.googlecode.mp4parser.util.Logger
    public void logWarn(String str) {
        this.logger.log(Level.WARNING, str);
    }

    public JuliLogger(String str) {
        this.logger = java.util.logging.Logger.getLogger(str);
    }
}
