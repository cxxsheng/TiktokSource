package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.live.base.model.message.ITextPieceHeart;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class TextPieceHeart extends FlexModelBase<ITextPieceHeart> implements ITextPieceHeart {

    @SerializedName("color")
    public String color;

    @Override // com.bytedance.android.live.base.model.message.ITextPieceHeart
    public String getColor() {
        return this.color;
    }

    public TextPieceHeart() {
        super(ITextPieceHeart.class);
    }

    public void setColor(String str) {
        this.color = str;
    }
}
