package com.ss.android.ugc.aweme.tools.infini.cover;

import com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class CoverPanelRootComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Boolean> {
    public CoverPanelRootComponent$sceneActions$1$2(Object obj) {
        super(0, obj, CoverPanelRootComponent.class, "isVideoTextPanel", "isVideoTextPanel()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        boolean z;
        Integer requestCode = ((CoverPanelRootComponent) this.receiver).getCreationData().getEditReportModel().getRequestCode();
        int uniqueCode = RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW.getUniqueCode();
        if (requestCode != null && requestCode.intValue() == uniqueCode) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
