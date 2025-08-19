package com.bytedance.common.ultra.danmaku.core;

import android.graphics.RectF;
import com.bytedance.common.ultra.danmaku.DanmakuConfig;
import com.bytedance.common.ultra.danmaku.DanmakuContext;
import com.bytedance.common.ultra.danmaku.core.DanmakuEngine;
import com.bytedance.common.ultra.danmaku.core.IDanmakuMonitor;
import com.bytedance.common.ultra.danmaku.data.IDanmakuDataSource;
import com.bytedance.common.ultra.danmaku.data.IDanmakuSourceObservable;
import com.bytedance.common.ultra.danmaku.features.IDanmakuGuideFeature;
import com.bytedance.common.ultra.danmaku.features.IDanmakuPlayback;
import com.bytedance.common.ultra.danmaku.features.IDanmakuUserInteract;
import com.bytedance.common.ultra.danmaku.filter.FilterRegister;
import com.bytedance.common.ultra.danmaku.filter.IDanmakuFilter;
import com.bytedance.common.ultra.danmaku.layer.IDanmakuRetainer;
import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;
import com.bytedance.common.ultra.danmaku.monitor.GlobalMonitor;
import com.bytedance.common.ultra.danmaku.monitor.IDanmakuLog;
import com.bytedance.common.ultra.danmaku.render.IRenderRoot;
import com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

/* loaded from: classes14.dex */
public class DanmakuEngine implements IDanmakuUserInteract {
    public static final int $stable = 8;
    public final DanmakuContext context;
    public final DanmakuEngine$dataChangedObserver$1 dataChangedObserver;
    public IDanmakuDataSource dataSource;
    public final IUpdateDriver driver;
    public int filterGenerateCount;
    public final FilterRegister filterRegister;
    public final List<IDanmakuFilter> filters;
    public final IDanmakuGuideFeature.Generator guidGenerator;
    public final List<IDanmakuItem> hideDanmakus;
    public final long idleThreshold;
    public boolean isRetainerInvalid;
    public volatile boolean isSoftInvalid;
    public final long keepOnScreenDuration;
    public final long maxPreparedDuration;
    public final int maxReplayCount;
    public final int minPreparedDuration;
    public final DanmakuMonitor monitor;
    public long nextPrepareTime;
    public IDanmakuItem pausedDanmaku;
    public final IDanmakuPlayer player;
    public final long prepareAheadTime;
    public CoroutineScope prepareScope;
    public final List<IDanmakuItem> preparedDanmakus;
    public PreparedRange preparedRange;
    public Job preparingJob;
    public int rePlayCount;
    public final long[] rePlayPlayTime;
    public boolean reTypesetting;
    public final ArrayList<IDanmakuItem> renderDanmakus;
    public final IRenderRoot renderRoot;
    public final IDanmakuRetainer retainer;
    public final ArrayList<IDanmakuItem> runningDanmakus;
    public int runningStartIndex;
    public final RectF tempVisibleRectF;
    public final IDanmakuTimer timer;
    public final long typesetStep;
    public final boolean useDanmakuTime;

    @DebugMetadata(c = "com.bytedance.common.ultra.danmaku.core.DanmakuEngine", f = "DanmakuEngine.kt", i = {0, 1}, l = {396, 398}, m = "clearRetainerResult$suspendImpl", n = {"$this", "$this"}, s = {"L$0", "L$0"})
    /* renamed from: com.bytedance.common.ultra.danmaku.core.DanmakuEngine$clearRetainerResult$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DanmakuEngine.clearRetainerResult$suspendImpl(DanmakuEngine.this, this);
        }
    }

    @DebugMetadata(c = "com.bytedance.common.ultra.danmaku.core.DanmakuEngine", f = "DanmakuEngine.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {243, 245, 260}, m = "doPrepareDanmakus", n = {"this", "begin", "end", "isAppend", "playTimeBegin", "playTimeEnd", "this", "rawDanmakus", "begin", "end", "isAppend", "playTimeBegin", "playTimeEnd"}, s = {"L$0", "J$0", "J$1", "Z$0", "J$2", "J$3", "L$0", "L$1", "J$0", "J$1", "Z$0", "J$2", "J$3"})
    /* renamed from: com.bytedance.common.ultra.danmaku.core.DanmakuEngine$doPrepareDanmakus$3, reason: invalid class name */
    public static final class AnonymousClass3 extends ContinuationImpl {
        public long J$0;
        public long J$1;
        public long J$2;
        public long J$3;
        public Object L$0;
        public Object L$1;
        public boolean Z$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DanmakuEngine.this.doPrepareDanmakus(0L, 0L, false, null, this);
        }
    }

    @DebugMetadata(c = "com.bytedance.common.ultra.danmaku.core.DanmakuEngine", f = "DanmakuEngine.kt", i = {0, 0, 0, 1, 1}, l = {101, 117}, m = "sourceChanged$suspendImpl", n = {"$this", "originList", "isHard", "$this", "originList"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1"})
    /* renamed from: com.bytedance.common.ultra.danmaku.core.DanmakuEngine$sourceChanged$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2428481 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public boolean Z$0;
        public int label;
        public /* synthetic */ Object result;

        public C2428481(Continuation<? super C2428481> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DanmakuEngine.sourceChanged$suspendImpl(DanmakuEngine.this, null, false, this);
        }
    }

    public Object clearRetainerResult(Continuation<? super Unit> continuation) {
        return clearRetainerResult$suspendImpl(this, continuation);
    }

    public Object sourceChanged(List<? extends IDanmakuItem> list, boolean z, Continuation<? super Unit> continuation) {
        return sourceChanged$suspendImpl(this, list, z, continuation);
    }

    public static final class PreparedRange {
        public final long begin;
        public final long end;
        public final int flag;

        private Object[] getObjects() {
            return new Object[]{Long.valueOf(this.begin), Long.valueOf(this.end), Integer.valueOf(this.flag)};
        }

        public final PreparedRange copy(long j, long j2, int i) {
            return new PreparedRange(j, j2, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof PreparedRange) {
                return CheckNpe.checkEqual(((PreparedRange) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("DanmakuEngine$PreparedRange:%s,%s,%s", getObjects());
        }

        public final long getBegin() {
            return this.begin;
        }

        public final long getEnd() {
            return this.end;
        }

        public final int getFlag() {
            return this.flag;
        }

        public final boolean contains(long j) {
            long j2 = this.begin;
            if (j >= this.end || j2 > j) {
                return false;
            }
            return true;
        }

        public PreparedRange(long j, long j2, int i) {
            this.begin = j;
            this.end = j2;
            this.flag = i;
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.features.IDanmakuUserInteract
    public void forceRender() {
        processRunningDanmakusIfNeed();
    }

    public final DanmakuContext getContext() {
        return this.context;
    }

    public final IDanmakuDataSource getDataSource() {
        return this.dataSource;
    }

    public final IUpdateDriver getDriver() {
        return this.driver;
    }

    public final IDanmakuGuideFeature.Generator getGuidGenerator() {
        return this.guidGenerator;
    }

    public final int getMaxReplayCount() {
        return this.maxReplayCount;
    }

    public final DanmakuMonitor getMonitor() {
        return this.monitor;
    }

    public final IDanmakuPlayer getPlayer() {
        return this.player;
    }

    public final CoroutineScope getPrepareScope() {
        return this.prepareScope;
    }

    public final Job getPreparingJob() {
        return this.preparingJob;
    }

    public final int getRePlayCount() {
        return this.rePlayCount;
    }

    public final long[] getRePlayPlayTime() {
        return this.rePlayPlayTime;
    }

    public final IRenderRoot getRenderRoot() {
        return this.renderRoot;
    }

    public final IDanmakuRetainer getRetainer() {
        return this.retainer;
    }

    public final ArrayList<IDanmakuItem> getRunningDanmakus() {
        return this.runningDanmakus;
    }

    public final IDanmakuTimer getTimer() {
        return this.timer;
    }

    public final boolean isSoftInvalid() {
        return this.isSoftInvalid;
    }

    public final void clearRenderDanmakus$feed_danmaku_sdk_release() {
        this.renderDanmakus.clear();
        IRenderRoot.DefaultImpls.setRenderDanmakus$default(this.renderRoot, CollectionsKt__CollectionsKt.emptyList(), null, null, 4, null);
    }

    public final void onFilterChanged() {
        DanmakuContext danmakuContext = this.context;
        BuildersKt__Builders_commonKt.launch$default(danmakuContext.getDriverCoroutineScope(), danmakuContext.getDriverCoroutineContext().getImmediate(), null, new DanmakuEngine$onFilterChanged$$inlined$runOnDriverThread$1(null, this), 2, null);
    }

    public final void processRunningDanmakusIfNeed() {
        if (isPauseOrIdle()) {
            DanmakuContext danmakuContext = this.context;
            BuildersKt__Builders_commonKt.launch$default(danmakuContext.getDriverCoroutineScope(), danmakuContext.getDriverCoroutineContext().getImmediate(), null, new DanmakuEngine$processRunningDanmakusIfNeed$$inlined$runOnDriverThread$1(null, this), 2, null);
        }
    }

    public final boolean isPauseOrIdle() {
        if (this.player.playBackState().getValue() != IDanmakuPlayback.State.Paused) {
            if (this.driver.isOpen() && this.driver.isIdle()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void onUpdate() {
        DanmakuTime danmakuTime = this.timer.getDanmakuTime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        prepareDanmakus(danmakuTime);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        removeRunOutDanmakus(danmakuTime);
        long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
        long jCurrentTimeMillis5 = System.currentTimeMillis();
        processRunningDanmakus(danmakuTime);
        long jCurrentTimeMillis6 = System.currentTimeMillis() - jCurrentTimeMillis5;
        IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
        if (logger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUpdate:playTime=");
            sb.append(danmakuTime);
            sb.append(",total=");
            sb.append(jCurrentTimeMillis2 + jCurrentTimeMillis4 + jCurrentTimeMillis6);
            sb.append(",prepare=");
            sb.append(jCurrentTimeMillis2);
            sb.append(",remove=");
            sb.append(jCurrentTimeMillis4);
            sb.append(",processRunningCost=");
            sb.append(jCurrentTimeMillis6);
            IDanmakuLog.DefaultImpls.v$default(logger, "danmaku_engine_update", StringBuilderCache.release(sb), null, 4, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void beforeRestart() {
        IDanmakuFilter iDanmakuFilter;
        Object next;
        boolean z;
        DanmakuTime danmakuTime = this.timer.getDanmakuTime();
        int i = this.rePlayCount;
        Iterator<IDanmakuItem> it = this.preparedDanmakus.iterator();
        while (it.hasNext()) {
            IDanmakuItem next2 = it.next();
            if (!next2.isVisible() && !next2.getWillExpire() && !next2.getLastLocator().isOut(danmakuTime)) {
                if (next2.needFilter(this.filterGenerateCount)) {
                    Iterator<T> it2 = this.filters.iterator();
                    while (true) {
                        iDanmakuFilter = null;
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (((IDanmakuFilter) next).predict(next2)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    IDanmakuFilter iDanmakuFilter2 = (IDanmakuFilter) next;
                    if (next2.isVisible()) {
                        if (iDanmakuFilter2 != null) {
                            if (iDanmakuFilter2.keepVisible()) {
                                Iterator<T> it3 = this.filters.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    Object next3 = it3.next();
                                    IDanmakuFilter iDanmakuFilter3 = (IDanmakuFilter) next3;
                                    if (!iDanmakuFilter3.keepVisible() && iDanmakuFilter3.predict(next2)) {
                                        iDanmakuFilter = next3;
                                        break;
                                    }
                                }
                                iDanmakuFilter2 = iDanmakuFilter;
                                if (iDanmakuFilter == null) {
                                    next2.invalidFilterAfterDismiss();
                                }
                                if (iDanmakuFilter2 == null) {
                                }
                                next2.resetFilter(z, this.filterGenerateCount);
                            }
                            z = true;
                            next2.resetFilter(z, this.filterGenerateCount);
                        }
                        z = false;
                        next2.resetFilter(z, this.filterGenerateCount);
                    } else {
                        if (iDanmakuFilter2 == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        next2.resetFilter(z, this.filterGenerateCount);
                    }
                }
                if (!next2.isFiltered()) {
                    next2.refreshLocator();
                    next2.getLocator().setReplayRecord(new ReplayRecord(i, new DanmakuEngine$beforeRestart$1$replayRecord$1(this), 0L));
                    next2.setVisible(true);
                    next2.setRealShowTime(danmakuTime.getVideoTime());
                    onDanmakuShow(next2);
                    getRunningDanmakus().add(next2);
                    it.remove();
                }
            }
        }
    }

    public final void setPreparingJob(Job job) {
        this.preparingJob = job;
    }

    public final void setRePlayCount(int i) {
        this.rePlayCount = i;
    }

    public final void setSoftInvalid(boolean z) {
        this.isSoftInvalid = z;
    }

    @DebugMetadata(c = "com.bytedance.common.ultra.danmaku.core.DanmakuEngine$doPrepareDanmakus$2", f = "DanmakuEngine.kt", i = {}, l = {228}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.common.ultra.danmaku.core.DanmakuEngine$doPrepareDanmakus$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ long $begin;
        public final /* synthetic */ Map<Integer, IDanmakuItem> $boundary;
        public final /* synthetic */ long $end;
        public final /* synthetic */ boolean $isAppend;
        public final /* synthetic */ boolean $resetRetainer;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(long j, long j2, boolean z, boolean z2, Map<Integer, ? extends IDanmakuItem> map, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$begin = j;
            this.$end = j2;
            this.$isAppend = z;
            this.$resetRetainer = z2;
            this.$boundary = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DanmakuEngine.this.new AnonymousClass2(this.$begin, this.$end, this.$isAppend, this.$resetRetainer, this.$boundary, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        public static final boolean invokeSuspend$lambda$1$lambda$0(IDanmakuItem iDanmakuItem) {
            return !iDanmakuItem.getPosting();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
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
                final DanmakuEngine danmakuEngine = DanmakuEngine.this;
                long j = this.$begin;
                long j2 = this.$end;
                boolean z = this.$isAppend;
                final boolean z2 = this.$resetRetainer;
                final Map<Integer, IDanmakuItem> map = this.$boundary;
                Function0<Unit> function0 = new Function0() { // from class: X.0XCg
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DanmakuEngine.AnonymousClass2.invokeSuspend$lambda$1(z2, danmakuEngine, map);
                    }
                };
                this.label = 1;
                if (danmakuEngine.doPrepareDanmakus(j, j2, z, function0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        public static final Unit invokeSuspend$lambda$1(boolean z, DanmakuEngine danmakuEngine, Map map) {
            if (z) {
                danmakuEngine.getRetainer().resetBound(map);
                danmakuEngine.getRetainer().clearBuffer(new Function1() { // from class: X.0XCh
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(DanmakuEngine.AnonymousClass2.invokeSuspend$lambda$1$lambda$0((IDanmakuItem) obj));
                    }
                });
            }
            return Unit.INSTANCE;
        }
    }

    public final void setPrepareScope(CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "<set-?>");
        this.prepareScope = coroutineScope;
    }

    public final void dismiss(IDanmakuItem iDanmakuItem) {
        Intrinsics.checkNotNullParameter(iDanmakuItem, "<this>");
        iDanmakuItem.setVisible(false);
        onDanmakuDismiss(iDanmakuItem);
    }

    public void addDanmaku(IDanmakuItem danmaku) {
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        DanmakuContext danmakuContext = this.context;
        BuildersKt__Builders_commonKt.launch$default(danmakuContext.getDriverCoroutineScope(), danmakuContext.getDriverCoroutineContext().getImmediate(), null, new DanmakuEngine$addDanmaku$$inlined$suspendRunOnDriverThread$1(null, danmaku, this), 2, null);
    }

    public final int filterType(final IDanmakuItem danmaku) {
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        return this.filterRegister.onEach$feed_danmaku_sdk_release(new Function1() { // from class: X.0XCe
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DanmakuEngine.filterType$lambda$29(danmaku, (IDanmakuFilter) obj));
            }
        });
    }

    public final void onDanmakuDismiss(IDanmakuItem danmaku) {
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        IDanmakuMonitor.EventListener eventListener$feed_danmaku_sdk_release = this.monitor.getEventListener$feed_danmaku_sdk_release();
        if (eventListener$feed_danmaku_sdk_release != null) {
            eventListener$feed_danmaku_sdk_release.onDanmakuDismiss(danmaku);
        }
    }

    public final void onDanmakuShow(IDanmakuItem danmaku) {
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        danmaku.setPosting(false);
        IDanmakuMonitor.EventListener eventListener$feed_danmaku_sdk_release = this.monitor.getEventListener$feed_danmaku_sdk_release();
        if (eventListener$feed_danmaku_sdk_release != null) {
            eventListener$feed_danmaku_sdk_release.onDanmakuShow(danmaku);
        }
    }

    @Override // com.bytedance.common.ultra.danmaku.features.IDanmakuUserInteract
    public void pauseDanmaku(IDanmakuItem danmaku) {
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        DanmakuContext danmakuContext = this.context;
        BuildersKt__Builders_commonKt.launch$default(danmakuContext.getDriverCoroutineScope(), danmakuContext.getDriverCoroutineContext().getImmediate(), null, new DanmakuEngine$pauseDanmaku$$inlined$runOnDriverThread$1(null, danmaku, this), 2, null);
    }

    @Override // com.bytedance.common.ultra.danmaku.features.IDanmakuUserInteract
    public void resumeDanmaku(IDanmakuItem danmaku) {
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        DanmakuContext danmakuContext = this.context;
        BuildersKt__Builders_commonKt.launch$default(danmakuContext.getDriverCoroutineScope(), danmakuContext.getDriverCoroutineContext().getImmediate(), null, new DanmakuEngine$resumeDanmaku$$inlined$runOnDriverThread$1(null, this), 2, null);
    }

    public final long videoTime2PlayTime(long j) {
        if (!this.useDanmakuTime) {
            return j;
        }
        DanmakuTime danmakuTime = this.timer.getDanmakuTime();
        return j + (danmakuTime.getPlayTime() - danmakuTime.getVideoTime());
    }

    public final boolean idleWhenBlank(long j) {
        long playSpeed;
        if (j < this.idleThreshold) {
            return false;
        }
        GlobalMonitor.INSTANCE.danmakuBlank(j);
        if (j > this.dataSource.duration()) {
            playSpeed = 9223372036854775806L;
        } else {
            playSpeed = (long) (j / this.timer.getPlaySpeed());
        }
        this.driver.idle(playSpeed);
        return true;
    }

    public final void setDataSource(IDanmakuDataSource value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.dataSource.removeDataChangedObserver(this.dataChangedObserver);
        value.addDataChangedObserver(this.dataChangedObserver);
        this.dataSource = value;
        BuildersKt__Builders_commonKt.launch$default(this.context.getDriverCoroutineScope(), null, null, new DanmakuEngine$dataSource$2(this, null), 3, null);
    }

    @DebugMetadata(c = "com.bytedance.common.ultra.danmaku.core.DanmakuEngine$findDanmaku$1", f = "DanmakuEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.common.ultra.danmaku.core.DanmakuEngine$findDanmaku$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes54.dex */
    public static final class C2428471 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super IDanmakuItem>, Object> {
        public final /* synthetic */ float $x;
        public final /* synthetic */ float $y;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2428471(float f, float f2, Continuation<? super C2428471> continuation) {
            super(2, continuation);
            this.$x = f;
            this.$y = f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DanmakuEngine.this.new C2428471(this.$x, this.$y, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super IDanmakuItem> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                DanmakuEngine danmakuEngine = DanmakuEngine.this;
                ArrayList<IDanmakuItem> arrayList = danmakuEngine.renderDanmakus;
                float f = this.$x;
                float f2 = this.$y;
                ListIterator<IDanmakuItem> listIterator = arrayList.listIterator(arrayList.size());
                while (listIterator.hasPrevious()) {
                    IDanmakuItem iDanmakuItemPrevious = listIterator.previous();
                    IDanmakuItem iDanmakuItem = iDanmakuItemPrevious;
                    if (!iDanmakuItem.isFiltered()) {
                        RectF rectF = danmakuEngine.tempVisibleRectF;
                        IDanmakuItem.DefaultImpls.capture$default(iDanmakuItem, rectF, 0, 2, null);
                        if (rectF.contains(f, f2)) {
                            return iDanmakuItemPrevious;
                        }
                    }
                }
                return null;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    private final void removeRunOutDanmakus(DanmakuTime danmakuTime) {
        Iterator<IDanmakuItem> it = this.hideDanmakus.iterator();
        while (it.hasNext()) {
            IDanmakuItem next = it.next();
            if (next.getLocator().isOut(danmakuTime)) {
                if (next.isVisible()) {
                    next.setVisible(false);
                    onDanmakuDismiss(next);
                }
            } else if (next.isDelete()) {
            }
            it.remove();
        }
        Iterator<IDanmakuItem> it2 = this.runningDanmakus.iterator();
        while (it2.hasNext()) {
            IDanmakuItem next2 = it2.next();
            if (!Intrinsics.areEqual(next2, this.pausedDanmaku) && next2.getLocator().isOut(danmakuTime)) {
                if (next2.isVisible()) {
                    next2.setVisible(false);
                    onDanmakuDismiss(next2);
                }
            } else if (next2.isDelete()) {
            }
            it2.remove();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean filter(com.bytedance.common.ultra.danmaku.model.IDanmakuItem r7) {
        /*
            r6 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r0 = r6.filterGenerateCount
            boolean r0 = r7.needFilter(r0)
            if (r0 == 0) goto L65
            java.util.List<com.bytedance.common.ultra.danmaku.filter.IDanmakuFilter> r0 = r6.filters
            java.util.Iterator r2 = r0.iterator()
        L13:
            boolean r0 = r2.hasNext()
            r5 = 0
            if (r0 == 0) goto L6c
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.bytedance.common.ultra.danmaku.filter.IDanmakuFilter r0 = (com.bytedance.common.ultra.danmaku.filter.IDanmakuFilter) r0
            boolean r0 = r0.predict(r7)
            if (r0 == 0) goto L13
        L27:
            com.bytedance.common.ultra.danmaku.filter.IDanmakuFilter r1 = (com.bytedance.common.ultra.danmaku.filter.IDanmakuFilter) r1
            boolean r0 = r7.isVisible()
            r4 = 1
            if (r0 == 0) goto L5e
            if (r1 == 0) goto L6a
            boolean r0 = r1.keepVisible()
            if (r0 != r4) goto L60
            java.util.List<com.bytedance.common.ultra.danmaku.filter.IDanmakuFilter> r0 = r6.filters
            java.util.Iterator r3 = r0.iterator()
        L3e:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L58
            java.lang.Object r2 = r3.next()
            r1 = r2
            com.bytedance.common.ultra.danmaku.filter.IDanmakuFilter r1 = (com.bytedance.common.ultra.danmaku.filter.IDanmakuFilter) r1
            boolean r0 = r1.keepVisible()
            if (r0 != 0) goto L3e
            boolean r0 = r1.predict(r7)
            if (r0 == 0) goto L3e
            r5 = r2
        L58:
            r1 = r5
            if (r5 != 0) goto L5e
            r7.invalidFilterAfterDismiss()
        L5e:
            if (r1 == 0) goto L6a
        L60:
            int r0 = r6.filterGenerateCount
            r7.resetFilter(r4, r0)
        L65:
            boolean r0 = r7.isFiltered()
            return r0
        L6a:
            r4 = 0
            goto L60
        L6c:
            r1 = r5
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.ultra.danmaku.core.DanmakuEngine.filter(com.bytedance.common.ultra.danmaku.model.IDanmakuItem):boolean");
    }

    public final void processRunningDanmakus(DanmakuTime danmakuTime) {
        Intrinsics.checkNotNullParameter(danmakuTime, "danmakuTime");
        feedRunningDanmaku(danmakuTime);
        this.renderDanmakus.clear();
        this.renderDanmakus.ensureCapacity(this.runningDanmakus.size());
        ArrayList<IDanmakuItem> arrayList = this.runningDanmakus;
        ArrayList<IDanmakuItem> arrayList2 = this.renderDanmakus;
        Iterator<IDanmakuItem> it = arrayList.iterator();
        while (it.hasNext()) {
            IDanmakuItem next = it.next();
            IDanmakuItem iDanmakuItem = next;
            if (!iDanmakuItem.isDelete() && !Intrinsics.areEqual(iDanmakuItem, this.pausedDanmaku)) {
                arrayList2.add(next);
            }
        }
        IDanmakuItem iDanmakuItem2 = this.pausedDanmaku;
        if (iDanmakuItem2 == null || !(!iDanmakuItem2.isDelete())) {
            iDanmakuItem2 = null;
        }
        processIdle(danmakuTime, this.renderDanmakus, iDanmakuItem2);
        this.renderRoot.setRenderDanmakus(this.renderDanmakus, iDanmakuItem2, new Function1() { // from class: X.0XCf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(DanmakuEngine.processRunningDanmakus$lambda$20(this.a, (IDanmakuItem) obj));
            }
        });
    }

    @DebugMetadata(c = "com.bytedance.common.ultra.danmaku.core.DanmakuEngine$doPrepareDanmakus$4", f = "DanmakuEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.common.ultra.danmaku.core.DanmakuEngine$doPrepareDanmakus$4, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        public final /* synthetic */ List<IDanmakuItem> $rawDanmakus;
        public int label;
        public final /* synthetic */ DanmakuEngine this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(List<IDanmakuItem> list, DanmakuEngine danmakuEngine, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$rawDanmakus = list;
            this.this$0 = danmakuEngine;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$rawDanmakus, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IDanmakuFilter iDanmakuFilter;
            Object next;
            boolean z;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                List<IDanmakuItem> list = this.$rawDanmakus;
                DanmakuEngine danmakuEngine = this.this$0;
                Iterator<IDanmakuItem> it = list.iterator();
                boolean z2 = false;
                while (it.hasNext()) {
                    IDanmakuItem next2 = it.next();
                    if (next2.needFilter(danmakuEngine.filterGenerateCount)) {
                        Iterator<T> it2 = danmakuEngine.filters.iterator();
                        while (true) {
                            iDanmakuFilter = null;
                            if (it2.hasNext()) {
                                next = it2.next();
                                if (((IDanmakuFilter) next).predict(next2)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        IDanmakuFilter iDanmakuFilter2 = (IDanmakuFilter) next;
                        if (next2.isVisible()) {
                            if (iDanmakuFilter2 != null) {
                                if (iDanmakuFilter2.keepVisible()) {
                                    Iterator<T> it3 = danmakuEngine.filters.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            break;
                                        }
                                        Object next3 = it3.next();
                                        IDanmakuFilter iDanmakuFilter3 = (IDanmakuFilter) next3;
                                        if (!iDanmakuFilter3.keepVisible() && iDanmakuFilter3.predict(next2)) {
                                            iDanmakuFilter = next3;
                                            break;
                                        }
                                    }
                                    iDanmakuFilter2 = iDanmakuFilter;
                                    if (iDanmakuFilter == null) {
                                        next2.invalidFilterAfterDismiss();
                                    }
                                    if (iDanmakuFilter2 == null) {
                                    }
                                    next2.resetFilter(z, danmakuEngine.filterGenerateCount);
                                }
                                z = true;
                                next2.resetFilter(z, danmakuEngine.filterGenerateCount);
                            }
                            z = false;
                            next2.resetFilter(z, danmakuEngine.filterGenerateCount);
                        } else {
                            if (iDanmakuFilter2 == null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            next2.resetFilter(z, danmakuEngine.filterGenerateCount);
                        }
                    }
                    if (next2.isFiltered()) {
                        it.remove();
                        z2 = true;
                    }
                }
                return Boxing.boxBoolean(z2);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.bytedance.common.ultra.danmaku.core.DanmakuEngine$doPrepareDanmakus$5", f = "DanmakuEngine.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.common.ultra.danmaku.core.DanmakuEngine$doPrepareDanmakus$5, reason: invalid class name */
    public static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ long $begin;
        public final /* synthetic */ long $end;
        public final /* synthetic */ boolean $isAppend;
        public final /* synthetic */ List<IDanmakuItem> $result;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(boolean z, long j, long j2, List<IDanmakuItem> list, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$isAppend = z;
            this.$begin = j;
            this.$end = j2;
            this.$result = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DanmakuEngine.this.new AnonymousClass5(this.$isAppend, this.$begin, this.$end, this.$result, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                DanmakuEngine danmakuEngine = DanmakuEngine.this;
                danmakuEngine.isRetainerInvalid = false;
                if (!this.$isAppend) {
                    danmakuEngine.preparedDanmakus.clear();
                    DanmakuEngine danmakuEngine2 = DanmakuEngine.this;
                    danmakuEngine2.preparedRange = new PreparedRange(this.$begin, this.$end, danmakuEngine2.getRePlayCount());
                } else {
                    PreparedRange preparedRange = danmakuEngine.preparedRange;
                    danmakuEngine.preparedRange = preparedRange.copy(preparedRange.begin, this.$end, preparedRange.flag);
                }
                DanmakuEngine.this.preparedDanmakus.addAll(this.$result);
                DanmakuEngine danmakuEngine3 = DanmakuEngine.this;
                IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
                if (logger != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("doPrepareDanmakus: prepareRange=");
                    sb.append(danmakuEngine3.preparedRange);
                    sb.append(",preparedDanmakus.size=");
                    sb.append(danmakuEngine3.preparedDanmakus.size());
                    IDanmakuLog.DefaultImpls.d$default(logger, "danmaku_upper", StringBuilderCache.release(sb), false, null, 12, null);
                }
                if (!this.$result.isEmpty()) {
                    DanmakuEngine.this.getDriver().cancelIdle();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void clearRunningDanmakus(List<? extends IDanmakuItem> list) {
        IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
        if (logger != null) {
            IDanmakuLog.DefaultImpls.i$default(logger, "danmaku_upper", "clearRunningDanmakus:", false, null, 12, null);
        }
        for (IDanmakuItem iDanmakuItem : this.hideDanmakus) {
            iDanmakuItem.setVisible(false);
            onDanmakuDismiss(iDanmakuItem);
        }
        this.hideDanmakus.clear();
        Iterator<IDanmakuItem> it = this.runningDanmakus.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            IDanmakuItem next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            IDanmakuItem iDanmakuItem2 = next;
            if (list != null) {
                Iterator<T> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (Intrinsics.areEqual(((IDanmakuItem) next2).getId(), iDanmakuItem2.getId())) {
                        if (next2 != null) {
                            this.dataSource.replaceDanmaku(iDanmakuItem2);
                        }
                    }
                }
            }
            iDanmakuItem2.setVisible(false);
            onDanmakuDismiss(iDanmakuItem2);
            it.remove();
        }
        IDanmakuItem iDanmakuItem3 = this.pausedDanmaku;
        if (iDanmakuItem3 != null && !CollectionsKt___CollectionsKt.contains(this.runningDanmakus, iDanmakuItem3)) {
            IDanmakuItem iDanmakuItem4 = this.pausedDanmaku;
            if (iDanmakuItem4 != null) {
                iDanmakuItem4.setVisible(false);
                onDanmakuDismiss(iDanmakuItem4);
            }
            this.pausedDanmaku = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void feedRunningDanmaku(DanmakuTime danmakuTime) {
        IDanmakuFilter iDanmakuFilter;
        Object next;
        boolean z;
        Intrinsics.checkNotNullParameter(danmakuTime, "danmakuTime");
        int i = this.rePlayCount;
        Iterator<IDanmakuItem> it = this.preparedDanmakus.iterator();
        while (it.hasNext()) {
            IDanmakuItem next2 = it.next();
            if (!next2.isVisible() && !next2.getLastLocator().isOut(danmakuTime) && !next2.getLastLocator().isLate(danmakuTime)) {
                if (next2.needFilter(this.filterGenerateCount)) {
                    Iterator<T> it2 = this.filters.iterator();
                    while (true) {
                        iDanmakuFilter = null;
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (((IDanmakuFilter) next).predict(next2)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    IDanmakuFilter iDanmakuFilter2 = (IDanmakuFilter) next;
                    if (next2.isVisible()) {
                        if (iDanmakuFilter2 != null) {
                            if (iDanmakuFilter2.keepVisible()) {
                                Iterator<T> it3 = this.filters.iterator();
                                while (true) {
                                    if (!it3.hasNext()) {
                                        break;
                                    }
                                    Object next3 = it3.next();
                                    IDanmakuFilter iDanmakuFilter3 = (IDanmakuFilter) next3;
                                    if (!iDanmakuFilter3.keepVisible() && iDanmakuFilter3.predict(next2)) {
                                        iDanmakuFilter = next3;
                                        break;
                                    }
                                }
                                iDanmakuFilter2 = iDanmakuFilter;
                                if (iDanmakuFilter == null) {
                                    next2.invalidFilterAfterDismiss();
                                }
                                if (iDanmakuFilter2 == null) {
                                }
                                next2.resetFilter(z, this.filterGenerateCount);
                            }
                            z = true;
                            next2.resetFilter(z, this.filterGenerateCount);
                        }
                        z = false;
                        next2.resetFilter(z, this.filterGenerateCount);
                    } else {
                        if (iDanmakuFilter2 == null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        next2.resetFilter(z, this.filterGenerateCount);
                    }
                }
                if (!next2.isFiltered()) {
                    next2.refreshLocator();
                    next2.getLocator().setReplayRecord(new ReplayRecord(i, new DanmakuEngine$feedRunningDanmaku$1$replayRecord$1(this), 0L));
                    next2.setVisible(true);
                    next2.setRealShowTime(danmakuTime.getVideoTime());
                    onDanmakuShow(next2);
                    getRunningDanmakus().add(next2);
                    it.remove();
                }
            }
        }
    }

    public void prepareDanmakus(DanmakuTime danmakuTime) {
        boolean z;
        long j;
        long jLongValue;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(danmakuTime, "danmakuTime");
        if (!SequencesKt___SequencesKt.any(JobKt.getJob(this.prepareScope.getCoroutineContext()).getChildren()) && !this.reTypesetting) {
            boolean z4 = this.isRetainerInvalid;
            if (this.preparedRange.getFlag() != this.rePlayCount) {
                z = true;
            } else {
                z = false;
            }
            LinkedHashMap linkedHashMap = null;
            if (z || z4 || this.isSoftInvalid) {
                this.preparedDanmakus.clear();
                this.preparedRange = new PreparedRange(0L, 0L, this.rePlayCount);
                if (!z4) {
                    linkedHashMap = new LinkedHashMap();
                    Iterator<IDanmakuItem> it = this.runningDanmakus.iterator();
                    while (it.hasNext()) {
                        IDanmakuItem next = it.next();
                        linkedHashMap.put(Integer.valueOf(next.getLocator().showLine()), next);
                    }
                }
            }
            if (this.preparedRange.contains(danmakuTime.getVideoTime())) {
                if (danmakuTime.getVideoTime() >= this.nextPrepareTime) {
                    long end = this.preparedRange.getEnd();
                    long jMin = Math.min(this.dataSource.duration(), this.maxPreparedDuration + end);
                    if (!z4 && !this.isSoftInvalid && !z) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    doPrepareDanmakus(end, jMin, z3, linkedHashMap);
                    return;
                }
                return;
            }
            for (IDanmakuItem iDanmakuItem : this.hideDanmakus) {
                iDanmakuItem.setVisible(false);
                onDanmakuDismiss(iDanmakuItem);
            }
            this.hideDanmakus.clear();
            if (this.context.getConfig().getSupportSeamless()) {
                j = this.keepOnScreenDuration;
            } else {
                j = 0;
            }
            long videoTime = danmakuTime.getVideoTime() - j;
            Long lValueOf = Long.valueOf(this.preparedRange.getEnd());
            if (lValueOf.longValue() < danmakuTime.getVideoTime()) {
                jLongValue = lValueOf.longValue();
            } else {
                jLongValue = 0;
            }
            long jMax = Math.max(0L, Math.max(videoTime, jLongValue));
            long jMin2 = Math.min(this.dataSource.duration(), Math.max(this.minPreparedDuration + jMax, danmakuTime.getVideoTime()));
            if (!z4 && !z && !this.isSoftInvalid) {
                z2 = false;
            } else {
                z2 = true;
            }
            doPrepareDanmakus(jMax, jMin2, z2, linkedHashMap);
            this.isSoftInvalid = false;
        }
    }

    public final long calculateReplayTime(int i, long j) {
        int i2 = this.rePlayCount;
        long j2 = 0;
        if (i > i2) {
            return 0L;
        }
        while (i < i2) {
            j2 += this.rePlayPlayTime[i % this.maxReplayCount];
            i++;
        }
        return j2 - j;
    }

    @Override // com.bytedance.common.ultra.danmaku.features.IDanmakuUserInteract
    public IDanmakuItem findDanmaku(float f, float f2) {
        return (IDanmakuItem) BuildersKt.runBlocking(this.context.getDriverCoroutineContext().getImmediate(), new C2428471(f, f2, null));
    }

    public static final boolean filterType$lambda$29(IDanmakuItem iDanmakuItem, IDanmakuFilter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.keepVisible() || !it.predict(iDanmakuItem)) {
            if (it.keepVisible() && !iDanmakuItem.isVisible() && it.predict(iDanmakuItem)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void updateConfig(DanmakuConfig oldConfig, DanmakuConfig newConfig) {
        Intrinsics.checkNotNullParameter(oldConfig, "oldConfig");
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        DanmakuContext danmakuContext = this.context;
        BuildersKt__Builders_commonKt.launch$default(danmakuContext.getDriverCoroutineScope(), danmakuContext.getDriverCoroutineContext().getImmediate(), null, new DanmakuEngine$updateConfig$$inlined$suspendRunOnDriverThread$1(null, this, oldConfig, newConfig), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object clearRetainerResult$suspendImpl(com.bytedance.common.ultra.danmaku.core.DanmakuEngine r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            boolean r0 = r9 instanceof com.bytedance.common.ultra.danmaku.core.DanmakuEngine.AnonymousClass1
            if (r0 == 0) goto L70
            r5 = r9
            com.bytedance.common.ultra.danmaku.core.DanmakuEngine$clearRetainerResult$1 r5 = (com.bytedance.common.ultra.danmaku.core.DanmakuEngine.AnonymousClass1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L70
            int r2 = r2 - r1
            r5.label = r2
        L12:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 2
            r1 = 1
            if (r0 == 0) goto L43
            if (r0 == r1) goto L55
            if (r0 != r2) goto L76
            java.lang.Object r8 = r5.L$0
            com.bytedance.common.ultra.danmaku.core.DanmakuEngine r8 = (com.bytedance.common.ultra.danmaku.core.DanmakuEngine) r8
            kotlin.ResultKt.throwOnFailure(r4)
        L29:
            com.bytedance.common.ultra.danmaku.core.DanmakuEngine$PreparedRange r2 = new com.bytedance.common.ultra.danmaku.core.DanmakuEngine$PreparedRange
            r3 = 0
            int r7 = r8.rePlayCount
            r5 = r3
            r2.<init>(r3, r5, r7)
            r8.preparedRange = r2
            r0 = 0
            clearRunningDanmakus$default(r8, r0, r1, r0)
            r8.isRetainerInvalid = r1
            com.bytedance.common.ultra.danmaku.layer.IDanmakuRetainer r0 = r8.retainer
            r0.clearDirtyFlag()
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L43:
            kotlin.ResultKt.throwOnFailure(r4)
            kotlinx.coroutines.Job r0 = r8.preparingJob
            if (r0 == 0) goto L5c
            r5.L$0 = r8
            r5.label = r1
            java.lang.Object r0 = kotlinx.coroutines.JobKt.cancelAndJoin(r0, r5)
            if (r0 != r3) goto L5c
            return r3
        L55:
            java.lang.Object r8 = r5.L$0
            com.bytedance.common.ultra.danmaku.core.DanmakuEngine r8 = (com.bytedance.common.ultra.danmaku.core.DanmakuEngine) r8
            kotlin.ResultKt.throwOnFailure(r4)
        L5c:
            java.util.List<com.bytedance.common.ultra.danmaku.model.IDanmakuItem> r0 = r8.preparedDanmakus
            r0.clear()
            kotlinx.coroutines.Job r0 = r8.preparingJob
            if (r0 == 0) goto L29
            r5.L$0 = r8
            r5.label = r2
            java.lang.Object r0 = kotlinx.coroutines.JobKt.cancelAndJoin(r0, r5)
            if (r0 != r3) goto L29
            return r3
        L70:
            com.bytedance.common.ultra.danmaku.core.DanmakuEngine$clearRetainerResult$1 r5 = new com.bytedance.common.ultra.danmaku.core.DanmakuEngine$clearRetainerResult$1
            r5.<init>(r9)
            goto L12
        L76:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.ultra.danmaku.core.DanmakuEngine.clearRetainerResult$suspendImpl(com.bytedance.common.ultra.danmaku.core.DanmakuEngine, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean processRunningDanmakus$lambda$20(DanmakuEngine danmakuEngine, IDanmakuItem setRenderDanmakus) {
        IDanmakuFilter iDanmakuFilter;
        Object next;
        Intrinsics.checkNotNullParameter(setRenderDanmakus, "$this$setRenderDanmakus");
        if (setRenderDanmakus.needFilter(danmakuEngine.filterGenerateCount)) {
            Iterator<T> it = danmakuEngine.filters.iterator();
            while (true) {
                iDanmakuFilter = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (((IDanmakuFilter) next).predict(setRenderDanmakus)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            IDanmakuFilter iDanmakuFilter2 = (IDanmakuFilter) next;
            boolean z = false;
            if (setRenderDanmakus.isVisible()) {
                if (iDanmakuFilter2 != null) {
                    if (iDanmakuFilter2.keepVisible()) {
                        Iterator<T> it2 = danmakuEngine.filters.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next2 = it2.next();
                            IDanmakuFilter iDanmakuFilter3 = (IDanmakuFilter) next2;
                            if (!iDanmakuFilter3.keepVisible() && iDanmakuFilter3.predict(setRenderDanmakus)) {
                                iDanmakuFilter = next2;
                                break;
                            }
                        }
                        iDanmakuFilter2 = iDanmakuFilter;
                        if (iDanmakuFilter == null) {
                            setRenderDanmakus.invalidFilterAfterDismiss();
                        }
                        if (iDanmakuFilter2 != null) {
                        }
                    }
                    z = true;
                }
                setRenderDanmakus.resetFilter(z, danmakuEngine.filterGenerateCount);
            } else {
                if (iDanmakuFilter2 != null) {
                    z = true;
                }
                setRenderDanmakus.resetFilter(z, danmakuEngine.filterGenerateCount);
            }
        }
        return !setRenderDanmakus.isFiltered();
    }

    public void processIdle(DanmakuTime danmakuTime, List<? extends IDanmakuItem> renderDanmakus, IDanmakuItem iDanmakuItem) {
        Object next;
        Intrinsics.checkNotNullParameter(danmakuTime, "danmakuTime");
        Intrinsics.checkNotNullParameter(renderDanmakus, "renderDanmakus");
        if (renderDanmakus.isEmpty() && iDanmakuItem == null) {
            Iterator<T> it = this.preparedDanmakus.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((IDanmakuItem) next).getLocator().isLate(danmakuTime)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            IDanmakuItem iDanmakuItem2 = (IDanmakuItem) next;
            if (iDanmakuItem2 != null) {
                idleWhenBlank(iDanmakuItem2.getLocator().beginTime() - danmakuTime.getPlayTime());
                return;
            } else if (this.nextPrepareTime < this.dataSource.duration()) {
                idleWhenBlank(this.nextPrepareTime - danmakuTime.getVideoTime());
                return;
            } else {
                idleWhenBlank(Long.MAX_VALUE);
                return;
            }
        }
        if (!this.renderRoot.viewVisible()) {
            clearRenderDanmakus$feed_danmaku_sdk_release();
            idleWhenBlank(Long.MAX_VALUE);
        } else {
            GlobalMonitor.INSTANCE.danmakuBlank(0L);
            this.driver.cancelIdle();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void clearRunningDanmakus$default(DanmakuEngine danmakuEngine, List list, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                list = null;
            }
            danmakuEngine.clearRunningDanmakus(list);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: clearRunningDanmakus");
    }

    private final void doPrepareDanmakus(long j, long j2, boolean z, Map<Integer, ? extends IDanmakuItem> map) {
        long j3;
        boolean z2;
        if (j2 <= j) {
            return;
        }
        if (j2 < this.dataSource.duration()) {
            j3 = j2 - this.prepareAheadTime;
        } else {
            j3 = j2;
        }
        this.nextPrepareTime = j3;
        if (j == this.preparedRange.getEnd()) {
            z2 = true;
        } else {
            z2 = false;
        }
        IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
        if (logger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doPrepareDanmakus: [");
            sb.append(j);
            sb.append(',');
            sb.append(j2);
            sb.append("),isAppend=");
            sb.append(z2);
            sb.append(",resetRetainer=");
            sb.append(z);
            sb.append(",boundary=");
            sb.append(map);
            IDanmakuLog.DefaultImpls.d$default(logger, "danmaku_upper", StringBuilderCache.release(sb), false, null, 12, null);
        }
        this.preparingJob = BuildersKt__Builders_commonKt.launch$default(this.prepareScope, null, null, new AnonymousClass2(j, j2, z2, z, map, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ java.lang.Object sourceChanged$suspendImpl(com.bytedance.common.ultra.danmaku.core.DanmakuEngine r13, java.util.List<? extends com.bytedance.common.ultra.danmaku.model.IDanmakuItem> r14, boolean r15, kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.ultra.danmaku.core.DanmakuEngine.sourceChanged$suspendImpl(com.bytedance.common.ultra.danmaku.core.DanmakuEngine, java.util.List, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0112 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0113  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object doPrepareDanmakus(long r23, long r25, boolean r27, kotlin.jvm.functions.Function0<kotlin.Unit> r28, kotlin.coroutines.Continuation<? super kotlin.Unit> r29) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.ultra.danmaku.core.DanmakuEngine.doPrepareDanmakus(long, long, boolean, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object sourceChanged$default(DanmakuEngine danmakuEngine, List list, boolean z, Continuation continuation, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = true;
            }
            return danmakuEngine.sourceChanged(list, z, continuation);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sourceChanged");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v30, types: [com.bytedance.common.ultra.danmaku.core.DanmakuEngine$dataChangedObserver$1, com.bytedance.common.ultra.danmaku.data.IDanmakuSourceObservable$Observer] */
    public DanmakuEngine(DanmakuContext context, IUpdateDriver driver, IDanmakuTimer timer, IDanmakuPlayer player, IRenderRoot renderRoot, IDanmakuRetainer retainer, DanmakuMonitor monitor, int i, FilterRegister filterRegister, IDanmakuGuideFeature.Generator guidGenerator, IDanmakuDataSource dataSource) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(driver, "driver");
        Intrinsics.checkNotNullParameter(timer, "timer");
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(renderRoot, "renderRoot");
        Intrinsics.checkNotNullParameter(retainer, "retainer");
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        Intrinsics.checkNotNullParameter(filterRegister, "filterRegister");
        Intrinsics.checkNotNullParameter(guidGenerator, "guidGenerator");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.context = context;
        this.driver = driver;
        this.timer = timer;
        this.player = player;
        this.renderRoot = renderRoot;
        this.retainer = retainer;
        this.monitor = monitor;
        this.rePlayCount = i;
        this.filterRegister = filterRegister;
        this.guidGenerator = guidGenerator;
        this.maxReplayCount = 10;
        long[] jArr = new long[10];
        int i2 = 0;
        do {
            jArr[i2] = 0;
            i2++;
        } while (i2 < 10);
        this.rePlayPlayTime = jArr;
        this.isRetainerInvalid = true;
        DanmakuGlobalConfig.Companion companion = DanmakuGlobalConfig.Companion;
        long maxKeepOnScreenDuration = companion.getInstance().getMaxKeepOnScreenDuration();
        this.keepOnScreenDuration = maxKeepOnScreenDuration;
        this.prepareAheadTime = companion.getInstance().getPrepareAheadTime();
        this.useDanmakuTime = companion.getInstance().getUseDanmakuTime();
        this.maxPreparedDuration = maxKeepOnScreenDuration;
        this.minPreparedDuration = 1000;
        this.prepareScope = CoroutineScopeKt.CoroutineScope(this.context.getBatchCoroutineContext().plus(this.context.getExceptionHandler()));
        this.typesetStep = companion.getInstance().getTypesetBatchStepMills();
        this.preparedRange = new PreparedRange(0L, 0L, this.rePlayCount);
        this.preparedDanmakus = new ArrayList();
        this.runningDanmakus = new ArrayList<>();
        this.idleThreshold = 48L;
        ArrayList arrayList = new ArrayList();
        this.filterRegister.getFilters$feed_danmaku_sdk_release(arrayList);
        this.filters = arrayList;
        ?? r0 = new IDanmakuSourceObservable.Observer() { // from class: com.bytedance.common.ultra.danmaku.core.DanmakuEngine$dataChangedObserver$1
            @Override // com.bytedance.common.ultra.danmaku.data.IDanmakuSourceObservable.Observer
            public void onDanmakuAdd(IDanmakuItem danmaku) {
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
                this.this$0.addDanmaku(danmaku);
            }

            @Override // com.bytedance.common.ultra.danmaku.data.IDanmakuSourceObservable.Observer
            public void onDanmakuDelete(IDanmakuItem danmaku) {
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
                this.this$0.processRunningDanmakusIfNeed();
            }

            @Override // com.bytedance.common.ultra.danmaku.data.IDanmakuSourceObservable.Observer
            public void onDanmakuInvalid(List<? extends IDanmakuItem> originList, boolean z) {
                Intrinsics.checkNotNullParameter(originList, "originList");
                BuildersKt__Builders_commonKt.launch$default(this.this$0.getContext().getDriverCoroutineScope(), null, null, new DanmakuEngine$dataChangedObserver$1$onDanmakuInvalid$1(this.this$0, originList, z, null), 3, null);
            }
        };
        this.dataChangedObserver = r0;
        dataSource.addDataChangedObserver(r0);
        this.dataSource = dataSource;
        this.renderDanmakus = new ArrayList<>();
        this.hideDanmakus = new ArrayList();
        this.tempVisibleRectF = new RectF();
    }
}
