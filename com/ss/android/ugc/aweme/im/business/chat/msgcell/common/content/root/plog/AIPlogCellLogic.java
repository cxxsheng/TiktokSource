package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.plog;

import X.C0MYS;
import X.C1704980uMP;
import X.C575170MaO;
import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.plog.AIPlogCellUI;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import kotlin.jvm.internal.ALambdaS134S0101000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public class AIPlogCellLogic<H extends AIPlogCellUI> extends AbsCellLogic<AIPlogState, H> implements Observer<ChatRoomState> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty chatRoomStateService$delegate;
    public final ReadOnlyProperty listLogic$delegate;
    public final C1704980uMP<C575170MaO> param;
    public final C575170MaO splitData;

    public final C1704980uMP<C575170MaO> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C575170MaO getSplitData() {
        return this.splitData;
    }

    public final ChatRoomStateServiceLogic getChatRoomStateService() {
        return (ChatRoomStateServiceLogic) this.chatRoomStateService$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final ListLogicApi getListLogic() {
        return (ListLogicApi) this.listLogic$delegate.getValue(this, $$delegatedProperties[0]);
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

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AIPlogCellLogic.class, "listLogic", "getListLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AIPlogCellLogic.class, "chatRoomStateService", "getChatRoomStateService()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        int i;
        super.asyncUpdateState();
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(isSelfBubbleMessage());
        Context context = getContext();
        if (getSplitData().LIZ.isRecalled()) {
            i = c0mysLIZ.LJFF;
        } else {
            i = c0mysLIZ.LIZLLL;
        }
        setState(new ALambdaS134S0101000_34(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i), 11));
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(ChatRoomState chatRoomState) {
        setState(new ALambdaS918S0100000_34(this, 596));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AIPlogCellLogic(C1704980uMP<? extends C575170MaO> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.splitData = (C575170MaO) param.LIZIZ;
        this.listLogic$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.chatRoomStateService$delegate = getInjectionAware().LJI(this, ChatRoomStateServiceLogic.class, null);
    }
}
