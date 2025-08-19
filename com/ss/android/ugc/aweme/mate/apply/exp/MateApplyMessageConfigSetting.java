package com.ss.android.ugc.aweme.mate.apply.exp;

import X.C555701zM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsKt;

@SettingsKey("mate_apply_message_config")
/* loaded from: classes.dex */
public final class MateApplyMessageConfigSetting {
    public static final Map<String, C555701zM> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(ProfileManager.VERSION, new C555701zM("通过了我的朋友申请", "已添加")), TuplesKt.to("4", new C555701zM("我：申请添加对方为朋友", "已申请")), TuplesKt.to("5", new C555701zM("我：申请添加对方为朋友", "已过期")), TuplesKt.to("2", new C555701zM("我：通过了对方的朋友申请", "已添加")), TuplesKt.to("3", new C555701zM("申请添加你为朋友", "通过")), TuplesKt.to("6", new C555701zM("申请添加你为朋友", "已过期")));
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<String>() { // from class: com.ss.android.ugc.aweme.mate.apply.exp.MateApplyMessageConfigSetting$jsonValue$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                SettingsManager settingsManager = SettingsManager.getInstance();
                Map<String, C555701zM> map = MateApplyMessageConfigSetting.LIZ;
                String str = (String) settingsManager.getValueSafely("mate_apply_message_config", String.class, "");
                if (str == null) {
                    return "";
                }
                return str;
            }
        });
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Map<String, ? extends C555701zM>>() { // from class: com.ss.android.ugc.aweme.mate.apply.exp.MateApplyMessageConfigSetting$value$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, ? extends C555701zM> invoke() {
                Object objCreateFailure;
                Lazy lazy = MateApplyMessageConfigSetting.LIZIZ;
                if (StringsKt__StringsKt.isBlank((String) lazy.getValue())) {
                    return MateApplyMessageConfigSetting.LIZ;
                }
                try {
                    objCreateFailure = (Map) GsonHolder.LIZIZ().getGson().fromJson((String) lazy.getValue(), new TypeToken<Map<String, ? extends C555701zM>>() { // from class: X.01zL
                    }.getType());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mat1.app30.exp1.MateApplyMessageConfigSetting$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                Map<String, ? extends C555701zM> map = (Map) objCreateFailure;
                if (map != null) {
                    return map;
                }
                return MateApplyMessageConfigSetting.LIZ;
            }
        });
    }
}
