package com.bytedance.minigame.merge.cpapi.impl.helper;

import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class CpApiDataHelper {
    public static final CpApiDataHelper INSTANCE = new CpApiDataHelper();

    public final JSONObject getExtConfigInfoJson(IAppInfo appInfo) {
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        try {
            String extJson = appInfo.getExtJson();
            if (TextUtils.isEmpty(extJson)) {
                return null;
            }
            return new JSONObject(new JSONObject(extJson).optString("ext"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.h.cpa2", "gext1conij", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("CpApiDataHelper", "JSON params format error.");
            return null;
        }
    }
}
