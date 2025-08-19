package com.bytedance.sync.v4.process.flag;

import X.C20332614aP;
import X.C20334314ag;
import X.InterfaceC20329814Zx;
import X.InterfaceC20333014aT;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sync.v4.protocal.BsyncHeader;
import com.bytedance.sync.v4.protocal.Bucket;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class AbsDataMsgHandlerV4 {
    public final Context a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;

    public final InterfaceC20333014aT LIZLLL() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-dbService>(...)");
        return (InterfaceC20333014aT) value;
    }

    public final InterfaceC20329814Zx LJ() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-mSettings>(...)");
        return (InterfaceC20329814Zx) value;
    }

    public AbsDataMsgHandlerV4(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(83));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(84));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 118));
    }

    public static boolean LIZJ(long j, BsyncHeader header, C20334314ag syncCursor) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(syncCursor, "syncCursor");
        String str = syncCursor.LIZ;
        Intrinsics.checkNotNullExpressionValue(str, "syncCursor.syncId");
        if (j != Long.parseLong(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("syncId not match. server = ");
            sb.append(j);
            sb.append(", local db = ");
            sb.append(syncCursor.LIZ);
            C20332614aP.LIZIZ(StringBuilderCache.release(sb));
            return false;
        }
        if (!Intrinsics.areEqual(header.did, syncCursor.LIZIZ)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("did not match. server = ");
            sb2.append((Object) header.did);
            sb2.append(", local db = ");
            sb2.append((Object) syncCursor.LIZIZ);
            C20332614aP.LIZIZ(StringBuilderCache.release(sb2));
            return false;
        }
        if (syncCursor.LJ == Bucket.User && !Intrinsics.areEqual(header.uid, syncCursor.LIZJ)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("uid not match. server = ");
            sb3.append((Object) header.uid);
            sb3.append(", local db = ");
            sb3.append((Object) syncCursor.LIZJ);
            C20332614aP.LIZIZ(StringBuilderCache.release(sb3));
            return false;
        }
        return true;
    }
}
