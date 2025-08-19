package com.bytedance.common.component;

import O.O;
import X.C02ZK;
import X.C0HW7;
import X.C0HYQ;
import X.C0HZA;
import android.app.Application;
import android.app.Instrumentation;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.HashMap;

/* loaded from: classes3.dex */
public class CommonInstrumentation extends Instrumentation {
    public final String TAG = "BaseInstrumentation";
    public Bundle mArguments;

    @Override // android.app.Instrumentation
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mArguments = bundle;
    }

    private void cleanInstrumentationForSafety(Instrumentation instrumentation) {
        cleanOneField("mWatcher", instrumentation);
        cleanOneField("mUiAutomationConnection", instrumentation);
    }

    @Override // android.app.Instrumentation
    public void callApplicationOnCreate(Application application) {
        C0HW7 c0hw7;
        super.callApplicationOnCreate(application);
        Bundle bundle = this.mArguments;
        if (bundle == null) {
            C0HZA.LJ("BaseInstrumentation", "arguments is null");
            return;
        }
        String string = bundle.getString("instrumentation_type");
        if (!TextUtils.isEmpty(string) && (c0hw7 = (C0HW7) ((HashMap) C0HYQ.LIZ().LIZ).get(string)) != null) {
            c0hw7.LJ(getContext(), this.mArguments);
        }
    }

    private void cleanOneField(String str, Instrumentation instrumentation) {
        try {
            Field fieldLJI = C02ZK.LJI(Instrumentation.class, str);
            fieldLJI.setAccessible(true);
            if (fieldLJI.get(instrumentation) != null) {
                C0HZA.LJ("BaseInstrumentation", O.C("Field ", str, " was set, do clean!"));
                fieldLJI.set(this, null);
            }
            C0HZA.LJI("BaseInstrumentation", O.C("Clean field=", str));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.com3.CommonInstrumentation", "cleanOneField", "java/lang/Throwable", ProfileManager.VERSION);
            C0HZA.LJFF("BaseInstrumentation", O.C("Failed to get object of ", str), th);
        }
    }

    @Override // android.app.Instrumentation
    public Application newApplication(ClassLoader classLoader, String str, Context context) {
        cleanInstrumentationForSafety(this);
        return super.newApplication(classLoader, str, context);
    }
}
