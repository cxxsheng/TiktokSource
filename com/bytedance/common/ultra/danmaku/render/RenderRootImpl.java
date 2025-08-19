package com.bytedance.common.ultra.danmaku.render;

import com.bytedance.common.ultra.danmaku.DanmakuContext;
import com.bytedance.common.ultra.danmaku.core.DanmakuTime;
import com.bytedance.common.ultra.danmaku.core.IDanmakuPlayer;
import com.bytedance.common.ultra.danmaku.core.IDanmakuTimer;
import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;
import com.bytedance.common.ultra.danmaku.monitor.GlobalMonitor;
import com.bytedance.common.ultra.danmaku.monitor.IDanmakuLog;
import com.bytedance.common.ultra.danmaku.render.RenderRootImpl;
import com.bytedance.common.ultra.danmaku.render.mask.IMaskRenderer;
import com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes14.dex */
public class RenderRootImpl implements IRenderRoot {
    public static final int $stable = 8;
    public final MutableStateFlow<Boolean> animatorStateFlow;
    public final DanmakuContext context;
    public Function1<? super IDanmakuItem, Boolean> filter;
    public long lastPlayTime;
    public long lastRenderSystemTimeMills;
    public final IMaskRenderer maskRenderer;
    public final Function1<Integer, Unit> nextFrameTrigger;
    public final IDanmakuPlayer player;
    public final IRenderBridge renderBridge;
    public List<? extends IDanmakuItem> renderDanmakus;
    public int showingDanmakusCount;
    public IDanmakuItem suspendDanmaku;
    public final IDanmakuTimer timer;
    public final StateFlow<Boolean> viewVisibleStateFlow;

    public static final boolean filter$lambda$0(IDanmakuItem iDanmakuItem) {
        Intrinsics.checkNotNullParameter(iDanmakuItem, "<this>");
        return true;
    }

    @Override // com.bytedance.common.ultra.danmaku.render.IRenderRoot
    public MutableStateFlow<Boolean> getAnimatorStateFlow() {
        return this.animatorStateFlow;
    }

    @Override // com.bytedance.common.ultra.danmaku.render.IRenderRoot
    public IMaskRenderer getMaskRenderer() {
        return this.maskRenderer;
    }

    @Override // com.bytedance.common.ultra.danmaku.render.IRenderRoot
    public int renderDanmakusCount() {
        return this.showingDanmakusCount;
    }

    @Override // com.bytedance.common.ultra.danmaku.render.IRenderRoot
    public boolean viewVisible() {
        return this.viewVisibleStateFlow.getValue().booleanValue();
    }

    @Override // com.bytedance.common.ultra.danmaku.render.IRender
    public void render(Object canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        long j = this.lastPlayTime;
        long jNanoTime = System.nanoTime();
        renderInner(canvas);
        long jNanoTime2 = System.nanoTime() - jNanoTime;
        long j2 = this.lastPlayTime;
        IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
        if (logger != null) {
            StringBuilder sb = new StringBuilder("onDanmakuRender:play_time=");
            sb.append(j2);
            sb.append(",delta_play_time=");
            sb.append(j2 - j);
            sb.append(",delta_sys_time=");
            long j3 = this.lastRenderSystemTimeMills;
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.lastRenderSystemTimeMills = jCurrentTimeMillis;
            sb.append(jCurrentTimeMillis - j3);
            sb.append(",show_danmaku_cnt=");
            sb.append(this.showingDanmakusCount);
            sb.append(",render_cost_time=");
            sb.append(jNanoTime2 / 1000000.0f);
            IDanmakuLog.DefaultImpls.v$default(logger, "danmaku_render_frame", sb.toString(), null, 4, null);
        }
    }

    private final <C> void renderInner(C c) {
        DanmakuTime danmakuTime = this.timer.getDanmakuTime();
        if (DanmakuGlobalConfig.Companion.getInstance().isDebugMode()) {
            IRenderBridge iRenderBridge = this.renderBridge;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(danmakuTime.getVideoTime());
            sb.append(" | ");
            sb.append(danmakuTime.getPlayTime());
            iRenderBridge.renderDebugInfo(c, StringBuilderCache.release(sb));
        }
        int i = 1;
        if (!(!this.renderDanmakus.isEmpty()) && this.suspendDanmaku == null) {
            this.showingDanmakusCount = 0;
        } else {
            Iterator<T> it = this.renderDanmakus.iterator();
            while (it.hasNext()) {
                ((IDanmakuItem) it.next()).position(danmakuTime);
            }
            List<? extends IDanmakuItem> list = this.renderDanmakus;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
            this.renderBridge.renderItems(c, this.context, getMaskRenderer(), arrayList, this.suspendDanmaku, this.filter);
            int size = this.renderDanmakus.size();
            if (this.suspendDanmaku == null) {
                i = 0;
            }
            int i2 = size + i;
            this.showingDanmakusCount = i2;
            GlobalMonitor.INSTANCE.showCount(this.player, i2);
        }
        this.lastPlayTime = danmakuTime.getVideoTime();
    }

    @Override // com.bytedance.common.ultra.danmaku.render.IRenderRoot
    public void setRenderDanmakus(List<? extends IDanmakuItem> runningDanmakus, IDanmakuItem iDanmakuItem, Function1<? super IDanmakuItem, Boolean> filter) {
        int i;
        Intrinsics.checkNotNullParameter(runningDanmakus, "runningDanmakus");
        Intrinsics.checkNotNullParameter(filter, "filter");
        this.renderDanmakus = runningDanmakus;
        this.suspendDanmaku = iDanmakuItem;
        this.filter = filter;
        Function1<Integer, Unit> function1 = this.nextFrameTrigger;
        int size = runningDanmakus.size();
        if (iDanmakuItem != null) {
            i = 1;
        } else {
            i = 0;
        }
        function1.invoke(Integer.valueOf(size + i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RenderRootImpl(IDanmakuPlayer player, IDanmakuTimer timer, DanmakuContext context, Function1<? super Integer, Unit> nextFrameTrigger, StateFlow<Boolean> viewVisibleStateFlow, IMaskRenderer maskRenderer) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(timer, "timer");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(nextFrameTrigger, "nextFrameTrigger");
        Intrinsics.checkNotNullParameter(viewVisibleStateFlow, "viewVisibleStateFlow");
        Intrinsics.checkNotNullParameter(maskRenderer, "maskRenderer");
        this.player = player;
        this.timer = timer;
        this.context = context;
        this.nextFrameTrigger = nextFrameTrigger;
        this.viewVisibleStateFlow = viewVisibleStateFlow;
        this.maskRenderer = maskRenderer;
        this.animatorStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.renderDanmakus = CollectionsKt__CollectionsKt.emptyList();
        this.renderBridge = DanmakuGlobalConfig.Companion.getInstance().getRenderBridge();
        this.filter = new Function1() { // from class: X.0XAx
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(RenderRootImpl.filter$lambda$0((IDanmakuItem) obj));
            }
        };
    }
}
