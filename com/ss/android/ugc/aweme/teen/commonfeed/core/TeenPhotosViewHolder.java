package com.ss.android.ugc.aweme.teen.commonfeed.core;

import X.C1308400k2l;
import X.C1308530k2y;
import X.C1308640k39;
import X.C1311360k7X;
import X.InterfaceC1312030k8c;
import X.InterfaceC835210Wiq;
import Y.ATListenerS0S0433002_20;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenPhotosViewHolder;
import com.ss.android.ugc.aweme.teen.commonfeed.photos.quick.TeenPhotosRootModule;
import com.ss.android.ugc.aweme.teen.commonfeed.photos.widget.TeenPhotosViewPager;
import com.ss.android.ugc.aweme.teen.commonfeed.pinch.SupportPinchFrameLayout;
import com.ss.android.ugc.aweme.teen.commonfeed.utils.ProgressRelatedGuideHelper;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes22.dex */
public final class TeenPhotosViewHolder extends TeenFeedViewHolder {
    public final SupportPinchFrameLayout H1;
    public final FrameLayout L1;
    public final FrameLayout P1;
    public QUIManager T1;
    public TeenPhotosViewPager V1;
    public int b2;
    public final Lazy g2;
    public final ATListenerS0S0433002_20 p2;
    public final C1308530k2y u2;

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenFeedViewHolder
    public final int LJJIIZI() {
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenFeedViewHolder, com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
    public final void unBind() throws JSONException {
        super.unBind();
        QUIManager qUIManager = this.T1;
        if (qUIManager != null) {
            qUIManager.unbind(TeenPhotosRootModule.class);
        }
        LJJIZ(false);
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenFeedViewHolder
    public final void LJJIIJ() {
        if (this.T1 == null) {
            this.T1 = new QUIManager();
        }
        QUIManager qUIManager = this.T1;
        if (qUIManager != null) {
            TeenPhotosRootModule teenPhotosRootModule = new TeenPhotosRootModule(this.a);
            Context context = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            qUIManager.init((QUIModule) teenPhotosRootModule, context, true);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenFeedViewHolder, com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
    public final void onViewHolderUnSelected() {
        String aid;
        C1311360k7X c1311360k7X;
        QLiveData<Pair<String, Boolean>> qLiveData;
        super.onViewHolderUnSelected();
        Aweme aweme = this.x;
        if (aweme != null && (aid = aweme.getAid()) != null && (c1311360k7X = (C1311360k7X) this.g2.getValue()) != null && (qLiveData = c1311360k7X.g) != null) {
            qLiveData.setValue(new Pair<>(aid, Boolean.FALSE));
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder
    public final void LJIIIIZZ(boolean z) {
        this.k.setVisibility(8);
    }

    public final void LJJIZ(boolean z) {
        int iDp2px;
        List<ImageUrlStruct> list;
        if (z) {
            Aweme aweme = this.x;
            if (aweme != null && (list = aweme.images) != null && list.size() > 1) {
                iDp2px = UnitUtils.dp2px(12);
            } else {
                iDp2px = 0;
            }
            this.b2 = iDp2px;
            this.H1.setPinchEnable(false);
            this.W.setVisibility(0);
            this.L1.setVisibility(0);
            this.P1.setVisibility(0);
            this.l.setVisibility(8);
        } else {
            this.b2 = 0;
            this.H1.setPinchEnable(true);
            this.W.setVisibility(8);
            this.L1.setVisibility(8);
            this.P1.setVisibility(8);
            this.l.setVisibility(0);
        }
        UiExtKt.LJ(this.P0, new ALambdaS912S0100000_28(this, 410));
        UiExtKt.LJ(this.L, new ALambdaS912S0100000_28(this, 411));
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenFeedViewHolder, com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
    public final void onViewHolderSelected(int i) {
        TeenPhotosViewPager teenPhotosViewPager;
        String aid;
        C1311360k7X c1311360k7X;
        QLiveData<Pair<String, Boolean>> qLiveData;
        super.onViewHolderSelected(i);
        C1311360k7X c1311360k7X2 = (C1311360k7X) this.g2.getValue();
        if (c1311360k7X2 != null) {
            c1311360k7X2.a = this.c.getEnterFrom();
        }
        Aweme aweme = this.x;
        if (aweme != null && (aid = aweme.getAid()) != null && (c1311360k7X = (C1311360k7X) this.g2.getValue()) != null && (qLiveData = c1311360k7X.g) != null) {
            qLiveData.setValue(new Pair<>(aid, Boolean.TRUE));
        }
        TeenPhotosViewPager teenPhotosViewPager2 = (TeenPhotosViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.tb4);
        this.V1 = teenPhotosViewPager2;
        if (teenPhotosViewPager2 != null) {
            teenPhotosViewPager2.setMTapListener(this.p2);
        }
        if (C1308640k39.LIZ() && (teenPhotosViewPager = this.V1) != null) {
            teenPhotosViewPager.setLongPressAwemeListener(this.u2);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenFeedViewHolder, com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
    public final void bind(Aweme aweme, int i) {
        super.bind(aweme, i);
        LJJIZ(true);
        QUIManager qUIManager = this.T1;
        if (qUIManager != null) {
            qUIManager.bind(TeenPhotosRootModule.class, this.y1);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0k2y] */
    public TeenPhotosViewHolder(View itemView, Fragment fragment, MobParams mobParams, C1308400k2l feedAdaptationHelper, int i) {
        super(itemView, fragment, mobParams, feedAdaptationHelper, i);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(feedAdaptationHelper, "feedAdaptationHelper");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.z7w);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.H1 = (SupportPinchFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.z87);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.L1 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.z89);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.P1 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.g2 = UiExtKt.LJJI(new ALambdaS859S0100000_28(fragment, 714));
        this.p2 = new ATListenerS0S0433002_20(itemView.getContext(), this.G, new InterfaceC835210Wiq() { // from class: X.0k35
            @Override // X.InterfaceC835210Wiq
            public final void LIZ() {
            }

            @Override // X.InterfaceC835210Wiq
            public final void LIZIZ(MotionEvent motionEvent, View view) {
                this.LIZ.LJIJ(motionEvent);
            }
        }, 0);
        this.u2 = new InterfaceC1312030k8c() { // from class: X.0k2y
            @Override // X.InterfaceC1312030k8c
            public final void LIZ(float f, float f2) {
                TeenPhotosViewHolder teenPhotosViewHolder = this.LIZ;
                teenPhotosViewHolder.LJJIJLIJ("long_press");
                ProgressRelatedGuideHelper.LIZ("share_press");
                UiExtKt.LJIJJ(teenPhotosViewHolder.l);
            }
        };
    }
}
