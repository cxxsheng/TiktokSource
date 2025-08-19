package com.ss.android.ugc.aweme.tools.albumtemplate.experiments;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("album_select_template_zlink")
/* loaded from: classes17.dex */
public final class TemplateDownloadSettings {

    @Group(isDefault = true, value = "default")
    public static final TemplateDownloadConfig LIZ = new TemplateDownloadConfig("https://zlink.toutiao.com/Uxv5");
    public static final Lazy LIZIZ;
    public static final String LIZJ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(862));
        LIZIZ = lazy;
        String templateDownloadUrl = ((TemplateDownloadConfig) lazy.getValue()).getTemplateDownloadUrl();
        if (templateDownloadUrl == null) {
            templateDownloadUrl = "";
        }
        LIZJ = templateDownloadUrl;
    }
}
