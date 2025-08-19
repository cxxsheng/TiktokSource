package com.bytedance.locallife.tempo2.pipeline.task;

import X.C0CVD;
import X.C1869320ydT;
import X.C1869350ydW;
import X.C1870220yev;
import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.ViewLoadStatus;
import com.bytedance.locallife.tempo2.basic.PreloadMode;
import com.bytedance.locallife.tempo2.debug.module.log.Level;
import com.bytedance.memoryx.StringBuilderCache;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public final class NotificationsTaskKt {
    public static final void LIZ(final C1869320ydT c1869320ydT, final TempoView rootView, TempoTemplateCard tempoTemplateCard) {
        boolean z;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        if (c1869320ydT == null) {
            return;
        }
        final C0CVD c0cvd = new C0CVD(c1869320ydT.LJIIJJI, c1869320ydT.LJII.c);
        if (tempoTemplateCard != null) {
            z = tempoTemplateCard.LJII;
        } else {
            z = false;
        }
        rootView.setLoadFromCache(z);
        if (c1869320ydT.LJIIJ == PreloadMode.FULL) {
            JSONObject metricsInfo = c1869320ydT.LJFF.LIZJ();
            Intrinsics.checkNotNullParameter(metricsInfo, "metricsInfo");
            C1870220yev.LJ();
            C1869350ydW.LIZ.LIZIZ("tempo2_full_preload_performance", metricsInfo);
            return;
        }
        TimonTransmit.android_view_View_post(rootView, new Runnable() { // from class: X.0ydQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C1869320ydT c1869320ydT2 = c1869320ydT;
                if (!c1869320ydT2.LJII.b) {
                    JSONObject metricsInfo2 = c1869320ydT2.LJFF.LIZJ();
                    TempoView tempoView = rootView;
                    C0CVD loadResult = c0cvd;
                    tempoView.getClass();
                    Intrinsics.checkNotNullParameter(loadResult, "loadResult");
                    Intrinsics.checkNotNullParameter(metricsInfo2, "metricsInfo");
                    if (tempoView.C != ViewLoadStatus.LOADED_FAIL) {
                        C1870220yev.LJ();
                        C1869350ydW.LIZ.LIZIZ("tempo2_load_performance", metricsInfo2);
                        String str = tempoView.c;
                        Iterator<InterfaceC996620bvt> it = tempoView.l.iterator();
                        while (it.hasNext()) {
                            it.next().LIZ(str, loadResult, metricsInfo2);
                        }
                    }
                    if (C1869770yeC.LIZIZ) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("卡片加载成功，性能数据为：");
                        sb.append(metricsInfo2);
                        String strRelease = StringBuilderCache.release(sb);
                        C1869250ydM c1869250ydM = c1869320ydT.LJI;
                        if (c1869250ydM != null) {
                            Level level = Level.Info;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            String name = ThreadMethodProxy.currentThread().getName();
                            Intrinsics.checkNotNullExpressionValue(name, "currentThread().name");
                            c1869250ydM.LIZIZ(jCurrentTimeMillis, level, TrackLoadSettingsAtom.TYPE, strRelease, name, String.valueOf(ThreadMethodProxy.currentThread().getId()));
                        }
                    }
                }
            }
        });
        BuildersKt__Builders_commonKt.launch$default(c1869320ydT.LIZ.LJIILL, Dispatchers.getMain(), null, new NotificationsTaskKt$notificationsTask$2(c1869320ydT, rootView, c0cvd, null), 2, null);
    }
}
