package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes49.dex */
public final class ProtobufAwemeControlStructV2Adapter extends ProtoAdapter<AwemeControl> {

    public static final class ProtoBuilder {
        public Boolean can_comment;
        public Boolean can_forward;
        public Boolean can_share;
        public Boolean can_show_comment;
        public Boolean disable_collect;
        public Boolean disable_digg;
        public Boolean from_golden_house;
    }

    public ProtobufAwemeControlStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, AwemeControl.class);
    }

    public Boolean can_comment(AwemeControl awemeControl) {
        return Boolean.valueOf(awemeControl.canComment);
    }

    public Boolean can_forward(AwemeControl awemeControl) {
        return Boolean.valueOf(awemeControl.canForward);
    }

    public Boolean can_share(AwemeControl awemeControl) {
        return Boolean.valueOf(awemeControl.canShare);
    }

    public Boolean can_show_comment(AwemeControl awemeControl) {
        return Boolean.valueOf(awemeControl.canShowComment);
    }

    public Boolean disable_collect(AwemeControl awemeControl) {
        return Boolean.valueOf(awemeControl.disableCollect);
    }

    public Boolean disable_digg(AwemeControl awemeControl) {
        return Boolean.valueOf(awemeControl.disableDigg);
    }

    public Boolean from_golden_house(AwemeControl awemeControl) {
        return Boolean.valueOf(awemeControl.fromGoldenHouse);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(AwemeControl awemeControl) {
        ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
        return protoAdapter.encodedSizeWithTag(1, can_forward(awemeControl)) + protoAdapter.encodedSizeWithTag(2, can_share(awemeControl)) + protoAdapter.encodedSizeWithTag(3, can_comment(awemeControl)) + protoAdapter.encodedSizeWithTag(4, can_show_comment(awemeControl)) + protoAdapter.encodedSizeWithTag(5, disable_collect(awemeControl)) + protoAdapter.encodedSizeWithTag(6, disable_digg(awemeControl)) + protoAdapter.encodedSizeWithTag(7, from_golden_house(awemeControl));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public AwemeControl decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.can_forward = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.can_share = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.can_comment = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.can_show_comment = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.disable_collect = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.disable_digg = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.from_golden_house = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                AwemeControl awemeControl = new AwemeControl();
                Boolean bool = protoBuilder.can_forward;
                if (bool != null) {
                    awemeControl.canForward = bool.booleanValue();
                }
                Boolean bool2 = protoBuilder.can_share;
                if (bool2 != null) {
                    awemeControl.canShare = bool2.booleanValue();
                }
                Boolean bool3 = protoBuilder.can_comment;
                if (bool3 != null) {
                    awemeControl.canComment = bool3.booleanValue();
                }
                Boolean bool4 = protoBuilder.can_show_comment;
                if (bool4 != null) {
                    awemeControl.canShowComment = bool4.booleanValue();
                }
                Boolean bool5 = protoBuilder.disable_collect;
                if (bool5 != null) {
                    awemeControl.disableCollect = bool5.booleanValue();
                }
                Boolean bool6 = protoBuilder.disable_digg;
                if (bool6 != null) {
                    awemeControl.disableDigg = bool6.booleanValue();
                }
                Boolean bool7 = protoBuilder.from_golden_house;
                if (bool7 != null) {
                    awemeControl.fromGoldenHouse = bool7.booleanValue();
                }
                return awemeControl;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, AwemeControl awemeControl) {
        ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
        protoAdapter.encodeWithTag(protoWriter, 1, can_forward(awemeControl));
        protoAdapter.encodeWithTag(protoWriter, 2, can_share(awemeControl));
        protoAdapter.encodeWithTag(protoWriter, 3, can_comment(awemeControl));
        protoAdapter.encodeWithTag(protoWriter, 4, can_show_comment(awemeControl));
        protoAdapter.encodeWithTag(protoWriter, 5, disable_collect(awemeControl));
        protoAdapter.encodeWithTag(protoWriter, 6, disable_digg(awemeControl));
        protoAdapter.encodeWithTag(protoWriter, 7, from_golden_house(awemeControl));
    }
}
