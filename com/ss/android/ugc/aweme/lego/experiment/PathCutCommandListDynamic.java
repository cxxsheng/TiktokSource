package com.ss.android.ugc.aweme.lego.experiment;

import O.O;
import X.C02EM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.lego.experiment.PathCutCommandListDynamic;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey(PathCutCommandListDynamic.key)
/* loaded from: classes.dex */
public final class PathCutCommandListDynamic {
    public static final String AB_REPO_COLD_BOOT = "ab_repo_cold_boot";
    public static final String key = "path_cut_command_list_group_dynamic";
    public static final String keyExposure = "path_cut_command_list_group_dynamic_exposure";
    public static final PathCutCommandListDynamic INSTANCE = new PathCutCommandListDynamic();

    @Group(isDefault = true, value = "默认列表")
    public static final List<String> DEFAULT = CollectionsKt__CollectionsKt.emptyList();
    public static final Lazy commandCollection$delegate = LazyKt__LazyJVMKt.lazy((PathCutCommandListDynamic$commandCollection$2) new Function0<CommandListConfig>() { // from class: com.ss.android.ugc.aweme.lego.experiment.PathCutCommandListDynamic$commandCollection$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ PathCutCommandListDynamic.CommandListConfig invoke() {
            if (ProcessRuntime.INSTANCE.checkProcess(1)) {
                try {
                    return (PathCutCommandListDynamic.CommandListConfig) new Gson().fromJson(Keva.getRepo("ab_repo_cold_boot").getString(PathCutCommandListDynamic.key, ""), PathCutCommandListDynamic.CommandListConfig.class);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.ex.PathCutCommandListDynamic$commandCollection$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    return new PathCutCommandListDynamic.CommandListConfig();
                }
            }
            return new PathCutCommandListDynamic.CommandListConfig();
        }
    });
    public static final Lazy commandExpCollection$delegate = LazyKt__LazyJVMKt.lazy((PathCutCommandListDynamic$commandExpCollection$2) new Function0<CommandListConfig>() { // from class: com.ss.android.ugc.aweme.lego.experiment.PathCutCommandListDynamic$commandExpCollection$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ PathCutCommandListDynamic.CommandListConfig invoke() {
            if (ProcessRuntime.INSTANCE.checkProcess(1)) {
                try {
                    return (PathCutCommandListDynamic.CommandListConfig) new Gson().fromJson(Keva.getRepo("ab_repo_cold_boot").getString(PathCutCommandListDynamic.keyExposure, ""), PathCutCommandListDynamic.CommandListConfig.class);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.ex.PathCutCommandListDynamic$commandExpCollection$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    return new PathCutCommandListDynamic.CommandListConfig();
                }
            }
            return new PathCutCommandListDynamic.CommandListConfig();
        }
    });

    public static final class CommandListConfig {
        public static final Companion Companion = new Companion();

        @SerializedName("commands")
        public ArrayList<String> commands = new ArrayList<>();

        public static final class Companion {
        }

        public final ArrayList<String> getCommands() {
            return this.commands;
        }

        public final void setCommands(ArrayList<String> arrayList) {
            Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
            this.commands = arrayList;
        }
    }

    public final List<String> getDEFAULT() {
        return DEFAULT;
    }

    public final CommandListConfig getCommandCollection() {
        Object value = commandCollection$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CommandListConfig) value;
    }

    public final CommandListConfig getCommandExpCollection() {
        Object value = commandExpCollection$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CommandListConfig) value;
    }

    @JvmStatic
    public static final void update() {
        if (ProcessRuntime.INSTANCE.checkProcess(1)) {
            try {
                List<String> list = (List) ABManager.getInstance().getValueSafely(true, key, 31744, List.class, DEFAULT);
                if (list == null) {
                    return;
                }
                Gson gson = new Gson();
                CommandListConfig commandListConfig = new CommandListConfig();
                CommandListConfig commandListConfig2 = new CommandListConfig();
                for (String str : list) {
                    new StringBuilder();
                    String strC = O.C("path_cut_command_list_", str);
                    new StringBuilder();
                    String strC2 = O.C("path_cut_command_list_exposure_", str);
                    JsonElement preciseExpValue = LandingPagePathCutABKt.getPreciseExpValue(strC);
                    if (preciseExpValue == null) {
                        preciseExpValue = C02EM.LJ.LJ(strC);
                    }
                    if (preciseExpValue instanceof JsonElement) {
                        try {
                            List list2 = (List) gson.fromJson(preciseExpValue, new TypeToken<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.lego.experiment.PathCutCommandListDynamic$update$1$1$config$1
                            }.getType());
                            if (list2 != null && (!list2.isEmpty())) {
                                commandListConfig.getCommands().addAll(list2);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.ex.PathCutCommandListDynamic", "u", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    JsonElement preciseExpValue2 = LandingPagePathCutABKt.getPreciseExpValue(strC2);
                    if (preciseExpValue2 == null) {
                        preciseExpValue2 = C02EM.LJ.LJ(strC2);
                    }
                    if (preciseExpValue2 instanceof JsonElement) {
                        try {
                            List list3 = (List) gson.fromJson(preciseExpValue2, new TypeToken<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.lego.experiment.PathCutCommandListDynamic$update$1$1$configExp$1
                            }.getType());
                            if (list3 != null && (!list3.isEmpty())) {
                                commandListConfig2.getCommands().addAll(list3);
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.leg1.ex.PathCutCommandListDynamic", "u", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
                Keva.getRepo("ab_repo_cold_boot").storeString(key, gson.toJson(commandListConfig));
                Keva.getRepo("ab_repo_cold_boot").storeString(keyExposure, gson.toJson(commandListConfig2));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.leg1.ex.PathCutCommandListDynamic", "u", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
