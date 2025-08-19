package com.bytedance.bdp.serviceapi.defaults.log;

import com.bytedance.bdp.bdpbase.service.IBdpService;
import java.util.List;

/* loaded from: classes30.dex */
public interface BdpLogService extends IBdpService {
    void d(String str, String str2);

    void e(String str, String str2);

    void flush();

    List<String> getALogFiles(long j);

    long getALogSimpleWriteFuncAddr();

    void i(String str, String str2);

    void isEnabled(boolean z);

    void w(String str, String str2);

    void writeAsyncLog(int i, String str, String str2, long j, long j2);
}
