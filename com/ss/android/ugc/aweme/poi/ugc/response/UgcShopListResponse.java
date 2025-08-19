package com.ss.android.ugc.aweme.poi.ugc.response;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.poi.ugc.model.PoiSimplifyInfo;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class UgcShopListResponse extends BaseResponse {

    @SerializedName("shop_list")
    public final List<PoiSimplifyInfo> a;

    @SerializedName("has_more")
    public final boolean b;

    @SerializedName("cursor")
    public final int c;

    @SerializedName("total")
    public final int d;

    @SerializedName("extra_msg")
    public final String e;

    public final List<PoiSimplifyInfo> LJJLIIIJLJLI() {
        return this.a;
    }

    public final int getCursor() {
        return this.c;
    }

    public final boolean getHasMore() {
        return this.b;
    }

    public UgcShopListResponse() {
        this(null, false, 0, 0, null);
    }

    public final boolean LJJLIIIJLLLLLLLZ() {
        Object objCreateFailure;
        String str = this.e;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        try {
            objCreateFailure = Boolean.valueOf(new JSONObject(this.e).optBoolean("show_score"));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.u.res4.ugc8", "isssco", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public UgcShopListResponse(List<PoiSimplifyInfo> list, boolean z, int i, int i2, String str) {
        this.a = list;
        this.b = z;
        this.c = i;
        this.d = i2;
        this.e = str;
    }
}
