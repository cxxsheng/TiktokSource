package com.bytedance.im.core.proto;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum MsgReportType implements WireEnum {
    NOT_USE(0),
    MSG_RECEIVE_BY_WS(1),
    MSG_RECEIVE_BY_USER(2),
    MSG_RECEIVE_BY_INIT(3),
    MSG_RECEIVE_BY_LOAD_HISTORY(4),
    MSG_RECEIVE_BY_LOAD_NEWER(5),
    MSG_RECEIVE_BY_CHECK_MSG_V1(6),
    MSG_RECEIVE_BY_CHECK_MSG_V2(7),
    MSG_RECEIVE_BY_STRANGER(8),
    MSG_SHOW(9);

    public static final ProtoAdapter<MsgReportType> ADAPTER = new EnumAdapter<MsgReportType>() { // from class: com.bytedance.im.core.proto.MsgReportType.ProtoAdapter_MsgReportType
        @Override // com.squareup.wire.EnumAdapter
        public MsgReportType fromValue(int i) {
            return MsgReportType.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static MsgReportType fromValue(int i) {
        switch (i) {
            case 0:
                return NOT_USE;
            case 1:
                return MSG_RECEIVE_BY_WS;
            case 2:
                return MSG_RECEIVE_BY_USER;
            case 3:
                return MSG_RECEIVE_BY_INIT;
            case 4:
                return MSG_RECEIVE_BY_LOAD_HISTORY;
            case 5:
                return MSG_RECEIVE_BY_LOAD_NEWER;
            case 6:
                return MSG_RECEIVE_BY_CHECK_MSG_V1;
            case 7:
                return MSG_RECEIVE_BY_CHECK_MSG_V2;
            case 8:
                return MSG_RECEIVE_BY_STRANGER;
            case 9:
                return MSG_SHOW;
            default:
                return null;
        }
    }

    MsgReportType(int i) {
        this.value = i;
    }
}
