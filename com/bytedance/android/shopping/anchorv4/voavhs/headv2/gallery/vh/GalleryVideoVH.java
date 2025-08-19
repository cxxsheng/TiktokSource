package com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.vh;

import X.AbstractC329380Cov;
import X.AbstractC333320CvH;
import X.C329320Cop;
import X.C329630CpK;
import X.C330730Cr6;
import X.C331160Crn;
import X.C331280Crz;
import X.C332700CuH;
import X.C332720CuJ;
import X.C332820CuT;
import X.C332840CuV;
import X.C338050D6y;
import X.C357840Dtj;
import X.InterfaceC1651506Ry;
import X.InterfaceC329490Cp6;
import X.InterfaceC331340Cs5;
import X.InterfaceC332230CtW;
import X.InterfaceC332860CuX;
import X.InterfaceC332930Cue;
import X.InterfaceC333300CvF;
import X.InterfaceC333500CvZ;
import Y.ACListenerS44S0100000_7;
import Y.ATListenerS617S0100000_7;
import android.app.Activity;
import android.content.Context;
import android.util.SparseBooleanArray;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.host.api.player.PlayListener;
import com.bytedance.android.shopping.anchorv4.containers.GalleryViewerParams;
import com.bytedance.android.shopping.anchorv4.video.base.BasePdVideoView;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryContext;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.GalleryViewModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.gallery.vh.GalleryVideoVH;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.video.VideoButtonLayout;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.video.VideoProgressBar;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.video.VideoProgressTextLayout;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.api.video.ECPlayerOptions;
import com.bytedance.android.ui.base.widget.round.BackgroundDrawable;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionViewHolder;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes53.dex */
public final class GalleryVideoVH extends TransitionViewHolder implements InterfaceC333500CvZ, InterfaceC333300CvF, PlayListener {
    public final View a;
    public final GalleryContext b;
    public final BasePdVideoView c;
    public final View d;
    public final View e;
    public final ECDraweeView f;
    public boolean g;
    public boolean h;
    public final C332720CuJ i;
    public final Lazy j;
    public final C332700CuH k;

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onCallCompleted() {
        PlayListener.DefaultImpls.onCallCompleted(this);
    }

    @Override // X.InterfaceC333300CvF
    public final void onViewDetachedFromWindow() {
        this.c.LJII();
    }

    @Override // X.InterfaceC333300CvF
    public final void LLLZIL() {
        if (this.g) {
            this.c.LJIILIIL();
        }
    }

    @Override // X.InterfaceC333500CvZ
    public final C332840CuV e2() {
        return (C332840CuV) this.j.getValue();
    }

    public final void LIZLLL() {
        GalleryViewModel galleryViewModel;
        this.c.LJIILIIL();
        GalleryContext galleryContext = this.b;
        if (galleryContext != null && (galleryViewModel = galleryContext.LJ) != null) {
            GalleryViewModel.Yk1(galleryViewModel.e, Integer.valueOf(getAdapterPosition()));
        }
    }

    @Override // X.InterfaceC333500CvZ
    public final void LLIIIJ() {
        View view;
        View view2;
        AbstractC333320CvH abstractC333320CvH = (AbstractC333320CvH) this.j.getValue();
        if (abstractC333320CvH != null && (view2 = abstractC333320CvH.LIZ) != null) {
            view2.setAlpha(1.0f);
        }
        AbstractC333320CvH abstractC333320CvH2 = (AbstractC333320CvH) this.j.getValue();
        if (abstractC333320CvH2 != null && (view = abstractC333320CvH2.LIZ) != null) {
            view.setVisibility(0);
        }
    }

    @Override // X.InterfaceC333300CvF
    public final void r0() {
        GalleryContext galleryContext;
        C331280Crz c331280Crz;
        if (this.c.LJI() && (galleryContext = this.b) != null && (c331280Crz = galleryContext.LJFF) != null) {
            c331280Crz.LJ(getAdapterPosition(), this.c.LJ(), false);
        }
        this.c.LJIIIZ(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC333300CvF
    public final void P() {
        Activity activity;
        this.g = this.c.LJI();
        GalleryContext galleryContext = this.b;
        if (galleryContext != null) {
            Context context = galleryContext.LIZJ;
            if ((context instanceof Activity) && (activity = (Activity) context) != null && activity.isFinishing()) {
                int adapterPosition = getAdapterPosition();
                Integer num = (Integer) this.b.LJ.d.getValue();
                if (num != null && adapterPosition == num.intValue()) {
                    if (this.c.getSharePlayer() == null) {
                        this.b.LJIIJ.LIZIZ = new C330730Cr6(this.g, this.c.getCurrentPosition(), this.c.LJFF());
                    } else {
                        return;
                    }
                }
            }
        }
        this.c.LJII();
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onBuffering(boolean z) {
        PlayListener.DefaultImpls.onBuffering(this, z);
    }

    @Override // X.InterfaceC333300CvF
    public final void onPageSelected(int i) {
        i2(i);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayCompletedFirstTime(String str) {
        PlayListener.DefaultImpls.onPlayCompletedFirstTime(this, str);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayPrepare(String str) {
        PlayListener.DefaultImpls.onPlayPrepare(this, str);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onRenderFirstFrame(String str) {
        onResumePlay(str);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayProgressChange(float f) {
        VideoProgressBar videoProgressBar = this.i.LJI;
        videoProgressBar.getClass();
        videoProgressBar.c = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(f / 100, 1.0f), 0.0f);
        videoProgressBar.invalidate();
    }

    public final void i2(int i) {
        AnchorV4VM anchorV4VM;
        C329320Cop c329320CopTl1;
        if (getAdapterPosition() == i) {
            GalleryContext galleryContext = this.b;
            if (galleryContext != null && galleryContext.LIZ()) {
                InterfaceC332230CtW interfaceC332230CtW = this.b.LJI;
                if (interfaceC332230CtW != null && (anchorV4VM = interfaceC332230CtW.getAnchorV4VM()) != null && (c329320CopTl1 = anchorV4VM.tl1()) != null && c329320CopTl1.LJIIJ) {
                    LIZLLL();
                    return;
                }
                return;
            }
            LIZLLL();
            return;
        }
        this.c.LJII();
    }

    public final void h2(boolean z) {
        InterfaceC332230CtW interfaceC332230CtW;
        AnchorV4VM anchorV4VM;
        C329320Cop c329320CopTl1;
        C331280Crz c331280Crz;
        String str;
        if (z) {
            this.h = true;
            LIZLLL();
        } else {
            this.c.LJII();
            GalleryContext galleryContext = this.b;
            if (galleryContext != null && galleryContext.LIZ() && (interfaceC332230CtW = this.b.LJI) != null && (anchorV4VM = interfaceC332230CtW.getAnchorV4VM()) != null && (c329320CopTl1 = anchorV4VM.tl1()) != null) {
                c329320CopTl1.LJIIJ = false;
            }
        }
        GalleryContext galleryContext2 = this.b;
        if (galleryContext2 != null && (c331280Crz = galleryContext2.LJFF) != null) {
            Map<String, Object> mapLIZJ = c331280Crz.LIZJ(getAdapterPosition());
            if (z) {
                str = "play";
            } else {
                str = "pause";
            }
            mapLIZJ.put("click_type", str);
            C331280Crz.LIZLLL(c331280Crz, "pd_video_pause_click", mapLIZJ, null, null, 60);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void j2(boolean z) {
        boolean zAreEqual;
        MutableLiveData mutableLiveData;
        GalleryContext galleryContext = this.b;
        if (galleryContext != null) {
            GalleryViewModel galleryViewModel = galleryContext.LJ;
            if (galleryViewModel != null && (mutableLiveData = galleryViewModel.a) != null) {
                zAreEqual = Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            float fIntValue = 0.0f;
            if (zAreEqual) {
                Integer num = (Integer) galleryContext.LJ.c.getValue();
                if (num != null) {
                    fIntValue = num.intValue();
                }
                fIntValue = -fIntValue;
            }
            if (z) {
                this.e.animate().translationY(fIntValue).setDuration(300L).start();
            } else {
                this.e.animate().cancel();
                this.e.setTranslationY(fIntValue);
            }
        }
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayCompleted(String str) {
        C331280Crz c331280Crz;
        InterfaceC329490Cp6 interfaceC329490Cp6;
        C332720CuJ c332720CuJ = this.i;
        c332720CuJ.LJII.setPlayState(c332720CuJ.LIZIZ.LJI());
        c332720CuJ.LJI.LIZJ(0.0f);
        VideoProgressTextLayout videoProgressText = c332720CuJ.LJIIIIZZ;
        Intrinsics.checkNotNullExpressionValue(videoProgressText, "videoProgressText");
        videoProgressText.setVisibility(8);
        C332700CuH c332700CuH = this.k;
        if (c332700CuH != null && (interfaceC329490Cp6 = c332700CuH.LIZIZ) != null) {
            interfaceC329490Cp6.LJFF(c332700CuH, true, true);
        }
        GalleryContext galleryContext = this.b;
        if (galleryContext != null && (c331280Crz = galleryContext.LJFF) != null) {
            c331280Crz.LJ(getAdapterPosition(), this.c.LJ(), true);
        }
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onResumePlay(String str) {
        C331280Crz c331280Crz;
        String str2;
        String string;
        InterfaceC332230CtW interfaceC332230CtW;
        AnchorV4VM anchorV4VM;
        C329320Cop c329320CopTl1;
        InterfaceC329490Cp6 interfaceC329490Cp6;
        C332720CuJ c332720CuJ = this.i;
        c332720CuJ.LJII.setPlayState(c332720CuJ.LIZIZ.LJI());
        C332700CuH c332700CuH = this.k;
        if (c332700CuH != null && (interfaceC329490Cp6 = c332700CuH.LIZIZ) != null) {
            interfaceC329490Cp6.LIZ(c332700CuH, true, true);
        }
        GalleryContext galleryContext = this.b;
        if (galleryContext != null && (interfaceC332230CtW = galleryContext.LJI) != null && (anchorV4VM = interfaceC332230CtW.getAnchorV4VM()) != null && (c329320CopTl1 = anchorV4VM.tl1()) != null) {
            c329320CopTl1.LJIIJ = true;
        }
        GalleryContext galleryContext2 = this.b;
        if (galleryContext2 != null && (c331280Crz = galleryContext2.LJFF) != null) {
            int adapterPosition = getAdapterPosition();
            boolean z = !this.h;
            Map<String, Object> mapLIZJ = c331280Crz.LIZJ(adapterPosition);
            if (z) {
                str2 = "auto";
            } else {
                str2 = "click_button";
            }
            mapLIZJ.put("entrance_method", str2);
            Object obj = mapLIZJ.get("video_id");
            if (obj != null) {
                string = obj.toString();
            } else {
                string = null;
            }
            int i = 1 ^ (CollectionsKt___CollectionsKt.contains(c331280Crz.LIZJ, string) ? 1 : 0);
            if (string != null) {
                c331280Crz.LIZJ.add(string);
            }
            mapLIZJ.put("is_first", Integer.valueOf(i));
            C331280Crz.LIZLLL(c331280Crz, "pd_video_play", mapLIZJ, null, null, 60);
        }
        ECDraweeView ivCover = this.f;
        Intrinsics.checkNotNullExpressionValue(ivCover, "ivCover");
        ivCover.setVisibility(8);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPlayFailed(String str, String str2) {
        PlayListener.DefaultImpls.onPlayFailed(this, str, str2);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onRetryOnError(String str, String str2) {
        PlayListener.DefaultImpls.onRetryOnError(this, str, str2);
    }

    @Override // com.bytedance.android.ec.host.api.player.PlayListener
    public final void onPausePlay(String str, boolean z) {
        C331280Crz c331280Crz;
        InterfaceC329490Cp6 interfaceC329490Cp6;
        C332720CuJ c332720CuJ = this.i;
        c332720CuJ.LJII.setPlayState(c332720CuJ.LIZIZ.LJI());
        C332700CuH c332700CuH = this.k;
        if (c332700CuH != null && (interfaceC329490Cp6 = c332700CuH.LIZIZ) != null) {
            interfaceC329490Cp6.LJFF(c332700CuH, true, true);
        }
        GalleryContext galleryContext = this.b;
        if (galleryContext != null && (c331280Crz = galleryContext.LJFF) != null) {
            c331280Crz.LJ(getAdapterPosition(), this.c.LJ(), false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v61, types: [X.0CuH] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0CuI] */
    public GalleryVideoVH(View itemView, GalleryContext galleryContext) {
        C332700CuH c332700CuH;
        boolean z;
        Context context;
        InterfaceC332230CtW interfaceC332230CtW;
        AnchorV4VM anchorV4VM;
        final C329320Cop c329320CopTl1;
        final String str;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
        this.b = galleryContext;
        BasePdVideoView videoView = (BasePdVideoView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zd1);
        this.c = videoView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ojq);
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View layoutControl = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ojp);
        this.e = layoutControl;
        this.f = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ki0);
        Intrinsics.checkNotNullExpressionValue(layoutControl, "layoutControl");
        Intrinsics.checkNotNullExpressionValue(videoView, "videoView");
        final C332720CuJ c332720CuJ = new C332720CuJ(layoutControl, videoView, galleryContext, new InterfaceC332860CuX() { // from class: X.0CuI
            @Override // X.InterfaceC332860CuX
            public final void LIZ() {
                this.LIZ.h2(!r1.c.LJI());
            }

            @Override // X.InterfaceC332860CuX
            public final void LIZIZ() {
                C331280Crz c331280Crz;
                String str2;
                GalleryViewModel galleryViewModel;
                boolean z2 = !this.LIZ.c.LJFF();
                this.LIZ.c.setMuteState(z2);
                GalleryContext galleryContext2 = this.LIZ.b;
                if (galleryContext2 != null && (galleryViewModel = galleryContext2.LJ) != null) {
                    galleryViewModel.j = Boolean.valueOf(z2);
                }
                C332700CuH c332700CuH2 = this.LIZ.k;
                if (c332700CuH2 != null) {
                    c332700CuH2.LJIIJ(z2, true);
                }
                GalleryVideoVH galleryVideoVH = this.LIZ;
                GalleryContext galleryContext3 = galleryVideoVH.b;
                if (galleryContext3 != null && (c331280Crz = galleryContext3.LJFF) != null) {
                    Map<String, Object> mapLIZJ = c331280Crz.LIZJ(galleryVideoVH.getAdapterPosition());
                    if (z2) {
                        str2 = "close";
                    } else {
                        str2 = "open";
                    }
                    mapLIZJ.put("click_type", str2);
                    C331280Crz.LIZLLL(c331280Crz, "pd_sound_icon_click", mapLIZJ, null, null, 60);
                }
            }
        });
        this.i = c332720CuJ;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 468));
        if (galleryContext != null && (interfaceC332230CtW = galleryContext.LJI) != null && (anchorV4VM = interfaceC332230CtW.getAnchorV4VM()) != null && (c329320CopTl1 = anchorV4VM.tl1()) != null) {
            if (galleryContext.LIZ()) {
                str = "head_video";
            } else {
                str = "gallery";
            }
            c332700CuH = new AbstractC329380Cov(str, c329320CopTl1, this) { // from class: X.0CuH
                public final /* synthetic */ String LJII;
                public final /* synthetic */ GalleryVideoVH LJIIIIZZ;

                @Override // X.InterfaceC329310Coo
                public final boolean LIZIZ() {
                    return this.LJIIIIZZ.c.LJFF();
                }

                @Override // X.InterfaceC329310Coo
                public final Object getPlayer() {
                    return this.LJIIIIZZ.c.getPlayer();
                }

                @Override // X.InterfaceC329310Coo
                public final boolean isPlaying() {
                    return this.LJIIIIZZ.c.LJI();
                }

                @Override // X.AbstractC329380Cov, X.InterfaceC329310Coo
                public final boolean LJFF(boolean z2) {
                    if (z2 != this.LJIIIIZZ.c.LJFF()) {
                        this.LJIIIIZZ.c.setMuteState(z2);
                        C332720CuJ c332720CuJ2 = this.LJIIIIZZ.i;
                        c332720CuJ2.LJII.setAudioState(c332720CuJ2.LIZIZ.LJFF());
                        return true;
                    }
                    return true;
                }

                @Override // X.AbstractC329380Cov
                public final void LJIIJ(boolean z2, boolean z3) {
                    super.LJIIJ(z2, z3);
                    if (z3 && Intrinsics.areEqual(this.LJII, "head_video")) {
                        this.LJIIIIZZ.b.LJI.LJII(z2);
                    }
                }

                @Override // X.AbstractC329380Cov, X.InterfaceC329310Coo
                public final Boolean LJII(Boolean bool, boolean z2) {
                    if (Intrinsics.areEqual(this.LJII, "head_video")) {
                        return Boolean.valueOf(this.LJIIIIZZ.b.LJI.LJFF(bool, z2));
                    }
                    Boolean bool2 = this.LJIIIIZZ.b.LJ.j;
                    if (bool2 != null) {
                        z2 = bool2.booleanValue();
                    }
                    return Boolean.valueOf(z2);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(str, c329320CopTl1, null, true, 12);
                    this.LJII = str;
                    this.LJIIIIZZ = this;
                }
            };
        } else {
            c332700CuH = null;
        }
        this.k = c332700CuH;
        if (galleryContext != null && (context = galleryContext.LIZJ) != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ATListenerS617S0100000_7(new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: X.0CuM
                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public final boolean onSingleTapUp(MotionEvent e) {
                    boolean zAreEqual;
                    GalleryViewModel galleryViewModel;
                    MutableLiveData mutableLiveData;
                    Intrinsics.checkNotNullParameter(e, "e");
                    GalleryContext galleryContext2 = this.a.b;
                    if (galleryContext2 != null && (galleryViewModel = galleryContext2.LJ) != null && (mutableLiveData = galleryViewModel.a) != null) {
                        zAreEqual = Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE);
                    } else {
                        zAreEqual = false;
                    }
                    if (zAreEqual) {
                        GalleryViewModel.Yk1(this.a.b.LJ.a, Boolean.FALSE);
                        return true;
                    }
                    this.a.h2(!r1.c.LJI());
                    return true;
                }
            }), 6));
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c332720CuJ.LIZ, new ATListenerS617S0100000_7(c332720CuJ, 5));
        GalleryContext galleryContext2 = c332720CuJ.LIZJ;
        if (galleryContext2 != null && C331160Crn.LIZ && ((List) galleryContext2.LJIIJJI.getValue()).size() > 1) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            View moreVideoHandleWrapper = c332720CuJ.LJFF;
            Intrinsics.checkNotNullExpressionValue(moreVideoHandleWrapper, "moreVideoHandleWrapper");
            moreVideoHandleWrapper.setVisibility(8);
        } else {
            View moreVideoHandleWrapper2 = c332720CuJ.LJFF;
            Intrinsics.checkNotNullExpressionValue(moreVideoHandleWrapper2, "moreVideoHandleWrapper");
            moreVideoHandleWrapper2.setVisibility(0);
            View view = c332720CuJ.LJFF;
            Context context2 = c332720CuJ.LIZ.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            BackgroundDrawable backgroundDrawable = new BackgroundDrawable(context2, null, false);
            backgroundDrawable.setBgColor(1461065763);
            backgroundDrawable.setCornerRadius(C357840Dtj.LIZ(11));
            backgroundDrawable.setStrokeWidth(C357840Dtj.LIZ(Double.valueOf(0.5d)));
            backgroundDrawable.setStrokeColor(536870911);
            backgroundDrawable.invalidate();
            view.setBackground(backgroundDrawable);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c332720CuJ.LJFF, new ACListenerS44S0100000_7(c332720CuJ, 21));
            GalleryContext galleryContext3 = c332720CuJ.LIZJ;
            galleryContext3.LJ.a.observe(galleryContext3.LIZLLL, new C338050D6y(new ALambdaS891S0100000_7(c332720CuJ, 253)));
            c332720CuJ.LIZIZ();
            C331280Crz c331280Crz = c332720CuJ.LIZJ.LJFF;
            boolean zLIZ = c332720CuJ.LIZ();
            c331280Crz.getClass();
            C331280Crz.LIZLLL(c331280Crz, "pdp_module_show", MapsKt__MapsKt.hashMapOf(TuplesKt.to("is_show", Integer.valueOf(zLIZ ? 1 : 0))), "more_video_button_show", "a1.b34986.c503191.d90177", 4);
        }
        VideoProgressBar videoProgressBar = c332720CuJ.LJI;
        InterfaceC332930Cue interfaceC332930Cue = new InterfaceC332930Cue() { // from class: X.0CuL
            @Override // X.InterfaceC332930Cue
            public final void LIZIZ() {
                C332720CuJ c332720CuJ2 = c332720CuJ;
                VideoProgressTextLayout videoProgressText = c332720CuJ2.LJIIIIZZ;
                Intrinsics.checkNotNullExpressionValue(videoProgressText, "videoProgressText");
                videoProgressText.setVisibility(8);
                VideoButtonLayout videoButton = c332720CuJ2.LJII;
                Intrinsics.checkNotNullExpressionValue(videoButton, "videoButton");
                C337470D4s.LJIIIZ(videoButton);
            }

            @Override // X.InterfaceC332930Cue
            public final void LIZ() {
                C332720CuJ c332720CuJ2 = c332720CuJ;
                c332720CuJ2.LJIIJ.run();
                VideoProgressTextLayout videoProgressText = c332720CuJ2.LJIIIIZZ;
                Intrinsics.checkNotNullExpressionValue(videoProgressText, "videoProgressText");
                videoProgressText.setVisibility(0);
                float dragProgress = c332720CuJ2.LJI.getDragProgress();
                VideoProgressTextLayout videoProgressTextLayout = c332720CuJ2.LJIIIIZZ;
                int i = c332720CuJ2.LJIIIZ;
                videoProgressTextLayout.a.setText(VideoProgressTextLayout.LIZ((int) (dragProgress * i)));
                videoProgressTextLayout.b.setText(VideoProgressTextLayout.LIZ(i));
            }

            @Override // X.InterfaceC332930Cue
            public final void LIZJ(float f) {
                c332720CuJ.LIZIZ.LJIIL(f);
            }

            @Override // X.InterfaceC332930Cue
            public final void LJ(float f) {
                c332720CuJ.LJIIIIZZ.setAlpha(f);
            }

            @Override // X.InterfaceC332930Cue
            public final void LIZLLL(float f) {
                C332720CuJ c332720CuJ2 = c332720CuJ;
                VideoProgressTextLayout videoProgressTextLayout = c332720CuJ2.LJIIIIZZ;
                int i = c332720CuJ2.LJIIIZ;
                videoProgressTextLayout.a.setText(VideoProgressTextLayout.LIZ((int) (f * i)));
                videoProgressTextLayout.b.setText(VideoProgressTextLayout.LIZ(i));
            }
        };
        videoProgressBar.getClass();
        videoProgressBar.j = interfaceC332930Cue;
        videoProgressBar.k = true;
        c332720CuJ.LJII.setCallback(new InterfaceC1651506Ry() { // from class: X.0CuO
            @Override // X.InterfaceC1651506Ry
            public final void LIZ() {
                VideoButtonLayout videoButtonLayout = c332720CuJ.LJII;
                Intrinsics.checkNotNullExpressionValue(videoButtonLayout, "access$getVideoButton$p(...)");
                if (videoButtonLayout.getVisibility() == 0) {
                    c332720CuJ.LIZLLL.LIZ();
                }
            }

            @Override // X.InterfaceC1651506Ry
            public final void LIZIZ() {
                VideoButtonLayout videoButtonLayout = c332720CuJ.LJII;
                Intrinsics.checkNotNullExpressionValue(videoButtonLayout, "access$getVideoButton$p(...)");
                if (videoButtonLayout.getVisibility() == 0) {
                    c332720CuJ.LIZLLL.LIZIZ();
                    C332720CuJ c332720CuJ2 = c332720CuJ;
                    c332720CuJ2.LJII.setAudioState(c332720CuJ2.LIZIZ.LJFF());
                }
            }
        });
        AVScene avScene = AVScene.CONTENT_PRODUCT_DETAIL_GALLERY;
        videoView.getClass();
        Intrinsics.checkNotNullParameter(avScene, "avScene");
        videoView.a = avScene;
        videoView.b = false;
        if (galleryContext != null) {
            galleryContext.LJ.c.observe(galleryContext.LIZLLL, new C338050D6y(new ALambdaS891S0100000_7(this, 254)));
            galleryContext.LJ.a.observe(galleryContext.LIZLLL, new C338050D6y(new ALambdaS891S0100000_7(this, 255)));
            galleryContext.LJ.b.observe(galleryContext.LIZLLL, new C338050D6y(new ALambdaS891S0100000_7(this, 256)));
        }
        itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0CuA
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                C332700CuH c332700CuH2 = this.a.k;
                if (c332700CuH2 != null) {
                    c332700CuH2.LIZIZ.LIZIZ(c332700CuH2);
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                C332700CuH c332700CuH2 = this.a.k;
                if (c332700CuH2 != null) {
                    c332700CuH2.LIZIZ.LJI(c332700CuH2);
                }
            }
        });
    }

    @Override // X.InterfaceC333300CvF
    public final void a2(int i, InterfaceC331340Cs5 interfaceC331340Cs5) {
        GalleryViewModel galleryViewModel;
        C329630CpK playInfo;
        boolean z;
        Integer numLIZIZ;
        C332820CuT c332820CuT;
        SparseBooleanArray sparseBooleanArray;
        C332820CuT c332820CuT2;
        SparseBooleanArray sparseBooleanArray2;
        InterfaceC329490Cp6 interfaceC329490Cp6;
        if (interfaceC331340Cs5 != null && (playInfo = interfaceC331340Cs5.getPlayInfo()) != null) {
            this.c.LIZLLL(playInfo, new ECPlayerOptions(false, false, 0, 0, 0, false, false, false, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME, null), interfaceC331340Cs5.LIZ());
            BasePdVideoView basePdVideoView = this.c;
            C332700CuH c332700CuH = this.k;
            if (c332700CuH != null && (interfaceC329490Cp6 = c332700CuH.LIZIZ) != null && interfaceC329490Cp6.LIZJ(c332700CuH)) {
                z = true;
            } else {
                z = false;
            }
            basePdVideoView.setMuteState(z);
            GalleryContext galleryContext = this.b;
            if (galleryContext == null || (c332820CuT2 = galleryContext.LJIIJ) == null || (sparseBooleanArray2 = c332820CuT2.LIZ) == null || !sparseBooleanArray2.get(i)) {
                GalleryContext galleryContext2 = this.b;
                if (galleryContext2 != null && (c332820CuT = galleryContext2.LJIIJ) != null && (sparseBooleanArray = c332820CuT.LIZ) != null) {
                    sparseBooleanArray.put(i, true);
                }
                if (this.c.getSharePlayer() == null && (numLIZIZ = interfaceC331340Cs5.LIZIZ()) != null) {
                    int iIntValue = numLIZIZ.intValue();
                    if (playInfo.LIZ() > 0) {
                        this.c.LJIIL(iIntValue / playInfo.LIZ());
                    }
                }
            }
            C332720CuJ c332720CuJ = this.i;
            c332720CuJ.LJIIIZ = (int) (playInfo.LIZ() / 1000);
            c332720CuJ.LJII.setAudioState(c332720CuJ.LIZIZ.LJFF());
            c332720CuJ.LJII.setPlayState(c332720CuJ.LIZIZ.LJI());
            c332720CuJ.LIZIZ();
            GenericDraweeHierarchy hierarchy = this.f.getHierarchy();
            if (hierarchy != null) {
                hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
            }
            ECFrescoHelper.bindImage(this.f, playInfo.LJFF());
            if (!this.c.LJI() && this.c.getCurrentPosition() <= 0) {
                ECDraweeView ivCover = this.f;
                Intrinsics.checkNotNullExpressionValue(ivCover, "ivCover");
                ivCover.setVisibility(0);
            } else {
                ECDraweeView ivCover2 = this.f;
                Intrinsics.checkNotNullExpressionValue(ivCover2, "ivCover");
                ivCover2.setVisibility(8);
            }
        }
        this.c.LJIIJ(this);
        this.c.LIZJ(this);
        j2(false);
        GalleryContext galleryContext3 = this.b;
        if (galleryContext3 != null && (galleryViewModel = galleryContext3.LJ) != null && galleryViewModel.k) {
            galleryContext3.LJ.k = false;
            GalleryViewerParams galleryViewerParams = galleryContext3.LJIIIIZZ;
            if (galleryViewerParams != null && galleryViewerParams.getGalleryIndex() == i) {
                i2(i);
            }
        }
    }
}
