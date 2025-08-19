package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C07WH;
import X.C2561309u4;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class LinkRoomFightReplyGuestInfoFlexImpl extends FlexModelBase<LinkRoomFightReplyGuestInfo> implements LinkRoomFightReplyGuestInfo, C07WH {
    public final boolean isLowClientVersion;
    public final boolean isNotSupportApp;
    public final boolean isSelected;
    public String openId;
    public long userId;

    public LinkRoomFightReplyGuestInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(LinkRoomFightReplyGuestInfo.class));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.LinkRoomFightReplyGuestInfo
    public String getOpenId() {
        FlexDataNode dataNode = getDataNode();
        LinkRoomFightReplyGuestInfo.Companion.getClass();
        return (String) dataNode.get(C2561309u4.LJFF, "");
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.LinkRoomFightReplyGuestInfo
    public long getUserId() {
        FlexDataNode dataNode = getDataNode();
        LinkRoomFightReplyGuestInfo.Companion.getClass();
        return ((Long) dataNode.get(C2561309u4.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.LinkRoomFightReplyGuestInfo
    public boolean isLowClientVersion() {
        FlexDataNode dataNode = getDataNode();
        LinkRoomFightReplyGuestInfo.Companion.getClass();
        return ((Boolean) dataNode.get(C2561309u4.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.LinkRoomFightReplyGuestInfo
    public boolean isNotSupportApp() {
        FlexDataNode dataNode = getDataNode();
        LinkRoomFightReplyGuestInfo.Companion.getClass();
        return ((Boolean) dataNode.get(C2561309u4.LIZJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.LinkRoomFightReplyGuestInfo
    public boolean isSelected() {
        FlexDataNode dataNode = getDataNode();
        LinkRoomFightReplyGuestInfo.Companion.getClass();
        return ((Boolean) dataNode.get(C2561309u4.LIZLLL, Boolean.FALSE)).booleanValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkRoomFightReplyGuestInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        LinkRoomFightReplyGuestInfo.Companion.getClass();
        dataNode.initWith(reader, C2561309u4.LJI);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.LinkRoomFightReplyGuestInfo
    public void setOpenId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        LinkRoomFightReplyGuestInfo.Companion.getClass();
        dataNode.set(C2561309u4.LJFF, value);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.LinkRoomFightReplyGuestInfo
    public void setUserId(long j) {
        FlexDataNode dataNode = getDataNode();
        LinkRoomFightReplyGuestInfo.Companion.getClass();
        dataNode.set(C2561309u4.LJ, Long.valueOf(j));
    }
}
