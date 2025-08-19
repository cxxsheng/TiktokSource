package com.ss.android.ugc.aweme.shortvideo.followingshoot;

import X.AbstractC2274651Dts;
import X.C0R03;
import X.C0R1H;
import X.C0R8K;
import X.C0RAC;
import X.C0RAH;
import X.C0RHL;
import X.C1339120kqJ;
import X.C1386110m46;
import X.C1386130m48;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680170QfM;
import X.C692300Qyv;
import X.C692560QzL;
import X.C694510R5y;
import X.C695660RAj;
import X.C695670RAk;
import X.C695700RAn;
import X.C695710RAo;
import X.C699860RQn;
import X.C701690RXo;
import X.InterfaceC1386040m3z;
import X.InterfaceC1386190m4E;
import X.InterfaceC1761400vpP;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC687510QrC;
import X.InterfaceC687550QrG;
import X.InterfaceC688950QtW;
import X.InterfaceC692890Qzs;
import X.InterfaceC695430R9m;
import X.InterfaceC697230RGk;
import X.InterfaceTextureViewSurfaceTextureListenerC695690RAm;
import Y.AConsumerS103S0100000_16;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.creativex.camerakit.camera.session.ICaptureSessionProtoService;
import com.bytedance.creativex.camerakit.camera.session.PreviewRatio;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.asve.recorder.media.IMediaController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.property.RecordTemplateVideoImplicitLoadEnable;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.download.IDownloadVideoService;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.followingshoot.RecordFollowingShootComponent;
import com.ss.android.ugc.aweme.shortvideo.followingshoot.RecordFollowingShootDragProgressBar;
import com.ss.android.ugc.aweme.shortvideo.followingshoot.RecordTrendsShootDragScene;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.preset.RecordPresetResourceLoader;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.gamora.recorder.choosemusic.groupedfeatureapi.RecordMusicRootComponent;
import com.ss.android.vesdk.listener.VERetCallback;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creative.DemonstrationContent;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS953S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class RecordFollowingShootComponent extends LogicComponent<InterfaceTextureViewSurfaceTextureListenerC695690RAm> implements InterfaceTextureViewSurfaceTextureListenerC695690RAm, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] L;
    public boolean A;
    public long B;
    public PreviewRatio C;
    public Boolean D;
    public Long E;
    public C695710RAo F;
    public boolean G;
    public long H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public DemonstrationContent f12481J;
    public C695710RAo K;
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public final Lazy d;
    public final Lazy e;
    public final C694510R5y<Boolean> f;
    public final Lazy g;
    public final RecordFollowingShootComponent h;
    public final C680150QfK i;
    public final C680150QfK j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public C695670RAk f12482m;
    public String n;
    public IDownloadVideoService o;
    public int p;
    public boolean q;
    public int r;
    public Surface s;

    /* renamed from: t, reason: collision with root package name */
    public AVMusic f12483t;
    public boolean u;
    public boolean v;
    public Long w;
    public final CountDownLatch x;
    public C695700RAn y;
    public boolean z;

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
    }

    @Override // X.InterfaceTextureViewSurfaceTextureListenerC695690RAm
    public final boolean CC() {
        return this.q;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.h;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceTextureViewSurfaceTextureListenerC695690RAm
    public final C694510R5y uZ0() {
        return this.f;
    }

    @Override // X.InterfaceTextureViewSurfaceTextureListenerC695690RAm
    public final void O11() {
        this.E = Long.valueOf(System.currentTimeMillis());
    }

    public final InterfaceC687550QrG getCameraApiComponent() {
        return (InterfaceC687550QrG) this.i.getValue(this, L[0]);
    }

    public final ShortVideoContext getShortVideoContext() {
        return (ShortVideoContext) this.j.getValue(this, L[1]);
    }

    @Override // X.InterfaceTextureViewSurfaceTextureListenerC695690RAm
    public final void rH0() {
        IMediaController.DefaultImpls.stopPrePlay$default(x0(), null, 1, null);
    }

    public final RecordTrendsShootDragScene u0() {
        return (RecordTrendsShootDragScene) this.d.getValue();
    }

    public final IMediaController x0() {
        return (IMediaController) this.e.getValue();
    }

    @Override // X.InterfaceTextureViewSurfaceTextureListenerC695690RAm
    public final void bO0() {
        InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) findReadyComponent(this, InterfaceC687510QrC.class);
        if (interfaceC687510QrC != null && interfaceC687510QrC.Oc0(null)) {
            t0(false);
            F0();
        }
    }

    public final boolean z0() {
        C692300Qyv c692300QyvNA;
        InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) findReadyComponent(this, InterfaceC692890Qzs.class);
        if (interfaceC692890Qzs != null && (c692300QyvNA = interfaceC692890Qzs.nA()) != null) {
            return Intrinsics.areEqual(c692300QyvNA.getValue(), Boolean.TRUE);
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(RecordFollowingShootComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(RecordFollowingShootComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        L = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean B0() {
        C694510R5y c694510R5yUh;
        C0R8K c0r8k;
        Effect effectLIZ;
        InterfaceC697230RGk interfaceC697230RGk = (InterfaceC697230RGk) findReadyComponent(this, C0RHL.class);
        if (interfaceC697230RGk != null && (c694510R5yUh = interfaceC697230RGk.uh()) != null && (c0r8k = (C0R8K) c694510R5yUh.LIZLLL()) != null && (effectLIZ = c0r8k.LIZ()) != null && !TextUtils.isEmpty(effectLIZ.getExtra())) {
            return C699860RQn.LJIILJJIL(effectLIZ.getExtra(), "cannot_cancel_music");
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean D0() {
        Effect effectLIZ;
        C694510R5y c694510R5yUh;
        C0R8K c0r8k;
        InterfaceC697230RGk interfaceC697230RGk = (InterfaceC697230RGk) findReadyComponent(this, C0RHL.class);
        if (interfaceC697230RGk != null && (c694510R5yUh = interfaceC697230RGk.uh()) != null && (c0r8k = (C0R8K) c694510R5yUh.LIZLLL()) != null) {
            effectLIZ = c0r8k.LIZ();
        } else {
            effectLIZ = null;
        }
        return C699860RQn.LJIIJJI(effectLIZ);
    }

    @Override // X.InterfaceTextureViewSurfaceTextureListenerC695690RAm
    public final void DV() {
        int i = this.r;
        if (i == 3 || i == 5 || i == 6 || i == 7) {
            yG();
            if (z0()) {
                return;
            }
            RecordMusicRootComponent recordMusicRootComponent = (RecordMusicRootComponent) findReadyComponent(this, RecordMusicRootComponent.class);
            if ((recordMusicRootComponent == null || !recordMusicRootComponent.LJJII()) && this.r == 3) {
                t0(true);
            }
        }
    }

    @Override // X.InterfaceTextureViewSurfaceTextureListenerC695690RAm
    public final void Qk1() {
        if (!((Boolean) RecordTemplateVideoImplicitLoadEnable.LIZ.getValue()).booleanValue() && this.E != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Long l = this.E;
            Intrinsics.checkNotNull(l);
            FollowingShootMobUtils.LIZ("small_window_loading_time", Long.valueOf(jCurrentTimeMillis - l.longValue()), getShortVideoContext());
        }
    }

    @Override // X.InterfaceTextureViewSurfaceTextureListenerC695690RAm
    public final void yG() {
        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "TrendsShootSameComponent", "releaseFollowingShot");
        TextureView textureView = u0().f;
        if (textureView != null) {
            textureView.setSurfaceTextureListener(null);
        }
        x0().LJIIIZ(null, 0, 0, true);
        Surface surface = this.s;
        if (surface != null) {
            surface.release();
        }
        this.s = null;
        this.G = true;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        String str = this.n;
        if (str != null && this.p == 1) {
            ToolsLogUtil.i(C1339120kqJ.LIZIZ, "TrendsShootSameComponent", "cancelDownload");
            IDownloadVideoService iDownloadVideoService = this.o;
            if (iDownloadVideoService != null) {
                iDownloadVideoService.cancelDownload(str);
            }
        }
        yG();
        C0R03 c0r03 = (C0R03) findReadyComponent(this, C0R03.class);
        if (c0r03 != null) {
            c0r03.Im0(26);
        }
        C695670RAk c695670RAk = this.f12482m;
        if (c695670RAk != null) {
            x0().LJJJIL(c695670RAk);
        }
        this.x.countDown();
        C695660RAj.LIZ = -1;
        super.onDestroy();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onPause() {
        super.onPause();
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPause, isShowing: ");
        sb.append(this.f.LIZLLL());
        ToolsLogUtil.i(c1339120kqJ, "TrendsShootSameComponent", StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(this.f.LIZLLL(), Boolean.TRUE)) {
            return;
        }
        rH0();
        x0().LJIIIZ(null, 0, 0, false);
        InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) findReadyComponent(this, InterfaceC692890Qzs.class);
        if (interfaceC692890Qzs != null) {
            interfaceC692890Qzs.LLZLI(false);
        }
    }

    @Override // X.InterfaceTextureViewSurfaceTextureListenerC695690RAm
    public final void onViewCreated() {
        DemonstrationContent demonstrationContent = this.f12481J;
        SmartImageView smartImageView = null;
        if (demonstrationContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("demonstrationContent");
            demonstrationContent = null;
        }
        Float width = demonstrationContent.getWidth();
        Intrinsics.checkNotNull(width);
        int iFloatValue = (int) width.floatValue();
        Float height = demonstrationContent.getHeight();
        Intrinsics.checkNotNull(height);
        int iFloatValue2 = (int) height.floatValue();
        C695710RAo c695710RAo = new C695710RAo(iFloatValue, iFloatValue2);
        this.F = s0(iFloatValue, iFloatValue2);
        this.K = c695710RAo;
        if (!((Boolean) RecordTemplateVideoImplicitLoadEnable.LIZ.getValue()).booleanValue()) {
            DemonstrationContent demonstrationContent2 = this.f12481J;
            if (demonstrationContent2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("demonstrationContent");
                demonstrationContent2 = null;
            }
            String coverUrl = demonstrationContent2.getCoverUrl();
            if (coverUrl != null) {
                final RecordTrendsShootDragScene recordTrendsShootDragSceneU0 = u0();
                recordTrendsShootDragSceneU0.getClass();
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(coverUrl);
                SmartImageView smartImageView2 = recordTrendsShootDragSceneU0.d;
                if (smartImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("coverImage");
                } else {
                    smartImageView = smartImageView2;
                }
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0RAi
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view, Throwable th) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "RecordTrendsShootDragScene", "download cover onComplete");
                        if (Intrinsics.areEqual(recordTrendsShootDragSceneU0.a.uZ0().LIZLLL(), Boolean.TRUE)) {
                            return;
                        }
                        AppCompatImageView appCompatImageView = recordTrendsShootDragSceneU0.g;
                        CardView cardView = null;
                        if (appCompatImageView == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("loadingImage");
                            appCompatImageView = null;
                        }
                        appCompatImageView.setVisibility(0);
                        AppCompatImageView appCompatImageView2 = recordTrendsShootDragSceneU0.i;
                        if (appCompatImageView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("shadowImage");
                            appCompatImageView2 = null;
                        }
                        appCompatImageView2.setVisibility(0);
                        recordTrendsShootDragSceneU0.LLJJL();
                        RecordFollowingShootDragProgressBar recordFollowingShootDragProgressBar = recordTrendsShootDragSceneU0.j;
                        if (recordFollowingShootDragProgressBar == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("progressBar");
                            recordFollowingShootDragProgressBar = null;
                        }
                        recordFollowingShootDragProgressBar.setVisibility(8);
                        CardView cardView2 = recordTrendsShootDragSceneU0.c;
                        if (cardView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("dragGroup");
                        } else {
                            cardView = cardView2;
                        }
                        cardView.setAlpha(1.0f);
                        Object value = recordTrendsShootDragSceneU0.o.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        ((ObjectAnimator) value).start();
                        recordTrendsShootDragSceneU0.a.JB0(1);
                        recordTrendsShootDragSceneU0.a.O11();
                    }
                });
                return;
            }
            return;
        }
        u0().LLJJJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void F0() {
        /*
            r13 = this;
            java.lang.Class<X.0QrC> r0 = X.InterfaceC687510QrC.class
            X.0Ety r0 = r13.findReadyComponent(r13, r0)
            X.0QrC r0 = (X.InterfaceC687510QrC) r0
            r4 = 0
            r3 = 1
            r10 = 0
            if (r0 == 0) goto Ld4
            boolean r0 = r0.Oc0(r10)
            if (r0 != r3) goto Ld4
            com.ss.ugc.aweme.creative.DemonstrationContent r0 = r13.f12481J
            java.lang.String r7 = "demonstrationContent"
            if (r0 != 0) goto L1d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
            r0 = r10
        L1d:
            java.lang.String r0 = r0.getVideoPath()
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto Ld1
            com.ss.ugc.aweme.creative.DemonstrationContent r0 = r13.f12481J
            if (r0 != 0) goto L2f
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
            r0 = r10
        L2f:
            java.lang.Long r0 = r0.getTotalDuration()
            if (r0 == 0) goto Ld1
            com.ss.ugc.aweme.creative.DemonstrationContent r0 = r13.f12481J
            if (r0 != 0) goto L3d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
            r0 = r10
        L3d:
            java.lang.Long r0 = r0.getTotalDuration()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            long r5 = r0.longValue()
            r1 = 0
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 <= 0) goto Ld1
            r0 = 1
        L4f:
            java.lang.String r2 = "TrendsShootSameComponent"
            if (r0 == 0) goto L8b
            X.0kqJ r1 = X.C1339120kqJ.LIZIZ
            java.lang.String r0 = "load demonstration from saved"
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.i(r1, r2, r0)
            com.ss.android.ugc.aweme.shortvideo.ShortVideoContext r0 = r13.getShortVideoContext()
            boolean r0 = r0.u1
            if (r0 == 0) goto L64
            r13.v = r3
        L64:
            com.ss.ugc.aweme.creative.DemonstrationContent r0 = r13.f12481J
            if (r0 != 0) goto L6c
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
            r0 = r10
        L6c:
            java.lang.String r2 = r0.getVideoPath()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            com.ss.ugc.aweme.creative.DemonstrationContent r0 = r13.f12481J
            if (r0 != 0) goto L89
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
        L7a:
            java.lang.Long r0 = r10.getTotalDuration()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            long r0 = r0.longValue()
            A0(r13, r2, r0)
        L88:
            return
        L89:
            r10 = r0
            goto L7a
        L8b:
            X.0kqJ r1 = X.C1339120kqJ.LIZIZ
            java.lang.String r0 = "load demonstration by download"
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.i(r1, r2, r0)
            long r0 = java.lang.System.currentTimeMillis()
            com.ss.ugc.aweme.creative.DemonstrationContent r2 = r13.f12481J
            if (r2 != 0) goto L9e
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
            r2 = r10
        L9e:
            java.lang.String r7 = r2.getVideoUrl()
            if (r7 == 0) goto L88
            java.lang.String r2 = com.ss.android.ugc.aweme.utils.Md5Utils.hexDigest(r7)
            r13.n = r2
            com.ss.android.ugc.aweme.services.IExternalService$Companion r2 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            com.ss.android.ugc.aweme.services.IExternalService r2 = com.ss.android.ugc.aweme.services.IExternalService.Companion.getOrDefault$default(r2, r10, r3, r10)
            com.ss.android.ugc.aweme.services.download.IDownloadVideoService r5 = r2.downloadVideoService()
            r13.o = r5
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            java.lang.String r6 = r13.n
            if (r6 != 0) goto Lbf
            java.lang.String r6 = ""
        Lbf:
            com.ss.android.ugc.aweme.shortvideo.followingshoot.RecordFollowingShootComponent$demonstrationDownload$1$1 r8 = new com.ss.android.ugc.aweme.shortvideo.followingshoot.RecordFollowingShootComponent$demonstrationDownload$1$1
            r8.<init>()
            com.ss.android.ugc.aweme.services.download.DownloadMonitorData r9 = new com.ss.android.ugc.aweme.services.download.DownloadMonitorData
            r0 = -1
            r9.<init>(r4, r3, r0)
            r11 = 16
            r12 = r10
            com.ss.android.ugc.aweme.services.download.IDownloadVideoService.DefaultImpls.startDownload$default(r5, r6, r7, r8, r9, r10, r11, r12)
            return
        Ld1:
            r0 = 0
            goto L4f
        Ld4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.followingshoot.RecordFollowingShootComponent.F0():void");
    }

    @Override // X.InterfaceTextureViewSurfaceTextureListenerC695690RAm
    public final void NL0() {
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("before swapSurface, followingInSmallWindow: ");
        sb.append(this.q);
        sb.append(", changeSurfaceDone: ");
        sb.append(this.z);
        ToolsLogUtil.i(c1339120kqJ, "TrendsShootSameComponent", StringBuilderCache.release(sb));
        if (!this.z) {
            return;
        }
        this.z = false;
        x0().LJIIIZ(null, 0, 0, false);
        if (this.q) {
            C695710RAo c695710RAoS0 = s0(getCameraApiComponent().od().getMeasuredWidth(), getCameraApiComponent().od().getMeasuredHeight());
            if (Intrinsics.areEqual(c695710RAoS0, this.F)) {
                x0().LJIJ(this.s, new RecordFollowingShootComponent$changeFollowingSurface$1(this));
                return;
            } else {
                this.F = c695710RAoS0;
                this.D = Boolean.TRUE;
                return;
            }
        }
        x0().LJIJ(getCameraApiComponent().getSurface(), new VERetCallback() { // from class: com.ss.android.ugc.aweme.shortvideo.followingshoot.RecordFollowingShootComponent$changeRecordSurface$1
            @Override // com.ss.android.vesdk.listener.RetCallback
            public final void onDone(int i) {
                MapModeKtxKt.runOnUiThread(C2274291DtI.LJFF(this.LIZ), 0L, new ALambdaS847S0100000_16(this.LIZ, 502));
            }
        });
    }

    @Override // X.InterfaceTextureViewSurfaceTextureListenerC695690RAm
    public final void oC() {
        if (!((Keva) this.g.getValue()).getBoolean("following_window_keva_key", false)) {
            final RecordTrendsShootDragScene recordTrendsShootDragSceneU0 = u0();
            Activity activity = recordTrendsShootDragSceneU0.getActivity();
            if (activity != null) {
                InterfaceC1386040m3z interfaceC1386040m3z = recordTrendsShootDragSceneU0.n;
                if (interfaceC1386040m3z != null) {
                    interfaceC1386040m3z.LIZ();
                }
                C1386130m48 c1386130m48 = new C1386130m48();
                C1386110m46 c1386110m46 = c1386130m48.LIZ;
                c1386110m46.LIZLLL = true;
                c1386110m46.LJJII = false;
                c1386110m46.LJIIZILJ = true;
                c1386110m46.LJ = false;
                c1386130m48.LIZ(-1);
                c1386130m48.LIZ.LIZIZ = PageSessionHandleDelay.DEFAULT;
                c1386130m48.LIZ.LJIIL = activity.getString(R.string.__res_0x7f1173ef);
                c1386130m48.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.TextReverse));
                c1386130m48.LIZ.LJFF = true;
                int iDip2Px = (int) UIUtils.dip2Px(recordTrendsShootDragSceneU0.getActivity(), 4.0f);
                C1386110m46 c1386110m462 = c1386130m48.LIZ;
                c1386110m462.LJI = iDip2Px;
                c1386110m462.LJJ = new InterfaceC1386190m4E() { // from class: X.0RAs
                    @Override // X.InterfaceC1386190m4E
                    public final void bubbleDismiss() {
                        recordTrendsShootDragSceneU0.n = null;
                    }
                };
                InterfaceC1386040m3z interfaceC1386040m3zLIZ = CreativeStylePopoverFactory.LIZ(activity, 1605, c1386130m48);
                TextureView textureView = recordTrendsShootDragSceneU0.f;
                if (textureView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("textureView");
                    textureView = null;
                }
                interfaceC1386040m3zLIZ.LJIILIIL(textureView, 5, true);
                recordTrendsShootDragSceneU0.n = interfaceC1386040m3zLIZ;
            }
            ((Keva) this.g.getValue()).storeBoolean("following_window_keva_key", true);
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        super.onResume();
        boolean z = getShortVideoContext().b.k;
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume, isShowing: ");
        sb.append(this.f.LIZLLL());
        sb.append(", isRetakeMode: ");
        sb.append(z);
        ToolsLogUtil.i(c1339120kqJ, "TrendsShootSameComponent", StringBuilderCache.release(sb));
        if (z) {
            u0().LLJJIJIL(-1, false, false);
            return;
        }
        if (!Intrinsics.areEqual(this.f.LIZLLL(), Boolean.TRUE)) {
            return;
        }
        whenReady(this, InterfaceC688950QtW.class, AFLambdaS371S0000000_16.get$arr$(205));
        whenReady(this, EditStickerAdaptApi.class, AFLambdaS371S0000000_16.get$arr$(206));
        ((Handler) this.I.getValue()).post(new Runnable() { // from class: X.0RAq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecordTrendsShootDragScene.LLJLIL(this.a.u0());
            }
        });
        InterfaceC692890Qzs interfaceC692890Qzs = (InterfaceC692890Qzs) findReadyComponent(this, InterfaceC692890Qzs.class);
        if (interfaceC692890Qzs != null) {
            interfaceC692890Qzs.LLZLI(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v48, types: [X.0RAk] */
    /* JADX WARN: Type inference failed for: r0v61, types: [X.0RAG] */
    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        String videoUrl;
        String coverUrl;
        String musicId;
        PreviewRatio previewRatio;
        super.onCreate();
        DemonstrationContent demonstrationContent = getShortVideoContext().h7;
        if (demonstrationContent != null && (videoUrl = demonstrationContent.getVideoUrl()) != null && videoUrl.length() != 0 && (coverUrl = demonstrationContent.getCoverUrl()) != null && coverUrl.length() != 0 && demonstrationContent.getWidth() != null) {
            Float width = demonstrationContent.getWidth();
            Intrinsics.checkNotNull(width);
            if (width.floatValue() > 0.0f && demonstrationContent.getHeight() != null) {
                Float height = demonstrationContent.getHeight();
                Intrinsics.checkNotNull(height);
                if (height.floatValue() > 0.0f) {
                    this.f12481J = demonstrationContent;
                    this.f12483t = C701690RXo.LJ().LIZ;
                    this.f.LJI(Boolean.FALSE);
                    this.w = Long.valueOf(getShortVideoContext().b.b);
                    if (getShortVideoContext().u1 && this.a.LIZLLL(InterfaceC692890Qzs.class)) {
                        whenReadyOrThrowInternal(this.a, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 497));
                    }
                    C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("demonstrationContent -> videoUrl: ");
                    sb.append(demonstrationContent.getVideoUrl());
                    sb.append(", coverUrl: ");
                    sb.append(demonstrationContent.getCoverUrl());
                    sb.append(", width: ");
                    sb.append(demonstrationContent.getWidth());
                    sb.append(", height: ");
                    sb.append(demonstrationContent.getHeight());
                    sb.append(", followingShotMusic: ");
                    AVMusic aVMusic = this.f12483t;
                    Ratio ratioM40 = null;
                    if (aVMusic != null) {
                        musicId = aVMusic.getMusicId();
                    } else {
                        musicId = null;
                    }
                    sb.append(musicId);
                    ToolsLogUtil.i(c1339120kqJ, "TrendsShootSameComponent", StringBuilderCache.release(sb));
                    RecordRatioApiComponent recordRatioApiComponent = (RecordRatioApiComponent) findReadyComponent(this, RecordRatioApiComponent.class);
                    if (recordRatioApiComponent != null) {
                        ratioM40 = recordRatioApiComponent.M40();
                    }
                    if (ratioM40 == Ratio.RATIO_3_TO_4) {
                        previewRatio = PreviewRatio.RATIO_3_TO_4;
                    } else {
                        previewRatio = PreviewRatio.RATIO_9_TO_16;
                    }
                    this.C = previewRatio;
                    AbstractC2274651Dts abstractC2274651Dts = this.b;
                    RecordTrendsShootDragScene recordTrendsShootDragSceneU0 = u0();
                    Intrinsics.checkNotNull(recordTrendsShootDragSceneU0, "null cannot be cast to non-null type com.bytedance.scene.Scene");
                    if (!abstractC2274651Dts.isAdded(recordTrendsShootDragSceneU0)) {
                        AbstractC2274651Dts abstractC2274651Dts2 = this.b;
                        int i = this.c;
                        RecordTrendsShootDragScene recordTrendsShootDragSceneU02 = u0();
                        Intrinsics.checkNotNull(recordTrendsShootDragSceneU02, "null cannot be cast to non-null type com.bytedance.scene.Scene");
                        abstractC2274651Dts2.add(i, recordTrendsShootDragSceneU02, "TrendsShootSameComponent");
                    } else {
                        this.b.show(u0());
                    }
                    x0().LJIJJ(new ALambdaS953S0100000_16(this, 31));
                    if (this.a.LIZLLL(C0R1H.class)) {
                        whenReadyOrThrowInternal(this.a, C0R1H.class, new ALambdaS900S0100000_16(this, 488));
                    }
                    this.f12482m = new InterfaceC1761400vpP() { // from class: X.0RAk
                        @Override // X.InterfaceC1761400vpP
                        public final void LIZ() {
                        }

                        @Override // X.InterfaceC1761400vpP
                        public final void LIZJ() {
                        }

                        @Override // X.InterfaceC1761400vpP
                        public final void LIZLLL() {
                        }

                        @Override // X.InterfaceC1761400vpP
                        public final void LJ() {
                        }

                        @Override // X.InterfaceC1761400vpP
                        public final void LJFF() {
                        }

                        @Override // X.InterfaceC1761400vpP
                        public final void LIZIZ(long j) {
                            RecordFollowingShootComponent recordFollowingShootComponent = this.LIZ;
                            recordFollowingShootComponent.B = j;
                            if (j != 0 && Intrinsics.areEqual(recordFollowingShootComponent.f.LIZLLL(), Boolean.TRUE) && !this.LIZ.getShortVideoContext().b.k) {
                                ToolsLogUtil.i(C1339120kqJ.LIZIZ, "TrendsShootSameComponent", "interceptBeforeSetRecordBGM : hasCutMusic");
                                MapModeKtxKt.runOnUiThread(C2274291DtI.LJFF(this.LIZ), 0L, new ALambdaS847S0100000_16(this.LIZ, 508));
                            }
                        }
                    };
                    IMediaController iMediaControllerX0 = x0();
                    C695670RAk c695670RAk = this.f12482m;
                    Intrinsics.checkNotNull(c695670RAk);
                    iMediaControllerX0.LJJL(c695670RAk);
                    if (this.a.LIZLLL(InterfaceC692890Qzs.class)) {
                        whenReadyOrThrowInternal(this.a, InterfaceC692890Qzs.class, new ALambdaS900S0100000_16(this, 489));
                    }
                    if (this.a.LIZLLL(C0RHL.class)) {
                        whenReadyOrThrowInternal(this.a, C0RHL.class, new ALambdaS900S0100000_16(this, 490));
                    }
                    if (this.a.LIZLLL(RecordMusicRootComponent.class)) {
                        whenReadyOrThrowInternal(this.a, RecordMusicRootComponent.class, new ALambdaS900S0100000_16(this, 491));
                    }
                    if (this.a.LIZLLL(C0R03.class)) {
                        whenReadyOrThrowInternal(this.a, C0R03.class, new ALambdaS900S0100000_16(this, 492));
                    }
                    if (this.a.LIZLLL(InterfaceC697230RGk.class)) {
                        whenReadyOrThrowInternal(this.a, InterfaceC697230RGk.class, new ALambdaS900S0100000_16(this, 493));
                    }
                    ((InterfaceC695430R9m) this.k.getValue()).LJIILL(new C0RAH() { // from class: X.0RAG
                        @Override // X.C0RAH
                        public final boolean LIZ() {
                            boolean z;
                            if (Intrinsics.areEqual(this.LIZ.f.LIZLLL(), Boolean.TRUE) && !this.LIZ.q) {
                                z = true;
                            } else {
                                z = false;
                            }
                            C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("interceptRatioUIBeforeShowing-> intercept: ");
                            sb2.append(z);
                            ToolsLogUtil.i(c1339120kqJ2, "TrendsShootSameComponent", StringBuilderCache.release(sb2));
                            if (z) {
                                return true;
                            }
                            return false;
                        }
                    });
                    Observable<C0RAC> observableObserveSessionContextRatioChangeEvent = ((ICaptureSessionProtoService) this.l.getValue()).observeSessionContextRatioChangeEvent();
                    final AFLambdaS371S0000000_16 aFLambdaS371S0000000_16 = AFLambdaS371S0000000_16.get$arr$(207);
                    Observable<C0RAC> observableFilter = observableObserveSessionContextRatioChangeEvent.filter(new Predicate(aFLambdaS371S0000000_16) { // from class: X.0RAr
                        public final /* synthetic */ Function1 a;

                        {
                            Intrinsics.checkNotNullParameter(aFLambdaS371S0000000_16, "function");
                            this.a = aFLambdaS371S0000000_16;
                        }

                        @Override // io.reactivex.functions.Predicate
                        public final /* synthetic */ boolean test(Object obj) {
                            return ((Boolean) this.a.invoke(obj)).booleanValue();
                        }
                    });
                    if (observableFilter != null) {
                        observableFilter.subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 495), 25));
                    }
                    if (this.a.LIZLLL(InterfaceC687510QrC.class)) {
                        whenReadyOrThrowInternal(this.a, InterfaceC687510QrC.class, new ALambdaS900S0100000_16(this, 494));
                        return;
                    }
                    return;
                }
            }
        }
        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "TrendsShootSameComponent", "check demonstrationContent not valid !!!");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "TrendsShootSameComponent", "onSurfaceTextureDestroyed");
        x0().LJIIIZ(null, 0, 0, true);
        Surface surface2 = this.s;
        if (surface2 != null) {
            surface2.release();
        }
        this.s = null;
        return true;
    }

    @Override // X.InterfaceTextureViewSurfaceTextureListenerC695690RAm
    public final void JB0(int i) {
        boolean z;
        BizData bizData;
        Map<String, String> coreTrackParams;
        String str;
        if (i != 0 && i != 2) {
            z = false;
        } else {
            z = true;
        }
        DemonstrationContent demonstrationContent = this.f12481J;
        if (demonstrationContent == null) {
            Intrinsics.throwUninitializedPropertyAccessException("demonstrationContent");
            demonstrationContent = null;
        }
        demonstrationContent.setHasTemplateVideo(Boolean.valueOf(z));
        this.f.LJI(Boolean.valueOf(z));
        Creation creation = getShortVideoContext().U6;
        if (creation != null && (bizData = creation.getBizData()) != null && (coreTrackParams = bizData.getCoreTrackParams()) != null) {
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            coreTrackParams.put("is_show_small_window", str);
        }
        this.r = i;
        if (!this.A && !((Boolean) RecordTemplateVideoImplicitLoadEnable.LIZ.getValue()).booleanValue() && this.r == 0) {
            this.r = 1;
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateFollowingShotStatus : ");
        sb.append(i);
        sb.append(", curStatus: ");
        sb.append(this.r);
        ToolsLogUtil.i(c1339120kqJ, "TrendsShootSameComponent", StringBuilderCache.release(sb));
    }

    public final void t0(boolean z) {
        String musicId;
        String musicId2;
        RecordPresetResourceLoader recordPresetResourceLoaderA51;
        RecordPresetResourceLoader recordPresetResourceLoaderA512;
        AVMusic aVMusic;
        AVMusic aVMusic2 = C701690RXo.LJ().LIZ;
        String musicId3 = null;
        if (aVMusic2 != null) {
            musicId = aVMusic2.getMusicId();
        } else {
            musicId = null;
        }
        AVMusic aVMusic3 = this.f12483t;
        if (aVMusic3 != null) {
            musicId2 = aVMusic3.getMusicId();
        } else {
            musicId2 = null;
        }
        if (Intrinsics.areEqual(musicId, musicId2) && !z && this.B == 0) {
            ToolsLogUtil.i(C1339120kqJ.LIZIZ, "TrendsShootSameComponent", "no need to reApply");
            return;
        }
        C0RHL c0rhl = (C0RHL) findReadyComponent(this, C0RHL.class);
        if ((c0rhl != null || (c0rhl = (C0RHL) this.a.LJIILIIL(null, C0RHL.class)) != null) && c0rhl.a51() == null && c0rhl != null) {
            c0rhl.wZ0();
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stickerApiComponent-> ");
        sb.append(c0rhl);
        sb.append(", loader: ");
        if (c0rhl != null) {
            recordPresetResourceLoaderA51 = c0rhl.a51();
        } else {
            recordPresetResourceLoaderA51 = null;
        }
        sb.append(recordPresetResourceLoaderA51);
        sb.append(", followingShotMusic : ");
        AVMusic aVMusic4 = this.f12483t;
        if (aVMusic4 != null) {
            musicId3 = aVMusic4.getMusicId();
        }
        sb.append(musicId3);
        ToolsLogUtil.i(c1339120kqJ, "TrendsShootSameComponent", StringBuilderCache.release(sb));
        if (c0rhl != null && (recordPresetResourceLoaderA512 = c0rhl.a51()) != null && (aVMusic = this.f12483t) != null) {
            if (z) {
                x0().LJJLIIIJLJLI(0L, 0L, "", false);
                x0().LJJJJI(false);
            }
            getShortVideoContext().b.f12347t = 0;
            recordPresetResourceLoaderA512.LIZLLL(aVMusic, false);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("applyMusic-> : ");
            sb2.append(aVMusic.getMusicId());
            ToolsLogUtil.i(c1339120kqJ, "TrendsShootSameComponent", StringBuilderCache.release(sb2));
        }
    }

    public final void E0(Surface surface, C695710RAo c695710RAo) {
        if (surface == null) {
            return;
        }
        x0().LJIIIZ(surface, c695710RAo.LIZ, c695710RAo.LIZIZ, false);
    }

    public RecordFollowingShootComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = parentScene;
        this.c = R.id.voi;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 506));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 509));
        this.f = new C694510R5y<>();
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(515));
        this.h = this;
        this.i = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.j = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, LivePhotoEditExperiments.DEFAULT));
        this.q = true;
        this.r = -1;
        this.x = new CountDownLatch(1);
        this.z = true;
        this.H = -1L;
        this.I = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0116  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C695710RAo s0(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.followingshoot.RecordFollowingShootComponent.s0(int, int):X.0RAo");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "TrendsShootSameComponent", "onSurfaceTextureAvailable");
        this.s = new Surface(surface);
        F0();
    }

    public static void I0(ShortVideoContext shortVideoContext, long j, InterfaceC692890Qzs interfaceC692890Qzs) {
        if (shortVideoContext.b.b == j) {
            return;
        }
        shortVideoContext.LJJLJ(j);
        interfaceC692890Qzs.uv0(new C692560QzL(shortVideoContext.b.b));
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateMaxDuration-> maxDuration: ");
        sb.append(j);
        ToolsLogUtil.i(c1339120kqJ, "TrendsShootSameComponent", StringBuilderCache.release(sb));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSurfaceTextureSizeChanged-> shouldSwapOnSizeChanged: ");
        sb.append(this.D);
        ToolsLogUtil.i(c1339120kqJ, "TrendsShootSameComponent", StringBuilderCache.release(sb));
        if (this.q && Intrinsics.areEqual(this.D, Boolean.TRUE)) {
            this.D = Boolean.FALSE;
            x0().LJIJ(this.s, new RecordFollowingShootComponent$changeFollowingSurface$1(this));
        }
    }

    public static void A0(final RecordFollowingShootComponent recordFollowingShootComponent, String str, long j) {
        if (recordFollowingShootComponent.v) {
            recordFollowingShootComponent.rH0();
            if (!recordFollowingShootComponent.u) {
                recordFollowingShootComponent.u = true;
                recordFollowingShootComponent.x0().LJJIIZ(1000 * j, str);
            }
            if (recordFollowingShootComponent.q) {
                C695710RAo c695710RAo = recordFollowingShootComponent.K;
                if (c695710RAo == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("originDemonstrationRatio");
                    c695710RAo = null;
                }
                C695710RAo c695710RAoS0 = recordFollowingShootComponent.s0(c695710RAo.LIZ, c695710RAo.LIZIZ);
                recordFollowingShootComponent.F = c695710RAoS0;
                Surface surface = recordFollowingShootComponent.s;
                Intrinsics.checkNotNull(c695710RAoS0);
                recordFollowingShootComponent.E0(surface, c695710RAoS0);
            } else {
                recordFollowingShootComponent.F = recordFollowingShootComponent.s0(recordFollowingShootComponent.getCameraApiComponent().od().getMeasuredWidth(), recordFollowingShootComponent.getCameraApiComponent().od().getMeasuredHeight());
                recordFollowingShootComponent.x0().LJIJ(recordFollowingShootComponent.s, new VERetCallback() { // from class: X.0RAl
                    @Override // com.ss.android.vesdk.listener.RetCallback
                    public final void onDone(int i) {
                        View viewOd = this.LIZ.getCameraApiComponent().od();
                        RecordFollowingShootComponent recordFollowingShootComponent2 = this.LIZ;
                        recordFollowingShootComponent2.E0(recordFollowingShootComponent2.getCameraApiComponent().getSurface(), new C695710RAo(viewOd.getMeasuredWidth(), viewOd.getMeasuredHeight()));
                    }
                });
            }
            recordFollowingShootComponent.x0().LJJI(((int) (j - 0)) * 1000);
            recordFollowingShootComponent.x0().LJIIIIZZ();
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initFollowingShotWindow done -> localPath: ");
            sb.append(str);
            sb.append(", trimInMs: ");
            sb.append(0L);
            sb.append(", trimOutMs: ");
            sb.append(j);
            sb.append(", followingInSmallWindow: ");
            sb.append(recordFollowingShootComponent.q);
            ToolsLogUtil.i(c1339120kqJ, "TrendsShootSameComponent", StringBuilderCache.release(sb));
        }
    }
}
