package com.bytedance.ies.bullet.service.base;

import android.net.Uri;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import java.util.Collection;

/* loaded from: classes26.dex */
public interface IPrefetchV2Service extends IBulletService {

    public static final class DefaultImpls {
    }

    Collection<PrefetchV2Data> getCacheBySchemeV2(Uri uri, String str, boolean z, BulletContext bulletContext);

    void log(String str);

    void prefetch(Uri uri, String str, BulletContext bulletContext);
}
