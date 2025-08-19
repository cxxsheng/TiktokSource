package com.bytedance.ies.ezpermission.core.permissions;

import X.AbstractC19860612gT;
import X.C19860812gV;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import androidx.core.app.NotificationManagerCompat;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class PermissionTransformer {
    public static final List<AbstractC19860612gT> LIZ;
    public static final List<C19860812gV> LIZIZ;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new AbstractC19860612gT() { // from class: X.0HpS
            @Override // X.AbstractC19860612gT
            public final void LJFF() {
            }

            @Override // X.C19860812gV, X.C1I27
            public final boolean LIZLLL(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                if (Build.VERSION.SDK_INT < 26) {
                    return true;
                }
                return context.getPackageManager().canRequestPackageInstalls();
            }

            @Override // X.AbstractC19860612gT
            public final Intent LJ(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("package:");
                sb.append(activity.getPackageName());
                intent.setData(Uri.parse(StringBuilderCache.release(sb)));
                return intent;
            }
        });
        arrayList.add(new AbstractC19860612gT() { // from class: X.11e8
            @Override // X.AbstractC19860612gT
            public final void LJFF() {
            }

            @Override // X.C19860812gV, X.C1I27
            public final boolean LIZLLL(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return Settings.canDrawOverlays(context);
            }

            @Override // X.AbstractC19860612gT
            public final Intent LJ(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("package:");
                sb.append(activity.getPackageName());
                intent.setData(Uri.parse(StringBuilderCache.release(sb)));
                return intent;
            }
        });
        arrayList.add(new AbstractC19860612gT() { // from class: X.11e9
            @Override // X.AbstractC19860612gT
            public final void LJFF() {
            }

            @Override // X.C19860812gV, X.C1I27
            public final boolean LIZLLL(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return Settings.System.canWrite(context);
            }

            @Override // X.AbstractC19860612gT
            public final Intent LJ(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("package:");
                sb.append(activity.getPackageName());
                intent.setData(Uri.parse(StringBuilderCache.release(sb)));
                return intent;
            }
        });
        arrayList.add(new AbstractC19860612gT() { // from class: X.0HpT
            @Override // X.AbstractC19860612gT
            public final void LJFF() {
            }

            @Override // X.C19860812gV, X.C1I27
            public final boolean LIZLLL(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return NotificationManagerCompat.from(context).areNotificationsEnabled();
            }

            @Override // X.AbstractC19860612gT
            public final Intent LJ(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (Build.VERSION.SDK_INT >= 26) {
                    Intent intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
                    intent.putExtra("android.provider.extra.APP_PACKAGE", activity.getPackageName());
                    return intent;
                }
                Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent2.setData(Uri.fromParts("package", activity.getPackageName(), null));
                return intent2;
            }
        });
        CollectionsKt__MutableCollectionsKt.removeAll((List) arrayList, (Function1) AFLambdaS397S0000000_39.get$arr$(180));
        LIZ = arrayList;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new C19860812gV() { // from class: X.12gU
            @Override // X.C19860812gV, X.C1I27
            public final boolean LIZLLL(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                if (Build.VERSION.SDK_INT < 29) {
                    C443480HKl.LIZ.getClass();
                    return C443480HKl.LIZJ(context, "android.permission.BODY_SENSORS");
                }
                return super.LIZLLL(context);
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x0064  */
            @Override // X.C19860812gV, X.C1I27
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LIZ(android.app.Activity r14) {
                /*
                    r13 = this;
                    java.lang.String r0 = "context"
                    r9 = r14
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    boolean r0 = r13.LIZLLL(r9)
                    r2 = 0
                    if (r0 != 0) goto L63
                    java.lang.String r3 = r13.LIZ
                    r4 = 102609(0x190d1, float:1.43786E-40)
                    boolean r1 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r9)
                    r0 = 1
                    if (r1 != 0) goto L64
                    java.lang.Object[] r10 = new java.lang.Object[r0]
                    r10[r2] = r3
                    boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r4, r9, r10)
                    if (r0 != 0) goto L64
                    com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
                    r5.<init>()
                    com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
                    java.lang.String r0 = "(Ljava/lang/String;)Z"
                    r12.<init>(r2, r0)
                    r4 = -877702217(0xffffffffcbaf53b7, float:-2.2980462E7)
                    java.lang.String r1 = java.lang.String.valueOf(r4)
                    java.lang.String r0 = "auto_cert_"
                    java.lang.String r0 = r0.concat(r1)
                    r12.proxyCallerToken = r0
                    r12.setHashTokenValue(r4)
                    r12.psm = r2
                    r6 = 102609(0x190d1, float:1.43786E-40)
                    java.lang.String r7 = "android/app/Activity"
                    java.lang.String r8 = "shouldShowRequestPermissionRationale"
                    java.lang.String r11 = "boolean"
                    com.bytedance.helios.statichook.api.Result r1 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
                    boolean r0 = r1.isIntercept()
                    if (r0 == 0) goto L64
                    java.lang.Object r0 = r1.getReturnValue()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                L60:
                    if (r0 != 0) goto L63
                    r2 = 1
                L63:
                    return r2
                L64:
                    boolean r0 = r9.shouldShowRequestPermissionRationale(r3)
                    goto L60
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19860712gU.LIZ(android.app.Activity):boolean");
            }
        });
        LIZIZ = arrayList2;
    }

    public static C19860812gV LIZ(String permission) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(permission, "permission");
        Iterator it = ((ArrayList) LIZ).iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C19860812gV) next).LIZ, permission)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C19860812gV c19860812gV = (C19860812gV) next;
        if (c19860812gV == null) {
            Iterator it2 = ((ArrayList) LIZIZ).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (Intrinsics.areEqual(((C19860812gV) next2).LIZ, permission)) {
                    obj = next2;
                    break;
                }
            }
            C19860812gV c19860812gV2 = (C19860812gV) obj;
            if (c19860812gV2 == null) {
                return new C19860812gV(permission);
            }
            return c19860812gV2;
        }
        return c19860812gV;
    }
}
