package com.ss.android.ugc.aweme.familiar.friends_story.card.quick.slides;

import X.AbstractC1078480e3v;
import X.C1078470e3u;
import X.C1660050tBw;
import X.C1665720tL5;
import X.C1665740tL7;
import X.C1668510tPa;
import X.C1677760teV;
import X.C21629519e6;
import X.C861580XkH;
import X.C987003mj;
import X.InterfaceC1660710tD0;
import X.InterfaceC20181013r3;
import X.InterfaceC972203kL;
import X.InterfaceC987503mo;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.base.IPlayController;
import com.bytedance.android.horizon.base.model.HorizonScaleType;
import com.bytedance.android.horizon.progress.IHorizonProgressEnable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.familiar.friends_story.card.quick.slides.Story2SlidesPlayerPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.horizon.api.IPlayerContext;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.horizon.model.MusicProgressParams;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class Story2SlidesPlayerPresenter extends AbstractC1078480e3v implements InterfaceC1660710tD0 {
    public FrameLayout n;
    public View o;
    public C1660050tBw p;
    public C1665740tL7 q;
    public C1668510tPa r;
    public C861580XkH s;

    /* renamed from: t, reason: collision with root package name */
    public final C1665720tL5 f9739t = new InterfaceC20181013r3() { // from class: X.0tL5
        @Override // X.InterfaceC20181013r3
        public final void LLILZIL() {
        }

        @Override // X.InterfaceC20181013r3
        public final void onBufferedPercent(String str, long j, int i) {
        }

        @Override // X.InterfaceC20181013r3
        public final void onBufferedTimeMs(String str, long j) {
        }

        @Override // X.InterfaceC20181013r3
        public final void onBuffering(String str, boolean z) {
        }

        @Override // X.InterfaceC20181013r3
        public final void onCompleteLoaded(String str, boolean z) {
        }

        @Override // X.InterfaceC20181013r3
        public final void onDecoderBuffering(String str, boolean z) {
        }

        @Override // X.InterfaceC20181013r3
        public final void onPlayCompleted(String str) {
        }

        @Override // X.InterfaceC20181013r3
        public final void onPlayCompleted(String str, int i) {
        }

        @Override // X.InterfaceC20181013r3
        public final void onPlayFailed(String str, MediaError mediaError) {
        }

        @Override // X.InterfaceC20181013r3
        public final void onPlayPause(String str) {
        }

        @Override // X.InterfaceC20181013r3
        public final void onPlayPrepare(String str) {
        }

        @Override // X.InterfaceC20181013r3
        public final void onPlayProgressChange(String str, long j, long j2) {
        }

        @Override // X.InterfaceC20181013r3
        public final void onPlayRelease(String str) {
        }

        @Override // X.InterfaceC20181013r3
        public final void onPlayStop(String str) {
        }

        @Override // X.InterfaceC20181013r3
        public final void onPlayStop(String str, JSONObject jSONObject) {
        }

        @Override // X.InterfaceC20181013r3
        public final void onPreRenderReady(String str) {
        }

        @Override // X.InterfaceC20181013r3
        public final void onPreparePlay(String str) {
        }

        @Override // X.InterfaceC20181013r3
        public final void onRetryOnError(String str, MediaError mediaError) {
        }

        @Override // X.InterfaceC20181013r3
        public final void onSeekEnd(String str, boolean z) {
        }

        @Override // X.InterfaceC20181013r3
        public final void onSeekStart(String str, int i, float f) {
        }

        @Override // X.InterfaceC20181013r3
        public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        }

        @Override // X.InterfaceC20181013r3
        public final void onPausePlay(String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPausePlay sourceId = ");
            sb.append(str);
            sb.append(", curPlayAid = ");
            sb.append(this.a.Z());
            sb.append(", position = ");
            sb.append(this.a.g.LIZ());
            StringBuilderCache.release(sb);
            Story2SlidesPlayerPresenter story2SlidesPlayerPresenter = this.a;
            C1665740tL7 c1665740tL7 = story2SlidesPlayerPresenter.q;
            if (c1665740tL7 != null) {
                c1665740tL7.g.setValue(new Pair<>(str, story2SlidesPlayerPresenter.Z()));
            }
        }

        @Override // X.InterfaceC20181013r3
        public final void onPlayCompletedFirstTime(String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPlayCompletedFirstTime sourceId = ");
            sb.append(str);
            sb.append(", curPlayAid = ");
            sb.append(this.a.Z());
            sb.append(", position = ");
            sb.append(this.a.g.LIZ());
            StringBuilderCache.release(sb);
            Story2SlidesPlayerPresenter story2SlidesPlayerPresenter = this.a;
            C1665740tL7 c1665740tL7 = story2SlidesPlayerPresenter.q;
            if (c1665740tL7 != null) {
                c1665740tL7.j.setValue(new Pair<>(str, story2SlidesPlayerPresenter.Z()));
            }
        }

        @Override // X.InterfaceC20181013r3
        public final void onPlaying(String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPlaying sourceId = ");
            sb.append(str);
            sb.append(", curPlayAid = ");
            sb.append(this.a.Z());
            sb.append(", position = ");
            sb.append(this.a.g.LIZ());
            StringBuilderCache.release(sb);
            Story2SlidesPlayerPresenter story2SlidesPlayerPresenter = this.a;
            C1665740tL7 c1665740tL7 = story2SlidesPlayerPresenter.q;
            if (c1665740tL7 != null) {
                c1665740tL7.i.setValue(new Pair<>(str, story2SlidesPlayerPresenter.Z()));
            }
        }

        @Override // X.InterfaceC20181013r3
        public final void onResumePlay(String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onResumePlay sourceId = ");
            sb.append(str);
            sb.append(", curPlayAid = ");
            sb.append(this.a.Z());
            sb.append(", position = ");
            sb.append(this.a.g.LIZ());
            StringBuilderCache.release(sb);
            Story2SlidesPlayerPresenter story2SlidesPlayerPresenter = this.a;
            C1665740tL7 c1665740tL7 = story2SlidesPlayerPresenter.q;
            if (c1665740tL7 != null) {
                c1665740tL7.h.setValue(new Pair<>(str, story2SlidesPlayerPresenter.Z()));
            }
        }

        @Override // X.InterfaceC20181013r3
        public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRenderFirstFrame sourceId = ");
            sb.append(str);
            sb.append(", curPlayAid = ");
            sb.append(this.a.Z());
            sb.append(", position = ");
            sb.append(this.a.g.LIZ());
            StringBuilderCache.release(sb);
            Story2SlidesPlayerPresenter story2SlidesPlayerPresenter = this.a;
            C1665740tL7 c1665740tL7 = story2SlidesPlayerPresenter.q;
            if (c1665740tL7 != null) {
                c1665740tL7.a.setValue(new Pair<>(str, story2SlidesPlayerPresenter.Z()));
            }
        }

        @Override // X.InterfaceC20181013r3
        public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
            C1036660cyT.onPlayerInternalEvent(this, str, i, jSONObject);
        }

        @Override // X.InterfaceC20181013r3
        public final void onVideoSizeChanged(String str, int i, int i2) {
            C1665740tL7 c1665740tL7 = this.a.q;
            if (c1665740tL7 != null) {
                c1665740tL7.b.setValue(new Pair<>(Integer.valueOf(i), Integer.valueOf(i2)));
            }
        }
    };

    @Override // X.AbstractC1078480e3v
    public final boolean W() {
        return true;
    }

    public final String Z() {
        CommonHorizonView commonHorizonView;
        CommonHorizonStruct currentStruct;
        Aweme aweme;
        C1660050tBw c1660050tBw = this.p;
        if (c1660050tBw != null && (commonHorizonView = c1660050tBw.LIZIZ) != null && (currentStruct = commonHorizonView.getCurrentStruct()) != null && (aweme = currentStruct.getAweme()) != null) {
            return aweme.getAid();
        }
        return null;
    }

    @Override // X.AbstractC1078480e3v
    public final void unBind() {
        C1665720tL5 c1665720tL5;
        CommonHorizonView commonHorizonView;
        C1660050tBw c1660050tBw = this.p;
        if (c1660050tBw != null && (c1665720tL5 = this.f9739t) != null && (commonHorizonView = c1660050tBw.LIZIZ) != null) {
            commonHorizonView.removeIPlayListener(c1665720tL5);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playerPresenter, unbind and position = ");
        sb.append(this.g.LIZ());
        StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void X() {
        Integer num;
        int iIntValue;
        MutableLiveData mutableLiveDataU80;
        CommonHorizonView commonHorizonView;
        Integer numValueOf;
        MutableLiveData mutableLiveData;
        C1665740tL7 c1665740tL7 = this.q;
        Object value = null;
        if (c1665740tL7 != null && (mutableLiveData = c1665740tL7.f3601m) != null) {
            num = (Integer) mutableLiveData.getValue();
        } else {
            num = null;
        }
        C1660050tBw c1660050tBw = this.p;
        if (c1660050tBw != null && (commonHorizonView = c1660050tBw.LIZIZ) != null && (numValueOf = Integer.valueOf(commonHorizonView.getClipCount())) != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = -1;
        }
        InterfaceC987503mo interfaceC987503mo = this.k;
        if (interfaceC987503mo != null && (mutableLiveDataU80 = interfaceC987503mo.u80()) != null) {
            value = mutableLiveDataU80.getValue();
        }
        if (Intrinsics.areEqual(value, Boolean.FALSE)) {
            return;
        }
        int i = iIntValue - 1;
        if (num != null && num.intValue() == i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("story2_slides_pre: calPlayLastPosition select position = ");
            sb.append(num);
            C1677760teV.LIZ(StringBuilderCache.release(sb));
            C1665740tL7 c1665740tL72 = this.q;
            if (c1665740tL72 != null) {
                c1665740tL72.f.setValue(Integer.valueOf(num.intValue()));
            }
        }
    }

    @Override // X.InterfaceC1660710tD0
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        View view = this.o;
        if (view != null) {
            return view.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // X.AbstractC1078480e3v
    public final void V(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.V(fragment);
        this.q = (C1665740tL7) ViewModelProviders.of(fragment).get(C1665740tL7.class);
        this.r = (C1668510tPa) ViewModelProviders.of(fragment).get(C1668510tPa.class);
    }

    @Override // X.AbstractC1078480e3v
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), R.id.p23);
        this.n = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.yk4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean Y(String str) {
        boolean zBooleanValue;
        String aid;
        MutableLiveData mutableLiveDataU80;
        Boolean bool;
        InterfaceC987503mo interfaceC987503mo = this.k;
        if (interfaceC987503mo != null && (mutableLiveDataU80 = interfaceC987503mo.u80()) != null && (bool = (Boolean) mutableLiveDataU80.getValue()) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("story2_slides_pre: playerPresenter, aid = ");
        Aweme aweme = this.j;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", this.hashCode = ");
        sb.append(hashCode());
        sb.append(", canPlayWithFocus from ");
        sb.append(str);
        sb.append(", and hasPlayerFocus = ");
        sb.append(zBooleanValue);
        C1677760teV.LIZ(StringBuilderCache.release(sb));
        return zBooleanValue;
    }

    public final void a0(C861580XkH c861580XkH) {
        CommonHorizonView commonHorizonView;
        if (c861580XkH == null || !Y("PhotosChangeEvent")) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1660050tBw c1660050tBw = this.p;
        if (c1660050tBw != null) {
            int i = c861580XkH.LIZJ;
            CommonHorizonView commonHorizonView2 = c1660050tBw.LIZIZ;
            if (commonHorizonView2 != null) {
                IPlayController.DefaultImpls.reset$default(commonHorizonView2, i, 0L, 2, null);
            }
            CommonHorizonView commonHorizonView3 = c1660050tBw.LIZIZ;
            if (commonHorizonView3 != null) {
                IPlayController.DefaultImpls.startLoop$default(commonHorizonView3, false, 1, null);
            }
            CommonHorizonView commonHorizonView4 = c1660050tBw.LIZIZ;
            if (commonHorizonView4 != null) {
                commonHorizonView4.setIsSelected(true);
            }
            if (Intrinsics.areEqual(Boolean.FALSE, Boolean.TRUE) && (commonHorizonView = c1660050tBw.LIZIZ) != null) {
                commonHorizonView.setVideoMute(true);
            }
        }
        Object stickyEvent = EventBus.getDefault().getStickyEvent(C861580XkH.class);
        if (stickyEvent != null) {
            EventBus.getDefault().removeStickyEvent(stickyEvent);
        }
        this.s = null;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playerPresenter: tryResumeAfterDetail cost time: ");
        sb.append(jCurrentTimeMillis2);
        StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC1078480e3v
    public final void observeVM(Fragment fragment) {
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveDataU80;
        MutableLiveData mutableLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1668510tPa c1668510tPa = this.r;
        if (c1668510tPa != null && (mutableLiveData2 = c1668510tPa.D) != null) {
            mutableLiveData2.observe(fragment, new C987003mj(new ALambdaS917S0100000_33(this, 228)));
        }
        InterfaceC987503mo interfaceC987503mo = this.k;
        if (interfaceC987503mo != null && (mutableLiveDataU80 = interfaceC987503mo.u80()) != null) {
            mutableLiveDataU80.observe(fragment, new C987003mj(new ALambdaS917S0100000_33(this, 227)));
        }
        C1668510tPa c1668510tPa2 = this.r;
        if (c1668510tPa2 != null && (mutableLiveData = c1668510tPa2.A) != null) {
            mutableLiveData.observe(fragment, new C987003mj(new ALambdaS917S0100000_33(this, 229)));
        }
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onVideoEvent(C861580XkH event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("story2_slides_pre: playerPresenter: onVideoEvent: aid=");
        Aweme aweme = this.j;
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" eventAid=");
        sb.append(event.LIZIZ);
        sb.append(" curPos=");
        sb.append(event.LIZJ);
        C1677760teV.LIZ(StringBuilderCache.release(sb));
        String str = event.LIZIZ;
        Aweme aweme2 = this.j;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        }
        if (!Intrinsics.areEqual(str, aid2)) {
            return;
        }
        this.s = event;
        a0(event);
    }

    @Override // X.AbstractC1078480e3v
    public final void T(C1078470e3u c1078470e3u) {
        C1665720tL5 c1665720tL5;
        CommonHorizonView commonHorizonView;
        HorizonScaleType scaleType;
        C1660050tBw c1660050tBw;
        Integer numValueOf;
        CommonHorizonView commonHorizonView2;
        Fragment fragment;
        Integer pageType;
        super.T(c1078470e3u);
        Aweme aweme = this.j;
        if (aweme != null) {
            int iLIZ = this.g.LIZ();
            if (this.p == null) {
                FrameLayout frameLayout = this.n;
                if (frameLayout != null) {
                    if (c1078470e3u != null) {
                        fragment = c1078470e3u.d;
                    } else {
                        fragment = null;
                    }
                    InterfaceC972203kL interfaceC972203kL = this.g.i;
                    if (interfaceC972203kL != null) {
                        pageType = interfaceC972203kL.getPageType();
                    } else {
                        pageType = null;
                    }
                    c1660050tBw = new C1660050tBw(frameLayout, fragment, pageType, this.h);
                } else {
                    c1660050tBw = null;
                }
                this.p = c1660050tBw;
                C1665740tL7 c1665740tL7 = this.q;
                if (c1665740tL7 != null) {
                    if (c1660050tBw != null && (commonHorizonView2 = c1660050tBw.LIZIZ) != null) {
                        numValueOf = Integer.valueOf(commonHorizonView2.hashCode());
                    } else {
                        numValueOf = null;
                    }
                    c1665740tL7.l.setValue(numValueOf);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("playerPresenter, bindSlidesPhotos and init Story2HorizonSlidesPlayer, position = ");
                sb.append(iLIZ);
                StringBuilderCache.release(sb);
            }
            C1660050tBw c1660050tBw2 = this.p;
            if (c1660050tBw2 != null) {
                IHorizonProgressEnable iHorizonProgressEnable = new IHorizonProgressEnable() { // from class: X.0tL9
                    @Override // com.bytedance.android.horizon.progress.IHorizonProgressEnable
                    public final Boolean checkNextEnabled() {
                        return null;
                    }

                    @Override // com.bytedance.android.horizon.progress.IHorizonProgressEnable
                    public final boolean checkRepeatEnabled() {
                        return true;
                    }

                    @Override // com.bytedance.android.horizon.progress.IHorizonProgressEnable
                    public final boolean checkTaskEnable() {
                        return this.LIZ.Y("checkTaskEnable");
                    }
                };
                CommonHorizonView commonHorizonView3 = c1660050tBw2.LIZIZ;
                if (commonHorizonView3 != null) {
                    commonHorizonView3.r = iHorizonProgressEnable;
                }
                ViewPager.OnPageChangeListener onPageChangeListener = new ViewPager.OnPageChangeListener() { // from class: X.0tL8
                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrollStateChanged(int i) {
                        C1665740tL7 c1665740tL72 = this.a.q;
                        if (c1665740tL72 != null) {
                            c1665740tL72.e.setValue(Integer.valueOf(i));
                        }
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageSelected(int i) {
                        C1665740tL7 c1665740tL72 = this.a.q;
                        if (c1665740tL72 != null) {
                            c1665740tL72.d.setValue(Integer.valueOf(i));
                        }
                        Story2SlidesPlayerPresenter story2SlidesPlayerPresenter = this.a;
                        Aweme aweme2 = story2SlidesPlayerPresenter.j;
                        if (aweme2 != null) {
                            aweme2.photosCurPos = i;
                        }
                        story2SlidesPlayerPresenter.X();
                    }

                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                    public final void onPageScrolled(int i, float f, int i2) {
                        C1665740tL7 c1665740tL72 = this.a.q;
                        if (c1665740tL72 != null) {
                            c1665740tL72.c.setValue(new Object(i, f, i2) { // from class: X.01JL
                                public final int LIZ;
                                public final float LIZIZ;
                                public final int LIZJ;

                                public final Object[] LIZ() {
                                    return new Object[]{Integer.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
                                }

                                public final boolean equals(Object obj) {
                                    if (this == obj) {
                                        return true;
                                    }
                                    if (obj instanceof C01JL) {
                                        return CheckNpe.checkEqual(((C01JL) obj).LIZ(), LIZ());
                                    }
                                    return false;
                                }

                                public final int hashCode() {
                                    return Objects.hash(LIZ());
                                }

                                public final String toString() {
                                    return CheckNpe.toStringFormat("PageScrolledParams:%s,%s,%s", LIZ());
                                }

                                {
                                    this.LIZ = i;
                                    this.LIZIZ = f;
                                    this.LIZJ = i2;
                                }
                            });
                        }
                    }
                };
                CommonHorizonView commonHorizonView4 = c1660050tBw2.LIZIZ;
                if (commonHorizonView4 != null) {
                    commonHorizonView4.addOnPageChangeListener(onPageChangeListener);
                }
            }
            C1660050tBw c1660050tBw3 = this.p;
            if (c1660050tBw3 != null) {
                c1660050tBw3.LIZLLL = new IPlayerContext() { // from class: X.0tL6
                    @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
                    public final boolean isInFastSpeedMode() {
                        return IPlayerContext.DefaultImpls.isInFastSpeedMode(this);
                    }

                    @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
                    public final LiveData<MusicProgressParams> getProgressLiveData() {
                        C1665740tL7 c1665740tL72 = this.a.q;
                        if (c1665740tL72 != null) {
                            return c1665740tL72.o;
                        }
                        return null;
                    }

                    @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
                    public final boolean isPlaying() {
                        return this.a.Y("mIPlayerContext");
                    }

                    @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
                    public final LifecycleOwner getLifeCycleOwner() {
                        Fragment fragment2;
                        if (ViewLeakFixV3.LIZ()) {
                            return this.a.g.d;
                        }
                        Fragment fragment3 = this.a.getQContext().getUiManager().getFragment();
                        if (fragment3 == null || fragment3.getView() == null || (fragment2 = this.a.getQContext().getUiManager().getFragment()) == null) {
                            return null;
                        }
                        return fragment2.getViewLifecycleOwner();
                    }
                };
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("playerPresenter, bindSlidesPhotos and bind aweme, aid = ");
            sb2.append(aweme.getAid());
            sb2.append(", position = ");
            sb2.append(iLIZ);
            StringBuilderCache.release(sb2);
            C1660050tBw c1660050tBw4 = this.p;
            if (c1660050tBw4 != null) {
                boolean zLJJJJI = C21629519e6.LJJJJI(aweme);
                if (C21629519e6.LJJJJI(aweme)) {
                    scaleType = HorizonScaleType.AUTO_MODE;
                } else {
                    scaleType = HorizonScaleType.CENTER_CROP;
                }
                Intrinsics.checkNotNullParameter(scaleType, "scaleType");
                long jCurrentTimeMillis = System.currentTimeMillis();
                CommonHorizonConfig commonHorizonConfigLIZ = c1660050tBw4.LIZ(zLJJJJI, scaleType);
                c1660050tBw4.LJFF.setConfig(commonHorizonConfigLIZ);
                c1660050tBw4.LIZJ = aweme;
                if (aweme.isImageBeat) {
                    commonHorizonConfigLIZ.setUseMusicBeatsDriver(true);
                }
                c1660050tBw4.LJFF.setPlayerContext(c1660050tBw4.LIZLLL);
                CommonHorizonView commonHorizonView5 = c1660050tBw4.LIZIZ;
                if (commonHorizonView5 != null) {
                    commonHorizonView5.setConfig(commonHorizonConfigLIZ);
                }
                CommonHorizonView commonHorizonView6 = c1660050tBw4.LIZIZ;
                if (commonHorizonView6 != null) {
                    commonHorizonView6.setIsSelected(false);
                }
                CommonHorizonView commonHorizonView7 = c1660050tBw4.LIZIZ;
                if (commonHorizonView7 != null) {
                    commonHorizonView7.u = this;
                }
                CommonHorizonModel commonHorizonModel = new CommonHorizonModel(c1660050tBw4.LIZJ, null, 6);
                CommonHorizonView commonHorizonView8 = c1660050tBw4.LIZIZ;
                if (commonHorizonView8 != null) {
                    commonHorizonView8.bind(commonHorizonModel);
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Story2HorizonSlidesPlayer: bind timeCost: ");
                sb3.append(jCurrentTimeMillis2);
                sb3.append(", aid = ");
                sb3.append(aweme.getAid());
                StringBuilderCache.release(sb3);
            }
            C1660050tBw c1660050tBw5 = this.p;
            if (c1660050tBw5 != null && (c1665720tL5 = this.f9739t) != null && (commonHorizonView = c1660050tBw5.LIZIZ) != null) {
                commonHorizonView.addIPlayListener(c1665720tL5);
            }
        }
    }
}
