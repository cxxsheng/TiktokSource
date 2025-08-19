package com.oplus.pantanal.seedling.lifecycle;

import android.content.Context;
import android.os.Bundle;
import com.oplus.pantanal.seedling.bean.SeedlingCard;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public interface ISeedlingCardLifecycle {
    public static final a Companion = a.LIZ;

    public static final class a {
        public static final /* synthetic */ a LIZ = new a();
    }

    void onCardCreate(Context context, SeedlingCard seedlingCard);

    void onDestroy(Context context, SeedlingCard seedlingCard);

    void onHide(Context context, SeedlingCard seedlingCard);

    void onHostChange(Context context, SeedlingCard seedlingCard, JSONObject jSONObject);

    void onShow(Context context, SeedlingCard seedlingCard);

    void onSizeChanged(Context context, SeedlingCard seedlingCard, int i, int i2);

    void onSubscribed(Context context, SeedlingCard seedlingCard);

    void onUnSubscribed(Context context, SeedlingCard seedlingCard);

    void onUpdateData(Context context, SeedlingCard seedlingCard, Bundle bundle);
}
