package com.ss.android.ugc.aweme.user.cache;

import X.C0VHP;
import X.C0VVW;
import X.C18QQ;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.profile.model.User;
import java.lang.reflect.Type;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public abstract class BaseCache<T> {
    public volatile T LIZ;
    public volatile boolean LIZJ;
    public volatile String LIZIZ = "";
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 590));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(966));

    public abstract String LIZLLL(String str);

    public abstract Type LJ();

    public abstract String LJI();

    public final SharedPreferences LJII() {
        Object value = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SharedPreferences) value;
    }

    public synchronized void LIZJ() {
        String strLIZLLL = LIZLLL(this.LIZIZ);
        SharedPreferences.Editor editorEdit = LJII().edit();
        Object value = this.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        editorEdit.putString(strLIZLLL, GsonProtectorUtils.toJson((Gson) value, this.LIZ)).apply();
        this.LIZJ = false;
        if (Intrinsics.areEqual(LJII().getString(strLIZLLL, ""), "")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("key = ");
            sb.append(strLIZLLL);
            String strRelease = StringBuilderCache.release(sb);
            if (this instanceof User) {
                C0VHP.LJIJI(1, 6, strRelease);
            } else if (this instanceof C0VVW) {
                C0VHP.LJIJI(2, 6, strRelease);
            }
        } else {
            C0VHP.LJIJI(0, 14, null);
        }
    }

    public T LIZ(String jsonStr) {
        Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
        Object value = this.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (T) GsonProtectorUtils.fromJson(C18QQ.LIZ((Gson) value), jsonStr, LJ());
    }

    public synchronized void LIZIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (TextUtils.equals(this.LIZIZ, uid)) {
            LJII().edit().remove(LIZLLL(uid)).apply();
            this.LIZIZ = "";
        }
        this.LIZ = null;
    }

    public final T LJFF(String userId) {
        boolean z;
        Intrinsics.checkNotNullParameter(userId, "userId");
        T t2 = this.LIZ;
        if (t2 == null) {
            synchronized (this) {
                T t3 = this.LIZ;
                if (t3 != null) {
                    return t3;
                }
                this.LIZIZ = userId;
                String strLIZLLL = LIZLLL(userId);
                String string = LJII().getString(strLIZLLL, "");
                t2 = null;
                if (string == null) {
                    return null;
                }
                if (string.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    try {
                        this.LIZ = LIZ(string);
                        if (this.LIZ != null) {
                            LJIIIIZZ(0, 0, "", this.LIZ);
                        }
                        t2 = this.LIZ;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.us.ca.bas139", "loca", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("convert jsonStr catch exception,  uid = ");
                        sb.append(userId);
                        sb.append("}, key = ");
                        sb.append(strLIZLLL);
                        LJIIIIZZ(1, -3, StringBuilderCache.release(sb), this);
                    }
                    return t2;
                }
            }
        }
        return t2;
    }

    public final synchronized void LJIIIZ(T t2, String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.LIZJ = true;
        this.LIZIZ = userId;
        this.LIZ = t2;
    }

    public static void LJIIIIZZ(int i, int i2, String str, Object obj) {
        if (obj instanceof User) {
            C0VHP.LJIIIZ(i, 0, i2, str);
        } else {
            if (!(obj instanceof C0VVW)) {
                return;
            }
            C0VHP.LJIIIZ(i, 1, i2, str);
        }
    }
}
