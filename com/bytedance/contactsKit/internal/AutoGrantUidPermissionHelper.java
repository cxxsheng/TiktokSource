package com.bytedance.contactsKit.internal;

import X.C03WT;
import X.C19354710h4;
import X.C19355210h9;
import X.C19356310hK;
import X.C19440210ur;
import X.C19440310us;
import X.C194855115e;
import X.C194857115g;
import android.content.SharedPreferences;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.contactsKit.internal.util.CommonUtilsKt;
import com.bytedance.contactsKit.service.param.ContactsInitParams;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.ALambdaS53S0010000_1;

/* loaded from: classes33.dex */
public final class AutoGrantUidPermissionHelper {
    public static final List<C03WT> LIZ = new ArrayList();

    public static void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AutoCompleteUidPermissionHelper.");
        sb.append(str);
        C194855115e.LIZ(StringBuilderCache.release(sb));
    }

    public static void LIZIZ(C19355210h9 c19355210h9) {
        LJ("on_app_foreground", c19355210h9);
        C19440210ur.LIZJ(C19356310hK.LIZ());
        boolean zLIZIZ = C19440310us.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postUidPermissionStateOnAppForeground: state=");
        sb.append(zLIZIZ);
        LIZ(StringBuilderCache.release(sb));
        CommonUtilsKt.LJFF(new ALambdaS53S0010000_1(zLIZIZ, 2));
    }

    public static boolean LIZLLL(C19355210h9 c19355210h9) {
        boolean z;
        Function0<Boolean> function0;
        Function0<Boolean> function02;
        C194857115g c194857115g = C194857115g.LIZJ;
        ContactsInitParams contactsInitParamsLIZ = c194857115g.LIZ();
        if (contactsInitParamsLIZ != null && contactsInitParamsLIZ.LJIIIIZZ) {
            if (c19355210h9 != null && (function02 = c19355210h9.LIZIZ) != null && !function02.invoke().booleanValue()) {
                LIZ("shouldAutoGrantUidPermission: 外部带入的额外判断条件为 false，return");
                return false;
            }
            SharedPreferences sharedPreferencesLIZ = C19440210ur.LIZ();
            if (sharedPreferencesLIZ != null) {
                z = sharedPreferencesLIZ.getBoolean("key_last_did_permission_status", true);
            } else {
                z = true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLastDidPermissionStatus: status=");
            sb.append(z);
            C19440210ur.LIZIZ(StringBuilderCache.release(sb));
            if (z) {
                LIZ("shouldAutoGrantUidPermission: 上次 did 授权状态为 true，return");
                return false;
            }
            if (!C19356310hK.LIZ()) {
                LIZ("shouldAutoGrantUidPermission: 当前 did 授权状态为 false，return");
                return false;
            }
            if (C19440310us.LIZIZ()) {
                LIZ("shouldAutoGrantUidPermission: 当前 uid 已授权，return");
                return false;
            }
            ContactsInitParams contactsInitParamsLIZ2 = c194857115g.LIZ();
            if (contactsInitParamsLIZ2 != null && (function0 = contactsInitParamsLIZ2.LJI) != null && !function0.invoke().booleanValue()) {
                LIZ("shouldAutoGrantUidPermission: 隐私相关检查未通过，return");
                return false;
            }
            if (!CommonUtilsKt.LIZJ()) {
                LIZ("shouldAutoGrantUidPermission: 当前未登录或 uid 非法，return");
                return false;
            }
            LIZ("shouldAutoGrantUidPermission: 静默授权条件检查通过");
            return true;
        }
        LIZ("shouldAutoGrantUidPermission: 静默授权总开关未打开，return");
        return false;
    }

    public static void LIZJ(LifecycleOwner lifecycleOwner, Function1 function1) {
        CommonUtilsKt.LJFF(new ALambdaS526S0200000_1(lifecycleOwner, function1, 9));
    }

    public static void LJ(String str, C19355210h9 c19355210h9) {
        Function1<Boolean, Unit> function1;
        String str2;
        Function1<Boolean, Unit> function12;
        if (LIZLLL(c19355210h9)) {
            C19440310us.LJ(true);
            if (c19355210h9 != null) {
                str2 = c19355210h9.LIZ;
            } else {
                str2 = null;
            }
            C19354710h4.LIZ(str, str2);
            if (c19355210h9 != null && (function12 = c19355210h9.LIZJ) != null) {
                function12.invoke(Boolean.TRUE);
                return;
            }
            return;
        }
        if (c19355210h9 == null || (function1 = c19355210h9.LIZJ) == null) {
            return;
        }
        function1.invoke(Boolean.FALSE);
    }
}
