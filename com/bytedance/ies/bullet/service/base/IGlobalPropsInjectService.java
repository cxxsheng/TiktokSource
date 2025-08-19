package com.bytedance.ies.bullet.service.base;

import android.content.Context;
import android.net.Uri;
import java.util.Map;

/* loaded from: classes15.dex */
public interface IGlobalPropsInjectService {
    Map<String, Object> getStorageValues(Uri uri, Context context);

    Map<String, Object> getUserDomainStorageValues(Uri uri, Context context);
}
