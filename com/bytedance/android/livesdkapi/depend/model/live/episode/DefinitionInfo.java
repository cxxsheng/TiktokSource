package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class DefinitionInfo extends FlexModelBase<IDefinitionInfo> implements IDefinitionInfo {

    @SerializedName("key")
    public String key;

    @SerializedName("text")
    public String text;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IDefinitionInfo
    public String getKey() {
        return this.key;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IDefinitionInfo
    public String getText() {
        return this.text;
    }

    public DefinitionInfo() {
        super(IDefinitionInfo.class);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IDefinitionInfo
    public void setKey(String str) {
        this.key = str;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IDefinitionInfo
    public void setText(String str) {
        this.text = str;
    }
}
