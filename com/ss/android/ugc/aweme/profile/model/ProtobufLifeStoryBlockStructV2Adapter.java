package com.ss.android.ugc.aweme.profile.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes33.dex */
public final class ProtobufLifeStoryBlockStructV2Adapter extends ProtoAdapter<StoryBlockInfo> {

    public static final class ProtoBuilder {
        public Boolean life_story_block;
        public Boolean life_story_blocked;
    }

    public ProtobufLifeStoryBlockStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, StoryBlockInfo.class);
    }

    public Boolean life_story_block(StoryBlockInfo storyBlockInfo) {
        return Boolean.valueOf(storyBlockInfo.isBlock);
    }

    public Boolean life_story_blocked(StoryBlockInfo storyBlockInfo) {
        return Boolean.valueOf(storyBlockInfo.isBlocked);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(StoryBlockInfo storyBlockInfo) {
        ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
        return protoAdapter.encodedSizeWithTag(1, life_story_block(storyBlockInfo)) + protoAdapter.encodedSizeWithTag(2, life_story_blocked(storyBlockInfo));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public StoryBlockInfo decode(ProtoReader protoReader) {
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
                    protoBuilder.life_story_blocked = ProtoAdapter.BOOL.decode(protoReader);
                }
            } else {
                protoBuilder.life_story_block = ProtoAdapter.BOOL.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        StoryBlockInfo storyBlockInfo = new StoryBlockInfo();
        Boolean bool = protoBuilder.life_story_block;
        if (bool != null) {
            storyBlockInfo.isBlock = bool.booleanValue();
        }
        Boolean bool2 = protoBuilder.life_story_blocked;
        if (bool2 != null) {
            storyBlockInfo.isBlocked = bool2.booleanValue();
        }
        return storyBlockInfo;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, StoryBlockInfo storyBlockInfo) {
        ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
        protoAdapter.encodeWithTag(protoWriter, 1, life_story_block(storyBlockInfo));
        protoAdapter.encodeWithTag(protoWriter, 2, life_story_blocked(storyBlockInfo));
    }
}
