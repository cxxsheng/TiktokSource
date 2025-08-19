package com.ss.android.ugc.aweme.services.external.draft.model;

import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class SaveRequestKt {
    public static final CreationSaveRequest creationSave(DraftSaveFrom saveFrom, Function1<? super CreationSaveRequest, Unit> block) {
        Intrinsics.checkNotNullParameter(saveFrom, "saveFrom");
        Intrinsics.checkNotNullParameter(block, "block");
        CreationSaveRequest creationSaveRequest = new CreationSaveRequest(saveFrom);
        block.invoke(creationSaveRequest);
        return creationSaveRequest;
    }

    public static final InvisibleSaveRequest invisibleSave(DraftSaveFrom saveFrom, Function1<? super InvisibleSaveRequest, Unit> block) {
        Intrinsics.checkNotNullParameter(saveFrom, "saveFrom");
        Intrinsics.checkNotNullParameter(block, "block");
        InvisibleSaveRequest invisibleSaveRequest = new InvisibleSaveRequest(saveFrom);
        block.invoke(invisibleSaveRequest);
        return invisibleSaveRequest;
    }

    public static final SaveRequest save(DraftSaveFrom saveFrom, Function1<? super SaveRequest, Unit> block) {
        Intrinsics.checkNotNullParameter(saveFrom, "saveFrom");
        Intrinsics.checkNotNullParameter(block, "block");
        SaveRequest saveRequest = new SaveRequest(saveFrom);
        block.invoke(saveRequest);
        return saveRequest;
    }

    public static final VisibleSaveRequest visibleSave(DraftSaveFrom saveFrom, Function1<? super VisibleSaveRequest, Unit> block) {
        Intrinsics.checkNotNullParameter(saveFrom, "saveFrom");
        Intrinsics.checkNotNullParameter(block, "block");
        VisibleSaveRequest visibleSaveRequest = new VisibleSaveRequest(saveFrom);
        block.invoke(visibleSaveRequest);
        return visibleSaveRequest;
    }
}
