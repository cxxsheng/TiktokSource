package com.ss.android.ugc.aweme.localize.core.storage.db;

import X.AbstractC376960EjT;
import X.AbstractC377830Eks;
import X.C376980EjV;
import X.C377000EjX;
import X.C377670Ekc;
import X.C377860Ekv;
import X.InterfaceC377340Ek5;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.common.utils.LocalizeLog;
import com.ss.android.ugc.aweme.localize.core.storage.common.StorageOperateParam;
import com.ss.android.ugc.aweme.localize.service.integrate.database.LocalizeDbException;
import com.ss.android.ugc.aweme.localize.storage.model.LocalizeDataNetScene;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class StorageActionLog {
    public final DbOperateMethod LIZ;
    public final String LIZIZ;
    public final StorageOperateParam LIZJ;
    public final Lazy LIZLLL;
    public String LJ;
    public AbstractC377830Eks LJFF;
    public int LJI;

    public final void LIZLLL() {
        boolean z;
        StringBuilder sb = new StringBuilder("start");
        String str = this.LJ;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(", ");
            sb2.append(this.LJ);
            sb.append(StringBuilderCache.release(sb2));
        }
        if (this.LJFF != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(", ");
            sb3.append(this.LJFF);
            sb.append(StringBuilderCache.release(sb3));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        LIZIZ(string);
    }

    public final void LJFF(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LJ = msg;
    }

    public final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (this.LJ.length() == 0) {
            this.LJ = msg;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJ);
        sb.append(" ,");
        sb.append(msg);
        this.LJ = StringBuilderCache.release(sb);
    }

    public final void LJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        int i = this.LJI + 1;
        this.LJI = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("db step");
        sb.append(i);
        sb.append(" start, ");
        sb.append(msg);
        LIZIZ(StringBuilderCache.release(sb));
    }

    public final void LIZIZ(String str) {
        String str2;
        String strRelease;
        InterfaceC377340Ek5 interfaceC377340Ek5LIZ;
        AbstractC376960EjT abstractC376960EjT;
        StorageOperateParam storageOperateParam = this.LIZJ;
        if (storageOperateParam.LIZJ == LocalizeDataNetScene.None) {
            C377860Ekv c377860Ekv = storageOperateParam.LIZ;
            if (c377860Ekv == null || (strRelease = c377860Ekv.LIZ) == null) {
                strRelease = storageOperateParam.LIZIZ;
            }
        } else {
            StringBuilder sb = StringBuilderCache.get();
            C377860Ekv c377860Ekv2 = this.LIZJ.LIZ;
            if (c377860Ekv2 != null) {
                str2 = c377860Ekv2.LIZ;
            } else {
                str2 = null;
            }
            sb.append(str2);
            sb.append('-');
            sb.append(this.LIZJ.LIZJ);
            strRelease = StringBuilderCache.release(sb);
        }
        if (this.LIZIZ.length() > 0) {
            ConcurrentHashMap<String, InterfaceC377340Ek5> concurrentHashMap = LocalizeLog.LIZ;
            interfaceC377340Ek5LIZ = LocalizeLog.LIZLLL(this.LIZIZ);
        } else {
            interfaceC377340Ek5LIZ = LocalizeLog.LIZ();
        }
        if (true ^ this.LIZ.isWrite()) {
            abstractC376960EjT = C376980EjV.LIZIZ;
        } else {
            abstractC376960EjT = C377000EjX.LIZIZ;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LIZ);
        sb2.append(" from ");
        sb2.append(strRelease);
        sb2.append(" logId:");
        sb2.append(this.LIZLLL.getValue());
        sb2.append(", ");
        sb2.append(str);
        interfaceC377340Ek5LIZ.LIZ(abstractC376960EjT, StringBuilderCache.release(sb2));
    }

    public final <V> void LIZJ(C377670Ekc<V> ret, Function1<? super V, String> function1) {
        String message;
        Intrinsics.checkNotNullParameter(ret, "ret");
        StringBuilder sb = new StringBuilder("finish, ");
        String strRelease = "success";
        if (ret.LIZJ()) {
            sb.append("success");
            if (function1 != null) {
                ret.LIZLLL(new ALambdaS481S0200000_8(sb, (StringBuilder) function1, 92));
            }
        } else {
            if (!ret.LIZJ()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fail: inner_code:");
                sb2.append(ret.LIZ());
                sb2.append(", msg:");
                LocalizeDbException localizeDbException = ret.LIZIZ;
                if (localizeDbException != null) {
                    message = localizeDbException.getMessage();
                } else {
                    message = null;
                }
                sb2.append(message);
                strRelease = StringBuilderCache.release(sb2);
            }
            sb.append(strRelease);
        }
        if (ret.LIZJ.length() > 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(", sql: <");
            sb3.append(ret.LIZJ);
            sb3.append('>');
            sb.append(StringBuilderCache.release(sb3));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        LIZIZ(string);
    }

    public StorageActionLog(DbOperateMethod method, String table, StorageOperateParam storageOperateParam) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(storageOperateParam, "storageOperateParam");
        this.LIZ = method;
        this.LIZIZ = table;
        this.LIZJ = storageOperateParam;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 313));
        this.LJ = "";
        this.LJI = 1;
    }
}
