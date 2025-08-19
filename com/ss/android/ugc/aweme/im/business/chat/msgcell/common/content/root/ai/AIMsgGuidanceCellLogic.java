package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai;

import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C1708980uSr;
import X.C1709040uSx;
import X.C1748690vUu;
import X.C577340Mdt;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.StreamRepository;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.AICommonServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMAbAIChatFoundationSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAbChatRoomCellInitInThreadFix;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS41S0010000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class AIMsgGuidanceCellLogic extends AbsCellLogic<AiMsgGuidanceState, AiMsgGuidanceCellUI> implements Observer<ChatRoomState> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty aiCommonServiceLogic$delegate;
    public final ReadOnlyProperty chatListApi$delegate;
    public final ReadOnlyProperty chatRoomStateService$delegate;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;

    @Override // androidx.lifecycle.Observer
    public void onChanged(ChatRoomState chatRoomState) {
    }

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onCreate() {
        super.onCreate();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    private final AICommonServiceLogic getAiCommonServiceLogic() {
        return (AICommonServiceLogic) this.aiCommonServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final ListLogicApi getChatListApi() {
        return (ListLogicApi) this.chatListApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final ChatRoomStateServiceLogic getChatRoomStateService() {
        return (ChatRoomStateServiceLogic) this.chatRoomStateService$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final void updateState() {
        setState(new ALambdaS918S0100000_34(this, 577));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        if (ImAbChatRoomCellInitInThreadFix.LIZ()) {
            return;
        }
        updateState();
    }

    private final boolean isNormalChatRoomState() {
        ChatRoomStateServiceLogic chatRoomStateService = getChatRoomStateService();
        if (chatRoomStateService == null || !chatRoomStateService.LJIJI(ChatRoomState.NORMAL)) {
            return false;
        }
        return true;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AIMsgGuidanceCellLogic.class, "chatListApi", "getChatListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AIMsgGuidanceCellLogic.class, "aiCommonServiceLogic", "getAiCommonServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/AICommonServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AIMsgGuidanceCellLogic.class, "chatRoomStateService", "getChatRoomStateService()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public void onWallpaperChange(boolean z) {
        super.onWallpaperChange(z);
        setState(new ALambdaS41S0010000_34(z, 14));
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
    public AIMsgGuidanceCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.chatListApi$delegate = getInjectionAware().LJI(this, ListLogicApi.class, null);
        this.aiCommonServiceLogic$delegate = getInjectionAware().LJI(this, AICommonServiceLogic.class, null);
        this.chatRoomStateService$delegate = getInjectionAware().LJI(this, ChatRoomStateServiceLogic.class, null);
    }

    public final boolean canShow(Message message) {
        String uuid;
        List<Message> adapterList;
        Message message2;
        if (IMAbAIChatFoundationSetting.LIZIZ() && C1709040uSx.LIZLLL(message)) {
            ListLogicApi chatListApi = getChatListApi();
            if (chatListApi != null && (adapterList = chatListApi.getAdapterList()) != null && (message2 = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) adapterList)) != null) {
                uuid = message2.getUuid();
            } else {
                uuid = null;
            }
            if (Intrinsics.areEqual(uuid, message.getUuid()) && CommonExtKt.LJJJJ(message) && C577340Mdt.LIZ(message) && getCellInteract().LJJII() && !isUIStreaming(message) && isNormalChatRoomState()) {
                return C1748690vUu.LIZIZ(C1708980uSr.LIZLLL(message));
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.syncUpdateEnqueued(i, visitor, payload);
        updateState();
    }
}
