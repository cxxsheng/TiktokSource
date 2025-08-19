package com.ss.android.ugc.aweme.shortvideo.edit;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;

/* loaded from: classes9.dex */
public final class AiMusicUriFrameViewModel extends JediViewModel<AiMusicUriFrameState> {
    public final MutableLiveData<String> a = new MutableLiveData<>();

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new AiMusicUriFrameState("");
    }
}
