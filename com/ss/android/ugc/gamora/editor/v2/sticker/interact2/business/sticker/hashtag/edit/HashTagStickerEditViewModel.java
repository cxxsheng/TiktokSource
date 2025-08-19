package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.hashtag.edit;

import X.C693740R2z;
import X.InterfaceC737530Spg;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.hashtag.HashTagSticker;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;

/* loaded from: classes10.dex */
public final class HashTagStickerEditViewModel extends JediViewModel<HashTagStickerEditState> implements InterfaceC737530Spg {
    public final MutableLiveData<HashTagSticker> a = new MutableLiveData<>();
    public final MutableLiveData<HashtagStruct> b = new MutableLiveData<>();
    public StickerMobParams c;

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new HashTagStickerEditState(new C693740R2z(), null);
    }

    @Override // X.InterfaceC737530Spg
    public final void bk0(HashTagSticker hashTagSticker, StickerMobParams stickerMobParams) {
        setState(AFLambdaS373S0000000_17.get$arr$(331));
        this.a.setValue(hashTagSticker);
        this.c = stickerMobParams;
        setState(AFLambdaS373S0000000_17.get$arr$(332));
    }
}
