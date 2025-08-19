package com.bytedance.android.shopping.data.api;

import android.content.Context;
import androidx.fragment.app.Fragment;
import java.util.Map;
import kotlin.Pair;
import org.json.JSONObject;

/* loaded from: classes45.dex */
public interface IECCartService {
    Pair<Boolean, String> LIZ(Context context, JSONObject jSONObject);

    Fragment getCartFragmentInstance(Context context, Map<String, String> map);
}
