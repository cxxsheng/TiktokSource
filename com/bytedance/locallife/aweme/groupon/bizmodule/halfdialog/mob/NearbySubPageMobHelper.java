package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob;

import X.C972830bJW;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbySubPageMobHelper;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbySubPageMobHelper {
    public static final C972830bJW<NearbySubPageMobHelper> LIZLLL = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(64));
    public final NearbyPageType LIZ;
    public int LIZIZ;
    public String LIZJ;

    public NearbySubPageMobHelper(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:0|2|39|3|(1:5)|(2:45|6)|12|(3:14|(1:16)(1:19)|(1:18))|43|20|(1:22)|41|23|29|(4:31|(1:33)|(1:35)|36)|37|38|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0057, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0059, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005a, code lost:
    
        r3 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005b, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.lo.aw.groupon.bi.hal.mob.nea52", "gcompar", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r0 = kotlin.ResultKt.createFailure(r0);
        kotlin.Result.m1866constructorimpl(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZ(com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r11, java.lang.String r12) {
        /*
            java.lang.String r4 = "enter_method"
            java.lang.String r9 = "1"
            java.lang.String r8 = "java/lang/Throwable"
            java.lang.String r7 = "gcompar"
            java.lang.String r2 = "c.b.lo.aw.groupon.bi.hal.mob.nea52"
            java.lang.String r5 = "enter_from"
            android.net.Uri r3 = android.net.Uri.parse(r12)
            java.lang.String r10 = ""
            java.lang.String r6 = r3.getQueryParameter(r5)     // Catch: java.lang.Throwable -> L21
            if (r6 != 0) goto L19
            r6 = r10
        L19:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1f
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L1f
            goto L2d
        L1f:
            r0 = move-exception
            goto L23
        L21:
            r0 = move-exception
            r6 = r10
        L23:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r7, r8, r9)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
        L2d:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            r1 = 0
            if (r0 == 0) goto L4a
            boolean r0 = com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper.LIZLLL
            com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper r0 = X.C975750bOE.LIZ(r11)
            if (r0 == 0) goto L48
            X.0bi5 r0 = r0.LIZ()
            java.lang.String r6 = r0.LIZ()
        L44:
            if (r6 != 0) goto L4a
            r6 = r10
            goto L4a
        L48:
            r6 = r1
            goto L44
        L4a:
            java.lang.String r3 = r3.getQueryParameter(r4)     // Catch: java.lang.Throwable -> L59
            if (r3 != 0) goto L51
            r3 = r10
        L51:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L57
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L57
            goto L65
        L57:
            r0 = move-exception
            goto L5b
        L59:
            r0 = move-exception
            r3 = r10
        L5b:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r7, r8, r9)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
        L65:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto L7f
            boolean r0 = com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper.LIZLLL
            com.ss.android.ugc.aweme.basic.utils.NearbyEnterStatusHelper r0 = X.C975750bOE.LIZ(r11)
            if (r0 == 0) goto L7b
            X.0bi5 r0 = r0.LIZ()
            java.lang.String r1 = r0.LIZIZ()
        L7b:
            if (r1 == 0) goto L7e
            r10 = r1
        L7e:
            r3 = r10
        L7f:
            r0 = 5
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            r1 = 0
            kotlin.Pair r0 = kotlin.TuplesKt.to(r5, r6)
            r2[r1] = r0
            r1 = 1
            kotlin.Pair r0 = kotlin.TuplesKt.to(r4, r3)
            r2[r1] = r0
            com.bytedance.locallife.aweme.groupon.api.NearbyHalfType r0 = com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbySubPageMobHelperKt.getSubPageType(r12)
            java.lang.String r1 = r0.getValue()
            java.lang.String r0 = "sub_page_type"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 2
            r2[r0] = r1
            java.lang.String r0 = "schema"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r12)
            r0 = 3
            r2[r0] = r1
            int r0 = r11.getServerCode()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "page_type"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 4
            r2[r0] = r1
            java.util.HashMap r0 = kotlin.collections.MapsKt.hashMapOf(r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbySubPageMobHelper.LIZ(com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType, java.lang.String):java.util.Map");
    }

    public final void LIZIZ(final String str, final String str2, final boolean z) {
        if (this.LIZIZ == 1) {
            if (str == null) {
                str = this.LIZJ;
            }
            if (str != null && str.length() != 0) {
                Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0byf
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        NearbySubPageMobHelper nearbySubPageMobHelper = this.a;
                        Map<? extends String, ? extends String> mapLIZ = NearbySubPageMobHelper.LIZ(nearbySubPageMobHelper.LIZ, str);
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam(mapLIZ);
                        eventMapBuilderNewBuilder.appendParam("result", C547560LSt.LIZ(Boolean.valueOf(z)));
                        String str3 = str2;
                        if (str3 != null) {
                            eventMapBuilderNewBuilder.appendParam("srr_msg", str3);
                        }
                        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                        Intrinsics.checkNotNull(mapBuilder);
                        C1002310c54.LIZJ("nearby_sub_page_show_result_monitor", mapBuilder);
                    }
                });
                this.LIZIZ = 0;
                this.LIZJ = null;
            }
        }
    }
}
