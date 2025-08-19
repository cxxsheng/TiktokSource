package com.ss.android.ugc.aweme.familiar.inspire;

import X.C1345250l0C;
import X.C20703015t3;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class InspireAweme {
    public static final C1345250l0C Companion = new Object() { // from class: X.0l0C
    };
    public Aweme aweme;
    public ArrayList<InspireExtraData> materials;

    public final ArrayList<InspireExtraData> getMaterials() {
        return this.materials;
    }

    public final Aweme getAweme() {
        Aweme aweme = this.aweme;
        if (aweme != null) {
            return aweme;
        }
        Intrinsics.throwUninitializedPropertyAccessException("aweme");
        return null;
    }

    public final String getIcon_url() {
        boolean z;
        String strLIZJ;
        ArrayList<InspireExtraData> arrayList = this.materials;
        if (arrayList != null && !arrayList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            ArrayList<InspireExtraData> arrayList2 = this.materials;
            Intrinsics.checkNotNull(arrayList2);
            UrlModel icon_url = arrayList2.get(0).getIcon_url();
            if (icon_url != null && (strLIZJ = C20703015t3.LIZJ(icon_url)) != null) {
                return strLIZJ;
            }
        }
        return "";
    }

    public final Integer getInspiration_category() {
        ArrayList<InspireExtraData> arrayList = this.materials;
        int iIntValue = 0;
        if (arrayList != null && !arrayList.isEmpty()) {
            ArrayList<InspireExtraData> arrayList2 = this.materials;
            Intrinsics.checkNotNull(arrayList2);
            Integer inspiration_category = arrayList2.get(0).getInspiration_category();
            if (inspiration_category != null) {
                iIntValue = inspiration_category.intValue();
            }
            return Integer.valueOf(iIntValue);
        }
        return 0;
    }

    public final String getMaterial_id() {
        boolean z;
        ArrayList<InspireExtraData> arrayList = this.materials;
        if (arrayList != null && !arrayList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            ArrayList<InspireExtraData> arrayList2 = this.materials;
            Intrinsics.checkNotNull(arrayList2);
            String id = arrayList2.get(0).getId();
            if (id != null) {
                return id;
            }
        }
        return "";
    }

    public final String getMaterial_title() {
        boolean z;
        ArrayList<InspireExtraData> arrayList = this.materials;
        if (arrayList != null && !arrayList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            ArrayList<InspireExtraData> arrayList2 = this.materials;
            Intrinsics.checkNotNull(arrayList2);
            String title = arrayList2.get(0).getTitle();
            if (title != null) {
                return title;
            }
        }
        return "";
    }

    public final Long getUse_count() {
        boolean z;
        ArrayList<InspireExtraData> arrayList = this.materials;
        if (arrayList != null && !arrayList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        long jLongValue = 0;
        if (!z) {
            ArrayList<InspireExtraData> arrayList2 = this.materials;
            Intrinsics.checkNotNull(arrayList2);
            Long use_count = arrayList2.get(0).getUse_count();
            if (use_count != null) {
                jLongValue = use_count.longValue();
            }
        }
        return Long.valueOf(jLongValue);
    }

    public final void setMaterials(ArrayList<InspireExtraData> arrayList) {
        this.materials = arrayList;
    }

    public final void setAweme(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<set-?>");
        this.aweme = aweme;
    }
}
