package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;

/* loaded from: classes28.dex */
public final class ProtobufNewStoryIdStructV2Adapter extends ProtoAdapter<StoryIdStruct> {

    public static final class ProtoBuilder {
        public String id;
        public Integer offset;
        public Integer pic_count;
    }

    public ProtobufNewStoryIdStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, StoryIdStruct.class);
    }

    public String id(StoryIdStruct storyIdStruct) {
        return storyIdStruct.storyId;
    }

    public Integer pic_count(StoryIdStruct storyIdStruct) {
        return storyIdStruct.picCount;
    }

    public Integer offset(StoryIdStruct storyIdStruct) {
        return Integer.valueOf(storyIdStruct.offset);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(StoryIdStruct storyIdStruct) {
        int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, id(storyIdStruct));
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, offset(storyIdStruct)) + protoAdapter.encodedSizeWithTag(3, pic_count(storyIdStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public StoryIdStruct decode(ProtoReader protoReader) {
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
                        protoReader.skip();
                    } else {
                        protoBuilder.pic_count = ProtoAdapter.INT32.decode(protoReader);
                    }
                } else {
                    protoBuilder.offset = ProtoAdapter.INT32.decode(protoReader);
                }
            } else {
                protoBuilder.id = ProtoAdapter.STRING.decode(protoReader);
            }
        }
        protoReader.endMessage(jBeginMessage);
        StoryIdStruct storyIdStruct = new StoryIdStruct();
        String str = protoBuilder.id;
        if (str != null) {
            storyIdStruct.storyId = str;
        }
        Integer num = protoBuilder.offset;
        if (num != null) {
            storyIdStruct.offset = num.intValue();
        }
        Integer num2 = protoBuilder.pic_count;
        if (num2 != null) {
            storyIdStruct.picCount = num2;
        }
        return storyIdStruct;
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, StoryIdStruct storyIdStruct) {
        ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, id(storyIdStruct));
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 2, offset(storyIdStruct));
        protoAdapter.encodeWithTag(protoWriter, 3, pic_count(storyIdStruct));
    }
}
