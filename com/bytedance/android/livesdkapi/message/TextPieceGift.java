package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.live.base.model.message.ITextPieceGift;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class TextPieceGift extends FlexModelBase<ITextPieceGift> implements ITextPieceGift {

    @SerializedName("gift_id")
    public long giftId;

    @SerializedName("name_ref")
    public PatternRef nameRef;

    @Override // com.bytedance.android.live.base.model.message.ITextPieceGift
    public long getGiftId() {
        return this.giftId;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPieceGift
    public PatternRef getNameRef() {
        return this.nameRef;
    }

    public TextPieceGift() {
        super(ITextPieceGift.class);
    }

    public void setGiftId(long j) {
        this.giftId = j;
    }

    public void setNameRef(PatternRef patternRef) {
        this.nameRef = patternRef;
    }
}
