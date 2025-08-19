package com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.jsbpanel;

import X.C1027390cjW;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class EcomActivityCommandParams extends ShareCommandParams {
    public static final EcomActivityCommandParams INSTANCE = new EcomActivityCommandParams();

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final List<String> LJIIZILJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return CollectionsKt__CollectionsJVMKt.listOf("token");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x004c  */
    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.backflow.command.CommandMessage LJIIJ(com.ss.android.ugc.aweme.sharer.ui.SharePackage r8) throws org.json.JSONException {
        /*
            r7 = this;
            java.lang.String r0 = "sharePackage"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            android.os.Bundle r1 = r8.getExtras()
            java.lang.String r0 = "share_scene"
            java.lang.String r6 = r1.getString(r0)
            android.os.Bundle r1 = r8.getExtras()
            java.lang.String r0 = "object_id"
            java.lang.String r5 = r1.getString(r0)
            if (r5 != 0) goto L1d
            java.lang.String r5 = "0"
        L1d:
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            android.os.Bundle r0 = r8.getExtras()
            java.lang.String r3 = "ecom_share_track_params"
            java.lang.String r0 = r0.getString(r3)
            if (r0 == 0) goto L4c
            org.json.JSONObject r2 = X.C1027390cjW.LJ(r0)
            if (r2 == 0) goto L4c
            java.lang.String r1 = "share_object"
            java.lang.String r0 = "token"
            r2.put(r1, r0)
            java.lang.String r0 = "enter_from"
            java.lang.String r1 = r2.optString(r0)
            java.lang.String r0 = "share_previous_page"
            r2.put(r0, r1)
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r2)
            if (r0 != 0) goto L4e
        L4c:
            java.lang.String r0 = ""
        L4e:
            r4.put(r3, r0)
            com.ss.android.ugc.aweme.backflow.command.CommandMessageV2 r0 = new com.ss.android.ugc.aweme.backflow.command.CommandMessageV2
            r0.<init>(r5, r4, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.jsbpanel.EcomActivityCommandParams.LJIIJ(com.ss.android.ugc.aweme.sharer.ui.SharePackage):com.ss.android.ugc.aweme.backflow.command.CommandMessage");
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final String LJIILIIL(SharePackage sharePackage, String str) throws JSONException {
        JSONObject jSONObjectLJ;
        String strOptString;
        JSONObject jSONObjectLJ2;
        String strOptString2;
        JSONObject jSONObjectLJ3;
        JSONObject jSONObjectLJ4;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string = sharePackage.getExtras().getString("token_extra");
        String strOptString3 = null;
        if (string == null || (jSONObjectLJ = C1027390cjW.LJ(string)) == null) {
            return null;
        }
        String string2 = sharePackage.getExtras().getString("bcm_share_id");
        if (string2 != null) {
            jSONObjectLJ.put("bcm_share_id", string2);
        }
        String string3 = sharePackage.getExtras().getString("ecom_share_track_params");
        String str2 = "";
        if (string3 == null || (jSONObjectLJ4 = C1027390cjW.LJ(string3)) == null || (strOptString = jSONObjectLJ4.optString("share_content")) == null) {
            strOptString = "";
        }
        String string4 = sharePackage.getExtras().getString("share_id");
        if (string4 == null) {
            String string5 = sharePackage.getExtras().getString("ecom_share_track_params");
            if (string5 != null && (jSONObjectLJ3 = C1027390cjW.LJ(string5)) != null) {
                strOptString3 = jSONObjectLJ3.optString("share_id", "");
            }
        } else {
            strOptString3 = string4;
        }
        String string6 = sharePackage.getExtras().getString("ecom_share_track_params");
        if (string6 != null && (jSONObjectLJ2 = C1027390cjW.LJ(string6)) != null && (strOptString2 = jSONObjectLJ2.optString("enter_from")) != null) {
            str2 = strOptString2;
        }
        jSONObjectLJ.put("share_content", strOptString);
        jSONObjectLJ.put("share_id", strOptString3);
        jSONObjectLJ.put("share_previous_page", str2);
        jSONObjectLJ.put("share_object", "token");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ);
    }
}
