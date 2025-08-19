package com.ss.android.ugc.aweme.innerpush.tools;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.innerpush.manager.backoff.model.BannerStatus;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedList;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class InnerPushSPUtils {
    public static final InnerPushSPUtils INSTANCE = new InnerPushSPUtils();
    public static Keva mKeva;

    public final void clearAllBannerStatus() {
        mKeva.clear();
    }

    static {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(AppContextManager.INSTANCE.getApplicationContext(), "inner_push", 0);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp, "getRepoFromSp(...)");
        mKeva = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp;
    }

    public final void clearBannerStatus(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (TextUtils.isEmpty(scene)) {
            return;
        }
        mKeva.erase(scene);
        InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.SP;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exit intercept: clear status, scene = ");
        sb.append(scene);
        InnerPushLog2.i(innerPushModuleTag, StringBuilderCache.release(sb), null);
    }

    public final LinkedList<BannerStatus> getBannerStatus(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            String string = mKeva.getString(key, "");
            if (TextUtils.isEmpty(string)) {
                return new LinkedList<>();
            }
            Object objFromJson = GsonUtil.fromJson(string, new TypeToken<LinkedList<BannerStatus>>() { // from class: com.ss.android.ugc.aweme.innerpush.tools.InnerPushSPUtils.getBannerStatus.1
            }.getType());
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (LinkedList) objFromJson;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.t.inn12", "gbansta", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key = ");
            sb.append(key);
            InnerPushLog2.e(InnerPushModuleTag.ERROR, StringBuilderCache.release(sb), null, e);
            return new LinkedList<>();
        }
    }

    public final void setBannerStatus(String key, LinkedList<BannerStatus> status) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(status, "status");
        if (!TextUtils.isEmpty(key) && status.size() > 0) {
            try {
                String json = GsonUtil.toJson(status);
                InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.SP;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("exit intercept: set status key = ");
                sb.append(key);
                sb.append(", status = ");
                sb.append(json);
                InnerPushLog2.i(innerPushModuleTag, StringBuilderCache.release(sb), null);
                if (!TextUtils.isEmpty(json)) {
                    mKeva.storeString(key, json);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.t.inn12", "sebansta", "org/json/JSONException", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("key = ");
                sb2.append(key);
                InnerPushLog2.e(InnerPushModuleTag.ERROR, StringBuilderCache.release(sb2), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("status", status)), e);
            }
        }
    }
}
