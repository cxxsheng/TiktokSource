package com.ss.android.ugc.aweme.privacy.permissionpanel.filter;

import X.C19362310iI;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionItemType;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelScene;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class PublishMateItemFilter implements IPermissionItemFilter {
    public static volatile PublishMateItemFilter LIZJ;
    public final List<Integer> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(PermissionPanelScene.PUBLISH.getValue()), Integer.valueOf(PermissionPanelScene.DRAFT.getValue())});

    public static PublishMateItemFilter LIZJ() {
        if (LIZJ == null) {
            synchronized (PublishMateItemFilter.class) {
                if (LIZJ == null) {
                    LIZJ = new PublishMateItemFilter();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.privacy.permissionpanel.filter.IPermissionItemFilter
    public final boolean LIZIZ(PermissionPanelParams panelParams) {
        int initPermission;
        int initPermission2;
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        boolean fromSocialCamera = panelParams.getFromSocialCamera();
        boolean zLJIIIIZZ = C19362310iI.LIZIZ.LJIIIIZZ();
        if (!this.LIZIZ.contains(Integer.valueOf(panelParams.getScene().getValue())) || (initPermission = panelParams.getInitPermission()) == PermissionItemType.MATE.getValue() || initPermission == PermissionItemType.MATE_AND_DONT_SHARE.getValue() || PrivacyPermissionService.LIZIZ.LJJ()) {
            return false;
        }
        if (fromSocialCamera && zLJIIIIZZ && (initPermission2 = panelParams.getInitPermission()) != PermissionItemType.FRIEND.getValue() && initPermission2 != PermissionItemType.FRIEND_AND_DONT_SHARE.getValue()) {
            return false;
        }
        return true;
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
                if (((Number) obj).intValue() != PermissionItemType.MATE.getValue()) {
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
