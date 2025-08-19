package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble;

import X.AbstractC1754990vf4;
import X.C0FF8;
import X.C0FXC;
import X.C1723450uqC;
import X.C1754620veT;
import X.C20852316c2;
import X.C20852416c3;
import X.C20852516c4;
import X.C562980Lvp;
import X.InterfaceC1710110uUg;
import Y.ACListenerS40S0100000_2;
import Y.AComparatorS56S0000000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.utils.GroupAIDoubleHelper;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.im.sdk.model.AIDoubleTopic;
import com.ss.android.ugc.aweme.im.sdk.model.AIDoubleTopicResponse;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.ALambdaS979S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes38.dex */
public final class AIDoubleManageDialog extends BaseBottomShareDialog implements InterfaceC1710110uUg {
    public static final C20852416c3 Companion = new Object() { // from class: X.16c3
    };
    public AvatarImageView aiAvatar;
    public DuxTextView aiDes;
    public RemoteImageView aiIcon;
    public DuxTextView aiName;
    public DuxTextView aiTopic;
    public IMUser botUser;
    public AbstractC1754990vf4 conversationModel;
    public IMUser creatorUser;
    public List<AIDoubleTopic> currentShowTopic;
    public ImageView ivTopicEdit;
    public final C20852316c2 params;
    public DuxTextView tvAction;

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public int getContentResId() {
        return R.layout.__res_0x7f0d16ec;
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ int getSortSeq() {
        return 0;
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onAddMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onCreateConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onDissolveConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onLeaveConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onLoadMember2(String str, List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onPreloadMember(Map map) {
        IConversationObserver.CC.$default$onPreloadMember(this, map);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onRemoveMembers(List list) {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
        IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        return IConversationObserver.CC.$default$onUpdateConversation(this, conversation, updateConversationInfo);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i) {
        IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public /* bridge */ /* synthetic */ void onUpdateMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
    }

    public final C20852316c2 getParams() {
        return this.params;
    }

    private final void updateGroupAISwitch() {
        C1723450uqC.LIZ().LJII(this.params.LIZJ);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        AbstractC1754990vf4 abstractC1754990vf4 = this.conversationModel;
        if (abstractC1754990vf4 != null) {
            abstractC1754990vf4.LJIIL();
        }
    }

    public final void changeGroupAIState() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C20852316c2 c20852316c2 = this.params;
        GroupAIDoubleHelper.LIZ(context, c20852316c2.LIZJ, false, c20852316c2.LIZLLL, "AIDoubleManageDialog", new ALambdaS926S0100000_42(this, 259));
    }

    public final void clickClose() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.title("确认关闭AI分身功能");
        duxAlertDialogBuilder.message("关闭后群成员将无法在群内与 AI 分身聊天");
        duxAlertDialogBuilder.positiveButton("确认", new ALambdaS979S0100000_42(this, 43));
        duxAlertDialogBuilder.negativeButton("取消", AFLambdaS417S0000000_4.get$arr$(69));
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuilder.LIZ());
    }

    public final void goEditTopics() {
        List<AIDoubleTopic> listSortedWith;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.params.LIZJ);
        Context topActivity = (FragmentActivity) getOwnerActivity();
        if (topActivity == null) {
            topActivity = ActivityStack.getTopActivity();
        }
        if (conversationLJII != null && this.botUser != null && this.params.LJ != null && (topActivity instanceof FragmentActivity)) {
            dismiss();
            List<AIDoubleTopic> list = this.params.LJ;
            if (list != null) {
                listSortedWith = CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS56S0000000_2(10));
            } else {
                listSortedWith = null;
            }
            C20852516c4 c20852516c4 = AIDoubleTopicDialog.Companion;
            IMUser iMUser = this.botUser;
            Intrinsics.checkNotNull(iMUser);
            AIDoubleTopicResponse aIDoubleTopicResponse = new AIDoubleTopicResponse();
            aIDoubleTopicResponse.setTopics(listSortedWith);
            c20852516c4.getClass();
            C20852516c4.LIZ(2, conversationLJII, iMUser, aIDoubleTopicResponse).show(((FragmentActivity) topActivity).getSupportFragmentManager(), "AIDoubleTopicDialog");
        }
    }

    public final void updateAIInfo() {
        String nickname;
        AvatarImageView avatarImageView = this.aiAvatar;
        DuxTextView duxTextView = null;
        if (avatarImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aiAvatar");
            avatarImageView = null;
        }
        ImFrescoHelper.LIZ(avatarImageView, C0FXC.LIZIZ(this.botUser), "ImFrescoHelper.bindAvatar1");
        Context context = getContext();
        RemoteImageView remoteImageView = this.aiIcon;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aiIcon");
            remoteImageView = null;
        }
        C562980Lvp.LIZ(context, remoteImageView);
        DuxTextView duxTextView2 = this.aiName;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aiName");
        } else {
            duxTextView = duxTextView2;
        }
        IMUser iMUser = this.botUser;
        if (iMUser == null || (nickname = iMUser.getNickname()) == null) {
            nickname = "";
        }
        duxTextView.setText(nickname);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public void initView() {
        super.initView();
        View viewFindViewById = findViewById(R.id.iv_avatar);
        Intrinsics.checkNotNull(viewFindViewById);
        this.aiAvatar = (AvatarImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.m6d);
        Intrinsics.checkNotNull(viewFindViewById2);
        this.aiIcon = (RemoteImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.tv_name);
        Intrinsics.checkNotNull(viewFindViewById3);
        this.aiName = (DuxTextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id._13__res_0x7f0ab684);
        Intrinsics.checkNotNull(viewFindViewById4);
        this.aiDes = (DuxTextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id._3g1_res_0x7f0abf71);
        Intrinsics.checkNotNull(viewFindViewById5);
        this.aiTopic = (DuxTextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id._1lv_res_0x7f0ab39c);
        Intrinsics.checkNotNull(viewFindViewById6);
        this.tvAction = (DuxTextView) viewFindViewById6;
        this.ivTopicEdit = (ImageView) findViewById(R.id._18i_res_0x7f0ab72d);
        DuxTextView duxTextView = this.tvAction;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvAction");
            duxTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS40S0100000_2(this, 2617));
        ImageView imageView = this.ivTopicEdit;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2618));
        }
        DuxTextView duxTextView2 = this.aiTopic;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aiTopic");
            duxTextView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView2, new ACListenerS40S0100000_2(this, 2619));
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(getMLifecycleOwner()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass4(null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.params.LIZJ);
        if (conversationLJII != null && conversationLJII.isGroupChat()) {
            ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(this.params.LIZJ);
            this.conversationModel = conversationModelImplLIZ;
            conversationModelImplLIZ.LJFF(this);
        }
    }

    public final void updateTopic(List<AIDoubleTopic> list) {
        if (Intrinsics.areEqual(list, this.currentShowTopic)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        if (list != null) {
            for (AIDoubleTopic aIDoubleTopic : list) {
                if (aIDoubleTopic.isSelected()) {
                    sb.append(aIDoubleTopic.getText());
                    sb.append(" ");
                }
            }
        }
        DuxTextView duxTextView = this.aiTopic;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("aiTopic");
            duxTextView = null;
        }
        duxTextView.setText(sb.toString());
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleManageDialog$initView$4", f = "AIDoubleManageDialog.kt", i = {0, 1, 2, 3, 4, 4, 5}, l = {111, 116, BuildConfig.VERSION_CODE, 126, 134, 135}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "$this$launch", "$this$launch", "$this$launch", "creatorUserJob", "$this$launch"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0", "L$1", "L$0"})
    /* renamed from: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleManageDialog$initView$4, reason: invalid class name */
    /* loaded from: classes32.dex */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass4 anonymousClass4 = AIDoubleManageDialog.this.new AnonymousClass4(continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0054  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00d2 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:47:0x0151 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:56:0x01b0 A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instructions count: 466
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleManageDialog.AnonymousClass4.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public void onUpdateConversation(Conversation conversation, int i) {
        updateGroupAISwitch();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIDoubleManageDialog(Context context, C20852316c2 params) {
        super(context, R.style.__res_0x7f1208c9);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        this.params = params;
    }

    public final Object getIMUser(String str, Continuation<? super IMUser> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZIZ = str;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "AIDoubleManageDialog-getInjectIMUser";
        IMUserRepository.LJIILJJIL(userRequestParam, new Function1<IMUser, Unit>() { // from class: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.AIDoubleManageDialog$getIMUser$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(IMUser iMUser) {
                IMUser iMUser2 = iMUser;
                Continuation<IMUser> continuation2 = safeContinuation;
                Result.m1866constructorimpl(iMUser2);
                continuation2.resumeWith(iMUser2);
                return Unit.INSTANCE;
            }
        });
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }
}
