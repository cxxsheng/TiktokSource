package com.bytedance.libcore.datastore;

/* loaded from: classes21.dex */
public enum PerfInfoType {
    TypeFps(1),
    TypeFpsDrop(2),
    TypeCpu(3),
    TypeMemory(4),
    TypePower(5),
    TypePlayerBlock(6),
    TypeEvilMethod(7),
    TypeCrash(8),
    TypeInputBlock(9),
    TypeEvilMethodV2(10),
    TypeBigJank(11),
    TypeCpuException(12),
    TypeSlowLaunch(13),
    TypeHighFever(14),
    TypeBackgroundTask(15),
    TypeBlockGc(16),
    TypeBinder(17),
    TypeLock(18),
    TypeIo(19),
    TypeRunnable(20),
    TypeLaunchTask(21),
    TypeLogInfo(22),
    TypeHighFreqRefresh(23),
    TypeJsonInfo(24);

    public final int value;

    public final int getValue() {
        return this.value;
    }

    PerfInfoType(int i) {
        this.value = i;
    }
}
