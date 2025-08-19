package com.ss.android.ugc.aweme.external.ecom;

import X.C0L46;
import X.C0L47;
import X.C0L48;
import Y.AConsumerS99S0100000_12;
import android.content.Context;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.BlackAreaDetectResultWrapper;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS40S0100100_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CommodityShareVideoComposerKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(132));

    public static final void LIZ(VideoComposer videoComposer, C0L48 canvasInfo) {
        Intrinsics.checkNotNullParameter(videoComposer, "videoComposer");
        Intrinsics.checkNotNullParameter(canvasInfo, "canvasInfo");
        videoComposer.mob(AFLambdaS365S0000000_12.get$arr$(251));
        videoComposer.bizData(new ALambdaS896S0100000_12(canvasInfo, 286));
    }

    public static final void LIZJ(Context context, C0L46 storyInfo, Function2<? super C0L46, ? super C0L47, Unit> dataCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(storyInfo, "storyInfo");
        Intrinsics.checkNotNullParameter(dataCallback, "dataCallback");
        if (storyInfo.LIZIZ) {
            ALambdaS235S0300000_12 aLambdaS235S0300000_12 = new ALambdaS235S0300000_12(context, (Context) storyInfo, (C0L46) dataCallback, (Function2<? super C0L46, ? super C0L47, Unit>) 22);
            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).storyService().detectBlackArea(context, storyInfo.LIZJ, true).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS40S0100100_12(System.currentTimeMillis(), (long) aLambdaS235S0300000_12, (Function1<? super BlackAreaDetectResultWrapper, Unit>) 4), 34), new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12((Function1) aLambdaS235S0300000_12, (Function1<? super Long, Unit>) 295), 34));
            return;
        }
        LIZIZ(context, storyInfo, new BlackAreaDetectResultWrapper(true, 0.0f, 0.0f, 1.0f, 1.0f, storyInfo.LIZLLL, storyInfo.LJ), dataCallback);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:0|2|(15:18|(0)(1:21)|10|(1:12)|13|(1:15)(1:17)|16|52|22|54|23|50|30|33|34)(1:6)|7|(1:9)(0)|10|(0)|13|(0)(0)|16|52|22|54|23|50|30|33|34|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0297, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0299, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x029a, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x029b, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.a.u.aw.ext.eco.com61", "sabittloc", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x02a1, code lost:
    
        if (r1 != null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x02a7, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x02a8, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.a.u.aw.ext.eco.com61", "sabittloc", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x03b2, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x03b4, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x03b5, code lost:
    
        if (r1 == null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x03b7, code lost:
    
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x03ba, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x03bb, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x03bc, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.s.a.u.aw.ext.eco.com61", "sabittloc", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x03c2, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x03c3, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x03c4, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:?, code lost:
    
        throw r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x027e A[PHI: r2
      0x027e: PHI (r2v2 kotlin.Pair) = (r2v1 kotlin.Pair), (r2v16 kotlin.Pair) binds: [B:19:0x027a, B:8:0x0092] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x03b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v2, types: [X.0L49, android.view.View, android.view.ViewGroup] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(final android.content.Context r14, X.C0L46 r15, com.ss.android.ugc.aweme.services.external.ui.BlackAreaDetectResultWrapper r16, kotlin.jvm.functions.Function2<? super X.C0L46, ? super X.C0L47, kotlin.Unit> r17) {
        /*
            Method dump skipped, instructions count: 965
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.external.ecom.CommodityShareVideoComposerKt.LIZIZ(android.content.Context, X.0L46, com.ss.android.ugc.aweme.services.external.ui.BlackAreaDetectResultWrapper, kotlin.jvm.functions.Function2):void");
    }
}
