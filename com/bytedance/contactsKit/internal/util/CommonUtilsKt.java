package com.bytedance.contactsKit.internal.util;

import X.C194855115e;
import X.C194857115g;
import X.InterfaceC194853115c;
import X.InterfaceC194854115d;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.contactsKit.service.param.ContactsInitParams;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.nio.charset.Charset;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public final class CommonUtilsKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(235));

    public static final boolean LIZIZ() {
        return !Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    }

    public static final boolean LIZ() {
        ContactsInitParams contactsInitParamsLIZ = C194857115g.LIZJ.LIZ();
        if (contactsInitParamsLIZ == null || contactsInitParamsLIZ.LIZ == null || contactsInitParamsLIZ.LIZIZ == null || contactsInitParamsLIZ.LIZJ == null) {
            return false;
        }
        return true;
    }

    public static final boolean LIZJ() {
        InterfaceC194853115c interfaceC194853115c;
        String strLIZ;
        ContactsInitParams contactsInitParamsLIZ = C194857115g.LIZJ.LIZ();
        if (contactsInitParamsLIZ == null || (interfaceC194853115c = contactsInitParamsLIZ.LIZ) == null || !interfaceC194853115c.isLogin() || (strLIZ = interfaceC194853115c.LIZ()) == null || StringsKt__StringsKt.isBlank(strLIZ)) {
            return false;
        }
        return true;
    }

    public static final void LJFF(final Function0<Unit> function0) {
        if (LIZIZ()) {
            ((Handler) LIZ.getValue()).post(new Runnable() { // from class: X.07nU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    Intrinsics.checkExpressionValueIsNotNull(function0.invoke(), "invoke(...)");
                }
            });
        } else {
            function0.invoke();
        }
    }

    public static final String LJ(String str) {
        InterfaceC194854115d interfaceC194854115d;
        if (str != null) {
            ContactsInitParams contactsInitParamsLIZ = C194857115g.LIZJ.LIZ();
            if (contactsInitParamsLIZ != null && (interfaceC194854115d = contactsInitParamsLIZ.LJ) != null) {
                return interfaceC194854115d.LIZIZ(str);
            }
            try {
                byte[] bytes = str.getBytes(Charsets.UTF_8);
                Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                str = Base64.encodeToString(bytes, 0);
                return str;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.contactsKit.in.uti.CommonUtilsKt", "enc1", "java/lang/Exception", ProfileManager.VERSION);
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                C194855115e.LIZIZ(message);
            }
        }
        return str;
    }

    public static final String LIZLLL(String str) {
        InterfaceC194854115d interfaceC194854115d;
        if (str != null) {
            ContactsInitParams contactsInitParamsLIZ = C194857115g.LIZJ.LIZ();
            if (contactsInitParamsLIZ != null && (interfaceC194854115d = contactsInitParamsLIZ.LJ) != null) {
                return interfaceC194854115d.LIZ(str);
            }
            try {
                Charset charset = Charsets.UTF_8;
                byte[] bytes = str.getBytes(charset);
                Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                byte[] bArrDecode = Base64.decode(bytes, 0);
                Intrinsics.checkExpressionValueIsNotNull(bArrDecode, "Base64.decode(toByteArra…s.UTF_8), Base64.DEFAULT)");
                return new String(bArrDecode, charset);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.contactsKit.in.uti.CommonUtilsKt", "dec1", "java/lang/Exception", ProfileManager.VERSION);
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                C194855115e.LIZIZ(message);
                return str;
            }
        }
        return str;
    }
}
