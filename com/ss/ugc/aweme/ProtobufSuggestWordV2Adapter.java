package com.ss.ugc.aweme;

import X.C20352414db;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.util.List;

/* loaded from: classes37.dex */
public final class ProtobufSuggestWordV2Adapter extends ProtoAdapter<SuggestWord> {
    public ProtobufSuggestWordV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, SuggestWord.class);
    }

    public String extra_info(SuggestWord suggestWord) {
        return suggestWord.extraInfo;
    }

    public String hint_text(SuggestWord suggestWord) {
        return suggestWord.hintText;
    }

    public String icon_url(SuggestWord suggestWord) {
        return suggestWord.iconUrl;
    }

    public String scene(SuggestWord suggestWord) {
        return suggestWord.scene;
    }

    public List<SuggestOneWord> words(SuggestWord suggestWord) {
        return suggestWord.words;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(SuggestWord suggestWord) {
        int iEncodedSizeWithTag = SuggestOneWord.ADAPTER.asRepeated().encodedSizeWithTag(1, words(suggestWord));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, scene(suggestWord)) + protoAdapter.encodedSizeWithTag(3, icon_url(suggestWord)) + protoAdapter.encodedSizeWithTag(4, hint_text(suggestWord)) + protoAdapter.encodedSizeWithTag(5, extra_info(suggestWord));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public SuggestWord decode(ProtoReader protoReader) {
        C20352414db c20352414db = new C20352414db();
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
                                c20352414db.LJ = ProtoAdapter.STRING.decode(protoReader);
                            }
                        } else {
                            c20352414db.LIZLLL = ProtoAdapter.STRING.decode(protoReader);
                        }
                    } else {
                        c20352414db.LIZJ = ProtoAdapter.STRING.decode(protoReader);
                    }
                } else {
                    c20352414db.LIZIZ = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                c20352414db.LIZ.add(SuggestOneWord.ADAPTER.decode(protoReader));
            }
        }
        protoReader.endMessage(jBeginMessage);
        SuggestWord suggestWord = new SuggestWord();
        List<SuggestOneWord> list = c20352414db.LIZ;
        if (list != null) {
            suggestWord.words = list;
        }
        String str = c20352414db.LIZIZ;
        if (str != null) {
            suggestWord.scene = str;
        }
        String str2 = c20352414db.LIZJ;
        if (str2 != null) {
            suggestWord.iconUrl = str2;
        }
        String str3 = c20352414db.LIZLLL;
        if (str3 != null) {
            suggestWord.hintText = str3;
        }
        String str4 = c20352414db.LJ;
        if (str4 != null) {
            suggestWord.extraInfo = str4;
        }
        return suggestWord;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, SuggestWord suggestWord) {
        SuggestOneWord.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, words(suggestWord));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 2, scene(suggestWord));
        protoAdapter.encodeWithTag(protoWriter, 3, icon_url(suggestWord));
        protoAdapter.encodeWithTag(protoWriter, 4, hint_text(suggestWord));
        protoAdapter.encodeWithTag(protoWriter, 5, extra_info(suggestWord));
    }
}
