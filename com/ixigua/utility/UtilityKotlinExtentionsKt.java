package com.ixigua.utility;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import com.bytedance.common.utility.UIUtils;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class UtilityKotlinExtentionsKt {
    public static final Activity safeCastActivity(Context context) {
        return XGUIUtils.safeCastActivity(context);
    }

    public static final void setVisibilityGone(View view) {
        UIUtils.setViewVisibility(view, 8);
    }

    public static final void setVisibilityInVisible(View view) {
        UIUtils.setViewVisibility(view, 4);
    }

    public static final void setVisibilityVisible(View view) {
        UIUtils.setViewVisibility(view, 0);
    }

    public static final int getDpInt(int i) {
        Application application = GlobalContext.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(application, "GlobalContext.getApplication()");
        Resources resources = application.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "GlobalContext.getApplication().resources");
        return (int) ((resources.getDisplayMetrics().density * i) + 0.5f);
    }

    public static final int getSpInt(int i) {
        Application application = GlobalContext.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(application, "GlobalContext.getApplication()");
        Resources resources = application.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "GlobalContext.getApplication().resources");
        return (int) TypedValue.applyDimension(2, i, resources.getDisplayMetrics());
    }

    public static final int getDpInt(float f) {
        Application application = GlobalContext.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(application, "GlobalContext.getApplication()");
        Resources resources = application.getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "GlobalContext.getApplication().resources");
        return (int) ((resources.getDisplayMetrics().density * f) + 0.5f);
    }

    public static final void forEach(JSONArray jSONArray, Function1<? super JSONObject, Unit> function1) {
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            function1.invoke(jSONArray.optJSONObject(i));
        }
    }

    public static final <T> int findFromIndex(List<? extends T> list, int i, Function1<? super T, Boolean> function1) {
        if (!list.isEmpty() && i < list.size()) {
            int size = list.size();
            while (i < size) {
                if (function1.invoke(list.get(i)).booleanValue()) {
                    return i;
                }
                i++;
            }
        }
        return -1;
    }
}
