package com.ss.android.ugc.aweme.im.service.experiment;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("im_share_panel_add_friend_schema")
/* loaded from: classes.dex */
public final class ImSharePanelAddFriendsSchemaSettings {
    public static final Lazy LIZ;
    public static final String LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy((ImSharePanelAddFriendsSchemaSettings$schema$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelAddFriendsSchemaSettings$schema$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                return SettingsManager.getInstance().getStringValue("im_share_panel_add_friend_schema", "sslocal://add_friends?list_type=1&tab_list=find_friends&enter_from=share_panel_add_friend");
            }
        });
        LIZ = lazy;
        LIZIZ = (String) lazy.getValue();
    }
}
