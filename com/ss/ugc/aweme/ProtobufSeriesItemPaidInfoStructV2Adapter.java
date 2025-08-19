package com.ss.ugc.aweme;

import X.C399670Ff0;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes2.dex */
public final class ProtobufSeriesItemPaidInfoStructV2Adapter extends ProtoAdapter<SeriesItemPaidInfoStruct> {
    public ProtobufSeriesItemPaidInfoStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, SeriesItemPaidInfoStruct.class);
    }

    public SeriesItemLimitFree series_limit_free(SeriesItemPaidInfoStruct seriesItemPaidInfoStruct) {
        return seriesItemPaidInfoStruct.seriesLimitFree;
    }

    public Long item_price(SeriesItemPaidInfoStruct seriesItemPaidInfoStruct) {
        return Long.valueOf(seriesItemPaidInfoStruct.itemPrice);
    }

    public Integer series_paid_status(SeriesItemPaidInfoStruct seriesItemPaidInfoStruct) {
        return Integer.valueOf(seriesItemPaidInfoStruct.seriesPaidStatus);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(SeriesItemPaidInfoStruct seriesItemPaidInfoStruct) {
        return ProtoAdapter.INT32.encodedSizeWithTag(1, series_paid_status(seriesItemPaidInfoStruct)) + ProtoAdapter.INT64.encodedSizeWithTag(2, item_price(seriesItemPaidInfoStruct)) + SeriesItemLimitFree.ADAPTER.encodedSizeWithTag(3, series_limit_free(seriesItemPaidInfoStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public SeriesItemPaidInfoStruct decode(ProtoReader protoReader) {
        C399670Ff0 c399670Ff0 = new C399670Ff0();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                break;
            }
            if (iNextTag != 1) {
                if (iNextTag != 2) {
                    if (iNextTag != 3) {
                        protoReader.skip();
                    } else {
                        c399670Ff0.LIZJ = SeriesItemLimitFree.ADAPTER.decode(protoReader);
                    }
                } else {
                    c399670Ff0.LIZIZ = ProtoAdapter.INT64.decode(protoReader);
                }
            } else {
                c399670Ff0.LIZ = ProtoAdapter.INT32.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        SeriesItemPaidInfoStruct seriesItemPaidInfoStruct = new SeriesItemPaidInfoStruct();
        Integer num = c399670Ff0.LIZ;
        if (num != null) {
            seriesItemPaidInfoStruct.seriesPaidStatus = num.intValue();
        }
        Long l = c399670Ff0.LIZIZ;
        if (l != null) {
            seriesItemPaidInfoStruct.itemPrice = l.longValue();
        }
        SeriesItemLimitFree seriesItemLimitFree = c399670Ff0.LIZJ;
        if (seriesItemLimitFree != null) {
            seriesItemPaidInfoStruct.seriesLimitFree = seriesItemLimitFree;
        }
        return seriesItemPaidInfoStruct;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, SeriesItemPaidInfoStruct seriesItemPaidInfoStruct) {
        ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, series_paid_status(seriesItemPaidInfoStruct));
        ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, item_price(seriesItemPaidInfoStruct));
        SeriesItemLimitFree.ADAPTER.encodeWithTag(protoWriter, 3, series_limit_free(seriesItemPaidInfoStruct));
    }
}
