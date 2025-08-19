package com.ss.android.ugc.aweme.im.sdk.core;

import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.core.SessionCacheManager$tryLoadMultiTabSession$1", f = "SessionCacheManager.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class SessionCacheManager$tryLoadMultiTabSession$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public SessionCacheManager$tryLoadMultiTabSession$1(Continuation<? super SessionCacheManager$tryLoadMultiTabSession$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SessionCacheManager$tryLoadMultiTabSession$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            SessionCacheManager$tryLoadMultiTabSession$1$conversations$1 sessionCacheManager$tryLoadMultiTabSession$1$conversations$1 = new SessionCacheManager$tryLoadMultiTabSession$1$conversations$1(null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, sessionCacheManager$tryLoadMultiTabSession$1$conversations$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List list = (List) obj;
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("SessionCacheManager_tryLoadMultiTabSession", true);
        if (list.size() >= 20) {
            z = true;
        } else {
            z = false;
        }
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "SessionCacheManager_tryLoadMultiTabSession", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Boxing.boxLong(traceLog.LIZ)), TuplesKt.to("size", Boxing.boxInt(list.size())), TuplesKt.to("conversationHasMore", Boxing.boxBoolean(z))));
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            Conversation conversation = (Conversation) obj2;
            if (conversation.isDisplayed() && conversation.getUnreadCount() > 0) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Conversation conversation2 = (Conversation) it.next();
            BaseSessionListLogic.Companion.getClass();
            arrayList2.add(BaseSessionListLogic.Companion.LIZ(conversation2, traceLog));
        }
        SessionCacheManager sessionCacheManager = SessionCacheManager.LIZ;
        SessionCacheManager.LIZIZ = new Pair<>(arrayList2, Boxing.boxBoolean(z));
        return Unit.INSTANCE;
    }
}
