package com.bytedance.android.livesdk.message;

import X.C07WH;
import X.C21248617yr;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge;
import com.bytedance.android.livesdk.message.ILinkerInviteContent;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkerInviteContentExtensionImpl extends ModelExtensionBase<ILinkerInviteContentBridge, ILinkerInviteContent> implements ILinkerInviteContent, C07WH {
    public final IAnchorLinkUserBridge anchorLinkUser;
    public CachedModelProperty<IAnchorLinkUserBridge> anchorLinkUserDelegate;
    public final String battleAttachedInfoStr;
    public final String clientAttachedInfoStr;
    public final long fromUserId;
    public final String secFromUserId;
    public final long waitSec;

    @Override // com.bytedance.android.livesdk.message.ILinkerInviteContent
    public IAnchorLinkUserBridge getAnchorLinkUser() {
        return this.anchorLinkUserDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.message.ILinkerInviteContent, com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge
    public final int getInviteSource() {
        return getFlexInstance().getInviteSource();
    }

    @Override // com.bytedance.android.livesdk.message.ILinkerInviteContent, com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge
    public final List<IAnchorLinkUserBridge> getInviteeFollowUsers() {
        return getFlexInstance().getInviteeFollowUsers();
    }

    @Override // com.bytedance.android.livesdk.message.ILinkerInviteContent, com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge
    public final List<IAnchorLinkUserBridge> getInviterUsers() {
        return getFlexInstance().getInviterUsers();
    }

    @Override // com.bytedance.android.livesdk.message.ILinkerInviteContent, com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge
    public final boolean getInviterWithAudience() {
        return getFlexInstance().getInviterWithAudience();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge
    public final String get_fromUid() {
        return getFlexInstance().get_fromUid();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge
    public final String get_secFromUid() {
        return getFlexInstance().get_secFromUid();
    }

    public ILinkerInviteContentExtensionImpl() {
        this((ILinkerInviteContentBridge) ((FlexModel) C21248617yr.LIZLLL(ILinkerInviteContentBridge.class)));
    }

    @Override // com.bytedance.android.livesdk.message.ILinkerInviteContent
    public String getBattleAttachedInfoStr() {
        FlexDataNode dataNode = getDataNode();
        ILinkerInviteContent.Companion.getClass();
        return (String) dataNode.get(ILinkerInviteContent.Companion.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.message.ILinkerInviteContent
    public String getClientAttachedInfoStr() {
        FlexDataNode dataNode = getDataNode();
        ILinkerInviteContent.Companion.getClass();
        return (String) dataNode.get(ILinkerInviteContent.Companion.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.message.ILinkerInviteContent
    public long getFromUserId() {
        FlexDataNode dataNode = getDataNode();
        ILinkerInviteContent.Companion.getClass();
        return ((Long) dataNode.get(ILinkerInviteContent.Companion.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.message.ILinkerInviteContent
    public String getSecFromUserId() {
        FlexDataNode dataNode = getDataNode();
        ILinkerInviteContent.Companion.getClass();
        return (String) dataNode.get(ILinkerInviteContent.Companion.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.message.ILinkerInviteContent
    public long getWaitSec() {
        FlexDataNode dataNode = getDataNode();
        ILinkerInviteContent.Companion.getClass();
        return ((Long) dataNode.get(ILinkerInviteContent.Companion.LJFF, 0L)).longValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILinkerInviteContentExtensionImpl(ILinkerInviteContentBridge flexInstance) {
        super(flexInstance);
        Intrinsics.checkNotNullParameter(flexInstance, "flexInstance");
        ILinkerInviteContent.Companion.getClass();
        this.anchorLinkUserDelegate = new CachedModelProperty<>(this.rootInternal.getDataNode(), ILinkerInviteContent.Companion.LJI, null);
    }
}
