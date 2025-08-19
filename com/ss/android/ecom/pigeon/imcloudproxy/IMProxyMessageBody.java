package com.ss.android.ecom.pigeon.imcloudproxy;

import java.util.Map;

/* loaded from: classes19.dex */
public interface IMProxyMessageBody {
    String conversation_id();

    Long conversation_short_id();

    Integer conversation_type();

    Map<String, String> ext();

    Integer message_type();

    Long sender();

    Long server_message_id();

    Integer status();

    Long sub_conversation_short_id();
}
