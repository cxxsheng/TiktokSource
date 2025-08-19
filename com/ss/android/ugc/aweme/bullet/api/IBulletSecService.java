package com.ss.android.ugc.aweme.bullet.api;

import android.net.Uri;

/* loaded from: classes26.dex */
public interface IBulletSecService {
    Uri checkSchemaSecurity(Uri uri);

    boolean getShouldResetPageUrlWhenErrorSettings();
}
