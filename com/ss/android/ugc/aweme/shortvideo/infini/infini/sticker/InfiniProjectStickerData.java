package com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.SuppressSaveToDraft;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.InfiniProjectStickerData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.ReadTextModel;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class InfiniProjectStickerData implements Serializable, Parcelable {
    public static final Parcelable.Creator<InfiniProjectStickerData> CREATOR = new Parcelable.Creator<InfiniProjectStickerData>() { // from class: X.0T02
        @Override // android.os.Parcelable.Creator
        public final InfiniProjectStickerData[] newArray(int i) {
            return new InfiniProjectStickerData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniProjectStickerData createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            InteractStickerStruct interactStickerStruct = (InteractStickerStruct) parcel.readSerializable();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readSerializable());
            }
            String string4 = parcel.readString();
            InteractStickerStruct interactStickerStruct2 = (InteractStickerStruct) parcel.readSerializable();
            InteractStickerStruct interactStickerStruct3 = (InteractStickerStruct) parcel.readSerializable();
            InteractStickerStruct interactStickerStruct4 = (InteractStickerStruct) parcel.readSerializable();
            FlashMobExtraData flashMobExtraData = (FlashMobExtraData) parcel.readParcelable(InfiniProjectStickerData.class.getClassLoader());
            InteractStickerStruct interactStickerStruct5 = (InteractStickerStruct) parcel.readSerializable();
            InteractStickerStruct interactStickerStruct6 = (InteractStickerStruct) parcel.readSerializable();
            InteractStickerStruct interactStickerStruct7 = (InteractStickerStruct) parcel.readSerializable();
            Pair pair = (Pair) parcel.readSerializable();
            InteractStickerStruct interactStickerStruct8 = (InteractStickerStruct) parcel.readSerializable();
            InteractStickerStruct interactStickerStruct9 = (InteractStickerStruct) parcel.readSerializable();
            int i3 = parcel.readInt();
            LinkedHashSet linkedHashSet = new LinkedHashSet(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                linkedHashSet.add(parcel.readString());
            }
            int i5 = parcel.readInt();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet(i5);
            for (int i6 = 0; i6 != i5; i6++) {
                linkedHashSet2.add(ReadTextModel.CREATOR.createFromParcel(parcel));
            }
            return new InfiniProjectStickerData(interactStickerStruct, z, string, string2, string3, arrayList, string4, interactStickerStruct2, interactStickerStruct3, interactStickerStruct4, flashMobExtraData, interactStickerStruct5, interactStickerStruct6, interactStickerStruct7, pair, interactStickerStruct8, interactStickerStruct9, linkedHashSet, linkedHashSet2);
        }
    };

    @SuppressSaveToDraft
    public String autoAddText;

    @CCG(draftName = "conversation_sticker", owner = "chenshijie.12")
    public InteractStickerStruct conversationStickerStruct;

    @SuppressSaveToDraft
    public List<? extends InteractStickerStruct> extraInteractArea;

    @CCG(draftName = "flash_mob_extra_data", owner = "yijinhan.1")
    public FlashMobExtraData flashMobExtraData;

    @CCG(draftName = "flash_mob_sticker", owner = "chenwei.hander")
    public InteractStickerStruct flashMobStickerStruct;

    @CCG(draftName = "hashtag_sticker", owner = "hechenyi.828")
    public InteractStickerStruct hashtagStickerStruct;

    @SuppressSaveToDraft
    public String imStoryToUserId;

    @SuppressSaveToDraft
    public String imStoryToUserNickname;

    @SuppressSaveToDraft
    public Set<String> invalidTextTemplate;

    @SuppressSaveToDraft
    public boolean isShowRedPackSticker;

    @CCG(draftName = "live_notice_sticker", owner = "chenwei.hander")
    public InteractStickerStruct liveNoticeStruct;

    @CCG(draftName = "live_tag_struct", owner = "wangzheng.hz")
    public InteractStickerStruct liveTagStruct;

    @SuppressSaveToDraft
    public String mStickerID;

    @CCG(draftName = "music_sticker", owner = "huangmingfeng.ashen")
    public InteractStickerStruct musicStickerStruct;

    @CCG(draftName = "preview_size", owner = "chenwei.hander")
    public Pair<Integer, Integer> previewSize;

    @CCG(draftName = "question_answer_sticker", owner = "chenwei.hander")
    public InteractStickerStruct qaStickerStruct;

    @CCG(draftName = "comment_sticker", owner = "chenwei.hander")
    public InteractStickerStruct replyStickerStruct;

    @SuppressSaveToDraft
    public Set<ReadTextModel> textTemplateReadSet;

    @CCG(draftName = "vote_sticker", owner = "chenwei.hander")
    public InteractStickerStruct voteStickerStruct;

    @Deprecated(message = "use RecordPropModel#propId instead, 这个字段表示拍摄页的道具，放在贴纸里不合适，准备废弃")
    public static /* synthetic */ void getMStickerID$annotations() {
    }

    public final InfiniProjectStickerData copy(InteractStickerStruct interactStickerStruct, boolean z, String str, String str2, String str3, List<? extends InteractStickerStruct> extraInteractArea, String autoAddText, InteractStickerStruct interactStickerStruct2, InteractStickerStruct interactStickerStruct3, InteractStickerStruct interactStickerStruct4, FlashMobExtraData flashMobExtraData, InteractStickerStruct interactStickerStruct5, InteractStickerStruct interactStickerStruct6, InteractStickerStruct interactStickerStruct7, Pair<Integer, Integer> pair, InteractStickerStruct interactStickerStruct8, InteractStickerStruct interactStickerStruct9, Set<String> invalidTextTemplate, Set<ReadTextModel> textTemplateReadSet) {
        Intrinsics.checkNotNullParameter(extraInteractArea, "extraInteractArea");
        Intrinsics.checkNotNullParameter(autoAddText, "autoAddText");
        Intrinsics.checkNotNullParameter(invalidTextTemplate, "invalidTextTemplate");
        Intrinsics.checkNotNullParameter(textTemplateReadSet, "textTemplateReadSet");
        return new InfiniProjectStickerData(interactStickerStruct, z, str, str2, str3, extraInteractArea, autoAddText, interactStickerStruct2, interactStickerStruct3, interactStickerStruct4, flashMobExtraData, interactStickerStruct5, interactStickerStruct6, interactStickerStruct7, pair, interactStickerStruct8, interactStickerStruct9, invalidTextTemplate, textTemplateReadSet);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniProjectStickerData)) {
            return false;
        }
        InfiniProjectStickerData infiniProjectStickerData = (InfiniProjectStickerData) obj;
        return Intrinsics.areEqual(this.liveNoticeStruct, infiniProjectStickerData.liveNoticeStruct) && this.isShowRedPackSticker == infiniProjectStickerData.isShowRedPackSticker && Intrinsics.areEqual(this.mStickerID, infiniProjectStickerData.mStickerID) && Intrinsics.areEqual(this.imStoryToUserId, infiniProjectStickerData.imStoryToUserId) && Intrinsics.areEqual(this.imStoryToUserNickname, infiniProjectStickerData.imStoryToUserNickname) && Intrinsics.areEqual(this.extraInteractArea, infiniProjectStickerData.extraInteractArea) && Intrinsics.areEqual(this.autoAddText, infiniProjectStickerData.autoAddText) && Intrinsics.areEqual(this.liveTagStruct, infiniProjectStickerData.liveTagStruct) && Intrinsics.areEqual(this.flashMobStickerStruct, infiniProjectStickerData.flashMobStickerStruct) && Intrinsics.areEqual(this.hashtagStickerStruct, infiniProjectStickerData.hashtagStickerStruct) && Intrinsics.areEqual(this.flashMobExtraData, infiniProjectStickerData.flashMobExtraData) && Intrinsics.areEqual(this.voteStickerStruct, infiniProjectStickerData.voteStickerStruct) && Intrinsics.areEqual(this.replyStickerStruct, infiniProjectStickerData.replyStickerStruct) && Intrinsics.areEqual(this.qaStickerStruct, infiniProjectStickerData.qaStickerStruct) && Intrinsics.areEqual(this.previewSize, infiniProjectStickerData.previewSize) && Intrinsics.areEqual(this.musicStickerStruct, infiniProjectStickerData.musicStickerStruct) && Intrinsics.areEqual(this.conversationStickerStruct, infiniProjectStickerData.conversationStickerStruct) && Intrinsics.areEqual(this.invalidTextTemplate, infiniProjectStickerData.invalidTextTemplate) && Intrinsics.areEqual(this.textTemplateReadSet, infiniProjectStickerData.textTemplateReadSet);
    }

    public int hashCode() {
        InteractStickerStruct interactStickerStruct = this.liveNoticeStruct;
        int iHashCode = (((interactStickerStruct == null ? 0 : interactStickerStruct.hashCode()) * 31) + (this.isShowRedPackSticker ? 1231 : 1237)) * 31;
        String str = this.mStickerID;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.imStoryToUserId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.imStoryToUserNickname;
        int iHashCode4 = (((((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.extraInteractArea.hashCode()) * 31) + this.autoAddText.hashCode()) * 31;
        InteractStickerStruct interactStickerStruct2 = this.liveTagStruct;
        int iHashCode5 = (iHashCode4 + (interactStickerStruct2 == null ? 0 : interactStickerStruct2.hashCode())) * 31;
        InteractStickerStruct interactStickerStruct3 = this.flashMobStickerStruct;
        int iHashCode6 = (iHashCode5 + (interactStickerStruct3 == null ? 0 : interactStickerStruct3.hashCode())) * 31;
        InteractStickerStruct interactStickerStruct4 = this.hashtagStickerStruct;
        int iHashCode7 = (iHashCode6 + (interactStickerStruct4 == null ? 0 : interactStickerStruct4.hashCode())) * 31;
        FlashMobExtraData flashMobExtraData = this.flashMobExtraData;
        int iHashCode8 = (iHashCode7 + (flashMobExtraData == null ? 0 : flashMobExtraData.hashCode())) * 31;
        InteractStickerStruct interactStickerStruct5 = this.voteStickerStruct;
        int iHashCode9 = (iHashCode8 + (interactStickerStruct5 == null ? 0 : interactStickerStruct5.hashCode())) * 31;
        InteractStickerStruct interactStickerStruct6 = this.replyStickerStruct;
        int iHashCode10 = (iHashCode9 + (interactStickerStruct6 == null ? 0 : interactStickerStruct6.hashCode())) * 31;
        InteractStickerStruct interactStickerStruct7 = this.qaStickerStruct;
        int iHashCode11 = (iHashCode10 + (interactStickerStruct7 == null ? 0 : interactStickerStruct7.hashCode())) * 31;
        Pair<Integer, Integer> pair = this.previewSize;
        int iHashCode12 = (iHashCode11 + (pair == null ? 0 : pair.hashCode())) * 31;
        InteractStickerStruct interactStickerStruct8 = this.musicStickerStruct;
        int iHashCode13 = (iHashCode12 + (interactStickerStruct8 == null ? 0 : interactStickerStruct8.hashCode())) * 31;
        InteractStickerStruct interactStickerStruct9 = this.conversationStickerStruct;
        return ((((iHashCode13 + (interactStickerStruct9 != null ? interactStickerStruct9.hashCode() : 0)) * 31) + this.invalidTextTemplate.hashCode()) * 31) + this.textTemplateReadSet.hashCode();
    }

    public String toString() {
        return "InfiniProjectStickerData(liveNoticeStruct=" + this.liveNoticeStruct + ", isShowRedPackSticker=" + this.isShowRedPackSticker + ", mStickerID=" + this.mStickerID + ", imStoryToUserId=" + this.imStoryToUserId + ", imStoryToUserNickname=" + this.imStoryToUserNickname + ", extraInteractArea=" + this.extraInteractArea + ", autoAddText=" + this.autoAddText + ", liveTagStruct=" + this.liveTagStruct + ", flashMobStickerStruct=" + this.flashMobStickerStruct + ", hashtagStickerStruct=" + this.hashtagStickerStruct + ", flashMobExtraData=" + this.flashMobExtraData + ", voteStickerStruct=" + this.voteStickerStruct + ", replyStickerStruct=" + this.replyStickerStruct + ", qaStickerStruct=" + this.qaStickerStruct + ", previewSize=" + this.previewSize + ", musicStickerStruct=" + this.musicStickerStruct + ", conversationStickerStruct=" + this.conversationStickerStruct + ", invalidTextTemplate=" + this.invalidTextTemplate + ", textTemplateReadSet=" + this.textTemplateReadSet + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(this.liveNoticeStruct);
        dest.writeInt(this.isShowRedPackSticker ? 1 : 0);
        dest.writeString(this.mStickerID);
        dest.writeString(this.imStoryToUserId);
        dest.writeString(this.imStoryToUserNickname);
        List<? extends InteractStickerStruct> list = this.extraInteractArea;
        dest.writeInt(list.size());
        Iterator<? extends InteractStickerStruct> it = list.iterator();
        while (it.hasNext()) {
            dest.writeSerializable(it.next());
        }
        dest.writeString(this.autoAddText);
        dest.writeSerializable(this.liveTagStruct);
        dest.writeSerializable(this.flashMobStickerStruct);
        dest.writeSerializable(this.hashtagStickerStruct);
        dest.writeParcelable(this.flashMobExtraData, i);
        dest.writeSerializable(this.voteStickerStruct);
        dest.writeSerializable(this.replyStickerStruct);
        dest.writeSerializable(this.qaStickerStruct);
        dest.writeSerializable(this.previewSize);
        dest.writeSerializable(this.musicStickerStruct);
        dest.writeSerializable(this.conversationStickerStruct);
        Set<String> set = this.invalidTextTemplate;
        dest.writeInt(set.size());
        Iterator<String> it2 = set.iterator();
        while (it2.hasNext()) {
            dest.writeString(it2.next());
        }
        Set<ReadTextModel> set2 = this.textTemplateReadSet;
        dest.writeInt(set2.size());
        Iterator<ReadTextModel> it3 = set2.iterator();
        while (it3.hasNext()) {
            it3.next().writeToParcel(dest, i);
        }
    }

    public final String getAutoAddText() {
        return this.autoAddText;
    }

    public final InteractStickerStruct getConversationStickerStruct() {
        return this.conversationStickerStruct;
    }

    public final List<InteractStickerStruct> getExtraInteractArea() {
        return this.extraInteractArea;
    }

    public final FlashMobExtraData getFlashMobExtraData() {
        return this.flashMobExtraData;
    }

    public final InteractStickerStruct getFlashMobStickerStruct() {
        return this.flashMobStickerStruct;
    }

    public final InteractStickerStruct getHashtagStickerStruct() {
        return this.hashtagStickerStruct;
    }

    public final String getImStoryToUserId() {
        return this.imStoryToUserId;
    }

    public final String getImStoryToUserNickname() {
        return this.imStoryToUserNickname;
    }

    public final Set<String> getInvalidTextTemplate() {
        return this.invalidTextTemplate;
    }

    public final InteractStickerStruct getLiveNoticeStruct() {
        return this.liveNoticeStruct;
    }

    public final InteractStickerStruct getLiveTagStruct() {
        return this.liveTagStruct;
    }

    public final String getMStickerID() {
        return this.mStickerID;
    }

    public final InteractStickerStruct getMusicStickerStruct() {
        return this.musicStickerStruct;
    }

    public final Pair<Integer, Integer> getPreviewSize() {
        return this.previewSize;
    }

    public final InteractStickerStruct getQaStickerStruct() {
        return this.qaStickerStruct;
    }

    public final InteractStickerStruct getReplyStickerStruct() {
        return this.replyStickerStruct;
    }

    public final Set<ReadTextModel> getTextTemplateReadSet() {
        return this.textTemplateReadSet;
    }

    public final InteractStickerStruct getVoteStickerStruct() {
        return this.voteStickerStruct;
    }

    public final boolean isShowRedPackSticker() {
        return this.isShowRedPackSticker;
    }

    public InfiniProjectStickerData() {
        this(null, false, "", null, null, CollectionsKt__CollectionsKt.emptyList(), "", null, null, null, null, null, null, null, null, null, null, new LinkedHashSet(), new LinkedHashSet());
    }

    public final List<InteractStickerStruct> getAllProjectStickerStruct() {
        ArrayList arrayList = new ArrayList();
        Lazy lazy = ProjectStickerCompanionHelper.LIZ;
        Iterator it = ((ArrayList) ProjectStickerCompanionHelper.LIZ.getValue()).iterator();
        while (it.hasNext()) {
            Object obj = ((Field) it.next()).get(this);
            if ((obj instanceof InteractStickerStruct) && obj != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void setConversationStickerStruct(InteractStickerStruct interactStickerStruct) {
        this.conversationStickerStruct = interactStickerStruct;
    }

    public final void setFlashMobExtraData(FlashMobExtraData flashMobExtraData) {
        this.flashMobExtraData = flashMobExtraData;
    }

    public final void setFlashMobStickerStruct(InteractStickerStruct interactStickerStruct) {
        this.flashMobStickerStruct = interactStickerStruct;
    }

    public final void setHashtagStickerStruct(InteractStickerStruct interactStickerStruct) {
        this.hashtagStickerStruct = interactStickerStruct;
    }

    public final void setImStoryToUserId(String str) {
        this.imStoryToUserId = str;
    }

    public final void setImStoryToUserNickname(String str) {
        this.imStoryToUserNickname = str;
    }

    public final void setLiveNoticeStruct(InteractStickerStruct interactStickerStruct) {
        this.liveNoticeStruct = interactStickerStruct;
    }

    public final void setLiveTagStruct(InteractStickerStruct interactStickerStruct) {
        this.liveTagStruct = interactStickerStruct;
    }

    public final void setMStickerID(String str) {
        this.mStickerID = str;
    }

    public final void setMusicStickerStruct(InteractStickerStruct interactStickerStruct) {
        this.musicStickerStruct = interactStickerStruct;
    }

    public final void setPreviewSize(Pair<Integer, Integer> pair) {
        this.previewSize = pair;
    }

    public final void setQaStickerStruct(InteractStickerStruct interactStickerStruct) {
        this.qaStickerStruct = interactStickerStruct;
    }

    public final void setReplyStickerStruct(InteractStickerStruct interactStickerStruct) {
        this.replyStickerStruct = interactStickerStruct;
    }

    public final void setShowRedPackSticker(boolean z) {
        this.isShowRedPackSticker = z;
    }

    public final void setVoteStickerStruct(InteractStickerStruct interactStickerStruct) {
        this.voteStickerStruct = interactStickerStruct;
    }

    public final void setAutoAddText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.autoAddText = str;
    }

    public final void setExtraInteractArea(List<? extends InteractStickerStruct> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.extraInteractArea = list;
    }

    public final void setInvalidTextTemplate(Set<String> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.invalidTextTemplate = set;
    }

    public final void setTextTemplateReadSet(Set<ReadTextModel> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.textTemplateReadSet = set;
    }

    public final boolean hasInteractionSticker(int i) {
        List<InteractStickerStruct> allProjectStickerStruct = getAllProjectStickerStruct();
        if (!(allProjectStickerStruct instanceof Collection) || !allProjectStickerStruct.isEmpty()) {
            Iterator<T> it = allProjectStickerStruct.iterator();
            while (it.hasNext()) {
                if (((InteractStickerStruct) it.next()).getType() == i) {
                    return true;
                }
            }
        }
        return false;
    }

    public InfiniProjectStickerData(InteractStickerStruct interactStickerStruct, boolean z, String str, String str2, String str3, List<? extends InteractStickerStruct> extraInteractArea, String autoAddText, InteractStickerStruct interactStickerStruct2, InteractStickerStruct interactStickerStruct3, InteractStickerStruct interactStickerStruct4, FlashMobExtraData flashMobExtraData, InteractStickerStruct interactStickerStruct5, InteractStickerStruct interactStickerStruct6, InteractStickerStruct interactStickerStruct7, Pair<Integer, Integer> pair, InteractStickerStruct interactStickerStruct8, InteractStickerStruct interactStickerStruct9, Set<String> invalidTextTemplate, Set<ReadTextModel> textTemplateReadSet) {
        Intrinsics.checkNotNullParameter(extraInteractArea, "extraInteractArea");
        Intrinsics.checkNotNullParameter(autoAddText, "autoAddText");
        Intrinsics.checkNotNullParameter(invalidTextTemplate, "invalidTextTemplate");
        Intrinsics.checkNotNullParameter(textTemplateReadSet, "textTemplateReadSet");
        this.liveNoticeStruct = interactStickerStruct;
        this.isShowRedPackSticker = z;
        this.mStickerID = str;
        this.imStoryToUserId = str2;
        this.imStoryToUserNickname = str3;
        this.extraInteractArea = extraInteractArea;
        this.autoAddText = autoAddText;
        this.liveTagStruct = interactStickerStruct2;
        this.flashMobStickerStruct = interactStickerStruct3;
        this.hashtagStickerStruct = interactStickerStruct4;
        this.flashMobExtraData = flashMobExtraData;
        this.voteStickerStruct = interactStickerStruct5;
        this.replyStickerStruct = interactStickerStruct6;
        this.qaStickerStruct = interactStickerStruct7;
        this.previewSize = pair;
        this.musicStickerStruct = interactStickerStruct8;
        this.conversationStickerStruct = interactStickerStruct9;
        this.invalidTextTemplate = invalidTextTemplate;
        this.textTemplateReadSet = textTemplateReadSet;
    }
}
