package com.ss.android.ugc.aweme.album.importpipeline.pipelines;

import X.AbstractC1880440yvP;
import X.C0QQ5;
import X.C1879630yu6;
import X.C1879800yuN;
import X.C1879810yuO;
import X.C1879840yuR;
import X.C1879930yua;
import X.C1879950yuc;
import X.C1880130yuu;
import X.C1880140yuv;
import X.C1880150yuw;
import X.C1880220yv3;
import X.C1880290yvA;
import X.C1880520yvX;
import X.C1880570yvc;
import X.C756160Ted;
import X.InterfaceC1880260yv7;
import X.InterfaceC679290Qdw;
import android.content.Context;
import android.net.Uri;
import androidx.collection.RenamedLruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules;
import com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask;
import com.ss.android.ugc.aweme.album.importpipeline.core.TarotDataSourceStatus;
import com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback;
import com.ss.android.ugc.aweme.album.importpipeline.processors.BarrierType;
import com.ss.android.ugc.aweme.album.importpipeline.tasks.MetaInfoTask;
import com.ss.android.ugc.aweme.album.importpipeline.tasks.metadata.MetaDataPreLoadTask$handleResult$1;
import com.ss.android.ugc.aweme.album.importpipeline.tasks.video.VideoCompileTask;
import com.ss.android.ugc.aweme.album.importpipeline.tasks.video.VideoToImageTask$handleResult$2;
import com.ss.android.ugc.aweme.album.importpipeline.tasks.video.VideoToImageTask$handleResult$4;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.port.in.publish.IMetadataCacheManager$MediaType;
import com.ss.android.ugc.aweme.publish.EditorNextStepOpt;
import com.ss.android.ugc.aweme.publish.PublishFailOpt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class MixContentPipeline implements InterfaceC679290Qdw<C1879630yu6> {
    public final String LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final Boolean LIZLLL;
    public final RenamedLruCache<Uri, C756160Ted> LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    @Override // X.InterfaceC679290Qdw
    public final void cancel() {
        ((C1880220yv3) this.LJI.getValue()).LIZ();
        C1880220yv3 c1880220yv3 = (C1880220yv3) this.LJI.getValue();
        c1880220yv3.getClass();
        Iterator it = new ArrayList(c1880220yv3.LJI).iterator();
        while (it.hasNext()) {
            ((C0QQ5) it.next()).close();
        }
        this.LJ.evictAll();
    }

    @Override // X.InterfaceC679290Qdw
    public final void LIZ(BarrierType barrierType) {
        Intrinsics.checkNotNullParameter(barrierType, "barrierType");
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [X.0yv4] */
    /* JADX WARN: Type inference failed for: r13v2, types: [X.0yv6] */
    /* JADX WARN: Type inference failed for: r14v0, types: [X.0yv5] */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.0yuS] */
    @Override // X.InterfaceC679290Qdw
    public final C0QQ5<C1879630yu6> LIZJ(C1880570yvc resource) {
        boolean z;
        Intrinsics.checkNotNullParameter(resource, "resource");
        final C1880290yvA c1880290yvA = new C1880290yvA(resource);
        if (PublishFailOpt.LIZ().getAiImageExpandTaskOpt() && EditorNextStepOpt.LIZ().getMetadataReadOpt()) {
            z = false;
        } else {
            z = true;
        }
        AFLambdaS395S0000000_37 aFLambdaS395S0000000_37 = AFLambdaS395S0000000_37.get$arr$(49);
        final MetaInfoTask metaInfoTask = (MetaInfoTask) this.LJFF.getValue();
        InterfaceC1880260yv7 interfaceC1880260yv7 = new AbstractTarotTask<C1879630yu6>(metaInfoTask) { // from class: X.0yuS
            @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask
            public final String LIZLLL() {
                return "MetaDataPreLoadTask";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(metaInfoTask);
                Intrinsics.checkNotNullParameter(metaInfoTask, "dependencyTask");
            }

            @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask
            public final void LIZJ(TaskCallback<C1879630yu6> taskCallback, C1879630yu6 c1879630yu6, int i, final C1880290yvA taskContext, final C1880220yv3 pipelineContext) {
                final C1879630yu6 c1879630yu62 = c1879630yu6;
                Intrinsics.checkNotNullParameter(taskCallback, "taskCallback");
                Intrinsics.checkNotNullParameter(taskContext, "taskContext");
                Intrinsics.checkNotNullParameter(pipelineContext, "pipelineContext");
                if (c1879630yu62 != null) {
                    TransmitHandler transmitHandler = C1108550eqQ.LIZ;
                    C1108550eqQ.LIZ(new MetaDataPreLoadTask$handleResult$1(taskCallback), 0.2f, 0.3f);
                    taskCallback.onResult(i, c1879630yu62);
                    DefaultSchedules.LIZJ().execute(new Runnable() { // from class: X.0yuT
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            IMetadataCacheManager$MediaType iMetadataCacheManager$MediaType;
                            try {
                                LIZIZ().LIZJ(taskContext);
                                String string = c1879630yu62.LIZ.LIZ.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                C0TMX c0tmxLJLLILLLL = C2268221DjV.LIZ().LJLLILLLL();
                                if (c1879630yu62.LIZIZ.LJIIL) {
                                    iMetadataCacheManager$MediaType = IMetadataCacheManager$MediaType.IMAGE;
                                } else {
                                    iMetadataCacheManager$MediaType = IMetadataCacheManager$MediaType.VIDEO;
                                }
                                c0tmxLJLLILLLL.LIZLLL(new C0TMY(string, iMetadataCacheManager$MediaType, string));
                                C1880220yv3 c1880220yv3 = pipelineContext;
                                InterfaceC1880350yvG interfaceC1880350yvG = c1880220yv3.LJFF;
                                if (interfaceC1880350yvG != null) {
                                    getClass();
                                    interfaceC1880350yvG.LIZ(c1880220yv3, "MetaDataPreLoadTask");
                                }
                                LIZIZ().LIZLLL(taskContext);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.imp2.tas.met9.MetaDataPreLoadTask$handleResult$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                LIZIZ().LIZIZ(taskContext, th);
                            }
                        }
                    });
                }
            }
        };
        if (z) {
            interfaceC1880260yv7 = (InterfaceC1880260yv7) aFLambdaS395S0000000_37.invoke(interfaceC1880260yv7);
        }
        final C1879800yuN c1879800yuN = new C1879800yuN(new C1879950yuc(new C1879840yuR(new C1880520yvX(new C1880130yuu(new C1880150yuw(interfaceC1880260yv7))))));
        final ?? r14 = new InterfaceC1880260yv7<C1879630yu6>(c1879800yuN) { // from class: X.0yv5
            public final InterfaceC1880260yv7<C1879630yu6> LIZ;

            {
                Intrinsics.checkNotNullParameter(c1879800yuN, "inputTask");
                this.LIZ = c1879800yuN;
            }

            @Override // X.InterfaceC1880260yv7
            public final void LIZ(TaskCallback<C1879630yu6> taskCallback, C1880290yvA taskContext, C1880220yv3 pipelineContext) {
                Intrinsics.checkNotNullParameter(taskCallback, "taskCallback");
                Intrinsics.checkNotNullParameter(taskContext, "taskContext");
                Intrinsics.checkNotNullParameter(pipelineContext, "pipelineContext");
                this.LIZ.LIZ(taskCallback, taskContext, pipelineContext);
            }
        };
        final MetaInfoTask metaInfoTask2 = (MetaInfoTask) this.LJFF.getValue();
        final AbstractTarotTask<C1879630yu6> abstractTarotTask = new AbstractTarotTask<C1879630yu6>(metaInfoTask2) { // from class: X.0yuV
            @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask
            public final String LIZLLL() {
                return "VideoToImageTask";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(metaInfoTask2);
                Intrinsics.checkNotNullParameter(metaInfoTask2, "inputTask");
            }

            @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask
            public final void LIZJ(TaskCallback<C1879630yu6> taskCallback, C1879630yu6 c1879630yu6, int i, C1880290yvA taskContext, C1880220yv3 pipelineContext) {
                boolean z2;
                C1879630yu6 c1879630yu62 = c1879630yu6;
                Intrinsics.checkNotNullParameter(taskCallback, "taskCallback");
                Intrinsics.checkNotNullParameter(taskContext, "taskContext");
                Intrinsics.checkNotNullParameter(pipelineContext, "pipelineContext");
                if (c1879630yu62 != null) {
                    C1880570yvc c1880570yvc = taskContext.LIZ;
                    if (!c1879630yu62.LIZIZ.LJIIL && r1.LJFF <= 1000) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        LIZIZ().LIZJ(taskContext);
                        try {
                            C756160Ted c756160Ted = c1879630yu62.LIZIZ;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            Uri uriLIZ = C683030Qjy.LIZ(c1880570yvc, c756160Ted, pipelineContext.LIZ);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("video2Image time = ");
                            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                            C1879660yu9.LIZ("shortVideo2Image", StringBuilderCache.release(sb));
                            if (uriLIZ != null) {
                                c1879630yu62.LIZLLL().LJIIJJI = uriLIZ;
                                C756160Ted c756160TedLIZJ = C756150Tec.LIZJ(pipelineContext.LIZIZ, uriLIZ, false, null);
                                if (c756160TedLIZJ != null) {
                                    c1879630yu62.LJI().LIZ(C421990GZu.LIZ(uriLIZ), c756160TedLIZJ);
                                    c1879630yu62.LJI().LIZJ = PageSessionHandleDelay.DEFAULT;
                                }
                                LIZIZ().LIZLLL(taskContext);
                                TransmitHandler transmitHandler = C1108550eqQ.LIZ;
                                C1108550eqQ.LIZ(new VideoToImageTask$handleResult$2(taskCallback), 0.1f, 0.2f);
                                taskCallback.onResult(i | 1, c1879630yu62);
                                InterfaceC1880350yvG interfaceC1880350yvG = pipelineContext.LJFF;
                                if (interfaceC1880350yvG != null) {
                                    interfaceC1880350yvG.LIZ(pipelineContext, "VideoToImageTask");
                                }
                                C754690TcG.LIZIZ(new ALambdaS562S0200000_37(pipelineContext, c1879630yu62, 97));
                                return;
                            }
                            IllegalStateException illegalStateException = new IllegalStateException("shortVideo2Image error");
                            taskCallback.onFailure(illegalStateException);
                            taskCallback.onResult(i, c1879630yu62);
                            InterfaceC1880350yvG interfaceC1880350yvG2 = pipelineContext.LJFF;
                            if (interfaceC1880350yvG2 != null) {
                                interfaceC1880350yvG2.LIZLLL(pipelineContext, "VideoToImageTask", illegalStateException);
                                return;
                            }
                            return;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.imp2.tas.vi.vid164", "hres", "java/lang/Exception", ProfileManager.VERSION);
                            taskCallback.onResult(i, c1879630yu62);
                            LIZIZ().LIZIZ(taskContext, e);
                            InterfaceC1880350yvG interfaceC1880350yvG3 = pipelineContext.LJFF;
                            if (interfaceC1880350yvG3 != null) {
                                interfaceC1880350yvG3.LIZLLL(pipelineContext, "VideoToImageTask", e);
                                return;
                            }
                            return;
                        }
                    }
                    TransmitHandler transmitHandler2 = C1108550eqQ.LIZ;
                    C1108550eqQ.LIZ(new VideoToImageTask$handleResult$4(taskCallback), 0.1f, 0.2f);
                    taskCallback.onResult(i, c1879630yu62);
                    InterfaceC1880350yvG interfaceC1880350yvG4 = pipelineContext.LJFF;
                    if (interfaceC1880350yvG4 != null) {
                        interfaceC1880350yvG4.LIZIZ(pipelineContext, "VideoToImageTask");
                    }
                }
            }
        };
        final C1879810yuO c1879810yuO = new C1879810yuO(new C1879930yua(new C1879840yuR(new C1880520yvX(new C1880140yuv(new VideoCompileTask(new AbstractTarotTask<C1879630yu6>(abstractTarotTask) { // from class: X.0yuS
            @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask
            public final String LIZLLL() {
                return "MetaDataPreLoadTask";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(abstractTarotTask);
                Intrinsics.checkNotNullParameter(abstractTarotTask, "dependencyTask");
            }

            @Override // com.ss.android.ugc.aweme.album.importpipeline.core.AbstractTarotTask
            public final void LIZJ(TaskCallback<C1879630yu6> taskCallback, C1879630yu6 c1879630yu6, int i, final C1880290yvA taskContext, final C1880220yv3 pipelineContext) {
                final C1879630yu6 c1879630yu62 = c1879630yu6;
                Intrinsics.checkNotNullParameter(taskCallback, "taskCallback");
                Intrinsics.checkNotNullParameter(taskContext, "taskContext");
                Intrinsics.checkNotNullParameter(pipelineContext, "pipelineContext");
                if (c1879630yu62 != null) {
                    TransmitHandler transmitHandler = C1108550eqQ.LIZ;
                    C1108550eqQ.LIZ(new MetaDataPreLoadTask$handleResult$1(taskCallback), 0.2f, 0.3f);
                    taskCallback.onResult(i, c1879630yu62);
                    DefaultSchedules.LIZJ().execute(new Runnable() { // from class: X.0yuT
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            IMetadataCacheManager$MediaType iMetadataCacheManager$MediaType;
                            try {
                                LIZIZ().LIZJ(taskContext);
                                String string = c1879630yu62.LIZ.LIZ.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                C0TMX c0tmxLJLLILLLL = C2268221DjV.LIZ().LJLLILLLL();
                                if (c1879630yu62.LIZIZ.LJIIL) {
                                    iMetadataCacheManager$MediaType = IMetadataCacheManager$MediaType.IMAGE;
                                } else {
                                    iMetadataCacheManager$MediaType = IMetadataCacheManager$MediaType.VIDEO;
                                }
                                c0tmxLJLLILLLL.LIZLLL(new C0TMY(string, iMetadataCacheManager$MediaType, string));
                                C1880220yv3 c1880220yv3 = pipelineContext;
                                InterfaceC1880350yvG interfaceC1880350yvG = c1880220yv3.LJFF;
                                if (interfaceC1880350yvG != null) {
                                    getClass();
                                    interfaceC1880350yvG.LIZ(c1880220yv3, "MetaDataPreLoadTask");
                                }
                                LIZIZ().LIZLLL(taskContext);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.imp2.tas.met9.MetaDataPreLoadTask$handleResult$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                LIZIZ().LIZIZ(taskContext, th);
                            }
                        }
                    });
                }
            }
        }))))));
        final ?? r13 = new InterfaceC1880260yv7<C1879630yu6>(c1879810yuO) { // from class: X.0yv6
            public final InterfaceC1880260yv7<C1879630yu6> LIZ;

            {
                Intrinsics.checkNotNullParameter(c1879810yuO, "inputTask");
                this.LIZ = c1879810yuO;
            }

            @Override // X.InterfaceC1880260yv7
            public final void LIZ(TaskCallback<C1879630yu6> taskCallback, C1880290yvA taskContext, C1880220yv3 pipelineContext) {
                Intrinsics.checkNotNullParameter(taskCallback, "taskCallback");
                Intrinsics.checkNotNullParameter(taskContext, "taskContext");
                Intrinsics.checkNotNullParameter(pipelineContext, "pipelineContext");
                this.LIZ.LIZ(taskCallback, taskContext, pipelineContext);
            }
        };
        final ?? r11 = new InterfaceC1880260yv7<C1879630yu6>(r14, r13) { // from class: X.0yv4
            public final InterfaceC1880260yv7<C1879630yu6> LIZ;
            public final InterfaceC1880260yv7<C1879630yu6> LIZIZ;

            {
                Intrinsics.checkNotNullParameter(r14, "imageRootTask");
                Intrinsics.checkNotNullParameter(r13, "videoRootTask");
                this.LIZ = r14;
                this.LIZIZ = r13;
            }

            @Override // X.InterfaceC1880260yv7
            public final void LIZ(final TaskCallback<C1879630yu6> taskCallback, C1880290yvA taskContext, C1880220yv3 pipelineContext) {
                Intrinsics.checkNotNullParameter(taskCallback, "taskCallback");
                Intrinsics.checkNotNullParameter(taskContext, "taskContext");
                Intrinsics.checkNotNullParameter(pipelineContext, "pipelineContext");
                C1880570yvc c1880570yvc = taskContext.LIZ;
                if (C1880310yvC.LIZ(c1880570yvc)) {
                    this.LIZ.LIZ(new AbstractC1880330yvE<C1879630yu6>(taskCallback) { // from class: X.0yvB
                        public final /* synthetic */ TaskCallback<C1879630yu6> LIZIZ;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(taskCallback);
                            this.LIZIZ = taskCallback;
                        }

                        @Override // com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback
                        public final void onResult(int i, Object obj) {
                            if (obj != null) {
                                this.LIZIZ.onResult(i, obj);
                            }
                        }
                    }, taskContext, pipelineContext);
                } else {
                    if (!C1880310yvC.LIZIZ(c1880570yvc)) {
                        return;
                    }
                    this.LIZIZ.LIZ(new AbstractC1880330yvE<C1879630yu6>(taskCallback) { // from class: X.0yvB
                        public final /* synthetic */ TaskCallback<C1879630yu6> LIZIZ;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(taskCallback);
                            this.LIZIZ = taskCallback;
                        }

                        @Override // com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback
                        public final void onResult(int i, Object obj) {
                            if (obj != null) {
                                this.LIZIZ.onResult(i, obj);
                            }
                        }
                    }, taskContext, pipelineContext);
                }
            }
        };
        final C1880220yv3 c1880220yv3 = (C1880220yv3) this.LJI.getValue();
        AbstractC1880440yvP<C1879630yu6> abstractC1880440yvP = new AbstractC1880440yvP<C1879630yu6>(r11, c1880290yvA, c1880220yv3) { // from class: X.0yvR
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LJ);
                sb.append(' ');
                sb.append(this.LIZLLL);
                return StringBuilderCache.release(sb);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                new C1880420yvN<T>(r11, c1880290yvA, c1880220yv3) { // from class: X.0yvP
                    public final InterfaceC1880260yv7<T> LJII;
                    public final C1880290yvA LJIIIIZZ;

                    @Override // X.C1880420yvN, X.C0QQ5
                    public final void close() {
                        super.close();
                        if (this.LIZIZ && !LIZLLL()) {
                            C1880290yvA c1880290yvA2 = this.LJIIIIZZ;
                            if (!c1880290yvA2.LIZJ) {
                                c1880290yvA2.LIZJ = true;
                                Iterator it = new ArrayList(c1880290yvA2.LIZIZ).iterator();
                                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                while (it.hasNext()) {
                                    ((InterfaceC1880320yvD) it.next()).onCancel();
                                }
                            }
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(r11, "task");
                        Intrinsics.checkNotNullParameter(c1880290yvA, "taskContext");
                        Intrinsics.checkNotNullParameter(c1880220yv3, "pipelineContext");
                        this.LJII = r11;
                        this.LJIIIIZZ = c1880290yvA;
                        r11.LIZ(new TaskCallback<T>(this) { // from class: X.0yvO
                            public final /* synthetic */ AbstractC1880440yvP<T> LIZ;

                            @Override // com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback
                            public final void onCancel() {
                            }

                            {
                                this.LIZ = this;
                            }

                            @Override // com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback
                            public final void onFailure(Throwable t2) {
                                Intrinsics.checkNotNullParameter(t2, "t");
                                AbstractC1880440yvP<T> abstractC1880440yvP2 = this.LIZ;
                                abstractC1880440yvP2.getClass();
                                abstractC1880440yvP2.LJII(t2);
                            }

                            @Override // com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback
                            public final void onProgressUpdate(float f) {
                                final AbstractC1880440yvP<T> abstractC1880440yvP2 = this.LIZ;
                                synchronized (abstractC1880440yvP2) {
                                    if (!abstractC1880440yvP2.LIZIZ && abstractC1880440yvP2.LIZ == TarotDataSourceStatus.IN_PROGRESS) {
                                        if (f > abstractC1880440yvP2.LIZJ) {
                                            abstractC1880440yvP2.LIZJ = f;
                                        }
                                        Iterator<InterfaceC1880400yvL<T>> it = abstractC1880440yvP2.LJI.iterator();
                                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                        while (it.hasNext()) {
                                            final InterfaceC1880400yvL<T> next = it.next();
                                            DefaultSchedules.LIZ().execute(new Runnable() { // from class: X.0yvT
                                                public CallbackRunnable _d_p;

                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    next.LIZJ(abstractC1880440yvP2);
                                                }
                                            });
                                        }
                                    }
                                }
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // com.ss.android.ugc.aweme.album.importpipeline.core.TaskCallback
                            public final void onResult(int i, Object obj) {
                                boolean z2;
                                TarotDataSourceStatus tarotDataSourceStatus;
                                TarotDataSourceStatus tarotDataSourceStatus2;
                                AbstractC1880440yvP<T> abstractC1880440yvP2 = this.LIZ;
                                abstractC1880440yvP2.getClass();
                                if ((i & 1) != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                abstractC1880440yvP2.LIZLLL = i | abstractC1880440yvP2.LIZLLL;
                                C0UAS c0uas = C0UAS.LIZIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("isClosed:");
                                sb.append(abstractC1880440yvP2.LIZIZ);
                                sb.append(", sourceStatus:");
                                sb.append(abstractC1880440yvP2.LIZ);
                                sb.append(", stageStatus:");
                                sb.append(abstractC1880440yvP2.LIZLLL);
                                C1G59.LJIILIIL(c0uas, StringBuilderCache.release(sb));
                                synchronized (abstractC1880440yvP2) {
                                    if (!abstractC1880440yvP2.LIZIZ && (((tarotDataSourceStatus = abstractC1880440yvP2.LIZ) == (tarotDataSourceStatus2 = TarotDataSourceStatus.IN_PROGRESS) || (abstractC1880440yvP2.LIZLLL & 4) != 0) && (tarotDataSourceStatus == tarotDataSourceStatus2 || (abstractC1880440yvP2.LIZLLL & 32) != 0))) {
                                        if (z2) {
                                            abstractC1880440yvP2.LIZ = TarotDataSourceStatus.SUCCESS;
                                            abstractC1880440yvP2.LIZJ = 1.0f;
                                        }
                                        abstractC1880440yvP2.LJ = obj;
                                        abstractC1880440yvP2.LJI();
                                    }
                                }
                            }
                        }, c1880290yvA, c1880220yv3);
                    }
                };
                Intrinsics.checkNotNullParameter(r11, "task");
                Intrinsics.checkNotNullParameter(c1880290yvA, "taskContext");
                Intrinsics.checkNotNullParameter(c1880220yv3, "pipelineContext");
            }
        };
        C1880220yv3 c1880220yv32 = (C1880220yv3) this.LJI.getValue();
        c1880220yv32.getClass();
        c1880220yv32.LJII = false;
        synchronized (c1880220yv32) {
            c1880220yv32.LJI.add(abstractC1880440yvP);
        }
        return abstractC1880440yvP;
    }

    @Override // X.InterfaceC679290Qdw
    public final void LIZIZ(BarrierType barrierType, TarotProcessorScene barrierAfter) {
        Intrinsics.checkNotNullParameter(barrierType, "barrierType");
        Intrinsics.checkNotNullParameter(barrierAfter, "barrierAfter");
    }

    public MixContentPipeline(String creationId, Context context, Integer num, String str, Boolean bool) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = creationId;
        this.LIZIZ = num;
        this.LIZJ = str;
        this.LIZLLL = bool;
        this.LJ = new RenamedLruCache<>(50);
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 283));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS562S0200000_37(this, context, 94));
    }
}
