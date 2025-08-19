package com.bytedance.xbridge.cn.gen;

import X.AbstractC522640KUx;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.runtime.depend.IHostPermissionDepend;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Arrays;
import java.util.UUID;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes5.dex */
public class xbridge3_Creator_x_compressImage {
    public static IDLXBridgeMethod create() {
        return new AbstractC522640KUx() { // from class: X.0KUw
            public static final String[] d = {"jpg", "png", LiveAudienceAvatarConfig.V2};

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod
            public final boolean canRunInBackground() {
                return true;
            }

            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(final IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                final int iIntValue;
                InterfaceC522650KUy params = (InterfaceC522650KUy) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                final String uri = params.getUri();
                final float fFloatValue = params.getScalingRatio().floatValue();
                final String format = params.getFormat();
                if (format == null) {
                    format = "jpg";
                }
                Number quality = params.getQuality();
                if (quality != null) {
                    iIntValue = quality.intValue();
                } else {
                    iIntValue = 100;
                }
                if (StringUtils.isEmpty(uri)) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "uri is empty", null, 4, null);
                    return;
                }
                if (bridgeContext.getOwnerActivity() == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "bridge context is invalid", null, 4, null);
                    return;
                }
                IHostPermissionDepend iHostPermissionDependLJ = C0KVJ.LJ(bridgeContext);
                if (iHostPermissionDependLJ == null) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "permission depend missing, please seek help from client RD", null, 4, null);
                    return;
                }
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                Intrinsics.checkNotNull(ownerActivity);
                String[] strArrLJ = C1518080pUx.LJ();
                boolean zIsPermissionAllGranted = iHostPermissionDependLJ.isPermissionAllGranted(ownerActivity, (String[]) Arrays.copyOf(strArrLJ, strArrLJ.length));
                C0KWB.LIZ.getClass();
                if (!C0KWB.LJI(ownerActivity, uri)) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "file specified by uri not exists", null, 4, null);
                    return;
                }
                if (!zIsPermissionAllGranted && !C0KWB.LJ(ownerActivity, uri)) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -6, "need permission to access file specified by uri， please request permission with x.requestPermission", null, 4, null);
                    return;
                }
                if (fFloatValue > 1.0f) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "scalingRatio must less than 1", null, 4, null);
                    return;
                }
                if (fFloatValue <= 0.0f) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "scalingRatio must bigger then 0", null, 4, null);
                    return;
                }
                if (!ArraysKt___ArraysKt.contains(d, format)) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "invalid format, which support 'jpg'，'png'，'webp'", null, 4, null);
                    return;
                }
                if (iIntValue > 100) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "quality must less than 100", null, 4, null);
                } else if (iIntValue < 0.0f) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "quality must bigger then 0", null, 4, null);
                } else {
                    Task.callInBackground(new Callable() { // from class: X.0KUu
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            Bitmap.CompressFormat compressFormat;
                            C522630KUw c522630KUw = this.a;
                            IBDXBridgeContext iBDXBridgeContext = bridgeContext;
                            String str = uri;
                            float f = fFloatValue;
                            String str2 = format;
                            int i = iIntValue;
                            CompletionBlock<InterfaceC522620KUv> completionBlock = callback;
                            c522630KUw.getClass();
                            C0KWB c0kwb = C0KWB.LIZ;
                            Activity ownerActivity2 = iBDXBridgeContext.getOwnerActivity();
                            Intrinsics.checkNotNull(ownerActivity2);
                            c0kwb.getClass();
                            String strLIZIZ = C0KWB.LIZIZ(ownerActivity2, str);
                            if (Intrinsics.areEqual(str2, "jpg")) {
                                compressFormat = Bitmap.CompressFormat.JPEG;
                            } else if (Intrinsics.areEqual(str2, "png")) {
                                compressFormat = Bitmap.CompressFormat.PNG;
                            } else if (Build.VERSION.SDK_INT >= 30) {
                                compressFormat = Bitmap.CompressFormat.WEBP_LOSSY;
                            } else {
                                compressFormat = Bitmap.CompressFormat.WEBP;
                            }
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inSampleSize = (int) (1 / f);
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(strLIZIZ, options);
                            if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile == null) {
                                CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 1000, "decode image failed", null, 4, null);
                            } else {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(UUID.randomUUID().toString());
                                sb.append('.');
                                sb.append(str2);
                                String strRelease = StringBuilderCache.release(sb);
                                Activity ownerActivity3 = iBDXBridgeContext.getOwnerActivity();
                                Intrinsics.checkNotNull(ownerActivity3);
                                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(ownerActivity3);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("AnnieX/xCompressImage/");
                                sb2.append(strRelease);
                                File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir, StringBuilderCache.release(sb2));
                                File parentFile = file.getParentFile();
                                Intrinsics.checkNotNull(parentFile);
                                if (!parentFile.exists()) {
                                    parentFile.mkdirs();
                                }
                                try {
                                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                                    Throwable th = null;
                                    try {
                                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.compress(compressFormat, i, fileOutputStream);
                                        CloseableKt.closeFinally(fileOutputStream, null);
                                        long length = file.length();
                                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC522620KUv.class));
                                        InterfaceC522620KUv interfaceC522620KUv = (InterfaceC522620KUv) xBaseModelCreateXModel;
                                        interfaceC522620KUv.setTempFilePath(file.getAbsolutePath());
                                        interfaceC522620KUv.setSize(Long.valueOf(length));
                                        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
                                    } finally {
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.med.idl2.xco", "hinba", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("compress image failed， error message is ");
                                    sb3.append(e.getMessage());
                                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, StringBuilderCache.release(sb3), null, 4, null);
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        };
    }
}
