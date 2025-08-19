package com.ss.android.ugc.aweme.account.shared.writer;

import X.C0VUV;
import X.InterfaceC801840VQt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS70S1000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AccountWriterHelper {
    public static final /* synthetic */ int LIZ = 0;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(AppContextManager.getApiHost().API_HOST_I_SNSSDK);
        StringBuilderCache.release(sb);
    }

    public static void LIZIZ(final Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C0VUV.LIZJ(new InterfaceC801840VQt() { // from class: X.0VQp
            @Override // X.InterfaceC801840VQt
            public final void LIZ(C0VUT c0vut) {
                if (c0vut != null) {
                    listener.invoke(c0vut);
                }
            }
        });
    }

    public static void LIZ(String username) {
        Intrinsics.checkNotNullParameter(username, "username");
        if (username.length() == 0) {
            AccountLog.LIZJ("AccountWriterHelper", "Cannot add an empty username to AccountManager");
        } else {
            LIZIZ(new ALambdaS70S1000000_19(username, 38));
        }
    }

    public static String LIZJ(int i, int i2, String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && i <= i2 && i >= 0 && i2 >= 0 && str.length() >= i2 - i) {
            try {
                String strSubstring = str.substring(i, i2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return strSubstring;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.sha28.wri.acc7", "safsub7", "java/lang/Exception", ProfileManager.VERSION);
                return "";
            }
        }
        return "";
    }
}
