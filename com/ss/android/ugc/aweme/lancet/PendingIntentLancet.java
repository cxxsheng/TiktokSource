package com.ss.android.ugc.aweme.lancet;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import me.ele.lancet.base.Origin;

/* loaded from: classes3.dex */
public class PendingIntentLancet {
    public static PendingIntent getActivity(Context context, int i, Intent intent, int i2) {
        if (intent == null) {
            return (PendingIntent) Origin.call();
        }
        DeepLinkServiceImpl.LIZ().tryConvertToImplicitIntent(intent);
        return (PendingIntent) Origin.call();
    }

    public static PendingIntent getActivity(Context context, int i, Intent intent, int i2, Bundle bundle) {
        if (intent == null) {
            return (PendingIntent) Origin.call();
        }
        DeepLinkServiceImpl.LIZ().tryConvertToImplicitIntent(intent);
        return (PendingIntent) Origin.call();
    }
}
