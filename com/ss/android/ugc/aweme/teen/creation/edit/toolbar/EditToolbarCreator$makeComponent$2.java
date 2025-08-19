package com.ss.android.ugc.aweme.teen.creation.edit.toolbar;

import com.ss.android.ugc.aweme.teen.creation.api.TeenCreationSettings;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes22.dex */
public final /* synthetic */ class EditToolbarCreator$makeComponent$2 extends FunctionReferenceImpl implements Function0<Boolean> {
    public EditToolbarCreator$makeComponent$2(Object obj) {
        super(0, obj, TeenCreationSettings.class, "showInfoSticker", "showInfoSticker()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(((TeenCreationSettings) this.receiver).showInfoSticker());
    }
}
