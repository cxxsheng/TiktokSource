package com.bytedance.android.shopping.anchorv4.voavhs.headv2.item;

import X.C0CTK;
import X.C0XNL;
import X.C322530Cds;
import X.C328270Cn8;
import X.InterfaceC325100Ci1;
import X.InterfaceC329510Cp8;
import X.InterfaceC330310CqQ;
import X.InterfaceC330420Cqb;
import X.InterfaceC330490Cqi;
import X.InterfaceC331050Crc;
import X.InterfaceC332890Cua;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.model.ECVideoFloatManagerListener;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.detail.utils.Device;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock;
import com.bytedance.android.shopping.anchorv4.dto.base.VideoModel;
import com.bytedance.android.shopping.anchorv4.voavhs.blur.BlurImageView;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderMediaModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.HeadVideoAutoPlayController;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.video.VideoCoverLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class HeadVideoView extends FrameLayout implements InterfaceC331050Crc<HeaderMediaModel>, C0CTK, InterfaceC330490Cqi, InterfaceC329510Cp8, InterfaceC325100Ci1 {
    public final /* synthetic */ C328270Cn8 a;
    public final InterfaceC330420Cqb b;
    public final Function0<Unit> c;
    public final ImageView d;
    public final View e;
    public final ProgressBar f;
    public BlurImageView g;
    public PlayerBlock h;
    public float i;
    public Object j;
    public final Function1<Boolean, Unit> k;
    public final VideoCoverLayout l;

    @Override // X.InterfaceC330490Cqi
    public final void LIZLLL(boolean z) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJ(int i, boolean z) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJI(boolean z) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIIIIZZ() {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIIJ(boolean z) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIILJJIL() {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIILL() {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIIZILJ(int i, ImageInfo imageInfo, boolean z, int i2) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIJ() {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIJI(int i, Boolean bool) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIJJ(String str) {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJJ() {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJJIJL(int i) {
    }

    @Override // X.InterfaceC325100Ci1
    public final Disposable add(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        this.a.add(disposable);
        return disposable;
    }

    @Override // X.InterfaceC330490Cqi
    public final void onResume() {
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIJJLI() {
        LJJIII();
    }

    @Override // X.InterfaceC329510Cp8
    public final void onRenderFirstFrame() {
        LIZJ();
    }

    @Override // X.InterfaceC329510Cp8
    public final void LJII() {
        this.c.invoke();
    }

    private final IVideoFloatWindowAdapter getLiveWindowService() {
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null) {
            return iAdapterService.getLiveWindowService();
        }
        return null;
    }

    public final void LJJIII() {
        PlayerBlock playerBlock;
        ViewGroup playerContainer;
        PlayerBlock playerBlock2 = this.h;
        if (playerBlock2 != null && playerBlock2.getVideoExtraHeightProvider() != null && (playerBlock = this.h) != null && (playerContainer = playerBlock.getPlayerContainer()) != null) {
            playerContainer.requestLayout();
        }
    }

    public final View getPreviewStartView() {
        ViewParent parent;
        PlayerBlock playerBlock;
        PlayerBlock playerBlock2 = this.h;
        if (playerBlock2 != null) {
            parent = playerBlock2.getParent();
        } else {
            parent = null;
        }
        if (!Intrinsics.areEqual(parent, this) || (playerBlock = this.h) == null) {
            return null;
        }
        return playerBlock.getPlayerContainer();
    }

    @Override // X.InterfaceC330490Cqi
    public final void onDestroy() {
        Object obj = this.j;
        if (obj != null) {
            IVideoFloatWindowAdapter liveWindowService = getLiveWindowService();
            if (liveWindowService != null) {
                liveWindowService.removeVideoFloatManagerListener(obj);
            }
            this.j = null;
        }
        BlurImageView blurImageView = this.g;
        if (blurImageView != null) {
            blurImageView.a.LIZ();
        }
        this.a.LIZ();
    }

    @Override // X.InterfaceC329510Cp8
    public final void onPlayCompleted() {
        PlayerBlock playerBlock;
        VideoCoverLayout videoCoverLayout = this.l;
        if (videoCoverLayout != null) {
            int i = VideoCoverLayout.n;
            videoCoverLayout.LIZIZ(false);
        }
        if (HeadVideoAutoPlayController.LJI && (playerBlock = this.h) != null) {
            playerBlock.h.setVisibility(8);
        }
    }

    @Override // X.InterfaceC329510Cp8
    public final void LIZ() {
        PlayerBlock playerBlock;
        VideoCoverLayout videoCoverLayout = this.l;
        if (videoCoverLayout != null) {
            videoCoverLayout.LIZ();
        }
        if (HeadVideoAutoPlayController.LJI && (playerBlock = this.h) != null) {
            playerBlock.h.setVisibility(8);
        }
        this.b.r7().LJI(false);
    }

    @Override // X.InterfaceC329510Cp8
    public final void LIZJ() {
        VideoCoverLayout videoCoverLayout = this.l;
        if (videoCoverLayout != null) {
            videoCoverLayout.LIZJ();
        }
        this.b.r7().LJI(true);
        this.b.getAnchorV4VM().tl1().LJIIJ = true;
        this.c.invoke();
    }

    public final void LJJIIJ() {
        if (!this.b.isExpanded()) {
            Device.LIZ.getClass();
            if (Device.LIZ() && !this.b.LJFF()) {
                VideoCoverLayout videoCoverLayout = this.l;
                if (videoCoverLayout != null) {
                    videoCoverLayout.setVisibility(8);
                    return;
                }
                return;
            }
        }
        VideoCoverLayout videoCoverLayout2 = this.l;
        if (videoCoverLayout2 == null) {
            return;
        }
        videoCoverLayout2.setVisibility(0);
    }

    @Override // X.InterfaceC330490Cqi
    public final void onPause() {
        PlayerBlock playerBlock;
        Integer numLIZJ;
        int iIntValue;
        AnchorV4HeadV2VO anchorV4HeadV2VORS;
        VideoModel videoData;
        long jLJIILL;
        PlayerBlock playerBlock2;
        if (!this.b.LIZJ() && (playerBlock2 = this.h) != null) {
            playerBlock2.LJJ(true);
        }
        HeadVideoAutoPlayController headVideoAutoPlayController = HeadVideoAutoPlayController.LIZ;
        if (HeadVideoAutoPlayController.LJI && (playerBlock = this.h) != null && (numLIZJ = this.b.xx().LIZJ(playerBlock)) != null && (iIntValue = numLIZJ.intValue()) == 0 && (anchorV4HeadV2VORS = this.b.rS()) != null && (videoData = anchorV4HeadV2VORS.getVideoData(iIntValue, null)) != null) {
            long j = 1000;
            if (playerBlock.LJIILL() % j == 0) {
                jLJIILL = playerBlock.LJIILL() / j;
            } else {
                jLJIILL = playerBlock.LJIILL();
            }
            long playProgress = (long) ((playerBlock.getPlayProgress() / 100.0f) * jLJIILL);
            InterfaceC330420Cqb headAbility = this.b;
            Intrinsics.checkNotNullParameter(headAbility, "headAbility");
            String strLIZ = HeadVideoAutoPlayController.LIZ(videoData, headAbility);
            ((HashMap) HeadVideoAutoPlayController.LIZIZ.getValue()).put(strLIZ, Long.valueOf(playProgress));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("call savePlayProgress id=");
            sb.append(strLIZ);
            sb.append(" progress=");
            sb.append(playProgress);
            HeadVideoAutoPlayController.LIZLLL(StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJFF(float f) {
        LJJIII();
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJJIFFI(boolean z) {
        LJJIIJ();
        LJJIII();
    }

    @Override // X.C0CTK
    public final void onPlayStatusChange(boolean z) {
        VideoCoverLayout videoCoverLayout = this.l;
        if (videoCoverLayout != null) {
            videoCoverLayout.setPlayState(z);
        }
    }

    @Override // X.InterfaceC329510Cp8
    public final void LIZIZ(boolean z) {
        InterfaceC330310CqQ interfaceC330310CqQLLLFZ = this.b.LLLFZ();
        if (interfaceC330310CqQLLLFZ != null) {
            interfaceC330310CqQLLLFZ.LIZIZ(z);
        }
    }

    @Override // X.C0CTK
    public final void LJIIJJI(boolean z) {
        int i;
        View view = this.e;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    @Override // X.C0CTK
    public final void LJIL(boolean z) {
        ImageView imageView = this.d;
        if (imageView != null) {
            imageView.setSelected(!z);
        }
        VideoCoverLayout videoCoverLayout = this.l;
        if (videoCoverLayout != null) {
            videoCoverLayout.setAudioState(z);
        }
    }

    @Override // X.C0CTK
    public final void onPlayProgressChange(float f) {
        float fFloor = (float) Math.floor(f);
        ProgressBar progressBar = this.f;
        if (progressBar != null) {
            progressBar.setProgress((int) fFloor);
        }
        VideoCoverLayout videoCoverLayout = this.l;
        if (videoCoverLayout != null) {
            videoCoverLayout.setProgress(f / 100);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.hea13.it.HeadVideoView", "com_bytedance_android_shopping_anchorv4_voavhs_headv2_item_HeadVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJJI(int i) {
        List<HeaderContentModel> cells;
        HeaderContentModel headerContentModel;
        HeaderMediaModel media;
        Integer numValueOf;
        Integer numLIZJ = this.b.xx().LIZJ(this.h);
        if (numLIZJ != null && i == numLIZJ.intValue()) {
            AnchorV4HeadV2VO anchorV4HeadV2VORS = this.b.rS();
            if (anchorV4HeadV2VORS == null || (cells = anchorV4HeadV2VORS.getCells()) == null || (headerContentModel = (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(cells, i)) == null || (media = headerContentModel.getMedia()) == null || (numValueOf = Integer.valueOf(media.getPreviewType())) == null || numValueOf.intValue() != 0) {
                PlayerBlock playerBlock = this.h;
                if (playerBlock != null) {
                    playerBlock.LJJII(false);
                }
                PlayerBlock playerBlock2 = this.h;
                if (playerBlock2 != null) {
                    playerBlock2.LJIJI();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0066  */
    /* JADX WARN: Type inference failed for: r0v31, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    @Override // X.InterfaceC330490Cqi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageSelected(int r9) {
        /*
            r8 = this;
            com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock r2 = r8.h
            if (r2 == 0) goto L5b
            X.0Cqb r0 = r8.b
            X.0CqR r0 = r0.xx()
            java.lang.Integer r7 = r0.LIZJ(r2)
            boolean r0 = X.C331160Crn.LIZ
            r1 = 0
            r3 = 1
            if (r0 == 0) goto L68
            com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock r6 = r8.h
            r4 = 0
            if (r6 == 0) goto L66
            com.ss.android.videoshop.api.IVideoPlayListener$Stub r0 = r6.f7025m
            if (r0 == 0) goto L64
            android.view.ViewGroup r5 = r0.getCurrentParent()
        L21:
            android.widget.FrameLayout r0 = r6.l
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 != r3) goto L66
            r5 = 1
        L2a:
            if (r7 == 0) goto L5e
            int r0 = r7.intValue()
            if (r0 != r9) goto L5e
            X.0Cqb r0 = r8.b
            boolean r0 = r0.FS()
            if (r0 == 0) goto L5c
            X.0Cqb r0 = r8.b
            boolean r0 = r0.Ru()
            if (r0 == 0) goto L5c
        L42:
            X.0Cqb r0 = r8.b
            com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM r0 = r0.getAnchorV4VM()
            X.0Cop r0 = r0.tl1()
            boolean r0 = r0.LJIIJ
            if (r0 == 0) goto L5b
            if (r5 == 0) goto L5b
            if (r3 == 0) goto L5b
            r2.LJI()
            r0 = 7
            com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock.LJIJJ(r2, r1, r1, r4, r0)
        L5b:
            return
        L5c:
            r3 = 0
            goto L42
        L5e:
            if (r5 == 0) goto L5b
            r2.LJJIFFI()
            return
        L64:
            r5 = r4
            goto L21
        L66:
            r5 = 0
            goto L2a
        L68:
            if (r7 == 0) goto Lb6
            int r0 = r7.intValue()
            if (r0 != r9) goto Lb6
            boolean r0 = com.bytedance.android.ec.core.abtest.ECExperiments.LJIIZILJ()
            if (r0 == 0) goto La5
            X.0Cqb r0 = r8.b
            boolean r0 = r0.LIZJ()
            if (r0 == 0) goto L94
            X.0Cqb r0 = r8.b
            boolean r0 = r0.FS()
            if (r0 != 0) goto L87
        L86:
            r1 = 1
        L87:
            r2.LJJI(r3, r3, r1)
            X.0Cqb r0 = r8.b
            X.0CqR r0 = r0.xx()
            r0.LJI(r9)
            return
        L94:
            X.0Cqb r0 = r8.b
            boolean r0 = r0.FS()
            if (r0 == 0) goto L86
            X.0Cqb r0 = r8.b
            boolean r0 = r0.Ru()
            if (r0 != 0) goto L87
            goto L86
        La5:
            X.0Cqb r0 = r8.b
            boolean r0 = r0.FS()
            if (r0 == 0) goto L86
            X.0Cqb r0 = r8.b
            boolean r0 = r0.LIZJ()
            if (r0 == 0) goto L87
            goto L86
        Lb6:
            X.0Cqb r0 = r8.b
            int r3 = r0.getLastPosition()
            if (r7 == 0) goto L5b
            int r0 = r7.intValue()
            if (r0 != r3) goto L5b
            r2.LJJI(r1, r1, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.HeadVideoView.onPageSelected(int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeadVideoView(Context context, InterfaceC330420Cqb headAbility, Function0<Unit> onVideoContentVisible) {
        Object objAddVideoFloatManagerListener;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(headAbility, "headAbility");
        Intrinsics.checkNotNullParameter(onVideoContentVisible, "onVideoContentVisible");
        this.a = new C328270Cn8();
        this.b = headAbility;
        this.c = onVideoContentVisible;
        this.k = new ALambdaS891S0100000_7(this, 260);
        if (!C322530Cds.LIZ()) {
            View.inflate(context, R.layout.__res_0x7f0d0ce3, this);
            this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mk__res_0x7f0a54ef);
            this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mla);
            this.f = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s9g);
        } else {
            VideoCoverLayout videoCoverLayout = new VideoCoverLayout(context, new InterfaceC332890Cua() { // from class: X.0CqL
                @Override // X.InterfaceC332890Cua
                public final boolean LJI() {
                    return true;
                }

                @Override // X.InterfaceC332890Cua
                public final void LIZ() {
                    this.LIZ.b.r7().LIZLLL(false);
                }

                @Override // X.InterfaceC332890Cua
                public final void LIZIZ() {
                    this.LIZ.b.r7().LIZLLL(true);
                }

                @Override // X.InterfaceC332890Cua
                public final boolean isPlaying() {
                    PlayerBlock playerBlock = this.LIZ.h;
                    if (playerBlock == null || !playerBlock.isPlaying()) {
                        return false;
                    }
                    return true;
                }

                @Override // X.InterfaceC332890Cua
                public final void LIZJ(float f) {
                    PlayerBlock playerBlock = this.LIZ.h;
                    if (playerBlock != null) {
                        playerBlock.LJJIIZ(f * 100);
                    }
                }

                @Override // X.InterfaceC332890Cua
                public final void LJ(boolean z) {
                    this.LIZ.b.getLogAbility().LJFF(z);
                }

                @Override // X.InterfaceC332890Cua
                public final void LJFF(boolean z) {
                    this.LIZ.b.getLogAbility().LIZLLL(!z);
                }

                @Override // X.InterfaceC332890Cua
                public final void LJII(boolean z) {
                    PlayerBlock playerBlock = this.LIZ.h;
                    if (playerBlock != null) {
                        playerBlock.LJIIJ(null, true);
                    }
                    this.LIZ.b.getLogAbility().LIZJ(!z);
                }

                @Override // X.InterfaceC332890Cua
                public final void LIZLLL(boolean z) {
                    PlayerBlock playerBlock = this.LIZ.h;
                    if (playerBlock != null && playerBlock.isPlaying()) {
                        PlayerBlock playerBlock2 = this.LIZ.h;
                        if (playerBlock2 != null) {
                            playerBlock2.LJJIFFI();
                        }
                        PlayerBlock playerBlock3 = this.LIZ.h;
                        if (playerBlock3 != null) {
                            playerBlock3.LJIJI();
                        }
                        HeadVideoAutoPlayController headVideoAutoPlayController = HeadVideoAutoPlayController.LIZ;
                        if (HeadVideoAutoPlayController.LJI) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            LinkedList<Long> linkedList = HeadVideoAutoPlayController.LIZLLL;
                            linkedList.add(0, Long.valueOf(System.currentTimeMillis()));
                            if (linkedList.size() > 21) {
                                linkedList.remove(linkedList.size() - 1);
                            }
                            Long l = (Long) CollectionsKt___CollectionsKt.getOrNull(linkedList, 20);
                            if (l != null && jCurrentTimeMillis - l.longValue() < 259200000) {
                                HeadVideoAutoPlayController.LIZJ = Long.valueOf(jCurrentTimeMillis);
                                linkedList.clear();
                                HeadVideoAutoPlayController.LJ();
                            }
                            HeadVideoAutoPlayController.LJ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("call onPauseClick: records size=");
                            sb.append(linkedList.size());
                            sb.append(" stopAutoPlayFlag=");
                            sb.append(HeadVideoAutoPlayController.LIZJ);
                            HeadVideoAutoPlayController.LIZLLL(StringBuilderCache.release(sb));
                        }
                        this.LIZ.b.getAnchorV4VM().tl1().LJIIJ = false;
                    } else {
                        PlayerBlock playerBlock4 = this.LIZ.h;
                        if (playerBlock4 != null) {
                            playerBlock4.LJI();
                        }
                        PlayerBlock playerBlock5 = this.LIZ.h;
                        if (playerBlock5 != null) {
                            PlayerBlock.LJIJJ(playerBlock5, true, false, null, 6);
                        }
                    }
                    this.LIZ.b.getLogAbility().LJ(z);
                    InterfaceC330310CqQ interfaceC330310CqQLLLFZ = this.LIZ.b.LLLFZ();
                    if (interfaceC330310CqQLLLFZ != null) {
                        interfaceC330310CqQLLLFZ.LIZIZ(false);
                    }
                }
            });
            this.l = videoCoverLayout;
            addView(videoCoverLayout, new FrameLayout.LayoutParams(-1, -1));
        }
        IVideoFloatWindowAdapter liveWindowService = getLiveWindowService();
        if (liveWindowService != null) {
            objAddVideoFloatManagerListener = liveWindowService.addVideoFloatManagerListener(new ECVideoFloatManagerListener() { // from class: X.0CqM
                @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
                public final void onClick() {
                    ECVideoFloatManagerListener.DefaultImpls.onClick(this);
                }

                @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
                public final void onReturnClick() {
                    ECVideoFloatManagerListener.DefaultImpls.onReturnClick(this);
                }

                @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
                public final void onShow() {
                    ECVideoFloatManagerListener.DefaultImpls.onShow(this);
                }

                @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
                public final void onClose(boolean z) {
                    ECVideoFloatManagerListener.DefaultImpls.onClose(this, z);
                }

                @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
                public final void onMuteButtonClick(boolean z) {
                    PlayerBlock playerBlock;
                    PlayerBlock playerBlock2;
                    if (!z && (playerBlock = this.LIZ.h) != null && playerBlock.isPlaying() && (playerBlock2 = this.LIZ.h) != null && !playerBlock2.v) {
                        playerBlock2.LJIIJ(null, true);
                    }
                }
            });
        } else {
            objAddVideoFloatManagerListener = null;
        }
        this.j = objAddVideoFloatManagerListener;
        headAbility.r7().LJIILLIIL(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x040e A[PHI: r8 r10
      0x040e: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v2 java.lang.String) binds: [B:275:0x03f4, B:259:0x03c0] A[DONT_GENERATE, DONT_INLINE]
      0x040e: PHI (r10v2 int) = (r10v1 int), (r10v3 int) binds: [B:275:0x03f4, B:259:0x03c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0150  */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0CqR] */
    /* JADX WARN: Type inference failed for: r11v0, types: [X.0CTK, X.0Cp8, android.view.View, android.view.ViewGroup, com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.HeadVideoView, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v16, types: [T, android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v17, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r1v19, types: [android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock] */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, android.view.View, android.widget.ImageView, com.bytedance.android.shopping.anchorv4.voavhs.blur.BlurImageView] */
    /* JADX WARN: Type inference failed for: r9v0, types: [android.view.ViewGroup, com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock] */
    @Override // X.InterfaceC331050Crc
    /* renamed from: LJJII, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderMediaModel r12, int r13, java.lang.Integer r14) {
        /*
            Method dump skipped, instructions count: 1146
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.voavhs.headv2.item.HeadVideoView.LJIIIZ(com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderMediaModel, int, java.lang.Integer):void");
    }
}
