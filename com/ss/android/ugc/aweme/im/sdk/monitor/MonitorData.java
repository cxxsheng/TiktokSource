package com.ss.android.ugc.aweme.im.sdk.monitor;

import X.C513310Jxu;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.monitor.MonitorData;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes5.dex */
public abstract class MonitorData implements Serializable {
    public static final C513310Jxu Companion = new Object() { // from class: X.0Jxu
    };
    public final Lazy data$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(278));
    public long start = System.currentTimeMillis();

    public abstract String monitorEventKey();

    public final ConcurrentHashMap<String, Serializable> getData() {
        return (ConcurrentHashMap) this.data$delegate.getValue();
    }

    public final void end(final Function1<? super Map<String, ? extends Serializable>, ? extends Map<String, ? extends Serializable>> function1) {
        if (this.start <= 0) {
            return;
        }
        Lazy lazy = ImMonitorHelper.LIZ;
        ImMonitorHelper.LIZJ(monitorEventKey());
        final long jCurrentTimeMillis = System.currentTimeMillis() - this.start;
        ImThreadManager.LIZ().execute(new Runnable() { // from class: X.0Jxt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Map<String, Serializable> data;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Function1<Map<String, ? extends Serializable>, Map<String, Serializable>> function12 = function1;
                if (function12 == null || (data = function12.invoke(this.getData())) == null) {
                    data = this.getData();
                }
                Iterator<Map.Entry<String, Serializable>> it = data.entrySet().iterator();
                while (true) {
                    String string = "";
                    if (it.hasNext()) {
                        Map.Entry<String, Serializable> next = it.next();
                        if (!(next.getValue() instanceof Number) && !(next.getValue() instanceof Boolean)) {
                            String strLIZJ = C0K4F.LIZJ(next.getValue());
                            if (strLIZJ != null) {
                                string = strLIZJ;
                            }
                        } else {
                            string = next.getValue().toString();
                        }
                        linkedHashMap.put(next.getKey(), string);
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("");
                        sb.append(jCurrentTimeMillis);
                        linkedHashMap.put("duration", StringBuilderCache.release(sb));
                        C1866710yZG.LJFF(this.monitorEventKey(), linkedHashMap);
                        this.start = -1L;
                        return;
                    }
                }
            }
        });
    }

    public final void endInViewHolder(final RecyclerView recyclerView, final long j) {
        if (recyclerView != null) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0Kyp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LinearLayoutManager linearLayoutManager;
                    int iFindLastVisibleItemPosition;
                    if (this.a.start <= 0) {
                        return;
                    }
                    RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                    if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                        long j2 = j;
                        MonitorData monitorData = this.a;
                        if (linearLayoutManager.getStackFromEnd()) {
                            if (linearLayoutManager.getReverseLayout()) {
                                iFindLastVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                            } else {
                                iFindLastVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                            }
                        } else if (linearLayoutManager.getReverseLayout()) {
                            iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                        } else {
                            iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
                        }
                        if (j2 == iFindLastVisibleItemPosition) {
                            MonitorData.end$default(monitorData, null, 1, null);
                        }
                    }
                }
            });
        }
    }

    public final MonitorData put(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        getData().put(key, value);
        return this;
    }

    public final MonitorData traceTag(String tag, Map<String, ? extends Serializable> map) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        getData().put(tag, Long.valueOf(System.currentTimeMillis() - this.start));
        if (map != null) {
            for (Map.Entry<String, ? extends Serializable> entry : map.entrySet()) {
                ConcurrentHashMap<String, Serializable> data = getData();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(tag);
                sb.append('_');
                sb.append(entry.getKey());
                data.put(StringBuilderCache.release(sb), entry.getValue());
            }
        }
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void end$default(MonitorData monitorData, Function1 function1, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                function1 = null;
            }
            monitorData.end(function1);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: end");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MonitorData traceTag$default(MonitorData monitorData, String str, Map map, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                map = null;
            }
            monitorData.traceTag(str, map);
            return monitorData;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: traceTag");
    }
}
