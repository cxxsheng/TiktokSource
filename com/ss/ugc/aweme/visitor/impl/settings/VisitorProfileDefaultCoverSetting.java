package com.ss.ugc.aweme.visitor.impl.settings;

import X.C1190950gzK;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@SettingsKey("guest_profile_default_cover_setting")
/* loaded from: classes20.dex */
public final class VisitorProfileDefaultCoverSetting {

    @Group(isDefault = true, value = "默认值")
    public static final C1190950gzK LIZ;
    public static final Lazy LIZIZ;

    static {
        UrlModel urlModel = new UrlModel();
        urlModel.setUri("tos-cn-i-k2zgvza1kd/guest_profile_default_dark_cover.png");
        urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf("https://p3-ky-teen.byteimg.com/tos-cn-i-k2zgvza1kd/guest_profile_default_dark_cover.png~tplv-k2zgvza1kd-image.image"));
        UrlModel urlModel2 = new UrlModel();
        urlModel2.setUri("tos-cn-i-k2zgvza1kd/guest_profile_default_light_cover.png");
        urlModel2.setUrlList(CollectionsKt__CollectionsJVMKt.listOf("https://p3-ky-teen.byteimg.com/tos-cn-i-k2zgvza1kd/guest_profile_default_light_cover.png~tplv-k2zgvza1kd-image.image"));
        LIZ = new C1190950gzK("#21215C", urlModel, "#016FBE", urlModel2);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(1016));
    }
}
