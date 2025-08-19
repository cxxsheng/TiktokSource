package com.bytedance.lighten.core.utils;

import X.C1892630zF4;
import android.view.View;
import com.facebook.drawee.view.DraweeHolder;
import java.util.HashMap;

/* loaded from: classes32.dex */
public final class TagCompat {
    public static Object LIZ(View view) {
        Object obj;
        Object tag = view.getTag();
        if ((tag instanceof TagMap) && (obj = ((HashMap) tag).get("DraweeHolder")) != null) {
            return obj;
        }
        return null;
    }

    public static void LIZIZ(View view, DraweeHolder draweeHolder) {
        Object tag = view.getTag();
        if (tag instanceof TagMap) {
            ((HashMap) tag).put("DraweeHolder", draweeHolder);
        } else {
            view.setTag(new TagMap("DraweeHolder", draweeHolder, null));
        }
    }

    public static class TagMap extends HashMap<String, Object> {
        public TagMap(String str, Object obj, C1892630zF4 c1892630zF4) {
            put(str, obj);
        }
    }
}
