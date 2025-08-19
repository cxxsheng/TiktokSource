package com.bytedance.scene.logger;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes46.dex */
public class LoggerManager {
    public static final LoggerManager LIZIZ = new LoggerManager();
    public Logger LIZ = new Logger() { // from class: X.1Dtq
        @Override // com.bytedance.scene.logger.Logger
        public final void d(String str, String str2) {
        }

        @Override // com.bytedance.scene.logger.Logger
        public final void e(String str, String str2) {
        }

        @Override // com.bytedance.scene.logger.Logger
        public final void i(String str, String str2) {
        }

        @Override // com.bytedance.scene.logger.Logger
        public final void v(String str, String str2) {
        }
    };

    public static LoggerManager getInstance() {
        return LIZIZ;
    }

    public void setLogger(Logger logger) {
        this.LIZ = logger;
    }

    public final void LIZ(String str, String str2) {
        Logger logger = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" ");
        sb.append(str2);
        logger.v("Scene Framework", StringBuilderCache.release(sb));
    }
}
