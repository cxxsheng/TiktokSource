package com.ss.ugc.aweme;

import X.C20352814df;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import java.util.List;

/* loaded from: classes37.dex */
public final class ProtobufSongStructV2Adapter extends ProtoAdapter<SongStruct> {
    public ProtobufSongStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, SongStruct.class);
    }

    public List<MusicArtistStruct> artists(SongStruct songStruct) {
        return songStruct.artists;
    }

    public ChorusStruct chorus(SongStruct songStruct) {
        return songStruct.chorus;
    }

    public String id_str(SongStruct songStruct) {
        return songStruct.idStr;
    }

    public String title(SongStruct songStruct) {
        return songStruct.title;
    }

    public Long id(SongStruct songStruct) {
        return Long.valueOf(songStruct.id);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(SongStruct songStruct) {
        int iEncodedSizeWithTag = ProtoAdapter.INT64.encodedSizeWithTag(1, id(songStruct));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, id_str(songStruct)) + protoAdapter.encodedSizeWithTag(3, title(songStruct)) + MusicArtistStruct.ADAPTER.asRepeated().encodedSizeWithTag(4, artists(songStruct)) + ChorusStruct.ADAPTER.encodedSizeWithTag(5, chorus(songStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public SongStruct decode(ProtoReader protoReader) {
        C20352814df c20352814df = new C20352814df();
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
                                c20352814df.LJ = ChorusStruct.ADAPTER.decode(protoReader);
                            }
                        } else {
                            c20352814df.LIZLLL.add(MusicArtistStruct.ADAPTER.decode(protoReader));
                        }
                    } else {
                        c20352814df.LIZJ = ProtoAdapter.STRING.decode(protoReader);
                    }
                } else {
                    c20352814df.LIZIZ = ProtoAdapter.STRING.decode(protoReader);
                }
            } else {
                c20352814df.LIZ = ProtoAdapter.INT64.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        SongStruct songStruct = new SongStruct();
        Long l = c20352814df.LIZ;
        if (l != null) {
            songStruct.id = l.longValue();
        }
        String str = c20352814df.LIZIZ;
        if (str != null) {
            songStruct.idStr = str;
        }
        String str2 = c20352814df.LIZJ;
        if (str2 != null) {
            songStruct.title = str2;
        }
        List<MusicArtistStruct> list = c20352814df.LIZLLL;
        if (list != null) {
            songStruct.artists = list;
        }
        ChorusStruct chorusStruct = c20352814df.LJ;
        if (chorusStruct != null) {
            songStruct.chorus = chorusStruct;
        }
        return songStruct;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, SongStruct songStruct) {
        ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, id(songStruct));
        ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
        protoAdapter.encodeWithTag(protoWriter, 2, id_str(songStruct));
        protoAdapter.encodeWithTag(protoWriter, 3, title(songStruct));
        MusicArtistStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, artists(songStruct));
        ChorusStruct.ADAPTER.encodeWithTag(protoWriter, 5, chorus(songStruct));
    }
}
