package com.lynx.tasm.loader;

import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Base64;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.fontface.FontFace;
import com.lynx.tasm.utils.TypefaceUtils;

/* loaded from: classes46.dex */
public class LynxFontFaceLoader {
    public static Loader sLoader = new Loader() { // from class: com.lynx.tasm.loader.LynxFontFaceLoader.1
    };

    public static Loader getLoader(LynxContext lynxContext) {
        if (lynxContext.getFontLoader() != null) {
            return lynxContext.getFontLoader();
        }
        return sLoader;
    }

    public static void setLoader(Loader loader) {
        if (loader == null) {
            sLoader = new Loader() { // from class: com.lynx.tasm.loader.LynxFontFaceLoader.2
            };
        } else {
            sLoader = loader;
        }
    }

    /* loaded from: classes21.dex */
    public static abstract class Loader {
        public void reportException(LynxContext lynxContext, String str) {
            lynxContext.reportResourceError(str);
        }

        public final Typeface loadFontFace(LynxContext lynxContext, FontFace.TYPE type, String str) {
            return onLoadFontFace(lynxContext, type, str);
        }

        public Typeface onLoadFontFace(LynxContext lynxContext, FontFace.TYPE type, String str) {
            if (!TextUtils.isEmpty(str) && type != FontFace.TYPE.LOCAL) {
                int iIndexOf = str.indexOf("base64,");
                if (str.startsWith("data:") && iIndexOf != -1) {
                    try {
                        return TypefaceUtils.createFromBytes(lynxContext, Base64.decode(str.substring(iIndexOf + 7), 0));
                    } catch (Exception e) {
                        lynxContext.reportResourceError(30203, str, "font", e.getMessage());
                    }
                }
            }
            return null;
        }
    }
}
