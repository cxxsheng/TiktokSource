package com.ss.android.ugc.aweme.awemeservice;

import X.C412050Fyy;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class RequestIdService implements IRequestIdService {
    public static volatile RequestIdService LIZIZ;
    public final Map<String, C412050Fyy> LIZ = new ConcurrentHashMap();

    public static RequestIdService LJFF() {
        if (LIZIZ == null) {
            synchronized (RequestIdService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new RequestIdService();
                }
            }
        }
        return LIZIZ;
    }

    public static IRequestIdService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRequestIdService.class, false);
        if (serviceFromMap != null) {
            return (IRequestIdService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService
    public final C412050Fyy LIZLLL(String str) {
        C412050Fyy c412050Fyy = (C412050Fyy) ((ConcurrentHashMap) this.LIZ).get(str);
        if (c412050Fyy == null) {
            return new C412050Fyy();
        }
        return c412050Fyy;
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService
    public final String LIZIZ(int i, Aweme aweme) {
        if (aweme == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aweme.getAid());
        sb.append(i);
        return LIZLLL(StringBuilderCache.release(sb)).LIZ;
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService
    public final JSONObject LIZ(int i, Aweme aweme) throws JSONException {
        String str;
        if (aweme == null) {
            return new JSONObject();
        }
        String str2 = aweme.getAid() + i;
        JSONObject jSONObject = new JSONObject();
        try {
            C412050Fyy c412050FyyLIZLLL = LIZLLL(str2);
            String str3 = c412050FyyLIZLLL.LIZ;
            if (!TextUtils.isEmpty(str3)) {
                jSONObject.put("request_id", str3);
            }
            Integer num = c412050FyyLIZLLL.LIZIZ;
            if (num != null) {
                jSONObject.put("order", num);
            }
            if (aweme.isImage()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            jSONObject.put("is_photo", str);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe5.req10", "greidandordjob", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    @Override // com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService
    public final void LIZJ(int i, String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            ((ConcurrentHashMap) this.LIZ).put(str, new C412050Fyy(str2, i));
        }
    }
}
