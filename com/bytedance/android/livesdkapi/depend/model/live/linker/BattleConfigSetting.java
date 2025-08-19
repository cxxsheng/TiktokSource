package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.livesdk.link.model.bridge.IBattleConfigSettingBridge;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@ProtoMessage("webcast.data.BattleConfigSetting")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class BattleConfigSetting extends FlexModelBase<IBattleConfigSettingBridge> implements IBattleConfigSettingBridge {
    public BattleConfigSetting() {
        super(IBattleConfigSettingBridge.class);
    }
}
