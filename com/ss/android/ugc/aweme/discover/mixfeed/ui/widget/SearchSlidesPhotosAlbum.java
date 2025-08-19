package com.ss.android.ugc.aweme.discover.mixfeed.ui.widget;

import X.C0G0D;
import X.C1181120gjT;
import X.C1661240tDr;
import X.C861580XkH;
import X.C888870YnC;
import X.InterfaceC1660120tC3;
import X.InterfaceC1661720tEd;
import X.InterfaceC1661750tEg;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.experiment.SearchSlidesPicPosFix;
import com.ss.android.ugc.aweme.discover.absettings.MemoryLeakLegacyRepairExperiment;
import com.ss.android.ugc.aweme.discover.absettings.SearchPhotosResumeLoopExp;
import com.ss.android.ugc.aweme.discover.metrics.video.SearchVideoPlayExperienceState;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.ui.SlidesPhotosView;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchSlidesPhotosAlbum;
import com.ss.android.ugc.aweme.familiar.feed.api.model.PlayMobType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener;
import com.ss.android.ugc.aweme.horizon.model.HorizonImageLoadParams;
import com.ss.android.ugc.aweme.search.api.spv.model.ScaleType;
import com.ss.android.ugc.aweme.search.api.spv.model.SlidesPhotosConfig;
import com.ss.android.ugc.aweme.search.api.spv.model.SlidesPhotosModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS482S0000000_21;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "重构实验中,请同步修改[SearchHorizonPhotosAlbum]")
/* loaded from: classes28.dex */
public final class SearchSlidesPhotosAlbum {
    public static final /* synthetic */ int LJIJ = 0;
    public final Integer LIZ;
    public final PlayMobType LIZIZ;
    public final Map<String, Object> LIZJ;
    public SlidesPhotosView LIZLLL;
    public Aweme LJ;
    public C861580XkH LJFF;
    public InterfaceC1661720tEd LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public int LJIIIZ;
    public boolean LJIIJ;
    public Function1<? super Integer, Unit> LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public InterfaceC1660120tC3 LJIILJJIL;
    public boolean LJIILL;
    public int LJIILLIIL;
    public boolean LJIIZILJ;

    public final Integer LJI() {
        SlidesPhotosView slidesPhotosView = this.LIZLLL;
        if (slidesPhotosView != null) {
            return Integer.valueOf(slidesPhotosView.getCurrentPosition());
        }
        return null;
    }

    public final void LJ() {
        C861580XkH c861580XkH;
        if (SearchSlidesPicPosFix.LIZ() && (c861580XkH = this.LJFF) != null) {
            c861580XkH.LJI = true;
        }
        this.LJFF = null;
    }

    public final Bitmap LJFF() {
        InterfaceC1661750tEg currentViewHolder;
        SlidesPhotosView slidesPhotosView = this.LIZLLL;
        if (slidesPhotosView != null && (currentViewHolder = slidesPhotosView.getCurrentViewHolder()) != null) {
            return currentViewHolder.getBitmap();
        }
        return null;
    }

    public final void LIZLLL() {
        Aweme aweme;
        C861580XkH c861580XkH = this.LJFF;
        if (c861580XkH != null && (aweme = this.LJ) != null) {
            if ((!SearchSlidesPicPosFix.LIZ() || !c861580XkH.LJI) && Intrinsics.areEqual(c861580XkH.LIZIZ, aweme.getAid()) && c861580XkH.LIZLLL == aweme.getSearchPosition()) {
                LJIIIZ(c861580XkH.LIZJ);
                Function1<? super Integer, Unit> function1 = this.LJIIJJI;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(c861580XkH.LIZJ));
                }
                LJ();
            }
        }
    }

    public final boolean LJII() {
        Boolean boolValueOf;
        SlidesPhotosView slidesPhotosView = this.LIZLLL;
        Boolean boolValueOf2 = null;
        if (slidesPhotosView != null) {
            boolValueOf = Boolean.valueOf(slidesPhotosView.isLooping());
        } else {
            boolValueOf = null;
        }
        if (!C0G0D.LIZLLL(boolValueOf)) {
            SlidesPhotosView slidesPhotosView2 = this.LIZLLL;
            if (slidesPhotosView2 != null) {
                boolValueOf2 = Boolean.valueOf(slidesPhotosView2.isSingleLooping());
            }
            if (!C0G0D.LIZLLL(boolValueOf2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void LJIIIIZZ() {
        System.currentTimeMillis();
        SlidesPhotosView slidesPhotosView = this.LIZLLL;
        if (slidesPhotosView != null) {
            slidesPhotosView.pauseLoop();
        }
        SlidesPhotosView slidesPhotosView2 = this.LIZLLL;
        if (slidesPhotosView2 != null) {
            slidesPhotosView2.setIsSelected(false);
        }
        System.currentTimeMillis();
        C1181120gjT.LIZLLL("SearchSlidesPhotoAlbum", "[setLoopingStateForSearch]");
        this.LJIIZILJ = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[pauseLoop] setLoopingStateForSearch= ");
        sb.append(this.LJIIZILJ);
        C1181120gjT.LIZ("SearchSlidesPhotoAlbum", StringBuilderCache.release(sb));
    }

    public final void LJIILIIL() {
        System.currentTimeMillis();
        SlidesPhotosView slidesPhotosView = this.LIZLLL;
        if (slidesPhotosView != null) {
            slidesPhotosView.stopLoop();
        }
        SlidesPhotosView slidesPhotosView2 = this.LIZLLL;
        if (slidesPhotosView2 != null) {
            slidesPhotosView2.setIsSelected(false);
        }
        SlidesPhotosView slidesPhotosView3 = this.LIZLLL;
        if (slidesPhotosView3 != null) {
            slidesPhotosView3.unbind();
        }
        this.LIZLLL = null;
        this.LJIIIIZZ = false;
        this.LJIIIZ = 0;
        System.currentTimeMillis();
        C1181120gjT.LIZLLL("SearchSlidesPhotoAlbum", "[setLoopingStateForSearch]");
        this.LJIIZILJ = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[unbind] setLoopingStateForSearch= ");
        sb.append(this.LJIIZILJ);
        C1181120gjT.LIZ("SearchSlidesPhotoAlbum", StringBuilderCache.release(sb));
    }

    public final void LJIIJ() {
        String str;
        String aid;
        Integer numValueOf;
        int i;
        C861580XkH c861580XkH;
        System.currentTimeMillis();
        SlidesPhotosView slidesPhotosView = this.LIZLLL;
        if (slidesPhotosView != null && slidesPhotosView.isPaused()) {
            SlidesPhotosView slidesPhotosView2 = this.LIZLLL;
            if (slidesPhotosView2 != null) {
                slidesPhotosView2.resumeLoop();
            }
            SlidesPhotosView slidesPhotosView3 = this.LIZLLL;
            if (slidesPhotosView3 != null) {
                slidesPhotosView3.setIsSelected(true);
            }
        } else {
            if (!SearchSlidesPicPosFix.LIZ() || ((c861580XkH = this.LJFF) != null && !c861580XkH.LJI)) {
                C861580XkH c861580XkH2 = this.LJFF;
                Integer numValueOf2 = null;
                if (c861580XkH2 != null) {
                    str = c861580XkH2.LIZIZ;
                } else {
                    str = null;
                }
                Aweme aweme = this.LJ;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(str, aid)) {
                    C861580XkH c861580XkH3 = this.LJFF;
                    if (c861580XkH3 != null) {
                        numValueOf = Integer.valueOf(c861580XkH3.LIZLLL);
                    } else {
                        numValueOf = null;
                    }
                    Aweme aweme2 = this.LJ;
                    if (aweme2 != null) {
                        numValueOf2 = Integer.valueOf(aweme2.getSearchPosition());
                    }
                    if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                        C861580XkH c861580XkH4 = this.LJFF;
                        if (c861580XkH4 != null) {
                            i = c861580XkH4.LIZJ;
                        } else {
                            i = 0;
                        }
                        LJIIIZ(i);
                        LJ();
                    }
                }
            }
            if (!((Boolean) SearchPhotosResumeLoopExp.LIZ.getValue()).booleanValue() || !LJII()) {
                SlidesPhotosView slidesPhotosView4 = this.LIZLLL;
                if (slidesPhotosView4 != null) {
                    slidesPhotosView4.startLoop(false, false);
                }
                SlidesPhotosView slidesPhotosView5 = this.LIZLLL;
                if (slidesPhotosView5 != null) {
                    slidesPhotosView5.setIsSelected(true);
                }
            }
        }
        System.currentTimeMillis();
        C1181120gjT.LIZLLL("SearchSlidesPhotoAlbum", "[setLoopingStateForSearch]");
        this.LJIIZILJ = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[resumeLoop] setLoopingStateForSearch= ");
        sb.append(this.LJIIZILJ);
        C1181120gjT.LIZ("SearchSlidesPhotoAlbum", StringBuilderCache.release(sb));
    }

    public final void LIZ(ViewPager.OnPageChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        SlidesPhotosView slidesPhotosView = this.LIZLLL;
        if (slidesPhotosView != null) {
            slidesPhotosView.addOnPageChangeListener(listener);
        }
    }

    public final void LJIIIZ(int i) {
        SlidesPhotosView slidesPhotosView = this.LIZLLL;
        if (slidesPhotosView != null) {
            slidesPhotosView.reset(i, 0L);
        }
        this.LJIIIZ = i;
    }

    public final void LJIILJJIL(Aweme aweme) {
        String aid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Aweme aweme2 = this.LJ;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid, aweme.getAid())) {
            return;
        }
        this.LJ = aweme;
    }

    public final void LJIIJJI(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setIsContinuousPlay] ");
        sb.append(z);
        sb.append(' ');
        C888870YnC.LIZ(3);
        sb.append("notDebug");
        C1181120gjT.LIZLLL("SearchSlidesPhotoAlbum", StringBuilderCache.release(sb));
        this.LJIILL = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(boolean r6) {
        /*
            r5 = this;
            java.lang.System.currentTimeMillis()
            r3 = 1
            if (r6 == 0) goto L6e
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.LJ
            if (r0 == 0) goto L6c
            boolean r0 = r0.isAd()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L12:
            boolean r0 = X.C0G0D.LIZLLL(r0)
            if (r0 == 0) goto L6e
            com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.ui.SlidesPhotosView r4 = r5.LIZLLL
            if (r4 == 0) goto L23
            int r2 = r5.LJIILLIIL
            r0 = 0
            r4.reset(r2, r0)
        L23:
            boolean r0 = com.ss.android.ugc.aweme.base.experiment.SearchSlidesVideoPlayFinishFix.LIZ()
            if (r0 == 0) goto L64
            com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.ui.SlidesPhotosView r0 = r5.LIZLLL
            if (r0 == 0) goto L30
            r0.startPlayMob(r3)
        L30:
            com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.ui.SlidesPhotosView r1 = r5.LIZLLL
            if (r1 == 0) goto L38
            r0 = 0
            r1.startLoop(r0, r0)
        L38:
            com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.ui.SlidesPhotosView r0 = r5.LIZLLL
            if (r0 == 0) goto L3f
            r0.setIsSelected(r3)
        L3f:
            java.lang.System.currentTimeMillis()
            java.lang.String r0 = "[setLoopingStateForSearch]"
            java.lang.String r2 = "SearchSlidesPhotoAlbum"
            X.C1181120gjT.LIZLLL(r2, r0)
            r5.LJIIZILJ = r3
            r5.LJ()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[startLoop] setLoopingStateForSearch= "
            r1.append(r0)
            boolean r0 = r5.LJIIZILJ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1181120gjT.LIZ(r2, r0)
            return
        L64:
            com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.ui.SlidesPhotosView r0 = r5.LIZLLL
            if (r0 == 0) goto L30
            r0.startPlayMob(r3)
            goto L30
        L6c:
            r0 = 0
            goto L12
        L6e:
            com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.ui.SlidesPhotosView r1 = r5.LIZLLL
            if (r1 == 0) goto L38
            r0 = 0
            r1.startLoop(r6, r0)
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchSlidesPhotosAlbum.LJIIL(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c7  */
    @org.greenrobot.eventbus.Subscribe(sticky = true, threadMode = org.greenrobot.eventbus.ThreadMode.MAIN)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onVideoEvent(X.C861580XkH r8) {
        /*
            r7 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = r7.LJIILL
            if (r0 != 0) goto La
            return
        La:
            r7.LJFF = r8
            java.lang.String r1 = r8.LIZIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LJ
            r5 = 0
            if (r0 == 0) goto L36
            java.lang.String r0 = r0.getAid()
        L17:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L86
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LJ
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L86
            int r1 = r8.LIZLLL
            int r0 = r0.getSearchPosition()
            if (r1 != r0) goto L86
            boolean r0 = com.ss.android.ugc.aweme.base.experiment.SearchSlidesPicPosFix.LIZ()
            if (r0 == 0) goto L38
            boolean r0 = r8.LJI
            if (r0 == 0) goto L38
            return
        L36:
            r0 = r5
            goto L17
        L38:
            java.lang.System.currentTimeMillis()
            int r0 = r8.LIZJ
            r7.LJIIIZ(r0)
            kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r1 = r7.LJIIJJI
            if (r1 == 0) goto L4d
            int r0 = r8.LIZJ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.invoke(r0)
        L4d:
            boolean r0 = com.ss.android.ugc.aweme.base.experiment.SearchExperienceOptForAlbumCardExperiment.LIZIZ()
            r6 = r0 ^ 1
            if (r6 == 0) goto L5c
            java.lang.String r1 = "SearchSlidesPhotoAlbum"
            java.lang.String r0 = "[onVideoEvent] ftExperienceOptForAlbumCardDisable"
            X.C1181120gjT.LIZ(r1, r0)
        L5c:
            boolean r0 = com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan.LIZ()
            if (r0 == 0) goto L89
            com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.ui.SlidesPhotosView r0 = r7.LIZLLL
            if (r0 == 0) goto L87
            android.view.ViewGroup r0 = r0.getContainer()
        L6a:
            android.app.Activity r0 = com.ss.android.ugc.aweme.base.utils.ViewUtils.getActivity(r0)
            boolean r0 = r0 instanceof com.ss.android.ugc.aweme.main.IMainActivity
            if (r0 == 0) goto L89
            com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.ui.SlidesPhotosView r0 = r7.LIZLLL
            if (r0 == 0) goto L79
            r0.stopLoop()
        L79:
            com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.ui.SlidesPhotosView r0 = r7.LIZLLL
            if (r0 == 0) goto L80
            r0.setVideoMute(r4)
        L80:
            java.lang.System.currentTimeMillis()
            r7.LJ()
        L86:
            return
        L87:
            r0 = r5
            goto L6a
        L89:
            java.lang.Boolean r0 = r8.LJ
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto Lb3
            java.lang.Boolean r1 = r8.LJFF
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Lb3
            java.lang.Boolean r0 = r8.LJFF
            if (r0 != 0) goto Lcb
            com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.ui.SlidesPhotosView r0 = r7.LIZLLL
            if (r0 == 0) goto Lad
            boolean r0 = r0.isStoppedByDrag()
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
        Lad:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r2)
            if (r0 == 0) goto Lcb
        Lb3:
            r0 = 1
        Lb4:
            if (r6 != 0) goto Lbc
            if (r0 != 0) goto L80
            boolean r0 = r7.LJIIJ
            if (r0 == 0) goto L80
        Lbc:
            com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.ui.SlidesPhotosView r0 = r7.LIZLLL
            if (r0 == 0) goto Lc3
            r0.startLoop(r4, r4)
        Lc3:
            com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.ui.SlidesPhotosView r0 = r7.LIZLLL
            if (r0 == 0) goto L80
            r0.setIsSelected(r3)
            goto L80
        Lcb:
            r0 = 0
            goto Lb4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchSlidesPhotosAlbum.onVideoEvent(X.0XkH):void");
    }

    public /* synthetic */ SearchSlidesPhotosAlbum(ViewGroup viewGroup, Fragment fragment, int i, int i2, Integer num, PlayMobType playMobType, int i3) {
        this(viewGroup, (i3 & 2) != 0 ? null : fragment, i, i2, (i3 & 16) != 0 ? null : num, (i3 & 32) != 0 ? PlayMobType.NONE : playMobType, (Map<String, ? extends Object>) null);
    }

    public SearchSlidesPhotosAlbum(ViewGroup slidesPhotosContainer, Fragment fragment, int i, int i2, Integer num, PlayMobType playMobType, Map<String, ? extends Object> map) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(slidesPhotosContainer, "slidesPhotosContainer");
        Intrinsics.checkNotNullParameter(playMobType, "playMobType");
        this.LIZ = num;
        this.LIZIZ = playMobType;
        this.LIZJ = map;
        this.LJIIJ = true;
        this.LJIIL = 2500L;
        this.LJIILIIL = 1000L;
        this.LJIILL = true;
        SlidesPhotosConfig.Builder builder = new SlidesPhotosConfig.Builder();
        builder.enterFrom(2);
        builder.photoPlayDuration(2500L);
        builder.scrollAnimationDuration(PhotosService.LIZIZ.getSlidesPhotoScrollAnimationDuration(this.LJ, 1000L));
        builder.width(i);
        builder.height(i2);
        builder.autoPlay(true);
        builder.stopByDrag(false);
        builder.dragEnabled(false);
        builder.pinchEnabled(false);
        builder.showStickerTag(false);
        builder.enableLoopPlay(true);
        builder.enterForceMobSlide(true);
        builder.pageType(num);
        builder.playMobType(playMobType);
        builder.shouldInitSelected(false);
        builder.importantForAccessibility(2);
        builder.customInflater(AFLambdaS482S0000000_21.get$arr$(3));
        builder.btmMobMap(map);
        SlidesPhotosConfig slidesPhotosConfigBuild = builder.build();
        C1661240tDr c1661240tDr = new C1661240tDr();
        c1661240tDr.LIZIZ = fragment;
        Intrinsics.checkNotNullParameter(slidesPhotosConfigBuild, "<set-?>");
        c1661240tDr.LIZJ = slidesPhotosConfigBuild;
        this.LIZLLL = new SlidesPhotosView(slidesPhotosContainer, c1661240tDr);
        EventBusWrapper.register(this);
        if (MemoryLeakLegacyRepairExperiment.LIZ() && fragment != null && (lifecycle = fragment.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0Xkb
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        destroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void destroy() {
                    EventBusWrapper.unregister(this.a);
                }
            });
        }
        SlidesPhotosView slidesPhotosView = this.LIZLLL;
        if (slidesPhotosView != null) {
            slidesPhotosView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Xjt
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    EventBusWrapper.register(this.a);
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View p0) {
                    String aid;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(' ');
                    Aweme aweme = this.a.LJ;
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    sb.append(aid);
                    sb.append(" onViewDetachedFromWindow");
                    StringBuilderCache.release(sb);
                    Aweme aweme2 = this.a.LJ;
                    if (aweme2 != null && aweme2.isAd()) {
                        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.a;
                        searchSlidesPhotosAlbum.LJIIIZ(searchSlidesPhotosAlbum.LJIILLIIL);
                    } else {
                        this.a.LJIIIZ(0);
                    }
                    EventBusWrapper.unregister(this.a);
                }
            });
        }
        SlidesPhotosView slidesPhotosView2 = this.LIZLLL;
        if (slidesPhotosView2 != null) {
            slidesPhotosView2.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0tC6
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i3) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i3, float f, int i4) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i3) {
                    this.a.getClass();
                }
            });
        }
        SlidesPhotosView slidesPhotosView3 = this.LIZLLL;
        if (slidesPhotosView3 != null) {
            slidesPhotosView3.addImageLoadListener(new HorizonImageLoadListener() { // from class: X.0tC2
                @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
                public final void onBlurHashCompleted(C1664360tIt params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                }

                @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
                public final void onStarted(int i3) {
                    String aid;
                    SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.a;
                    if (!searchSlidesPhotosAlbum.LJII) {
                        Aweme aweme = searchSlidesPhotosAlbum.LJ;
                        if (aweme != null) {
                            aid = aweme.getAid();
                        } else {
                            aid = null;
                        }
                        C431801fN.LIZJ(aid, SearchVideoPlayExperienceState.ALBUM_START_LOAD, MapsKt__MapsKt.hashMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "album_display_cost"), TuplesKt.to("card_business_type", UGCMonitor.TYPE_PHOTO), TuplesKt.to("is_lynx_card", "0")));
                    }
                }

                @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
                public final void onFailed(HorizonImageLoadParams params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    if (!this.a.LJII) {
                        String aid = params.getAid();
                        SearchVideoPlayExperienceState searchVideoPlayExperienceState = SearchVideoPlayExperienceState.ALBUM_LOAD_SUCCESS;
                        Pair[] pairArr = new Pair[4];
                        pairArr[0] = TuplesKt.to("first_image_duration", String.valueOf(params.getDuration()));
                        String str = "0";
                        pairArr[1] = TuplesKt.to("image_load_success", "0");
                        String errorMsg = params.getErrorMsg();
                        if (errorMsg == null) {
                            errorMsg = "";
                        }
                        pairArr[2] = TuplesKt.to("image_load_failed_msg", errorMsg);
                        if (params.isCache()) {
                            str = ProfileManager.VERSION;
                        }
                        pairArr[3] = TuplesKt.to("hit_cache", str);
                        C431801fN.LIZJ(aid, searchVideoPlayExperienceState, MapsKt__MapsKt.hashMapOf(pairArr));
                        this.a.LJII = true;
                    }
                }

                @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
                public final void onCompleted(HorizonImageLoadParams params) {
                    Integer numValueOf;
                    List<ImageUrlStruct> list;
                    Intrinsics.checkNotNullParameter(params, "params");
                    SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.a;
                    if (!searchSlidesPhotosAlbum.LJII) {
                        String aid = params.getAid();
                        SearchVideoPlayExperienceState searchVideoPlayExperienceState = SearchVideoPlayExperienceState.ALBUM_LOAD_SUCCESS;
                        Pair[] pairArr = new Pair[4];
                        pairArr[0] = TuplesKt.to("first_image_duration", String.valueOf(params.getDuration()));
                        String str = ProfileManager.VERSION;
                        pairArr[1] = TuplesKt.to("image_load_success", ProfileManager.VERSION);
                        Aweme aweme = searchSlidesPhotosAlbum.LJ;
                        if (aweme != null && (list = aweme.images) != null) {
                            numValueOf = Integer.valueOf(list.size());
                        } else {
                            numValueOf = null;
                        }
                        pairArr[2] = TuplesKt.to("total_image_count", String.valueOf(numValueOf));
                        if (!params.isCache()) {
                            str = "0";
                        }
                        pairArr[3] = TuplesKt.to("hit_cache", str);
                        C431801fN.LIZJ(aid, searchVideoPlayExperienceState, MapsKt__MapsKt.hashMapOf(pairArr));
                        this.a.LJII = true;
                    }
                    SearchSlidesPhotosAlbum searchSlidesPhotosAlbum2 = this.a;
                    if (!searchSlidesPhotosAlbum2.LJIIIIZZ && params.LJ == searchSlidesPhotosAlbum2.LJIIIZ) {
                        searchSlidesPhotosAlbum2.LJIIIIZZ = true;
                        InterfaceC1660120tC3 interfaceC1660120tC3 = searchSlidesPhotosAlbum2.LJIILJJIL;
                        if (interfaceC1660120tC3 != null) {
                            interfaceC1660120tC3.LIZ();
                        }
                    }
                }
            });
        }
    }

    public final void LIZIZ(Aweme aweme, int i, int i2, HashMap<String, String> searchParams, ScaleType scaleType, boolean z, boolean z2, long j, boolean z3, int i3) {
        List<ImageUrlStruct> list;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        System.currentTimeMillis();
        this.LJ = aweme;
        SlidesPhotosConfig.Builder builder = new SlidesPhotosConfig.Builder();
        builder.enterFrom(2);
        builder.photoPlayDuration(this.LJIIL);
        builder.scrollAnimationDuration(PhotosService.LIZIZ.getSlidesPhotoScrollAnimationDuration(this.LJ, this.LJIILIIL));
        builder.progressInterval(j);
        builder.width(i);
        builder.height(i2);
        builder.autoPlay(z3);
        builder.dragEnabled(z);
        boolean z4 = false;
        builder.pinchEnabled(false);
        builder.stopByDrag(z2);
        builder.showStickerTag(false);
        builder.enableLoopPlay(true);
        builder.enterForceMobSlide(true);
        builder.scaleType(scaleType);
        builder.pageType(this.LIZ);
        builder.playMobType(this.LIZIZ);
        builder.btmMobMap(this.LIZJ);
        builder.initPosition(i3);
        SlidesPhotosConfig slidesPhotosConfigBuild = builder.build();
        this.LJIILLIIL = i3;
        Aweme aweme2 = this.LJ;
        if (aweme2 == null || (list = aweme2.images) == null || list.size() <= 1) {
            slidesPhotosConfigBuild.setDragEnabled(false);
        }
        Aweme aweme3 = this.LJ;
        if (aweme3 != null && aweme3.isImageBeat) {
            if (aweme3.isImageBeat) {
                z4 = true;
            }
            slidesPhotosConfigBuild.setUseMusicBeatsDriver(z4);
        }
        slidesPhotosConfigBuild.setPlayerContext(this.LJI);
        SlidesPhotosView slidesPhotosView = this.LIZLLL;
        if (slidesPhotosView != null) {
            slidesPhotosView.setSlidesPhotosConfig(slidesPhotosConfigBuild);
        }
        SlidesPhotosView slidesPhotosView2 = this.LIZLLL;
        if (slidesPhotosView2 != null) {
            slidesPhotosView2.setIsSelected(true);
        }
        SlidesPhotosModel slidesPhotosModel = new SlidesPhotosModel(this.LJ);
        slidesPhotosModel.setSearchParams(searchParams);
        SlidesPhotosView slidesPhotosView3 = this.LIZLLL;
        if (slidesPhotosView3 != null) {
            slidesPhotosView3.bind(slidesPhotosModel);
        }
        System.currentTimeMillis();
    }
}
