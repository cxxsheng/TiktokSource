package com.bytedance.ies.bullet.service.base;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class YieldKt {
    public static final Void yieldReturn(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        throw new YieldError(message);
    }

    public static final <T> T yieldSafeAlso(T t2, Function1<? super T, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            block.invoke(t2);
            return t2;
        } catch (YieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.yi", "yisafals", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            return t2;
        }
    }

    public static final <T> T yieldSafeApply(T t2, Function1<? super T, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            block.invoke(t2);
            return t2;
        } catch (YieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.yi", "yisafapp1", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            return t2;
        }
    }

    public static final <T, R> R yieldSafeLet(T t2, Function1<? super T, ? extends R> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            return block.invoke(t2);
        } catch (YieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.yi", "yisaflet1", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            return null;
        }
    }

    public static final <T, R> R yieldSafeRun(T t2, Function1<? super T, ? extends R> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            return block.invoke(t2);
        } catch (YieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.yi", "yisafru", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            return null;
        }
    }

    public static final <T, R> R yieldSafeRun(T t2, Function0<? extends R> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            return block.invoke();
        } catch (YieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.ba.yi", "yisafru", "com/bytedance/ies/bullet/service/base/YieldError", ProfileManager.VERSION);
            return null;
        }
    }
}
