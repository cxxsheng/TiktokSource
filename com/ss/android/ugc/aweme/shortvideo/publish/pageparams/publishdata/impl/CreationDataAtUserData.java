package com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl;

import X.C739410Ssi;
import X.C756220Tej;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.model.ExtraMentionUserModel;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.AtUserData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.impl.CreationDataAtUserData;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes11.dex */
public final class CreationDataAtUserData implements AtUserData {
    public static final Parcelable.Creator<CreationDataAtUserData> CREATOR = new Parcelable.Creator<CreationDataAtUserData>() { // from class: X.0TKV
        @Override // android.os.Parcelable.Creator
        public final CreationDataAtUserData[] newArray(int i) {
            return new CreationDataAtUserData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CreationDataAtUserData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CreationDataAtUserData((CreationData) parcel.readParcelable(CreationDataAtUserData.class.getClassLoader()));
        }
    };
    public final CreationData creationData;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.creationData, i);
    }

    public final CreationData getCreationData() {
        return this.creationData;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.AtUserData
    public List<User> getNormalAtUsers() {
        List<User> listLIZIZ;
        ExtraMentionUserModel mentionUserModel = this.creationData.getShootModel().getMentionUserModel();
        if (mentionUserModel == null || (listLIZIZ = C756220Tej.LIZIZ(mentionUserModel)) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.AtUserData
    public List<C739410Ssi> getStickerAtUsers() {
        try {
            Iterable mStickerMentions = this.creationData.getPassThroughData().getMStickerMentions();
            if (mStickerMentions == null) {
                mStickerMentions = CollectionsKt__CollectionsKt.emptyList();
            }
            return SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.distinctBy(SequencesKt___SequencesKt.filterNotNull(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(mStickerMentions), AFLambdaS375S0000000_18.get$arr$(88))), AFLambdaS375S0000000_18.get$arr$(89)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.pu.pag20.pub56.im.cre51", "gstiatuse3", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    public CreationDataAtUserData(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.creationData = creationData;
    }
}
