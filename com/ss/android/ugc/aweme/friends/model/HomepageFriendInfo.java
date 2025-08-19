package com.ss.android.ugc.aweme.friends.model;

import X.C19391710n2;
import com.ss.android.ugc.aweme.friends.service.MateRelationBtn;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes33.dex */
public final class HomepageFriendInfo {
    public boolean isUseServerSort;
    public int serverDisplayType;
    public List<? extends MateRelationBtn> serverSortList;

    public final void LJI() {
        this.isUseServerSort = true;
    }

    public final int LIZ() {
        return this.serverDisplayType;
    }

    public final boolean LIZLLL() {
        return this.isUseServerSort;
    }

    public final boolean LIZIZ() {
        int i = this.serverDisplayType;
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        Object objLastOrNull;
        if (this.isUseServerSort) {
            List<? extends MateRelationBtn> list = this.serverSortList;
            Object objLastOrNull2 = null;
            if (list != null) {
                objLastOrNull = CollectionsKt___CollectionsKt.lastOrNull((List<? extends Object>) list);
            } else {
                objLastOrNull = null;
            }
            if (objLastOrNull != MateRelationBtn.FRIENDS) {
                List<? extends MateRelationBtn> list2 = this.serverSortList;
                if (list2 != null) {
                    objLastOrNull2 = CollectionsKt___CollectionsKt.lastOrNull((List<? extends Object>) list2);
                }
                if (objLastOrNull2 != MateRelationBtn.MUTUAL) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return C19391710n2.LIZIZ.LJIILLIIL().LIZJ();
    }

    public final void LJ(int i) {
        this.serverDisplayType = i;
    }

    public final void LJFF(List<? extends MateRelationBtn> list) {
        this.serverSortList = list;
    }
}
