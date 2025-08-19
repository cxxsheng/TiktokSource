package com.bytedance.ies.xbridge.secure.permission.idl_bridge;

import X.AbstractC1494000os7;
import X.C1518070pUw;
import X.InterfaceC1517880pUd;
import android.content.Context;
import androidx.core.app.NotificationManagerCompat;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;

/* loaded from: classes26.dex */
public final class XRequestPermissionMethod extends AbstractC1494000os7 {
    public CompletionBlock<InterfaceC1517880pUd> d;
    public Lifecycle.Event e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 220));

    public enum Permission {
        CAMERA(CollectionsKt__CollectionsJVMKt.listOf("android.permission.CAMERA")),
        MICROPHONE(CollectionsKt__CollectionsJVMKt.listOf("android.permission.RECORD_AUDIO")),
        PHOTOALBUM(CollectionsKt__CollectionsKt.emptyList()),
        VIBRATE(CollectionsKt__CollectionsJVMKt.listOf("android.permission.VIBRATE")),
        READ_CALENDAR(CollectionsKt__CollectionsJVMKt.listOf("android.permission.READ_CALENDAR")),
        WRITE_CALENDAR(CollectionsKt__CollectionsJVMKt.listOf("android.permission.WRITE_CALENDAR")),
        CALENDAR(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.WRITE_CALENDAR", "android.permission.READ_CALENDAR"})),
        NOTIFICATION(CollectionsKt__CollectionsJVMKt.listOf("")),
        LOCATION(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"})),
        UNKNOWN(CollectionsKt__CollectionsJVMKt.listOf(null));

        public static final C1518070pUw Companion = new Object() { // from class: X.0pUw
        };
        public final List<String> permission;

        public final List<String> getPermission() {
            return this.permission;
        }

        Permission(List list) {
            this.permission = list;
        }
    }

    public final String LIZJ(Context context) {
        if (context == null) {
            return "undetermined";
        }
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xb.sec10.per.idl2.xre16", "chnot2pe", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (!NotificationManagerCompat.from(context).areNotificationsEnabled()) {
            return "undetermined";
        }
        return "permitted";
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0117  */
    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel r18, final com.bytedance.ies.xbridge.model.idl.CompletionBlock r19, com.bytedance.ies.xbridge.XBridgePlatformType r20) {
        /*
            Method dump skipped, instructions count: 570
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xbridge.secure.permission.idl_bridge.XRequestPermissionMethod.handle(com.bytedance.ies.xbridge.model.idl.XBaseParamModel, com.bytedance.ies.xbridge.model.idl.CompletionBlock, com.bytedance.ies.xbridge.XBridgePlatformType):void");
    }
}
