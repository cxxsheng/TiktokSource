package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum Direction implements WireEnum {
    ASC(1),
    DESC(2);

    public static final ProtoAdapter<Direction> ADAPTER = new EnumAdapter<Direction>() { // from class: com.bytedance.im.core.proto.Direction.ProtoAdapter_Direction
        @Override // com.squareup.wire.EnumAdapter
        public Direction fromValue(int i) {
            return Direction.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static Direction fromValue(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return DESC;
        }
        return ASC;
    }

    Direction(int i) {
        this.value = i;
    }
}
