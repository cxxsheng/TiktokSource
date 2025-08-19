package com.ss.android.ugc.aweme.autoretry;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import java.util.UUID;

/* loaded from: classes10.dex */
public final class RetryFakeCreationData extends CreationData {
    public RetryFakeCreationData() {
        getEditContextModel().setCreationId(UUID.randomUUID().toString());
    }
}
