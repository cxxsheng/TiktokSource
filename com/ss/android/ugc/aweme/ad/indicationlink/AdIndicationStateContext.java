package com.ss.android.ugc.aweme.ad.indicationlink;

import X.C193P;
import X.C193T;
import X.C193U;
import X.C193W;
import X.C193Z;
import X.C2038807rz;
import X.C21403118ig;
import X.C215186193d;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.indicationlink.AdIndicationStateContext;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.feed.model.IndicatorData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.ttm.player.MediaPlayer;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdIndicationStateContext {
    public final C193P LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public String LJ;
    public IndicatorData LJFF;
    public C2038807rz LJI;
    public C21403118ig LJII;
    public boolean LJIIIIZZ;
    public C193T LJIIIZ;
    public AdLynxContainerModel LJIIJ;
    public boolean LJIIJJI;
    public final View LJIIL;
    public final View LJIILIIL;
    public final View LJIILJJIL;
    public final View LJIILL;
    public final View LJIILLIIL;
    public final View LJIIZILJ;
    public final View LJIJ;
    public final View LJIJI;
    public final View LJIJJ;
    public final View LJIJJLI;
    public final View LJIL;
    public final Lazy LJJ;
    public final View LJJI;
    public final View LJJIFFI;
    public final View LJJII;
    public final AdIndicationButton LJJIII;
    public final View LJJIIJ;
    public final Lazy LJJIIJZLJL;
    public final Lazy LJJIIZ;
    public final HashMap<String, String> LJJIIZI;
    public final HashMap<String, C193Z> LJJIJ;
    public final Lazy LJJIJIIJI;

    public final PointF LIZ() {
        int iLIZLLL;
        float height;
        float height2 = (this.LJIL.getHeight() - this.LJJI.getHeight()) / 2.0f;
        float fLIZIZ = LIZIZ(10.0f);
        View view = (View) this.LJJIIJZLJL.getValue();
        if (view != null) {
            iLIZLLL = LIZLLL(view);
        } else {
            iLIZLLL = LIZLLL(this.LJIL) + this.LJIL.getHeight();
        }
        float f = iLIZLLL;
        if (this.LJIIIZ != null) {
            height = (LIZLLL(r0) - LIZLLL((View) this.LJJ.getValue())) - LIZIZ(7.0f);
        } else {
            height = (((f + height2) - this.LJIL.getHeight()) - LIZIZ(8.0f)) - LIZLLL((View) this.LJJ.getValue());
        }
        return new PointF(fLIZIZ, height);
    }

    public static float LIZIZ(float f) {
        return UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), f);
    }

    public static int LIZLLL(View view) {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        return iArr[1];
    }

    public final void LIZJ(int i) {
        if (i != 0) {
            if (i == 1) {
                this.LJ = "FinishState";
                return;
            }
            return;
        }
        String str = this.LJJIIZI.get(this.LJ);
        if (str == null) {
            return;
        }
        this.LJ = str;
        C193Z c193z = this.LJJIJ.get(str);
        if (c193z == null) {
            return;
        }
        c193z.LIZIZ();
    }

    public AdIndicationStateContext(C193P adIndicationLinkView) {
        Intrinsics.checkNotNullParameter(adIndicationLinkView, "adIndicationLinkView");
        this.LIZ = adIndicationLinkView;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 151));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 146));
        this.LJ = "IdleState";
        Intrinsics.checkNotNullExpressionValue(adIndicationLinkView.getContext(), "getContext(...)");
        this.LJIIIIZZ = true;
        this.LJIIL = adIndicationLinkView.LIZ(R.id.dl_);
        this.LJIILIIL = adIndicationLinkView.LIZ(R.id.dl__res_0x7f0a1bbf);
        this.LJIILJJIL = adIndicationLinkView.LIZ(R.id.v_t);
        this.LJIILL = adIndicationLinkView.LIZ(R.id.v_s);
        this.LJIILLIIL = adIndicationLinkView.LIZ(R.id.v_r);
        this.LJIIZILJ = adIndicationLinkView.LIZ(R.id.v_q);
        this.LJIJ = adIndicationLinkView.LIZ(R.id.oon);
        this.LJIJI = adIndicationLinkView.LIZ(R.id.oom);
        this.LJIJJ = adIndicationLinkView.LIZ(R.id.ool);
        this.LJIJJLI = adIndicationLinkView.LIZ(R.id.ook);
        this.LJIL = adIndicationLinkView.LIZ(R.id.wb6);
        this.LJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 148));
        this.LJJI = adIndicationLinkView.LIZ(R.id.e70);
        this.LJJIFFI = adIndicationLinkView.LIZ(R.id.e75);
        this.LJJII = adIndicationLinkView.LIZ(R.id.e73);
        this.LJJIII = (AdIndicationButton) adIndicationLinkView.LIZ(R.id.e71);
        this.LJJIIJ = adIndicationLinkView.LIZ(R.id.e72);
        this.LJJIIJZLJL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 149));
        this.LJJIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 150));
        this.LJJIIZI = MapsKt__MapsKt.hashMapOf(TuplesKt.to("IdleState", "TrackState"), TuplesKt.to("TrackState", "CollapseState"), TuplesKt.to("CollapseState", "ConversionAreaState"), TuplesKt.to("ConversionAreaState", "FinishState"));
        this.LJJIJ = MapsKt__MapsKt.hashMapOf(TuplesKt.to("IdleState", new C193Z(this) { // from class: X.193a
            @Override // X.C193Z
            public final void LJ() {
            }

            @Override // X.C193Z
            public final void LIZIZ() {
                LIZ();
                C193T c193t = this.LIZ.LJIIIZ;
                if (c193t != null) {
                    c193t.LIZIZ();
                }
                this.LIZ.LIZ.setVisibility(0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "stateContext");
            }
        }), TuplesKt.to("TrackState", new C193W(this)), TuplesKt.to("CollapseState", new C193U(this)), TuplesKt.to("ConversionAreaState", new C215186193d(this) { // from class: X.193Q
            @Override // X.C193Z
            public final void LIZIZ() {
                QArchLiveData<Object> qArchLiveData;
                AdIndicationStateContext adIndicationStateContext = this.LIZ;
                C193T c193t = adIndicationStateContext.LJIIIZ;
                if (c193t != null) {
                    if (!adIndicationStateContext.LJIIJJI) {
                        c193t.LJI(false);
                    }
                    this.LIZ.LIZ.setVisibility(8);
                    return;
                }
                PointF pointFLIZ = adIndicationStateContext.LIZ();
                float translationY = this.LIZ.LIZ.getTranslationY();
                float f = pointFLIZ.y;
                if (translationY != f) {
                    C193P target = this.LIZ.LIZ;
                    Intrinsics.checkNotNullParameter(target, "target");
                    ViewPropertyAnimator viewPropertyAnimatorTranslationY = target.animate().translationY(f);
                    Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorTranslationY, "translationY(...)");
                    viewPropertyAnimatorTranslationY.start();
                }
                C21403118ig c21403118ig = this.LIZ.LJII;
                if (c21403118ig == null || (qArchLiveData = c21403118ig.a) == null) {
                    return;
                }
                qArchLiveData.setValue(null);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "stateContext");
            }
        }), TuplesKt.to("FinishState", new C193Z(this) { // from class: X.193l
            @Override // X.C193Z
            public final void LJ() {
            }

            @Override // X.C193Z
            public final void LIZIZ() {
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "stateContext");
            }
        }));
        this.LJJIJIIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(63));
    }
}
