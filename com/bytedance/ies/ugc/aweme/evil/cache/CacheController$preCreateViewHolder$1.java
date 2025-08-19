package com.bytedance.ies.ugc.aweme.evil.cache;

import X.AbstractC1868520ycB;
import X.C1871950yhi;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.evil.engine.PreCreateViewMode;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import com.bytedance.ies.ugc.aweme.evil.widget.EvilImageWidget;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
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

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.cache.CacheController$preCreateViewHolder$1", f = "EvilCacher.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class CacheController$preCreateViewHolder$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ List $evilWidgeNames;
    public final /* synthetic */ PreCreateViewMode $preCreateViewMode;
    public int label;
    public final /* synthetic */ CacheController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CacheController$preCreateViewHolder$1(CacheController cacheController, List list, PreCreateViewMode preCreateViewMode, Context context, Continuation continuation) {
        super(2, continuation);
        this.this$0 = cacheController;
        this.$evilWidgeNames = list;
        this.$preCreateViewMode = preCreateViewMode;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new CacheController$preCreateViewHolder$1(this.this$0, this.$evilWidgeNames, this.$preCreateViewMode, this.$context, completion);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            for (AbstractC1868520ycB abstractC1868520ycB : this.$evilWidgeNames) {
                int i2 = 0;
                if (abstractC1868520ycB instanceof C1871950yhi) {
                    i = 20;
                } else if (abstractC1868520ycB instanceof EvilImageWidget) {
                    i = 10;
                } else if (this.$preCreateViewMode != PreCreateViewMode.IMPORTANT) {
                    i = 5;
                }
                do {
                    Boxing.boxInt(i2).intValue();
                    try {
                        NodeHolder nodeHolderLIZ = abstractC1868520ycB.LIZ(this.$context);
                        ConcurrentLinkedQueue<NodeHolder> concurrentLinkedQueue = (ConcurrentLinkedQueue) ((LinkedHashMap) this.this$0.LIZJ).get(abstractC1868520ycB.LJFF);
                        if (concurrentLinkedQueue == null) {
                            concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
                            this.this$0.LIZJ.put(abstractC1868520ycB.LJFF, concurrentLinkedQueue);
                        }
                        Boxing.boxBoolean(concurrentLinkedQueue.offer(nodeHolderLIZ));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.evi.ca.CacheController$preCreateViewHolder$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    i2++;
                } while (i2 < i);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
