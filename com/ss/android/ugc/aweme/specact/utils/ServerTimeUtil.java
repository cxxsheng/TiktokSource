package com.ss.android.ugc.aweme.specact.utils;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes19.dex */
public final class ServerTimeUtil {
    public static final ServerTimeUtil LIZ = new ServerTimeUtil();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((ServerTimeUtil$useLocalTime$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.specact.utils.ServerTimeUtil$useLocalTime$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.FALSE;
        }
    });

    public static long LIZ() {
        TimeManager timeManager = TimeManager.INSTANCE;
        timeManager.LIZ(AppContextManager.INSTANCE.getApplicationContext());
        return timeManager.getCurrentTime() / 1000;
    }
}
