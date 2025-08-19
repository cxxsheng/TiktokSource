package com.bytedance.im.core.internal.db;

import com.bytedance.im.core.internal.db.IMBaseConversationDao;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes37.dex */
public final class IMNormalConversationDao extends IMBaseConversationDao {
    public IMNormalConversationDao(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
    }

    public final String x3(String str) {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("create table if not exists ");
        sb2.append("temp_fu");
        sb2.append(" (");
        sb.append(StringBuilderCache.release(sb2));
        for (IMBaseConversationDao.DBReBuildConversationColumn dBReBuildConversationColumn : IMBaseConversationDao.DBReBuildConversationColumn.values()) {
            sb.append(dBReBuildConversationColumn.key);
            sb.append(" ");
            sb.append(dBReBuildConversationColumn.type);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        String string = sb.toString();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(string.substring(0, string.length() - 1));
        sb3.append(");");
        String strRelease = StringBuilderCache.release(sb3);
        getSPUtils().setAllowPagination();
        return strRelease;
    }
}
