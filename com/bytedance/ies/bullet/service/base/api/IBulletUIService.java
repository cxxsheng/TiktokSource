package com.bytedance.ies.bullet.service.base.api;

import android.content.Context;
import android.net.Uri;

/* loaded from: classes26.dex */
public interface IBulletUIService extends IBulletService {

    public static final class DefaultImpls {
    }

    boolean show(Context context, Uri uri, UIShowConfig uIShowConfig);
}
