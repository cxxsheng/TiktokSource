package com.ss.android.ugc.aweme.draft.api;

import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public interface IDraftSaveComponent {
    boolean saveDraft(AwemeDraft awemeDraft, DraftVisibility draftVisibility);

    boolean saveDraft(String str, Function1<? super AwemeDraft, Unit> function1);
}
