package com.bytedance.bdp.serviceapi.defaults.event;

/* loaded from: classes4.dex */
public abstract class BdpRouteType {
    public final String name;

    public String toString() {
        return this.name;
    }

    public static final class ColdBoot extends BdpRouteType {
        public static final ColdBoot INSTANCE = new ColdBoot();

        public ColdBoot() {
            super("coldBoot");
        }
    }

    public static final class WarmBoot extends BdpRouteType {
        public static final WarmBoot INSTANCE = new WarmBoot();

        public WarmBoot() {
            super("warmBoot");
        }
    }

    public BdpRouteType(String str) {
        this.name = str;
    }
}
