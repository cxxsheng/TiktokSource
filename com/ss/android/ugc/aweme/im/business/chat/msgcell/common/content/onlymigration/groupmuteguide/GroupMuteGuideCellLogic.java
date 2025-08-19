package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupmuteguide;

import X.C0MTI;
import X.C1704980uMP;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes6.dex */
public final class GroupMuteGuideCellLogic extends AbsCellLogic<GroupMuteGuideState, GroupMuteGuideCellUI> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final C1704980uMP<C0MTI> param;
    public final ReadOnlyProperty roomStateServiceLogic$delegate;

    public final C1704980uMP<C0MTI> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        setState(new ALambdaS897S0100000_13(this, 265));
    }

    public final ChatRoomStateServiceLogic getRoomStateServiceLogic() {
        return (ChatRoomStateServiceLogic) this.roomStateServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MTI getSplitData() {
        return (C0MTI) this.param.LIZIZ;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupMuteGuideCellLogic.class, "roomStateServiceLogic", "getRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupMuteGuideCellLogic(C1704980uMP<C0MTI> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.roomStateServiceLogic$delegate = getInjectionAware().LJIIIZ(this, ChatRoomStateServiceLogic.class, null);
    }
}
