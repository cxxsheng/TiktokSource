package com.bytedance.sdk.xbridge.cn.permission.idl_bridge;

import X.AbstractC1500480p2Z;
import X.C1518010pUq;
import X.C1518080pUx;
import X.InterfaceC1517920pUh;
import android.content.Context;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class XRequestPermissionMethod extends AbstractC1500480p2Z {
    public CompletionBlock<InterfaceC1517920pUh> d;
    public Lifecycle.Event e;

    public enum Permission {
        CAMERA(CollectionsKt__CollectionsJVMKt.listOf("android.permission.CAMERA")),
        MICROPHONE(CollectionsKt__CollectionsJVMKt.listOf("android.permission.RECORD_AUDIO")),
        PHOTOALBUM(CollectionsKt__CollectionsKt.emptyList()),
        VIBRATE(CollectionsKt__CollectionsJVMKt.listOf("android.permission.VIBRATE")),
        READ_CALENDAR(CollectionsKt__CollectionsJVMKt.listOf("android.permission.READ_CALENDAR")),
        WRITE_CALENDAR(CollectionsKt__CollectionsJVMKt.listOf("android.permission.WRITE_CALENDAR")),
        CALENDAR(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.WRITE_CALENDAR", "android.permission.READ_CALENDAR"})),
        NOTIFICATION(CollectionsKt__CollectionsJVMKt.listOf("")),
        LOCATION(C1518080pUx.LIZ()),
        FINE_LOCATION(C1518080pUx.LIZ()),
        CONTACTS(CollectionsKt__CollectionsJVMKt.listOf("android.permission.READ_CONTACTS")),
        UNKNOWN(CollectionsKt__CollectionsJVMKt.listOf(null));

        public static final C1518010pUq Companion = new Object() { // from class: X.0pUq
        };
        public final List<String> permission;

        public final List<String> getPermission() {
            return this.permission;
        }

        Permission(List list) {
            this.permission = list;
        }
    }

    public static String LIZIZ(Context context) {
        if (C1518080pUx.LJII(context)) {
            return "fine";
        }
        Intrinsics.checkNotNullParameter(context, "context");
        if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_COARSE_LOCATION") != -1) {
            return "coarse";
        }
        return "failed";
    }

    public final String LIZ(Context context) {
        if (context == null) {
            return "undetermined";
        }
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.per.idl2.xre16", "chnot2pe", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (!NotificationManagerCompat.from(context).areNotificationsEnabled()) {
            return "undetermined";
        }
        return "permitted";
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0193 A[REMOVE] */
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r21, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r22, final com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r23) {
        /*
            Method dump skipped, instructions count: 786
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.xbridge.cn.permission.idl_bridge.XRequestPermissionMethod.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
    }
}
