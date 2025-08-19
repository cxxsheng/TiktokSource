package com.bytedance.bdp.bdpbase.event;

/* loaded from: classes43.dex */
public abstract class PreloadItemType {
    public final String LIZ;

    public static final class EVENT extends PreloadItemType {
        public static final EVENT INSTANCE = new EVENT();

        public EVENT() {
            super("event");
        }
    }

    public static final class RESOURCE extends PreloadItemType {
        public static final RESOURCE INSTANCE = new RESOURCE();

        public RESOURCE() {
            super("resource");
        }
    }

    public PreloadItemType(String str) {
        this.LIZ = str;
    }
}
