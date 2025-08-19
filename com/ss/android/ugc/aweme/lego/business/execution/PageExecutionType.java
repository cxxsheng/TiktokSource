package com.ss.android.ugc.aweme.lego.business.execution;

import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.lego.experiment.ExecutionActivityPageChange;
import com.ss.android.ugc.aweme.lego.experiment.ExecutionCpuSchedulerLow;
import com.ss.android.ugc.aweme.lego.experiment.ExecutionCpuSchedulerNormal;
import com.ss.android.ugc.aweme.lego.experiment.ExecutionMainTabClick;
import com.ss.android.ugc.aweme.lego.experiment.ExecutionMainThreadSchedulerNormal;
import com.ss.android.ugc.aweme.lego.experiment.ExecutionValueProvider;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes21.dex */
public final class PageExecutionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PageExecutionType[] $VALUES;
    public static final PageExecutionType ACTIVITY_HIGH_0;
    public static final PageExecutionType ACTIVITY_HIGH_1;
    public static final PageExecutionType ACTIVITY_PAGE_CHANGE;
    public static final PageExecutionType AFTER_HIGH_0;
    public static final PageExecutionType AFTER_HIGH_1;
    public static final PageExecutionType APPLICATION_HIGH_0;
    public static final PageExecutionType APPLICATION_HIGH_1;
    public static final PageExecutionType BLOCK_RELIEF_BOOT_DEFAULT;
    public static final PageExecutionType BLOCK_RELIEF_BOOT_HIGH_0;
    public static final PageExecutionType BLOCK_RELIEF_BOOT_HIGH_1;
    public static final PageExecutionType BLOCK_RELIEF_BOOT_LOW;
    public static final PageExecutionType CPU_SCHEDULER_HIGH_0;
    public static final PageExecutionType CPU_SCHEDULER_HIGH_1;
    public static final PageExecutionType CPU_SCHEDULER_LOW;
    public static final PageExecutionType CPU_SCHEDULER_NORMAL;
    public static final PageExecutionType FEED_SCROLL;
    public static final PageExecutionType FIRST_FRAME_HIGH_0;
    public static final PageExecutionType FIRST_FRAME_HIGH_1;
    public static final PageExecutionType HOME_TAB_CLICK;
    public static final PageExecutionType HOME_TAB_SCROLL;
    public static final PageExecutionType MAIN_TAB_CLICK;
    public static final PageExecutionType MAIN_TAB_SCROLL;
    public static final PageExecutionType MAIN_THREAD_SLOW_0;
    public static final PageExecutionType MAIN_THREAD_SLOW_1;
    public static final PageExecutionType RECORD_PAGE_ENTER;
    public final String scene;
    public final ScheduleType scheduleType;
    public final ExecutionValueProvider valueProvider;

    public static final /* synthetic */ PageExecutionType[] $values() {
        return new PageExecutionType[]{ACTIVITY_PAGE_CHANGE, MAIN_TAB_CLICK, MAIN_TAB_SCROLL, HOME_TAB_CLICK, HOME_TAB_SCROLL, FEED_SCROLL, CPU_SCHEDULER_HIGH_0, CPU_SCHEDULER_HIGH_1, CPU_SCHEDULER_NORMAL, CPU_SCHEDULER_LOW, APPLICATION_HIGH_0, APPLICATION_HIGH_1, ACTIVITY_HIGH_0, ACTIVITY_HIGH_1, FIRST_FRAME_HIGH_0, FIRST_FRAME_HIGH_1, AFTER_HIGH_0, AFTER_HIGH_1, RECORD_PAGE_ENTER, MAIN_THREAD_SLOW_0, MAIN_THREAD_SLOW_1, BLOCK_RELIEF_BOOT_HIGH_1, BLOCK_RELIEF_BOOT_HIGH_0, BLOCK_RELIEF_BOOT_DEFAULT, BLOCK_RELIEF_BOOT_LOW};
    }

    public static EnumEntries<PageExecutionType> getEntries() {
        return $ENTRIES;
    }

    public final String getScene() {
        return this.scene;
    }

    public final ScheduleType getScheduleType() {
        return this.scheduleType;
    }

    public final ExecutionValueProvider getValueProvider() {
        return this.valueProvider;
    }

    public static PageExecutionType[] values() {
        return (PageExecutionType[]) $VALUES.clone();
    }

    static {
        ScheduleType scheduleType = ScheduleType.NORMAL_DEFAULT;
        ACTIVITY_PAGE_CHANGE = new PageExecutionType("ACTIVITY_PAGE_CHANGE", 0, "activity_page_change", scheduleType, ExecutionActivityPageChange.INSTANCE);
        MAIN_TAB_CLICK = new PageExecutionType("MAIN_TAB_CLICK", 1, "main_tab_click", scheduleType, ExecutionMainTabClick.INSTANCE);
        MAIN_TAB_SCROLL = new PageExecutionType("MAIN_TAB_SCROLL", 2, "main_tab_scroll", scheduleType, new ExecutionValueProvider() { // from class: com.ss.android.ugc.aweme.lego.experiment.ExecutionMainTabScroll

            @Group(isDefault = true, value = "默认值")
            public static final long DEFAULT = 200000002000L;
            public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1042));

            @Override // com.ss.android.ugc.aweme.lego.experiment.ExecutionValueProvider
            public ExecutionValue value() {
                return getValue();
            }

            private final ExecutionValue getValue() {
                return (ExecutionValue) value$delegate.getValue();
            }
        });
        HOME_TAB_CLICK = new PageExecutionType("HOME_TAB_CLICK", 3, "home_tab_click", scheduleType, new ExecutionValueProvider() { // from class: com.ss.android.ugc.aweme.lego.experiment.ExecutionHomeTabClick

            @Group(isDefault = true, value = "默认值")
            public static final long DEFAULT = 300000003000L;
            public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1039));

            @Override // com.ss.android.ugc.aweme.lego.experiment.ExecutionValueProvider
            public ExecutionValue value() {
                return getValue();
            }

            private final ExecutionValue getValue() {
                return (ExecutionValue) value$delegate.getValue();
            }
        });
        HOME_TAB_SCROLL = new PageExecutionType("HOME_TAB_SCROLL", 4, "home_tab_scroll", scheduleType, new ExecutionValueProvider() { // from class: com.ss.android.ugc.aweme.lego.experiment.ExecutionHomeTabScroll

            @Group(isDefault = true, value = "默认值")
            public static final long DEFAULT = 300000003000L;
            public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1040));

            @Override // com.ss.android.ugc.aweme.lego.experiment.ExecutionValueProvider
            public ExecutionValue value() {
                return getValue();
            }

            private final ExecutionValue getValue() {
                return (ExecutionValue) value$delegate.getValue();
            }
        });
        FEED_SCROLL = new PageExecutionType("FEED_SCROLL", 5, "feed_scroll", scheduleType, new ExecutionValueProvider() { // from class: com.ss.android.ugc.aweme.lego.experiment.ExecutionFeedScroll

            @Group(isDefault = true, value = "默认值")
            public static final long DEFAULT = 200000002000L;
            public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1034));

            @Override // com.ss.android.ugc.aweme.lego.experiment.ExecutionValueProvider
            public ExecutionValue value() {
                return getValue();
            }

            private final ExecutionValue getValue() {
                return (ExecutionValue) value$delegate.getValue();
            }
        });
        ScheduleType scheduleType2 = ScheduleType.NORMAL_HIGH_TYPE_0;
        CPU_SCHEDULER_HIGH_0 = new PageExecutionType("CPU_SCHEDULER_HIGH_0", 6, "cpu_scheduler_high_0", scheduleType2, new ExecutionValueProvider() { // from class: com.ss.android.ugc.aweme.lego.experiment.ExecutionCpuSchedulerHigh0

            @Group(isDefault = true, value = "默认值")
            public static final long DEFAULT = 0;
            public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1028));

            @Override // com.ss.android.ugc.aweme.lego.experiment.ExecutionValueProvider
            public ExecutionValue value() {
                return getValue();
            }

            private final ExecutionValue getValue() {
                return (ExecutionValue) value$delegate.getValue();
            }
        });
        ScheduleType scheduleType3 = ScheduleType.NORMAL_HIGH_TYPE_1;
        CPU_SCHEDULER_HIGH_1 = new PageExecutionType("CPU_SCHEDULER_HIGH_1", 7, "cpu_scheduler_high_1", scheduleType3, new ExecutionValueProvider() { // from class: com.ss.android.ugc.aweme.lego.experiment.ExecutionCpuSchedulerHigh1

            @Group(isDefault = true, value = "默认值")
            public static final long DEFAULT = 0;
            public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1029));

            @Override // com.ss.android.ugc.aweme.lego.experiment.ExecutionValueProvider
            public ExecutionValue value() {
                return getValue();
            }

            private final ExecutionValue getValue() {
                return (ExecutionValue) value$delegate.getValue();
            }
        });
        CPU_SCHEDULER_NORMAL = new PageExecutionType("CPU_SCHEDULER_NORMAL", 8, "cpu_scheduler_normal", scheduleType, ExecutionCpuSchedulerNormal.INSTANCE);
        ScheduleType scheduleType4 = ScheduleType.NORMAL_LOW;
        CPU_SCHEDULER_LOW = new PageExecutionType("CPU_SCHEDULER_LOW", 9, "cpu_scheduler_low", scheduleType4, ExecutionCpuSchedulerLow.INSTANCE);
        APPLICATION_HIGH_0 = new PageExecutionType("APPLICATION_HIGH_0", 10, "stage_scheduler_high_0", scheduleType2, new ExecutionValueProvider() { // from class: com.ss.android.ugc.aweme.lego.experiment.ExecutionApplicationHigh0

            @Group(isDefault = true, value = "默认值")
            public static final long DEFAULT = 0;
            public static final String REPO_EXECUTION_APPLICATION_HIGH_0 = "repo_execution_application_high_0";
            public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1022));

            @Override // com.ss.android.ugc.aweme.lego.experiment.ExecutionValueProvider
            public ExecutionValue value() {
                return getValue();
            }

            private final ExecutionValue getValue() {
                return (ExecutionValue) value$delegate.getValue();
            }
        });
        APPLICATION_HIGH_1 = new PageExecutionType("APPLICATION_HIGH_1", 11, "stage_scheduler_high_1", scheduleType3, new ExecutionValueProvider() { // from class: com.ss.android.ugc.aweme.lego.experiment.ExecutionApplicationHigh1

            @Group(isDefault = true, value = "默认值")
            public static final long DEFAULT = 0;
            public static final String REPO_EXECUTION_APPLICATION_HIGH_1 = "repo_execution_application_high_1";
            public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1023));

            @Override // com.ss.android.ugc.aweme.lego.experiment.ExecutionValueProvider
            public ExecutionValue value() {
                return getValue();
            }

            private final ExecutionValue getValue() {
                return (ExecutionValue) value$delegate.getValue();
            }
        });
        ACTIVITY_HIGH_0 = new PageExecutionType("ACTIVITY_HIGH_0", 12, "stage_scheduler_high_0", scheduleType2, new ExecutionValueProvider() { // from class: com.ss.android.ugc.aweme.lego.experiment.ExecutionActivityHigh0

            @Group(isDefault = true, value = "默认值")
            public static final long DEFAULT = 0;
            public static final String REPO_EXECUTION_ACTIVITY_HIGH_0 = "repo_execution_activity_high_0";
            public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1019));

            @Override // com.ss.android.ugc.aweme.lego.experiment.ExecutionValueProvider
            public ExecutionValue value() {
                return getValue();
            }

            private final ExecutionValue getValue() {
                return (ExecutionValue) value$delegate.getValue();
            }
        });
        ACTIVITY_HIGH_1 = new PageExecutionType("ACTIVITY_HIGH_1", 13, "stage_scheduler_high_1", scheduleType3, new ExecutionValueProvider() { // from class: com.ss.android.ugc.aweme.lego.experiment.ExecutionActivityHigh1

            @Group(isDefault = true, value = "默认值")
            public static final long DEFAULT = 0;
            public static final String REPO_EXECUTION_ACTIVITY_HIGH_1 = "repo_execution_activity_high_1";
            public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1020));

            @Override // com.ss.android.ugc.aweme.lego.experiment.ExecutionValueProvider
            public ExecutionValue value() {
                return getValue();
            }

            private final ExecutionValue getValue() {
                return (ExecutionValue) value$delegate.getValue();
            }
        });
        FIRST_FRAME_HIGH_0 = new PageExecutionType("FIRST_FRAME_HIGH_0", 14, "stage_scheduler_high_0", scheduleType2, new ExecutionValueProvider() { // from class: com.ss.android.ugc.aweme.lego.experiment.ExecutionFirstFrameHigh0

            @Group(isDefault = true, value = "默认值")
            public static final long DEFAULT = 0;
            public static final String REPO_EXECUTION_FIRST_FRAME_HIGH_0 = "repo_execution_first_frame_high_0";
            public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1035));

            @Override // com.ss.android.ugc.aweme.lego.experiment.ExecutionValueProvider
            public ExecutionValue value() {
                return getValue();
            }

            private final ExecutionValue getValue() {
                return (ExecutionValue) value$delegate.getValue();
            }
        });
        FIRST_FRAME_HIGH_1 = new PageExecutionType("FIRST_FRAME_HIGH_1", 15, "stage_scheduler_high_1", scheduleType3, new ExecutionValueProvider() { // from class: com.ss.android.ugc.aweme.lego.experiment.ExecutionFirstFrameHigh1

            @Group(isDefault = true, value = "默认值")
            public static final long DEFAULT = 0;
            public static final String REPO_EXECUTION_FIRST_FRAME_HIGH_1 = "repo_execution_first_frame_high_1";
            public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1036));

            @Override // com.ss.android.ugc.aweme.lego.experiment.ExecutionValueProvider
            public ExecutionValue value() {
                return getValue();
            }

            private final ExecutionValue getValue() {
                return (ExecutionValue) value$delegate.getValue();
            }
        });
        AFTER_HIGH_0 = new PageExecutionType("AFTER_HIGH_0", 16, "stage_scheduler_high_0", scheduleType2, new ExecutionValueProvider() { // from class: com.ss.android.ugc.aweme.lego.experiment.ExecutionAfterHigh0
            @Override // com.ss.android.ugc.aweme.lego.experiment.ExecutionValueProvider
            public ExecutionValue value() {
                return new ExecutionValue(null, -1L, -1L, -2, -1L);
            }
        });
        AFTER_HIGH_1 = new PageExecutionType("AFTER_HIGH_1", 17, "stage_scheduler_high_1", scheduleType3, new ExecutionValueProvider() { // from class: com.ss.android.ugc.aweme.lego.experiment.ExecutionAfterHigh1
            @Override // com.ss.android.ugc.aweme.lego.experiment.ExecutionValueProvider
            public ExecutionValue value() {
                return new ExecutionValue(null, -1L, -1L, -2, -1L);
            }
        });
        RECORD_PAGE_ENTER = new PageExecutionType("RECORD_PAGE_ENTER", 18, "stage_record_activity_enter", scheduleType, new ExecutionValueProvider() { // from class: com.ss.android.ugc.aweme.lego.experiment.ExecutionRecordPageEnter

            @Group(isDefault = true, value = "默认值")
            public static final long DEFAULT = 0;
            public static final String REPO_EXECUTION_RECORD_PAGE_ENTER = "repo_execution_record_page_enter";
            public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1046));

            @Override // com.ss.android.ugc.aweme.lego.experiment.ExecutionValueProvider
            public ExecutionValue value() {
                return getValue();
            }

            private final ExecutionValue getValue() {
                return (ExecutionValue) value$delegate.getValue();
            }
        });
        ExecutionMainThreadSchedulerNormal executionMainThreadSchedulerNormal = new ExecutionValueProvider() { // from class: com.ss.android.ugc.aweme.lego.experiment.ExecutionMainThreadSchedulerNormal

            @Group(isDefault = true, value = "默认值")
            public static final long DEFAULT = 0;
            public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1043));

            @Override // com.ss.android.ugc.aweme.lego.experiment.ExecutionValueProvider
            public ExecutionValue value() {
                return getValue();
            }

            private final ExecutionValue getValue() {
                return (ExecutionValue) value$delegate.getValue();
            }
        };
        MAIN_THREAD_SLOW_0 = new PageExecutionType("MAIN_THREAD_SLOW_0", 19, "main_thread_slow_0", scheduleType4, executionMainThreadSchedulerNormal);
        MAIN_THREAD_SLOW_1 = new PageExecutionType("MAIN_THREAD_SLOW_1", 20, "main_thread_slow_1", scheduleType, executionMainThreadSchedulerNormal);
        BLOCK_RELIEF_BOOT_HIGH_1 = new PageExecutionType("BLOCK_RELIEF_BOOT_HIGH_1", 21, "block_relief_boot_high_1", scheduleType3, new ExecutionValueProvider() { // from class: com.ss.android.ugc.aweme.lego.experiment.ExecutionBlockReliefBootSchedulerHigh1

            @Group(isDefault = true, value = "默认值")
            public static final long DEFAULT = 0;
            public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1026));

            @Override // com.ss.android.ugc.aweme.lego.experiment.ExecutionValueProvider
            public ExecutionValue value() {
                return getValue();
            }

            private final ExecutionValue getValue() {
                return (ExecutionValue) value$delegate.getValue();
            }
        });
        BLOCK_RELIEF_BOOT_HIGH_0 = new PageExecutionType("BLOCK_RELIEF_BOOT_HIGH_0", 22, "block_relief_boot_high_0", scheduleType2, new ExecutionValueProvider() { // from class: com.ss.android.ugc.aweme.lego.experiment.ExecutionBlockReliefBootSchedulerHigh0

            @Group(isDefault = true, value = "默认值")
            public static final long DEFAULT = 0;
            public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1025));

            @Override // com.ss.android.ugc.aweme.lego.experiment.ExecutionValueProvider
            public ExecutionValue value() {
                return getValue();
            }

            private final ExecutionValue getValue() {
                return (ExecutionValue) value$delegate.getValue();
            }
        });
        BLOCK_RELIEF_BOOT_DEFAULT = new PageExecutionType("BLOCK_RELIEF_BOOT_DEFAULT", 23, "block_relief_boot_default", scheduleType, new ExecutionValueProvider() { // from class: com.ss.android.ugc.aweme.lego.experiment.ExecutionBlockReliefBootSchedulerDefault

            @Group(isDefault = true, value = "默认值")
            public static final long DEFAULT = 0;
            public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1024));

            @Override // com.ss.android.ugc.aweme.lego.experiment.ExecutionValueProvider
            public ExecutionValue value() {
                return getValue();
            }

            private final ExecutionValue getValue() {
                return (ExecutionValue) value$delegate.getValue();
            }
        });
        BLOCK_RELIEF_BOOT_LOW = new PageExecutionType("BLOCK_RELIEF_BOOT_LOW", 24, "block_relief_boot_low", scheduleType4, new ExecutionValueProvider() { // from class: com.ss.android.ugc.aweme.lego.experiment.ExecutionBlockReliefBootSchedulerLow

            @Group(isDefault = true, value = "默认值")
            public static final long DEFAULT = 0;
            public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1027));

            @Override // com.ss.android.ugc.aweme.lego.experiment.ExecutionValueProvider
            public ExecutionValue value() {
                return getValue();
            }

            private final ExecutionValue getValue() {
                return (ExecutionValue) value$delegate.getValue();
            }
        });
        PageExecutionType[] pageExecutionTypeArr$values = $values();
        $VALUES = pageExecutionTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(pageExecutionTypeArr$values);
    }

    public static PageExecutionType valueOf(String str) {
        return (PageExecutionType) Enum.valueOf(PageExecutionType.class, str);
    }

    public PageExecutionType(String str, int i, String str2, ScheduleType scheduleType, ExecutionValueProvider executionValueProvider) {
        this.scene = str2;
        this.scheduleType = scheduleType;
        this.valueProvider = executionValueProvider;
    }
}
