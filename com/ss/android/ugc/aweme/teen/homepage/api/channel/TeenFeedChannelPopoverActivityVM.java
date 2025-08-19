package com.ss.android.ugc.aweme.teen.homepage.api.channel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

/* loaded from: classes45.dex */
public final class TeenFeedChannelPopoverActivityVM extends ViewModel {
    public final MutableLiveData<Boolean> a = new MutableLiveData<>();
    public final MutableLiveData<Boolean> b = new MutableLiveData<>();

    public final MutableLiveData<Boolean> getOnShowPopover() {
        return this.b;
    }

    public final MutableLiveData<Boolean> getShowPopoverAction() {
        return this.a;
    }

    public final void dismiss() {
        this.a.setValue(Boolean.FALSE);
    }

    public final void onShow() {
        this.b.setValue(Boolean.TRUE);
    }

    public final void show() {
        this.a.setValue(Boolean.TRUE);
    }
}
