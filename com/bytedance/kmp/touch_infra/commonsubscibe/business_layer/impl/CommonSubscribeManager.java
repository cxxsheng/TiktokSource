package com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.impl;

import X.C0F5O;
import X.C0F81;
import X.C0FTJ;
import X.C0FTL;
import X.C2219741BnV;
import X.C384790Ew6;
import X.C808090VgC;
import X.C971180bGr;
import com.bytedance.kmp.basic_ability.service.IKmpGuestModeArktsService;
import com.bytedance.kmp.basic_ability.service.IKmpTeenModeArktsService;
import com.bytedance.kmp.touch_infra.commonsubscibe.business_layer.api.ICommonSubscribePlatformService;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes54.dex */
public final class CommonSubscribeManager {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ServiceEnableReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ServiceEnableReason[] $VALUES;
        public static final ServiceEnableReason ENABLE;
        public static final ServiceEnableReason GUEST_MODE;
        public static final ServiceEnableReason MISS_EXP;
        public static final ServiceEnableReason NOT_LOGIN;
        public static final ServiceEnableReason TEEN_MODE;
        public final String msg;
        public final int value;

        public static EnumEntries<ServiceEnableReason> getEntries() {
            return $ENTRIES;
        }

        public final String getMsg() {
            return this.msg;
        }

        public final int getValue() {
            return this.value;
        }

        public static ServiceEnableReason[] values() {
            return (ServiceEnableReason[]) $VALUES.clone();
        }

        static {
            ServiceEnableReason serviceEnableReason = new ServiceEnableReason("ENABLE", 0, 0, "");
            ENABLE = serviceEnableReason;
            ServiceEnableReason serviceEnableReason2 = new ServiceEnableReason("MISS_EXP", 1, 1, "没有命中通用订阅实验");
            MISS_EXP = serviceEnableReason2;
            ServiceEnableReason serviceEnableReason3 = new ServiceEnableReason("TEEN_MODE", 2, 2, "处于未成年人模式");
            TEEN_MODE = serviceEnableReason3;
            ServiceEnableReason serviceEnableReason4 = new ServiceEnableReason("GUEST_MODE", 3, 3, "处于基本模式");
            GUEST_MODE = serviceEnableReason4;
            ServiceEnableReason serviceEnableReason5 = new ServiceEnableReason("NOT_LOGIN", 4, 4, "处于未登录态");
            NOT_LOGIN = serviceEnableReason5;
            ServiceEnableReason[] serviceEnableReasonArr = {serviceEnableReason, serviceEnableReason2, serviceEnableReason3, serviceEnableReason4, serviceEnableReason5};
            $VALUES = serviceEnableReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(serviceEnableReasonArr);
        }

        public static ServiceEnableReason valueOf(String str) {
            return (ServiceEnableReason) Enum.valueOf(ServiceEnableReason.class, str);
        }

        public ServiceEnableReason(String str, int i, int i2, String str2) {
            this.value = i2;
            this.msg = str2;
        }
    }

    public static String LIZLLL() {
        ICommonSubscribePlatformService iCommonSubscribePlatformService = (ICommonSubscribePlatformService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ICommonSubscribePlatformService.class));
        if (iCommonSubscribePlatformService != null) {
            iCommonSubscribePlatformService.LJJIIJ();
            return iCommonSubscribePlatformService.LJIJI();
        }
        Integer numValueOf = Integer.valueOf(12);
        return C2219741BnV.LIZIZ(C0F5O.LIZIZ, new C0FTL("75vp", "92vp", new C0FTJ(numValueOf, numValueOf, numValueOf, numValueOf), "#393B44", true, 2, null, null, 31000));
    }

    public static void LIZJ(String str) {
        if (str != null) {
            ICommonSubscribePlatformService iCommonSubscribePlatformService = (ICommonSubscribePlatformService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(ICommonSubscribePlatformService.class));
            if (iCommonSubscribePlatformService != null) {
                iCommonSubscribePlatformService.LJJIIJ();
                iCommonSubscribePlatformService.LJJJJLI(str);
            } else {
                C2219741BnV.LIZ(str);
            }
        }
    }

    public static boolean LIZIZ(boolean z) {
        ServiceEnableReason serviceEnableReasonLIZ = LIZ(z);
        CoroutineScope coroutineScope = C0F81.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable service reason: ");
        sb.append(serviceEnableReasonLIZ.name());
        C0F81.LIZIZ(StringBuilderCache.release(sb), false);
        if (serviceEnableReasonLIZ != ServiceEnableReason.ENABLE) {
            return false;
        }
        return true;
    }

    public static ServiceEnableReason LIZ(boolean z) {
        if (((Boolean) C384790Ew6.LIZ.getValue()).booleanValue()) {
            IKmpTeenModeArktsService iKmpTeenModeArktsService = (IKmpTeenModeArktsService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(IKmpTeenModeArktsService.class));
            if (iKmpTeenModeArktsService != null && iKmpTeenModeArktsService.isTeenMode()) {
                return ServiceEnableReason.TEEN_MODE;
            }
            IKmpGuestModeArktsService iKmpGuestModeArktsService = (IKmpGuestModeArktsService) C808090VgC.LIZ(Reflection.getOrCreateKotlinClass(IKmpGuestModeArktsService.class));
            if (iKmpGuestModeArktsService != null && iKmpGuestModeArktsService.isGuestMode()) {
                return ServiceEnableReason.GUEST_MODE;
            }
            if (z && !C971180bGr.LIZIZ.hasLogin()) {
                return ServiceEnableReason.NOT_LOGIN;
            }
            return ServiceEnableReason.ENABLE;
        }
        return ServiceEnableReason.MISS_EXP;
    }
}
