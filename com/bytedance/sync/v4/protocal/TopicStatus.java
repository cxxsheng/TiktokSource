package com.bytedance.sync.v4.protocal;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum TopicStatus implements WireEnum {
    NotExist(0),
    Active(1),
    Closed(2);

    public static final ProtoAdapter<TopicStatus> ADAPTER = new EnumAdapter<TopicStatus>() { // from class: com.bytedance.sync.v4.protocal.TopicStatus.ProtoAdapter_TopicStatus
        @Override // com.squareup.wire.EnumAdapter
        public TopicStatus fromValue(int i) {
            return TopicStatus.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static TopicStatus fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return Closed;
            }
            return Active;
        }
        return NotExist;
    }

    TopicStatus(int i) {
        this.value = i;
    }
}
