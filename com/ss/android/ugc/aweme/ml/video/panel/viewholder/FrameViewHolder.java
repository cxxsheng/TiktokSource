package com.ss.android.ugc.aweme.ml.video.panel.viewholder;

import X.C2313808vF;
import X.InterfaceC1374405Jj;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzLayoutViewHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.ab.LongVideoPanelExp;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class FrameViewHolder extends EzLayoutViewHolder<Aweme> implements InterfaceC1374405Jj {
    public static final int n;
    public SmartImageView b;
    public LottieAnimationView c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public int f11353m;

    @Override // X.InterfaceC1374405Jj
    public final int LLLLLLL() {
        return this.f11353m;
    }

    static {
        int i;
        if (LongVideoPanelExp.LIZ()) {
            i = R.layout.__res_0x7f0d22d0;
        } else {
            i = R.layout.__res_0x7f0d22cf;
        }
        n = i;
    }

    public final LottieAnimationView j2() {
        LottieAnimationView lottieAnimationView = this.c;
        if (lottieAnimationView != null) {
            return lottieAnimationView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lottieView");
        return null;
    }

    public final SmartImageView k2() {
        SmartImageView smartImageView = this.b;
        if (smartImageView != null) {
            return smartImageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("videoCover");
        return null;
    }

    public final DuxTextView l2() {
        return (DuxTextView) this.d.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String h2() {
        if (LongVideoPanelExp.LIZ()) {
            return "player_anim/long_video_plus_playing_white.json";
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "player_anim/long_video_plus_playing_pink.json";
        }
        return (String) callScope.getCallResult().value;
    }

    public FrameViewHolder() {
        super(n);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 547));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 539));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 546));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 545));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 540));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 541));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 544));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 543));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 542));
    }

    public void o2(boolean z) {
        if (LongVideoPanelExp.LIZ()) {
            if (z) {
                View view = (View) this.k.getValue();
                if (view != null) {
                    ViewExtensionsKt.LJIIIIZZ(view);
                    return;
                }
                return;
            }
            View view2 = (View) this.k.getValue();
            if (view2 == null) {
                return;
            }
            ViewExtensionsKt.makeGone(view2);
            return;
        }
        if (z) {
            this.itemView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060040));
        } else {
            this.itemView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060004));
        }
    }

    public void i2(Aweme item, boolean z, boolean z2) {
        AlbumInfoStruct albumInfoStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        Integer num;
        Intrinsics.checkNotNullParameter(item, "item");
        LVideoBriefStruct lVideoBriefStruct = item.lvideoBrief;
        if (lVideoBriefStruct != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
            if (z2) {
                l2().setText(C2313808vF.LIZLLL(getContext(), albumInfoStruct, z, !LongVideoPanelExp.LIZ()));
                return;
            }
            List<Integer> list = albumInfoStruct.typeList;
            if (list != null && (num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                num.intValue();
            }
            Context context = l2().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String strLIZJ = C2313808vF.LIZJ(albumInfoStruct);
            LVideoBriefStruct lVideoBriefStruct2 = item.lvideoBrief;
            if (lVideoBriefStruct2 != null) {
                episodeInfoStructNew = lVideoBriefStruct2.episodeInfo;
            } else {
                episodeInfoStructNew = null;
            }
            SpannableStringBuilder spannableStringBuilderLJ = C2313808vF.LJ(context, strLIZJ, albumInfoStruct, episodeInfoStructNew, z, !LongVideoPanelExp.LIZ(), false);
            if (spannableStringBuilderLJ == null) {
                return;
            }
            l2().setText(spannableStringBuilderLJ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x009f  */
    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzLayoutViewHolder, com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View createView(android.content.Context r10, android.view.LayoutInflater r11, android.view.ViewGroup r12) {
        /*
            r9 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "layoutInflater"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            float r6 = X.C2313908vG.LIZ()
            android.view.View r4 = super.createView(r10, r11, r12)
            r0 = 2131404227(0x7f0aa5c3, float:1.8429415E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r0)
            java.lang.String r2 = "findViewById(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            com.bytedance.lighten.loader.SmartImageView r0 = (com.bytedance.lighten.loader.SmartImageView) r0
            java.lang.String r1 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r9.b = r0
            r0 = 2131394809(0x7f0a80f9, float:1.8410313E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            com.airbnb.lottie.LottieAnimationView r0 = (com.airbnb.lottie.LottieAnimationView) r0
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r9.c = r0
            r0 = 62
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            r2 = 1
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r8 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r0 = 4
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r5 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r0 = 12
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r3 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r2 = 1067869798(0x3fa66666, float:1.3)
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 < 0) goto Lcb
            float r0 = (float) r8
            float r0 = r0 * r2
            int r8 = (int) r0
            double r6 = (double) r5
            r0 = 4608533498688228557(0x3ff4cccccccccccd, double:1.3)
        L86:
            double r6 = r6 * r0
            r0 = 2
            double r0 = (double) r0
            double r6 = r6 / r0
            int r0 = (int) r6
            int r5 = r5 + r0
            float r0 = (float) r3
            float r0 = r0 * r2
            int r3 = (int) r0
        L8f:
            float r1 = (float) r8
            r0 = 1071847622(0x3fe318c6, float:1.7741935)
            float r1 = r1 * r0
            int r2 = (int) r1
            com.bytedance.lighten.loader.SmartImageView r0 = r9.k2()
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            if (r1 == 0) goto Laa
            r1.width = r2
            r1.height = r8
            com.bytedance.lighten.loader.SmartImageView r0 = r9.k2()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r1)
        Laa:
            com.airbnb.lottie.LottieAnimationView r0 = r9.j2()
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            if (r2 == 0) goto Lca
            boolean r0 = r2 instanceof androidx.constraintlayout.widget.ConstraintLayout.LayoutParams
            if (r0 == 0) goto Lca
            r1 = r2
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            r0 = 0
            r1.setMargins(r0, r5, r0, r0)
            r2.width = r3
            r2.height = r3
            com.airbnb.lottie.LottieAnimationView r0 = r9.j2()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r2)
        Lca:
            return r4
        Lcb:
            r2 = 1066611507(0x3f933333, float:1.15)
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 < 0) goto L8f
            float r0 = (float) r8
            float r0 = r0 * r2
            int r8 = (int) r0
            double r6 = (double) r5
            r0 = 4607857958744122982(0x3ff2666666666666, double:1.15)
            goto L86
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.panel.viewholder.FrameViewHolder.createView(android.content.Context, android.view.LayoutInflater, android.view.ViewGroup):android.view.View");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01db  */
    @Override // com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    /* renamed from: m2, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBind(int r18, com.ss.android.ugc.aweme.feed.model.Aweme r19, java.util.List r20) {
        /*
            Method dump skipped, instructions count: 758
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.panel.viewholder.FrameViewHolder.onBind(int, com.ss.android.ugc.aweme.feed.model.Aweme, java.util.List):void");
    }
}
