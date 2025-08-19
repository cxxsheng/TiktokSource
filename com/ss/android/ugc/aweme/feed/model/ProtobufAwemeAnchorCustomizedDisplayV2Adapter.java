package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.util.List;

/* loaded from: classes33.dex */
public final class ProtobufAwemeAnchorCustomizedDisplayV2Adapter extends ProtoAdapter<AnchorDisplayInfo> {

    public static final class ProtoBuilder {
        public Long after_play_ms;
        public Long after_play_times;
        public String extra;
        public Boolean is_slide_back_display;
        public List<Integer> time_slices = Internal.newMutableList();
    }

    public ProtobufAwemeAnchorCustomizedDisplayV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, AnchorDisplayInfo.class);
    }

    public Long after_play_ms(AnchorDisplayInfo anchorDisplayInfo) {
        return anchorDisplayInfo.playMillis;
    }

    public Long after_play_times(AnchorDisplayInfo anchorDisplayInfo) {
        return anchorDisplayInfo.playTimes;
    }

    public String extra(AnchorDisplayInfo anchorDisplayInfo) {
        return anchorDisplayInfo.extra;
    }

    public List<Integer> time_slices(AnchorDisplayInfo anchorDisplayInfo) {
        return anchorDisplayInfo.timeSlices;
    }

    public Boolean is_slide_back_display(AnchorDisplayInfo anchorDisplayInfo) {
        return Boolean.valueOf(anchorDisplayInfo.isSlideBackDisplay);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(AnchorDisplayInfo anchorDisplayInfo) {
        ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
        return protoAdapter.encodedSizeWithTag(1, after_play_times(anchorDisplayInfo)) + protoAdapter.encodedSizeWithTag(2, after_play_ms(anchorDisplayInfo)) + ProtoAdapter.INT32.asRepeated().encodedSizeWithTag(3, time_slices(anchorDisplayInfo)) + ProtoAdapter.BOOL.encodedSizeWithTag(4, is_slide_back_display(anchorDisplayInfo)) + ProtoAdapter.STRING.encodedSizeWithTag(100, extra(anchorDisplayInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public AnchorDisplayInfo decode(ProtoReader protoReader) {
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
                            if (iNextTag != 100) {
                                protoReader.skip();
                            } else {
                                protoBuilder.extra = ProtoAdapter.STRING.decode(protoReader);
                            }
                        } else {
                            protoBuilder.is_slide_back_display = ProtoAdapter.BOOL.decode(protoReader);
                        }
                    } else {
                        protoBuilder.time_slices.add(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoBuilder.after_play_ms = ProtoAdapter.INT64.decode(protoReader);
                }
            } else {
                protoBuilder.after_play_times = ProtoAdapter.INT64.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        AnchorDisplayInfo anchorDisplayInfo = new AnchorDisplayInfo();
        Long l = protoBuilder.after_play_times;
        if (l != null) {
            anchorDisplayInfo.playTimes = l;
        }
        Long l2 = protoBuilder.after_play_ms;
        if (l2 != null) {
            anchorDisplayInfo.playMillis = l2;
        }
        List<Integer> list = protoBuilder.time_slices;
        if (list != null) {
            anchorDisplayInfo.timeSlices = list;
        }
        Boolean bool = protoBuilder.is_slide_back_display;
        if (bool != null) {
            anchorDisplayInfo.isSlideBackDisplay = bool.booleanValue();
        }
        String str = protoBuilder.extra;
        if (str != null) {
            anchorDisplayInfo.extra = str;
        }
        return anchorDisplayInfo;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, AnchorDisplayInfo anchorDisplayInfo) {
        ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
        protoAdapter.encodeWithTag(protoWriter, 1, after_play_times(anchorDisplayInfo));
        protoAdapter.encodeWithTag(protoWriter, 2, after_play_ms(anchorDisplayInfo));
        ProtoAdapter.INT32.asRepeated().encodeWithTag(protoWriter, 3, time_slices(anchorDisplayInfo));
        ProtoAdapter.BOOL.encodeWithTag(protoWriter, 4, is_slide_back_display(anchorDisplayInfo));
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 100, extra(anchorDisplayInfo));
    }
}
