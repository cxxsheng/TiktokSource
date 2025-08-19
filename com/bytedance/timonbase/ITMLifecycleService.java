package com.bytedance.timonbase;

import X.C1243510iM6;
import android.app.Application;
import com.bytedance.timonbase.utils.EnumUtils$Priority;
import com.bytedance.timonbase.utils.EnumUtils$WorkType;
import kotlin.jvm.functions.Function0;

/* loaded from: classes21.dex */
public interface ITMLifecycleService {
    String LIZ();

    void LJIIJJI(int i, String str, Function0<String> function0, Application application, C1243510iM6 c1243510iM6);

    EnumUtils$WorkType LJJ();

    void LJJIFFI();

    void LJJIJIIJIL();

    boolean enable();

    void onConfigUpdate();

    EnumUtils$Priority priority();
}
