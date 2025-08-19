package com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat.mention2group;

import X.C1053070dOw;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.comment.keyboard.refactor.groupchat.mention2group.Mention2GroupViewModel$queryOnlyMentionSocialGroup$1", f = "Mention2GroupViewModel.kt", i = {0}, l = {124}, m = "invokeSuspend", n = {"isHide"}, s = {"L$0"})
/* loaded from: classes5.dex */
public final class Mention2GroupViewModel$queryOnlyMentionSocialGroup$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Boolean $isChecked;
    public final /* synthetic */ String $uid;
    public Object L$0;
    public int label;
    public final /* synthetic */ Mention2GroupViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Mention2GroupViewModel$queryOnlyMentionSocialGroup$1(Mention2GroupViewModel mention2GroupViewModel, String str, Boolean bool, Continuation<? super Mention2GroupViewModel$queryOnlyMentionSocialGroup$1> continuation) {
        super(2, continuation);
        this.this$0 = mention2GroupViewModel;
        this.$uid = str;
        this.$isChecked = bool;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Mention2GroupViewModel$queryOnlyMentionSocialGroup$1(this.this$0, this.$uid, this.$isChecked, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.BooleanRef booleanRef;
        ArrayList arrayList;
        List list;
        List list2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                booleanRef = (Ref.BooleanRef) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            booleanRef = new Ref.BooleanRef();
            booleanRef.element = true;
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            Mention2GroupViewModel$queryOnlyMentionSocialGroup$1$response$1 mention2GroupViewModel$queryOnlyMentionSocialGroup$1$response$1 = new Mention2GroupViewModel$queryOnlyMentionSocialGroup$1$response$1(this.this$0, this.$uid, this.$isChecked, booleanRef, null);
            this.L$0 = booleanRef;
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, mention2GroupViewModel$queryOnlyMentionSocialGroup$1$response$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Pair pair = (Pair) obj;
        StringBuilder sb = new StringBuilder("zyh comment Mention2GroupModule querry response ");
        Set set = null;
        if (pair != null && (list2 = (List) pair.getFirst()) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((Conversation) it.next()).getConversationId());
            }
        } else {
            arrayList = null;
        }
        sb.append(arrayList);
        C1053070dOw.LIZIZ(sb.toString()).LIZLLL();
        Mention2GroupViewModel mention2GroupViewModel = this.this$0;
        boolean z = booleanRef.element;
        if (pair != null) {
            list = (List) pair.getFirst();
            set = (Set) pair.getSecond();
        } else {
            list = null;
        }
        mention2GroupViewModel.pl1(list, set, z);
        return Unit.INSTANCE;
    }
}
