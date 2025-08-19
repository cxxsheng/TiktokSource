package com.bytedance.im.core.model;

import com.bytedance.im.core.proto.MessageBody;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes37.dex */
public interface IAspectWrapper {

    public static abstract class FilterMsgParam {

        public static final class Builder {
            public Conversation LIZ;
            public Message LIZIZ;
            public Map<String, String> LIZJ = new LinkedHashMap();
            public String LIZLLL = "";
        }
    }

    void I1(Message message, Map map);

    void J0(List<IMessageFilter> list, Message message, Collection<Message> collection, String str);

    void K0(IAspectWrapper$FilterMsgParam$Builder$build$1 iAspectWrapper$FilterMsgParam$Builder$build$1);

    boolean LJJLIIIJJI(Conversation conversation, String str);

    int LLLLLLL(Message message, MessageBody messageBody, String str);

    void LLLLLLLLLL(Conversation conversation, String str);

    void LLLZIIL(Message message, String str);

    MessageBody b0(MessageBody messageBody, int i, String str);

    void e(MessageBody messageBody, String str);

    boolean f2(Message message, String str);

    long l(Conversation conversation, String str);

    boolean w2(Message message, String str);

    String z0(String str);
}
