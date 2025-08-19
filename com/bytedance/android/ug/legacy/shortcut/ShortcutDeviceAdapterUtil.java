package com.bytedance.android.ug.legacy.shortcut;

import X.C0H3A;
import X.C0H6U;
import X.C0H6V;
import X.C440360H8l;
import Y.AConsumerS98S0100000_10;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.android.ug.legacy.shortcut.ShortcutDeviceAdapterUtil;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.agilelogger.ALog;
import io.reactivex.disposables.Disposable;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS894S0100000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes3.dex */
public final class ShortcutDeviceAdapterUtil {
    public static Disposable LIZ;
    public static volatile boolean LIZIZ;

    public static boolean LIZIZ() throws IOException {
        C0H6V c0h6vLIZIZ = C440360H8l.LIZIZ();
        String str = C0H6U.LIZ;
        if (!Intrinsics.areEqual(c0h6vLIZIZ.LIZ, "funtouch") && !Intrinsics.areEqual(c0h6vLIZIZ.LIZ, "origin_os")) {
            Intrinsics.checkNotNull(str);
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "vivo", false, 2, (Object) null)) {
                ALog.i("ShortcutDeviceAdapterUt", "is vivo deviceName, not show toast");
                return true;
            }
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "honor", false, 2, (Object) null)) {
                ALog.i("ShortcutDeviceAdapterUt", "is honor, not show toast");
                return true;
            }
            if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "huawei", false, 2, (Object) null)) {
                return false;
            }
            ALog.i("ShortcutDeviceAdapterUt", "is huawei, not show toast");
            return true;
        }
        ALog.i("ShortcutDeviceAdapterUt", "is vivo, not show toast");
        return true;
    }

    public static void LIZ(Function0 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C0H3A.LIZ.getClass();
        if (C0H3A.LIZJ()) {
            LIZ = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS98S0100000_10((Function1) new ALambdaS894S0100000_10(callback, (Function0<Unit>) 10), 3));
            Task.delay(6000L).continueWith(new Continuation() { // from class: X.0HEs
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    Disposable disposable;
                    if (!ShortcutDeviceAdapterUtil.LIZIZ && (disposable = ShortcutDeviceAdapterUtil.LIZ) != null) {
                        disposable.dispose();
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
