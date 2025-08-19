package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes2.dex */
public final class ProtobufLongVideoStructV2Adapter extends ProtoAdapter<LongVideo> {

    public static final class ProtoBuilder {
        public Integer long_video_type;
        public Double trailer_start_time;
        public Video video;
        public VideoControl video_control;
    }

    public ProtobufLongVideoStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, LongVideo.class);
    }

    public Video video(LongVideo longVideo) {
        return longVideo.video;
    }

    public VideoControl video_control(LongVideo longVideo) {
        return longVideo.videoControl;
    }

    public Integer long_video_type(LongVideo longVideo) {
        return Integer.valueOf(longVideo.longVideoType);
    }

    public Double trailer_start_time(LongVideo longVideo) {
        return Double.valueOf(longVideo.trailerStartTime);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(LongVideo longVideo) {
        return Video.ADAPTER.encodedSizeWithTag(1, video(longVideo)) + ProtoAdapter.INT32.encodedSizeWithTag(2, long_video_type(longVideo)) + ProtoAdapter.DOUBLE.encodedSizeWithTag(3, trailer_start_time(longVideo)) + VideoControl.ADAPTER.encodedSizeWithTag(4, video_control(longVideo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public LongVideo decode(ProtoReader protoReader) {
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
                            protoReader.skip();
                        } else {
                            protoBuilder.video_control = VideoControl.ADAPTER.decode(protoReader);
                        }
                    } else {
                        protoBuilder.trailer_start_time = ProtoAdapter.DOUBLE.decode(protoReader);
                    }
                } else {
                    protoBuilder.long_video_type = ProtoAdapter.INT32.decode(protoReader);
                }
            } else {
                protoBuilder.video = Video.ADAPTER.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        LongVideo longVideo = new LongVideo();
        Video video = protoBuilder.video;
        if (video != null) {
            longVideo.video = video;
        }
        Integer num = protoBuilder.long_video_type;
        if (num != null) {
            longVideo.longVideoType = num.intValue();
        }
        Double d = protoBuilder.trailer_start_time;
        if (d != null) {
            longVideo.trailerStartTime = d.doubleValue();
        }
        VideoControl videoControl = protoBuilder.video_control;
        if (videoControl != null) {
            longVideo.videoControl = videoControl;
        }
        return longVideo;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, LongVideo longVideo) {
        Video.ADAPTER.encodeWithTag(protoWriter, 1, video(longVideo));
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, long_video_type(longVideo));
        ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 3, trailer_start_time(longVideo));
        VideoControl.ADAPTER.encodeWithTag(protoWriter, 4, video_control(longVideo));
    }
}
