package com.ss.android.ugc.aweme.tools.draft.database.core;

import X.C0TSZ;
import X.C1793080weV;
import X.C426560GhH;
import X.C426570GhI;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import bytekn.foundation.concurrent.lock.AtomicBoolean;
import com.ss.android.ugc.aweme.draft.api.IDraftQueryComponent;
import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.tools.draft.database.tables.DraftEntity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS50S1300000_18;
import kotlin.jvm.internal.ALambdaS69S1000000_18;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes2.dex */
public final class DraftQueryComponent extends C0TSZ<DraftEntity> implements IDraftQueryComponent {
    public static final DraftQueryComponent LJFF = new DraftQueryComponent();
    public static final AtomicBoolean LJI = new AtomicBoolean(true);

    public DraftQueryComponent() {
        super(DraftEntity.class);
    }

    @Override // com.ss.android.ugc.aweme.draft.api.IDraftQueryComponent
    public final AwemeDraft queryCheckPointDraft() {
        return (AwemeDraft) LIZJ(AFLambdaS375S0000000_18.get$arr$(178));
    }

    @Override // com.ss.android.ugc.aweme.draft.api.IDraftQueryComponent
    public final AwemeDraft queryEntranceDraft() {
        return (AwemeDraft) CollectionsKt___CollectionsKt.firstOrNull(LJFF(AwemeDraft.class, 1, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.draft.api.IDraftQueryComponent
    public final Integer queryLegacyDraftCount() {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        LIZJ(new ALambdaS50S1300000_18(C426570GhI.LIZ("draft_service_v2", "数据库v2", "查询遗留草稿数量"), (C426560GhH) "count", (String) new Ref.ObjectRef(), (Ref.ObjectRef<Cursor>) objectRef, (Ref.ObjectRef<Integer>) 5));
        return (Integer) objectRef.element;
    }

    @Override // com.ss.android.ugc.aweme.draft.api.IDraftQueryComponent
    public final <T extends BriefAwemeDraft> List<T> queryVisibleDrafts(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return LJFF(clazz, null, null);
    }

    @Override // com.ss.android.ugc.aweme.draft.api.IDraftQueryComponent
    public final AwemeDraft queryDraft(String primaryKey) {
        Intrinsics.checkNotNullParameter(primaryKey, "primaryKey");
        return (AwemeDraft) LIZJ(new ALambdaS69S1000000_18(primaryKey, 14));
    }

    @Override // com.ss.android.ugc.aweme.draft.api.IDraftQueryComponent
    public final <T extends BriefAwemeDraft> List<T> queryDrafts(Class<T> clazz, Function1<? super BriefAwemeDraft, Boolean> function1) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return LJFF(clazz, null, function1);
    }

    public final <T extends BriefAwemeDraft> List<T> LJFF(Class<T> cls, final Integer num, final Function1<? super BriefAwemeDraft, Boolean> function1) {
        final ArrayList arrayList = new ArrayList();
        final boolean zAreEqual = Intrinsics.areEqual(cls, BriefAwemeDraft.class);
        Function2<SQLiteDatabase, C1793080weV, Unit> function2 = new Function2<SQLiteDatabase, C1793080weV, Unit>() { // from class: com.ss.android.ugc.aweme.tools.draft.database.core.DraftQueryComponent$queryVisibleDraft$queryTask$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x00b1 A[Catch: all -> 0x00d1, TryCatch #0 {all -> 0x00d1, blocks: (B:13:0x006a, B:15:0x0073, B:17:0x0079, B:26:0x0095, B:28:0x00a1, B:30:0x00a6, B:36:0x00b9, B:40:0x00c5, B:23:0x008e, B:33:0x00b1), top: B:57:0x006a, outer: #3 }] */
            /* JADX WARN: Removed duplicated region for block: B:54:0x00f3  */
            @Override // kotlin.jvm.functions.Function2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(android.database.sqlite.SQLiteDatabase r14, X.C1793080weV r15) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
                /*
                    Method dump skipped, instructions count: 260
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.database.core.DraftQueryComponent$queryVisibleDraft$queryTask$1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
            }
        };
        if (LJI.getValue() && num == null) {
            LIZLLL(new ALambdaS893S0100000_9(function2, (Function2<? super Aweme, ? super String, Unit>) 716));
            return arrayList;
        }
        LIZJ(new ALambdaS893S0100000_9(function2, (Function2<? super Aweme, ? super String, Unit>) 717));
        return arrayList;
    }
}
