package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.message.model.RoomRankMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class RoomRankMessage_IRoomRankFlexImpl extends FlexModelBase<RoomRankMessage.IRoomRank> implements RoomRankMessage.IRoomRank, C07WH {
    public boolean profileHidden;
    public String scoreStr;
    public IBaseUser user;
    public NullableCachedModelProperty<IBaseUser> userDelegate;

    @Override // com.bytedance.android.livesdk.message.model.RoomRankMessage.IRoomRank
    public IBaseUser getUser() {
        return this.userDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomRankMessage.IRoomRank
    public void setUser(IBaseUser iBaseUser) {
        this.userDelegate.setValue(iBaseUser);
    }

    public RoomRankMessage_IRoomRankFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(RoomRankMessage.IRoomRank.class));
        RoomRankMessage.IRoomRank.Companion.getClass();
        this.userDelegate = new NullableCachedModelProperty<>(getDataNode(), RoomRankMessage.IRoomRank.Companion.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomRankMessage.IRoomRank
    public boolean getProfileHidden() {
        FlexDataNode dataNode = getDataNode();
        RoomRankMessage.IRoomRank.Companion.getClass();
        return ((Boolean) dataNode.get(RoomRankMessage.IRoomRank.Companion.LIZLLL, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomRankMessage.IRoomRank
    public String getScoreStr() {
        FlexDataNode dataNode = getDataNode();
        RoomRankMessage.IRoomRank.Companion.getClass();
        return (String) dataNode.get(RoomRankMessage.IRoomRank.Companion.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomRankMessage.IRoomRank
    public void setScoreStr(String str) {
        FlexDataNode dataNode = getDataNode();
        RoomRankMessage.IRoomRank.Companion.getClass();
        dataNode.set(RoomRankMessage.IRoomRank.Companion.LIZJ, str);
    }

    @Override // com.bytedance.android.livesdk.message.model.RoomRankMessage.IRoomRank
    public void setProfileHidden(boolean z) {
        FlexDataNode dataNode = getDataNode();
        RoomRankMessage.IRoomRank.Companion.getClass();
        dataNode.set(RoomRankMessage.IRoomRank.Companion.LIZLLL, Boolean.valueOf(z));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomRankMessage_IRoomRankFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        RoomRankMessage.IRoomRank.Companion.getClass();
        this.userDelegate = new NullableCachedModelProperty<>(getDataNode(), RoomRankMessage.IRoomRank.Companion.LIZIZ, null);
        getDataNode().initWith(reader, RoomRankMessage.IRoomRank.Companion.LJ);
    }
}
