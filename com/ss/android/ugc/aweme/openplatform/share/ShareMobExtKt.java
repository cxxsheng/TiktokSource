package com.ss.android.ugc.aweme.openplatform.share;

import X.C0LFF;
import X.C0LGG;
import X.C535900KtF;
import X.C544470LGw;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.common.SerializableMap;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS94S1200000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public final class ShareMobExtKt {
    public static final void LIZIZ(C0LFF shareData, String stage) {
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        Intrinsics.checkNotNullParameter(stage, "stage");
        ShareContext shareContextLJII = shareData.LJII();
        if (shareContextLJII != null) {
            ALambdaS94S1200000_12 aLambdaS94S1200000_12 = new ALambdaS94S1200000_12(shareData, shareContextLJII, stage, 32);
            final EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
            Intrinsics.checkNotNull(eventJsonBuilderNewBuilder);
            LIZ(shareContextLJII, eventJsonBuilderNewBuilder, null);
            aLambdaS94S1200000_12.invoke(eventJsonBuilderNewBuilder);
            ThreadPlus.submitRunnable(new Runnable() { // from class: X.07ub
                public CallbackRunnable _d_p;
                public final /* synthetic */ String a = "openplatform_share_param_use_monitor";

                @Override // java.lang.Runnable
                public final void run() {
                    TrackerAttributionWrapper.mobClickHelperOnEventV3(this.a, eventJsonBuilderNewBuilder.build(), "com.ss.android.ugc.aweme.openplatform.share.ShareMobExtKt", "com.ss.android.ugc.aweme.openplatform.share.ShareMobExtKt$mobShareContextEvent$1", "run", "()V", "0");
                }
            });
        }
    }

    public static final void LIZLLL(BaseShareContext baseShareContext, C0LGG c0lgg) {
        boolean z;
        String str;
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(baseShareContext, "<this>");
        String str5 = baseShareContext.mClientKey;
        String str6 = "";
        if (str5 == null) {
            str5 = "";
        }
        LIZJ(baseShareContext, "client_key", str5);
        String str7 = baseShareContext.mClientKey;
        if (str7 != null && str7.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str8 = ProfileManager.VERSION;
        if (z) {
            str = "0";
        } else {
            int shareMobType = baseShareContext.getShareMobType() & 61440;
            if (shareMobType != 12288) {
                if (shareMobType != 16384) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "4";
                }
            } else {
                str = "2";
            }
        }
        LIZJ(baseShareContext, "enter_method", str);
        LIZJ(baseShareContext, "terminal_page", String.valueOf(C544470LGw.LIZ(baseShareContext).ordinal()));
        String str9 = baseShareContext.mCallerSDKVersion;
        if (str9 == null) {
            str9 = "";
        }
        LIZJ(baseShareContext, "sdk_version", str9);
        if (!baseShareContext.coldBoot) {
            str8 = "0";
        }
        LIZJ(baseShareContext, "is_cold_start", str8);
        String str10 = baseShareContext.openShareLocalId;
        if (str10 == null) {
            str10 = "";
        }
        LIZJ(baseShareContext, "local_share_id", str10);
        int shareMobType2 = baseShareContext.getShareMobType() & 255;
        if (shareMobType2 == 5) {
            str2 = "dy_item";
        } else {
            str2 = "local_item";
        }
        LIZJ(baseShareContext, "video_type", str2);
        if (c0lgg != null) {
            String strLJIIIIZZ = c0lgg.LJIIIIZZ();
            if (strLJIIIIZZ != null) {
                str6 = strLJIIIIZZ;
            }
            LIZJ(baseShareContext, "video_id", str6);
        }
        long j = baseShareContext.sdkLaunchTime;
        long j2 = baseShareContext.shareLaunchTime;
        if (j != j2) {
            LIZJ(baseShareContext, "open_sdk_launch_duration", String.valueOf(j2 - j));
        }
        if (shareMobType2 != 1) {
            if (shareMobType2 != 2) {
                if (shareMobType2 != 3) {
                    if (shareMobType2 != 4) {
                        if (shareMobType2 != 5) {
                            str3 = "unknown";
                        } else {
                            str3 = "aweme";
                        }
                    } else {
                        str3 = "music";
                    }
                } else {
                    str3 = "mix";
                }
            } else {
                str3 = UGCMonitor.TYPE_VIDEO;
            }
        } else {
            str3 = "image";
        }
        LIZJ(baseShareContext, "media_content_type", str3);
        if ((baseShareContext.shareExtensionType & 15) == 1) {
            str4 = "to_daily";
        } else {
            str4 = "to_normal";
        }
        LIZJ(baseShareContext, "share_to_type", str4);
    }

    public static final void LIZJ(BaseShareContext baseShareContext, String key, String value) {
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(baseShareContext, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (baseShareContext.openMob == null) {
            baseShareContext.openMob = new SerializableMap();
        }
        SerializableMap serializableMap = baseShareContext.openMob;
        if (serializableMap != null && (map = serializableMap.getMap()) != null) {
            map.put(key, value);
        }
    }

    public static final void LIZ(BaseShareContext baseShareContext, EventJsonBuilder param, C0LGG c0lgg) {
        String strJoinToString$default;
        Map<String, String> map;
        String str = ProfileManager.VERSION;
        Intrinsics.checkNotNullParameter(baseShareContext, "<this>");
        Intrinsics.checkNotNullParameter(param, "param");
        LIZLLL(baseShareContext, c0lgg);
        try {
            String str2 = baseShareContext.mExtras;
            if (str2 != null && str2.length() > 0) {
                String strOptString = new JSONObject(baseShareContext.mExtras).optString("mob_extra_params");
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() > 0) {
                    JSONObject jSONObject = new JSONObject(strOptString);
                    Iterator<String> itKeys = jSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        param.addValuePair(next, jSONObject.optString(next));
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.sha.sha145", "commpar", "java/lang/Exception", ProfileManager.VERSION);
            C535900KtF.LIZJ(FunctoolsKt.LIZIZ(baseShareContext), "put mobExtra error", null);
        }
        if (!baseShareContext.isImageAlbum()) {
            str = "0";
        }
        param.addValuePair("is_atlas", str);
        ArrayList<String> hashTags = baseShareContext.getHashTags();
        String str3 = "";
        if (hashTags == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(hashTags, null, null, null, 0, null, null, 63, null)) == null) {
            strJoinToString$default = "";
        }
        param.addValuePair("hash_tags", strJoinToString$default);
        String str4 = baseShareContext.mAnchorInfo;
        if (str4 == null) {
            str4 = "";
        }
        param.addValuePair("anchor_id", str4);
        String str5 = baseShareContext.mMicroAppInfo;
        if (str5 != null) {
            str3 = str5;
        }
        param.addValuePair("micro_app", str3);
        SerializableMap serializableMap = baseShareContext.openMob;
        if (serializableMap != null && (map = serializableMap.getMap()) != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                param.addValuePair(entry.getKey(), entry.getValue());
            }
        }
    }
}
