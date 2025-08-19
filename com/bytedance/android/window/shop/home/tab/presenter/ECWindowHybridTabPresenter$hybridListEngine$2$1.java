package com.bytedance.android.window.shop.home.tab.presenter;

import X.C1G3B;
import X.C597660NPl;
import X.C597690NPo;
import X.C609560Nol;
import X.C609960NpP;
import android.graphics.Rect;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.util.ECFMPLynxLoadResult;
import com.bytedance.android.window.shop.WindowLaunchTask;
import com.bytedance.android.window.shop.home.WindowMonitor;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public /* synthetic */ class ECWindowHybridTabPresenter$hybridListEngine$2$1 extends FunctionReferenceImpl implements Function3<Long, Long, ECFMPLynxLoadResult, Unit> {
    public ECWindowHybridTabPresenter$hybridListEngine$2$1(Object obj) {
        super(3, obj, ECWindowHybridTabPresenter.class, "onFirstScreenCallback", "onFirstScreenCallback(JJLcom/bytedance/android/ec/hybrid/list/util/ECFMPLynxLoadResult;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Long l, Long l2, ECFMPLynxLoadResult eCFMPLynxLoadResult) {
        invoke(l.longValue(), l2.longValue(), eCFMPLynxLoadResult);
        return Unit.INSTANCE;
    }

    public final void invoke(long j, long j2, ECFMPLynxLoadResult p2) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(p2, "p2");
        final ECWindowHybridTabPresenter eCWindowHybridTabPresenter = (ECWindowHybridTabPresenter) this.receiver;
        C1G3B<?> c1g3bFl1 = eCWindowHybridTabPresenter.LLJLLL().fl1();
        if (c1g3bFl1 != null) {
            c1g3bFl1.LIZIZ(WindowLaunchTask.LJI, Unit.INSTANCE);
        }
        WindowMonitor monitor = eCWindowHybridTabPresenter.LLJLLL().i.getMonitor();
        if (monitor != null) {
            Map<String, String> mapGl1 = eCWindowHybridTabPresenter.LLJLLL().gl1(eCWindowHybridTabPresenter.LLJZIJLIL().h.LIZ);
            mapGl1.put("select_category", eCWindowHybridTabPresenter.LLJZIJLIL().f);
            Long startGapTime = eCWindowHybridTabPresenter.LLJLLL().i.getStartGapTime();
            if (startGapTime != null) {
                jLongValue = startGapTime.longValue();
            } else {
                jLongValue = Long.MAX_VALUE;
            }
            mapGl1.put("flag_open_gap", String.valueOf(jLongValue));
            monitor.stopWindowDurationMonitor(mapGl1);
        }
        C609560Nol c609560NolLIZ = C609960NpP.LIZ(eCWindowHybridTabPresenter.LLJZIJLIL().x);
        if (c609560NolLIZ != null) {
            c609560NolLIZ.LJIILL(eCWindowHybridTabPresenter.LLJLLL().i, null, null);
        }
        ECWindowHybridTabPresenter$holderBindProcessorManager$1 eCWindowHybridTabPresenter$holderBindProcessorManager$1 = eCWindowHybridTabPresenter.v;
        final C597660NPl c597660NPl = eCWindowHybridTabPresenter$holderBindProcessorManager$1.a;
        eCWindowHybridTabPresenter$holderBindProcessorManager$1.b.removeProcessor(c597660NPl.LJFF);
        eCWindowHybridTabPresenter$holderBindProcessorManager$1.c.removeProcessor(c597660NPl.LJ);
        C597660NPl c597660NPl2 = new C597660NPl();
        eCWindowHybridTabPresenter$holderBindProcessorManager$1.b.addProcessors(c597660NPl2.LJFF);
        eCWindowHybridTabPresenter$holderBindProcessorManager$1.c.addProcessors(c597660NPl2.LJ);
        eCWindowHybridTabPresenter$holderBindProcessorManager$1.a = c597660NPl2;
        TimonTransmit.android_view_View_post(eCWindowHybridTabPresenter.getView(), new Runnable() { // from class: X.0NPn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator<Map.Entry<BaseViewHolder, C597640NPj>> it = c597660NPl.LIZIZ.entrySet().iterator();
                while (it.hasNext()) {
                    BaseViewHolder key = it.next().getKey();
                    Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                    BaseViewHolder viewHolder = key;
                    Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                    Rect rect = new Rect();
                    if (!viewHolder.itemView.getGlobalVisibleRect(rect) || rect.top >= ScreenUtil.INSTANCE.getScreenHeight()) {
                        it.remove();
                    }
                }
            }
        });
        final long jNanoTime = System.nanoTime();
        C597690NPo c597690NPoEl1 = eCWindowHybridTabPresenter.LLJZIJLIL().el1();
        c597690NPoEl1.LJ.put(Long.valueOf(jNanoTime), CollectionsKt___CollectionsKt.toList(c597690NPoEl1.LIZLLL));
        ((ArrayList) c597690NPoEl1.LIZLLL).clear();
        TimonTransmit.android_view_View_postDelayed(eCWindowHybridTabPresenter.getView(), new Runnable() { // from class: com.bytedance.android.window.shop.home.tab.presenter.ECWindowHybridTabPresenter$onFirstScreenCallback$3
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:50:0x012e  */
            /* JADX WARN: Removed duplicated region for block: B:71:0x019d  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 1187
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.window.shop.home.tab.presenter.ECWindowHybridTabPresenter$onFirstScreenCallback$3.run():void");
            }
        }, 5000L);
    }
}
