package com.bytedance.android.xr.fusion.feedshare;

import X.C1817500xHt;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class FeedShareDataItemModel {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final HashMap<String, String> LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public boolean LJII;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class XrEventShareFeedType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ XrEventShareFeedType[] $VALUES;
        public static final XrEventShareFeedType CHALLENGE_LIST;
        public static final XrEventShareFeedType FAVORITE;
        public static final XrEventShareFeedType LIVE;
        public static final XrEventShareFeedType MEDIA_LIST;
        public static final XrEventShareFeedType PUBLISH;
        public static final XrEventShareFeedType RECOMMEND;
        public static final XrEventShareFeedType SEARCH_LIST;
        public static final XrEventShareFeedType UNKNOWN;

        public static EnumEntries<XrEventShareFeedType> getEntries() {
            return $ENTRIES;
        }

        public static XrEventShareFeedType[] values() {
            return (XrEventShareFeedType[]) $VALUES.clone();
        }

        static {
            XrEventShareFeedType xrEventShareFeedType = new XrEventShareFeedType("UNKNOWN", 0);
            UNKNOWN = xrEventShareFeedType;
            XrEventShareFeedType xrEventShareFeedType2 = new XrEventShareFeedType("RECOMMEND", 1);
            RECOMMEND = xrEventShareFeedType2;
            XrEventShareFeedType xrEventShareFeedType3 = new XrEventShareFeedType("PUBLISH", 2);
            PUBLISH = xrEventShareFeedType3;
            XrEventShareFeedType xrEventShareFeedType4 = new XrEventShareFeedType("FAVORITE", 3);
            FAVORITE = xrEventShareFeedType4;
            XrEventShareFeedType xrEventShareFeedType5 = new XrEventShareFeedType("CHALLENGE_LIST", 4);
            CHALLENGE_LIST = xrEventShareFeedType5;
            XrEventShareFeedType xrEventShareFeedType6 = new XrEventShareFeedType("MEDIA_LIST", 5);
            MEDIA_LIST = xrEventShareFeedType6;
            XrEventShareFeedType xrEventShareFeedType7 = new XrEventShareFeedType("SEARCH_LIST", 6);
            SEARCH_LIST = xrEventShareFeedType7;
            XrEventShareFeedType xrEventShareFeedType8 = new XrEventShareFeedType("LIVE", 7);
            LIVE = xrEventShareFeedType8;
            XrEventShareFeedType[] xrEventShareFeedTypeArr = {xrEventShareFeedType, xrEventShareFeedType2, xrEventShareFeedType3, xrEventShareFeedType4, xrEventShareFeedType5, xrEventShareFeedType6, xrEventShareFeedType7, xrEventShareFeedType8};
            $VALUES = xrEventShareFeedTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(xrEventShareFeedTypeArr);
        }

        public static XrEventShareFeedType valueOf(String str) {
            return (XrEventShareFeedType) Enum.valueOf(XrEventShareFeedType.class, str);
        }

        public XrEventShareFeedType(String str, int i) {
        }
    }

    public final String LIZ() {
        HashMap<String, String> map = this.LIZLLL;
        if (map != null) {
            return map.get("feed_share_content_type");
        }
        return null;
    }

    public final void LIZIZ() {
        if (this.LJI > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LJI;
            String str = C1817500xHt.LIZ;
            String str2 = this.LIZ;
            Integer numValueOf = Integer.valueOf((int) jElapsedRealtime);
            String strLIZ = LIZ();
            JSONObject jSONObject = new JSONObject();
            if (str2 != null) {
                try {
                    jSONObject.put("room_id", str2);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xr", "lcopllivsha4pldue", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            if (numValueOf != null) {
                jSONObject.put("duration", numValueOf.intValue());
            }
            if (strLIZ != null) {
                jSONObject.put("content_type", strLIZ);
            }
            C1817500xHt.LJJIIZI("livesdk_co_play_landscape_duration", jSONObject);
            this.LJI = 0L;
        }
    }

    public final void LIZJ(boolean z) {
        if (z != this.LJII) {
            if (z) {
                this.LJI = SystemClock.elapsedRealtime();
            }
            if (this.LJII) {
                LIZIZ();
            }
        }
        this.LJII = z;
    }

    public FeedShareDataItemModel(String str, String str2, Integer num, HashMap<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = map;
    }
}
