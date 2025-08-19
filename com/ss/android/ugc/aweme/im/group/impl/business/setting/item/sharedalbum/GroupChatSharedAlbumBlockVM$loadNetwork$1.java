package com.ss.android.ugc.aweme.im.group.impl.business.setting.item.sharedalbum;

import X.C0LTB;
import X.C556930Lm4;
import com.ss.android.ugc.aweme.im.group.impl.business.album.util.SharedAlbumEntrancePreloader;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.group.impl.business.setting.item.sharedalbum.GroupChatSharedAlbumBlockVM$loadNetwork$1", f = "GroupChatSharedAlbumBlockVM.kt", i = {}, l = {73}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class GroupChatSharedAlbumBlockVM$loadNetwork$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ GroupChatSharedAlbumBlockVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupChatSharedAlbumBlockVM$loadNetwork$1(GroupChatSharedAlbumBlockVM groupChatSharedAlbumBlockVM, Continuation<? super GroupChatSharedAlbumBlockVM$loadNetwork$1> continuation) {
        super(2, continuation);
        this.this$0 = groupChatSharedAlbumBlockVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GroupChatSharedAlbumBlockVM$loadNetwork$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<C556930Lm4> listLJFF;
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
            SharedAlbumEntrancePreloader sharedAlbumEntrancePreloader = SharedAlbumEntrancePreloader.LIZ;
            String str = this.this$0.a;
            if (str == null) {
                str = "";
            }
            this.label = 1;
            obj = sharedAlbumEntrancePreloader.LIZIZ(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C0LTB c0ltb = (C0LTB) obj;
        if (c0ltb != null) {
            listLJFF = c0ltb.LJFF();
        } else {
            listLJFF = null;
        }
        this.this$0.Yk1(listLJFF);
        return Unit.INSTANCE;
    }
}
