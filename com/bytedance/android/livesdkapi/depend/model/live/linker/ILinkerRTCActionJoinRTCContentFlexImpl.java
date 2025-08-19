package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C07WH;
import X.C0ACZ;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkerRTCActionJoinRTCContentFlexImpl extends FlexModelBase<ILinkerRTCActionJoinRTCContent> implements ILinkerRTCActionJoinRTCContent, C07WH {
    public boolean canJoinRtcAdvance;
    public String linkMicIdString;
    public String liveCoreExtInfo;
    public String rtcExtInfo;

    public ILinkerRTCActionJoinRTCContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkerRTCActionJoinRTCContent.class));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerRTCActionJoinRTCContent
    public boolean getCanJoinRtcAdvance() {
        FlexDataNode dataNode = getDataNode();
        ILinkerRTCActionJoinRTCContent.Companion.getClass();
        return ((Boolean) dataNode.get(C0ACZ.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerRTCActionJoinRTCContent
    public String getLinkMicIdString() {
        FlexDataNode dataNode = getDataNode();
        ILinkerRTCActionJoinRTCContent.Companion.getClass();
        return (String) dataNode.get(C0ACZ.LJ, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerRTCActionJoinRTCContent
    public String getLiveCoreExtInfo() {
        FlexDataNode dataNode = getDataNode();
        ILinkerRTCActionJoinRTCContent.Companion.getClass();
        return (String) dataNode.get(C0ACZ.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerRTCActionJoinRTCContent
    public String getRtcExtInfo() {
        FlexDataNode dataNode = getDataNode();
        ILinkerRTCActionJoinRTCContent.Companion.getClass();
        return (String) dataNode.get(C0ACZ.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerRTCActionJoinRTCContent
    public void setLinkMicIdString(String str) {
        FlexDataNode dataNode = getDataNode();
        ILinkerRTCActionJoinRTCContent.Companion.getClass();
        dataNode.set(C0ACZ.LJ, str);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerRTCActionJoinRTCContent
    public void setLiveCoreExtInfo(String str) {
        FlexDataNode dataNode = getDataNode();
        ILinkerRTCActionJoinRTCContent.Companion.getClass();
        dataNode.set(C0ACZ.LIZLLL, str);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerRTCActionJoinRTCContent
    public void setRtcExtInfo(String str) {
        FlexDataNode dataNode = getDataNode();
        ILinkerRTCActionJoinRTCContent.Companion.getClass();
        dataNode.set(C0ACZ.LIZJ, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkerRTCActionJoinRTCContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILinkerRTCActionJoinRTCContent.Companion.getClass();
        dataNode.initWith(reader, C0ACZ.LJFF);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerRTCActionJoinRTCContent
    public void setCanJoinRtcAdvance(boolean z) {
        FlexDataNode dataNode = getDataNode();
        ILinkerRTCActionJoinRTCContent.Companion.getClass();
        dataNode.set(C0ACZ.LIZIZ, Boolean.valueOf(z));
    }
}
