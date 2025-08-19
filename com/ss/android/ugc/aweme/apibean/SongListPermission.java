package com.ss.android.ugc.aweme.apibean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes42.dex */
public final class SongListPermission implements Serializable {

    @SerializedName("add_song_enable")
    public Boolean addSongEnable;

    @SerializedName("collect_enable")
    public boolean collectEnable;

    @SerializedName("delete_enable")
    public boolean deleteEnable;

    @SerializedName("edit_enable")
    public boolean editEnable;

    @SerializedName("edit_song_enable")
    public boolean editSongEnable;

    @SerializedName("privacy_enable")
    public boolean privacyEnable;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.editEnable), Boolean.valueOf(this.editSongEnable), Boolean.valueOf(this.privacyEnable), Boolean.valueOf(this.collectEnable), Boolean.valueOf(this.deleteEnable)};
    }

    public final SongListPermission copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return new SongListPermission(z, z2, z3, z4, z5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SongListPermission) {
            return CheckNpe.checkEqual(((SongListPermission) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SongListPermission:%s,%s,%s,%s,%s", LIZ());
    }

    public final Boolean getAddSongEnable() {
        return this.addSongEnable;
    }

    public final boolean getCollectEnable() {
        return this.collectEnable;
    }

    public final boolean getDeleteEnable() {
        return this.deleteEnable;
    }

    public final boolean getEditEnable() {
        return this.editEnable;
    }

    public final boolean getEditSongEnable() {
        return this.editSongEnable;
    }

    public final boolean getPrivacyEnable() {
        return this.privacyEnable;
    }

    public SongListPermission() {
        this(true, true, true, true, true);
    }

    /* renamed from: getAddSongEnable, reason: collision with other method in class */
    public final boolean m810getAddSongEnable() {
        Boolean bool = this.addSongEnable;
        if (bool != null) {
            return bool.booleanValue();
        }
        return this.editSongEnable;
    }

    public final void setAddSongEnable(Boolean bool) {
        this.addSongEnable = bool;
    }

    public final void setCollectEnable(boolean z) {
        this.collectEnable = z;
    }

    public final void setDeleteEnable(boolean z) {
        this.deleteEnable = z;
    }

    public final void setEditEnable(boolean z) {
        this.editEnable = z;
    }

    public final void setEditSongEnable(boolean z) {
        this.editSongEnable = z;
    }

    public final void setPrivacyEnable(boolean z) {
        this.privacyEnable = z;
    }

    public final void setAddSongEnable(boolean z) {
        this.addSongEnable = Boolean.valueOf(z);
    }

    public SongListPermission(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.editEnable = z;
        this.editSongEnable = z2;
        this.privacyEnable = z3;
        this.collectEnable = z4;
        this.deleteEnable = z5;
    }
}
