package com.ss.android.ugc.aweme.sandbox_api;

import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes35.dex */
public interface IOpenPlatformDevelopModeService {
    boolean exitDevelopMode(String str, String str2, boolean z);

    List<String> getBindDevelopAppListCache();

    void getLatestBindDevelopAppList(Function1<? super List<String>, Unit> function1, Function2<? super Integer, ? super String, Unit> function2);

    Interceptor getSandboxInterceptor();

    boolean hasDevelopModeFileMark();

    boolean isDebugBindMiniApp(String str);

    boolean isDebugMpInDevelopMode(String str);

    boolean isDevelopMode();

    boolean isDevelopModeBindUser();

    boolean isSandboxBindMiniApp(String str);

    boolean isSandboxMpInDevelopMode(String str);

    boolean shouldDevelopModeEntranceVisible();

    void tryInitDevelopMode(List<String> list);
}
