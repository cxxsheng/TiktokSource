package com.bytedance.android.xr.business.model;

import X.InterfaceC1815780xF7;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.impl.settings.XrCallingTaskSettings;
import com.bytedance.android.xrsdk.api.model.XrFlowerTaskParam;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FlowerTaskModel {
    public FlowerTaskModel$initCountDownTimer$1 LIZ;
    public XrFlowerTaskParam LIZIZ;
    public boolean LIZJ = true;
    public boolean LIZLLL;
    public String LJ;
    public boolean LJFF;
    public boolean LJI;
    public InterfaceC1815780xF7 LJII;
    public CountDownTaskStatus LJIIIIZZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class XrTaskType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ XrTaskType[] $VALUES;
        public static final XrTaskType LIVESHOW;
        public static final XrTaskType NATIONAL;
        public static final XrTaskType QIXI;
        public static final XrTaskType SUMMER;
        public final int value;

        public static EnumEntries<XrTaskType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static XrTaskType[] values() {
            return (XrTaskType[]) $VALUES.clone();
        }

        static {
            XrTaskType xrTaskType = new XrTaskType("SUMMER", 0, 0);
            SUMMER = xrTaskType;
            XrTaskType xrTaskType2 = new XrTaskType("QIXI", 1, 100);
            QIXI = xrTaskType2;
            XrTaskType xrTaskType3 = new XrTaskType("LIVESHOW", 2, 101);
            LIVESHOW = xrTaskType3;
            XrTaskType xrTaskType4 = new XrTaskType("NATIONAL", 3, 102);
            NATIONAL = xrTaskType4;
            XrTaskType[] xrTaskTypeArr = {xrTaskType, xrTaskType2, xrTaskType3, xrTaskType4};
            $VALUES = xrTaskTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(xrTaskTypeArr);
        }

        public static XrTaskType valueOf(String str) {
            return (XrTaskType) Enum.valueOf(XrTaskType.class, str);
        }

        public XrTaskType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class CountDownTaskStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CountDownTaskStatus[] $VALUES;
        public static final CountDownTaskStatus COUNTING;
        public static final CountDownTaskStatus FINISH;
        public static final CountDownTaskStatus IDLE;

        public static EnumEntries<CountDownTaskStatus> getEntries() {
            return $ENTRIES;
        }

        public static CountDownTaskStatus[] values() {
            return (CountDownTaskStatus[]) $VALUES.clone();
        }

        static {
            CountDownTaskStatus countDownTaskStatus = new CountDownTaskStatus("IDLE", 0);
            IDLE = countDownTaskStatus;
            CountDownTaskStatus countDownTaskStatus2 = new CountDownTaskStatus("COUNTING", 1);
            COUNTING = countDownTaskStatus2;
            CountDownTaskStatus countDownTaskStatus3 = new CountDownTaskStatus("FINISH", 2);
            FINISH = countDownTaskStatus3;
            CountDownTaskStatus[] countDownTaskStatusArr = {countDownTaskStatus, countDownTaskStatus2, countDownTaskStatus3};
            $VALUES = countDownTaskStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(countDownTaskStatusArr);
        }

        public static CountDownTaskStatus valueOf(String str) {
            return (CountDownTaskStatus) Enum.valueOf(CountDownTaskStatus.class, str);
        }

        public CountDownTaskStatus(String str, int i) {
        }
    }

    public FlowerTaskModel() {
        Integer numLIZ = XrCallingTaskSettings.LIZ();
        if (numLIZ != null) {
            numLIZ.intValue();
        }
        this.LJIIIIZZ = CountDownTaskStatus.IDLE;
    }

    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(XrUserManager.LIZJ());
        sb.append("FLOWER_TASK");
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 0);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        return kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
    }

    public final boolean LIZIZ() {
        XrFlowerTaskParam xrFlowerTaskParam = this.LIZIZ;
        if (xrFlowerTaskParam == null) {
            return false;
        }
        Integer taskType = xrFlowerTaskParam.getTaskType();
        int value = XrTaskType.QIXI.getValue();
        if (taskType == null || taskType.intValue() != value) {
            return false;
        }
        return true;
    }

    public final boolean LIZJ() {
        XrFlowerTaskParam xrFlowerTaskParam = this.LIZIZ;
        if (xrFlowerTaskParam == null) {
            return false;
        }
        Integer taskType = xrFlowerTaskParam.getTaskType();
        int value = XrTaskType.SUMMER.getValue();
        if (taskType == null || taskType.intValue() != value) {
            return false;
        }
        return true;
    }

    public final boolean LJ() {
        if (LIZJ() && Intrinsics.areEqual(this.LJ, UGCMonitor.TYPE_VIDEO)) {
            return true;
        }
        return false;
    }

    public final boolean LIZLLL() {
        XrFlowerTaskParam xrFlowerTaskParam = this.LIZIZ;
        if (xrFlowerTaskParam != null) {
            Integer taskType = xrFlowerTaskParam.getTaskType();
            int value = XrTaskType.LIVESHOW.getValue();
            if (taskType != null && taskType.intValue() == value) {
                return true;
            }
        }
        XrFlowerTaskParam xrFlowerTaskParam2 = this.LIZIZ;
        if (xrFlowerTaskParam2 != null) {
            Integer taskType2 = xrFlowerTaskParam2.getTaskType();
            int value2 = XrTaskType.NATIONAL.getValue();
            if (taskType2 != null && taskType2.intValue() == value2) {
                return true;
            }
            return false;
        }
        return false;
    }
}
