package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey(LandingPagePathCutCommandBackgroundList.key)
/* loaded from: classes.dex */
public final class LandingPagePathCutCommandBackgroundList {
    public static final String AB_REPO_COLD_BOOT = "ab_repo_cold_boot";
    public static final String key = "landing_page_path_cut_command_background_list";
    public static final LandingPagePathCutCommandBackgroundList INSTANCE = new LandingPagePathCutCommandBackgroundList();

    @Group(isDefault = true, value = "默认列表")
    public static final List<String> DEFAULT = CollectionsKt__CollectionsKt.emptyList();
    public static final Lazy commandList$delegate = LazyKt__LazyJVMKt.lazy((LandingPagePathCutCommandBackgroundList$commandList$2) new Function0<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.lego.experiment.LandingPagePathCutCommandBackgroundList$commandList$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            if (ProcessRuntime.INSTANCE.checkProcess(1)) {
                try {
                    Object objFromJson = new Gson().fromJson(Keva.getRepo("ab_repo_cold_boot").getString(LandingPagePathCutCommandBackgroundList.key, ""), new TypeToken<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.lego.experiment.LandingPagePathCutCommandBackgroundList$commandList$2.1
                    }.getType());
                    Intrinsics.checkNotNull(objFromJson);
                    return (List) objFromJson;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.ex.LandingPagePathCutCommandBackgroundList$commandList$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    return LandingPagePathCutCommandBackgroundList.INSTANCE.getDEFAULT();
                }
            }
            return LandingPagePathCutCommandBackgroundList.INSTANCE.getDEFAULT();
        }
    });

    public final List<String> getDEFAULT() {
        return DEFAULT;
    }

    public final List<String> getCommandList() {
        return (List) commandList$delegate.getValue();
    }

    @JvmStatic
    public static final void update() {
        String json;
        JsonArray asJsonArray;
        if (ProcessRuntime.INSTANCE.checkProcess(1)) {
            try {
                JsonElement preciseExpValue = LandingPagePathCutABKt.getPreciseExpValue(key);
                if ((preciseExpValue == null || (asJsonArray = preciseExpValue.getAsJsonArray()) == null || (json = asJsonArray.toString()) == null) && (json = new Gson().toJson(ABManager.getInstance().getValueSafely(true, key, 31744, List.class, DEFAULT), new TypeToken<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.lego.experiment.LandingPagePathCutCommandBackgroundList$update$value$1
                }.getType())) == null) {
                    return;
                }
                Keva.getRepo("ab_repo_cold_boot").storeString(key, json);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.ex.lan52", "u", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
