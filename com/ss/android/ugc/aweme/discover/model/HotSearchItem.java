package com.ss.android.ugc.aweme.discover.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes22.dex */
public class HotSearchItem extends BaseHotSearchItem implements Serializable {

    @SerializedName("ad_data")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public HotSearchAdData adData;

    @SerializedName("aweme_infos")
    public List<Aweme> awemeList;

    @SerializedName("can_extend_detail")
    public boolean canExtendDetail;

    @SerializedName("challenge_id")
    public String challengeId;

    @SerializedName("challenge_info")
    public ChallengeInfo challengeInfo;
    public HotSpotBoardTabStruct channelInfo;
    public String cityCode;

    @SerializedName("customer_label")
    public String customerLable;
    public String desc;
    public HashMap<String, String> detailSwitchText;

    @SerializedName("display_style")
    public int displayStyle;

    @SerializedName("event_time")
    public Long eventTime;
    public boolean expandedRelatedWords;
    public boolean hasSentMob;
    public boolean hiddenAwemeShown;

    @SerializedName("hotlist_param")
    public String hotListParam;

    @SerializedName("hot_value")
    public long hotValue;

    @SerializedName("hot_word_guide_info")
    public HotWordGuideInfoStruct hotWordGuideInfo;

    @SerializedName("group_id")
    public String id;
    public boolean isFromNearby;
    public boolean isFromRecommendList;
    public boolean isLastSpotInBoard;
    public boolean isPlaceHolder;
    public boolean isTrending;
    public int label;

    @SerializedName("label_url")
    public String labelUrl;
    public Aweme lastShowAweme;
    public LogPbBean logPb;

    @SerializedName("max_rank")
    public int maxRank;
    public boolean offline;

    @SerializedName("on_list_time")
    public Long onListTime;
    public HotSearchItem parentWord;

    @SerializedName("position")
    public int position;

    @SerializedName("post_aweme_info")
    public String postAwemeInfo;

    @SerializedName("rank")
    public int rank;

    @SerializedName("rank_pattern")
    public int rankPattern;

    @SerializedName("search_word")
    public String realSearchWord;
    public transient CopyOnWriteArrayList<HotSearchItem> relatedWords;

    @SerializedName("related_words")
    public List<HotSearchItem> relatedWordsFromServer;

    @SerializedName("room_count")
    public int roomCount;

    @SerializedName("schema")
    public String schema;

    @SerializedName("sentence_id")
    public String sentenceId;
    public boolean showRelatedWords;
    public long timeLineItemAwemeId;
    public int timeLineItemType;

    @SerializedName("top_aweme_id")
    public String topAwemeId;

    @SerializedName("word_cover")
    public UrlModel urlModel;

    @SerializedName("video_count")
    public int videoCount;

    @SerializedName("view_count")
    public long viewCount;
    public String word;

    @SerializedName("word_sub_board")
    public List<Integer> wordSubBoard;

    @SerializedName("word_type")
    public int wordType;
    public static final Parcelable.Creator<HotSearchItem> CREATOR = new C445510HSg(HotSearchItem.class);
    public static final ProtoAdapter<HotSearchItem> ADAPTER = new ProtobufHotSearchWordStructV2Adapter();

    @Override // com.ss.android.ugc.aweme.discover.model.BaseHotSearchItem, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.discover.model.BaseHotSearchItem, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.word);
        parcel.writeString(this.realSearchWord);
        parcel.writeString(this.hotListParam);
        parcel.writeString(this.postAwemeInfo);
        parcel.writeString(this.desc);
        parcel.writeInt(this.label);
        parcel.writeString(this.labelUrl);
        parcel.writeLong(this.hotValue);
        parcel.writeString(this.challengeId);
        parcel.writeParcelable(this.urlModel, i);
        parcel.writeParcelable(this.adData, i);
        parcel.writeInt(this.videoCount);
        parcel.writeLong(this.viewCount);
        parcel.writeString(this.topAwemeId);
        parcel.writeByte(this.canExtendDetail ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.position);
        parcel.writeInt(this.rankPattern);
        parcel.writeInt(this.rank);
        parcel.writeString(this.id);
        parcel.writeString(this.sentenceId);
        parcel.writeString(this.customerLable);
        parcel.writeParcelable(this.hotWordGuideInfo, i);
        parcel.writeInt(this.displayStyle);
        parcel.writeInt(this.wordType);
        parcel.writeInt(this.maxRank);
        parcel.writeByte(this.offline ? (byte) 1 : (byte) 0);
        parcel.writeString(this.schema);
        parcel.writeByte(this.isTrending ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.logPb, i);
        parcel.writeByte(this.hasSentMob ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isFromNearby ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.roomCount);
        if (this.eventTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.eventTime.longValue());
        }
        if (this.onListTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.onListTime.longValue());
        }
        parcel.writeTypedList(this.relatedWordsFromServer);
        parcel.writeParcelable(this.challengeInfo, i);
        parcel.writeList(this.wordSubBoard);
        parcel.writeMap(this.detailSwitchText);
        parcel.writeByte(this.expandedRelatedWords ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showRelatedWords ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.hiddenAwemeShown ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.lastShowAweme, i);
        parcel.writeByte(this.isLastSpotInBoard ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.parentWord, i);
        parcel.writeTypedList(this.awemeList);
        parcel.writeByte(this.isFromRecommendList ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.timeLineItemType);
        parcel.writeLong(this.timeLineItemAwemeId);
        parcel.writeParcelable(this.channelInfo, i);
        parcel.writeByte(this.isPlaceHolder ? (byte) 1 : (byte) 0);
        parcel.writeString(this.cityCode);
    }

    public HotSearchAdData getAdData() {
        return this.adData;
    }

    public List<Aweme> getAwemeList() {
        return this.awemeList;
    }

    public boolean getCanExtendDetail() {
        return this.canExtendDetail;
    }

    public String getChallengeId() {
        return this.challengeId;
    }

    public ChallengeInfo getChallengeInfo() {
        return this.challengeInfo;
    }

    public String getCustomerLable() {
        return this.customerLable;
    }

    public String getDesc() {
        return this.desc;
    }

    public int getDisplayStyle() {
        return this.displayStyle;
    }

    public Long getEventTime() {
        return this.eventTime;
    }

    public boolean getExpandedRelatedWords() {
        return this.expandedRelatedWords;
    }

    public boolean getHasSentMob() {
        return this.hasSentMob;
    }

    public String getHotListParam() {
        return this.hotListParam;
    }

    public long getHotValue() {
        return this.hotValue;
    }

    public HotWordGuideInfoStruct getHotWordGuideInfo() {
        return this.hotWordGuideInfo;
    }

    public String getId() {
        return this.id;
    }

    public int getLabel() {
        return this.label;
    }

    public String getLabelUrl() {
        return this.labelUrl;
    }

    public Aweme getLastShowAweme() {
        return this.lastShowAweme;
    }

    public LogPbBean getLogPb() {
        return this.logPb;
    }

    public int getMaxRank() {
        return this.maxRank;
    }

    public Long getOnListTime() {
        return this.onListTime;
    }

    public HotSearchItem getParentWord() {
        return this.parentWord;
    }

    public int getPosition() {
        return this.position;
    }

    public String getPostAwemeInfo() {
        return this.postAwemeInfo;
    }

    public int getRank() {
        return this.rank;
    }

    public int getRankPattern() {
        return this.rankPattern;
    }

    public String getRealSearchWord() {
        return this.realSearchWord;
    }

    public List<HotSearchItem> getRelatedWordsFromServer() {
        return this.relatedWordsFromServer;
    }

    public int getRoomCount() {
        return this.roomCount;
    }

    public String getSchema() {
        return this.schema;
    }

    public String getSentenceId() {
        return this.sentenceId;
    }

    public boolean getShowRelatedWords() {
        return this.showRelatedWords;
    }

    public HashMap<String, String> getSwitchText() {
        return this.detailSwitchText;
    }

    public long getTimeLineItemAwemeId() {
        return this.timeLineItemAwemeId;
    }

    public int getTimeLineItemType() {
        return this.timeLineItemType;
    }

    public String getTopAwemeId() {
        return this.topAwemeId;
    }

    public UrlModel getUrlModel() {
        return this.urlModel;
    }

    public int getVideoCount() {
        return this.videoCount;
    }

    public long getViewCount() {
        return this.viewCount;
    }

    public String getWord() {
        return this.word;
    }

    public List<Integer> getWordSubBoard() {
        return this.wordSubBoard;
    }

    public int getWordType() {
        return this.wordType;
    }

    public boolean isCanExtendDetail() {
        return this.canExtendDetail;
    }

    public boolean isExpandedRelatedWords() {
        return this.expandedRelatedWords;
    }

    public boolean isFromNearby() {
        return this.isFromNearby;
    }

    public boolean isFromRecommendList() {
        return this.isFromRecommendList;
    }

    public boolean isHasSentMob() {
        return this.hasSentMob;
    }

    public boolean isHiddenAwemeShown() {
        return this.hiddenAwemeShown;
    }

    public boolean isLastSpotInBoard() {
        return this.isLastSpotInBoard;
    }

    public boolean isOffline() {
        return this.offline;
    }

    public boolean isShowRelatedWords() {
        return this.showRelatedWords;
    }

    public String toString() {
        return this.word;
    }

    public static HotSearchItem createPlaceHolder() {
        return new HotSearchItem();
    }

    public boolean isAd() {
        if (this.adData != null) {
            return true;
        }
        return false;
    }

    public boolean isPlaceholder() {
        return TextUtils.isEmpty(this.word);
    }

    public int getType() {
        return !TextUtils.isEmpty(this.challengeId) ? 1 : 0;
    }

    public boolean isHistory() {
        if (this.wordType == 11) {
            return true;
        }
        return false;
    }

    public boolean isOtherSpot() {
        if (!this.isTrending && this.wordType != 3) {
            return false;
        }
        return true;
    }

    public boolean isTop() {
        if (this.wordType == 2) {
            return true;
        }
        return false;
    }

    public boolean isTopic() {
        if (this.wordType == 2) {
            return true;
        }
        return false;
    }

    public boolean isTrending() {
        if (!this.isTrending && this.wordType != 3) {
            return false;
        }
        return true;
    }

    public PostAwemeInfo parsePostAwemeInfo() {
        return (PostAwemeInfo) GsonProtectorUtils.fromJson(new Gson(), this.postAwemeInfo, PostAwemeInfo.class);
    }

    public CopyOnWriteArrayList<HotSearchItem> getRelatedWords() {
        if (this.relatedWords == null) {
            this.relatedWords = new CopyOnWriteArrayList<>();
            List<HotSearchItem> list = this.relatedWordsFromServer;
            if (list != null && list.size() > 0) {
                this.relatedWords.addAll(this.relatedWordsFromServer);
            }
        }
        return this.relatedWords;
    }

    public boolean getShowHistory() {
        if (isHistory() && this.hotValue == 0) {
            return true;
        }
        return false;
    }

    public HotSearchItem() {
        this.word = "";
        this.realSearchWord = "";
        this.hotListParam = "";
        this.postAwemeInfo = "";
        this.desc = "";
        this.wordType = 1;
        this.schema = "";
        this.detailSwitchText = new HashMap<>();
        this.timeLineItemType = 2;
        this.timeLineItemAwemeId = 0L;
        this.channelInfo = null;
        this.isPlaceHolder = false;
        this.cityCode = "";
    }

    public int getHotSpotWordType() {
        if (isTop()) {
            HotSpotCons.INSTANCE.getClass();
            return HotSpotCons.LJ();
        }
        if (this.isTrending) {
            HotSpotCons.INSTANCE.getClass();
            return HotSpotCons.LIZLLL();
        }
        if (this.isFromNearby) {
            HotSpotCons.INSTANCE.getClass();
            return HotSpotCons.LIZIZ();
        }
        if (isHistory()) {
            HotSpotCons.INSTANCE.getClass();
            return HotSpotCons.LIZ();
        }
        HotSpotCons.INSTANCE.getClass();
        return HotSpotCons.LIZJ();
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        String str = this.word;
        int iHashCode4 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.realSearchWord;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int iHashCode5 = (((((i + iHashCode2) * 31) + this.label) * 31) + Long.valueOf(this.hotValue).hashCode()) * 31;
        String str3 = this.challengeId;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i2 = (iHashCode5 + iHashCode3) * 31;
        UrlModel urlModel = this.urlModel;
        if (urlModel != null) {
            iHashCode4 = urlModel.hashCode();
        }
        return ((i2 + iHashCode4) * 31) + this.position;
    }

    public void setAdData(HotSearchAdData hotSearchAdData) {
        this.adData = hotSearchAdData;
    }

    public HotSearchItem setAwemeList(List<Aweme> list) {
        this.awemeList = list;
        return this;
    }

    public void setCanExtendDetail(boolean z) {
        this.canExtendDetail = z;
    }

    public void setChallengeId(String str) {
        this.challengeId = str;
    }

    public void setCustomerLable(String str) {
        this.customerLable = str;
    }

    public HotSearchItem setDesc(String str) {
        this.desc = str;
        return this;
    }

    public void setDisplayStyle(int i) {
        this.displayStyle = i;
    }

    public void setEventTime(Long l) {
        this.eventTime = l;
    }

    public void setExpandedRelatedWords(boolean z) {
        this.expandedRelatedWords = z;
    }

    public void setFromNearby(boolean z) {
        this.isFromNearby = z;
    }

    public void setFromRecommendList(boolean z) {
        this.isFromRecommendList = z;
    }

    public void setHasSentMob(boolean z) {
        this.hasSentMob = z;
    }

    public HotSearchItem setHiddenAwemeShown(boolean z) {
        this.hiddenAwemeShown = z;
        return this;
    }

    public HotSearchItem setHotListParam(String str) {
        this.hotListParam = str;
        return this;
    }

    public void setHotValue(long j) {
        this.hotValue = j;
    }

    public void setHotWordGuideInfo(HotWordGuideInfoStruct hotWordGuideInfoStruct) {
        this.hotWordGuideInfo = hotWordGuideInfoStruct;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setIsTrending(boolean z) {
        this.isTrending = z;
    }

    public void setLabel(int i) {
        this.label = i;
    }

    public void setLabelUrl(String str) {
        this.labelUrl = str;
    }

    public HotSearchItem setLastShowAweme(Aweme aweme) {
        this.lastShowAweme = aweme;
        return this;
    }

    public HotSearchItem setLastSpotInBoard(boolean z) {
        this.isLastSpotInBoard = z;
        return this;
    }

    public void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public void setOffline(boolean z) {
        this.offline = z;
    }

    public HotSearchItem setOnListTime(Long l) {
        this.onListTime = l;
        return this;
    }

    public void setParentWord(HotSearchItem hotSearchItem) {
        this.parentWord = hotSearchItem;
    }

    public void setPosition(int i) {
        this.position = i;
    }

    public HotSearchItem setPostAwemeInfo(String str) {
        this.postAwemeInfo = str;
        return this;
    }

    public HotSearchItem setRank(int i) {
        this.rank = i;
        return this;
    }

    public void setRankPattern(int i) {
        this.rankPattern = i;
    }

    public void setRealSearchWord(String str) {
        this.realSearchWord = str;
    }

    public void setRelatedWords(CopyOnWriteArrayList<HotSearchItem> copyOnWriteArrayList) {
        this.relatedWords = copyOnWriteArrayList;
    }

    public void setRelatedWordsFromServer(List<HotSearchItem> list) {
        this.relatedWordsFromServer = list;
    }

    public void setRoomCount(int i) {
        this.roomCount = i;
    }

    public void setSchema(String str) {
        this.schema = str;
    }

    public void setSentenceId(String str) {
        this.sentenceId = str;
    }

    public void setShowRelatedWords(boolean z) {
        this.showRelatedWords = z;
    }

    public HotSearchItem setSwitchText(HashMap<String, String> map) {
        this.detailSwitchText = map;
        return this;
    }

    public void setTimeLineItemAwemeId(long j) {
        this.timeLineItemAwemeId = j;
    }

    public void setTimeLineItemType(int i) {
        this.timeLineItemType = i;
    }

    public void setTopAwemeId(String str) {
        this.topAwemeId = str;
    }

    public void setTrending(boolean z) {
        this.isTrending = z;
    }

    public void setUrlModel(UrlModel urlModel) {
        this.urlModel = urlModel;
    }

    public void setVideoCount(int i) {
        this.videoCount = i;
    }

    public void setViewCount(long j) {
        this.viewCount = j;
    }

    public void setWord(String str) {
        this.word = str;
    }

    public void setWordType(int i) {
        this.wordType = i;
    }

    public void setHistory(boolean z) {
        if (z) {
            this.wordType = 11;
        } else {
            this.wordType = 1;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HotSearchItem)) {
            return false;
        }
        HotSearchItem hotSearchItem = (HotSearchItem) obj;
        if (this.label != hotSearchItem.label) {
            return false;
        }
        String str = this.word;
        if (str != null) {
            if (str != hotSearchItem.word) {
                return false;
            }
        } else if (hotSearchItem.word != null) {
            return false;
        }
        String str2 = this.realSearchWord;
        if (str2 != null) {
            if (str2 != hotSearchItem.realSearchWord) {
                return false;
            }
        } else if (hotSearchItem.realSearchWord != null) {
            return false;
        }
        if (this.hotValue != hotSearchItem.hotValue || this.parentWord != hotSearchItem.parentWord) {
            return false;
        }
        String str3 = this.challengeId;
        if (str3 != null) {
            if (str3 != hotSearchItem.challengeId) {
                return false;
            }
        } else if (hotSearchItem.challengeId != null) {
            return false;
        }
        if (this.position == hotSearchItem.position) {
            return true;
        }
        return false;
    }

    public HotSearchItem(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        super(parcel);
        this.word = "";
        this.realSearchWord = "";
        this.hotListParam = "";
        this.postAwemeInfo = "";
        this.desc = "";
        this.wordType = 1;
        this.schema = "";
        this.detailSwitchText = new HashMap<>();
        this.timeLineItemType = 2;
        this.timeLineItemAwemeId = 0L;
        this.channelInfo = null;
        this.isPlaceHolder = false;
        this.cityCode = "";
        this.word = parcel.readString();
        this.realSearchWord = parcel.readString();
        this.hotListParam = parcel.readString();
        this.postAwemeInfo = parcel.readString();
        this.desc = parcel.readString();
        this.label = parcel.readInt();
        this.labelUrl = parcel.readString();
        this.hotValue = parcel.readLong();
        this.challengeId = parcel.readString();
        this.urlModel = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.adData = (HotSearchAdData) parcel.readParcelable(HotSearchAdData.class.getClassLoader());
        this.videoCount = parcel.readInt();
        this.viewCount = parcel.readLong();
        this.topAwemeId = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.canExtendDetail = z;
        this.position = parcel.readInt();
        this.rankPattern = parcel.readInt();
        this.rank = parcel.readInt();
        this.id = parcel.readString();
        this.sentenceId = parcel.readString();
        this.customerLable = parcel.readString();
        this.hotWordGuideInfo = (HotWordGuideInfoStruct) parcel.readParcelable(HotWordGuideInfoStruct.class.getClassLoader());
        this.displayStyle = parcel.readInt();
        this.wordType = parcel.readInt();
        this.maxRank = parcel.readInt();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.offline = z2;
        this.schema = parcel.readString();
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.isTrending = z3;
        this.logPb = (LogPbBean) parcel.readParcelable(LogPbBean.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.hasSentMob = z4;
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.isFromNearby = z5;
        this.roomCount = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.eventTime = null;
        } else {
            this.eventTime = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.onListTime = null;
        } else {
            this.onListTime = Long.valueOf(parcel.readLong());
        }
        this.relatedWordsFromServer = parcel.createTypedArrayList(CREATOR);
        this.challengeInfo = (ChallengeInfo) parcel.readParcelable(ChallengeInfo.class.getClassLoader());
        this.wordSubBoard = parcel.readArrayList(HotSearchItem.class.getClassLoader());
        this.detailSwitchText = parcel.readHashMap(HotSearchItem.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.expandedRelatedWords = z6;
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.showRelatedWords = z7;
        if (parcel.readByte() != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.hiddenAwemeShown = z8;
        this.lastShowAweme = (Aweme) parcel.readParcelable(Aweme.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.isLastSpotInBoard = z9;
        this.parentWord = (HotSearchItem) parcel.readParcelable(HotSearchItem.class.getClassLoader());
        this.awemeList = parcel.createTypedArrayList(Aweme.CREATOR);
        if (parcel.readByte() != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.isFromRecommendList = z10;
        this.timeLineItemType = parcel.readInt();
        this.timeLineItemAwemeId = parcel.readLong();
        this.channelInfo = (HotSpotBoardTabStruct) parcel.readParcelable(HotSpotBoardTabStruct.class.getClassLoader());
        this.isPlaceHolder = parcel.readByte() != 0;
        this.cityCode = parcel.readString();
    }

    public String parseMusicId(Map<String, String> map, int i) {
        try {
            return map.get(String.valueOf(i));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mo.hot38", "pamuid", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public HotSearchItem(String str, String str2, int i, long j) {
        this.word = "";
        this.realSearchWord = "";
        this.hotListParam = "";
        this.postAwemeInfo = "";
        this.desc = "";
        this.wordType = 1;
        this.schema = "";
        this.detailSwitchText = new HashMap<>();
        this.timeLineItemType = 2;
        this.timeLineItemAwemeId = 0L;
        this.channelInfo = null;
        this.isPlaceHolder = false;
        this.cityCode = "";
        this.word = str;
        this.realSearchWord = str2;
        this.label = i;
        this.hotValue = j;
    }
}
