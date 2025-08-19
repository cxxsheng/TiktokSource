package com.ss.android.ugc.aweme.bullet.business;

import X.C1533430pti;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.zhima.BulletBusinessService;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class DouPlusMonitorBusiness extends BulletBusinessService.Business {
    public boolean LIZIZ;
    public long LIZJ;

    public final String LJIIIZ() {
        C1533430pti c1533430pti;
        ISchemaModel kitModel = this.LIZ.getKitModel();
        if (!(kitModel instanceof C1533430pti) || (c1533430pti = (C1533430pti) kitModel) == null) {
            return null;
        }
        StringParam stringParam = c1533430pti.LJJJJIZL;
        if (stringParam != null) {
            return stringParam.getValue();
        }
        Intrinsics.throwUninitializedPropertyAccessException("douPlusMonitorUrl");
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DouPlusMonitorBusiness(IBulletBusiness bulletBusiness) {
        super(bulletBusiness);
        Intrinsics.checkNotNullParameter(bulletBusiness, "bulletBusiness");
    }

    public static boolean LJIIJJI(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        Uri uri2 = Uri.parse(str2);
        if (!Intrinsics.areEqual(uri.getScheme(), uri2.getScheme()) || !Intrinsics.areEqual(uri.getHost(), uri2.getHost()) || !Intrinsics.areEqual(uri.getPath(), uri2.getPath())) {
            return false;
        }
        return true;
    }

    public final void LJIIJ(int i, String str) throws JSONException {
        String str2;
        C1533430pti c1533430pti;
        if (!this.LIZIZ) {
            return;
        }
        this.LIZIZ = false;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZJ;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put("duration", jCurrentTimeMillis);
            jSONObject2.put("error_status", i);
            jSONObject2.put(PushMessageHelper.ERROR_MESSAGE, str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.bu.dou51", "opagfa", "org/json/JSONException", ProfileManager.VERSION);
        }
        ISchemaModel kitModel = this.LIZ.getKitModel();
        String value = null;
        if ((kitModel instanceof C1533430pti) && (c1533430pti = (C1533430pti) kitModel) != null) {
            StringParam stringParam = c1533430pti.LJJJJJ;
            if (stringParam != null) {
                value = stringParam.getValue();
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("douPlusPageEnterFrom");
            }
        }
        if (TextUtils.equals("navigation_panel", value)) {
            str2 = "douplus_bullet_show";
        } else {
            str2 = "douplus_delivery_show";
        }
        TerminalMonitor.monitorStatusAndDuration(str2, 0, jSONObject, jSONObject2);
    }
}
