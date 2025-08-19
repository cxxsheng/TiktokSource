package com.bytedance.ies.im.core.exp;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@ABKey("im_sdk_check_sql_opt")
/* loaded from: classes.dex */
public final class IMSDKCheckSqlTypeABExperiment {

    @Group(isDefault = true, value = "默认线上状态，使用正在表达式")
    public static final boolean DEFAULT = false;

    @Group(isDefault = false, value = "开启优化，不使用正则，简单判断是否为select即可")
    public static final boolean ENABLE = true;
    public static final IMSDKCheckSqlTypeABExperiment INSTANCE = new IMSDKCheckSqlTypeABExperiment();
    public static final Lazy isEnable$delegate = LazyKt__LazyJVMKt.lazy((AnonymousClass2) new Function0<Boolean>() { // from class: com.bytedance.ies.im.core.exp.IMSDKCheckSqlTypeABExperiment.isEnable.2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "im_sdk_check_sql_opt", 31744, false));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.i.co.exp1.IMSDKCheckSqlTypeABExperiment$isEnable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = Boolean.FALSE;
            }
            return Boolean.valueOf(((Boolean) objCreateFailure).booleanValue());
        }
    });

    public final boolean isEnable() {
        return ((Boolean) isEnable$delegate.getValue()).booleanValue();
    }
}
