package com.bytedance.xbridge.cn.gen;

import X.AbstractC1496250ovk;
import android.app.Activity;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class xbridge3_Creator_ad_gallery {
    public static IDLXBridgeMethod create() {
        return new AbstractC1496250ovk() { // from class: X.0ovm
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                int iIntValue;
                int iIntValue2;
                Activity ownerActivity;
                boolean z;
                boolean zBooleanValue;
                boolean zBooleanValue2;
                boolean zBooleanValue3;
                int iIntValue3;
                InterfaceC1496260ovl params = (InterfaceC1496260ovl) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    List<String> images = params.getImages();
                    ArrayList arrayList = new ArrayList();
                    for (String str : images) {
                        if (!TextUtils.isEmpty(str)) {
                            arrayList.add(str);
                        }
                    }
                    List<String> descriptionList = params.getDescriptionList();
                    ArrayList arrayList2 = new ArrayList();
                    if (descriptionList != null) {
                        for (String str2 : descriptionList) {
                            if (!TextUtils.isEmpty(str2)) {
                                arrayList2.add(str2);
                            }
                        }
                    }
                    Number index = params.getIndex();
                    if (index != null) {
                        iIntValue = index.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    Number needDownload = params.getNeedDownload();
                    if (needDownload != null) {
                        iIntValue2 = needDownload.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    if (arrayList.size() != 0 && (ownerActivity = bridgeContext.getOwnerActivity()) != null) {
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            String str3 = (String) it.next();
                            if (str3 != null && str3.length() > 0) {
                                arrayList3.add(str3);
                            }
                        }
                        if (iIntValue2 == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        Boolean loop = params.getLoop();
                        if (loop != null) {
                            zBooleanValue = loop.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        Boolean dragDismiss = params.getDragDismiss();
                        if (dragDismiss != null) {
                            zBooleanValue2 = dragDismiss.booleanValue();
                        } else {
                            zBooleanValue2 = true;
                        }
                        Boolean showCloseButton = params.getShowCloseButton();
                        if (showCloseButton != null) {
                            zBooleanValue3 = showCloseButton.booleanValue();
                        } else {
                            zBooleanValue3 = false;
                        }
                        String trackerData = params.getTrackerData();
                        String uniqueId = params.getUniqueId();
                        Boolean androidUseHighQuality = params.getAndroidUseHighQuality();
                        Boolean enableShield = params.getEnableShield();
                        String lynxUrl = params.getLynxUrl();
                        Number lynxHeight = params.getLynxHeight();
                        if (lynxHeight != null) {
                            iIntValue3 = lynxHeight.intValue();
                        } else {
                            iIntValue3 = 340;
                        }
                        C1565450qjM.LIZ(ownerActivity, new C1492330opQ(arrayList3, arrayList2, z, zBooleanValue, zBooleanValue2, iIntValue, zBooleanValue3, trackerData, uniqueId, androidUseHighQuality, enableShield, lynxUrl, iIntValue3));
                        CompletionBlock.DefaultImpls.onSuccess$default(callback, (InterfaceC1496280ovn) XBridgeKTXKt.createXModel(InterfaceC1496280ovn.class), null, 2, null);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.gal.AdGalleryMethod", "h", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    String message = e.getMessage();
                    if (message != null) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, message, null, 4, null);
                    }
                }
            }
        };
    }
}
