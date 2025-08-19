package com.ss.android.ugc.aweme.services.closefriends;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;

/* loaded from: classes5.dex */
public interface IMomentPublishStateService {
    void addPublishStateTask(int i, AwemeDraft awemeDraft, CreateBaseAwemeResponse createBaseAwemeResponse);

    public static final class DefaultImpls {
        public static /* synthetic */ void addPublishStateTask$default(IMomentPublishStateService iMomentPublishStateService, int i, AwemeDraft awemeDraft, CreateBaseAwemeResponse createBaseAwemeResponse, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 4) != 0) {
                    createBaseAwemeResponse = null;
                }
                iMomentPublishStateService.addPublishStateTask(i, awemeDraft, createBaseAwemeResponse);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addPublishStateTask");
        }
    }
}
