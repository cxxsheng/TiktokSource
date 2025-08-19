package com.bytedance.im.core.internal.db.splitdb.dao;

import O.O;
import android.content.ContentValues;
import android.text.TextUtils;
import com.bytedance.im.core.db.wrapper.ICursor;
import com.bytedance.im.core.internal.db.IMMsgDao;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMMsgDao;
import com.bytedance.im.core.internal.db.splitdb.proxy.IMMessageDBProxy;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* loaded from: classes37.dex */
public final class SplitDbIMMsgDao$updateMessageAfterRestored$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ String $cid;
    public final /* synthetic */ ContentValues $contentValues;
    public final /* synthetic */ Ref.ObjectRef<Set<Long>> $existingIds;
    public final /* synthetic */ List<Long> $messageIds;
    public final /* synthetic */ HashSet<Long> $notInDbIds;
    public final /* synthetic */ String $tableName;
    public final /* synthetic */ String $whereClause;
    public final /* synthetic */ SplitDbIMMsgDao this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitDbIMMsgDao$updateMessageAfterRestored$1(SplitDbIMMsgDao splitDbIMMsgDao, String str, String str2, ContentValues contentValues, String str3, List<Long> list, Ref.ObjectRef<Set<Long>> objectRef, HashSet<Long> hashSet) {
        super(0);
        this.this$0 = splitDbIMMsgDao;
        this.$cid = str;
        this.$tableName = str2;
        this.$contentValues = contentValues;
        this.$whereClause = str3;
        this.$messageIds = list;
        this.$existingIds = objectRef;
        this.$notInDbIds = hashSet;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.util.HashSet, java.util.HashSet<java.lang.Long>] */
    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        IMMessageDBProxy iMMessageDBProxy = this.this$0.getIMMessageDBProxy();
        String str = this.$cid;
        String str2 = this.$tableName;
        ContentValues contentValues = this.$contentValues;
        String str3 = this.$whereClause;
        List<Long> list = this.$messageIds;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).longValue()));
        }
        if (iMMessageDBProxy.J3(contentValues, str, str2, str3, (String[]) arrayList.toArray(new String[0])) < this.$messageIds.size()) {
            String strC = O.C("SELECT ", IMMsgDao.DBMsgColumn.COLUMN_SERVER_ID.key, " FROM ", this.$tableName, " WHERE ", SplitDbIMMsgDao.DBMsgColumn.COLUMN_SERVER_ID.getKey(), " IN (", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, Collections.nCopies(this.$messageIds.size(), "?")), ")");
            Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
            IMMessageDBProxy iMMessageDBProxy2 = this.this$0.getIMMessageDBProxy();
            String str4 = this.$cid;
            List<Long> list2 = this.$messageIds;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(String.valueOf(((Number) it2.next()).longValue()));
            }
            ICursor iCursorH3 = iMMessageDBProxy2.H3(str4, strC, (String[]) arrayList2.toArray(new String[0]));
            if (iCursorH3 != null) {
                while (iCursorH3.moveToNext()) {
                    this.$existingIds.element.add(Long.valueOf(iCursorH3.getLong(0)));
                }
            }
            if (!this.$existingIds.element.isEmpty()) {
                this.$notInDbIds.removeAll(this.$existingIds.element);
            }
        } else {
            Ref.ObjectRef<Set<Long>> objectRef = this.$existingIds;
            ?? r0 = this.$notInDbIds;
            objectRef.element = r0;
            r0.clear();
        }
        return Unit.INSTANCE;
    }
}
