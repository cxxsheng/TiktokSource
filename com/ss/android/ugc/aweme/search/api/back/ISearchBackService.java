package com.ss.android.ugc.aweme.search.api.back;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public interface ISearchBackService {
    boolean LIZ(Activity activity);

    boolean backPressed(Context context);

    Map<String, String> getEventParams();

    boolean isDataEmpty();

    boolean isNeedShowBackDialog();

    void parseUri(Context context, Uri uri);

    void showBackDialog(Context context, Function1<? super String, Unit> function1);
}
