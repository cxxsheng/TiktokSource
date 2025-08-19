package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes49.dex */
public final class ProtobufGuideWordV2Adapter extends ProtoAdapter<HotSearchGuideWord> {

    public static final class ProtoBuilder {
        public Integer breathe_times;
        public String search_word;
        public Integer type;
        public String word;
    }

    public ProtobufGuideWordV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, HotSearchGuideWord.class);
    }

    public String search_word(HotSearchGuideWord hotSearchGuideWord) {
        return hotSearchGuideWord.searchWord;
    }

    public String word(HotSearchGuideWord hotSearchGuideWord) {
        return hotSearchGuideWord.displayWord;
    }

    public Integer breathe_times(HotSearchGuideWord hotSearchGuideWord) {
        return Integer.valueOf(hotSearchGuideWord.breatheTimes);
    }

    public Integer type(HotSearchGuideWord hotSearchGuideWord) {
        return Integer.valueOf(hotSearchGuideWord.type);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(HotSearchGuideWord hotSearchGuideWord) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, word(hotSearchGuideWord)) + protoAdapter.encodedSizeWithTag(2, search_word(hotSearchGuideWord));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, type(hotSearchGuideWord)) + protoAdapter2.encodedSizeWithTag(4, breathe_times(hotSearchGuideWord));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public HotSearchGuideWord decode(ProtoReader protoReader) {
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
                            protoBuilder.breathe_times = ProtoAdapter.INT32.decode(protoReader);
                        }
                    } else {
                        protoBuilder.type = ProtoAdapter.INT32.decode(protoReader);
                    }
                } else {
                    protoBuilder.search_word = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                protoBuilder.word = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        HotSearchGuideWord hotSearchGuideWord = new HotSearchGuideWord();
        String str = protoBuilder.word;
        if (str != null) {
            hotSearchGuideWord.displayWord = str;
        }
        String str2 = protoBuilder.search_word;
        if (str2 != null) {
            hotSearchGuideWord.searchWord = str2;
        }
        Integer num = protoBuilder.type;
        if (num != null) {
            hotSearchGuideWord.type = num.intValue();
        }
        Integer num2 = protoBuilder.breathe_times;
        if (num2 != null) {
            hotSearchGuideWord.breatheTimes = num2.intValue();
        }
        return hotSearchGuideWord;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, HotSearchGuideWord hotSearchGuideWord) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, word(hotSearchGuideWord));
        protoAdapter.encodeWithTag(protoWriter, 2, search_word(hotSearchGuideWord));
        ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
        protoAdapter2.encodeWithTag(protoWriter, 3, type(hotSearchGuideWord));
        protoAdapter2.encodeWithTag(protoWriter, 4, breathe_times(hotSearchGuideWord));
    }
}
