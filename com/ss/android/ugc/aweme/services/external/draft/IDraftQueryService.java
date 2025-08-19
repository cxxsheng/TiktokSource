package com.ss.android.ugc.aweme.services.external.draft;

import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.external.draft.model.RestoreRequest;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import java.util.List;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public interface IDraftQueryService {
    AwemeDraft queryDraft(String str, RestoreRequest restoreRequest);

    <T extends BriefAwemeDraft> List<T> queryDrafts(Class<T> cls, RestoreRequest restoreRequest);

    List<AwemeDraft> queryMomentDraft();

    <T extends BriefAwemeDraft> List<T> queryVisibleDrafts(Class<T> cls, RestoreRequest restoreRequest);

    /* renamed from: restoreDraft-0E7RQCE, reason: not valid java name */
    <T extends BaseShortVideoContext> Object mo958restoreDraft0E7RQCE(AwemeDraft awemeDraft, RestoreRequest restoreRequest, Continuation<? super Result<? extends T>> continuation);
}
