package com.ss.android.ugc.aweme.album.importpipeline.tasks;

import X.C0RLG;
import X.C0RLH;
import X.C1108550eqQ;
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
import X.InterfaceC1880260yv7;
import X.InterfaceC1880350yvG;
import android.content.Context;
import android.net.Uri;
import androidx.collection.RenamedLruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules;
import com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback;
import com.ss.android.ugc.aweme.album.importpipeline.core.TaskInstrumentation;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes32.dex */
public final class MetaInfoTask implements InterfaceC1880260yv7<C1879630yu6> {
    public static final Lazy<CoroutineContext> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(165));
    public final RenamedLruCache<Uri, C756160Ted> LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;

    public MetaInfoTask(RenamedLruCache<Uri, C756160Ted> memoryCache) {
        Intrinsics.checkNotNullParameter(memoryCache, "memoryCache");
        this.LIZ = memoryCache;
        this.LIZIZ = "MetaInfoTask";
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 285));
    }

    @Override // X.InterfaceC1880260yv7
    public final void LIZ(final TaskCallback<C1879630yu6> taskCallback, final C1880290yvA taskContext, final C1880220yv3 pipelineContext) {
        Intrinsics.checkNotNullParameter(taskCallback, "taskCallback");
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        Intrinsics.checkNotNullParameter(pipelineContext, "pipelineContext");
        final C1880570yvc c1880570yvc = taskContext.LIZ;
        C756160Ted c756160Ted = this.LIZ.get(c1880570yvc.LIZ);
        if (c756160Ted != null) {
            C1879660yu9.LIZ("MetaInfoTask", "hit cache, skip");
            TransmitHandler transmitHandler = C1108550eqQ.LIZ;
            C1108550eqQ.LIZ(new MetaInfoTask$process$1(taskCallback), 0.0f, 0.1f);
            C1879630yu6 c1879630yu6 = (C1879630yu6) taskContext.LIZLLL;
            if (c1879630yu6 == null) {
                c1879630yu6 = new C1879630yu6(c1880570yvc, c756160Ted, 2040);
            }
            c1879630yu6.LIZIZ = c756160Ted;
            taskContext.LIZLLL = c1879630yu6;
            taskCallback.onResult(2, c1879630yu6);
            InterfaceC1880350yvG interfaceC1880350yvG = pipelineContext.LJFF;
            if (interfaceC1880350yvG != null) {
                interfaceC1880350yvG.LIZIZ(pipelineContext, this.LIZIZ);
                return;
            }
            return;
        }
        DefaultSchedules.LIZJ().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.album.importpipeline.tasks.MetaInfoTask$process$2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                ((TaskInstrumentation) this.a.LIZJ.getValue()).LIZJ(taskContext);
                C0RLH c0rlhLIZ = C0RLG.LIZ("action_extract_meta_info", pipelineContext.LIZ);
                c0rlhLIZ.LIZ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("resource", c1880570yvc.toString())));
                C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
                c1868270ybm.LJIIIZ(c0rlhLIZ, this.a.LIZIZ);
                Context context = pipelineContext.LIZIZ;
                C1880570yvc c1880570yvc2 = c1880570yvc;
                Uri uri = c1880570yvc2.LIZ;
                boolean zLIZIZ = C1880310yvC.LIZIZ(c1880570yvc2);
                C1880220yv3 c1880220yv3 = pipelineContext;
                C756160Ted c756160TedLIZLLL = C756150Tec.LIZLLL(context, uri, zLIZIZ, c1880220yv3.LIZ, c1880220yv3.LJ);
                if (c756160TedLIZLLL == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("MetaDataUtils.extract return null with uri:");
                    sb.append(c1880570yvc.LIZ);
                    IllegalStateException illegalStateException = new IllegalStateException(StringBuilderCache.release(sb));
                    ((TaskInstrumentation) this.a.LIZJ.getValue()).LIZIZ(taskContext, illegalStateException);
                    taskCallback.onFailure(illegalStateException);
                    C1880220yv3 c1880220yv32 = pipelineContext;
                    InterfaceC1880350yvG interfaceC1880350yvG2 = c1880220yv32.LJFF;
                    if (interfaceC1880350yvG2 != null) {
                        interfaceC1880350yvG2.LIZLLL(c1880220yv32, this.a.LIZIZ, illegalStateException);
                    }
                    String message = illegalStateException.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    C0RLH c0rlhLIZIZ = C0RLG.LIZIZ(c0rlhLIZ, message);
                    c0rlhLIZIZ.LIZ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("resource", c1880570yvc.toString())));
                    c1868270ybm.LJIIIZ(c0rlhLIZIZ, this.a.LIZIZ);
                    return;
                }
                this.a.LIZ.put(c1880570yvc.LIZ, c756160TedLIZLLL);
                ((TaskInstrumentation) this.a.LIZJ.getValue()).LIZLLL(taskContext);
                TransmitHandler transmitHandler2 = C1108550eqQ.LIZ;
                this.a.getClass();
                this.a.getClass();
                C1108550eqQ.LIZ(new AnonymousClass1(taskCallback), 0.0f, 0.1f);
                C1879630yu6 c1879630yu62 = new C1879630yu6(c1880570yvc, c756160TedLIZLLL, 2040);
                String str = c756160TedLIZLLL.LJIILLIIL;
                if (str.length() > 0 && C2268221DjV.LIZ().LJLL().LJ(pipelineContext.LIZ).LJI(C1898770zOy.LIZ(str, true), DraftResourceType.INFINI_PREVIEW)) {
                    Uri uriFromFile = Uri.fromFile(C1898770zOy.LIZ(str, true));
                    C1879620yu5 c1879620yu5LJI = c1879630yu62.LJI();
                    Intrinsics.checkNotNull(uriFromFile);
                    c1879620yu5LJI.LIZ(C421990GZu.LIZ(uriFromFile), c756160TedLIZLLL);
                }
                C1880290yvA c1880290yvA = taskContext;
                c1880290yvA.getClass();
                c1880290yvA.LIZLLL = c1879630yu62;
                taskCallback.onResult(2, c1879630yu62);
                C1880220yv3 c1880220yv33 = pipelineContext;
                InterfaceC1880350yvG interfaceC1880350yvG3 = c1880220yv33.LJFF;
                if (interfaceC1880350yvG3 != null) {
                    interfaceC1880350yvG3.LIZ(c1880220yv33, this.a.LIZIZ);
                }
                C1879660yu9.LIZJ("MetaInfoTask", "result: " + c756160TedLIZLLL.toString());
                MetaInfoTask metaInfoTask = this.a;
                C1880570yvc c1880570yvc3 = c1880570yvc;
                metaInfoTask.getClass();
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, MetaInfoTask.LIZLLL.getValue(), null, new MetaInfoTask$reportMetaInfoTask$1(c1880570yvc3, c756160TedLIZLLL, null), 2, null);
                if (!c756160TedLIZLLL.LJIIL && (i = c756160TedLIZLLL.LJIILL) != 0) {
                    C0RLH c0rlhLIZIZ2 = C0RLG.LIZIZ(c0rlhLIZ, String.valueOf(i));
                    c0rlhLIZIZ2.LIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("resource_meta_info", c756160TedLIZLLL.toString())));
                    c1868270ybm.LJIIIZ(c0rlhLIZIZ2, this.a.LIZIZ);
                    return;
                }
                c1868270ybm.LJIIIZ(C0RLG.LIZJ(c0rlhLIZ), this.a.LIZIZ);
            }

            /* renamed from: com.ss.android.ugc.aweme.album.importpipeline.tasks.MetaInfoTask$process$2$1, reason: invalid class name */
            public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Float, Unit> {
                public AnonymousClass1(Object obj) {
                    super(1, obj, TaskCallback.class, "onProgressUpdate", "onProgressUpdate(F)V", 0);
                }

                public final void invoke(float f) {
                    ((TaskCallback) this.receiver).onProgressUpdate(f);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Float f) {
                    invoke(f.floatValue());
                    return Unit.INSTANCE;
                }
            }
        });
    }
}
