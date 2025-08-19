package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.live.base.model.message.IPatternRef;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class PatternRef extends FlexModelBase<IPatternRef> implements IPatternRef {

    @SerializedName("default_pattern")
    public String defaultPattern;

    @SerializedName("key")
    public String key;

    @Override // com.bytedance.android.live.base.model.message.IPatternRef
    public String getDefaultPattern() {
        return this.defaultPattern;
    }

    @Override // com.bytedance.android.live.base.model.message.IPatternRef
    public String getKey() {
        return this.key;
    }

    public PatternRef() {
        super(IPatternRef.class);
    }

    public void setDefaultPattern(String str) {
        this.defaultPattern = str;
    }

    public void setKey(String str) {
        this.key = str;
    }
}
