package com.ss.android.ugc.aweme.lvtheater.banner;

import X.C072D;
import X.C073G;
import X.C09E0;
import X.C09J1;
import X.C1111104Gc;
import X.C2127608Fb;
import X.C2227308hI;
import X.C2362191HSc;
import X.C922340a05;
import X.C941360aUl;
import X.C941380aUn;
import X.InterfaceC525460KcP;
import X.InterfaceC941450aUu;
import X.InterfaceC941460aUv;
import Y.AConsumerS109S0100000_22;
import Y.AObjectS160S0100000_22;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.replay.player.ReplayVideoPlayerHelper;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.IReplayExternalVideoService;
import com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.banner.BannerData;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeBasicInfo;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeVideo;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeVideoModelContainer;
import com.ss.android.ugc.aweme.feed.model.live.vs.ReplayPaidInfo;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardActionHandler;
import com.ss.android.ugc.aweme.lvideo.EntItemBaseInfo;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvtheater.LVTRecordBannerData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.entity.PlayEntity;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LVTLiveReplayBannerViewHolder extends AbsLVTLiveBannerViewHolder {
    public final DuxImageView A;
    public Episode B;
    public boolean C;
    public long D;
    public long E;
    public Disposable F;
    public IReplayPlayerHelper G;
    public final LVTLiveReplayBannerViewHolder$playListener$1 H;
    public final AObjectS160S0100000_22 I;

    /* renamed from: J, reason: collision with root package name */
    public final AObjectS160S0100000_22 f11170J;

    /* renamed from: t, reason: collision with root package name */
    public final FrameLayout f11171t;
    public final SmartImageView u;
    public final DuxTextView v;
    public final DuxTextView w;
    public final View x;
    public final DuxTextView y;
    public final DuxTextView z;

    @Override // com.ss.android.ugc.aweme.lvtheater.banner.AbsLVTLiveBannerViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.lvtheater.banner.AbsLVTLiveBannerViewHolder
    public final DuxImageView l2() {
        return this.A;
    }

    public final void s2() {
        ReplayVideoPlayerHelper replayVideoPlayerHelperLIZ;
        if (this.G == null) {
            IReplayExternalVideoService replayVideoPlayerService = Live.getService().getReplayVideoPlayerService();
            if (replayVideoPlayerService != null) {
                FrameLayout playerContainer = this.f11171t;
                Intrinsics.checkNotNullExpressionValue(playerContainer, "playerContainer");
                replayVideoPlayerHelperLIZ = replayVideoPlayerService.LIZ(playerContainer);
            } else {
                replayVideoPlayerHelperLIZ = null;
            }
            this.G = replayVideoPlayerHelperLIZ;
        }
    }

    @Override // com.ss.android.ugc.aweme.lvtheater.banner.AbsLVTLiveBannerViewHolder
    public final void release() {
        long j = 0;
        this.D = 0L;
        this.E = 0L;
        this.C = false;
        IReplayPlayerHelper iReplayPlayerHelper = this.G;
        if (iReplayPlayerHelper != null) {
            iReplayPlayerHelper.pause();
        }
        IReplayPlayerHelper iReplayPlayerHelper2 = this.G;
        if (iReplayPlayerHelper2 != null) {
            iReplayPlayerHelper2.release();
        }
        this.G = null;
        Disposable disposable = this.F;
        if (disposable != null) {
            disposable.dispose();
        }
        this.F = null;
        Episode episode = this.B;
        if (episode != null) {
            j = episode.id;
        }
        C2127608Fb.LIZ(j);
    }

    @Override // com.ss.android.ugc.aweme.lvtheater.banner.AbsLVTLiveBannerViewHolder
    public final void stopPlay() {
        IReplayPlayerHelper iReplayPlayerHelper;
        if (this.C) {
            t2(true);
        }
        IReplayPlayerHelper iReplayPlayerHelper2 = this.G;
        if (iReplayPlayerHelper2 != null) {
            iReplayPlayerHelper2.pause();
        }
        Context context = this.itemView.getContext();
        if (context != null && (iReplayPlayerHelper = this.G) != null) {
            iReplayPlayerHelper.LLIIIZ(context, this.H);
        }
        this.C = false;
        Disposable disposable = this.F;
        if (disposable != null) {
            disposable.dispose();
        }
        this.F = null;
    }

    public final void u2() {
        ReplayPaidInfo replayPaidInfo;
        ReplayPaidInfo replayPaidInfo2;
        ReplayPaidInfo replayPaidInfo3;
        DuxTextView duxTextView = this.w;
        if (duxTextView != null) {
            duxTextView.setVisibility(0);
        }
        Episode episode = this.B;
        if (episode != null) {
            replayPaidInfo = episode.replayPaidInfo;
        } else {
            replayPaidInfo = null;
        }
        if (replayPaidInfo != null && episode != null && (replayPaidInfo2 = episode.replayPaidInfo) != null && replayPaidInfo2.isPaidEpisode()) {
            View view = this.x;
            if (view != null) {
                view.setVisibility(0);
            }
            Episode episode2 = this.B;
            if (episode2 != null && (replayPaidInfo3 = episode2.replayPaidInfo) != null && replayPaidInfo3.hasViewRight()) {
                DuxTextView duxTextView2 = this.z;
                if (duxTextView2 != null) {
                    duxTextView2.setVisibility(8);
                }
                DuxTextView duxTextView3 = this.y;
                if (duxTextView3 != null) {
                    duxTextView3.setVisibility(0);
                }
                DuxTextView duxTextView4 = this.y;
                if (duxTextView4 != null) {
                    duxTextView4.setText("已购买");
                    return;
                }
                return;
            }
            DuxTextView duxTextView5 = this.z;
            if (duxTextView5 != null) {
                duxTextView5.setVisibility(0);
            }
            DuxTextView duxTextView6 = this.y;
            if (duxTextView6 == null) {
                return;
            }
            duxTextView6.setVisibility(8);
            return;
        }
        View view2 = this.x;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.lvtheater.banner.AbsLVTLiveBannerViewHolder
    public final void m2() {
        long j;
        IReplayPlayerHelper iReplayPlayerHelper;
        HashMap mapLIZJ = C941360aUl.LIZJ(this.B);
        mapLIZJ.put("enter_from_merge", "lvideo_page");
        mapLIZJ.put("enter_method", "focusmap_banner");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_replay_video_window_cover_click", mapLIZJ, "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "mobReplayPreviewWindowCardClick", "(Lcom/ss/android/ugc/aweme/feed/model/live/vs/Episode;)V", "0");
        C2362191HSc videoSnapshotInfo = null;
        if (this.C && (iReplayPlayerHelper = this.G) != null && iReplayPlayerHelper.getVideoSnapshotInfo() != null) {
            IReplayPlayerHelper iReplayPlayerHelper2 = this.G;
            if (iReplayPlayerHelper2 != null) {
                videoSnapshotInfo = iReplayPlayerHelper2.getVideoSnapshotInfo();
            }
            C072D.LIZ = videoSnapshotInfo;
            IReplayPlayerHelper iReplayPlayerHelper3 = this.G;
            if (iReplayPlayerHelper3 != null) {
                iReplayPlayerHelper3.setReleaseEnable(false);
            }
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            LiveDistributeCardActionHandler.LIZLLL(context, this.B, "lvideo_page", "focusmap_banner", true, null);
        } else {
            IReplayPlayerHelper iReplayPlayerHelper4 = this.G;
            if (iReplayPlayerHelper4 != null) {
                iReplayPlayerHelper4.setReleaseEnable(true);
            }
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            LiveDistributeCardActionHandler.LIZJ(context2, this.B, "lvideo_page", "focusmap_banner", null);
        }
        this.C = false;
        t2(true);
        Episode episode = this.B;
        if (episode != null) {
            j = episode.id;
        } else {
            j = 0;
        }
        C2127608Fb.LIZ(j);
    }

    @Override // com.ss.android.ugc.aweme.lvtheater.banner.AbsLVTLiveBannerViewHolder
    public final void LIZLLL() {
        EntItemStruct blockItem;
        int i;
        long j;
        String string;
        String string2;
        String string3;
        String str;
        MutableLiveData<Integer> mutableLiveDataLLIIIILZ;
        MutableLiveData<Long> replayPaidCountDown;
        Context context;
        IReplayPlayerHelper iReplayPlayerHelper;
        String str2;
        long j2;
        long j3;
        String string4;
        ReplayPaidInfo replayPaidInfo;
        String json;
        EpisodeVideo episodeVideo;
        EpisodeVideoModelContainer episodeVideoModelContainer;
        EpisodeBasicInfo episodeBasicInfo;
        EntItemStruct blockItem2;
        int bannerItemSize;
        if (this.C) {
            return;
        }
        HashMap mapLIZJ = C941360aUl.LIZJ(this.B);
        mapLIZJ.put("enter_from_merge", "lvideo_page");
        mapLIZJ.put("enter_method", "focusmap_banner");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_replay_video_window_show", mapLIZJ, "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "mobReplayPreviewWindowCardShow", "(Lcom/ss/android/ugc/aweme/feed/model/live/vs/Episode;)V", "0");
        HashMap mapLIZJ2 = C941360aUl.LIZJ(this.B);
        mapLIZJ2.put("enter_from_merge", "lvideo_page");
        mapLIZJ2.put("enter_method", "focusmap_banner");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_replay_video_show", mapLIZJ2, "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "mobReplayPreviewCardShow", "(Lcom/ss/android/ugc/aweme/feed/model/live/vs/Episode;)V", "0");
        C09J1 c09j1 = this.p;
        String str3 = null;
        if (c09j1 != null) {
            blockItem = c09j1.getBlockItem();
        } else {
            blockItem = null;
        }
        int currentPosition = getCurrentPosition();
        C09J1 c09j12 = this.p;
        int i2 = 0;
        if (c09j12 != null && (bannerItemSize = c09j12.getBannerItemSize()) != 0) {
            i = (currentPosition + bannerItemSize) % bannerItemSize;
        } else {
            i = 0;
        }
        C941360aUl.LJ(blockItem, i, this.n);
        C09J1 c09j13 = this.p;
        if (c09j13 != null && (blockItem2 = c09j13.getBlockItem()) != null && Intrinsics.areEqual(blockItem2.isAutoPlay(), Boolean.FALSE)) {
            return;
        }
        Episode episode = this.B;
        long j4 = 0;
        if (episode != null) {
            j = episode.id;
        } else {
            j = 0;
        }
        C941380aUn.LIZLLL(j, "lvt", "replay", true);
        this.D = System.currentTimeMillis();
        HashMap map = new HashMap();
        map.put("ticket_entrance", "paidlive_window_tryend_card_replay");
        map.put("enter_from_merge", "lvideo_page");
        map.put("enter_method", "focusmap_banner");
        map.put("ticket_entrance", "focusmap_banner");
        map.put("from_content_type", "live_replay");
        Episode episode2 = this.B;
        String str4 = "";
        if (episode2 == null || (string = Long.valueOf(episode2.id).toString()) == null) {
            string = "";
        }
        map.put("from_content_id", string);
        Episode episode3 = this.B;
        if (episode3 == null || (string2 = Long.valueOf(episode3.id).toString()) == null) {
            string2 = "";
        }
        map.put("paid_episode_id", string2);
        Episode episode4 = this.B;
        if (episode4 == null || (string3 = Long.valueOf(episode4.ownerUserId).toString()) == null) {
            string3 = "";
        }
        map.put("from_author_id", string3);
        Episode episode5 = this.B;
        if (episode5 != null && (episodeBasicInfo = episode5.episodeBasicInfo) != null && episodeBasicInfo.isUgc()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("is_vs", str);
        Episode episode6 = this.B;
        if (episode6 != null) {
            str3 = episode6.seasonId;
        }
        map.put("vs_season_id", String.valueOf(str3));
        s2();
        IReplayPlayerHelper iReplayPlayerHelper2 = this.G;
        if (iReplayPlayerHelper2 != null) {
            iReplayPlayerHelper2.setMute(((Boolean) this.j.isMuted().getValue()).booleanValue());
        }
        IReplayPlayerHelper iReplayPlayerHelper3 = this.G;
        if (iReplayPlayerHelper3 != null) {
            iReplayPlayerHelper3.setReleaseEnable(true);
        }
        IReplayPlayerHelper iReplayPlayerHelper4 = this.G;
        if (iReplayPlayerHelper4 != null) {
            Episode episode7 = this.B;
            if (episode7 == null || (episodeVideo = episode7.video) == null || (episodeVideoModelContainer = episodeVideo.playInfo) == null || (str2 = episodeVideoModelContainer.json) == null) {
                str2 = "";
            }
            if (episode7 != null) {
                j2 = episode7.id;
            } else {
                j2 = 0;
            }
            long jLIZIZ = C2127608Fb.LIZIZ(j2);
            Episode episode8 = this.B;
            if (episode8 != null) {
                j3 = episode8.roomId;
                j4 = episode8.id;
            } else {
                j3 = 0;
            }
            if (episode8 == null || (string4 = Long.valueOf(episode8.ownerUserId).toString()) == null) {
                string4 = "";
            }
            Episode episode9 = this.B;
            if (episode9 != null && (replayPaidInfo = episode9.replayPaidInfo) != null && (json = GsonProtectorUtils.toJson(C09E0.LIZ(), replayPaidInfo)) != null) {
                str4 = json;
            }
            iReplayPlayerHelper4.LLII("lvideo_theater", str2, jLIZIZ, j3, j4, string4, null, str4, map, this.f11166m);
        }
        IReplayPlayerHelper iReplayPlayerHelper5 = this.G;
        if (iReplayPlayerHelper5 != null) {
            C073G c073g = new C073G();
            Episode episode10 = this.B;
            if (episode10 == null || episode10.style != 2) {
                i2 = 2;
            }
            c073g.b = i2;
            iReplayPlayerHelper5.setPlayerConfiger(c073g);
        }
        View view = this.itemView;
        if (view != null && (context = view.getContext()) != null && (iReplayPlayerHelper = this.G) != null) {
            iReplayPlayerHelper.LLIIIL(context, this.H);
        }
        IReplayPlayerHelper iReplayPlayerHelper6 = this.G;
        if (iReplayPlayerHelper6 != null && (replayPaidCountDown = iReplayPlayerHelper6.getReplayPaidCountDown()) != null) {
            replayPaidCountDown.observe(this.i.getViewLifecycleOwner(), this.I);
        }
        IReplayPlayerHelper iReplayPlayerHelper7 = this.G;
        if (iReplayPlayerHelper7 != null && (mutableLiveDataLLIIIILZ = iReplayPlayerHelper7.LLIIIILZ()) != null) {
            mutableLiveDataLLIIIILZ.observe(this.i.getViewLifecycleOwner(), this.f11170J);
        }
    }

    @Override // com.ss.android.ugc.aweme.lvtheater.banner.AbsLVTLiveBannerViewHolder
    public final void o2(boolean z) {
        IReplayPlayerHelper iReplayPlayerHelper = this.G;
        if (iReplayPlayerHelper != null) {
            iReplayPlayerHelper.setMute(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.lvtheater.banner.AbsLVTLiveBannerViewHolder
    public final void j2(UrlModel urlModel) {
        if (urlModel == null) {
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        lightenImageRequestBuilderLoad.placeholder(R.color.__res_0x7f060091);
        lightenImageRequestBuilderLoad.into(this.u);
        lightenImageRequestBuilderLoad.display();
    }

    public final void t2(boolean z) {
        if (this.D > 0) {
            this.E += System.currentTimeMillis() - this.D;
        }
        this.D = 0L;
        if (z) {
            Episode episode = this.B;
            long j = this.E;
            if (j > 0) {
                HashMap mapLIZJ = C941360aUl.LIZJ(episode);
                mapLIZJ.put("duration", String.valueOf(j));
                mapLIZJ.put("enter_from_merge", "lvideo_page");
                mapLIZJ.put("enter_method", "focusmap_banner");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_replay_video_window_duration_v2", mapLIZJ, "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "mobReplayPreviewWindowCardDuration", "(Lcom/ss/android/ugc/aweme/feed/model/live/vs/Episode;J)V", "0");
            }
            this.E = 0L;
        }
    }

    @Override // com.ss.android.ugc.aweme.lvtheater.banner.AbsLVTLiveBannerViewHolder, com.bytedance.dux.banner.BannerViewHolder
    public final void onBind(BannerData data) {
        String title;
        EntItemBaseInfo baseInfo;
        Intrinsics.checkNotNullParameter(data, "data");
        if ((data instanceof LVTRecordBannerData) && ((LVTRecordBannerData) data).isAvaliable()) {
            super.onBind(data);
            LVTRecordBannerData lVTRecordBannerData = (LVTRecordBannerData) data;
            this.B = lVTRecordBannerData.provideEpisode();
            DuxTextView duxTextView = this.v;
            if (duxTextView != null) {
                EntItemStruct blockItem = lVTRecordBannerData.getBlockItem();
                if (blockItem == null || (baseInfo = blockItem.getBaseInfo()) == null || (title = baseInfo.getTitle()) == null) {
                    title = "";
                }
                duxTextView.setText(title);
            }
            s2();
            u2();
            if (this.f11166m) {
                DuxTextView duxTextView2 = this.w;
                if (duxTextView2 != null) {
                    C1111104Gc.LIZJ(duxTextView2, 12.0f);
                }
                DuxTextView duxTextView3 = this.z;
                if (duxTextView3 != null) {
                    C1111104Gc.LIZJ(duxTextView3, 12.0f);
                }
                DuxTextView duxTextView4 = this.y;
                if (duxTextView4 != null) {
                    C1111104Gc.LIZJ(duxTextView4, 12.0f);
                }
                DuxTextView duxTextView5 = this.v;
                if (duxTextView5 != null) {
                    duxTextView5.setTextSize(2, 14.0f);
                }
                DuxImageView duxImageView = this.A;
                if (duxImageView != null) {
                    ViewGroup.LayoutParams layoutParams = duxImageView.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = DuxUnitExtensionKt.LJ(20);
                        layoutParams.height = DuxUnitExtensionKt.LJ(20);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v29, types: [com.ss.android.ugc.aweme.lvtheater.banner.LVTLiveReplayBannerViewHolder$playListener$1] */
    public LVTLiveReplayBannerViewHolder(View itemView, Fragment fragment, InterfaceC525460KcP muteStatus, InterfaceC941450aUu bannerVM, InterfaceC941460aUv dataVM, boolean z, HashMap<String, String> logParams) {
        super(itemView, fragment, muteStatus, bannerVM, dataVM, z, logParams);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(muteStatus, "muteStatus");
        Intrinsics.checkNotNullParameter(bannerVM, "bannerVM");
        Intrinsics.checkNotNullParameter(dataVM, "dataVM");
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        this.f11171t = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iva);
        this.u = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mm6);
        this.v = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1rx_res_0x7f0ab492);
        this.w = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1rw_res_0x7f0ab491);
        this.x = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pdd);
        this.y = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1ru_res_0x7f0ab48f);
        this.z = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1rv_res_0x7f0ab490);
        this.A = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mm5);
        this.H = new IVideoPlayListener.Stub() { // from class: com.ss.android.ugc.aweme.lvtheater.banner.LVTLiveReplayBannerViewHolder$playListener$1
            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPause(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onVideoPause(videoStateInquirer, playEntity);
                this.a.C = false;
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                long j;
                super.onRenderStart(videoStateInquirer, playEntity);
                final LVTLiveReplayBannerViewHolder lVTLiveReplayBannerViewHolder = this.a;
                lVTLiveReplayBannerViewHolder.C = true;
                SmartImageView smartImageView = lVTLiveReplayBannerViewHolder.u;
                if (smartImageView != null) {
                    C922340a05.LIZJ(smartImageView, new AnimatorListenerAdapter() { // from class: X.0aUs
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            lVTLiveReplayBannerViewHolder.u.setVisibility(8);
                        }
                    });
                }
                lVTLiveReplayBannerViewHolder.A.setVisibility(0);
                HashMap mapLIZJ = C941360aUl.LIZJ(this.a.B);
                mapLIZJ.put("enter_from_merge", "lvideo_page");
                mapLIZJ.put("enter_method", "focusmap_banner");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_replay_video_window_play", mapLIZJ, "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "mobReplayPreviewWindowCardPlay", "(Lcom/ss/android/ugc/aweme/feed/model/live/vs/Episode;)V", "0");
                Episode episode = this.a.B;
                if (episode != null) {
                    j = episode.id;
                } else {
                    j = 0;
                }
                C941380aUn.LIZJ(j, System.currentTimeMillis() - this.a.D, "lvt", "replay", true);
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onVideoCompleted(videoStateInquirer, playEntity);
                final LVTLiveReplayBannerViewHolder lVTLiveReplayBannerViewHolder = this.a;
                lVTLiveReplayBannerViewHolder.C = false;
                lVTLiveReplayBannerViewHolder.A.setVisibility(0);
                SmartImageView smartImageView = lVTLiveReplayBannerViewHolder.u;
                if (smartImageView != null) {
                    C922340a05.LIZ(smartImageView, new AnimatorListenerAdapter() { // from class: X.0aUt
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            lVTLiveReplayBannerViewHolder.u.setVisibility(0);
                        }
                    });
                }
                if (this.a.isSelected()) {
                    Disposable disposable = this.a.F;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    LVTLiveReplayBannerViewHolder lVTLiveReplayBannerViewHolder2 = this.a;
                    lVTLiveReplayBannerViewHolder2.F = null;
                    lVTLiveReplayBannerViewHolder2.F = Observable.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this.a, 624), 239));
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
                long j;
                super.onProgressUpdate(videoStateInquirer, playEntity, i, i2);
                Episode episode = this.a.B;
                if (episode != null) {
                    j = episode.id;
                } else {
                    j = 0;
                }
                C2127608Fb.LIZJ(j, i, i2);
            }
        };
        this.I = new AObjectS160S0100000_22(this, 246);
        this.f11170J = new AObjectS160S0100000_22(this, 247);
    }
}
