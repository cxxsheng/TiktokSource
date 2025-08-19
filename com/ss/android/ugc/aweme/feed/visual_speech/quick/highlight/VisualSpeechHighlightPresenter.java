package com.ss.android.ugc.aweme.feed.visual_speech.quick.highlight;

import X.C1077180e1p;
import X.C1308604xV;
import X.C1397790mMw;
import X.C19VF;
import X.C19VG;
import X.C19VI;
import X.C19VL;
import X.C21592119Vk;
import X.C533930Kq4;
import X.InterfaceC1659530tB6;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS57S0100000_20;
import Y.ATListenerS458S0200000_44;
import android.text.Layout;
import android.text.Spannable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.GestureDetectorCompat;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.SimpleOnGestureListenerProxy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameFromResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedFirstFrameParam;
import com.ss.android.ugc.aweme.feed.model.FeedPausePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBaseParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayCompletedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayFailedParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayPrepareParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayProgressParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayReadyParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayStopParam;
import com.ss.android.ugc.aweme.feed.model.FeedPlayingParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumeParam;
import com.ss.android.ugc.aweme.feed.model.FeedResumePlayParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekEndParam;
import com.ss.android.ugc.aweme.feed.model.FeedSeekStartParam;
import com.ss.android.ugc.aweme.feed.model.FeedSpeedChangedParam;
import com.ss.android.ugc.aweme.feed.model.FeedSubtitleInfoParam;
import com.ss.android.ugc.aweme.feed.model.FeedTryPreRenderParam;
import com.ss.android.ugc.aweme.feed.model.VisualSpeechParagraph;
import com.ss.android.ugc.aweme.feed.model.VisualSpeechSentence;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.visual_speech.quick.VisualSpeechPresenterParent;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.widget.VisualSpeechHighlightSpan;
import com.ss.android.ugc.aweme.feed.visual_speech.ui.widget.VisualSpeechTextView;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class VisualSpeechHighlightPresenter extends VisualSpeechPresenterParent {
    public static final Lazy<Integer> v = FeedDescExternalKt.LIZLLL(AFLambdaS298S0000000_2.get$arr$(123));
    public static final Lazy<Integer> w = FeedDescExternalKt.LIZLLL(AFLambdaS318S0000000_20.get$arr$(402));
    public VisualSpeechTextView k;
    public NestedScrollView l;

    /* renamed from: m, reason: collision with root package name */
    public DuxButton f10129m;
    public int n;
    public VisualSpeechHighlightSpan p;
    public VisualSpeechSentence q;
    public VisualSpeechParagraph r;
    public C21592119Vk s;
    public boolean o = true;

    /* renamed from: t, reason: collision with root package name */
    public final C1397790mMw f10130t = new FeedPlayContextObserver() { // from class: X.0mMw
        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
        public final long getFeedPlayerContextFlags() {
            return FeedPlayContextObserver.C0;
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Ao(FeedFirstFrameFromResumeParam feedFirstFrameFromResumeParam) {
            FeedPlayContextObserver.DefaultImpls.onRenderFirstFrameFromResume(this, feedFirstFrameFromResumeParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void LI(FeedPausePlayParam feedPausePlayParam) {
            FeedPlayContextObserver.DefaultImpls.onPausePlay(this, feedPausePlayParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void LLLJ(FeedPlayReadyParam feedPlayReadyParam) {
            FeedPlayContextObserver.DefaultImpls.onRenderReady(this, feedPlayReadyParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Na(FeedResumePlayParam feedResumePlayParam) {
            FeedPlayContextObserver.DefaultImpls.onResumePlay(this, feedResumePlayParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void cI(FeedPlayFailedParam feedPlayFailedParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayFailed(this, feedPlayFailedParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void eN(FeedPlayingParam feedPlayingParam) {
            FeedPlayContextObserver.DefaultImpls.onPlaying(this, feedPlayingParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void ip(FeedPlayCompletedParam feedPlayCompletedParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayCompleted(this, feedPlayCompletedParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void j9(FeedFirstFrameParam feedFirstFrameParam) {
            FeedPlayContextObserver.DefaultImpls.onRenderFirstFrame(this, feedFirstFrameParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void k4(FeedPlayBaseParam feedPlayBaseParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayRelease(this, feedPlayBaseParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void nj(FeedPlayBufferingParam feedPlayBufferingParam) {
            FeedPlayContextObserver.DefaultImpls.onBuffering(this, feedPlayBufferingParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void nm(FeedPlayCompletedParam feedPlayCompletedParam) {
            FeedPlayContextObserver.DefaultImpls.beforeNotifyCompletedPlay(this, feedPlayCompletedParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void onSpeedChanged(FeedSpeedChangedParam feedSpeedChangedParam) {
            FeedPlayContextObserver.DefaultImpls.onSpeedChanged(this, feedSpeedChangedParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void pz(FeedPlayCompletedParam feedPlayCompletedParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayCompletedFirst(this, feedPlayCompletedParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void qe(FeedPlayPrepareParam feedPlayPrepareParam) {
            FeedPlayContextObserver.DefaultImpls.onPlayPrepare(this, feedPlayPrepareParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void wm(FeedResumeParam feedResumeParam) {
            FeedPlayContextObserver.DefaultImpls.onResumeByUser(this, feedResumeParam);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void yF(boolean z) {
            FeedPlayContextObserver.DefaultImpls.onHandlePlay(this, z);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void I1(FeedTryPreRenderParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void In(FeedPlayReadyParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Ks(FeedSeekStartParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void OG(FeedPlayReadyParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void PJ(FeedSeekEndParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void SL(FeedSubtitleInfoParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void a4(FeedPlayStopParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void yD(FeedResumePlayParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Pz(FeedPlayProgressParam param) {
            Intrinsics.checkNotNullParameter(param, "param");
            this.a.LJJIL(param);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
            FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
        }

        @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
        public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
            Intrinsics.checkNotNullParameter(param, "param");
        }
    };
    public final C19VG u = new Runnable() { // from class: X.19VG
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            DuxButton duxButton = this.a.f10129m;
            if (duxButton != null) {
                duxButton.setVisibility(0);
            }
        }
    };

    public final void LJJJ(boolean z) {
        DuxButton duxButton = this.f10129m;
        if (duxButton == null) {
            return;
        }
        this.o = !z;
        if (z) {
            TimonTransmit.android_view_View_removeCallbacks(duxButton, this.u);
            TimonTransmit.android_view_View_postDelayed(duxButton, this.u, 50L);
        } else {
            duxButton.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.visual_speech.quick.VisualSpeechPresenterParent
    public final void LJJIJIL(C19VI panelParams) {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<C21592119Vk> mutableLiveData2;
        FeedPlayerContext feedPlayerContext;
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        LJJIJLIJ(getView());
        Fragment fragment = this.h;
        if (fragment != null) {
            InterfaceC1659530tB6 interfaceC1659530tB6 = panelParams.mFeedContext;
            if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                LifecycleOwner viewLifecycleOwner = fragment.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                feedPlayerContext.observer(viewLifecycleOwner, this.f10130t);
            }
            C19VF c19vf = this.i;
            if (c19vf != null && (mutableLiveData2 = c19vf.e) != null) {
                mutableLiveData2.observe(fragment.getViewLifecycleOwner(), new C1308604xV(new ALambdaS928S0100000_44(this, 132)));
            }
            C19VF c19vf2 = this.i;
            if (c19vf2 != null && (mutableLiveData = c19vf2.f) != null) {
                mutableLiveData.observe(fragment.getViewLifecycleOwner(), new C1308604xV(new ALambdaS517S0200000_44(this, panelParams, 33)));
            }
        }
    }

    public final void LJJIJLIJ(View view) {
        this.k = (VisualSpeechTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3j__res_0x7f0abffa);
        DuxButton duxButton = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cqj);
        NestedScrollView nestedScrollView = null;
        if (duxButton != null) {
            duxButton.setText("回到当前播放");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS57S0100000_20(this, 109));
            duxButton.setElevation(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            duxButton = null;
        }
        this.f10129m = duxButton;
        final NestedScrollView nestedScrollView2 = (NestedScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wzg);
        if (nestedScrollView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(nestedScrollView2, new ACListenerS40S0100000_2(this, 2164));
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(nestedScrollView2, new ATListenerS458S0200000_44(this, new GestureDetectorCompat(nestedScrollView2.getContext(), new SimpleOnGestureListenerProxy() { // from class: X.19VE
                @Override // com.ss.android.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                    MutableLiveData<Boolean> mutableLiveData;
                    Intrinsics.checkNotNullParameter(e2, "e2");
                    C19VF c19vf = this.i;
                    if (c19vf != null && (mutableLiveData = c19vf.c) != null) {
                        mutableLiveData.setValue(Boolean.TRUE);
                    }
                    DuxButton duxButton2 = this.f10129m;
                    if ((duxButton2 != null && duxButton2.getVisibility() == 0) || !nestedScrollView2.canScrollVertically((int) f2)) {
                        return false;
                    }
                    this.LJJJ(true);
                    return false;
                }

                @Override // com.ss.android.SimpleOnGestureListenerProxy, android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                    Float fValueOf;
                    MutableLiveData<C21592119Vk> mutableLiveData;
                    C21592119Vk value;
                    Intrinsics.checkNotNullParameter(e2, "e2");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("NestedScrollView: onFling: y1: ");
                    if (motionEvent != null) {
                        fValueOf = Float.valueOf(motionEvent.getY());
                    } else {
                        fValueOf = null;
                    }
                    sb.append(fValueOf);
                    sb.append(", y2: ");
                    sb.append(Float.valueOf(e2.getY()));
                    C19VL.LIZJ(StringBuilderCache.release(sb), true);
                    C19VF c19vf = this.i;
                    if (c19vf != null && (mutableLiveData = c19vf.d) != null && (value = mutableLiveData.getValue()) != null && (value.LIZIZ != 0 || value.LIZ != 0)) {
                        return true;
                    }
                    return false;
                }
            }), 1));
            nestedScrollView = nestedScrollView2;
        }
        this.l = nestedScrollView;
    }

    public final void LJJJI(boolean z) {
        MutableLiveData<C21592119Vk> mutableLiveData;
        C21592119Vk value;
        final NestedScrollView nestedScrollView = this.l;
        if (nestedScrollView == null) {
            return;
        }
        if (z && !this.o) {
            return;
        }
        C19VF c19vf = this.i;
        if (c19vf == null || (mutableLiveData = c19vf.d) == null || (value = mutableLiveData.getValue()) == null || (value.LIZIZ == 0 && value.LIZ == 0)) {
            TimonTransmit.android_view_View_post(nestedScrollView, new Runnable() { // from class: X.19VH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    nestedScrollView.smoothScrollTo(0, this.n, 300);
                }
            });
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryScrollView: ");
            sb.append(this.n);
            C19VL.LIZIZ("VisualSpeechHighlight", StringBuilderCache.release(sb), false);
        }
    }

    public final void LJJIZ(C21592119Vk c21592119Vk) {
        C533930Kq4 c533930Kq4;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        FeedPlayerContext feedPlayerContext;
        IPlayerManager iPlayerManagerLJIIJ;
        C19VI c19vi = this.g;
        if (c19vi != null && (c533930Kq4 = c19vi.k) != null) {
            Long l = null;
            if (c21592119Vk != null) {
                Map<Integer, VisualSpeechSentence> mapEmptyMap = c533930Kq4.LIZ;
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                Iterator<T> it = mapEmptyMap.keySet().iterator();
                int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        Object next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        if (c21592119Vk.LIZIZ >= ((Number) next).intValue()) {
                            if (i != -1) {
                                Map<Long, VisualSpeechSentence> mapEmptyMap2 = c533930Kq4.LIZIZ;
                                if (mapEmptyMap2 == null) {
                                    mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
                                }
                                Intrinsics.checkNotNull(mapEmptyMap2, "null cannot be cast to non-null type java.util.LinkedHashMap<kotlin.Long, com.ss.android.ugc.aweme.feed.model.VisualSpeechSentence>");
                                Set setKeySet = ((LinkedHashMap) mapEmptyMap2).keySet();
                                Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                                l = (Long) CollectionsKt___CollectionsKt.toList(setKeySet).get(i);
                            }
                        } else {
                            i = i2;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("searchStartTimeBySegment: ");
                sb.append(l);
                sb.append(", ");
                sb.append(i);
                sb.append(", ");
                sb.append(c21592119Vk);
                C19VL.LIZIZ("VisualSpeechIterator", StringBuilderCache.release(sb), false);
                if (l != null) {
                    long jLongValue = l.longValue();
                    C19VI c19vi2 = this.g;
                    if (c19vi2 != null && (interfaceC1659530tB6 = c19vi2.mFeedContext) != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null && (iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ()) != null) {
                        long duration = iPlayerManagerLJIIJ.getDuration();
                        if (duration <= 0) {
                            return;
                        }
                        this.s = c21592119Vk;
                        float f = (jLongValue / duration) * 100;
                        iPlayerManagerLJIIJ.seek(f);
                        if (!iPlayerManagerLJIIJ.isPlaying()) {
                            iPlayerManagerLJIIJ.resumePlay();
                        }
                        LJJJ(false);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("play start: ");
                        sb2.append(jLongValue);
                        sb2.append(", progress: ");
                        sb2.append(f);
                        C19VL.LIZJ(StringBuilderCache.release(sb2), false);
                    }
                }
            }
        }
    }

    public final void LJJIL(FeedPlayProgressParam param) {
        C19VI c19vi;
        C533930Kq4 c533930Kq4;
        VisualSpeechSentence visualSpeechSentence;
        VisualSpeechSentence visualSpeechSentence2;
        Layout layout;
        C19VI c19vi2;
        C533930Kq4 c533930Kq42;
        VisualSpeechTextView visualSpeechTextView = this.k;
        if (visualSpeechTextView != null && (c19vi = this.g) != null && (c533930Kq4 = c19vi.k) != null) {
            Intrinsics.checkNotNullParameter(param, "param");
            float fLJFF = (param.LJFF() * param.LIZLLL()) / 100;
            Map<Long, VisualSpeechSentence> mapEmptyMap = c533930Kq4.LIZIZ;
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            Iterator<T> it = mapEmptyMap.keySet().iterator();
            while (true) {
                if (it.hasNext()) {
                    long jLongValue = ((Number) it.next()).longValue();
                    if (fLJFF > jLongValue) {
                        visualSpeechSentence = mapEmptyMap.get(Long.valueOf(jLongValue));
                        break;
                    }
                } else {
                    visualSpeechSentence = null;
                    break;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("searchSentenceByPosition: ");
            sb.append(fLJFF);
            sb.append(", ");
            sb.append(param.LIZLLL());
            sb.append(", ");
            sb.append(visualSpeechSentence);
            C19VL.LIZ(2, "VisualSpeechIterator", StringBuilderCache.release(sb), false);
            VisualSpeechSentence visualSpeechSentence3 = visualSpeechSentence;
            if (visualSpeechSentence3 != null && !Intrinsics.areEqual(visualSpeechSentence3, this.q)) {
                C21592119Vk c21592119Vk = this.s;
                if (c21592119Vk != null && (c19vi2 = this.g) != null && (c533930Kq42 = c19vi2.k) != null) {
                    Map<Integer, VisualSpeechSentence> mapEmptyMap2 = c533930Kq42.LIZ;
                    if (mapEmptyMap2 == null) {
                        mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
                    }
                    Iterator<T> it2 = mapEmptyMap2.entrySet().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) it2.next();
                        if (c21592119Vk.LIZIZ >= ((Number) entry.getKey()).intValue()) {
                            VisualSpeechSentence visualSpeechSentence4 = (VisualSpeechSentence) entry.getValue();
                            if (visualSpeechSentence4 != null && visualSpeechSentence3.getStartIndex() < visualSpeechSentence4.getStartIndex()) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("playByProgress ignore because sentence.startIndex ");
                                sb2.append(visualSpeechSentence3.getStartIndex());
                                sb2.append(" < selectedSentence.start ");
                                sb2.append(visualSpeechSentence4.getStartIndex());
                                C19VL.LIZIZ("VisualSpeechHighlight", StringBuilderCache.release(sb2), false);
                                return;
                            }
                        }
                    }
                }
                this.s = null;
                Spannable spannableLIZIZ = C1077180e1p.LIZIZ(visualSpeechTextView);
                if (spannableLIZIZ != null && !StringsKt__StringsKt.isBlank(spannableLIZIZ) && visualSpeechSentence3.getStartIndex() >= 0 && visualSpeechSentence3.getEndIndex() <= spannableLIZIZ.length() && visualSpeechSentence3.getStartIndex() < visualSpeechSentence3.getEndIndex()) {
                    this.q = visualSpeechSentence3;
                    spannableLIZIZ.removeSpan(this.p);
                    visualSpeechTextView.getCurrentTextColor();
                    VisualSpeechHighlightSpan visualSpeechHighlightSpan = new VisualSpeechHighlightSpan(w.getValue().intValue());
                    this.p = visualSpeechHighlightSpan;
                    spannableLIZIZ.setSpan(visualSpeechHighlightSpan, visualSpeechSentence3.getStartIndex(), visualSpeechSentence3.getEndIndex(), 33);
                    VisualSpeechParagraph paragraph = visualSpeechSentence3.getParagraph();
                    if (paragraph == null) {
                        this.n = 0;
                    } else if (!Intrinsics.areEqual(paragraph, this.r)) {
                        this.r = paragraph;
                        List<VisualSpeechSentence> sentences = paragraph.getSentences();
                        if (sentences != null && (visualSpeechSentence2 = (VisualSpeechSentence) CollectionsKt___CollectionsKt.getOrNull(sentences, 0)) != null && (layout = visualSpeechTextView.getLayout()) != null) {
                            int lineTop = layout.getLineTop(layout.getLineForOffset(visualSpeechSentence2.getStartIndex()));
                            this.n = lineTop;
                            if (lineTop < 0) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("highlightPosition[");
                                sb3.append(this.n);
                                sb3.append("] is smaller than 0");
                                C19VL.LIZ(6, "VisualSpeechHighlight", StringBuilderCache.release(sb3), false);
                                this.n = 0;
                            }
                        }
                    }
                    LJJJI(true);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("playByProgress: ");
                    sb4.append(visualSpeechSentence3);
                    C19VL.LIZIZ("VisualSpeechHighlight", StringBuilderCache.release(sb4), false);
                }
            }
        }
    }
}
