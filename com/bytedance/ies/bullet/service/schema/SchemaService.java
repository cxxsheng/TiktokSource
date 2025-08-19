package com.bytedance.ies.bullet.service.schema;

import X.C1526830pj4;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.model.RLChannelBundleModel;
import com.bytedance.ies.bullet.service.base.ChannelBundleModel;
import com.bytedance.ies.bullet.service.base.ISchemaConfig;
import com.bytedance.ies.bullet.service.base.ISchemaService;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "Only for LuckyCat plugin")
/* loaded from: classes26.dex */
public class SchemaService extends BaseBulletService implements ISchemaService {
    public static final C1526830pj4 Companion = new Object() { // from class: X.0pj4
    };
    public final ISchemaConfig config;

    @Override // com.bytedance.ies.bullet.service.base.ISchemaService
    public ISchemaConfig getConfig() {
        return this.config;
    }

    public SchemaService(ISchemaConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
    }

    @Override // com.bytedance.ies.bullet.service.base.ISchemaService
    public ChannelBundleModel extractDetailFromPrefix(String url, List<String> list) {
        Intrinsics.checkNotNullParameter(url, "url");
        RLChannelBundleModel channelBundle = ResourceLoader.INSTANCE.with(getBid(), "default_bid").parseChannelBundle(url);
        if (channelBundle == null) {
            channelBundle = new RLChannelBundleModel("", "", false);
        }
        return new ChannelBundleModel(channelBundle.getChannel(), channelBundle.getBundlePath(), channelBundle.getValid());
    }
}
