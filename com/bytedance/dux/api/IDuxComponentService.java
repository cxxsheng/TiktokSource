package com.bytedance.dux.api;

import android.app.Activity;
import android.content.Context;
import com.bytedance.dux.token.FontModeToken;
import com.google.gson.JsonObject;
import kotlin.Pair;

/* loaded from: classes14.dex */
public interface IDuxComponentService {
    int LIZIZ(Context context);

    boolean LIZJ();

    int LIZLLL(Context context);

    Pair<Boolean, Boolean> LJ(String str);

    boolean LJFF();

    boolean LJI(String str);

    Pair<Boolean, JsonObject> LJII(String str);

    Activity getActivity();

    FontModeToken getFontMode();

    String getHostGeckoAccessKey();

    boolean isDebugMode();

    boolean isPad();
}
