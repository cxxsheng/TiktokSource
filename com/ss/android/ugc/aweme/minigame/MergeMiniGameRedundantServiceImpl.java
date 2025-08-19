package com.ss.android.ugc.aweme.minigame;

import X.AbstractC1566370qkq;
import X.C1554370qRU;
import X.C1554510qRi;
import X.C1558360qXv;
import X.C16X7;
import X.C16YH;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.live_ad.miniapp_api.model.ReviewStatus;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameRedundantService;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdSdkService;
import com.ss.android.ugc.aweme.rewarded_ad.model.AdInfo;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class MergeMiniGameRedundantServiceImpl implements IMergeMiniGameRedundantService {
    public static volatile MergeMiniGameRedundantServiceImpl LIZ;

    public static MergeMiniGameRedundantServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (MergeMiniGameRedundantServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MergeMiniGameRedundantServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameRedundantService
    public final void closeAnchorBaseActivity() {
        EventBusWrapper.post(new C16X7());
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameRedundantService
    public final void startAdsAppActivity(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        C1558360qXv.LIZIZ(context, url, null);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameRedundantService
    public final boolean openAdLynxLandingPage(Context context, Object obj) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (obj instanceof AdInfo) {
            return RewardedAdSdkService.LIZ().openAdLynxPage(context, (AdInfo) obj);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameRedundantService
    public final void addMiniAppAnchorEvent(String str, String str2) throws JSONException {
        JSONObject jSONObject;
        if (str != null && str2 != null) {
            JSONObject jSONObject2 = new JSONObject(str);
            final String strOptString = jSONObject2.optString("appId");
            final String strOptString2 = jSONObject2.optString(MiPushMessage.KEY_TITLE);
            final String strOptString3 = jSONObject2.optString("appName");
            final String strOptString4 = jSONObject2.optString("appIcon");
            boolean zOptBoolean = jSONObject2.optBoolean("can_mount_anchor", false);
            try {
                jSONObject = new JSONObject(jSONObject2.optString(MiPushMessage.KEY_EXTRA));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.mer2", "amiappance", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("anchor");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            jSONObjectOptJSONObject.putOpt("show", Boolean.valueOf(zOptBoolean));
            jSONObject.putOpt("anchor", jSONObjectOptJSONObject);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("appId", strOptString);
            jSONObject3.put("appTitle", strOptString2);
            jSONObject3.put(MiPushMessage.KEY_DESC, jSONObject2.optString("desc"));
            jSONObject3.put("appUrl", jSONObject2.optString("query"));
            jSONObject3.put(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            jSONObject3.put("cardImage", jSONObject2.optString("imageUrl"));
            jSONObject3.put("schema", jSONObject2.optString("schema"));
            jSONObject3.put("snapShotUrl", jSONObject2.optString("snapshotUrl"));
            jSONObject3.put("appName", strOptString3);
            jSONObject3.put("appIcon", strOptString4);
            String strOptString5 = jSONObject2.optString("anchorExtra");
            if (!Intrinsics.areEqual(strOptString5, MicroConstants.Scene.PUBLISH_ANCHOR_POINT) && !Intrinsics.areEqual(strOptString5, MicroConstants.Scene.PUBLISH_PAGE)) {
                if (Intrinsics.areEqual(strOptString5, MicroConstants.Scene.LIVE_ANCHOR_POINT)) {
                    int iHashCode = str2.hashCode();
                    if (iHashCode != -1881281404) {
                        if (iHashCode != 64641) {
                            final int type = AnchorBusinessType.MICRO_GAME.getTYPE();
                            final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                            new Object(type, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, strOptString2, strOptString3, strOptString4, strOptString) { // from class: X.0FfP
                                public final int LIZ;
                                public final String LIZIZ;
                                public final String LIZJ;
                                public final String LIZLLL;
                                public final String LJ;
                                public final String LJFF;

                                public final boolean equals(Object obj) {
                                    if (this == obj) {
                                        return true;
                                    }
                                    if (!(obj instanceof C399920FfP)) {
                                        return false;
                                    }
                                    C399920FfP c399920FfP = (C399920FfP) obj;
                                    return this.LIZ == c399920FfP.LIZ && Intrinsics.areEqual(this.LIZIZ, c399920FfP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c399920FfP.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c399920FfP.LIZLLL) && Intrinsics.areEqual(this.LJ, c399920FfP.LJ) && Intrinsics.areEqual(this.LJFF, c399920FfP.LJFF);
                                }

                                public final int hashCode() {
                                    int i = this.LIZ * 31;
                                    String str3 = this.LIZIZ;
                                    int iHashCode2 = (i + (str3 == null ? 0 : str3.hashCode())) * 31;
                                    String str4 = this.LIZJ;
                                    int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
                                    String str5 = this.LIZLLL;
                                    int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
                                    String str6 = this.LJ;
                                    int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
                                    String str7 = this.LJFF;
                                    return iHashCode5 + (str7 != null ? str7.hashCode() : 0);
                                }

                                public final String toString() {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("AnchorLiveData(type=");
                                    sb.append(this.LIZ);
                                    sb.append(", anchorJsonStr=");
                                    sb.append(this.LIZIZ);
                                    sb.append(", title=");
                                    sb.append(this.LIZJ);
                                    sb.append(", name=");
                                    sb.append(this.LIZLLL);
                                    sb.append(", icon=");
                                    sb.append(this.LJ);
                                    sb.append(", id=");
                                    sb.append(this.LJFF);
                                    sb.append(')');
                                    return StringBuilderCache.release(sb);
                                }

                                {
                                    this.LIZ = type;
                                    this.LIZIZ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                                    this.LIZJ = strOptString2;
                                    this.LIZLLL = strOptString3;
                                    this.LJ = strOptString4;
                                    this.LJFF = strOptString;
                                    C399930FfQ c399930FfQ = ReviewStatus.Companion;
                                    JSONObject jSONObject4 = new JSONObject(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                    jSONObject4.optString("snapShotUrl");
                                    jSONObject4.optString("schema");
                                    jSONObject4.optString(MiPushMessage.KEY_EXTRA);
                                }
                            };
                            EventBusWrapper.post(new Object() { // from class: X.19EE
                            });
                        } else {
                            final int type2 = AnchorBusinessType.MICRO_GAME.getTYPE();
                            final String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                            new Object(type2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, strOptString2, strOptString3, strOptString4, strOptString) { // from class: X.0FfP
                                public final int LIZ;
                                public final String LIZIZ;
                                public final String LIZJ;
                                public final String LIZLLL;
                                public final String LJ;
                                public final String LJFF;

                                public final boolean equals(Object obj) {
                                    if (this == obj) {
                                        return true;
                                    }
                                    if (!(obj instanceof C399920FfP)) {
                                        return false;
                                    }
                                    C399920FfP c399920FfP = (C399920FfP) obj;
                                    return this.LIZ == c399920FfP.LIZ && Intrinsics.areEqual(this.LIZIZ, c399920FfP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c399920FfP.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c399920FfP.LIZLLL) && Intrinsics.areEqual(this.LJ, c399920FfP.LJ) && Intrinsics.areEqual(this.LJFF, c399920FfP.LJFF);
                                }

                                public final int hashCode() {
                                    int i = this.LIZ * 31;
                                    String str3 = this.LIZIZ;
                                    int iHashCode2 = (i + (str3 == null ? 0 : str3.hashCode())) * 31;
                                    String str4 = this.LIZJ;
                                    int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
                                    String str5 = this.LIZLLL;
                                    int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
                                    String str6 = this.LJ;
                                    int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
                                    String str7 = this.LJFF;
                                    return iHashCode5 + (str7 != null ? str7.hashCode() : 0);
                                }

                                public final String toString() {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("AnchorLiveData(type=");
                                    sb.append(this.LIZ);
                                    sb.append(", anchorJsonStr=");
                                    sb.append(this.LIZIZ);
                                    sb.append(", title=");
                                    sb.append(this.LIZJ);
                                    sb.append(", name=");
                                    sb.append(this.LIZLLL);
                                    sb.append(", icon=");
                                    sb.append(this.LJ);
                                    sb.append(", id=");
                                    sb.append(this.LJFF);
                                    sb.append(')');
                                    return StringBuilderCache.release(sb);
                                }

                                {
                                    this.LIZ = type2;
                                    this.LIZIZ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
                                    this.LIZJ = strOptString2;
                                    this.LIZLLL = strOptString3;
                                    this.LJ = strOptString4;
                                    this.LJFF = strOptString;
                                    C399930FfQ c399930FfQ = ReviewStatus.Companion;
                                    JSONObject jSONObject4 = new JSONObject(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                                    jSONObject4.optString("snapShotUrl");
                                    jSONObject4.optString("schema");
                                    jSONObject4.optString(MiPushMessage.KEY_EXTRA);
                                }
                            };
                            EventBusWrapper.post(new Object() { // from class: X.19EE
                            });
                        }
                    } else if (str2.equals("REMOVE")) {
                        EventBusWrapper.post(new Object() { // from class: X.19EE
                        });
                    }
                    EventBusWrapper.post(new Object() { // from class: X.19EF
                    });
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(str2, "ADD") || Intrinsics.areEqual(str2, "REPLACE")) {
                int type3 = AnchorBusinessType.MICRO_GAME.getTYPE();
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, "toString(...)");
                EventBusWrapper.post(new C16YH(new AnchorTransData("user_click", type3, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, strOptString2, "", 1, "", null, null)));
            }
            EventBusWrapper.post(new C16X7());
        }
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameRedundantService
    public final boolean openAdOpenUrl(Context context, String schema, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (StringsKt__StringsJVMKt.startsWith$default(schema, "http", false, 2, null)) {
            C1554510qRi.LIZIZ(context, schema);
            return true;
        }
        return AbstractC1566370qkq.LJIILLIIL(context, schema, false, null);
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameRedundantService
    public final boolean openAdOpenUrl(Context context, Object adInfoObj, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adInfoObj, "adInfoObj");
        if (adInfoObj instanceof AdInfo) {
            C1554370qRU c1554370qRU = new C1554370qRU(null, null, null, null, null, null, 4095);
            AdInfo adInfo = (AdInfo) adInfoObj;
            c1554370qRU.LIZIZ = adInfo.getLogExtra();
            c1554370qRU.LIZ = Long.valueOf(adInfo.getCreativeId());
            c1554370qRU.LIZJ = adInfo.getDownloadUrl();
            c1554370qRU.LIZLLL = adInfo.getPackageName();
            c1554370qRU.LJ = adInfo.getAppName();
            c1554370qRU.LJI = adInfo.getDownloadMode();
            c1554370qRU.LJII = adInfo.getLinkMode();
            c1554370qRU.LJIIJJI = adInfo.getOpenUrl();
            c1554370qRU.LJIIJ = 7;
            return AdContainerServiceProvider.LIZ().LJII(context, adInfo.getWebUrl(), adInfo.getWebTitle(), false, null, true, c1554370qRU, z);
        }
        return false;
    }
}
