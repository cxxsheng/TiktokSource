package com.ss.android.ugc.aweme.shortvideo.infini;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.groot.GrootStickerModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.SuppressSaveToDraft;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniBaseSticker;
import com.ss.android.ugc.aweme.shortvideo.recordsticker.RecordGrootModel;
import com.ss.android.ugc.aweme.sticker.data.GrootDetailInfoStruct;
import com.ss.android.ugc.aweme.sticker.data.GrootModelResultStruct;
import com.ss.android.ugc.aweme.sticker.model.InteractStickerData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniPackStickerData implements Parcelable, Serializable {
    public static final Parcelable.Creator<InfiniPackStickerData> CREATOR = new Parcelable.Creator<InfiniPackStickerData>() { // from class: X.0S0B
        @Override // android.os.Parcelable.Creator
        public final InfiniPackStickerData[] newArray(int i) {
            return new InfiniPackStickerData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniPackStickerData createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList2.add(parcel.readParcelable(InfiniPackStickerData.class.getClassLoader()));
            }
            int i3 = parcel.readInt();
            InfoStickerModel infoStickerModel = (InfoStickerModel) parcel.readParcelable(InfiniPackStickerData.class.getClassLoader());
            InteractStickerData interactStickerData = (InteractStickerData) parcel.readParcelable(InfiniPackStickerData.class.getClassLoader());
            GrootStickerModel grootStickerModel = (GrootStickerModel) parcel.readSerializable();
            GrootModelResultStruct grootModelResultStruct = (GrootModelResultStruct) parcel.readSerializable();
            RecordGrootModel recordGrootModel = (RecordGrootModel) parcel.readSerializable();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i4 = parcel.readInt();
                arrayList = new ArrayList(i4);
                for (int i5 = 0; i5 != i4; i5++) {
                    arrayList.add(parcel.readParcelable(InfiniPackStickerData.class.getClassLoader()));
                }
            }
            return new InfiniPackStickerData(arrayList2, i3, infoStickerModel, interactStickerData, grootStickerModel, grootModelResultStruct, recordGrootModel, arrayList, (Effect) parcel.readParcelable(InfiniPackStickerData.class.getClassLoader()));
        }
    };

    @CCG(draftName = "effect_poi_style_list", owner = "huangmingfeng.ashen")
    public ArrayList<Effect> effectPoiStyleList;

    @SuppressSaveToDraft
    public GrootModelResultStruct<GrootDetailInfoStruct> grootModelResultStructFromSmartScan;

    @SuppressSaveToDraft
    public GrootStickerModel grootStickerModel;

    @SuppressSaveToDraft
    public boolean hasChallengeHashTagAutoAdded;

    @CCG(draftName = "info_sticker_model", owner = "chenwei.hander")
    public InfoStickerModel infoStickerModel;

    @CCG(draftName = "interact_sticker", owner = "chenwei.hander")
    public InteractStickerData interactStickerData;

    @SuppressSaveToDraft
    public RecordGrootModel recordGrootModel;

    @CCG(draftName = "selected_effect_poi_style", owner = "huangmingfeng.ashen")
    public Effect selectedEffectPoiStyle;

    @CCG(draftName = "stickers", owner = "zhaoleihe")
    public final List<InfiniBaseSticker> stickers;

    @SerializedName("text_stickers_hash")
    public int textStickersRenderHash;

    @Deprecated(message = "Infini 2期以后废弃")
    public static /* synthetic */ void getStickers$annotations() {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<InfiniBaseSticker> list = this.stickers;
        dest.writeInt(list.size());
        Iterator<InfiniBaseSticker> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        dest.writeInt(this.textStickersRenderHash);
        dest.writeParcelable(this.infoStickerModel, i);
        dest.writeParcelable(this.interactStickerData, i);
        dest.writeSerializable(this.grootStickerModel);
        dest.writeSerializable(this.grootModelResultStructFromSmartScan);
        dest.writeSerializable(this.recordGrootModel);
        ArrayList<Effect> arrayList = this.effectPoiStyleList;
        if (arrayList == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(arrayList.size());
            Iterator<Effect> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                dest.writeParcelable(it2.next(), i);
            }
        }
        dest.writeParcelable(this.selectedEffectPoiStyle, i);
    }

    public final ArrayList<Effect> getEffectPoiStyleList() {
        return this.effectPoiStyleList;
    }

    public final GrootModelResultStruct<GrootDetailInfoStruct> getGrootModelResultStructFromSmartScan() {
        return this.grootModelResultStructFromSmartScan;
    }

    public final GrootStickerModel getGrootStickerModel() {
        return this.grootStickerModel;
    }

    public final boolean getHasChallengeHashTagAutoAdded() {
        return this.hasChallengeHashTagAutoAdded;
    }

    public final InfoStickerModel getInfoStickerModel() {
        return this.infoStickerModel;
    }

    public final InteractStickerData getInteractStickerData() {
        return this.interactStickerData;
    }

    public final RecordGrootModel getRecordGrootModel() {
        return this.recordGrootModel;
    }

    public final Effect getSelectedEffectPoiStyle() {
        return this.selectedEffectPoiStyle;
    }

    public final List<InfiniBaseSticker> getStickers() {
        return this.stickers;
    }

    public final int getTextStickersRenderHash() {
        return this.textStickersRenderHash;
    }

    public InfiniPackStickerData() {
        this(new ArrayList(), 0, null, new InteractStickerData(new CopyOnWriteArrayList()), new GrootStickerModel(), null, null, new ArrayList(), null);
    }

    public final void setEffectPoiStyleList(ArrayList<Effect> arrayList) {
        this.effectPoiStyleList = arrayList;
    }

    public final void setGrootModelResultStructFromSmartScan(GrootModelResultStruct<GrootDetailInfoStruct> grootModelResultStruct) {
        this.grootModelResultStructFromSmartScan = grootModelResultStruct;
    }

    public final void setGrootStickerModel(GrootStickerModel grootStickerModel) {
        this.grootStickerModel = grootStickerModel;
    }

    public final void setHasChallengeHashTagAutoAdded(boolean z) {
        this.hasChallengeHashTagAutoAdded = z;
    }

    public final void setInfoStickerModel(InfoStickerModel infoStickerModel) {
        this.infoStickerModel = infoStickerModel;
    }

    public final void setInteractStickerData(InteractStickerData interactStickerData) {
        this.interactStickerData = interactStickerData;
    }

    public final void setRecordGrootModel(RecordGrootModel recordGrootModel) {
        this.recordGrootModel = recordGrootModel;
    }

    public final void setSelectedEffectPoiStyle(Effect effect) {
        this.selectedEffectPoiStyle = effect;
    }

    public final void setTextStickersRenderHash(int i) {
        this.textStickersRenderHash = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x006f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData.equals(java.lang.Object):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public InfiniPackStickerData(List<? extends InfiniBaseSticker> stickers, int i, InfoStickerModel infoStickerModel, InteractStickerData interactStickerData, GrootStickerModel grootStickerModel, GrootModelResultStruct<GrootDetailInfoStruct> grootModelResultStruct, RecordGrootModel recordGrootModel, ArrayList<Effect> arrayList, Effect effect) {
        Intrinsics.checkNotNullParameter(stickers, "stickers");
        this.stickers = stickers;
        this.textStickersRenderHash = i;
        this.infoStickerModel = infoStickerModel;
        this.interactStickerData = interactStickerData;
        this.grootStickerModel = grootStickerModel;
        this.grootModelResultStructFromSmartScan = grootModelResultStruct;
        this.recordGrootModel = recordGrootModel;
        this.effectPoiStyleList = arrayList;
        this.selectedEffectPoiStyle = effect;
    }
}
