package com.ss.android.ugc.aweme.detail.extensions.anim;

import X.C0M3L;
import X.C14HE;
import X.C20279914Gs;
import X.C2227308hI;
import X.C545940LMn;
import X.C920003bv;
import X.InterfaceC551390Ld8;
import android.content.Intent;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import androidx.core.app.ActivityCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.detail.extensions.DetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimAbility;
import com.ss.android.ugc.aweme.detail.ui.DetailActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.OcrLocation;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DetailFeedAnimAbility {
    public final FragmentActivity LIZ;
    public final DetailFeedContext LIZIZ;
    public C0M3L LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public InterfaceC551390Ld8 LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;

    public final FrameLayout LIZJ() {
        return (FrameLayout) this.LJI.getValue();
    }

    public final void LIZLLL() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        FragmentActivity fragmentActivity = this.LIZ;
        if ((fragmentActivity instanceof DetailActivity) && !((DetailActivity) fragmentActivity).l) {
            ((DetailActivity) this.LIZ).l = true;
            EventBusWrapper.postSticky(new C545940LMn(this.LIZ.hashCode()));
            FrameLayout frameLayoutLIZJ = LIZJ();
            if (frameLayoutLIZJ != null && (viewPropertyAnimatorAnimate = frameLayoutLIZJ.animate()) != null) {
                viewPropertyAnimatorAnimate.alpha(0.0f);
                viewPropertyAnimatorAnimate.setDuration(50L);
                viewPropertyAnimatorAnimate.withEndAction(new Runnable() { // from class: X.0M3K
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FrameLayout frameLayoutLIZJ2 = this.a.LIZJ();
                        if (frameLayoutLIZJ2 != null) {
                            frameLayoutLIZJ2.setVisibility(8);
                        }
                    }
                });
                viewPropertyAnimatorAnimate.start();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r11) {
        /*
            r10 = this;
            boolean r0 = r10.LJIIL
            if (r0 == 0) goto L5
            return
        L5:
            r3 = 1
            r10.LJIIL = r3
            android.util.LruCache<java.lang.String, X.0Wtd> r0 = com.bytedance.ies.ugc.aweme.photos.model.SlidesStaggerScaleAnimStore.LIZ
            com.ss.android.ugc.aweme.detail.extensions.DetailFeedContext r0 = r10.LIZIZ
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJJIL()
            java.lang.String r0 = r0.getAid()
            X.0Wtd r4 = com.bytedance.ies.ugc.aweme.photos.model.SlidesStaggerScaleAnimStore.LIZIZ(r0)
            X.0Ld8 r0 = r10.LJIIJJI
            r2 = 2130772440(0x7f0101d8, float:1.7147998E38)
            r1 = 0
            if (r0 == 0) goto La6
            boolean r0 = r10.LJIILIIL
            if (r0 == 0) goto L2e
            if (r4 == 0) goto L99
            java.lang.String r0 = r4.LIZ
        L28:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r11)
            if (r0 == 0) goto La6
        L2e:
            boolean r0 = r10.LIZLLL
            if (r0 != 0) goto La6
            com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate r4 = com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate.INSTANCE
            androidx.fragment.app.FragmentActivity r0 = r10.LIZ
            boolean r0 = r4.isMultiSplitScreenOpen(r0)
            if (r0 != 0) goto La6
            X.0Ld8 r4 = r10.LJIIJJI
            if (r4 == 0) goto L6d
            com.ss.android.ugc.aweme.detail.extensions.DetailFeedContext r0 = r10.LIZIZ
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r0.LJJIL()
            java.lang.String r5 = r0.getAid()
            kotlin.Lazy r0 = r10.LJIIIIZZ
            java.lang.Object r6 = r0.getValue()
            android.widget.ImageView r6 = (android.widget.ImageView) r6
            kotlin.Lazy r0 = r10.LJIIIZ
            java.lang.Object r7 = r0.getValue()
            android.view.View r7 = (android.view.View) r7
            kotlin.Lazy r0 = r10.LJII
            java.lang.Object r8 = r0.getValue()
            android.widget.ImageView r8 = (android.widget.ImageView) r8
            kotlin.Lazy r0 = r10.LJIIJ
            java.lang.Object r9 = r0.getValue()
            android.view.View r9 = (android.view.View) r9
            r4.LIZLLL(r5, r6, r7, r8, r9)
        L6d:
            X.0Ld8 r0 = r10.LJIIJJI
            if (r0 == 0) goto L9b
            boolean r0 = r0.LIZJ()
            if (r0 != r3) goto L9b
            androidx.fragment.app.FragmentActivity r0 = r10.LIZ
            android.content.Intent r3 = r0.getIntent()
            java.lang.String r2 = "exit_scale_in_duration"
            r0 = 250(0xfa, double:1.235E-321)
            long r1 = r3.getLongExtra(r2, r0)
            X.0Ld8 r0 = r10.LJIIJJI
            if (r0 == 0) goto L8c
            r0.LJ(r1)
        L8c:
            X.0Ld8 r1 = r10.LJIIJJI
            if (r1 == 0) goto L98
            X.0M3M r0 = new X.0M3M
            r0.<init>()
            r1.LIZIZ(r0)
        L98:
            return
        L99:
            r0 = 0
            goto L28
        L9b:
            androidx.fragment.app.FragmentActivity r0 = r10.LIZ
            r0.finish()
            androidx.fragment.app.FragmentActivity r0 = r10.LIZ
            r0.overridePendingTransition(r1, r2)
            return
        La6:
            r10.LIZLLL = r1
            androidx.fragment.app.FragmentActivity r0 = r10.LIZ
            r0.finish()
            androidx.fragment.app.FragmentActivity r0 = r10.LIZ
            r0.overridePendingTransition(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimAbility.LIZ(java.lang.String):void");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0M3L, com.bytedance.dux.window.interfaces.OnBreakPointChangeListener] */
    public DetailFeedAnimAbility(FragmentActivity detailActivity, DetailFeedContext detailFeedContext) {
        Intrinsics.checkNotNullParameter(detailActivity, "detailActivity");
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        this.LIZ = detailActivity;
        this.LIZIZ = detailFeedContext;
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() || IPadCommonServiceDelegate.INSTANCE.isPad()) {
            ?? r1 = new OnBreakPointChangeListener() { // from class: X.0M3L
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate breakPointUpdate) {
                    Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                    DetailFeedAnimAbility detailFeedAnimAbility = this.a;
                    int i = detailFeedAnimAbility.LJ;
                    if (i == 0) {
                        detailFeedAnimAbility.LJ = breakPointUpdate.getHorizontalBreakPoint().LIZ;
                    } else {
                        if (i == breakPointUpdate.getHorizontalBreakPoint().LIZ) {
                            return;
                        }
                        this.a.LIZLLL = true;
                    }
                }
            };
            this.LIZJ = r1;
            DuxWindowAdaptManager.INSTANCE.getClass();
            DuxWindowAdaptManager.LIZJ(r1);
            detailActivity.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0M3J
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    C0M3L c0m3l = this.a.LIZJ;
                    if (c0m3l != null) {
                        DuxWindowAdaptManager.INSTANCE.getClass();
                        DuxWindowAdaptManager.LJIJI(c0m3l);
                    }
                    this.a.LIZJ = null;
                }
            });
        }
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS538S0200000_13(detailActivity, detailFeedContext, 7));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 172));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 168));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 171));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 169));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 170));
    }

    public final boolean LJ(Aweme aweme, OcrLocation ocrLocation) {
        Video video;
        List<String> urlList;
        ViewGroup.LayoutParams layoutParams;
        UrlModel cover;
        CrashlyticsWrapper.log("DetailActivity", "prepareVideoCoverTransition");
        UrlModel cover2 = null;
        if (aweme != null) {
            video = aweme.getVideo();
            if (video != null && (cover = video.getCover()) != null) {
                urlList = cover.getUrlList();
            }
            if (CollectionUtils.isEmpty(urlList) && LIZJ() != null) {
                FrameLayout frameLayoutLIZJ = LIZJ();
                if (frameLayoutLIZJ != null) {
                    frameLayoutLIZJ.setVisibility(0);
                }
                C20279914Gs c20279914Gs = new C20279914Gs();
                C20279914Gs.LJIIIIZZ(this.LIZ);
                FrameLayout frameLayoutLIZJ2 = LIZJ();
                if (frameLayoutLIZJ2 != null) {
                    layoutParams = frameLayoutLIZJ2.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                layoutParams2.topMargin = C20279914Gs.LJFF;
                FragmentActivity fragmentActivity = this.LIZ;
                int i = C14HE.LJIIL;
                C920003bv.LIZ.getClass();
                layoutParams2.bottomMargin = C14HE.LJ(fragmentActivity);
                FrameLayout frameLayoutLIZJ3 = LIZJ();
                if (frameLayoutLIZJ3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayoutLIZJ3, layoutParams2);
                }
                SmartImageView smartImageView = new SmartImageView(this.LIZ);
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1, 17);
                FrameLayout frameLayoutLIZJ4 = LIZJ();
                if (frameLayoutLIZJ4 != null) {
                    frameLayoutLIZJ4.addView(smartImageView, layoutParams3);
                }
                c20279914Gs.LJIILIIL(this.LIZ, aweme, null, smartImageView, ocrLocation, -1, -1, this.LIZIZ.LJJIL().getEventType());
                ViewCompat.setTransitionName(smartImageView, "video_cover_transition");
                if (video != null) {
                    cover2 = video.getCover();
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover2));
                lightenImageRequestBuilderLoad.LJJIIJZLJL = ImagePiplinePriority.HIGH;
                lightenImageRequestBuilderLoad.callerId("DetailActivity");
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0M3I
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view, Throwable th) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        ActivityCompat.startPostponedEnterTransition(this.LIZIZ.LIZ);
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        ActivityCompat.startPostponedEnterTransition(this.LIZIZ.LIZ);
                    }
                });
                return true;
            }
            CrashlyticsWrapper.log("DetailActivity", "prepareVideoCoverTransition false, video is null");
            return false;
        }
        video = null;
        urlList = null;
        if (CollectionUtils.isEmpty(urlList)) {
        }
        CrashlyticsWrapper.log("DetailActivity", "prepareVideoCoverTransition false, video is null");
        return false;
    }

    public static Pair LIZIZ(Intent intent, String str, String str2) {
        int intExtra = intent.getIntExtra("override_silent_transition", 0);
        int intExtra2 = intent.getIntExtra(str, 0);
        if (intExtra == 0) {
            intExtra = intent.getIntExtra(str2, 0);
        }
        return TuplesKt.to(Integer.valueOf(intExtra2), Integer.valueOf(intExtra));
    }
}
