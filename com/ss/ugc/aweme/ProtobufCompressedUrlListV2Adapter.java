package com.ss.ugc.aweme;

import X.C20174013pv;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.util.List;

/* loaded from: classes36.dex */
public final class ProtobufCompressedUrlListV2Adapter extends ProtoAdapter<CompressedUrlList> {
    public ProtobufCompressedUrlListV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, CompressedUrlList.class);
    }

    public String param_common(CompressedUrlList compressedUrlList) {
        return compressedUrlList.paramCommon;
    }

    public String uri_common(CompressedUrlList compressedUrlList) {
        return compressedUrlList.uriCommon;
    }

    public List<String> url_list(CompressedUrlList compressedUrlList) {
        return compressedUrlList.urlList;
    }

    public Boolean enable(CompressedUrlList compressedUrlList) {
        return Boolean.valueOf(compressedUrlList.enable);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(CompressedUrlList compressedUrlList) {
        int iEncodedSizeWithTag = ProtoAdapter.BOOL.encodedSizeWithTag(1, enable(compressedUrlList));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, uri_common(compressedUrlList)) + protoAdapter.encodedSizeWithTag(3, param_common(compressedUrlList)) + protoAdapter.asRepeated().encodedSizeWithTag(4, url_list(compressedUrlList));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public CompressedUrlList decode(ProtoReader protoReader) {
        C20174013pv c20174013pv = new C20174013pv();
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
                            c20174013pv.LIZLLL.add(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        c20174013pv.LIZJ = ProtoAdapter.STRING.decode(protoReader);
                    }
                } else {
                    c20174013pv.LIZIZ = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                c20174013pv.LIZ = ProtoAdapter.BOOL.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        CompressedUrlList compressedUrlList = new CompressedUrlList();
        Boolean bool = c20174013pv.LIZ;
        if (bool != null) {
            compressedUrlList.enable = bool.booleanValue();
        }
        String str = c20174013pv.LIZIZ;
        if (str != null) {
            compressedUrlList.uriCommon = str;
        }
        String str2 = c20174013pv.LIZJ;
        if (str2 != null) {
            compressedUrlList.paramCommon = str2;
        }
        List<String> list = c20174013pv.LIZLLL;
        if (list != null) {
            compressedUrlList.urlList = list;
        }
        return compressedUrlList;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, CompressedUrlList compressedUrlList) {
        ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, enable(compressedUrlList));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 2, uri_common(compressedUrlList));
        protoAdapter.encodeWithTag(protoWriter, 3, param_common(compressedUrlList));
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 4, url_list(compressedUrlList));
    }
}
