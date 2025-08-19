package com.bytedance.common.ultra.danmaku.monitor;

import com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "Use IDanmakuALog instead")
/* loaded from: classes14.dex */
public interface IDanmakuLog {
    public static final Companion Companion = Companion.$$INSTANCE;

    void d(String str, String str2, boolean z, Throwable th);

    void e(String str, String str2, boolean z, Throwable th);

    void i(String str, String str2, boolean z, Throwable th);

    void v(String str, String str2, Throwable th);

    void w(String str, String str2, boolean z, Throwable th);

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final void danmakuLog(Function1<? super IDanmakuLog, Unit> action) {
            Intrinsics.checkNotNullParameter(action, "action");
            IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
            if (logger != null) {
                action.invoke(logger);
            }
        }
    }

    public static final class DefaultImpls {
        public static /* synthetic */ void v$default(IDanmakuLog iDanmakuLog, String str, String str2, Throwable th, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    th = null;
                }
                iDanmakuLog.v(str, str2, th);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: v");
        }

        public static /* synthetic */ void d$default(IDanmakuLog iDanmakuLog, String str, String str2, boolean z, Throwable th, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    z = false;
                }
                if ((i & 8) != 0) {
                    th = null;
                }
                iDanmakuLog.d(str, str2, z, th);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: d");
        }

        public static /* synthetic */ void i$default(IDanmakuLog iDanmakuLog, String str, String str2, boolean z, Throwable th, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    z = false;
                }
                if ((i & 8) != 0) {
                    th = null;
                }
                iDanmakuLog.i(str, str2, z, th);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: i");
        }
    }
}
