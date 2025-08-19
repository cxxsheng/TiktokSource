package com.ss.android.ugc.aweme.tools.infini.cover;

import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class CoverPanelRootComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function2<String, Boolean, Unit> {
    public CoverPanelRootComponent$sceneActions$1$3(Object obj) {
        super(2, obj, CoverPanelRootComponent.class, "mobClickCoverEditorTab", "mobClickCoverEditorTab(Ljava/lang/String;Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, Boolean bool) {
        invoke(str, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(String p0, boolean z) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        CoverPanelRootComponent coverPanelRootComponent = (CoverPanelRootComponent) this.receiver;
        Integer requestCode = coverPanelRootComponent.getCreationData().getEditReportModel().getRequestCode();
        int uniqueCode = RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW.getUniqueCode();
        if (requestCode != null && requestCode.intValue() == uniqueCode) {
            String enterFrom = ((InfiniWindowsPreviewApi) coverPanelRootComponent.f.getValue(coverPanelRootComponent, CoverPanelRootComponent.f13243m[3])).r5().getData().getCoverModel().getEnterFrom();
            String awemeId = coverPanelRootComponent.getCreationData().getPublishMobData().getAwemeId();
            if (awemeId == null) {
                awemeId = "";
            }
            boolean zAreEqual = Intrinsics.areEqual(enterFrom, "personal_homepage");
            NoteMobUtils.LJIILL(coverPanelRootComponent.getCreationData(), enterFrom, p0, awemeId, zAreEqual ? 1 : 0, coverPanelRootComponent.getCreationData().getPublishMobData().isEditAwemeAfterPublish());
            return;
        }
        if (z) {
            return;
        }
        NoteMobUtils.LJIILJJIL(coverPanelRootComponent.getCreationData(), p0);
    }
}
