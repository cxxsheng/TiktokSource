package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant;

import X.C0FF8;
import X.C1723450uqC;
import X.C394240FRb;
import X.C397460FbR;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageViewModel$refreshContent$2$loadAssistantAITask$1", f = "GroupAIManageViewModel.kt", i = {}, l = {128}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class GroupAIManageViewModel$refreshContent$2$loadAssistantAITask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends C394240FRb>>, Object> {
    public final /* synthetic */ boolean $enabled;
    public final /* synthetic */ boolean $summarySwitch;
    public int label;
    public final /* synthetic */ GroupAIManageViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupAIManageViewModel$refreshContent$2$loadAssistantAITask$1(GroupAIManageViewModel groupAIManageViewModel, boolean z, boolean z2, Continuation<? super GroupAIManageViewModel$refreshContent$2$loadAssistantAITask$1> continuation) {
        super(2, continuation);
        this.this$0 = groupAIManageViewModel;
        this.$enabled = z;
        this.$summarySwitch = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupAIManageViewModel$refreshContent$2$loadAssistantAITask$1(this.this$0, this.$enabled, this.$summarySwitch, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends C394240FRb>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<C394240FRb>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<C394240FRb>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String conversationId;
        List<String> listEmptyList;
        String conversationId2;
        String localKV;
        Object result = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(result);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(result);
            GroupAIManageViewModel groupAIManageViewModel = this.this$0;
            final boolean z = this.$enabled;
            final boolean z2 = this.$summarySwitch;
            this.label = 1;
            groupAIManageViewModel.getClass();
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
            cancellableContinuationImpl.initCancellability();
            Conversation conversation = groupAIManageViewModel.e;
            final String str = "";
            if (conversation == null || (conversationId = conversation.getConversationId()) == null) {
                conversationId = "";
            }
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(conversationId);
            if (conversationLJII == null || (localKV = conversationLJII.getLocalKV("im:group_available_bots")) == null || (listEmptyList = StringsKt__StringsKt.split$default((CharSequence) localKV, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Conversation conversation2 = groupAIManageViewModel.e;
            if (conversation2 != null && (conversationId2 = conversation2.getConversationId()) != null) {
                str = conversationId2;
            }
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZLLL = listEmptyList;
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "GroupAIManageViewModel-loadAssistantAI";
            IMUserRepository.LJIILLIIL(userRequestParam, new Function1<List<? extends IMUser>, Unit>() { // from class: com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.assistant.GroupAIManageViewModel$loadAssistantAI$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(List<? extends IMUser> list) {
                    List<? extends IMUser> users = list;
                    Intrinsics.checkNotNullParameter(users, "users");
                    CancellableContinuation<List<C394240FRb>> cancellableContinuation = cancellableContinuationImpl;
                    String str2 = str;
                    boolean z3 = z;
                    boolean z4 = z2;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(users, 10));
                    Iterator<T> it = users.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new C394240FRb((IMUser) it.next(), str2, z3, z4, C397460FbR.LIZJ(str2, "a:ai_w_msg"), C397460FbR.LIZJ(str2, "a:ai_lead_spk")));
                    }
                    IMGrowthAsyncExtKt.LJ(cancellableContinuation, arrayList);
                    return Unit.INSTANCE;
                }
            });
            result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return result;
    }
}
