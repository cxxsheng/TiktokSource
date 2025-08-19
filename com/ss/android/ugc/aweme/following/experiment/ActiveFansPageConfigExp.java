package com.ss.android.ugc.aweme.following.experiment;

import X.C19459210xv;
import android.net.Uri;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("active_fans_page_config")
/* loaded from: classes33.dex */
public final class ActiveFansPageConfigExp {

    @Group(isDefault = true, value = "配置")
    public static final C19459210xv LIZ = new C19459210xv("aweme://lynxview/?url=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fdouyin_creator%2Fgecko%2Fresource%2Factive-fans%2Fcreator%2Ftemplate.js&hide_nav_bar=1&should_full_screen=0&trans_status_bar=1&hybrid_sdk_version=bullet&use_bdx=1&awe_falcon=sh&enable_canvas=1&enable_canvas_optimize=1", "aweme://lynxview/?url=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fdouyin_creator%2Fgecko%2Fresource%2Factive-fans%2Fvisitor%2Ftemplate.js&hide_nav_bar=1&should_full_screen=0&trans_status_bar=1&hybrid_sdk_version=bullet&use_bdx=1&awe_falcon=sh&enable_canvas=1&enable_canvas_optimize=1");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(314));

    public static String LIZIZ() {
        String strLIZIZ;
        C19459210xv c19459210xv = (C19459210xv) LIZIZ.getValue();
        if (c19459210xv == null || (strLIZIZ = c19459210xv.LIZIZ()) == null || strLIZIZ.length() == 0) {
            return "aweme://lynxview/?url=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fdouyin_creator%2Fgecko%2Fresource%2Factive-fans%2Fcreator%2Ftemplate.js&hide_nav_bar=1&should_full_screen=0&trans_status_bar=1&hybrid_sdk_version=bullet&use_bdx=1&awe_falcon=sh&enable_canvas=1&enable_canvas_optimize=1";
        }
        return strLIZIZ;
    }

    public static Uri LIZ(String schema, String str, String str2) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Uri uriBuild = Uri.parse(schema).buildUpon().appendQueryParameter("fans_count", str2).appendQueryParameter("sec_uid", str).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }
}
