package com.ss.android.ugc.aweme.platformplayer;

import X.C0ZT5;
import X.C0ZT9;
import X.C0ZTA;
import X.C0ZTC;
import X.C1BFO;
import X.C1EWD;
import X.C2134008Hn;
import X.C510610JtY;
import X.C782200UfX;
import X.C903530ZPw;
import X.C903750ZQs;
import X.InterfaceC787010UnI;
import X.InterfaceC904320ZSx;
import Y.AConsumerS106S0100000_19;
import Y.AObjectS157S0100000_19;
import Y.AObjectS160S0100000_22;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.feedv2.widget.LivePreviewMultiLinkCommonWidget;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.LiveNearbyTVInfo;
import com.bytedance.android.livesdkapi.depend.model.live.LiveStatusInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.IInteractFeedView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.live.InteractFeedViewManager;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateApi;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2;
import com.ss.android.ugc.aweme.platformplayer.LivePlatformPlayer;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS101S1200000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes16.dex */
public final class LivePlatformPlayer implements C1BFO {
    public final FrameLayout LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final int LJ;
    public View LJFF;
    public FrameLayout LJI;
    public C2134008Hn LJII;
    public SimpleDraweeView LJIIIIZZ;
    public SimpleDraweeView LJIIIZ;
    public ViewGroup LJIIJ;
    public ViewGroup LJIIJJI;
    public FrameLayout LJIIL;
    public FrameLayout LJIILIIL;
    public FrameLayout LJIILJJIL;
    public InteractFeedViewManager LJIILL;
    public RecommendDoublePreviewMultiLinkWidget LJIILLIIL;
    public final Context LJIIZILJ;
    public final InterfaceC787010UnI LJIJ;
    public C903750ZQs LJIJI;
    public Room LJIJJ;
    public C0ZT9 LJIJJLI;
    public boolean LJIL;
    public String LJJ;
    public Function0<Boolean> LJJI;
    public C0ZT5 LJJIFFI;
    public boolean LJJII;
    public boolean LJJIII;
    public long LJJIIJ;
    public Disposable LJJIIJZLJL;
    public LivePlayerView LJJIIZ;
    public ILivePlayerClient LJJIIZI;
    public boolean LJJIJ;
    public long LJJIJIIJI;
    public final C0ZTA LJJIJIIJIL;
    public final C782200UfX LJJIJIL;

    @Override // X.C1BFO
    public final ILivePlayerClient getPlayerClient() {
        return this.LJJIIZI;
    }

    public final void LJIIIIZZ() {
        this.LJIJI = null;
        this.LJIJJ = null;
        this.LJIJJLI = null;
        this.LJIL = false;
        this.LJJ = null;
        this.LJJI = null;
        this.LJJII = false;
        this.LJJIII = false;
        this.LJJIIJ = 0L;
        this.LJJIJ = true;
        this.LJJIJIIJI = 0L;
        Disposable disposable = this.LJJIIJZLJL;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJJIIJZLJL = null;
        SimpleDraweeView simpleDraweeView = this.LJIIIIZZ;
        if (simpleDraweeView != null) {
            simpleDraweeView.setImageDrawable(null);
        }
        SimpleDraweeView simpleDraweeView2 = this.LJIIIZ;
        if (simpleDraweeView2 != null) {
            simpleDraweeView2.setImageDrawable(null);
        }
        LivePlayerView livePlayerView = this.LJJIIZ;
        if (livePlayerView != null) {
            livePlayerView.release();
        }
        C2134008Hn c2134008Hn = this.LJII;
        if (c2134008Hn != null) {
            c2134008Hn.LIZJ();
        }
    }

    public final void LJIIJ() {
        Long lValueOf;
        User owner;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unbind: roomId: ");
        Room room = this.LJIJJ;
        String nickName = null;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", nickName:");
        Room room2 = this.LJIJJ;
        if (room2 != null && (owner = room2.getOwner()) != null) {
            nickName = owner.getNickName();
        }
        sb.append(nickName);
        LJI(StringBuilderCache.release(sb));
        InteractFeedViewManager interactFeedViewManager = this.LJIILL;
        if (interactFeedViewManager != null) {
            Disposable disposable = interactFeedViewManager.f11005J;
            if (disposable != null) {
                disposable.dispose();
            }
            IInteractFeedView iInteractFeedView = interactFeedViewManager.y;
            if (iInteractFeedView != null) {
                iInteractFeedView.reset();
            }
        }
        RecommendDoublePreviewMultiLinkWidget recommendDoublePreviewMultiLinkWidget = this.LJIILLIIL;
        if (recommendDoublePreviewMultiLinkWidget != null) {
            recommendDoublePreviewMultiLinkWidget.O3();
        }
        LJIIIIZZ();
    }

    public final void LJ() {
        LivePlayerView livePlayerView;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        LivePlayerView livePlayerView2 = this.LJJIIZ;
        ILivePlayerClient client = null;
        if (livePlayerView2 != null) {
            livePlayerView2.setVisibility(8);
            ViewParent parent = livePlayerView2.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, livePlayerView2);
            }
        }
        C903750ZQs c903750ZQs = this.LJIJI;
        if (c903750ZQs != null) {
            livePlayerView = new LivePlayerView(this.LJIIZILJ, c903750ZQs);
        } else {
            livePlayerView = null;
        }
        this.LJJIIZ = livePlayerView;
        if (livePlayerView != null) {
            client = livePlayerView.getClient();
        }
        this.LJJIIZI = client;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        LivePlayerView livePlayerView3 = this.LJJIIZ;
        if (livePlayerView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(livePlayerView3, layoutParams);
        }
        LivePlayerView livePlayerView4 = this.LJJIIZ;
        if (livePlayerView4 != null) {
            livePlayerView4.setVisibility(0);
        }
        LivePlayerView livePlayerView5 = this.LJJIIZ;
        if (livePlayerView5 != null) {
            livePlayerView5.setScaleType(2);
        }
        FrameLayout frameLayout = this.LJI;
        if (frameLayout != null && frameLayout.indexOfChild(this.LJJIIZ) < 0) {
            LivePlayerView livePlayerView6 = this.LJJIIZ;
            if (livePlayerView6 != null) {
                livePlayerView6.setVisibility(8);
                ViewParent parent2 = livePlayerView6.getParent();
                if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, livePlayerView6);
                }
            }
            LivePlayerView livePlayerView7 = this.LJJIIZ;
            if (livePlayerView7 != null) {
                livePlayerView7.setVisibility(0);
            }
            frameLayout.addView(this.LJJIIZ);
        }
        InteractFeedViewManager interactFeedViewManager = this.LJIILL;
        if (interactFeedViewManager != null) {
            interactFeedViewManager.LJJI(this.LJII);
        }
        InteractFeedViewManager interactFeedViewManager2 = this.LJIILL;
        if (interactFeedViewManager2 != null) {
            interactFeedViewManager2.setMLivePlayerView(this.LJJIIZ);
        }
        RecommendDoublePreviewMultiLinkWidget recommendDoublePreviewMultiLinkWidget = this.LJIILLIIL;
        if (recommendDoublePreviewMultiLinkWidget != null) {
            recommendDoublePreviewMultiLinkWidget.LIZ(this.LJII);
        }
        RecommendDoublePreviewMultiLinkWidget recommendDoublePreviewMultiLinkWidget2 = this.LJIILLIIL;
        if (recommendDoublePreviewMultiLinkWidget2 != null) {
            recommendDoublePreviewMultiLinkWidget2.n = this.LJJIIZ;
            InterfaceC904320ZSx interfaceC904320ZSx = recommendDoublePreviewMultiLinkWidget2.f;
            if (interfaceC904320ZSx != null) {
                ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx).LJIILLIIL();
            }
        }
    }

    public final void LJIIIZ() {
        String ownerUserIdString;
        User liveUser;
        User user;
        if (this.LIZLLL == -1 || System.currentTimeMillis() - this.LJJIJIIJI < 5000) {
            return;
        }
        this.LJJIJIIJI = System.currentTimeMillis();
        LJI("checkLiveAlive");
        Room room = this.LJIJJ;
        if (room != null) {
            LiveStatusInfo liveStatusInfo = room.liveStatusInfo;
            if (liveStatusInfo != null && liveStatusInfo.getLiveStatus() == 2) {
                LiveStatusInfo liveStatusInfo2 = room.liveStatusInfo;
                if (liveStatusInfo2 != null && (liveUser = liveStatusInfo2.getLiveUser()) != null && (user = AwemeUtilsKt.toUser(liveUser)) != null) {
                    ownerUserIdString = user.getIdString();
                } else {
                    ownerUserIdString = null;
                }
            } else {
                ownerUserIdString = room.getOwnerUserIdString();
            }
            LiveStateApi liveStateApiLJI = this.LJIJ.LJI();
            String strValueOf = String.valueOf(this.LIZLLL);
            String requestId = room.getRequestId();
            if (requestId == null) {
                requestId = "";
            }
            liveStateApiLJI.checkUserLiveStatus(ownerUserIdString, strValueOf, "0", "0", requestId, ProfileManager.VERSION, (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.platformplayer.LivePlatformPlayer$checkLiveAlive$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            }).second, "", "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS101S1200000_19(room, this, ownerUserIdString, 7), 182), new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 541), 182));
        }
    }

    @Override // X.C1BFO
    public final void LIZLLL() {
        LifecycleOwner lifecycleOwner;
        boolean z;
        LivePlayerView livePlayerView;
        C903530ZPw c903530ZPwContext;
        LivePlayerView livePlayerView2;
        IRenderView renderView;
        View selfView;
        IRenderView renderView2;
        View selfView2;
        LiveNearbyTVInfo liveNearbyTVInfo;
        if (this.LJJII) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("starPlay: roomId is ");
            Room room = this.LJIJJ;
            Long lValueOf = null;
            if (room != null) {
                lValueOf = Long.valueOf(room.getId());
            }
            sb.append(lValueOf);
            sb.append(", mLiveStarted is ");
            sb.append(this.LJJIII);
            sb.append(", mLiveAlive is ");
            sb.append(this.LJJIJ);
            LJI(StringBuilderCache.release(sb));
            if (this.LJJIII || !this.LJJIJ) {
                return;
            }
            Room room2 = this.LJIJJ;
            if (room2 != null && (liveNearbyTVInfo = room2.tvInfo) != null && liveNearbyTVInfo.isIsIdle()) {
                return;
            }
            this.LJJIII = true;
            this.LJJIIJ = System.currentTimeMillis();
            MutableLiveData<Boolean> mutableLiveData = this.LJJIJIL.LIZ;
            Boolean bool = Boolean.TRUE;
            mutableLiveData.setValue(bool);
            InteractFeedViewManager interactFeedViewManager = this.LJIILL;
            if (interactFeedViewManager != null) {
                interactFeedViewManager.LJIILL();
            }
            InteractFeedViewManager interactFeedViewManager2 = this.LJIILL;
            if (interactFeedViewManager2 != null) {
                interactFeedViewManager2.LJIIZILJ();
            }
            RecommendDoublePreviewMultiLinkWidget recommendDoublePreviewMultiLinkWidget = this.LJIILLIIL;
            if (recommendDoublePreviewMultiLinkWidget != null && ((Boolean) recommendDoublePreviewMultiLinkWidget.p.getValue()).booleanValue()) {
                recommendDoublePreviewMultiLinkWidget.h = true;
                InterfaceC904320ZSx interfaceC904320ZSx = recommendDoublePreviewMultiLinkWidget.f;
                if (interfaceC904320ZSx != null) {
                    ((LivePreviewMultiLinkCommonWidget) interfaceC904320ZSx).LJIJ();
                }
            }
            ILivePlayerClient iLivePlayerClient = this.LJJIIZI;
            if (iLivePlayerClient != null && iLivePlayerClient.isPlaying()) {
                ILivePlayerClient iLivePlayerClient2 = this.LJJIIZI;
                if (iLivePlayerClient2 != null && iLivePlayerClient2.context().LIZ()) {
                    LJI("resumePlay");
                    LivePlayerView livePlayerView3 = this.LJJIIZ;
                    if ((livePlayerView3 == null || (renderView2 = livePlayerView3.getRenderView()) == null || (selfView2 = renderView2.getSelfView()) == null || selfView2.getVisibility() != 0) && (livePlayerView2 = this.LJJIIZ) != null && (renderView = livePlayerView2.getRenderView()) != null && (selfView = renderView.getSelfView()) != null) {
                        selfView.setVisibility(0);
                    }
                    LivePlayerView livePlayerView4 = this.LJJIIZ;
                    if (livePlayerView4 != null) {
                        livePlayerView4.resumePlay(new ALambdaS906S0100000_22(this, 652));
                    }
                    iLivePlayerClient2.getEventHub().getFirstFrame().setValue(bool);
                    return;
                }
                return;
            }
            LJI("startPlay");
            ILivePlayerClient iLivePlayerClient3 = this.LJJIIZI;
            if (iLivePlayerClient3 != null && (c903530ZPwContext = iLivePlayerClient3.context()) != null && c903530ZPwContext.LIZ()) {
                LJI("need reinit PlayerView");
                LJ();
            }
            Room room3 = this.LJIJJ;
            if (room3 != null) {
                String str = this.LJJ;
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    z = false;
                } else {
                    z = true;
                }
                String str2 = "";
                if (z) {
                    this.LJJ = "";
                }
                LiveRequest.Builder builder = new LiveRequest.Builder();
                String multiStreamData = room3.getMultiStreamData();
                if (multiStreamData == null) {
                    multiStreamData = "";
                }
                builder.streamData(multiStreamData);
                String str3 = this.LJJ;
                if (str3 != null) {
                    str2 = str3;
                }
                builder.getClass();
                builder.LIZIZ = str2;
                LiveMode streamType = room3.getStreamType();
                Intrinsics.checkNotNullExpressionValue(streamType, "getStreamType(...)");
                builder.LIZJ(C0ZTC.LIZ(streamType));
                builder.LJIIIIZZ = false;
                builder.LJI = true;
                builder.mute(this.LJIL);
                LiveRequest liveRequestBuild = builder.build();
                if (liveRequestBuild != null && (livePlayerView = this.LJJIIZ) != null) {
                    livePlayerView.start(liveRequestBuild);
                }
            }
            ILivePlayerClient iLivePlayerClient4 = this.LJJIIZI;
            if (iLivePlayerClient4 != null && (lifecycleOwner = iLivePlayerClient4.getLifecycleOwner()) != null) {
                LJII(lifecycleOwner);
            }
            int i = this.LJ;
            if (i != 2 && i != 3) {
                return;
            }
            LJIIIZ();
        }
    }

    public static void LJI(String str) {
        C1EWD.LIZJ(4, "LivePlatformPlayer", str);
    }

    @Override // X.C1BFO
    public final void LIZIZ(boolean z) {
        ILivePlayerClient iLivePlayerClient = this.LJJIIZI;
        if (iLivePlayerClient != null) {
            if (z) {
                iLivePlayerClient.mute("LivePlatformPlayer.changeMuteState");
                LJI("mute player");
            } else {
                iLivePlayerClient.unmute("LivePlatformPlayer.changeMuteState");
                LJI("unmute player");
            }
        }
    }

    public final void LJFF(boolean z) {
        SimpleDraweeView simpleDraweeView;
        LJI("doStop");
        this.LJJIII = false;
        LivePlayerView livePlayerView = this.LJJIIZ;
        if (livePlayerView != null) {
            livePlayerView.stop();
        }
        if (!z && (simpleDraweeView = this.LJIIIIZZ) != null) {
            simpleDraweeView.setVisibility(0);
        }
        InteractFeedViewManager interactFeedViewManager = this.LJIILL;
        if (interactFeedViewManager != null) {
            interactFeedViewManager.LJIILJJIL(System.currentTimeMillis() - this.LJJIIJ);
        }
    }

    @Override // X.C1BFO
    public final void LIZ(boolean z) {
        Long lValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopPlay: roomId is ");
        Room room = this.LJIJJ;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(", mLiveStarted is ");
        sb.append(this.LJJIII);
        sb.append(", mLiveAlive is ");
        sb.append(this.LJJIJ);
        LJI(StringBuilderCache.release(sb));
        LJFF(z);
        this.LJJIJIL.LIZIZ.setValue(Boolean.TRUE);
    }

    public final void LJII(LifecycleOwner lifecycleOwner) {
        IRoomEventHub eventHub;
        ILivePlayerClient iLivePlayerClient = this.LJJIIZI;
        if (iLivePlayerClient != null && (eventHub = iLivePlayerClient.getEventHub()) != null) {
            eventHub.getFirstFrame().observe(lifecycleOwner, new AObjectS157S0100000_19(this, 79));
            eventHub.getVideoSizeChanged().observe(lifecycleOwner, new AObjectS160S0100000_22(this, 252));
            eventHub.getPlayComplete().observe(lifecycleOwner, new C510610JtY(new ALambdaS906S0100000_22(this, 654)));
            eventHub.getPlayerMediaError().observe(lifecycleOwner, new C510610JtY(new ALambdaS906S0100000_22(this, 655)));
            eventHub.getSeiUpdate().observe(lifecycleOwner, new C510610JtY(new ALambdaS906S0100000_22(this, 656)));
            eventHub.getLiveEnd().observe(lifecycleOwner, new C510610JtY(new ALambdaS903S0100000_19(this, 542)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01b8 A[PHI: r5
      0x01b8: PHI (r5v2 com.bytedance.android.live.base.model.ImageModel) = (r5v1 com.bytedance.android.live.base.model.ImageModel), (r5v3 com.bytedance.android.live.base.model.ImageModel) binds: [B:76:0x01b6, B:70:0x01a6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x022a A[PHI: r1
      0x022a: PHI (r1v10 com.bytedance.android.live.base.model.ImageModel) = (r1v9 com.bytedance.android.live.base.model.ImageModel), (r1v12 com.bytedance.android.live.base.model.ImageModel) binds: [B:90:0x0228, B:84:0x0218] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C1BFO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.android.livesdkapi.depend.model.live.Room r15, X.C903750ZQs r16, X.C0ZT9 r17, kotlin.jvm.functions.Function0 r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 619
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.platformplayer.LivePlatformPlayer.LIZJ(com.bytedance.android.livesdkapi.depend.model.live.Room, X.0ZQs, X.0ZT9, kotlin.jvm.functions.Function0, boolean):void");
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0ZTA] */
    public LivePlatformPlayer(FrameLayout container, String enterFromMerge, String enterMethod, int i, long j, int i2) {
        SimpleDraweeView simpleDraweeView;
        SimpleDraweeView simpleDraweeView2;
        FrameLayout frameLayout;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        FrameLayout frameLayout4;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = container;
        this.LIZIZ = enterFromMerge;
        this.LIZJ = enterMethod;
        this.LIZLLL = j;
        this.LJ = i2;
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LJIIZILJ = context;
        CollectionsKt__CollectionsJVMKt.listOf(101).contains(Integer.valueOf(i));
        LiveStateManagerV2 liveStateManagerV2LLLIILIL = LiveOuterService.LLLLLLIL().LLLIILIL();
        Intrinsics.checkNotNullExpressionValue(liveStateManagerV2LLLIILIL, "getLiveStateManagerV2(...)");
        this.LJIJ = liveStateManagerV2LLLIILIL;
        this.LJJIFFI = new C0ZT5(false, 7);
        this.LJJIJ = true;
        this.LJJIJIIJIL = new BaseControllerListener<ImageInfo>() { // from class: X.0ZTA
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                UrlModel urlModel;
                String message;
                super.onFailure(str, th);
                LivePlatformPlayer livePlatformPlayer = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load cover fail: image is : ");
                C0ZT9 c0zt9 = this.LIZ.LJIJJLI;
                Drawable drawable = null;
                if (c0zt9 != null) {
                    urlModel = c0zt9.LIZ;
                } else {
                    urlModel = null;
                }
                sb.append(urlModel);
                sb.append("excep: ");
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                sb.append(message);
                String strRelease = StringBuilderCache.release(sb);
                livePlatformPlayer.getClass();
                LivePlatformPlayer.LJI(strRelease);
                LivePlatformPlayer livePlatformPlayer2 = this.LIZ;
                SimpleDraweeView simpleDraweeView3 = livePlatformPlayer2.LJIIIIZZ;
                if (simpleDraweeView3 != null) {
                    C0ZT9 c0zt92 = livePlatformPlayer2.LJIJJLI;
                    if (c0zt92 != null) {
                        drawable = c0zt92.LIZLLL;
                    }
                    simpleDraweeView3.setImageDrawable(drawable);
                }
            }
        };
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2232, container);
        this.LJFF = viewInflate;
        if (viewInflate != null) {
            simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.o1w);
        } else {
            simpleDraweeView = null;
        }
        this.LJIIIZ = simpleDraweeView;
        View view = this.LJFF;
        if (view != null) {
            simpleDraweeView2 = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o3p);
        } else {
            simpleDraweeView2 = null;
        }
        this.LJIIIIZZ = simpleDraweeView2;
        View view2 = this.LJFF;
        if (view2 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.o_a_res_0x7f0a65f4);
        } else {
            frameLayout = null;
        }
        this.LJI = frameLayout;
        View view3 = this.LJFF;
        if (view3 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.o_p_res_0x7f0a65db);
        } else {
            viewGroup = null;
        }
        this.LJIIJ = viewGroup;
        View view4 = this.LJFF;
        if (view4 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.rn9);
        } else {
            viewGroup2 = null;
        }
        this.LJIIJJI = viewGroup2;
        View view5 = this.LJFF;
        if (view5 != null) {
            frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.j_z_res_0x7f0a4614);
        } else {
            frameLayout2 = null;
        }
        this.LJIIL = frameLayout2;
        View view6 = this.LJFF;
        if (view6 != null) {
            frameLayout3 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.yl_);
        } else {
            frameLayout3 = null;
        }
        this.LJIILIIL = frameLayout3;
        View view7 = this.LJFF;
        if (view7 != null) {
            frameLayout4 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view7, R.id.yl__res_0x7f0aa0b6);
        } else {
            frameLayout4 = null;
        }
        this.LJIILJJIL = frameLayout4;
        C2134008Hn c2134008Hn = new C2134008Hn(this.LJI);
        this.LJII = c2134008Hn;
        c2134008Hn.LIZIZ();
        ViewGroup viewGroup3 = this.LJIIJ;
        if (viewGroup3 != null) {
            this.LJIILL = new InteractFeedViewManager(i, null, viewGroup3);
        }
        ViewGroup viewGroup4 = this.LJIIJJI;
        if (viewGroup4 != null) {
            this.LJIILLIIL = new RecommendDoublePreviewMultiLinkWidget(viewGroup4, i);
        }
        this.LJJIJIL = new C782200UfX();
    }
}
