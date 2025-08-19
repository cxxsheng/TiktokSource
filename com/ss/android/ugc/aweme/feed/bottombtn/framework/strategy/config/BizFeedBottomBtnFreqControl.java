package com.ss.android.ugc.aweme.feed.bottombtn.framework.strategy.config;

import X.C1098510eaE;
import X.C19LL;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;

@SettingsKey("biz_feed_bottom_btn_freq_control_default")
/* loaded from: classes40.dex */
public final class BizFeedBottomBtnFreqControl {
    public static final BizFeedBottomBtnFreqControl INSTANCE = new BizFeedBottomBtnFreqControl();

    @Group
    public static final C19LL DEFAULT = new C19LL(new C1098510eaE(6, 1), new C1098510eaE(6, 1), new C1098510eaE(6, 1));
    public static final Map<String, C19LL> store = new LinkedHashMap();

    public final C19LL getDEFAULT() {
        return DEFAULT;
    }

    public final C19LL getConfig(String str) {
        Object objCreateFailure;
        JsonObject jsonObject;
        if (str == null) {
            str = "biz_feed_bottom_btn_freq_control_default";
        }
        Map<String, C19LL> map = store;
        C19LL c19ll = map.get(str);
        if (c19ll == null) {
            Object obj = null;
            try {
                Gson gson = new Gson();
                Object valueByKey = ConfigCenter.getInstance().getValueByKey(str, false);
                if (valueByKey instanceof JsonObject) {
                    jsonObject = (JsonObject) valueByKey;
                } else {
                    jsonObject = null;
                }
                objCreateFailure = (C19LL) gson.fromJson((JsonElement) jsonObject, C19LL.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.bot1.fra1.str.con1.biz15", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            c19ll = (C19LL) obj;
            if (c19ll == null) {
                c19ll = (C19LL) FeedBottomBtnFreqConfigKt.LIZIZ.getValue();
            }
            map.put(str, c19ll);
        }
        return c19ll;
    }
}
