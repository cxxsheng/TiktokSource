package com.ss.android.ugc.aweme.album.importpipeline.processors;

import X.C0RLG;
import X.C0RLH;
import X.C1868270ybm;
import X.C1879620yu5;
import X.C1879630yu6;
import X.C1879660yu9;
import X.C1880220yv3;
import X.C1880290yvA;
import X.C1880310yvC;
import X.C1880570yvc;
import X.C1898770zOy;
import X.C2268221DjV;
import X.C421990GZu;
import X.C756150Tec;
import X.C756160Ted;
import X.InterfaceC1880350yvG;
import android.content.Context;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.importpipeline.EnableTarotV2MockFail;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.album.importpipeline.processors.MetaInfoProcessor$doSyncAfter$2", f = "MetaInfoProcessor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes32.dex */
public final class MetaInfoProcessor$doSyncAfter$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C1879630yu6>, Object> {
    public final /* synthetic */ C1880220yv3 $pipelineContext;
    public final /* synthetic */ C1880570yvc $resource;
    public final /* synthetic */ C1880290yvA $taskContext;
    public int label;
    public final /* synthetic */ MetaInfoProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetaInfoProcessor$doSyncAfter$2(MetaInfoProcessor metaInfoProcessor, C1880290yvA c1880290yvA, C1880220yv3 c1880220yv3, C1880570yvc c1880570yvc, Continuation<? super MetaInfoProcessor$doSyncAfter$2> continuation) {
        super(2, continuation);
        this.this$0 = metaInfoProcessor;
        this.$taskContext = c1880290yvA;
        this.$pipelineContext = c1880220yv3;
        this.$resource = c1880570yvc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MetaInfoProcessor$doSyncAfter$2(this.this$0, this.$taskContext, this.$pipelineContext, this.$resource, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C1879630yu6> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        int i;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.LIZIZ().LIZJ(this.$taskContext);
            C0RLH c0rlhLIZ = C0RLG.LIZ("action_extract_meta_info", this.$pipelineContext.LIZ);
            c0rlhLIZ.LIZ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("resource", this.$resource.toString())));
            C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
            c1868270ybm.LJIIIZ(c0rlhLIZ, this.this$0.LJFF);
            Context context = this.$pipelineContext.LIZIZ;
            C1880570yvc c1880570yvc = this.$resource;
            Uri uri = c1880570yvc.LIZ;
            boolean zLIZIZ = C1880310yvC.LIZIZ(c1880570yvc);
            C1880220yv3 c1880220yv3 = this.$pipelineContext;
            C756160Ted c756160TedLIZLLL = C756150Tec.LIZLLL(context, uri, zLIZIZ, c1880220yv3.LIZ, c1880220yv3.LJ);
            if (c756160TedLIZLLL != null && (EnableTarotV2MockFail.LIZ() & 64) == 0) {
                this.this$0.LJ.put(this.$resource.LIZ, c756160TedLIZLLL);
                this.this$0.LIZIZ().LIZLLL(this.$taskContext);
                C1879630yu6 c1879630yu6 = new C1879630yu6(this.$resource, c756160TedLIZLLL, 2040);
                String str = c756160TedLIZLLL.LJIILLIIL;
                if (str.length() > 0 && C2268221DjV.LIZ().LJLL().LJ(this.$pipelineContext.LIZ).LJI(C1898770zOy.LIZ(str, true), DraftResourceType.INFINI_PREVIEW)) {
                    Uri uriFromFile = Uri.fromFile(C1898770zOy.LIZ(str, true));
                    C1879620yu5 c1879620yu5LJI = c1879630yu6.LJI();
                    Intrinsics.checkNotNull(uriFromFile);
                    c1879620yu5LJI.LIZ(C421990GZu.LIZ(uriFromFile), c756160TedLIZLLL);
                }
                C1880290yvA c1880290yvA = this.$taskContext;
                c1880290yvA.getClass();
                c1880290yvA.LIZLLL = c1879630yu6;
                C1880220yv3 c1880220yv32 = this.$pipelineContext;
                InterfaceC1880350yvG interfaceC1880350yvG = c1880220yv32.LJFF;
                if (interfaceC1880350yvG != null) {
                    interfaceC1880350yvG.LIZ(c1880220yv32, this.this$0.LJFF);
                }
                C1879660yu9.LIZJ("MetaInfoTask", "result: " + c756160TedLIZLLL.toString());
                MetaInfoProcessor metaInfoProcessor = this.this$0;
                C1880570yvc c1880570yvc2 = this.$resource;
                metaInfoProcessor.getClass();
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, MetaInfoProcessor.LJII.getValue(), null, new MetaInfoProcessor$reportMetaInfoTask$1(c1880570yvc2, c756160TedLIZLLL, null), 2, null);
                if (!c756160TedLIZLLL.LJIIL && (i = c756160TedLIZLLL.LJIILL) != 0) {
                    C0RLH c0rlhLIZIZ = C0RLG.LIZIZ(c0rlhLIZ, String.valueOf(i));
                    c0rlhLIZIZ.LIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("resource_meta_info", c756160TedLIZLLL.toString())));
                    c1868270ybm.LJIIIZ(c0rlhLIZIZ, this.this$0.LJFF);
                    return c1879630yu6;
                }
                c1868270ybm.LJIIIZ(C0RLG.LIZJ(c0rlhLIZ), this.this$0.LJFF);
                return c1879630yu6;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MetaDataUtils.extract return null with uri:");
            sb.append(this.$resource.LIZ);
            IllegalStateException illegalStateException = new IllegalStateException(StringBuilderCache.release(sb));
            this.this$0.LIZIZ().LIZIZ(this.$taskContext, illegalStateException);
            C1880220yv3 c1880220yv33 = this.$pipelineContext;
            InterfaceC1880350yvG interfaceC1880350yvG2 = c1880220yv33.LJFF;
            if (interfaceC1880350yvG2 != null) {
                interfaceC1880350yvG2.LIZLLL(c1880220yv33, this.this$0.LJFF, illegalStateException);
            }
            String message = illegalStateException.getMessage();
            if (message == null) {
                message = "";
            }
            C0RLH c0rlhLIZIZ2 = C0RLG.LIZIZ(c0rlhLIZ, message);
            c0rlhLIZIZ2.LIZ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("resource", this.$resource.toString())));
            c1868270ybm.LJIIIZ(c0rlhLIZIZ2, this.this$0.LJFF);
            throw new Exception();
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
