package com.ss.android.ugc.aweme.privacy.permissionpanel.filter;

import X.C118W;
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
public final class ConsumerMateDontShareItemFilter implements IPermissionItemFilter {
    public static volatile ConsumerMateDontShareItemFilter LIZJ;
    public final List<Integer> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(PermissionPanelScene.MODIFY.getValue()), Integer.valueOf(PermissionPanelScene.DETAIL.getValue()), Integer.valueOf(PermissionPanelScene.LONG_PRESS_MENU.getValue()), Integer.valueOf(PermissionPanelScene.EDIT_TITLE.getValue())});

    public static ConsumerMateDontShareItemFilter LIZJ() {
        if (LIZJ == null) {
            synchronized (ConsumerMateDontShareItemFilter.class) {
                if (LIZJ == null) {
                    LIZJ = new ConsumerMateDontShareItemFilter();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.privacy.permissionpanel.filter.IPermissionItemFilter
    public final boolean LIZIZ(PermissionPanelParams panelParams) {
        int initPermission;
        int initPermission2;
        int initPermission3;
        int initPermission4;
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        boolean zLJIIIIZZ = C19362310iI.LIZIZ.LJIIIIZZ();
        if (!this.LIZIZ.contains(Integer.valueOf(panelParams.getScene().getValue()))) {
            return false;
        }
        int initPermission5 = panelParams.getInitPermission();
        PermissionItemType permissionItemType = PermissionItemType.MATE_AND_DONT_SHARE;
        if (initPermission5 == permissionItemType.getValue()) {
            return false;
        }
        if (panelParams.isStory() && ((zLJIIIIZZ || (initPermission4 = panelParams.getInitPermission()) == permissionItemType.getValue() || initPermission4 == PermissionItemType.MATE.getValue()) && !PrivacyPermissionService.LIZIZ.LJJ() && ((!zLJIIIIZZ || C118W.LIZIZ.LJFF() || (initPermission2 = panelParams.getInitPermission()) == permissionItemType.getValue() || initPermission2 == PermissionItemType.MATE.getValue() || (initPermission3 = panelParams.getInitPermission()) == PermissionItemType.FRIEND_AND_DONT_SHARE.getValue() || initPermission3 == PermissionItemType.FRIEND.getValue()) && (initPermission = panelParams.getInitPermission()) != PermissionItemType.FRIEND_AND_DONT_SHARE.getValue() && initPermission != PermissionItemType.FRIEND.getValue()))) {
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
