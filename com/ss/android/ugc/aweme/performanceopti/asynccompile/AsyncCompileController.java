package com.ss.android.ugc.aweme.performanceopti.asynccompile;

import X.C0GHI;
import X.C0T6T;
import X.C1882420yyb;
import X.C1882430yyc;
import X.C1882450yye;
import X.C1G59;
import X.C502410JgK;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.wave.core.WaveException;
import com.bytedance.wave.core.WaveNet;
import com.bytedance.wave.core.WaveNetKt;
import com.bytedance.wave.core.WaveNode;
import com.bytedance.wave.kit.PerformanceMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.performanceopti.asynccompile.AsyncCompileController;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseException;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.wavepublish.wavetools.TEAReporter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS143S1100000_18;
import kotlin.jvm.internal.ALambdaS25S2000000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS69S1000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AsyncCompileController {
    public static final AsyncCompileController LIZ = new AsyncCompileController();
    public static final Map<String, WaveNet> LIZIZ = new LinkedHashMap();

    public static void LJII(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AsyncCompile | ");
        sb.append(msg);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
    }

    public static void LJIIIIZZ(String str) {
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AsyncCompile | ");
        sb.append(str);
        C1G59.LJI(c0ghi, StringBuilderCache.release(sb));
    }

    public final synchronized void LIZ(String creationIdKey) {
        Intrinsics.checkNotNullParameter(creationIdKey, "creationIdKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancel creationIdKey:");
        sb.append(creationIdKey);
        LJII(StringBuilderCache.release(sb));
        WaveNet waveNetRemove = LIZIZ.remove(creationIdKey);
        if (waveNetRemove != null) {
            waveNetRemove.LIZIZ(null);
        }
    }

    public static WaveNet LJ(final String str) {
        WaveNode waveNode = new WaveNode(AsyncCompileNodeTag.SAVE_LOCAL_COMPILE, AFLambdaS335S0000000_37.get$arr$(570));
        WaveNode waveNode2 = new WaveNode(AsyncCompileNodeTag.PUBLISH, AFLambdaS335S0000000_37.get$arr$(569));
        WaveNode waveNode3 = new WaveNode(AsyncCompileNodeTag.SAVE_LOCAL, AFLambdaS316S0000000_18.get$arr$(140));
        WaveNode waveNode4 = new WaveNode(AsyncCompileNodeTag.EXAMINE, AFLambdaS335S0000000_37.get$arr$(568));
        WaveNode waveNode5 = new WaveNode(AsyncCompileNodeTag.DATA_CLEAN, AFLambdaS316S0000000_18.get$arr$(139));
        WaveNet waveNet = new WaveNet("AsyncCompile", waveNode, waveNode2, waveNode4);
        waveNode3.LIZ(waveNode, waveNode2);
        waveNode5.LIZ(waveNode4, waveNode3);
        WaveNetKt.LIZ(waveNet, new ALambdaS69S1000000_18(str, 2));
        waveNet.LIZ(new PerformanceMonitor(waveNet.LJII, String.valueOf(waveNet.hashCode()), new TEAReporter()));
        waveNet.LIZ(new C0T6T() { // from class: X.0TZ6
            @Override // X.C0T6T
            public final void LIZIZ(Object sourceTag, AbstractC745160T4t cause, int i, int i2) {
                Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
                Intrinsics.checkNotNullParameter(cause, "cause");
            }

            @Override // X.C0T6T
            public final void LIZLLL(Object sourceTag, C0T42 args) {
                Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
                Intrinsics.checkNotNullParameter(args, "args");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, "AsyncCompile", 2);
            }

            @Override // X.C0T6T
            public final void LIZJ(Object sourceTag, WaveException error, int i, int i2) {
                Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
                Intrinsics.checkNotNullParameter(error, "error");
                AsyncCompileController.LIZIZ.remove(str);
            }

            @Override // X.C0T6T
            public final void LJ(int i, int i2, Object sourceTag, Object obj, boolean z) {
                Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
                AsyncCompileController.LIZIZ.remove(str);
            }
        });
        return waveNet;
    }

    public static WaveNet LJFF(final String str) {
        WaveNode waveNode = new WaveNode(AsyncCompileNodeTag.SAVE_LOCAL_COMPILE, AFLambdaS335S0000000_37.get$arr$(573));
        WaveNode waveNode2 = new WaveNode(AsyncCompileNodeTag.PUBLISH, AFLambdaS335S0000000_37.get$arr$(572));
        WaveNode waveNode3 = new WaveNode(AsyncCompileNodeTag.SAVE_LOCAL, AFLambdaS316S0000000_18.get$arr$(142));
        WaveNode waveNode4 = new WaveNode(AsyncCompileNodeTag.EXAMINE, AFLambdaS335S0000000_37.get$arr$(571));
        WaveNode waveNode5 = new WaveNode(AsyncCompileNodeTag.DATA_CLEAN, AFLambdaS316S0000000_18.get$arr$(141));
        WaveNet waveNet = new WaveNet("AsyncCompile", waveNode, waveNode2, waveNode4);
        waveNode3.LIZ(waveNode, waveNode2);
        waveNode5.LIZ(waveNode4, waveNode3);
        WaveNetKt.LIZ(waveNet, new ALambdaS69S1000000_18(str, 3));
        waveNet.LIZ(new PerformanceMonitor(waveNet.LJII, String.valueOf(waveNet.hashCode()), new TEAReporter()));
        waveNet.LIZ(new C0T6T() { // from class: X.0TZ7
            @Override // X.C0T6T
            public final void LIZIZ(Object sourceTag, AbstractC745160T4t cause, int i, int i2) {
                Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
                Intrinsics.checkNotNullParameter(cause, "cause");
            }

            @Override // X.C0T6T
            public final void LIZLLL(Object sourceTag, C0T42 args) {
                Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
                Intrinsics.checkNotNullParameter(args, "args");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null, "AsyncCompile", 2);
            }

            @Override // X.C0T6T
            public final void LIZJ(Object sourceTag, WaveException error, int i, int i2) {
                Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
                Intrinsics.checkNotNullParameter(error, "error");
                AsyncCompileController.LIZIZ.remove(str);
            }

            @Override // X.C0T6T
            public final void LJ(int i, int i2, Object sourceTag, Object obj, boolean z) {
                Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
                AsyncCompileController.LIZIZ.remove(str);
            }
        });
        return waveNet;
    }

    public final synchronized void LJIIJJI(final String creationIdKey, final boolean z) {
        Intrinsics.checkNotNullParameter(creationIdKey, "creationIdKey");
        LIZLLL(creationIdKey, "saveLocalCompileDone", new Function1<WaveNet, Unit>() { // from class: com.ss.android.ugc.aweme.performanceopti.asynccompile.AsyncCompileController$saveLocalCompileSuccess$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(WaveNet waveNet) {
                WaveNet it = waveNet;
                Intrinsics.checkNotNullParameter(it, "it");
                WaveNet.LJFF(it, new C1882450yye(new C1882430yyc((Object) null, z)));
                final String str = creationIdKey;
                CreativeMonitorExperiment.LJII("publish_watermark", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.performanceopti.asynccompile.AsyncCompileController$saveLocalCompileSuccess$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                        EventMapBuilder creativeMobEvent = eventMapBuilder;
                        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                        creativeMobEvent.appendParam("creation_id", str);
                        creativeMobEvent.appendParam("is_success", Boolean.TRUE);
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        });
    }

    @JvmStatic
    public static final synchronized boolean LIZJ(String creationIdKey, String draftKey) {
        Intrinsics.checkNotNullParameter(creationIdKey, "creationIdKey");
        Intrinsics.checkNotNullParameter(draftKey, "draftKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("examineDone creationIdKey:");
        sb.append(creationIdKey);
        LJII(StringBuilderCache.release(sb));
        if (!LIZIZ.containsKey(creationIdKey)) {
            return false;
        }
        LIZLLL(creationIdKey, "checkDone", new ALambdaS25S2000000_18(creationIdKey, draftKey, 0));
        return true;
    }

    @JvmStatic
    public static final synchronized boolean LIZIZ(AwemeDraft awemeDraft, Object obj) {
        if (awemeDraft != null) {
            String strLJJIII = awemeDraft.LJJIII();
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getCreationId(...)");
            String strLJJIJIIJI = awemeDraft.LJJIJIIJI();
            Intrinsics.checkNotNullExpressionValue(strLJJIJIIJI, "getDraftPrimaryKey(...)");
            return LIZJ(strLJJIII, strLJJIJIIJI);
        }
        if (obj instanceof VideoPublishEditModel) {
            String creationId = ((VideoPublishEditModel) obj).getEditContextModel().getCreationId();
            if (creationId == null) {
                creationId = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("examineDone creationIdKey:");
            sb.append(creationId);
            LJII(StringBuilderCache.release(sb));
            if (!LIZIZ.containsKey(creationId)) {
                return false;
            }
            LIZLLL(creationId, "checkDone", new ALambdaS143S1100000_18(creationId, obj, 10));
            return true;
        }
        Throwable th = new Throwable();
        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
        EnsureManager.ensureNotReachHere(th, "AsyncCompile DataCleanTask draftKey and editModel is null");
        return false;
    }

    public final synchronized void LJIIJ(final int i, final String creationIdKey, final SynthetiseException t2) {
        Intrinsics.checkNotNullParameter(creationIdKey, "creationIdKey");
        Intrinsics.checkNotNullParameter(t2, "t");
        LIZLLL(creationIdKey, "saveLocalCompileDone", new Function1<WaveNet, Unit>() { // from class: com.ss.android.ugc.aweme.performanceopti.asynccompile.AsyncCompileController$saveLocalCompileFailed$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(WaveNet waveNet) {
                WaveNet it = waveNet;
                Intrinsics.checkNotNullParameter(it, "it");
                WaveNet.LJFF(it, new C1882450yye(new C1882420yyb(t2, i)));
                final String str = creationIdKey;
                final int i2 = i;
                CreativeMonitorExperiment.LJII("publish_watermark", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.performanceopti.asynccompile.AsyncCompileController$saveLocalCompileFailed$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                        EventMapBuilder creativeMobEvent = eventMapBuilder;
                        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                        creativeMobEvent.appendParam("creation_id", str);
                        creativeMobEvent.appendParam("is_success", Boolean.FALSE);
                        creativeMobEvent.appendParam("error_code", i2);
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZLLL(String str, String str2, Function1 function1) {
        Object obj = ((LinkedHashMap) LIZIZ).get(str);
        if (obj == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Net is null on scene:");
            sb.append(str2);
            sb.append(" creationIdKey:");
            sb.append(str);
            LJIIIIZZ(StringBuilderCache.release(sb));
            return;
        }
        function1.invoke(obj);
    }

    public final synchronized void LJI(String creationIdKey, CreationData creationData, C502410JgK result) {
        Intrinsics.checkNotNullParameter(creationIdKey, "creationIdKey");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(result, "result");
        LIZLLL(creationIdKey, "publishDone", new ALambdaS491S0200000_18(creationData, result, 17));
    }

    public final synchronized void LJIIIZ(String creationIdKey, VideoPublishEditModel editModel, C502410JgK result) {
        Intrinsics.checkNotNullParameter(creationIdKey, "creationIdKey");
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        Intrinsics.checkNotNullParameter(result, "result");
        LIZLLL(creationIdKey, "publishDone", new ALambdaS491S0200000_18(editModel, result, 18));
    }
}
