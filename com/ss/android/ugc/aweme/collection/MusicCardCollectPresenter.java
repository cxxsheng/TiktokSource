package com.ss.android.ugc.aweme.collection;

import X.C0G0A;
import X.C0G63;
import X.C1335550kkY;
import X.C1348680l5j;
import X.C1348700l5l;
import X.C144W;
import X.C16EO;
import X.C2265751DfW;
import Y.ACListenerS42S0100000_4;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.experiment.FeedRightActionOptAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.experiment.LeftHandEnlargeAb;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.managers.genre.CollectPadUISizeManager;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.FeedRightMenuEnlargeHelper;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.zoominsizemanager.CollectUISizeManager;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.platform.collect.base.CollectClient;
import com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS298S0300000_24;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public final class MusicCardCollectPresenter extends C1348700l5l {
    public final C144W u = new C144W();
    public boolean v;
    public final String w;
    public final Lazy x;
    public final List<Function0<Unit>> y;

    public final CollectClient<C0G0A, C0G63, FeedCollectView, BaseResponse> LJJJIL() {
        return (CollectClient) this.x.getValue();
    }

    public MusicCardCollectPresenter() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feed_expose_collect");
        sb.append(hashCode());
        this.w = StringBuilderCache.release(sb);
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 89));
        this.y = new ArrayList();
    }

    @Override // X.C1348700l5l
    public final void LJJIZ() {
        Iterator<Function0<Unit>> it = this.y.iterator();
        while (it.hasNext()) {
            it.next().invoke();
        }
        ((ArrayList) this.y).clear();
        EventBusWrapper.unregister(this);
        C144W c144w = this.u;
        c144w.getClass();
        EventBusWrapper.unregister(c144w);
    }

    @Override // X.C1348700l5l
    public final void LJJIJIL(VideoItemParams videoItemParams) {
        super.LJJIJIL(videoItemParams);
    }

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM == null) {
            return;
        }
        feedItemFragmentVM.b.observe(fragment, new Observer() { // from class: X.0l5d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                if (!((Boolean) obj).booleanValue()) {
                    C19270310Kk.LIZIZ.LJIIL();
                    C19512111Fk.LIZIZ.onFeedItemUnselected();
                }
            }
        });
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEventPadKeyEvent(C1348680l5j c1348680l5j) {
        if (c1348680l5j != null && c1348680l5j.LIZ == 31 && TextUtils.equals(c1348680l5j.LIZIZ, C16EO.LIZIZ(this.h))) {
            try {
                CollectClient.LJIIIIZZ(LJJJIL(), CollectClient.From.ON_EVENT_PAD_KEY_EVENT);
                ALog.i("MusicCardFeedCollectPresenter", "c key press, collect");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.col1.mus15", "oepadke", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("c key press, collect fail, error msg: ");
                sb.append(th.getMessage());
                ALog.e("MusicCardFeedCollectPresenter", StringBuilderCache.release(sb));
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMusicEvent(C1335550kkY c1335550kkY) {
        String mid;
        boolean z;
        ICollectEventManager.CollectEventReason collectEventReason;
        if (c1335550kkY == null || Intrinsics.areEqual(c1335550kkY.LIZJ, this.w)) {
            return;
        }
        String mid2 = c1335550kkY.LIZIZ.convertToMusic().getMid();
        Music music = this.h.getMusic();
        if (music != null) {
            mid = music.getMid();
        } else {
            mid = null;
        }
        if (!TextUtils.equals(mid2, mid)) {
            return;
        }
        int i = 1;
        if (c1335550kkY.LIZ == 1) {
            z = true;
        } else {
            z = false;
        }
        if (LJJJIL().LIZLLL() == z) {
            return;
        }
        try {
            Aweme mAweme = this.h;
            Intrinsics.checkNotNullExpressionValue(mAweme, "mAweme");
            C0G63 c0g63 = new C0G63(mAweme);
            c0g63.LIZJ(z);
            long jLIZIZ = c0g63.LIZIZ.LIZIZ();
            if (!z) {
                i = -1;
            }
            c0g63.LIZ(jLIZIZ + i);
            if (!z) {
                collectEventReason = ICollectEventManager.CollectEventReason.UN_COLLECT;
            } else {
                collectEventReason = ICollectEventManager.CollectEventReason.COLLECT;
            }
            CollectClient<C0G0A, C0G63, FeedCollectView, BaseResponse> collectClientLJJJIL = LJJJIL();
            C0G0A c0g0a = c0g63.LIZIZ;
            String str = c1335550kkY.LIZJ;
            Intrinsics.checkNotNullExpressionValue(str, "getFrom(...)");
            collectClientLJJJIL.onCollectEvent(c0g0a, collectEventReason, str);
            ALog.i("MusicCardFeedCollectPresenter", "c key press, collect");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.col1.mus15", "omue", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("c key press, collect fail, error msg: ");
            sb.append(th.getMessage());
            ALog.e("MusicCardFeedCollectPresenter", StringBuilderCache.release(sb));
        }
    }

    @Override // X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams videoItemParams) {
        final View viewLJJIJL;
        if (videoItemParams == null) {
            return;
        }
        EventBusWrapper.register(this);
        C144W c144w = this.u;
        c144w.getClass();
        EventBusWrapper.register(c144w);
        Aweme aweme = videoItemParams.getAweme();
        if (aweme == null) {
            return;
        }
        CollectClient<C0G0A, C0G63, FeedCollectView, BaseResponse> collectClientLJJJIL = LJJJIL();
        FeedCollectView feedCollectView = new FeedCollectView(getQuery(), aweme, null, null);
        if (!C2265751DfW.LIZIZ.LIZJ() && !FeedLargeScreenAdaption.LIZJ()) {
            feedCollectView.setTextSize(CollectUISizeManager.Companion.LIZ());
        } else {
            feedCollectView.setTextSize(CollectPadUISizeManager.Companion.LIZ(feedCollectView.context()));
        }
        feedCollectView.setShadow(this.h.isAd());
        C0G63 c0g63 = new C0G63(aweme);
        String mEventType = this.i;
        Intrinsics.checkNotNullExpressionValue(mEventType, "mEventType");
        collectClientLJJJIL.LIZ(feedCollectView, c0g63, mEventType, "feed_button", getQContext().lifecycleOwner());
        aweme.isCollected();
        ((ArrayList) this.y).add(LJJJIL().LJFF(new MusicCardCollectPresenter$initClient$2(this)));
        ((ArrayList) this.y).add(new ALambdaS859S0100000_28(this, 90));
        getQuery().LJJ(new ALambdaS298S0300000_24(this, view, aweme, 5));
        if (LeftHandEnlargeAb.LIZIZ("favorite") && Intrinsics.areEqual("homepage_hot", this.i) && (viewLJJIJL = getQuery().LJIIJ(R.id.d68).LJIJJLI().LJJIJL()) != null) {
            final boolean zLIZIZ = FeedRightMenuEnlargeHelper.LIZIZ();
            Runnable runnable = new Runnable() { // from class: X.0e2Z
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (zLIZIZ || (FeedRightActionOptAB.LIZ() && this.h.isAd())) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJIJL, new ACListenerS42S0100000_4(this, 179));
                        View view2 = viewLJJIJL;
                        this.getClass();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view2, null);
                        View view3 = viewLJJIJL;
                        this.getClass();
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view3, null);
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJIJL, null);
                    viewLJJIJL.setClickable(false);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewLJJIJL, null);
                    viewLJJIJL.setLongClickable(false);
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewLJJIJL, null);
                }
            };
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                runnable.run();
            } else {
                TimonTransmit.android_view_View_post(viewLJJIJL, runnable);
            }
        }
    }
}
