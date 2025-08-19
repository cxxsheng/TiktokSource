package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.ai;

import X.C0MXR;
import X.C0MXW;
import X.C1704980uMP;
import X.C1708980uSr;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.abtest.ImAiSugLoadingSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.StreamRepository;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.util.List;
import kotlin.jvm.internal.ALambdaS41S0010000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class AIMsgSugLoadingCellLogic extends AbsCellLogic<AiMsgSugLoadingState, AiMsgSugLoadingCellUI> implements Observer<ChatRoomState> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty chatListApi$delegate;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public final boolean sugLoadingEnable;

    @Override // androidx.lifecycle.Observer
    public void onChanged(ChatRoomState chatRoomState) {
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        updateState();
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

    private final ListLogicApi getChatListApi() {
        return (ListLogicApi) this.chatListApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final void updateState() {
        if (!this.sugLoadingEnable) {
            return;
        }
        setState(new ALambdaS918S0100000_34(this, 580));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AIMsgSugLoadingCellLogic.class, "chatListApi", "getChatListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
    }

    public final boolean canShow(Message message) {
        return C1708980uSr.LJIIZILJ(message, getChatListApi());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public void onWallpaperChange(boolean z) {
        super.onWallpaperChange(z);
        setState(new ALambdaS41S0010000_34(z, 16));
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
    public AIMsgSugLoadingCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.chatListApi$delegate = getInjectionAware().LJI(this, ListLogicApi.class, null);
        this.sugLoadingEnable = ImAiSugLoadingSetting.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void syncUpdateEnqueued(int i, C0MXW visitor, List<Object> payload) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.syncUpdateEnqueued(i, visitor, payload);
    }
}
