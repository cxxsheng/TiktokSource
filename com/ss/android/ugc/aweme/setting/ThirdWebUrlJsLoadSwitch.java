package com.ss.android.ugc.aweme.setting;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("third_web_url_js_load_switch")
/* loaded from: classes.dex */
public final class ThirdWebUrlJsLoadSwitch {
    public static ThirdWebUrlJsLoadModel inst;
    public static final ThirdWebUrlJsLoadSwitch INSTANCE = new ThirdWebUrlJsLoadSwitch();

    @Group(isDefault = true)
    public static final ThirdWebUrlJsLoadModel DEFAULT = new ThirdWebUrlJsLoadModel();

    public final ThirdWebUrlJsLoadModel getDEFAULT() {
        return DEFAULT;
    }

    public final ThirdWebUrlJsLoadModel getInst() {
        return inst;
    }

    @JvmStatic
    public static final ThirdWebUrlJsLoadModel getThirdWebUrlJsLoadSwitch() {
        ThirdWebUrlJsLoadModel thirdWebUrlJsLoadModel = inst;
        if (thirdWebUrlJsLoadModel == null) {
            SettingsManager settingsManager = SettingsManager.getInstance();
            ThirdWebUrlJsLoadModel thirdWebUrlJsLoadModel2 = DEFAULT;
            ThirdWebUrlJsLoadModel thirdWebUrlJsLoadModel3 = (ThirdWebUrlJsLoadModel) settingsManager.getValueSafely("third_web_url_js_load_switch", ThirdWebUrlJsLoadModel.class, thirdWebUrlJsLoadModel2);
            inst = thirdWebUrlJsLoadModel3;
            if (thirdWebUrlJsLoadModel3 != null) {
                return thirdWebUrlJsLoadModel3;
            }
            return thirdWebUrlJsLoadModel2;
        }
        Intrinsics.checkNotNull(thirdWebUrlJsLoadModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.setting.ThirdWebUrlJsLoadModel");
        return thirdWebUrlJsLoadModel;
    }

    public final void setInst(ThirdWebUrlJsLoadModel thirdWebUrlJsLoadModel) {
        inst = thirdWebUrlJsLoadModel;
    }

    private final String getUrlHost(String str) {
        try {
            return Uri.parse(str).getHost();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.thi5", "gurhos", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @JvmStatic
    public static final boolean canUseJsLoad(String str) {
        List<String> hostBlockList;
        ThirdWebUrlJsLoadModel thirdWebUrlJsLoadSwitch = getThirdWebUrlJsLoadSwitch();
        if (Intrinsics.areEqual(thirdWebUrlJsLoadSwitch.getEnable(), Boolean.FALSE)) {
            return false;
        }
        if (INSTANCE.getUrlHost(str) != null && (hostBlockList = thirdWebUrlJsLoadSwitch.getHostBlockList()) != null) {
            return !hostBlockList.contains(r1);
        }
        Boolean enable = thirdWebUrlJsLoadSwitch.getEnable();
        if (enable == null) {
            return false;
        }
        return enable.booleanValue();
    }
}
