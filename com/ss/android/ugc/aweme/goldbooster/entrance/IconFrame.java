package com.ss.android.ugc.aweme.goldbooster.entrance;

import X.AbstractC1143580fkv;
import X.C1144030fle;
import X.C1BEM;
import X.ViewOnClickListenerC1143500fkn;
import Y.AConsumerS106S0100000_19;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.nita.Nita;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.goldbooster_api.entrance.model.IconData;
import io.reactivex.Observable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class IconFrame extends AbstractC1143580fkv<IconData> {
    public static String LJIILIIL = "";
    public final View.OnClickListener LIZLLL;
    public RemoteImageView LJ;
    public ImageView LJFF;
    public TextView LJI;
    public View LJII;
    public String LJIIIIZZ;
    public Pair<? extends IconData.IconType, Integer> LJIIIZ;
    public Pair<? extends IconData.IconType, String> LJIIJ;
    public IconData LJIIJJI;
    public boolean LJIIL;

    @Override // X.AbstractC1143580fkv
    public final void LIZLLL() {
    }

    public IconFrame(ViewOnClickListenerC1143500fkn onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.LIZLLL = onClickListener;
        this.LJIIIIZZ = "custom";
        this.LJIIIZ = new Pair<>(null, null);
        this.LJIIJ = new Pair<>(null, null);
        this.LJIIL = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x015b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.ss.android.ugc.aweme.goldbooster_api.entrance.model.IconData r22) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.goldbooster.entrance.IconFrame.LJ(com.ss.android.ugc.aweme.goldbooster_api.entrance.model.IconData):void");
    }

    @Override // X.AbstractC1143580fkv
    public final View LIZ(Context context, FrameLayout parent) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Observable<Unit> observableThrottleClick;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (C1144030fle.LIZJ.isOpenOptLuckyBag()) {
            try {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = ((C1BEM) Nita.INSTANCE.getNitaView("dylite_icon_frame_nita_view")).getReuseViewWithActvity(R.layout.__res_0x7f0d14b0, (Activity) context, true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.ent.ico3", "cv", "java/lang/Throwable", ProfileManager.VERSION);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d14b0, parent, false);
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d14b0, parent, false);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ri2);
        this.LJII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (observableThrottleClick = ViewKt.throttleClick(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 1024L)) != null) {
            observableThrottleClick.subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 477), 145), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(351), 145));
        }
        this.LJ = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ri3);
        this.LJFF = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hto);
        this.LJI = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hth);
        this.LJIIIZ = new Pair<>(null, null);
        this.LJIIJ = new Pair<>(null, null);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(boolean r6, final com.ss.android.ugc.aweme.goldbooster_api.entrance.model.IconData r7) {
        /*
            r5 = this;
            if (r7 != 0) goto L3
            return
        L3:
            r4 = 0
            if (r6 != 0) goto Le1
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto Le1
            r3 = r4
        Ld:
            com.ss.android.ugc.aweme.goldbooster_api.entrance.model.IconData$IconType r0 = r7.LIZ
            com.ss.android.ugc.aweme.goldbooster_api.entrance.model.IconData$IconType r1 = com.ss.android.ugc.aweme.goldbooster_api.entrance.model.IconData.IconType.ResId
            java.lang.String r2 = "gold_entrance"
            if (r0 != r1) goto L3d
            kotlin.Pair<? extends com.ss.android.ugc.aweme.goldbooster_api.entrance.model.IconData$IconType, java.lang.Integer> r0 = r5.LJIIIZ
            java.lang.Object r0 = r0.getFirst()
            if (r1 != r0) goto L3d
            int r1 = r7.LIZJ
            kotlin.Pair<? extends com.ss.android.ugc.aweme.goldbooster_api.entrance.model.IconData$IconType, java.lang.Integer> r0 = r5.LJIIIZ
            java.lang.Object r0 = r0.getSecond()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L3d
            int r0 = r0.intValue()
            if (r1 != r0) goto L3d
            java.lang.String r0 = "no need set controller again"
            X.C779860Ubl.LIZJ(r2, r0)
        L34:
            java.lang.String r0 = r7.LIZIZ
            com.ss.android.ugc.aweme.goldbooster.entrance.download.IconPicPreload.LIZ(r0)
            com.ss.android.ugc.aweme.goldbooster.entrance.download.IconPicPreload.LIZ(r4)
            return
        L3d:
            com.ss.android.ugc.aweme.goldbooster_api.entrance.model.IconData$IconType r0 = r7.LIZ
            com.ss.android.ugc.aweme.goldbooster_api.entrance.model.IconData$IconType r1 = com.ss.android.ugc.aweme.goldbooster_api.entrance.model.IconData.IconType.Url
            if (r0 != r1) goto L5d
            kotlin.Pair<? extends com.ss.android.ugc.aweme.goldbooster_api.entrance.model.IconData$IconType, java.lang.String> r0 = r5.LJIIJ
            java.lang.Object r0 = r0.getFirst()
            if (r1 != r0) goto L5d
            kotlin.Pair<? extends com.ss.android.ugc.aweme.goldbooster_api.entrance.model.IconData$IconType, java.lang.String> r0 = r5.LJIIJ
            java.lang.Object r0 = r0.getSecond()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L5d
            java.lang.String r0 = "no need set controller url again"
            X.C779860Ubl.LIZJ(r2, r0)
            goto L34
        L5d:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "setControl, "
            r1.append(r0)
            java.lang.Thread r0 = com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy.currentThread()
            r1.append(r0)
            java.lang.String r0 = " data = "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " }"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C779860Ubl.LIZIZ(r2, r0)
            com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder r2 = com.facebook.drawee.backends.pipeline.Fresco.newDraweeControllerBuilder()
            X.0fqV r0 = new X.0fqV
            r0.<init>()
            r2.setControllerListener(r0)
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r5.LJ
            if (r0 == 0) goto Ldf
            com.facebook.drawee.interfaces.DraweeController r0 = r0.getController()
        L95:
            r2.setOldController(r0)
            com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder r2 = (com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder) r2
            com.ss.android.ugc.aweme.goldbooster_api.entrance.model.IconData$IconType r0 = r7.LIZ
            int[] r1 = X.C1147050fqW.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto Lac
            r0 = 2
            if (r1 == r0) goto Lbc
            java.lang.String r3 = ""
        Lac:
            r2.setUri(r3)
            com.facebook.drawee.controller.AbstractDraweeController r1 = r2.build()
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r5.LJ
            if (r0 == 0) goto L34
            r0.setController(r1)
            goto L34
        Lbc:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "res://"
            r1.append(r0)
            android.content.Context r0 = r5.LIZIZ()
            java.lang.String r0 = r0.getPackageName()
            r1.append(r0)
            r0 = 47
            r1.append(r0)
            int r0 = r7.LIZJ
            r1.append(r0)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto Lac
        Ldf:
            r0 = r4
            goto L95
        Le1:
            java.lang.String r3 = r7.LIZIZ
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.goldbooster.entrance.IconFrame.LJFF(boolean, com.ss.android.ugc.aweme.goldbooster_api.entrance.model.IconData):void");
    }
}
