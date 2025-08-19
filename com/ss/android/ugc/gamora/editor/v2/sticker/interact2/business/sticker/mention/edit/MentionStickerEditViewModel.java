package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.business.sticker.mention.edit;

import X.C693740R2z;
import X.C737040Sot;
import X.InterfaceC737020Sor;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sticker.data.MentionStruct;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class MentionStickerEditViewModel extends JediViewModel<MentionStickerEditState> implements InterfaceC737020Sor {
    public final MutableLiveData<C737040Sot> a = new MutableLiveData<>();
    public final MutableLiveData<User> b = new MutableLiveData<>();
    public StickerMobParams c;

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new MentionStickerEditState(new C693740R2z(), null);
    }

    @Override // X.InterfaceC737020Sor
    public final void YL0(C737040Sot c737040Sot, StickerMobParams stickerMobParams) {
        User user;
        setState(AFLambdaS373S0000000_17.get$arr$(337));
        this.a.setValue(c737040Sot);
        if (c737040Sot != null) {
            user = new User();
            MentionStruct content = c737040Sot.M.LIZIZ.getContent();
            String userId = content.getUserId();
            Intrinsics.checkNotNullExpressionValue(userId, "getUserId(...)");
            if (userId.length() == 0) {
                user.setNickname(content.getTextContent());
            } else {
                user.setUid(content.getUserId());
                user.setSecUid(content.getSecUid());
                user.setNickname(content.getUsername());
            }
        } else {
            user = null;
        }
        this.b.setValue(user);
        this.c = stickerMobParams;
        setState(AFLambdaS373S0000000_17.get$arr$(338));
    }
}
