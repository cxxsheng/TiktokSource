package com.bytedance.ies.ugc.aweme.novelapi.jsb;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.novelapi.INovelService;
import com.bytedance.ies.ugc.aweme.novelapi.NovelServiceProxy;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.MonsterSingleTon;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class NovelBridgeServiceImpl implements INovelBridgeService {
    public static volatile NovelBridgeServiceImpl singletonServiceImplInstanceOfSPI;

    public static NovelBridgeServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (NovelBridgeServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new NovelBridgeServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.jsb.INovelBridgeService
    public ArrayList<String> getNovelMethodList() {
        ArrayList<String> arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf("is_login", "alert", "updateWapStayPageArg", "impression", "impression", "sendNotification", "showSharePanel", "getStatusBarInfo", "getSystemBrightness", "disableDragBack", "showLoading", "hideLoading", "app.getStorage", "app.setStorage", "app.removeStorage", "checkAssets", "novel.getCurrentNovelInfo", "novel.close", "is_visible", "novel.showProfileEntry");
        INovelService iNovelServiceLIZ = NovelServiceProxy.LIZ();
        if (!iNovelServiceLIZ.isInit()) {
            iNovelServiceLIZ.init(AppContextManager.INSTANCE.getApplicationContext());
        }
        CollectionsKt__MutableCollectionsKt.addAll(arrayListArrayListOf, iNovelServiceLIZ.getJSList());
        return arrayListArrayListOf;
    }

    public static INovelBridgeService createINovelBridgeServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INovelBridgeService.class, z);
        if (serviceFromMap != null) {
            return (INovelBridgeService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.jsb.INovelBridgeService
    public IJavaMethod getNovelMethod(WeakReference<Context> weakReference, IESJsBridge iesJsBridge) {
        Intrinsics.checkNotNullParameter(iesJsBridge, "iesJsBridge");
        s sVar = new s(iesJsBridge);
        Intrinsics.checkNotNull(weakReference, "null cannot be cast to non-null type java.lang.ref.WeakReference<android.content.Context>");
        sVar.b = weakReference;
        return sVar;
    }

    @Override // com.bytedance.ies.ugc.aweme.novelapi.jsb.INovelBridgeService
    public void registerNovelJavaMethod(WeakReference<Context> weakReference, DMTJsBridge dMTJsBridge) {
        IESJsBridge iesJsBridge;
        if (dMTJsBridge != null && weakReference != null && (iesJsBridge = dMTJsBridge.getIesJsBridge()) != null) {
            s sVar = new s(iesJsBridge);
            sVar.b = weakReference;
            dMTJsBridge.registerJavaMethod("is_login", sVar);
            dMTJsBridge.registerJavaMethod("alert", sVar);
            dMTJsBridge.registerJavaMethod("updateWapStayPageArg", sVar);
            dMTJsBridge.registerJavaMethod("impression", sVar);
            dMTJsBridge.registerJavaMethod("sendNotification", sVar);
            dMTJsBridge.registerJavaMethod("showSharePanel", sVar);
            dMTJsBridge.registerJavaMethod("getStatusBarInfo", sVar);
            dMTJsBridge.registerJavaMethod("getSystemBrightness", sVar);
            dMTJsBridge.registerJavaMethod("disableDragBack", sVar);
            dMTJsBridge.registerJavaMethod("showLoading", sVar);
            dMTJsBridge.registerJavaMethod("hideLoading", sVar);
            dMTJsBridge.registerJavaMethod("app.getStorage", sVar);
            dMTJsBridge.registerJavaMethod("app.setStorage", sVar);
            dMTJsBridge.registerJavaMethod("app.removeStorage", sVar);
            dMTJsBridge.registerJavaMethod("checkAssets", sVar);
            dMTJsBridge.registerJavaMethod("novel.getCurrentNovelInfo", sVar);
            dMTJsBridge.registerJavaMethod("novel.close", sVar);
            dMTJsBridge.registerJavaMethod("is_visible", sVar);
            dMTJsBridge.registerJavaMethod("novel.hideProfileEntry", sVar);
            dMTJsBridge.registerJavaMethod("novel.showProfileEntry", sVar);
            INovelService iNovelServiceLIZ = NovelServiceProxy.LIZ();
            if (!iNovelServiceLIZ.isInit()) {
                iNovelServiceLIZ.init(AppContextManager.INSTANCE.getApplicationContext());
            }
            String[] jSList = iNovelServiceLIZ.getJSList();
            if (jSList.length != 0) {
                for (String str : jSList) {
                    dMTJsBridge.registerJavaMethod(str, sVar);
                }
            }
        }
    }
}
