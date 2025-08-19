package com.ss.android.ugc.aweme.landpage;

import X.C0YWY;
import X.C1665280tKN;
import X.C1665380tKX;
import X.C1972707hK;
import X.C19818112Zc;
import X.C870850XzE;
import X.C872930Y6e;
import X.InterfaceC1665460tKf;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.landpage.player.IAdLandpagePlayerService;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.FeedInteractStickerManager;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class AdLandpagePlayerService implements IAdLandpagePlayerService, ByteXGenericLifecycleObserver {

    /* renamed from: m, reason: collision with root package name */
    public static volatile AdLandpagePlayerService f10971m;
    public Aweme a;
    public ViewGroup b;
    public KeepSurfaceTextureView c;
    public IPlayerManager d;
    public OnUIPlayListener e;
    public C0YWY f;
    public FeedInteractStickerManager g;
    public C872930Y6e h;
    public boolean i;
    public Lifecycle j;
    public boolean k;
    public final C870850XzE l = new InterfaceC1665460tKf() { // from class: X.0XzE
        @Override // X.InterfaceC1665460tKf
        public final Function1<InteractStickerStruct, Boolean> getInteractStickerFilter() {
            return null;
        }

        @Override // X.InterfaceC1665460tKf
        public final AbstractC1665450tKe LLJJJIL() {
            return C0Z1W.LIZ().newInstanceInteractStickerWidget();
        }
    };

    public static AdLandpagePlayerService LJ() {
        if (f10971m == null) {
            synchronized (AdLandpagePlayerService.class) {
                if (f10971m == null) {
                    f10971m = new AdLandpagePlayerService();
                }
            }
        }
        return f10971m;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public static IAdLandpagePlayerService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdLandpagePlayerService.class, false);
        if (serviceFromMap != null) {
            return (IAdLandpagePlayerService) serviceFromMap;
        }
        return LJ();
    }

    public final void LIZJ() {
        this.i = true;
        C0YWY c0ywy = this.f;
        if (c0ywy != null) {
            c0ywy.LJIIIIZZ();
        }
        ViewGroup viewGroup = this.b;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    public final void LJII() {
        C0YWY c0ywy = this.f;
        if (c0ywy != null) {
            c0ywy.LJIILJJIL(this.d);
        }
        C0YWY c0ywy2 = this.f;
        if (c0ywy2 != null) {
            c0ywy2.LJIIJ();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        Lifecycle lifecycle = this.j;
        if (lifecycle != null) {
            lifecycle.removeObserver(this);
        }
        this.j = null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        IPlayerManager iPlayerManager = this.d;
        if (iPlayerManager != null) {
            iPlayerManager.setOnUIPlayListener(this.e);
        }
        C0YWY c0ywy = this.f;
        if (c0ywy != null) {
            c0ywy.LJIIIIZZ();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        IPlayerManager iPlayerManager = this.d;
        if (iPlayerManager != null) {
            iPlayerManager.setOnUIPlayListener(this.h);
        }
        if (!this.i) {
            LJII();
        }
    }

    public final void LJI() {
        KeepSurfaceTextureView keepSurfaceTextureView = this.c;
        if (keepSurfaceTextureView != null) {
            float[] fArr = new float[9];
            Matrix matrix = new Matrix();
            keepSurfaceTextureView.getTransform(matrix);
            matrix.getValues(fArr);
            float f = fArr[0];
            float f2 = fArr[4];
            float f3 = fArr[2];
            float f4 = fArr[5];
            Aweme aweme = this.a;
            int i = (int) (keepSurfaceTextureView.getLayoutParams().width * f);
            int i2 = (int) (keepSurfaceTextureView.getLayoutParams().height * f2);
            int i3 = (int) f3;
            int i4 = (int) f4;
            if (aweme != null) {
                C1665280tKN c1665280tKN = new C1665280tKN();
                c1665280tKN.LIZIZ = aweme.getAuthorUid();
                c1665280tKN.LIZ = "getEventType()";
                c1665280tKN.LIZJ = aweme.getAid();
                c1665280tKN.LIZLLL = C1972707hK.LIZ.LIZIZ(aweme.getRequestId());
                FeedInteractStickerManager feedInteractStickerManager = this.g;
                if (feedInteractStickerManager != null) {
                    feedInteractStickerManager.LJIIJJI(aweme);
                    feedInteractStickerManager.LIZLLL = new C1665380tKX(i, i2, i3, i4);
                    feedInteractStickerManager.LJ = c1665280tKN;
                    feedInteractStickerManager.LJIIIIZZ = false;
                    feedInteractStickerManager.LIZIZ();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.landpage.player.IAdLandpagePlayerService
    public final void setPlayer(IPlayerManager iPlayerManager) {
        this.d = iPlayerManager;
    }

    public final void LJIIIIZZ(String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        Aweme aweme = this.a;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("landing_ad", awemeRawAdLIZIZ, str, null);
        c19818112ZcLJ.LIZLLL(UGCMonitor.TYPE_VIDEO, "refer");
        c19818112ZcLJ.LJIIIZ();
    }

    public final void LJIIIZ(ViewGroup viewGroup) {
        if (viewGroup == null || GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.n7e) != null) {
            return;
        }
        viewGroup.addView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(AppContextManager.INSTANCE.getApplicationContext()), R.layout.__res_0x7f0d1fee, null, false));
    }

    @Override // com.ss.android.ugc.aweme.landpage.player.IAdLandpagePlayerService
    public final void LIZ(Lifecycle lifecycle, View view, String creativeId) throws Resources.NotFoundException {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        this.k = false;
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        LJIIIZ(viewGroup);
        LJFF(lifecycle, view, creativeId);
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0Y6g
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJII();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.landpage.player.IAdLandpagePlayerService
    public final void LIZIZ(Lifecycle lifecycle, Window window, String creativeId) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(creativeId, "creativeId");
        this.k = true;
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, android.R.id.content);
        if (viewGroup == null) {
            return;
        }
        LJIIIZ(viewGroup);
        LJFF(lifecycle, viewGroup, creativeId);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0126  */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0Y6e] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(androidx.lifecycle.Lifecycle r11, android.view.View r12, java.lang.String r13) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.landpage.AdLandpagePlayerService.LJFF(androidx.lifecycle.Lifecycle, android.view.View, java.lang.String):void");
    }

    public final void LJIIJ(float f, int i, int i2, KeepSurfaceTextureView keepSurfaceTextureView) {
        float f2;
        if (i2 > 0 && i > 0 && f > 0.0f) {
            float f3 = i2 / i;
            float f4 = 1.0f;
            if (f3 > f) {
                float f5 = f3 / f;
                f2 = 1.0f;
                f4 = f5;
            } else {
                f2 = f / f3;
            }
            int i3 = i / 2;
            int i4 = i2 / 2;
            if (keepSurfaceTextureView != null) {
                Matrix matrix = new Matrix();
                matrix.setScale(f4, f2, i3, i4);
                keepSurfaceTextureView.setTransform(matrix);
            }
        }
    }
}
