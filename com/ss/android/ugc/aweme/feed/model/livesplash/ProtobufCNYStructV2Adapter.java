package com.ss.android.ugc.aweme.feed.model.livesplash;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufCNYStructV2Adapter extends ProtoAdapter<LiveAwesomeSplashInfo> {

    public static final class ProtoBuilder {
        public Long end_time;
        public Integer feed_show_time;
        public String live_info;
        public Long start_time;
        public Boolean topview_valid;
    }

    public ProtobufCNYStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, LiveAwesomeSplashInfo.class);
    }

    public String live_info(LiveAwesomeSplashInfo liveAwesomeSplashInfo) {
        return liveAwesomeSplashInfo.liveData;
    }

    public Long end_time(LiveAwesomeSplashInfo liveAwesomeSplashInfo) {
        return Long.valueOf(liveAwesomeSplashInfo.endTime);
    }

    public Integer feed_show_time(LiveAwesomeSplashInfo liveAwesomeSplashInfo) {
        return Integer.valueOf(liveAwesomeSplashInfo.feedShowTime);
    }

    public Long start_time(LiveAwesomeSplashInfo liveAwesomeSplashInfo) {
        return Long.valueOf(liveAwesomeSplashInfo.startTime);
    }

    public Boolean topview_valid(LiveAwesomeSplashInfo liveAwesomeSplashInfo) {
        return Boolean.valueOf(liveAwesomeSplashInfo.topviewValid);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(LiveAwesomeSplashInfo liveAwesomeSplashInfo) {
        ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
        return protoAdapter.encodedSizeWithTag(1, start_time(liveAwesomeSplashInfo)) + protoAdapter.encodedSizeWithTag(2, end_time(liveAwesomeSplashInfo)) + ProtoAdapter.BOOL.encodedSizeWithTag(3, topview_valid(liveAwesomeSplashInfo)) + ProtoAdapter.INT32.encodedSizeWithTag(4, feed_show_time(liveAwesomeSplashInfo)) + ProtoAdapter.STRING.encodedSizeWithTag(5, live_info(liveAwesomeSplashInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public LiveAwesomeSplashInfo decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                break;
            }
            if (iNextTag != 1) {
                if (iNextTag != 2) {
                    if (iNextTag != 3) {
                        if (iNextTag != 4) {
                            if (iNextTag != 5) {
                                protoReader.skip();
                            } else {
                                protoBuilder.live_info = ProtoAdapter.STRING.decode(protoReader);
                            }
                        } else {
                            protoBuilder.feed_show_time = ProtoAdapter.INT32.decode(protoReader);
                        }
                    } else {
                        protoBuilder.topview_valid = ProtoAdapter.BOOL.decode(protoReader);
                    }
                } else {
                    protoBuilder.end_time = ProtoAdapter.INT64.decode(protoReader);
                }
            } else {
                protoBuilder.start_time = ProtoAdapter.INT64.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        LiveAwesomeSplashInfo liveAwesomeSplashInfo = new LiveAwesomeSplashInfo();
        Long l = protoBuilder.start_time;
        if (l != null) {
            liveAwesomeSplashInfo.startTime = l.longValue();
        }
        Long l2 = protoBuilder.end_time;
        if (l2 != null) {
            liveAwesomeSplashInfo.endTime = l2.longValue();
        }
        Boolean bool = protoBuilder.topview_valid;
        if (bool != null) {
            liveAwesomeSplashInfo.topviewValid = bool.booleanValue();
        }
        Integer num = protoBuilder.feed_show_time;
        if (num != null) {
            liveAwesomeSplashInfo.feedShowTime = num.intValue();
        }
        String str = protoBuilder.live_info;
        if (str != null) {
            liveAwesomeSplashInfo.liveData = str;
        }
        return liveAwesomeSplashInfo;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, LiveAwesomeSplashInfo liveAwesomeSplashInfo) {
        ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
        protoAdapter.encodeWithTag(protoWriter, 1, start_time(liveAwesomeSplashInfo));
        protoAdapter.encodeWithTag(protoWriter, 2, end_time(liveAwesomeSplashInfo));
        ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, topview_valid(liveAwesomeSplashInfo));
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, feed_show_time(liveAwesomeSplashInfo));
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, live_info(liveAwesomeSplashInfo));
    }
}
