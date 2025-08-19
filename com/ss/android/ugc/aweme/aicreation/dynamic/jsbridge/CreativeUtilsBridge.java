package com.ss.android.ugc.aweme.aicreation.dynamic.jsbridge;

import X.C1759030vla;
import X.C1877080ypz;
import X.C1G59;
import X.C765390TtW;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vmsdk.jsbridge.JSMethod;
import com.bytedance.vmsdk.jsbridge.JSModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class CreativeUtilsBridge extends JSModule {
    public static final C1877080ypz Companion = new Object() { // from class: X.0ypz
    };
    public static final String NAME = "CreativeUtils";
    public final Object param;
    public String tag;

    public final Object getParam() {
        return this.param;
    }

    @JSMethod
    public final void logE(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C765390TtW c765390TtW = C765390TtW.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tag: ");
        sb.append(this.tag);
        sb.append(", [CreativeUtilsBridge:logE] ");
        sb.append(msg);
        C1G59.LJI(c765390TtW, StringBuilderCache.release(sb));
    }

    @JSMethod
    public final void logI(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C765390TtW c765390TtW = C765390TtW.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tag: ");
        sb.append(this.tag);
        sb.append(", [CreativeUtilsBridge:logI] ");
        sb.append(msg);
        C1G59.LJIILIIL(c765390TtW, StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreativeUtilsBridge(Context context, Object param) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        Intrinsics.checkNotNull(param, "null cannot be cast to non-null type com.ss.android.ugc.aweme.aicreation.dynamic.jsbridge.CreativeUtilsBridge.Input");
        this.tag = ((C1759030vla) param).LIZ;
    }
}
