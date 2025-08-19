package com.ss.android.ugc.aweme.im.service.model;

import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;

/* loaded from: classes31.dex */
public class PanelEvent {
    public final int LIZ;
    public final IMContact LIZIZ;
    public final SharePackage LIZJ;
    public final FilterData LIZLLL;
    public final Boolean LJ;
    public final List<IMContact> LJFF;
    public final List<IMContact> LJI;
    public final Integer LJII;

    public final IMContact getImContact() {
        return this.LIZIZ;
    }

    public PanelEvent(int i, IMContact iMContact, SharePackage sharePackage, FilterData filterData, Boolean bool, List list, List list2, Integer num) {
        this.LIZ = i;
        this.LIZIZ = iMContact;
        this.LIZJ = sharePackage;
        this.LIZLLL = filterData;
        this.LJ = bool;
        this.LJFF = list;
        this.LJI = list2;
        this.LJII = num;
    }

    public /* synthetic */ PanelEvent(int i, IMContact iMContact, SharePackage sharePackage, FilterData filterData, Boolean bool, List list, List list2, Integer num, int i2) {
        this(i, iMContact, sharePackage, filterData, (i2 & 32) != 0 ? null : bool, list, list2, (i2 & 256) == 0 ? num : null);
    }
}
