package com.ss.android.ugc.aweme.base.model;

import X.C20055913So;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.ugc.aweme.CompressedUrlList;
import java.util.List;

/* loaded from: classes36.dex */
public final class ProtobufUrlStructV2Adapter extends ProtoAdapter<UrlModel> {
    public ProtobufUrlStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, UrlModel.class);
    }

    public String bgimg_url(UrlModel urlModel) {
        return urlModel.bgimgUrl;
    }

    public CompressedUrlList compressed_url_list(UrlModel urlModel) {
        return urlModel.compressedUrlList;
    }

    public String file_cs(UrlModel urlModel) {
        return urlModel.fileCheckSum;
    }

    public String file_hash(UrlModel urlModel) {
        return urlModel.fileHash;
    }

    public Integer height(UrlModel urlModel) {
        return urlModel.height;
    }

    public String player_access_key(UrlModel urlModel) {
        return urlModel.aK;
    }

    public String uri(UrlModel urlModel) {
        return urlModel.uri;
    }

    public String url_key(UrlModel urlModel) {
        return urlModel.urlKey;
    }

    public List<String> url_list(UrlModel urlModel) {
        return urlModel.urlList;
    }

    public Integer width(UrlModel urlModel) {
        return urlModel.width;
    }

    public Long data_size(UrlModel urlModel) {
        return Long.valueOf(urlModel.size);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(UrlModel urlModel) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, uri(urlModel)) + protoAdapter.asRepeated().encodedSizeWithTag(2, url_list(urlModel));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, width(urlModel)) + protoAdapter2.encodedSizeWithTag(4, height(urlModel)) + protoAdapter.encodedSizeWithTag(5, url_key(urlModel)) + ProtoAdapter.INT64.encodedSizeWithTag(6, data_size(urlModel)) + protoAdapter.encodedSizeWithTag(7, file_hash(urlModel)) + protoAdapter.encodedSizeWithTag(8, file_cs(urlModel)) + protoAdapter.encodedSizeWithTag(9, player_access_key(urlModel)) + protoAdapter.encodedSizeWithTag(10, bgimg_url(urlModel)) + CompressedUrlList.ADAPTER.encodedSizeWithTag(11, compressed_url_list(urlModel));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public UrlModel decode(ProtoReader protoReader) {
        C20055913So c20055913So = new C20055913So();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        c20055913So.LIZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 2:
                        c20055913So.LIZIZ.add(ProtoAdapter.STRING.decode(protoReader));
                        break;
                    case 3:
                        c20055913So.LIZJ = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 4:
                        c20055913So.LIZLLL = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 5:
                        c20055913So.LJ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 6:
                        c20055913So.LJFF = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 7:
                        c20055913So.LJI = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 8:
                        c20055913So.LJII = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 9:
                        c20055913So.LJIIIIZZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 10:
                        c20055913So.LJIIIZ = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 11:
                        c20055913So.LJIIJ = CompressedUrlList.ADAPTER.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                UrlModel urlModel = new UrlModel();
                String str = c20055913So.LIZ;
                if (str != null) {
                    urlModel.uri = str;
                }
                List<String> list = c20055913So.LIZIZ;
                if (list != null) {
                    urlModel.urlList = list;
                }
                Integer num = c20055913So.LIZJ;
                if (num != null) {
                    urlModel.width = num;
                }
                Integer num2 = c20055913So.LIZLLL;
                if (num2 != null) {
                    urlModel.height = num2;
                }
                String str2 = c20055913So.LJ;
                if (str2 != null) {
                    urlModel.urlKey = str2;
                }
                Long l = c20055913So.LJFF;
                if (l != null) {
                    urlModel.size = l.longValue();
                }
                String str3 = c20055913So.LJI;
                if (str3 != null) {
                    urlModel.fileHash = str3;
                }
                String str4 = c20055913So.LJII;
                if (str4 != null) {
                    urlModel.fileCheckSum = str4;
                }
                String str5 = c20055913So.LJIIIIZZ;
                if (str5 != null) {
                    urlModel.aK = str5;
                }
                String str6 = c20055913So.LJIIIZ;
                if (str6 != null) {
                    urlModel.bgimgUrl = str6;
                }
                CompressedUrlList compressedUrlList = c20055913So.LJIIJ;
                if (compressedUrlList != null) {
                    urlModel.compressedUrlList = compressedUrlList;
                }
                return urlModel;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, UrlModel urlModel) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, uri(urlModel));
        protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, url_list(urlModel));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        protoAdapter2.encodeWithTag(protoWriter, 3, width(urlModel));
        protoAdapter2.encodeWithTag(protoWriter, 4, height(urlModel));
        protoAdapter.encodeWithTag(protoWriter, 5, url_key(urlModel));
        ProtoAdapter.INT64.encodeWithTag(protoWriter, 6, data_size(urlModel));
        protoAdapter.encodeWithTag(protoWriter, 7, file_hash(urlModel));
        protoAdapter.encodeWithTag(protoWriter, 8, file_cs(urlModel));
        protoAdapter.encodeWithTag(protoWriter, 9, player_access_key(urlModel));
        protoAdapter.encodeWithTag(protoWriter, 10, bgimg_url(urlModel));
        CompressedUrlList.ADAPTER.encodeWithTag(protoWriter, 11, compressed_url_list(urlModel));
    }
}
