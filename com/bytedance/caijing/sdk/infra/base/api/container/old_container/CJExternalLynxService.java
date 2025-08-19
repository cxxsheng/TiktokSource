package com.bytedance.caijing.sdk.infra.base.api.container.old_container;

import android.content.Context;
import android.net.Uri;
import com.android.ttcjpaysdk.base.adapter.ICJExternalLynxCardAdapter;
import com.android.ttcjpaysdk.base.service.ICJExternalLynxCardCallback;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes46.dex */
public interface CJExternalLynxService extends ICJService {
    ICJExternalLynxCardAdapter createHybridCard(Context context, Uri uri, ICJExternalLynxCardCallback iCJExternalLynxCardCallback);
}
