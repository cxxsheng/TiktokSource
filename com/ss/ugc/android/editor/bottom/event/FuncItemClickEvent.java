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
public final class FuncItemClickEvent extends BaseEditorViewModel {
    public final MutableLiveData<C724500SNh> mutableClickedItem;
    public final MutableLiveData<C724500SNh> mutableClickedLeafItem;

    @Override // com.ss.ugc.android.editor.base.viewmodel.BaseEditorViewModel, com.ss.ugc.android.editor.core.vm.BaseViewModel, X.C1566770qlU, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final LiveData<C724500SNh> getClickedItem() {
        return this.mutableClickedItem;
    }

    public final LiveData<C724500SNh> getClickedLeafItem() {
        return this.mutableClickedLeafItem;
    }

    public final void setClickedItem(C724500SNh item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.mutableClickedItem.setValue(item);
    }

    public final void setClickedLeafItem(C724500SNh item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.mutableClickedLeafItem.setValue(item);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FuncItemClickEvent(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.mutableClickedLeafItem = new MutableLiveData<>();
        this.mutableClickedItem = new MutableLiveData<>();
    }
}
