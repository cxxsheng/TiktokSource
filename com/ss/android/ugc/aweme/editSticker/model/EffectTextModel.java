package com.ss.android.ugc.aweme.editSticker.model;

import X.C1098304Be;
import X.C527300KfN;
import X.C540660L2f;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.draft.DraftTransMark;
import com.ss.android.ugc.aweme.editSticker.model.CreateAwemeCoverInfo;
import com.ss.android.ugc.aweme.editSticker.model.EffectTextModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public class EffectTextModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<EffectTextModel> CREATOR = new Parcelable.Creator<EffectTextModel>() { // from class: X.0SgK
        @Override // android.os.Parcelable.Creator
        public final EffectTextModel[] newArray(int i) {
            return new EffectTextModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EffectTextModel createFromParcel(Parcel parcel) {
            boolean z;
            CreateAwemeCoverInfo createAwemeCoverInfoCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            StickerItemModel stickerItemModel = (StickerItemModel) parcel.readParcelable(EffectTextModel.class.getClassLoader());
            Integer numValueOf = null;
            if (parcel.readInt() == 0) {
                createAwemeCoverInfoCreateFromParcel = null;
            } else {
                createAwemeCoverInfoCreateFromParcel = CreateAwemeCoverInfo.CREATOR.createFromParcel(parcel);
            }
            CreateAwemeCoverInfo createAwemeCoverInfo = createAwemeCoverInfoCreateFromParcel;
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new EffectTextModel(z, stickerItemModel, createAwemeCoverInfo, string, numValueOf);
        }
    };

    @SerializedName("cover_frame_index")
    public Integer coverFrameIndex;

    @SerializedName("cover_select_from")
    public String coverSelectedFrom;

    @SerializedName("create_aweme_cover_info")
    public CreateAwemeCoverInfo createAwemeCoverInfo;

    @SerializedName("has_cover_text")
    public boolean hasCoverText;

    @SerializedName("text_sticker")
    @DraftTransMark
    public StickerItemModel textSticker;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.hasCoverText ? 1 : 0);
        dest.writeParcelable(this.textSticker, i);
        CreateAwemeCoverInfo createAwemeCoverInfo = this.createAwemeCoverInfo;
        if (createAwemeCoverInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            createAwemeCoverInfo.writeToParcel(dest, i);
        }
        dest.writeString(this.coverSelectedFrom);
        Integer num = this.coverFrameIndex;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
    }

    public final Integer getCoverFrameIndex() {
        return this.coverFrameIndex;
    }

    public final String getCoverSelectedFrom() {
        return this.coverSelectedFrom;
    }

    public final CreateAwemeCoverInfo getCreateAwemeCoverInfo() {
        return this.createAwemeCoverInfo;
    }

    public final boolean getHasCoverText() {
        return this.hasCoverText;
    }

    public final StickerItemModel getTextSticker() {
        return this.textSticker;
    }

    public EffectTextModel() {
        this(false, null, null, null, null);
    }

    public final void reset() {
        this.hasCoverText = false;
        this.textSticker = null;
        this.createAwemeCoverInfo = null;
    }

    public final boolean isCoverTextValid() {
        StickerItemModel stickerItemModel;
        String str;
        if (!this.hasCoverText || (stickerItemModel = this.textSticker) == null || (str = stickerItemModel.path) == null || str.length() == 0) {
            return false;
        }
        return true;
    }

    public final void setCoverFrameIndex(Integer num) {
        this.coverFrameIndex = num;
    }

    public final void setCoverSelectedFrom(String str) {
        this.coverSelectedFrom = str;
    }

    public final void setCreateAwemeCoverInfo(CreateAwemeCoverInfo createAwemeCoverInfo) {
        this.createAwemeCoverInfo = createAwemeCoverInfo;
    }

    public final void setHasCoverText(boolean z) {
        this.hasCoverText = z;
    }

    public final void setTextSticker(StickerItemModel stickerItemModel) {
        this.textSticker = stickerItemModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Bitmap mergeCoverText(Bitmap coverBitmap) {
        StickerItemModel stickerItemModel;
        boolean z;
        T t2;
        Intrinsics.checkNotNullParameter(coverBitmap, "coverBitmap");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = coverBitmap;
        if (this.hasCoverText && (stickerItemModel = this.textSticker) != null) {
            try {
                int width = coverBitmap.getWidth();
                Pair<Integer, Integer> pairLIZJ = C527300KfN.LIZJ(stickerItemModel.path);
                if (coverBitmap.getWidth() > coverBitmap.getHeight() && pairLIZJ.getSecond().intValue() > pairLIZJ.getFirst().intValue()) {
                    z = true;
                } else {
                    z = false;
                }
                if (pairLIZJ.getFirst().intValue() != 0 && pairLIZJ.getSecond().intValue() != 0 && z) {
                    int iIntValue = (int) ((width * pairLIZJ.getSecond().intValue()) / pairLIZJ.getFirst().floatValue());
                    String path = stickerItemModel.path;
                    Intrinsics.checkNotNullExpressionValue(path, "path");
                    Bitmap bitmapLIZIZ = C527300KfN.LIZIZ(width, iIntValue, path);
                    Bitmap bitmap = coverBitmap;
                    if (bitmapLIZIZ != null) {
                        Bitmap bitmapLIZ = C1098304Be.LIZ(coverBitmap, bitmapLIZIZ);
                        bitmap = coverBitmap;
                        if (bitmapLIZ != null) {
                            bitmap = bitmapLIZ;
                        }
                    }
                    C540660L2f.LJI(bitmapLIZIZ);
                    t2 = bitmap;
                } else {
                    String path2 = stickerItemModel.path;
                    Intrinsics.checkNotNullExpressionValue(path2, "path");
                    Bitmap bitmapLIZIZ2 = C527300KfN.LIZIZ(width, coverBitmap.getHeight(), path2);
                    Bitmap bitmapLJ = C540660L2f.LJ(coverBitmap, bitmapLIZIZ2);
                    C540660L2f.LJI(bitmapLIZIZ2);
                    Intrinsics.checkNotNull(bitmapLJ);
                    t2 = bitmapLJ;
                }
                objectRef.element = t2;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.mo.eff42", "mercovte", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (Bitmap) objectRef.element;
    }

    public EffectTextModel(boolean z, StickerItemModel stickerItemModel, CreateAwemeCoverInfo createAwemeCoverInfo, String str, Integer num) {
        this.hasCoverText = z;
        this.textSticker = stickerItemModel;
        this.createAwemeCoverInfo = createAwemeCoverInfo;
        this.coverSelectedFrom = str;
        this.coverFrameIndex = num;
    }
}
