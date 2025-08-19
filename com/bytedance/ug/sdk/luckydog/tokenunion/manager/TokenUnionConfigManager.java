package com.bytedance.ug.sdk.luckydog.tokenunion.manager;

import X.C461250Hw8;
import X.C461420HwP;
import X.C461510HwY;
import X.C461540Hwb;
import X.C461550Hwc;
import X.C461590Hwg;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.tokenunion.api.ITagHeaderDepend;
import com.bytedance.ug.sdk.luckydog.tokenunion.api.ITokenInitListener;
import com.bytedance.ug.sdk.luckydog.tokenunion.api.ITokenUnionDepend;
import com.bytedance.ug.sdk.luckydog.tokenunion.model.TokenUnionConfig;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class TokenUnionConfigManager {
    public ITokenUnionDepend LIZ;
    public ITagHeaderDepend LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public volatile String LJII;
    public volatile String LJIIIZ;
    public volatile Set<String> LJI = new HashSet();
    public volatile Set<String> LJIIIIZZ = new HashSet();
    public TokenUnionConfig.ACT_COMMON_PARSE_TYPE LJIIJ = TokenUnionConfig.ACT_COMMON_PARSE_TYPE.DEFAULT;

    public static TokenUnionConfigManager getInstance() {
        return C461550Hwc.LIZ;
    }

    public static void LIZLLL() {
        C461420HwP c461420HwP = C461540Hwb.LIZ;
        c461420HwP.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleCommonPramsFirstSuccess() on call; mIsFinishParams = ");
        sb.append(c461420HwP.LIZJ);
        C461510HwY.LIZIZ("TokenUnionStatusManager", StringBuilderCache.release(sb));
        if (!c461420HwP.LIZJ) {
            c461420HwP.LIZJ = true;
            Iterator<ITokenInitListener> it = c461420HwP.LJ.iterator();
            while (it.hasNext()) {
                ITokenInitListener next = it.next();
                if (next != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("handleTokenSuccess() onTokenSuccess回调 listener.name = ");
                    sb2.append(next.getClass().getName());
                    C461510HwY.LIZIZ("TokenUnionStatusManager", StringBuilderCache.release(sb2));
                    next.onCommonPramsFirstSuccess();
                }
            }
        }
    }

    public static void LJI() {
        C461420HwP c461420HwP = C461540Hwb.LIZ;
        c461420HwP.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleUpdateCommonPrams() on call; mIsUpdateParams = ");
        sb.append(c461420HwP.LIZLLL);
        C461510HwY.LIZIZ("TokenUnionStatusManager", StringBuilderCache.release(sb));
        c461420HwP.LIZLLL = true;
        Iterator<ITokenInitListener> it = c461420HwP.LJ.iterator();
        while (it.hasNext()) {
            ITokenInitListener next = it.next();
            if (next != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("handleUpdateCommonPrams() onUpdateCommonPrams回调 listener.name = ");
                sb2.append(next.getClass().getName());
                C461510HwY.LIZIZ("TokenUnionStatusManager", StringBuilderCache.release(sb2));
                next.onUpdateCommonPrams();
            }
        }
    }

    public final void LIZIZ(Runnable runnable) {
        ITokenUnionDepend iTokenUnionDepend = this.LIZ;
        if (iTokenUnionDepend != null) {
            iTokenUnionDepend.execute(runnable);
        }
    }

    public Pair<String, String> getRequestTagHeader(boolean z) {
        ITagHeaderDepend iTagHeaderDepend = this.LIZIZ;
        if (iTagHeaderDepend != null) {
            return iTagHeaderDepend.getRequestTagHeader(z);
        }
        return null;
    }

    public final synchronized void LJIIIIZZ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        LJII(C461250Hw8.LIZIZ(jSONObject, true));
        LJIIIZ(C461250Hw8.LIZIZ(jSONObject, false));
    }

    public static Set LIZJ(String str) {
        JSONArray jSONArray;
        HashSet hashSet = new HashSet();
        if (TextUtils.isEmpty(str)) {
            return hashSet;
        }
        try {
            jSONArray = new JSONArray(str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.tokenunion.man.TokenUnionConfigManager", "extractPathPreFixData", "org/json/JSONException", ProfileManager.VERSION);
            C461510HwY.LIZIZ("TokenUnionConfigManager", e.getLocalizedMessage());
        }
        if (jSONArray.length() <= 0) {
            return hashSet;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            String string = jSONArray.get(i).toString();
            if (!TextUtils.isEmpty(string)) {
                hashSet.add(string);
            }
        }
        return hashSet;
    }

    public static void LJFF(boolean z) {
        C461420HwP c461420HwP = C461540Hwb.LIZ;
        synchronized (c461420HwP) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleTokenSuccess() on call; mIsFinishToken = ");
            sb.append(c461420HwP.LIZ);
            sb.append(" isFirst = ");
            sb.append(z);
            C461510HwY.LIZIZ("TokenUnionStatusManager", StringBuilderCache.release(sb));
            if (c461420HwP.LIZ) {
                return;
            }
            c461420HwP.LIZ = true;
            c461420HwP.LIZIZ = z;
            Iterator<ITokenInitListener> it = c461420HwP.LJ.iterator();
            while (it.hasNext()) {
                ITokenInitListener next = it.next();
                if (next != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("handleTokenSuccess() onTokenSuccess回调 listener.name = ");
                    sb2.append(next.getClass().getName());
                    C461510HwY.LIZIZ("TokenUnionStatusManager", StringBuilderCache.release(sb2));
                    next.onTokenSuccess(z);
                }
            }
        }
    }

    public final void LIZ(JSONObject jSONObject) {
        this.LJIIIZ = C461590Hwg.LIZ().LIZIZ("block_path_prefix_list");
        String strLIZIZ = C461250Hw8.LIZIZ(jSONObject, true);
        if (!TextUtils.isEmpty(strLIZIZ) && !strLIZIZ.equals(this.LJIIIZ)) {
            C461510HwY.LIZIZ("TokenUnionConfigManager", "init() 处理block pendingAppSetting取到数据，覆盖sp，update");
            this.LJIIIZ = strLIZIZ;
            C461590Hwg.LIZ().LIZJ("block_path_prefix_list", this.LJIIIZ);
        }
        this.LJIIIIZZ = LIZJ(this.LJIIIZ);
        this.LJII = C461590Hwg.LIZ().LIZIZ("path_prefix_list");
        String strLIZIZ2 = C461250Hw8.LIZIZ(jSONObject, false);
        if (!TextUtils.isEmpty(strLIZIZ2) && !strLIZIZ2.equals(this.LJII)) {
            C461510HwY.LIZIZ("TokenUnionConfigManager", "init() 处理白名单 pendingAppSetting取到数据，覆盖sp，update");
            this.LJII = strLIZIZ2;
            C461590Hwg.LIZ().LIZJ("path_prefix_list", this.LJII);
        }
        this.LJI = LIZJ(this.LJII);
    }

    public final synchronized void LJII(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.equals(this.LJIIIZ)) {
            C461510HwY.LIZIZ("TokenUnionConfigManager", "tryUpdateBlockPathPrefix() 数据没有发生变化，return");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryUpdateBlockPathPrefix() 数据发生变化，进行更新; newStr = ");
        sb.append(str);
        C461510HwY.LIZIZ("TokenUnionConfigManager", StringBuilderCache.release(sb));
        this.LJIIIZ = str;
        C461590Hwg.LIZ().LIZJ("block_path_prefix_list", this.LJIIIZ);
        this.LJIIIIZZ = LIZJ(this.LJIIIZ);
    }

    public final synchronized void LJIIIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.equals(this.LJII)) {
            C461510HwY.LIZIZ("TokenUnionConfigManager", "tryUpdatePathPrefix() 数据没有发生变化，return");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryUpdatePathPrefix() 数据发生变化，进行更新; newStr = ");
        sb.append(str);
        C461510HwY.LIZIZ("TokenUnionConfigManager", StringBuilderCache.release(sb));
        this.LJII = str;
        C461590Hwg.LIZ().LIZJ("path_prefix_list", this.LJII);
        this.LJI = LIZJ(this.LJII);
    }

    public void onAppLogEvent(String str, JSONObject jSONObject) {
        ITokenUnionDepend iTokenUnionDepend = this.LIZ;
        if (iTokenUnionDepend != null) {
            iTokenUnionDepend.onAppLogEvent(str, jSONObject);
        }
    }

    public final void LJ(int i, String str, String str2) {
        ITokenUnionDepend iTokenUnionDepend = this.LIZ;
        if (iTokenUnionDepend != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Alog_");
            sb.append(str);
            StringBuilderCache.release(sb);
            iTokenUnionDepend.LIZ(str2);
        }
    }
}
