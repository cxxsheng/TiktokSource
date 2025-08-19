package com.ss.android.ugc.aweme.poi.model;

import X.C399620Fev;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.ugc.aweme.PoiDouDiscountStruct;

/* loaded from: classes2.dex */
public final class ProtobufPoiBizStructV2Adapter extends ProtoAdapter<PoiBizStruct> {
    public ProtobufPoiBizStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, PoiBizStruct.class);
    }

    public PoiDouDiscountStruct dou_discount_info(PoiBizStruct poiBizStruct) {
        return poiBizStruct.poiDouDiscountInfo;
    }

    public String show_poi_collect_button_rule_json(PoiBizStruct poiBizStruct) {
        return poiBizStruct.showPoiCollectButtonRuleJson;
    }

    public Boolean show_want_to_go_button(PoiBizStruct poiBizStruct) {
        return poiBizStruct.showWantToGoButton;
    }

    public PoiAwemeTagRateStruct tag_rate_info(PoiBizStruct poiBizStruct) {
        return poiBizStruct.poiAwemeTagRateStruct;
    }

    public Boolean show_poi_collect_button(PoiBizStruct poiBizStruct) {
        return Boolean.valueOf(poiBizStruct.showPoiCollectButton);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(PoiBizStruct poiBizStruct) {
        int iEncodedSizeWithTag = PoiDouDiscountStruct.ADAPTER.encodedSizeWithTag(1, dou_discount_info(poiBizStruct));
        ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
        return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, show_want_to_go_button(poiBizStruct)) + PoiAwemeTagRateStruct.ADAPTER.encodedSizeWithTag(9, tag_rate_info(poiBizStruct)) + protoAdapter.encodedSizeWithTag(10, show_poi_collect_button(poiBizStruct)) + ProtoAdapter.STRING.encodedSizeWithTag(11, show_poi_collect_button_rule_json(poiBizStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public PoiBizStruct decode(ProtoReader protoReader) {
        C399620Fev c399620Fev = new C399620Fev();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                if (iNextTag != 1) {
                    if (iNextTag != 2) {
                        switch (iNextTag) {
                            case 9:
                                c399620Fev.LIZJ = PoiAwemeTagRateStruct.ADAPTER.decode(protoReader);
                                break;
                            case 10:
                                c399620Fev.LIZLLL = ProtoAdapter.BOOL.decode(protoReader);
                                break;
                            case 11:
                                c399620Fev.LJ = ProtoAdapter.STRING.decode(protoReader);
                                break;
                            default:
                                protoReader.skip();
                                break;
                        }
                    } else {
                        c399620Fev.LIZIZ = ProtoAdapter.BOOL.decode(protoReader);
                    }
                } else {
                    c399620Fev.LIZ = PoiDouDiscountStruct.ADAPTER.decode(protoReader);
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                PoiBizStruct poiBizStruct = new PoiBizStruct();
                PoiDouDiscountStruct poiDouDiscountStruct = c399620Fev.LIZ;
                if (poiDouDiscountStruct != null) {
                    poiBizStruct.poiDouDiscountInfo = poiDouDiscountStruct;
                }
                Boolean bool = c399620Fev.LIZIZ;
                if (bool != null) {
                    poiBizStruct.showWantToGoButton = bool;
                }
                PoiAwemeTagRateStruct poiAwemeTagRateStruct = c399620Fev.LIZJ;
                if (poiAwemeTagRateStruct != null) {
                    poiBizStruct.poiAwemeTagRateStruct = poiAwemeTagRateStruct;
                }
                Boolean bool2 = c399620Fev.LIZLLL;
                if (bool2 != null) {
                    poiBizStruct.showPoiCollectButton = bool2.booleanValue();
                }
                String str = c399620Fev.LJ;
                if (str != null) {
                    poiBizStruct.showPoiCollectButtonRuleJson = str;
                }
                return poiBizStruct;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, PoiBizStruct poiBizStruct) {
        PoiDouDiscountStruct.ADAPTER.encodeWithTag(protoWriter, 1, dou_discount_info(poiBizStruct));
        ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
        protoAdapter.encodeWithTag(protoWriter, 2, show_want_to_go_button(poiBizStruct));
        PoiAwemeTagRateStruct.ADAPTER.encodeWithTag(protoWriter, 9, tag_rate_info(poiBizStruct));
        protoAdapter.encodeWithTag(protoWriter, 10, show_poi_collect_button(poiBizStruct));
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 11, show_poi_collect_button_rule_json(poiBizStruct));
    }
}
