package com.ss.android.ugc.aweme.im.business.assistenthelper.model.ws;

import com.squareup.wire.EnumAdapter;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* loaded from: classes37.dex */
public enum CMD implements WireEnum {
    ManipulateAssistantMsg(1),
    QuickReplyRecommendGet(2);

    public static final ProtoAdapter<CMD> ADAPTER = new EnumAdapter<CMD>() { // from class: com.ss.android.ugc.aweme.im.business.assistenthelper.model.ws.CMD.ProtoAdapter_CMD
        @Override // com.squareup.wire.EnumAdapter
        public CMD fromValue(int i) {
            return CMD.fromValue(i);
        }
    };
    public final int value;

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }

    public static CMD fromValue(int i) {
        if (i != 1) {
            if (i != 2) {
                return null;
            }
            return QuickReplyRecommendGet;
        }
        return ManipulateAssistantMsg;
    }

    CMD(int i) {
        this.value = i;
    }
}
