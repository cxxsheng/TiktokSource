package com.ss.android.ugc.aweme.shortvideo.infini;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageAdvanceEditEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdvanceEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.SuppressSaveToDraft;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniAdvanceEditEffectData implements Parcelable, Serializable {
    public static final Parcelable.Creator<InfiniAdvanceEditEffectData> CREATOR = new Parcelable.Creator<InfiniAdvanceEditEffectData>() { // from class: X.0SwM
        @Override // android.os.Parcelable.Creator
        public final InfiniAdvanceEditEffectData[] newArray(int i) {
            return new InfiniAdvanceEditEffectData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniAdvanceEditEffectData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(InfiniAdvanceEditEffectData.class.getClassLoader()));
            }
            return new InfiniAdvanceEditEffectData(arrayList);
        }
    };

    @SuppressSaveToDraft
    public volatile transient EffectCategoryModel a;

    @CCG(draftName = "advance_edit_effect_list", owner = "huangmingfeng.ashen")
    public List<EditPageAdvanceEditEffectMobModel> advanceEditEffectList;

    @SuppressSaveToDraft
    public volatile transient int b;

    @SuppressSaveToDraft
    public volatile transient EffectCategoryModel c;

    @SuppressSaveToDraft
    public volatile transient int d;

    @SuppressSaveToDraft
    public volatile transient EffectCategoryModel e;

    @SuppressSaveToDraft
    public volatile transient int f;

    public static /* synthetic */ void getLastGraphicEffectPosition$annotations() {
    }

    public static /* synthetic */ void getLastGraphicEffectTab$annotations() {
    }

    public static /* synthetic */ void getLastHotEffectPosition$annotations() {
    }

    public static /* synthetic */ void getLastPersonalEffectPosition$annotations() {
    }

    public static /* synthetic */ void getLastPersonalEffectTab$annotations() {
    }

    public static /* synthetic */ void getLastUnknownEffectTab$annotations() {
    }

    public final InfiniAdvanceEditEffectData copy(List<EditPageAdvanceEditEffectMobModel> advanceEditEffectList) {
        Intrinsics.checkNotNullParameter(advanceEditEffectList, "advanceEditEffectList");
        return new InfiniAdvanceEditEffectData(advanceEditEffectList);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<EditPageAdvanceEditEffectMobModel> list = this.advanceEditEffectList;
        dest.writeInt(list.size());
        Iterator<EditPageAdvanceEditEffectMobModel> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
    }

    public final List<EditPageAdvanceEditEffectMobModel> getAdvanceEditEffectList() {
        return this.advanceEditEffectList;
    }

    public final int getLastGraphicEffectPosition() {
        return this.b;
    }

    public final EffectCategoryModel getLastGraphicEffectTab() {
        return this.a;
    }

    public final int getLastHotEffectPosition() {
        return this.f;
    }

    public final int getLastPersonalEffectPosition() {
        return this.d;
    }

    public final EffectCategoryModel getLastPersonalEffectTab() {
        return this.c;
    }

    public final EffectCategoryModel getLastUnknownEffectTab() {
        return this.e;
    }

    public int hashCode() {
        return Objects.hash(this.advanceEditEffectList);
    }

    public String toString() {
        return CheckNpe.toStringFormat("InfiniAdvanceEditEffectData:%s", this.advanceEditEffectList);
    }

    public InfiniAdvanceEditEffectData() {
        this(new ArrayList());
    }

    public final void setLastGraphicEffectPosition(int i) {
        this.b = i;
    }

    public final void setLastGraphicEffectTab(EffectCategoryModel effectCategoryModel) {
        this.a = effectCategoryModel;
    }

    public final void setLastHotEffectPosition(int i) {
        this.f = i;
    }

    public final void setLastPersonalEffectPosition(int i) {
        this.d = i;
    }

    public final void setLastPersonalEffectTab(EffectCategoryModel effectCategoryModel) {
        this.c = effectCategoryModel;
    }

    public final void setLastUnknownEffectTab(EffectCategoryModel effectCategoryModel) {
        this.e = effectCategoryModel;
    }

    public final void setAdvanceEditEffectList(List<EditPageAdvanceEditEffectMobModel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.advanceEditEffectList = list;
    }

    public InfiniAdvanceEditEffectData(List<EditPageAdvanceEditEffectMobModel> advanceEditEffectList) {
        Intrinsics.checkNotNullParameter(advanceEditEffectList, "advanceEditEffectList");
        this.advanceEditEffectList = advanceEditEffectList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniAdvanceEditEffectData)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((InfiniAdvanceEditEffectData) obj).advanceEditEffectList}, new Object[]{this.advanceEditEffectList});
    }
}
