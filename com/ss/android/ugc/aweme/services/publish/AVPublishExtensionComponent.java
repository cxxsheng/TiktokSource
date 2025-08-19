package com.ss.android.ugc.aweme.services.publish;

import X.C16YZ;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;

/* loaded from: classes38.dex */
public interface AVPublishExtensionComponent extends LifecycleOwner {
    C16YZ dataContainer();

    Context getComponentContext();

    IAVMentionEditText mentionEditText();

    void mobPoiLoadEnd();

    void mobPoiLoadStart();
}
