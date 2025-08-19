package com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder;

import X.AbstractC1035510cwc;
import X.C1035520cwd;
import X.C1035830cx8;
import X.C1035940cxJ;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.commentfeed.uimodule.fragment.viewholder.CommentFeedVHTopUIModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentFeedVHTopUIModule extends QUIModule {
    public final View a;
    public final CommentFeedFragment b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "CommentFeedVHTopUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final CommentFeedFragment commentFeedFragment = this.b;
        return new AbstractC1035510cwc(commentFeedFragment) { // from class: X.0cxH
            @Override // X.AbstractC1035870cxC
            public final boolean Y() {
                return true;
            }

            @Override // X.AbstractC1035870cxC
            public final Class<? extends QUIModule> U() {
                return CommentFeedVHTopUIModule.class;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(commentFeedFragment);
                Intrinsics.checkNotNullParameter(commentFeedFragment, "fragment");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.o9r);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return CollectionsKt__CollectionsKt.mutableListOf(new CommentFeedVHLivePhotoLabelUIModule(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this.b));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        C1035520cwd c1035520cwd;
        C1035830cx8 c1035830cx8;
        String str = null;
        if ((qModel instanceof C1035520cwd) && (c1035520cwd = (C1035520cwd) qModel) != null && (c1035830cx8 = c1035520cwd.c) != null) {
            str = c1035830cx8.LIZJ;
        }
        if (Intrinsics.areEqual(str, "preview_image_comment") && C1035940cxJ.LIZ(qModel)) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentFeedVHTopUIModule(View topContainer, CommentFeedFragment fragment) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(topContainer, "topContainer");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = topContainer;
        this.b = fragment;
    }
}
