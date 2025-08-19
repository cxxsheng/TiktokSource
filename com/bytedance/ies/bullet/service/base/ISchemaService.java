package com.bytedance.ies.bullet.service.base;

import com.bytedance.ies.bullet.service.base.api.IBulletService;
import java.util.List;
import kotlin.Deprecated;

@Deprecated(message = "Only for LuckyCat plugin")
/* loaded from: classes17.dex */
public interface ISchemaService extends IBulletService {

    public static final class DefaultImpls {
    }

    ChannelBundleModel extractDetailFromPrefix(String str, List<String> list);

    ISchemaConfig getConfig();
}
