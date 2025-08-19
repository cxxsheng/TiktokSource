package com.bytedance.android.shopping.api.window;

/* loaded from: classes7.dex */
public final class ProductDetailParam {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public static final class Companion {
        public final ProductDetailParam create(String str, String str2, String str3) {
            return new ProductDetailParam(str, str2, str3);
        }
    }

    public ProductDetailParam(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
