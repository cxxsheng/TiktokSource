package com.bytedance.ies.android.rifle.xbridge.utils.features;

import X.C0JYF;
import X.C0KSG;
import X.C453270HjG;
import X.C524750KbG;
import X.C524760KbH;
import X.C524860KbR;
import X.C524900KbV;
import X.C524940KbZ;
import X.InterfaceC524770KbI;
import X.InterfaceC524990Kbe;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS132S0400000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class XTakeVideoFeature implements InterfaceC524990Kbe {
    public final WeakReference<Activity> LIZ;
    public final InterfaceC524770KbI LIZIZ;

    public final void LIZ(C524750KbG c524750KbG) {
        ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12(this, 19);
        Activity activity = this.LIZ.get();
        if (activity != null) {
            final ALambdaS132S0400000_12 aLambdaS132S0400000_12 = new ALambdaS132S0400000_12(activity, this, aLambdaS843S0100000_12, activity, 1);
            if (C524940KbZ.LIZ(activity)) {
                aLambdaS132S0400000_12.invoke();
                return;
            }
            C0KSG.LIZ.getClass();
            C0KSG.LIZJ(activity, new C0JYF() { // from class: X.0KbW
                @Override // X.C0JYF
                public final void onAllGranted() {
                    aLambdaS132S0400000_12.invoke();
                }

                @Override // X.C0JYF
                public final void LIZ(String[] strArr) {
                    this.LIZ.LIZIZ.onFailed(0, "Permission STORAGE rejected");
                }
            }, "android.permission.WRITE_EXTERNAL_STORAGE");
        }
    }

    public XTakeVideoFeature(WeakReference weakReference, C524860KbR c524860KbR) {
        this.LIZ = weakReference;
        this.LIZIZ = c524860KbR;
    }

    @Override // X.InterfaceC524990Kbe
    public final void onActivityResult(int i, int i2, Intent intent) {
        Uri data;
        if (i == 800) {
            if (i2 == 0) {
                this.LIZIZ.onFailed(0, "Failed to capture video");
                return;
            }
            Activity activity = this.LIZ.get();
            if (intent != null) {
                data = intent.getData();
            } else {
                data = null;
            }
            String filePath = C453270HjG.LIZ(activity, data);
            File file = new File(filePath);
            Intrinsics.checkExpressionValueIsNotNull(filePath, "filePath");
            List<C524900KbV> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C524900KbV(filePath, file.length(), UGCMonitor.TYPE_VIDEO, null));
            InterfaceC524770KbI interfaceC524770KbI = this.LIZIZ;
            C524760KbH c524760KbH = new C524760KbH();
            c524760KbH.LIZ = listListOf;
            interfaceC524770KbI.LIZ(c524760KbH);
        }
    }
}
