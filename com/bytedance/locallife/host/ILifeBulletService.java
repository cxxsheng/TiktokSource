package com.bytedance.locallife.host;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.ies.bullet.base.InitializeConfig;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes26.dex */
public interface ILifeBulletService {
    String getBid();

    InitializeConfig getBulletConfig(Application application, String str);

    Map<String, String> getBulletGlobalProps();

    void initialize(Function0<Unit> function0);

    void initializeCrossPlatform();

    void open(Context context, String str, Bundle bundle, Function0<Unit> function0);
}
