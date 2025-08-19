package com.ss.android.ugc.aweme.im.business.backpack;

import X.C1843340xxZ;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.route.IRouteAction;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes31.dex */
public final class IMGroupPanelRoute implements IRouteAction {
    public static final C1843340xxZ Companion = new Object() { // from class: X.0xxZ
    };

    private final String getParam(String str, Uri uri, Bundle bundle) {
        try {
            if (bundle != null) {
                return bundle.getString(str);
            }
            if (uri != null) {
                return uri.getQueryParameter(str);
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.bac6.img8", "gpar", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public final String transferTargetSchema(String str, String str2, Integer num) {
        if (str == null) {
            return null;
        }
        if (num == null || num.intValue() != 1 || str2 == null) {
            return str;
        }
        return StringsKt__StringsJVMKt.replace(str, "CONVERSATION_ID", str2, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01da A[PHI: r3 r21 r24
      0x01da: PHI (r3v21 X.0awR) = (r3v20 X.0awR), (r3v25 X.0awR) binds: [B:89:0x01f6, B:79:0x01d8] A[DONT_GENERATE, DONT_INLINE]
      0x01da: PHI (r21v5 java.lang.String) = (r21v3 java.lang.String), (r21v6 java.lang.String) binds: [B:89:0x01f6, B:79:0x01d8] A[DONT_GENERATE, DONT_INLINE]
      0x01da: PHI (r24v5 boolean) = (r24v3 boolean), (r24v6 boolean) binds: [B:89:0x01f6, B:79:0x01d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01f8  */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.String] */
    @Override // com.bytedance.router.route.IRouteAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object open(android.content.Context r33, java.lang.String r34, final android.os.Bundle r35) {
        /*
            Method dump skipped, instructions count: 507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.backpack.IMGroupPanelRoute.open(android.content.Context, java.lang.String, android.os.Bundle):java.lang.Object");
    }
}
