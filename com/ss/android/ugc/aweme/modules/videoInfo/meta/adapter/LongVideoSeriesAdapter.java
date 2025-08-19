package com.ss.android.ugc.aweme.modules.videoInfo.meta.adapter;

import X.AnonymousClass0920;
import X.AnonymousClass0928;
import X.AnonymousClass0944;
import X.C08F8;
import X.C092D;
import X.C092W;
import X.C1686330tsK;
import X.C1695730u7U;
import X.C2314008vH;
import X.C2379609Dz;
import X.C300640Bjf;
import Y.ACListenerS18S0200000_4;
import Y.AObjectS144S0100000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.mob.VideoLvShowEvent;
import com.ss.android.ugc.aweme.modules.videoInfo.meta.adapter.LongVideoSeriesAdapter;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.vm.LongVideoViewModel;
import com.ss.android.ugc.aweme.vm.RelatedVideoViewModel;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LongVideoSeriesAdapter extends RecyclerView.Adapter<C092W> {
    public final FragmentActivity a;
    public final List<AnonymousClass0928> b;
    public final RelatedVideoViewModel c;
    public final Lazy d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.b.get(i).LIZ;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        C092W holder = (C092W) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.onUnbind();
    }

    public LongVideoSeriesAdapter(FragmentActivity activity, List<AnonymousClass0928> contentData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(contentData, "contentData");
        this.a = activity;
        this.b = contentData;
        this.c = C092D.LIZIZ(activity);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 585));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(final ViewGroup parent, int i) {
        final C092W c092w;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
                Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
                c092w = new C092W(0, layoutInflaterFrom, parent);
            } else {
                final LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(parent.getContext());
                Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom2, "from(...)");
                final int i2 = R.layout.__res_0x7f0d2c97;
                c092w = new C092W(i2, layoutInflaterFrom2, parent) { // from class: X.092X
                    public final ViewGroup c;
                    public final SmartImageView d;
                    public final DuxTextView e;
                    public final DuxTextView f;
                    public final DuxTextView g;
                    public final View h;
                    public final LottieAnimationView i;

                    @Override // X.C092W
                    public final void onUnbind() {
                        this.a = null;
                        this.i.cancelAnimation();
                    }

                    @Override // X.C092W
                    public final void i2(boolean z) {
                        if (z) {
                            ViewExtensionsKt.LJIIIIZZ(this.h);
                            ViewExtensionsKt.makeGone(this.f);
                            this.e.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f060013));
                            this.i.setImageAssetsFolder("player_anim");
                            this.i.setAnimation("player_anim/long_video_sequences_playing_white.json");
                            this.i.playAnimation();
                            return;
                        }
                        this.i.pauseAnimation();
                        ViewExtensionsKt.LJIIIIZZ(this.f);
                        ViewExtensionsKt.makeGone(this.h);
                        this.e.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.TextPrimary));
                    }

                    /* JADX WARN: Removed duplicated region for block: B:19:0x009d  */
                    @Override // X.C092W
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void h2(X.AnonymousClass0928 r8, Y.ACListenerS18S0200000_4 r9) {
                        /*
                            r7 = this;
                            java.lang.String r0 = "data"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                            com.ss.ugc.aweme.AlbumInfoStruct r3 = r8.LIZIZ
                            r7.a = r3
                            if (r3 == 0) goto Lb7
                            X.09Lc r6 = new X.09Lc
                            com.ss.android.ugc.aweme.ml.video.performance.image.LVImageScene r0 = com.ss.android.ugc.aweme.ml.video.performance.image.LVImageScene.RELATED_SERIES_LIST
                            r6.<init>(r0)
                            r4 = 1
                            r6.LIZLLL = r4
                            java.lang.String r0 = r3.albumId
                            r6.LIZIZ = r0
                            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r3.cover
                            X.08hE r0 = X.C2227308hI.LIZ(r0)
                            com.bytedance.lighten.core.LightenImageRequestBuilder r5 = com.bytedance.lighten.core.Lighten.load(r0)
                            com.bytedance.lighten.loader.SmartImageView r0 = r7.d
                            int r1 = r0.getWidth()
                            com.bytedance.lighten.loader.SmartImageView r0 = r7.d
                            int r0 = r0.getHeight()
                            r5.resize(r1, r0)
                            com.bytedance.lighten.core.CircleOptions$Builder r2 = com.bytedance.lighten.core.CircleOptions.newBuilder()
                            r0 = 4616189618054758400(0x4010000000000000, double:4.0)
                            int r0 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r0)
                            float r0 = (float) r0
                            r2.cornersRadius(r0)
                            com.bytedance.lighten.core.CircleOptions r0 = r2.build()
                            r5.circle(r0)
                            com.bytedance.lighten.loader.SmartImageView r0 = r7.d
                            r5.into(r0)
                            X.C2398209Ld.LIZ(r5, r6)
                            com.bytedance.dux.text.DuxTextView r1 = r7.e
                            java.lang.String r0 = r3.title
                            r1.setText(r0)
                            int r0 = r3.seqsCount
                            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                            if (r0 == 0) goto L9d
                            r0.intValue()
                            int r0 = r0.intValue()
                            if (r0 <= r4) goto L9d
                            int r1 = r3.status
                            java.util.List<java.lang.Integer> r0 = r3.typeList
                            if (r0 == 0) goto L9d
                            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
                            java.lang.Integer r0 = (java.lang.Integer) r0
                            if (r0 == 0) goto L9d
                            int r2 = r0.intValue()
                            r0 = 2
                            if (r1 != r0) goto Lc8
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                            int r0 = r3.seqsCount
                            r1.append(r0)
                            r0 = 32
                            r1.append(r0)
                            r0 = 4
                            if (r2 != r0) goto Lc5
                            java.lang.String r0 = "期"
                        L8f:
                            r1.append(r0)
                            r0 = 20840(0x5168, float:2.9203E-41)
                            r1.append(r0)
                            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                            if (r1 != 0) goto La4
                        L9d:
                            long r1 = r3.duration
                            int r0 = (int) r1
                            java.lang.String r1 = X.C2314008vH.LIZIZ(r0)
                        La4:
                            com.bytedance.dux.text.DuxTextView r0 = r7.f
                            r0.setText(r1)
                            com.bytedance.dux.text.DuxTextView r4 = r7.g
                            r2 = 0
                            r1 = 12
                            r0 = 0
                            X.C23613096y.LIZIZ(r4, r3, r0, r2, r1)
                            boolean r0 = r7.b
                            r7.i2(r0)
                        Lb7:
                            android.view.View r0 = r7.itemView
                            boolean r0 = com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick(r0)
                            if (r0 != 0) goto Lc4
                            android.view.View r0 = r7.itemView
                            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r0, r9)
                        Lc4:
                            return
                        Lc5:
                            java.lang.String r0 = "集"
                            goto L8f
                        Lc8:
                            java.lang.String r1 = "更新中"
                            goto La4
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C092X.h2(X.0928, Y.ACListenerS18S0200000_4):void");
                    }

                    {
                        Intrinsics.checkNotNullParameter(layoutInflaterFrom2, "inflater");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        this.c = parent;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zd_);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        this.d = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zkr);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                        this.e = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zyl);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                        this.f = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ais);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                        this.g = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tlz);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
                        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tlw);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
                        this.i = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
                    }
                };
            }
        } else {
            final LayoutInflater layoutInflaterFrom3 = LayoutInflater.from(parent.getContext());
            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom3, "from(...)");
            final int i3 = R.layout.__res_0x7f0d2c99;
            c092w = new C092W(i3, layoutInflaterFrom3, parent) { // from class: X.092X
                public final ViewGroup c;
                public final SmartImageView d;
                public final DuxTextView e;
                public final DuxTextView f;
                public final DuxTextView g;
                public final View h;
                public final LottieAnimationView i;

                @Override // X.C092W
                public final void onUnbind() {
                    this.a = null;
                    this.i.cancelAnimation();
                }

                @Override // X.C092W
                public final void i2(boolean z) {
                    if (z) {
                        ViewExtensionsKt.LJIIIIZZ(this.h);
                        ViewExtensionsKt.makeGone(this.f);
                        this.e.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f060013));
                        this.i.setImageAssetsFolder("player_anim");
                        this.i.setAnimation("player_anim/long_video_sequences_playing_white.json");
                        this.i.playAnimation();
                        return;
                    }
                    this.i.pauseAnimation();
                    ViewExtensionsKt.LJIIIIZZ(this.f);
                    ViewExtensionsKt.makeGone(this.h);
                    this.e.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.TextPrimary));
                }

                @Override // X.C092W
                public final void h2(AnonymousClass0928 v, ACListenerS18S0200000_4 v2) {
                    /*
                        this = this;
                        java.lang.String r0 = "data"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                        com.ss.ugc.aweme.AlbumInfoStruct r3 = r8.LIZIZ
                        r7.a = r3
                        if (r3 == 0) goto Lb7
                        X.09Lc r6 = new X.09Lc
                        com.ss.android.ugc.aweme.ml.video.performance.image.LVImageScene r0 = com.ss.android.ugc.aweme.ml.video.performance.image.LVImageScene.RELATED_SERIES_LIST
                        r6.<init>(r0)
                        r4 = 1
                        r6.LIZLLL = r4
                        java.lang.String r0 = r3.albumId
                        r6.LIZIZ = r0
                        com.ss.android.ugc.aweme.base.model.UrlModel r0 = r3.cover
                        X.08hE r0 = X.C2227308hI.LIZ(r0)
                        com.bytedance.lighten.core.LightenImageRequestBuilder r5 = com.bytedance.lighten.core.Lighten.load(r0)
                        com.bytedance.lighten.loader.SmartImageView r0 = r7.d
                        int r1 = r0.getWidth()
                        com.bytedance.lighten.loader.SmartImageView r0 = r7.d
                        int r0 = r0.getHeight()
                        r5.resize(r1, r0)
                        com.bytedance.lighten.core.CircleOptions$Builder r2 = com.bytedance.lighten.core.CircleOptions.newBuilder()
                        r0 = 4616189618054758400(0x4010000000000000, double:4.0)
                        int r0 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r0)
                        float r0 = (float) r0
                        r2.cornersRadius(r0)
                        com.bytedance.lighten.core.CircleOptions r0 = r2.build()
                        r5.circle(r0)
                        com.bytedance.lighten.loader.SmartImageView r0 = r7.d
                        r5.into(r0)
                        X.C2398209Ld.LIZ(r5, r6)
                        com.bytedance.dux.text.DuxTextView r1 = r7.e
                        java.lang.String r0 = r3.title
                        r1.setText(r0)
                        int r0 = r3.seqsCount
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                        if (r0 == 0) goto L9d
                        r0.intValue()
                        int r0 = r0.intValue()
                        if (r0 <= r4) goto L9d
                        int r1 = r3.status
                        java.util.List<java.lang.Integer> r0 = r3.typeList
                        if (r0 == 0) goto L9d
                        java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
                        java.lang.Integer r0 = (java.lang.Integer) r0
                        if (r0 == 0) goto L9d
                        int r2 = r0.intValue()
                        r0 = 2
                        if (r1 != r0) goto Lc8
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        int r0 = r3.seqsCount
                        r1.append(r0)
                        r0 = 32
                        r1.append(r0)
                        r0 = 4
                        if (r2 != r0) goto Lc5
                        java.lang.String r0 = "期"
                    L8f:
                        r1.append(r0)
                        r0 = 20840(0x5168, float:2.9203E-41)
                        r1.append(r0)
                        java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        if (r1 != 0) goto La4
                    L9d:
                        long r1 = r3.duration
                        int r0 = (int) r1
                        java.lang.String r1 = X.C2314008vH.LIZIZ(r0)
                    La4:
                        com.bytedance.dux.text.DuxTextView r0 = r7.f
                        r0.setText(r1)
                        com.bytedance.dux.text.DuxTextView r4 = r7.g
                        r2 = 0
                        r1 = 12
                        r0 = 0
                        X.C23613096y.LIZIZ(r4, r3, r0, r2, r1)
                        boolean r0 = r7.b
                        r7.i2(r0)
                    Lb7:
                        android.view.View r0 = r7.itemView
                        boolean r0 = com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick(r0)
                        if (r0 != 0) goto Lc4
                        android.view.View r0 = r7.itemView
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r0, r9)
                    Lc4:
                        return
                    Lc5:
                        java.lang.String r0 = "集"
                        goto L8f
                    Lc8:
                        java.lang.String r1 = "更新中"
                        goto La4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C092X.h2(X.0928, Y.ACListenerS18S0200000_4):void");
                }

                {
                    Intrinsics.checkNotNullParameter(layoutInflaterFrom3, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    this.c = parent;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zd_);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    this.d = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zkr);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                    this.e = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zyl);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                    this.f = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ais);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                    this.g = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tlz);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
                    this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tlw);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
                    this.i = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
                }
            };
        }
        c092w.itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener(c092w, this) { // from class: X.092Z
            public final AObjectS144S0100000_4 a;
            public final /* synthetic */ LongVideoSeriesAdapter b;

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                LongVideoSeriesAdapter longVideoSeriesAdapter = this.b;
                longVideoSeriesAdapter.c.d.observe(longVideoSeriesAdapter.a, this.a);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.b.c.d.removeObserver(this.a);
            }

            {
                this.b = this;
                this.a = new AObjectS144S0100000_4(c092w, 247);
            }
        });
        return c092w;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String str;
        String str2;
        LogPbBean logPbBean;
        String str3;
        String str4;
        Integer numValueOf;
        String str5;
        String strLJII;
        Integer numValueOf2;
        String str6;
        Aweme aweme;
        int i2;
        LVideoBriefStruct lVideoBriefStruct;
        String str7;
        Aweme aweme2;
        LVideoBriefStruct lVideoBriefStruct2;
        AlbumInfoStruct albumInfoStruct;
        C092W holder = (C092W) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        AnonymousClass0928 anonymousClass0928 = this.b.get(AnonymousClass0920.LIZ(holder));
        C1686330tsK value = this.c.d.getValue();
        Aweme aweme3 = null;
        if (value != null && (aweme2 = value.a) != null && (lVideoBriefStruct2 = aweme2.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct2.albumInfo) != null) {
            str = albumInfoStruct.albumId;
        } else {
            str = null;
        }
        AlbumInfoStruct albumInfoStruct2 = anonymousClass0928.LIZIZ;
        if (albumInfoStruct2 != null) {
            str2 = albumInfoStruct2.albumId;
        } else {
            str2 = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(str, str2);
        if (holder.b != zAreEqual) {
            holder.i2(zAreEqual);
            holder.b = zAreEqual;
        }
        AnonymousClass0920.LIZ(holder);
        getItemCount();
        holder.h2(anonymousClass0928, new ACListenerS18S0200000_4(anonymousClass0928, this, 266));
        View itemView = holder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        if (!anonymousClass0928.LIZJ) {
            anonymousClass0928.LIZJ = true;
            Context context = itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            RelatedVideoViewModel relatedVideoViewModelLIZIZ = C092D.LIZIZ(C300640Bjf.LIZ(context));
            VideoLvShowEvent videoLvShowEvent = new VideoLvShowEvent();
            AnonymousClass0944 value2 = ((LongVideoViewModel) this.d.getValue()).b.getValue();
            if (value2 != null) {
                logPbBean = value2.d;
            } else {
                logPbBean = null;
            }
            String json = GsonUtil.toJson(logPbBean);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            videoLvShowEvent.LJJIIZI(json);
            C1686330tsK value3 = this.c.d.getValue();
            String str8 = "";
            if (value3 == null || (str3 = value3.d) == null) {
                str3 = "";
            }
            videoLvShowEvent.LJJIFFI(str3);
            C1686330tsK value4 = this.c.d.getValue();
            if (value4 != null && (str7 = value4.c) != null) {
                str8 = str7;
            }
            videoLvShowEvent.LJJIJ(str8);
            AlbumInfoStruct albumInfoStruct3 = anonymousClass0928.LIZIZ;
            if (albumInfoStruct3 != null) {
                str4 = albumInfoStruct3.albumId;
            } else {
                str4 = null;
            }
            videoLvShowEvent.LJJIIJ(str4);
            AlbumInfoStruct albumInfoStruct4 = anonymousClass0928.LIZIZ;
            if (albumInfoStruct4 != null) {
                numValueOf = Integer.valueOf(albumInfoStruct4.groupSource);
            } else {
                numValueOf = null;
            }
            videoLvShowEvent.LJJIIJZLJL(numValueOf);
            AlbumInfoStruct albumInfoStruct5 = anonymousClass0928.LIZIZ;
            if (albumInfoStruct5 != null) {
                str5 = albumInfoStruct5.albumId;
            } else {
                str5 = null;
            }
            videoLvShowEvent.LJIJJLI(str5);
            AnonymousClass0944 value5 = ((LongVideoViewModel) this.d.getValue()).b.getValue();
            if (value5 != null && (lVideoBriefStruct = value5.a) != null) {
                strLJII = C2314008vH.LJII(lVideoBriefStruct);
            } else {
                strLJII = null;
            }
            videoLvShowEvent.LJJI(strLJII);
            C1686330tsK value6 = this.c.d.getValue();
            int i3 = 0;
            if (value6 != null) {
                Aweme aweme4 = value6.a;
                if (aweme4 != null && aweme4.isCopyRightLongVideo()) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                numValueOf2 = Integer.valueOf(1 ^ i2);
            } else {
                numValueOf2 = null;
            }
            videoLvShowEvent.LJJIIZ(numValueOf2);
            AlbumInfoStruct albumInfoStruct6 = anonymousClass0928.LIZIZ;
            if (albumInfoStruct6 != null) {
                i3 = albumInfoStruct6.labelV2;
            }
            String status = "0";
            if (i3 != 3) {
                str6 = "0";
            } else {
                str6 = ProfileManager.VERSION;
            }
            videoLvShowEvent.LJIL("payment_type", str6);
            Intrinsics.checkNotNull(videoLvShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseRelatedVideoEvent");
            relatedVideoViewModelLIZIZ.getClass();
            videoLvShowEvent.LJIL("activity_id", null);
            Intrinsics.checkNotNull(videoLvShowEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.mob.BaseRelatedVideoEvent");
            videoLvShowEvent.LJIL("show_type", "base");
            C1686330tsK value7 = this.c.d.getValue();
            if (value7 != null && (aweme = value7.a) != null) {
                status = C1695730u7U.LJIIJ(aweme);
            }
            Intrinsics.checkNotNullParameter(status, "status");
            videoLvShowEvent.LJIL("lv_payment_status", status);
            C1686330tsK value8 = this.c.d.getValue();
            if (value8 != null) {
                aweme3 = value8.a;
            }
            String type = C2379609Dz.LIZJ(aweme3);
            Intrinsics.checkNotNullParameter(type, "type");
            videoLvShowEvent.LJIL("free_type", type);
            C08F8.LIZ(videoLvShowEvent, itemView);
            videoLvShowEvent.post();
        }
    }
}
