package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic;

import X.C0MXR;
import X.C1704980uMP;
import X.InterfaceC581000Mjn;
import Y.AObjectS151S0100000_13;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes6.dex */
public final class MsgSelectCoverCellLogic extends AbsCellLogic<ItemCoverState, ItemCoverCellUI> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final Observer<ChatRoomState> chatRoomStateObserver;
    public final ReadOnlyProperty listLogicApi$delegate;
    public final Lazy multiMsgCompatible$delegate;
    public final Function1<Unit, Unit> onSelectCallback;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public final ReadOnlyProperty roomStateServiceLogic$delegate;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    private final ListLogicApi getListLogicApi() {
        return (ListLogicApi) this.listLogicApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        setState(new ALambdaS886S0100000_2(this, 229));
    }

    public final InterfaceC581000Mjn getMultiMsgCompatible() {
        return (InterfaceC581000Mjn) this.multiMsgCompatible$delegate.getValue();
    }

    public final ChatRoomStateServiceLogic getRoomStateServiceLogic() {
        return (ChatRoomStateServiceLogic) this.roomStateServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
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
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MsgSelectCoverCellLogic.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MsgSelectCoverCellLogic.class, "roomStateServiceLogic", "getRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MsgSelectCoverCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.listLogicApi$delegate = getInjectionAware().LJI(this, ListLogicApi.class, null);
        this.roomStateServiceLogic$delegate = getInjectionAware().LJI(this, ChatRoomStateServiceLogic.class, null);
        this.multiMsgCompatible$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 314));
        this.chatRoomStateObserver = new AObjectS151S0100000_13(this, 57);
        this.onSelectCallback = new ALambdaS897S0100000_13(this, 221);
    }
}
