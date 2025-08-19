package com.tt.miniapp.trust;

import com.google.gson.annotations.SerializedName;
import java.util.Set;

/* loaded from: classes43.dex */
public final class GetStrategosResponseForceRequestModel {

    @SerializedName("enter_from_merge")
    public Set<String> enterFromMerges;

    @SerializedName("enter_position")
    public Set<String> enterPositions;

    @SerializedName("entrance_form")
    public Set<String> entranceForms;

    @SerializedName("has_version")
    public int hasVersion;

    @SerializedName("version")
    public long version;

    public final Set<String> getEnterFromMerges() {
        return this.enterFromMerges;
    }

    public final Set<String> getEnterPositions() {
        return this.enterPositions;
    }

    public final Set<String> getEntranceForms() {
        return this.entranceForms;
    }

    public final int getHasVersion() {
        return this.hasVersion;
    }

    public final long getVersion() {
        return this.version;
    }

    public final void setEnterFromMerges(Set<String> set) {
        this.enterFromMerges = set;
    }

    public final void setEnterPositions(Set<String> set) {
        this.enterPositions = set;
    }

    public final void setEntranceForms(Set<String> set) {
        this.entranceForms = set;
    }

    public final void setHasVersion(int i) {
        this.hasVersion = i;
    }

    public final void setVersion(long j) {
        this.version = j;
    }
}
