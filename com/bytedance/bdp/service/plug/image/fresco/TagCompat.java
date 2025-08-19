package com.bytedance.bdp.service.plug.image.fresco;

import X.C1892770zFI;
import android.view.View;
import com.facebook.drawee.view.DraweeHolder;
import java.util.HashMap;

/* loaded from: classes32.dex */
public final class TagCompat {
    public static void LIZ(View view, DraweeHolder draweeHolder) {
        if (view != null) {
            Object tag = view.getTag();
            if (tag instanceof TagMap) {
                ((HashMap) tag).put("DraweeHolder", draweeHolder);
            } else {
                view.setTag(new TagMap("DraweeHolder", draweeHolder, null));
            }
        }
    }

    public static class TagMap extends HashMap<String, Object> {
        public TagMap(String str, Object obj, C1892770zFI c1892770zFI) {
            put(str, obj);
        }
    }
}
