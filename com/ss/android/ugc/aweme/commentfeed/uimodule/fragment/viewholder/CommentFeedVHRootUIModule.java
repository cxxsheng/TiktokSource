package com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder;

import X.AbstractC1035510cwc;
import X.C01AR;
import X.C1035520cwd;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder.CommentFeedVHRootUIModule;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForPreviewEdit;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentFeedVHRootUIModule extends QUIModule {
    public final ViewGroup a;
    public final CommentFeedFragment b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CommentFeedVHRootUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final CommentFeedFragment commentFeedFragment = this.b;
        return new AbstractC1035510cwc(commentFeedFragment) { // from class: X.0cxG
            @Override // X.AbstractC1035870cxC
            public final boolean Y() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onUnBind() {
                this.e = null;
            }

            @Override // X.AbstractC1035870cxC
            public final Class<? extends QUIModule> U() {
                return CommentFeedVHRootUIModule.class;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.tkq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        arrayList.add(new CommentFeedImageVHPlayerUIModule((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this.b));
        if (CommentFeatureSettingsForPreviewEdit.LIZ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id._0xn_res_0x7f0aaf31);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            arrayList.add(new CommentFeedVHTopUIModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this.b));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.b6o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        arrayList.add(new CommentFeedVHBottomUIModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, this.b));
        if (C01AR.LIZ) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.kwf);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            arrayList.add(new CommentFeedVHHunterUIModule((HunterContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, this.b));
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentFeedVHRootUIModule(ViewGroup rootView, CommentFeedFragment fragment, C1035520cwd context) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = rootView;
        this.b = fragment;
    }
}
