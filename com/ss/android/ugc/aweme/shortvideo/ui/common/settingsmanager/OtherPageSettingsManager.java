package com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager;

import X.AbstractC747520TDv;
import X.C0TDI;
import X.C747000TBv;
import X.C747440TDn;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.publish.settingsmanager.BaseSettingsManager;
import com.ss.android.ugc.aweme.publish.settingsmanager.apimanager.PageApi;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataPublishData;
import com.ss.android.ugc.aweme.tools.infini.advancepanel.AdvancePanelComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class OtherPageSettingsManager extends BaseSettingsManager {
    /* JADX WARN: Removed duplicated region for block: B:111:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b8  */
    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.BaseSettingsManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem<?>> LIZIZ(com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r6, com.ss.android.ugc.aweme.publish.settingsmanager.apimanager.PageApi r7) throws com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException {
        /*
            Method dump skipped, instructions count: 593
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.OtherPageSettingsManager.LIZIZ(com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData, com.ss.android.ugc.aweme.publish.settingsmanager.apimanager.PageApi):java.util.List");
    }

    public static final C0TDI LJFF(PublishData publishData, PageApi pageApi, OtherPageSettingsManager otherPageSettingsManager) {
        C747000TBv c747000TBv = otherPageSettingsManager.LIZLLL;
        final User user = otherPageSettingsManager.LJ;
        return new C0TDI(publishData, pageApi, c747000TBv, new AbstractC747520TDv(user) { // from class: X.0TDl
            @Override // X.AbstractC747520TDv
            public final DisplayPosition LIZ(C0TA9 settingConfig) {
                Intrinsics.checkNotNullParameter(settingConfig, "settingConfig");
                return DisplayPosition.ADVANCE_SETTINGS_PANEL;
            }
        });
    }

    public final void LJ(List list, Function0 function0, boolean z) {
        if (z) {
            BasePublishSettingItem basePublishSettingItem = (BasePublishSettingItem) function0.invoke();
            if (basePublishSettingItem.LJIJJLI().getValue() == DisplayPosition.ADVANCE_SETTINGS_PANEL) {
                ((ArrayList) list).add(basePublishSettingItem);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OtherPageSettingsManager(AdvancePanelComponent pageLifecycleOwner, CreationDataPublishData publishData, C747440TDn pageApi) {
        super(publishData, pageApi, null);
        Intrinsics.checkNotNullParameter(pageLifecycleOwner, "pageLifecycleOwner");
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        Intrinsics.checkNotNullParameter(pageApi, "pageApi");
        LIZ();
        Iterator<T> it = LIZJ().iterator();
        while (it.hasNext()) {
            ((BasePublishSettingItem) it.next()).LJIL(pageLifecycleOwner);
        }
    }
}
