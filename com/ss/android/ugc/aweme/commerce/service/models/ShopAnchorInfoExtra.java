package com.ss.android.ugc.aweme.commerce.service.models;

import X.C1027160cj9;
import X.C1027190cjC;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;

/* loaded from: classes18.dex */
public final class ShopAnchorInfoExtra {

    @SerializedName("promotion_id")
    public final String LIZ;

    @SerializedName("product_id")
    public final String LIZIZ;

    @SerializedName("style_type")
    public final int LIZJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZLLL;

    @SerializedName("elastic_title")
    public final String LJ;

    @SerializedName("promotion_source")
    public final int LJFF;

    @SerializedName("ies_category")
    public final int LJI;

    @SerializedName("tags")
    public final List<String> LJII;

    @SerializedName("first_time")
    public final int LJIIIIZZ;

    @SerializedName("second_time")
    public final int LJIIIZ;

    @SerializedName(Scene.SCENE_SERVICE)
    public final int LJIIJ;

    @SerializedName("anchor_content")
    public final String LJIIJJI;

    @SerializedName("jump_schema")
    public final String LJIIL;

    @SerializedName("product_detail_schema")
    public final String LJIILIIL;

    @SerializedName("price_info")
    public final PriceInfo LJIILJJIL;
    public transient String LJIILL;
    public final Lazy LJIILLIIL;

    public final String LIZ() {
        return this.LJIIJJI;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LJIIL;
    }

    public final PriceInfo LJFF() {
        return this.LJIILJJIL;
    }

    public final String LJI() {
        return this.LJIILIIL;
    }

    public final String LJII() {
        return this.LIZIZ;
    }

    public final int LJIIIIZZ() {
        return this.LJIIJ;
    }

    public final int LJIIJJI() {
        return this.LIZJ;
    }

    public ShopAnchorInfoExtra() {
        this("", "", 0, "", "", 0, 0, CollectionsKt__CollectionsKt.emptyList(), 0, 0, 0, null, null, null, null);
    }

    public final List<String> LJIIJ() {
        String str = this.LJIILL;
        List<String> listEmptyList = this.LJII;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (str == null) {
            return listEmptyList;
        }
        return CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt__CollectionsJVMKt.listOf(str), (Iterable) listEmptyList);
    }

    public final String LIZIZ() {
        Object objCreateFailure;
        C1027190cjC c1027190cjCLIZLLL;
        Object obj = null;
        if (this.LJIILL != null) {
            return null;
        }
        try {
            Gson gson = new Gson();
            C1027160cj9 c1027160cj9 = (C1027160cj9) this.LJIILLIIL.getValue();
            if (c1027160cj9 != null) {
                c1027190cjCLIZLLL = c1027160cj9.LIZLLL();
            } else {
                c1027190cjCLIZLLL = null;
            }
            objCreateFailure = gson.toJson(c1027190cjCLIZLLL);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.se.mod22.sho94", "gdis1sufv2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public final long LIZLLL(long j, long j2) {
        return Math.min((this.LJIIIIZZ * 1000) + j, j2 + j);
    }

    public final long LJIIIZ(long j, long j2) {
        return LIZLLL(j, j2) + (this.LJIIIZ * 1000);
    }

    public ShopAnchorInfoExtra(String str, String str2, int i, String str3, String str4, int i2, int i3, List<String> list, int i4, int i5, int i6, String str5, String str6, String str7, PriceInfo priceInfo) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = i2;
        this.LJI = i3;
        this.LJII = list;
        this.LJIIIIZZ = i4;
        this.LJIIIZ = i5;
        this.LJIIJ = i6;
        this.LJIIJJI = str5;
        this.LJIIL = str6;
        this.LJIILIIL = str7;
        this.LJIILJJIL = priceInfo;
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 438));
    }
}
