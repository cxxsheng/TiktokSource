package com.xiaomi.exif;

import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes41.dex */
public abstract class a {
    public static final /* synthetic */ int a = 0;

    static {
        "Exif\u0000\u0000".getBytes(Charset.forName("US-ASCII"));
        new ConcurrentHashMap(4);
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.ENGLISH);
        DateTimeFormatter.ofPattern("SSS");
    }
}
