package com.ss.android.ugc.aweme.lvtheater.banner;

import X.C07V1;
import X.C09J1;
import X.C0ZP5;
import X.C1111104Gc;
import X.C2227308hI;
import X.C509980JsX;
import X.C922340a05;
import X.C941270aUc;
import X.C941350aUk;
import X.C941360aUl;
import X.C941380aUn;
import X.InterfaceC525460KcP;
import X.InterfaceC941450aUu;
import X.InterfaceC941460aUv;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter;
import com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.dux.banner.BannerData;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardActionHandler;
import com.ss.android.ugc.aweme.live.player.LivePlayHelper;
import com.ss.android.ugc.aweme.lvideo.EntItemBaseInfo;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvtheater.LVTLiveBannerData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS92S0110000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LVTLivePlayingBannerViewHolder extends AbsLVTLiveBannerViewHolder {
    public final DuxTextView A;
    public final DuxTextView B;
    public final DuxImageView C;
    public Room D;
    public LivePlayHelper E;
    public Disposable F;
    public boolean G;
    public boolean H;
    public long I;

    /* renamed from: J, reason: collision with root package name */
    public long f11167J;
    public long K;
    public IPaidLivePresenter L;
    public final LVTLivePlayingBannerViewHolder$paidLiveCallback$1 M;
    public IMessageManager N;

    /* renamed from: O, reason: collision with root package name */
    public final C941270aUc f11168O;

    /* renamed from: t, reason: collision with root package name */
    public final String f11169t;
    public final FrameLayout u;
    public final SmartImageView v;
    public final DuxTextView w;
    public final DuxTextView x;
    public final FrameLayout y;
    public final View z;

    @Override // com.ss.android.ugc.aweme.lvtheater.banner.AbsLVTLiveBannerViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.ss.android.ugc.aweme.lvtheater.banner.AbsLVTLiveBannerViewHolder
    public final DuxImageView l2() {
        return this.C;
    }

    public final void u2() {
        DuxImageView duxImageView = this.C;
        if (duxImageView != null) {
            duxImageView.setVisibility(0);
        }
        SmartImageView smartImageView = this.v;
        if (smartImageView != null) {
            C922340a05.LIZ(smartImageView, new AnimatorListenerAdapter() { // from class: X.0aUe
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.v.setVisibility(0);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.lvtheater.banner.AbsLVTLiveBannerViewHolder
    public final void m2() {
        HashMap mapLIZIZ = C941360aUl.LIZIZ(this.D);
        mapLIZIZ.put("enter_from_merge", "lvideo_page");
        mapLIZIZ.put("enter_method", "focusmap_banner");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_window_cover_click", mapLIZIZ, "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "mobLivePreviewWindowCardClick", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "0");
        this.G = false;
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LiveDistributeCardActionHandler.LIZIZ(context, this.D, "lvideo_page", "focusmap_banner", null);
        s2(true);
    }

    @Override // com.ss.android.ugc.aweme.lvtheater.banner.AbsLVTLiveBannerViewHolder
    public final void release() {
        this.f11167J = 0L;
        this.K = 0L;
        LivePlayHelper livePlayHelper = this.E;
        if (livePlayHelper != null) {
            livePlayHelper.stop();
        }
        LivePlayHelper livePlayHelper2 = this.E;
        if (livePlayHelper2 != null) {
            livePlayHelper2.destroy();
        }
        this.E = null;
        Disposable disposable = this.F;
        if (disposable != null) {
            disposable.dispose();
        }
        this.F = null;
        this.H = false;
        IMessageManager iMessageManager = this.N;
        if (iMessageManager != null) {
            iMessageManager.stopMessage(false);
        }
        IMessageManager iMessageManager2 = this.N;
        if (iMessageManager2 != null) {
            iMessageManager2.release();
        }
        this.N = null;
        IPaidLivePresenter iPaidLivePresenter = this.L;
        if (iPaidLivePresenter != null) {
            iPaidLivePresenter.release();
        }
        this.L = null;
    }

    @Override // com.ss.android.ugc.aweme.lvtheater.banner.AbsLVTLiveBannerViewHolder
    public final void stopPlay() {
        if (this.G) {
            s2(true);
        }
        LivePlayHelper livePlayHelper = this.E;
        if (livePlayHelper != null) {
            livePlayHelper.stop();
        }
        IMessageManager iMessageManager = this.N;
        if (iMessageManager != null) {
            iMessageManager.stopMessage(false);
        }
        this.G = false;
        IPaidLivePresenter iPaidLivePresenter = this.L;
        if (iPaidLivePresenter != null) {
            iPaidLivePresenter.LIZIZ();
        }
        Disposable disposable = this.F;
        if (disposable != null) {
            disposable.dispose();
        }
        this.F = null;
        this.H = false;
    }

    public final void v2() {
        IPaidLivePresenter iPaidLivePresenter = this.L;
        if (iPaidLivePresenter != null && iPaidLivePresenter.LJIIIZ()) {
            DuxTextView duxTextView = this.A;
            if (duxTextView != null) {
                duxTextView.setVisibility(8);
            }
            DuxTextView duxTextView2 = this.B;
            if (duxTextView2 != null) {
                duxTextView2.setVisibility(0);
            }
            DuxTextView duxTextView3 = this.B;
            if (duxTextView3 != null) {
                duxTextView3.setText("已购买");
                return;
            }
            return;
        }
        DuxTextView duxTextView4 = this.A;
        if (duxTextView4 == null) {
            return;
        }
        duxTextView4.setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.lvtheater.banner.AbsLVTLiveBannerViewHolder
    public final void LIZLLL() {
        EntItemStruct blockItem;
        int i;
        long id;
        boolean z;
        Long lValueOf;
        IMessageManager iMessageManagerCreateCustomSceneMessageManager;
        EntItemStruct blockItem2;
        int bannerItemSize;
        if (this.G) {
            return;
        }
        HashMap mapLIZIZ = C941360aUl.LIZIZ(this.D);
        mapLIZIZ.put("enter_from_merge", "lvideo_page");
        mapLIZIZ.put("enter_method", "focusmap_banner");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_window_show", mapLIZIZ, "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "mobLivePreviewWindowCardShow", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;)V", "0");
        C941360aUl.LJFF(this.D, "focusmap_banner");
        C09J1 c09j1 = this.p;
        String anchorId = null;
        if (c09j1 != null) {
            blockItem = c09j1.getBlockItem();
        } else {
            blockItem = null;
        }
        int currentPosition = getCurrentPosition();
        C09J1 c09j12 = this.p;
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
        boolean zBooleanValue = ((Boolean) this.j.isMuted().getValue()).booleanValue();
        LivePlayerScene.LIZ.getClass();
        C0ZP5 c0zp5 = LivePlayerScene.LIZJ;
        u2();
        this.f11167J = System.currentTimeMillis();
        Room room = this.D;
        long roomId = 0;
        if (room != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        Room room2 = this.D;
        if (room2 != null && room2.isMergeVSRoom()) {
            z = true;
        } else {
            z = false;
        }
        C941380aUn.LIZLLL(id, "lvt", "live", z);
        if (this.u != null && this.D != null) {
            if (this.E == null) {
                this.E = new LivePlayHelper(null);
            }
            IMessageManager iMessageManager = this.N;
            if (iMessageManager != null) {
                iMessageManager.stopMessage(false);
            }
            IMessageManager iMessageManager2 = this.N;
            if (iMessageManager2 != null) {
                iMessageManager2.release();
            }
            ILive live = LiveOuterService.LLLLLLIL().getLive();
            if (live != null) {
                Room room3 = this.D;
                if (room3 != null) {
                    roomId = room3.getRoomId();
                }
                iMessageManagerCreateCustomSceneMessageManager = live.createCustomSceneMessageManager("lvideo_theater", roomId, this.itemView.getContext(), new HashMap());
            } else {
                iMessageManagerCreateCustomSceneMessageManager = null;
            }
            this.N = iMessageManagerCreateCustomSceneMessageManager;
        }
        Room room4 = this.D;
        if (room4 != null && room4.isPaidRoom()) {
            HashMap map = new HashMap();
            map.putAll(C941360aUl.LIZIZ(this.D));
            map.put("ticket_entrance", "paidlive_window_tryend_card");
            map.put("from_content_type", "show_live");
            Room room5 = this.D;
            if (room5 != null) {
                lValueOf = Long.valueOf(room5.getId());
            } else {
                lValueOf = null;
            }
            map.put("from_content_id", String.valueOf(lValueOf));
            Room room6 = this.D;
            if (room6 != null) {
                anchorId = room6.getAnchorId();
            }
            map.put("from_author_id", String.valueOf(anchorId));
            map.put("enter_from_merge", "lvideo_page");
            map.put("enter_method", "focusmap_banner");
            IPaidLivePresenter iPaidLivePresenterLJIL = LiveOuterService.LLLLLLIL().LJIL();
            this.L = iPaidLivePresenterLJIL;
            if (iPaidLivePresenterLJIL != null) {
                iPaidLivePresenterLJIL.LIZLLL(PaidSceneViewEntry.LVIDEO_THEATER, this.f11166m);
            }
            IPaidLivePresenter iPaidLivePresenter = this.L;
            if (iPaidLivePresenter != null) {
                IPaidLivePresenter.DefaultImpls.bindData$default(iPaidLivePresenter, this.D, this.y, false, map, this.M, 7, null, this.f11168O, null, 320, null);
            }
            v2();
        }
        LivePlayHelper livePlayHelper = this.E;
        if (livePlayHelper != null) {
            Room room7 = this.D;
            Intrinsics.checkNotNull(room7);
            livePlayHelper.LJJIJ(zBooleanValue, room7, this.u, c0zp5, new ALambdaS92S0110000_22(this, zBooleanValue, 7));
        }
    }

    @Override // com.ss.android.ugc.aweme.lvtheater.banner.AbsLVTLiveBannerViewHolder
    public final void o2(boolean z) {
        LivePlayHelper livePlayHelper = this.E;
        if (livePlayHelper != null) {
            livePlayHelper.setMute(z);
        }
    }

    @Override // com.ss.android.ugc.aweme.lvtheater.banner.AbsLVTLiveBannerViewHolder
    public final void j2(UrlModel urlModel) {
        if (urlModel == null) {
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        lightenImageRequestBuilderLoad.placeholder(R.color.__res_0x7f060091);
        lightenImageRequestBuilderLoad.into(this.v);
        lightenImageRequestBuilderLoad.display();
    }

    public final void s2(boolean z) {
        if (this.f11167J > 0) {
            this.K += System.currentTimeMillis() - this.f11167J;
        }
        this.f11167J = 0L;
        if (z) {
            Room room = this.D;
            long j = this.K;
            if (j > 0) {
                HashMap mapLIZIZ = C941360aUl.LIZIZ(room);
                mapLIZIZ.put("duration", String.valueOf(j));
                mapLIZIZ.put("enter_from_merge", "lvideo_page");
                mapLIZIZ.put("enter_method", "focusmap_banner");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_window_duration_v2", mapLIZIZ, "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "mobLivePreviewWindowDuration", "(Lcom/bytedance/android/livesdkapi/depend/model/live/Room;J)V", "0");
            }
            this.K = 0L;
        }
    }

    public final void t2(LifecycleOwner lifecycleOwner) {
        LivePlayerView livePlayerView;
        ILivePlayerClient client;
        IRoomEventHub eventHub;
        LivePlayHelper livePlayHelper = this.E;
        if (livePlayHelper != null && (livePlayerView = livePlayHelper.k) != null && (client = livePlayerView.getClient()) != null && (eventHub = client.getEventHub()) != null) {
            eventHub.getFirstFrame().observe(lifecycleOwner, new C509980JsX(new ALambdaS906S0100000_22(this, 621)));
            eventHub.getPlayComplete().observe(lifecycleOwner, new C509980JsX(new ALambdaS906S0100000_22(this, 622)));
            eventHub.getStopped().observe(lifecycleOwner, new C509980JsX(new ALambdaS906S0100000_22(this, 623)));
        }
    }

    @Override // com.ss.android.ugc.aweme.lvtheater.banner.AbsLVTLiveBannerViewHolder, com.bytedance.dux.banner.BannerViewHolder
    public final void onBind(BannerData data) {
        EntItemStruct blockItem;
        PaidLiveData paidLiveData;
        int i;
        String str;
        String title;
        EntItemBaseInfo baseInfo;
        Intrinsics.checkNotNullParameter(data, "data");
        if ((data instanceof LVTLiveBannerData) && ((LVTLiveBannerData) data).isAvaliable()) {
            super.onBind(data);
            LVTLiveBannerData lVTLiveBannerData = (LVTLiveBannerData) data;
            this.D = lVTLiveBannerData.provideRoom();
            DuxTextView duxTextView = this.w;
            if (duxTextView != null) {
                EntItemStruct blockItem2 = lVTLiveBannerData.getBlockItem();
                if (blockItem2 == null || (baseInfo = blockItem2.getBaseInfo()) == null || (title = baseInfo.getTitle()) == null) {
                    title = "";
                }
                duxTextView.setText(title);
            }
            Room room = this.D;
            if (room != null) {
                DuxTextView duxTextView2 = this.x;
                if (duxTextView2 != null) {
                    if (room.isMergeVSRoom() && room.isMergeFirstShow()) {
                        str = "首播中";
                    } else {
                        str = "直播中";
                    }
                    duxTextView2.setText(str);
                }
                DuxTextView duxTextView3 = this.x;
                if (duxTextView3 != null) {
                    if (room.isMergeVSRoom() && room.isMergeFirstShow()) {
                        i = R.drawable.__res_0x7f084362;
                    } else {
                        i = R.drawable.__res_0x7f084364;
                    }
                    duxTextView3.setBackgroundResource(i);
                }
                if (room.isPaidRoom()) {
                    View view = this.z;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                    C09J1 c09j1 = this.p;
                    if (c09j1 != null && (blockItem = c09j1.getBlockItem()) != null && Intrinsics.areEqual(blockItem.isAutoPlay(), Boolean.FALSE) && (paidLiveData = room.paidLiveData) != null && paidLiveData.viewRight > 0) {
                        DuxTextView duxTextView4 = this.A;
                        if (duxTextView4 != null) {
                            duxTextView4.setVisibility(8);
                        }
                        DuxTextView duxTextView5 = this.B;
                        if (duxTextView5 != null) {
                            duxTextView5.setVisibility(0);
                        }
                        DuxTextView duxTextView6 = this.B;
                        if (duxTextView6 != null) {
                            duxTextView6.setText("已购买");
                        }
                    } else {
                        DuxTextView duxTextView7 = this.A;
                        if (duxTextView7 != null) {
                            duxTextView7.setVisibility(0);
                        }
                        DuxTextView duxTextView8 = this.B;
                        if (duxTextView8 != null) {
                            duxTextView8.setVisibility(8);
                        }
                    }
                } else {
                    View view2 = this.z;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                }
            }
            if (this.f11166m) {
                DuxTextView duxTextView9 = this.x;
                if (duxTextView9 != null) {
                    C1111104Gc.LIZJ(duxTextView9, 12.0f);
                }
                DuxTextView duxTextView10 = this.A;
                if (duxTextView10 != null) {
                    C1111104Gc.LIZJ(duxTextView10, 12.0f);
                }
                DuxTextView duxTextView11 = this.B;
                if (duxTextView11 != null) {
                    C1111104Gc.LIZJ(duxTextView11, 12.0f);
                }
                DuxTextView duxTextView12 = this.w;
                if (duxTextView12 != null) {
                    duxTextView12.setTextSize(2, 14.0f);
                }
                DuxImageView duxImageView = this.C;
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
    /* JADX WARN: Type inference failed for: r0v33, types: [com.ss.android.ugc.aweme.lvtheater.banner.LVTLivePlayingBannerViewHolder$paidLiveCallback$1] */
    /* JADX WARN: Type inference failed for: r0v34, types: [X.0aUc] */
    public LVTLivePlayingBannerViewHolder(View itemView, Fragment fragment, final InterfaceC525460KcP muteStatus, InterfaceC941450aUu bannerVM, InterfaceC941460aUv dataVM, boolean z, HashMap<String, String> logParams) {
        super(itemView, fragment, muteStatus, bannerVM, dataVM, z, logParams);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(muteStatus, "muteStatus");
        Intrinsics.checkNotNullParameter(bannerVM, "bannerVM");
        Intrinsics.checkNotNullParameter(dataVM, "dataVM");
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        this.f11169t = "LVTLivePlayingBannerViewHolder";
        this.u = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iu__res_0x7f0a3cdc);
        this.v = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mm3);
        this.w = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1rr_res_0x7f0ab48c);
        this.x = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1rq_res_0x7f0ab48b);
        this.y = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mm4);
        this.z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pdd);
        this.A = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1rp_res_0x7f0ab48a);
        this.B = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1ro_res_0x7f0ab489);
        this.C = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mm2);
        this.M = new PaidLiveCallback() { // from class: com.ss.android.ugc.aweme.lvtheater.banner.LVTLivePlayingBannerViewHolder$paidLiveCallback$1
            @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
            public final void LLJJ(Bundle bundle) {
            }

            @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
            public final void refreshStreamUrl(IRoom iRoom) {
                Room room;
                if ((iRoom instanceof Room) && (room = (Room) iRoom) != null) {
                    LVTLivePlayingBannerViewHolder lVTLivePlayingBannerViewHolder = this.a;
                    InterfaceC525460KcP interfaceC525460KcP = muteStatus;
                    LivePlayHelper livePlayHelper = lVTLivePlayingBannerViewHolder.E;
                    if (livePlayHelper != null) {
                        boolean zBooleanValue = ((Boolean) interfaceC525460KcP.isMuted().getValue()).booleanValue();
                        LivePlayerScene.LIZ.getClass();
                        livePlayHelper.LJJIIZ(zBooleanValue, LivePlayerScene.LIZJ, room, lVTLivePlayingBannerViewHolder.u, "paid_live_refresh_stream", new ALambdaS906S0100000_22(lVTLivePlayingBannerViewHolder, 620));
                    }
                }
            }

            @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
            public final void LIZ(int i, Long l, String str, boolean z2) {
                Boolean boolValueOf;
                boolean z3;
                IPaidLivePresenter iPaidLivePresenter;
                IPaidLivePresenter iPaidLivePresenter2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStateUpdate: ");
                sb.append(i);
                sb.append(' ');
                sb.append(l);
                sb.append(' ');
                IPaidLivePresenter iPaidLivePresenter3 = this.a.L;
                Boolean boolValueOf2 = null;
                if (iPaidLivePresenter3 != null) {
                    boolValueOf = Boolean.valueOf(iPaidLivePresenter3.LJIIIZ());
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                sb.append(' ');
                IPaidLivePresenter iPaidLivePresenter4 = this.a.L;
                if (iPaidLivePresenter4 != null) {
                    boolValueOf2 = Boolean.valueOf(iPaidLivePresenter4.checkTempWatchEndMaskShow());
                }
                sb.append(boolValueOf2);
                StringBuilderCache.release(sb);
                IPaidLivePresenter iPaidLivePresenter5 = this.a.L;
                if (iPaidLivePresenter5 != null && iPaidLivePresenter5.LJIIIZ()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (!z3 || ((iPaidLivePresenter2 = this.a.L) != null && iPaidLivePresenter2.checkTempWatchEndMaskShow())) {
                    IPaidLivePresenter iPaidLivePresenter6 = this.a.L;
                    if (iPaidLivePresenter6 == null || !iPaidLivePresenter6.checkTempWatchEndMaskShow()) {
                        DuxTextView duxTextView = this.a.B;
                        if (duxTextView != null) {
                            duxTextView.setVisibility(0);
                        }
                        if (l != null) {
                            LVTLivePlayingBannerViewHolder lVTLivePlayingBannerViewHolder = this.a;
                            long jLongValue = l.longValue();
                            DuxTextView duxTextView2 = lVTLivePlayingBannerViewHolder.B;
                            if (duxTextView2 != null) {
                                duxTextView2.setText(C941350aUk.LIZIZ(jLongValue));
                            }
                        } else {
                            DuxTextView duxTextView3 = this.a.B;
                            if (duxTextView3 != null) {
                                duxTextView3.setVisibility(8);
                            }
                        }
                    }
                } else {
                    this.a.f11167J = System.currentTimeMillis();
                    DuxTextView duxTextView4 = this.a.B;
                    if (duxTextView4 != null) {
                        duxTextView4.setVisibility(0);
                    }
                    DuxTextView duxTextView5 = this.a.B;
                    if (duxTextView5 != null) {
                        duxTextView5.setText("已购买");
                    }
                }
                IPaidLivePresenter iPaidLivePresenter7 = this.a.L;
                if (iPaidLivePresenter7 != null && !iPaidLivePresenter7.LJIIIZ() && (iPaidLivePresenter = this.a.L) != null && iPaidLivePresenter.checkTempWatchEndMaskShow()) {
                    DuxImageView duxImageView = this.a.C;
                    if (duxImageView != null) {
                        duxImageView.setVisibility(8);
                    }
                    this.a.s2(false);
                } else {
                    DuxImageView duxImageView2 = this.a.C;
                    if (duxImageView2 != null) {
                        duxImageView2.setVisibility(0);
                    }
                }
                this.a.v2();
            }
        };
        this.f11168O = new C07V1() { // from class: X.0aUc
            @Override // X.C07V1
            public final void LIZ(IPaidLiveMessageListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                IMessageManager iMessageManager = this.LIZ.N;
                if (iMessageManager != null) {
                    iMessageManager.addMessageListener(MessageType.PAID_LIVE_DATA_MESSAGE.getIntType(), listener);
                }
                IMessageManager iMessageManager2 = this.LIZ.N;
                if (iMessageManager2 != null) {
                    iMessageManager2.addMessageListener(MessageType.PAID_LIVE_TYPE_MODIFY_MESSAGE.getIntType(), listener);
                }
            }

            @Override // X.C07V1
            public final void LIZIZ(IPaidLiveMessageListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                IMessageManager iMessageManager = this.LIZ.N;
                if (iMessageManager != null) {
                    iMessageManager.removeMessageListener(MessageType.PAID_LIVE_DATA_MESSAGE.getIntType(), listener);
                }
                IMessageManager iMessageManager2 = this.LIZ.N;
                if (iMessageManager2 != null) {
                    iMessageManager2.removeMessageListener(MessageType.PAID_LIVE_TYPE_MODIFY_MESSAGE.getIntType(), listener);
                }
            }
        };
    }
}
