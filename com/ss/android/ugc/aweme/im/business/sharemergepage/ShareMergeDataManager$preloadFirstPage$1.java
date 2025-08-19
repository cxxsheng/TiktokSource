package com.ss.android.ugc.aweme.im.business.sharemergepage;

import X.C02AA;
import X.C1745320vPT;
import X.C539460Kyz;
import X.C559630LqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ShareMergeMsgDbModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeItem;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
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
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeDataManager$preloadFirstPage$1", f = "ShareMergeDataManager.kt", i = {}, l = {101, 102}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ShareMergeDataManager$preloadFirstPage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ ShareMergeDataManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareMergeDataManager$preloadFirstPage$1(ShareMergeDataManager shareMergeDataManager, Continuation<? super ShareMergeDataManager$preloadFirstPage$1> continuation) {
        super(2, continuation);
        this.this$0 = shareMergeDataManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShareMergeDataManager$preloadFirstPage$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<ShareMergeItem> listLIZ;
        boolean z;
        List<ShareMergeItem> msgids;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.sharemergepage.ShareMergeDataManager$preloadFirstPage$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadFirstPage fail ");
            sb.append(this.this$0.LIZ.getMsgId());
            IMLog.i(StringBuilderCache.release(sb));
            C559630LqQ.LJI(e, false, false, 12);
            Message message = this.this$0.LIZ;
            int iLIZ = (int) ((C539460Kyz.LIZ() / 1000) - ((ShareMergeDataManager.LIZLLL - 1) * 60));
            if (message != null) {
                message.addLocalExt("share_merge_update_time", String.valueOf(iLIZ));
            }
            C1745320vPT.LIZ().LJIIL(this.this$0.LIZ, false);
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("preloadFirstPage success ");
                sb2.append(this.this$0.LIZ.getMsgId());
                IMLog.LIZ(StringBuilderCache.release(sb2));
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("start preloadFirstPage start ");
            sb3.append(this.this$0.LIZ.getMsgId());
            IMLog.i(StringBuilderCache.release(sb3));
            ShareMergeContent shareMergeContentLJ = this.this$0.LJ();
            if (shareMergeContentLJ != null && (msgids = shareMergeContentLJ.getMsgids()) != null) {
                listLIZ = C02AA.LIZ(0, 15, msgids);
            } else {
                listLIZ = null;
            }
            if (listLIZ != null && !listLIZ.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return Unit.INSTANCE;
            }
            ShareMergeDataManager shareMergeDataManager = this.this$0;
            this.label = 1;
            obj = shareMergeDataManager.LJFF(listLIZ, false, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Pair pair = (Pair) obj;
        List<ShareMergeMsgDbModel> list = (List) pair.getFirst();
        List<Message> list2 = (List) pair.getSecond();
        ShareMergeDataManager shareMergeDataManager2 = this.this$0;
        this.label = 2;
        if (shareMergeDataManager2.LIZIZ(list, list2, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        StringBuilder sb22 = StringBuilderCache.get();
        sb22.append("preloadFirstPage success ");
        sb22.append(this.this$0.LIZ.getMsgId());
        IMLog.LIZ(StringBuilderCache.release(sb22));
        return Unit.INSTANCE;
    }
}
