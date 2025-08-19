package com.ss.android.ugc.aweme.im.service.sub.sharevideotask;

import X.C1745320vPT;
import X.C20548215Lx;
import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.compatible.ChatRoomKevaConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.service.sub.sharevideotask.ShareVideoTaskManager$deleteNotice$1", f = "ShareVideoTaskManager.kt", i = {0}, l = {263}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class ShareVideoTaskManager$deleteNotice$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $delay;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareVideoTaskManager$deleteNotice$1(boolean z, Continuation<? super ShareVideoTaskManager$deleteNotice$1> continuation) {
        super(2, continuation);
        this.$delay = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ShareVideoTaskManager$deleteNotice$1 shareVideoTaskManager$deleteNotice$1 = new ShareVideoTaskManager$deleteNotice$1(this.$delay, continuation);
        shareVideoTaskManager$deleteNotice$1.L$0 = obj;
        return shareVideoTaskManager$deleteNotice$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            if (this.$delay) {
                this.L$0 = coroutineScope;
                this.label = 1;
                if (DelayKt.delay(2000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        ChatRoomKevaConfig.Companion.getClass();
        ShareTaskRecord shareVideoTask = C20548215Lx.LIZ().getShareVideoTask();
        if (shareVideoTask != null) {
            List<Pair<String, String>> insertNoticeMsgId = shareVideoTask.getInsertNoticeMsgId();
            if (insertNoticeMsgId != null) {
                Iterator<T> it = insertNoticeMsgId.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    try {
                        Message messageLJII = C1745320vPT.LIZ().LJII((String) pair.getFirst(), (String) pair.getSecond());
                        if (messageLJII != null) {
                            BuildersKt__Builders_commonKt.async$default(coroutineScope, Dispatchers.getMain(), null, new ShareVideoTaskManager$deleteNotice$1$1$1$1(messageLJII, null), 2, null);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.se.sub.sharevideotask.ShareVideoTaskManager$deleteNotice$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                        C559630LqQ.LJI(e, false, false, 14);
                    }
                }
            }
            ChatRoomKevaConfig.Companion.getClass();
            C20548215Lx.LIZ().setShareVideoTask(null);
        }
        return Unit.INSTANCE;
    }
}
