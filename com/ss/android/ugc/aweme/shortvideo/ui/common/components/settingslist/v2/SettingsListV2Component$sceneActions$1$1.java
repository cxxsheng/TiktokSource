package com.ss.android.ugc.aweme.shortvideo.ui.common.components.settingslist.v2;

import X.C0T4D;
import X.InterfaceC747030TBy;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish.DraftAndPublishApi;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class SettingsListV2Component$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Boolean> {
    public SettingsListV2Component$sceneActions$1$1(Object obj) {
        super(0, obj, SettingsListV2Component.class, "onUserTouch", "onUserTouch()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        DraftAndPublishApi draftAndPublishApi;
        InterfaceC747030TBy interfaceC747030TBy;
        SettingsListV2Component settingsListV2Component = (SettingsListV2Component) this.receiver;
        settingsListV2Component.getClass();
        boolean z = false;
        if (!C0T4D.LIZ() ? !((draftAndPublishApi = (DraftAndPublishApi) settingsListV2Component.e.getValue(settingsListV2Component, SettingsListV2Component.l[5])) == null || !draftAndPublishApi.isPublishing()) : !((interfaceC747030TBy = (InterfaceC747030TBy) settingsListV2Component.f.getValue(settingsListV2Component, SettingsListV2Component.l[6])) == null || !interfaceC747030TBy.isPublishing())) {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
