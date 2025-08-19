package com.ss.android.ugc.aweme.profile.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes38.dex */
public final class ProtobufFollowersDetailV2Adapter extends ProtoAdapter<FollowerDetail> {

    public static final class ProtoBuilder {
        public String app_name;
        public String apple_id;
        public String download_url;
        public Integer fans_count;
        public String icon;
        public String name;
        public String open_url;
        public String package_name;
    }

    public ProtobufFollowersDetailV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, FollowerDetail.class);
    }

    public String app_name(FollowerDetail followerDetail) {
        return followerDetail.appName;
    }

    public String apple_id(FollowerDetail followerDetail) {
        return followerDetail.appleId;
    }

    public String download_url(FollowerDetail followerDetail) {
        return followerDetail.downloadUrl;
    }

    public String icon(FollowerDetail followerDetail) {
        return followerDetail.icon;
    }

    public String name(FollowerDetail followerDetail) {
        return followerDetail.name;
    }

    public String open_url(FollowerDetail followerDetail) {
        return followerDetail.openUrl;
    }

    public String package_name(FollowerDetail followerDetail) {
        return followerDetail.packageName;
    }

    public Integer fans_count(FollowerDetail followerDetail) {
        return Integer.valueOf(followerDetail.fansCount);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(FollowerDetail followerDetail) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, name(followerDetail)) + protoAdapter.encodedSizeWithTag(2, icon(followerDetail)) + ProtoAdapter.INT32.encodedSizeWithTag(3, fans_count(followerDetail)) + protoAdapter.encodedSizeWithTag(4, open_url(followerDetail)) + protoAdapter.encodedSizeWithTag(5, apple_id(followerDetail)) + protoAdapter.encodedSizeWithTag(6, download_url(followerDetail)) + protoAdapter.encodedSizeWithTag(7, package_name(followerDetail)) + protoAdapter.encodedSizeWithTag(8, app_name(followerDetail));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public FollowerDetail decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.name = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.icon = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.fans_count = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.open_url = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.apple_id = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.download_url = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.package_name = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 8:
                        protoBuilder.app_name = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                FollowerDetail followerDetail = new FollowerDetail();
                String str = protoBuilder.name;
                if (str != null) {
                    followerDetail.name = str;
                }
                String str2 = protoBuilder.icon;
                if (str2 != null) {
                    followerDetail.icon = str2;
                }
                Integer num = protoBuilder.fans_count;
                if (num != null) {
                    followerDetail.fansCount = num.intValue();
                }
                String str3 = protoBuilder.open_url;
                if (str3 != null) {
                    followerDetail.openUrl = str3;
                }
                String str4 = protoBuilder.apple_id;
                if (str4 != null) {
                    followerDetail.appleId = str4;
                }
                String str5 = protoBuilder.download_url;
                if (str5 != null) {
                    followerDetail.downloadUrl = str5;
                }
                String str6 = protoBuilder.package_name;
                if (str6 != null) {
                    followerDetail.packageName = str6;
                }
                String str7 = protoBuilder.app_name;
                if (str7 != null) {
                    followerDetail.appName = str7;
                }
                return followerDetail;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, FollowerDetail followerDetail) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, name(followerDetail));
        protoAdapter.encodeWithTag(protoWriter, 2, icon(followerDetail));
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, fans_count(followerDetail));
        protoAdapter.encodeWithTag(protoWriter, 4, open_url(followerDetail));
        protoAdapter.encodeWithTag(protoWriter, 5, apple_id(followerDetail));
        protoAdapter.encodeWithTag(protoWriter, 6, download_url(followerDetail));
        protoAdapter.encodeWithTag(protoWriter, 7, package_name(followerDetail));
        protoAdapter.encodeWithTag(protoWriter, 8, app_name(followerDetail));
    }
}
