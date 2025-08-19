package com.ss.android.ugc.aweme.share.viewmodel;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class SingletonPanelStateViewModelFactory extends ViewModelProvider.NewInstanceFactory {
    public FeedPanelStateViewModel model;

    public final FeedPanelStateViewModel getModel$legacy_release() {
        return this.model;
    }

    public final void setModel$legacy_release(FeedPanelStateViewModel feedPanelStateViewModel) {
        this.model = feedPanelStateViewModel;
    }

    @Override // androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
    public <T extends ViewModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (Intrinsics.areEqual(FeedPanelStateViewModel.class, modelClass)) {
            if (this.model == null) {
                this.model = (FeedPanelStateViewModel) super.create(modelClass);
            }
            FeedPanelStateViewModel feedPanelStateViewModel = this.model;
            Intrinsics.checkNotNull(feedPanelStateViewModel, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.share.viewmodel.SingletonPanelStateViewModelFactory.create");
            return feedPanelStateViewModel;
        }
        return (T) super.create(modelClass);
    }
}
