package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C0Y7Q;
import X.C1079940e6H;
import X.C1320800kMl;
import X.C1331610keC;
import X.C16EO;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS406S0100000_19;
import Y.ACallableS413S0100000_26;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.utils.LeftBottomBarHelper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public abstract class FeedBottomBasePresenter extends FeedKtAsyncPresenter {
    public C0Y7Q q;
    public final String r = "";

    public boolean LJJJJLL() {
        return this instanceof C1079940e6H;
    }

    public abstract int LJJJJZ();

    public void LJJJLIIL(EventMapBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    public abstract void LJJJLL();

    public abstract void LJJL();

    public boolean LJJLI() {
        return this instanceof FeedBottomMixPresenter;
    }

    public void LJJLIIIIJ(View view) {
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public void LJJIJIL() {
        LJJJZ();
    }

    public String LJJJJLI() {
        return this.r;
    }

    static {
        new Object() { // from class: X.0kNn
        };
    }

    public void LJJLIIIJJI() {
        LJJLIIIJJIZ(20.0f, 20.0f);
    }

    public final void LJJJZ() {
        Task.call(new ACallableS406S0100000_19(this, 30), MobClickHelper.getExecutorService());
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public void LJJJJ() {
        getQuery().LJIIJ(R.id.container).LJJIJLIJ(8);
    }

    public void LJJLIIIJ() {
        String aid;
        Long l;
        if (TextUtils.isEmpty(LJJJJLI())) {
            return;
        }
        String str = this.h;
        if (str == null) {
            str = "";
        }
        String strLJJJJLI = LJJJJLI();
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ == null || (aid = awemeLJJIJLIJ.getAid()) == null) {
            aid = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null) {
            l = awemeLJJIJLIJ2.authorUserId;
        } else {
            l = null;
        }
        C1320800kMl.LIZJ(str, strLJJJJLI, aid, String.valueOf(l), null, new ALambdaS912S0100000_28(this, 119));
    }

    public void LJJLIIIJILLIZJL() {
        String aid;
        Long l;
        if (TextUtils.isEmpty(LJJJJLI())) {
            return;
        }
        String strLIZLLL = LeftBottomBarHelper.LIZLLL((TextView) getQuery().LJIIJ(R.id.z0q).LJJIJIL());
        String strLJJIIZ = C16EO.LJJIIZ(this.i, LJJIJLIJ());
        String str = "";
        if (strLJJIIZ == null) {
            strLJJIIZ = "";
        }
        String str2 = this.h;
        if (str2 != null) {
            str = str2;
        }
        String strLJJJJLI = LJJJJLI();
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ == null || (aid = awemeLJJIJLIJ.getAid()) == null) {
            aid = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null) {
            l = awemeLJJIJLIJ2.authorUserId;
        } else {
            l = null;
        }
        C1320800kMl.LJ(str, strLJJJJLI, aid, String.valueOf(l), strLIZLLL, strLJJIIZ, null, new ALambdaS912S0100000_28(this, 120));
    }

    @Deprecated(message = "NoDoubleClick", replaceWith = @ReplaceWith(expression = "onNoDoubleClick", imports = {}))
    public void onClick(View view) {
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        LJJLIIIIJ(view);
        Task.call(new ACallableS413S0100000_26(this, 9), MobClickHelper.getExecutorService());
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public void LJJJJJL(QModel qModel) {
        RelativeLayout.LayoutParams layoutParams;
        this.g = LJJIZ().getAweme();
        ViewGroup viewGroup = (ViewGroup) getQuery().LJIIJ(R.id.ksq).LJJIJL();
        if (viewGroup != null) {
            IHotSpotFeedService.Companion.getClass();
            this.q = C1331610keC.LIZIZ.createHotSpotDogTagView(viewGroup);
        }
        getQuery().LJIIJ(R.id.r_a_res_0x7f0a78d4).LJJIJLIJ(0);
        getQuery().LJIIJ(R.id._65_res_0x7f0a0580).LJJIJLIJ(8);
        getQuery().LJIIJ(R.id._51_res_0x7f0a0554).LJJIJLIJ(8);
        getQuery().LJIIJ(R.id._5w_res_0x7f0a054f).LJJIJLIJ(8);
        getQuery().LJIIJ(R.id.lo0).LJJIJLIJ(8);
        getQuery().LJIIJ(R.id.kj9).LJJIJLIJ(0);
        getQuery().LJIIJ(R.id.kj8).LJJIJLIJ(0);
        getQuery().LJIIJ(R.id.ks9).LJJIJLIJ(8);
        getQuery().LJIIJ(R.id.kj3).LJJIJLIJ(8);
        getQuery().LJIIJ(R.id.z0k).LJJIJLIJ(0);
        getQuery().LJIIJ(R.id.kk0).LJJIJLIJ(0);
        getQuery().LJIIJ(R.id.dl_).LJJIJLIJ(8);
        getQuery().LJIIJ(R.id.q_x_res_0x7f0a7224).LJJIJLIJ(8);
        getQuery().LJIIJ(R.id.ksp).LJJIJLIJ(8);
        getQuery().LJIIJ(R.id.z0q).LJJIJLIJ(8);
        getQuery().LJIIJ(R.id.f_a).LJIIL();
        View viewLJJIJL = getQuery().LJIIJ(R.id.q1z).LJJIJL();
        if (viewLJJIJL != null) {
            ViewGroup.LayoutParams layoutParams2 = viewLJJIJL.getLayoutParams();
            if ((layoutParams2 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.rightMargin = DuxUnitExtensionKt.dp2px(24);
                layoutParams.setMarginEnd(DuxUnitExtensionKt.dp2px(24));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJJIJL, layoutParams);
            }
        }
        LJJLIIIJJI();
        C0Y7Q c0y7q = this.q;
        if (c0y7q != null) {
            c0y7q.LLIZLLLIL(-1, true, "", Boolean.FALSE);
        }
        View viewLJJIJL2 = getQuery().LJIIJ(R.id.kk0).LJJIJL();
        if (viewLJJIJL2 != null) {
            viewLJJIJL2.requestLayout();
        }
        View viewLJJIJL3 = getQuery().LJIIJ(R.id.z0q).LJJIJL();
        if (viewLJJIJL3 != null) {
            viewLJJIJL3.requestLayout();
        }
    }

    public final void LJJLIIIJJIZ(float f, float f2) {
        ViewGroup.LayoutParams layoutParams;
        View viewLJJIJL = getQuery().LJIIJ(R.id.kj8).LJJIJL();
        FrameLayout.LayoutParams layoutParams2 = null;
        if (viewLJJIJL != null) {
            layoutParams = viewLJJIJL.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        }
        int iDip2Px = (int) UIUtils.dip2Px(getQContext().context(), f);
        int iDip2Px2 = (int) UIUtils.dip2Px(getQContext().context(), f2);
        if (layoutParams2 != null) {
            layoutParams2.width = iDip2Px;
            layoutParams2.height = iDip2Px2;
            if (layoutParams2 != null) {
                layoutParams2.rightMargin = 0;
                layoutParams2.bottomMargin = 0;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.kj8), layoutParams2);
        if (layoutParams2 != null) {
            getQuery().LJIIJ(R.id.kj8).LJIJ(layoutParams2);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public void LJJJIL(View view, QModel qModel) {
        Typeface typefaceDefaultFromStyle;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNull(getQuery().LJIIJ(R.id.kk0).LJJIJIL().getLayoutParams(), "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        if (LJJJJLL()) {
            getQuery().LJIL(R.id.z0q, AFLambdaS378S0000000_20.get$arr$(132));
        } else {
            getQuery().LJIL(R.id.z0q, AFLambdaS386S0000000_28.get$arr$(59));
        }
        getQuery().LJIIJ(R.id.container).LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.__res_0x7f060035));
        getQuery().LJIIJ(R.id.kk0).LJJIIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), LJJJJZ()));
        getQuery().LJIIJ(R.id.z0q).LJJIIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), LJJJJZ()));
        getQuery().LJIIJ(R.id.ih3).LJJIIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), LJJJJZ()));
        if (LJJLI()) {
            typefaceDefaultFromStyle = Typeface.defaultFromStyle(1);
        } else {
            typefaceDefaultFromStyle = Typeface.defaultFromStyle(0);
        }
        AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.kk0);
        Intrinsics.checkNotNull(typefaceDefaultFromStyle);
        asyncQueryLJIIJ.LJJIJIIJIL(typefaceDefaultFromStyle);
        getQuery().LJIIJ(R.id.z0q).LJJIJIIJIL(typefaceDefaultFromStyle);
        getQuery().LJJ(new ALambdaS835S0100000_4(this, 272));
        getQuery().LJIIJ(R.id.ih3).LJFF(new ACListenerS40S0100000_2(this, 2118));
        getQuery().LJFF(new ACListenerS40S0100000_2(this, 2120));
    }
}
