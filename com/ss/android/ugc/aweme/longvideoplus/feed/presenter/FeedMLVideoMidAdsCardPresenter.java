package com.ss.android.ugc.aweme.longvideoplus.feed.presenter;

import X.AnonymousClass1457;
import X.C1025120cfr;
import X.C10G3;
import X.C1697090u9g;
import X.C814860Vr7;
import X.C814870Vr8;
import X.C818150VwQ;
import X.InterfaceC202502145h;
import X.InterpolatorC1218690hi4;
import X.RunnableC819070Vxu;
import Y.AObserverS270S0100000_40;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.insertionad.AdLongVideoInsertCardServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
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
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longvideoplus.ad.common.AdPlayState;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.util.BarrageCleanModeManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public final class FeedMLVideoMidAdsCardPresenter extends C818150VwQ implements FeedPlayContextObserver {
    public final View a;
    public VideoItemParams b;
    public FeedItemFragmentVM c;
    public AObserverS270S0100000_40 d;
    public View e;
    public Integer f;
    public InterfaceC202502145h g;
    public boolean h;
    public Aweme i;
    public AnonymousClass1457 j;
    public AObserverS270S0100000_40 k;
    public AObserverS270S0100000_40 l;

    /* renamed from: m, reason: collision with root package name */
    public AObserverS270S0100000_40 f11131m;
    public boolean n;
    public final BarrageCleanModeManager o = new BarrageCleanModeManager();
    public long p;
    public boolean q;
    public Animator r;
    public View s;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayContextObserver
    public final long getFeedPlayerContextFlags() {
        return FeedPlayContextObserver.d1;
    }

    public final void U() {
        ViewGroup viewGroup;
        if (this.n && this.h) {
            ALog.i("FeedMLVideoMidAdsCardPresenter", "hideCard");
            this.n = false;
            View view = this.e;
            if (view != null) {
                ViewExtensionsKt.makeGone(view);
            }
            InterfaceC202502145h interfaceC202502145h = this.g;
            if (interfaceC202502145h != null) {
                interfaceC202502145h.onHide();
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(R.id.ih__res_0x7f0a3ad4));
            View view2 = this.a;
            if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null) {
                this.o.LIZIZ(arrayList, viewGroup);
            }
            T(this.a, 340L, new InterpolatorC1218690hi4(0.0f, 0.4f, 0.2f, 1.0f));
        }
    }

    public final void Y() {
        Aweme aweme;
        Aweme aweme2;
        int duration;
        String string;
        Long adId;
        VideoItemParams videoItemParams = this.b;
        if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null || (aweme2 = this.i) == null) {
            return;
        }
        this.p = System.currentTimeMillis();
        Video video = aweme2.getVideo();
        if (video != null) {
            duration = video.getDuration();
        } else {
            duration = 0;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_landscape", "0");
        linkedHashMap.put("interstitial_task_duration", String.valueOf(duration));
        linkedHashMap.put("enter_method", "auto_play");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
        if (awemeRawAdLIZIZ == null || (adId = awemeRawAdLIZIZ.getAdId()) == null || (string = adId.toString()) == null) {
            string = "";
        }
        linkedHashMap.put("ad_id", string);
        C1697090u9g.LJIILJJIL(this.videoItemParams.getEventType(), "interstitial_ad_play", linkedHashMap, aweme, null);
    }

    public final void Z() {
        Aweme aweme;
        Aweme aweme2;
        int duration;
        String string;
        Long adId;
        VideoItemParams videoItemParams = this.b;
        if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null || (aweme2 = this.i) == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.p;
        this.p = 0L;
        Video video = aweme2.getVideo();
        if (video != null) {
            duration = video.getDuration();
        } else {
            duration = 0;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_landscape", "0");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
        if (awemeRawAdLIZIZ == null || (adId = awemeRawAdLIZIZ.getAdId()) == null || (string = adId.toString()) == null) {
            string = "";
        }
        linkedHashMap.put("ad_id", string);
        linkedHashMap.put("interstitial_task_duration", String.valueOf(duration));
        linkedHashMap.put("interstitial_stay_duration", String.valueOf(jCurrentTimeMillis));
        C1697090u9g.LJIILJJIL(this.videoItemParams.getEventType(), "interstitial_ad_play_time", linkedHashMap, aweme, null);
    }

    public final void V() {
        MutableLiveData<Pair<String, Aweme>> mutableLiveData;
        Pair<String, Aweme> value;
        String first;
        Aweme second;
        String aid;
        String aid2;
        String aid3;
        String aid4;
        Aweme aweme;
        MutableLiveData<Pair<String, Aweme>> mutableLiveData2;
        Pair<String, Aweme> value2;
        AnonymousClass1457 anonymousClass1457 = this.j;
        if (anonymousClass1457 != null && (mutableLiveData = anonymousClass1457.c) != null && (value = mutableLiveData.getValue()) != null && (first = value.getFirst()) != null) {
            AnonymousClass1457 anonymousClass14572 = this.j;
            String aid5 = null;
            if (anonymousClass14572 != null && (mutableLiveData2 = anonymousClass14572.c) != null && (value2 = mutableLiveData2.getValue()) != null) {
                second = value2.getSecond();
            } else {
                second = null;
            }
            if (first.length() > 0) {
                VideoItemParams videoItemParams = this.b;
                if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (Intrinsics.areEqual(aid, first) && !Intrinsics.areEqual(this.i, second)) {
                    Aweme aweme2 = this.i;
                    if (aweme2 != null) {
                        aid2 = aweme2.getAid();
                    } else {
                        aid2 = null;
                    }
                    if (AwemeRawAdExtensions.LJIIZILJ(aid2)) {
                        if (second != null) {
                            aid3 = second.getAid();
                        } else {
                            aid3 = null;
                        }
                        if (AwemeRawAdExtensions.LJIIZILJ(aid3)) {
                            Aweme aweme3 = this.i;
                            if (aweme3 != null) {
                                aid4 = aweme3.getAid();
                            } else {
                                aid4 = null;
                            }
                            if (second != null) {
                                aid5 = second.getAid();
                            }
                            if (!Intrinsics.areEqual(aid4, aid5) && this.h) {
                                this.h = false;
                                InterfaceC202502145h interfaceC202502145h = this.g;
                                if (interfaceC202502145h != null) {
                                    interfaceC202502145h.onUnBind();
                                }
                            }
                        }
                    }
                    this.i = second;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a5 A[PHI: r0
      0x00a5: PHI (r0v17 java.lang.Integer) = (r0v16 java.lang.Integer), (r0v36 java.lang.Integer) binds: [B:15:0x0045, B:27:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W() {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.i
            r5 = 0
            java.lang.String r4 = "FeedMLVideoMidAdsCardPresenter"
            if (r0 == 0) goto Lc0
            X.145h r0 = r8.g
            if (r0 == 0) goto Lc0
            boolean r0 = r8.h
            if (r0 != 0) goto Lc0
            java.lang.String r0 = "initCommerceCard, onBind"
            com.ss.android.agilelogger.ALog.i(r4, r0)
            r7 = 1
            r8.h = r7
            X.145l r3 = new X.145l
            r3.<init>()
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r8.getQContext()
            android.content.Context r0 = r0.context()
            r3.LIZ = r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.i
            r3.LIZIZ = r0
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r8.b
            r1 = 0
            if (r0 == 0) goto Ldc
            androidx.fragment.app.Fragment r0 = r0.fragment
        L31:
            r3.LIZJ = r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            r3.LIZLLL = r0
            android.view.View r2 = r8.e
            boolean r0 = r2 instanceof android.widget.FrameLayout
            if (r0 == 0) goto Ld9
            android.widget.FrameLayout r2 = (android.widget.FrameLayout) r2
        L41:
            r3.LJ = r2
            java.lang.Integer r0 = r8.f
            if (r0 != 0) goto La5
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r8.getQContext()
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r0 = r0.getUiManager()
            android.view.View r2 = r0.rootView()
            r0 = 2131376812(0x7f0a3aac, float:1.837381E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r2, r0)
            int r6 = r0.getWidth()
            if (r6 <= 0) goto Lab
            android.view.View r0 = r8.e
            if (r0 == 0) goto L68
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
        L68:
            boolean r0 = r1 instanceof android.view.ViewGroup.MarginLayoutParams
            if (r0 == 0) goto Ld7
            android.view.ViewGroup$MarginLayoutParams r1 = (android.view.ViewGroup.MarginLayoutParams) r1
            if (r1 == 0) goto Ld7
            int r0 = r1.getMarginEnd()
            int r2 = kotlin.ranges.RangesKt.coerceAtLeast(r0, r5)
        L78:
            r0 = 12
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r7, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            int r6 = r6 - r0
            int r6 = r6 - r2
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r6, r5)
            float r1 = X.C1539540q3Z.LJIIIZ(r0)
            r0 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 + r0
            int r1 = (int) r1
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r8.f = r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            if (r0 == 0) goto Lab
        La5:
            int r0 = r0.intValue()
            r3.LJFF = r0
        Lab:
            X.145e r0 = new X.145e
            r0.<init>()
            r3.LJI = r0
            X.145h r0 = r8.g
            if (r0 == 0) goto Lb9
            r0.LIZJ(r3)
        Lb9:
            X.145h r0 = r8.g
            if (r0 == 0) goto Lc0
            r0.onLoad()
        Lc0:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.i
            if (r0 != 0) goto Ld6
            boolean r0 = r8.h
            if (r0 == 0) goto Ld6
            java.lang.String r0 = "initCommerceCard, onUnBind"
            com.ss.android.agilelogger.ALog.i(r4, r0)
            r8.h = r5
            X.145h r0 = r8.g
            if (r0 == 0) goto Ld6
            r0.onUnBind()
        Ld6:
            return
        Ld7:
            r2 = 0
            goto L78
        Ld9:
            r2 = r1
            goto L41
        Ldc:
            r0 = r1
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.longvideoplus.feed.presenter.FeedMLVideoMidAdsCardPresenter.W():void");
    }

    public final void X() {
        Aweme aweme;
        Aweme aweme2;
        int duration;
        String str;
        String string;
        Long adId;
        QLiveData<Boolean> qLiveData;
        VideoItemParams videoItemParams = this.b;
        if (videoItemParams == null || (aweme = videoItemParams.getAweme()) == null || (aweme2 = this.i) == null) {
            return;
        }
        Video video = aweme2.getVideo();
        boolean zAreEqual = false;
        if (video != null) {
            duration = video.getDuration();
        } else {
            duration = 0;
        }
        FeedItemFragmentVM feedItemFragmentVM = this.c;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            zAreEqual = Intrinsics.areEqual(qLiveData.getValue(), Boolean.FALSE);
        }
        if (zAreEqual) {
            str = "slide";
        } else {
            AnonymousClass1457 anonymousClass1457 = this.j;
            if (anonymousClass1457 == null || (str = anonymousClass1457.g) == null) {
                str = "other";
            }
        }
        AnonymousClass1457 anonymousClass14572 = this.j;
        if (anonymousClass14572 != null) {
            anonymousClass14572.g = "other";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_landscape", "0");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
        if (awemeRawAdLIZIZ == null || (adId = awemeRawAdLIZIZ.getAdId()) == null || (string = adId.toString()) == null) {
            string = "";
        }
        linkedHashMap.put("ad_id", string);
        linkedHashMap.put("interstitial_task_duration", String.valueOf(duration));
        linkedHashMap.put("exit_type", str);
        C1697090u9g.LJIILJJIL(this.videoItemParams.getEventType(), "interstitial_ad_exit", linkedHashMap, aweme, null);
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        ViewGroup viewGroup;
        AnonymousClass1457 anonymousClass1457;
        MutableLiveData<AdPlayState> mutableLiveData;
        AnonymousClass1457 anonymousClass14572;
        MutableLiveData<Pair<String, Aweme>> mutableLiveData2;
        AnonymousClass1457 anonymousClass14573;
        MutableLiveData<Boolean> mutableLiveData3;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Boolean> qLiveData;
        super.unBindSafe();
        VideoItemParams videoItemParams = this.b;
        if (videoItemParams != null && videoItemParams.getAweme() != null) {
            AObserverS270S0100000_40 aObserverS270S0100000_40 = this.d;
            if (aObserverS270S0100000_40 != null && (feedItemFragmentVM = this.c) != null && (qLiveData = feedItemFragmentVM.b) != null) {
                qLiveData.removeObserver(aObserverS270S0100000_40);
            }
            this.d = null;
            this.c = null;
            AObserverS270S0100000_40 aObserverS270S0100000_402 = this.k;
            if (aObserverS270S0100000_402 != null && (anonymousClass14573 = this.j) != null && (mutableLiveData3 = anonymousClass14573.a) != null) {
                mutableLiveData3.removeObserver(aObserverS270S0100000_402);
            }
            AObserverS270S0100000_40 aObserverS270S0100000_403 = this.l;
            if (aObserverS270S0100000_403 != null && (anonymousClass14572 = this.j) != null && (mutableLiveData2 = anonymousClass14572.c) != null) {
                mutableLiveData2.removeObserver(aObserverS270S0100000_403);
            }
            AObserverS270S0100000_40 aObserverS270S0100000_404 = this.f11131m;
            if (aObserverS270S0100000_404 != null && (anonymousClass1457 = this.j) != null && (mutableLiveData = anonymousClass1457.d) != null) {
                mutableLiveData.removeObserver(aObserverS270S0100000_404);
            }
            this.k = null;
            this.l = null;
            this.f11131m = null;
            this.j = null;
            U();
            Animator animator = this.r;
            if (animator != null) {
                animator.cancel();
            }
            this.r = null;
            View view = this.s;
            if (view != null) {
                view.setAlpha(1.0f);
            }
            this.s = null;
            View view2 = this.a;
            if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null) {
                this.o.LIZ(viewGroup);
            }
            if (this.h) {
                this.h = false;
                InterfaceC202502145h interfaceC202502145h = this.g;
                if (interfaceC202502145h != null) {
                    interfaceC202502145h.onUnBind();
                }
            }
            this.b = null;
            this.e = null;
            this.g = null;
            this.i = null;
            this.p = 0L;
            this.q = false;
        }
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
    public final void Pz(FeedPlayProgressParam feedPlayProgressParam) {
        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam);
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

    public FeedMLVideoMidAdsCardPresenter(View view) {
        this.a = view;
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C10G3 c10g3 = C10G3.LIZIZ;
        QContext qContext = getQContext();
        String eventType = this.videoItemParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        c10g3.LIZLLL(qContext, fragment, eventType, false, new ALambdaS903S0100000_19(this, 517));
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        VideoItemParams videoItemParams;
        ViewGroup.LayoutParams layoutParams;
        FeedItemFragmentVM feedItemFragmentVM;
        AnonymousClass1457 anonymousClass1457;
        MutableLiveData<AdPlayState> mutableLiveData;
        AnonymousClass1457 anonymousClass14572;
        MutableLiveData<Pair<String, Aweme>> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        C1025120cfr c1025120cfr;
        QLiveData<Boolean> qLiveData;
        C1025120cfr c1025120cfr2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super.onBindSafe(qModel);
        AnonymousClass1457 anonymousClass14573 = null;
        if ((qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null) {
            this.b = videoItemParams;
            if (videoItemParams.getAweme() == null) {
                return;
            }
            IPadCommonServiceDelegate iPadCommonServiceDelegate = IPadCommonServiceDelegate.INSTANCE;
            if (iPadCommonServiceDelegate.isPad() && C10G3.LIZIZ.LIZJ() && !FeedLargeScreenAdaption.LIZIZ()) {
                TimonTransmit.android_view_View_post(getView(), new RunnableC819070Vxu(this));
            }
            View viewViewNullable = getQuery().find(R.id.p5i).viewNullable();
            this.e = viewViewNullable;
            if (viewViewNullable != null) {
                layoutParams = viewViewNullable.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                if (FeedLargeScreenAdaption.LIZIZ()) {
                    C814870Vr8.LIZ(new BreakPointConfig(C814860Vr7.LIZ(getQContext().getUiManager())), new ALambdaS903S0100000_19(marginLayoutParams, 516));
                } else if (!iPadCommonServiceDelegate.isPad()) {
                    marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 94, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            }
            View view = this.e;
            if (view != null) {
                ViewExtensionsKt.makeGone(view);
            }
            this.g = AdLongVideoInsertCardServiceImpl.LIZLLL().LIZJ();
            VideoItemParams videoItemParams2 = this.b;
            if (videoItemParams2 != null && (c1025120cfr2 = videoItemParams2.feedItemFragment) != null) {
                feedItemFragmentVM = (FeedItemFragmentVM) ViewModelProviders.of(c1025120cfr2).get(FeedItemFragmentVM.class);
            } else {
                feedItemFragmentVM = null;
            }
            this.c = feedItemFragmentVM;
            if (this.d == null) {
                this.d = new AObserverS270S0100000_40(this, 17);
            }
            AObserverS270S0100000_40 aObserverS270S0100000_40 = this.d;
            if (aObserverS270S0100000_40 != null && feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
                qLiveData.observe(getQContext().lifecycleOwner(), aObserverS270S0100000_40);
            }
            VideoItemParams videoItemParams3 = this.b;
            if (videoItemParams3 != null && (c1025120cfr = videoItemParams3.feedItemFragment) != null) {
                anonymousClass14573 = (AnonymousClass1457) ViewModelProviders.of(c1025120cfr).get(AnonymousClass1457.class);
            }
            this.j = anonymousClass14573;
            if (this.k == null) {
                this.k = new AObserverS270S0100000_40(this, 18);
            }
            AObserverS270S0100000_40 aObserverS270S0100000_402 = this.k;
            if (aObserverS270S0100000_402 != null && anonymousClass14573 != null && (mutableLiveData3 = anonymousClass14573.a) != null) {
                mutableLiveData3.observe(getQContext().lifecycleOwner(), aObserverS270S0100000_402);
            }
            if (this.l == null) {
                this.l = new AObserverS270S0100000_40(this, 15);
            }
            AObserverS270S0100000_40 aObserverS270S0100000_403 = this.l;
            if (aObserverS270S0100000_403 != null && (anonymousClass14572 = this.j) != null && (mutableLiveData2 = anonymousClass14572.c) != null) {
                mutableLiveData2.observe(getQContext().lifecycleOwner(), aObserverS270S0100000_403);
            }
            if (this.f11131m == null) {
                this.f11131m = new AObserverS270S0100000_40(this, 16);
            }
            AObserverS270S0100000_40 aObserverS270S0100000_404 = this.f11131m;
            if (aObserverS270S0100000_404 != null && (anonymousClass1457 = this.j) != null && (mutableLiveData = anonymousClass1457.d) != null) {
                mutableLiveData.observe(getQContext().lifecycleOwner(), aObserverS270S0100000_404);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void VC(FeedPlayProgressParam feedPlayProgressParam, String str) {
        FeedPlayContextObserver.DefaultImpls.onPlayProgressChanged(this, feedPlayProgressParam, str);
    }

    public final void T(View view, long j, InterpolatorC1218690hi4 interpolatorC1218690hi4) {
        if (view == null) {
            return;
        }
        Animator animator = this.r;
        if (animator != null) {
            animator.cancel();
        }
        this.r = null;
        View view2 = this.s;
        if (view2 != null) {
            view2.setAlpha(1.0f);
        }
        this.s = view;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.setInterpolator(interpolatorC1218690hi4);
        this.r = objectAnimatorOfFloat;
        objectAnimatorOfFloat.start();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayListener
    public final void Xu(FeedPlayProgressParam param, String str, boolean z) {
        String aid;
        InterfaceC202502145h interfaceC202502145h;
        Intrinsics.checkNotNullParameter(param, "param");
        if (AwemeRawAdExtensions.LJIIZILJ(str)) {
            Aweme aweme = this.i;
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str, aid) && (interfaceC202502145h = this.g) != null) {
                Aweme aweme2 = this.i;
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                }
                interfaceC202502145h.LIZLLL(Long.valueOf(param.LJ()), aid2);
            }
        }
    }
}
