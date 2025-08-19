package com.ss.android.ugc.aweme.services.external.draft;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.external.draft.model.CreationSaveRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public interface IDraftSaveService {
    /* renamed from: saveCreationDraft-0E7RQCE, reason: not valid java name */
    <T extends BaseShortVideoContext> Object mo959saveCreationDraft0E7RQCE(T t2, CreationSaveRequest creationSaveRequest, Continuation<? super Result<? extends AwemeDraft>> continuation);

    /* renamed from: saveDraft-0E7RQCE, reason: not valid java name */
    <T extends BaseShortVideoContext> Object mo960saveDraft0E7RQCE(T t2, SaveRequest saveRequest, Continuation<? super Result<? extends AwemeDraft>> continuation);

    /* renamed from: updateDraft-0E7RQCE, reason: not valid java name */
    Object mo961updateDraft0E7RQCE(AwemeDraft awemeDraft, SaveRequest saveRequest, Continuation<? super Result<? extends AwemeDraft>> continuation);

    /* renamed from: updateDraft-0E7RQCE, reason: not valid java name */
    Object mo962updateDraft0E7RQCE(String str, SaveRequest saveRequest, Continuation<? super Result<? extends AwemeDraft>> continuation);
}
