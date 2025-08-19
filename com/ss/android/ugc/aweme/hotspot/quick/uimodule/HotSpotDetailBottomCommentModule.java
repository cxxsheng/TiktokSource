package com.ss.android.ugc.aweme.hotspot.quick.uimodule;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.hotspot.quick.presenter.HotSpotDetailBottomCommentPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HotSpotDetailBottomCommentModule extends QUIModule {
    public final ViewGroup a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "HotSpotDetailBottomCommentModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new HotSpotDetailBottomCommentPresenter();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotDetailBottomCommentModule(ViewGroup itemView) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}
