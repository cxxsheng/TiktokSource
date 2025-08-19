package com.ss.android.ugc.aweme.album;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class TarotProcessorScene implements Parcelable {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TarotProcessorScene[] $VALUES;
    public static final TarotProcessorScene BarrierProcessorScene;
    public static final Parcelable.Creator<TarotProcessorScene> CREATOR;
    public static final TarotProcessorScene FilePickColorProcessorScene;
    public static final TarotProcessorScene HolderProcessorScene;
    public static final TarotProcessorScene ImageExtractFeatureProcessorScene;
    public static final TarotProcessorScene ImagePreCopyProcessorScene;
    public static final TarotProcessorScene ImagePreDecodeFirstMediaProcessorScene;
    public static final TarotProcessorScene ImageRecommendFrameProcessorScene;
    public static final TarotProcessorScene LivePhotoDecodeProcessorScene;
    public static final TarotProcessorScene MetaDataPreloadProcessorScene;
    public static final TarotProcessorScene MetaInfoProcessorScene;
    public static final TarotProcessorScene VideoCompileProcessorScene;
    public static final TarotProcessorScene VideoExtractFeatureProcessorScene;
    public static final TarotProcessorScene VideoPreCopyProcessorScene;
    public static final TarotProcessorScene VideoRecommendFrameProcessorScene;
    public static final TarotProcessorScene VideoToImageProcessorScene;
    public final int priority;
    public final float progressWeight;
    public final String scene;

    public static EnumEntries<TarotProcessorScene> getEntries() {
        return $ENTRIES;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(name());
    }

    public final int getPriority() {
        return this.priority;
    }

    public final float getProgressWeight() {
        return this.progressWeight;
    }

    public final String getScene() {
        return this.scene;
    }

    public static TarotProcessorScene[] values() {
        return (TarotProcessorScene[]) $VALUES.clone();
    }

    static {
        TarotProcessorScene tarotProcessorScene = new TarotProcessorScene("MetaInfoProcessorScene", 0, 100, 1.0f, "MetaInfoTask");
        MetaInfoProcessorScene = tarotProcessorScene;
        TarotProcessorScene tarotProcessorScene2 = new TarotProcessorScene("VideoToImageProcessorScene", 1, CameraPositionSearchWaitTime.DEFAULT, 1.0f, "VideoToImageTask");
        VideoToImageProcessorScene = tarotProcessorScene2;
        TarotProcessorScene tarotProcessorScene3 = new TarotProcessorScene("MetaDataPreloadProcessorScene", 2, 300, 1.0f, "MetadataPreloadTask");
        MetaDataPreloadProcessorScene = tarotProcessorScene3;
        TarotProcessorScene tarotProcessorScene4 = new TarotProcessorScene("VideoCompileProcessorScene", 3, 400, 6.0f, "VideoCompileTask");
        VideoCompileProcessorScene = tarotProcessorScene4;
        TarotProcessorScene tarotProcessorScene5 = new TarotProcessorScene("VideoPreCopyProcessorScene", 4, LivePhotoEditExperiments.DEFAULT, 2.0f, "VideoPreCopyTask");
        VideoPreCopyProcessorScene = tarotProcessorScene5;
        TarotProcessorScene tarotProcessorScene6 = new TarotProcessorScene("LivePhotoDecodeProcessorScene", 5, 700, 2.0f, "LivePhotoDecodeTask");
        LivePhotoDecodeProcessorScene = tarotProcessorScene6;
        TarotProcessorScene tarotProcessorScene7 = new TarotProcessorScene("ImagePreCopyProcessorScene", 6, 800, 2.0f, "ImagePreCopyTask");
        ImagePreCopyProcessorScene = tarotProcessorScene7;
        TarotProcessorScene tarotProcessorScene8 = new TarotProcessorScene("ImagePreDecodeFirstMediaProcessorScene", 7, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 3.0f, "ImagePreDecodeFirstMediaTask");
        ImagePreDecodeFirstMediaProcessorScene = tarotProcessorScene8;
        TarotProcessorScene tarotProcessorScene9 = new TarotProcessorScene("FilePickColorProcessorScene", 8, 2100, 0.0f, "FilePickColorTask");
        FilePickColorProcessorScene = tarotProcessorScene9;
        TarotProcessorScene tarotProcessorScene10 = new TarotProcessorScene("VideoRecommendFrameProcessorScene", 9, 2200, 0.0f, "VideoRecommendFrameTask");
        VideoRecommendFrameProcessorScene = tarotProcessorScene10;
        TarotProcessorScene tarotProcessorScene11 = new TarotProcessorScene("VideoExtractFeatureProcessorScene", 10, 2300, 0.0f, "VideoExtractFeatureTask");
        VideoExtractFeatureProcessorScene = tarotProcessorScene11;
        TarotProcessorScene tarotProcessorScene12 = new TarotProcessorScene("ImageRecommendFrameProcessorScene", 11, 2400, 1.0f, "ImageRecommendFrameTask");
        ImageRecommendFrameProcessorScene = tarotProcessorScene12;
        TarotProcessorScene tarotProcessorScene13 = new TarotProcessorScene("ImageExtractFeatureProcessorScene", 12, 2500, 0.0f, "ImageExtractFeatureTask");
        ImageExtractFeatureProcessorScene = tarotProcessorScene13;
        TarotProcessorScene tarotProcessorScene14 = new TarotProcessorScene("HolderProcessorScene", 13, 10000, 0.0f, "HolderTask");
        HolderProcessorScene = tarotProcessorScene14;
        TarotProcessorScene tarotProcessorScene15 = new TarotProcessorScene("BarrierProcessorScene", 14, 10000, 0.0f, "BarrierTask");
        BarrierProcessorScene = tarotProcessorScene15;
        TarotProcessorScene[] tarotProcessorSceneArr = {tarotProcessorScene, tarotProcessorScene2, tarotProcessorScene3, tarotProcessorScene4, tarotProcessorScene5, tarotProcessorScene6, tarotProcessorScene7, tarotProcessorScene8, tarotProcessorScene9, tarotProcessorScene10, tarotProcessorScene11, tarotProcessorScene12, tarotProcessorScene13, tarotProcessorScene14, tarotProcessorScene15};
        $VALUES = tarotProcessorSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tarotProcessorSceneArr);
        CREATOR = new Parcelable.Creator<TarotProcessorScene>() { // from class: X.0QQ4
            @Override // android.os.Parcelable.Creator
            public final TarotProcessorScene[] newArray(int i) {
                return new TarotProcessorScene[i];
            }

            @Override // android.os.Parcelable.Creator
            public final TarotProcessorScene createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return TarotProcessorScene.valueOf(parcel.readString());
            }
        };
    }

    public static TarotProcessorScene valueOf(String str) {
        return (TarotProcessorScene) Enum.valueOf(TarotProcessorScene.class, str);
    }

    public TarotProcessorScene(String str, int i, int i2, float f, String str2) {
        this.scene = str2;
        this.priority = i2;
        this.progressWeight = f;
    }
}
