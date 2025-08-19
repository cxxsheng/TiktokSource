package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.landscape.gallery;

import X.AbstractC1075590dzG;
import X.C0OK5;
import X.C0XNL;
import X.C1044620dBJ;
import X.C1075610dzI;
import X.InterfaceC1075570dzE;
import X.InterfaceC1075640dzL;
import X.RunnableC1075560dzD;
import X.ViewOnClickListenerC1075580dzF;
import Y.ASListenerS15S0100000_24;
import Y.AUListenerS209S0100000_24;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.horizon.feed.ui.gallery.GalleryThumbImageView;
import com.bytedance.ies.ugc.aweme.horizon.photo.SlidesPhotosLoader;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.landscape.gallery.LandscapePhotosGalleryLayout;
import com.bytedance.ies.ugc.aweme.slides.ab.AWEPadAlbumDetailAdapt2;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.ImageUrlStruct;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class LandscapePhotosGalleryLayout extends FrameLayout {
    public static final /* synthetic */ int w = 0;
    public final Context a;
    public final GalleryRecyclerView b;
    public final ViewOnClickListenerC1075580dzF c;
    public final AnonymousClass2 d;
    public View e;
    public int f;
    public final TransmitHandler g;
    public View h;
    public View i;
    public boolean j;
    public ValueAnimator k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public ValueAnimator f7777m;
    public View n;
    public ValueAnimator o;
    public View p;
    public ValueAnimator q;
    public View r;
    public RunnableC1075560dzD s;

    /* renamed from: t, reason: collision with root package name */
    public Pair<Integer, Float> f7778t;
    public InterfaceC1075570dzE u;
    public RecyclerView.ItemDecoration v;

    public final Context getCtx() {
        return this.a;
    }

    public final RecyclerView.ItemDecoration getItemDecoration() {
        return this.v;
    }

    public final void LIZIZ() {
        ValueAnimator valueAnimator = this.k;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f7777m;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ValueAnimator valueAnimator3 = this.o;
        if (valueAnimator3 != null) {
            valueAnimator3.cancel();
        }
        ValueAnimator valueAnimator4 = this.q;
        if (valueAnimator4 != null) {
            valueAnimator4.cancel();
        }
    }

    public final void setItemDecoration(RecyclerView.ItemDecoration itemDecoration) {
        this.v = itemDecoration;
    }

    public final void setListener(InterfaceC1075570dzE listenter) {
        Intrinsics.checkNotNullParameter(listenter, "listenter");
        this.u = listenter;
    }

    public static final class ThumbnailViewHolder extends AbstractC1075590dzG {
        public final GalleryThumbImageView a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ThumbnailViewHolder(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jp_);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            this.a = (GalleryThumbImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }

        @Override // X.AbstractC1075590dzG
        public final void h2(InterfaceC1075640dzL item) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (!(item instanceof C1075610dzI)) {
                return;
            }
            ImageUrlStruct imageUrlStruct = ((C1075610dzI) item).LIZ;
            this.a.setRadius(0.0f);
            SlidesPhotosLoader slidesPhotosLoader = SlidesPhotosLoader.LIZ;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            SlidesPhotosLoader.LIZJ(context, imageUrlStruct, this.a, AFLambdaS379S0000000_21.get$arr$(1));
        }
    }

    public final void LIZJ(final int i) {
        this.c.getClass();
        scrollToPosition(i);
        C0OK5 c0ok5 = new C0OK5(this.b, false);
        c0ok5.setTargetPosition(i);
        startSmoothScroll(c0ok5);
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0dzC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view;
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.a.b.findViewHolderForAdapterPosition(i);
                if (viewHolderFindViewHolderForAdapterPosition != null && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null) {
                    this.a.LIZLLL(i, view);
                }
            }
        });
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        InterfaceC1075570dzE interfaceC1075570dzE = this.u;
        if (interfaceC1075570dzE != null) {
            interfaceC1075570dzE.onInterceptTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(super.onInterceptTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.de.flo.pag.lan.gal.LandscapePhotosGalleryLayout", "com_bytedance_ies_ugc_aweme_photos_detail_flow_page_landscape_gallery_LandscapePhotosGalleryLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.de.flo.pag.lan.gal.LandscapePhotosGalleryLayout", "com_bytedance_ies_ugc_aweme_photos_detail_flow_page_landscape_gallery_LandscapePhotosGalleryLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setData(List<ImageUrlStruct> list) {
        ViewOnClickListenerC1075580dzF viewOnClickListenerC1075580dzF = this.c;
        ((ArrayList) viewOnClickListenerC1075580dzF.c).clear();
        viewOnClickListenerC1075580dzF.d.clear();
        if (list != null) {
            List<InterfaceC1075640dzL> list2 = viewOnClickListenerC1075580dzF.c;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C1075610dzI((ImageUrlStruct) it.next()));
            }
            ((ArrayList) list2).addAll(arrayList);
        }
        viewOnClickListenerC1075580dzF.notifyDataSetChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0dzD, java.lang.Runnable] */
    public final void LIZLLL(final int i, final View selectItemView) {
        long jLongValue;
        Long l;
        Intrinsics.checkNotNullParameter(selectItemView, "selectItemView");
        if (!Intrinsics.areEqual(selectItemView, this.e)) {
            RunnableC1075560dzD runnableC1075560dzD = this.s;
            if (runnableC1075560dzD != null) {
                QmiHandler.removeCallbacks2(this.g, runnableC1075560dzD);
            }
            View view = this.e;
            Object tag = null;
            if (view != null) {
                tag = view.getTag(R.id.jp__res_0x7f0a425b);
            }
            if ((tag instanceof Long) && (l = (Long) tag) != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            if (Math.abs(jLongValue - System.currentTimeMillis()) < 200) {
                LIZIZ();
                ?? r3 = new Runnable() { // from class: X.0dzD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZ(i, selectItemView);
                    }
                };
                this.s = r3;
                this.g.postDelayed(r3, 200L);
            } else {
                LIZ(i, selectItemView);
            }
        }
        if (this.f != i || !this.j) {
            this.f = i;
            this.j = true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [androidx.recyclerview.widget.RecyclerView$LayoutManager, com.bytedance.ies.ugc.aweme.photos.detail.flow.page.landscape.gallery.LandscapePhotosGalleryLayout$2] */
    public LandscapePhotosGalleryLayout(Context ctx, AttributeSet attributeSet) {
        super(ctx, attributeSet, 0);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.a = ctx;
        this.f = -1;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LandscapePhotosGalleryLayout_<init>_mainHandler");
        this.g = transmitHandler;
        LayoutInflater.from(ctx).inflate(R.layout.__res_0x7f0d27eb, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.jqc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        GalleryRecyclerView galleryRecyclerView = (GalleryRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = galleryRecyclerView;
        ViewOnClickListenerC1075580dzF viewOnClickListenerC1075580dzF = new ViewOnClickListenerC1075580dzF(this, new ALambdaS855S0100000_24(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        this.c = viewOnClickListenerC1075580dzF;
        galleryRecyclerView.setAdapter(viewOnClickListenerC1075580dzF);
        ?? r0 = new LinearLayoutManager(ctx) { // from class: com.bytedance.ies.ugc.aweme.photos.detail.flow.page.landscape.gallery.LandscapePhotosGalleryLayout.2
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollHorizontally() {
                return AWEPadAlbumDetailAdapt2.LIZ();
            }
        };
        this.d = r0;
        galleryRecyclerView.setLayoutManager(r0);
        if (AWEPadAlbumDetailAdapt2.LIZ()) {
            galleryRecyclerView.setFlingXRatio(0.25f);
            galleryRecyclerView.addOnScrollListener(new ASListenerS15S0100000_24(this, 1));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tbl);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tbm);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
            }
        }
    }

    public final void LIZ(int i, View view) {
        boolean z;
        View view2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        float fPx2dip;
        float fPx2dip2;
        float fPx2dip3;
        Pair<Integer, Float> pair;
        View view3 = this.e;
        this.e = view;
        if (view != null) {
            view.setTag(R.id.jp__res_0x7f0a425b, Long.valueOf(System.currentTimeMillis()));
        }
        LIZIZ();
        Pair<Integer, Float> pair2 = this.f7778t;
        if (pair2 != null && pair2.getFirst().intValue() == i) {
            z = true;
        } else {
            z = false;
        }
        final float fPx2dip4 = 40.0f;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (!z || (pair = this.f7778t) == null || pair.getSecond().floatValue() <= 40.0f) {
            this.f7778t = new Pair<>(Integer.valueOf(i), Float.valueOf(40.0f));
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.b.findViewHolderForAdapterPosition(i);
            if (viewHolderFindViewHolderForAdapterPosition != null) {
                view2 = viewHolderFindViewHolderForAdapterPosition.itemView;
            } else {
                view2 = null;
            }
            this.n = view2;
            if ((view2 instanceof ViewGroup) && view2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jp_);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                fPx2dip = UIUtils.px2dip(getContext(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth());
            } else {
                fPx2dip = 30.0f;
            }
            View view4 = this.h;
            if (view4 != null) {
                C1044620dBJ.LJJJZ(view4, (int) UIUtils.dip2Px(getContext(), 30.0f));
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fPx2dip, 40.0f);
            valueAnimatorOfFloat.setDuration(200L);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS209S0100000_24(this, 4));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0dzA
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    LandscapePhotosGalleryLayout landscapePhotosGalleryLayout = this.a;
                    landscapePhotosGalleryLayout.k = null;
                    landscapePhotosGalleryLayout.getClass();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    LandscapePhotosGalleryLayout landscapePhotosGalleryLayout = this.a;
                    C1044620dBJ.LJJJZ(landscapePhotosGalleryLayout.l, (int) UIUtils.dip2Px(landscapePhotosGalleryLayout.getContext(), fPx2dip4));
                    LandscapePhotosGalleryLayout landscapePhotosGalleryLayout2 = this.a;
                    landscapePhotosGalleryLayout2.k = null;
                    landscapePhotosGalleryLayout2.getClass();
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z2) {
                    View view5;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (AWEPadAlbumDetailAdapt2.LIZ() && (view5 = this.a.l) != null) {
                        view5.setAlpha(1.0f);
                    }
                }
            });
            valueAnimatorOfFloat.start();
            this.k = valueAnimatorOfFloat;
            if (this.n != null) {
                fPx2dip2 = UIUtils.px2dip(getContext(), r0.getWidth());
            } else {
                fPx2dip2 = 34.0f;
            }
            C1044620dBJ.LJJJZ(this.i, (int) UIUtils.dip2Px(getContext(), 34.0f));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(fPx2dip2, 50.0f);
            valueAnimatorOfFloat2.setDuration(200L);
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS209S0100000_24(this, 5));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.0dzB
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    LandscapePhotosGalleryLayout landscapePhotosGalleryLayout = this.a;
                    landscapePhotosGalleryLayout.f7777m = null;
                    landscapePhotosGalleryLayout.getClass();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    LandscapePhotosGalleryLayout landscapePhotosGalleryLayout = this.a;
                    C1044620dBJ.LJJJZ(landscapePhotosGalleryLayout.n, (int) UIUtils.dip2Px(landscapePhotosGalleryLayout.getContext(), fPx2dip4 + 10.0f));
                    LandscapePhotosGalleryLayout landscapePhotosGalleryLayout2 = this.a;
                    landscapePhotosGalleryLayout2.f7777m = null;
                    landscapePhotosGalleryLayout2.getClass();
                }
            });
            valueAnimatorOfFloat2.start();
            this.f7777m = valueAnimatorOfFloat2;
            this.h = this.l;
            this.i = this.n;
        }
        if ((view3 instanceof ViewGroup) && view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.jp_);
        }
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.r = view3;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            fPx2dip3 = UIUtils.px2dip(getContext(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getWidth());
        } else {
            fPx2dip3 = 40.0f;
        }
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(fPx2dip3, 30.0f);
        valueAnimatorOfFloat3.setDuration(200L);
        valueAnimatorOfFloat3.addUpdateListener(new AUListenerS209S0100000_24(this, 2));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat3, new AnimatorListenerAdapter() { // from class: X.0dz7
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.o = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                LandscapePhotosGalleryLayout landscapePhotosGalleryLayout = this.a;
                C1044620dBJ.LJJJZ(landscapePhotosGalleryLayout.p, (int) UIUtils.dip2Px(landscapePhotosGalleryLayout.getContext(), 30.0f));
                this.a.o = null;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation, boolean z2) {
                View view5;
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (AWEPadAlbumDetailAdapt2.LIZ() && (view5 = this.a.p) != null) {
                    view5.setAlpha(0.34f);
                }
            }
        });
        valueAnimatorOfFloat3.start();
        this.o = valueAnimatorOfFloat3;
        if (this.r != null) {
            fPx2dip4 = UIUtils.px2dip(getContext(), r0.getWidth());
        }
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(fPx2dip4, 34.0f);
        valueAnimatorOfFloat4.setDuration(200L);
        valueAnimatorOfFloat4.addUpdateListener(new AUListenerS209S0100000_24(this, 3));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat4, new AnimatorListenerAdapter() { // from class: X.0dz8
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.q = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                LandscapePhotosGalleryLayout landscapePhotosGalleryLayout = this.a;
                C1044620dBJ.LJJJZ(landscapePhotosGalleryLayout.r, (int) UIUtils.dip2Px(landscapePhotosGalleryLayout.getContext(), 34.0f));
                this.a.q = null;
            }
        });
        valueAnimatorOfFloat4.start();
        this.q = valueAnimatorOfFloat4;
    }
}
