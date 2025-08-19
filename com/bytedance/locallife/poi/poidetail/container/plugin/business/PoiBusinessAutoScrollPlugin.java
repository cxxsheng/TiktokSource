package com.bytedance.locallife.poi.poidetail.container.plugin.business;

import X.C1906380zbF;
import X.C1908520zeh;
import Y.AObserverS267S0100000_37;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.interact.AbstractInteractBehavior;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public final class PoiBusinessAutoScrollPlugin extends PoiDetailBizContainerPlugin {
    public boolean d;
    public String f;
    public int g;
    public boolean h;
    public boolean i;
    public final List<Pair<String, Integer>> e = new ArrayList();
    public long j = 300;

    /* JADX WARN: Removed duplicated region for block: B:21:0x0074  */
    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin, com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.locallife.dito.core.AbsDitoPlugin
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII() {
        /*
            r3 = this;
            super.LJII()
            com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter r0 = r3.LJ()
            X.0zif r2 = r0.LJJ()
            Y.AObserverS267S0100000_37 r1 = new Y.AObserverS267S0100000_37
            r0 = 136(0x88, float:1.9E-43)
            r1.<init>(r3, r0)
            r2.observeForever(r1)
            com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter r0 = r3.LJ()
            X.0zif r2 = r0.LJJI()
            Y.AObserverS267S0100000_37 r1 = new Y.AObserverS267S0100000_37
            r0 = 137(0x89, float:1.92E-43)
            r1.<init>(r3, r0)
            r2.observeForever(r1)
            com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter r0 = r3.LJ()
            X.0zqf r2 = r0.LJJIJIIJIL()
            Y.AObserverS267S0100000_37 r1 = new Y.AObserverS267S0100000_37
            r0 = 138(0x8a, float:1.93E-43)
            r1.<init>(r3, r0)
            r2.observeForever(r1)
            com.bytedance.locallife.dito.core.DitoFragment r0 = r3.LJFF()
            if (r0 == 0) goto L62
            android.content.Context r1 = r0.getContext()
            if (r1 == 0) goto L62
            com.ss.android.ugc.aweme.poi.settings.PoiSetting r0 = com.bytedance.locallife.poi.settings.IPoiSetting.LIZ()
            com.ss.android.ugc.aweme.poi.bean.AutoScrollConfig r2 = r0.LIZ()
            int r1 = X.C1905550zZu.LIZ(r1)
            r0 = 1
            if (r1 == r0) goto L77
            r0 = 2
            if (r1 == r0) goto L6d
            r0 = 3
            if (r1 == r0) goto L63
            if (r2 == 0) goto L74
            long r0 = r2.LIZ()
        L60:
            r3.j = r0
        L62:
            return
        L63:
            if (r2 == 0) goto L6a
            long r0 = r2.LIZJ()
            goto L60
        L6a:
            r0 = 900(0x384, double:4.447E-321)
            goto L60
        L6d:
            if (r2 == 0) goto L74
            long r0 = r2.LIZLLL()
            goto L60
        L74:
            r0 = 700(0x2bc, double:3.46E-321)
            goto L60
        L77:
            if (r2 == 0) goto L7e
            long r0 = r2.LIZIZ()
            goto L60
        L7e:
            r0 = 500(0x1f4, double:2.47E-321)
            goto L60
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessAutoScrollPlugin.LJII():void");
    }

    public final void LJJIIJZLJL() {
        CopyOnWriteArrayList copyOnWriteArrayList;
        String subType;
        if ((!((ArrayList) this.e).isEmpty()) && !this.d && (copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) LJI().q).get("body")) != null) {
            int size = copyOnWriteArrayList.size();
            for (int i = 0; i < size; i++) {
                int size2 = ((ArrayList) this.e).size();
                for (int i2 = 0; i2 < size2; i2++) {
                    if (((Number) ((Pair) ((ArrayList) this.e).get(i2)).getSecond()).intValue() != 1 || !Intrinsics.areEqual(((BaseDitoModel) copyOnWriteArrayList.get(i)).LIZIZ.LIZIZ, ((Pair) ((ArrayList) this.e).get(i2)).getFirst())) {
                        if (((Number) ((Pair) ((ArrayList) this.e).get(i2)).getSecond()).intValue() == 0) {
                            DitoNode ditoNode = ((BaseDitoModel) copyOnWriteArrayList.get(i)).LIZIZ.LIZ;
                            if (ditoNode != null) {
                                subType = ditoNode.getSubType();
                            } else {
                                subType = null;
                            }
                            if (Intrinsics.areEqual(subType, ((Pair) ((ArrayList) this.e).get(i2)).getFirst())) {
                            }
                        }
                    }
                    if (!this.i && !this.h) {
                        this.h = true;
                        return;
                    }
                    Object obj = copyOnWriteArrayList.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj, "list[i]");
                    final BaseDitoModel baseDitoModel = (BaseDitoModel) obj;
                    DitoFragment ditoFragmentLJFF = LJFF();
                    if (ditoFragmentLJFF != null) {
                        final AbstractInteractBehavior<? extends View> abstractInteractBehaviorGW = ditoFragmentLJFF.gW();
                        View view = ditoFragmentLJFF.getView();
                        if (view != null) {
                            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0zo4
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    AbstractInteractBehavior<? extends View> abstractInteractBehavior = abstractInteractBehaviorGW;
                                    if (abstractInteractBehavior != null) {
                                        abstractInteractBehavior.LJIIIZ();
                                    }
                                    this.LJ().LJLIL().setValue(new C1911500zjV(baseDitoModel, -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.g, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), true, 0.0f, 0, false, true, false, this.f, 184));
                                }
                            }, this.j);
                        }
                    }
                    this.d = true;
                    return;
                }
            }
        }
    }

    @Override // com.bytedance.locallife.poi.poidetail.container.plugin.PoiDetailBizContainerPlugin
    public final void LJJ(C1908520zeh data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (HostServiceUtilsKt.LJI().isLogin()) {
            this.i = true;
        }
    }

    @Override // com.bytedance.locallife.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIJ(C1906380zbF lifeData) {
        String str;
        String str2;
        List listSplit$default;
        Pair pair;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        DitoFragment ditoFragmentLJFF = LJFF();
        if (ditoFragmentLJFF == null) {
            return;
        }
        LJ().LJJJJLL().observe(ditoFragmentLJFF, new AObserverS267S0100000_37(this, 135));
        PoiBundle poiBundleLJIJJLI = LJIJJLI();
        if (poiBundleLJIJJLI != null && (str2 = poiBundleLJIJJLI.scrollToComponent) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"|"}, false, 0, 6, (Object) null)) != null) {
            for (Object obj : listSplit$default) {
                List<Pair<String, Integer>> list = this.e;
                if (Intrinsics.areEqual(obj, "city_page_feed_tab")) {
                    pair = new Pair("dito_common_tag", 0);
                } else {
                    pair = new Pair(obj, 1);
                }
                ((ArrayList) list).add(pair);
            }
        }
        PoiBundle poiBundleLJIJJLI2 = LJIJJLI();
        if (poiBundleLJIJJLI2 != null && (str = poiBundleLJIJJLI2.scrollToSubview) != null) {
            this.f = str;
        }
        PoiBundle poiBundleLJIJJLI3 = LJIJJLI();
        if (poiBundleLJIJJLI3 != null) {
            this.g = poiBundleLJIJJLI3.scrollOffset;
        }
    }
}
