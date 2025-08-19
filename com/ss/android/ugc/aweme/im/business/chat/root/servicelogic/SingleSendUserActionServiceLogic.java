package com.ss.android.ugc.aweme.im.business.chat.root.servicelogic;

import X.C0K15;
import X.C1723450uqC;
import X.C1724780usL;
import X.C1745320vPT;
import X.InterfaceC1728110uxi;
import Y.AConsumerS121S0100000_34;
import Y.AObjectS171S0100000_34;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.proto.ImActionInfo;
import com.bytedance.im.core.proto.SendUserActionResponseBody;
import com.bytedance.im.core.proto.UserActionType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApi;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.SingleSendUserActionServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.AbsUserInfoServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.service.BaseChatBusinessServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.utils.ImApiDyeHelper;
import com.ss.android.ugc.aweme.im.service.model.IMChatExt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS85S1000000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes29.dex */
public final class SingleSendUserActionServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final SessionInfo c;
    public final SingleSessionInfo d;
    public final ReadOnlyProperty e;
    public final ReadOnlyProperty f;
    public boolean g;
    public final ReadOnlyProperty h;
    public final ReadOnlyProperty i;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onPause() {
        super.onPause();
        LJIJ(UserActionType.EXIT_CONVERSATION);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SingleSendUserActionServiceLogic.class, "conversationInfo", "getConversationInfo()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SingleSendUserActionServiceLogic.class, "userInfo", "getUserInfo()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/AbsUserInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SingleSendUserActionServiceLogic.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SingleSendUserActionServiceLogic.class, "singleChatBusinessServiceLogic", "getSingleChatBusinessServiceLogic()Lcom/ss/android/ugc/aweme/im/sdk/chat/rips/service/BaseChatBusinessServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl4);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        ReadOnlyProperty readOnlyProperty = this.f;
        KProperty<?>[] kPropertyArr = j;
        ((AbsUserInfoServiceLogic) readOnlyProperty.getValue(this, kPropertyArr[1])).LJIJ().LIZLLL((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new AObjectS171S0100000_34(this, 97));
        ((ConversationInfoServiceLogic) this.e.getValue(this, kPropertyArr[0])).i.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K15(new ALambdaS918S0100000_34(this, 674)));
        ((BaseChatBusinessServiceLogic) this.i.getValue(this, kPropertyArr[3])).LJIJ().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K15(new ALambdaS918S0100000_34(this, 675)));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Integer LJIILLIIL() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo r0 = r6.d
            int r1 = r0.getScene()
            r0 = 24
            java.lang.String r4 = "homepage"
            r2 = 0
            r5 = 2
            if (r1 == r0) goto L73
            com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo r0 = r6.d
            com.ss.android.ugc.aweme.im.service.model.IMChatExt r0 = r0.getChatExt()
            if (r0 == 0) goto L71
            java.lang.String r1 = r0.commerceScene
        L18:
            java.lang.String r0 = "video"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L73
            com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo r0 = r6.d
            com.ss.android.ugc.aweme.im.service.model.IMChatExt r0 = r0.getChatExt()
            if (r0 == 0) goto L6f
            java.lang.String r0 = r0.commerceScene
        L2a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 == 0) goto L6d
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
        L34:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "#getRequestScene()：currentSessionInfo.scene:"
            r1.<init>(r0)
            com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo r0 = r6.d
            int r0 = r0.getScene()
            r1.append(r0)
            java.lang.String r0 = ",\ncommerceScene: "
            r1.append(r0)
            com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo r0 = r6.d
            com.ss.android.ugc.aweme.im.service.model.IMChatExt r0 = r0.getChatExt()
            if (r0 == 0) goto L53
            java.lang.String r2 = r0.commerceScene
        L53:
            r1.append(r2)
            java.lang.String r0 = ", so result scene = "
            r1.append(r0)
            r1.append(r3)
            r0 = 32
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "SingleSendUserActionServiceLogic"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.e(r0, r1)
            return r3
        L6d:
            r3 = r2
            goto L34
        L6f:
            r0 = r2
            goto L2a
        L71:
            r1 = r2
            goto L18
        L73:
            com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo r0 = r6.d
            com.ss.android.ugc.aweme.im.service.model.IMChatExt r0 = r0.getChatExt()
            if (r0 == 0) goto La1
            java.lang.String r3 = r0.commerceScene
            if (r3 == 0) goto La1
            int r1 = r3.hashCode()
            r0 = -485371922(0xffffffffe311cfee, float:-2.6897608E21)
            if (r1 == r0) goto L9b
            r0 = 795385306(0x2f689dda, float:2.1156357E-10)
            if (r1 != r0) goto La1
            java.lang.String r0 = "comment_link"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto La1
            r5 = 1
        L96:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            goto L34
        L9b:
            boolean r0 = r3.equals(r4)
            if (r0 != 0) goto L96
        La1:
            r5 = 3
            goto L96
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.SingleSendUserActionServiceLogic.LJIILLIIL():java.lang.Integer");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleSendUserActionServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.c = sessionInfo;
        Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo");
        this.d = (SingleSessionInfo) sessionInfo;
        this.e = getInjectionAware().LJIIIZ(this, ConversationInfoServiceLogic.class, null);
        this.f = getInjectionAware().LJIIIZ(this, AbsUserInfoServiceLogic.class, null);
        this.g = true;
        this.h = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.i = getInjectionAware().LJIIIZ(this, BaseChatBusinessServiceLogic.class, null);
    }

    public final void LJIIZILJ(UserActionType userActionType) {
        boolean z;
        String str;
        long conversationShortId;
        int conversationType = 1;
        String str2 = null;
        if (userActionType == UserActionType.ENTER_CONVERSATION) {
            SingleSessionInfo sessionInfo = this.d;
            Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
            if (sessionInfo.getChatType() == 2) {
                IMChatExt chatExt = this.d.getChatExt();
                if (chatExt != null) {
                    str = chatExt.commerceScene;
                } else {
                    str = null;
                }
                if (StringExtKt.isNotNullOrEmpty(str)) {
                    Integer numLJIILLIIL = LJIILLIIL();
                    if (numLJIILLIIL != null) {
                        int iIntValue = numLJIILLIIL.intValue();
                        String conversationId = this.c.getConversationId();
                        Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
                        if (conversationLJII != null) {
                            conversationType = conversationLJII.getConversationType();
                            conversationShortId = conversationLJII.getConversationShortId();
                        } else {
                            conversationShortId = 0;
                        }
                        Long lValueOf = Long.valueOf(conversationShortId);
                        ChatRoomApi chatRoomApi = ChatRoomApiUtil.LIZ;
                        ChatRoomApiUtil.LIZ.getEnterpriseEnterUserEnterAction2(ImApiDyeHelper.LIZ(false), conversationId, conversationType, lValueOf, null, null, iIntValue).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS85S1000000_34(conversationId, 14), 66), new AConsumerS121S0100000_34(AFLambdaS356S0000000_4.get$arr$(350), 66));
                        return;
                    }
                    return;
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#allowRequestUrgeReplyCard() 条件不满足：isEnterPriseChat:");
        SingleSessionInfo sessionInfo2 = this.d;
        Intrinsics.checkNotNullParameter(sessionInfo2, "sessionInfo");
        if (sessionInfo2.getChatType() == 2) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append("\ncommerceScene 是否空？:");
        IMChatExt chatExt2 = this.d.getChatExt();
        if (chatExt2 != null) {
            str2 = chatExt2.commerceScene;
        }
        sb.append(str2);
        sb.append("\ngetRequestScene(): ");
        sb.append(LJIILLIIL());
        IMLog.e("SingleSendUserActionServiceLogic", StringBuilderCache.release(sb));
    }

    public final void LJIJ(final UserActionType userActionType) {
        String uid;
        final Conversation conversationLJII;
        String conversationId;
        boolean z;
        IMUser fromUser = this.d.getFromUser();
        if (fromUser == null) {
            return;
        }
        if (!fromUser.isFake() && (uid = fromUser.getUid()) != null && uid.length() != 0) {
            if ((this.g || userActionType.getValue() != 1) && (conversationLJII = C1723450uqC.LIZ().LJII(this.d.getConversationId())) != null && !conversationLJII.isTemp() && (conversationId = conversationLJII.getConversationId()) != null && conversationId.length() != 0) {
                SingleSessionInfo sessionInfo = this.d;
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                if ((sessionInfo.getChatType() == 2 || fromUser.isEnterpriseEmployee()) && this.g && userActionType == UserActionType.ENTER_CONVERSATION) {
                    BtmSDK btmSDK = BtmSDK.INSTANCE;
                    BtmItemBuilder btmItemBuilder = new BtmItemBuilder("", Boolean.FALSE);
                    btmItemBuilder.setAddBtmChain(true);
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    btmItemBuilder.setBtmChainLength(platformAbility.getEnterprise().LJIJJ());
                    btmItemBuilder.withBtmPage(getInjectionAware().get(LifecycleOwner.class, null));
                    JSONObject btmInfo = btmSDK.createBtmChain(btmItemBuilder.build());
                    if (platformAbility.getEnterprise().LJJIIJZLJL()) {
                        try {
                            JSONObject jSONObjectOptJSONObject = btmInfo.optJSONObject("btm_chain");
                            if (jSONObjectOptJSONObject != null) {
                                jSONObjectOptJSONObject.remove("id");
                            }
                            btmInfo.remove("btm_chain");
                            Result.m1866constructorimpl(btmInfo.put("btm_chain", jSONObjectOptJSONObject));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.roo.servicelogic.sin32", "senusact", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    ConversationInfoServiceLogic conversationInfoServiceLogic = (ConversationInfoServiceLogic) this.e.getValue(this, j[0]);
                    conversationInfoServiceLogic.getClass();
                    Intrinsics.checkNotNullParameter(btmInfo, "btmInfo");
                    ConversationModelImpl conversationModelImpl = conversationInfoServiceLogic.c;
                    if (conversationModelImpl != null) {
                        conversationModelImpl.LJIILLIIL(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("a:btm_tracking", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(btmInfo))), new IRequestListener<Conversation>() { // from class: X.05OH
                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final /* bridge */ /* synthetic */ void onSuccess(Conversation conversation) {
                            }

                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onFailure(IMError iMError) {
                                String statusMsg;
                                InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                                if (iMError != null) {
                                    statusMsg = iMError.getStatusMsg();
                                } else {
                                    statusMsg = null;
                                }
                                C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                                c1849320y7D.LJJIFFI("error_msg", statusMsg);
                                C1866710yZG.LJFF("btm_extr_fail", c1849320y7D.builder());
                            }
                        });
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                SingleSessionInfo singleSessionInfo = this.d;
                UserActionType userActionType2 = UserActionType.ENTER_CONVERSATION;
                if (userActionType == userActionType2) {
                    z = true;
                } else {
                    z = false;
                }
                C1724780usL.LIZIZ(linkedHashMap, singleSessionInfo, fromUser, z, !this.g);
                if (this.g && userActionType == userActionType2) {
                    this.g = false;
                }
                if (userActionType == userActionType2) {
                    C1724780usL.LIZ(linkedHashMap, this.d, 1);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sendUserAction do send, action: ");
                sb.append(userActionType);
                IMLog.i("SingleSendUserActionServiceLogic", StringBuilderCache.release(sb));
                MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
                String conversationId2 = conversationLJII.getConversationId();
                Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
                messageOperatorImplLIZ.LJIIJ(userActionType, conversationId2, linkedHashMap, new IRequestListener<SendUserActionResponseBody>() { // from class: X.0upD
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("SendUserAction onFailure, action: ");
                        sb2.append(userActionType);
                        IMLog.e("SingleSendUserActionServiceLogic", StringBuilderCache.release(sb2));
                        this.LJIIZILJ(userActionType);
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(SendUserActionResponseBody sendUserActionResponseBody) {
                        List<ImActionInfo> list;
                        SendUserActionResponseBody sendUserActionResponseBody2 = sendUserActionResponseBody;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("sendUserAction onSuccess, action: ");
                        sb2.append(userActionType);
                        IMLog.i("SingleSendUserActionServiceLogic", StringBuilderCache.release(sb2));
                        if (sendUserActionResponseBody2 != null && sendUserActionResponseBody2.action_type != null && (list = sendUserActionResponseBody2.actions) != null && !list.isEmpty()) {
                            UserActionType action_type = sendUserActionResponseBody2.action_type;
                            Intrinsics.checkNotNullExpressionValue(action_type, "action_type");
                            List<ImActionInfo> actions = sendUserActionResponseBody2.actions;
                            Intrinsics.checkNotNullExpressionValue(actions, "actions");
                            Conversation conversation = conversationLJII;
                            SingleSendUserActionServiceLogic singleSendUserActionServiceLogic = this;
                            if (!C1730290v1E.LIZ(action_type, actions, conversation, (ListLogicApi) singleSendUserActionServiceLogic.h.getValue(singleSendUserActionServiceLogic, SingleSendUserActionServiceLogic.j[2])) || this.c.getLoadingByHalfScreen()) {
                                this.LJIIZILJ(userActionType);
                                return;
                            }
                            return;
                        }
                        this.LJIIZILJ(userActionType);
                    }
                });
                return;
            }
            return;
        }
        IMLog.e("SingleSendUserActionServiceLogic", "sendUserAction but user is fake or uid is null");
    }
}
