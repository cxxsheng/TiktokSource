package com.ss.android.ugc.aweme.legoImp.task.memory.rapheal;

import X.C1261660ipN;
import X.C1261790ipa;
import X.C1263060ird;
import X.C468000IGt;
import X.C997103oM;
import com.bytedance.apm.ApmContext;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.common.util.ToolUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes21.dex */
public abstract class BaseManager {
    public boolean LIZ;
    public boolean LIZJ;
    public int LIZIZ = 300;
    public String LIZLLL = "RaphaelManager";
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 205));

    public abstract void LIZIZ(String str, List list);

    public abstract boolean LJ(boolean z);

    public abstract String LJI();

    public abstract int LJII();

    public abstract String LJIIIIZZ();

    public abstract String LJIIIZ();

    public abstract void LJIIL();

    public static boolean LJIIJ() {
        if (ProcessUtil.isMiniAppProcess(AppContextManager.INSTANCE.getApplicationContext())) {
            return false;
        }
        return true;
    }

    public final File LJFF() {
        return (File) this.LJ.getValue();
    }

    public final void LIZJ() {
        String absolutePath;
        try {
            File fileLJFF = LJFF();
            if (fileLJFF != null) {
                JsonObject jsonObject = new JsonObject();
                Map<String, String> queryParamsMap = ApmContext.getQueryParamsMap();
                Intrinsics.checkNotNullExpressionValue(queryParamsMap, "getQueryParamsMap(...)");
                for (Map.Entry<String, String> entry : queryParamsMap.entrySet()) {
                    jsonObject.addProperty(entry.getKey(), entry.getValue());
                }
                jsonObject.addProperty("dump_timestamp", Long.valueOf(System.currentTimeMillis()));
                jsonObject.addProperty("main_process", Boolean.valueOf(ToolUtils.isMainProcess(ApplicationHolder.getApplication())));
                jsonObject.addProperty("process_name_str", ApmContext.getCurrentProcessName());
                jsonObject.addProperty("update_version_code", Long.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode()));
                String strLIZ = C468000IGt.LIZIZ(ApplicationHolder.getApplication()).LIZ("build_timestamp", "0");
                Intrinsics.checkNotNullExpressionValue(strLIZ, "getString(...)");
                jsonObject.addProperty("build_time", Long.valueOf(Long.parseLong(strLIZ)));
                jsonObject.addProperty("cold_boot_timestamp_ms", String.valueOf(C997103oM.LIZ.LJIIIIZZ));
                C1261660ipN c1261660ipN = C1261790ipa.LIZ;
                jsonObject.addProperty("page_activity", c1261660ipN.getActivityName());
                jsonObject.addProperty("page_fragment", c1261660ipN.LIZ());
                File fileLIZ = C1263060ird.LIZ(fileLJFF);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("collect info ");
                Boolean boolValueOf = null;
                if (fileLIZ == null) {
                    absolutePath = null;
                } else {
                    absolutePath = fileLIZ.getAbsolutePath();
                }
                sb.append(absolutePath);
                StringBuilderCache.release(sb);
                if (fileLIZ != null && fileLIZ.exists()) {
                    String string = jsonObject.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    FilesKt__FileReadWriteKt.writeText$default(fileLIZ, string, null, 2, null);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("collect info fail ");
                    if (fileLIZ != null) {
                        boolValueOf = Boolean.valueOf(fileLIZ.exists());
                    }
                    sb2.append(boolValueOf);
                    StringBuilderCache.release(sb2);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.mem.rap1.bas91", "col1i", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LIZ(boolean z) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new BaseManager$checkAndUpload$1(this, z, null), 3, null);
    }

    public final void LJIIJJI(int i) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new BaseManager$startPollingCheckThread$1(this, i, null), 3, null);
    }

    public static List LIZLLL(File file, String str) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (StringsKt__StringsJVMKt.startsWith$default(name, str, false, 2, null) && file2.exists() && file2.length() > 0) {
                arrayList.add(file2);
            }
        }
        return arrayList;
    }
}
