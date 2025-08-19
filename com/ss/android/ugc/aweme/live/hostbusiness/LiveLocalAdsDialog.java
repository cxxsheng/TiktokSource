package com.ss.android.ugc.aweme.live.hostbusiness;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class LiveLocalAdsDialog extends LiveDouPlusDialog {
    @Override // com.ss.android.ugc.aweme.live.hostbusiness.LiveDouPlusDialog
    public boolean interceptMaskTouch() {
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveLocalAdsDialog(Context context, String url) {
        super(context, url);
        Intrinsics.checkNotNullParameter(url, "url");
    }
}
