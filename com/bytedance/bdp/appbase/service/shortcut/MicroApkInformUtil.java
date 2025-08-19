package com.bytedance.bdp.appbase.service.shortcut;

import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes30.dex */
public class MicroApkInformUtil {
    public static final AtomicInteger LIZ = new AtomicInteger(0);

    public interface PangolinAdResultListener {
        void callback(int i, String str, boolean z, boolean z2);
    }
}
