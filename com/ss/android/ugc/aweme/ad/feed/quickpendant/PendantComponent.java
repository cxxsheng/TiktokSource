package com.ss.android.ugc.aweme.ad.feed.quickpendant;

import X.C146D;
import X.C1654060t2H;
import X.C21417318ky;
import X.C21417418kz;
import X.C501040Je7;
import X.C951690alQ;
import X.InterfaceC944310aZW;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.applog.AppLog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM;
import com.ss.android.ugc.aweme.ad.feed.quickpendant.uimodule.PendantModule;
import com.ss.android.ugc.aweme.commerce.model.CommerceActivityStruct;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.ALambdaS964S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes40.dex */
public final class PendantComponent extends BaseAdFeedComponent {
    public final QUIManager A;
    public QUIModule B;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.FEED_PENDANT;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        super.LJJJJJL();
        if (PendantBugfixAB.LIZ()) {
            LJJLIIIJJIZ(true);
            AppLog.getHeaderCustomCallback();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() throws JSONException {
        super.LJJJJLI();
        if (PendantBugfixAB.LIZ()) {
            LJJLIIIJJIZ(false);
            return;
        }
        QUIModule qUIModule = this.B;
        if (qUIModule == null) {
            return;
        }
        this.A.unbind(qUIModule.getClass());
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() throws JSONException {
        super.LJJJJL();
        if (PendantBugfixAB.LIZ()) {
            QUIModule qUIModule = this.B;
            if (qUIModule != null) {
                this.A.unbind(qUIModule.getClass());
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id._1__res_0x7f0a04be);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            return;
        }
        LJJLIIIJJIZ(false);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        super.LJJIJLIJ();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id._1__res_0x7f0a04be);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        PendantModule pendantModuleLIZJ = CommercializeFeedServiceImpl.LJJJJZI().LJIILLIIL().LIZJ();
        this.B = pendantModuleLIZJ;
        if (pendantModuleLIZJ != null) {
            this.A.init(pendantModuleLIZJ, this.a.getContext());
            viewGroup.addView(this.A.rootView());
        }
        if (!PendantBugfixAB.LIZ()) {
            LJJLIIIJJIZ(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PendantComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.A = new QUIManager();
    }

    public final void LJJLIIIJJIZ(boolean z) {
        Aweme aweme = this.a.getAweme();
        Fragment fragment = this.a.getFragment();
        String eventType = this.a.getEventType();
        if (aweme != null && fragment != null && eventType != null) {
            C21417318ky c21417318ky = new C21417318ky(fragment, eventType, aweme, z);
            QUIModule qUIModule = this.B;
            if (qUIModule != null) {
                this.A.bind(qUIModule.getClass(), c21417318ky);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJI(String str) {
        int appearTime;
        C1654060t2H c1654060t2H;
        AdFeedPlayerVM adFeedPlayerVM;
        CommerceActivityStruct activityPendant;
        super.LJJJJI(str);
        Aweme aweme = this.a.getAweme();
        if (!C21417418kz.LIZ(aweme)) {
            return;
        }
        if (aweme != null && (activityPendant = aweme.getActivityPendant()) != null) {
            appearTime = (int) activityPendant.getAppearTime();
        } else {
            appearTime = 0;
        }
        ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(this.a.getFragment(), null, true);
        if (viewModelProviderLIZ != null && (c1654060t2H = (C1654060t2H) viewModelProviderLIZ.get(C1654060t2H.class)) != null && appearTime != 0 && (adFeedPlayerVM = this.d) != null) {
            adFeedPlayerVM.Yk1(new C501040Je7(str, appearTime, 0, new ALambdaS964S0100000_27(c1654060t2H, 0), null, 20), true);
        }
    }
}
