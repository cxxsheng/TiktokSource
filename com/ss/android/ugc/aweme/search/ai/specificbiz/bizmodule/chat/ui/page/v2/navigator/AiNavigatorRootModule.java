package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.navigator;

import X.C0UJD;
import X.C791720Uut;
import Y.ACListenerS63S0100000_26;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.component.framework.BaseAiQuickModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AiNavigatorRootModule extends BaseAiQuickModule {
    public final C791720Uut a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AiNavigatorRootModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new BaseAiNavigatorPresenter() { // from class: X.0hMb
            public View c;
            public ViewStub d;

            @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.navigator.BaseAiNavigatorPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                super.onBind(qModel);
                this.d = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.rz4);
            }

            @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.ui.page.v2.navigator.BaseAiNavigatorPresenter
            public final void U(boolean z) {
                View viewInflate;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                if (this.c == null) {
                    ViewStub viewStub = this.d;
                    if (viewStub != null) {
                        viewInflate = viewStub.inflate();
                    } else {
                        viewInflate = null;
                    }
                    this.c = viewInflate;
                    if (viewInflate != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.w2n)) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS63S0100000_26(this, 45));
                    }
                }
                if (z) {
                    View view = this.c;
                    if (view != null) {
                        ViewExtensionsKt.LJIIIIZZ(view);
                        return;
                    }
                    return;
                }
                View view2 = this.c;
                if (view2 == null) {
                    return;
                }
                ViewExtensionsKt.makeGone(view2);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        if (C0UJD.LIZ[this.a.a.ordinal()] == 1) {
            return CollectionsKt__CollectionsKt.mutableListOf(new AiNavigatorChatModule());
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiNavigatorRootModule(C791720Uut config) {
        super(R.id.v4m, null);
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d01fa, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
