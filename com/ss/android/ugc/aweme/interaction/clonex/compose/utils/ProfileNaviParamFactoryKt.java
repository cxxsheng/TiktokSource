package com.ss.android.ugc.aweme.interaction.clonex.compose.utils;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.services.clonex.ProfileNaviParam;
import com.ss.android.ugc.aweme.setting.performance.MomentStoryDisplayName;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ProfileNaviParamFactoryKt {
    public static final ProfileNaviParam LIZ(final Bundle bundle) {
        final String string;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        final String string2 = bundle.getString("enter_from");
        final String string3 = bundle.getString("enter_method");
        final String string4 = bundle.getString("enter_scene");
        final String string5 = bundle.getString("publish_title");
        final String string6 = bundle.getString("check_daily");
        final String string7 = bundle.getString("auto_save");
        final String string8 = bundle.getString("preview_hint");
        final String string9 = bundle.getString("apply_key");
        final String string10 = bundle.getString("ignore_hiddens");
        final String string11 = bundle.getString("selected_secondary_tab");
        final String string12 = bundle.getString("ui_config_effect_name");
        final String string13 = bundle.getString("close_page_after_done");
        final String string14 = bundle.getString("necessary_effects");
        final String string15 = bundle.getString("necessary_toast");
        final String string16 = bundle.getString("enable_daily");
        final String string17 = bundle.getString("action_pose_apply_key");
        final String string18 = bundle.getString("background_apply_key");
        final String string19 = bundle.getString("shield_change_friends");
        final String string20 = bundle.getString("shield_change_background");
        final String string21 = bundle.getString("shield_publish_to_daily");
        final String string22 = bundle.getString("toast_when_switching_default");
        final String string23 = bundle.getString("exclusive_groups");
        final String string24 = bundle.getString("hashtags");
        final String string25 = bundle.getString("mentions");
        final String string26 = bundle.getString("mission_info_json");
        final String string27 = bundle.getString("activity_video_type");
        final String string28 = bundle.getString("activity_extra_json");
        final String string29 = bundle.getString("guide_check_publish_toast");
        final String string30 = bundle.getString("trace_extra_json");
        String string31 = bundle.getString("daily_hint");
        if (TextUtils.isEmpty(string31)) {
            string = ApplicationUtil.INSTANCE.getApplication().getString(R.string.__res_0x7f112cff, MomentStoryDisplayName.INSTANCE.getName());
        } else {
            string = BrandService.INSTANCE.getString(string31);
        }
        Intrinsics.checkNotNull(string);
        return ProfileNaviParam.Companion.build(new Function1<ProfileNaviParam, Unit>() { // from class: com.ss.android.ugc.aweme.interaction.clonex.compose.utils.ProfileNaviParamFactoryKt$createProfileNaviParamByBundle$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:56:0x0177  */
            /* JADX WARN: Removed duplicated region for block: B:59:0x017f  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.services.clonex.ProfileNaviParam r18) {
                /*
                    Method dump skipped, instructions count: 400
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.interaction.clonex.compose.utils.ProfileNaviParamFactoryKt$createProfileNaviParamByBundle$1.invoke(java.lang.Object):java.lang.Object");
            }
        });
    }
}
