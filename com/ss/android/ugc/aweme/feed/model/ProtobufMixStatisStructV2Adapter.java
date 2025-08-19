package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes28.dex */
public final class ProtobufMixStatisStructV2Adapter extends ProtoAdapter<MixStatisStruct> {

    public static final class ProtoBuilder {
        public Long collect_vv;
        public Long current_episode;
        public Long has_updated_episode;
        public Long play_vv;
        public Long total_episode;
        public Long updated_to_episode;
    }

    public ProtobufMixStatisStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, MixStatisStruct.class);
    }

    public Long collect_vv(MixStatisStruct mixStatisStruct) {
        return Long.valueOf(mixStatisStruct.collectVV);
    }

    public Long current_episode(MixStatisStruct mixStatisStruct) {
        return Long.valueOf(mixStatisStruct.currentEpisode);
    }

    public Long has_updated_episode(MixStatisStruct mixStatisStruct) {
        return Long.valueOf(mixStatisStruct.hasUpdatedEpisode);
    }

    public Long play_vv(MixStatisStruct mixStatisStruct) {
        return Long.valueOf(mixStatisStruct.playVV);
    }

    public Long total_episode(MixStatisStruct mixStatisStruct) {
        return Long.valueOf(mixStatisStruct.totalEpisode);
    }

    public Long updated_to_episode(MixStatisStruct mixStatisStruct) {
        return Long.valueOf(mixStatisStruct.updatedToEpisode);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(MixStatisStruct mixStatisStruct) {
        ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
        return protoAdapter.encodedSizeWithTag(1, play_vv(mixStatisStruct)) + protoAdapter.encodedSizeWithTag(2, collect_vv(mixStatisStruct)) + protoAdapter.encodedSizeWithTag(3, current_episode(mixStatisStruct)) + protoAdapter.encodedSizeWithTag(4, updated_to_episode(mixStatisStruct)) + protoAdapter.encodedSizeWithTag(5, has_updated_episode(mixStatisStruct)) + protoAdapter.encodedSizeWithTag(6, total_episode(mixStatisStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public MixStatisStruct decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.play_vv = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 2:
                        protoBuilder.collect_vv = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.current_episode = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.updated_to_episode = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.has_updated_episode = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.total_episode = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                MixStatisStruct mixStatisStruct = new MixStatisStruct();
                Long l = protoBuilder.play_vv;
                if (l != null) {
                    mixStatisStruct.playVV = l.longValue();
                }
                Long l2 = protoBuilder.collect_vv;
                if (l2 != null) {
                    mixStatisStruct.collectVV = l2.longValue();
                }
                Long l3 = protoBuilder.current_episode;
                if (l3 != null) {
                    mixStatisStruct.currentEpisode = l3.longValue();
                }
                Long l4 = protoBuilder.updated_to_episode;
                if (l4 != null) {
                    mixStatisStruct.updatedToEpisode = l4.longValue();
                }
                Long l5 = protoBuilder.has_updated_episode;
                if (l5 != null) {
                    mixStatisStruct.hasUpdatedEpisode = l5.longValue();
                }
                Long l6 = protoBuilder.total_episode;
                if (l6 != null) {
                    mixStatisStruct.totalEpisode = l6.longValue();
                }
                return mixStatisStruct;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, MixStatisStruct mixStatisStruct) {
        ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
        protoAdapter.encodeWithTag(protoWriter, 1, play_vv(mixStatisStruct));
        protoAdapter.encodeWithTag(protoWriter, 2, collect_vv(mixStatisStruct));
        protoAdapter.encodeWithTag(protoWriter, 3, current_episode(mixStatisStruct));
        protoAdapter.encodeWithTag(protoWriter, 4, updated_to_episode(mixStatisStruct));
        protoAdapter.encodeWithTag(protoWriter, 5, has_updated_episode(mixStatisStruct));
        protoAdapter.encodeWithTag(protoWriter, 6, total_episode(mixStatisStruct));
    }
}
