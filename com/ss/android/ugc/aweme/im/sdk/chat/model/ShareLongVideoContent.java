package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MPM;
import X.C0MXO;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes6.dex */
public final class ShareLongVideoContent extends BaseContent implements C0MXO {
    public static final Companion Companion = new Companion();

    @SerializedName("album_id")
    public String albumId;

    @SerializedName("item_id")
    public String awemeId;

    @SerializedName("cover_url")
    public UrlModel cover;

    @SerializedName("episode_id")
    public String episodeId;

    @SerializedName("episode_type")
    public long episodeType;

    @SerializedName("group_source")
    public String groupSource;

    @SerializedName("label")
    public int label;

    @SerializedName("log_pb")
    public String logPb;

    @SerializedName("pay_type")
    public Integer payType;

    @SerializedName("push_detail")
    public String pushDetail;

    @SerializedName("rank")
    public int rank;

    @SerializedName("reward_list")
    public List<String> rewardList;

    @SerializedName("score")
    public String score;

    @SerializedName("seqs_count")
    public int seqCount;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("category_str_topic")
    public List<String> topicStringList;

    @SerializedName("type_list")
    public List<Integer> typeList;

    @SerializedName("category_str_type")
    public List<String> typeStringList;

    @JvmStatic
    public static final ShareLongVideoContent fromSharePackage(SharePackage sharePackage) {
        return Companion.fromSharePackage(sharePackage);
    }

    @JvmStatic
    public static final String getAlbumTypeText(Integer num) {
        return Companion.getAlbumTypeText(num);
    }

    @JvmStatic
    public static final String getEpisodeTypeText(long j) {
        return Companion.getEpisodeTypeText(j);
    }

    @JvmStatic
    public static final String getLabelText(int i) {
        return Companion.getLabelText(i);
    }

    @JvmStatic
    public static final String getSeqClassifier(List<Integer> list) {
        return Companion.getSeqClassifier(list);
    }

    @Override // X.C0MXO
    public float getMediaCoverHeight() {
        return 0.0f;
    }

    @Override // X.C0MXO
    public float getMediaCoverWidth() {
        return 0.0f;
    }

    public final String getAlbumId() {
        return this.albumId;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final UrlModel getCover() {
        return this.cover;
    }

    public final String getEpisodeId() {
        return this.episodeId;
    }

    public final long getEpisodeType() {
        return this.episodeType;
    }

    public final String getGroupSource() {
        return this.groupSource;
    }

    public final int getLabel() {
        return this.label;
    }

    public final String getLogPb() {
        return this.logPb;
    }

    @Override // X.C0MXO
    public UrlModel getMediaCoverUrl() {
        return this.cover;
    }

    public final Integer getPayType() {
        return this.payType;
    }

    public final String getPushDetail() {
        return this.pushDetail;
    }

    public final int getRank() {
        return this.rank;
    }

    public final List<String> getRewardList() {
        return this.rewardList;
    }

    public final String getScore() {
        return this.score;
    }

    public final int getSeqCount() {
        return this.seqCount;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<String> getTopicStringList() {
        return this.topicStringList;
    }

    public final List<Integer> getTypeList() {
        return this.typeList;
    }

    public final List<String> getTypeStringList() {
        return this.typeStringList;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        return C0MPM.LIZ("long_video");
    }

    public final String getInnerPushDescription() {
        return getMsgHint();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        return getSessionAndRefHint();
    }

    public ShareLongVideoContent() {
        this.type = 11700;
        this.pushDetail = generateInnerPushDescription();
    }

    public final String getEpisodeTypeText() {
        return Companion.getEpisodeTypeText(this.episodeType);
    }

    public final String getLabelText() {
        return Companion.getLabelText(this.label);
    }

    public final String getSeqClassifier() {
        return Companion.getSeqClassifier(this.typeList);
    }

    public final String getAlbumTypeText() {
        boolean z;
        List<Integer> list;
        Companion companion = Companion;
        List<Integer> list2 = this.typeList;
        if (list2 != null && !list2.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        Integer num = null;
        if (!z && (list = this.typeList) != null) {
            num = list.get(0);
        }
        return companion.getAlbumTypeText(num);
    }

    public final String getSessionAndRefHint() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("分享《");
        sb.append(this.title);
        sb.append((char) 12299);
        StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
        if (this.seqCount > 1 && this.rank > 0) {
            sb2.append("第");
            sb2.append(this.rank);
            sb2.append(getSeqClassifier());
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final String generateInnerPushDescription() {
        boolean z;
        List<Integer> list;
        Companion companion = Companion;
        List<Integer> list2 = this.typeList;
        if (list2 != null && !list2.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        Integer num = null;
        if (!z && (list = this.typeList) != null) {
            num = list.get(0);
        }
        String albumTypeText = companion.getAlbumTypeText(num);
        if (StringsKt__StringsKt.isBlank(albumTypeText)) {
            String str = this.title;
            if (str == null) {
                return "";
            }
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(albumTypeText);
        sb.append(']');
        sb.append(this.title);
        return StringBuilderCache.release(sb);
    }

    public final void setAlbumId(String str) {
        this.albumId = str;
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setCover(UrlModel urlModel) {
        this.cover = urlModel;
    }

    public final void setEpisodeId(String str) {
        this.episodeId = str;
    }

    public final void setEpisodeType(long j) {
        this.episodeType = j;
    }

    public final void setGroupSource(String str) {
        this.groupSource = str;
    }

    public final void setLabel(int i) {
        this.label = i;
    }

    public final void setLogPb(String str) {
        this.logPb = str;
    }

    public final void setPayType(Integer num) {
        this.payType = num;
    }

    public final void setPushDetail(String str) {
        this.pushDetail = str;
    }

    public final void setRank(int i) {
        this.rank = i;
    }

    public final void setRewardList(List<String> list) {
        this.rewardList = list;
    }

    public final void setScore(String str) {
        this.score = str;
    }

    public final void setSeqCount(int i) {
        this.seqCount = i;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTopicStringList(List<String> list) {
        this.topicStringList = list;
    }

    public final void setTypeList(List<Integer> list) {
        this.typeList = list;
    }

    public final void setTypeStringList(List<String> list) {
        this.typeStringList = list;
    }

    public static final class Companion {
        @JvmStatic
        public final String getEpisodeTypeText(long j) {
            return j == 1 ? "正片" : j == 2 ? "预告" : j == 3 ? "花絮" : j == 4 ? "剪辑" : j == 5 ? "片段" : j == 6 ? "高光" : "";
        }

        @JvmStatic
        public final String getLabelText(int i) {
            return i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 7 ? i == 100000 ? "正片" : "" : "专属会员" : "限免" : "付费" : "会员" : "独播" : "";
        }

        @JvmStatic
        public final String getSeqClassifier(List<Integer> list) {
            if (list != null && list.contains(4)) {
                return "期";
            }
            return "集";
        }

        @JvmStatic
        public final String getAlbumTypeText(Integer num) {
            if (num != null) {
                if (num.intValue() == 1) {
                    return "电影";
                }
                if (num.intValue() == 2) {
                    return "电视剧";
                }
                if (num.intValue() == 3) {
                    return "动漫";
                }
                if (num.intValue() == 4) {
                    return "综艺";
                }
                if (num.intValue() == 5) {
                    return "纪录片";
                }
                if (num.intValue() == 13) {
                    return "少儿";
                }
                return "";
            }
            return "";
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLongVideoContent fromSharePackage(com.ss.android.ugc.aweme.sharer.ui.SharePackage r12) {
            /*
                Method dump skipped, instructions count: 247
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLongVideoContent.Companion.fromSharePackage(com.ss.android.ugc.aweme.sharer.ui.SharePackage):com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLongVideoContent");
        }
    }
}
