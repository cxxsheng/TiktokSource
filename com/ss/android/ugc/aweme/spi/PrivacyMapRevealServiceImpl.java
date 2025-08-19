package com.ss.android.ugc.aweme.spi;

import X.C0W1N;
import X.C1758310vkQ;
import X.C241500pm;
import X.C821320W3r;
import X.C821330W3s;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.privacy.service.IPrivacyMapRevealService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.PrivacyMonitor;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PrivacyMapRevealServiceImpl implements IPrivacyMapRevealService {
    public static volatile PrivacyMapRevealServiceImpl LIZ;

    public static PrivacyMapRevealServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (PrivacyMapRevealServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PrivacyMapRevealServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyMapRevealService
    public final boolean LIZJ(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        String str = C241500pm.LIZ;
        if (str != null && str.length() != 0) {
            try {
                Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str);
                Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(...)");
                Matcher matcher = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(reason);
                Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
                if (matcher.find()) {
                    C821320W3r c821320W3r = new C821320W3r("awe_privacy_function_legacy_check", 1, "21");
                    c821320W3r.LJFF = reason;
                    PrivacyMonitor.LIZ(new C821330W3s(c821320W3r));
                    return true;
                }
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri.map.pri30", "issec6usrec2rea3il", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Pattern.matcher: ");
                sb.append(e.getMessage());
                CrashlyticsWrapper.log(6, "PrivacyMapRevealManager", StringBuilderCache.release(sb));
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyMapRevealService
    public final void LIZIZ(List<User> list, C1758310vkQ privacyMonitorParams) {
        String uid;
        Intrinsics.checkNotNullParameter(privacyMonitorParams, "privacyMonitorParams");
        if (list != null && C0W1N.LIZIZ.LIZ(0, "key_appear_in_others_list") == 1) {
            Iterator<User> it = list.iterator();
            while (it.hasNext()) {
                User next = it.next();
                if (AccountProxyService.userService().getCurUser() != null) {
                    String uid2 = AccountProxyService.userService().getCurUser().getUid();
                    if (next != null) {
                        uid = next.getUid();
                    } else {
                        uid = null;
                    }
                    if (Intrinsics.areEqual(uid2, uid)) {
                        C821320W3r c821320W3r = new C821320W3r("awe_privacy_function_legacy_check", 1, "23");
                        c821320W3r.LJ = privacyMonitorParams.LIZ;
                        c821320W3r.LJFF = privacyMonitorParams.LIZIZ;
                        PrivacyMonitor.LIZ(new C821330W3s(c821320W3r));
                        it.remove();
                    }
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0139  */
    @Override // com.ss.android.ugc.aweme.privacy.service.IPrivacyMapRevealService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.util.List<com.ss.android.ugc.aweme.profile.model.User> r25, X.C1758310vkQ r26) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.spi.PrivacyMapRevealServiceImpl.LIZ(java.util.List, X.0vkQ):void");
    }
}
