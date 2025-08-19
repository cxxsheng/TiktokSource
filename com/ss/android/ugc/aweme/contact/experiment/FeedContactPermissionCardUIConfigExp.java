package com.ss.android.ugc.aweme.contact.experiment;

import X.C19352210gf;
import X.C20958082v;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("feed_contact_permission_card_ui_config")
/* loaded from: classes33.dex */
public final class FeedContactPermissionCardUIConfigExp {
    public static final C19352210gf LIZ;

    @Group(isDefault = true, value = "默认配置")
    public static final Object LIZIZ;
    public static final Lazy LIZJ;

    public static C19352210gf LIZ() {
        return (C19352210gf) LIZJ.getValue();
    }

    static {
        C19352210gf c19352210gf = new C19352210gf("https://p3.douyinpic.com/aweme-client-static-resource/feed-contact-permission-card-background.png~tplv-obj.image", "https://p3.douyinpic.com/aweme-client-static-resource/feed-contact-permission-card-image-2.png~tplv-obj.image", "推荐通讯录朋友", "授权通讯录后，将为你推荐通讯录中的朋友，或向他们推荐你。你可以在隐私设置中更改授权。", "开启推荐", "以后再说");
        LIZ = c19352210gf;
        LIZIZ = new C20958082v().LIZ(c19352210gf);
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(169));
    }
}
