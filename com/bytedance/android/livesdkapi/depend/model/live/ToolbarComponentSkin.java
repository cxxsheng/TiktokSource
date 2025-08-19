package com.bytedance.android.livesdkapi.depend.model.live;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.Map;

@ProtoMessage("webcast.data.ComponentSkin")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class ToolbarComponentSkin extends FlexModelBase<IToolbarComponentSkin> implements IToolbarComponentSkin {

    @SerializedName("general")
    public Map<String, IToolbarBizSkin> general;

    @SerializedName("landscape")
    public Map<String, IToolbarBizSkin> landscape;

    @SerializedName("vertical")
    public Map<String, IToolbarBizSkin> vertical;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentSkin
    public Map<String, IToolbarBizSkin> getGeneral() {
        return this.general;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentSkin
    public Map<String, IToolbarBizSkin> getLandscape() {
        return this.landscape;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentSkin
    public Map<String, IToolbarBizSkin> getVertical() {
        return this.vertical;
    }

    public ToolbarComponentSkin() {
        super(IToolbarComponentSkin.class);
        this.vertical = new HashMap();
        this.landscape = new HashMap();
        this.general = new HashMap();
    }
}
