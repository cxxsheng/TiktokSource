package kotlin.jvm.internal;

import X.InterfaceC1665500tKj;
import X.InterfaceC1685040tqF;
import android.view.View;
import com.ss.android.ugc.aweme.base.InteractStickerContainer;
import com.ss.android.ugc.aweme.base.InteractStickerLayoutManager;
import com.ss.android.ugc.aweme.base.StickerCleanMode;
import com.ss.android.ugc.aweme.bullet.transcode.video.player.VideoTranscodePlayer;
import com.ss.android.ugc.aweme.feed.ui.visibility.VisibilityControlledFrameLayout;
import com.ss.android.ugc.aweme.payment.utils.PaymentStatusMonitorHelper;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public class ALambdaS101S0110000_33 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS101S0110000_33 aLambdaS101S0110000_33, Object obj) {
        ((VisibilityControlledFrameLayout) aLambdaS101S0110000_33.l0).LJ(((Number) obj).intValue(), aLambdaS101S0110000_33.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS101S0110000_33 aLambdaS101S0110000_33, Object obj) throws JSONException {
        InterfaceC1685040tqF build = (InterfaceC1685040tqF) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        build.LJJIIZ(aLambdaS101S0110000_33.z1);
        VideoTranscodePlayer videoTranscodePlayer = (VideoTranscodePlayer) aLambdaS101S0110000_33.l0;
        JSONObject jSONObject = videoTranscodePlayer.LIZJ.LJ;
        if (jSONObject != null) {
            jSONObject.put("play_url", videoTranscodePlayer.LJIIIZ);
            build.LJJIFFI(MapsKt__MapsKt.hashMapOf(TuplesKt.to("search_params", jSONObject)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS101S0110000_33 aLambdaS101S0110000_33, Object obj) {
        boolean z;
        View view;
        InteractStickerContainer it = (InteractStickerContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StickerCleanMode mode = (StickerCleanMode) aLambdaS101S0110000_33.l0;
        it.getClass();
        Intrinsics.checkNotNullParameter(mode, "mode");
        InteractStickerLayoutManager interactStickerLayoutManager = it.a;
        if (interactStickerLayoutManager != null) {
            if (mode != StickerCleanMode.NORMAL) {
                Iterator it2 = ((ArrayList) interactStickerLayoutManager.LJII).iterator();
                while (it2.hasNext()) {
                    Object obj2 = (InterfaceC1665500tKj) it2.next();
                    if ((obj2 instanceof View) && (view = (View) obj2) != null) {
                        view.setVisibility(4);
                    }
                }
            } else {
                Iterator it3 = ((ArrayList) interactStickerLayoutManager.LJII).iterator();
                while (it3.hasNext()) {
                    ((InterfaceC1665500tKj) it3.next()).LJIILLIIL();
                }
            }
            interactStickerLayoutManager.LIZ();
            Iterator it4 = ((ArrayList) interactStickerLayoutManager.LJII).iterator();
            while (it4.hasNext()) {
                InterfaceC1665500tKj interfaceC1665500tKj = (InterfaceC1665500tKj) it4.next();
                if (mode != StickerCleanMode.NORMAL) {
                    z = true;
                } else {
                    z = false;
                }
                interfaceC1665500tKj.U9(z);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS101S0110000_33 r8, java.lang.Object r9) {
        /*
            java.lang.Long r9 = (java.lang.Long) r9
            com.ss.android.ugc.aweme.payment.api.IPaymentService r3 = com.ss.android.ugc.aweme.payment.PaymentService.LJIILJJIL()
            r7 = 0
            if (r3 == 0) goto Ldb
            java.lang.Object r2 = r8.l0
            com.ss.android.ugc.aweme.payment.utils.PaymentStatusMonitorHelper r2 = (com.ss.android.ugc.aweme.payment.utils.PaymentStatusMonitorHelper) r2
            X.0u6q r0 = r2.LIZ
            if (r0 == 0) goto Ld8
            java.lang.String r1 = r0.LIZ
        L13:
            java.lang.String r0 = r2.LIZJ
            X.0tqK r0 = r3.LJI(r1, r0)
        L19:
            r3 = 0
            r5 = 1
            if (r0 == 0) goto L26
            boolean r0 = r0.isActive()
            if (r0 != r5) goto L26
        L23:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L26:
            boolean r0 = r8.z1
            if (r0 == 0) goto Lcf
            java.lang.Object r6 = r8.l0
            com.ss.android.ugc.aweme.payment.utils.PaymentStatusMonitorHelper r6 = (com.ss.android.ugc.aweme.payment.utils.PaymentStatusMonitorHelper) r6
            boolean r0 = r6.LJI
            if (r0 != 0) goto Lcf
            r0 = 2
            kotlin.Pair[] r2 = new kotlin.Pair[r0]     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r1 = "status"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> Lb4
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)     // Catch: java.lang.Throwable -> Lb4
            r2[r3] = r0     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r1 = "unlock_type"
            X.0u6q r0 = r6.LIZ     // Catch: java.lang.Throwable -> Lb4
            if (r0 == 0) goto L83
            X.0u6z r0 = r0.LJI     // Catch: java.lang.Throwable -> Lb4
            if (r0 == 0) goto L83
            java.lang.Long r0 = r0.LJIILL     // Catch: java.lang.Throwable -> Lb4
        L4d:
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)     // Catch: java.lang.Throwable -> Lb4
            r2[r5] = r0     // Catch: java.lang.Throwable -> Lb4
            java.util.Map r4 = kotlin.collections.MapsKt.mutableMapOf(r2)     // Catch: java.lang.Throwable -> Lb4
            java.util.Map<java.lang.String, java.lang.String> r0 = r6.LIZIZ     // Catch: java.lang.Throwable -> Lb4
            r4.putAll(r0)     // Catch: java.lang.Throwable -> Lb4
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lb4
            r3.<init>()     // Catch: java.lang.Throwable -> Lb4
            java.util.Set r0 = r4.entrySet()     // Catch: java.lang.Throwable -> Lb4
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> Lb4
        L69:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> Lb4
            if (r0 == 0) goto L85
            java.lang.Object r0 = r2.next()     // Catch: java.lang.Throwable -> Lb4
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> Lb4
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> Lb4
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> Lb4
            r3.put(r1, r0)     // Catch: java.lang.Throwable -> Lb4
            goto L69
        L83:
            r0 = r7
            goto L4d
        L85:
            java.lang.String r2 = r6.LIZLLL()     // Catch: java.lang.Throwable -> Lb4
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = "monitorPaymentStatusError: category="
            r1.append(r0)     // Catch: java.lang.Throwable -> Lb4
            r1.append(r3)     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> Lb4
            com.ss.android.agilelogger.ALog.i(r2, r0)     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = "lvideo_iaa_payment_status"
            com.bytedance.apm.ApmAgent.monitorEvent(r0, r3, r7, r7)     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r3 = "payment_status_error"
            X.0u6q r2 = r6.LIZ     // Catch: java.lang.Throwable -> Lb4
            java.util.Map<java.lang.String, java.lang.String> r1 = r6.LIZIZ     // Catch: java.lang.Throwable -> Lb4
            java.lang.String r0 = r6.LIZLLL()     // Catch: java.lang.Throwable -> Lb4
            X.C1695430u70.LJII(r3, r2, r4, r1, r0)     // Catch: java.lang.Throwable -> Lb4
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lb4
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Lb4
            goto Lc7
        Lb4:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.pay.ut.pay9"
            java.lang.String r0 = "mopay1staer"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        Lc7:
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.payment.utils.PaymentStatusMonitorHelper r0 = (com.ss.android.ugc.aweme.payment.utils.PaymentStatusMonitorHelper) r0
            r0.LJI = r5
            goto L23
        Lcf:
            java.lang.Object r0 = r8.l0
            com.ss.android.ugc.aweme.payment.utils.PaymentStatusMonitorHelper r0 = (com.ss.android.ugc.aweme.payment.utils.PaymentStatusMonitorHelper) r0
            r0.LIZJ(r5)
            goto L23
        Ld8:
            r1 = r7
            goto L13
        Ldb:
            r0 = r7
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS101S0110000_33.invoke$3(kotlin.jvm.internal.ALambdaS101S0110000_33, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS101S0110000_33 r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS101S0110000_33.invoke$2(kotlin.jvm.internal.ALambdaS101S0110000_33, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S0110000_33(StickerCleanMode stickerCleanMode, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = stickerCleanMode;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S0110000_33(PaymentStatusMonitorHelper paymentStatusMonitorHelper, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = paymentStatusMonitorHelper;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S0110000_33(VisibilityControlledFrameLayout visibilityControlledFrameLayout, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = visibilityControlledFrameLayout;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S0110000_33(boolean z, VideoTranscodePlayer videoTranscodePlayer, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = videoTranscodePlayer;
    }
}
