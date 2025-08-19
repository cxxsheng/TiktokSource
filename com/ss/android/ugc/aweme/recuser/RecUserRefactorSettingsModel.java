package com.ss.android.ugc.aweme.recuser;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes33.dex */
public final class RecUserRefactorSettingsModel {

    @SerializedName("rec_user_empty_refactor_downgraded")
    public final boolean emptyRefactorDowngraded;

    @SerializedName("rec_user_view_model_delay_init")
    public final boolean isRecUserViewModelDelayInit;

    @SerializedName("rec_user_max_request_count_for_empty")
    public final int maxRequestCountForEmpty;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.maxRequestCountForEmpty), Boolean.valueOf(this.emptyRefactorDowngraded), Boolean.valueOf(this.isRecUserViewModelDelayInit)};
    }

    public final RecUserRefactorSettingsModel copy(int i, boolean z, boolean z2) {
        return new RecUserRefactorSettingsModel(i, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RecUserRefactorSettingsModel) {
            return CheckNpe.checkEqual(((RecUserRefactorSettingsModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RecUserRefactorSettingsModel:%s,%s,%s", getObjects());
    }

    public final boolean getEmptyRefactorDowngraded() {
        return this.emptyRefactorDowngraded;
    }

    public final int getMaxRequestCountForEmpty() {
        return this.maxRequestCountForEmpty;
    }

    public final boolean isRecUserViewModelDelayInit() {
        return this.isRecUserViewModelDelayInit;
    }

    public RecUserRefactorSettingsModel() {
        this(3, false, true);
    }

    public RecUserRefactorSettingsModel(int i, boolean z, boolean z2) {
        this.maxRequestCountForEmpty = i;
        this.emptyRefactorDowngraded = z;
        this.isRecUserViewModelDelayInit = z2;
    }
}
