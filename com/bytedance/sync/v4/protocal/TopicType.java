package com.bytedance.sync.v4.protocal;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum TopicType implements WireEnum {
    SpecTopic(0),
    GlobalTopic(1),
    CustomTopic(2);

    public static final ProtoAdapter<TopicType> ADAPTER = new EnumAdapter<TopicType>() { // from class: com.bytedance.sync.v4.protocal.TopicType.ProtoAdapter_TopicType
        @Override // com.squareup.wire.EnumAdapter
        public TopicType fromValue(int i) {
            return TopicType.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static TopicType fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return CustomTopic;
            }
            return GlobalTopic;
        }
        return SpecTopic;
    }

    TopicType(int i) {
        this.value = i;
    }
}
