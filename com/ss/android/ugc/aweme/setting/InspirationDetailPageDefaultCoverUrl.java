package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("inspiration_detail_page_default_cover_url")
/* loaded from: classes.dex */
public final class InspirationDetailPageDefaultCoverUrl {
    public static final InspirationDetailPageDefaultCoverUrl INSTANCE = new InspirationDetailPageDefaultCoverUrl();

    @Group(isDefault = true, value = "默认")
    public static final String DEFAULT = "https://p3.douyinpic.com/obj/aweme-server-static-resource/inspiration_detail_page_default_cover.png";
    public static final Lazy value$delegate = LazyKt__LazyJVMKt.lazy((InspirationDetailPageDefaultCoverUrl$value$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.setting.InspirationDetailPageDefaultCoverUrl$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("inspiration_detail_page_default_cover_url", "https://p3.douyinpic.com/obj/aweme-server-static-resource/inspiration_detail_page_default_cover.png");
        }
    });

    public final String getValue() {
        return (String) value$delegate.getValue();
    }
}
