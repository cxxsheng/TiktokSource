package com.ss.android.ugc.aweme.im.selectpanel.filters;

import X.C1748690vUu;
import android.util.Range;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class RelationFilterParams {
    public final int LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public String LJIIJJI;
    public boolean LJIIL;
    public List<String> LJIILIIL;
    public Map<String, String> LJIILJJIL;
    public Integer LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;
    public boolean LJJI;
    public boolean LJJIFFI;
    public List<String> LJJII;
    public Range<Integer> LJJIII;
    public boolean LJJIIJ;
    public SharePackage LJJIIJZLJL;
    public boolean LJJIIZ;
    public boolean LJJIIZI;
    public Aweme LJJIJ;
    public String LJJIJIIJI;
    public List<String> LJJIJIIJIL;
    public Map<String, Float> LJJIJIL;
    public List<? extends IMContact> LJJIJL;
    public boolean LJJIJLIJ;

    public static final class Companion {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RelationFilterParams() {
        this(0, 0 == true ? 1 : 0, 3);
    }

    public final String toString() {
        boolean z;
        boolean z2;
        StringBuilder sb = new StringBuilder("RelationFilterParams(type=");
        sb.append(this.LIZ);
        sb.append(", isFriendPrivate=");
        sb.append(this.LIZIZ);
        sb.append(", filterNonFriendUsers=");
        sb.append(this.LIZJ);
        sb.append(", isPataya24=");
        sb.append(this.LIZLLL);
        sb.append(", filterFriend=");
        sb.append(this.LJ);
        sb.append(", isSharePanelHead=");
        int i = this.LIZ;
        boolean z3 = false;
        if (i != 1 && i != 4) {
            z = false;
        } else {
            z = true;
        }
        sb.append(z);
        sb.append(", isForward=");
        int i2 = this.LIZ;
        if (i2 != 1 && i2 != 2 && i2 != 3) {
            z2 = false;
        } else {
            z2 = true;
        }
        sb.append(z2);
        sb.append(", isOptionsV2=");
        if (this.LIZ == 3) {
            z3 = true;
        }
        sb.append(z3);
        sb.append(", isSharePanelCheckShow=");
        sb.append(this.LJFF);
        sb.append(", filterBlock=");
        sb.append(this.LJI);
        sb.append(", filterStickTop=");
        sb.append(this.LJII);
        sb.append(", loadContactFriends=false, removeRecentFromFriend=");
        sb.append(this.LJIIIIZZ);
        sb.append(", limitFriendShow=");
        sb.append(this.LJIIIZ);
        sb.append(", isLivePK=");
        sb.append(this.LJIIJ);
        sb.append(", from='");
        sb.append(this.LJIIJJI);
        sb.append("', useNewSortStyle=false, notShowFollowEachOther=");
        sb.append(this.LJIIL);
        sb.append(", blackUidList=");
        sb.append(this.LJIILIIL);
        sb.append(", whiteUidSecIdMap=");
        sb.append(this.LJIILJJIL);
        sb.append(", relationMemberListType=");
        sb.append(this.LJIILL);
        sb.append(", recommendFansList=");
        sb.append(this.LJIILLIIL);
        sb.append(", filterFollowOneFromOthers=");
        sb.append(this.LJIIZILJ);
        sb.append(", filterReducedRecommend=");
        sb.append(this.LJIJ);
        sb.append(", filterOnlyOneGroup=false, supportDivisionFollow=");
        sb.append(this.LJIJI);
        sb.append(", filterGroupChat=");
        sb.append(this.LJIJJ);
        sb.append(", filterMySelf=");
        sb.append(this.LJJI);
        sb.append(", filterUserRemoved=");
        sb.append(this.LJJIFFI);
        sb.append(", sortByConversationOrder=");
        sb.append(this.LJJIIJ);
        sb.append(", sharePackage=");
        sb.append(this.LJJIIJZLJL);
        sb.append(", incentiveChatInsert=");
        sb.append(this.LJJIIZ);
        sb.append(", isForceUseOld=");
        sb.append(this.LJJIIZI);
        sb.append(", aweme=");
        sb.append(this.LJJIJ);
        sb.append(", flowEnterFrom=");
        sb.append(this.LJJIJIIJI);
        sb.append(", shareSecUidRecList=");
        sb.append(this.LJJIJIIJIL);
        sb.append(", shareSecUidRecScoreMap=");
        sb.append(this.LJJIJIL);
        sb.append(')');
        return sb.toString();
    }

    public final void LIZ(SharePackage sharePackage) {
        if (sharePackage == null) {
            return;
        }
        ArrayList<String> stringArrayList = sharePackage.getExtras().getStringArrayList("im_share_black_list");
        if (C1748690vUu.LIZIZ(stringArrayList)) {
            if (this.LJIILIIL == null) {
                this.LJIILIIL = new ArrayList();
            }
            List<String> list = this.LJIILIIL;
            if (list != null) {
                Intrinsics.checkNotNull(stringArrayList);
                list.addAll(stringArrayList);
            }
        }
    }

    public RelationFilterParams(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LJFF = true;
        this.LJIIJJI = "";
        this.LJIILL = -1;
        this.LJIJ = true;
    }

    public /* synthetic */ RelationFilterParams(int i, boolean z, int i2) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? false : z);
    }
}
