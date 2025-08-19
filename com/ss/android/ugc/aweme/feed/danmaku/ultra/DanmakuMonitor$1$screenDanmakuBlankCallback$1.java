package com.ss.android.ugc.aweme.feed.danmaku.ultra;

import com.bytedance.common.ultra.danmaku.monitor.IDanmakuLog;
import com.bytedance.common.ultra.danmaku.view.DanmakuGlobalConfig;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes14.dex */
public /* synthetic */ class DanmakuMonitor$1$screenDanmakuBlankCallback$1 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    public DanmakuMonitor$1$screenDanmakuBlankCallback$1(Object obj) {
        super(1, obj, DanmakuMonitor.class, "screenDanmakuBlankCallback", "screenDanmakuBlankCallback(J)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Long l) {
        invoke(l.longValue());
        return Unit.INSTANCE;
    }

    public final void invoke(long j) {
        boolean z;
        this.receiver.getClass();
        if (j > 1000) {
            z = true;
        } else {
            z = false;
        }
        MutableStateFlow<Boolean> mutableStateFlow = DanmakuMonitor.LIZJ;
        if (mutableStateFlow.getValue().booleanValue() != z) {
            IDanmakuLog logger = DanmakuGlobalConfig.Companion.getInstance().getLogger();
            if (logger != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("screenDanmakuBlankCallback: ");
                sb.append(z);
                IDanmakuLog.DefaultImpls.i$default(logger, "DanmakuMonitor", StringBuilderCache.release(sb), false, null, 12, null);
            }
            mutableStateFlow.setValue(Boolean.valueOf(z));
        }
    }
}
