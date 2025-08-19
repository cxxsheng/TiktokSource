package com.ss.android.ugc.aweme.poi.profile.craftsman;

import X.C1350080l7z;
import android.content.Intent;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class CraftsmanQrCodeServiceImpl implements ICraftsmanQrCodeService {
    public static volatile CraftsmanQrCodeServiceImpl LIZ;

    public static CraftsmanQrCodeServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (CraftsmanQrCodeServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CraftsmanQrCodeServiceImpl();
                }
            }
        }
        return LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0l7z] */
    @Override // com.ss.android.ugc.aweme.poi.profile.craftsman.ICraftsmanQrCodeService
    public final C1350080l7z LIZ() {
        return new IInterceptor() { // from class: X.0l7z
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "CraftsmanQrCodeInterceptor";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            public static String LIZ(String str) {
                try {
                    Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                    builderBuildUpon.appendQueryParameter("craftsman_code_skip_redirect", ProfileManager.VERSION);
                    String string = builderBuildUpon.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    return string;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pr.cra5.cra6", "apurpar", "java/lang/Exception", ProfileManager.VERSION);
                    return "";
                }
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                String stringExtra;
                Intent extra;
                try {
                    C084E c084e = C084F.LIZ;
                    if (Intrinsics.areEqual(c084e.LIZJ(), Boolean.TRUE)) {
                        ArrayList<String> arrayListLIZ = c084e.LIZ();
                        if (routeIntent != null && (extra = routeIntent.getExtra()) != null) {
                            stringExtra = extra.getStringExtra("scan_qr_code");
                        } else {
                            stringExtra = null;
                        }
                        Uri uri = Uri.parse(stringExtra);
                        if (uri != null && arrayListLIZ != null && CollectionsKt___CollectionsKt.contains(arrayListLIZ, uri.getQueryParameter("play_type")) && !Intrinsics.areEqual(uri.getQueryParameter("craftsman_code_skip_redirect"), ProfileManager.VERSION)) {
                            if (Intrinsics.areEqual(uri.getQueryParameter("tt_from"), "scan_share")) {
                                return true;
                            }
                        }
                    }
                    return false;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pr.cra5.cra6", "matintrul1", "java/lang/Exception", ProfileManager.VERSION);
                    return false;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x0028  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x00bf  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x00de  */
            /* JADX WARN: Removed duplicated region for block: B:5:0x0010  */
            @Override // com.bytedance.router.interceptor.IInterceptor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean onInterceptRoute(android.content.Context r22, com.bytedance.router.RouteIntent r23) {
                /*
                    Method dump skipped, instructions count: 258
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1350080l7z.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
            }
        };
    }
}
