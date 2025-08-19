package com.bytedance.ies.ugc.aweme.classroom.homework;

import android.content.Intent;
import com.bytedance.classroom.hostapi.business.base.IBaseHostAccount;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.classroom.utils.hostutil.AccountUtils;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public class CommonLogParams implements Serializable {
    public final HashMap<String, String> loggerParams = new HashMap<>();

    public final HashMap<String, String> getCommonParams() {
        return this.loggerParams;
    }

    public final String getEnterFrom() {
        String str = this.loggerParams.get("enter_from");
        if (str == null) {
            return "";
        }
        return str;
    }

    public void initParam(Intent intent, String pageName) {
        String str;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.loggerParams.put("page_name", pageName);
        this.loggerParams.put("ep_user_id", AccountUtils.LIZ());
        HashMap<String, String> map = this.loggerParams;
        IBaseHostAccount iBaseHostAccount = (IBaseHostAccount) AccountUtils.LIZ.getValue();
        if (iBaseHostAccount != null && iBaseHostAccount.isLogin()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("ep_is_login", str);
        if (intent == null) {
            return;
        }
        HashMap<String, String> map2 = this.loggerParams;
        String stringExtra = intent.getStringExtra("path_tab");
        String str2 = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        map2.put("path_tab", stringExtra);
        HashMap<String, String> map3 = this.loggerParams;
        String stringExtra2 = intent.getStringExtra("path_entrance");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        map3.put("path_entrance", stringExtra2);
        HashMap<String, String> map4 = this.loggerParams;
        String stringExtra3 = intent.getStringExtra("enter_from");
        if (stringExtra3 != null) {
            str2 = stringExtra3;
        }
        map4.put("enter_from", str2);
    }
}
