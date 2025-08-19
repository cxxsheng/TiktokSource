package com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage;

import X.C0K0Q;
import X.C1709420uTZ;
import X.C1709430uTa;
import X.C1754270vdu;
import X.C1839400xrD;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C580770MjQ;
import X.C580930Mjg;
import X.InterfaceC559030LpS;
import Y.AObjectS151S0100000_13;
import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ImMultiChooseMsgShareSingleMaxCountSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.MsgReportEvent;
import com.ss.android.ugc.aweme.im.business.chat.root.ChatRoomState;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.internal.ILegacyService;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.share.model.ShareBySingleSharePackage;
import com.ss.android.ugc.aweme.im.sdk.share.model.SingleShareMsgConfig;
import com.ss.android.ugc.aweme.im.sdk.share.model.SingleShareMsgItemConfig;
import com.ss.android.ugc.aweme.im.service.model.ShowType;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.utils.report.ReportMsgUtil;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes6.dex */
public class MultiChooseFuncLogic extends NestedRipsLogic<C1709420uTZ> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final C1709430uTa actionParam;
    public final ReadOnlyProperty chatRoomStateServiceLogic$delegate;
    public final ReadOnlyProperty listLogicApi$delegate;
    public final SessionInfo sessionInfo;

    public void putSendMsgAndMsgResponseParams(SharePackage sharePackage) {
    }

    public final C1709430uTa getActionParam() {
        return this.actionParam;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public final boolean canShowMultiShare() {
        C1709430uTa c1709430uTa = this.actionParam;
        if (c1709430uTa != null) {
            return c1709430uTa.b;
        }
        return true;
    }

    public final boolean canShowSingleShare() {
        C1709430uTa c1709430uTa = this.actionParam;
        if (c1709430uTa != null) {
            return c1709430uTa.c;
        }
        return true;
    }

    public final ChatRoomStateServiceLogic getChatRoomStateServiceLogic() {
        return (ChatRoomStateServiceLogic) this.chatRoomStateServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final ListLogicApi getListLogicApi() {
        return (ListLogicApi) this.listLogicApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MultiChooseFuncLogic.class, "chatRoomStateServiceLogic", "getChatRoomStateServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatRoomStateServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MultiChooseFuncLogic.class, "listLogicApi", "getListLogicApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = getChatRoomStateServiceLogic();
        if (chatRoomStateServiceLogic != null) {
            chatRoomStateServiceLogic.LJIILLIIL(new AObjectS151S0100000_13(this, 52));
        }
        getListLogicApi().getSelectedData().observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C0K0Q(new ALambdaS897S0100000_13(this, 193)));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiChooseFuncLogic(InjectionAware injectionAware) {
        this(injectionAware, null);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.MultiChooseFuncLogic$moleShareMerge$1", f = "MultiChooseFuncLogic.kt", i = {2, 2, 2, 2}, l = {135, 142, 196, 220}, m = "invokeSuspend", n = {"moleShareMessageList", MiPushMessage.KEY_CONTENT, "destination$iv$iv", "it"}, s = {"L$0", "L$1", "L$2", "L$4"})
    /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.MultiChooseFuncLogic$moleShareMerge$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Context $context;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public Object L$5;
        public Object L$6;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MultiChooseFuncLogic.this.new AnonymousClass1(this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.MultiChooseFuncLogic$moleShareMerge$1$2", f = "MultiChooseFuncLogic.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.MultiChooseFuncLogic$moleShareMerge$1$2, reason: invalid class name */
        /* loaded from: classes45.dex */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Context $context;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(Context context, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$context = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$context, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    DuxToast.showText(this.$context, R.string.__res_0x7f114a44);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.MultiChooseFuncLogic$moleShareMerge$1$1", f = "MultiChooseFuncLogic.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.MultiChooseFuncLogic$moleShareMerge$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes45.dex */
        public static final class C02711 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Context $context;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02711(Context context, Continuation<? super C02711> continuation) {
                super(2, continuation);
                this.$context = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02711(this.$context, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    String string = this.$context.getString(R.string.__res_0x7f114a3d, Boxing.boxInt(SettingsManager.getInstance().getIntValue("im_multi_choose_msg_mole_share_max", 30)));
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    DuxToast.showText(this.$context, string);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.MultiChooseFuncLogic$moleShareMerge$1$5", f = "MultiChooseFuncLogic.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.MultiChooseFuncLogic$moleShareMerge$1$5, reason: invalid class name */
        public static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Context $context;
            public final /* synthetic */ SharePackage $sharePackage;
            public int label;
            public final /* synthetic */ MultiChooseFuncLogic this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(Context context, SharePackage sharePackage, MultiChooseFuncLogic multiChooseFuncLogic, Continuation<? super AnonymousClass5> continuation) {
                super(2, continuation);
                this.$context = context;
                this.$sharePackage = sharePackage;
                this.this$0 = multiChooseFuncLogic;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass5(this.$context, this.$sharePackage, this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                ShowType showType;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    ILegacyService iLegacyServiceLJFF = C1754270vdu.LJFF();
                    Context context = this.$context;
                    SharePackage sharePackage = this.$sharePackage;
                    Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_method", "chat_forward"));
                    if (C1839400xrD.LIZ()) {
                        showType = ShowType.SHORT_NEW;
                    } else {
                        showType = ShowType.SHORT;
                    }
                    iLegacyServiceLJFF.LJIILL(context, sharePackage, mapMapOf, showType, true, new ALambdaS897S0100000_13(this.this$0, 191));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: Path cross not found for [B:101:0x02ab, B:103:0x02b1], limit reached: 143 */
        /* JADX WARN: Path cross not found for [B:25:0x0073, B:15:0x003d], limit reached: 143 */
        /* JADX WARN: Removed duplicated region for block: B:107:0x02c1  */
        /* JADX WARN: Removed duplicated region for block: B:111:0x0300  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0089  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x009d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:110:0x02fe -> B:99:0x0298). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r30) {
            /*
                Method dump skipped, instructions count: 920
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.multichoosemessage.MultiChooseFuncLogic.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final void moleShareMerge(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AnonymousClass1(context, null), 3, null);
    }

    public final boolean canShareMerge(List<Message> list) {
        if (list.isEmpty()) {
            return false;
        }
        for (Message message : list) {
            if (IMExtensionsKt.isNonNullOrEmpty(message.getExt().get("s:invisible")) || IMExtensionsKt.isNonNullOrEmpty(message.getExt().get("s:visible"))) {
                return false;
            }
        }
        return true;
    }

    public final void report(Context context) {
        List list;
        Activity activity;
        Intrinsics.checkNotNullParameter(context, "context");
        Set<Message> value = getListLogicApi().getSelectedData().getValue();
        if (value != null && (list = CollectionsKt___CollectionsKt.toList(value)) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((Message) obj).getMsgId() > 0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Long.valueOf(((Message) it.next()).getMsgId()));
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            if (arrayList2.size() > ImMultiChooseMsgShareSingleMaxCountSetting.LIZ()) {
                String string = context.getString(R.string.__res_0x7f11489f, Integer.valueOf(ImMultiChooseMsgShareSingleMaxCountSetting.LIZ()));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                DuxToast.showText(context, string);
                return;
            }
            String str = C1848800y6N.LIZ;
            String conversationId = this.sessionInfo.getConversationId();
            String strLJJ = C1854550yFe.LJJ(this.sessionInfo);
            Intrinsics.checkNotNullExpressionValue(strLJJ, "getChatTypeFromSessionInfo(...)");
            C1848800y6N.LLILL(conversationId, strLJJ, "chat", "multi");
            MsgReportEvent msgReportEvent = new MsgReportEvent(arrayList2, this.sessionInfo.getConversationId(), "chat", "multi_select");
            SessionInfo sessionInfo = this.sessionInfo;
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            ReportMsgUtil.LIZLLL(msgReportEvent, sessionInfo, activity);
            C580930Mjg.LIZJ(new Runnable() { // from class: X.0MjO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ChatRoomStateServiceLogic chatRoomStateServiceLogic = this.a.getChatRoomStateServiceLogic();
                    if (chatRoomStateServiceLogic != null) {
                        chatRoomStateServiceLogic.LJIIZILJ(ChatRoomState.NORMAL, null, "long_click_panel");
                    }
                }
            }, 500L);
        }
    }

    public final void singleShareMsg(Context context) {
        List list;
        ShowType showType;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Set<Message> value = getListLogicApi().getSelectedData().getValue();
        if (value != null && (list = CollectionsKt___CollectionsKt.toList(value)) != null && !list.isEmpty()) {
            if (list.size() > ImMultiChooseMsgShareSingleMaxCountSetting.LIZ()) {
                String string = context.getString(R.string.__res_0x7f114a3d, Integer.valueOf(ImMultiChooseMsgShareSingleMaxCountSetting.LIZ()));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                DuxToast.showText(context, string);
                return;
            }
            Map<String, C580770MjQ> multiMsgConfig = getListLogicApi().getMultiMsgConfig();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String uuid = ((Message) it.next()).getUuid();
                Intrinsics.checkNotNull(uuid);
                C580770MjQ c580770MjQ = multiMsgConfig.get(uuid);
                if (c580770MjQ != null) {
                    z = c580770MjQ.LIZ;
                } else {
                    z = false;
                }
                arrayList.add(new SingleShareMsgItemConfig(uuid, z));
            }
            SingleShareMsgConfig singleShareMsgConfig = new SingleShareMsgConfig();
            singleShareMsgConfig.setConversationId(this.sessionInfo.getConversationId());
            singleShareMsgConfig.setList(arrayList);
            singleShareMsgConfig.setChatRoomId(this.sessionInfo.getChatRoomId());
            SharePackage.Builder builder = new SharePackage.Builder();
            builder.itemType("share_by_single");
            builder.LJIIJ.putSerializable("msgIds", singleShareMsgConfig);
            ShareBySingleSharePackage shareBySingleSharePackage = new ShareBySingleSharePackage(builder);
            shareBySingleSharePackage.getExtras().putString("enter_method", "chat_forward");
            shareBySingleSharePackage.getExtras().putString("enter_from", "chat");
            shareBySingleSharePackage.getExtras().putBoolean("hideBottomTips", true);
            putSendMsgAndMsgResponseParams(shareBySingleSharePackage);
            ILegacyService iLegacyServiceLJFF = C1754270vdu.LJFF();
            Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_method", "chat_forward"));
            if (C1839400xrD.LIZ()) {
                showType = ShowType.SHORT_NEW;
            } else {
                showType = ShowType.SHORT;
            }
            iLegacyServiceLJFF.LJIILL(context, shareBySingleSharePackage, mapMapOf, showType, true, new ALambdaS897S0100000_13(this, 194));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiChooseFuncLogic(InjectionAware injectionAware, C1709430uTa c1709430uTa) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.actionParam = c1709430uTa;
        this.chatRoomStateServiceLogic$delegate = getInjectionAware().LJI(this, ChatRoomStateServiceLogic.class, null);
        this.listLogicApi$delegate = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
    }

    public final void mobClickShareMerge(Message message, int i) {
        String str;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (message.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            str = "group";
        } else {
            str = "private";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("chat_type", str);
        if (this.sessionInfo.isSingleChat()) {
            c1849320y7D.LJJIFFI("to_user_id", this.sessionInfo.getSingleChatFromUserId());
        }
        c1849320y7D.LJJIFFI("conversation_id", message.getConversationId());
        c1849320y7D.LJIL(i, "message_cnt");
        c1849320y7D.LJJIFFI("is_combine", ProfileManager.VERSION);
        C1866710yZG.LJFF("multi_message_share", c1849320y7D.builder());
    }
}
