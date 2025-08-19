package com.bytedance.sonic.vecamera;

import X.C1761780vq1;
import X.C1792090wcu;
import X.InterfaceC1762160vqd;
import X.InterfaceC1762380vqz;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bef.effectsdk.AssetResourceFinder;
import com.bef.effectsdk.ResourceFinder;
import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sonic.base.SonicApp;
import com.bytedance.sonic.vecamera.SonicVeCameraContext;
import com.module.effect_resource_downloader.EffectResourceDownloader;
import com.ss.android.ttve.nativePort.TEContentProviderUtils;
import com.ss.android.ttvecamera.TECameraSettings;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.DownloadableModelSupportResourceFinder;
import com.ss.android.vesdk.IVERecorderBusiness;
import com.ss.android.vesdk.VEARCoreParam;
import com.ss.android.vesdk.VEAudioCapture;
import com.ss.android.vesdk.VEAudioCaptureSettings;
import com.ss.android.vesdk.VECameraCapture;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VELogProtocol;
import com.ss.android.vesdk.VERecorderCommonCallBack;
import com.ss.android.vesdk.VESDK;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.audio.VEAudioCaptureListener;
import com.ss.android.vesdk.audio.VEAudioSample;
import com.ss.android.vesdk.entities.VENormalTouchEvent;
import com.ss.android.vesdk.entities.VEPreviewSettings;
import com.ss.android.vesdk.entities.VERecorderContext;
import com.ss.android.vesdk.entities.VETouchEvent;
import com.ss.android.vesdk.filterparam.VEEffectFilterParam;
import com.ss.android.vesdk.internal.apiimpl.VERecorderFactory;
import com.ss.android.vesdk.runtime.VEEffectConfig;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SonicVeCameraHandle {
    public SurfaceTexture LIZ;
    public VECameraCapture LIZIZ;
    public IVERecorderBusiness LIZJ;
    public final Context LIZLLL;
    public final VESize LJ;
    public VEEffectFilterParam LJFF;
    public long LJI;
    public VEAudioCapture LJII;
    public VECameraSettings LJIIIIZZ;

    private final int getHeight() {
        return this.LJ.height;
    }

    private final int getWidth() {
        return this.LJ.width;
    }

    private final void updateTexture() {
        SurfaceTexture surfaceTexture = this.LIZ;
        if (surfaceTexture != null) {
            surfaceTexture.updateTexImage();
        }
    }

    private final void dispose() {
        Integer numValueOf;
        pause();
        VEAudioCapture vEAudioCapture = this.LJII;
        if (vEAudioCapture != null) {
            vEAudioCapture.release();
        }
        VECameraCapture vECameraCapture = this.LIZIZ;
        if (vECameraCapture != null) {
            vECameraCapture.destroy();
        }
        IVERecorderBusiness iVERecorderBusiness = this.LIZJ;
        if (iVERecorderBusiness != null) {
            numValueOf = Integer.valueOf(iVERecorderBusiness.uninit());
            if (numValueOf == null || numValueOf.intValue() != 0) {
            }
            this.LJII = null;
            this.LIZIZ = null;
            this.LIZJ = null;
            SonicVeCameraContext.Companion companion = SonicVeCameraContext.LIZJ;
            long j = this.LJI;
            companion.getClass();
            SonicVeCameraContext.nativeDeleteMessageCallbackPtr(j);
            this.LJI = 0L;
        }
        numValueOf = null;
        SonicVeCameraContext.LIZJ.getClass();
        SonicVeCameraContext.nativePassErrorToJS(18, numValueOf, "Dispose AR camera failed");
        this.LJII = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        SonicVeCameraContext.Companion companion2 = SonicVeCameraContext.LIZJ;
        long j2 = this.LJI;
        companion2.getClass();
        SonicVeCameraContext.nativeDeleteMessageCallbackPtr(j2);
        this.LJI = 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void pause() {
        /*
            r5 = this;
            com.ss.android.vesdk.VECameraCapture r0 = r5.LIZIZ
            r3 = 0
            if (r0 == 0) goto L89
            int r0 = r0.close()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        Ld:
            java.lang.String r2 = "Stop AR camera failed"
            if (r1 == 0) goto L17
            int r0 = r1.intValue()
            if (r0 == 0) goto L21
        L17:
            com.bytedance.sonic.vecamera.SonicVeCameraContext$Companion r0 = com.bytedance.sonic.vecamera.SonicVeCameraContext.LIZJ
            r0.getClass()
            r0 = 8
            com.bytedance.sonic.vecamera.SonicVeCameraContext.nativePassErrorToJS(r0, r1, r2)
        L21:
            com.ss.android.vesdk.VEAudioCapture r0 = r5.LJII
            if (r0 == 0) goto L87
            int r0 = r0.stop()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            if (r1 == 0) goto L35
            int r0 = r1.intValue()
            if (r0 == 0) goto L3f
        L35:
            com.bytedance.sonic.vecamera.SonicVeCameraContext$Companion r0 = com.bytedance.sonic.vecamera.SonicVeCameraContext.LIZJ
            r0.getClass()
            r0 = 9
            com.bytedance.sonic.vecamera.SonicVeCameraContext.nativePassErrorToJS(r0, r1, r2)
        L3f:
            com.ss.android.vesdk.IVERecorderBusiness r4 = r5.LIZJ
            if (r4 == 0) goto L86
            int r0 = r4.stop()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            if (r0 == 0) goto L5b
            com.bytedance.sonic.vecamera.SonicVeCameraContext$Companion r0 = com.bytedance.sonic.vecamera.SonicVeCameraContext.LIZJ
            r0.getClass()
            r0 = 10
            com.bytedance.sonic.vecamera.SonicVeCameraContext.nativePassErrorToJS(r0, r1, r2)
        L5b:
            com.ss.android.vesdk.filterparam.VEEffectFilterParam r1 = new com.ss.android.vesdk.filterparam.VEEffectFilterParam
            r1.<init>()
            java.lang.String r0 = ""
            r1.effectPath = r0
            r1.stickerTag = r0
            X.0vqd r0 = r4.getEffectControl()
            if (r0 == 0) goto L7c
            int r0 = r0.LJIJJLI(r1)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            if (r3 == 0) goto L7c
            int r0 = r3.intValue()
            if (r0 == 0) goto L86
        L7c:
            com.bytedance.sonic.vecamera.SonicVeCameraContext$Companion r0 = com.bytedance.sonic.vecamera.SonicVeCameraContext.LIZJ
            r0.getClass()
            r0 = 11
            com.bytedance.sonic.vecamera.SonicVeCameraContext.nativePassErrorToJS(r0, r3, r2)
        L86:
            return
        L87:
            r1 = r3
            goto L35
        L89:
            r1 = r3
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sonic.vecamera.SonicVeCameraHandle.pause():void");
    }

    private final void resume() {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        InterfaceC1762380vqz previewControl;
        Integer numValueOf4;
        InterfaceC1762380vqz previewControl2;
        Integer numValueOf5;
        InterfaceC1762160vqd effectControl;
        VECameraCapture vECameraCapture = this.LIZIZ;
        Integer numValueOf6 = null;
        if (vECameraCapture != null) {
            numValueOf = Integer.valueOf(vECameraCapture.open());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && numValueOf.intValue() == 0) {
            VEAudioCapture vEAudioCapture = this.LJII;
            if (vEAudioCapture != null) {
                numValueOf2 = Integer.valueOf(vEAudioCapture.start());
                if (numValueOf2 != null && numValueOf2.intValue() == 0) {
                    IVERecorderBusiness iVERecorderBusiness = this.LIZJ;
                    if (iVERecorderBusiness != null && (previewControl = iVERecorderBusiness.getPreviewControl()) != null) {
                        numValueOf3 = Integer.valueOf(previewControl.LJJJJZI(this.LIZIZ, true));
                        if (numValueOf3 != null && numValueOf3.intValue() == 0) {
                            IVERecorderBusiness iVERecorderBusiness2 = this.LIZJ;
                            if (iVERecorderBusiness2 != null && (previewControl2 = iVERecorderBusiness2.getPreviewControl()) != null) {
                                numValueOf4 = Integer.valueOf(previewControl2.LJJJJLL(new C1761780vq1(new Surface(this.LIZ)), null));
                                if (numValueOf4 != null && numValueOf4.intValue() == 0) {
                                    IVERecorderBusiness iVERecorderBusiness3 = this.LIZJ;
                                    if (iVERecorderBusiness3 != null) {
                                        numValueOf5 = Integer.valueOf(iVERecorderBusiness3.start());
                                        if (numValueOf5 != null && numValueOf5.intValue() == 0) {
                                            VEEffectFilterParam vEEffectFilterParam = this.LJFF;
                                            if (vEEffectFilterParam != null) {
                                                IVERecorderBusiness iVERecorderBusiness4 = this.LIZJ;
                                                if (iVERecorderBusiness4 == null || (effectControl = iVERecorderBusiness4.getEffectControl()) == null || (numValueOf6 = Integer.valueOf(effectControl.LJIJJLI(vEEffectFilterParam))) == null || numValueOf6.intValue() != 0) {
                                                    SonicVeCameraContext.LIZJ.getClass();
                                                    SonicVeCameraContext.nativePassErrorToJS(17, numValueOf6, "Open AR camera failed");
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                    } else {
                                        numValueOf5 = null;
                                    }
                                    SonicVeCameraContext.LIZJ.getClass();
                                    SonicVeCameraContext.nativePassErrorToJS(16, numValueOf5, "Open AR camera failed");
                                    return;
                                }
                            } else {
                                numValueOf4 = null;
                            }
                            SonicVeCameraContext.LIZJ.getClass();
                            SonicVeCameraContext.nativePassErrorToJS(15, numValueOf4, "Open AR camera failed");
                            return;
                        }
                    } else {
                        numValueOf3 = null;
                    }
                    SonicVeCameraContext.LIZJ.getClass();
                    SonicVeCameraContext.nativePassErrorToJS(14, numValueOf3, "Open AR camera failed");
                    return;
                }
            } else {
                numValueOf2 = null;
            }
            SonicVeCameraContext.LIZJ.getClass();
            SonicVeCameraContext.nativePassErrorToJS(13, numValueOf2, "Open AR camera failed");
            return;
        }
        SonicVeCameraContext.LIZJ.getClass();
        SonicVeCameraContext.nativePassErrorToJS(12, numValueOf, "Open AR camera failed");
    }

    private final void setMessageHandler(long j) {
        InterfaceC1762160vqd effectControl;
        SonicVeCameraContext.Companion companion = SonicVeCameraContext.LIZJ;
        long j2 = this.LJI;
        companion.getClass();
        SonicVeCameraContext.nativeDeleteMessageCallbackPtr(j2);
        this.LJI = j;
        IVERecorderBusiness iVERecorderBusiness = this.LIZJ;
        if (iVERecorderBusiness != null && (effectControl = iVERecorderBusiness.getEffectControl()) != null) {
            effectControl.LJJJJI(new MessageCenter.Listener() { // from class: X.0vv5
                @Override // com.bef.effectsdk.message.MessageCenter.Listener
                public final void onMessageReceived(int i, int i2, int i3, String str) {
                    String str2 = String.format("in message received 0x%x %d %d %s", Arrays.copyOf(new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), str}, 4));
                    Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(format, *args)");
                    C1792090wcu.LIZIZ("SonicVeCameraHandle", str2);
                    if (i == 80) {
                        if (str != null) {
                            C1792090wcu.LIZIZ("SonicVeCameraHandle", str);
                        }
                        TECameraSettings.ARConfig aRConfig = new TECameraSettings.ARConfig();
                        VECameraCapture vECameraCapture = this.a.LIZIZ;
                        if (vECameraCapture != null) {
                            vECameraCapture.switchToARMode(aRConfig);
                        }
                    }
                    long j3 = this.a.LJI;
                    if (j3 != 0) {
                        SonicVeCameraContext.LIZJ.getClass();
                        SonicVeCameraContext.nativeMessageHandlerCallback(i, i2, i3, str, j3);
                    }
                }
            });
        }
    }

    private final void setSticker(String str) {
        Integer numValueOf;
        InterfaceC1762160vqd effectControl;
        VEEffectFilterParam vEEffectFilterParam;
        this.LJFF = new VEEffectFilterParam();
        VECameraCapture vECameraCapture = this.LIZIZ;
        if (vECameraCapture != null) {
            vECameraCapture.switchToNormalCamera();
        }
        VEEffectFilterParam vEEffectFilterParam2 = this.LJFF;
        if (vEEffectFilterParam2 != null) {
            vEEffectFilterParam2.effectPath = "";
        }
        if (str.length() > 0 && (vEEffectFilterParam = this.LJFF) != null) {
            vEEffectFilterParam.effectPath = str;
            vEEffectFilterParam.stickerTag = "";
        }
        IVERecorderBusiness iVERecorderBusiness = this.LIZJ;
        if (iVERecorderBusiness != null && (effectControl = iVERecorderBusiness.getEffectControl()) != null) {
            numValueOf = Integer.valueOf(effectControl.LJIJJLI(this.LJFF));
            if (numValueOf != null && numValueOf.intValue() == 0) {
                return;
            }
        } else {
            numValueOf = null;
        }
        SonicVeCameraContext.LIZJ.getClass();
        SonicVeCameraContext.nativePassErrorToJS(19, numValueOf, "Switch AR camera sticker failed");
    }

    private final void play(int i) {
        Integer numValueOf;
        VECameraCapture vECameraCapture = this.LIZIZ;
        if (vECameraCapture != null) {
            Integer numValueOf2 = Integer.valueOf(vECameraCapture.open());
            if (numValueOf2.intValue() != 0) {
                SonicVeCameraContext.LIZJ.getClass();
                SonicVeCameraContext.nativePassErrorToJS(2, numValueOf2, "Open AR camera failed");
                return;
            } else {
                SurfaceTexture surfaceTexture = new SurfaceTexture(i);
                this.LIZ = surfaceTexture;
                VESize vESize = this.LJ;
                surfaceTexture.setDefaultBufferSize(vESize.width, vESize.height);
            }
        }
        VEAudioCapture vEAudioCapture = this.LJII;
        if (vEAudioCapture != null) {
            numValueOf = Integer.valueOf(vEAudioCapture.start());
            if (numValueOf != null && numValueOf.intValue() == 0) {
                IVERecorderBusiness iVERecorderBusiness = this.LIZJ;
                if (iVERecorderBusiness != null) {
                    Integer numValueOf3 = Integer.valueOf(iVERecorderBusiness.getPreviewControl().LJJJJZI(this.LIZIZ, true));
                    if (numValueOf3.intValue() != 0) {
                        SonicVeCameraContext.LIZJ.getClass();
                        SonicVeCameraContext.nativePassErrorToJS(4, numValueOf3, "Open AR camera failed");
                        return;
                    }
                    Integer numValueOf4 = Integer.valueOf(iVERecorderBusiness.getPreviewControl().LJJJJLL(new C1761780vq1(new Surface(this.LIZ)), null));
                    if (numValueOf4.intValue() != 0) {
                        SonicVeCameraContext.LIZJ.getClass();
                        SonicVeCameraContext.nativePassErrorToJS(5, numValueOf4, "Open AR camera failed");
                        return;
                    }
                    VEPreviewSettings.Builder builder = new VEPreviewSettings.Builder();
                    builder.setFitMode(VEPreviewSettings.VEPreviewFitMode.SCALE_MODE_CENTER_CROP);
                    VEPreviewSettings vEPreviewSettingsBuild = builder.build();
                    Intrinsics.checkNotNullExpressionValue(vEPreviewSettingsBuild, "VEPreviewSettings\n      …\n                .build()");
                    Integer numValueOf5 = Integer.valueOf(iVERecorderBusiness.getPreviewControl().LJJJI(vEPreviewSettingsBuild));
                    if (numValueOf5.intValue() != 0) {
                        SonicVeCameraContext.LIZJ.getClass();
                        SonicVeCameraContext.nativePassErrorToJS(6, numValueOf5, "Open AR camera failed");
                        return;
                    }
                    Integer numValueOf6 = Integer.valueOf(iVERecorderBusiness.start());
                    if (numValueOf6.intValue() != 0) {
                        SonicVeCameraContext.LIZJ.getClass();
                        SonicVeCameraContext.nativePassErrorToJS(7, numValueOf6, "Open AR camera failed");
                        return;
                    }
                    return;
                }
                return;
            }
        } else {
            numValueOf = null;
        }
        SonicVeCameraContext.LIZJ.getClass();
        SonicVeCameraContext.nativePassErrorToJS(3, numValueOf, "Open AR camera failed");
    }

    public SonicVeCameraHandle(String position, SonicApp sonicApp, VECameraSettings.CAMERA_TYPE mVeCameraType) throws NoSuchMethodException, SecurityException {
        VECameraSettings.CAMERA_FACING_ID camera_facing_id;
        Integer numValueOf;
        InterfaceC1762160vqd effectControl;
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(sonicApp, "sonicApp");
        Intrinsics.checkNotNullParameter(mVeCameraType, "mVeCameraType");
        ContextWrapper contextWrapper = sonicApp.LIZJ;
        if (contextWrapper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctx");
        }
        this.LIZLLL = contextWrapper;
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(contextWrapper), "/vesdk");
        String string = file.toString();
        Intrinsics.checkNotNullExpressionValue(string, "mVeFolder.toString()");
        VESize vESize = new VESize(OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H);
        this.LJ = vESize;
        if (!file.exists()) {
            file.mkdir();
        }
        VESDK.init(contextWrapper, string);
        VESDK.setLogLevel((byte) 15);
        VESDK.registerLogger(new VELogProtocol() { // from class: X.0vvD
            @Override // com.ss.android.vesdk.VELogProtocol
            public final void logToLocal(int i, String str) {
            }
        }, true);
        VESDK.setEffectLogLevel(3);
        EffectResourceDownloader.init(contextWrapper);
        VESDK.setEffectResourceFinder(new ResourceFinder(this) { // from class: X.0vwC
            public final AssetResourceFinder LIZ;

            @Override // com.bef.effectsdk.ResourceFinder
            public final void release(long j) {
                this.LIZ.release(j);
            }

            {
                this.LIZ = new AssetResourceFinder(this.LIZLLL.getAssets(), "");
            }

            @Override // com.bef.effectsdk.ResourceFinder
            public final long createNativeResourceFinder(long j) {
                this.LIZ.createNativeResourceFinder(j);
                DownloadableModelSupport downloadableModelSupport = DownloadableModelSupport.getInstance();
                Intrinsics.checkNotNullExpressionValue(downloadableModelSupport, "DownloadableModelSupport.getInstance()");
                DownloadableModelSupportResourceFinder resourceFinder = downloadableModelSupport.getResourceFinder();
                Intrinsics.checkNotNullExpressionValue(resourceFinder, "DownloadableModelSupport…Instance().resourceFinder");
                return resourceFinder.getNativeResourceFinder();
            }
        });
        VEEffectConfig.setABConfigValue("enable_build_in_sensor_service", Boolean.TRUE, 0);
        this.LIZIZ = new VECameraCapture();
        if (position.hashCode() == 97705513 && position.equals("front")) {
            camera_facing_id = VECameraSettings.CAMERA_FACING_ID.FACING_FRONT;
        } else {
            camera_facing_id = VECameraSettings.CAMERA_FACING_ID.FACING_BACK;
        }
        VECameraSettings.Builder builder = new VECameraSettings.Builder();
        builder.setCameraType(mVeCameraType);
        builder.setCameraFacing(camera_facing_id);
        builder.setPreviewSize(vESize.width, vESize.height);
        builder.setRetryCnt(50);
        builder.setRetryStartPreviewCnt(10);
        VECameraSettings vECameraSettingsBuild = builder.build();
        this.LJIIIIZZ = vECameraSettingsBuild;
        VECameraCapture vECameraCapture = this.LIZIZ;
        if (vECameraCapture != null) {
            vECameraCapture.init(TEContentProviderUtils.getApplicationContext(), vECameraSettingsBuild);
        }
        VECameraCapture vECameraCapture2 = this.LIZIZ;
        if (vECameraCapture2 != null) {
            vECameraCapture2.setCameraStateListener(new VEListener.VECameraStateExtListener() { // from class: X.0vv8
                @Override // com.ss.android.vesdk.VEListener.VECameraStateExtListener
                public final /* synthetic */ void onInfoForTrack(int i, int i2, String str, long j) {
                    VEListener.VECameraStateExtListener.CC.$default$onInfoForTrack(this, i, i2, str, j);
                }

                @Override // com.ss.android.vesdk.VEListener.VECameraStateListener
                public final void cameraOpenSuccess() {
                    C1792090wcu.LIZIZ("SonicVeCameraHandle", "ve camera success!");
                }

                @Override // com.ss.android.vesdk.VEListener.VECameraStateListener
                public final void cameraOpenFailed(int i) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ve camera open failed : ");
                    sb.append(i);
                    C1792090wcu.LIZIZ("SonicVeCameraHandle", StringBuilderCache.release(sb));
                }

                @Override // com.ss.android.vesdk.VEListener.VECameraStateExtListener
                public final void onError(int i, String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ve camera error : ");
                    sb.append(msg);
                    C1792090wcu.LIZIZ("SonicVeCameraHandle", StringBuilderCache.release(sb));
                }

                @Override // com.ss.android.vesdk.VEListener.VECameraStateExtListener
                public final void onInfo(int i, int i2, String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ve camera info : ");
                    sb.append(msg);
                    C1792090wcu.LIZIZ("SonicVeCameraHandle", StringBuilderCache.release(sb));
                }
            });
        }
        this.LIZJ = VERecorderFactory.createVERecorderInstance();
        VERecorderContext.Builder builder2 = new VERecorderContext.Builder();
        builder2.setWorkSpace(string);
        builder2.setContext(TEContentProviderUtils.getApplicationContext());
        VERecorderContext vERecorderContextBuild = builder2.build();
        IVERecorderBusiness iVERecorderBusiness = this.LIZJ;
        Boolean boolValueOf = null;
        if (iVERecorderBusiness != null) {
            numValueOf = Integer.valueOf(iVERecorderBusiness.init(vERecorderContextBuild));
        } else {
            numValueOf = null;
        }
        VECameraCapture vECameraCapture3 = this.LIZIZ;
        if (vECameraCapture3 != null) {
            VECameraSettings vECameraSettings = this.LJIIIIZZ;
            Intrinsics.checkNotNull(vECameraSettings);
            boolValueOf = Boolean.valueOf(vECameraCapture3.isARCoreSupported(contextWrapper, vECameraSettings));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ARCore Support: ");
        sb.append(boolValueOf);
        C1792090wcu.LIZIZ("SonicVeCameraHandle", StringBuilderCache.release(sb));
        VEARCoreParam vEARCoreParam = new VEARCoreParam();
        Intrinsics.checkNotNull(boolValueOf);
        vEARCoreParam.setEnableARCore(boolValueOf.booleanValue());
        IVERecorderBusiness iVERecorderBusiness2 = this.LIZJ;
        if (iVERecorderBusiness2 != null && (effectControl = iVERecorderBusiness2.getEffectControl()) != null) {
            effectControl.setARCoreParam(vEARCoreParam);
        }
        if (numValueOf == null || numValueOf.intValue() != 0) {
            SonicVeCameraContext.LIZJ.getClass();
            SonicVeCameraContext.nativePassErrorToJS(1, numValueOf, "Request AR Camera failed");
        }
        IVERecorderBusiness iVERecorderBusiness3 = this.LIZJ;
        if (iVERecorderBusiness3 != null) {
            iVERecorderBusiness3.addCommonCallBack(new VERecorderCommonCallBack() { // from class: X.0vv3
                @Override // com.ss.android.vesdk.VERecorderCommonCallBack
                public final void onError(int i, int i2, double d, String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("create IVERecorderBusiness failed :: type: ");
                    sb2.append(i);
                    sb2.append(", ext: ");
                    sb2.append(i2);
                    sb2.append(", f: ");
                    sb2.append(d);
                    sb2.append(", msg: ");
                    sb2.append(msg);
                    C1792090wcu.LIZ("SonicVeCameraHandle", StringBuilderCache.release(sb2));
                }

                @Override // com.ss.android.vesdk.VERecorderCommonCallBack
                public final void onInfo(int i, int i2, double d, String msg, Object obj) {
                    InterfaceC1762380vqz previewControl;
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    switch (i) {
                        case 1000:
                            C1792090wcu.LIZIZ("SonicVeCameraHandle", "start camera capture");
                            IVERecorderBusiness iVERecorderBusiness4 = this.a.LIZJ;
                            if (iVERecorderBusiness4 != null && (previewControl = iVERecorderBusiness4.getPreviewControl()) != null) {
                                previewControl.LJJJJZI(this.a.LIZIZ, true);
                                break;
                            }
                            break;
                        case 1001:
                            C1792090wcu.LIZIZ("SonicVeCameraHandle", "Recorder rendering environment has been destroyed");
                            break;
                        case 1002:
                            C1792090wcu.LIZIZ("SonicVeCameraHandle", "init recorder rendering environment success");
                            break;
                    }
                }
            });
        }
        VEAudioCapture vEAudioCapture = new VEAudioCapture();
        this.LJII = vEAudioCapture;
        vEAudioCapture.addCaptureListener(new VEAudioCaptureListener() { // from class: X.0vv1
            @Override // com.ss.android.vesdk.audio.VEAudioCaptureListener, X.InterfaceC1763680vt5
            public final void onInfo(int i, int i2, double d, Object obj) {
            }

            @Override // com.ss.android.vesdk.audio.VEAudioCaptureListener
            public final void onReceive(VEAudioSample vEAudioSample) {
                VEAudioSample.SampleBuffer sampleBuffer;
                if (vEAudioSample != null) {
                    try {
                        sampleBuffer = vEAudioSample.getSampleBuffer();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.son4.vecamera.SonicVeCameraHandle$requestVeAudioCapture$1", "orec1", "java/lang/Exception", ProfileManager.VERSION);
                        C1792090wcu.LIZ("SonicVeCameraHandle", " onReceive :: Error :: get audio byte array failed");
                    }
                    if (sampleBuffer != null) {
                        VEAudioSample.ByteBufferSampleBuffer byteBufferSampleBuffer = (VEAudioSample.ByteBufferSampleBuffer) sampleBuffer;
                        if (byteBufferSampleBuffer != null && byteBufferSampleBuffer.getBuffer() != null && vEAudioSample != null && Integer.valueOf(vEAudioSample.getByteSize()) != null) {
                            SonicVeCameraContext.Companion companion = SonicVeCameraContext.LIZJ;
                            ByteBuffer buffer = byteBufferSampleBuffer.getBuffer();
                            Intrinsics.checkNotNullExpressionValue(buffer, "audioByteArray.buffer");
                            int byteSize = vEAudioSample.getByteSize();
                            companion.getClass();
                            SonicVeCameraContext.nativeAudioCallback(buffer, byteSize);
                            return;
                        }
                        C1792090wcu.LIZ("SonicVeCameraHandle", " onReceive :: Error :: get audio byte array or byte size failed");
                        return;
                    }
                }
                throw new NullPointerException("null cannot be cast to non-null type com.ss.android.vesdk.audio.VEAudioSample.ByteBufferSampleBuffer");
            }

            @Override // com.ss.android.vesdk.audio.VEAudioCaptureListener, X.InterfaceC1763680vt5
            public final void onError(int i, int i2, String str) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("VEAudioCapture onError :: errType = ");
                sb2.append(i);
                sb2.append(", ret = ");
                sb2.append(i2);
                sb2.append(", msg = ");
                sb2.append(str);
                C1792090wcu.LIZ("SonicVeCameraHandle", StringBuilderCache.release(sb2));
            }
        });
        VEAudioCaptureSettings.Builder builder3 = new VEAudioCaptureSettings.Builder();
        builder3.setAudioDataStore(1);
        builder3.setChannel(2);
        builder3.setSampleRate(44100);
        builder3.setBitSamples(16);
        VEAudioCaptureSettings vEAudioCaptureSettingsBuild = builder3.build();
        VEAudioCapture vEAudioCapture2 = this.LJII;
        if (vEAudioCapture2 != null) {
            vEAudioCapture2.init(vEAudioCaptureSettingsBuild);
        }
    }

    private final void sendMessageToEffect(int i, int i2, int i3, String str) {
        InterfaceC1762160vqd effectControl;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Sonic] sendMessageToEffect ");
        sb.append(i);
        sb.append(' ');
        sb.append(i2);
        sb.append(' ');
        sb.append(i3);
        sb.append(' ');
        sb.append(str);
        C1792090wcu.LIZIZ("SonicVeCameraHandle", StringBuilderCache.release(sb));
        IVERecorderBusiness iVERecorderBusiness = this.LIZJ;
        if (iVERecorderBusiness != null && (effectControl = iVERecorderBusiness.getEffectControl()) != null) {
            effectControl.LIZJ(i, i2, i3, str);
        }
    }

    private final void dispatchRawNormalizedTouchID(int i, float f, float f2, int i2, int i3) {
        VENormalTouchEvent.NormalTouchEventType normalTouchEventType;
        IVERecorderBusiness iVERecorderBusiness;
        InterfaceC1762160vqd effectControl;
        C1792090wcu.LIZIZ("SonicVeCameraHandle", "hello in dispatch Raw Normalized touch id");
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        normalTouchEventType = VENormalTouchEvent.NormalTouchEventType.CANCELED;
                    } else {
                        return;
                    }
                } else {
                    normalTouchEventType = VENormalTouchEvent.NormalTouchEventType.MOVED;
                }
            } else {
                normalTouchEventType = VENormalTouchEvent.NormalTouchEventType.ENDED;
            }
        } else {
            normalTouchEventType = VENormalTouchEvent.NormalTouchEventType.BEGAN;
        }
        if (normalTouchEventType != null && (iVERecorderBusiness = this.LIZJ) != null && (effectControl = iVERecorderBusiness.getEffectControl()) != null) {
            effectControl.LJIIJJI(VETouchEvent.LIZ(i, normalTouchEventType, f, f2, 1.0f, 1.0f, i3));
        }
    }
}
