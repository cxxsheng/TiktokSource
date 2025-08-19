package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.ui;

import X.C0B94;
import X.C0BN5;
import X.C0BN9;
import X.C299240BhP;
import Y.AActionS407S0200000_6;
import Y.ACListenerS16S0200000_2;
import Y.ACallableS1S1000000_6;
import android.graphics.PointF;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationSet;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.AppCompatTextView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.AntiAddictionMask;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.ui.AntiAddictionInterpolatorKt;
import com.ss.android.ugc.aweme.feed.ui.CountdownTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS280S0300000_6;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes52.dex */
public /* synthetic */ class AntiAddictionExtraViewInflateKt$inflateExtraView$3 extends FunctionReferenceImpl implements Function3<ViewGroup, AntiAddictionMask, C0B94, C0BN9> {
    public static final AntiAddictionExtraViewInflateKt$inflateExtraView$3 INSTANCE = new AntiAddictionExtraViewInflateKt$inflateExtraView$3();

    public AntiAddictionExtraViewInflateKt$inflateExtraView$3() {
        super(3, C0BN5.class, "inflateBlockStyleView", "inflateBlockStyleView(Landroid/view/ViewGroup;Lcom/ss/android/ugc/aweme/feed/model/AntiAddictionMask;Lcom/ss/android/ugc/aweme/feed/plato/business/contentconsumption/antiaddiction/ui/AntiAddictionExtraViewCallback;)Lcom/ss/android/ugc/aweme/feed/plato/business/contentconsumption/antiaddiction/ui/AntiAddictionExtraViewHandler;", 1);
    }

    /* JADX WARN: Type inference failed for: r7v0, types: [com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.ui.AntiAddictionExtraViewsKt$inflateBlockStyleView$firstVisibleTrigger$1] */
    @Override // kotlin.jvm.functions.Function3
    public final C0BN9 invoke(final ViewGroup p0, final AntiAddictionMask p1, final C0B94 c0b94) throws Throwable {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(p0.getContext()), R.layout.__res_0x7f0d07d6, p0, true);
        AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._25r_res_0x7f0abd0c);
        if (appCompatTextView != null) {
            appCompatTextView.setText(p1.getTitle());
            C299240BhP.LIZJ(appCompatTextView);
        }
        AppCompatTextView appCompatTextView2 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._25q_res_0x7f0abd0b);
        appCompatTextView2.setText(p1.getSubtitle());
        Intrinsics.checkNotNull(appCompatTextView2);
        C299240BhP.LIZJ(appCompatTextView2);
        ALambdaS479S0200000_6 aLambdaS479S0200000_6 = new ALambdaS479S0200000_6(p1, c0b94, 84);
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1sh_res_0x7f0ab4aa);
        dmtTextView.setText(p1.getPrimaryButton().getFirst());
        Intrinsics.checkNotNull(dmtTextView);
        C299240BhP.LIZJ(dmtTextView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS16S0200000_2(dmtTextView, aLambdaS479S0200000_6, 537));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mns);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, aLambdaS479S0200000_6, 538));
        final CountdownTextView countdownTextView = (CountdownTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._25o_res_0x7f0abd09);
        if (p1.getCountdownVisible()) {
            if (countdownTextView != null) {
                countdownTextView.setVisibility(0);
            }
        } else if (countdownTextView != null) {
            countdownTextView.setVisibility(8);
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        final ?? r7 = new Runnable() { // from class: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.ui.AntiAddictionExtraViewsKt$inflateBlockStyleView$firstVisibleTrigger$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long countdownDuration;
                if (p1.getReleaseTimeMillis() > 0) {
                    countdownDuration = p1.getReleaseTimeMillis() - System.currentTimeMillis();
                } else {
                    countdownDuration = p1.getCountdownDuration();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("render block view, countdown time: ");
                sb.append(countdownDuration);
                sb.append("，viewVisible：");
                sb.append(p1.getCountdownVisible());
                Task.callInBackground(new ACallableS1S1000000_6(StringBuilderCache.release(sb), 0));
                long jMax = Math.max(countdownDuration, 5000L);
                Disposable disposableSubscribe = Observable.timer(3000 + jMax, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).doOnComplete(new AActionS407S0200000_6(booleanRef2, c0b94, 2)).subscribe();
                CountdownTextView countdownTextView2 = countdownTextView;
                if (countdownTextView2 != null) {
                    countdownTextView2.LJIL(jMax, new ALambdaS280S0300000_6(booleanRef2, c0b94, disposableSubscribe, 12));
                }
            }
        };
        return new C0BN9(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, booleanRef, r7, p0, countdownTextView) { // from class: X.0BN7
            public final /* synthetic */ View LIZIZ;
            public final /* synthetic */ Ref.BooleanRef LIZJ;
            public final /* synthetic */ Runnable LIZLLL;
            public final /* synthetic */ ViewGroup LJ;
            public final /* synthetic */ CountdownTextView LJFF;

            @Override // X.C0BN9
            public final void LIZ(Pair<Integer, Integer> visibilityChange) {
                Intrinsics.checkNotNullParameter(visibilityChange, "visibilityChange");
                int iIntValue = visibilityChange.getSecond().intValue();
                if (iIntValue != 0) {
                    if (iIntValue != 4 && iIntValue != 8) {
                        return;
                    }
                    this.LIZIZ.clearAnimation();
                    this.LIZIZ.setVisibility(visibilityChange.getSecond().intValue());
                    this.LJFF.getClass();
                    return;
                }
                if (this.LIZIZ.getVisibility() == 0) {
                    return;
                }
                Ref.BooleanRef booleanRef3 = this.LIZJ;
                if (booleanRef3.element) {
                    booleanRef3.element = false;
                    this.LIZLLL.run();
                }
                View view = this.LIZIZ;
                Intrinsics.checkNotNull(view);
                AnimationSet animationSetLIZ = C299240BhP.LIZ(view, TuplesKt.to(Float.valueOf(0.0f), Float.valueOf(1.0f)), TuplesKt.to(new PointF(0.0f, UIUtils.dip2Px(this.LJ.getContext(), 10.0f)), new PointF(0.0f, 0.0f)), false, false, (Interpolator) AntiAddictionInterpolatorKt.LJ.getValue(), null);
                View view2 = this.LIZIZ;
                CountdownTextView countdownTextView2 = this.LJFF;
                view2.startAnimation(animationSetLIZ);
                view2.setVisibility(0);
                countdownTextView2.LJJ();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                this.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                this.LIZJ = booleanRef;
                this.LIZLLL = r7;
                this.LJ = p0;
                this.LJFF = countdownTextView;
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        };
    }
}
