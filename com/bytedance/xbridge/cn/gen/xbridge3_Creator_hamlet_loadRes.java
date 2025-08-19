package com.bytedance.xbridge.cn.gen;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.hamlet.impl.cache.HamletCacheManager;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import defpackage.t;
import java.io.File;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes35.dex */
public class xbridge3_Creator_hamlet_loadRes {
    public static IDLXBridgeMethod create() {
        return new t() { // from class: X.12Sw
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
                final C12T2 params = (C12T2) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (!TextUtils.isEmpty(params.getResUrl())) {
                    String resUrl = params.getResUrl();
                    if (resUrl != null) {
                        Map<HamletCacheManager.ResType, AbstractC19801112So> map = HamletCacheManager.LIZ;
                        String extension = params.getExtension();
                        HamletCacheManager.ResType resType = HamletCacheManager.ResType.SAR;
                        File fileLJ = HamletCacheManager.LJ(resUrl, extension, null, resType);
                        if (fileLJ.exists()) {
                            C12T4 c12t4 = (C12T4) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C12T4.class));
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("file://");
                            sb.append(fileLJ.getAbsolutePath());
                            c12t4.setUrl(StringBuilderCache.release(sb));
                            String resId = params.getResId();
                            String str = "";
                            if (resId == null) {
                                resId = "";
                            }
                            String resUrl2 = params.getResUrl();
                            if (resUrl2 != null) {
                                str = resUrl2;
                            }
                            C1898970zPI.LIZ(resId, 100.0f, str);
                            CompletionBlock.DefaultImpls.onSuccess$default(callback, c12t4, null, 2, null);
                            HamletCacheManager.LJIIJ("sar", resUrl, params.getExtension(), null, resType);
                            C12TM.LIZIZ(params.getResId(), params.getResUrl(), true);
                            Lazy lazy = LogUtil.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[HamletLoadResMethod] resId=");
                            sb2.append(params.getResId());
                            sb2.append(",resUrl=");
                            sb2.append(params.getResUrl());
                            sb2.append(",hit cache: 1");
                            LogUtil.LIZLLL("HamletCacheManager", StringBuilderCache.release(sb2));
                            return;
                        }
                        if (!StringsKt__StringsJVMKt.startsWith(resUrl, "http", true) && !StringsKt__StringsJVMKt.startsWith(resUrl, "https", true)) {
                            return;
                        }
                        Lazy lazy2 = LogUtil.LIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[HamletLoadResMethod] resId=");
                        sb3.append(params.getResId());
                        sb3.append(",resUrl=");
                        sb3.append(params.getResUrl());
                        sb3.append(",hit cache: 0");
                        LogUtil.LIZLLL("HamletCacheManager", StringBuilderCache.release(sb3));
                        C19793812Pt.LIZ("sar", params.getResId(), resUrl, null, params.getExtension(), resType, new InterfaceC19793612Pr() { // from class: X.12Sx
                            @Override // X.InterfaceC19793612Pr
                            public final void onCanceled(DownloadInfo downloadInfo) {
                            }

                            @Override // X.InterfaceC19793612Pr
                            public final void onPause(DownloadInfo downloadInfo) {
                            }

                            @Override // X.InterfaceC19793612Pr
                            public final void onPrepare(DownloadInfo downloadInfo) {
                            }

                            @Override // X.InterfaceC19793612Pr
                            public final void onStart(DownloadInfo downloadInfo) {
                            }

                            @Override // X.InterfaceC19793612Pr
                            public final void onProgress(float f) {
                                String resId2 = params.getResId();
                                String str2 = "";
                                if (resId2 == null) {
                                    resId2 = "";
                                }
                                String resUrl3 = params.getResUrl();
                                if (resUrl3 != null) {
                                    str2 = resUrl3;
                                }
                                C1898970zPI.LIZ(resId2, f, str2);
                            }

                            @Override // X.InterfaceC19793612Pr
                            public final void onFailed(BaseException baseException) {
                                String message;
                                if (!TextUtils.isEmpty(params.getResUrl())) {
                                    C12T4 c12t42 = (C12T4) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C12T4.class));
                                    c12t42.setUrl(params.getResUrl());
                                    CompletionBlock.DefaultImpls.onSuccess$default(callback, c12t42, null, 2, null);
                                } else {
                                    CompletionBlock<C12T4> completionBlock = callback;
                                    if (baseException == null || (message = baseException.getMessage()) == null) {
                                        message = "";
                                    }
                                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, message, null, 4, null);
                                }
                            }

                            @Override // X.InterfaceC19793612Pr
                            public final void onSuccess(String localPath) {
                                Intrinsics.checkNotNullParameter(localPath, "localPath");
                                C12T4 c12t42 = (C12T4) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(C12T4.class));
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("file://");
                                sb4.append(localPath);
                                c12t42.setUrl(StringBuilderCache.release(sb4));
                                String resId2 = params.getResId();
                                String str2 = "";
                                if (resId2 == null) {
                                    resId2 = "";
                                }
                                String resUrl3 = params.getResUrl();
                                if (resUrl3 != null) {
                                    str2 = resUrl3;
                                }
                                C1898970zPI.LIZ(resId2, 100.0f, str2);
                                CompletionBlock.DefaultImpls.onSuccess$default(callback, c12t42, null, 2, null);
                            }
                        }, false, false, 384);
                        return;
                    }
                    return;
                }
                TextUtils.isEmpty(params.getResId());
            }
        };
    }
}
