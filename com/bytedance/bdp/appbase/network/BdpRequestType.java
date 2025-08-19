package com.bytedance.bdp.appbase.network;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes4.dex */
public enum BdpRequestType {
    OK("okhttp"),
    HOST("host"),
    PURETTNET("purettnet");

    public static final Companion Companion = new Companion();
    public final String value;

    @JvmStatic
    public static final BdpRequestType from(String str) {
        return Companion.from(str);
    }

    public final String getValue() {
        return this.value;
    }

    public static final class Companion {
        @JvmStatic
        public final BdpRequestType from(String requestType) {
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            if (StringsKt__StringsJVMKt.equals(requestType, "purettnet", true)) {
                return BdpRequestType.PURETTNET;
            }
            if (!StringsKt__StringsJVMKt.equals(requestType, "ttnet", true) && !StringsKt__StringsJVMKt.equals(requestType, "host", true)) {
                return BdpRequestType.OK;
            }
            return BdpRequestType.HOST;
        }
    }

    BdpRequestType(String str) {
        this.value = str;
    }
}
