package com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent;

import X.C0FF8;
import X.C0K4F;
import X.C1710510uVK;
import X.C1722740up3;
import X.C1722750up4;
import X.C1722950upO;
import X.C1723450uqC;
import X.C1723480uqF;
import X.C1723490uqG;
import X.C1729700v0H;
import X.C514680K0h;
import android.content.Context;
import android.content.res.Resources;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.notification.BaseOfflineNotificationManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.notification.XiaoMiOfflineNotificationManager;
import com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatTitleLogical;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ConversationInfoServiceLogic;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupConversationQueryServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RecommendGroupInviteCardContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS257S0300000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes29.dex */
public final class GroupTitleLogical extends ChatTitleLogical {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty conversationInfoServiceLogic$delegate;
    public final ReadOnlyProperty groupConversationQueryServiceLogic$delegate;
    public final GroupSessionInfo groupSessionInfo;

    public final ConversationInfoServiceLogic getConversationInfoServiceLogic() {
        return (ConversationInfoServiceLogic) this.conversationInfoServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final GroupConversationQueryServiceLogic getGroupConversationQueryServiceLogic() {
        return (GroupConversationQueryServiceLogic) this.groupConversationQueryServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.feature.title.component.ChatTitleLogical, com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        startGroupTitleNew(this.groupSessionInfo);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void observerDataAfterBootFinish() {
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        if (sessionInfo instanceof GroupSessionInfo) {
            startGroupTitleNew((GroupSessionInfo) sessionInfo);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GroupTitleLogical.class, "groupConversationQueryServiceLogic", "getGroupConversationQueryServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/group/GroupConversationQueryServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GroupTitleLogical.class, "conversationInfoServiceLogic", "getConversationInfoServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ConversationInfoServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreateOpt() throws java.lang.NumberFormatException {
        /*
            r8 = this;
            r2 = r8
            super.onCreateOpt()
            com.ss.android.ugc.aweme.rips.InjectionAware r1 = r2.getInjectionAware()
            java.lang.Class<com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo> r0 = com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo.class
            r7 = 0
            java.lang.Object r3 = r1.get(r0, r7)
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r3 = (com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo) r3
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo
            if (r0 == 0) goto L52
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r3.getConversationId()
            com.bytedance.im.core.model.Conversation r5 = r1.LJII(r0)
            if (r5 == 0) goto L5a
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r5.getCoreInfo()
            if (r0 == 0) goto L5a
            java.lang.String r7 = r0.getName()
        L2d:
            int r0 = r5.getMemberCount()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
        L35:
            java.lang.String r4 = r3.getTempTitle()
            if (r4 == 0) goto L53
            int r0 = r4.length()
            if (r0 <= 0) goto L53
        L41:
            com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupTitleLogical$onCreateOpt$1 r1 = new com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupTitleLogical$onCreateOpt$1
            r1.<init>()
            r2.setState(r1)
            com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.group.GroupConversationQueryServiceLogic r0 = r2.getGroupConversationQueryServiceLogic()
            if (r0 == 0) goto L52
            r0.LJIILLIIL()
        L52:
            return
        L53:
            if (r7 != 0) goto L58
            java.lang.String r4 = ""
            goto L41
        L58:
            r4 = r7
            goto L41
        L5a:
            if (r5 != 0) goto L2d
            r6 = r7
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupTitleLogical.onCreateOpt():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void startGroupTitleNew(com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo r13) {
        /*
            r12 = this;
            X.14qf r1 = X.C1723450uqC.LIZ()
            r2 = r13
            java.lang.String r0 = r2.getConversationId()
            com.bytedance.im.core.model.Conversation r1 = r1.LJII(r0)
            r7 = 0
            if (r1 == 0) goto L53
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r1.getCoreInfo()
            if (r0 == 0) goto L53
            java.lang.String r5 = r0.getName()
        L1a:
            int r0 = r1.getMemberCount()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L22:
            java.lang.String r3 = r2.getTempTitle()
            if (r3 == 0) goto L4c
            int r0 = r3.length()
            if (r0 <= 0) goto L4c
        L2e:
            kotlin.jvm.internal.ALambdaS14S2300000_34 r0 = new kotlin.jvm.internal.ALambdaS14S2300000_34
            r6 = 0
            r1 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r1.setState(r0)
            androidx.lifecycle.LifecycleCoroutineScope r6 = com.ss.android.ugc.aweme.im.business.chat.feature.title.foundation.ExtensionsKt.LIZJ(r1)
            com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupTitleLogical$startGroupTitleNew$2 r9 = new com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupTitleLogical$startGroupTitleNew$2
            r9.<init>(r2, r7)
            r10 = 3
            r8 = r7
            r11 = r7
            kotlinx.coroutines.Job r0 = kotlinx.coroutines.BuildersKt.launch$default(r6, r7, r8, r9, r10, r11)
            r1.setTitleJob(r0)
            return
        L4c:
            if (r5 != 0) goto L51
            java.lang.String r3 = ""
            goto L2e
        L51:
            r3 = r5
            goto L2e
        L53:
            r5 = r7
            if (r1 != 0) goto L1a
            r4 = r7
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupTitleLogical.startGroupTitleNew(com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo):void");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupTitleLogical$startGroupTitleNew$2", f = "GroupChatTitleUI.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.title.compoent.GroupTitleLogical$startGroupTitleNew$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ GroupSessionInfo $groupSessionInfo;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(GroupSessionInfo groupSessionInfo, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$groupSessionInfo = groupSessionInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GroupTitleLogical.this.new AnonymousClass2(this.$groupSessionInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws NumberFormatException {
            MutableLiveData<C1710510uVK> mutableLiveData;
            GroupConversationQueryServiceLogic groupConversationQueryServiceLogic;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                if (!GroupTitleLogical.this.needFirstFrameOpt() && (groupConversationQueryServiceLogic = GroupTitleLogical.this.getGroupConversationQueryServiceLogic()) != null) {
                    groupConversationQueryServiceLogic.LJIILLIIL();
                }
                BaseOfflineNotificationManager c1722750up4 = (BaseOfflineNotificationManager) GroupTitleLogical.this.getInjectionAware().LIZ(BaseOfflineNotificationManager.class, "BaseOfflineNotificationManager");
                if (c1722750up4 == null) {
                    GroupTitleLogical.this.getInjectionAware().get(C1722950upO.class, null).getClass();
                    if (RomUtils.isVivoRom()) {
                        c1722750up4 = new C1723480uqF();
                    } else if (RomUtils.isMiuiRom()) {
                        c1722750up4 = new XiaoMiOfflineNotificationManager();
                    } else if (RomUtils.isOppoRom()) {
                        c1722750up4 = new C1722740up3();
                    } else if (RomUtils.isHonorRom()) {
                        c1722750up4 = new C1723490uqG();
                    } else {
                        c1722750up4 = new C1722750up4();
                    }
                }
                ConversationInfoServiceLogic conversationInfoServiceLogic = GroupTitleLogical.this.getConversationInfoServiceLogic();
                if (conversationInfoServiceLogic != null && (mutableLiveData = conversationInfoServiceLogic.h) != null) {
                    mutableLiveData.observe((LifecycleOwner) GroupTitleLogical.this.getInjectionAware().get(LifecycleOwner.class, null), new C514680K0h(new ALambdaS257S0300000_34(this.$groupSessionInfo, c1722750up4, GroupTitleLogical.this, 5)));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final boolean showTitleCount(String str, String str2) {
        return showTitleCount(C1723450uqC.LIZ().LJII(str), str2);
    }

    public final String interceptTitle(SessionInfo sessionInfo, String str) {
        return interceptTitle(sessionInfo, str, C1723450uqC.LIZ().LJII(sessionInfo.getConversationId()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupTitleLogical(InjectionAware injectionAware, GroupSessionInfo groupSessionInfo) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(groupSessionInfo, "groupSessionInfo");
        this.groupSessionInfo = groupSessionInfo;
        this.groupConversationQueryServiceLogic$delegate = getInjectionAware().LJI(this, GroupConversationQueryServiceLogic.class, null);
        this.conversationInfoServiceLogic$delegate = getInjectionAware().LJI(this, ConversationInfoServiceLogic.class, null);
    }

    public final boolean showTitleCount(Conversation conversation, String str) {
        String string = ((Context) getInjectionAware().get(Context.class, null)).getString(R.string.__res_0x7f11474e);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (ConversationExtKt.LLILZIL(conversation) && Intrinsics.areEqual(str, string)) {
            return false;
        }
        return true;
    }

    private final String generateRecommendFakeTitle(RecommendGroupInviteCardContent recommendGroupInviteCardContent, Conversation conversation) {
        String nickName;
        if (recommendGroupInviteCardContent == null || conversation == null) {
            return null;
        }
        List<RecommendGroupInviteCardContent.MentionUser> recommendUsers = recommendGroupInviteCardContent.getRecommendUsers();
        int i = 0;
        if (recommendUsers == null || recommendUsers.isEmpty()) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        List<RecommendGroupInviteCardContent.MentionUser> recommendUsers2 = recommendGroupInviteCardContent.getRecommendUsers();
        if (recommendUsers2 != null) {
            for (Object obj : recommendUsers2) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                RecommendGroupInviteCardContent.MentionUser mentionUser = (RecommendGroupInviteCardContent.MentionUser) obj;
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                c0ff8.LIZ.LJ = "ChatTitleUI";
                String userId = mentionUser.getUserId();
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LIZ = userId;
                IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
                if (iMUserLJJ != null) {
                    nickName = C1729700v0H.LJIILL(iMUserLJJ, true, "contact.name", conversation.getConversationId());
                } else {
                    nickName = mentionUser.getNickName();
                }
                if (nickName != null) {
                    if (i != 0) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                    sb.append(nickName);
                }
                i = i2;
            }
        }
        return sb.toString();
    }

    public final String interceptTitle(SessionInfo sessionInfo, String str, Conversation conversation) throws Resources.NotFoundException {
        Map<String, String> localExt;
        String str2 = null;
        if (ConversationExtKt.LLLFFI(conversation) && ConversationExtKt.LLJILLL(conversation)) {
            String string = ((Context) getInjectionAware().get(Context.class, null)).getResources().getString(R.string.__res_0x7f1140cf);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String string2 = ((Context) getInjectionAware().get(Context.class, null)).getString(R.string.__res_0x7f11474e);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        if (ConversationExtKt.LLILZIL(conversation) && Intrinsics.areEqual(str, string2)) {
            if (conversation != null && (localExt = conversation.getLocalExt()) != null) {
                str2 = localExt.get("a:s_recommend_group_inivite_card");
            }
            String strGenerateRecommendFakeTitle = generateRecommendFakeTitle((RecommendGroupInviteCardContent) C0K4F.LIZIZ(RecommendGroupInviteCardContent.class, str2), conversation);
            if (strGenerateRecommendFakeTitle != null && strGenerateRecommendFakeTitle.length() != 0) {
                return strGenerateRecommendFakeTitle;
            }
        }
        return str;
    }
}
