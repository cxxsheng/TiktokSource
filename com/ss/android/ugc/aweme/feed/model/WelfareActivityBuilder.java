package com.ss.android.ugc.aweme.feed.model;

import com.ss.android.ugc.aweme.sticker.model.WelfareActivity;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes49.dex */
public final class WelfareActivityBuilder {
    public String donateDeadline;
    public Long donateMoney;
    public int[] donateRange;
    public String donateSponsor;
    public Long donateUserCount;
    public Boolean expired;
    public Boolean newMatchDonateUser;
    public Long organizationId;
    public String organizationName;
    public String organizationSecId;
    public String projectSchema;
    public Long usedDonateMoney;
    public String title = "";
    public String description = "";
    public long projectId = -1;
    public String projectName = "";

    public final WelfareActivity LIZ() {
        return new WelfareActivity(this.title, this.description, this.projectId, this.projectName, this.projectSchema, this.organizationName, this.organizationId, this.organizationSecId, this.donateMoney, this.donateSponsor, this.donateRange, this.donateDeadline, this.usedDonateMoney, this.donateUserCount, this.newMatchDonateUser, this.expired);
    }

    public final void LIZJ(String str) {
        this.description = str;
    }

    public final void LIZLLL(String str) {
        this.donateDeadline = str;
    }

    public final void LJ(Long l) {
        this.donateMoney = l;
    }

    public final void LJFF(String str) {
        this.donateSponsor = str;
    }

    public final void LJI(Long l) {
        this.donateUserCount = l;
    }

    public final void LJII(Boolean bool) {
        this.expired = bool;
    }

    public final void LJIIIIZZ(Boolean bool) {
        this.newMatchDonateUser = bool;
    }

    public final void LJIIIZ(Long l) {
        this.organizationId = l;
    }

    public final void LJIIJ(String str) {
        this.organizationName = str;
    }

    public final void LJIIJJI(String str) {
        this.organizationSecId = str;
    }

    public final void LJIIL(long j) {
        this.projectId = j;
    }

    public final void LJIILIIL(String str) {
        this.projectName = str;
    }

    public final void LJIILJJIL(String str) {
        this.projectSchema = str;
    }

    public final void LJIILL(String str) {
        this.title = str;
    }

    public final void LJIILLIIL(Long l) {
        this.usedDonateMoney = l;
    }

    public final void LIZIZ(String str) {
        if (str == null) {
            this.donateRange = null;
            return;
        }
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP, false, 2, (Object) null)) {
            this.donateRange = new int[]{Integer.parseInt(str)};
            return;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
        }
        this.donateRange = CollectionsKt___CollectionsKt.toIntArray(arrayList);
    }
}
