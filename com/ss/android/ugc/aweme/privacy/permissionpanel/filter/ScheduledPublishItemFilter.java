package com.ss.android.ugc.aweme.privacy.permissionpanel.filter;

import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelScene;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ScheduledPublishItemFilter implements IPermissionItemFilter {
    public static volatile ScheduledPublishItemFilter LIZJ;
    public final List<Integer> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(PermissionPanelScene.PUBLISH.getValue()), Integer.valueOf(PermissionPanelScene.DRAFT.getValue()), Integer.valueOf(PermissionPanelScene.MODIFY.getValue()), Integer.valueOf(PermissionPanelScene.DETAIL.getValue()), Integer.valueOf(PermissionPanelScene.LONG_PRESS_MENU.getValue()), Integer.valueOf(PermissionPanelScene.EDIT_TITLE.getValue())});

    public static ScheduledPublishItemFilter LIZJ() {
        if (LIZJ == null) {
            synchronized (ScheduledPublishItemFilter.class) {
                if (LIZJ == null) {
                    LIZJ = new ScheduledPublishItemFilter();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.privacy.permissionpanel.filter.IPermissionItemFilter
    public final boolean LIZIZ(PermissionPanelParams panelParams) {
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        return panelParams.getHasScheduledPublish();
    }

    @Override // com.ss.android.ugc.aweme.privacy.permissionpanel.filter.IPermissionItemFilter
    public final List LIZ(PermissionPanelParams panelParams, List itemList) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(itemList, 10));
        Iterator it = itemList.iterator();
        while (it.hasNext()) {
            List list = (List) it.next();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                int iIntValue = ((Number) obj).intValue();
                if (iIntValue == PermissionItemType.PUBLIC.getValue() || iIntValue == PermissionItemType.FRIEND.getValue() || iIntValue == PermissionItemType.PRIVATE.getValue() || iIntValue == PermissionItemType.ADVANCE_SETTINGS.getValue()) {
                    arrayList2.add(obj);
                }
            }
            arrayList.add(arrayList2);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (!((List) next).isEmpty()) {
                arrayList3.add(next);
            }
        }
        return arrayList3;
    }
}
