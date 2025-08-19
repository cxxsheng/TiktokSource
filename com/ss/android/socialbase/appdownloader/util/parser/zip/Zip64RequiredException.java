package com.ss.android.socialbase.appdownloader.util.parser.zip;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.zip.ZipException;

/* loaded from: classes49.dex */
public class Zip64RequiredException extends ZipException {
    public static final long serialVersionUID = 20110809;

    public Zip64RequiredException(String str) {
        super(str);
    }

    public static String getEntryTooBigMessage(ZipEntry zipEntry) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(zipEntry.getName());
        sb.append("'s size exceeds the limit of 4GByte.");
        return StringBuilderCache.release(sb);
    }
}
