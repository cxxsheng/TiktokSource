package com.ss.android.ugc.aweme.im.format.chatroom.single.tips;

import X.C1713410ua0;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MessageEditManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.editmsg.MsgEditServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.InputTipsApi;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class FormatInputTipsLogic extends NestedRipsLogic<C1713410ua0> implements InputTipsApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty inputApi$delegate;
    public final ReadOnlyProperty listLogicApi$delegate;
    public final ReadOnlyProperty msgEditServiceLogic$delegate;
    public final ReadOnlyProperty refMsgApi$delegate;
    public final SessionInfo sessionInfo;

    private final InputApi getInputApi() {
        return (InputApi) this.inputApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final ListLogicApi getListLogicApi() {
        return (ListLogicApi) this.listLogicApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    private final MsgEditServiceLogic getMsgEditServiceLogic() {
        return (MsgEditServiceLogic) this.msgEditServiceLogic$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final RefMsgApi getRefMsgApi() {
        return (RefMsgApi) this.refMsgApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatInputTipsLogic.class, "inputApi", "getInputApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/old/InputApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatInputTipsLogic.class, "refMsgApi", "getRefMsgApi()Lcom/ss/android/ugc/aweme/im/business/refmsgpage/RefMsgApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatInputTipsLogic.class, "msgEditServiceLogic", "getMsgEditServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/feature/editmsg/MsgEditServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(FormatInputTipsLogic.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.inputtips.InputTipsApi
    public void handleTipsHeightChanged() {
        boolean zHasRefMsg;
        MessageEditManager messageEditManagerLJIILLIIL;
        if (ImInputDrawerExp.LIZ(Integer.valueOf(this.sessionInfo.getChatType()))) {
            zHasRefMsg = getRefMsgApi().hasRefMsg();
        } else {
            zHasRefMsg = getInputApi().hasRefMsg();
        }
        if (this.sessionInfo.isCanScrollToBottom() && !zHasRefMsg && getListLogicApi().getInBottom()) {
            MsgEditServiceLogic msgEditServiceLogic = getMsgEditServiceLogic();
            if (msgEditServiceLogic == null || (messageEditManagerLJIILLIIL = msgEditServiceLogic.LJIILLIIL()) == null || messageEditManagerLJIILLIIL.LJ() == null) {
                getListLogicApi().scrollToBottom("tips", true, null, -1);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatInputTipsLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.inputApi$delegate = getInjectionAware().LJIIIZ(this, InputApi.class, null);
        this.refMsgApi$delegate = getInjectionAware().LJIIIZ(this, RefMsgApi.class, null);
        this.msgEditServiceLogic$delegate = getInjectionAware().LJI(this, MsgEditServiceLogic.class, null);
        this.listLogicApi$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }
}
