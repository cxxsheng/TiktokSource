package com.ss.android.ugc.aweme.feed.helper;

import X.C03VX;
import X.C1295110jhK;
import X.C14GV;
import X.C14GX;
import X.C14GZ;
import X.C20058913Ts;
import X.C20122613hd;
import X.C20278114Ga;
import X.C20278214Gb;
import X.C20278814Gh;
import X.C20279014Gj;
import X.C20279614Gp;
import X.C20279914Gs;
import X.InterfaceC20278614Gf;
import X.InterfaceC20279714Gq;
import X.InterfaceC870340XyP;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.RenamedLruCache;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.adaptation.AdaptationOptimizeVnAdConfigExperiment;
import com.ss.android.ugc.aweme.adaptation.AdaptationOptimizeVnForFakeHorizontal;
import com.ss.android.ugc.aweme.adaptation.AdaptationOptimizeVnPlayerAdaptResultStrategy;
import com.ss.android.ugc.aweme.adaptation.AdaptationOptimizeVnSceneExperiment;
import com.ss.android.ugc.aweme.adaptation.FeedAdaptationVnGaussianConfig;
import com.ss.android.ugc.aweme.adaptation.OcrPileAdaptationVnGaussianConfig;
import com.ss.android.ugc.aweme.adaptation.OcrPileObscureProtectExperiment;
import com.ss.android.ugc.aweme.adaptation.OcrPileOptimizeVnAdConfigExperiment;
import com.ss.android.ugc.aweme.adaptation.OcrPileOptimizeVnForFakeHorizontal;
import com.ss.android.ugc.aweme.adaptation.OcrPileOptimizeVnSceneExperiment;
import com.ss.android.ugc.aweme.adaptation.OcrPileStaticObscureAdExperiment;
import com.ss.android.ugc.aweme.adaptation.OcrPileStaticObscureExperiment;
import com.ss.android.ugc.aweme.adaptation.OcrPileStaticObscureSceneExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.juggle.ab.JuggleCloudPileAb;
import com.ss.android.ugc.aweme.juggle.ability.cloudpile.VideoAreaAdjustActionInfo;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.HashMap;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS565S0200000_40;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class FeedScreenAdaptVn implements InterfaceC870340XyP {
    public static final FeedScreenAdaptVn LJII = new FeedScreenAdaptVn();
    public final HashMap<String, Pair<Integer, Integer>> LIZ;
    public final HashMap<String, WeakHashMap<Aweme, C20122613hd>> LIZIZ;
    public final C20279914Gs LIZJ;
    public final FeedScreenAdaptVn$lastPlayWithBlurCache$1 LIZLLL;
    public final C14GX LJ;
    public final C14GZ LJFF;
    public final C20278114Ga LJI;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.14GZ] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.14Ga] */
    public FeedScreenAdaptVn() {
        final HashMap<String, Pair<Integer, Integer>> map = new HashMap<>();
        this.LIZ = map;
        final HashMap<String, WeakHashMap<Aweme, C20122613hd>> map2 = new HashMap<>();
        this.LIZIZ = map2;
        this.LIZJ = new C20279914Gs();
        this.LIZLLL = new FeedScreenAdaptVn$lastPlayWithBlurCache$1();
        final C14GX c14gx = new C14GX();
        this.LJ = c14gx;
        this.LJFF = new C14GV(map2, map, c14gx) { // from class: X.14GZ
            @Override // X.C14GV
            public final boolean LIZ() {
                Lazy lazy = AdaptationOptimizeVnAdConfigExperiment.LIZ;
                return ((Boolean) AdaptationOptimizeVnAdConfigExperiment.LIZ.getValue()).booleanValue();
            }

            @Override // X.C14GV
            public final int LIZIZ() {
                return FeedAdaptationVnGaussianConfig.LIZ().LIZ();
            }

            @Override // X.C14GV
            public final boolean LIZJ() {
                return FeedAdaptationVnGaussianConfig.LIZ().LIZIZ();
            }

            @Override // X.C14GV
            public final float LIZLLL() {
                return FeedAdaptationVnGaussianConfig.LIZ().LIZJ();
            }

            @Override // X.C14GV
            public final boolean LJFF() {
                return FeedAdaptationVnGaussianConfig.LIZ().LJFF();
            }

            @Override // X.C14GV
            public final boolean LJI() {
                Lazy lazy = AdaptationOptimizeVnForFakeHorizontal.LIZ;
                return ((Boolean) AdaptationOptimizeVnForFakeHorizontal.LIZ.getValue()).booleanValue();
            }

            @Override // X.C14GV
            public final boolean LJIIIZ(String eventType) {
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                C20278314Gc c20278314Gc = FeedAdaptationVnGaussianConfig.LIZ;
                if (StringExtKt.isNotNullOrEmpty(eventType) && CollectionsKt___CollectionsKt.contains((List) FeedAdaptationVnGaussianConfig.LIZJ.getValue(), eventType)) {
                    return true;
                }
                return false;
            }

            @Override // X.C14GV
            public final boolean LJIIJJI(Integer num) {
                int iLJIIJJI;
                if (num == null || num.intValue() <= 0 || (iLJIIJJI = FeedAdaptationVnGaussianConfig.LIZ().LJIIJJI()) <= 0 || num.intValue() <= iLJIIJJI) {
                    return false;
                }
                return true;
            }

            @Override // X.C14GV
            public final boolean LJIIJ(String eventType) {
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                Lazy lazy = AdaptationOptimizeVnSceneExperiment.LIZ;
                if (lazy.getValue() != null && !TextUtils.isEmpty(eventType)) {
                    List list = (List) lazy.getValue();
                    Intrinsics.checkNotNull(eventType);
                    if (list.contains(eventType)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(map2, map, c14gx);
                Intrinsics.checkNotNullParameter(map2, "adaptResults");
                Intrinsics.checkNotNullParameter(map, "viewPagerSizeCache");
                Intrinsics.checkNotNullParameter(c14gx, "coldStartAwemeIdHolder");
            }

            /* JADX WARN: Removed duplicated region for block: B:36:0x00bd  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x00f2  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00b2 -> B:36:0x00bd). Please report as a decompilation issue!!! */
            @Override // X.C14GV
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.C20122613hd LJII(com.ss.android.ugc.aweme.feed.model.Aweme r17, java.lang.String r18, org.json.JSONObject r19, java.util.WeakHashMap r20, X.C20122613hd r21) {
                /*
                    Method dump skipped, instructions count: 297
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C14GZ.LJII(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String, org.json.JSONObject, java.util.WeakHashMap, X.13hd):X.13hd");
            }
        };
        this.LJI = new C14GV(map2, map, c14gx) { // from class: X.14Ga
            @Override // X.C14GV
            public final boolean LJIIJJI(Integer num) {
                return false;
            }

            @Override // X.C14GV
            public final boolean LIZ() {
                Lazy lazy = OcrPileOptimizeVnAdConfigExperiment.LIZ;
                return ((Boolean) OcrPileOptimizeVnAdConfigExperiment.LIZ.getValue()).booleanValue();
            }

            @Override // X.C14GV
            public final int LIZIZ() {
                return OcrPileAdaptationVnGaussianConfig.LIZ().LIZ();
            }

            @Override // X.C14GV
            public final boolean LIZJ() {
                return OcrPileAdaptationVnGaussianConfig.LIZ().LIZIZ();
            }

            @Override // X.C14GV
            public final float LIZLLL() {
                return OcrPileAdaptationVnGaussianConfig.LIZ().LIZJ();
            }

            @Override // X.C14GV
            public final boolean LJFF() {
                return OcrPileAdaptationVnGaussianConfig.LIZ().LJFF();
            }

            @Override // X.C14GV
            public final boolean LJI() {
                Lazy lazy = OcrPileOptimizeVnForFakeHorizontal.LIZ;
                return ((Boolean) OcrPileOptimizeVnForFakeHorizontal.LIZ.getValue()).booleanValue();
            }

            @Override // X.C14GV
            public final boolean LJIIIZ(String eventType) {
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                C20278314Gc c20278314Gc = OcrPileAdaptationVnGaussianConfig.LIZ;
                if (!TextUtils.isEmpty(eventType)) {
                    List list = (List) OcrPileAdaptationVnGaussianConfig.LIZJ.getValue();
                    Intrinsics.checkNotNull(eventType);
                    if (list.contains(eventType)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.C14GV
            public final boolean LJIIJ(String eventType) {
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                Lazy lazy = OcrPileOptimizeVnSceneExperiment.LIZ;
                if (lazy.getValue() != null && !TextUtils.isEmpty(eventType)) {
                    List list = (List) lazy.getValue();
                    Intrinsics.checkNotNull(eventType);
                    if (list.contains(eventType)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(map2, map, c14gx);
                Intrinsics.checkNotNullParameter(map2, "adaptResults");
                Intrinsics.checkNotNullParameter(map, "viewPagerSizeCache");
                Intrinsics.checkNotNullParameter(c14gx, "coldStartAwemeIdHolder");
            }

            @Override // X.C14GV
            public final C20122613hd LJII(Aweme aweme, String eventType, JSONObject jSONObject, WeakHashMap eventTypeMap, C20122613hd res) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(eventType, "eventType");
                Intrinsics.checkNotNullParameter(eventTypeMap, "eventTypeMap");
                Intrinsics.checkNotNullParameter(res, "res");
                Bundle bundle = new Bundle();
                bundle.putFloat("aspect_ratio", OcrPileAdaptationVnGaussianConfig.LIZ().LJI());
                bundle.putFloat("edge_size", OcrPileAdaptationVnGaussianConfig.LIZ().LJ());
                bundle.putFloat("strength", OcrPileAdaptationVnGaussianConfig.LIZ().LJIIJ());
                bundle.putFloat("scale", OcrPileAdaptationVnGaussianConfig.LIZ().LJIIIIZZ());
                bundle.putInt("repeat_type", OcrPileAdaptationVnGaussianConfig.LIZ().LJII());
                return new C20122613hd(false, true, 0.0d, false, 0, 0, null, true, bundle, false, 8388221);
            }
        };
    }

    public static boolean LJII(Aweme aweme) {
        if (aweme == null) {
            return false;
        }
        List<InteractStickerStruct> interactStickerStructs = aweme.getInteractStickerStructs();
        if ((interactStickerStructs == null || interactStickerStructs.size() <= 0) && aweme.hasBusinessProp != 1) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC870340XyP
    public final boolean LIZIZ(String str) {
        if (str == null) {
            return false;
        }
        return Intrinsics.areEqual(this.LIZLLL.get((Object) str), Boolean.TRUE);
    }

    @Override // X.InterfaceC870340XyP
    public final void LIZ(String str, boolean z) {
        if (str == null) {
            return;
        }
        this.LIZLLL.put(str, Boolean.valueOf(z));
    }

    public static void LJIIIIZZ(int i, View view) {
        View view2;
        Object parent = null;
        if (view != null) {
            parent = view.getParent();
        }
        if ((parent instanceof ViewGroup) && (view2 = (View) parent) != null && view2.getPaddingTop() != i) {
            view2.setPadding(view2.getPaddingLeft(), i, view2.getPaddingRight(), view2.getPaddingBottom());
        }
    }

    public final boolean LJI(Aweme aweme, String str) {
        WeakHashMap<Aweme, C20122613hd> weakHashMap;
        C20122613hd c20122613hd;
        if (aweme.getVideo() != null && (weakHashMap = this.LIZIZ.get(str)) != null && (c20122613hd = weakHashMap.get(aweme)) != null) {
            if (c20122613hd.LIZLLL || c20122613hd.LJII) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int[] LJFF(View videoView, Aweme aweme, String eventType, boolean z) {
        C20122613hd c20122613hd;
        boolean z2;
        float f;
        Bundle bundle;
        Intrinsics.checkNotNullParameter(videoView, "videoView");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        WeakHashMap<Aweme, C20122613hd> weakHashMap = this.LIZIZ.get(eventType);
        if (weakHashMap != null) {
            c20122613hd = weakHashMap.get(aweme);
        } else {
            c20122613hd = null;
        }
        if (c20122613hd != null) {
            z2 = c20122613hd.LJII;
        } else {
            z2 = false;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(videoView, iArr);
        int[] iArr2 = {iArr[0], iArr[1], iArr[0] + videoView.getWidth(), iArr[1] + videoView.getHeight()};
        Video video = aweme.getVideo();
        if (video != null && z2) {
            if (c20122613hd != null && (bundle = c20122613hd.LJIIIIZZ) != null) {
                f = bundle.getFloat("aspect_ratio");
            } else {
                f = 0.5f;
            }
            int height = (video.getHeight() / video.getWidth()) * videoView.getWidth();
            iArr2[0] = 0;
            iArr2[1] = iArr2[1] + ((int) ((videoView.getHeight() - height) * (1 - f)));
            iArr2[2] = videoView.getWidth();
            iArr2[3] = iArr2[1] + height;
        }
        if (z) {
            iArr2[0] = iArr2[0] - ((int) videoView.getTranslationX());
            iArr2[2] = iArr2[2] - ((int) videoView.getTranslationX());
        }
        return iArr2;
    }

    public final C20122613hd LJ(Context context, View view, Aweme aweme, String str) {
        C20122613hd c20122613hd;
        C20122613hd c20122613hd2;
        if (str == null || aweme == null || aweme.getVideo() == null) {
            return null;
        }
        WeakHashMap<Aweme, C20122613hd> weakHashMap = this.LIZIZ.get(str);
        if (weakHashMap != null) {
            c20122613hd = weakHashMap.get(aweme);
        } else {
            c20122613hd = null;
        }
        if ((FeedAdaptationVnGaussianConfig.LIZ().LJFF() || OcrPileAdaptationVnGaussianConfig.LIZ().LJFF()) && c20122613hd == null && ((Number) AdaptationOptimizeVnPlayerAdaptResultStrategy.LIZ.getValue()).intValue() == 1 && this.LIZ.get(str) != null && context != null && view != null) {
            C14GZ c14gz = this.LJFF;
            Pair<Integer, Integer> pair = this.LIZ.get(str);
            Intrinsics.checkNotNull(pair);
            Object first = pair.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            int iIntValue = ((Number) first).intValue();
            Pair<Integer, Integer> pair2 = this.LIZ.get(str);
            Intrinsics.checkNotNull(pair2);
            Object second = pair2.second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
            if (c14gz.LJ(iIntValue, ((Number) second).intValue(), view, aweme, str).LJII) {
                if (C03VX.LIZ(aweme)) {
                    C20279914Gs c20279914Gs = this.LIZJ;
                    Pair<Integer, Integer> pair3 = this.LIZ.get(str);
                    Intrinsics.checkNotNull(pair3);
                    Object second2 = pair3.second;
                    Intrinsics.checkNotNullExpressionValue(second2, "second");
                    c20279914Gs.LJIIL(context, aweme, view, ((Number) second2).intValue(), str);
                } else {
                    C20279914Gs c20279914Gs2 = this.LIZJ;
                    Pair<Integer, Integer> pair4 = this.LIZ.get(str);
                    Intrinsics.checkNotNull(pair4);
                    Object second3 = pair4.second;
                    Intrinsics.checkNotNullExpressionValue(second3, "second");
                    int iIntValue2 = ((Number) second3).intValue();
                    Pair<Integer, Integer> pair5 = this.LIZ.get(str);
                    Intrinsics.checkNotNull(pair5);
                    Object first2 = pair5.first;
                    Intrinsics.checkNotNullExpressionValue(first2, "first");
                    c20279914Gs2.LJIJJ(context, aweme, view, null, iIntValue2, ((Number) first2).intValue(), str);
                }
            }
        }
        WeakHashMap<Aweme, C20122613hd> weakHashMap2 = this.LIZIZ.get(str);
        if (weakHashMap2 == null || (c20122613hd2 = weakHashMap2.get(aweme)) == null) {
            if (this.LIZIZ.get(str) == null) {
                this.LIZIZ.put(str, new WeakHashMap<>());
            }
            C20122613hd c20122613hd3 = new C20122613hd(false, false, 0.0d, false, 0, 0, null, false, null, false, 8388607);
            WeakHashMap<Aweme, C20122613hd> weakHashMap3 = this.LIZIZ.get(str);
            Intrinsics.checkNotNull(weakHashMap3);
            weakHashMap3.put(aweme, c20122613hd3);
            return c20122613hd3;
        }
        return c20122613hd2;
    }

    public final Pair<Integer, Integer> LIZLLL(String str, Aweme aweme, int i, Pair<Integer, Integer> pair, Bundle bundle) {
        C20122613hd c20122613hd;
        WeakHashMap<Aweme, C20122613hd> weakHashMap = this.LIZIZ.get(str);
        if (weakHashMap != null && (c20122613hd = weakHashMap.get(aweme)) != null && !c20122613hd.LJII) {
            return pair;
        }
        bundle.putFloat("aspect_ratio", FeedAdaptationVnGaussianConfig.LIZ().LJI());
        bundle.putFloat("edge_size", FeedAdaptationVnGaussianConfig.LIZ().LJ());
        bundle.putFloat("strength", FeedAdaptationVnGaussianConfig.LIZ().LJIIJ());
        bundle.putFloat("scale", FeedAdaptationVnGaussianConfig.LIZ().LJIIIIZZ());
        bundle.putInt("repeat_type", FeedAdaptationVnGaussianConfig.LIZ().LJII());
        C20058913Ts.LIZ(8, aweme.getAid());
        return new Pair<>(Integer.valueOf(C20279914Gs.LIZLLL), Integer.valueOf(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(java.lang.String r35, com.ss.android.ugc.aweme.feed.model.Aweme r36, float r37, android.view.View r38, com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext r39, com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM r40) {
        /*
            Method dump skipped, instructions count: 513
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.helper.FeedScreenAdaptVn.LJIIIZ(java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, float, android.view.View, com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext, com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM):void");
    }

    public final Pair<Integer, Integer> LIZJ(C20122613hd c20122613hd, String str, Aweme aweme, View view, int i, int i2, int i3, int i4, Pair<Integer, Integer> pair) {
        InterfaceC20279714Gq interfaceC20279714GqLIZ;
        C20122613hd c20122613hd2;
        if (aweme != null && str != null && view != null && !c20122613hd.LIZLLL && !c20122613hd.LJII) {
            RenamedLruCache<String, InterfaceC20278614Gf> renamedLruCache = C20278814Gh.LIZ;
            if (JuggleCloudPileAb.LIZ()) {
                String aid = aweme.getAid();
                if (aid != null) {
                    interfaceC20279714GqLIZ = C20279014Gj.LIZ(aid, CollectionsKt__CollectionsJVMKt.listOf(aweme)).LIZJ(3);
                }
            } else {
                interfaceC20279714GqLIZ = C20278814Gh.LIZ(3, aweme);
            }
            if (interfaceC20279714GqLIZ != null && (interfaceC20279714GqLIZ instanceof VideoAreaAdjustActionInfo) && ((VideoAreaAdjustActionInfo) interfaceC20279714GqLIZ).LIZ != VideoAreaAdjustActionInfo.AdjustType.NO_ACTION) {
                if (((Boolean) OcrPileStaticObscureExperiment.LIZ.getValue()).booleanValue()) {
                    Lazy lazy = OcrPileStaticObscureSceneExperiment.LIZ;
                    if (TextUtils.isEmpty(str) || !((List) OcrPileStaticObscureSceneExperiment.LIZ.getValue()).contains(str) || (aweme.isAd() && !((Boolean) OcrPileStaticObscureAdExperiment.LIZ.getValue()).booleanValue())) {
                        return pair;
                    }
                    WeakHashMap<Aweme, C20122613hd> weakHashMap = this.LIZIZ.get(str);
                    if (weakHashMap != null && (c20122613hd2 = weakHashMap.get(aweme)) != null) {
                        c20122613hd = c20122613hd2;
                    }
                    c20122613hd.LIZLLL = true;
                    if (c20122613hd.LJI == null) {
                        c20122613hd.LJI = C20278214Gb.LIZ(aweme);
                    }
                    WeakHashMap<Aweme, C20122613hd> weakHashMap2 = this.LIZIZ.get(str);
                    if (weakHashMap2 != null) {
                        weakHashMap2.put(aweme, c20122613hd);
                    }
                    C20279614Gp.LIZIZ.LIZIZ(aweme);
                    C20058913Ts.LIZ(9, aweme.getAid());
                    return new Pair<>(Integer.valueOf(i), Integer.valueOf((i4 * i) / i3));
                }
                if (((Boolean) OcrPileObscureProtectExperiment.LIZ.getValue()).booleanValue() && !Intrinsics.areEqual(aweme.getAid(), this.LJ.LIZ)) {
                    C1295110jhK.LIZ(new ALambdaS832S0100000_1(aweme, 202));
                    if (i > 0 && i2 > 0) {
                        C20122613hd c20122613hdLJ = LJ(i, i2, view, aweme, str);
                        C1295110jhK.LIZ(new ALambdaS565S0200000_40(c20122613hdLJ, aweme, 12));
                        if (c20122613hdLJ.LIZIZ) {
                            WeakHashMap<Aweme, C20122613hd> weakHashMap3 = this.LIZIZ.get(str);
                            Intrinsics.checkNotNull(weakHashMap3);
                            weakHashMap3.put(aweme, c20122613hdLJ);
                            C20279614Gp.LIZIZ.LIZIZ(aweme);
                            C20058913Ts.LIZ(10, aweme.getAid());
                            return new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
                        }
                    }
                }
            }
        }
        return pair;
    }
}
