package com.ss.android.ugc.aweme.im.format.chatroom.single.logic;

import X.C01NR;
import X.C1709660uTx;
import X.C1709670uTy;
import X.C1717390ugQ;
import X.C1723450uqC;
import X.C1724780usL;
import X.C1754620veT;
import X.C20553215Nv;
import X.C548840LXr;
import X.C548850LXs;
import X.C558860LpB;
import X.InterfaceC1728110uxi;
import android.os.Message;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.abtest.IMEnterChatReflowSetting;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.logic.FormatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsEnterChatRequestServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.BaseChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.im.service.model.BackFlowInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes29.dex */
public final class FormatBusinessServiceLogic extends BaseChatBusinessServiceLogic implements WeakHandler.IHandler {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final MutableLiveData<Conversation> e;
    public final MutableLiveData<Conversation> f;
    public final SessionInfo g;
    public final SingleSessionInfo h;
    public final IMUser i;
    public final WeakHandler j;
    public final ReadOnlyProperty k;
    public final ReadOnlyProperty l;

    /* renamed from: m, reason: collision with root package name */
    public final ReadOnlyProperty f10593m;
    public boolean n;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.service.BaseChatBusinessServiceLogic
    public final MutableLiveData<Conversation> LJIIZILJ() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.service.BaseChatBusinessServiceLogic
    public final MutableLiveData<Conversation> LJIJ() {
        return this.f;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatBusinessServiceLogic.class, "chatRoomStateServiceLogic", "getChatRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatBusinessServiceLogic.class, "enterChatRequestServiceLogic", "getEnterChatRequestServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsEnterChatRequestServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatBusinessServiceLogic.class, "singleUserInfoServiceLogic", "getSingleUserInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        o = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.service.BaseChatBusinessServiceLogic
    public final Map<String, String> LJIJI() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1724780usL.LIZIZ(linkedHashMap, this.h, ((AbsUserInfoServiceLogic) this.f10593m.getValue(this, o[2])).LJIILLIIL().getValue(), true, false);
        C1724780usL.LIZ(linkedHashMap, this.h, 2);
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onResume() {
        super.onResume();
        int i = 0;
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) this.k.getValue(this, o[0]);
        if (chatRoomStateServiceLogic != null && chatRoomStateServiceLogic.LJIJI(ChatRoomState.REPORT)) {
            i = 1;
        }
        LJIILLIIL(i ^ 1);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.service.BaseChatBusinessServiceLogic
    public final void LJIILLIIL(final int i) {
        C1723450uqC.LIZ().LJIIIIZZ(this.g.getConversationId(), new IRequestListener<Conversation>() { // from class: X.0upj
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkConversation error: ");
                sb.append(error);
                IMLog.e("SingleChatBusinessServiceLogic", StringBuilderCache.release(sb));
                FormatBusinessServiceLogic formatBusinessServiceLogic = this.a;
                KProperty<Object>[] kPropertyArr = FormatBusinessServiceLogic.o;
                formatBusinessServiceLogic.LJIJJLI(0);
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(Conversation conversation) {
                Boolean boolValueOf;
                Conversation conversation2 = conversation;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkConversation onSuccess: ");
                if (conversation2 != null) {
                    boolValueOf = Boolean.valueOf(conversation2.isTemp());
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                IMLog.i("FormatChatBusinessServiceLogic", StringBuilderCache.release(sb));
                if (conversation2 != null && !conversation2.isTemp()) {
                    this.a.LJIJJ(conversation2, i);
                    this.a.LJIL(conversation2);
                    this.a.e.setValue(conversation2);
                    return;
                }
                this.a.LJIJJLI(i);
            }
        });
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        Object obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what == 6 && (obj = msg.obj) != null && (obj instanceof InfoOtherResponse)) {
            this.c.setValue(obj);
            C1717390ugQ.LIZ((InfoOtherResponse) obj);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatBusinessServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>();
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.g = sessionInfo;
        Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
        this.h = (SingleSessionInfo) sessionInfo;
        this.i = (IMUser) getInjectionAware().get(IMUser.class, "mine");
        WeakHandler weakHandler = new WeakHandler(C558860LpB.LIZ(), this);
        QmiHandler.setName2(weakHandler, "FormatBusinessServiceLogic_<init>_mWeakHandler");
        this.j = weakHandler;
        this.k = getInjectionAware().LJI(this, ChatRoomStateServiceLogic.class, null);
        this.l = getInjectionAware().LJIIIZ(this, AbsEnterChatRequestServiceLogic.class, null);
        this.f10593m = getInjectionAware().LJIIIZ(this, AbsUserInfoServiceLogic.class, null);
    }

    public final void LJIJJLI(final int i) {
        long jLJ = C1754620veT.LJ(this.g.getConversationId());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preCreateConversation: ");
        sb.append(this.g.getConversationId());
        IMLog.i(StringBuilderCache.release(sb));
        if (jLJ > 0) {
            C1723450uqC.LIZ().LIZJ(String.valueOf(jLJ), new IRequestListener<Conversation>() { // from class: X.0uph
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("preCreateConversation error: ");
                    sb2.append(error);
                    IMLog.e("SingleChatBusinessServiceLogic", StringBuilderCache.release(sb2));
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation) {
                    Boolean boolValueOf;
                    Conversation conversation2 = conversation;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("preCreateConversation onSuccess: ");
                    if (conversation2 != null) {
                        boolValueOf = Boolean.valueOf(conversation2.isTemp());
                    } else {
                        boolValueOf = null;
                    }
                    sb2.append(boolValueOf);
                    IMLog.i("SingleChatBusinessServiceLogic", StringBuilderCache.release(sb2));
                    C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                    String conversationId = this.a.g.getConversationId();
                    c20433414qfLIZ.getClass();
                    Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                    C20433614qh.LJ().LLLJIL(conversationId);
                    this.a.LJIJJ(conversation2, i);
                    this.a.LJIL(conversation2);
                    this.a.e.setValue(conversation2);
                    this.a.f.postValue(conversation2);
                }
            });
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("preCreateConversation uid invalid: ");
        sb2.append(this.g.getConversationId());
        IMLog.e("SingleChatBusinessServiceLogic", StringBuilderCache.release(sb2));
    }

    public final void LJIL(Conversation conversation) {
        LinkedHashMap linkedHashMap;
        BackFlowInfo backFlowInfo;
        String activityType;
        String jumpSchema;
        Map<String, String> ext;
        String str;
        if (conversation == null) {
            IMLog2.LIZJ(IMModuleTag.ENTER_CHAT_REQUEST, "conversation=null");
            return;
        }
        if (this.n) {
            IMLog2.LJIIJ(IMModuleTag.ENTER_CHAT_REQUEST, "already requested", null);
            return;
        }
        boolean z = true;
        this.n = true;
        IMModuleTag iMModuleTag = IMModuleTag.ENTER_CHAT_REQUEST;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendEnterChatRequest 1 for ");
        sb.append(conversation.getConversationId());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (IMEnterChatReflowSetting.LIZ() && this.g.getBackFlowInfo() != null && ((backFlowInfo = this.g.getBackFlowInfo()) == null || !Intrinsics.areEqual(backFlowInfo.isRepeat(), Boolean.TRUE))) {
            linkedHashMap = new LinkedHashMap();
            BackFlowInfo backFlowInfo2 = this.g.getBackFlowInfo();
            String str2 = "";
            if (backFlowInfo2 == null || (activityType = backFlowInfo2.getActivityType()) == null) {
                activityType = "";
            }
            linkedHashMap.put("mango_activity_type", activityType);
            BackFlowInfo backFlowInfo3 = this.g.getBackFlowInfo();
            if (backFlowInfo3 == null || (jumpSchema = backFlowInfo3.getJumpSchema()) == null) {
                jumpSchema = "";
            }
            linkedHashMap.put("mango_schema", jumpSchema);
            BackFlowInfo backFlowInfo4 = this.g.getBackFlowInfo();
            if (backFlowInfo4 != null && (ext = backFlowInfo4.getExt()) != null && (str = ext.get("reflow_channel")) != null) {
                str2 = str;
            }
            linkedHashMap.put("mango_reflow_channel", str2);
        } else {
            linkedHashMap = null;
        }
        AbsEnterChatRequestServiceLogic absEnterChatRequestServiceLogic = (AbsEnterChatRequestServiceLogic) this.l.getValue(this, o[1]);
        if (linkedHashMap == null) {
            z = false;
        }
        absEnterChatRequestServiceLogic.LJIJI(conversation, 1, linkedHashMap, null, null, null, Boolean.valueOf(z));
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null)), null, null, new FormatBusinessServiceLogic$sendEnterChatRequest$1(this, conversation, null), 3, null);
    }

    public final void LJIJJ(Conversation conversation, int i) {
        Boolean boolValueOf;
        boolean z;
        Map<String, String> mapLJIJ;
        if (conversation == null || this.c.getValue() != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEnterprise ");
        IMUser fromUser = this.h.getFromUser();
        if (fromUser != null) {
            boolValueOf = Boolean.valueOf(fromUser.isEnterprise());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        IMLog.LIZ(StringBuilderCache.release(sb));
        WeakHandler weakHandler = this.j;
        IMUser fromUser2 = this.h.getFromUser();
        ArrayList arrayList = new ArrayList();
        if (this.i.isEnterprise()) {
            arrayList.add("aweme_im_b2c_smart_assistant");
        }
        C01NR c01nr = new C01NR(arrayList);
        C1709670uTy c1709670uTyLIZIZ = C1709660uTx.LIZIZ(this.h.getFromUser());
        String strLJIIJ = C20553215Nv.LIZIZ.LJIIJ(conversation);
        IMUser fromUser3 = this.h.getFromUser();
        if (fromUser3 != null && fromUser3.isEnterprise()) {
            z = true;
        } else {
            z = false;
        }
        C548850LXs c548850LXsLIZ = C548840LXr.LIZ(conversation);
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_THEME;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("info/other req ");
        sb2.append(c548850LXsLIZ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(LJIJI());
        AbsEnterChatRequestServiceLogic absEnterChatRequestServiceLogic = (AbsEnterChatRequestServiceLogic) this.l.getValue(this, o[1]);
        if (absEnterChatRequestServiceLogic != null && (mapLJIJ = absEnterChatRequestServiceLogic.LJIJ()) != null) {
            linkedHashMap.putAll(mapLJIJ);
        }
        IMModuleTag iMModuleTag2 = IMModuleTag.SINGLE_CHAT;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getSingChatBusinessInfo extra: ");
        sb3.append(linkedHashMap);
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb3), null);
        ChatRoomApiUtil.LJI(weakHandler, conversation, fromUser2, c01nr, c1709670uTyLIZIZ, strLJIIJ, z, i, c548850LXsLIZ, linkedHashMap);
    }
}
