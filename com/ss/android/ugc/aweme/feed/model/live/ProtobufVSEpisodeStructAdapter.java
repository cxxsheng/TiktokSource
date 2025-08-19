package com.ss.android.ugc.aweme.feed.model.live;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.utils.GsonProvider;

/* loaded from: classes2.dex */
public final class ProtobufVSEpisodeStructAdapter extends ProtoAdapter<VSEpisodeStruct> {

    public static final class ProtoBuilder {
        public String raw_data;
    }

    public ProtobufVSEpisodeStructAdapter() {
        super(FieldEncoding.LENGTH_DELIMITED, VSEpisodeStruct.class);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(VSEpisodeStruct vSEpisodeStruct) {
        return ProtoAdapter.STRING.encodedSizeWithTag(1, raw_data(vSEpisodeStruct));
    }

    public String raw_data(VSEpisodeStruct vSEpisodeStruct) {
        return GsonProtectorUtils.toJson(GsonProvider.CC.get().getGson(), vSEpisodeStruct.episode);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public VSEpisodeStruct decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                break;
            }
            if (iNextTag != 1) {
                protoReader.skip();
            } else {
                protoBuilder.raw_data = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        VSEpisodeStruct vSEpisodeStruct = new VSEpisodeStruct();
        if (protoBuilder.raw_data != null) {
            vSEpisodeStruct.episode = (Episode) GsonProtectorUtils.fromJson(GsonProvider.CC.get().getGson(), protoBuilder.raw_data, Episode.class);
        }
        return vSEpisodeStruct;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, VSEpisodeStruct vSEpisodeStruct) {
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, raw_data(vSEpisodeStruct));
    }
}
