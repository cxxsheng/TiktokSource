package com.ss.android.ugc.aweme.feed.multi_device_resume.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@ABKey("multi_device_resume_new")
/* loaded from: classes.dex */
public final class MultiDeviceResumeNewExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MultiDeviceResumeNewExperiment$config$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeNewExperiment$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "multi_device_resume_new", 31744, "{\"enable\": false,\"position\": \"cast\",\"enablePush\": false}");
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MultiDeviceResumeNewExperiment$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeNewExperiment$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean zOptBoolean = false;
            try {
                Object value = MultiDeviceResumeNewExperiment.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                zOptBoolean = new JSONObject((String) value).optBoolean("enable", false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mul7.ab.MultiDeviceResumeNewExperiment$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((MultiDeviceResumeNewExperiment$enablePhone$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeNewExperiment$enablePhone$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z;
            if (MultiDeviceResumeNewExperiment.LIZIZ() && !IPadCommonServiceDelegate.INSTANCE.isPad()) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((MultiDeviceResumeNewExperiment$enablePad$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeNewExperiment$enablePad$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z;
            if (MultiDeviceResumeNewExperiment.LIZIZ() && IPadCommonServiceDelegate.INSTANCE.isPad()) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy((MultiDeviceResumeNewExperiment$position$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeNewExperiment$position$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            try {
                Object value = MultiDeviceResumeNewExperiment.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                return new JSONObject((String) value).optString("position", "cast");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mul7.ab.MultiDeviceResumeNewExperiment$position$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                return "";
            }
        }
    });
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy((MultiDeviceResumeNewExperiment$canPush$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.multi_device_resume.ab.MultiDeviceResumeNewExperiment$canPush$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean zOptBoolean = false;
            try {
                Object value = MultiDeviceResumeNewExperiment.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                zOptBoolean = new JSONObject((String) value).optBoolean("enablePush", false);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mul7.ab.MultiDeviceResumeNewExperiment$canPush$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(zOptBoolean);
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LJFF.getValue()).booleanValue();
    }

    public static boolean LIZIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    public static boolean LIZJ() {
        return ((Boolean) LIZLLL.getValue()).booleanValue();
    }

    public static boolean LIZLLL() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }
}
