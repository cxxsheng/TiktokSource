package com.ss.ugc.android.editor.bottom.event;

import X.C724500SNh;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class BackClickEvent extends BaseEditorViewModel {
    public final MutableLiveData<C724500SNh> mutableBackClickEvent;

    @Override // com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel, com.ss.ugc.android.editor.core.vm.BaseViewModel, X.C1566770qlU, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final LiveData<C724500SNh> getBackClickedEvent() {
        return this.mutableBackClickEvent;
    }

    public final void setChanged(C724500SNh c724500SNh) {
        this.mutableBackClickEvent.setValue(c724500SNh);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackClickEvent(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.mutableBackClickEvent = new MutableLiveData<>();
    }
}
