package com.bytedance.android.livesdkapi.depend.message;

import X.C07WH;
import X.C264700AIv;
import com.bytedance.android.livesdkapi.depend.message.AudioChatCycleUIInfo;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class AudioChatCycleUIInfo_InfoFlexImpl extends FlexModelBase<AudioChatCycleUIInfo.Info> implements AudioChatCycleUIInfo.Info, C07WH {
    public float headerRatio;
    public long track;

    public AudioChatCycleUIInfo_InfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(AudioChatCycleUIInfo.Info.class));
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.AudioChatCycleUIInfo.Info
    public float getHeaderRatio() {
        FlexDataNode dataNode = getDataNode();
        AudioChatCycleUIInfo.Info.Companion.getClass();
        return ((Float) dataNode.get(C264700AIv.LIZJ, Float.valueOf(0.0f))).floatValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.AudioChatCycleUIInfo.Info
    public long getTrack() {
        FlexDataNode dataNode = getDataNode();
        AudioChatCycleUIInfo.Info.Companion.getClass();
        return ((Long) dataNode.get(C264700AIv.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudioChatCycleUIInfo_InfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        AudioChatCycleUIInfo.Info.Companion.getClass();
        dataNode.initWith(reader, C264700AIv.LIZLLL);
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.AudioChatCycleUIInfo.Info
    public void setHeaderRatio(float f) {
        FlexDataNode dataNode = getDataNode();
        AudioChatCycleUIInfo.Info.Companion.getClass();
        dataNode.set(C264700AIv.LIZJ, Float.valueOf(f));
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.AudioChatCycleUIInfo.Info
    public void setTrack(long j) {
        FlexDataNode dataNode = getDataNode();
        AudioChatCycleUIInfo.Info.Companion.getClass();
        dataNode.set(C264700AIv.LIZIZ, Long.valueOf(j));
    }
}
