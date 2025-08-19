package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes6.dex */
public enum GroupRole implements WireEnum {
    ORDINARY(0),
    OWNER(1),
    MANAGER(2),
    VISITOR(3),
    SYSTEM(4);

    public static final ProtoAdapter<GroupRole> ADAPTER = new EnumAdapter<GroupRole>() { // from class: com.bytedance.im.core.proto.GroupRole.ProtoAdapter_GroupRole
        @Override // com.squareup.wire.EnumAdapter
        public GroupRole fromValue(int i) {
            return GroupRole.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static GroupRole fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return null;
                        }
                        return SYSTEM;
                    }
                    return VISITOR;
                }
                return MANAGER;
            }
            return OWNER;
        }
        return ORDINARY;
    }

    GroupRole(int i) {
        this.value = i;
    }
}
