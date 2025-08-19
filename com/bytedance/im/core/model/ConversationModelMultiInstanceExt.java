package com.bytedance.im.core.model;

import android.text.TextUtils;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.ConversationModelMultiInstanceExt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;

/* loaded from: classes37.dex */
public class ConversationModelMultiInstanceExt extends MultiInstanceBaseObject implements IConversationModelMultiInstanceExt {
    public ConversationModelMultiInstanceExt(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    @Override // com.bytedance.im.core.model.IConversationModelMultiInstanceExt
    public final String W(long j) {
        return findConversationIdByUid(0, j);
    }

    @Override // com.bytedance.im.core.model.IConversationModelMultiInstanceExt
    public final long getUidFromConversationId(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        String[] strArrSplit = str.split(Constants.COLON_SEPARATOR);
        if (strArrSplit.length != 4) {
            return -1L;
        }
        long j = getCommonUtil().getLong(strArrSplit[2], -1L);
        long j2 = getCommonUtil().getLong(strArrSplit[3], -1L);
        if (j != -1 && j2 != -1) {
            long uid = getUid();
            if (getDebugConfigUtils().isDebug() && getSPUtils().r3() > 0) {
                uid = getSPUtils().r3();
            }
            if (uid == j) {
                return j2;
            }
            if (uid == j2) {
                return j;
            }
        }
        return -1L;
    }

    @Override // com.bytedance.im.core.model.IConversationModelMultiInstanceExt
    public final void LLIFFJFJJ(final String str, final Map<String, String> map) {
        executeWrite("updateLocalSync", DbType.CONV, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14jf
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                ConversationModelMultiInstanceExt conversationModelMultiInstanceExt = this.a;
                return Boolean.valueOf(conversationModelMultiInstanceExt.getIMConversationDaoDelegate().updateLocalExt(str, map));
            }
        });
    }

    @Override // com.bytedance.im.core.model.IConversationModelMultiInstanceExt
    public final String findConversationIdByUid(int i, long j) {
        StringBuilder sb = new StringBuilder();
        sb.append(Math.max(0, i));
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(IMEnum.ConversationType.SINGLE_CHAT);
        sb.append(Constants.COLON_SEPARATOR);
        long uid = getUid();
        if (getDebugConfigUtils().isDebug() && getSPUtils().r3() > 0) {
            uid = getSPUtils().r3();
        }
        if (uid < j) {
            sb.append(uid);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(j);
        } else {
            sb.append(j);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(uid);
        }
        return sb.toString();
    }
}
