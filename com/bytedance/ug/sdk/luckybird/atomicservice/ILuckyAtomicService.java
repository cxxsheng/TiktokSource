package com.bytedance.ug.sdk.luckybird.atomicservice;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes13.dex */
public interface ILuckyAtomicService {
    ServiceName getName();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ServiceName {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ServiceName[] $VALUES;
        public static final ServiceName COMMON_STATUS;
        public static final ServiceName PAGE_SCENE;
        public static final ServiceName USER_STATE;
        public static final ServiceName VIDEO_PLAY;

        public static EnumEntries<ServiceName> getEntries() {
            return $ENTRIES;
        }

        public static ServiceName[] values() {
            return (ServiceName[]) $VALUES.clone();
        }

        static {
            ServiceName serviceName = new ServiceName("PAGE_SCENE", 0);
            PAGE_SCENE = serviceName;
            ServiceName serviceName2 = new ServiceName("USER_STATE", 1);
            USER_STATE = serviceName2;
            ServiceName serviceName3 = new ServiceName("VIDEO_PLAY", 2);
            VIDEO_PLAY = serviceName3;
            ServiceName serviceName4 = new ServiceName("COMMON_STATUS", 3);
            COMMON_STATUS = serviceName4;
            ServiceName[] serviceNameArr = {serviceName, serviceName2, serviceName3, serviceName4};
            $VALUES = serviceNameArr;
            $ENTRIES = EnumEntriesKt.enumEntries(serviceNameArr);
        }

        public static ServiceName valueOf(String str) {
            return (ServiceName) Enum.valueOf(ServiceName.class, str);
        }

        public ServiceName(String str, int i) {
        }
    }
}
