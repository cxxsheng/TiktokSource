package com.ss.android.ugc.aweme.services;

import X.C0IJF;
import X.C1295280jhb;
import X.C2397761Imx;
import X.C455790HnK;
import android.content.Context;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.landpage.AdLandPageServiceImpl;
import com.ss.android.ugc.aweme.setting.services.SettingMainService;
import com.ss.android.ugc.aweme.update.UpdateHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class SettingMainServiceImpl implements SettingMainService {
    public static volatile SettingMainServiceImpl singletonServiceImplInstanceOfSPI;

    public static SettingMainServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (SettingMainServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new SettingMainServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    public static SettingMainService createSettingMainServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(SettingMainService.class, z);
        if (serviceFromMap != null) {
            return (SettingMainService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.setting.services.SettingMainService
    public void saveVerifyAction(JSONObject jSONObject) {
        C2397761Imx.LIZIZ.getVerifyActionManager().saveVerifyAction(jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.setting.services.SettingMainService
    public void tryUpdateAppSetting(JSONObject jSONObject) {
        UpdateHelper.LJIIIIZZ();
        UpdateHelper updateHelper = UpdateHelper.LJJJ;
        if (updateHelper != null && jSONObject != null) {
            C1295280jhb c1295280jhb = new C1295280jhb();
            c1295280jhb.LIZ = jSONObject.optInt("update_sdk", 1);
            jSONObject.optInt("pre_download_version", 0);
            jSONObject.optInt("pre_download_start_time", 0);
            jSONObject.optInt("pre_download_delay_days", 0);
            jSONObject.optLong("pre_download_delay_second", -1L);
            C0IJF.LJIIL().LJIIJ(updateHelper.LIZLLL, c1295280jhb, "update_params");
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, org.json.JSONObject] */
    @Override // com.ss.android.ugc.aweme.setting.services.SettingMainService
    public void ugDataUpdateSettings(final JSONObject jSONObject) {
        C455790HnK c455790HnK = C455790HnK.LIZ;
        if (jSONObject != null) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? OptJSONObject = jSONObject.optJSONObject("aweme_uniqueid_settings");
            objectRef.element = OptJSONObject;
            if (OptJSONObject == 0) {
                objectRef.element = new JSONObject();
            }
            ThreadPlus.submitRunnable(new Runnable() { // from class: X.0HnJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    C455790HnK.LJ.LIZJ(objectRef.element, jSONObject.optJSONObject("ug_xid"));
                    if (C455790HnK.LIZJ.get()) {
                        C455790HnK.LIZLLL.run();
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.setting.services.SettingMainService
    public void openWebUrlWithBulletContainer(Context context, String str) {
        AdLandPageServiceImpl.LIZ().openLynxSchema(context, str);
    }
}
