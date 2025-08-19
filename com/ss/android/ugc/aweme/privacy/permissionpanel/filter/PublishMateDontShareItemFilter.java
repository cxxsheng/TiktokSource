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
public final class PublishMateDontShareItemFilter implements IPermissionItemFilter {
    public static volatile PublishMateDontShareItemFilter LIZJ;
    public final List<Integer> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(PermissionPanelScene.PUBLISH.getValue()), Integer.valueOf(PermissionPanelScene.DRAFT.getValue())});

    public static PublishMateDontShareItemFilter LIZJ() {
        if (LIZJ == null) {
            synchronized (PublishMateDontShareItemFilter.class) {
                if (LIZJ == null) {
                    LIZJ = new PublishMateDontShareItemFilter();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.privacy.permissionpanel.filter.IPermissionItemFilter
    public final boolean LIZIZ(PermissionPanelParams panelParams) {
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        boolean fromSocialCamera = panelParams.getFromSocialCamera();
        boolean zLJIIIIZZ = C19362310iI.LIZIZ.LJIIIIZZ();
        if (this.LIZIZ.contains(Integer.valueOf(panelParams.getScene().getValue()))) {
            int initPermission = panelParams.getInitPermission();
            PermissionItemType permissionItemType = PermissionItemType.MATE_AND_DONT_SHARE;
            if (initPermission != permissionItemType.getValue()) {
                if (fromSocialCamera && !PrivacyPermissionService.LIZIZ.LJJ()) {
                    if (!zLJIIIIZZ) {
                        int initPermission2 = panelParams.getInitPermission();
                        if (initPermission2 != PermissionItemType.MATE.getValue() && initPermission2 != permissionItemType.getValue()) {
                            return true;
                        }
                    } else {
                        int initPermission3 = panelParams.getInitPermission();
                        if (initPermission3 == PermissionItemType.FRIEND_AND_DONT_SHARE.getValue() || initPermission3 == PermissionItemType.FRIEND.getValue()) {
                            return true;
                        }
                    }
                } else {
                    return true;
                }
            }
        }
        return false;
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
                if (((Number) obj).intValue() != PermissionItemType.MATE_AND_DONT_SHARE.getValue()) {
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
