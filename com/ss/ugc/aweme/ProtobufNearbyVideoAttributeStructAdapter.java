package com.ss.ugc.aweme;

import X.C1918540zur;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufNearbyVideoAttributeStructAdapter extends ProtoAdapter<NearbyVideoAttribute> {
    public ProtobufNearbyVideoAttributeStructAdapter() {
        super(FieldEncoding.LENGTH_DELIMITED, NearbyVideoAttribute.class);
    }

    public String snackbar(NearbyVideoAttribute nearbyVideoAttribute) {
        return nearbyVideoAttribute.snackbar;
    }

    public Integer has_spu_service(NearbyVideoAttribute nearbyVideoAttribute) {
        return Integer.valueOf(nearbyVideoAttribute.hasSpuService);
    }

    public Integer is_local_life_ext_video(NearbyVideoAttribute nearbyVideoAttribute) {
        return Integer.valueOf(nearbyVideoAttribute.isLocalLifeExtVideo);
    }

    public Integer is_local_life_video(NearbyVideoAttribute nearbyVideoAttribute) {
        return Integer.valueOf(nearbyVideoAttribute.isLocalLifeVideo);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(NearbyVideoAttribute nearbyVideoAttribute) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        return protoAdapter.encodedSizeWithTag(1, is_local_life_video(nearbyVideoAttribute)) + protoAdapter.encodedSizeWithTag(2, has_spu_service(nearbyVideoAttribute)) + ProtoAdapter.STRING.encodedSizeWithTag(3, snackbar(nearbyVideoAttribute)) + protoAdapter.encodedSizeWithTag(4, is_local_life_ext_video(nearbyVideoAttribute));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public NearbyVideoAttribute decode(ProtoReader protoReader) {
        C1918540zur c1918540zur = new C1918540zur();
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
                            c1918540zur.LIZLLL = ProtoAdapter.INT32.decode(protoReader);
                        }
                    } else {
                        c1918540zur.LIZJ = ProtoAdapter.STRING.decode(protoReader);
                    }
                } else {
                    c1918540zur.LIZIZ = ProtoAdapter.INT32.decode(protoReader);
                }
            } else {
                c1918540zur.LIZ = ProtoAdapter.INT32.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        NearbyVideoAttribute nearbyVideoAttribute = new NearbyVideoAttribute();
        Integer num = c1918540zur.LIZ;
        if (num != null) {
            nearbyVideoAttribute.isLocalLifeVideo = num.intValue();
        }
        Integer num2 = c1918540zur.LIZIZ;
        if (num2 != null) {
            nearbyVideoAttribute.hasSpuService = num2.intValue();
        }
        String str = c1918540zur.LIZJ;
        if (str != null) {
            nearbyVideoAttribute.snackbar = str;
        }
        Integer num3 = c1918540zur.LIZLLL;
        if (num3 != null) {
            nearbyVideoAttribute.isLocalLifeExtVideo = num3.intValue();
        }
        return nearbyVideoAttribute;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, NearbyVideoAttribute nearbyVideoAttribute) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 1, is_local_life_video(nearbyVideoAttribute));
        protoAdapter.encodeWithTag(protoWriter, 2, has_spu_service(nearbyVideoAttribute));
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, snackbar(nearbyVideoAttribute));
        protoAdapter.encodeWithTag(protoWriter, 4, is_local_life_ext_video(nearbyVideoAttribute));
    }
}
