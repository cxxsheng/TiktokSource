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
public final class PublishFriendItemFilter implements IPermissionItemFilter {
    public static volatile PublishFriendItemFilter LIZJ;
    public final List<Integer> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(PermissionPanelScene.PUBLISH.getValue()), Integer.valueOf(PermissionPanelScene.DRAFT.getValue())});

    public static PublishFriendItemFilter LIZJ() {
        if (LIZJ == null) {
            synchronized (PublishFriendItemFilter.class) {
                if (LIZJ == null) {
                    LIZJ = new PublishFriendItemFilter();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.privacy.permissionpanel.filter.IPermissionItemFilter
    public final boolean LIZIZ(PermissionPanelParams panelParams) {
        boolean z;
        int initPermission;
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        boolean fromSocialCamera = panelParams.getFromSocialCamera();
        int initPermission2 = panelParams.getInitPermission();
        PermissionItemType permissionItemType = PermissionItemType.FRIEND;
        if (initPermission2 == permissionItemType.getValue()) {
            z = true;
        } else {
            z = false;
        }
        boolean zLJIIIIZZ = C19362310iI.LIZIZ.LJIIIIZZ();
        if (this.LIZIZ.contains(Integer.valueOf(panelParams.getScene().getValue())) && !z && fromSocialCamera && !PrivacyPermissionService.LIZIZ.LJJ()) {
            int initPermission3 = panelParams.getInitPermission();
            if (initPermission3 == PermissionItemType.MATE.getValue() || initPermission3 == PermissionItemType.MATE_AND_DONT_SHARE.getValue()) {
                return true;
            }
            if (zLJIIIIZZ && (initPermission = panelParams.getInitPermission()) != permissionItemType.getValue() && initPermission != PermissionItemType.FRIEND_AND_DONT_SHARE.getValue()) {
                return true;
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
                if (((Number) obj).intValue() != PermissionItemType.FRIEND.getValue()) {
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
