package com.ss.android.ugc.aweme.feed.model.utils;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.exp.ExtraInfoJsonCacheExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class ExtraInfoUtil {
    public final boolean cacheType;
    public ExtraInfoHolder[] extraInfoJsonArray;
    public int index;
    public final boolean isOpt;
    public final int maxCount;

    public static class SingletonHolder {
        public static final ExtraInfoUtil INSTANCE = new ExtraInfoUtil();
    }

    public static ExtraInfoUtil LIZIZ() {
        return SingletonHolder.INSTANCE;
    }

    public ExtraInfoUtil() {
        boolean z;
        Lazy lazy = ExtraInfoJsonCacheExp.LIZ;
        int iIntValue = ((Number) ExtraInfoJsonCacheExp.LIZ.getValue()).intValue();
        if (iIntValue != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isOpt = z;
        int iAbs = Math.abs(iIntValue);
        this.maxCount = iAbs;
        this.cacheType = iIntValue > 0;
        this.extraInfoJsonArray = new ExtraInfoHolder[iAbs];
        for (int i = 0; i < this.maxCount; i++) {
            this.extraInfoJsonArray[i] = new ExtraInfoHolder();
        }
    }

    public class ExtraInfoHolder {
        public volatile ExtraInfoWrapper wrapper;

        public ExtraInfoHolder() {
        }
    }

    public final JSONObject LIZ(Aweme aweme) {
        if (this.isOpt) {
            if (aweme.getAid() != null && aweme.extraInfo != null) {
                int iCharAt = this.index;
                int i = 0;
                if (this.cacheType) {
                    int i2 = this.maxCount;
                    while (true) {
                        i2--;
                        if (i2 < 0) {
                            break;
                        }
                        ExtraInfoWrapper extraInfoWrapper = this.extraInfoJsonArray[iCharAt].wrapper;
                        if (extraInfoWrapper != null && aweme.getAid() == extraInfoWrapper.aid) {
                            String str = aweme.extraInfo;
                            if (str == extraInfoWrapper.extraInfo) {
                                return extraInfoWrapper.extraInfoJson;
                            }
                            JSONObject jSONObjectLIZJ = LIZJ(str, false);
                            extraInfoWrapper.extraInfoJson = jSONObjectLIZJ;
                            extraInfoWrapper.extraInfo = str;
                            return jSONObjectLIZJ;
                        }
                        iCharAt--;
                        if (iCharAt < 0) {
                            iCharAt = this.maxCount - 1;
                        }
                    }
                } else {
                    String aid = aweme.getAid();
                    if (aid.length() > 0) {
                        iCharAt = aid.charAt(aid.length() - 1) % this.maxCount;
                    }
                    ExtraInfoWrapper extraInfoWrapper2 = this.extraInfoJsonArray[iCharAt].wrapper;
                    if (extraInfoWrapper2 != null && aid == extraInfoWrapper2.aid) {
                        String str2 = aweme.extraInfo;
                        if (str2 == extraInfoWrapper2.extraInfo) {
                            return extraInfoWrapper2.extraInfoJson;
                        }
                        JSONObject jSONObjectLIZJ2 = LIZJ(str2, false);
                        extraInfoWrapper2.extraInfoJson = jSONObjectLIZJ2;
                        extraInfoWrapper2.extraInfo = str2;
                        return jSONObjectLIZJ2;
                    }
                }
                ExtraInfoWrapper extraInfoWrapper3 = new ExtraInfoWrapper(aweme);
                int iCharAt2 = this.index;
                if (this.cacheType) {
                    int i3 = iCharAt2 + 1;
                    if (i3 < this.maxCount) {
                        i = i3;
                    }
                    this.index = i;
                    iCharAt2 = i;
                } else if (extraInfoWrapper3.aid.length() > 0) {
                    iCharAt2 = extraInfoWrapper3.aid.charAt(r1.length() - 1) % this.maxCount;
                }
                this.extraInfoJsonArray[iCharAt2].wrapper = extraInfoWrapper3;
                return extraInfoWrapper3.extraInfoJson;
            }
            LIZJ(aweme.extraInfo, true);
            return null;
        }
        return LIZJ(aweme.extraInfo, true);
    }

    public class ExtraInfoWrapper {
        public final String aid;
        public String extraInfo;
        public JSONObject extraInfoJson;

        public ExtraInfoWrapper(Aweme aweme) {
            this.aid = aweme.getAid();
            String str = aweme.extraInfo;
            this.extraInfo = str;
            ExtraInfoUtil.this.getClass();
            this.extraInfoJson = ExtraInfoUtil.LIZJ(str, false);
        }
    }

    public static JSONObject LIZJ(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            if (z) {
                return new JSONObject(str);
            }
            return new UnmodifiableJSONObject(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.ut.ext25", "gjobornu", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
