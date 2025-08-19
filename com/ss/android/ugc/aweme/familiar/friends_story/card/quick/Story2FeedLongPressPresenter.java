package com.ss.android.ugc.aweme.familiar.friends_story.card.quick;

import X.AbstractC1078480e3v;
import X.C1074450dxQ;
import X.C1078470e3u;
import X.InterfaceC1312030k8c;
import X.InterfaceC1671390tUE;
import X.InterfaceC987503mo;
import X.ViewOnTouchListenerC1671380tUD;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.Story2FeedLongPressPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class Story2FeedLongPressPresenter extends AbstractC1078480e3v implements WeakHandler.IHandler {
    public LongPressLayout n;
    public final WeakHandler o;
    public final Lazy p;
    public final C1074450dxQ q;

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0dxQ] */
    public Story2FeedLongPressPresenter() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "Story2FeedLongPressPresenter_<init>_tapHandler");
        this.o = weakHandler;
        this.p = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(360));
        this.q = new InterfaceC1312030k8c() { // from class: X.0dxQ
            @Override // X.InterfaceC1312030k8c
            public final void LIZ(float f, float f2) {
                Aweme aweme;
                Fragment fragment;
                String enterFrom;
                this.LIZ.getClass();
                Story2FeedLongPressPresenter story2FeedLongPressPresenter = this.LIZ;
                Context context = story2FeedLongPressPresenter.d;
                if (context == null || (aweme = story2FeedLongPressPresenter.j) == null || (fragment = story2FeedLongPressPresenter.f) == null) {
                    return;
                }
                FeedParam feedParam = story2FeedLongPressPresenter.g.h;
                if (feedParam == null || (enterFrom = feedParam.getEnterFrom()) == null) {
                    enterFrom = "homepage_familiar";
                }
                C1090860eNt c1090860eNt = new C1090860eNt(context, aweme, fragment, enterFrom);
                Bundle bundle = c1090860eNt.LJII;
                if (bundle != null) {
                    bundle.putString("action_page", "homepage_familiar");
                }
                Bundle bundle2 = c1090860eNt.LJII;
                if (bundle2 != null) {
                    bundle2.putInt("hide_pip", 1);
                }
                this.LIZ.getClass();
                if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
                    if (ComplianceServiceProvider.businessService().isGuestMode()) {
                        ComplianceServiceProvider.businessService().showExitGuestModeDialog(c1090860eNt.LIZ);
                    } else {
                        ShareProxyService.shareService().showSocialActionsPanel(c1090860eNt);
                    }
                }
            }
        };
    }

    @Override // X.AbstractC1078480e3v
    public final void T(C1078470e3u c1078470e3u) {
        super.T(c1078470e3u);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        InterfaceC987503mo interfaceC987503mo;
        if (message != null && message.what == 0 && (interfaceC987503mo = this.k) != null) {
            interfaceC987503mo.Qj();
        }
    }

    @Override // X.AbstractC1078480e3v
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        LongPressLayout longPressLayout = (LongPressLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.p23);
        this.n = longPressLayout;
        if (longPressLayout != null) {
            longPressLayout.setListener(this.q);
        }
        LongPressLayout longPressLayout2 = this.n;
        if (longPressLayout2 != null) {
            longPressLayout2.setTapListener(new ViewOnTouchListenerC1671380tUD(getQContext().activity(), null, (InterfaceC1671390tUE) this.p.getValue(), this.o));
        }
        LongPressLayout longPressLayout3 = this.n;
        if (longPressLayout3 != null) {
            longPressLayout3.setTimeInterval(300);
        }
    }
}
