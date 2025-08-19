package com.bytedance.sdk.xbridge.cn.auth;

import X.C1251390iYo;
import X.C1504850p9c;
import X.C1520960pZb;
import X.C1522230pbe;
import X.C1522310pbm;
import X.C1522330pbo;
import X.InterfaceC1522260pbh;
import android.net.Uri;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.ies.argus.api.ArgusWebDelegate;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.PlatformType;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class WebAuthVerifierWrapper {
    public final WebAuthVerifier LIZ;

    public WebAuthVerifierWrapper(ArgusWebDelegate argusWebDelegate) {
        this.LIZ = new WebAuthVerifier(argusWebDelegate);
    }

    public final void addLogDepend(InterfaceC1522260pbh log) {
        Intrinsics.checkNotNullParameter(log, "log");
        WebAuthVerifier webAuthVerifier = this.LIZ;
        webAuthVerifier.getClass();
        webAuthVerifier.LIZIZ = log;
    }

    public static C1520960pZb LIZ(BaseBridgeCall baseBridgeCall, IDLXBridgeMethod iDLXBridgeMethod) {
        C1522330pbo c1522330pbo;
        boolean z;
        if (baseBridgeCall.LIZJ() == PlatformType.WEB) {
            String rawUrl = baseBridgeCall.LIZLLL();
            String host = Uri.parse(rawUrl).getHost();
            String namespace = baseBridgeCall.getNamespace();
            String methodName = baseBridgeCall.getMethodName();
            if (host == null) {
                if (iDLXBridgeMethod.getAccess() == IDLXBridgeMethod.Access.PUBLIC) {
                    z = true;
                } else {
                    z = false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("JSB Authenticate: Empty host :");
                sb.append(rawUrl);
                XBridge.LIZ(StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("JSB Authenticate: Empty host :");
                sb2.append(rawUrl);
                return new C1520960pZb(z, false, StringBuilderCache.release(sb2), null, null, 58);
            }
            Intrinsics.checkNotNullParameter(namespace, "namespace");
            C1251390iYo c1251390iYoLIZ = C1522230pbe.LIZ(namespace);
            if (c1251390iYoLIZ == null && (c1251390iYoLIZ = C1522230pbe.LIZ("")) == null) {
                BDXBridgePermission.INSTANCE.getClass();
                if (BDXBridgePermission.LIZIZ && C1522230pbe.LIZIZ.isEmpty()) {
                    XBridge.LIZ("JSB Authenticate: all permission config not found, pass auth");
                    return new C1520960pZb(true, false, "all permission config not found", null, null, 58);
                }
                return new C1520960pZb(false, false, "permission Config not found", null, null, 58);
            }
            if (Intrinsics.areEqual(namespace, "webcast")) {
                Intrinsics.checkNotNullParameter(rawUrl, "rawUrl");
                Uri uri = Uri.parse(rawUrl);
                String scheme = uri.getScheme();
                String authority = uri.getAuthority();
                String string = new Uri.Builder().scheme(scheme).authority(authority).path(uri.getPath()).toString();
                Intrinsics.checkNotNullExpressionValue(string, "Builder()\n            .s…)\n            .toString()");
                if (authority != null && authority.length() != 0) {
                    LruCache<String, C1522330pbo> lruCache = c1251390iYoLIZ.LIZIZ;
                    if (lruCache == null || (c1522330pbo = lruCache.get(string)) == null) {
                        c1522330pbo = new C1522330pbo(IDLXBridgeMethod.Access.PUBLIC, 6);
                        Uri uri2 = Uri.parse(string);
                        String scheme2 = uri2.getScheme();
                        String authority2 = uri2.getAuthority();
                        String strLIZ = C1251390iYo.LIZ(authority2);
                        if (!TextUtils.isEmpty(scheme2) && !TextUtils.isEmpty(authority2) && strLIZ != null) {
                            Iterator<Map.Entry<String, ? extends List<C1522310pbm>>> it = c1251390iYoLIZ.LIZ.entrySet().iterator();
                            while (it.hasNext()) {
                                for (C1522310pbm c1522310pbm : it.next().getValue()) {
                                    if (C1251390iYo.LIZIZ(string, c1522310pbm.LIZ)) {
                                        IDLXBridgeMethod.Access accessLIZ = C1504850p9c.LIZ(c1522310pbm.LIZIZ.getValue());
                                        if (accessLIZ.compareTo(c1522330pbo.LIZ) >= 0) {
                                            c1522330pbo.LIZ = accessLIZ;
                                        }
                                        c1522330pbo.LIZIZ.addAll(c1522310pbm.LIZJ);
                                        c1522330pbo.LIZJ.addAll(c1522310pbm.LIZLLL);
                                    }
                                }
                            }
                            LruCache<String, C1522330pbo> lruCache2 = c1251390iYoLIZ.LIZIZ;
                            if (lruCache2 != null) {
                                lruCache2.put(string, c1522330pbo);
                            }
                        } else {
                            LruCache<String, C1522330pbo> lruCache3 = c1251390iYoLIZ.LIZIZ;
                            if (lruCache3 != null) {
                                lruCache3.put(string, c1522330pbo);
                            }
                        }
                    }
                } else {
                    c1522330pbo = new C1522330pbo(IDLXBridgeMethod.Access.PUBLIC, 6);
                }
            } else {
                Intrinsics.checkNotNullParameter(rawUrl, "rawUrl");
                Uri uri3 = Uri.parse(rawUrl);
                String scheme3 = uri3.getScheme();
                String authority3 = uri3.getAuthority();
                String string2 = new Uri.Builder().scheme(scheme3).authority(authority3).path(uri3.getPath()).toString();
                Intrinsics.checkNotNullExpressionValue(string2, "Builder()\n            .s…)\n            .toString()");
                if (authority3 != null && authority3.length() != 0) {
                    LruCache<String, C1522330pbo> lruCache4 = c1251390iYoLIZ.LIZIZ;
                    if (lruCache4 == null || (c1522330pbo = lruCache4.get(string2)) == null) {
                        c1522330pbo = new C1522330pbo(IDLXBridgeMethod.Access.PUBLIC, 6);
                        Uri uri4 = Uri.parse(string2);
                        String scheme4 = uri4.getScheme();
                        String authority4 = uri4.getAuthority();
                        String strLIZ2 = C1251390iYo.LIZ(authority4);
                        if (!TextUtils.isEmpty(scheme4) && !TextUtils.isEmpty(authority4) && strLIZ2 != null) {
                            List<C1522310pbm> list = c1251390iYoLIZ.LIZ.get(strLIZ2);
                            if (list != null) {
                                for (C1522310pbm c1522310pbm2 : list) {
                                    if (C1251390iYo.LIZIZ(string2, c1522310pbm2.LIZ)) {
                                        IDLXBridgeMethod.Access accessLIZ2 = C1504850p9c.LIZ(c1522310pbm2.LIZIZ.getValue());
                                        if (accessLIZ2.compareTo(c1522330pbo.LIZ) >= 0) {
                                            c1522330pbo.LIZ = accessLIZ2;
                                        }
                                        c1522330pbo.LIZIZ.addAll(c1522310pbm2.LIZJ);
                                        c1522330pbo.LIZJ.addAll(c1522310pbm2.LIZLLL);
                                    }
                                }
                            }
                            LruCache<String, C1522330pbo> lruCache5 = c1251390iYoLIZ.LIZIZ;
                            if (lruCache5 != null) {
                                lruCache5.put(string2, c1522330pbo);
                            }
                        } else {
                            LruCache<String, C1522330pbo> lruCache6 = c1251390iYoLIZ.LIZIZ;
                            if (lruCache6 != null) {
                                lruCache6.put(string2, c1522330pbo);
                            }
                        }
                    }
                } else {
                    c1522330pbo = new C1522330pbo(IDLXBridgeMethod.Access.PUBLIC, 6);
                }
            }
            if (iDLXBridgeMethod.getAccess() == IDLXBridgeMethod.Access.SECURE && !c1522330pbo.LIZIZ.contains(methodName)) {
                return new C1520960pZb(false, false, "method is secure,and not in include method,fail", null, null, 58);
            }
            if (c1522330pbo.LIZJ.contains(methodName)) {
                return new C1520960pZb(false, false, "method in exclude methods", null, null, 58);
            }
            if (c1522330pbo.LIZIZ.contains(methodName)) {
                return new C1520960pZb(true, true, null, null, null, 60);
            }
            if (c1522330pbo.LIZ.compareTo(iDLXBridgeMethod.getAccess()) >= 0) {
                return new C1520960pZb(true, false, null, null, null, 62);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("rule.access:");
            sb3.append(c1522330pbo.LIZ);
            sb3.append(", method.access:");
            sb3.append(iDLXBridgeMethod.getAccess());
            sb3.append(", rule < method");
            return new C1520960pZb(false, false, StringBuilderCache.release(sb3), null, null, 58);
        }
        return new C1520960pZb(true, false, null, null, null, 62);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0172 A[PHI: r9
      0x0172: PHI (r9v1 X.0pbt) = (r9v0 X.0pbt), (r9v4 X.0pbt) binds: [B:53:0x016e, B:17:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1520960pZb LIZIZ(com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall<?> r24, X.C1522340pbp r25, int r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.xbridge.cn.auth.WebAuthVerifierWrapper.LIZIZ(com.bytedance.sdk.xbridge.cn.protocol.entity.BaseBridgeCall, X.0pbp, int):X.0pZb");
    }
}
