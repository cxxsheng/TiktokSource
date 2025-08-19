package com.ss.android.ugc.aweme.sticker.text;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.BaseJediViewModel;
import com.bytedance.jedi.arch.State;
import kotlin.jvm.internal.ALambdaS27S0010000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class StoryTextStickerViewModel extends BaseJediViewModel<StoryTextStickerViewState> {
    public MutableLiveData<Boolean> a;

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new StoryTextStickerViewState(false);
    }

    public final void cl1(boolean z) {
        setState(new ALambdaS27S0010000_17(z, 5));
        MutableLiveData<Boolean> mutableLiveData = this.a;
        if (mutableLiveData != null && !Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.valueOf(z))) {
            mutableLiveData.setValue(Boolean.valueOf(z));
        }
    }
}
