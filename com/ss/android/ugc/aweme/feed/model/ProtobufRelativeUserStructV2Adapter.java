package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes44.dex */
public final class ProtobufRelativeUserStructV2Adapter extends ProtoAdapter<RelationLabelUser> {

    public static final class ProtoBuilder {
        public UrlModel avatar;
        public UrlModel avatar_larger;
        public UrlModel avatar_thumb;
        public Integer follow_status;
        public String nickname;
        public String remark_name;
        public String sec_uid;
        public Long uid;
    }

    public ProtobufRelativeUserStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, RelationLabelUser.class);
    }

    public UrlModel avatar(RelationLabelUser relationLabelUser) {
        return relationLabelUser.avatarLarger;
    }

    public UrlModel avatar_larger(RelationLabelUser relationLabelUser) {
        return relationLabelUser.avatarLarger;
    }

    public UrlModel avatar_thumb(RelationLabelUser relationLabelUser) {
        return relationLabelUser.avatarThumb;
    }

    public String nickname(RelationLabelUser relationLabelUser) {
        return relationLabelUser.nickName;
    }

    public String remark_name(RelationLabelUser relationLabelUser) {
        return relationLabelUser.remarkName;
    }

    public String sec_uid(RelationLabelUser relationLabelUser) {
        return relationLabelUser.secUid;
    }

    public Integer follow_status(RelationLabelUser relationLabelUser) {
        return Integer.valueOf(relationLabelUser.followStatus);
    }

    public Long uid(RelationLabelUser relationLabelUser) {
        return Long.valueOf(relationLabelUser.uid);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(RelationLabelUser relationLabelUser) {
        int iEncodedSizeWithTag = ProtoAdapter.INT64.encodedSizeWithTag(1, uid(relationLabelUser));
        ProtoAdapter<UrlModel> protoAdapter = UrlModel.ADAPTER;
        int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, avatar(relationLabelUser));
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(3, nickname(relationLabelUser)) + protoAdapter2.encodedSizeWithTag(4, remark_name(relationLabelUser)) + protoAdapter.encodedSizeWithTag(5, avatar_larger(relationLabelUser)) + protoAdapter.encodedSizeWithTag(6, avatar_thumb(relationLabelUser)) + ProtoAdapter.INT32.encodedSizeWithTag(7, follow_status(relationLabelUser)) + protoAdapter2.encodedSizeWithTag(8, sec_uid(relationLabelUser));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public RelationLabelUser decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.uid = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.avatar = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.nickname = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.remark_name = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.avatar_larger = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.avatar_thumb = UrlModel.ADAPTER.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.follow_status = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 8:
                        protoBuilder.sec_uid = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                RelationLabelUser relationLabelUser = new RelationLabelUser();
                Long l = protoBuilder.uid;
                if (l != null) {
                    relationLabelUser.uid = l.longValue();
                }
                UrlModel urlModel = protoBuilder.avatar;
                if (urlModel != null) {
                    relationLabelUser.avatarLarger = urlModel;
                }
                String str = protoBuilder.nickname;
                if (str != null) {
                    relationLabelUser.nickName = str;
                }
                String str2 = protoBuilder.remark_name;
                if (str2 != null) {
                    relationLabelUser.remarkName = str2;
                }
                UrlModel urlModel2 = protoBuilder.avatar_larger;
                if (urlModel2 != null) {
                    relationLabelUser.avatarLarger = urlModel2;
                }
                UrlModel urlModel3 = protoBuilder.avatar_thumb;
                if (urlModel3 != null) {
                    relationLabelUser.avatarThumb = urlModel3;
                }
                Integer num = protoBuilder.follow_status;
                if (num != null) {
                    relationLabelUser.followStatus = num.intValue();
                }
                String str3 = protoBuilder.sec_uid;
                if (str3 != null) {
                    relationLabelUser.secUid = str3;
                }
                return relationLabelUser;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, RelationLabelUser relationLabelUser) {
        ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, uid(relationLabelUser));
        ProtoAdapter<UrlModel> protoAdapter = UrlModel.ADAPTER;
        protoAdapter.encodeWithTag(protoWriter, 2, avatar(relationLabelUser));
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        protoAdapter2.encodeWithTag(protoWriter, 3, nickname(relationLabelUser));
        protoAdapter2.encodeWithTag(protoWriter, 4, remark_name(relationLabelUser));
        protoAdapter.encodeWithTag(protoWriter, 5, avatar_larger(relationLabelUser));
        protoAdapter.encodeWithTag(protoWriter, 6, avatar_thumb(relationLabelUser));
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 7, follow_status(relationLabelUser));
        protoAdapter2.encodeWithTag(protoWriter, 8, sec_uid(relationLabelUser));
    }
}
