package com.ss.android.ugc.aweme.lancet;

import X.C1BQP;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class AdsCommandLancet {
    public Intent buildIntent(Activity activity, Uri uri, String str, String str2, String str3, boolean z) {
        Intent intent = (Intent) Origin.call();
        C1BQP.LJIIJ(intent, uri, "AdsCommandLancet_");
        return intent;
    }

    public Intent buildIntent(Context context, Uri uri, String str, String str2, String str3, boolean z) {
        Intent intent = (Intent) Origin.call();
        C1BQP.LJIIJ(intent, uri, "AdsCommandLancet_");
        return intent;
    }
}
