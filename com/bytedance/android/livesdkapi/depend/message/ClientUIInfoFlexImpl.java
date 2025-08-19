package com.bytedance.android.livesdkapi.depend.message;

import X.C07WH;
import X.C264680AIt;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ClientUIInfoFlexImpl extends FlexModelBase<ClientUIInfo> implements ClientUIInfo, C07WH {
    public AudioChatCycleUIInfo audioChatCycle;
    public NullableCachedModelProperty<AudioChatCycleUIInfo> audioChatCycleDelegate;
    public CrossRoomLinkmicUIInfo crossRoomLinkmic;
    public NullableCachedModelProperty<CrossRoomLinkmicUIInfo> crossRoomLinkmicDelegate;
    public RealTimeChorusUIInfo realTimeChorusInfo;
    public NullableCachedModelProperty<RealTimeChorusUIInfo> realTimeChorusInfoDelegate;
    public List<Integer> uiFeatureList;
    public UITranslation uiTranslation;
    public NullableCachedModelProperty<UITranslation> uiTranslationDelegate;
    public VideoChatDynamic1V7Info videoChatDynamic1V7Info;
    public NullableCachedModelProperty<VideoChatDynamic1V7Info> videoChatDynamic1V7InfoDelegate;

    @Override // com.bytedance.android.livesdkapi.depend.message.ClientUIInfo
    public AudioChatCycleUIInfo getAudioChatCycle() {
        return this.audioChatCycleDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.ClientUIInfo
    public CrossRoomLinkmicUIInfo getCrossRoomLinkmic() {
        return this.crossRoomLinkmicDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.ClientUIInfo
    public RealTimeChorusUIInfo getRealTimeChorusInfo() {
        return this.realTimeChorusInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.ClientUIInfo
    public UITranslation getUiTranslation() {
        return this.uiTranslationDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.ClientUIInfo
    public VideoChatDynamic1V7Info getVideoChatDynamic1V7Info() {
        return this.videoChatDynamic1V7InfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.ClientUIInfo
    public void setAudioChatCycle(AudioChatCycleUIInfo audioChatCycleUIInfo) {
        this.audioChatCycleDelegate.setValue(audioChatCycleUIInfo);
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.ClientUIInfo
    public void setCrossRoomLinkmic(CrossRoomLinkmicUIInfo crossRoomLinkmicUIInfo) {
        this.crossRoomLinkmicDelegate.setValue(crossRoomLinkmicUIInfo);
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.ClientUIInfo
    public void setRealTimeChorusInfo(RealTimeChorusUIInfo realTimeChorusUIInfo) {
        this.realTimeChorusInfoDelegate.setValue(realTimeChorusUIInfo);
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.ClientUIInfo
    public void setUiTranslation(UITranslation uITranslation) {
        this.uiTranslationDelegate.setValue(uITranslation);
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.ClientUIInfo
    public void setVideoChatDynamic1V7Info(VideoChatDynamic1V7Info videoChatDynamic1V7Info) {
        this.videoChatDynamic1V7InfoDelegate.setValue(videoChatDynamic1V7Info);
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.ClientUIInfo
    public List<Integer> getUiFeatureList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ClientUIInfo.Companion.getClass();
        List<Integer> list = (List) dataNode.get(C264680AIt.LIZJ, arrayList);
        if (list == null) {
            return null;
        }
        return list;
    }

    public ClientUIInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ClientUIInfo.class));
        ClientUIInfo.Companion.getClass();
        this.uiTranslationDelegate = new NullableCachedModelProperty<>(getDataNode(), C264680AIt.LIZIZ, null);
        this.audioChatCycleDelegate = new NullableCachedModelProperty<>(getDataNode(), C264680AIt.LIZLLL, null);
        this.realTimeChorusInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C264680AIt.LJ, null);
        this.videoChatDynamic1V7InfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C264680AIt.LJFF, null);
        this.crossRoomLinkmicDelegate = new NullableCachedModelProperty<>(getDataNode(), C264680AIt.LJI, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.ClientUIInfo
    public void setUiFeatureList(List<Integer> list) {
        if (list == null) {
            list = null;
        }
        FlexDataNode dataNode = getDataNode();
        ClientUIInfo.Companion.getClass();
        dataNode.set(C264680AIt.LIZJ, list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ClientUIInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ClientUIInfo.Companion.getClass();
        this.uiTranslationDelegate = new NullableCachedModelProperty<>(getDataNode(), C264680AIt.LIZIZ, null);
        this.audioChatCycleDelegate = new NullableCachedModelProperty<>(getDataNode(), C264680AIt.LIZLLL, null);
        this.realTimeChorusInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C264680AIt.LJ, null);
        this.videoChatDynamic1V7InfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C264680AIt.LJFF, null);
        this.crossRoomLinkmicDelegate = new NullableCachedModelProperty<>(getDataNode(), C264680AIt.LJI, null);
        getDataNode().initWith(reader, C264680AIt.LJII);
    }
}
