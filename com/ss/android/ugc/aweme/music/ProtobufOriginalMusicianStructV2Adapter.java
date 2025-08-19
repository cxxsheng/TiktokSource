package com.ss.android.ugc.aweme.music;

import X.C19407210pX;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* loaded from: classes33.dex */
public final class ProtobufOriginalMusicianStructV2Adapter extends ProtoAdapter<OriginalMusician> {
    public ProtobufOriginalMusicianStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, OriginalMusician.class);
    }

    public UrlModel music_cover_url(OriginalMusician originalMusician) {
        return originalMusician.musicCoverUrl;
    }

    public UrlModel music_qrcode_url(OriginalMusician originalMusician) {
        return originalMusician.musicQrcodeUrl;
    }

    public Integer digg_count(OriginalMusician originalMusician) {
        return Integer.valueOf(originalMusician.diggCount);
    }

    public Integer music_count(OriginalMusician originalMusician) {
        return Integer.valueOf(originalMusician.musicCount);
    }

    public Integer music_used_count(OriginalMusician originalMusician) {
        return Integer.valueOf(originalMusician.musicUseCount);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(OriginalMusician originalMusician) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, music_count(originalMusician)) + protoAdapter.encodedSizeWithTag(2, music_used_count(originalMusician));
        ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
        return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, music_qrcode_url(originalMusician)) + protoAdapter2.encodedSizeWithTag(4, music_cover_url(originalMusician)) + protoAdapter.encodedSizeWithTag(5, digg_count(originalMusician));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public OriginalMusician decode(ProtoReader protoReader) {
        C19407210pX c19407210pX = new C19407210pX();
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
                                c19407210pX.LJ = ProtoAdapter.INT32.decode(protoReader);
                            }
                        } else {
                            c19407210pX.LIZLLL = UrlModel.ADAPTER.decode(protoReader);
                        }
                    } else {
                        c19407210pX.LIZJ = UrlModel.ADAPTER.decode(protoReader);
                    }
                } else {
                    c19407210pX.LIZIZ = ProtoAdapter.INT32.decode(protoReader);
                }
            } else {
                c19407210pX.LIZ = ProtoAdapter.INT32.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        OriginalMusician originalMusician = new OriginalMusician();
        Integer num = c19407210pX.LIZ;
        if (num != null) {
            originalMusician.musicCount = num.intValue();
        }
        Integer num2 = c19407210pX.LIZIZ;
        if (num2 != null) {
            originalMusician.musicUseCount = num2.intValue();
        }
        UrlModel urlModel = c19407210pX.LIZJ;
        if (urlModel != null) {
            originalMusician.musicQrcodeUrl = urlModel;
        }
        UrlModel urlModel2 = c19407210pX.LIZLLL;
        if (urlModel2 != null) {
            originalMusician.musicCoverUrl = urlModel2;
        }
        Integer num3 = c19407210pX.LJ;
        if (num3 != null) {
            originalMusician.diggCount = num3.intValue();
        }
        return originalMusician;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, OriginalMusician originalMusician) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 1, music_count(originalMusician));
        protoAdapter.encodeWithTag(protoWriter, 2, music_used_count(originalMusician));
        ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
        protoAdapter2.encodeWithTag(protoWriter, 3, music_qrcode_url(originalMusician));
        protoAdapter2.encodeWithTag(protoWriter, 4, music_cover_url(originalMusician));
        protoAdapter.encodeWithTag(protoWriter, 5, digg_count(originalMusician));
    }
}
