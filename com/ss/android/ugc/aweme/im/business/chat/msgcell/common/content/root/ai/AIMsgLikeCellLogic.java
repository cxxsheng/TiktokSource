package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai;

import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C1708980uSr;
import X.C577340Mdt;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.StreamRepository;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.AICommonServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMAbAIChatFoundationSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAbChatRoomCellInitInThreadFix;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS41S0010000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class AIMsgLikeCellLogic extends AbsCellLogic<AiMsgLikeState, AiMsgLikeCellUI> implements Observer<ChatRoomState> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty chatRoomStateService$delegate;
    public final ReadOnlyProperty formatCommonService$delegate;
    public final ReadOnlyProperty listLogic$delegate;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    private final ChatRoomStateServiceLogic getChatRoomStateService() {
        return (ChatRoomStateServiceLogic) this.chatRoomStateService$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final AICommonServiceLogic getFormatCommonService() {
        return (AICommonServiceLogic) this.formatCommonService$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final ListLogicApi getListLogic() {
        return (ListLogicApi) this.listLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final void updateState() {
        setState(new ALambdaS918S0100000_34(this, 579));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        if (ImAbChatRoomCellInitInThreadFix.LIZ()) {
            return;
        }
        updateState();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onCreate() {
        super.onCreate();
        ChatRoomStateServiceLogic chatRoomStateService = getChatRoomStateService();
        if (chatRoomStateService != null) {
            chatRoomStateService.LJIILLIIL(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onDestroy() {
        super.onDestroy();
        ChatRoomStateServiceLogic chatRoomStateService = getChatRoomStateService();
        if (chatRoomStateService != null) {
            chatRoomStateService.LJIJJLI(this);
        }
    }

    private final boolean isNormalChatRoomState() {
        ChatRoomStateServiceLogic chatRoomStateService = getChatRoomStateService();
        if (chatRoomStateService == null || !chatRoomStateService.LJIJI(ChatRoomState.NORMAL)) {
            return false;
        }
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AIMsgLikeCellLogic.class, "listLogic", "getListLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AIMsgLikeCellLogic.class, "chatRoomStateService", "getChatRoomStateService()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AIMsgLikeCellLogic.class, "formatCommonService", "getFormatCommonService()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/AICommonServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public void onWallpaperChange(boolean z) {
        super.onWallpaperChange(z);
        setState(new ALambdaS41S0010000_34(z, 15));
    }

    public final boolean showPublish(Message message) {
        AICommonServiceLogic formatCommonService = getFormatCommonService();
        if (formatCommonService == null || !formatCommonService.LJIILLIIL(message)) {
            return false;
        }
        return true;
    }

    private final boolean isUIStreaming(Message message) {
        if (message.getMsgType() != 155) {
            return false;
        }
        List<String> list = StreamRepository.LIZLLL;
        return StreamRepository.LIZLLL(message);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AIMsgLikeCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.listLogic$delegate = getInjectionAware().LJI(this, ListLogicApi.class, null);
        this.chatRoomStateService$delegate = getInjectionAware().LJI(this, ChatRoomStateServiceLogic.class, null);
        this.formatCommonService$delegate = getInjectionAware().LJI(this, AICommonServiceLogic.class, null);
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(ChatRoomState chatRoomState) {
        if (chatRoomState != ChatRoomState.MULTI_CHOOSE && chatRoomState != ChatRoomState.REPORT) {
            if (getCurrentMessage() != null) {
                setState(new ALambdaS918S0100000_34(this, 578));
                return;
            }
            return;
        }
        setState(AFLambdaS392S0000000_34.get$arr$(167));
    }

    public final boolean canShow(Message message) {
        int iIntValue;
        List<Message> adapterList;
        Message message2;
        ListLogicApi listLogic = getListLogic();
        String uuid = null;
        if (listLogic != null && (adapterList = listLogic.getAdapterList()) != null && (message2 = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) adapterList)) != null) {
            uuid = message2.getUuid();
        }
        boolean zAreEqual = Intrinsics.areEqual(uuid, message.getUuid());
        Integer numLJII = C1708980uSr.LJII(message);
        if (numLJII != null) {
            iIntValue = numLJII.intValue();
        } else {
            iIntValue = 2;
        }
        if (IMAbAIChatFoundationSetting.LIZJ().LJIIL() != 1 || !isNormalChatRoomState() || !C1708980uSr.LJIIIZ(message) || !zAreEqual || iIntValue != 2 || !C577340Mdt.LIZ(message) || !getCellInteract().LJJII() || isUIStreaming(message)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.syncUpdateEnqueued(i, visitor, payload);
        updateState();
    }
}
