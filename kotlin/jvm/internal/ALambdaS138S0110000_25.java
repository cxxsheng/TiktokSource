package kotlin.jvm.internal;

import X.C1138570fcq;
import X.TextureViewSurfaceTextureListenerC2349141Gqj;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.lottie.NewAnimationDelegate;
import com.ss.android.ugc.aweme.task.handler.UGBizTaskManagerHandler;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.coin.newpendant.MutliScenceManager;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceViewBlock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes19.dex */
public class ALambdaS138S0110000_25 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS138S0110000_25 aLambdaS138S0110000_25) {
        ((UGBizTaskManagerHandler) aLambdaS138S0110000_25.l0).reloadCache();
        if (aLambdaS138S0110000_25.z1) {
            EventBusWrapper.post(new Object() { // from class: X.0eko
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS138S0110000_25 aLambdaS138S0110000_25) {
        if (aLambdaS138S0110000_25.z1) {
            LottieAnimationView lottieAnimationView = ((NewAnimationDelegate) aLambdaS138S0110000_25.l0).LIZJ;
            Intrinsics.checkNotNull(lottieAnimationView);
            lottieAnimationView.setRepeatMode(1);
            LottieAnimationView lottieAnimationView2 = ((NewAnimationDelegate) aLambdaS138S0110000_25.l0).LIZJ;
            Intrinsics.checkNotNull(lottieAnimationView2);
            lottieAnimationView2.setRepeatCount(-1);
        } else {
            LottieAnimationView lottieAnimationView3 = ((NewAnimationDelegate) aLambdaS138S0110000_25.l0).LIZJ;
            Intrinsics.checkNotNull(lottieAnimationView3);
            lottieAnimationView3.setRepeatCount(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS138S0110000_25 aLambdaS138S0110000_25) {
        int i;
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj = ((NewAnimationDelegate) aLambdaS138S0110000_25.l0).LIZLLL;
        Intrinsics.checkNotNull(textureViewSurfaceTextureListenerC2349141Gqj);
        textureViewSurfaceTextureListenerC2349141Gqj.setLoop(aLambdaS138S0110000_25.z1);
        TextureViewSurfaceTextureListenerC2349141Gqj textureViewSurfaceTextureListenerC2349141Gqj2 = ((NewAnimationDelegate) aLambdaS138S0110000_25.l0).LIZLLL;
        Intrinsics.checkNotNull(textureViewSurfaceTextureListenerC2349141Gqj2);
        if (aLambdaS138S0110000_25.z1) {
            i = -1;
        } else {
            i = 1;
        }
        textureViewSurfaceTextureListenerC2349141Gqj2.setLoopCount(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS138S0110000_25 aLambdaS138S0110000_25) {
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS138S0110000_25.l0).c, R.id._2vl_res_0x7f0abb72);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView) {
            textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            textView = null;
        }
        if (textView != null) {
            Typeface typeface = ((EnhanceViewBlock) aLambdaS138S0110000_25.l0).j;
            if (typeface == null) {
                typeface = Typeface.DEFAULT_BOLD;
            }
            textView.setTypeface(typeface);
        }
        if (aLambdaS138S0110000_25.z1) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((EnhanceViewBlock) aLambdaS138S0110000_25.l0).c, R.id.jat);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
            ((EnhanceViewBlock) aLambdaS138S0110000_25.l0).d.postDelayed(new Runnable() { // from class: X.0fZO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                }
            }, PageSessionHandleDelay.DEFAULT);
        }
        ((EnhanceViewBlock) aLambdaS138S0110000_25.l0).LJJIJL(textView, new C1138570fcq(0.26f, 2.0f, 0.48f, 1.0f), 333L, 1167L, 1333L, 200L, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0038 A[Catch: all -> 0x0093, TryCatch #0 {, blocks: (B:4:0x000b, B:6:0x0014, B:8:0x001a, B:10:0x0023, B:11:0x0026, B:13:0x002c, B:24:0x0047, B:26:0x004b, B:28:0x0053, B:29:0x005b, B:30:0x006e, B:32:0x0074, B:34:0x007a, B:36:0x0086, B:37:0x0089, B:21:0x0038, B:23:0x0043), top: B:44:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS138S0110000_25 r7) {
        /*
            java.lang.Object r4 = r7.l0
            com.ss.android.ugc.campaign.coin.newpendant.MutliScenceManager r4 = (com.ss.android.ugc.campaign.coin.newpendant.MutliScenceManager) r4
            com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager r0 = r4.LIZ
            java.lang.Object r3 = r0.F
            boolean r5 = r7.z1
            monitor-enter(r3)
            com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager r0 = r4.LIZ     // Catch: java.lang.Throwable -> L93
            java.lang.String r2 = r0.LJII()     // Catch: java.lang.Throwable -> L93
            r7 = 0
            if (r5 == 0) goto L38
            com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager r1 = r4.LIZ     // Catch: java.lang.Throwable -> L93
            X.0eot r0 = r1.e     // Catch: java.lang.Throwable -> L93
            if (r0 == 0) goto L38
            r1.LJJIJ()     // Catch: java.lang.Throwable -> L93
            com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager r0 = r4.LIZ     // Catch: java.lang.Throwable -> L93
            com.ss.android.ugc.campaign.coin.bubble.CoinBubbleManager r0 = r0.l     // Catch: java.lang.Throwable -> L93
            if (r0 == 0) goto L26
            r0.LIZLLL()     // Catch: java.lang.Throwable -> L93
        L26:
            com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager r1 = r4.LIZ     // Catch: java.lang.Throwable -> L93
            com.ss.android.ugc.campaign.coin.manager.CoinChecker r0 = r1.o     // Catch: java.lang.Throwable -> L93
            if (r0 == 0) goto L31
            boolean r0 = r0.k     // Catch: java.lang.Throwable -> L93
            if (r0 != 0) goto L31
            goto L33
        L31:
            r0 = 0
            goto L34
        L33:
            r0 = 1
        L34:
            r6 = 0
            if (r0 == 0) goto L5b
            goto L47
        L38:
            com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager r0 = r4.LIZ     // Catch: java.lang.Throwable -> L93
            r0.LJJIII()     // Catch: java.lang.Throwable -> L93
            com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager r0 = r4.LIZ     // Catch: java.lang.Throwable -> L93
            com.ss.android.ugc.campaign.coin.bubble.CoinBubbleManager r0 = r0.l     // Catch: java.lang.Throwable -> L93
            if (r0 == 0) goto L6e
            r0.LIZIZ()     // Catch: java.lang.Throwable -> L93
            goto L6e
        L47:
            boolean r0 = r1.E     // Catch: java.lang.Throwable -> L93
            if (r0 == 0) goto L53
            java.lang.String r0 = r4.LJIIIZ     // Catch: java.lang.Throwable -> L93
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)     // Catch: java.lang.Throwable -> L93
            if (r0 != 0) goto L5b
        L53:
            com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager r0 = r4.LIZ     // Catch: java.lang.Throwable -> L93
            r0.LJJIIZ(r7)     // Catch: java.lang.Throwable -> L93
            r4.LJIIIZ(r7, r6)     // Catch: java.lang.Throwable -> L93
        L5b:
            java.lang.String r1 = r4.LIZIZ     // Catch: java.lang.Throwable -> L93
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)     // Catch: java.lang.Throwable -> L93
            java.lang.String r0 = "no_fail"
            X.C1107640eox.LIZ(r6, r1, r0)     // Catch: java.lang.Throwable -> L93
            java.lang.String r1 = "show_success"
            java.lang.String r0 = ""
            X.C1107390eoY.LIZ(r1, r0)     // Catch: java.lang.Throwable -> L93
        L6e:
            com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager r0 = r4.LIZ     // Catch: java.lang.Throwable -> L93
            com.ss.android.ugc.campaign.coin.manager.CoinChecker r0 = r0.o     // Catch: java.lang.Throwable -> L93
            if (r0 == 0) goto L89
            boolean r0 = r0.LJIIJJI()     // Catch: java.lang.Throwable -> L93
            if (r0 != 0) goto L89
            com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager r1 = r4.LIZ     // Catch: java.lang.Throwable -> L93
            r0 = 0
            r1.LJIL(r0)     // Catch: java.lang.Throwable -> L93
            com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager r0 = r4.LIZ     // Catch: java.lang.Throwable -> L93
            com.ss.android.ugc.campaign.coin.task.CoinTaskManager r0 = r0.h     // Catch: java.lang.Throwable -> L93
            if (r0 == 0) goto L89
            r0.LJ()     // Catch: java.lang.Throwable -> L93
        L89:
            com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager r0 = r4.LIZ     // Catch: java.lang.Throwable -> L93
            r0.E = r5     // Catch: java.lang.Throwable -> L93
            r4.LJIIIZ = r2     // Catch: java.lang.Throwable -> L93
            monitor-exit(r3)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L93:
            r0 = move-exception
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS138S0110000_25.invoke$3(kotlin.jvm.internal.ALambdaS138S0110000_25):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S0110000_25(NewAnimationDelegate newAnimationDelegate, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = newAnimationDelegate;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S0110000_25(UGBizTaskManagerHandler uGBizTaskManagerHandler, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = uGBizTaskManagerHandler;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S0110000_25(MutliScenceManager mutliScenceManager, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = mutliScenceManager;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S0110000_25(EnhanceViewBlock enhanceViewBlock, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = enhanceViewBlock;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS138S0110000_25(boolean z, NewAnimationDelegate newAnimationDelegate, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = newAnimationDelegate;
    }
}
