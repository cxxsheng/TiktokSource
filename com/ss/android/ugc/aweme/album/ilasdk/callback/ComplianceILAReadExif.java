package com.ss.android.ugc.aweme.album.ilasdk.callback;

import X.C0TRM;
import X.C1776240wDL;
import X.C2268221DjV;
import android.os.Build;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.ilasdk.jni.Asset;
import com.bytedance.ilasdk.jni.PermissionState;
import com.bytedance.ilasdk.jni.ReadAssetLatLngDelegate;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS498S0200000_25;
import kotlin.jvm.internal.Ref;

/* loaded from: classes30.dex */
public final class ComplianceILAReadExif extends ReadAssetLatLngDelegate {
    public static final ComplianceILAReadExif LIZ = new ComplianceILAReadExif();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(94));
    public static final AtomicBoolean LIZJ = new AtomicBoolean();

    @Override // com.bytedance.ilasdk.jni.ReadAssetLatLngDelegate
    public final int UpdateLatLng(PermissionState permissionState, Asset asset) {
        boolean zPush = SceneContextTracker.push(this, "UpdateLatLng", "business");
        try {
            return LIZ(permissionState, asset);
        } finally {
            SceneContextTracker.pop(zPush);
        }
    }

    public static int LIZ(PermissionState permissionState, Asset asset) {
        if (!ProcessLifecycleOwner.Companion.get().getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            return 2;
        }
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON() && !ComplianceServiceProvider.businessService().isGuestMode()) {
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = true;
            Ref.IntRef intRef = new Ref.IntRef();
            if (!C0TRM.LJII()) {
                C1776240wDL.LIZJ.LIZLLL("updateLatLng");
                booleanRef.element = false;
                intRef.element |= 1;
            }
            AtomicBoolean atomicBoolean = LIZJ;
            if (!atomicBoolean.get()) {
                atomicBoolean.set(true);
                if (Build.VERSION.SDK_INT >= 29 && ContextCompat.checkSelfPermission(C2268221DjV.LIZIZ(), "android.permission.ACCESS_MEDIA_LOCATION") != 0) {
                    booleanRef.element = false;
                    intRef.element |= 2;
                }
                CreativeMonitorExperiment.LJII("event_ila_read_exif_check", new ALambdaS498S0200000_25(booleanRef, intRef, 11));
                C1776240wDL c1776240wDL = C1776240wDL.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkPermission hasPermission:");
                sb.append(booleanRef.element);
                sb.append(" code:");
                sb.append(intRef.element);
                c1776240wDL.LJIIJJI("updateLatLng", StringBuilderCache.release(sb));
            }
            if (!booleanRef.element) {
                return 2;
            }
            return ((ReadAssetLatLngDelegate) LIZIZ.getValue()).UpdateLatLng(permissionState, asset);
        }
        C1776240wDL c1776240wDL2 = C1776240wDL.LIZJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("teenMode:");
        sb2.append(ComplianceServiceProvider.teenModeService().isTeenModeON());
        sb2.append(" guestMode:");
        sb2.append(ComplianceServiceProvider.businessService().isGuestMode());
        sb2.append('!');
        StringBuilderCache.release(sb2);
        c1776240wDL2.LIZLLL("updateLatLng");
        return 2;
    }
}
