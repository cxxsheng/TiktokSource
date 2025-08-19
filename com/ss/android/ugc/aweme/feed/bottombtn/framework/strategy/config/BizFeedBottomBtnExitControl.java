package com.ss.android.ugc.aweme.feed.bottombtn.framework.strategy.config;

import X.C1760700voH;
import X.C19LK;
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

@SettingsKey("biz_feed_bottom_btn_exit_control_default")
/* loaded from: classes40.dex */
public final class BizFeedBottomBtnExitControl {
    public static final BizFeedBottomBtnExitControl INSTANCE = new BizFeedBottomBtnExitControl();

    @Group
    public static final C19LK DEFAULT = new C19LK(new C1760700voH(5, 3, 5), new C1760700voH(5, 3, 5), new C1760700voH(5, 3, 5));
    public static final Map<String, C19LK> store = new LinkedHashMap();

    public final C19LK getDEFAULT() {
        return DEFAULT;
    }

    public final C19LK getConfig(String str) {
        Object objCreateFailure;
        JsonObject jsonObject;
        if (str == null) {
            str = "biz_feed_bottom_btn_exit_control_default";
        }
        Map<String, C19LK> map = store;
        C19LK c19lk = map.get(str);
        if (c19lk == null) {
            Object obj = null;
            try {
                Gson gson = new Gson();
                Object valueByKey = ConfigCenter.getInstance().getValueByKey(str, false);
                if (valueByKey instanceof JsonObject) {
                    jsonObject = (JsonObject) valueByKey;
                } else {
                    jsonObject = null;
                }
                objCreateFailure = (C19LK) gson.fromJson((JsonElement) jsonObject, C19LK.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.bot1.fra1.str.con1.biz10", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            c19lk = (C19LK) obj;
            if (c19lk == null) {
                c19lk = (C19LK) FeedBottomBtnExitConfigKt.LIZIZ.getValue();
            }
            map.put(str, c19lk);
        }
        return c19lk;
    }
}
