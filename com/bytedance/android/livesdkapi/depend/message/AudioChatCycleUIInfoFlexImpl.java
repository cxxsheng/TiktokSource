package com.bytedance.android.livesdkapi.depend.message;

import X.C07WH;
import X.C264690AIu;
import com.bytedance.android.livesdkapi.depend.message.AudioChatCycleUIInfo;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class AudioChatCycleUIInfoFlexImpl extends FlexModelBase<AudioChatCycleUIInfo> implements AudioChatCycleUIInfo, C07WH {
    public Map<Long, ? extends AudioChatCycleUIInfo.Info> uiInfo;
    public String upTimeMs;

    public AudioChatCycleUIInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(AudioChatCycleUIInfo.class));
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.AudioChatCycleUIInfo
    public Map<Long, AudioChatCycleUIInfo.Info> getUiInfo() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        AudioChatCycleUIInfo.Companion.getClass();
        return (Map) dataNode.get(C264690AIu.LIZIZ, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.AudioChatCycleUIInfo
    public String getUpTimeMs() {
        FlexDataNode dataNode = getDataNode();
        AudioChatCycleUIInfo.Companion.getClass();
        return (String) dataNode.get(C264690AIu.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.AudioChatCycleUIInfo
    public void setUiInfo(Map<Long, ? extends AudioChatCycleUIInfo.Info> map) {
        FlexDataNode dataNode = getDataNode();
        AudioChatCycleUIInfo.Companion.getClass();
        dataNode.set(C264690AIu.LIZIZ, map);
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.AudioChatCycleUIInfo
    public void setUpTimeMs(String str) {
        FlexDataNode dataNode = getDataNode();
        AudioChatCycleUIInfo.Companion.getClass();
        dataNode.set(C264690AIu.LIZJ, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioChatCycleUIInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        AudioChatCycleUIInfo.Companion.getClass();
        dataNode.initWith(reader, C264690AIu.LIZLLL);
    }
}
