package com.facebook.drawee.interfaces;

import android.net.Uri;
import java.util.List;

/* loaded from: classes32.dex */
public interface SimpleDraweeControllerBuilder {
    DraweeController build();

    SimpleDraweeControllerBuilder setCallerContext(Object obj);

    SimpleDraweeControllerBuilder setOldController(DraweeController draweeController);

    SimpleDraweeControllerBuilder setUri(Uri uri);

    SimpleDraweeControllerBuilder setUri(Uri uri, String str, String str2);

    SimpleDraweeControllerBuilder setUri(String str);

    SimpleDraweeControllerBuilder setUris(List<Uri> list);
}
