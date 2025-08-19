package com.ss.ugc.aweme;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class DouyinSelectRelatedFeedExtra extends Message<DouyinSelectRelatedFeedExtra, Builder> {
    public static final ProtoAdapter<DouyinSelectRelatedFeedExtra> ADAPTER = new ProtoAdapter_DouyinSelectRelatedFeedExtra();
    public static final long serialVersionUID = 0;

    @SerializedName("aweme_relation_sec_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String awemeRelationSecId;

    @SerializedName("login_refresh_mode")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int loginRefreshMode;

    @SerializedName("ug_info_parse_gid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long ugInfoParseGid;

    @SerializedName("ug_info_parse_seq_gid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String ugInfoParseSeqGid;

    @SerializedName("ug_info_recall_gids")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String ugInfoRecallGids;

    @SerializedName("ug_info_res")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String ugInfoRes;

    @SerializedName("wakeup_ug_info_parse_gid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public long wakeupUgInfoParseGid;

    @SerializedName("wakeup_ug_info_recall_gids")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String wakeupUgInfoRecallGids;

    public static final class ProtoAdapter_DouyinSelectRelatedFeedExtra extends ProtoAdapter<DouyinSelectRelatedFeedExtra> {
        public ProtoAdapter_DouyinSelectRelatedFeedExtra() {
            super(FieldEncoding.LENGTH_DELIMITED, DouyinSelectRelatedFeedExtra.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(DouyinSelectRelatedFeedExtra douyinSelectRelatedFeedExtra) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, douyinSelectRelatedFeedExtra.ugInfoRes);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, Long.valueOf(douyinSelectRelatedFeedExtra.ugInfoParseGid)) + protoAdapter.encodedSizeWithTag(3, douyinSelectRelatedFeedExtra.awemeRelationSecId) + ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(douyinSelectRelatedFeedExtra.loginRefreshMode)) + protoAdapter.encodedSizeWithTag(5, douyinSelectRelatedFeedExtra.ugInfoParseSeqGid) + protoAdapter.encodedSizeWithTag(6, douyinSelectRelatedFeedExtra.ugInfoRecallGids) + protoAdapter2.encodedSizeWithTag(7, Long.valueOf(douyinSelectRelatedFeedExtra.wakeupUgInfoParseGid)) + protoAdapter.encodedSizeWithTag(8, douyinSelectRelatedFeedExtra.wakeupUgInfoRecallGids) + douyinSelectRelatedFeedExtra.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public DouyinSelectRelatedFeedExtra decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.ug_info_res(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.ug_info_parse_gid(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.aweme_relation_sec_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.login_refresh_mode(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.ug_info_parse_seq_gid(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.ug_info_recall_gids(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.wakeup_ug_info_parse_gid(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 8:
                            builder.wakeup_ug_info_recall_gids(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, DouyinSelectRelatedFeedExtra douyinSelectRelatedFeedExtra) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, douyinSelectRelatedFeedExtra.ugInfoRes);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 2, Long.valueOf(douyinSelectRelatedFeedExtra.ugInfoParseGid));
            protoAdapter.encodeWithTag(protoWriter, 3, douyinSelectRelatedFeedExtra.awemeRelationSecId);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(douyinSelectRelatedFeedExtra.loginRefreshMode));
            protoAdapter.encodeWithTag(protoWriter, 5, douyinSelectRelatedFeedExtra.ugInfoParseSeqGid);
            protoAdapter.encodeWithTag(protoWriter, 6, douyinSelectRelatedFeedExtra.ugInfoRecallGids);
            protoAdapter2.encodeWithTag(protoWriter, 7, Long.valueOf(douyinSelectRelatedFeedExtra.wakeupUgInfoParseGid));
            protoAdapter.encodeWithTag(protoWriter, 8, douyinSelectRelatedFeedExtra.wakeupUgInfoRecallGids);
            protoWriter.writeBytes(douyinSelectRelatedFeedExtra.unknownFields());
        }
    }

    public DouyinSelectRelatedFeedExtra() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<DouyinSelectRelatedFeedExtra, Builder> {
        public String aweme_relation_sec_id;
        public int login_refresh_mode;
        public long ug_info_parse_gid;
        public String ug_info_parse_seq_gid;
        public String ug_info_recall_gids;
        public String ug_info_res;
        public long wakeup_ug_info_parse_gid;
        public String wakeup_ug_info_recall_gids;

        @Override // com.squareup.wire.Message.Builder
        public DouyinSelectRelatedFeedExtra build() {
            return new DouyinSelectRelatedFeedExtra(this.ug_info_res, Long.valueOf(this.ug_info_parse_gid), this.aweme_relation_sec_id, Integer.valueOf(this.login_refresh_mode), this.ug_info_parse_seq_gid, this.ug_info_recall_gids, Long.valueOf(this.wakeup_ug_info_parse_gid), this.wakeup_ug_info_recall_gids, buildUnknownFields());
        }

        public Builder aweme_relation_sec_id(String str) {
            this.aweme_relation_sec_id = str;
            return this;
        }

        public Builder ug_info_parse_seq_gid(String str) {
            this.ug_info_parse_seq_gid = str;
            return this;
        }

        public Builder ug_info_recall_gids(String str) {
            this.ug_info_recall_gids = str;
            return this;
        }

        public Builder ug_info_res(String str) {
            this.ug_info_res = str;
            return this;
        }

        public Builder wakeup_ug_info_recall_gids(String str) {
            this.wakeup_ug_info_recall_gids = str;
            return this;
        }

        public Builder login_refresh_mode(Integer num) {
            if (num == null) {
                return this;
            }
            this.login_refresh_mode = num.intValue();
            return this;
        }

        public Builder ug_info_parse_gid(Long l) {
            if (l == null) {
                return this;
            }
            this.ug_info_parse_gid = l.longValue();
            return this;
        }

        public Builder wakeup_ug_info_parse_gid(Long l) {
            if (l == null) {
                return this;
            }
            this.wakeup_ug_info_parse_gid = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.ug_info_res = this.ugInfoRes;
        builder.ug_info_parse_gid = this.ugInfoParseGid;
        builder.aweme_relation_sec_id = this.awemeRelationSecId;
        builder.login_refresh_mode = this.loginRefreshMode;
        builder.ug_info_parse_seq_gid = this.ugInfoParseSeqGid;
        builder.ug_info_recall_gids = this.ugInfoRecallGids;
        builder.wakeup_ug_info_parse_gid = this.wakeupUgInfoParseGid;
        builder.wakeup_ug_info_recall_gids = this.wakeupUgInfoRecallGids;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.ugInfoRes, Long.valueOf(this.ugInfoParseGid), this.awemeRelationSecId, Integer.valueOf(this.loginRefreshMode), this.ugInfoParseSeqGid, this.ugInfoRecallGids, Long.valueOf(this.wakeupUgInfoParseGid), this.wakeupUgInfoRecallGids);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.ugInfoRes != null) {
            sb.append(", ug_info_res=");
            sb.append(this.ugInfoRes);
        }
        sb.append(", ug_info_parse_gid=");
        sb.append(this.ugInfoParseGid);
        if (this.awemeRelationSecId != null) {
            sb.append(", aweme_relation_sec_id=");
            sb.append(this.awemeRelationSecId);
        }
        sb.append(", login_refresh_mode=");
        sb.append(this.loginRefreshMode);
        if (this.ugInfoParseSeqGid != null) {
            sb.append(", ug_info_parse_seq_gid=");
            sb.append(this.ugInfoParseSeqGid);
        }
        if (this.ugInfoRecallGids != null) {
            sb.append(", ug_info_recall_gids=");
            sb.append(this.ugInfoRecallGids);
        }
        sb.append(", wakeup_ug_info_parse_gid=");
        sb.append(this.wakeupUgInfoParseGid);
        if (this.wakeupUgInfoRecallGids != null) {
            sb.append(", wakeup_ug_info_recall_gids=");
            sb.append(this.wakeupUgInfoRecallGids);
        }
        sb.replace(0, 2, "DouyinSelectRelatedFeedExtra{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof DouyinSelectRelatedFeedExtra)) {
            return false;
        }
        DouyinSelectRelatedFeedExtra douyinSelectRelatedFeedExtra = (DouyinSelectRelatedFeedExtra) obj;
        if (unknownFields().equals(douyinSelectRelatedFeedExtra.unknownFields()) && Internal.equals(this.ugInfoRes, douyinSelectRelatedFeedExtra.ugInfoRes) && Internal.equals(Long.valueOf(this.ugInfoParseGid), Long.valueOf(douyinSelectRelatedFeedExtra.ugInfoParseGid)) && Internal.equals(this.awemeRelationSecId, douyinSelectRelatedFeedExtra.awemeRelationSecId) && Internal.equals(Integer.valueOf(this.loginRefreshMode), Integer.valueOf(douyinSelectRelatedFeedExtra.loginRefreshMode)) && Internal.equals(this.ugInfoParseSeqGid, douyinSelectRelatedFeedExtra.ugInfoParseSeqGid) && Internal.equals(this.ugInfoRecallGids, douyinSelectRelatedFeedExtra.ugInfoRecallGids) && Internal.equals(Long.valueOf(this.wakeupUgInfoParseGid), Long.valueOf(douyinSelectRelatedFeedExtra.wakeupUgInfoParseGid)) && Internal.equals(this.wakeupUgInfoRecallGids, douyinSelectRelatedFeedExtra.wakeupUgInfoRecallGids)) {
            return true;
        }
        return false;
    }

    public DouyinSelectRelatedFeedExtra(String str, Long l, String str2, Integer num, String str3, String str4, Long l2, String str5) {
        this(str, l, str2, num, str3, str4, l2, str5, ByteString.EMPTY);
    }

    public DouyinSelectRelatedFeedExtra(String str, Long l, String str2, Integer num, String str3, String str4, Long l2, String str5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.ugInfoRes = str;
        this.ugInfoParseGid = l.longValue();
        this.awemeRelationSecId = str2;
        this.loginRefreshMode = num.intValue();
        this.ugInfoParseSeqGid = str3;
        this.ugInfoRecallGids = str4;
        this.wakeupUgInfoParseGid = l2.longValue();
        this.wakeupUgInfoRecallGids = str5;
    }
}
