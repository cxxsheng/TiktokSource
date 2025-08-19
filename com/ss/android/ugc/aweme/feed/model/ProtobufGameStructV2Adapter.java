package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufGameStructV2Adapter extends ProtoAdapter<GameInfo> {

    public static final class ProtoBuilder {
        public Integer game_score;
        public Integer game_type;
    }

    public ProtobufGameStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, GameInfo.class);
    }

    public Integer game_score(GameInfo gameInfo) {
        return Integer.valueOf(gameInfo.gameScore);
    }

    public Integer game_type(GameInfo gameInfo) {
        return Integer.valueOf(gameInfo.gameType);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(GameInfo gameInfo) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        return protoAdapter.encodedSizeWithTag(1, game_type(gameInfo)) + protoAdapter.encodedSizeWithTag(2, game_score(gameInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public GameInfo decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag == -1) {
                break;
            }
            if (iNextTag != 1) {
                if (iNextTag != 2) {
                    protoReader.skip();
                } else {
                    protoBuilder.game_score = ProtoAdapter.INT32.decode(protoReader);
                }
            } else {
                protoBuilder.game_type = ProtoAdapter.INT32.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        GameInfo gameInfo = new GameInfo();
        Integer num = protoBuilder.game_type;
        if (num != null) {
            gameInfo.gameType = num.intValue();
        }
        Integer num2 = protoBuilder.game_score;
        if (num2 != null) {
            gameInfo.gameScore = num2.intValue();
        }
        return gameInfo;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, GameInfo gameInfo) {
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 1, game_type(gameInfo));
        protoAdapter.encodeWithTag(protoWriter, 2, game_score(gameInfo));
    }
}
