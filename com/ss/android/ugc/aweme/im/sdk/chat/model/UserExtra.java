package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C1754270vdu;
import X.C1856370yIa;
import X.InterfaceC1729870v0Y;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.storage.column.DBUserExtraColumn;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* loaded from: classes31.dex */
public class UserExtra {

    @SerializedName("is_disable_show_follow_bar")
    public boolean isDisableShowFollowBar;
    public boolean isSayHelloLogger;

    @SerializedName("uid")
    public String uid;

    public UserExtra() {
    }

    public boolean getIsDisableShowFollowBar() {
        return this.isDisableShowFollowBar;
    }

    public boolean getIsSayHelloLogger() {
        return this.isSayHelloLogger;
    }

    public String getUid() {
        return this.uid;
    }

    public void setIsDisableShowFollowBar(boolean z) {
        this.isDisableShowFollowBar = z;
    }

    public void setIsSayHelloLogger(boolean z) {
        this.isSayHelloLogger = z;
    }

    public void setUid(String str) {
        this.uid = str;
    }

    public static boolean isDisableShowFollowBar(String str) {
        InterfaceC1729870v0Y interfaceC1729870v0YLIZ;
        if (C1856370yIa.LIZ == null) {
            synchronized (C1856370yIa.class) {
                if (C1856370yIa.LIZ == null) {
                    C1856370yIa.LIZ = new C1856370yIa();
                }
            }
        }
        C1856370yIa.LIZ.getClass();
        UserExtra userExtraLIZ = null;
        try {
            try {
                interfaceC1729870v0YLIZ = C1754270vdu.LIZJ().LIZ("select * from USER_EXTRA where " + DBUserExtraColumn.COLUMN_UID.key + " = " + str);
            } finally {
            }
        } catch (Exception e) {
            e = e;
            interfaceC1729870v0YLIZ = null;
        } catch (Throwable th) {
            throw th;
        }
        if (interfaceC1729870v0YLIZ != null) {
            try {
                if (Boolean.TRUE.equals(interfaceC1729870v0YLIZ.moveToNext())) {
                    userExtraLIZ = C1856370yIa.LIZ(interfaceC1729870v0YLIZ);
                }
            } catch (Exception e2) {
                e = e2;
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sto1.da.use53", "gusexbuid", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.e("UserExtraDao", "getUserExtraByUid " + e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                if (interfaceC1729870v0YLIZ == null) {
                    return false;
                }
                interfaceC1729870v0YLIZ.close();
                return userExtraLIZ == null ? false : false;
            }
            interfaceC1729870v0YLIZ.close();
            if (userExtraLIZ == null && userExtraLIZ.isDisableShowFollowBar) {
                return true;
            }
        }
        return false;
    }

    public UserExtra(String str, boolean z, boolean z2) {
        this.uid = str;
        this.isDisableShowFollowBar = z;
        this.isSayHelloLogger = z2;
    }
}
