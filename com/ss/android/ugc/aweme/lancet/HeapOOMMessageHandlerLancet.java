package com.ss.android.ugc.aweme.lancet;

import X.C0HLC;
import X.C0HQ1;
import X.C445400HRv;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tailor.Tailor;
import com.monitor.cloudmessage.CloudMessageManager;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import me.ele.lancet.base.Origin;

/* loaded from: classes3.dex */
public class HeapOOMMessageHandlerLancet {
    public boolean handleMessage(C445400HRv c445400HRv) throws IOException {
        String absolutePath = C0HLC.LIZ().getAbsolutePath();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(absolutePath);
        sb.append("/");
        sb.append("dump.xzip");
        CloudMessageManager.LJIIZILJ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(absolutePath);
        String str = "/.dump.hprof";
        sb2.append("/.dump.hprof");
        String strRelease = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(absolutePath);
        sb3.append("/.mini.hprof");
        String strRelease2 = StringBuilderCache.release(sb3);
        if (new File(strRelease).exists() && Tailor.isHprofValid(strRelease)) {
            Tailor.tailorHprof(strRelease, strRelease2);
        }
        File file = new File(strRelease2);
        if (file.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(strRelease));
        }
        ArrayList arrayList = new ArrayList(3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(absolutePath);
        if (file.exists()) {
            str = "/.mini.hprof";
        }
        sb4.append(str);
        arrayList.add(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(absolutePath);
        sb5.append("/.maps");
        arrayList.add(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(absolutePath);
        sb6.append("/.fds");
        arrayList.add(StringBuilderCache.release(sb6));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(absolutePath);
        sb7.append("/.threads");
        arrayList.add(StringBuilderCache.release(sb7));
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(absolutePath);
        sb8.append("/");
        sb8.append("dump.xzip");
        C0HQ1.LIZLLL(StringBuilderCache.release(sb8), arrayList);
        return ((Boolean) Origin.call()).booleanValue();
    }
}
