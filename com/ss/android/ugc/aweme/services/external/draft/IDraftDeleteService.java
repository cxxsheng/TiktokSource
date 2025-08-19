package com.ss.android.ugc.aweme.services.external.draft;

import com.ss.android.ugc.aweme.draft.base.BriefAwemeDraft;
import com.ss.android.ugc.aweme.services.external.draft.model.DeleteRequest;

/* loaded from: classes2.dex */
public interface IDraftDeleteService {
    boolean clean(BriefAwemeDraft briefAwemeDraft, DeleteRequest deleteRequest);

    boolean clean(String str, DeleteRequest deleteRequest);

    boolean cleanAll(DeleteRequest deleteRequest);
}
