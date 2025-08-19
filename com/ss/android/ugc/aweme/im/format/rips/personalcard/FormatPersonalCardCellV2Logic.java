package com.ss.android.ugc.aweme.im.format.rips.personalcard;

import X.C1704980uMP;
import X.C1705100uMb;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatInterruptChatServiceLogic;
import com.ss.android.ugc.aweme.im.format.log.FormatLoggerServiceLogic;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class FormatPersonalCardCellV2Logic extends AbsCellLogic<FormatPersonalCardStateV2, FormatPersonalCardCellUIV2> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty chatListLogic$delegate;
    public final ReadOnlyProperty formatInterruptChatServiceLogic$delegate;
    public final ReadOnlyProperty formatLoggerServiceLogic$delegate;
    public final ReadOnlyProperty formatPlayServiceLogic$delegate;
    public final C1704980uMP<C1705100uMb> param;

    public final C1704980uMP<C1705100uMb> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C1705100uMb getSplitData() {
        return (C1705100uMb) this.param.LIZIZ;
    }

    private final ListLogicApi getChatListLogic() {
        return (ListLogicApi) this.chatListLogic$delegate.getValue(this, $$delegatedProperties[3]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        setState(new ALambdaS918S0100000_34(this, 731));
    }

    public final FormatInterruptChatServiceLogic getFormatInterruptChatServiceLogic() {
        return (FormatInterruptChatServiceLogic) this.formatInterruptChatServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final FormatLoggerServiceLogic getFormatLoggerServiceLogic() {
        return (FormatLoggerServiceLogic) this.formatLoggerServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final FormatPlayServiceLogic getFormatPlayServiceLogic() {
        return (FormatPlayServiceLogic) this.formatPlayServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatPersonalCardCellV2Logic.class, "formatLoggerServiceLogic", "getFormatLoggerServiceLogic()Lcom/ss/android/ugc/aweme/im/format/log/FormatLoggerServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatPersonalCardCellV2Logic.class, "formatPlayServiceLogic", "getFormatPlayServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatPlayServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatPersonalCardCellV2Logic.class, "formatInterruptChatServiceLogic", "getFormatInterruptChatServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/single/logic/FormatInterruptChatServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(FormatPersonalCardCellV2Logic.class, "chatListLogic", "getChatListLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatPersonalCardCellV2Logic(C1704980uMP<C1705100uMb> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.formatLoggerServiceLogic$delegate = getInjectionAware().LJI(this, FormatLoggerServiceLogic.class, null);
        this.formatPlayServiceLogic$delegate = getInjectionAware().LJI(this, FormatPlayServiceLogic.class, null);
        this.formatInterruptChatServiceLogic$delegate = getInjectionAware().LJI(this, FormatInterruptChatServiceLogic.class, null);
        this.chatListLogic$delegate = getInjectionAware().LJI(this, ListLogicApi.class, null);
    }
}
