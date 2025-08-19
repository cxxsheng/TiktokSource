package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.InterfaceC581000Mjn;
import Y.AObjectS151S0100000_13;
import android.content.Context;
import androidx.lifecycle.LiveData;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS13S0010000_2;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes6.dex */
public final class MsgSelectBoxCellLogic extends AbsCellLogic<MsgSelectBoxState, MsgSelectBoxCellUI> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final Observer<ChatRoomState> chatRoomStateObserver;
    public final int mMargin;
    public final Lazy multiMsgCompatible$delegate;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public final ReadOnlyProperty roomStateServiceLogic$delegate;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    private final ChatRoomStateServiceLogic getRoomStateServiceLogic() {
        return (ChatRoomStateServiceLogic) this.roomStateServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final InterfaceC581000Mjn getMultiMsgCompatible() {
        return (InterfaceC581000Mjn) this.multiMsgCompatible$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onCreate() {
        super.onCreate();
        ChatRoomStateServiceLogic roomStateServiceLogic = getRoomStateServiceLogic();
        if (roomStateServiceLogic != null) {
            roomStateServiceLogic.LJIILLIIL(this.chatRoomStateObserver);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MsgSelectBoxCellLogic.class, "roomStateServiceLogic", "getRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    private final boolean canShowSelectedUI() {
        ChatRoomStateServiceLogic roomStateServiceLogic = getRoomStateServiceLogic();
        if (roomStateServiceLogic != null && roomStateServiceLogic.LJIJI(ChatRoomState.NORMAL)) {
            return false;
        }
        ChatRoomStateServiceLogic roomStateServiceLogic2 = getRoomStateServiceLogic();
        if (roomStateServiceLogic2 != null && roomStateServiceLogic2.LJIJI(ChatRoomState.MULTI_CHOOSE)) {
            return getCellInteract().LJJIIJZLJL();
        }
        ChatRoomStateServiceLogic roomStateServiceLogic3 = getRoomStateServiceLogic();
        if (roomStateServiceLogic3 != null && roomStateServiceLogic3.LJIJI(ChatRoomState.REPORT)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void asyncUpdateState() {
        /*
            r4 = this;
            X.0Mjn r0 = r4.getMultiMsgCompatible()
            r3 = 0
            if (r0 == 0) goto L5a
            androidx.lifecycle.LiveData r0 = r0.getSelectedData()
            if (r0 == 0) goto L5a
            java.lang.Object r1 = r0.getValue()
            java.util.Set r1 = (java.util.Set) r1
            if (r1 == 0) goto L5a
            com.bytedance.im.core.model.Message r0 = r4.getCurrentMessage()
            boolean r0 = r1.contains(r0)
            r2 = 1
            if (r0 != r2) goto L5a
        L20:
            boolean r0 = r4.canShowSelectedUI()
            if (r0 == 0) goto L4e
            com.bytedance.im.core.model.Message r0 = r4.getCurrentMessage()
            boolean r0 = X.C1731290v2q.LJIIL(r0)
            if (r0 != 0) goto L4e
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract r1 = r4.getCellInteract()
            com.bytedance.im.core.model.Message r0 = r4.getCurrentMessage()
            boolean r0 = r1.LJJJJL(r0)
            if (r0 == 0) goto L4e
            com.bytedance.im.core.model.Message r0 = r4.getCurrentMessage()
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt.LJIIIIZZ(r0)
            if (r0 == 0) goto L5c
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.ImThreadSetting.LIZ()
            if (r0 == 0) goto L5c
        L4e:
            r0 = 130(0x82, float:1.82E-43)
            kotlin.jvm.internal.AFLambdaS354S0000000_2 r0 = kotlin.jvm.internal.AFLambdaS354S0000000_2.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS354S0000000_2 r0 = (kotlin.jvm.internal.AFLambdaS354S0000000_2) r0
            r4.setState(r0)
            return
        L5a:
            r2 = 0
            goto L20
        L5c:
            com.bytedance.im.core.model.Message r0 = r4.getCurrentMessage()
            int r1 = r0.getConversationType()
            int r0 = com.bytedance.im.core.client.IMEnum.ConversationType.GROUP_CHAT
            if (r1 != r0) goto L70
            boolean r0 = r4.isSelfMessage()
            if (r0 != 0) goto L70
            int r3 = r4.mMargin
        L70:
            com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.MsgSelectBoxCellLogic$asyncUpdateState$2 r0 = new com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.MsgSelectBoxCellLogic$asyncUpdateState$2
            r0.<init>()
            r4.setState(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.MsgSelectBoxCellLogic.asyncUpdateState():void");
    }

    public final void onChatRoomStateChange(ChatRoomState chatRoomState) {
        Intrinsics.checkNotNullParameter(chatRoomState, "chatRoomState");
        asyncUpdateState();
    }

    public final void changeCheckState(boolean z) {
        InterfaceC581000Mjn multiMsgCompatible = getMultiMsgCompatible();
        if (multiMsgCompatible != null) {
            multiMsgCompatible.handleMsgSelected(z, getCurrentMessage());
        }
        setState(new ALambdaS13S0010000_2(z, 2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MsgSelectBoxCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.multiMsgCompatible$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 313));
        this.roomStateServiceLogic$delegate = getInjectionAware().LJI(this, ChatRoomStateServiceLogic.class, null);
        this.mMargin = (int) UIUtils.dip2Px((Context) getInjectionAware().LIZ(Context.class, null), 8.0f);
        this.chatRoomStateObserver = new AObjectS151S0100000_13(this, 56);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        LiveData<Set<Message>> selectedData;
        Set<Message> value;
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.syncUpdateEnqueued(i, visitor, payload);
        InterfaceC581000Mjn multiMsgCompatible = getMultiMsgCompatible();
        boolean z = false;
        if (multiMsgCompatible != null && (selectedData = multiMsgCompatible.getSelectedData()) != null && (value = selectedData.getValue()) != null && value.contains(getCurrentMessage())) {
            z = true;
        }
        setState(new ALambdaS13S0010000_2(z, 3));
    }
}
