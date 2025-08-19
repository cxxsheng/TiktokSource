package com.ss.android.ugc.aweme.feed.model;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.internal.Internal;
import java.util.List;

/* loaded from: classes28.dex */
public final class ProtobufStoryGroupStructV2Adapter extends ProtoAdapter<StoryGroupStruct> {

    public static final class ProtoBuilder {
        public String folder_id;
        public String has_insert_create_time;
        public String has_insert_id;
        public Long head_cursor;
        public Integer is_ttl_story;
        public Long max_cursor;
        public Long min_cursor;
        public Boolean need_normal;
        public Integer offset;
        public Long tail_cursor;
        public Integer total;
        public List<StoryStruct> story_list = Internal.newMutableList();
        public List<StoryIdStruct> story_id_list = Internal.newMutableList();
    }

    public ProtobufStoryGroupStructV2Adapter() {
        super(FieldEncoding.LENGTH_DELIMITED, StoryGroupStruct.class);
    }

    public String folder_id(StoryGroupStruct storyGroupStruct) {
        return storyGroupStruct.folderId;
    }

    public String has_insert_create_time(StoryGroupStruct storyGroupStruct) {
        return storyGroupStruct.hasInsertCreateTime;
    }

    public String has_insert_id(StoryGroupStruct storyGroupStruct) {
        return storyGroupStruct.hasInsertId;
    }

    public List<StoryIdStruct> story_id_list(StoryGroupStruct storyGroupStruct) {
        return storyGroupStruct.storyIdList;
    }

    public List<StoryStruct> story_list(StoryGroupStruct storyGroupStruct) {
        return storyGroupStruct.storyList;
    }

    public Long head_cursor(StoryGroupStruct storyGroupStruct) {
        return Long.valueOf(storyGroupStruct.headCursor);
    }

    public Integer is_ttl_story(StoryGroupStruct storyGroupStruct) {
        return Integer.valueOf(storyGroupStruct.isStoryTtl);
    }

    public Long max_cursor(StoryGroupStruct storyGroupStruct) {
        return Long.valueOf(storyGroupStruct.maxCursor);
    }

    public Long min_cursor(StoryGroupStruct storyGroupStruct) {
        return Long.valueOf(storyGroupStruct.minCursor);
    }

    public Boolean need_normal(StoryGroupStruct storyGroupStruct) {
        return Boolean.valueOf(storyGroupStruct.needNormal);
    }

    public Integer offset(StoryGroupStruct storyGroupStruct) {
        return Integer.valueOf(storyGroupStruct.offset);
    }

    public Long tail_cursor(StoryGroupStruct storyGroupStruct) {
        return Long.valueOf(storyGroupStruct.tailCursor);
    }

    public Integer total(StoryGroupStruct storyGroupStruct) {
        return Integer.valueOf(storyGroupStruct.total);
    }

    @Override // com.squareup.wire.ProtoAdapter
    public int encodedSize(StoryGroupStruct storyGroupStruct) {
        int iEncodedSizeWithTag = StoryStruct.ADAPTER.asRepeated().encodedSizeWithTag(1, story_list(storyGroupStruct));
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, offset(storyGroupStruct)) + protoAdapter.encodedSizeWithTag(3, total(storyGroupStruct));
        ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
        int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(4, min_cursor(storyGroupStruct)) + protoAdapter2.encodedSizeWithTag(5, max_cursor(storyGroupStruct));
        ProtoAdapter<String> protoAdapter3 = ProtoAdapter.STRING;
        return iEncodedSizeWithTag3 + protoAdapter3.encodedSizeWithTag(6, folder_id(storyGroupStruct)) + protoAdapter2.encodedSizeWithTag(7, head_cursor(storyGroupStruct)) + protoAdapter2.encodedSizeWithTag(8, tail_cursor(storyGroupStruct)) + ProtoAdapter.BOOL.encodedSizeWithTag(9, need_normal(storyGroupStruct)) + protoAdapter3.encodedSizeWithTag(10, has_insert_id(storyGroupStruct)) + protoAdapter.encodedSizeWithTag(11, is_ttl_story(storyGroupStruct)) + protoAdapter3.encodedSizeWithTag(12, has_insert_create_time(storyGroupStruct)) + StoryIdStruct.ADAPTER.asRepeated().encodedSizeWithTag(13, story_id_list(storyGroupStruct));
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.squareup.wire.ProtoAdapter
    public StoryGroupStruct decode(ProtoReader protoReader) {
        ProtoBuilder protoBuilder = new ProtoBuilder();
        long jBeginMessage = protoReader.beginMessage();
        while (true) {
            int iNextTag = protoReader.nextTag();
            if (iNextTag != -1) {
                switch (iNextTag) {
                    case 1:
                        protoBuilder.story_list.add(StoryStruct.ADAPTER.decode(protoReader));
                        break;
                    case 2:
                        protoBuilder.offset = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 3:
                        protoBuilder.total = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 4:
                        protoBuilder.min_cursor = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 5:
                        protoBuilder.max_cursor = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 6:
                        protoBuilder.folder_id = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 7:
                        protoBuilder.head_cursor = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 8:
                        protoBuilder.tail_cursor = ProtoAdapter.INT64.decode(protoReader);
                        break;
                    case 9:
                        protoBuilder.need_normal = ProtoAdapter.BOOL.decode(protoReader);
                        break;
                    case 10:
                        protoBuilder.has_insert_id = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 11:
                        protoBuilder.is_ttl_story = ProtoAdapter.INT32.decode(protoReader);
                        break;
                    case 12:
                        protoBuilder.has_insert_create_time = ProtoAdapter.STRING.decode(protoReader);
                        break;
                    case 13:
                        protoBuilder.story_id_list.add(StoryIdStruct.ADAPTER.decode(protoReader));
                        break;
                    default:
                        protoReader.skip();
                        break;
                }
            } else {
                protoReader.endMessage(jBeginMessage);
                StoryGroupStruct storyGroupStruct = new StoryGroupStruct();
                List<StoryStruct> list = protoBuilder.story_list;
                if (list != null) {
                    storyGroupStruct.storyList = list;
                }
                Integer num = protoBuilder.offset;
                if (num != null) {
                    storyGroupStruct.offset = num.intValue();
                }
                Integer num2 = protoBuilder.total;
                if (num2 != null) {
                    storyGroupStruct.total = num2.intValue();
                }
                Long l = protoBuilder.min_cursor;
                if (l != null) {
                    storyGroupStruct.minCursor = l.longValue();
                }
                Long l2 = protoBuilder.max_cursor;
                if (l2 != null) {
                    storyGroupStruct.maxCursor = l2.longValue();
                }
                String str = protoBuilder.folder_id;
                if (str != null) {
                    storyGroupStruct.folderId = str;
                }
                Long l3 = protoBuilder.head_cursor;
                if (l3 != null) {
                    storyGroupStruct.headCursor = l3.longValue();
                }
                Long l4 = protoBuilder.tail_cursor;
                if (l4 != null) {
                    storyGroupStruct.tailCursor = l4.longValue();
                }
                Boolean bool = protoBuilder.need_normal;
                if (bool != null) {
                    storyGroupStruct.needNormal = bool.booleanValue();
                }
                String str2 = protoBuilder.has_insert_id;
                if (str2 != null) {
                    storyGroupStruct.hasInsertId = str2;
                }
                Integer num3 = protoBuilder.is_ttl_story;
                if (num3 != null) {
                    storyGroupStruct.isStoryTtl = num3.intValue();
                }
                String str3 = protoBuilder.has_insert_create_time;
                if (str3 != null) {
                    storyGroupStruct.hasInsertCreateTime = str3;
                }
                List<StoryIdStruct> list2 = protoBuilder.story_id_list;
                if (list2 != null) {
                    storyGroupStruct.storyIdList = list2;
                }
                return storyGroupStruct;
            }
        }
    }

    @Override // com.squareup.wire.ProtoAdapter
    public void encode(ProtoWriter protoWriter, StoryGroupStruct storyGroupStruct) {
        StoryStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, story_list(storyGroupStruct));
        ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
        protoAdapter.encodeWithTag(protoWriter, 2, offset(storyGroupStruct));
        protoAdapter.encodeWithTag(protoWriter, 3, total(storyGroupStruct));
        ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
        protoAdapter2.encodeWithTag(protoWriter, 4, min_cursor(storyGroupStruct));
        protoAdapter2.encodeWithTag(protoWriter, 5, max_cursor(storyGroupStruct));
        ProtoAdapter<String> protoAdapter3 = ProtoAdapter.STRING;
        protoAdapter3.encodeWithTag(protoWriter, 6, folder_id(storyGroupStruct));
        protoAdapter2.encodeWithTag(protoWriter, 7, head_cursor(storyGroupStruct));
        protoAdapter2.encodeWithTag(protoWriter, 8, tail_cursor(storyGroupStruct));
        ProtoAdapter.BOOL.encodeWithTag(protoWriter, 9, need_normal(storyGroupStruct));
        protoAdapter3.encodeWithTag(protoWriter, 10, has_insert_id(storyGroupStruct));
        protoAdapter.encodeWithTag(protoWriter, 11, is_ttl_story(storyGroupStruct));
        protoAdapter3.encodeWithTag(protoWriter, 12, has_insert_create_time(storyGroupStruct));
        StoryIdStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 13, story_id_list(storyGroupStruct));
    }
}
