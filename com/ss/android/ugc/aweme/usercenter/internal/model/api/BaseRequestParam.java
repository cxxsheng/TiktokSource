package com.ss.android.ugc.aweme.usercenter.internal.model.api;

import X.C1294110jfi;
import X.C19343610fH;
import X.C379000Eml;
import X.C379010Emm;
import X.C379230En8;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import com.ss.android.ugc.aweme.usercenter.model.RequestType;
import com.ss.android.ugc.aweme.usercenter.service.IUCBusinessService;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public class BaseRequestParam implements Serializable {

    @SerializedName("address_book_access")
    public int addressBookAccess;

    @SerializedName("gps_access")
    public int gpsAccess;

    @SerializedName("params")
    public Map<String, ? extends Object> queryParams;

    public final int getAddressBookAccess() {
        return this.addressBookAccess;
    }

    public final int getGpsAccess() {
        return this.gpsAccess;
    }

    public final Map<String, Object> getQueryParams() {
        return this.queryParams;
    }

    public final void setAddressBookAccess(int i) {
        this.addressBookAccess = i;
    }

    public final void setGpsAccess(int i) {
        this.gpsAccess = i;
    }

    public final void setQueryParams(Map<String, ? extends Object> map) {
        this.queryParams = map;
    }

    public final void beforePost(ApiTable table, RequestType type) {
        IUCBusinessService iUCBusinessServiceLIZ;
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(type, "type");
        this.addressBookAccess = C19343610fH.LIZIZ.LIZIZ().LIZIZ();
        this.gpsAccess = C1294110jfi.LIZIZ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C379230En8.LIZ(linkedHashMap);
        UCTable uCTableLIZ = C379010Emm.LIZ(table);
        if (uCTableLIZ != null && (iUCBusinessServiceLIZ = C379000Eml.LIZ(uCTableLIZ)) != null) {
            iUCBusinessServiceLIZ.LIZ(type, linkedHashMap);
        }
        this.queryParams = linkedHashMap;
    }
}
