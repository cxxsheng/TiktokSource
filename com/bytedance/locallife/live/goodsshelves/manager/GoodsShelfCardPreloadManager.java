package com.bytedance.locallife.live.goodsshelves.manager;

import X.AnonymousClass0290;
import X.C2320921FmJ;
import X.C2320961FmN;
import X.C2321151Fmg;
import X.C2321161Fmh;
import X.C2321301Fmv;
import X.C2321541FnJ;
import X.C2322351Foc;
import X.C2342301Gfh;
import X.C5829028y;
import X.InterfaceC1912620zlJ;
import X.InterfaceC2321171Fmi;
import X.InterfaceC2321571FnM;
import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.experiment.LiveLocalLifeIsDSLCacheExperiment;
import com.bytedance.locallife.live.goodsshelves.manager.GoodsShelfCardPreloadManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class GoodsShelfCardPreloadManager {
    public static GoodsShelfCardPreloadManager LIZLLL;
    public C2320961FmN LIZ;
    public LynxCachedViewInfo LIZIZ;
    public C2321161Fmh LIZJ;

    public static final class LynxCachedViewInfo {
        public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(281));
        public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(282));

        public final List<C2321301Fmv> LIZIZ() {
            return (List) this.LIZ.getValue();
        }

        public final void LIZ(int i, Context context, String uniqueKey) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            if (C5829028y.LIZ() != 1) {
                return;
            }
            String strLJIIJJI = C2342301Gfh.LJIIJJI();
            if (strLJIIJJI.length() == 0) {
                return;
            }
            while (i > 0) {
                C2321301Fmv c2321301Fmv = new C2321301Fmv(context, uniqueKey);
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                c2321301Fmv.getLynxView().setListener(new InterfaceC2321571FnM() { // from class: X.1Fmo
                    @Override // X.InterfaceC2321571FnM
                    public final void onFail(String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                    }

                    @Override // X.InterfaceC2321571FnM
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
                LIZIZ().add(c2321301Fmv);
                C2321541FnJ.LIZ(c2321301Fmv.getLynxView(), strLJIIJJI, null, 0, 6);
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
        if (lynxCachedViewInfo != null && (view instanceof C2321301Fmv)) {
            if (!lynxCachedViewInfo.LIZIZ().contains(view)) {
                lynxCachedViewInfo.LIZIZ().add(view);
            }
            ((List) lynxCachedViewInfo.LIZIZ.getValue()).remove(view);
        }
    }

    public final C2320921FmJ LIZ(String templateVersion) {
        String templateVersion2;
        String templateVersion3;
        Intrinsics.checkNotNullParameter(templateVersion, "templateVersion");
        C2320961FmN c2320961FmN = this.LIZ;
        if (c2320961FmN == null || ((Number) LiveLocalLifeIsDSLCacheExperiment.LIZ.getValue()).intValue() <= 0) {
            return null;
        }
        C2320921FmJ c2320921FmJ = (C2320921FmJ) CollectionsKt__MutableCollectionsKt.removeFirstOrNull(c2320961FmN.LIZJ);
        if (c2320961FmN.LIZJ.isEmpty()) {
            c2320961FmN.LIZJ(false);
        }
        if (c2320921FmJ != null) {
            templateVersion2 = c2320921FmJ.getTemplateVersion();
        } else {
            templateVersion2 = null;
        }
        if (Intrinsics.areEqual(templateVersion, templateVersion2)) {
            InterfaceC1912620zlJ interfaceC1912620zlJLJ = LiveLifeSaaSUtil.LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get dsl cached view Holder ");
            sb.append(c2320921FmJ);
            interfaceC1912620zlJLJ.i("DSLCachedViewInfo", StringBuilderCache.release(sb));
            return c2320921FmJ;
        }
        InterfaceC1912620zlJ interfaceC1912620zlJLJ2 = LiveLifeSaaSUtil.LJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("miss cache due to version not match ");
        sb2.append(templateVersion);
        sb2.append(' ');
        if (c2320921FmJ != null) {
            templateVersion3 = c2320921FmJ.getTemplateVersion();
        } else {
            templateVersion3 = null;
        }
        sb2.append(templateVersion3);
        interfaceC1912620zlJLJ2.i("DSLCachedViewInfo", StringBuilderCache.release(sb2));
        return null;
    }

    @Deprecated(message = "lynx 卡片已经废弃。预加载失效，uniqueKey 不保证和直播间对应")
    public final C2321301Fmv LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LynxCachedViewInfo lynxCachedViewInfo = this.LIZIZ;
        if (lynxCachedViewInfo != null) {
            String uniqueKey = LiveLocalLifeViewModel.f8018O;
            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            C2321301Fmv c2321301Fmv = (C2321301Fmv) CollectionsKt___CollectionsKt.firstOrNull((List) lynxCachedViewInfo.LIZIZ());
            if (c2321301Fmv != null) {
                lynxCachedViewInfo.LIZIZ().remove(c2321301Fmv);
            } else {
                c2321301Fmv = new C2321301Fmv(context, uniqueKey);
            }
            ((List) lynxCachedViewInfo.LIZIZ.getValue()).add(c2321301Fmv);
            if (lynxCachedViewInfo.LIZIZ().isEmpty()) {
                lynxCachedViewInfo.LIZ(3, context, uniqueKey);
            }
            return c2321301Fmv;
        }
        return null;
    }

    public final void LJ(View cardView) {
        Intrinsics.checkNotNullParameter(cardView, "cardView");
        C2320961FmN c2320961FmN = this.LIZ;
        if (c2320961FmN != null && ((Number) LiveLocalLifeIsDSLCacheExperiment.LIZ.getValue()).intValue() > 0 && (cardView instanceof C2320921FmJ) && c2320961FmN.LIZJ.size() < c2320961FmN.LIZ && !c2320961FmN.LIZJ.contains(cardView)) {
            InterfaceC1912620zlJ interfaceC1912620zlJLJ = LiveLifeSaaSUtil.LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recycle dsl card ");
            sb.append(cardView);
            interfaceC1912620zlJLJ.i("DSLCachedViewInfo", StringBuilderCache.release(sb));
            c2320961FmN.LIZJ.add(cardView);
        }
    }

    public final void LIZLLL(Context context, String uniqueKey) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        if (AnonymousClass0290.LIZ()) {
            if (this.LIZ == null) {
                this.LIZ = new C2320961FmN();
            }
            C2320961FmN c2320961FmN = this.LIZ;
            if (c2320961FmN != null) {
                c2320961FmN.LIZIZ = context;
                c2320961FmN.LIZJ(false);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("location", "live_shelf");
            C2322351Foc.LIZ("dsl_view_preload", linkedHashMap);
            return;
        }
        if (C5829028y.LIZ() == 1) {
            if (this.LIZIZ == null) {
                this.LIZIZ = new LynxCachedViewInfo();
            }
            LynxCachedViewInfo lynxCachedViewInfo = this.LIZIZ;
            if (lynxCachedViewInfo != null) {
                lynxCachedViewInfo.LIZ(10, context, uniqueKey);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("type", "shelf_card");
            C2322351Foc.LIZ("lynx_view_preload", linkedHashMap2);
            return;
        }
        if (this.LIZJ == null) {
            this.LIZJ = new C2321161Fmh();
        }
        C2321161Fmh c2321161Fmh = this.LIZJ;
        if (c2321161Fmh != null) {
            InterfaceC2321171Fmi interfaceC2321171FmiLJJIL = HostServiceUtilsKt.LJJIL();
            for (int i : c2321161Fmh.LIZ) {
                if (interfaceC2321171FmiLJJIL.LJ(i, context, "nita_view_tag_goods_shelves")) {
                    return;
                }
            }
            interfaceC2321171FmiLJJIL.LIZ("nita_view_tag_goods_shelves", c2321161Fmh.LIZ);
            interfaceC2321171FmiLJJIL.LIZ("nita_view_tag_load_only_one", c2321161Fmh.LIZIZ);
            interfaceC2321171FmiLJJIL.LIZJ(5, context, "nita_view_tag_goods_shelves");
            interfaceC2321171FmiLJJIL.LIZJ(1, context, "nita_view_tag_load_only_one");
        }
    }

    public final View LIZJ(int i, Activity context, ViewGroup viewParent) throws Throwable {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        C2321161Fmh c2321161Fmh = this.LIZJ;
        if (c2321161Fmh != null) {
            if (ArraysKt___ArraysKt.contains(c2321161Fmh.LIZ, i)) {
                str = "nita_view_tag_goods_shelves";
            } else {
                str = "nita_view_tag_load_only_one";
            }
            if (HostServiceUtilsKt.LJJIL().LJ(i, context, str)) {
                C2321161Fmh.LIZLLL = true;
                View viewLIZIZ = HostServiceUtilsKt.LJJIL().LIZIZ(context, i, str);
                c2321161Fmh.LIZJ.put(viewLIZIZ, new C2321151Fmg(i, str, viewLIZIZ));
                return viewLIZIZ;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, viewParent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "{\n                val in…inflateView\n            }");
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return null;
    }
}
