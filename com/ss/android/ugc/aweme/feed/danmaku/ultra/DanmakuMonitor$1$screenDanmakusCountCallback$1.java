package com.ss.android.ugc.aweme.feed.danmaku.ultra;

import com.bytedance.common.ultra.danmaku.monitor.IDanmakuLog;
import com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes14.dex */
public /* synthetic */ class DanmakuMonitor$1$screenDanmakusCountCallback$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public DanmakuMonitor$1$screenDanmakusCountCallback$1(Object obj) {
        super(1, obj, DanmakuMonitor.class, "screenDanmakusCount", "screenDanmakusCount(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        this.receiver.getClass();
        MutableStateFlow<Integer> mutableStateFlow = DanmakuMonitor.LIZIZ;
        if (mutableStateFlow.getValue().intValue() != i) {
            IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
            if (logger != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("screenDanmakusCount: ");
                sb.append(i);
                IDanmakuLog.DefaultImpls.v$default(logger, "DanmakuMonitor", StringBuilderCache.release(sb), null, 4, null);
            }
            mutableStateFlow.setValue(Integer.valueOf(i));
        }
    }
}
