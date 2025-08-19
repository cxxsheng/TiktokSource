package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes2.dex */
public final class ProtobufMaskStructV2Adapter extends ProtoAdapter<VideoMaskInfo> {

    public static final class ProtoBuilder {
        public String cancel_mask_label;
        public String content;
        public Integer mask_type;
        public Boolean show_mask;
        public Integer status;
        public String title;
    }

    public ProtobufMaskStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, VideoMaskInfo.class);
    }

    public String cancel_mask_label(VideoMaskInfo videoMaskInfo) {
        return videoMaskInfo.cancelMaskLabel;
    }

    public String content(VideoMaskInfo videoMaskInfo) {
        return videoMaskInfo.content;
    }

    public Integer mask_type(VideoMaskInfo videoMaskInfo) {
        return videoMaskInfo.maskType;
    }

    public Boolean show_mask(VideoMaskInfo videoMaskInfo) {
        return videoMaskInfo.showMask;
    }

    public Integer status(VideoMaskInfo videoMaskInfo) {
        return videoMaskInfo.status;
    }

    public String title(VideoMaskInfo videoMaskInfo) {
        return videoMaskInfo.title;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(VideoMaskInfo videoMaskInfo) {
        int iEncodedSizeWithTag = ProtoAdapter.BOOL.encodedSizeWithTag(1, show_mask(videoMaskInfo));
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, mask_type(videoMaskInfo)) + protoAdapter.encodedSizeWithTag(3, status(videoMaskInfo));
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(4, title(videoMaskInfo)) + protoAdapter2.encodedSizeWithTag(5, content(videoMaskInfo)) + protoAdapter2.encodedSizeWithTag(6, cancel_mask_label(videoMaskInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public VideoMaskInfo decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.show_mask = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.mask_type = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.status = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.title = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.content = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.cancel_mask_label = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                VideoMaskInfo videoMaskInfo = new VideoMaskInfo();
                Boolean bool = protoBuilder.show_mask;
                if (bool != null) {
                    videoMaskInfo.showMask = bool;
                }
                Integer num = protoBuilder.mask_type;
                if (num != null) {
                    videoMaskInfo.maskType = num;
                }
                Integer num2 = protoBuilder.status;
                if (num2 != null) {
                    videoMaskInfo.status = num2;
                }
                String str = protoBuilder.title;
                if (str != null) {
                    videoMaskInfo.title = str;
                }
                String str2 = protoBuilder.content;
                if (str2 != null) {
                    videoMaskInfo.content = str2;
                }
                String str3 = protoBuilder.cancel_mask_label;
                if (str3 != null) {
                    videoMaskInfo.cancelMaskLabel = str3;
                }
                return videoMaskInfo;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, VideoMaskInfo videoMaskInfo) {
        ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, show_mask(videoMaskInfo));
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 2, mask_type(videoMaskInfo));
        protoAdapter.encodeWithTag(protoWriter, 3, status(videoMaskInfo));
        ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
        protoAdapter2.encodeWithTag(protoWriter, 4, title(videoMaskInfo));
        protoAdapter2.encodeWithTag(protoWriter, 5, content(videoMaskInfo));
        protoAdapter2.encodeWithTag(protoWriter, 6, cancel_mask_label(videoMaskInfo));
    }
}
