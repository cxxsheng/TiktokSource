package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains;

import X.C1704980uMP;
import X.C1723990ur4;
import X.C571860MOf;
import Y.AObjectS171S0100000_34;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains.BaseGroupChainsJoinCellUI;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupChainsServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsContent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS41S0010000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public abstract class BaseGroupChainsJoinCellLogic<H extends BaseGroupChainsJoinCellUI> extends AbsCellLogic<GroupChainsJoinState, H> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final Observer<ChatRoomState> chatRoomStateObserver;
    public final Function1<Unit, Unit> clickListener;
    public final ReadOnlyProperty groupChainsServiceLogic$delegate;
    public final C1704980uMP<C571860MOf> param;
    public final ReadOnlyProperty roomStateServiceLogic$delegate;
    public final C571860MOf splitData;

    public abstract boolean isSender();

    public final C1704980uMP<C571860MOf> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C571860MOf getSplitData() {
        return this.splitData;
    }

    private final ChatRoomStateServiceLogic getRoomStateServiceLogic() {
        return (ChatRoomStateServiceLogic) this.roomStateServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        super.asyncUpdateState();
        setState(new ALambdaS918S0100000_34(this, 593));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final GroupChainsContent getContent() {
        return (GroupChainsContent) getSplitData().LIZIZ;
    }

    public final GroupChainsServiceLogic getGroupChainsServiceLogic() {
        return (GroupChainsServiceLogic) this.groupChainsServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onCreate() {
        super.onCreate();
        ChatRoomStateServiceLogic roomStateServiceLogic = getRoomStateServiceLogic();
        if (roomStateServiceLogic != null) {
            roomStateServiceLogic.LJIILLIIL(this.chatRoomStateObserver);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onDestroy() {
        super.onDestroy();
        ChatRoomStateServiceLogic roomStateServiceLogic = getRoomStateServiceLogic();
        if (roomStateServiceLogic != null) {
            roomStateServiceLogic.LJIJJLI(this.chatRoomStateObserver);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(BaseGroupChainsJoinCellLogic.class, "roomStateServiceLogic", "getRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(BaseGroupChainsJoinCellLogic.class, "groupChainsServiceLogic", "getGroupChainsServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupChainsServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final boolean checkShow() {
        GroupChainsServiceLogic groupChainsServiceLogic;
        ChatRoomStateServiceLogic roomStateServiceLogic;
        if (isSender() != getCurrentMessage().isSelf() || (groupChainsServiceLogic = getGroupChainsServiceLogic()) == null || !groupChainsServiceLogic.LJIILLIIL(getContent()) || (roomStateServiceLogic = getRoomStateServiceLogic()) == null || !roomStateServiceLogic.LJIJI(ChatRoomState.NORMAL)) {
            return false;
        }
        return true;
    }

    public final void reportJoinShow() {
        String uuid;
        GroupChainsServiceLogic groupChainsServiceLogic = getGroupChainsServiceLogic();
        if (groupChainsServiceLogic != null) {
            GroupChainsContent content = getContent();
            Message currentMessage = getCurrentMessage();
            if (currentMessage != null && (uuid = currentMessage.getUuid()) != null && uuid.length() != 0 && !groupChainsServiceLogic.i.contains(uuid)) {
                groupChainsServiceLogic.i.add(uuid);
                C1723990ur4.LIZJ(false, groupChainsServiceLogic.c, content);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public void onWallpaperChange(boolean z) {
        super.onWallpaperChange(z);
        setState(new ALambdaS41S0010000_34(z, 19));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseGroupChainsJoinCellLogic(C1704980uMP<C571860MOf> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.roomStateServiceLogic$delegate = getInjectionAware().LJI(this, ChatRoomStateServiceLogic.class, null);
        this.groupChainsServiceLogic$delegate = getInjectionAware().LJI(this, GroupChainsServiceLogic.class, null);
        this.chatRoomStateObserver = new AObjectS171S0100000_34(this, 72);
        this.splitData = (C571860MOf) param.LIZIZ;
        this.clickListener = new ALambdaS918S0100000_34(this, 595);
    }
}
