package com.ss.android.ugc.aweme.lego.experiment;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

@ABKey("launch_task_report_white_list")
/* loaded from: classes21.dex */
public final class ReportWhiteList {
    public static final String REPO_REPORT_WHITE_LIST_KEYS = "repo_launch_task_report_white_list_keys";
    public static final String REPO_REPORT_WHITE_LIST_REGEX = "repo_launch_task_report_white_list_regex";
    public static final String REPO_REPORT_WHITE_LIST_TASKS = "repo_launch_task_report_white_list_tasks";
    public static final ReportWhiteList INSTANCE = new ReportWhiteList();

    @Group(isDefault = true, value = "禁用")
    public static final ReportList DEFAULT = new ReportList();
    public static final Lazy tasks$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1182));
    public static final Lazy keys$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1180));
    public static final Lazy regex$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1181));

    private final Set<String> getKeys() {
        return (Set) keys$delegate.getValue();
    }

    private final ArrayList<Regex> getRegex() {
        return (ArrayList) regex$delegate.getValue();
    }

    private final Set<String> getTasks() {
        return (Set) tasks$delegate.getValue();
    }

    public final void update() {
        ReportList reportList;
        String[] strArr;
        String[] strArr2;
        String[] strArr3;
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return;
        }
        try {
            ABManager aBManager = ABManager.getInstance();
            reportList = DEFAULT;
            ReportList reportList2 = (ReportList) aBManager.getValueSafely(true, "launch_task_report_white_list", 31744, ReportList.class, reportList);
            if (reportList2 != null) {
                reportList = reportList2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.ex.rep36", "u", "java/lang/Exception", ProfileManager.VERSION);
            reportList = DEFAULT;
        }
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_lego_experiment", 1);
        List<String> tasks = reportList.getTasks();
        if (tasks == null || (strArr = (String[]) tasks.toArray(new String[0])) == null) {
            strArr = new String[0];
        }
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeStringArray(REPO_REPORT_WHITE_LIST_TASKS, strArr);
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_lego_experiment", 1);
        List<String> keys = reportList.getKeys();
        if (keys == null || (strArr2 = (String[]) keys.toArray(new String[0])) == null) {
            strArr2 = new String[0];
        }
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2.storeStringArray(REPO_REPORT_WHITE_LIST_KEYS, strArr2);
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_lego_experiment", 1);
        List<String> regex = reportList.getRegex();
        if (regex == null || (strArr3 = (String[]) regex.toArray(new String[0])) == null) {
            strArr3 = new String[0];
        }
        kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo3.storeStringArray(REPO_REPORT_WHITE_LIST_REGEX, strArr3);
    }

    public final boolean keyFilter(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (getTasks().isEmpty() && getKeys().isEmpty() && getRegex().isEmpty()) {
            return true;
        }
        return getKeys().contains(key);
    }

    public final boolean taskFilter(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (getTasks().isEmpty() && getKeys().isEmpty() && getRegex().isEmpty()) {
            return true;
        }
        return getTasks().contains(name);
    }

    public final boolean regexFilter(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (getTasks().isEmpty() && getKeys().isEmpty() && getRegex().isEmpty()) {
            return true;
        }
        Iterator<Regex> it = getRegex().iterator();
        while (it.hasNext()) {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.ex.rep36", "reg3fil", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (it.next().matches(name)) {
                return true;
            }
        }
        return false;
    }
}
