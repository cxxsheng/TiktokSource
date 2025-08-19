package com.ss.android.ugc.aweme.im.sdk.chat.life_service;

import X.AnonymousClass0958;
import X.C1490250om4;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.router.route.ICustomIntentRoute;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.life_service.im.ILifeServiceImDepend;
import com.ss.android.ugc.aweme.life_service.im.ILifeServiceImService;
import com.ss.android.ugc.aweme.life_service.im.LifeServiceImProxy;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS125S0400000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes48.dex */
public final class LifeServiceImRoute implements ICustomIntentRoute, IRouteAction {
    public final C1490250om4 depend = new ILifeServiceImDepend() { // from class: X.0om4
        @Override // com.ss.android.ugc.aweme.life_service.im.ILifeServiceImDepend
        public final boolean checkGeckoIsExists(String channel) {
            Intrinsics.checkNotNullParameter(channel, "channel");
            return GeckoUtils.checkIsExists(channel);
        }

        @Override // com.ss.android.ugc.aweme.life_service.im.ILifeServiceImDepend
        public final void checkUpdate(String channel, final ILifeServiceImDepend.ICheckUpdateListener listener) {
            Intrinsics.checkNotNullParameter(channel, "channel");
            Intrinsics.checkNotNullParameter(listener, "listener");
            GeckoUtils.getGeckoClient().checkUpdateMulti((String) null, new GeckoUpdateListener() { // from class: X.0q5R
                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onClean(String str) {
                    super.onClean(str);
                    listener.onClean(str);
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onActivateSuccess(UpdatePackage updatePackage) {
                    String string;
                    super.onActivateSuccess(updatePackage);
                    ILifeServiceImDepend.ICheckUpdateListener iCheckUpdateListener = listener;
                    if (updatePackage != null) {
                        string = Long.valueOf(updatePackage.getVersion()).toString();
                    } else {
                        string = null;
                    }
                    iCheckUpdateListener.onActivateSuccess(string);
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onDownloadSuccess(UpdatePackage updatePackage) {
                    String string;
                    super.onDownloadSuccess(updatePackage);
                    ILifeServiceImDepend.ICheckUpdateListener iCheckUpdateListener = listener;
                    if (updatePackage != null) {
                        string = Long.valueOf(updatePackage.getVersion()).toString();
                    } else {
                        string = null;
                    }
                    iCheckUpdateListener.onDownloadSuccess(string);
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onUpdateStart(UpdatePackage updatePackage) {
                    String string;
                    super.onUpdateStart(updatePackage);
                    ILifeServiceImDepend.ICheckUpdateListener iCheckUpdateListener = listener;
                    if (updatePackage != null) {
                        string = Long.valueOf(updatePackage.getVersion()).toString();
                    } else {
                        string = null;
                    }
                    iCheckUpdateListener.onUpdateStart(string);
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onCheckServerVersionFail(Map<String, List<Pair<String, Long>>> map, Throwable th) {
                    super.onCheckServerVersionFail(map, th);
                    listener.onCheckServerVersionFail(map, th);
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onActivateFail(UpdatePackage updatePackage, Throwable th) {
                    String string;
                    super.onActivateFail(updatePackage, th);
                    ILifeServiceImDepend.ICheckUpdateListener iCheckUpdateListener = listener;
                    if (updatePackage != null) {
                        string = Long.valueOf(updatePackage.getVersion()).toString();
                    } else {
                        string = null;
                    }
                    iCheckUpdateListener.onActivateFail(string, th);
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onDownloadFail(UpdatePackage updatePackage, Throwable th) {
                    String string;
                    super.onDownloadFail(updatePackage, th);
                    ILifeServiceImDepend.ICheckUpdateListener iCheckUpdateListener = listener;
                    if (updatePackage != null) {
                        string = Long.valueOf(updatePackage.getVersion()).toString();
                    } else {
                        string = null;
                    }
                    iCheckUpdateListener.onDownloadFail(string, th);
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onUpdateFailed(UpdatePackage updatePackage, Throwable th) {
                    String string;
                    super.onUpdateFailed(updatePackage, th);
                    ILifeServiceImDepend.ICheckUpdateListener iCheckUpdateListener = listener;
                    if (updatePackage != null) {
                        string = Long.valueOf(updatePackage.getVersion()).toString();
                    } else {
                        string = null;
                    }
                    iCheckUpdateListener.onUpdateFailed(string, th);
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onUpdateSuccess(UpdatePackage updatePackage, long j) {
                    String string;
                    super.onUpdateSuccess(updatePackage, j);
                    ILifeServiceImDepend.ICheckUpdateListener iCheckUpdateListener = listener;
                    if (updatePackage != null) {
                        string = Long.valueOf(updatePackage.getVersion()).toString();
                    } else {
                        string = null;
                    }
                    iCheckUpdateListener.onUpdateSuccess(string, j);
                }

                @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                public final void onCheckServerVersionSuccess(Map<String, List<Pair<String, Long>>> map, Map<String, List<UpdatePackage>> map2) {
                    super.onCheckServerVersionSuccess(map, map2);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (map2 != null) {
                        for (Map.Entry<String, List<UpdatePackage>> entry : map2.entrySet()) {
                            ArrayList arrayList = new ArrayList();
                            Iterator<T> it = entry.getValue().iterator();
                            while (it.hasNext()) {
                                arrayList.add(String.valueOf(((UpdatePackage) it.next()).getVersion()));
                            }
                            linkedHashMap.put(entry.getKey(), arrayList);
                        }
                    }
                    listener.onCheckServerVersionSuccess(map, linkedHashMap);
                }
            }, MapsKt__MapsKt.mutableMapOf(new kotlin.Pair(C1532150pre.LJ.LIZ(), CollectionsKt__CollectionsKt.mutableListOf(new CheckRequestBodyModel.TargetChannel(channel)))));
        }
    };

    public final C1490250om4 getDepend() {
        return this.depend;
    }

    private final String appendMonitorParams(String str) {
        String strLIZ;
        String str2;
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "poi_start_page_time", false, 2, (Object) null)) {
            strLIZ = AnonymousClass0958.LIZ(str, "poi_start_page_time", String.valueOf(System.currentTimeMillis()));
        } else {
            strLIZ = str;
        }
        boolean zContains$default = StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) "poi_plugin_installed", false, 2, (Object) null);
        String str3 = ProfileManager.VERSION;
        String str4 = "0";
        if (!zContains$default) {
            LifeServiceImProxy.INSTANCE.getClass();
            IPluginService iPluginService = (IPluginService) LifeServiceImProxy.LIZIZ.getValue();
            if (iPluginService == null || !iPluginService.checkPluginInstalled("com.ss.android.ugc.aweme.life_service.im")) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            strLIZ = AnonymousClass0958.LIZ(strLIZ, "poi_plugin_installed", str2);
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) "poi_got_userinfo", false, 2, (Object) null)) {
            ILifeServiceImService realService = LifeServiceImProxy.INSTANCE.getRealService();
            if (realService != null) {
                if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "/poi/collaborate_message_detail", false, 2, (Object) null)) {
                    str3 = "0";
                    str4 = str3;
                } else {
                    str3 = "0";
                    str4 = str3;
                }
            }
            return AnonymousClass0958.LIZ(strLIZ, "poi_got_userinfo", str4);
        }
        return strLIZ;
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        if (context != null && str != null) {
            LifeServiceImProxy.LIZIZ(LifeServiceImProxy.INSTANCE, new ALambdaS125S0400000_51(this, Uri.parse(appendMonitorParams(str)), context, bundle, 4), AFLambdaS349S0000000_51.get$arr$(184));
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override // com.bytedance.router.route.ICustomIntentRoute
    public Intent getIntent(Context context, String str, Bundle bundle) {
        String[] strArr;
        Object serializable = null;
        if (context == null || str == null) {
            return null;
        }
        Uri uri = Uri.parse(appendMonitorParams(str));
        ILifeServiceImService realServiceSync = LifeServiceImProxy.INSTANCE.getRealServiceSync(true);
        if (realServiceSync == null) {
            return null;
        }
        if (realServiceSync.getDepend() == null) {
            realServiceSync.setDepend(this.depend);
        }
        if (StringsKt__StringsJVMKt.equals$default(uri.getPath(), "/poi/customer_message_detail", false, 2, null)) {
            Intrinsics.checkNotNull(uri);
            return realServiceSync.openLsChatRoomByScheme(context, uri);
        }
        if (StringsKt__StringsJVMKt.equals$default(uri.getPath(), "/poi/customer_message_list", false, 2, null)) {
            Intrinsics.checkNotNull(uri);
            return realServiceSync.openLsChatListByScheme(context, uri);
        }
        if (StringsKt__StringsJVMKt.equals$default(uri.getPath(), "/poi/customer_message_detail_image_preview", false, 2, null)) {
            if (bundle != null) {
                serializable = bundle.getSerializable("URL_LIST");
            }
            if (!(serializable instanceof String[]) || (strArr = (String[]) serializable) == null) {
                strArr = new String[0];
            }
            return realServiceSync.openLsChatRoomImagePreviewBySchema(context, strArr);
        }
        if (StringsKt__StringsJVMKt.equals$default(uri.getPath(), "/poi/customer_message_detail_report", false, 2, null)) {
            Intrinsics.checkNotNull(uri);
            return realServiceSync.openLsChatRoomReportBySchema(context, uri);
        }
        if (!StringsKt__StringsJVMKt.equals$default(uri.getPath(), "/poi/collaborate_message_detail", false, 2, null)) {
            return null;
        }
        Intrinsics.checkNotNull(uri);
        return realServiceSync.openLsGroupChatRoomByScheme(context, uri);
    }
}
