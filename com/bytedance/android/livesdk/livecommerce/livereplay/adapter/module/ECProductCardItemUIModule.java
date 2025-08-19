package com.bytedance.android.livesdk.livecommerce.livereplay.adapter.module;

import X.C0OHC;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECProductCardItemUIModule extends QUIModule {
    public final C0OHC a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECProductCardItemUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new QPresenter() { // from class: X.0OEL
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                C620830OGo c620830OGo;
                if ((qModel instanceof C620830OGo) && (c620830OGo = (C620830OGo) qModel) != null && c620830OGo.d) {
                    ViewGroup.LayoutParams layoutParams = getQuery().view().getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = 0;
                        return;
                    }
                    return;
                }
                ViewGroup.LayoutParams layoutParams2 = getQuery().view().getLayoutParams();
                if (layoutParams2 == null) {
                    return;
                }
                layoutParams2.width = -2;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new QUIModule[]{new ECProductCardUIModule(this.a), new ECSimpleProductCardUIModule(this.a)});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECProductCardItemUIModule(C0OHC params) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(UtilityKotlinExtentionsKt.LIZJ(112), UtilityKotlinExtentionsKt.LIZJ(112)));
        return frameLayout;
    }
}
