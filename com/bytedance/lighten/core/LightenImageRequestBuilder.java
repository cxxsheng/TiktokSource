package com.bytedance.lighten.core;

import X.C1663380tHJ;
import X.C1664500tJ7;
import X.C1664810tJc;
import X.C1892360zEd;
import X.C1892590zF0;
import X.C552730LfI;
import X.InterfaceC1890380zBR;
import X.InterfaceC1892800zFL;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.core.listener.ITransform;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.core.listener.ImageDownloadListener;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Executor;

/* loaded from: classes32.dex */
public class LightenImageRequestBuilder {
    public static final LightenImageRequestBuilder LJJJZ;
    public Uri LIZ;
    public Uri LIZIZ;
    public final Object LIZJ;
    public Context LIZLLL;
    public boolean LJ;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public Drawable LJIIZILJ;
    public ScaleType LJIJ;
    public Drawable LJIJJ;
    public ScaleType LJIJJLI;
    public Bitmap.Config LJIL;
    public boolean LJJ;
    public ScaleType LJJI;
    public CircleOptions LJJIFFI;
    public BlurOptions LJJII;
    public C1664810tJc LJJIII;
    public C1892590zF0 LJJIIJ;
    public ImagePiplinePriority LJJIIJZLJL;
    public String LJJIIZ;
    public Executor LJJIIZI;
    public ISmartImageView LJJIJIIJI;
    public ImageView LJJIJIIJIL;
    public ImageDisplayListener LJJIJIL;
    public ImageDownloadListener LJJIJL;
    public ImageLoadListener LJJIJLIJ;
    public boolean LJJIL;
    public boolean LJJIZ;
    public boolean LJJJ;
    public BaseImageUrlModel LJJJI;
    public InterfaceC1890380zBR LJJJJ;
    public boolean LJJJJIZL;
    public boolean LJJJJJL;
    public boolean LJJJJL;
    public C552730LfI LJJJJLI;
    public C1664500tJ7 LJJJJZ;
    public boolean LJJJJZI;
    public boolean LJJJLIIL;
    public boolean LJJJLL;
    public C1663380tHJ LJJJLZIJ;
    public boolean LJFF = true;
    public int LJI = -1;
    public int LJIIJ = -1;
    public int LJIIJJI = -1;
    public float LJIIL = -1.0f;
    public int LJIILIIL = -1;
    public int LJIILJJIL = -1;
    public int LJIILL = -1;
    public int LJIILLIIL = -1;
    public int LJIJI = -1;
    public CacheChoice LJJIJ = CacheChoice.DEFAULT;
    public int LJJJIL = -1;
    public String LJJJJI = null;
    public InterfaceC1892800zFL LJJJJJ = null;
    public final int LJJJJLL = -1;

    public final void LIZJ() {
        this.LJJIL = true;
        this.LJI = 1;
    }

    static {
        LightenImageRequestBuilder lightenImageRequestBuilder = new LightenImageRequestBuilder(new BaseImageUrlModel(Collections.emptyList()));
        lightenImageRequestBuilder.LIZ = Uri.parse("");
        LJJJZ = lightenImageRequestBuilder;
    }

    public final void LIZIZ() {
        C1892360zEd c1892360zEdLIZ = LIZ();
        if (Lighten.LIZLLL && c1892360zEdLIZ != null) {
            c1892360zEdLIZ.LJJJLIIL = ImageRequestType.DOWNLOAD;
            Lighten.LIZ.download(c1892360zEdLIZ);
        }
    }

    public void display() {
        if (this.LJJIJIIJI == null && this.LJJIJIIJIL == null) {
            throw new IllegalArgumentException("Lighten:needs SmartImageView to display, use with(view)");
        }
        C1892360zEd c1892360zEdLIZ = LIZ();
        if (Lighten.LIZLLL && c1892360zEdLIZ != null) {
            c1892360zEdLIZ.LJJJLIIL = ImageRequestType.DISPLAY;
            Lighten.LIZ.display(c1892360zEdLIZ);
        }
    }

    public void loadBitmap() {
        C1892360zEd c1892360zEdLIZ = LIZ();
        if (Lighten.LIZLLL && c1892360zEdLIZ != null) {
            c1892360zEdLIZ.LJJJLIIL = ImageRequestType.LOAD_BITMAP;
            Lighten.LIZ.loadBitmap(c1892360zEdLIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1892360zEd LIZ() {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.lighten.core.LightenImageRequestBuilder.LIZ():X.0zEd");
    }

    public LightenImageRequestBuilder actualImageScaleType(ScaleType scaleType) {
        this.LJJI = scaleType;
        return this;
    }

    public LightenImageRequestBuilder autoPlayAnimations(boolean z) {
        this.LJ = z;
        return this;
    }

    public LightenImageRequestBuilder bitmapConfig(Bitmap.Config config) {
        this.LJIL = config;
        return this;
    }

    public LightenImageRequestBuilder blur(BlurOptions blurOptions) {
        this.LJJII = blurOptions;
        return this;
    }

    public LightenImageRequestBuilder circle(CircleOptions circleOptions) {
        this.LJJIFFI = circleOptions;
        return this;
    }

    public LightenImageRequestBuilder into(ISmartImageView iSmartImageView) {
        this.LJJIJIIJI = iSmartImageView;
        return this;
    }

    public LightenImageRequestBuilder intoImageView(ImageView imageView) {
        this.LJJIJIIJIL = imageView;
        return this;
    }

    public LightenImageRequestBuilder placeholder(int i) {
        this.LJIILL = i;
        return this;
    }

    public LightenImageRequestBuilder with(Context context) {
        this.LIZLLL = context;
        return this;
    }

    public LightenImageRequestBuilder callerId(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.LJJIIZ = str;
        }
        return this;
    }

    public LightenImageRequestBuilder transform(ITransform iTransform) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(iTransform);
        this.LJJIIJ = new C1892590zF0(arrayList);
        return this;
    }

    public final void LIZLLL(int[] iArr) {
        if (iArr.length == 2) {
            this.LJIILIIL = iArr[0];
            this.LJIILJJIL = iArr[1];
            return;
        }
        throw new IllegalArgumentException("Lighten:the array size must be 2, first is width, second is height");
    }

    public void download(ImageDownloadListener imageDownloadListener) {
        this.LJJIJL = imageDownloadListener;
        C1892360zEd c1892360zEdLIZ = LIZ();
        if (Lighten.LIZLLL && c1892360zEdLIZ != null) {
            c1892360zEdLIZ.LJJJLIIL = ImageRequestType.DOWNLOAD;
            Lighten.LIZ.download(c1892360zEdLIZ);
        }
    }

    public void loadBitmap(ImageLoadListener imageLoadListener) {
        this.LJJIJLIJ = imageLoadListener;
        C1892360zEd c1892360zEdLIZ = LIZ();
        if (Lighten.LIZLLL && c1892360zEdLIZ != null) {
            c1892360zEdLIZ.LJJJLIIL = ImageRequestType.LOAD_BITMAP;
            Lighten.LIZ.loadBitmap(c1892360zEdLIZ);
        }
    }

    public LightenImageRequestBuilder(Uri uri) {
        this.LIZ = uri;
    }

    public LightenImageRequestBuilder(BaseImageUrlModel baseImageUrlModel) {
        this.LJJJI = baseImageUrlModel;
    }

    public void display(ImageDisplayListener imageDisplayListener) {
        if (this.LJJIJIIJI == null && this.LJJIJIIJIL == null) {
            throw new IllegalArgumentException("Lighten:needs SmartImageView to display, use with(view)");
        }
        this.LJJIJIL = imageDisplayListener;
        C1892360zEd c1892360zEdLIZ = LIZ();
        if (Lighten.LIZLLL && c1892360zEdLIZ != null) {
            c1892360zEdLIZ.LJJJLIIL = ImageRequestType.DISPLAY;
            Lighten.LIZ.display(c1892360zEdLIZ);
        }
    }

    public LightenImageRequestBuilder(Object obj) {
        this.LIZJ = obj;
    }

    public LightenImageRequestBuilder(String str) {
        this.LIZ = Uri.parse(str);
    }

    public LightenImageRequestBuilder resize(int i, int i2) {
        this.LJIIJ = i;
        this.LJIIJJI = i2;
        return this;
    }
}
