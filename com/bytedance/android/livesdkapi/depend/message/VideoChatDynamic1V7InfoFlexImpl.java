package com.bytedance.android.livesdkapi.depend.message;

import X.C07WH;
import X.C264710AIw;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class VideoChatDynamic1V7InfoFlexImpl extends FlexModelBase<VideoChatDynamic1V7Info> implements VideoChatDynamic1V7Info, C07WH {
    public long mixType;
    public long status;

    public VideoChatDynamic1V7InfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(VideoChatDynamic1V7Info.class));
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.VideoChatDynamic1V7Info
    public long getMixType() {
        FlexDataNode dataNode = getDataNode();
        VideoChatDynamic1V7Info.Companion.getClass();
        return ((Long) dataNode.get(C264710AIw.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.VideoChatDynamic1V7Info
    public long getStatus() {
        FlexDataNode dataNode = getDataNode();
        VideoChatDynamic1V7Info.Companion.getClass();
        return ((Long) dataNode.get(C264710AIw.LIZIZ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoChatDynamic1V7InfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        VideoChatDynamic1V7Info.Companion.getClass();
        dataNode.initWith(reader, C264710AIw.LIZLLL);
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.VideoChatDynamic1V7Info
    public void setMixType(long j) {
        FlexDataNode dataNode = getDataNode();
        VideoChatDynamic1V7Info.Companion.getClass();
        dataNode.set(C264710AIw.LIZJ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdkapi.depend.message.VideoChatDynamic1V7Info
    public void setStatus(long j) {
        FlexDataNode dataNode = getDataNode();
        VideoChatDynamic1V7Info.Companion.getClass();
        dataNode.set(C264710AIw.LIZIZ, Long.valueOf(j));
    }
}
