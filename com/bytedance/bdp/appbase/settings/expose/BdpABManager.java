package com.bytedance.bdp.appbase.settings.expose;

import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.settings.expose.BdpABManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class BdpABManager {
    public static boolean isInitedHostVids;
    public static final BdpABManager INSTANCE = new BdpABManager();
    public static final Lazy sp$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(48));

    public final SharedPreferences getSp() {
        return (SharedPreferences) sp$delegate.getValue();
    }

    @JvmStatic
    public static final String getMiniAppVids() {
        boolean z;
        boolean z2;
        String string = INSTANCE.getSp().getString("com.bytedance.bdp.app.miniapp", null);
        if (string != null && string.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "";
        }
        try {
            Iterator<String> keys = new JSONObject(string).keys();
            StringBuilder sb = new StringBuilder();
            Intrinsics.checkNotNullExpressionValue(keys, "keys");
            while (keys.hasNext()) {
                String next = keys.next();
                if (sb.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.append(next);
            }
            String string2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "sb.toString()");
            return string2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.set1.exp14.bdp46", "gmiappvid3", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public final void updateAllAppExposeVids() {
        try {
            HashSet hashSet = new HashSet();
            Iterator<T> it = getSp().getAll().keySet().iterator();
            while (it.hasNext()) {
                String string = INSTANCE.getSp().getString((String) it.next(), null);
                if (string != null) {
                    Iterator<String> itKeys = new JSONObject(string).keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "itemVidJson.keys()");
                    while (itKeys.hasNext()) {
                        hashSet.add(itKeys.next());
                    }
                }
            }
            BdpLogger.i("BdpABManager", "updateAllAppExposeVids", hashSet);
            ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).setExposeVids(CollectionsKt___CollectionsKt.toList(hashSet));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.set1.exp14.bdp46", "ualappexp3vid3", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("BdpABManager", "updateAllAppExposeVids", e);
        }
    }

    public final List<String> getValues(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys()");
        while (itKeys.hasNext()) {
            Object objOpt = jSONObject.opt(itKeys.next());
            if (objOpt != null) {
                arrayList.add(objOpt.toString());
            }
        }
        return arrayList;
    }

    public final void markExpose(final String bdpAppId, final String str) {
        Intrinsics.checkNotNullParameter(bdpAppId, "bdpAppId");
        if (str != null && str.length() != 0) {
            BdpPool.postLogicQuickly(new Runnable() { // from class: X.0H4j
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    JSONObject jSONObject;
                    if (!BdpABManager.isInitedHostVids) {
                        BdpABManager.isInitedHostVids = true;
                        BdpABManager.INSTANCE.updateAllAppExposeVids();
                    }
                    try {
                        BdpABManager bdpABManager = BdpABManager.INSTANCE;
                        String string = bdpABManager.getSp().getString(bdpAppId, null);
                        if (string != null) {
                            jSONObject = new JSONObject(string);
                        } else {
                            jSONObject = new JSONObject();
                        }
                        if (jSONObject.has(str)) {
                            return;
                        }
                        jSONObject.put(str, true);
                        BdpLogger.i("BdpABManager", "markExpose", Boolean.valueOf(bdpABManager.getSp().edit().putString(bdpAppId, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).commit()), bdpAppId, str);
                        bdpABManager.updateAllAppExposeVids();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.app.set1.exp14.BdpABManager$markExpose$task$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("BdpABManager", "markExpose", e);
                    }
                }
            });
        }
    }

    public final void updateVidInfo(final String bdpAppId, final JSONObject vidInfo) {
        Intrinsics.checkNotNullParameter(bdpAppId, "bdpAppId");
        Intrinsics.checkNotNullParameter(vidInfo, "vidInfo");
        BdpPool.postLogicQuickly(new Runnable() { // from class: X.0H4i
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                if (!BdpABManager.isInitedHostVids) {
                    BdpABManager.isInitedHostVids = true;
                    BdpABManager.INSTANCE.updateAllAppExposeVids();
                }
                try {
                    BdpLogger.i("BdpABManager", "updateVidInfo", bdpAppId, vidInfo);
                    BdpABManager bdpABManager = BdpABManager.INSTANCE;
                    String string = bdpABManager.getSp().getString(bdpAppId, null);
                    BdpLogger.i("BdpABManager", "spVidSet", bdpAppId, string);
                    if (string != null && string.length() != 0) {
                        JSONObject jSONObject = new JSONObject(string);
                        if (jSONObject.length() == 0) {
                            return;
                        }
                        List<String> values = bdpABManager.getValues(vidInfo);
                        JSONObject jSONObject2 = new JSONObject();
                        Iterator<String> itKeys = jSONObject.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "vidJson.keys()");
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            if (values.contains(next)) {
                                jSONObject2.put(next, true);
                            }
                        }
                        BdpABManager bdpABManager2 = BdpABManager.INSTANCE;
                        BdpLogger.i("BdpABManager", "updateVidInfo result", Boolean.valueOf(bdpABManager2.getSp().edit().remove(bdpAppId).putString(bdpAppId, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)).commit()), bdpABManager2.getSp().getString(bdpAppId, null));
                        bdpABManager2.updateAllAppExposeVids();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.app.set1.exp14.BdpABManager$updateVidInfo$task$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("BdpABManager", "updateVidInfo", e);
                }
            }
        });
    }
}
