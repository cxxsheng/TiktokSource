package com.bytedance.novel.open_novel_api.profile;

import android.app.Activity;
import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public interface INovelProfileService {
    boolean LIZ();

    boolean LIZIZ();

    void LIZJ(Context context, JSONObject jSONObject, Function2<? super Boolean, Object, Unit> function2);

    void LIZLLL();

    void deleteBookFormCollection(Activity activity, String str, int i, Function1<? super Boolean, Unit> function1);

    boolean goToCollectSubTab(Context context, String str);
}
