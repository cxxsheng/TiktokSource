package com.ss.android.ugc.aweme.services.external;

import android.content.Context;
import android.graphics.Typeface;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public interface IAVTypeFaceService {
    Object downloadTypefaceByEffectId(Context context, String str, Continuation<? super Boolean> continuation);

    Typeface getTypefaceByFontName(String str);

    void prefetch(Context context);
}
