package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.xigua;

import X.C1044620dBJ;
import X.C1074360dxH;
import X.C1181120gjT;
import X.C14HI;
import X.C1IUN;
import X.C2296741EoP;
import X.C433901fi;
import X.C860130Xhw;
import X.C860380XiL;
import X.C864440Xot;
import X.C864710XpK;
import X.C864770XpQ;
import X.C864950Xpi;
import X.C865390XqQ;
import X.C865410XqS;
import X.C865800Xr5;
import X.C878690YSi;
import X.InterfaceC868510XvS;
import X.InterfaceC872300Y3t;
import X.InterfaceC872790Y5q;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.discover.absettings.MixVideoSizeFixForDyLite;
import com.ss.android.ugc.aweme.discover.absettings.QualityDescriptionHighlightNeedClick;
import com.ss.android.ugc.aweme.discover.helper.uiupgrade.SearchUiQualityUpgradeHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.aweme.flowfeed.collect.CollectHelper;
import com.ss.android.ugc.aweme.flowfeed.collect.CollectView;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.helper.uiupgrade.UiQualityCollectView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class FollowXiGuaUiUpgradeVideoHolder extends C864950Xpi {
    public static final /* synthetic */ int l7 = 0;
    public final C864770XpQ k7;

    @Override // X.C864950Xpi
    public final int K6() {
        int i = C864770XpQ.LJIJJ;
        return R.layout.__res_0x7f0d30f4;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder
    public final int a6() {
        int i = C864710XpK.LJFF;
        return R.id.zbb;
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void s2() {
        this.k7.LIZ(this.u);
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void x3() {
        this.k7.LJ();
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final MovementMethod Z2() {
        int i = C864710XpK.LJFF;
        MovementMethod linkMovementMethod = LinkMovementMethod.getInstance();
        if (!((Boolean) QualityDescriptionHighlightNeedClick.LIZ.getValue()).booleanValue()) {
            return null;
        }
        return linkMovementMethod;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.xigua.NewFollowXiGuaVideoHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void G2() {
        super.G2();
        int i = C864710XpK.LJFF;
        CircleImageView circleImageView = this.k;
        AvatarImageView avatarImageView = this.l;
        LiveCircleView liveCircleView = this.f2485m;
        TextView textView = this.p;
        TextView textView2 = this.o;
        float f = C864440Xot.LIZ;
        int i2 = (int) C864440Xot.LJIIZILJ;
        int i3 = (int) C864440Xot.LJIJJLI;
        C1044620dBJ.LJJJLL(circleImageView, i2);
        C1044620dBJ.LJJJZ(circleImageView, i2);
        C1044620dBJ.LJJJLL(avatarImageView, i2);
        C1044620dBJ.LJJJZ(avatarImageView, i2);
        C1044620dBJ.LJJJLL(liveCircleView, i3);
        C1044620dBJ.LJJJZ(liveCircleView, i3);
        if (textView != null) {
            textView.setTextAppearance(textView.getContext(), R.style.__res_0x7f1207c8);
        }
        if (textView2 != null) {
            textView2.setTextAppearance(textView2.getContext(), R.style.__res_0x7f120602);
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void w2(UrlModel urlModel) {
        Activity activity;
        WeakReference<Activity> weakReferenceQ = C1IUN.LIZJ.Q();
        if (weakReferenceQ != null && (activity = weakReferenceQ.get()) != null && C865410XqS.LIZIZ(activity, this.b, urlModel, this.g)) {
            C1181120gjT.LIZLLL("CommonVideo", "[bindCoverViewWithUrlModel] handled. GeneralSearchVideoRatio");
        } else {
            super.w2(urlModel);
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final CollectView S2(View collectLayout, CollectHelper collectHelper) {
        Intrinsics.checkNotNullParameter(collectLayout, "collectLayout");
        Intrinsics.checkNotNullParameter(collectHelper, "collectHelper");
        return new UiQualityCollectView(collectLayout, collectHelper, null);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.xigua.NewFollowXiGuaVideoHolder, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void m3(InterfaceC872300Y3t interfaceC872300Y3t, InterfaceC872790Y5q interfaceC872790Y5q) {
        Context context;
        if (this.v != null) {
            TextView textView = this.w;
            if (C433901fi.LIZIZ(this.p1)) {
                textView = new TextView(getContext());
            }
            if (interfaceC872300Y3t != null) {
                context = interfaceC872300Y3t.getContext();
            } else {
                context = null;
            }
            this.V1 = new C2296741EoP(context, this.v, textView, interfaceC872790Y5q, this.a5);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder
    public final void A6(Aweme aweme, Configuration configuration) {
        int iLIZ;
        Context context = getContext();
        if (context == null || aweme == null) {
            return;
        }
        if (MixVideoSizeFixForDyLite.LIZ() && (context instanceof FragmentActivity)) {
            iLIZ = C860130Xhw.LIZ((FragmentActivity) context).Zk1(new ALambdaS546S0200000_21(context, configuration, 53));
        } else {
            iLIZ = C14HI.LIZ(context, configuration);
        }
        if (MixVideoSizeFixForDyLite.LIZ() && (context instanceof FragmentActivity)) {
            C860130Xhw.LIZ((FragmentActivity) context).Yk1(new ALambdaS546S0200000_21(context, configuration, 52));
        } else {
            C14HI.LIZLLL(context, configuration);
        }
        if (C860380XiL.LIZ()) {
            C860380XiL.LIZIZ();
            iLIZ = C860380XiL.LIZJ();
        }
        int[] iArrLIZ = C865390XqQ.LIZ(aweme, SearchUiQualityUpgradeHelper.LIZIZ(iLIZ) - (UIUtils.dip2Px(context, 16.0f) * 2));
        this.k7.LJIILIIL(iArrLIZ[0]);
        this.n4.getLayoutParams().width = iArrLIZ[0];
        this.n4.getLayoutParams().height = iArrLIZ[1];
        this.n4.requestLayout();
    }

    @Override // X.C868340XvB
    public final void e5(float f, int i, int i2, KeepSurfaceTextureView keepSurfaceTextureView) {
        if (C865410XqS.LJFF(f, i, i2, keepSurfaceTextureView, this.b)) {
            C1181120gjT.LIZLLL("CommonVideo", "[updateTextureViewSize] handled. GeneralSearchVideoRatio");
        } else {
            C878690YSi.LIZIZ(f, i, i2, keepSurfaceTextureView);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.xigua.NewFollowXiGuaVideoHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void t2(Aweme aweme, List<Comment> list, List<User> list2, InterfaceC868510XvS interfaceC868510XvS) {
        super.t2(aweme, list, list2, interfaceC868510XvS);
        C864770XpQ c864770XpQ = this.k7;
        C865800Xr5 c865800Xr5 = this.V5;
        c864770XpQ.LIZLLL = list;
        c864770XpQ.LJII();
        C864710XpK.LJI(c865800Xr5, aweme);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.k7.LIZ, R.id.lk0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setOutlineProvider(null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowXiGuaUiUpgradeVideoHolder(FollowFeedLayout originItemView, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C1074360dxH c1074360dxH, SearchRecomWordModel searchRecomWordModel) {
        super(originItemView, interfaceC872300Y3t, a0Var, c1074360dxH, searchRecomWordModel);
        Intrinsics.checkNotNullParameter(originItemView, "originItemView");
        this.k7 = new C864770XpQ(originItemView);
        originItemView.setPaddingRelative(originItemView.getPaddingStart(), C864770XpQ.LJIJJ, originItemView.getPaddingEnd(), originItemView.getPaddingBottom());
    }
}
