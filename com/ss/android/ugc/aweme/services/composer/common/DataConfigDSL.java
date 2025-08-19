package com.ss.android.ugc.aweme.services.composer.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.services.external.ui.AICreationStickerInfo;
import com.ss.ugc.aweme.creation.MVDataConfig;
import com.ss.ugc.aweme.creation.NoteConfig;
import com.ss.ugc.aweme.creation.TextConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class DataConfigDSL extends DataConfigCompat {
    public static final Parcelable.Creator<DataConfigDSL> CREATOR = new Creator();

    public static final class Creator implements Parcelable.Creator<DataConfigDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DataConfigDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new DataConfigDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DataConfigDSL[] newArray(int i) {
            return new DataConfigDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.common.DataConfigCompat, com.ss.ugc.aweme.creation.DataConfig, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final MVDataConfig mvData(Function1<? super MVDataConfigCompat, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        MVDataConfigCompat mVDataConfigCompat = new MVDataConfigCompat();
        init.invoke(mVDataConfigCompat);
        setMvData(mVDataConfigCompat);
        return mVDataConfigCompat;
    }

    public final NoteConfig noteConfig(Function1<? super NoteConfig, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        NoteConfig noteConfig = new NoteConfig(null, null);
        init.invoke(noteConfig);
        setNoteConfig(noteConfig);
        return noteConfig;
    }

    public final TextConfig textConfig(Function1<? super TextConfig, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        TextConfig textConfig = new TextConfig(null, null);
        init.invoke(textConfig);
        setTextConfig(textConfig);
        return textConfig;
    }

    public final AICreationStickerInfo aiCreation(Function1<? super AICreationStickerInfo, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        AICreationStickerInfo aICreationStickerInfo = new AICreationStickerInfo(false, null, null, -1, null, -1, -1, null, false, null, null, null);
        init.invoke(aICreationStickerInfo);
        setAiCreationStickerInfo(aICreationStickerInfo);
        return aICreationStickerInfo;
    }
}
