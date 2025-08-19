package com.ss.android.ugc.aweme.draft.api;

import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes52.dex */
public interface IDraftQueryComponent {
    AwemeDraft queryCheckPointDraft();

    AwemeDraft queryDraft(String str);

    <T extends BriefAwemeDraft> List<T> queryDrafts(Class<T> cls, Function1<? super BriefAwemeDraft, Boolean> function1);

    AwemeDraft queryEntranceDraft();

    Integer queryLegacyDraftCount();

    <T extends BriefAwemeDraft> List<T> queryVisibleDrafts(Class<T> cls);
}
