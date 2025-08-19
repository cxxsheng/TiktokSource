package com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker;

import X.C1FCR;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class UploadPicStickerMessageModule extends ViewModel {
    public final Lazy a = LazyKt__LazyJVMKt.lazy((UploadPicStickerMessageModule$uploadPicStickerMessageData$2) new Function0<MutableLiveData<C1FCR>>() { // from class: com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.UploadPicStickerMessageModule$uploadPicStickerMessageData$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ MutableLiveData<C1FCR> invoke() {
            return new MutableLiveData<>();
        }
    });
    public final Lazy b = LazyKt__LazyJVMKt.lazy((UploadPicStickerMessageModule$showLoading$2) new Function0<MutableLiveData<Boolean>>() { // from class: com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.UploadPicStickerMessageModule$showLoading$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ MutableLiveData<Boolean> invoke() {
            MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
            mutableLiveData.postValue(Boolean.FALSE);
            return mutableLiveData;
        }
    });

    public final MutableLiveData<Boolean> Yk1() {
        return (MutableLiveData) this.b.getValue();
    }
}
