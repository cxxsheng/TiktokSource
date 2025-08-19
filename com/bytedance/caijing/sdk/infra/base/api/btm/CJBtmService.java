package com.bytedance.caijing.sdk.infra.base.api.btm;

import android.app.Activity;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public interface CJBtmService extends ICJService {

    public static final class DefaultImpls {
    }

    void btmViewHide(View view);

    void btmViewHide(View view, boolean z);

    void btmViewShow(View view);

    Map<String, Object> createFullyReportParams(String str, CJPageFinder cJPageFinder);

    String createJumpSourceBtmToken(String str, CJPageFinder cJPageFinder, JSONObject jSONObject);

    Map<String, Object> createReportParams(String str, CJPageFinder cJPageFinder);

    void initBtmSdk();

    boolean registerBtmPage(View view, String str, String str2);

    void registerBtmPageOnCreate(Activity activity, String str, String str2);

    void registerBtmPageOnCreate(Fragment fragment, String str, String str2);

    void registerBtmView(View view, String str);

    void setBcmPageEventParams(CJPageFinder cJPageFinder, Map<String, ? extends Object> map);

    void setInitInActivity(Activity activity);
}
