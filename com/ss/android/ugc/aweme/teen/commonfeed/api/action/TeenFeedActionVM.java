package com.ss.android.ugc.aweme.teen.commonfeed.api.action;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TeenFeedActionVM extends ViewModel {
    public final MutableLiveData<TeenFeedInteraction> a = new MutableLiveData<>();
    public final MutableLiveData<Float> b = new MutableLiveData<>();

    public final MutableLiveData<TeenFeedInteraction> getAction() {
        return this.a;
    }

    public final void sendAction(TeenFeedInteraction newAction) {
        Intrinsics.checkNotNullParameter(newAction, "newAction");
        this.a.setValue(newAction);
    }
}
