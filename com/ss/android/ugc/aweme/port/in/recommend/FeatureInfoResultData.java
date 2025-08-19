package com.ss.android.ugc.aweme.port.in.recommend;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class FeatureInfoResultData {
    public List<List<C3300Feature>> c3_300_features;
    public float[] c3_features;
    public List<Clip128Feature> clip_128_30m_features;
    public List<Clip128Feature> clip_128_features;
    public ContentInfo content_info;
    public String material_id;
    public MetaInfo meta_info;

    public static final class ContentInfo {
        public final List<ScoreInfo> score_infos;
        public final List<TagInfo> tag_infos;

        public final ContentInfo copy(List<ScoreInfo> list, List<TagInfo> list2) {
            return new ContentInfo(list, list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ContentInfo)) {
                return false;
            }
            ContentInfo contentInfo = (ContentInfo) obj;
            return Intrinsics.areEqual(this.score_infos, contentInfo.score_infos) && Intrinsics.areEqual(this.tag_infos, contentInfo.tag_infos);
        }

        public int hashCode() {
            List<ScoreInfo> list = this.score_infos;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            List<TagInfo> list2 = this.tag_infos;
            return iHashCode + (list2 != null ? list2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ContentInfo(score_infos=");
            sb.append(this.score_infos);
            sb.append(", tag_infos=");
            sb.append(this.tag_infos);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public static final class ScoreInfo {
            public final Double face_score;
            public final Double meaningless_score;
            public final Double portrait_score;
            public final Double quality_score;
            public final Double score;
            public final Double sharpness_score;
            public final Integer timestamp;

            public final ScoreInfo copy(Double d, Double d2, Double d3, Double d4, Double d5, Double d6, Integer num) {
                return new ScoreInfo(d, d2, d3, d4, d5, d6, num);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ScoreInfo)) {
                    return false;
                }
                ScoreInfo scoreInfo = (ScoreInfo) obj;
                return Intrinsics.areEqual((Object) this.face_score, (Object) scoreInfo.face_score) && Intrinsics.areEqual((Object) this.meaningless_score, (Object) scoreInfo.meaningless_score) && Intrinsics.areEqual((Object) this.portrait_score, (Object) scoreInfo.portrait_score) && Intrinsics.areEqual((Object) this.quality_score, (Object) scoreInfo.quality_score) && Intrinsics.areEqual((Object) this.score, (Object) scoreInfo.score) && Intrinsics.areEqual((Object) this.sharpness_score, (Object) scoreInfo.sharpness_score) && Intrinsics.areEqual(this.timestamp, scoreInfo.timestamp);
            }

            public int hashCode() {
                Double d = this.face_score;
                int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
                Double d2 = this.meaningless_score;
                int iHashCode2 = (iHashCode + (d2 == null ? 0 : d2.hashCode())) * 31;
                Double d3 = this.portrait_score;
                int iHashCode3 = (iHashCode2 + (d3 == null ? 0 : d3.hashCode())) * 31;
                Double d4 = this.quality_score;
                int iHashCode4 = (iHashCode3 + (d4 == null ? 0 : d4.hashCode())) * 31;
                Double d5 = this.score;
                int iHashCode5 = (iHashCode4 + (d5 == null ? 0 : d5.hashCode())) * 31;
                Double d6 = this.sharpness_score;
                int iHashCode6 = (iHashCode5 + (d6 == null ? 0 : d6.hashCode())) * 31;
                Integer num = this.timestamp;
                return iHashCode6 + (num != null ? num.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ScoreInfo(face_score=");
                sb.append(this.face_score);
                sb.append(", meaningless_score=");
                sb.append(this.meaningless_score);
                sb.append(", portrait_score=");
                sb.append(this.portrait_score);
                sb.append(", quality_score=");
                sb.append(this.quality_score);
                sb.append(", score=");
                sb.append(this.score);
                sb.append(", sharpness_score=");
                sb.append(this.sharpness_score);
                sb.append(", timestamp=");
                sb.append(this.timestamp);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final Double getFace_score() {
                return this.face_score;
            }

            public final Double getMeaningless_score() {
                return this.meaningless_score;
            }

            public final Double getPortrait_score() {
                return this.portrait_score;
            }

            public final Double getQuality_score() {
                return this.quality_score;
            }

            public final Double getScore() {
                return this.score;
            }

            public final Double getSharpness_score() {
                return this.sharpness_score;
            }

            public final Integer getTimestamp() {
                return this.timestamp;
            }

            public ScoreInfo(Double d, Double d2, Double d3, Double d4, Double d5, Double d6, Integer num) {
                this.face_score = d;
                this.meaningless_score = d2;
                this.portrait_score = d3;
                this.quality_score = d4;
                this.score = d5;
                this.sharpness_score = d6;
                this.timestamp = num;
            }
        }

        public static final class TagInfo {
            public final Integer id;
            public final String name;
            public final Double prob;
            public final Integer type;

            public final TagInfo copy(Integer num, String str, Double d, Integer num2) {
                return new TagInfo(num, str, d, num2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof TagInfo)) {
                    return false;
                }
                TagInfo tagInfo = (TagInfo) obj;
                return Intrinsics.areEqual(this.id, tagInfo.id) && Intrinsics.areEqual(this.name, tagInfo.name) && Intrinsics.areEqual((Object) this.prob, (Object) tagInfo.prob) && Intrinsics.areEqual(this.type, tagInfo.type);
            }

            public int hashCode() {
                Integer num = this.id;
                int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                String str = this.name;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                Double d = this.prob;
                int iHashCode3 = (iHashCode2 + (d == null ? 0 : d.hashCode())) * 31;
                Integer num2 = this.type;
                return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
            }

            public String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TagInfo(id=");
                sb.append(this.id);
                sb.append(", name=");
                sb.append(this.name);
                sb.append(", prob=");
                sb.append(this.prob);
                sb.append(", type=");
                sb.append(this.type);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            public final Integer getId() {
                return this.id;
            }

            public final String getName() {
                return this.name;
            }

            public final Double getProb() {
                return this.prob;
            }

            public final Integer getType() {
                return this.type;
            }

            public TagInfo(Integer num, String str, Double d, Integer num2) {
                this.id = num;
                this.name = str;
                this.prob = d;
                this.type = num2;
            }
        }

        public final List<ScoreInfo> getScore_infos() {
            return this.score_infos;
        }

        public final List<TagInfo> getTag_infos() {
            return this.tag_infos;
        }

        public ContentInfo(List<ScoreInfo> list, List<TagInfo> list2) {
            this.score_infos = list;
            this.tag_infos = list2;
        }
    }

    public final FeatureInfoResultData copy(List<List<C3300Feature>> list, List<Clip128Feature> list2, List<Clip128Feature> list3, ContentInfo contentInfo, String str, MetaInfo metaInfo, float[] fArr) {
        return new FeatureInfoResultData(list, list2, list3, contentInfo, str, metaInfo, fArr);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeatureInfoResultData)) {
            return false;
        }
        FeatureInfoResultData featureInfoResultData = (FeatureInfoResultData) obj;
        return Intrinsics.areEqual(this.c3_300_features, featureInfoResultData.c3_300_features) && Intrinsics.areEqual(this.clip_128_features, featureInfoResultData.clip_128_features) && Intrinsics.areEqual(this.clip_128_30m_features, featureInfoResultData.clip_128_30m_features) && Intrinsics.areEqual(this.content_info, featureInfoResultData.content_info) && Intrinsics.areEqual(this.material_id, featureInfoResultData.material_id) && Intrinsics.areEqual(this.meta_info, featureInfoResultData.meta_info) && Intrinsics.areEqual(this.c3_features, featureInfoResultData.c3_features);
    }

    public int hashCode() {
        List<List<C3300Feature>> list = this.c3_300_features;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Clip128Feature> list2 = this.clip_128_features;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Clip128Feature> list3 = this.clip_128_30m_features;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        ContentInfo contentInfo = this.content_info;
        int iHashCode4 = (iHashCode3 + (contentInfo == null ? 0 : contentInfo.hashCode())) * 31;
        String str = this.material_id;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        MetaInfo metaInfo = this.meta_info;
        int iHashCode6 = (iHashCode5 + (metaInfo == null ? 0 : metaInfo.hashCode())) * 31;
        float[] fArr = this.c3_features;
        return iHashCode6 + (fArr != null ? Arrays.hashCode(fArr) : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeatureInfoResultData(c3_300_features=");
        sb.append(this.c3_300_features);
        sb.append(", clip_128_features=");
        sb.append(this.clip_128_features);
        sb.append(", clip_128_30m_features=");
        sb.append(this.clip_128_30m_features);
        sb.append(", content_info=");
        sb.append(this.content_info);
        sb.append(", material_id=");
        sb.append(this.material_id);
        sb.append(", meta_info=");
        sb.append(this.meta_info);
        sb.append(", c3_features=");
        sb.append(Arrays.toString(this.c3_features));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class C3300Feature {
        public final Integer id;
        public final Double prob;
        public final Integer type;

        public final C3300Feature copy(Integer num, Double d, Integer num2) {
            return new C3300Feature(num, d, num2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C3300Feature)) {
                return false;
            }
            C3300Feature c3300Feature = (C3300Feature) obj;
            return Intrinsics.areEqual(this.id, c3300Feature.id) && Intrinsics.areEqual((Object) this.prob, (Object) c3300Feature.prob) && Intrinsics.areEqual(this.type, c3300Feature.type);
        }

        public int hashCode() {
            Integer num = this.id;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Double d = this.prob;
            int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
            Integer num2 = this.type;
            return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("C3300Feature(id=");
            sb.append(this.id);
            sb.append(", prob=");
            sb.append(this.prob);
            sb.append(", type=");
            sb.append(this.type);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Integer getId() {
            return this.id;
        }

        public final Double getProb() {
            return this.prob;
        }

        public final Integer getType() {
            return this.type;
        }

        public C3300Feature(Integer num, Double d, Integer num2) {
            this.id = num;
            this.prob = d;
            this.type = num2;
        }
    }

    public static final class Clip128Feature {
        public final List<Double> feature;
        public final String model_version;
        public final Integer timestamp;

        public final Clip128Feature copy(List<Double> list, String str, Integer num) {
            return new Clip128Feature(list, str, num);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Clip128Feature)) {
                return false;
            }
            Clip128Feature clip128Feature = (Clip128Feature) obj;
            return Intrinsics.areEqual(this.feature, clip128Feature.feature) && Intrinsics.areEqual(this.model_version, clip128Feature.model_version) && Intrinsics.areEqual(this.timestamp, clip128Feature.timestamp);
        }

        public int hashCode() {
            List<Double> list = this.feature;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            String str = this.model_version;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Integer num = this.timestamp;
            return iHashCode2 + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Clip128Feature(feature=");
            sb.append(this.feature);
            sb.append(", model_version=");
            sb.append(this.model_version);
            sb.append(", timestamp=");
            sb.append(this.timestamp);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final List<Double> getFeature() {
            return this.feature;
        }

        public final String getModel_version() {
            return this.model_version;
        }

        public final Integer getTimestamp() {
            return this.timestamp;
        }

        public Clip128Feature(List<Double> list, String str, Integer num) {
            this.feature = list;
            this.model_version = str;
            this.timestamp = num;
        }
    }

    public static final class MetaInfo {
        public final Long create_time;
        public final Integer duration;
        public final Integer height;
        public final Long shot_time;
        public final Integer width;

        public final MetaInfo copy(Long l, Integer num, Integer num2, Long l2, Integer num3) {
            return new MetaInfo(l, num, num2, l2, num3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MetaInfo)) {
                return false;
            }
            MetaInfo metaInfo = (MetaInfo) obj;
            return Intrinsics.areEqual(this.create_time, metaInfo.create_time) && Intrinsics.areEqual(this.duration, metaInfo.duration) && Intrinsics.areEqual(this.height, metaInfo.height) && Intrinsics.areEqual(this.shot_time, metaInfo.shot_time) && Intrinsics.areEqual(this.width, metaInfo.width);
        }

        public int hashCode() {
            Long l = this.create_time;
            int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
            Integer num = this.duration;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.height;
            int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
            Long l2 = this.shot_time;
            int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
            Integer num3 = this.width;
            return iHashCode4 + (num3 != null ? num3.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MetaInfo(create_time=");
            sb.append(this.create_time);
            sb.append(", duration=");
            sb.append(this.duration);
            sb.append(", height=");
            sb.append(this.height);
            sb.append(", shot_time=");
            sb.append(this.shot_time);
            sb.append(", width=");
            sb.append(this.width);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final Long getCreate_time() {
            return this.create_time;
        }

        public final Integer getDuration() {
            return this.duration;
        }

        public final Integer getHeight() {
            return this.height;
        }

        public final Long getShot_time() {
            return this.shot_time;
        }

        public final Integer getWidth() {
            return this.width;
        }

        public MetaInfo(Long l, Integer num, Integer num2, Long l2, Integer num3) {
            this.create_time = l;
            this.duration = num;
            this.height = num2;
            this.shot_time = l2;
            this.width = num3;
        }
    }

    public final List<List<C3300Feature>> getC3_300_features() {
        return this.c3_300_features;
    }

    public final float[] getC3_features() {
        return this.c3_features;
    }

    public final List<Clip128Feature> getClip_128_30m_features() {
        return this.clip_128_30m_features;
    }

    public final List<Clip128Feature> getClip_128_features() {
        return this.clip_128_features;
    }

    public final ContentInfo getContent_info() {
        return this.content_info;
    }

    public final String getMaterial_id() {
        return this.material_id;
    }

    public final MetaInfo getMeta_info() {
        return this.meta_info;
    }

    public final void setC3_300_features(List<List<C3300Feature>> list) {
        this.c3_300_features = list;
    }

    public final void setC3_features(float[] fArr) {
        this.c3_features = fArr;
    }

    public final void setClip_128_30m_features(List<Clip128Feature> list) {
        this.clip_128_30m_features = list;
    }

    public final void setClip_128_features(List<Clip128Feature> list) {
        this.clip_128_features = list;
    }

    public final void setContent_info(ContentInfo contentInfo) {
        this.content_info = contentInfo;
    }

    public final void setMaterial_id(String str) {
        this.material_id = str;
    }

    public final void setMeta_info(MetaInfo metaInfo) {
        this.meta_info = metaInfo;
    }

    public FeatureInfoResultData(List<List<C3300Feature>> list, List<Clip128Feature> list2, List<Clip128Feature> list3, ContentInfo contentInfo, String str, MetaInfo metaInfo, float[] fArr) {
        this.c3_300_features = list;
        this.clip_128_features = list2;
        this.clip_128_30m_features = list3;
        this.content_info = contentInfo;
        this.material_id = str;
        this.meta_info = metaInfo;
        this.c3_features = fArr;
    }
}
