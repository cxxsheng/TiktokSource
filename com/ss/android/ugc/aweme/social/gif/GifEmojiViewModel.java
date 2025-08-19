package com.ss.android.ugc.aweme.social.gif;

import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.comment.model.GifEmoji;

/* loaded from: classes32.dex */
public class GifEmojiViewModel extends JediViewModel<GifEmojiState> {
    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new GifEmojiState(new GifEmoji());
    }
}
