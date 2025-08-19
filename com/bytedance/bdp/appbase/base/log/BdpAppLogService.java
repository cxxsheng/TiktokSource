package com.bytedance.bdp.appbase.base.log;

import com.bytedance.bdp.bdpbase.service.IBdpService;
import java.util.List;

/* loaded from: classes35.dex */
public interface BdpAppLogService extends IBdpService {
    void d(String str, Object... objArr);

    void e(String str, Object... objArr);

    void flush();

    List<String> getBdpLoggerFiles(long j);

    void i(String str, Object... objArr);

    boolean isLocalTest();

    void logOrThrow(String str, Object... objArr);

    void logOrToast(String str, Object... objArr);

    void printStacktrace(Throwable th);

    void updateBdpLogEnabled(boolean z);

    void w(String str, Object... objArr);
}
