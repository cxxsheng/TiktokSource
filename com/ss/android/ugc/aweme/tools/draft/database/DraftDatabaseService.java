package com.ss.android.ugc.aweme.tools.draft.database;

import X.C425890GgC;
import X.C426560GhH;
import X.C426570GhI;
import X.C751250TSe;
import X.InterfaceC427290GiS;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import bytekn.foundation.concurrent.lock.AtomicBoolean;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.ext.DraftCoverExtKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS175S0400000_18;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public final class DraftDatabaseService extends C751250TSe implements InterfaceC427290GiS {
    public static final AtomicBoolean LIZJ = new AtomicBoolean(true);

    public static int LIZJ(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1995467899);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public final BriefAwemeDraft LJFF() {
        return (BriefAwemeDraft) CollectionsKt___CollectionsKt.firstOrNull((List) LJII(1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Integer LJI() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        LIZ(new ALambdaS241S0300000_18(C426570GhI.LIZ("draft_database_service", "草稿v1.5", "查询未转化草稿"), (C426560GhH) new Ref.ObjectRef(), (Ref.ObjectRef<Cursor>) objectRef, (Ref.ObjectRef<Integer>) 56));
        return (Integer) objectRef.element;
    }

    public static final boolean LJ(C425890GgC c425890GgC) {
        if (c425890GgC != null) {
            if (!Intrinsics.areEqual(c425890GgC.LJ(), Boolean.TRUE)) {
                if (!FileUtils.LIZJ(c425890GgC.LIZ()) && !FileUtils.LIZJ(DraftCoverExtKt.LIZLLL(c425890GgC))) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final List<BriefAwemeDraft> LJII(Integer num) {
        ArrayList arrayList = new ArrayList();
        C426560GhH c426560GhHLIZ = C426570GhI.LIZ("draft_database_service", "草稿v1.5", "查询个人可见草稿");
        ALambdaS175S0400000_18 aLambdaS175S0400000_18 = new ALambdaS175S0400000_18(c426560GhHLIZ, (C426560GhH) this, (DraftDatabaseService) arrayList, (List<BriefAwemeDraft>) num, (Integer) 4);
        if (LIZJ.getValue() && num == null) {
            c426560GhHLIZ.LIZJ("DraftDatabaseService [queryVisibleDraft]: on writeDB branch");
            LIZIZ(new ALambdaS893S0100000_9(aLambdaS175S0400000_18, (Function2<? super Aweme, ? super String, Unit>) 714));
            return arrayList;
        }
        c426560GhHLIZ.LIZJ("DraftDatabaseService [queryVisibleDraft]: on readDB branch");
        LIZ(new ALambdaS893S0100000_9(aLambdaS175S0400000_18, (Function2<? super Aweme, ? super String, Unit>) 715));
        return arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftDatabaseService(SQLiteDatabase connection, ReentrantReadWriteLock lock) {
        super(connection, lock);
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(lock, "lock");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c0 A[Catch: all -> 0x01cc, TryCatch #1 {all -> 0x01cc, blocks: (B:32:0x00a0, B:34:0x00a5, B:36:0x00ad, B:40:0x00b6, B:42:0x00c0, B:44:0x00c4, B:57:0x0116, B:59:0x012d, B:61:0x0135, B:63:0x013d, B:65:0x0147, B:66:0x014c, B:69:0x015d, B:71:0x016a, B:73:0x0172, B:75:0x017a, B:77:0x0184, B:84:0x01a1, B:85:0x01a5, B:87:0x01b0, B:89:0x01b6, B:90:0x01be, B:78:0x0187, B:79:0x018e, B:80:0x018f, B:68:0x014f, B:50:0x00e7, B:52:0x00f6, B:53:0x0109, B:55:0x0110), top: B:109:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e7 A[Catch: all -> 0x01cc, TryCatch #1 {all -> 0x01cc, blocks: (B:32:0x00a0, B:34:0x00a5, B:36:0x00ad, B:40:0x00b6, B:42:0x00c0, B:44:0x00c4, B:57:0x0116, B:59:0x012d, B:61:0x0135, B:63:0x013d, B:65:0x0147, B:66:0x014c, B:69:0x015d, B:71:0x016a, B:73:0x0172, B:75:0x017a, B:77:0x0184, B:84:0x01a1, B:85:0x01a5, B:87:0x01b0, B:89:0x01b6, B:90:0x01be, B:78:0x0187, B:79:0x018e, B:80:0x018f, B:68:0x014f, B:50:0x00e7, B:52:0x00f6, B:53:0x0109, B:55:0x0110), top: B:109:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f6 A[Catch: all -> 0x01cc, TryCatch #1 {all -> 0x01cc, blocks: (B:32:0x00a0, B:34:0x00a5, B:36:0x00ad, B:40:0x00b6, B:42:0x00c0, B:44:0x00c4, B:57:0x0116, B:59:0x012d, B:61:0x0135, B:63:0x013d, B:65:0x0147, B:66:0x014c, B:69:0x015d, B:71:0x016a, B:73:0x0172, B:75:0x017a, B:77:0x0184, B:84:0x01a1, B:85:0x01a5, B:87:0x01b0, B:89:0x01b6, B:90:0x01be, B:78:0x0187, B:79:0x018e, B:80:0x018f, B:68:0x014f, B:50:0x00e7, B:52:0x00f6, B:53:0x0109, B:55:0x0110), top: B:109:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0110 A[Catch: all -> 0x01cc, TryCatch #1 {all -> 0x01cc, blocks: (B:32:0x00a0, B:34:0x00a5, B:36:0x00ad, B:40:0x00b6, B:42:0x00c0, B:44:0x00c4, B:57:0x0116, B:59:0x012d, B:61:0x0135, B:63:0x013d, B:65:0x0147, B:66:0x014c, B:69:0x015d, B:71:0x016a, B:73:0x0172, B:75:0x017a, B:77:0x0184, B:84:0x01a1, B:85:0x01a5, B:87:0x01b0, B:89:0x01b6, B:90:0x01be, B:78:0x0187, B:79:0x018e, B:80:0x018f, B:68:0x014f, B:50:0x00e7, B:52:0x00f6, B:53:0x0109, B:55:0x0110), top: B:109:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x014f A[Catch: all -> 0x01cc, TryCatch #1 {all -> 0x01cc, blocks: (B:32:0x00a0, B:34:0x00a5, B:36:0x00ad, B:40:0x00b6, B:42:0x00c0, B:44:0x00c4, B:57:0x0116, B:59:0x012d, B:61:0x0135, B:63:0x013d, B:65:0x0147, B:66:0x014c, B:69:0x015d, B:71:0x016a, B:73:0x0172, B:75:0x017a, B:77:0x0184, B:84:0x01a1, B:85:0x01a5, B:87:0x01b0, B:89:0x01b6, B:90:0x01be, B:78:0x0187, B:79:0x018e, B:80:0x018f, B:68:0x014f, B:50:0x00e7, B:52:0x00f6, B:53:0x0109, B:55:0x0110), top: B:109:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x018f A[Catch: all -> 0x01cc, TryCatch #1 {all -> 0x01cc, blocks: (B:32:0x00a0, B:34:0x00a5, B:36:0x00ad, B:40:0x00b6, B:42:0x00c0, B:44:0x00c4, B:57:0x0116, B:59:0x012d, B:61:0x0135, B:63:0x013d, B:65:0x0147, B:66:0x014c, B:69:0x015d, B:71:0x016a, B:73:0x0172, B:75:0x017a, B:77:0x0184, B:84:0x01a1, B:85:0x01a5, B:87:0x01b0, B:89:0x01b6, B:90:0x01be, B:78:0x0187, B:79:0x018e, B:80:0x018f, B:68:0x014f, B:50:0x00e7, B:52:0x00f6, B:53:0x0109, B:55:0x0110), top: B:109:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01b0 A[Catch: all -> 0x01cc, TryCatch #1 {all -> 0x01cc, blocks: (B:32:0x00a0, B:34:0x00a5, B:36:0x00ad, B:40:0x00b6, B:42:0x00c0, B:44:0x00c4, B:57:0x0116, B:59:0x012d, B:61:0x0135, B:63:0x013d, B:65:0x0147, B:66:0x014c, B:69:0x015d, B:71:0x016a, B:73:0x0172, B:75:0x017a, B:77:0x0184, B:84:0x01a1, B:85:0x01a5, B:87:0x01b0, B:89:0x01b6, B:90:0x01be, B:78:0x0187, B:79:0x018e, B:80:0x018f, B:68:0x014f, B:50:0x00e7, B:52:0x00f6, B:53:0x0109, B:55:0x0110), top: B:109:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01c9  */
    /* JADX WARN: Type inference failed for: r8v2, types: [T, X.0GgC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft LIZLLL(android.database.Cursor r15, kotlin.jvm.functions.Function1 r16) {
        /*
            Method dump skipped, instructions count: 507
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.database.DraftDatabaseService.LIZLLL(android.database.Cursor, kotlin.jvm.functions.Function1):com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft");
    }
}
