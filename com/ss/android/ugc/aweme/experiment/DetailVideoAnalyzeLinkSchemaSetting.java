package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

@SettingsKey("video_analysis_schema")
/* loaded from: classes.dex */
public final class DetailVideoAnalyzeLinkSchemaSetting {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<String>() { // from class: com.ss.android.ugc.aweme.experiment.DetailVideoAnalyzeLinkSchemaSetting$schema$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return SettingsManager.getInstance().getStringValue("video_analysis_schema", "aweme://webview/?url=https%3A%2F%2Faweme.snssdk.com%2Ffalcon%2Fdouyin%2Fcreator_cente_work_detail%2F%3Fhide_nav_bar%3D1%26itemId%3DitemIdValue%26enter_from%3D_creator_EntFrom_&hide_nav_bar=1&itemId=itemIdValue&enter_from=_creator_EntFrom_&rn_schema=aweme%3A%2F%2Freactnative%2F%3Fchannel%3Dfe_lynx_main_creator_center_work_detail%26bundle%3Dindex.js%26module_name%3Dpage_creator_center_work_detail%26hide_nav_bar%3D1%26loading_bgcolor%3D%2523161823%26itemId%3DitemIdValue%26enter_from%3D_creator_EntFrom_");
        }
    });
}
