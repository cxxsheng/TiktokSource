package com.ss.android.ugc.aweme.ml.video.panel.viewholder;

import X.C1HGI;
import X.C2313808vF;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.ml.video.ab.LongVideoPanelExp;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class LandscapeFrameViewHolder extends FrameViewHolder {
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 549));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 550));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 548));

    @Override // com.ss.android.ugc.aweme.ml.video.panel.viewholder.FrameViewHolder
    public final String h2() {
        return "player_anim/long_video_plus_playing_white.json";
    }

    @Override // com.ss.android.ugc.aweme.ml.video.panel.viewholder.FrameViewHolder
    public final void o2(boolean z) {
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
            View view3 = (View) this.o.getValue();
            Intrinsics.checkNotNullExpressionValue(view3, "<get-playingMask>(...)");
            ViewExtensionsKt.LJIIIIZZ(view3);
            View view4 = (View) this.p.getValue();
            if (view4 != null) {
                ViewExtensionsKt.LJIIIIZZ(view4);
                return;
            }
            return;
        }
        View view5 = (View) this.o.getValue();
        Intrinsics.checkNotNullExpressionValue(view5, "<get-playingMask>(...)");
        ViewExtensionsKt.makeGone(view5);
        View view6 = (View) this.p.getValue();
        if (view6 == null) {
            return;
        }
        ViewExtensionsKt.makeGone(view6);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.panel.viewholder.FrameViewHolder, com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final /* bridge */ /* synthetic */ void onBind(Object obj, int i, List list) {
        onBind(i, (Aweme) obj, list);
    }

    @Override // com.ss.android.ugc.aweme.ml.video.panel.viewholder.FrameViewHolder
    public final void i2(Aweme item, boolean z, boolean z2) {
        AlbumInfoStruct albumInfoStruct;
        EpisodeInfoStructNew episodeInfoStructNew;
        Intrinsics.checkNotNullParameter(item, "item");
        LVideoBriefStruct lVideoBriefStruct = item.lvideoBrief;
        if (lVideoBriefStruct != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null) {
            if (z2) {
                l2().setText(C2313808vF.LIZLLL(getContext(), albumInfoStruct, z, false));
                return;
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
            SpannableStringBuilder spannableStringBuilderLJ = C2313808vF.LJ(context, strLIZJ, albumInfoStruct, episodeInfoStructNew, z, false, true);
            if (spannableStringBuilderLJ == null) {
                return;
            }
            l2().setText(spannableStringBuilderLJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.ml.video.panel.viewholder.FrameViewHolder
    /* renamed from: m2 */
    public final void onBind(int i, Aweme item, List list) {
        long diggCount;
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(i, item, list);
        TextView textView = (TextView) this.q.getValue();
        AwemeStatistics statistics = item.getStatistics();
        if (statistics != null) {
            diggCount = statistics.getDiggCount();
        } else {
            diggCount = 0;
        }
        textView.setText(C1HGI.LIZIZ(diggCount));
        if (!LongVideoPanelExp.LIZ()) {
            View view = (View) this.i.getValue();
            if (view != null) {
                ViewExtensionsKt.LJIIIIZZ(view);
            }
            View view2 = (View) this.q.getValue();
            if (view2 != null) {
                ViewExtensionsKt.LJIIIIZZ(view2);
            }
        }
        ImageView imageView = (ImageView) this.i.getValue();
        if (imageView != null) {
            imageView.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060097));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0069 A[PHI: r1
      0x0069: PHI (r1v5 float) = (r1v4 float), (r1v9 float) binds: [B:6:0x0060, B:8:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.ml.video.panel.viewholder.FrameViewHolder, com.bytedance.ies.ezlist.adapter.multi.holder.EzLayoutViewHolder, com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View createView(android.content.Context r7, android.view.LayoutInflater r8, android.view.ViewGroup r9) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "layoutInflater"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            float r5 = X.C2313908vG.LIZ()
            boolean r0 = com.ss.android.ugc.aweme.ml.video.ab.LongVideoPanelExp.LIZ()
            if (r0 == 0) goto L8c
            r1 = 2131567313(0x7f0d22d1, float:1.8760192E38)
        L1c:
            r0 = 0
            android.view.View r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r8, r1, r9, r0)
            r0 = 2131404227(0x7f0aa5c3, float:1.8429415E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r0)
            java.lang.String r2 = "findViewById(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            com.bytedance.lighten.loader.SmartImageView r0 = (com.bytedance.lighten.loader.SmartImageView) r0
            java.lang.String r1 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r6.b = r0
            r0 = 2131394809(0x7f0a80f9, float:1.8410313E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r4, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            com.airbnb.lottie.LottieAnimationView r0 = (com.airbnb.lottie.LottieAnimationView) r0
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            r6.c = r0
            r0 = 70
            float r2 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r1 = r0.getDisplayMetrics()
            r0 = 1
            float r0 = android.util.TypedValue.applyDimension(r0, r2, r1)
            int r3 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r1 = 1067869798(0x3fa66666, float:1.3)
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 >= 0) goto L69
            r1 = 1066611507(0x3f933333, float:1.15)
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 < 0) goto L6c
        L69:
            float r0 = (float) r3
            float r0 = r0 * r1
            int r3 = (int) r0
        L6c:
            float r1 = (float) r3
            r0 = 1069547520(0x3fc00000, float:1.5)
            float r1 = r1 * r0
            int r2 = (int) r1
            com.bytedance.lighten.loader.SmartImageView r0 = r6.k2()
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            if (r1 == 0) goto L86
            r1.width = r2
            r1.height = r3
            com.bytedance.lighten.loader.SmartImageView r0 = r6.k2()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r1)
        L86:
            java.lang.String r0 = "apply(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            return r4
        L8c:
            r1 = 2131567330(0x7f0d22e2, float:1.8760227E38)
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.panel.viewholder.LandscapeFrameViewHolder.createView(android.content.Context, android.view.LayoutInflater, android.view.ViewGroup):android.view.View");
    }
}
