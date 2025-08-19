package com.bytedance.ies.im.core.exp;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.im.core.abtest.DBThreadConfig;
import com.bytedance.im.core.abtest.DbThreadConfigs;

@ABKey("im_sdk_db_thread_opt_2")
/* loaded from: classes37.dex */
public final class IMSDKDBThreadExperiment {
    public static final IMSDKDBThreadExperiment INSTANCE = new IMSDKDBThreadExperiment();

    @Group(isDefault = true, value = "线上")
    public static final DbThreadConfigs DEFAULT = new DbThreadConfigs(new DBThreadConfig(false, false, -1, -1), new DBThreadConfig(false, false, -1, -1), new DBThreadConfig(false, true, 4, 4), new DBThreadConfig(false, true, 4, 4), new DBThreadConfig(false, true, 4, 4));

    public final DbThreadConfigs getDEFAULT() {
        return DEFAULT;
    }
}
