package com.bytedance.android.livesdk.livecommerce.playback.video;

import X.C0E5M;
import X.C0HHS;
import X.C0OF1;
import X.C0OF2;
import X.C0OF5;
import X.C0OF7;
import X.C0OF8;
import X.C0OF9;
import X.C0OFA;
import X.C0OFF;
import X.C0OFM;
import X.C0OFO;
import X.C0OFP;
import X.C0OFQ;
import X.C0OFR;
import X.C0OFS;
import X.C0OFT;
import X.C0OFW;
import X.C0OFX;
import X.C0OFY;
import X.C0OG0;
import X.C2308241FGp;
import X.C2330211G3c;
import X.C620210OEe;
import X.C620230OEg;
import X.C620450OFc;
import X.C620460OFd;
import X.C620480OFf;
import X.C620490OFg;
import X.C620500OFh;
import X.C620520OFj;
import X.C620530OFk;
import X.C620570OFo;
import X.InterfaceC338530D8u;
import android.os.Handler;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.host.api.replay.PlaybackProgressEvent;
import com.bytedance.android.ec.model.playback.ECReplayVideo;
import com.bytedance.android.ec.model.playback.ExplainPlaybackVideoInfo;
import com.bytedance.android.ec.model.playback.LogExtraData;
import com.bytedance.android.ec.model.playback.ReplayCards;
import com.bytedance.android.ec.model.video.UrlModel;
import com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel;
import com.bytedance.android.livesdk.livecommerce.playback.model.ExplainPlaybackFinalParams;
import com.bytedance.android.livesdk.livecommerce.playback.utils.ExplainPlaybackUtils;
import com.bytedance.android.shopping.api.playback.IECSubTitleListener;
import com.bytedance.android.shopping.api.playback.IECVideoListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes7.dex */
public final class ExplainPlaybackVideoPresenter extends QFragmentPresenter implements IECVideoListener, IECSubTitleListener, ByteXGenericLifecycleObserver {
    public C0OFP a;
    public ExplainPlaybackViewModel b;
    public ExplainPlaybackVideoViewModel c;
    public boolean d;
    public boolean e;
    public View f;
    public boolean g;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @Override // com.bytedance.android.shopping.api.playback.IECVideoListener
    public final void onRelease() {
        IECVideoListener.DefaultImpls.onRelease(this);
    }

    @Override // com.bytedance.android.shopping.api.playback.IECVideoListener
    public final void onBuffering() {
        IECVideoListener.DefaultImpls.onBuffering(this);
        C620210OEe.LIZIZ("ExplainPlaybackVideoPresenter", "onBuffering");
        LLJLLL(false);
    }

    @Override // com.bytedance.android.shopping.api.playback.IECVideoListener
    public final void onPaused() {
        IECVideoListener.DefaultImpls.onPaused(this);
        C620210OEe.LIZIZ("ExplainPlaybackVideoPresenter", "onPaused");
        LLJLILLLLZIIL(true);
    }

    @Override // com.bytedance.android.shopping.api.playback.IECVideoListener
    public final void onPreparing() {
        IECVideoListener.DefaultImpls.onPreparing(this);
        C620210OEe.LIZIZ("ExplainPlaybackVideoPresenter", "onPreparing");
        LLJLLL(true);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        float fIntValue;
        C0OF2 c0of2Yk1;
        Integer num;
        C0OFP c0ofp = this.a;
        if (c0ofp != null) {
            C620210OEe.LIZIZ("ExplainPlaybackVideoPresenter", "pauseVideo");
            c0ofp.LIZIZ();
            LLJJL();
        }
        ExplainPlaybackVideoViewModel explainPlaybackVideoViewModel = this.c;
        if (explainPlaybackVideoViewModel != null && (c0of2Yk1 = explainPlaybackVideoViewModel.Yk1()) != null && (num = c0of2Yk1.LIZ) != null) {
            fIntValue = num.intValue();
        } else {
            fIntValue = 0.0f;
        }
        EventBusWrapper.post(new PlaybackProgressEvent(fIntValue));
        C0OFP c0ofp2 = this.a;
        if (c0ofp2 != null) {
            c0ofp2.LIZIZ.saveSharePlayer();
        }
        C620210OEe.LIZIZ("ExplainPlaybackVideoPresenter", "consume fragment onPause");
    }

    @Override // com.bytedance.android.shopping.api.playback.IECVideoListener
    public final void onPlaying() {
        IECVideoListener.DefaultImpls.onPlaying(this);
        if (this.g) {
            this.g = false;
            C0E5M c0e5m = C0E5M.LIZ;
            InterfaceC338530D8u interfaceC338530D8u = c0e5m.get(C0OFM.k);
            if (interfaceC338530D8u != null) {
                interfaceC338530D8u.LIZ("render_end");
            }
            InterfaceC338530D8u interfaceC338530D8u2 = c0e5m.get(C0OFM.k);
            if (interfaceC338530D8u2 != null) {
                interfaceC338530D8u2.report();
            }
        }
        C620210OEe.LIZIZ("ExplainPlaybackVideoPresenter", "onPlaying");
        LLJLILLLLZIIL(false);
        ExplainPlaybackViewModel explainPlaybackViewModel = this.b;
        if (explainPlaybackViewModel != null) {
            C2330211G3c.LIZLLL(explainPlaybackViewModel, C620480OFf.LIZ);
        }
    }

    public final void LLJL() {
        ExplainPlaybackFinalParams explainPlaybackFinalParams;
        C0OFO.LIZIZ(this.a);
        C0OFP c0ofp = this.a;
        int productReplayCnt = 0;
        if (c0ofp != null && !c0ofp.LIZ()) {
            ExplainPlaybackViewModel explainPlaybackViewModel = this.b;
            Long replayViewNum = null;
            if (explainPlaybackViewModel != null) {
                explainPlaybackFinalParams = explainPlaybackViewModel.i;
            } else {
                explainPlaybackFinalParams = null;
            }
            C0OG0 c0og0 = C0OG0.LIZ;
            if (explainPlaybackFinalParams != null) {
                replayViewNum = explainPlaybackFinalParams.getReplayViewNum();
                ReplayCards replayCards = explainPlaybackFinalParams.getReplayCards();
                if (replayCards != null) {
                    productReplayCnt = replayCards.getProductReplayCnt();
                }
            }
            c0og0.LJII(productReplayCnt, replayViewNum);
        }
        C0OFP c0ofp2 = this.a;
        if (c0ofp2 != null) {
            C620210OEe.LIZIZ("VideoPlayBackPlayController", "playVideo");
            c0ofp2.LIZIZ.playVideo();
        }
        InterfaceC338530D8u interfaceC338530D8u = C0E5M.LIZ.get(C0OFF.LIZ);
        if (interfaceC338530D8u != null) {
            interfaceC338530D8u.LIZ("video_load_start");
        }
        C620210OEe.LIZIZ("ExplainPlaybackVideoPresenter", "playVideo");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        C620210OEe.LIZIZ("ExplainPlaybackVideoPresenter", "onUnBind");
        ECQuickUtilKt.lifecycleOwnerSafe(getQContext()).getLifecycle().removeObserver(this);
        C0OFO.LIZIZ(null);
        C0OFP c0ofp = this.a;
        if (c0ofp != null) {
            c0ofp.LIZJ(false);
        }
        C0OFP c0ofp2 = this.a;
        if (c0ofp2 != null) {
            c0ofp2.LJFF(null);
        }
        View view = this.f;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) getQuery().find(R.id.eg4).view(), view);
        }
        this.a = null;
        this.d = false;
        ExplainPlaybackViewModel explainPlaybackViewModel = this.b;
        if (explainPlaybackViewModel != null) {
            ((Set) explainPlaybackViewModel.f6831m.getValue()).clear();
            C0OFS c0ofs = explainPlaybackViewModel.q;
            if (c0ofs != null) {
                QmiHandler.removeCallbacks2((Handler) explainPlaybackViewModel.p.getValue(), c0ofs);
            }
            explainPlaybackViewModel.q = null;
        }
    }

    public final void LLJJL() {
        int watchedDuration;
        C0OFP c0ofp = this.a;
        boolean z = false;
        if (c0ofp != null) {
            watchedDuration = c0ofp.LIZIZ.getWatchedDuration();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getWatchedDuration:");
            sb.append(watchedDuration);
            C620210OEe.LIZIZ("VideoPlayBackPlayController", StringBuilderCache.release(sb));
        } else {
            watchedDuration = 0;
        }
        ExplainPlaybackVideoViewModel explainPlaybackVideoViewModel = this.c;
        if (explainPlaybackVideoViewModel != null) {
            explainPlaybackVideoViewModel.d = watchedDuration;
        }
        ExplainPlaybackViewModel explainPlaybackViewModel = this.b;
        if (explainPlaybackViewModel != null && explainPlaybackViewModel.f) {
            z = true;
        }
        if (z) {
            C0OG0 c0og0 = C0OG0.LIZ;
            HashMap map = new HashMap();
            map.put("duration", String.valueOf(watchedDuration));
            map.put("ecom_entrance_form", "replay_popup_card");
            C620570OFo c620570OFo = C0OG0.LIZIZ;
            if (c620570OFo != null) {
                map.put("start_volume_pct", String.valueOf(Double.valueOf(c620570OFo.LIZJ).doubleValue()));
            }
            C620570OFo c620570OFo2 = C0OG0.LIZIZ;
            if (c620570OFo2 != null) {
                map.put("system_volume_pct", String.valueOf(Double.valueOf(c620570OFo2.LIZIZ).doubleValue()));
            }
            map.put("end_volume_pct", String.valueOf(C0HHS.LIZ()));
            c0og0.getClass();
            C0OG0.LIZJ("livesdk_explain_replay_return_play_duration", null, null, map);
        }
        C0OG0 c0og02 = C0OG0.LIZ;
        HashMap map2 = new HashMap();
        map2.put("duration", String.valueOf(watchedDuration));
        map2.put("ecom_entrance_form", "replay_popup_card");
        C620570OFo c620570OFo3 = C0OG0.LIZIZ;
        if (c620570OFo3 != null) {
            map2.put("start_volume_pct", String.valueOf(Double.valueOf(c620570OFo3.LIZJ).doubleValue()));
        }
        C620570OFo c620570OFo4 = C0OG0.LIZIZ;
        if (c620570OFo4 != null) {
            map2.put("system_volume_pct", String.valueOf(Double.valueOf(c620570OFo4.LIZIZ).doubleValue()));
        }
        map2.put("end_volume_pct", String.valueOf(C0HHS.LIZ()));
        c0og02.getClass();
        C0OG0.LIZJ("livesdk_explain_replay_duration", null, null, map2);
    }

    @Override // com.bytedance.android.shopping.api.playback.IECVideoListener
    public final void onPlayCompleted() {
        C0OF2 c0of2Yk1;
        Integer num;
        String enterScene;
        C620530OFk c620530OFk;
        LogExtraData logExtraData;
        IECVideoListener.DefaultImpls.onPlayCompleted(this);
        C620210OEe.LIZIZ("ExplainPlaybackVideoPresenter", "onPlayCompleted");
        if (!ExplainPlaybackUtils.LIZLLL()) {
            ExplainPlaybackViewModel explainPlaybackViewModel = this.b;
            if (explainPlaybackViewModel != null && (c620530OFk = explainPlaybackViewModel.h) != null && (logExtraData = c620530OFk.LIZLLL) != null) {
                enterScene = logExtraData.getEnterScene();
            } else {
                enterScene = null;
            }
            if (!ExplainPlaybackUtils.LJ(enterScene)) {
                C0OFP c0ofp = this.a;
                if (c0ofp != null) {
                    c0ofp.LJ(0.0f);
                }
                ExplainPlaybackVideoViewModel explainPlaybackVideoViewModel = this.c;
                if (explainPlaybackVideoViewModel != null) {
                    C2330211G3c.LIZLLL(explainPlaybackVideoViewModel, C0OF8.LIZ);
                }
                C0OG0 c0og0 = C0OG0.LIZ;
                HashMap map = new HashMap();
                map.put("ecom_entrance_form", "replay_popup_card");
                c0og0.getClass();
                C0OG0.LIZJ("livesdk_explain_replay_finish", null, null, map);
                return;
            }
        }
        LLJLILLLLZIIL(true);
        C0OFP c0ofp2 = this.a;
        if (c0ofp2 != null) {
            c0ofp2.LIZLLL();
        }
        C0OFP c0ofp3 = this.a;
        if (c0ofp3 != null) {
            c0ofp3.LIZIZ();
        }
        C0OG0 c0og02 = C0OG0.LIZ;
        HashMap map2 = new HashMap();
        map2.put("ecom_entrance_form", "replay_popup_card");
        c0og02.getClass();
        C0OG0.LIZJ("livesdk_explain_replay_finish", null, null, map2);
        ExplainPlaybackVideoViewModel explainPlaybackVideoViewModel2 = this.c;
        if (explainPlaybackVideoViewModel2 == null || (c0of2Yk1 = explainPlaybackVideoViewModel2.Yk1()) == null || (num = c0of2Yk1.LIZIZ) == null || num.intValue() < 30000) {
            return;
        }
        C620210OEe.LIZIZ("ExplainPlaybackVideoPresenter", "sendEvent ShowOrHideSmallProductCardEvent");
        ExplainPlaybackViewModel explainPlaybackViewModel2 = this.b;
        if (explainPlaybackViewModel2 == null) {
            return;
        }
        C2330211G3c.LIZLLL(explainPlaybackViewModel2, new C620450OFc());
    }

    @Override // com.bytedance.android.shopping.api.playback.IECVideoListener
    public final void onRenderStart() {
        InterfaceC338530D8u interfaceC338530D8u;
        boolean z;
        boolean z2;
        ECReplayVideo eCReplayVideo;
        UrlModel h265PlayAddr;
        List<String> urlList;
        IECVideoListener.DefaultImpls.onRenderStart(this);
        C620210OEe.LIZIZ("ExplainPlaybackVideoPresenter", "onRenderStart");
        boolean z3 = false;
        LLJLLL(false);
        ExplainPlaybackViewModel explainPlaybackViewModel = this.b;
        if (explainPlaybackViewModel != null) {
            C2330211G3c.LIZLLL(explainPlaybackViewModel, C620480OFf.LIZ);
        }
        ExplainPlaybackViewModel explainPlaybackViewModel2 = this.b;
        if (explainPlaybackViewModel2 != null) {
            C2330211G3c.LIZLLL(explainPlaybackViewModel2, new C0OFR() { // from class: X.0OFa
            });
        }
        ExplainPlaybackVideoInfo explainPlaybackVideoInfo = null;
        if (ECSettingKeys.getPLAY_BACK_VIDEO_MBR_SWITCH()) {
            C0OFP c0ofp = this.a;
            if (c0ofp != null && c0ofp.LIZLLL != null) {
                z = true;
            } else {
                z = false;
            }
            C0OFF.LIZ(Boolean.valueOf(z), "has_mbr_data");
            C0OFP c0ofp2 = this.a;
            if (c0ofp2 != null && (eCReplayVideo = c0ofp2.LIZLLL) != null && (h265PlayAddr = eCReplayVideo.getH265PlayAddr()) != null && (urlList = h265PlayAddr.getUrlList()) != null && (!urlList.isEmpty())) {
                z2 = true;
            } else {
                z2 = false;
            }
            C0OFF.LIZ(Boolean.valueOf(z2), "has_h265_info");
        }
        ExplainPlaybackViewModel explainPlaybackViewModel3 = this.b;
        if (explainPlaybackViewModel3 != null) {
            C0OFP c0ofp3 = this.a;
            if (c0ofp3 != null) {
                explainPlaybackVideoInfo = c0ofp3.LIZJ;
            }
            if (explainPlaybackViewModel3.el1(explainPlaybackVideoInfo)) {
                z3 = true;
            }
        }
        C0E5M c0e5m = C0E5M.LIZ;
        InterfaceC338530D8u interfaceC338530D8u2 = c0e5m.get(C0OFF.LIZ);
        if (interfaceC338530D8u2 != null) {
            interfaceC338530D8u2.LIZ("video_load_end");
        }
        if (C0OFF.LIZIZ > 0 && (interfaceC338530D8u = c0e5m.get(C0OFF.LIZ)) != null) {
            interfaceC338530D8u.LIZIZ(Long.valueOf(SystemClock.elapsedRealtime() - C0OFF.LIZIZ), "init_to_video_load_duration");
        }
        C0OFF.LIZLLL = true;
        if (z3) {
            C0OFF.LJFF(ProfileManager.VERSION);
        }
        if (C0OFF.LIZJ && !C0OFF.LJ) {
            C0OFF.LIZJ();
            C0OFF.LJ(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExplainPlaybackVideoPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.g = true;
    }

    public final void LLJLLL(boolean z) {
        ExplainPlaybackViewModel explainPlaybackViewModel = this.b;
        if (explainPlaybackViewModel != null) {
            C2330211G3c.LIZLLL(explainPlaybackViewModel, new C620460OFd(z));
        }
    }

    public final void LLJLILLLLZIIL(boolean z) {
        if (z) {
            getQuery().find(R.id.ef_).visible();
        } else {
            getQuery().find(R.id.ef_).gone();
        }
    }

    @Override // com.bytedance.android.shopping.api.playback.IECSubTitleListener
    public final void onSubInfo(String info) {
        ExplainPlaybackViewModel explainPlaybackViewModel;
        Intrinsics.checkNotNullParameter(info, "info");
        if (this.b != null && ExplainPlaybackViewModel.al1() && (explainPlaybackViewModel = this.b) != null) {
            C2330211G3c.LIZLLL(explainPlaybackViewModel, new C0OFY(info));
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        String enterScene;
        C620530OFk c620530OFk;
        LogExtraData logExtraData;
        getQuery().find(R.id.ef_).gone();
        ECQuickUtilKt.lifecycleOwnerSafe(getQContext()).getLifecycle().addObserver(this);
        this.b = (ExplainPlaybackViewModel) getQContext().vmOfFragment(ExplainPlaybackViewModel.class);
        this.c = (ExplainPlaybackVideoViewModel) getQContext().vmOfFragment(ExplainPlaybackVideoViewModel.class);
        FrameLayout frameLayout = (FrameLayout) getQuery().find(R.id.eg4).view();
        ExplainPlaybackViewModel explainPlaybackViewModel = this.b;
        if (explainPlaybackViewModel != null && (c620530OFk = explainPlaybackViewModel.h) != null && (logExtraData = c620530OFk.LIZLLL) != null) {
            enterScene = logExtraData.getEnterScene();
        } else {
            enterScene = null;
        }
        if (!ExplainPlaybackUtils.LIZLLL() && !ExplainPlaybackUtils.LJ(enterScene)) {
            ExplainPlaybackViewModel explainPlaybackViewModel2 = this.b;
            if (explainPlaybackViewModel2 != null) {
                C2308241FGp.LIZ(explainPlaybackViewModel2, C620230OEg.LIZ(getQContext()), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.playback.video.ExplainPlaybackVideoPresenter.onBind.3
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C0OF1) obj).LJIILIIL;
                    }
                }, new ALambdaS487S0200000_14(this, frameLayout, 30));
            }
        } else {
            ExplainPlaybackViewModel explainPlaybackViewModel3 = this.b;
            if (explainPlaybackViewModel3 != null) {
                C2308241FGp.LIZ(explainPlaybackViewModel3, C620230OEg.LIZ(getQContext()), new MutablePropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.playback.video.ExplainPlaybackVideoPresenter.onBind.1
                    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
                    public Object get(Object obj) {
                        return ((C0OF1) obj).LIZJ;
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
                    public void set(Object obj, Object obj2) {
                        ((C0OF1) obj).LIZJ = (C0OFQ) obj2;
                    }
                }, new ALambdaS487S0200000_14(this, frameLayout, 29));
            }
        }
        ExplainPlaybackVideoViewModel explainPlaybackVideoViewModel = this.c;
        if (explainPlaybackVideoViewModel != null) {
            C2308241FGp.LIZ(explainPlaybackVideoViewModel, C620230OEg.LIZ(getQContext()), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.playback.video.ExplainPlaybackVideoPresenter.onBind.5
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Float.valueOf(((C0OF2) obj).LIZJ);
                }
            }, new ALambdaS898S0100000_14(this, 118));
        }
        ExplainPlaybackVideoViewModel explainPlaybackVideoViewModel2 = this.c;
        if (explainPlaybackVideoViewModel2 != null) {
            C2330211G3c.LIZJ(explainPlaybackVideoViewModel2, C620230OEg.LIZ(getQContext()), Reflection.getOrCreateKotlinClass(C0OF5.class), new ALambdaS898S0100000_14(this, 119));
        }
        ExplainPlaybackVideoViewModel explainPlaybackVideoViewModel3 = this.c;
        if (explainPlaybackVideoViewModel3 != null) {
            C2330211G3c.LIZJ(explainPlaybackVideoViewModel3, C620230OEg.LIZ(getQContext()), Reflection.getOrCreateKotlinClass(C0OF8.class), new ALambdaS898S0100000_14(this, 120));
        }
        ExplainPlaybackVideoViewModel explainPlaybackVideoViewModel4 = this.c;
        if (explainPlaybackVideoViewModel4 != null) {
            C2330211G3c.LIZJ(explainPlaybackVideoViewModel4, C620230OEg.LIZ(getQContext()), Reflection.getOrCreateKotlinClass(C0OFA.class), new ALambdaS898S0100000_14(this, BuildConfig.VERSION_CODE));
        }
        ExplainPlaybackVideoViewModel explainPlaybackVideoViewModel5 = this.c;
        if (explainPlaybackVideoViewModel5 != null) {
            C2330211G3c.LIZJ(explainPlaybackVideoViewModel5, C620230OEg.LIZ(getQContext()), Reflection.getOrCreateKotlinClass(C0OF9.class), new ALambdaS898S0100000_14(this, 112));
        }
        ExplainPlaybackViewModel explainPlaybackViewModel4 = this.b;
        if (explainPlaybackViewModel4 != null) {
            C2330211G3c.LIZJ(explainPlaybackViewModel4, getQContext().lifecycleOwner(), Reflection.getOrCreateKotlinClass(C620490OFg.class), new ALambdaS898S0100000_14(this, 113));
        }
        ExplainPlaybackViewModel explainPlaybackViewModel5 = this.b;
        if (explainPlaybackViewModel5 != null) {
            C2330211G3c.LIZJ(explainPlaybackViewModel5, getQContext().lifecycleOwner(), Reflection.getOrCreateKotlinClass(C620500OFh.class), new ALambdaS898S0100000_14(this, 114));
        }
        ExplainPlaybackViewModel explainPlaybackViewModel6 = this.b;
        if (explainPlaybackViewModel6 != null) {
            C2330211G3c.LIZJ(explainPlaybackViewModel6, getQContext().lifecycleOwner(), Reflection.getOrCreateKotlinClass(C0OFW.class), new ALambdaS898S0100000_14(this, 115));
        }
        ExplainPlaybackViewModel explainPlaybackViewModel7 = this.b;
        if (explainPlaybackViewModel7 != null) {
            C2330211G3c.LIZJ(explainPlaybackViewModel7, getQContext().lifecycleOwner(), Reflection.getOrCreateKotlinClass(C0OFT.class), new ALambdaS898S0100000_14(this, 116));
        }
        ExplainPlaybackViewModel explainPlaybackViewModel8 = this.b;
        if (explainPlaybackViewModel8 != null) {
            C2330211G3c.LIZJ(explainPlaybackViewModel8, getQContext().lifecycleOwner(), Reflection.getOrCreateKotlinClass(C620520OFj.class), new ALambdaS898S0100000_14(this, 117));
        }
    }

    @Override // com.bytedance.android.shopping.api.playback.IECVideoListener
    public final void onVideoSizeChanged(int i, int i2) {
        IECVideoListener.DefaultImpls.onVideoSizeChanged(this, i, i2);
    }

    @Override // com.bytedance.android.shopping.api.playback.IECVideoListener
    public final void onProgressUpdate(int i, int i2) {
        IECVideoListener.DefaultImpls.onProgressUpdate(this, i, i2);
        ExplainPlaybackVideoViewModel explainPlaybackVideoViewModel = this.c;
        if (explainPlaybackVideoViewModel != null) {
            C2330211G3c.LIZLLL(explainPlaybackVideoViewModel, new C0OF7(i, i2));
        }
    }

    @Override // com.bytedance.android.shopping.api.playback.IECVideoListener
    public final void onError(Integer num, String str) {
        ExplainPlaybackVideoInfo explainPlaybackVideoInfo;
        ExplainPlaybackVideoInfo explainPlaybackVideoInfo2;
        IECVideoListener.DefaultImpls.onError(this, num, str);
        ExplainPlaybackViewModel explainPlaybackViewModel = this.b;
        String videoId = null;
        if (explainPlaybackViewModel != null) {
            C0OFP c0ofp = this.a;
            if (c0ofp != null) {
                explainPlaybackVideoInfo = c0ofp.LIZJ;
            } else {
                explainPlaybackVideoInfo = null;
            }
            if (explainPlaybackViewModel.el1(explainPlaybackVideoInfo)) {
                C0OFP c0ofp2 = this.a;
                if (c0ofp2 != null && (explainPlaybackVideoInfo2 = c0ofp2.LIZJ) != null) {
                    videoId = explainPlaybackVideoInfo2.getVideoId();
                }
                C0OFO.LIZ(videoId);
                ExplainPlaybackViewModel explainPlaybackViewModel2 = this.b;
                if (explainPlaybackViewModel2 != null) {
                    explainPlaybackViewModel2.gl1();
                }
                C0OFF.LIZIZ(num, "play_error", str);
                return;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError:");
        if (str == null) {
            str = "";
        }
        sb.append(str);
        C620210OEe.LIZIZ("ExplainPlaybackVideoPresenter", StringBuilderCache.release(sb));
        LLJLLL(false);
        ExplainPlaybackViewModel explainPlaybackViewModel3 = this.b;
        if (explainPlaybackViewModel3 != null) {
            C2330211G3c.LIZLLL(explainPlaybackViewModel3, new C0OFX(PluginResourcesKt.string(getQContext().context(), R.string.__res_0x7f1127b0)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0209 A[PHI: r4
      0x0209: PHI (r4v2 boolean) = (r4v1 boolean), (r4v5 boolean), (r4v5 boolean) binds: [B:120:0x0206, B:104:0x01e1, B:106:0x01e5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJLIL(X.C0OFQ r10, android.widget.FrameLayout r11) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.livecommerce.playback.video.ExplainPlaybackVideoPresenter.LLJLIL(X.0OFQ, android.widget.FrameLayout):void");
    }
}
