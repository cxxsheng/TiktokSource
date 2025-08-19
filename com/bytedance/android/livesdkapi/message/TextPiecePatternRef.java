package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.live.base.model.message.ITextPiecePatternRef;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class TextPiecePatternRef extends FlexModelBase<ITextPiecePatternRef> implements ITextPiecePatternRef {

    @SerializedName("default_pattern")
    public String defaultPattern;

    @SerializedName("key")
    public String key;

    @Override // com.bytedance.android.live.base.model.message.ITextPiecePatternRef
    public String getDefaultPattern() {
        return this.defaultPattern;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiecePatternRef
    public String getKey() {
        return this.key;
    }

    public TextPiecePatternRef() {
        super(ITextPiecePatternRef.class);
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiecePatternRef
    public void setDefaultPattern(String str) {
        this.defaultPattern = str;
    }

    @Override // com.bytedance.android.live.base.model.message.ITextPiecePatternRef
    public void setKey(String str) {
        this.key = str;
    }
}
