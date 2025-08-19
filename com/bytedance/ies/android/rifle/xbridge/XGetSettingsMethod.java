package com.bytedance.ies.android.rifle.xbridge;

import X.AbstractC1570400qrL;
import X.C1570430qrO;
import X.C1570440qrP;
import X.C2374781Hqz;
import X.InterfaceC1541090q64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.discover.services.GetABTestHelperImpl;
import com.ss.android.ugc.aweme.main.service.IGetABTestHelper;
import com.ss.android.ugc.aweme.setting.SettingManager;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class XGetSettingsMethod extends AbstractC1570400qrL {

    /* loaded from: classes49.dex */
    public enum SettingValueType {
        STRING,
        BOOL,
        NUMBER,
        OBJECT,
        ARRAY
    }

    public static void LIZ(C1570430qrO c1570430qrO, Map map, InterfaceC1541090q64 interfaceC1541090q64) {
        IGetABTestHelper getABTestHelperImpl;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        List<C1570440qrP> list = c1570430qrO.LIZ;
        if (list != null) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGetABTestHelper.class, false);
            if (serviceFromMap != null) {
                getABTestHelperImpl = (IGetABTestHelper) serviceFromMap;
            } else {
                getABTestHelperImpl = new GetABTestHelperImpl();
            }
            JSONObject pickedAbTests = getABTestHelperImpl.getPickedAbTests();
            if (pickedAbTests != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(pickedAbTests);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
            if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString == null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
            JSONObject jSONObject = new JSONObject(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            for (C1570440qrP c1570440qrP : list) {
                String str = c1570440qrP.LIZ;
                String str2 = c1570440qrP.LIZIZ;
                if (str2 != null) {
                    String upperCase = str2.toUpperCase();
                    Intrinsics.checkExpressionValueIsNotNull(upperCase, "(this as java.lang.String).toUpperCase()");
                    Object objLIZJ = LIZJ(str, SettingValueType.valueOf(upperCase), jSONObject);
                    if (objLIZJ != null) {
                        map.put(str, objLIZJ);
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
            }
        }
    }

    public static void LIZIZ(C1570430qrO c1570430qrO, Map map, InterfaceC1541090q64 interfaceC1541090q64) {
        List<C1570440qrP> list = c1570430qrO.LIZ;
        if (list != null) {
            String settingsString = SettingManager.inst().getSettingsString();
            if (settingsString == null) {
                settingsString = "";
            }
            JSONObject jSONObject = new JSONObject(settingsString);
            for (C1570440qrP c1570440qrP : list) {
                String str = c1570440qrP.LIZ;
                String str2 = c1570440qrP.LIZIZ;
                if (str2 != null) {
                    String upperCase = str2.toUpperCase();
                    Intrinsics.checkExpressionValueIsNotNull(upperCase, "(this as java.lang.String).toUpperCase()");
                    Object objLIZJ = LIZJ(str, SettingValueType.valueOf(upperCase), jSONObject);
                    if (objLIZJ != null) {
                        map.put(str, objLIZJ);
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
            }
        }
    }

    public static Object LIZJ(String str, SettingValueType settingValueType, JSONObject jSONObject) {
        try {
            int i = C2374781Hqz.LIZ[settingValueType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                return JSONObjectProtectorUtils.getJSONObject(jSONObject, str);
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        return JSONObjectProtectorUtils.getJSONArray(jSONObject, str);
                    }
                    return Double.valueOf(JSONObjectProtectorUtils.getDouble(jSONObject, str));
                }
                return Boolean.valueOf(JSONObjectProtectorUtils.getBoolean(jSONObject, str));
            }
            return JSONObjectProtectorUtils.getString(jSONObject, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.xb.xge1", "ret3vabty", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
