package com.ss.android.ugc.aweme.miniapp.utils;

import com.bytedance.bdp.bdpbase.core.BdpAppStatusListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpplatform.Bdp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp_api.depend.ILocalTestDepend;
import com.ss.android.ugc.aweme.miniapp_impl.MiniAppDependServiceImpl;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BdpOpenHelper {
    public static final BdpOpenHelper LIZ = new BdpOpenHelper();

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] LIZ;

        static {
            int[] iArr = new int[StartModeConfig.values().length];
            try {
                iArr[StartModeConfig.HOST_PROCESS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.ut.BdpOpenHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[StartModeConfig.CHILD_PROCESS.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.m.ut.BdpOpenHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[StartModeConfig.HOST_PROCESS_HOST_STACK.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.m.ut.BdpOpenHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[StartModeConfig.CHILD_PROCESS_HOST_STACK.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.m.ut.BdpOpenHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            LIZ = iArr;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class StartModeConfig {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StartModeConfig[] $VALUES;
        public static final StartModeConfig CHILD_PROCESS;
        public static final StartModeConfig CHILD_PROCESS_HOST_STACK;
        public static final Companion Companion;
        public static final StartModeConfig DEFAULT;
        public static final StartModeConfig HOST_PROCESS;
        public static final StartModeConfig HOST_PROCESS_HOST_STACK;
        public final String value;

        @JvmStatic
        public static final StartModeConfig from(String str) {
            Companion.getClass();
            return Companion.LIZ(str);
        }

        public static EnumEntries<StartModeConfig> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static final class Companion {
            public /* synthetic */ Companion(int i) {
                this();
            }

            public Companion() {
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @JvmStatic
            public static StartModeConfig LIZ(String startMode) {
                Intrinsics.checkNotNullParameter(startMode, "startMode");
                switch (startMode.hashCode()) {
                    case -1415296776:
                        if (startMode.equals("host_process_host_stack")) {
                            return StartModeConfig.HOST_PROCESS_HOST_STACK;
                        }
                        break;
                    case -495460788:
                        if (startMode.equals("child_process")) {
                            return StartModeConfig.CHILD_PROCESS;
                        }
                        break;
                    case 359764696:
                        if (startMode.equals("host_process")) {
                            return StartModeConfig.HOST_PROCESS;
                        }
                        break;
                    case 651169028:
                        if (startMode.equals("child_process_host_stack")) {
                            return StartModeConfig.CHILD_PROCESS_HOST_STACK;
                        }
                        break;
                }
                return StartModeConfig.DEFAULT;
            }
        }

        public static StartModeConfig[] values() {
            return (StartModeConfig[]) $VALUES.clone();
        }

        static {
            StartModeConfig startModeConfig = new StartModeConfig("DEFAULT", 0, "default");
            DEFAULT = startModeConfig;
            StartModeConfig startModeConfig2 = new StartModeConfig("HOST_PROCESS", 1, "host_process");
            HOST_PROCESS = startModeConfig2;
            StartModeConfig startModeConfig3 = new StartModeConfig("CHILD_PROCESS", 2, "child_process");
            CHILD_PROCESS = startModeConfig3;
            StartModeConfig startModeConfig4 = new StartModeConfig("HOST_PROCESS_HOST_STACK", 3, "host_process_host_stack");
            HOST_PROCESS_HOST_STACK = startModeConfig4;
            StartModeConfig startModeConfig5 = new StartModeConfig("CHILD_PROCESS_HOST_STACK", 4, "child_process_host_stack");
            CHILD_PROCESS_HOST_STACK = startModeConfig5;
            StartModeConfig[] startModeConfigArr = {startModeConfig, startModeConfig2, startModeConfig3, startModeConfig4, startModeConfig5};
            $VALUES = startModeConfigArr;
            $ENTRIES = EnumEntriesKt.enumEntries(startModeConfigArr);
            Companion = new Companion(0);
        }

        public static StartModeConfig valueOf(String str) {
            return (StartModeConfig) Enum.valueOf(StartModeConfig.class, str);
        }

        public StartModeConfig(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public static void LIZ(String schema, BdpStartUpParam bdpStartUpParam, BdpAppStatusListener bdpAppStatusListener) {
        String miniAppStartMode;
        String schema2;
        String schema3;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(bdpStartUpParam, "bdpStartUpParam");
        StartModeConfig.Companion companion = StartModeConfig.Companion;
        ILocalTestDepend localTestDepend = MiniAppDependServiceImpl.createIMiniAppDependServicebyMonsterPlugin(false).getLocalTestDepend();
        if (localTestDepend == null || (miniAppStartMode = localTestDepend.getMiniAppStartMode()) == null) {
            miniAppStartMode = "default";
        }
        companion.getClass();
        int i = WhenMappings.LIZ[StartModeConfig.Companion.LIZ(miniAppStartMode).ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        Bdp.getInst().open(schema, bdpStartUpParam, bdpAppStatusListener);
                        return;
                    }
                    bdpStartUpParam.setStartMode("child_shared");
                    Bdp inst = Bdp.getInst();
                    SchemaInfo.Builder builder = new SchemaInfo.Builder(schema);
                    builder.launchMode(SchemaInfo.LaunchMode.HOST_STACK);
                    SchemaInfo schemaInfoBuild = builder.build();
                    if (schemaInfoBuild != null && (schema3 = schemaInfoBuild.toSchema()) != null) {
                        schema = schema3;
                    }
                    inst.open(schema, bdpStartUpParam, bdpAppStatusListener);
                    return;
                }
                bdpStartUpParam.setStartMode("host");
                Bdp inst2 = Bdp.getInst();
                SchemaInfo.Builder builder2 = new SchemaInfo.Builder(schema);
                builder2.launchMode(SchemaInfo.LaunchMode.HOST_STACK);
                SchemaInfo schemaInfoBuild2 = builder2.build();
                if (schemaInfoBuild2 != null && (schema2 = schemaInfoBuild2.toSchema()) != null) {
                    schema = schema2;
                }
                inst2.open(schema, bdpStartUpParam, bdpAppStatusListener);
                return;
            }
            bdpStartUpParam.setStartMode("child_shared");
            Bdp.getInst().open(schema, bdpStartUpParam, bdpAppStatusListener);
            return;
        }
        bdpStartUpParam.setStartMode("host");
        Bdp.getInst().open(schema, bdpStartUpParam, bdpAppStatusListener);
    }
}
