package com.bytedance.android.livesdkapi.depend.model.live.episode;

import android.text.TextUtils;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class CommentSpecialEffectData extends FlexModelBase<ICommentSpecialEffectData> implements ICommentSpecialEffectData {

    @SerializedName("comment_special_effect_type")
    public int commentSpecialEffectType;

    @SerializedName("effect_type_sdk_key")
    public String mEffectTypeSdkKey;

    @SerializedName("max_comment_count_per_effect")
    public int mMaxCommentCountPerEffect;

    @SerializedName("masked_offset_list")
    public List<TimeRange> maskedOffsetList;

    @SerializedName("special_effect_interval")
    public long specialEffectInterval;

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class TimeRange extends FlexModelBase<ITimeRange> implements ITimeRange {

        @SerializedName("end_offset")
        public long endOffset;

        @SerializedName("start_offset")
        public long startOffset;

        @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ITimeRange
        public long getEndOffset() {
            return this.endOffset;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ITimeRange
        public long getStartOffset() {
            return this.startOffset;
        }

        public TimeRange() {
            super(ITimeRange.class);
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ITimeRange
        public void setEndOffset(long j) {
            this.endOffset = j;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ITimeRange
        public void setStartOffset(long j) {
            this.startOffset = j;
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ICommentSpecialEffectData
    public int getCommentSpecialEffectType() {
        return this.commentSpecialEffectType;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ICommentSpecialEffectData
    public String getEffectTypeSdkKey() {
        return this.mEffectTypeSdkKey;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ICommentSpecialEffectData
    public String getMEffectTypeSdkKey() {
        return this.mEffectTypeSdkKey;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ICommentSpecialEffectData
    public int getMMaxCommentCountPerEffect() {
        return this.mMaxCommentCountPerEffect;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ICommentSpecialEffectData
    public List<TimeRange> getMaskedOffsetList() {
        return this.maskedOffsetList;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ICommentSpecialEffectData
    public int getMaxCommentCountPerEffect() {
        return this.mMaxCommentCountPerEffect;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ICommentSpecialEffectData
    public long getSpecialEffectInterval() {
        return this.specialEffectInterval;
    }

    public CommentSpecialEffectData() {
        super(ICommentSpecialEffectData.class);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ICommentSpecialEffectData
    public boolean isSupportSpecialEffectComment() {
        return !TextUtils.isEmpty(this.mEffectTypeSdkKey);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ICommentSpecialEffectData
    public void setCommentSpecialEffectType(int i) {
        this.commentSpecialEffectType = i;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ICommentSpecialEffectData
    public void setEffectTypeSdkKey(String str) {
        this.mEffectTypeSdkKey = str;
    }

    public void setMaskedOffsetList(List<TimeRange> list) {
        this.maskedOffsetList = list;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ICommentSpecialEffectData
    public void setMaxCommentCountPerEffect(int i) {
        this.mMaxCommentCountPerEffect = i;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ICommentSpecialEffectData
    public void setSpecialEffectInterval(long j) {
        this.specialEffectInterval = j;
    }
}
