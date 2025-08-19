package com.ss.android.ugc.aweme.im.business.mangguo.answer;

import X.C1745020vOz;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.route.IRouteAction;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.IMRecognizeSenseEntryData;
import com.ss.android.ugc.aweme.im.abtest.IMMangoFacialGuessBlockExp;
import com.ss.android.ugc.aweme.im.abtest.IMMangoFacialGuessExp;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.setting.SpringFacialSettings;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes5.dex */
public final class openRecognizeSenseShootPage implements IRouteAction {
    public final String txtIfNotActive() {
        if (SpringFacialSettings.LIZ().getActive_enable() && ((Boolean) IMMangoFacialGuessExp.LIZ.getValue()).booleanValue()) {
            if (((Boolean) IMMangoFacialGuessBlockExp.LIZ.getValue()).booleanValue()) {
                return "此设备暂不支持";
            }
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (!platformAbility.getAccount().LJIIL()) {
                List<Long> roleIds = IMUser.Companion.fromUser(platformAbility.getAccount().getCurUser()).getRoleIds();
                if (roleIds != null && roleIds.contains(42L)) {
                    return "暂无活动参与资格";
                }
                return null;
            }
            return "暂无活动参与资格";
        }
        return "活动已下线";
    }

    public final Map<String, String> getQueryParameters(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Uri uri = Uri.parse(str);
        for (String str2 : uri.getQueryParameterNames()) {
            linkedHashMap.put(str2, uri.getQueryParameter(str2));
        }
        return linkedHashMap;
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        boolean z;
        IMModuleTag iMModuleTag = IMModuleTag.RECOGNIZE_SENSE;
        IMLog2.LJIIJ(iMModuleTag, "openRecognizeSenseShootPage", null);
        try {
            String strTxtIfNotActive = txtIfNotActive();
            if (strTxtIfNotActive == null || !StringUtilKt.isNotNullOrEmpty(strTxtIfNotActive)) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                IMLog2.LJIIJ(iMModuleTag, "openRecognizeSenseShootPage not active", null);
                Context applicationContext = PlatformAbility.LIZIZ.getApplication().getApplicationContext();
                if (applicationContext != null) {
                    C1745020vOz.LJIIIIZZ(applicationContext, txtIfNotActive(), 1, 8);
                }
                return Boolean.FALSE;
            }
            IMRecognizeSenseEntryData iMRecognizeSenseEntryData = new IMRecognizeSenseEntryData("", getQueryParameters(str), SpringFacialSettings.LIZ().getFacialGuessShootInfo());
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            Activity currentActivity = platformAbility.getApplication().getCurrentActivity();
            if (currentActivity != null) {
                platformAbility.getAvTools().startRecognizeSenseShoot(currentActivity, iMRecognizeSenseEntryData);
            }
            return Boolean.TRUE;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.man3.ans.ope85", "op", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LIZLLL(IMModuleTag.RECOGNIZE_SENSE, "openRecognizeSenseShootPage error", e);
            return Boolean.FALSE;
        }
    }
}
