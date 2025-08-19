package com.ss.android.ugc.aweme.deeplink;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import java.util.Map;

/* loaded from: classes52.dex */
public interface DeeplinkHandlerV2 {
    Bundle buildExtra(Context context, Map<String, ? extends Object> map, String str, IntentWriteProxy intentWriteProxy);

    boolean checkSafety(Uri uri, Map<String, ? extends Object> map);

    String selectTag(Context context, Map<String, ? extends Object> map);
}
