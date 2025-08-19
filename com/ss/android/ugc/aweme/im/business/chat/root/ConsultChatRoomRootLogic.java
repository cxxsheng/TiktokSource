package com.ss.android.ugc.aweme.im.business.chat.root;

import O.O;
import X.C1713430ua2;
import X.C1723450uqC;
import X.C1745320vPT;
import X.C1858710yMM;
import Y.AObjectS166S0100000_29;
import Y.AObjectS171S0100000_34;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.proto.UserActionType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.im.consult.IMConsultViewModel;
import com.ss.android.ugc.aweme.im.consult.chat.IMConsultSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.resource.IMResourceManager;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.RootLogic;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ConsultChatRoomRootLogic extends RootLogic implements ConsultRootLogicApi {
    public final MutableLiveData<Conversation> chatConversation;
    public final MutableLiveData<IMUser> chatFromUser;
    public IMConsultViewModel consultViewModel;
    public Conversation conversation;
    public final IMConsultSessionInfo currentSessionInfo;
    public boolean isFirstSendEnterUserAction;

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ConsultRootLogicApi
    public MutableLiveData<Conversation> getChatConversation() {
        return this.chatConversation;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.root.ConsultRootLogicApi
    public MutableLiveData<IMUser> getChatFromUser() {
        return this.chatFromUser;
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onPause() {
        super.onPause();
        sendUserAction(UserActionType.EXIT_CONVERSATION, false);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        IMResourceManager iMResourceManager = IMResourceManager.LIZ;
        BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.business.chat.root.ConsultChatRoomRootLogic.onCreate.1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        };
        iMResourceManager.getClass();
        IMResourceManager.LIZ(bDNetworkTagContextProviderAdapter, false, null, true);
        initViewModel();
        attach(new ALambdaS918S0100000_34(this, 649));
    }

    private final void initViewModel() {
        long consultRole;
        LiveData liveData;
        LiveData liveData2;
        IMConsultViewModel iMConsultViewModelLIZJ = C1713430ua2.LIZJ((Fragment) getInjectionAware().get(Fragment.class, null));
        this.consultViewModel = iMConsultViewModelLIZJ;
        if (iMConsultViewModelLIZJ != null && (liveData2 = (LiveData) iMConsultViewModelLIZJ.c.getValue()) != null) {
            liveData2.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 91));
        }
        IMConsultViewModel iMConsultViewModel = this.consultViewModel;
        if (iMConsultViewModel != null && (liveData = (LiveData) iMConsultViewModel.d.getValue()) != null) {
            liveData.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS166S0100000_29(this, 146));
        }
        final IMConsultViewModel iMConsultViewModel2 = this.consultViewModel;
        if (iMConsultViewModel2 != null) {
            String conversationId = this.currentSessionInfo.getConversationId();
            this.currentSessionInfo.getConsultRole();
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            IRequestListener<Conversation> iRequestListener = new IRequestListener<Conversation>() { // from class: X.0ulu
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation) {
                    ((LiveData) iMConsultViewModel2.c.getValue()).postValue(conversation);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getConversation error=");
                    sb.append(iMError);
                    IMLog.LIZJ(StringBuilderCache.release(sb));
                }
            };
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
            if (conversationLJII == null) {
                C1723450uqC.LIZ().LJIIIIZZ(conversationId, iRequestListener);
            } else {
                iRequestListener.onSuccess(conversationLJII);
            }
        }
        if (this.currentSessionInfo.getConsultRole() == -1) {
            consultRole = C1858710yMM.LIZ;
        } else {
            consultRole = this.currentSessionInfo.getConsultRole();
        }
        try {
            String spUid = this.currentSessionInfo.getSpUid();
            if (spUid != null) {
                long jLongValue = Long.valueOf(Long.parseLong(spUid)).longValue();
                IMConsultViewModel iMConsultViewModel3 = this.consultViewModel;
                if (iMConsultViewModel3 != null) {
                    iMConsultViewModel3.al1(jLongValue, consultRole, this.currentSessionInfo.getConversationId(), this.currentSessionInfo.getBizInfo(), this.currentSessionInfo.getSource());
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.con62", "invmod", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZJ(O.C("error=", e.getMessage()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConsultChatRoomRootLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Object obj = getInjectionAware().get(SessionInfo.class, null);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.consult.chat.IMConsultSessionInfo");
        this.currentSessionInfo = (IMConsultSessionInfo) obj;
        this.isFirstSendEnterUserAction = true;
        this.chatFromUser = new MutableLiveData<>();
        this.chatConversation = new MutableLiveData<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onGetConversation(com.bytedance.im.core.model.Conversation r8) {
        /*
            r7 = this;
            if (r8 != 0) goto L3
            return
        L3:
            r7.conversation = r8
            androidx.lifecycle.MutableLiveData r0 = r7.getChatConversation()
            r0.setValue(r8)
            int r1 = r8.getRole()
            int r0 = X.C1858710yMM.LIZ
            r5 = 0
            if (r1 != r0) goto L72
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r8.getCoreInfo()
            if (r0 == 0) goto L70
            java.util.Map r1 = r0.getExt()
            if (r1 == 0) goto L70
            java.lang.String r0 = "a:s_service_provider_uid"
            java.lang.Object r3 = r1.get(r0)
            java.lang.String r3 = (java.lang.String) r3
        L29:
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r8.getCoreInfo()
            if (r0 == 0) goto L6e
            java.util.Map r1 = r0.getExt()
            if (r1 == 0) goto L6e
            java.lang.String r0 = "a:s_service_provider_sec_uid"
            java.lang.Object r6 = r1.get(r0)
            java.lang.String r6 = (java.lang.String) r6
        L3d:
            X.0FF8 r2 = new X.0FF8
            r2.<init>()
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LIZ = r3
            r0.LIZIZ = r6
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam$Scene r0 = com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam.Scene.CACHE
            r2.LIZIZ(r0)
            java.lang.String r1 = "chat-SPUser"
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LJ = r1
            com.ss.android.ugc.aweme.im.service.model.IMUser r4 = com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository.LJIILJJIL(r0, r5)
        L57:
            if (r4 == 0) goto L60
            androidx.lifecycle.MutableLiveData r0 = r7.getChatFromUser()
            r0.setValue(r4)
        L60:
            com.ss.android.ugc.aweme.im.consult.IMConsultViewModel r0 = r7.consultViewModel
            if (r0 == 0) goto L67
            r0.Zk1(r3, r6)
        L67:
            com.bytedance.im.core.proto.UserActionType r1 = com.bytedance.im.core.proto.UserActionType.ENTER_CONVERSATION
            r0 = 1
            r7.sendUserAction(r1, r0)
            return
        L6e:
            r6 = r5
            goto L3d
        L70:
            r3 = r5
            goto L29
        L72:
            int r0 = X.C1858710yMM.LIZIZ
            if (r1 != r0) goto Lcd
            com.bytedance.im.core.model.ConversationCoreInfo r4 = r8.getCoreInfo()
            if (r4 == 0) goto Lca
            long r0 = r4.getOwner()
            java.lang.String r3 = java.lang.String.valueOf(r0)
            java.lang.String r6 = r4.getSecOwner()
            X.0FF8 r2 = new X.0FF8
            r2.<init>()
            long r0 = r4.getOwner()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LIZ = r1
            java.lang.String r1 = r4.getSecOwner()
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LIZIZ = r1
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam$Scene r0 = com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam.Scene.CACHE
            r2.LIZIZ(r0)
            java.lang.String r1 = "chat-ConsumerUser"
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LJ = r1
            com.ss.android.ugc.aweme.im.service.model.IMUser r4 = com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository.LJIILJJIL(r0, r5)
            r5 = r3
        Lb1:
            com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager r0 = com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager.LIZ
            java.lang.String r3 = r8.getConversationId()
            java.lang.String r0 = "getConversationId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            long r1 = X.C568800MCl.LIZLLL()
            X.C568800MCl.LIZJ()
            java.lang.String r0 = "preloadConsultMember"
            com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager.LJI(r1, r3, r0)
            r3 = r5
            goto L57
        Lca:
            r4 = r5
            r6 = r5
            goto Lb1
        Lcd:
            java.lang.String r0 = "role invalid"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZJ(r0)
            r6 = r5
            r3 = r5
            goto L60
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.ConsultChatRoomRootLogic.onGetConversation(com.bytedance.im.core.model.Conversation):void");
    }

    private final void sendUserAction(UserActionType userActionType, boolean z) {
        String spUid;
        Conversation conversationLJII;
        IMConsultSessionInfo iMConsultSessionInfo = this.currentSessionInfo;
        if (iMConsultSessionInfo != null && (spUid = iMConsultSessionInfo.getSpUid()) != null && spUid.length() != 0) {
            if ((!this.isFirstSendEnterUserAction && userActionType.getValue() == 1) || (conversationLJII = C1723450uqC.LIZ().LJII(this.currentSessionInfo.getConversationId())) == null || conversationLJII.isTemp()) {
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (z) {
                String consultScene = iMConsultSessionInfo.getConsultScene();
                String str = "";
                if (consultScene == null) {
                    consultScene = "";
                }
                linkedHashMap.put(Scene.SCENE_SERVICE, consultScene);
                String token = iMConsultSessionInfo.getToken();
                if (token == null) {
                    token = "";
                }
                linkedHashMap.put("token", token);
                String consultScene2 = iMConsultSessionInfo.getConsultScene();
                if (consultScene2 != null) {
                    str = consultScene2;
                }
                linkedHashMap.put("action_scene", str);
            }
            if (this.isFirstSendEnterUserAction && userActionType.getValue() == 1) {
                this.isFirstSendEnterUserAction = false;
            }
            MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
            String conversationId = conversationLJII.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            messageOperatorImplLIZ.LJIIJ(userActionType, conversationId, linkedHashMap, null);
        }
    }
}
