package com.ss.android.ugc.aweme.openplatform.im;

import X.C0LIX;
import X.C0LKH;
import X.C535900KtF;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class OpenPlatformAuthImSchema implements IRouteAction {
    public static final C0LKH Companion = new Object() { // from class: X.0LKH
    };
    public final String TAG = "OpenPlatformAuthImSchema";

    private final void realJumpSchema(Context context, String str) {
        try {
            SmartRouter.buildRoute(context, str).open();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.i.ope11", "rea1jusc", "java/lang/Exception", ProfileManager.VERSION);
            C535900KtF.LIZLLL(this.TAG, e);
        }
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(final Context context, String str, final Bundle bundle) {
        boolean z = false;
        if (bundle != null) {
            try {
                String string = bundle.getString("need_activity");
                if (string != null) {
                    if (Integer.parseInt(string) == 1) {
                        z = true;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.i.ope11", "op", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        C0LIX c0lix = new C0LIX() { // from class: X.0LKE
            @Override // X.C0LIX
            public final void onResult(boolean z2, int i, String str2, JSONObject jSONObject) throws NumberFormatException {
                Activity activity;
                FragmentActivity fragmentActivity;
                Context context2 = context;
                if (context2 instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context2;
                } else {
                    Activity[] activityStack = ActivityStack.getActivityStack();
                    Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
                    int length = activityStack.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            activity = activityStack[i2];
                            if (activity instanceof FragmentActivity) {
                                ComponentActivity componentActivity = (ComponentActivity) activity;
                                if (!componentActivity.isFinishing() && componentActivity.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED) {
                                    break;
                                }
                            }
                            i2++;
                        } else {
                            activity = null;
                            break;
                        }
                    }
                    if (activity instanceof FragmentActivity) {
                        fragmentActivity = (FragmentActivity) activity;
                    } else {
                        fragmentActivity = null;
                    }
                }
                this.doOnAuthResult(fragmentActivity, bundle, z2, i, str2);
            }
        };
        if (z) {
            if (context != null) {
                Intent intent = new Intent();
                intent.setClass(context, ImAuthActivity.class);
                if (bundle == null) {
                    bundle = new Bundle();
                }
                intent.putExtras(bundle);
                ImAuthActivity.c = c0lix;
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            }
            return null;
        }
        openAuthIm(context, str, bundle, c0lix);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037 A[PHI: r10
      0x0037: PHI (r10v9 java.lang.String) = (r10v0 java.lang.String), (r10v10 java.lang.String) binds: [B:10:0x0035, B:8:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003f A[PHI: r10
      0x003f: PHI (r10v8 java.lang.String) = (r10v0 java.lang.String), (r10v9 java.lang.String) binds: [B:10:0x0035, B:12:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0042 A[PHI: r9 r10
      0x0042: PHI (r9v0 java.lang.String) = (r9v7 java.lang.String), (r9v8 java.lang.String) binds: [B:14:0x0040, B:12:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x0042: PHI (r10v1 java.lang.String) = (r10v8 java.lang.String), (r10v9 java.lang.String) binds: [B:14:0x0040, B:12:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004a A[PHI: r9 r10
      0x004a: PHI (r9v6 java.lang.String) = (r9v0 java.lang.String), (r9v7 java.lang.String) binds: [B:16:0x0048, B:14:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x004a: PHI (r10v7 java.lang.String) = (r10v1 java.lang.String), (r10v8 java.lang.String) binds: [B:16:0x0048, B:14:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004d A[PHI: r8 r9 r10
      0x004d: PHI (r8v5 java.lang.String) = (r8v0 java.lang.String), (r8v6 java.lang.String) binds: [B:16:0x0048, B:18:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x004d: PHI (r9v5 java.lang.String) = (r9v0 java.lang.String), (r9v6 java.lang.String) binds: [B:16:0x0048, B:18:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x004d: PHI (r10v6 java.lang.String) = (r10v1 java.lang.String), (r10v7 java.lang.String) binds: [B:16:0x0048, B:18:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0055 A[PHI: r8 r9 r10
      0x0055: PHI (r8v1 java.lang.String) = (r8v5 java.lang.String), (r8v6 java.lang.String) binds: [B:20:0x0053, B:18:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r9v1 java.lang.String) = (r9v5 java.lang.String), (r9v6 java.lang.String) binds: [B:20:0x0053, B:18:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r10v2 java.lang.String) = (r10v6 java.lang.String), (r10v7 java.lang.String) binds: [B:20:0x0053, B:18:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0058 A[PHI: r7 r8 r9 r10
      0x0058: PHI (r7v3 java.lang.String) = (r7v0 java.lang.String), (r7v4 java.lang.String) binds: [B:22:0x0056, B:20:0x0053] A[DONT_GENERATE, DONT_INLINE]
      0x0058: PHI (r8v4 java.lang.String) = (r8v1 java.lang.String), (r8v5 java.lang.String) binds: [B:22:0x0056, B:20:0x0053] A[DONT_GENERATE, DONT_INLINE]
      0x0058: PHI (r9v4 java.lang.String) = (r9v1 java.lang.String), (r9v5 java.lang.String) binds: [B:22:0x0056, B:20:0x0053] A[DONT_GENERATE, DONT_INLINE]
      0x0058: PHI (r10v5 java.lang.String) = (r10v2 java.lang.String), (r10v6 java.lang.String) binds: [B:22:0x0056, B:20:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0060 A[PHI: r7 r8 r9 r10
      0x0060: PHI (r7v2 java.lang.String) = (r7v0 java.lang.String), (r7v3 java.lang.String) binds: [B:22:0x0056, B:24:0x005e] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r8v3 java.lang.String) = (r8v1 java.lang.String), (r8v4 java.lang.String) binds: [B:22:0x0056, B:24:0x005e] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r9v3 java.lang.String) = (r9v1 java.lang.String), (r9v4 java.lang.String) binds: [B:22:0x0056, B:24:0x005e] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r10v4 java.lang.String) = (r10v2 java.lang.String), (r10v5 java.lang.String) binds: [B:22:0x0056, B:24:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void openAuthIm(android.content.Context r14, java.lang.String r15, android.os.Bundle r16, final X.C0LIX r17) {
        /*
            Method dump skipped, instructions count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.im.OpenPlatformAuthImSchema.openAuthIm(android.content.Context, java.lang.String, android.os.Bundle, X.0LIX):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0040 A[PHI: r15
      0x0040: PHI (r15v4 int) = (r15v2 int), (r15v2 int), (r15v5 int) binds: [B:20:0x003d, B:17:0x0035, B:15:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void doOnAuthResult(androidx.fragment.app.FragmentActivity r20, android.os.Bundle r21, boolean r22, int r23, java.lang.String r24) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.im.OpenPlatformAuthImSchema.doOnAuthResult(androidx.fragment.app.FragmentActivity, android.os.Bundle, boolean, int, java.lang.String):void");
    }

    private final void tryJumpSchema(Context context, String str, int i, boolean z, int i2, String str2) {
        if (context != null && str != null && str.length() != 0) {
            if (z && (i & 2) == 2) {
                realJumpSchema(context, str);
                return;
            }
            if (i2 == 20034 && (i & 4) == 4) {
                realJumpSchema(context, str);
            } else if (!z && i2 != 20034 && (i & 1) == 1) {
                realJumpSchema(context, str);
            }
        }
    }
}
