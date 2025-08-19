package com.minigame.merge.miniapp.subscribe.util;

import X.C0HV1;
import X.C0J9U;
import X.C0JJ3;
import X.C0JM1;
import X.C0JRY;
import X.C477550IhK;
import X.C492210JBw;
import android.app.Application;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import java.util.TimeZone;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class SubscribeMsgShowRecordUtil extends ContextService<BdpAppContext> {
    public volatile String a;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public void updateUser() {
        this.a = "";
        getUserIdentifier();
    }

    public String getUserIdentifier() {
        String str;
        if (TextUtils.isEmpty(this.a)) {
            synchronized (SubscribeMsgShowRecordUtil.class) {
                if (TextUtils.isEmpty(this.a)) {
                    C0JJ3 hostClientUserInfo = ((UserInfoManager) getAppContext().getService(UserInfoManager.class)).getHostClientUserInfo();
                    if (hostClientUserInfo != null && !TextUtils.isEmpty(hostClientUserInfo.LJI)) {
                        str = hostClientUserInfo.LJI;
                    } else {
                        str = "AnonymousUser";
                    }
                    this.a = C0HV1.LIZIZ(str);
                }
            }
        }
        return this.a;
    }

    public SubscribeMsgShowRecordUtil(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
    }

    public void recordTemplateMsgAuthShow(final String str) {
        C0J9U.LJFF(new Runnable() { // from class: X.0JM2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                C0JM1 templateMsgAuthShowRecord = this.b.getTemplateMsgAuthShowRecord(str);
                if (templateMsgAuthShowRecord == null) {
                    templateMsgAuthShowRecord = new C0JM1(this.b, str);
                }
                templateMsgAuthShowRecord.LIZJ++;
                templateMsgAuthShowRecord.LIZLLL = System.currentTimeMillis();
                templateMsgAuthShowRecord.LJFF++;
                templateMsgAuthShowRecord.LJI = System.currentTimeMillis();
                templateMsgAuthShowRecord.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("record TemplateMsgInfo = ");
                sb.append(templateMsgAuthShowRecord.toString());
                AppBrandLogger.d("SubscribeMsgShowRecordUtil", StringBuilderCache.release(sb));
            }
        }, ThreadPools.defaults(), true);
    }

    public static SharedPreferences getSharedPreference(String str) {
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mgl_subscribe_message_");
        sb.append(str);
        return C0JRY.LIZIZ(hostApplication, StringBuilderCache.release(sb));
    }

    public C0JM1 getTemplateMsgAuthShowRecord(String str) {
        String appId = getAppContext().getAppInfo().getAppId();
        String userIdentifier = getUserIdentifier();
        String string = getSharedPreference(appId).getString("auth_show_record", "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("authShowRecord = ");
        sb.append(string);
        AppBrandLogger.d("SubscribeMsgShowRecordUtil", StringBuilderCache.release(sb));
        JSONObject jSONObjectOptJSONObject = new C477550IhK(string).LIZ().optJSONObject(userIdentifier);
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        int iOptInt = jSONObjectOptJSONObject.optInt("lastShowTotalCount");
        long jOptLong = jSONObjectOptJSONObject.optLong("lastShowTime");
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject2 == null) {
            return new C0JM1(appId, userIdentifier, iOptInt, jOptLong, str, 0, System.currentTimeMillis());
        }
        return new C0JM1(appId, userIdentifier, iOptInt, jOptLong, str, jSONObjectOptJSONObject2.optInt("lastTplShowCount"), jSONObjectOptJSONObject2.optLong("lastTplShowTime"));
    }

    public static boolean LIZIZ(int i, long j, long j2) {
        boolean zLIZ;
        if (i != 86400000) {
            if (i != 604800000) {
                zLIZ = LIZ(i, 0, j, j2);
            } else {
                zLIZ = LIZ(i, 363600000, j, j2);
            }
        } else {
            zLIZ = LIZ(i, 18000000, j, j2);
        }
        return !zLIZ;
    }

    public boolean hasReachLimitCount(String str, C492210JBw c492210JBw, C492210JBw c492210JBw2) {
        if (c492210JBw == null || c492210JBw2 == null) {
            return true;
        }
        C0JM1 templateMsgAuthShowRecord = getTemplateMsgAuthShowRecord(str);
        if (templateMsgAuthShowRecord == null) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i = templateMsgAuthShowRecord.LIZJ;
        long j = templateMsgAuthShowRecord.LIZLLL;
        if (jCurrentTimeMillis < j) {
            templateMsgAuthShowRecord.LIZLLL = System.currentTimeMillis();
            templateMsgAuthShowRecord.LIZ();
            AppBrandLogger.d("SubscribeMsgShowRecordUtil", "lastShowTime is ahead of currentTime");
            return true;
        }
        boolean zLIZIZ = LIZIZ(c492210JBw.LIZIZ * 1000, j, jCurrentTimeMillis);
        if (!zLIZIZ) {
            if (i >= c492210JBw.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reach total limit, lastTotalCount = ");
                sb.append(i);
                sb.append(",  limit total count = ");
                sb.append(c492210JBw.LIZ);
                AppBrandLogger.d("SubscribeMsgShowRecordUtil", StringBuilderCache.release(sb));
                return true;
            }
        } else {
            templateMsgAuthShowRecord.LIZJ = 0;
        }
        long j2 = templateMsgAuthShowRecord.LJI;
        int i2 = templateMsgAuthShowRecord.LJFF;
        if (jCurrentTimeMillis < j2) {
            templateMsgAuthShowRecord.LJI = System.currentTimeMillis();
            templateMsgAuthShowRecord.LIZ();
            AppBrandLogger.d("SubscribeMsgShowRecordUtil", "lastTplShowTime is ahead of currentTime");
            return true;
        }
        boolean zLIZIZ2 = LIZIZ(c492210JBw2.LIZIZ * 1000, j2, jCurrentTimeMillis);
        if (!zLIZIZ2) {
            if (i2 >= c492210JBw2.LIZ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("reach template msg limit, lastTplShowCount = ");
                sb2.append(i2);
                sb2.append(", limit count = ");
                sb2.append(c492210JBw2.LIZ);
                AppBrandLogger.d("SubscribeMsgShowRecordUtil", StringBuilderCache.release(sb2));
                return true;
            }
        } else {
            templateMsgAuthShowRecord.LJFF = 0;
        }
        if (zLIZIZ || zLIZIZ2) {
            templateMsgAuthShowRecord.LIZ();
        }
        return false;
    }

    public static boolean LIZ(int i, int i2, long j, long j2) {
        long j3 = i2;
        long j4 = i;
        if (((j + TimeZone.getDefault().getRawOffset()) - j3) / j4 == ((j2 + TimeZone.getDefault().getRawOffset()) - j3) / j4) {
            return true;
        }
        return false;
    }
}
