package com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl;

import X.C739410Ssi;
import X.C756220Tej;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.model.ExtraMentionUserModel;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.AtUserData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.EditModelAtUserData;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class EditModelAtUserData implements AtUserData {
    public static final Parcelable.Creator<EditModelAtUserData> CREATOR = new Parcelable.Creator<EditModelAtUserData>() { // from class: X.0TIZ
        @Override // android.os.Parcelable.Creator
        public final EditModelAtUserData[] newArray(int i) {
            return new EditModelAtUserData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditModelAtUserData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EditModelAtUserData((VideoPublishEditModel) parcel.readParcelable(EditModelAtUserData.class.getClassLoader()));
        }
    };
    public final VideoPublishEditModel editModel;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.editModel, i);
    }

    public final VideoPublishEditModel getEditModel() {
        return this.editModel;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.AtUserData
    public List<C739410Ssi> getStickerAtUsers() {
        ArrayList<C739410Ssi> publishTitleMention = this.editModel.getPublishTitleMention();
        if (publishTitleMention == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return publishTitleMention;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.AtUserData
    public List<User> getNormalAtUsers() {
        ExtraMentionUserModel mentionUserModel = this.editModel.mentionUserModel;
        Intrinsics.checkNotNullExpressionValue(mentionUserModel, "mentionUserModel");
        List<User> listLIZIZ = C756220Tej.LIZIZ(mentionUserModel);
        if (listLIZIZ == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listLIZIZ;
    }

    public EditModelAtUserData(VideoPublishEditModel editModel) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        this.editModel = editModel;
    }
}
