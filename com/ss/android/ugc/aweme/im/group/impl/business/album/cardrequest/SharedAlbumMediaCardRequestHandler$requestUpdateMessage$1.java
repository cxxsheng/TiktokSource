package com.ss.android.ugc.aweme.im.group.impl.business.album.cardrequest;

import X.C0LTB;
import X.C20453114tq;
import X.C393520FOh;
import X.C552560Lf1;
import X.C556850Llw;
import X.C556930Lm4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumDataController;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.album.cardrequest.SharedAlbumMediaCardRequestHandler$requestUpdateMessage$1", f = "SharedAlbumMediaCardRequestHandler.kt", i = {}, l = {54}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class SharedAlbumMediaCardRequestHandler$requestUpdateMessage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $conversationShortId;
    public final /* synthetic */ List<String> $mediaIdList;
    public final /* synthetic */ List<Message> $messages;
    public final /* synthetic */ List<C20453114tq> $requestMessageResponse;
    public int label;
    public final /* synthetic */ SharedAlbumMediaCardRequestHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharedAlbumMediaCardRequestHandler$requestUpdateMessage$1(long j, List<String> list, SharedAlbumMediaCardRequestHandler sharedAlbumMediaCardRequestHandler, List<C20453114tq> list2, List<Message> list3, Continuation<? super SharedAlbumMediaCardRequestHandler$requestUpdateMessage$1> continuation) {
        super(2, continuation);
        this.$conversationShortId = j;
        this.$mediaIdList = list;
        this.this$0 = sharedAlbumMediaCardRequestHandler;
        this.$requestMessageResponse = list2;
        this.$messages = list3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SharedAlbumMediaCardRequestHandler$requestUpdateMessage$1(this.$conversationShortId, this.$mediaIdList, this.this$0, this.$requestMessageResponse, this.$messages, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer numBoxInt;
        C556930Lm4 c556930Lm4;
        Object next;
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
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestUpdateMessage start convId: ");
            sb.append(this.$conversationShortId);
            sb.append(" mediaIdList: ");
            sb.append(this.$mediaIdList);
            C556850Llw.LIZIZ(StringBuilderCache.release(sb));
            SharedAlbumDataController sharedAlbumDataController = SharedAlbumDataController.LIZ;
            long j = this.$conversationShortId;
            List<String> list = this.$mediaIdList;
            this.label = 1;
            sharedAlbumDataController.getClass();
            obj = SharedAlbumDataController.LIZLLL(j, list, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C393520FOh c393520FOh = (C393520FOh) obj;
        List<Message> list2 = this.$messages;
        SharedAlbumMediaCardRequestHandler sharedAlbumMediaCardRequestHandler = this.this$0;
        List<C20453114tq> list3 = this.$requestMessageResponse;
        if (c393520FOh != null && c393520FOh.LIZLLL()) {
            C0LTB c0ltb = (C0LTB) c393520FOh;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("requestUpdateMessage success ");
            List<C556930Lm4> listLJFF = c0ltb.LJFF();
            if (listLJFF != null) {
                numBoxInt = Boxing.boxInt(listLJFF.size());
            } else {
                numBoxInt = null;
            }
            sb2.append(numBoxInt);
            C556850Llw.LIZIZ(StringBuilderCache.release(sb2));
            for (Message message : list2) {
                sharedAlbumMediaCardRequestHandler.getClass();
                String strValueOf = String.valueOf(SharedAlbumMediaCardRequestHandler.LJIILL(message));
                List<C556930Lm4> listLJFF2 = c0ltb.LJFF();
                if (listLJFF2 != null) {
                    Iterator<T> it = listLJFF2.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (Intrinsics.areEqual(((C556930Lm4) next).LJ(), strValueOf)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    c556930Lm4 = (C556930Lm4) next;
                } else {
                    c556930Lm4 = null;
                }
                C552560Lf1.LIZ.LIZIZ(strValueOf, c556930Lm4);
                list3.add(new C20453114tq(sharedAlbumMediaCardRequestHandler, message, c556930Lm4, true, 0L, 56));
            }
        }
        this.this$0.LJIILJJIL(this.$requestMessageResponse);
        return Unit.INSTANCE;
    }
}
