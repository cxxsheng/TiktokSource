package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes28.dex */
public final class ProtobufStoryStructV2Adapter extends ProtoAdapter<StoryStruct> {

    public static final class ProtoBuilder {
        public Aweme story;
        public Boolean unread;
    }

    public ProtobufStoryStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, StoryStruct.class);
    }

    public Aweme story(StoryStruct storyStruct) {
        return storyStruct.story;
    }

    public Boolean unread(StoryStruct storyStruct) {
        return Boolean.valueOf(storyStruct.unread);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(StoryStruct storyStruct) {
        return Aweme.ADAPTER.encodedSizeWithTag(1, story(storyStruct)) + ProtoAdapter.BOOL.encodedSizeWithTag(2, unread(storyStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public StoryStruct decode(ProtoReader protoReader) {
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
                    protoBuilder.unread = ProtoAdapter.BOOL.decode(protoReader);
                }
            } else {
                protoBuilder.story = Aweme.ADAPTER.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        StoryStruct storyStruct = new StoryStruct();
        Aweme aweme = protoBuilder.story;
        if (aweme != null) {
            storyStruct.story = aweme;
        }
        Boolean bool = protoBuilder.unread;
        if (bool != null) {
            storyStruct.unread = bool.booleanValue();
        }
        return storyStruct;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, StoryStruct storyStruct) {
        Aweme.ADAPTER.encodeWithTag(protoWriter, 1, story(storyStruct));
        ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, unread(storyStruct));
    }
}
