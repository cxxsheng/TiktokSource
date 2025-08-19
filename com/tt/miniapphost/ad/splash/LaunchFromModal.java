package com.tt.miniapphost.ad.splash;

import com.google.gson.annotations.SerializedName;
import java.util.Set;

/* loaded from: classes4.dex */
public final class LaunchFromModal {

    @SerializedName("enter_form_merge")
    public Set<String> enterFormMerge;

    @SerializedName("enter_form_merge_block_list")
    public Set<String> enterFormMergeBlockList;

    @SerializedName("enter_position")
    public Set<String> enterPosition;

    @SerializedName("enter_position_block_list")
    public Set<String> enterPositionBlockList;

    @SerializedName("entrance_form")
    public Set<String> entranceForm;

    @SerializedName("entrance_form_block_list")
    public Set<String> entranceFormBlockList;

    public final Set<String> getEnterFormMerge() {
        return this.enterFormMerge;
    }

    public final Set<String> getEnterFormMergeBlockList() {
        return this.enterFormMergeBlockList;
    }

    public final Set<String> getEnterPosition() {
        return this.enterPosition;
    }

    public final Set<String> getEnterPositionBlockList() {
        return this.enterPositionBlockList;
    }

    public final Set<String> getEntranceForm() {
        return this.entranceForm;
    }

    public final Set<String> getEntranceFormBlockList() {
        return this.entranceFormBlockList;
    }

    public final void setEnterFormMerge(Set<String> set) {
        this.enterFormMerge = set;
    }

    public final void setEnterFormMergeBlockList(Set<String> set) {
        this.enterFormMergeBlockList = set;
    }

    public final void setEnterPosition(Set<String> set) {
        this.enterPosition = set;
    }

    public final void setEnterPositionBlockList(Set<String> set) {
        this.enterPositionBlockList = set;
    }

    public final void setEntranceForm(Set<String> set) {
        this.entranceForm = set;
    }

    public final void setEntranceFormBlockList(Set<String> set) {
        this.entranceFormBlockList = set;
    }
}
