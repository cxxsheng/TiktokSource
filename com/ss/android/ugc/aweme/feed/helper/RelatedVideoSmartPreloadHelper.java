package com.ss.android.ugc.aweme.feed.helper;

import X.C1975307hk;
import Y.AObjectS144S0100000_4;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class RelatedVideoSmartPreloadHelper {
    public static AObjectS144S0100000_4 LIZ;
    public static Disposable LIZIZ;
    public static boolean LIZJ = true;
    public static Aweme LIZLLL;
    public static Aweme LJ;
    public static final TransmitHandler LJFF;
    public static FeedParam LJI;
    public static final Lazy LJII;
    public static final Lazy LJIIIIZZ;
    public static final Lazy LJIIIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RelatedVideoSmartPreloadHelper_<clinit>_uiHandler");
        LJFF = transmitHandler;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        LJII = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS331S0000000_33.get$arr$(274));
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS331S0000000_33.get$arr$(276));
        LJIIIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS331S0000000_33.get$arr$(275));
    }

    @JvmStatic
    public static final void LIZ(Aweme aweme) {
        Aweme aweme2 = LIZLLL;
        if (aweme2 != null && Intrinsics.areEqual(aweme2, aweme)) {
            Aweme aweme3 = LJ;
            if (aweme3 == null || !Intrinsics.areEqual(aweme3, aweme)) {
                LJFF.postDelayed((Runnable) LJIIIIZZ.getValue(), C1975307hk.LIZ.LIZ());
                LJ = aweme;
            }
        }
    }

    @JvmStatic
    public static final void LIZIZ(int i, Aweme aweme) {
        String aid;
        String aid2;
        String aid3;
        Aweme aweme2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkWhetherDoPreloadByOthers() call aid=");
        sb.append(aweme.getAid());
        sb.append(", first = ");
        sb.append(LIZJ);
        sb.append(", cachedAweme: ");
        Aweme aweme3 = LIZLLL;
        String aid4 = null;
        if (aweme3 != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", renderAweme: ");
        Aweme aweme4 = LJ;
        if (aweme4 != null) {
            aid2 = aweme4.getAid();
        } else {
            aid2 = null;
        }
        sb.append(aid2);
        StringBuilderCache.release(sb);
        if (!LIZJ && LIZLLL != null && (aweme2 = LJ) != null && Intrinsics.areEqual(aweme, aweme2)) {
            if (aweme.mRelatedVideoSmartClientModel.LIZ()) {
                LIZJ("bottom_bar", aweme, i);
            }
            if (aweme.mRelatedVideoSmartClientModel.LIZIZ()) {
                LIZJ("video_title", aweme, i);
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("checkWhetherDoPreloadByOthers() call in is False aid=");
        sb2.append(aweme.getAid());
        sb2.append(", first = ");
        sb2.append(LIZJ);
        sb2.append(", cachedAweme: ");
        Aweme aweme5 = LIZLLL;
        if (aweme5 != null) {
            aid3 = aweme5.getAid();
        } else {
            aid3 = null;
        }
        sb2.append(aid3);
        sb2.append(", renderAweme: ");
        Aweme aweme6 = LJ;
        if (aweme6 != null) {
            aid4 = aweme6.getAid();
        }
        sb2.append(aid4);
        StringBuilderCache.release(sb2);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZJ(java.lang.String r4, final com.ss.android.ugc.aweme.feed.model.Aweme r5, int r6) {
        /*
            com.ss.android.ugc.aweme.IRelatedVideoService$Companion r0 = com.ss.android.ugc.aweme.IRelatedVideoService.Companion
            com.ss.android.ugc.aweme.IRelatedVideoService r1 = r0.get()
            java.lang.String r0 = "video_title"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            r2 = 0
            if (r0 == 0) goto L76
            boolean r0 = r1.LJJIIZI(r5)
            if (r0 != 0) goto L72
            com.ss.ugc.clientai.core.api.SmartServiceManager$Companion r0 = com.ss.ugc.clientai.core.api.SmartServiceManager.Companion
            com.ss.ugc.clientai.core.api.SmartServiceManager r1 = r0.instance()
            java.lang.String r0 = "smart_related_page_preload"
            com.ss.ugc.clientai.core.api.SmartService r4 = r1.getService(r0)
        L21:
            if (r4 == 0) goto L72
            boolean r0 = r4.enable()
            if (r0 == 0) goto L72
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "service = "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", serviceName = "
            r1.append(r0)
            java.lang.String r0 = r4.c
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = com.ss.android.ugc.aweme.feed.helper.RelatedVideoSmartPreloadHelper.LJI
            if (r0 == 0) goto L4a
            java.lang.String r2 = r0.getEventType()
        L4a:
            com.ss.ugc.clientai.core.api.SmartInputData r3 = X.C199875132g.LJFF(r5, r2)
            java.util.Map r2 = r3.importantMap()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
            java.lang.String r0 = "trigger_type"
            r2.put(r0, r1)
            com.ss.android.ugc.aweme.feed.model.relatedvideo.RelatedVideoSmartClientModel r0 = r5.mRelatedVideoSmartClientModel
            boolean r0 = r0.LIZJ()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "title_spread"
            r2.put(r0, r1)
            X.0uHD r0 = new X.0uHD
            r0.<init>()
            r4.runAsync(r3, r0)
        L72:
            r0 = 0
            com.ss.android.ugc.aweme.feed.helper.RelatedVideoSmartPreloadHelper.LIZJ = r0
            return
        L76:
            java.lang.String r0 = "bottom_bar"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L72
            com.ss.ugc.aweme.RelatedVideoStruct r0 = r5.relatedVideo
            boolean r0 = r1.LJII(r0)
            if (r0 != 0) goto L72
            com.ss.ugc.clientai.core.api.SmartServiceManager$Companion r0 = com.ss.ugc.clientai.core.api.SmartServiceManager.Companion
            com.ss.ugc.clientai.core.api.SmartServiceManager r1 = r0.instance()
            java.lang.String r0 = "smart_related_bar_preload"
            com.ss.ugc.clientai.core.api.SmartService r4 = r1.getService(r0)
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.helper.RelatedVideoSmartPreloadHelper.LIZJ(java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, int):void");
    }
}
