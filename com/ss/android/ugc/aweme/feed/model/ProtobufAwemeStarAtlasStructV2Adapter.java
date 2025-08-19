package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import com.ss.ugc.aweme.StarAtlasLiveInfoForBarStruct;
import java.util.List;

/* loaded from: classes40.dex */
public final class ProtobufAwemeStarAtlasStructV2Adapter extends ProtoAdapter<AwemeStarAtlas> {

    public static final class ProtoBuilder {
        public StarAtlasLink link_info;
        public StarAtlasLiveInfoForBarStruct live_attract_info;
        public String log_extra;
        public Integer review_status;
        public List<String> click_track_url_list = Internal.newMutableList();
        public List<String> track_url_list = Internal.newMutableList();
    }

    public ProtobufAwemeStarAtlasStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, AwemeStarAtlas.class);
    }

    public List<String> click_track_url_list(AwemeStarAtlas awemeStarAtlas) {
        return awemeStarAtlas.clickTrackUrlList;
    }

    public StarAtlasLink link_info(AwemeStarAtlas awemeStarAtlas) {
        return awemeStarAtlas.starAtlasLink;
    }

    public StarAtlasLiveInfoForBarStruct live_attract_info(AwemeStarAtlas awemeStarAtlas) {
        return awemeStarAtlas.liveAttractInfo;
    }

    public String log_extra(AwemeStarAtlas awemeStarAtlas) {
        return awemeStarAtlas.logExtra;
    }

    public List<String> track_url_list(AwemeStarAtlas awemeStarAtlas) {
        return awemeStarAtlas.trackUrlList;
    }

    public Integer review_status(AwemeStarAtlas awemeStarAtlas) {
        return Integer.valueOf(awemeStarAtlas.reviewStatus);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(AwemeStarAtlas awemeStarAtlas) {
        int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, review_status(awemeStarAtlas)) + StarAtlasLink.ADAPTER.encodedSizeWithTag(2, link_info(awemeStarAtlas));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, log_extra(awemeStarAtlas)) + StarAtlasLiveInfoForBarStruct.ADAPTER.encodedSizeWithTag(4, live_attract_info(awemeStarAtlas)) + protoAdapter.asRepeated().encodedSizeWithTag(5, click_track_url_list(awemeStarAtlas)) + protoAdapter.asRepeated().encodedSizeWithTag(6, track_url_list(awemeStarAtlas));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public AwemeStarAtlas decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.review_status = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.link_info = StarAtlasLink.ADAPTER.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.log_extra = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.live_attract_info = StarAtlasLiveInfoForBarStruct.ADAPTER.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.click_track_url_list.add(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 6:
                        protoBuilder.track_url_list.add(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                AwemeStarAtlas awemeStarAtlas = new AwemeStarAtlas();
                Integer num = protoBuilder.review_status;
                if (num != null) {
                    awemeStarAtlas.reviewStatus = num.intValue();
                }
                StarAtlasLink starAtlasLink = protoBuilder.link_info;
                if (starAtlasLink != null) {
                    awemeStarAtlas.starAtlasLink = starAtlasLink;
                }
                String str = protoBuilder.log_extra;
                if (str != null) {
                    awemeStarAtlas.logExtra = str;
                }
                StarAtlasLiveInfoForBarStruct starAtlasLiveInfoForBarStruct = protoBuilder.live_attract_info;
                if (starAtlasLiveInfoForBarStruct != null) {
                    awemeStarAtlas.liveAttractInfo = starAtlasLiveInfoForBarStruct;
                }
                List<String> list = protoBuilder.click_track_url_list;
                if (list != null) {
                    awemeStarAtlas.clickTrackUrlList = list;
                }
                List<String> list2 = protoBuilder.track_url_list;
                if (list2 != null) {
                    awemeStarAtlas.trackUrlList = list2;
                }
                return awemeStarAtlas;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, AwemeStarAtlas awemeStarAtlas) {
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, review_status(awemeStarAtlas));
        StarAtlasLink.ADAPTER.encodeWithTag(protoWriter, 2, link_info(awemeStarAtlas));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 3, log_extra(awemeStarAtlas));
        StarAtlasLiveInfoForBarStruct.ADAPTER.encodeWithTag(protoWriter, 4, live_attract_info(awemeStarAtlas));
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 5, click_track_url_list(awemeStarAtlas));
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 6, track_url_list(awemeStarAtlas));
    }
}
