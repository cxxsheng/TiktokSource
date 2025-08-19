package com.ss.ugc.android.editor.bottom.event;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class CheckRootStateEvent extends BaseEditorViewModel {
    public final MutableLiveData<Boolean> mutableCheckEvent;

    @Override // com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel, com.ss.ugc.android.editor.core.vm.BaseViewModel, X.C1566770qlU, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final LiveData<Boolean> getCheckStateEvent() {
        return this.mutableCheckEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckRootStateEvent(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.mutableCheckEvent = new MutableLiveData<>();
    }

    public final void setCheckRootEvent(boolean z) {
        this.mutableCheckEvent.setValue(Boolean.valueOf(z));
    }
}
