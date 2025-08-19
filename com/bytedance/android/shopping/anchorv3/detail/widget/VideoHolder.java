package com.bytedance.android.shopping.anchorv3.detail.widget;

import X.AbstractC321670CcU;
import X.C0CTK;
import X.C329450Cp2;
import X.C329630CpK;
import X.C357840Dtj;
import X.InterfaceC321930Ccu;
import X.InterfaceC333440CvT;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.LiveUtil;
import com.bytedance.android.ec.host.api.player.PlayInfo;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.anchorv3.detail.widget.VideoHolder;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayAbilityUtil;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerBlock;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerViewScene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes53.dex */
public final class VideoHolder extends AbstractC321670CcU implements C0CTK, InterfaceC333440CvT {
    public final Context c;
    public final C329450Cp2 d;
    public final boolean e;
    public final InterfaceC321930Ccu f;
    public final boolean g;
    public FrameLayout h;
    public ImageView i;
    public View j;
    public ProgressBar k;
    public PlayerBlock l;

    /* renamed from: m, reason: collision with root package name */
    public PlayInfo f7022m;
    public ECUrlModel n;
    public Function0<Unit> o;
    public Function1<? super Boolean, Unit> p;
    public Function1<? super Float, Unit> q;

    @Override // X.C0CTK
    public final void onPlayStatusChange(boolean z) {
    }

    @Override // X.InterfaceC333440CvT
    public final void onTransitionBegin(int i) {
    }

    @Override // X.InterfaceC333440CvT
    public final void onTransitionChanged(int i, float f) {
    }

    @Override // X.InterfaceC333440CvT
    public final PlayerBlock getPlayer() {
        return this.l;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.bytedance.android.ec.host.api.player.IPlayAbility, com.ss.android.videoshop.api.IVideoPlayListener$Stub] */
    public final void LJII() {
        IAdapterService iAdapterService;
        IVideoFloatWindowAdapter liveWindowService;
        PlayerBlock playerBlock = this.l;
        if (playerBlock != null && !playerBlock.LJIILLIIL() && LiveUtil.INSTANCE.isLivePluginInstalled()) {
            ?? r0 = playerBlock.f7025m;
            if ((r0 != 0 && r0.isPlaying()) || (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) == null || (liveWindowService = iAdapterService.getLiveWindowService()) == null) {
                return;
            }
            liveWindowService.toggleLiveAudio(false);
        }
    }

    @Override // X.C0CTK
    public final void LJIIJJI(boolean z) {
        LJIIIIZZ(z);
    }

    @Override // X.C0CTK
    public final void LJIL(boolean z) {
        ImageView imageView = this.i;
        if (imageView != null) {
            imageView.setSelected(!z);
        }
    }

    public final void LJIIIIZZ(boolean z) {
        int i;
        View view = this.j;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
        InterfaceC321930Ccu interfaceC321930Ccu = this.f;
        if (interfaceC321930Ccu != null) {
            interfaceC321930Ccu.LJIJ(z);
        }
    }

    @Override // X.C0CTK
    public final void onPlayProgressChange(float f) {
        float fFloor = (float) Math.floor(f);
        ProgressBar progressBar = this.k;
        if (progressBar != null) {
            progressBar.setProgress((int) fFloor);
        }
        Function1<? super Float, Unit> function1 = this.q;
        if (function1 != null) {
            function1.invoke(Float.valueOf(f));
        }
    }

    @Override // X.AbstractC321670CcU
    public final View LIZLLL(LayoutInflater layoutInflater) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        boolean z = false;
        final View view = ShoppingAsyncInflater.Companion.get(this.c).getView(R.layout.__res_0x7f0d0cbc, null, false);
        this.i = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mk__res_0x7f0a54ef);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mla);
        this.k = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s9g);
        PlayerBlock playerBlock = (PlayerBlock) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tkb);
        this.l = playerBlock;
        if (playerBlock != null) {
            playerBlock.LJIILIIL(null, this.g);
        }
        PlayerBlock playerBlock2 = this.l;
        if (playerBlock2 != null) {
            playerBlock2.setForbidPlay(this.e);
        }
        PlayerBlock playerBlock3 = this.l;
        if (playerBlock3 != null) {
            playerBlock3.setCollisionNegotiator(this.d);
        }
        this.h = (FrameLayout) view;
        PlayerBlock playerBlock4 = this.l;
        if (playerBlock4 != null) {
            playerBlock4.setPlayBlockClickListener(this.p);
        }
        PlayerBlock playerBlock5 = this.l;
        if (playerBlock5 != null) {
            PlayAbilityUtil playAbilityUtil = PlayAbilityUtil.LIZ;
            PlayInfo playInfo = this.f7022m;
            playAbilityUtil.getClass();
            PlayerBlock.LJIIIZ(playerBlock5, new C329630CpK(playInfo, null, PlayerViewScene.SCENE_OTHERS), this.n, false, null, null, null, 60);
        }
        PlayerBlock playerBlock6 = this.l;
        if (playerBlock6 != null) {
            playerBlock6.LJFF(this);
        }
        ImageView imageView = this.i;
        if (imageView != null) {
            PlayerBlock playerBlock7 = this.l;
            if (playerBlock7 != null && playerBlock7.v) {
                z = true;
            }
            imageView.setSelected(!z);
        }
        ImageView imageView2 = this.i;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS42S0100000_4(this, 34));
        }
        if (this.g) {
            ImageView imageView3 = this.i;
            if (imageView3 != null) {
                ViewGroup.LayoutParams layoutParams = imageView3.getLayoutParams();
                layoutParams.width = C357840Dtj.LIZIZ(36);
                layoutParams.height = C357840Dtj.LIZIZ(24);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView3, layoutParams);
            }
            ImageView imageView4 = this.i;
            if (imageView4 != null) {
                imageView4.setImageResource(R.drawable.__res_0x7f0810d4);
            }
        }
        PlayerBlock playerBlock8 = this.l;
        if (playerBlock8 != null) {
            playerBlock8.p = new ALambdaS838S0100000_7(this, 170);
        }
        PlayerBlock playerBlock9 = this.l;
        if (playerBlock9 != null) {
            TimonTransmit.android_view_View_post(playerBlock9, new Runnable() { // from class: X.0CfE
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    VideoHolder videoHolder = this.a;
                    view.getHeight();
                    videoHolder.getClass();
                }
            });
        }
        PlayerBlock playerBlock10 = this.l;
        if (playerBlock10 != null) {
            playerBlock10.setLogAction(this.f);
        }
        return view;
    }

    public final void LJI(PlayInfo videoModel, ECUrlModel eCUrlModel, Function0<Unit> clickCB) {
        Intrinsics.checkNotNullParameter(videoModel, "videoModel");
        Intrinsics.checkNotNullParameter(clickCB, "clickCB");
        this.f7022m = videoModel;
        this.n = eCUrlModel;
        this.o = clickCB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoHolder(Context context, C329450Cp2 c329450Cp2, boolean z, boolean z2, int i) {
        super(context);
        c329450Cp2 = (i & 2) != 0 ? null : c329450Cp2;
        z = (i & 4) != 0 ? false : z;
        z2 = (i & 16) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = context;
        this.d = c329450Cp2;
        this.e = z;
        this.f = null;
        this.g = z2;
    }
}
