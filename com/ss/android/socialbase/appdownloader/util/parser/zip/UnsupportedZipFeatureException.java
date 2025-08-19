package com.ss.android.socialbase.appdownloader.util.parser.zip;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.zip.ZipException;

/* loaded from: classes49.dex */
public class UnsupportedZipFeatureException extends ZipException {
    public static final long serialVersionUID = 20161221;
    public final transient ZipEntry entry;
    public final Feature reason;

    public static class Feature implements Serializable {
        public final String name;
        public static final Feature ENCRYPTION = new Feature("encryption");
        public static final Feature METHOD = new Feature("compression method");
        public static final Feature DATA_DESCRIPTOR = new Feature("data descriptor");

        public String toString() {
            return this.name;
        }

        public Feature(String str) {
            this.name = str;
        }
    }

    public ZipEntry getEntry() {
        return this.entry;
    }

    public Feature getFeature() {
        return this.reason;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public UnsupportedZipFeatureException(Feature feature, ZipEntry zipEntry) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unsupported feature ");
        sb.append(feature);
        sb.append(" used in entry ");
        sb.append(zipEntry.getName());
        super(StringBuilderCache.release(sb));
        this.reason = feature;
        this.entry = zipEntry;
    }
}
