package com.ss.ugc.aweme;

import X.C20352614dd;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes37.dex */
public final class ProtobufSuggestOneWordV2Adapter extends ProtoAdapter<SuggestOneWord> {
    public ProtobufSuggestOneWordV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, SuggestOneWord.class);
    }

    public String info(SuggestOneWord suggestOneWord) {
        return suggestOneWord.info;
    }

    public String word(SuggestOneWord suggestOneWord) {
        return suggestOneWord.word;
    }

    public String word_id(SuggestOneWord suggestOneWord) {
        return suggestOneWord.wordId;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(SuggestOneWord suggestOneWord) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return protoAdapter.encodedSizeWithTag(1, word(suggestOneWord)) + protoAdapter.encodedSizeWithTag(2, word_id(suggestOneWord)) + protoAdapter.encodedSizeWithTag(3, info(suggestOneWord));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public SuggestOneWord decode(ProtoReader protoReader) {
        C20352614dd c20352614dd = new C20352614dd();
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
                        c20352614dd.LIZJ = ProtoAdapter.STRING.decode(protoReader);
                    }
                } else {
                    c20352614dd.LIZIZ = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                c20352614dd.LIZ = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        SuggestOneWord suggestOneWord = new SuggestOneWord();
        String str = c20352614dd.LIZ;
        if (str != null) {
            suggestOneWord.word = str;
        }
        String str2 = c20352614dd.LIZIZ;
        if (str2 != null) {
            suggestOneWord.wordId = str2;
        }
        String str3 = c20352614dd.LIZJ;
        if (str3 != null) {
            suggestOneWord.info = str3;
        }
        return suggestOneWord;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, SuggestOneWord suggestOneWord) {
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 1, word(suggestOneWord));
        protoAdapter.encodeWithTag(protoWriter, 2, word_id(suggestOneWord));
        protoAdapter.encodeWithTag(protoWriter, 3, info(suggestOneWord));
    }
}
