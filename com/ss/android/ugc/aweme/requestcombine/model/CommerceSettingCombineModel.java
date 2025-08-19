package com.ss.android.ugc.aweme.requestcombine.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commercialize.model.CommerceSettings;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CommerceSettingCombineModel extends BaseCombineMode {

    @SerializedName("body")
    public CommerceSettings combineModel;

    private Object[] getObjects() {
        return new Object[]{this.combineModel};
    }

    public final CommerceSettingCombineModel copy(CommerceSettings combineModel) {
        Intrinsics.checkNotNullParameter(combineModel, "combineModel");
        return new CommerceSettingCombineModel(combineModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CommerceSettingCombineModel) {
            return CheckNpe.checkEqual(((CommerceSettingCombineModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CommerceSettingCombineModel:%s", getObjects());
    }

    public final CommerceSettings getCombineModel() {
        return this.combineModel;
    }

    public final void setCombineModel(CommerceSettings commerceSettings) {
        Intrinsics.checkNotNullParameter(commerceSettings, "<set-?>");
        this.combineModel = commerceSettings;
    }

    public CommerceSettingCombineModel(CommerceSettings combineModel) {
        Intrinsics.checkNotNullParameter(combineModel, "combineModel");
        this.combineModel = combineModel;
    }
}
