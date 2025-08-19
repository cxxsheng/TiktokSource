package com.ss.android.ugc.aweme.sticker.types;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class DiyPropUploadPicViewModel extends ViewModel {
    public final Lazy a = LazyKt__LazyJVMKt.lazy((DiyPropUploadPicViewModel$showLoading$2) new Function0<MutableLiveData<Boolean>>() { // from class: com.ss.android.ugc.aweme.sticker.types.DiyPropUploadPicViewModel$showLoading$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ MutableLiveData<Boolean> invoke() {
            MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
            mutableLiveData.postValue(Boolean.FALSE);
            return mutableLiveData;
        }
    });
}
