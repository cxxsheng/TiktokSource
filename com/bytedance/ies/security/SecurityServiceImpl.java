package com.bytedance.ies.security;

import X.C1236000i9z;
import X.C1533250ptQ;
import X.InterfaceC1525310pgc;
import android.webkit.WebView;
import com.bytedance.ies.security.fp.FileProviderUsedDetectorImpl;
import com.bytedance.ies.security.logbook.SecLogbookBooster;
import com.bytedance.ies.security.processor.AbstractApiProcessor;
import com.bytedance.ies.security.processor.DouyinProvider;
import com.bytedance.ies.security.processor.ILoadURLProcessor;
import com.bytedance.ies.security.processor.IWebApiProcessorV2;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.traffic.SecJumpControllerImpl;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class SecurityServiceImpl implements ISecurityService {
    public static volatile SecurityServiceImpl LIZ;

    public static SecurityServiceImpl LJIIIZ() {
        if (LIZ == null) {
            synchronized (SecurityServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new SecurityServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.security.ISecurityService
    public final void LIZ() {
        SecLogbookBooster secLogbookBooster = SecLogbookBooster.LIZ;
    }

    @Override // com.bytedance.ies.security.ISecurityService
    public final SecLinkProcessorStub LIZIZ() {
        return SecLinkProcessorStub.INSTANCE;
    }

    @Override // com.bytedance.ies.security.ISecurityService
    public final void LIZJ() {
    }

    @Override // com.bytedance.ies.security.ISecurityService
    public final void LIZLLL() {
        C1236000i9z c1236000i9z = C1236000i9z.LIZ;
    }

    @Override // com.bytedance.ies.security.ISecurityService
    public final void LJ() {
        SecJumpControllerImpl secJumpControllerImpl = SecJumpControllerImpl.LIZ;
    }

    @Override // com.bytedance.ies.security.ISecurityService
    public final void LJFF() {
    }

    @Override // com.bytedance.ies.security.ISecurityService
    public final void LJI() {
    }

    @Override // com.bytedance.ies.security.ISecurityService
    public final void LJII() {
        FileProviderUsedDetectorImpl fileProviderUsedDetectorImpl = FileProviderUsedDetectorImpl.LIZ;
    }

    @Override // com.bytedance.ies.security.ISecurityService
    public final ILoadURLProcessor businessLegacyUrlHelper() {
        return new InterfaceC1525310pgc() { // from class: X.0pgh
            @Override // X.InterfaceC1525310pgc
            public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                return false;
            }

            @Override // com.bytedance.ies.security.processor.ILoadURLProcessor
            public final String onLoadUrl(WebView webView, String str) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
                    return C2220601Bot.LIZ.onLoadUrl(webView, str);
                }
                return str;
            }

            @Override // com.bytedance.ies.security.processor.ILoadURLProcessor
            public final String onPostUrl(WebView webView, String str) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
                    return C2220601Bot.LIZ.onPostUrl(webView, str);
                }
                return str;
            }
        };
    }

    @Override // com.bytedance.ies.security.ISecurityService
    public final IWebApiProcessorV2 businessMutiPlatformSafeCall() {
        return C1533250ptQ.LIZJ;
    }

    @Override // com.bytedance.ies.security.ISecurityService
    public final AbstractApiProcessor businessLegacyMonitorProcessor() {
        return DouyinProvider.LIZIZ().LIZ();
    }

    public static ISecurityService LJIIIIZZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISecurityService.class, false);
        if (serviceFromMap != null) {
            return (ISecurityService) serviceFromMap;
        }
        return LJIIIZ();
    }
}
