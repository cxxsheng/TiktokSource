package com.bytedance.im.core.search;

import X.InterfaceC20431714qO;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;

/* loaded from: classes37.dex */
public class SearchUtils extends MultiInstanceBaseObject implements ISearchUtils {
    public final boolean i3() {
        if (getIMDBManager().o3()) {
            return j3();
        }
        return true;
    }

    public final boolean j3() {
        InterfaceC20431714qO searchBridge = getBridge().getSearchBridge();
        if (searchBridge != null) {
            searchBridge.LIZJ();
            return true;
        }
        return false;
    }

    public final boolean g3() {
        if (getIMClient().getBridge().getSearchBridge() != null) {
            getIMClient().getBridge().getSearchBridge().LJI();
            return true;
        }
        return false;
    }

    public final boolean h3() {
        if (getIMClient().getBridge().getSearchBridge() != null) {
            getIMClient().getBridge().getSearchBridge().LJFF();
            return true;
        }
        return false;
    }

    public SearchUtils(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    @Override // com.bytedance.im.core.search.ISearchUtils
    public final void reportCost(String str, long j) {
        if (getIMClient().getBridge().getSearchBridge() != null) {
            getIMClient().getBridge().getSearchBridge().reportCost(str, j);
        }
    }
}
