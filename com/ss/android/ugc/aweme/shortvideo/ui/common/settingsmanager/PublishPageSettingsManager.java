package com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager;

import X.AbstractC747520TDv;
import X.C0TAI;
import X.C0TDI;
import X.C747430TDm;
import X.C747450TDo;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.publish.settingsmanager.BaseSettingsManager;
import com.ss.android.ugc.aweme.publish.settingsmanager.apimanager.PageApi;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.settingslist.v2.SettingsListV2Component;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishPageSettingsManager extends BaseSettingsManager {
    public final PublishPageParams LJI;

    /* JADX WARN: Removed duplicated region for block: B:131:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x041e  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0541  */
    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.BaseSettingsManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem<?>> LIZIZ(com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData r20, com.ss.android.ugc.aweme.publish.settingsmanager.apimanager.PageApi r21) throws com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.utils.UnsupportedBranchException {
        /*
            Method dump skipped, instructions count: 1413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.PublishPageSettingsManager.LIZIZ(com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData, com.ss.android.ugc.aweme.publish.settingsmanager.apimanager.PageApi):java.util.List");
    }

    public final void LJ(List list, Function0 function0, boolean z) {
        if (z) {
            BasePublishSettingItem basePublishSettingItem = (BasePublishSettingItem) function0.invoke();
            if (basePublishSettingItem.LJIJJLI().getValue() != DisplayPosition.NONE) {
                ((ArrayList) list).add(basePublishSettingItem);
            }
        }
    }

    public static final C0TDI LJFF(PublishData publishData, PageApi pageApi, PublishPageSettingsManager publishPageSettingsManager, AbstractC747520TDv abstractC747520TDv) {
        return new C0TDI(publishData, pageApi, publishPageSettingsManager.LIZLLL, abstractC747520TDv);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishPageSettingsManager(ObjectContainer diContainer, SettingsListV2Component pageLifecycleOwner, PublishPageParams publishPageParams, C747450TDo pageApi, C747430TDm publishContainerApi) {
        super(publishPageParams.a, pageApi, diContainer);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(pageLifecycleOwner, "pageLifecycleOwner");
        Intrinsics.checkNotNullParameter(publishPageParams, "publishPageParams");
        Intrinsics.checkNotNullParameter(pageApi, "pageApi");
        Intrinsics.checkNotNullParameter(publishContainerApi, "publishContainerApi");
        this.LJI = publishPageParams;
        LIZ();
        Iterator<T> it = LIZJ().iterator();
        while (it.hasNext()) {
            BasePublishSettingItem basePublishSettingItem = (BasePublishSettingItem) it.next();
            C0TAI c0taiLJIJI = basePublishSettingItem.LJIJI();
            if (c0taiLJIJI != null) {
                c0taiLJIJI.LIZ = publishContainerApi;
            }
            basePublishSettingItem.LJIL(pageLifecycleOwner);
        }
    }
}
