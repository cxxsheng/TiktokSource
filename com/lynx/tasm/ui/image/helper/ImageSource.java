package com.lynx.tasm.ui.image.helper;

import android.content.Context;
import android.net.Uri;
import com.lynx.tasm.base.Assertions;

/* loaded from: classes32.dex */
public class ImageSource {
    public boolean isResource;
    public double mSize;
    public String mSource;
    public Uri mUri;

    public double getSize() {
        return this.mSize;
    }

    public String getSource() {
        return this.mSource;
    }

    public boolean isResource() {
        return this.isResource;
    }

    public Uri getUri() {
        Uri uri = this.mUri;
        Assertions.assertNotNull(uri);
        return uri;
    }

    private Uri computeLocalUri(Context context) {
        this.isResource = true;
        return ResourceDrawableIdHelper.getInstance().getResourceDrawableUri(context, this.mSource);
    }

    private Uri computeUri(Context context) {
        try {
            Uri uri = Uri.parse(this.mSource);
            if (uri.getScheme() == null) {
                return computeLocalUri(context);
            }
            return uri;
        } catch (Exception unused) {
            return computeLocalUri(context);
        }
    }

    public ImageSource(Context context, String str) {
        this(context, str, 0.0d, 0.0d);
    }

    public ImageSource(Context context, String str, double d, double d2) {
        this.mSource = str;
        this.mSize = d * d2;
        this.mUri = computeUri(context);
    }
}
