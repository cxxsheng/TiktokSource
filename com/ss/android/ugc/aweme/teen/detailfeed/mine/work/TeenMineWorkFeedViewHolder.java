package com.ss.android.ugc.aweme.teen.detailfeed.mine.work;

import X.AbstractC1309620k4j;
import X.C1304850jx2;
import X.C1308400k2l;
import X.C1308490k2u;
import X.C1308590k34;
import X.C1308740k3J;
import X.C1310410k60;
import X.C1318760kJT;
import X.C2203508dS;
import X.InterfaceC1304840jx1;
import X.InterfaceC1309350k4I;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.viewmodel.TeenSharedVideoStateVM;
import com.ss.android.ugc.aweme.teen.detailfeed.mine.work.module.root.TeenFeedViewHolderRootUIModule;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes22.dex */
public final class TeenMineWorkFeedViewHolder extends TeenBaseFeedViewHolder {
    public final View I;

    /* renamed from: J, reason: collision with root package name */
    public final QUIManager f12950J;
    public WidgetManager K;
    public final Lazy L;

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder
    public final String LJIILLIIL() {
        return this.c.getQualityMob().get("video_sub_tag");
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
    public final void unBind() throws JSONException {
        super.unBind();
        this.f12950J.unbind(TeenFeedViewHolderRootUIModule.class);
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder
    public final C1308740k3J LJIIL() {
        String aid;
        String enterFrom = this.c.getEnterFrom();
        boolean z = this.F;
        Aweme aweme = this.x;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        return new C1308740k3J(enterFrom, 0, z ? 1 : 0, aid);
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
    public final void onViewHolderUnSelected() {
        C1308490k2u c1308490k2u;
        super.onViewHolderUnSelected();
        AbstractC1309620k4j abstractC1309620k4j = this.E;
        if ((abstractC1309620k4j instanceof C1308490k2u) && (c1308490k2u = (C1308490k2u) abstractC1309620k4j) != null) {
            c1308490k2u.l = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
    public final void onViewHolderSelected(int i) {
        int iIntValue;
        C1308490k2u c1308490k2u;
        TeenAmeBaseFragment teenAmeBaseFragment;
        C1304850jx2 c1304850jx2Db0;
        Integer num;
        super.onViewHolderSelected(i);
        C1318760kJT c1318760kJT = this.z;
        if (c1318760kJT != null) {
            c1318760kJT.bl1(Integer.valueOf(i), "on_page_selected");
        }
        View view = this.I;
        C1318760kJT c1318760kJT2 = this.z;
        if (c1318760kJT2 != null && (num = (Integer) c1318760kJT2.get("seek_bar_visibility")) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        view.setVisibility(iIntValue);
        AbstractC1309620k4j abstractC1309620k4j = this.E;
        if (abstractC1309620k4j instanceof C1308490k2u) {
            c1308490k2u = (C1308490k2u) abstractC1309620k4j;
        } else {
            c1308490k2u = null;
        }
        if (c1308490k2u != null) {
            c1308490k2u.l = true;
            c1308490k2u.LJJ();
        }
        Fragment fragment = this.b;
        if ((fragment instanceof TeenAmeBaseFragment) && (teenAmeBaseFragment = (TeenAmeBaseFragment) fragment) != null && teenAmeBaseFragment.d) {
            Aweme aweme = this.x;
            if (aweme == null) {
                return;
            }
            TeenSharedVideoStateVM teenSharedVideoStateVMLJIILL = LJIILL();
            String strLIZJ = C1310410k60.LIZJ(aweme);
            if (strLIZJ == null) {
                strLIZJ = "";
            }
            if (!C1308590k34.LIZIZ(teenSharedVideoStateVMLJIILL, strLIZJ)) {
                LJJI(0L, LJIILLIIL(), true);
                InterfaceC1304840jx1 interfaceC1304840jx1 = (InterfaceC1304840jx1) this.L.getValue();
                if (interfaceC1304840jx1 != null && (c1304850jx2Db0 = interfaceC1304840jx1.Db0()) != null) {
                    c1304850jx2Db0.onStartPlay();
                    return;
                }
                return;
            }
            LJJII(false);
            return;
        }
        this.D = false;
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder, X.InterfaceC1306000jyt
    public final void bind(Aweme aweme, int i) {
        super.bind(aweme, i);
        this.f12950J.bind(TeenFeedViewHolderRootUIModule.class, new C2203508dS(this.x));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenMineWorkFeedViewHolder(View itemView, Fragment fragment, MobParams mobParams, C1308400k2l feedAdaptationHelper) {
        super(itemView, fragment, mobParams, feedAdaptationHelper, 9);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(feedAdaptationHelper, "feedAdaptationHelper");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ihd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.I = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        QUIManager qUIManager = new QUIManager();
        this.f12950J = qUIManager;
        this.L = UiExtKt.LJJI(new ALambdaS859S0100000_28(fragment, 755));
        WidgetManager widgetManagerOf = WidgetManager.of(this.b, this.a);
        this.K = widgetManagerOf;
        if (widgetManagerOf != null) {
            widgetManagerOf.setDataCenter(this.z);
        }
        this.E = new C1308490k2u(new InterfaceC1309350k4I() { // from class: X.0k36
            @Override // X.InterfaceC1309350k4I
            public final void LIZ() {
                this.LIZ.f12950J.setVisibility(TeenFeedViewHolderRootUIModule.class, 0);
            }

            @Override // X.InterfaceC1309350k4I
            public final void onStartTrackingTouch() {
                this.LIZ.f12950J.setVisibility(TeenFeedViewHolderRootUIModule.class, 8);
            }
        }, 0, 6);
        WidgetManager widgetManager = this.K;
        if (widgetManager != null) {
            int id = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getId();
            AbstractC1309620k4j abstractC1309620k4j = this.E;
            widgetManager.load(id, abstractC1309620k4j instanceof C1308490k2u ? abstractC1309620k4j : null);
        }
        TeenFeedViewHolderRootUIModule teenFeedViewHolderRootUIModule = new TeenFeedViewHolderRootUIModule(itemView);
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init(teenFeedViewHolderRootUIModule, context, fragment);
    }
}
