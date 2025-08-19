package com.bytedance.financial.impl;

import X.C1764010vtc;
import X.C1765120vvP;
import X.C1765460vvx;
import X.C1765510vw2;
import X.InterfaceC1763150vsE;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import com.ss.android.ugc.aweme.cjpay.helper.ICJVEProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.vesdk.VEAudioEncodeSettings;
import com.ss.android.vesdk.VECameraSettings;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.VEPreviewSettings;
import com.ss.android.vesdk.VERecorder;
import com.ss.android.vesdk.VESDK;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.filterparam.VEEffectFilterParam;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;
import kotlin.Pair;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes30.dex */
public final class CJVEImpl implements ICJVEProvider {
    public static volatile CJVEImpl LIZ;

    public static CJVEImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (CJVEImpl.class) {
                if (LIZ == null) {
                    LIZ = new CJVEImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.cjpay.helper.ICJVEProvider
    public final void initVESDK() {
        C1765460vvx.LIZ.getClass();
        C1765460vvx.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.cjpay.helper.ICJVEProvider
    public final void release() {
        C1765460vvx.LIZ.getClass();
        C1765460vvx.LIZJ();
    }

    public static ICJVEProvider LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICJVEProvider.class, false);
        if (serviceFromMap != null) {
            return (ICJVEProvider) serviceFromMap;
        }
        return LIZLLL();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0090  */
    @Override // com.ss.android.ugc.aweme.cjpay.helper.ICJVEProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.util.List<java.lang.String> r9, com.bytedance.caijing.sdk.infra.base.api.face.FaceService.IFaceServiceCallback<java.lang.Boolean> r10) {
        /*
            r8 = this;
            X.0vw2 r0 = X.C1765510vw2.LIZ
            r0.getClass()
            java.lang.String r3 = "CJEffectDownloader"
            if (r9 == 0) goto Lad
            boolean r0 = r9.isEmpty()
            r1 = 1
            r0 = r0 ^ 1
            if (r0 == 0) goto Lad
            int r0 = r9.size()
            java.lang.String r5 = "M"
            java.lang.String r4 = "F"
            if (r0 != r1) goto L39
            r1 = 0
            java.lang.Object r0 = r9.get(r1)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
            if (r0 != 0) goto L31
            java.lang.Object r0 = r9.get(r1)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L39
        L31:
            java.lang.Object r0 = r9.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            X.C1765510vw2.LJ = r0
        L39:
            java.util.Iterator r7 = r9.iterator()
        L3d:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto Lbd
            java.lang.Object r6 = r7.next()
            java.lang.String r6 = (java.lang.String) r6
            int r1 = r6.hashCode()
            r0 = 70
            if (r1 == r0) goto L7d
            r0 = 72
            if (r1 == r0) goto L6a
            r0 = 77
            if (r1 != r0) goto L8e
            boolean r0 = r6.equals(r5)
            if (r0 == 0) goto L8e
            X.0vw2 r1 = X.C1765510vw2.LIZ
            java.lang.String r0 = X.C1765510vw2.LIZJ
            r1.getClass()
            X.C1765510vw2.LIZIZ(r5, r0, r10)
            goto L3d
        L6a:
            java.lang.String r2 = "H"
            boolean r0 = r6.equals(r2)
            if (r0 == 0) goto L8e
            X.0vw2 r1 = X.C1765510vw2.LIZ
            java.lang.String r0 = X.C1765510vw2.LIZLLL
            r1.getClass()
            X.C1765510vw2.LIZIZ(r2, r0, r10)
            goto L3d
        L7d:
            boolean r0 = r6.equals(r4)
            if (r0 == 0) goto L8e
            X.0vw2 r1 = X.C1765510vw2.LIZ
            java.lang.String r0 = X.C1765510vw2.LIZIZ
            r1.getClass()
            X.C1765510vw2.LIZIZ(r4, r0, r10)
            goto L3d
        L8e:
            if (r10 == 0) goto L95
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r10.callback(r0)
        L95:
            com.bytedance.caijing.sdk.infra.base.api.alog.ALogService r2 = com.ss.android.ugc.aweme.cjpay.helper.CJHelper.LIZJ()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "server sex is invalid : "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.e(r3, r0)
            goto L3d
        Lad:
            if (r10 == 0) goto Lb4
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r10.callback(r0)
        Lb4:
            com.bytedance.caijing.sdk.infra.base.api.alog.ALogService r1 = com.ss.android.ugc.aweme.cjpay.helper.CJHelper.LIZJ()
            java.lang.String r0 = "server sex is null"
            r1.e(r3, r0)
        Lbd:
            com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager r1 = com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager.INSTANCE
            java.lang.Class<com.bytedance.caijing.sdk.infra.base.api.fresco.FrescoGifService> r0 = com.bytedance.caijing.sdk.infra.base.api.fresco.FrescoGifService.class
            com.bytedance.caijing.sdk.infra.base.core.di.ICJService r2 = r1.getServiceNonNull(r0)
            com.bytedance.caijing.sdk.infra.base.api.fresco.FrescoGifService r2 = (com.bytedance.caijing.sdk.infra.base.api.fresco.FrescoGifService) r2
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r1 = r0.getApplicationContext()
            java.lang.String r0 = "https://lf3-static.bytednsdoc.com/obj/eden-cn/zly_zvp_fhwqj/ljhwZthlaukjlkulzlp/android/cj_face_verify_full_page_scan_bg.png"
            r2.preLoad(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.financial.impl.CJVEImpl.LIZ(java.util.List, com.bytedance.caijing.sdk.infra.base.api.face.FaceService$IFaceServiceCallback):void");
    }

    @Override // com.ss.android.ugc.aweme.cjpay.helper.ICJVEProvider
    public final void LIZIZ(SurfaceView surfaceView, int i, Pair<Integer, Integer> previewSize) {
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        Intrinsics.checkNotNullParameter(previewSize, "previewSize");
        C1765460vvx.LIZ.getClass();
        try {
            ALogService aLogServiceLIZJ = CJHelper.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fps: ");
            sb.append(i);
            sb.append(", previewWith: ");
            sb.append(previewSize.getFirst().intValue());
            sb.append(", previewHeight: ");
            sb.append(previewSize.getSecond().intValue());
            aLogServiceLIZJ.i("CJVEManager", StringBuilderCache.release(sb));
            C1765460vvx.LIZJ();
            VESDK.enableRefactorRecorder(true);
            C1765460vvx.LIZIZ();
            C1765460vvx.LJ = new C1764010vtc();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(surfaceView.getContext()).getAbsolutePath());
            sb2.append("/ve_recorder_navi");
            C1765460vvx.LIZLLL = StringBuilderCache.release(sb2);
            File file = new File(C1765460vvx.LIZLLL);
            if (!file.exists() || !file.isDirectory()) {
                file.mkdir();
            }
            VERecorder vERecorder = new VERecorder(file.getAbsolutePath(), surfaceView.getContext().getApplicationContext());
            VEVideoEncodeSettings.Builder builder = new VEVideoEncodeSettings.Builder(1);
            builder.setVideoRes(previewSize.getFirst().intValue(), previewSize.getSecond().intValue());
            VEVideoEncodeSettings vEVideoEncodeSettingsBuild = builder.build();
            VEAudioEncodeSettings vEAudioEncodeSettingsBuild = new VEAudioEncodeSettings.Builder().Build();
            VEPreviewSettings.Builder builder2 = new VEPreviewSettings.Builder();
            builder2.setRenderSize(new VESize(previewSize.getFirst().intValue(), previewSize.getSecond().intValue()));
            builder2.blockRenderExit(true);
            builder2.enableCheckStatusWhenStopPreview(true);
            vERecorder.init(null, vEVideoEncodeSettingsBuild, vEAudioEncodeSettingsBuild, builder2.build());
            vERecorder.LIZIZ.enableAudio(false);
            C1765510vw2.LIZ.getClass();
            String strLIZ = C1765510vw2.LIZ();
            if (strLIZ != null && (!StringsKt__StringsKt.isBlank(strLIZ))) {
                ALogService aLogServiceLIZJ2 = CJHelper.LIZJ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("recorder init invoke switchEffect path:");
                sb3.append(strLIZ);
                aLogServiceLIZJ2.i("CJVEManager", StringBuilderCache.release(sb3));
                VEEffectFilterParam vEEffectFilterParam = new VEEffectFilterParam();
                vEEffectFilterParam.effectPath = strLIZ;
                vEEffectFilterParam.stickerId = 0;
                vEEffectFilterParam.reqId = 0;
                vEEffectFilterParam.stickerTag = "";
                vERecorder.LIZIZ.switchEffect(vEEffectFilterParam);
            }
            vERecorder.LIZIZ.setRecorderStateListener(new InterfaceC1763150vsE() { // from class: X.0vvz
                @Override // X.InterfaceC1763140vsD
                public final void LIZIZ(boolean z) {
                    ALogService aLogServiceLIZJ3 = CJHelper.LIZJ();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("onHardEncoderInit: ");
                    sb4.append(z);
                    aLogServiceLIZJ3.i("CJVEManager", StringBuilderCache.release(sb4));
                }

                @Override // X.InterfaceC1763140vsD
                public final void LIZJ(int i2, String str) {
                    ALogService aLogServiceLIZJ3 = CJHelper.LIZJ();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("onNativeInit: ret: ");
                    sb4.append(i2);
                    sb4.append(", msg: ");
                    sb4.append(str);
                    aLogServiceLIZJ3.i("CJVEManager", StringBuilderCache.release(sb4));
                }

                @Override // X.InterfaceC1763150vsE
                public final void onInfo(int i2, int i3, String str) {
                    ALogService aLogServiceLIZJ3 = CJHelper.LIZJ();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("RecorderState: onInfo: infoType: ");
                    sb4.append(i2);
                    sb4.append(", ext: ");
                    sb4.append(i3);
                    sb4.append(", msg: ");
                    sb4.append(str);
                    aLogServiceLIZJ3.i("CJVEManager", StringBuilderCache.release(sb4));
                    C1765460vvx.LIZ.getClass();
                    if (i2 == 1000) {
                        VERecorder vERecorder2 = C1765460vvx.LJFF;
                        if (vERecorder2 != null) {
                            vERecorder2.LJIILIIL(C1765460vvx.LJ);
                        }
                        VERecorder vERecorder3 = C1765460vvx.LJFF;
                        if (vERecorder3 != null) {
                            vERecorder3.LIZJ(true);
                        }
                        VERecorder vERecorder4 = C1765460vvx.LJFF;
                        if (vERecorder4 != null) {
                            vERecorder4.LJIIIZ(1);
                            return;
                        }
                        return;
                    }
                    if (i2 != VEInfo.TE_RECORD_INFO_ENGINE_START) {
                        return;
                    }
                    VERecorder vERecorder5 = C1765460vvx.LJFF;
                    if (vERecorder5 != null) {
                        vERecorder5.LIZJ(true);
                    }
                    VERecorder vERecorder6 = C1765460vvx.LJFF;
                    if (vERecorder6 == null) {
                        return;
                    }
                    vERecorder6.LJIIIZ(1);
                }
            });
            C1765460vvx.LJFF = vERecorder;
            surfaceView.setZOrderOnTop(true);
            surfaceView.getHolder().setFormat(-3);
            SurfaceHolder holder = surfaceView.getHolder();
            SurfaceHolder.Callback callback = new SurfaceHolder.Callback() { // from class: X.0vvy
                public AsyncContext _async_context;

                @Override // android.view.SurfaceHolder.Callback
                public final void surfaceDestroyed(SurfaceHolder p0) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    CJHelper.LIZJ().i("CJVEManager", "surfaceDestroyed");
                    C1764010vtc c1764010vtc = C1765460vvx.LJ;
                    if (c1764010vtc != null) {
                        c1764010vtc.LJIL();
                    }
                    VERecorder vERecorder2 = C1765460vvx.LJFF;
                    if (vERecorder2 != null) {
                        vERecorder2.stopPreviewAsync(null);
                    }
                }

                @Override // android.view.SurfaceHolder.Callback
                public final void surfaceCreated(SurfaceHolder holder2) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        Intrinsics.checkNotNullParameter(holder2, "holder");
                        CJHelper.LIZJ().i("CJVEManager", "surfaceCreated");
                        VERecorder vERecorder2 = C1765460vvx.LJFF;
                        if (vERecorder2 != null) {
                            vERecorder2.startPreviewAsync(holder2.getSurface(), null);
                        }
                        C1764010vtc c1764010vtc = C1765460vvx.LJ;
                        if (c1764010vtc != null) {
                            c1764010vtc.LJIJJLI();
                        }
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                @Override // android.view.SurfaceHolder.Callback
                public final void surfaceChanged(SurfaceHolder holder2, int i2, int i3, int i4) {
                    Intrinsics.checkNotNullParameter(holder2, "holder");
                    CJHelper.LIZJ().i("CJVEManager", "surfaceChanged");
                    VERecorder vERecorder2 = C1765460vvx.LJFF;
                    if (vERecorder2 != null) {
                        vERecorder2.changeSurface(holder2.getSurface());
                    }
                }
            };
            CallbackContextCarrier.captureAndSet(callback);
            holder.addCallback(callback);
            surfaceView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0vw0
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    CJHelper.LIZJ().i("CJVEManager", "onViewDetachedFromWindow");
                    VERecorder vERecorder2 = C1765460vvx.LJFF;
                    if (vERecorder2 != null) {
                        vERecorder2.LIZIZ.setRecorderStateListener(null);
                    }
                    VESDK.enableRefactorRecorder(false);
                }
            });
            C1764010vtc c1764010vtc = C1765460vvx.LJ;
            if (c1764010vtc != null) {
                VECameraSettings.Builder builder3 = new VECameraSettings.Builder();
                builder3.setFps(i);
                builder3.setPreviewSize(previewSize.getFirst().intValue(), previewSize.getSecond().intValue());
                c1764010vtc.LJIILIIL(builder3.build());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fin.im.cjv", "in", "java/lang/Throwable", ProfileManager.VERSION);
            ALogService aLogServiceLIZJ3 = CJHelper.LIZJ();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("init exception with error: ");
            sb4.append(th.getMessage());
            aLogServiceLIZJ3.e("CJVEManager", StringBuilderCache.release(sb4));
        }
    }

    @Override // com.ss.android.ugc.aweme.cjpay.helper.ICJVEProvider
    public final void setImage(byte[] data, int i, int i2) throws Throwable {
        String absolutePath;
        FileOutputStream fileOutputStream;
        Intrinsics.checkNotNullParameter(data, "data");
        C1765460vvx.LIZ.getClass();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(data);
        Intrinsics.checkNotNullExpressionValue(byteBufferWrap, "wrap(...)");
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        byteBufferWrap.rewind();
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(byteBufferWrap);
        File file = new File(C1765460vvx.LIZIZ);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, "img_virtual_tmp_" + System.nanoTime() + ".png");
        try {
            fileOutputStream = new FileOutputStream(file2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.fin.im.cjv", "sabitaspng", "java/lang/Exception", ProfileManager.VERSION);
            CJHelper.LIZJ().e("CJVEManager", "saveBitmapAsPNG exception with " + e.getMessage());
            absolutePath = "";
        }
        try {
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            absolutePath = file2.getAbsolutePath();
            CloseableKt.closeFinally(fileOutputStream, null);
            if (absolutePath != null) {
                if (!StringsKt__StringsKt.isBlank(absolutePath)) {
                    C1765460vvx.LIZ.getClass();
                    ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setImage: path：");
                    sb.append(absolutePath);
                    aLogServiceLIZJ.i("CJVEManager", StringBuilderCache.release(sb));
                    C1764010vtc c1764010vtc = C1765460vvx.LJ;
                    if (c1764010vtc != null) {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(absolutePath, options);
                        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile == null) {
                            C1765120vvP.LIZJ("VEMockCapture", "bitmap is null!!!");
                        } else {
                            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getByteCount());
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.copyPixelsToBuffer(byteBufferAllocate);
                            c1764010vtc.h = byteBufferAllocate.array();
                            c1764010vtc.i = options.outHeight;
                            c1764010vtc.j = options.outWidth;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("setImage width is ");
                            sb2.append(c1764010vtc.j);
                            sb2.append(" , height is ");
                            sb2.append(c1764010vtc.i);
                            C1765120vvP.LIZ("VEMockCapture", StringBuilderCache.release(sb2));
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.recycle();
                        }
                    }
                    C1764010vtc c1764010vtc2 = C1765460vvx.LJ;
                    if (c1764010vtc2 != null) {
                        c1764010vtc2.LJIJJLI();
                        return;
                    }
                    return;
                }
            }
            CJHelper.LIZJ().e("CJVEManager", "setImage failed with savePath failed");
        } catch (Throwable th) {
            th = th;
            try {
                CatcherTrace.reportThrowable(th, "c.b.fin.im.cjv", "sabitaspng", "java/lang/Throwable", ProfileManager.VERSION);
                try {
                    throw th;
                } catch (Throwable th2) {
                    th = th2;
                    CloseableKt.closeFinally(fileOutputStream, th);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                th = null;
            }
        }
    }
}
