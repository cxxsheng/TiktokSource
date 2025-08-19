package com.ss.android.ugc.aweme.search.components.media.normal;

import X.C0G0D;
import X.C0XNL;
import X.C0Y3F;
import X.C0Y3X;
import X.C0YWY;
import X.C2227308hI;
import X.C871270Xzu;
import X.InterfaceC870240XyF;
import X.InterfaceC870590Xyo;
import X.InterfaceC871300Xzx;
import X.InterfaceC871320Xzz;
import Y.ACListenerS58S0100000_21;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.ImageInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.search.components.media.SearchPlayerCore;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.components.monitor.SearchVideoMob;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchSimpleVideoView extends FrameLayout implements InterfaceC871320Xzz {
    public SmartImageView a;
    public ImageView b;
    public ImageView c;
    public ImageView d;
    public FrameLayout e;
    public ViewGroup f;
    public ProgressBar g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f12100m;
    public final List<InterfaceC870590Xyo> n;
    public InterfaceC870240XyF o;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchSimpleVideoView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final SmartImageView getMCoverView() {
        return this.a;
    }

    public final ImageView getMIvLoading() {
        return this.d;
    }

    public final ImageView getMIvPause() {
        return this.c;
    }

    public final ImageView getMIvPlay() {
        return this.b;
    }

    public final FrameLayout getMLayoutPlayStatus() {
        return this.e;
    }

    public boolean getShowProgressBar() {
        return this.l;
    }

    public boolean getAutoPlay() {
        return getMDataProvider().q;
    }

    public Map<String, Object> getLogExtra() {
        return getMDataProvider().u;
    }

    public boolean getMuted() {
        return getMDataProvider().j;
    }

    public boolean getRepeat() {
        return getMDataProvider().i;
    }

    private final SearchTouchActionView getActionView() {
        return (SearchTouchActionView) this.h.getValue();
    }

    private final RotateAnimation getMRotateAnimation() {
        return (RotateAnimation) this.k.getValue();
    }

    private final C0Y3F getMSimpleListenerDelegate() {
        return (C0Y3F) this.f12100m.getValue();
    }

    public Aweme getAweme() {
        return getMCore().getMAweme();
    }

    public final SearchPlayerCore getMCore() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SearchPlayerCore) value;
    }

    public final SearchVideoDataProvider getMDataProvider() {
        return (SearchVideoDataProvider) this.j.getValue();
    }

    public String getObjectFit() {
        if (getMCore().getFitType() == 0) {
            return "fill";
        }
        return "contain";
    }

    public final String getPlayShareId() {
        return getMDataProvider().LIZIZ();
    }

    @Override // X.InterfaceC871320Xzz
    public long getProgress() {
        C0YWY c0ywy = getMDataProvider().g;
        if (c0ywy != null) {
            return c0ywy.LIZLLL();
        }
        return 0L;
    }

    public final void setMCoverView(SmartImageView smartImageView) {
        this.a = smartImageView;
    }

    public final void setMIvLoading(ImageView imageView) {
        this.d = imageView;
    }

    public final void setMIvPause(ImageView imageView) {
        this.c = imageView;
    }

    public final void setMIvPlay(ImageView imageView) {
        this.b = imageView;
    }

    public final void setMLayoutPlayStatus(FrameLayout frameLayout) {
        this.e = frameLayout;
    }

    public void setAutoPlay(boolean z) {
        getMDataProvider().q = z;
    }

    public void setMuted(boolean z) {
        getMDataProvider().LJII(z);
    }

    public void setRepeat(boolean z) {
        getMDataProvider().i = z;
    }

    public final void setAutoPlayComponent(C0Y3X autoPlayComponent) {
        Intrinsics.checkNotNullParameter(autoPlayComponent, "autoPlayComponent");
        autoPlayComponent.LIZ(getMCore());
    }

    public final void setDiggAndDialogData(C871270Xzu c871270Xzu) {
        SearchTouchActionView actionView = getActionView();
        if (actionView != null) {
            if (c871270Xzu != null) {
                c871270Xzu.LJFF = this;
            } else {
                c871270Xzu = null;
            }
            actionView.LIZIZ(c871270Xzu);
        }
    }

    public void setLogExtra(Map<String, ? extends Object> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        SearchVideoDataProvider mDataProvider = getMDataProvider();
        mDataProvider.getClass();
        mDataProvider.u = value;
    }

    public void setProgress(long j) {
        C0YWY c0ywy = getMDataProvider().g;
        if (c0ywy != null) {
            c0ywy.LJIIL(j);
        }
    }

    public void setShowProgressBar(boolean z) {
        int i;
        this.l = z;
        ProgressBar progressBar = this.g;
        if (progressBar != null) {
            if (z) {
                i = 0;
            } else {
                i = 4;
            }
            progressBar.setVisibility(i);
        }
    }

    public final void LIZ(InterfaceC871300Xzx listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        SearchTouchActionView actionView = getActionView();
        if (actionView != null) {
            actionView.LIZ(listener);
        }
    }

    public final void LIZIZ(Function1<? super InterfaceC870590Xyo, Unit> function1) {
        Iterator it = ((ArrayList) this.n).iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }

    public void setObjectFit(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getMCore().setFitType(!Intrinsics.areEqual(value, "fill") ? 1 : 0);
    }

    public final void LIZJ(boolean z) {
        if (z) {
            ImageView imageView = this.d;
            if (imageView != null && imageView.getVisibility() == 0) {
                return;
            }
            ImageView imageView2 = this.d;
            if (imageView2 != null) {
                imageView2.startAnimation(getMRotateAnimation());
            }
            ImageView imageView3 = this.d;
            if (imageView3 == null) {
                return;
            }
            imageView3.setVisibility(0);
            return;
        }
        ImageView imageView4 = this.d;
        if (imageView4 == null || imageView4.getVisibility() != 0) {
            return;
        }
        ImageView imageView5 = this.d;
        if (imageView5 != null) {
            imageView5.clearAnimation();
        }
        ImageView imageView6 = this.d;
        if (imageView6 == null) {
            return;
        }
        imageView6.setVisibility(4);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com7.med.nor.SearchSimpleVideoView", "com_ss_android_ugc_aweme_search_components_media_normal_SearchSimpleVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setAweme(Aweme aweme) {
        UrlModel resetCover;
        Integer numValueOf;
        Float fValueOf;
        getMCore().bind(aweme);
        if (aweme == null) {
            return;
        }
        SmartImageView smartImageView = this.a;
        Video video = aweme.getVideo();
        if (smartImageView != null && !aweme.getSearchRecalled()) {
            smartImageView.setPlaceholderImage(R.drawable.__res_0x7f08423b);
            UrlModel labelThumb = null;
            if (video != null) {
                resetCover = video.getResetCover();
                if (resetCover == null) {
                    resetCover = video.getOriginCover();
                }
            } else {
                resetCover = null;
            }
            if (resetCover != null) {
                Video video2 = aweme.getVideo();
                if (video2 != null) {
                    numValueOf = Integer.valueOf(video2.getHeight());
                } else {
                    numValueOf = null;
                }
                float fLJI = C0G0D.LJI(numValueOf);
                if (aweme.getVideo() != null) {
                    fValueOf = Float.valueOf(r0.getWidth());
                } else {
                    fValueOf = null;
                }
                float fLJFF = fLJI / C0G0D.LJFF(fValueOf);
                if (fLJFF < 1.0f) {
                    ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                    int i = getLayoutParams().width;
                    int i2 = (int) (i * fLJFF);
                    layoutParams.height = i2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
                    FrescoHelper.LIZLLL(smartImageView, resetCover, i, i2, null);
                } else {
                    FrescoHelper.LIZLLL(smartImageView, resetCover, 0, 0, null);
                }
            } else {
                if ((video == null || (labelThumb = video.getCover()) == null) && aweme.getImageInfos() != null) {
                    List<ImageInfo> imageInfos = aweme.getImageInfos();
                    Intrinsics.checkNotNull(imageInfos);
                    if (imageInfos.size() > 1) {
                        List<ImageInfo> imageInfos2 = aweme.getImageInfos();
                        Intrinsics.checkNotNull(imageInfos2);
                        labelThumb = imageInfos2.get(0).getLabelThumb();
                    }
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(labelThumb));
                lightenImageRequestBuilderLoad.callerId("SearchSimpleVideoView");
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
            }
            SmartImageView smartImageView2 = this.a;
            if (smartImageView2 != null) {
                smartImageView2.setVisibility(0);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchSimpleVideoView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        FrameLayout frameLayout = null;
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 925));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 926));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 927));
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(445));
        this.l = true;
        this.f12100m = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 928));
        this.n = new ArrayList();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2f92, this, true);
        this.f = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lk0);
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iv_play);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kf__res_0x7f0a4712);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.naa);
        this.a = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zd_);
        this.g = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.progress_bar);
        getMDataProvider().LIZ(getMSimpleListenerDelegate(), new SearchVideoMob(getMDataProvider()));
        FrameLayout frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.oe4);
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout2, new ACListenerS58S0100000_21(this, 72));
            frameLayout = frameLayout2;
        }
        this.e = frameLayout;
    }
}
