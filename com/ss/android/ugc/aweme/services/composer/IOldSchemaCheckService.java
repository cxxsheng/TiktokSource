package com.ss.android.ugc.aweme.services.composer;

import android.content.Context;
import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public interface IOldSchemaCheckService {
    boolean needCheckSchema(String str, Uri uri);

    void showCheckDialog(Context context, Function0<Unit> function0);
}
