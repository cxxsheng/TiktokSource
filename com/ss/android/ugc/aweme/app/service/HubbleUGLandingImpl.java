package com.ss.android.ugc.aweme.app.service;

import X.C14QH;
import X.C14QI;
import X.C14QJ;
import X.C14QK;
import X.C14QL;
import Y.AConsumerS128S0100000_41;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.deeplink.IUGLandingService;
import com.ss.android.ugc.aweme.deeplink.ServerApiType;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class HubbleUGLandingImpl implements IUGLandingService {
    public static final C14QH Companion = new Object() { // from class: X.14QH
    };
    public static Disposable enterBackgroundDisposable;
    public static String enterBackgroundStatus;
    public static boolean isAlreadyEnterBackground;
    public static boolean isInterceptJump;
    public static boolean isLoginProcessFinished;
    public static boolean isShowLoginInSplash;
    public static List<C14QK> landingList;

    public void doAgreePrivacyPolicy() {
        isShowLoginInSplash = true;
    }

    public void setLoginProcessFinished() {
        isLoginProcessFinished = true;
    }

    public List<C14QK> getLandings() {
        return landingList;
    }

    public boolean isInterceptJump() {
        return isInterceptJump;
    }

    public boolean isLoginProcessFinished() {
        return isLoginProcessFinished;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.IUGLandingService
    public boolean isShowLoginInSplash() {
        return isShowLoginInSplash;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.14QH] */
    static {
        Disposable disposableSubscribe = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS128S0100000_41((Function1) AFLambdaS399S0000000_41.get$arr$(24), 13));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        enterBackgroundDisposable = disposableSubscribe;
    }

    public void init(List<C14QK> landings) {
        Intrinsics.checkNotNullParameter(landings, "landings");
        landingList = landings;
    }

    private final boolean isInterceptJump(Uri uri) {
        String scheme;
        if (uri != null) {
            scheme = uri.getScheme();
        } else {
            scheme = null;
        }
        if (Intrinsics.areEqual(scheme, "snssdk615883") && isShowLoginInSplash && !isAlreadyEnterBackground) {
            ALog.d("IUGLandingService", "interceptLanding-----------");
            isInterceptJump = true;
            return true;
        }
        isInterceptJump = false;
        return false;
    }

    public boolean handleByDeeplink(Uri uri, C14QL c14ql) {
        List<C14QK> landings = getLandings();
        if (landings != null) {
            for (C14QK c14qk : landings) {
                if (c14qk instanceof C14QJ) {
                    Intrinsics.areEqual(enterBackgroundStatus, ProfileManager.VERSION);
                    ((C14QJ) c14qk).LIZ();
                }
            }
            return true;
        }
        return true;
    }

    public void addExtraParam(ServerApiType type, JsonObject jsonObject, HashMap<String, Object> map) {
        Intrinsics.checkNotNullParameter(type, "type");
        List<C14QK> landings = getLandings();
        if (landings != null) {
            for (C14QK c14qk : landings) {
                if (c14qk instanceof C14QI) {
                    C14QI c14qi = (C14QI) c14qk;
                    if (c14qi.LIZ() == type) {
                        c14qi.onIntercept();
                    }
                }
            }
        }
    }
}
