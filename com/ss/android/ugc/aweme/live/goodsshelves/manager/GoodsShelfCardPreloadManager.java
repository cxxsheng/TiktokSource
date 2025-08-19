package com.ss.android.ugc.aweme.live.goodsshelves.manager;

import X.C01JR;
import X.C2207291BKi;
import X.C2320931FmK;
import X.C2320981FmP;
import X.C2321061FmX;
import X.C2321091Fma;
import X.C2321261Fmr;
import X.C2321491FnE;
import X.C2322381Fof;
import X.C2340401Gcd;
import X.C2342311Gfi;
import X.C3289019g;
import X.InterfaceC2321521FnH;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.live.experiment.LiveLocalLifeIsDSLCacheExperiment;
import com.ss.android.ugc.aweme.live.goodsshelves.manager.GoodsShelfCardPreloadManager;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class GoodsShelfCardPreloadManager {
    public static GoodsShelfCardPreloadManager LIZLLL;
    public C2320981FmP LIZ;
    public LynxCachedViewInfo LIZIZ;
    public C2321061FmX LIZJ;

    public static final class LynxCachedViewInfo {
        public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(642));
        public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(643));

        public final List<C2321261Fmr> LIZIZ() {
            return (List) this.LIZ.getValue();
        }

        public final void LIZ(int i, Context context, String uniqueKey) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            if (C3289019g.LIZ() != 1) {
                return;
            }
            String strLJIIZILJ = C2342311Gfi.LJIIZILJ();
            if (strLJIIZILJ.length() == 0) {
                return;
            }
            while (i > 0) {
                C2321261Fmr c2321261Fmr = new C2321261Fmr(context, uniqueKey);
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                c2321261Fmr.getLynxView().setListener(new InterfaceC2321521FnH() { // from class: X.1Fme
                    @Override // X.InterfaceC2321521FnH
                    public final void onFail(String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                    }

                    @Override // X.InterfaceC2321521FnH
                    public final void onSuccess() {
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        GoodsShelfCardPreloadManager.LynxCachedViewInfo lynxCachedViewInfo = this.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("loadSuccess async time = ");
                        sb.append(jElapsedRealtime2 - jElapsedRealtime);
                        String msg = StringBuilderCache.release(sb);
                        lynxCachedViewInfo.getClass();
                        Intrinsics.checkNotNullParameter(msg, "msg");
                    }
                });
                LIZIZ().add(c2321261Fmr);
                C2321491FnE.LIZ(c2321261Fmr.getLynxView(), strLJIIZILJ, null, 0, 6);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadSuccess sync time = ");
                sb.append(jElapsedRealtime2 - jElapsedRealtime);
                String msg = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(msg, "msg");
                i--;
            }
        }
    }

    public final void LJFF(View view) {
        LynxCachedViewInfo lynxCachedViewInfo = this.LIZIZ;
        if (lynxCachedViewInfo != null && (view instanceof C2321261Fmr)) {
            if (!lynxCachedViewInfo.LIZIZ().contains(view)) {
                lynxCachedViewInfo.LIZIZ().add(view);
            }
            ((List) lynxCachedViewInfo.LIZIZ.getValue()).remove(view);
        }
    }

    public final C2320931FmK LIZ(String templateVersion) {
        String templateVersion2;
        Intrinsics.checkNotNullParameter(templateVersion, "templateVersion");
        C2320981FmP c2320981FmP = this.LIZ;
        if (c2320981FmP == null || ((Number) LiveLocalLifeIsDSLCacheExperiment.LIZ.getValue()).intValue() <= 0) {
            return null;
        }
        C2320931FmK c2320931FmK = (C2320931FmK) CollectionsKt__MutableCollectionsKt.removeFirstOrNull(c2320981FmP.LIZJ);
        if (c2320981FmP.LIZJ.isEmpty()) {
            c2320981FmP.LIZJ(false);
        }
        if (c2320931FmK != null) {
            templateVersion2 = c2320931FmK.getTemplateVersion();
        } else {
            templateVersion2 = null;
        }
        if (Intrinsics.areEqual(templateVersion, templateVersion2)) {
            C2340401Gcd.LIZIZ("live_life_performance_pre_load_status", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("location", "dsl_card"), TuplesKt.to("status", "success")), false);
            return c2320931FmK;
        }
        C2340401Gcd.LIZIZ("live_life_performance_pre_load_status", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("location", "dsl_card"), TuplesKt.to("status", "fail")), false);
        return null;
    }

    @Deprecated(message = "lynx 卡片已经废弃。预加载失效，uniqueKey 不保证和直播间对应")
    public final C2321261Fmr LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LynxCachedViewInfo lynxCachedViewInfo = this.LIZIZ;
        if (lynxCachedViewInfo != null) {
            String uniqueKey = LiveLocalLifeViewModel.f11070O;
            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            C2321261Fmr c2321261Fmr = (C2321261Fmr) CollectionsKt___CollectionsKt.firstOrNull((List) lynxCachedViewInfo.LIZIZ());
            if (c2321261Fmr != null) {
                lynxCachedViewInfo.LIZIZ().remove(c2321261Fmr);
            } else {
                c2321261Fmr = new C2321261Fmr(context, uniqueKey);
            }
            ((List) lynxCachedViewInfo.LIZIZ.getValue()).add(c2321261Fmr);
            if (lynxCachedViewInfo.LIZIZ().isEmpty()) {
                lynxCachedViewInfo.LIZ(3, context, uniqueKey);
            }
            return c2321261Fmr;
        }
        return null;
    }

    public final void LJ(View cardView) {
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        C2320981FmP c2320981FmP = this.LIZ;
        if (c2320981FmP != null && ((Number) LiveLocalLifeIsDSLCacheExperiment.LIZ.getValue()).intValue() > 0 && (cardView instanceof C2320931FmK) && c2320981FmP.LIZJ.size() < c2320981FmP.LIZ && !c2320981FmP.LIZJ.contains(cardView)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recycle dsl card ");
            sb.append(cardView);
            ALog.i("DSLCachedViewInfo", StringBuilderCache.release(sb));
            c2320981FmP.LIZJ.add(cardView);
        }
    }

    public final void LIZLLL(Context context, String uniqueKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        if (C01JR.LIZ()) {
            if (this.LIZ == null) {
                this.LIZ = new C2320981FmP();
            }
            C2320981FmP c2320981FmP = this.LIZ;
            if (c2320981FmP != null) {
                c2320981FmP.LIZIZ = context;
                c2320981FmP.LIZJ(false);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("location", "live_shelf");
            C2322381Fof.LIZ("dsl_view_preload", linkedHashMap);
            return;
        }
        if (C3289019g.LIZ() == 1) {
            if (this.LIZIZ == null) {
                this.LIZIZ = new LynxCachedViewInfo();
            }
            LynxCachedViewInfo lynxCachedViewInfo = this.LIZIZ;
            if (lynxCachedViewInfo != null) {
                lynxCachedViewInfo.LIZ(10, context, uniqueKey);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("type", "shelf_card");
            C2322381Fof.LIZ("lynx_view_preload", linkedHashMap2);
            return;
        }
        if (this.LIZJ == null) {
            this.LIZJ = new C2321061FmX();
        }
        C2321061FmX c2321061FmX = this.LIZJ;
        if (c2321061FmX != null) {
            for (int i : c2321061FmX.LIZ) {
                Nita.INSTANCE.getClass();
                if (Nita.LJIIJJI(i, context, "nita_view_tag_goods_shelves")) {
                    return;
                }
            }
            Nita nita = Nita.INSTANCE;
            nita.addNitaView(new C2207291BKi("nita_view_tag_goods_shelves", c2321061FmX.LIZ));
            nita.addNitaView(new C2207291BKi("nita_view_tag_load_only_one", c2321061FmX.LIZIZ));
            nita.preCreateView("nita_view_tag_goods_shelves", 5, context);
            nita.preCreateView("nita_view_tag_load_only_one", 1, context);
        }
    }

    public final View LIZJ(int i, Activity context, ViewGroup viewParent) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        C2321061FmX c2321061FmX = this.LIZJ;
        if (c2321061FmX != null) {
            if (ArraysKt___ArraysKt.contains(c2321061FmX.LIZ, i)) {
                str = "nita_view_tag_goods_shelves";
            } else {
                str = "nita_view_tag_load_only_one";
            }
            Nita nita = Nita.INSTANCE;
            nita.getClass();
            if (Nita.LJIIJJI(i, context, str)) {
                C2321061FmX.LIZLLL = true;
                View view = nita.getNitaView(str).getView(i, context, false);
                c2321061FmX.LIZJ.put(view, new C2321091Fma(i, str, view));
                return view;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewParent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return null;
    }
}
