package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C01N5;
import X.C01NR;
import X.C0K14;
import X.C1709640uTv;
import X.C1709660uTx;
import X.C1709670uTy;
import X.C1709680uTz;
import X.C1717390ugQ;
import X.C1717410ugS;
import X.C1723450uqC;
import X.C1724780usL;
import X.C1754620veT;
import X.C1855070yGU;
import X.C1855450yH6;
import X.C20553215Nv;
import X.C363401Mn;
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
import com.bytedance.im.core.model.ChatBot;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.IMEnterChatReflowSetting;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.SingleChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.incentive_chat.api.fake.IIncentiveFakeNoticeHelper;
import com.ss.android.ugc.aweme.im.incentive_chat.api.services.ActivityType;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IMIncentiveMangoControlSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMAbOtherInfoServiceLogicFixSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMIncentiveMangoConfigSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsEnterChatRequestServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.BaseChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model.InfoOtherResponse;
import com.ss.android.ugc.aweme.im.service.model.BackFlowInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes29.dex */
public final class SingleChatBusinessServiceLogic extends BaseChatBusinessServiceLogic implements WeakHandler.IHandler {
    public static final /* synthetic */ KProperty<Object>[] r;
    public final SessionInfo e;
    public final SingleSessionInfo f;
    public final IMUser g;
    public final WeakHandler h;
    public Long i;
    public final MutableLiveData<Conversation> j;
    public final MutableLiveData<Conversation> k;
    public final ReadOnlyProperty l;

    /* renamed from: m, reason: collision with root package name */
    public final ReadOnlyProperty f10518m;
    public final ReadOnlyProperty n;
    public boolean o;
    public boolean p;
    public final Lazy q;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.service.BaseChatBusinessServiceLogic
    public final MutableLiveData<Conversation> LJIIZILJ() {
        return this.j;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.service.BaseChatBusinessServiceLogic
    public final MutableLiveData<Conversation> LJIJ() {
        return this.k;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleChatBusinessServiceLogic.class, "chatRoomStateServiceLogic", "getChatRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SingleChatBusinessServiceLogic.class, "singleEnterChatRequestServiceLogic", "getSingleEnterChatRequestServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsEnterChatRequestServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SingleChatBusinessServiceLogic.class, "singleUserInfoServiceLogic", "getSingleUserInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        r = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.service.BaseChatBusinessServiceLogic
    public final Map<String, String> LJIJI() {
        IMUser value;
        MutableLiveData<IMUser> mutableLiveDataLJIILLIIL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        SingleSessionInfo singleSessionInfo = this.f;
        AbsUserInfoServiceLogic absUserInfoServiceLogic = (AbsUserInfoServiceLogic) this.n.getValue(this, r[2]);
        if (absUserInfoServiceLogic != null && (mutableLiveDataLJIILLIIL = absUserInfoServiceLogic.LJIILLIIL()) != null) {
            value = mutableLiveDataLJIILLIIL.getValue();
        } else {
            value = null;
        }
        C1724780usL.LIZIZ(linkedHashMap, singleSessionInfo, value, true, false);
        C1724780usL.LIZ(linkedHashMap, this.f, 2);
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        this.c.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K14(new ALambdaS918S0100000_34(this, 672)));
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onResume() {
        super.onResume();
        int i = 0;
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = (ChatRoomStateServiceLogic) this.l.getValue(this, r[0]);
        if (chatRoomStateServiceLogic != null && chatRoomStateServiceLogic.LJIJI(ChatRoomState.REPORT)) {
            i = 1;
        }
        LJIILLIIL(i ^ 1);
    }

    public final void LJIJJLI() {
        IMIncentiveMangoControlSettings iMIncentiveMangoControlSettings = IMIncentiveMangoControlSettings.LIZ;
        if (IMIncentiveMangoControlSettings.LIZ().LJI()) {
            long jLIZIZ = PlatformAbility.LIZIZ.getIncentive().LIZIZ();
            iMIncentiveMangoControlSettings.getClass();
            if (IMIncentiveMangoControlSettings.LIZIZ(jLIZIZ)) {
                C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
                if (!c1855070yGU.LIZJ().LJJII(ActivityType.Private)) {
                    return;
                }
                String strLJFF = null;
                if (c1855070yGU.LIZJ().LIZLLL(this.e.getConversationId())) {
                    IIncentiveFakeNoticeHelper iIncentiveFakeNoticeHelperLIZ = c1855070yGU.LIZ();
                    String conversationId = this.e.getConversationId();
                    C1855450yH6 c1855450yH6LIZJ = IMIncentiveMangoConfigSettings.LIZ().LIZJ();
                    C1855450yH6 c1855450yH6LIZJ2 = IMIncentiveMangoConfigSettings.LIZ().LIZJ();
                    if (c1855450yH6LIZJ2 != null) {
                        strLJFF = c1855450yH6LIZJ2.LJFF();
                    }
                    iIncentiveFakeNoticeHelperLIZ.LIZIZ(conversationId, 2, c1855450yH6LIZJ, null, strLJFF);
                    return;
                }
                IIncentiveFakeNoticeHelper iIncentiveFakeNoticeHelperLIZ2 = c1855070yGU.LIZ();
                String conversationId2 = this.e.getConversationId();
                C1855450yH6 c1855450yH6LIZ = IMIncentiveMangoConfigSettings.LIZ().LIZ();
                C1855450yH6 c1855450yH6LIZ2 = IMIncentiveMangoConfigSettings.LIZ().LIZ();
                if (c1855450yH6LIZ2 != null) {
                    strLJFF = c1855450yH6LIZ2.LJFF();
                }
                iIncentiveFakeNoticeHelperLIZ2.LIZIZ(conversationId2, 1, c1855450yH6LIZ, null, strLJFF);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.rips.service.BaseChatBusinessServiceLogic
    public final void LJIILLIIL(final int i) {
        C1723450uqC.LIZ().LJIIIIZZ(this.e.getConversationId(), new IRequestListener<Conversation>() { // from class: X.0upi
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkConversation error: ");
                sb.append(error);
                IMLog.e("SingleChatBusinessServiceLogic", StringBuilderCache.release(sb));
                SingleChatBusinessServiceLogic singleChatBusinessServiceLogic = this.a;
                KProperty<Object>[] kPropertyArr = SingleChatBusinessServiceLogic.r;
                singleChatBusinessServiceLogic.LJIL(0);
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
                IMLog.i("SingleChatBusinessServiceLogic", StringBuilderCache.release(sb));
                if (conversation2 != null && !conversation2.isTemp()) {
                    this.a.LJIJJ(conversation2, i);
                    this.a.LJJ(conversation2);
                    this.a.j.setValue(conversation2);
                    return;
                }
                this.a.LJIL(i);
            }
        });
    }

    public final void LJIL(final int i) {
        long jLJ = C1754620veT.LJ(this.e.getConversationId());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preCreateConversation: ");
        sb.append(jLJ);
        IMLog.i("SingleChatBusinessServiceLogic", StringBuilderCache.release(sb));
        if (jLJ > 0) {
            C1723450uqC.LIZ().LIZJ(String.valueOf(jLJ), new IRequestListener<Conversation>() { // from class: X.0upg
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
                    String conversationId = this.a.e.getConversationId();
                    c20433414qfLIZ.getClass();
                    Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                    C20433614qh.LJ().LLLJIL(conversationId);
                    this.a.LJIJJ(conversation2, i);
                    this.a.LJJ(conversation2);
                    this.a.j.setValue(conversation2);
                    this.a.k.postValue(conversation2);
                }
            });
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("preCreateConversation uid invalid: ");
        sb2.append(this.e.getConversationId());
        IMLog.e("SingleChatBusinessServiceLogic", StringBuilderCache.release(sb2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleChatBusinessServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.e = sessionInfo;
        Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
        this.f = (SingleSessionInfo) sessionInfo;
        this.g = (IMUser) getInjectionAware().get(IMUser.class, "mine");
        WeakHandler weakHandler = new WeakHandler(C558860LpB.LIZ(), this);
        QmiHandler.setName2(weakHandler, "SingleChatBusinessServiceLogic_<init>_mWeakHandler");
        this.h = weakHandler;
        this.j = new MutableLiveData<>();
        this.k = new MutableLiveData<>();
        this.l = getInjectionAware().LJI(this, ChatRoomStateServiceLogic.class, null);
        this.f10518m = getInjectionAware().LJI(this, AbsEnterChatRequestServiceLogic.class, null);
        this.n = getInjectionAware().LJI(this, AbsUserInfoServiceLogic.class, null);
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 439));
    }

    public final void LJJ(Conversation conversation) {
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
        if (this.o) {
            IMLog2.LJIIJ(IMModuleTag.ENTER_CHAT_REQUEST, "already requested", null);
            return;
        }
        boolean z = true;
        this.o = true;
        IMModuleTag iMModuleTag = IMModuleTag.ENTER_CHAT_REQUEST;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendEnterChatRequest 1 for ");
        sb.append(conversation.getConversationId());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (IMEnterChatReflowSetting.LIZ() && this.e.getBackFlowInfo() != null && ((backFlowInfo = this.e.getBackFlowInfo()) == null || !Intrinsics.areEqual(backFlowInfo.isRepeat(), Boolean.TRUE))) {
            linkedHashMap = new LinkedHashMap();
            BackFlowInfo backFlowInfo2 = this.e.getBackFlowInfo();
            String str2 = "";
            if (backFlowInfo2 == null || (activityType = backFlowInfo2.getActivityType()) == null) {
                activityType = "";
            }
            linkedHashMap.put("mango_activity_type", activityType);
            BackFlowInfo backFlowInfo3 = this.e.getBackFlowInfo();
            if (backFlowInfo3 == null || (jumpSchema = backFlowInfo3.getJumpSchema()) == null) {
                jumpSchema = "";
            }
            linkedHashMap.put("mango_schema", jumpSchema);
            BackFlowInfo backFlowInfo4 = this.e.getBackFlowInfo();
            if (backFlowInfo4 != null && (ext = backFlowInfo4.getExt()) != null && (str = ext.get("reflow_channel")) != null) {
                str2 = str;
            }
            linkedHashMap.put("mango_reflow_channel", str2);
        } else {
            linkedHashMap = null;
        }
        AbsEnterChatRequestServiceLogic absEnterChatRequestServiceLogic = (AbsEnterChatRequestServiceLogic) this.f10518m.getValue(this, r[1]);
        if (absEnterChatRequestServiceLogic != null) {
            if (linkedHashMap == null) {
                z = false;
            }
            absEnterChatRequestServiceLogic.LJIJI(conversation, 1, linkedHashMap, null, null, null, Boolean.valueOf(z));
        }
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null)), null, null, new SingleChatBusinessServiceLogic$sendEnterChatRequest$1(this, conversation, null), 3, null);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        String strLIZIZ;
        String strLIZ;
        String strLIZIZ2;
        String strLIZ2;
        String conversationId;
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i = msg.what;
        Long lLIZ = null;
        if (i != 6) {
            if (i == 10) {
                C1855070yGU.LIZIZ.LIZIZ().LIZ("conv_info_other", null, new ALambdaS918S0100000_34(this, 671), false);
                LJIJJLI();
                return;
            }
            return;
        }
        Object obj = msg.obj;
        if (obj == null) {
            return;
        }
        if (obj instanceof InfoOtherResponse) {
            this.c.setValue(obj);
            InfoOtherResponse infoOtherResponse = (InfoOtherResponse) obj;
            C1855070yGU.LIZIZ.LJIIIIZZ().LJIILIIL(infoOtherResponse.LJLJJI(), this.e.getConversationId(), false, this.i);
            C1723450uqC.LIZ().LJII(this.e.getConversationId());
            SessionInfo sessionInfo = this.e;
            if (sessionInfo != null && sessionInfo.getChatType() == 7) {
                C1717390ugQ.LIZ(infoOtherResponse);
            } else if (C01N5.LIZ && this.p) {
                C1717410ugS c1717410ugSLJJLIIIJLJLI = infoOtherResponse.LJJLIIIJLJLI();
                if (c1717410ugSLJJLIIIJLJLI == null || (strLIZIZ2 = c1717410ugSLJJLIIIJLJLI.LIZIZ()) == null) {
                    strLIZIZ2 = C1709640uTv.LIZ;
                }
                C1709640uTv.LIZ = strLIZIZ2;
                C1717410ugS c1717410ugSLJJLIIIJLJLI2 = infoOtherResponse.LJJLIIIJLJLI();
                if (c1717410ugSLJJLIIIJLJLI2 == null || (strLIZ2 = c1717410ugSLJJLIIIJLJLI2.LIZ()) == null) {
                    strLIZ2 = C1709640uTv.LIZIZ;
                }
                C1709640uTv.LIZIZ = strLIZ2;
            } else if (((Boolean) IMAbOtherInfoServiceLogicFixSettings.LIZ.getValue()).booleanValue()) {
                C1717410ugS c1717410ugSLJJLIIIJLJLI3 = infoOtherResponse.LJJLIIIJLJLI();
                if (c1717410ugSLJJLIIIJLJLI3 == null || (strLIZIZ = c1717410ugSLJJLIIIJLJLI3.LIZIZ()) == null) {
                    strLIZIZ = C1709680uTz.LIZ;
                }
                C1709680uTz.LIZ = strLIZIZ;
                C1717410ugS c1717410ugSLJJLIIIJLJLI4 = infoOtherResponse.LJJLIIIJLJLI();
                if (c1717410ugSLJJLIIIJLJLI4 == null || (strLIZ = c1717410ugSLJJLIIIJLJLI4.LIZ()) == null) {
                    strLIZ = C1709680uTz.LIZIZ;
                }
                C1709680uTz.LIZIZ = strLIZ;
            }
            C20553215Nv c20553215Nv = C20553215Nv.LIZIZ;
            SingleSessionInfo singleSessionInfo = this.f;
            if (singleSessionInfo != null) {
                conversationId = singleSessionInfo.getConversationId();
            } else {
                conversationId = null;
            }
            C363401Mn c363401MnLJJLIIJ = infoOtherResponse.LJJLIIJ();
            if (c363401MnLJJLIIJ != null) {
                lLIZ = c363401MnLJJLIIJ.LIZ();
            }
            c20553215Nv.LJFF(lLIZ, conversationId);
        }
        LJIJJLI();
    }

    public final void LJIJJ(Conversation conversation, int i) {
        Boolean boolValueOf;
        C1709670uTy c1709670uTyLIZIZ;
        boolean z;
        Map<String, String> mapLJIJ;
        long jLongValue;
        int i2;
        if (conversation == null || this.c.getValue() != null) {
            return;
        }
        this.i = Long.valueOf(System.currentTimeMillis());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isEnterprise ");
        IMUser fromUser = this.f.getFromUser();
        if (fromUser != null) {
            boolValueOf = Boolean.valueOf(fromUser.isEnterprise());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        IMLog.LIZ(StringBuilderCache.release(sb));
        ChatBot chatBotLJJZ = ConversationExtKt.LJJZ(conversation);
        if (chatBotLJJZ != null) {
            this.p = true;
            Long uid = chatBotLJJZ.getUid();
            if (uid != null) {
                jLongValue = uid.longValue();
            } else {
                jLongValue = 0;
            }
            Long lValueOf = Long.valueOf(jLongValue);
            if (C01N5.LIZ && IMExtensionsKt.isNonNullOrEmpty(C1709640uTv.LIZ) && IMExtensionsKt.isNonNullOrEmpty(C1709640uTv.LIZIZ)) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            c1709670uTyLIZIZ = new C1709670uTy(lValueOf, Integer.valueOf(i2));
        } else {
            c1709670uTyLIZIZ = null;
        }
        WeakHandler weakHandler = this.h;
        IMUser fromUser2 = this.f.getFromUser();
        ArrayList arrayList = new ArrayList();
        if (this.g.isEnterprise()) {
            arrayList.add("aweme_im_b2c_smart_assistant");
        }
        C01NR c01nr = new C01NR(arrayList);
        if (c1709670uTyLIZIZ == null) {
            c1709670uTyLIZIZ = C1709660uTx.LIZIZ(this.f.getFromUser());
        }
        String strLJIIJ = C20553215Nv.LIZIZ.LJIIJ(conversation);
        IMUser fromUser3 = this.f.getFromUser();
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
        AbsEnterChatRequestServiceLogic absEnterChatRequestServiceLogic = (AbsEnterChatRequestServiceLogic) this.f10518m.getValue(this, r[1]);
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
