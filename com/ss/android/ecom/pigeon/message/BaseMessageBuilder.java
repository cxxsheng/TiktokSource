package com.ss.android.ecom.pigeon.message;

import com.ss.android.ecom.pigeon.conv.model.IConversationModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyRefMsgInfo;
import com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class BaseMessageBuilder<CONV_TYPE extends IConversationModel, MSG_TYPE extends IMessageModel> {
    public final CONV_TYPE LIZ;
    public Integer LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public IMProxyRefMsgInfo LJ;
    public final Map<String, String> LJFF;
    public final Map<String, String> LJI;
    public final Map<String, String> LJII;

    public final BaseMessageBuilder<CONV_TYPE, MSG_TYPE> setRefMsgInfo(IMProxyRefMsgInfo iMProxyRefMsgInfo) {
        this.LJ = iMProxyRefMsgInfo;
        return this;
    }

    public final BaseMessageBuilder<CONV_TYPE, MSG_TYPE> setContent(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZLLL = content;
        return this;
    }

    public final BaseMessageBuilder<CONV_TYPE, MSG_TYPE> setPigeonMessageType(String pigeonMessageType) {
        Intrinsics.checkNotNullParameter(pigeonMessageType, "pigeonMessageType");
        this.LIZJ = pigeonMessageType;
        return this;
    }

    public final BaseMessageBuilder<CONV_TYPE, MSG_TYPE> setSenderRole(int i) {
        this.LIZIZ = Integer.valueOf(i);
        return this;
    }

    public BaseMessageBuilder(CONV_TYPE pigeonConversation) {
        Intrinsics.checkNotNullParameter(pigeonConversation, "pigeonConversation");
        this.LIZ = pigeonConversation;
        this.LIZJ = "";
        this.LIZLLL = "";
        this.LJFF = new LinkedHashMap();
        this.LJI = new LinkedHashMap();
        this.LJII = new LinkedHashMap();
    }

    public MSG_TYPE build(IMessageDataSource<CONV_TYPE, MSG_TYPE> msgDataSource) {
        Intrinsics.checkNotNullParameter(msgDataSource, "msgDataSource");
        MSG_TYPE msg_type = (MSG_TYPE) msgDataSource.LIZ();
        if (msg_type != null) {
            Integer num = this.LIZIZ;
            if (num != null) {
                msg_type.LIZIZ(num.intValue());
            }
            if (this.LIZJ.length() > 0) {
                msg_type.setPigeonMsgType(this.LIZJ);
            }
            if (this.LIZLLL.length() > 0) {
                msg_type.setContent(this.LIZLLL);
            }
            msg_type.LIZ(this.LJ);
            for (Map.Entry entry : ((LinkedHashMap) this.LJI).entrySet()) {
                msg_type.LJFF((String) entry.getKey(), (String) entry.getValue());
            }
            for (Map.Entry entry2 : ((LinkedHashMap) this.LJFF).entrySet()) {
                msg_type.setOriginExtValue((String) entry2.getKey(), (String) entry2.getValue());
            }
            for (Map.Entry entry3 : ((LinkedHashMap) this.LJII).entrySet()) {
                msg_type.setLocalExtValue((String) entry3.getKey(), (String) entry3.getValue());
            }
            return msg_type;
        }
        return null;
    }

    public final BaseMessageBuilder<CONV_TYPE, MSG_TYPE> addBizExtValue(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJI.put(key, value);
        return this;
    }

    public final BaseMessageBuilder<CONV_TYPE, MSG_TYPE> addLocalExtValue(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJII.put(key, value);
        return this;
    }

    public final BaseMessageBuilder<CONV_TYPE, MSG_TYPE> addOriginalExtValue(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LJFF.put(key, value);
        return this;
    }
}
