package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.mvtheme.MvSourceItemInfo;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.mv.PhotoMv;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class PhotoMvCompat extends PhotoMv {
    public static final Parcelable.Creator<PhotoMvCompat> CREATOR = new Creator();
    public Effect effect;
    public ArrayList<String> selectMediaList;
    public ArrayList<MvSourceItemInfo> sourceItemList;
    public ArrayList<String> srcSelectMediaList;

    public static final class Creator implements Parcelable.Creator<PhotoMvCompat> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PhotoMvCompat createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new PhotoMvCompat();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PhotoMvCompat[] newArray(int i) {
            return new PhotoMvCompat[i];
        }
    }

    @Override // com.ss.ugc.aweme.mv.PhotoMv, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final Effect getEffect() {
        return this.effect;
    }

    public final ArrayList<String> getSelectMediaList() {
        return this.selectMediaList;
    }

    public final ArrayList<MvSourceItemInfo> getSourceItemList() {
        return this.sourceItemList;
    }

    public final ArrayList<String> getSrcSelectMediaList() {
        return this.srcSelectMediaList;
    }

    public PhotoMvCompat() {
        super(null, new ArrayList(), null);
        this.srcSelectMediaList = new ArrayList<>();
        this.selectMediaList = new ArrayList<>();
        this.sourceItemList = new ArrayList<>();
    }

    public final void setEffect(Effect effect) {
        this.effect = effect;
    }

    public final void setSelectMediaList(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.selectMediaList = arrayList;
    }

    public final void setSourceItemList(ArrayList<MvSourceItemInfo> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.sourceItemList = arrayList;
    }

    public final void setSrcSelectMediaList(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.srcSelectMediaList = arrayList;
    }
}
