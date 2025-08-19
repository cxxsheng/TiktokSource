package com.ss.android.ugc.aweme.lego.experiment;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("launch_task_report_experiment")
/* loaded from: classes21.dex */
public final class ReportExperiment {
    public static final int COLLECTION_TYPE_COUNT = 3;
    public static final int COLLECTION_TYPE_END = 2;
    public static final int COLLECTION_TYPE_FIRST = 1;

    @Group(isDefault = true, value = "禁用")
    public static final int DEFAULT = 0;
    public static final int INDEX_COLLECTION = 2;
    public static final int INDEX_REPORT = 4;
    public static final int INDEX_REPORT_RANDOM = 16;
    public static final int INDEX_REPORT_TIME = 8;
    public static final int KEY_COLLECTION_TYPE_COUNT = 12;
    public static final int KEY_COLLECTION_TYPE_END = 8;
    public static final int KEY_COLLECTION_TYPE_FIRST = 4;
    public static final int KEY_ENABLE = 1;
    public static final int KEY_ENABLE_FILTER_OLD_REPORT = 32;
    public static final int KEY_ENABLE_MULTI_PROCESS = 2;
    public static final int KEY_ENABLE_REPORT_1MIN = 1024;
    public static final int KEY_ENABLE_REPORT_2MIN = 2048;
    public static final int KEY_ENABLE_REPORT_5MIN = 4096;
    public static final int KEY_ENABLE_REPORT_BOOT = 256;
    public static final int KEY_ENABLE_REPORT_FIRST_FRAME = 512;
    public static final int KEY_ENABLE_REPORT_TEA = 16;
    public static final int MASK_COLLECTION = 12;
    public static final int MASK_REPORT = 240;
    public static final int MASK_REPORT_RANDOM = 268369920;
    public static final int MASK_REPORT_TIME = 65280;
    public static final int MASK_SWITCH = 3;
    public static final int REPORT_RANDOM_MAX = 4000;
    public static final String REPO_REPORT_EXPERIMENT = "repo_launch_task_report_experiment";
    public static final int SIZE_COLLECTION = 2;
    public static final int SIZE_REPORT = 4;
    public static final int SIZE_REPORT_RANDOM = 12;
    public static final int SIZE_REPORT_TIME = 8;
    public static final int SIZE_SWITCH = 2;
    public static final ReportExperiment INSTANCE = new ReportExperiment();
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1179));
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1167));
    public static final Lazy enableMultiProcess$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1170));
    public static final Lazy enableCollection$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1168));
    public static final Lazy collectionType$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1166));
    public static final Lazy reportTime$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1178));
    public static final Lazy enableReportTea$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1177));
    public static final Lazy enableFilterOldReport$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1169));
    public static final Lazy enableReportBoot$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1174));
    public static final Lazy enableReportFirstFrame$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1175));
    public static final Lazy enableReport1Min$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1171));
    public static final Lazy enableReport2Min$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1172));
    public static final Lazy enableReport5Min$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1173));
    public static final Lazy enableReportRandom$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1176));

    public final int getCollectionType() {
        return ((Number) collectionType$delegate.getValue()).intValue();
    }

    public final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableCollection() {
        return ((Boolean) enableCollection$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableFilterOldReport() {
        return ((Boolean) enableFilterOldReport$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableMultiProcess() {
        return ((Boolean) enableMultiProcess$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableReport1Min() {
        return ((Boolean) enableReport1Min$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableReport2Min() {
        return ((Boolean) enableReport2Min$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableReport5Min() {
        return ((Boolean) enableReport5Min$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableReportBoot() {
        return ((Boolean) enableReportBoot$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableReportFirstFrame() {
        return ((Boolean) enableReportFirstFrame$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableReportRandom() {
        return ((Boolean) enableReportRandom$delegate.getValue()).booleanValue();
    }

    public final boolean getEnableReportTea() {
        return ((Boolean) enableReportTea$delegate.getValue()).booleanValue();
    }

    public final int getReportTime() {
        return ((Number) reportTime$delegate.getValue()).intValue();
    }

    public final int getValue() {
        return ((Number) value$delegate.getValue()).intValue();
    }

    public final void update() {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_lego_experiment", 1).storeInt(REPO_REPORT_EXPERIMENT, ABManager.getInstance().getIntValue(true, "launch_task_report_experiment", 31744, 0));
    }
}
