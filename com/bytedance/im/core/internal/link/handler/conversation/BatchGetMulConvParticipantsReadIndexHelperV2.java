package com.bytedance.im.core.internal.link.handler.conversation;

import android.text.TextUtils;
import android.util.LongSparseArray;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.utils.ThreadUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.MessageReadStatusModel;
import com.bytedance.im.core.model.P2PReadConversationInfo;
import com.bytedance.im.core.model.P2PReadNotifyContent;
import com.bytedance.im.core.model.ParticipantIndexInfo;
import com.bytedance.im.core.model.read.NeedUpdateReadStateItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* loaded from: classes37.dex */
public class BatchGetMulConvParticipantsReadIndexHelperV2 extends MultiInstanceBaseObject {
    public BatchGetMulConvParticipantsReadIndexHelperV2(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    public final <T> void g3(final ITaskCallback<T> iTaskCallback, final T t2) {
        if (ThreadUtils.LIZIZ()) {
            iTaskCallback.LLIIJI(t2);
        } else {
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14jH
                @Override // java.lang.Runnable
                public final void run() {
                    iTaskCallback.LLIIJI(t2);
                }
            });
        }
    }

    public final void h3(String str, Map<String, P2PReadConversationInfo> map, Map<Message, Pair<List<Long>, List<Long>>> map2, LongSparseArray<MessageReadStatusModel> longSparseArray, LongSparseArray<P2PReadConversationInfo> longSparseArray2) {
        P2PReadNotifyContent p2PReadNotifyContent;
        P2PReadConversationInfo p2PReadConversationInfo = (P2PReadConversationInfo) ((HashMap) map).get(str);
        if (p2PReadConversationInfo != null && p2PReadConversationInfo.LIZJ != null && !TextUtils.isEmpty(p2PReadConversationInfo.LIZ) && p2PReadConversationInfo.LIZIZ != null && p2PReadConversationInfo.LJ != null) {
            Message lastSendMsg = getIMMsgDaoDelegate().getLastSendMsg(p2PReadConversationInfo.LIZ, p2PReadConversationInfo.LIZIZ.longValue());
            p2PReadConversationInfo.LJFF = lastSendMsg;
            if (lastSendMsg == null) {
                return;
            }
            Map<Long, ParticipantIndexInfo> mapLoadIndexInfoToMap = getIMConversationMemberReadDaoDelegate().loadIndexInfoToMap(p2PReadConversationInfo.LIZ, new HashMap());
            if (mapLoadIndexInfoToMap == null) {
                return;
            }
            NeedUpdateReadStateItem needUpdateReadStateItem = new NeedUpdateReadStateItem();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Map.Entry<Long, ParticipantIndexInfo> entry : mapLoadIndexInfoToMap.entrySet()) {
                if (entry != null) {
                    Long key = entry.getKey();
                    ParticipantIndexInfo value = entry.getValue();
                    if (key != null && value != null) {
                        if (p2PReadConversationInfo.LJ.containsKey(key) && (p2PReadNotifyContent = p2PReadConversationInfo.LJ.get(key)) != null) {
                            long readIndex = value.getReadIndex();
                            long j = p2PReadNotifyContent.p2pSenderReadIndex;
                            if (readIndex < j) {
                                value.setReadIndex(j);
                                value.setReadOrder(getIMMsgDaoDelegate().getOrderIndex(str, p2PReadNotifyContent.p2pSenderReadIndex));
                                needUpdateReadStateItem.getNeedUpdateSet().add(key);
                            }
                        }
                        if (key.longValue() != getUid() && Math.abs(value.getMinIndex()) <= lastSendMsg.getIndex()) {
                            arrayList2.add(key);
                            if (((BatchGetMultiConversationParticipantsReadIndexHelper) getInstance(BatchGetMultiConversationParticipantsReadIndexHelper.class)).k3(lastSendMsg, Long.valueOf(value.getReadIndex()), key)) {
                                arrayList.add(key);
                            }
                        }
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                ((HashMap) map2).put(lastSendMsg, new Pair(arrayList, arrayList2));
            }
            longSparseArray.put(lastSendMsg.getMsgId(), new MessageReadStatusModel(arrayList, arrayList2, str, lastSendMsg.getMsgId(), lastSendMsg.getSender()));
            longSparseArray2.put(lastSendMsg.getMsgId(), p2PReadConversationInfo);
            getIMConversationMemberReadDaoDelegate().insertOrUpdateMemberRead(str, mapLoadIndexInfoToMap, needUpdateReadStateItem);
        }
    }
}
