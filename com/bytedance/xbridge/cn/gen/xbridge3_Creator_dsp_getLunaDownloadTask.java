package com.bytedance.xbridge.cn.gen;

import X.AbstractC19792312Pe;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeResultModelArguments;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadDelegate;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class xbridge3_Creator_dsp_getLunaDownloadTask {
    public static IDLXBridgeMethod create() {
        return new AbstractC19792312Pe() { // from class: X.12Pd
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel params, CompletionBlock callback) {
                String string;
                int iValueOf;
                Integer numValueOf;
                String iconUrl;
                Object objCreateFailure;
                String extra;
                String str;
                DownloadInfo downloadInfoLIZIZ;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                XBaseModel xBaseModelCreateModel = XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC19792512Pg.class);
                InterfaceC19792512Pg interfaceC19792512Pg = (InterfaceC19792512Pg) xBaseModelCreateModel;
                String str2 = C12P2.LIZ;
                HashMap map = new HashMap();
                LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
                LunaDownloadDelegate lunaDownloadDelegate = LunaDownloadUtils.LJI;
                if (lunaDownloadDelegate != null && (str = lunaDownloadDelegate.LIZIZ) != null) {
                    LunaDownloadDelegate lunaDownloadDelegate2 = LunaDownloadUtils.LJI;
                    if (lunaDownloadDelegate2 != null) {
                        downloadInfoLIZIZ = lunaDownloadDelegate2.LIZIZ();
                    } else {
                        downloadInfoLIZIZ = null;
                    }
                    map.put(str, downloadInfoLIZIZ);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    DownloadInfo downloadInfo = (DownloadInfo) entry.getValue();
                    if (downloadInfo != null && Integer.valueOf(downloadInfo.getId()) != null) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    InterfaceC19792412Pf interfaceC19792412Pf = (InterfaceC19792412Pf) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC19792412Pf.class);
                    DownloadInfo downloadInfo2 = (DownloadInfo) entry2.getValue();
                    String str3 = "";
                    if (downloadInfo2 == null || (string = Integer.valueOf(downloadInfo2.getId()).toString()) == null) {
                        string = "";
                    }
                    interfaceC19792412Pf.setId(string);
                    DownloadInfo downloadInfo3 = (DownloadInfo) entry2.getValue();
                    if (downloadInfo3 != null) {
                        iValueOf = Integer.valueOf(downloadInfo3.getStatus());
                    } else {
                        iValueOf = 0;
                    }
                    interfaceC19792412Pf.setStatus(iValueOf);
                    DownloadInfo downloadInfo4 = (DownloadInfo) entry2.getValue();
                    if (downloadInfo4 != null) {
                        numValueOf = Integer.valueOf(downloadInfo4.getDownloadProcess());
                    } else {
                        numValueOf = null;
                    }
                    interfaceC19792412Pf.setProgress(numValueOf);
                    interfaceC19792412Pf.setMonitorScene((String) entry2.getKey());
                    DownloadInfo downloadInfo5 = (DownloadInfo) entry2.getValue();
                    if (downloadInfo5 == null || (iconUrl = downloadInfo5.getIconUrl()) == null) {
                        iconUrl = "";
                    }
                    interfaceC19792412Pf.setIconUrl(iconUrl);
                    try {
                        DownloadInfo downloadInfo6 = (DownloadInfo) entry2.getValue();
                        if (downloadInfo6 != null && (extra = downloadInfo6.getExtra()) != null) {
                            str3 = extra;
                        }
                        objCreateFailure = new JSONObject(str3).optString("open_url");
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.br.do.dsp2", "h", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    interfaceC19792412Pf.setOpenUrl((String) objCreateFailure);
                    arrayList.add(interfaceC19792412Pf);
                }
                interfaceC19792512Pg.setInfos(arrayList);
                CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) xBaseModelCreateModel, null, 2, null);
            }
        };
    }
}
