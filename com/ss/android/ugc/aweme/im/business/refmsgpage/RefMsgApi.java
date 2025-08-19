package com.ss.android.ugc.aweme.im.business.refmsgpage;

import X.C1716850ufY;
import androidx.lifecycle.LiveData;
import com.bytedance.im.core.model.Attachment;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.ss.android.ugc.aweme.rips.ExposeApi;
import java.util.List;
import java.util.Map;

/* loaded from: classes29.dex */
public interface RefMsgApi extends ExposeApi {
    void clear(boolean z);

    List<Attachment> fillAttachment();

    Map<String, String> fillMsgLocalExt();

    ReferenceInfo generateRefMsgInfo(int... iArr);

    boolean hasRefMsg();

    void onMsgSend();

    void onReferenceMsg(Message message, String str);

    void onReferenceMsg(Message message, String str, Map<String, String> map, String str2);

    LiveData<C1716850ufY> refMsgEvent();

    void tryClearRefMsg();
}
