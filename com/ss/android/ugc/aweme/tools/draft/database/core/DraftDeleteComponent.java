package com.ss.android.ugc.aweme.tools.draft.database.core;

import X.C0TSZ;
import X.C426560GhH;
import X.C426570GhI;
import com.ss.android.ugc.aweme.draft.api.IDraftDeleteComponent;
import com.ss.android.ugc.aweme.tools.draft.database.tables.DraftEntity;
import kotlin.jvm.internal.ALambdaS91S1200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes2.dex */
public final class DraftDeleteComponent extends C0TSZ<DraftEntity> implements IDraftDeleteComponent {
    public static final DraftDeleteComponent LJFF = new DraftDeleteComponent();

    public DraftDeleteComponent() {
        super(DraftEntity.class);
    }

    @Override // com.ss.android.ugc.aweme.draft.api.IDraftDeleteComponent
    public final boolean delete(String draftKey) {
        Intrinsics.checkNotNullParameter(draftKey, "draftKey");
        C426560GhH c426560GhHLIZ = C426570GhI.LIZ(draftKey, "数据库v2", "删除");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        if (draftKey.length() == 0) {
            c426560GhHLIZ.LIZ("Illegal Draft PrimaryKey");
            return false;
        }
        boolean zBooleanValue = ((Boolean) LIZLLL(new ALambdaS91S1200000_9(draftKey, (String) objectRef, (Ref.ObjectRef<String>) c426560GhHLIZ, (C426560GhH) 32))).booleanValue();
        c426560GhHLIZ.LIZ(null);
        return zBooleanValue;
    }
}
