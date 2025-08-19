package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading;

import X.C0MPA;
import X.C1710510uVK;
import X.C1717240ugB;
import X.C1723450uqC;
import X.C1754620veT;
import X.C20437114rG;
import X.C872103Me;
import X.InterfaceC1728110uxi;
import X.InterfaceC557060LmH;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class AISayHelloLoadingService extends BasicAIChatLoadingService {
    public static final /* synthetic */ KProperty<Object>[] q;
    public Conversation n;
    public final ReadOnlyProperty o;
    public final String p;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AISayHelloLoadingService.class, "conversationLogic", "getConversationLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        q = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading.BasicAIChatLoadingService, com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        MutableLiveData<C1710510uVK> mutableLiveData;
        super.onCreate();
        ConversationInfoServiceLogic conversationInfoServiceLogic = (ConversationInfoServiceLogic) this.o.getValue(this, q[0]);
        if (conversationInfoServiceLogic != null && (mutableLiveData = conversationInfoServiceLogic.h) != null) {
            mutableLiveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C872103Me(new ALambdaS918S0100000_34(this, 629)));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading.BasicAIChatLoadingService
    public final Message LJIJ() {
        InterfaceC557060LmH.LIZ.getClass();
        C0MPA.LIZ();
        Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
        builderLIZ.msgType(7);
        builderLIZ.content(GsonUtil.toJson(TextContent.obtain("...")));
        Message messageBuild = builderLIZ.build();
        messageBuild.setUuid(C1717240ugB.LIZ);
        messageBuild.setMsgStatus(2);
        messageBuild.setSender(C1754620veT.LJ(LJJI().getConversationId()));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("a:is_from_robot", ProfileManager.VERSION);
        messageBuild.setExt(linkedHashMap);
        return messageBuild;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading.BasicAIChatLoadingService
    public final void LJIJJ(List<Message> list) {
        if (!this.i) {
            return;
        }
        this.j.remove(this.p);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading.BasicAIChatLoadingService
    public final String LJJIFFI(List<Message> list) {
        if (!this.i || !LJIJI(list)) {
            return null;
        }
        return this.p;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AISayHelloLoadingService(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.o = getInjectionAware().LJI(this, ConversationInfoServiceLogic.class, null);
        this.p = "hello_loading";
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.loading.BasicAIChatLoadingService
    public final boolean LJIJI(List<Message> list) {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        if (list == null) {
            list = LJIL().getMessageList();
        }
        if (!list.isEmpty() || !ConversationExtKt.LLJJJ(LJJI())) {
            return false;
        }
        Conversation conversationLJIILL = this.n;
        if ((conversationLJIILL == null && (conversationLJIILL = C1723450uqC.LIZ().LJIILL(LJJI().getConversationId(), false)) == null) || (coreInfo = conversationLJIILL.getCoreInfo()) == null || (ext = coreInfo.getExt()) == null || ext.get("a:ai_bot_say_hello") != null) {
            return false;
        }
        return true;
    }
}
