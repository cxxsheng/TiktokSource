package com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager;

import O.O;
import X.C01HA;
import X.C021S;
import X.C1001390c3a;
import X.C1001530c3o;
import X.C1003870c7a;
import X.C1003980c7l;
import X.C1004610c8m;
import X.C1006140cBF;
import X.C2401111IsM;
import X.C547560LSt;
import X.C972480bIx;
import X.C972830bJW;
import X.C979630bUU;
import X.C979660bUX;
import X.C979700bUb;
import X.C979750bUg;
import X.C979800bUl;
import X.C987290bgq;
import X.C987300bgr;
import X.C987810bhg;
import X.C993790brK;
import X.C993820brN;
import X.C993830brO;
import X.C993840brP;
import X.C993850brQ;
import X.C997450bxE;
import X.C998170byO;
import X.C998180byP;
import X.C998760bzL;
import X.C998770bzM;
import X.C999050bzo;
import X.InterfaceC979720bUd;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Handler;
import androidx.fragment.app.FragmentActivity;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfDialogMobHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.NearbyOpenSubPageHandler;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.model.NearbyUnderTakeStatus;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.model.NearbyUnderTakeType;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.model.NearbyUndertakeState;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyFloatBackContextStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.basic.experiment.GuideTrackParamBlackListConfig;
import com.ss.android.ugc.aweme.basic.experiment.NearbyGuideTrackParamBlackListSetting;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.generalbubble.NearbyGeneralBubbleManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class NewNearbyUndertakeManager {
    public static final C972480bIx Companion = new C972480bIx();
    public static final C972830bJW<NewNearbyUndertakeManager> instanceHelper = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(70));
    public final long debounceDelay;
    public final Handler handler;
    public boolean isDualFirstResultGet;
    public boolean isExecuting;
    public boolean isFullFirstResultGet;
    public final NearbyPageType pageType;
    public C993790brK underTakeParamsModel;
    public NearbyUnderTakeStatus undertakeStatus;

    @JvmStatic
    public static final NewNearbyUndertakeManager getInstance(NearbyPageType nearbyPageType) {
        Companion.getClass();
        return C972480bIx.LIZ(nearbyPageType);
    }

    public final NearbyPageType getPageType() {
        return this.pageType;
    }

    public final C993790brK getUndertakeParams() {
        return this.underTakeParamsModel;
    }

    public final NearbyUnderTakeStatus getUndertakeStatus() {
        return this.undertakeStatus;
    }

    public final boolean isDualFirstResultGet() {
        return this.isDualFirstResultGet;
    }

    public final boolean isFullFirstResultGet() {
        return this.isFullFirstResultGet;
    }

    public final void clearAtomicTask() {
        this.underTakeParamsModel.LJJJJL = null;
    }

    public final void clearAvoidDialog() {
        this.underTakeParamsModel.LJJJJIZL = null;
    }

    public final void clearFloatBack() {
        this.underTakeParamsModel.LJIILIIL = null;
    }

    public final Integer getAvoidDialog() {
        return this.underTakeParamsModel.LJJJJIZL;
    }

    public final String getBackPage() {
        return this.underTakeParamsModel.LJJJJI;
    }

    public final String getBubbleCategory() {
        return this.underTakeParamsModel.LJII;
    }

    public final String getDiamondUpdateInfo() {
        return this.underTakeParamsModel.LJIIL;
    }

    public final C999050bzo getEnterBubble() {
        return this.underTakeParamsModel.LJIJJ;
    }

    public final C979800bUl getFeedConfig() {
        return this.underTakeParamsModel.LJIILLIIL;
    }

    public final NearbyFloatBackContextStruct getFloatBackInfo() {
        return this.underTakeParamsModel.LJIILIIL;
    }

    public final NearbyBottomDialogStruct getGuideContext() {
        return this.underTakeParamsModel.LJIIJ;
    }

    public final C1001530c3o getNearbyHalfScreenPerfConfig() {
        return this.underTakeParamsModel.LJIL;
    }

    public final String getNoticeCategory() {
        return this.underTakeParamsModel.LJI;
    }

    public final C1001390c3a getSearchParam() {
        return this.underTakeParamsModel.LJIJJLI;
    }

    public final NearbyOpenSubPageHandler getSubPage() {
        return this.underTakeParamsModel.LJIJI;
    }

    public final C979700bUb getUndertakeCityHandler() {
        return this.underTakeParamsModel.LJIILL;
    }

    public final boolean getUndertakeFromEnterNearby() {
        return this.underTakeParamsModel.LJJIIZI;
    }

    public final boolean getUndertakeFromResumeNearby() {
        return this.underTakeParamsModel.LJJIIZ;
    }

    public final void clearTipInfo() {
        C993790brK c993790brK = this.underTakeParamsModel;
        c993790brK.getClass();
        c993790brK.LJIIZILJ = "";
    }

    public final String getCommonTransInfo() {
        String str = this.underTakeParamsModel.LIZLLL;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final HashMap<String, String> getDrainageParamsToMap() {
        return convertJSONObjectToHashMap(getDrainageParamsToJSON());
    }

    public final String getNearbyPreTipText() {
        String str = this.underTakeParamsModel.LJIIZILJ;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getResourceTransInfo() {
        String str = this.underTakeParamsModel.LJIIIZ;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getSearchTransInfo() {
        String str = this.underTakeParamsModel.LJIJ;
        if (str == null) {
            return "";
        }
        return str;
    }

    public final boolean isBubbleUndertake() {
        if (this.undertakeStatus.getType() == NearbyUnderTakeType.BUBBLE) {
            return true;
        }
        return false;
    }

    public final boolean isFirstInState() {
        if (this.undertakeStatus.getState() == NearbyUndertakeState.NEARBY_IN) {
            return true;
        }
        return false;
    }

    public final boolean isFirstResponseGet() {
        if (this.undertakeStatus.getState() == NearbyUndertakeState.NEARBY_RESPONSE_GET) {
            return true;
        }
        return false;
    }

    public final boolean isSchemaUnderTake() {
        if (this.undertakeStatus.getType() == NearbyUnderTakeType.SCHEMA) {
            return true;
        }
        return false;
    }

    public final boolean isUndertakeState() {
        if (this.undertakeStatus.getState() != NearbyUndertakeState.NEARBY_CLOSE) {
            return true;
        }
        return false;
    }

    public final void setResponseGet() {
        if (!isFirstInState()) {
            return;
        }
        this.undertakeStatus.setState(NearbyUndertakeState.NEARBY_RESPONSE_GET);
    }

    public final void clearGuideInfo() {
        C993790brK c993790brK = this.underTakeParamsModel;
        c993790brK.LJIIJ = null;
        c993790brK.getClass();
        c993790brK.LJIIL = "";
        this.underTakeParamsModel.LJIILIIL = null;
    }

    public final void clearUndertakeParams() {
        Log.INSTANCE.d("NewNearbyUndertakeManager", "clearUndertakeParams...");
        this.underTakeParamsModel = new C993790brK();
    }

    public final List<String> getDiamondTansInfoType() {
        ArrayList arrayList = new ArrayList();
        List<String> list = this.underTakeParamsModel.LJJJIL;
        if (list != null && list.contains("diamond_insert")) {
            arrayList.add("diamond_insert");
        }
        if (arrayList.size() <= 0) {
            return null;
        }
        return arrayList;
    }

    public final String getDrainageParamsToString() throws JSONException {
        JSONObject drainageParamsToJSON = getDrainageParamsToJSON();
        if (drainageParamsToJSON.length() > 0) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(drainageParamsToJSON);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        }
        return "";
    }

    public final List<String> getFeedTansInfoType() {
        ArrayList arrayList = new ArrayList();
        List<String> list = this.underTakeParamsModel.LJJJIL;
        if (list != null && list.contains("feed_insert")) {
            arrayList.add("feed_insert");
        }
        if (arrayList.size() <= 0) {
            return null;
        }
        return arrayList;
    }

    public final boolean isStateGetResponse() {
        if (this.undertakeStatus.getState() == NearbyUndertakeState.NEARBY_RESPONSE_GET && this.undertakeStatus.getType() == NearbyUnderTakeType.SCHEMA) {
            return true;
        }
        return false;
    }

    public final boolean needAvoidDialog() {
        Integer avoidDialog;
        if (isUndertakeState() && (avoidDialog = getAvoidDialog()) != null && avoidDialog.intValue() == 1) {
            return true;
        }
        return false;
    }

    public final void updateNearbyStateResponseGet() {
        setResponseGet();
        if (isFirstInState() && isBubbleUndertake()) {
            Keva keva = C1003980c7l.LIZ;
            C1003980c7l.LJIILJJIL(this.pageType);
        }
    }

    private final int getFirstPullSceneWhenBubbleUndertake() {
        C993790brK c993790brK = this.underTakeParamsModel;
        int i = c993790brK.LJJI;
        int i2 = c993790brK.LJJIFFI;
        int i3 = 0;
        if (!isFirstInState()) {
            return 0;
        }
        if (i != 1) {
            if (i == 3) {
                i3 = 2;
            }
        } else {
            i3 = 3;
        }
        if (i2 == 1 || i2 == 2) {
            i3 = 2;
        }
        NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
        if (NearbyGeneralBubbleManager.LJIIJJI(this.pageType) == this.underTakeParamsModel.LJJI) {
            return NearbyGeneralBubbleManager.LJIIIZ(this.pageType);
        }
        return i3;
    }

    public final String getBubbleGuideParam() throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getGuideParam dotType=");
        sb.append(this.underTakeParamsModel.LJJIIJZLJL);
        StringBuilderCache.release(sb);
        JSONObject jSONObject = new JSONObject();
        C993790brK c993790brK = this.underTakeParamsModel;
        if (c993790brK.LJJIII > 0) {
            jSONObject.put("bubble_duration", c993790brK.LJJIIJ);
        }
        jSONObject.put("dot_type", this.underTakeParamsModel.LJJIIJZLJL);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final ArrayList<C993850brQ> getDiamondMobInfo() {
        ArrayList<C993850brQ> arrayList = new ArrayList<>();
        arrayList.add(new C993850brQ("bubble_type_category", this.underTakeParamsModel.LJII));
        arrayList.add(new C993850brQ("notice_category", this.underTakeParamsModel.LJI));
        return arrayList;
    }

    public final void leaveState() {
        Log.INSTANCE.d("NewNearbyUndertakeManager", "leaveState...");
        this.undertakeStatus = new NearbyUnderTakeStatus(NearbyUndertakeState.NEARBY_CLOSE, NearbyUnderTakeType.NULL);
        this.underTakeParamsModel = new C993790brK();
        this.isExecuting = false;
        C998170byO.LIZLLL("nearby_undertake");
        C998170byO.LIZLLL("nearby_homepage_track_param");
        C998170byO.LIZLLL("nearby_enter_id");
    }

    public final JSONObject getDrainageParamsToJSON() throws JSONException {
        JSONObject jSONObject;
        if (isUndertakeState()) {
            jSONObject = getUndertakeParams().LJJJI;
            jSONObject.remove("enter_from");
            jSONObject.remove("enter_method");
        } else {
            jSONObject = new JSONObject();
        }
        for (Map.Entry entry : ((LinkedHashMap) C987290bgq.LIZ(this.pageType)).entrySet()) {
            if (entry.getValue() instanceof Map) {
                jSONObject.put((String) entry.getKey(), C021S.LJII(entry.getValue()));
            } else {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
        }
        return jSONObject;
    }

    public final ConcurrentHashMap<String, String> getGeneralBubbleInfo() {
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct;
        int i = this.underTakeParamsModel.LJJI;
        NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
        String bubbleText = null;
        if (i != NearbyGeneralBubbleManager.LJIIJJI(this.pageType)) {
            return null;
        }
        ConcurrentHashMap<String, String> concurrentHashMapLJIIIIZZ = NearbyGeneralBubbleManager.LJIIIIZZ(this.pageType);
        NearbyPageType pageType = this.pageType;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Map<String, NearbyPageType> map = C979750bUg.LIZ;
        C1004610c8m c1004610c8mLJIIL = NearbyGeneralBubbleManager.LJIIL(pageType.getServerCode());
        if (c1004610c8mLJIIL != null && (nearbyGeneralBubbleStruct = c1004610c8mLJIIL.LJFF) != null) {
            bubbleText = nearbyGeneralBubbleStruct.getBubbleText();
        }
        if (concurrentHashMapLJIIIIZZ != null && !concurrentHashMapLJIIIIZZ.containsKey("bubble_type") && StringUtilsKt.isNonNullOrEmpty(bubbleText) && bubbleText != null) {
            concurrentHashMapLJIIIIZZ.put("bubble_type", bubbleText);
        }
        return concurrentHashMapLJIIIIZZ;
    }

    public final void inState() throws JSONException {
        JSONObject jSONObject;
        final NearbyBottomDialogStruct nearbyBottomDialogStruct;
        if (this.isExecuting) {
            return;
        }
        this.isExecuting = true;
        Log.INSTANCE.d("NewNearbyUndertakeManager", "inState...");
        C993790brK c993790brK = this.underTakeParamsModel;
        if (!DitoExtUtilsKt.isNotNullOrEmpty(c993790brK.LJJJJLI)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(UUID.randomUUID());
            sb.append(System.currentTimeMillis());
            String strHexDigest = Md5Utils.hexDigest(StringBuilderCache.release(sb));
            c993790brK.LJJJJLI = strHexDigest;
            C998180byP c998180byPLIZJ = C998170byO.LIZJ("nearby_enter_id");
            Intrinsics.checkNotNull(strHexDigest);
            c998180byPLIZJ.LIZ(strHexDigest, "homepagelife_enter_id", true);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("homepagelife_enter_id", strHexDigest);
            C021S.LIZLLL(c993790brK.LJJJI, jSONObject2, false);
        }
        this.undertakeStatus.setState(NearbyUndertakeState.NEARBY_IN);
        if (this.underTakeParamsModel.LJIIJ != null) {
            C972830bJW<NearbyHalfDialogMobHelper> c972830bJW = NearbyHalfDialogMobHelper.LIZJ;
            final NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ = C987810bhg.LIZ(this.pageType);
            if (nearbyHalfDialogMobHelperLIZ != null && (nearbyBottomDialogStruct = this.underTakeParamsModel.LJIIJ) != null) {
                Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0brM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Integer style;
                        String enterMethod;
                        String enterFrom;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("trigger_source", 0);
                        NearbyHalfScreenStruct halfScreen = nearbyBottomDialogStruct.getHalfScreen();
                        String id = null;
                        if (halfScreen != null) {
                            style = halfScreen.getStyle();
                        } else {
                            style = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("style", style);
                        NearbyHalfScreenStruct halfScreen2 = nearbyBottomDialogStruct.getHalfScreen();
                        if (halfScreen2 != null) {
                            id = halfScreen2.getId();
                        }
                        eventMapBuilderNewBuilder.appendParam("attach_view_id", id);
                        eventMapBuilderNewBuilder.appendParam("page_type", C979750bUg.LJI(nearbyHalfDialogMobHelperLIZ.LIZ));
                        eventMapBuilderNewBuilder.appendParam("is_login", C547560LSt.LIZ(Boolean.valueOf(AccountProxyService.userService().isLogin())));
                        NearbyBottomDialogStruct nearbyBottomDialogStruct2 = nearbyBottomDialogStruct;
                        NearbyHalfDialogMobHelper nearbyHalfDialogMobHelper = nearbyHalfDialogMobHelperLIZ;
                        NearbyHalfScreenStruct halfScreen3 = nearbyBottomDialogStruct2.getHalfScreen();
                        if (halfScreen3 != null && (enterFrom = halfScreen3.getEnterFrom()) != null) {
                            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
                        }
                        NearbyHalfScreenStruct halfScreen4 = nearbyBottomDialogStruct2.getHalfScreen();
                        if (halfScreen4 != null && (enterMethod = halfScreen4.getEnterMethod()) != null) {
                            eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
                        }
                        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                        nearbyHalfDialogMobHelper.getClass();
                        NearbyHalfDialogMobHelper.LIZ(eventMapBuilderNewBuilder);
                        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                        C1002310c54.LIZJ("nearby_half_screen_rcvd_event", mapBuilder);
                    }
                });
            }
            final NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ2 = C987810bhg.LIZ(this.pageType);
            if (nearbyHalfDialogMobHelperLIZ2 != null) {
                C993790brK c993790brK2 = this.underTakeParamsModel;
                final String str = c993790brK2.LJIIJJI;
                final String str2 = c993790brK2.LJJIJIL;
                final String str3 = c993790brK2.LJJIJL;
                if (str != null && str.length() != 0) {
                    Schedulers.io().scheduleDirect(new Runnable() { // from class: X.01zF
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Unit unit;
                            JsonObject asJsonObject;
                            String str4 = str;
                            String str5 = str2;
                            String str6 = str3;
                            NearbyHalfDialogMobHelper nearbyHalfDialogMobHelper = nearbyHalfDialogMobHelperLIZ2;
                            try {
                                JsonObject asJsonObject2 = new JsonParser().parse(str4).getAsJsonObject();
                                if (asJsonObject2 != null && (asJsonObject = asJsonObject2.get("half_screen").getAsJsonObject()) != null) {
                                    HashMap map = new HashMap();
                                    Set<String> setKeySet = asJsonObject.keySet();
                                    Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
                                    for (String str7 : setKeySet) {
                                        if (!NearbyHalfDialogMobHelper.LIZLLL.contains(str7)) {
                                            map.put(str7, asJsonObject.get(str7).getAsString());
                                        }
                                    }
                                    if (str5 != null) {
                                        map.put("enter_from", str5);
                                    }
                                    if (str6 != null) {
                                        map.put("enter_method", str6);
                                    }
                                    nearbyHalfDialogMobHelper.getClass();
                                    NearbyHalfDialogMobHelper.LIZIZ(map);
                                    if (!map.isEmpty()) {
                                        C1002310c54.LIZJ("nearby_half_screen_atom_monitor", map);
                                    }
                                    unit = Unit.INSTANCE;
                                } else {
                                    unit = null;
                                }
                                Result.m1866constructorimpl(unit);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.hal.mob.NearbyHalfDialogMobHelper$mobHalfAtomAbility$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    });
                }
            }
        }
        C979700bUb c979700bUb = this.underTakeParamsModel.LJIILL;
        if (c979700bUb != null && c979700bUb.LIZ) {
            C1006140cBF.LJIL(null, c979700bUb.LIZJ);
        }
        C979700bUb c979700bUb2 = this.underTakeParamsModel.LJIILL;
        if (c979700bUb2 != null) {
            if (!c979700bUb2.LIZ) {
                if (c979700bUb2.LIZIZ.length() == 0) {
                    jSONObject = c979700bUb2.LIZLLL;
                } else {
                    try {
                        jSONObject = new JSONObject(c979700bUb2.LIZIZ);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.un.ha.cit3.nea124", "seneetswci", "java/lang/Exception", ProfileManager.VERSION);
                        jSONObject = new JSONObject();
                    }
                }
            } else {
                jSONObject = new JSONObject();
            }
            c979700bUb2.LIZLLL = jSONObject;
            if (jSONObject.length() > 0) {
                CrashlyticsWrapper.log(4, "NearbyForceSwitchCity", O.C("undertake with ", c979700bUb2.LIZIZ));
            }
        }
        this.handler.postDelayed(new Runnable() { // from class: X.0brS
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.isExecuting = false;
            }
        }, this.debounceDelay);
    }

    public final void setDualFirstResultGet(boolean z) {
        this.isDualFirstResultGet = z;
    }

    public final void setFullFirstResultGet(boolean z) {
        this.isFullFirstResultGet = z;
    }

    public final void setUndertakeFromEnterNearby(boolean z) {
        this.underTakeParamsModel.LJJIIZI = z;
    }

    public final void setUndertakeFromResumeNearby(boolean z) {
        this.underTakeParamsModel.LJJIIZ = z;
    }

    public final void setUndertakeCityHandler(C979700bUb cityHandler) {
        Intrinsics.checkNotNullParameter(cityHandler, "cityHandler");
        this.underTakeParamsModel.LJIILL = cityHandler;
    }

    private final int getFirstPullSceneWhenSchemaUnderTake(RefreshType refreshType) {
        int iLIZIZ = C547560LSt.LIZIZ(0, Integer.valueOf(this.underTakeParamsModel.LJJIJ));
        if (iLIZIZ <= 0) {
            return 0;
        }
        return iLIZIZ;
    }

    public NewNearbyUndertakeManager(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.pageType = pageType;
        this.undertakeStatus = new NearbyUnderTakeStatus(NearbyUndertakeState.NEARBY_CLOSE, NearbyUnderTakeType.NULL);
        this.underTakeParamsModel = new C993790brK();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NewNearbyUndertakeManager_<init>_handler");
        this.handler = transmitHandler;
        this.debounceDelay = 300L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final HashMap<String, String> convertJSONObjectToHashMap(JSONObject jSONObject) throws JSONException {
        HashMap<String, String> map = new HashMap<>();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object obj = jSONObject.get(next);
            if (obj instanceof String) {
                map.put(next, obj);
            } else {
                map.put(next, obj.toString());
            }
        }
        return map;
    }

    public final void autoRefreshLifeServiceOffline(boolean z) {
        String strLIZJ;
        if (z) {
            if (C998760bzL.LJ != 1) {
                C998760bzL.LJ = 2;
            }
        } else {
            if (C998760bzL.LJ == 1 || C998760bzL.LIZ() != 1) {
                return;
            }
            C998770bzM c998770bzM = C998760bzL.LIZ;
            if (c998770bzM != null) {
                strLIZJ = c998770bzM.LIZJ();
            } else {
                strLIZJ = null;
            }
            C998760bzL.LJ(2, strLIZJ);
        }
    }

    public final int getFirstPullScene(RefreshType refreshType) {
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFirstPullScene,isFirstInState:");
        sb.append(isFirstInState());
        log.d("NewNearbyUndertakeManager", StringBuilderCache.release(sb));
        if (!isFirstInState()) {
            return 0;
        }
        if (!isSchemaUnderTake() && refreshType != RefreshType.CROSS_ENTRANCE_REFRESH_FULLY) {
            if (!isBubbleUndertake()) {
                return 0;
            }
            return getFirstPullSceneWhenBubbleUndertake();
        }
        return getFirstPullSceneWhenSchemaUnderTake(refreshType);
    }

    public final void tryInsertLandingVideos(C01HA c01ha) {
        List<String> listLIZ;
        List<String> listEmptyList;
        if (C997450bxE.LIZ && c01ha != null && (listLIZ = c01ha.LIZ()) != null && !listLIZ.isEmpty()) {
            C993790brK c993790brK = this.underTakeParamsModel;
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.underTakeParamsModel.LJIIIIZZ);
            if (c01ha == null || (listEmptyList = c01ha.LIZ()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList.addAll(listEmptyList);
            c993790brK.getClass();
            c993790brK.LJIIIIZZ = arrayList;
        }
    }

    public final void addPoiInfo(Aweme aweme) {
        String code;
        String aid;
        PoiStruct poiStruct;
        String str;
        PoiStruct poiStruct2;
        PoiBackendType poiBackendType;
        C993790brK c993790brK = this.underTakeParamsModel;
        String str2 = "";
        if (aweme == null || (poiStruct2 = aweme.getPoiStruct()) == null || (poiBackendType = poiStruct2.poiBackendType) == null || (code = poiBackendType.getCode()) == null) {
            code = "";
        }
        c993790brK.getClass();
        c993790brK.LIZ = code;
        C993790brK c993790brK2 = this.underTakeParamsModel;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        c993790brK2.getClass();
        c993790brK2.LIZIZ = aid;
        C993790brK c993790brK3 = this.underTakeParamsModel;
        if (aweme != null && (poiStruct = aweme.getPoiStruct()) != null && (str = poiStruct.poiId) != null) {
            str2 = str;
        }
        c993790brK3.getClass();
        c993790brK3.LIZJ = str2;
    }

    public final ArrayList<C993850brQ> getBubbleOrDotInfo(Aweme aweme) {
        ArrayList<C993850brQ> arrayList = new ArrayList<>();
        arrayList.add(new C993850brQ("notice_category", this.underTakeParamsModel.LJI));
        arrayList.add(new C993850brQ("dot_type", this.underTakeParamsModel.LJJ));
        arrayList.add(new C993850brQ("bubble_type_category", this.underTakeParamsModel.LJII));
        arrayList.add(new C993850brQ("bubble_type", this.underTakeParamsModel.LJJII));
        if (aweme != null) {
            arrayList.addAll(getNearbyMobList(aweme));
        }
        return arrayList;
    }

    public final void setUndertakeParams(Object obj) {
        if (obj == null) {
            return;
        }
        Log.INSTANCE.d("NewNearbyUndertakeManager", "setUndertakeParams...");
        NearbyPageType pageType = this.pageType;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C979630bUU c979630bUU = new C979630bUU(pageType);
        if (obj instanceof NearbyBubbleStruct) {
            this.undertakeStatus.setType(NearbyUnderTakeType.BUBBLE);
        } else if (obj instanceof Bundle) {
            this.undertakeStatus.setType(NearbyUnderTakeType.SCHEMA);
            C993840brP parser = new InterfaceC979720bUd() { // from class: X.0brP
                @Override // X.InterfaceC979720bUd
                public final void LIZ(C993790brK paramModel, Object any, NearbyPageType pageType2) {
                    Intrinsics.checkNotNullParameter(paramModel, "paramModel");
                    Intrinsics.checkNotNullParameter(any, "any");
                    Intrinsics.checkNotNullParameter(pageType2, "pageType");
                    if (any instanceof Bundle) {
                        String strValueOf = String.valueOf(((BaseBundle) any).get("live_small_screen_id"));
                        if (StringUtilsKt.isNonNullOrEmpty(strValueOf)) {
                            paramModel.LJJJJ = strValueOf;
                            paramModel.LJJJJJ = false;
                        }
                    }
                }
            };
            Intrinsics.checkNotNullParameter(parser, "parser");
            c979630bUU.LIZIZ.add(parser);
            C987300bgr parser2 = new InterfaceC979720bUd() { // from class: X.0bgr
                @Override // X.InterfaceC979720bUd
                public final void LIZ(C993790brK paramModel, Object any, NearbyPageType pageType2) {
                    Intrinsics.checkNotNullParameter(paramModel, "paramModel");
                    Intrinsics.checkNotNullParameter(any, "any");
                    Intrinsics.checkNotNullParameter(pageType2, "pageType");
                    if (any instanceof Bundle) {
                        try {
                            String string = ((BaseBundle) any).getString("extra_log");
                            if (string == null) {
                                string = "{}";
                            }
                            JSONObject jSONObject = new JSONObject(string);
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("feed");
                            if (jSONObjectOptJSONObject == null) {
                                jSONObjectOptJSONObject = new JSONObject();
                            }
                            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("diamond");
                            if (jSONObjectOptJSONObject2 == null) {
                                jSONObjectOptJSONObject2 = new JSONObject();
                            }
                            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("all");
                            if (jSONObjectOptJSONObject3 == null) {
                                jSONObjectOptJSONObject3 = new JSONObject();
                            }
                            paramModel.getClass();
                            paramModel.LJJJI = jSONObjectOptJSONObject3;
                            if (jSONObjectOptJSONObject3.length() > 0) {
                                C998180byP c998180byPLIZJ = C998170byO.LIZJ("nearby_undertake");
                                Iterator<String> itKeys = jSONObjectOptJSONObject3.keys();
                                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                                while (itKeys.hasNext()) {
                                    String next = itKeys.next();
                                    String strOptString = jSONObjectOptJSONObject3.optString(next);
                                    Intrinsics.checkNotNull(strOptString);
                                    if (strOptString.length() > 0) {
                                        Intrinsics.checkNotNull(next);
                                        c998180byPLIZJ.LIZ(strOptString, next, false);
                                    }
                                }
                            }
                            C998550bz0.LIZ("bubble_type_category", paramModel.LJII, paramModel.LJJJI);
                            C998550bz0.LIZ("notice_category", paramModel.LJI, paramModel.LJJJI);
                            GuideTrackParamBlackListConfig guideTrackParamBlackListConfig = (GuideTrackParamBlackListConfig) NearbyGuideTrackParamBlackListSetting.LIZ.getValue();
                            if (guideTrackParamBlackListConfig != null) {
                                guideTrackParamBlackListConfig.filter(paramModel.LJJJI, GuideTrackParamBlackListConfig.FilterType.FEED);
                                guideTrackParamBlackListConfig.filter(paramModel.LJJJI, GuideTrackParamBlackListConfig.FilterType.DIAMOND);
                            }
                            C021S.LIZLLL(paramModel.LJJJI, jSONObjectOptJSONObject, false);
                            C021S.LIZLLL(paramModel.LJJJI, jSONObjectOptJSONObject2, false);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.un.par.rou25", "pabun", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
            };
            Intrinsics.checkNotNullParameter(parser2, "parser");
            c979630bUU.LIZIZ.add(parser2);
            C993820brN parser3 = new InterfaceC979720bUd() { // from class: X.0brN
                @Override // X.InterfaceC979720bUd
                public final void LIZ(C993790brK paramModel, Object any, NearbyPageType pageType2) {
                    NearbyHalfScreenStruct halfScreen;
                    Intrinsics.checkNotNullParameter(paramModel, "paramModel");
                    Intrinsics.checkNotNullParameter(any, "any");
                    Intrinsics.checkNotNullParameter(pageType2, "pageType");
                    if (any instanceof Bundle) {
                        ArrayList arrayList = null;
                        try {
                            ArrayList arrayList2 = new ArrayList();
                            NearbyBottomDialogStruct nearbyBottomDialogStruct = paramModel.LJIIJ;
                            if (nearbyBottomDialogStruct != null) {
                                halfScreen = nearbyBottomDialogStruct.getHalfScreen();
                            } else {
                                halfScreen = null;
                            }
                            if (halfScreen != null) {
                                arrayList2.add("half_screen");
                            }
                            String str = paramModel.LJIJ;
                            if (StringUtilsKt.isNonNullOrEmpty(str) && !Intrinsics.areEqual(str, "null")) {
                                arrayList2.add("search");
                            }
                            String str2 = paramModel.LJJJJ;
                            if (StringUtilsKt.isNonNullOrEmpty(str2) && !Intrinsics.areEqual(str2, "null")) {
                                arrayList2.add("live_window");
                            }
                            C519601tX.LIZ(paramModel.LJJIJLIJ, "InsertAwemeId", "feed_insert", arrayList2);
                            C519601tX.LIZ(paramModel.LJJIL, "InserMallCard", "diamond_insert", arrayList2);
                            if (arrayList2.size() > 0) {
                                arrayList = arrayList2;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.un.par.gui10", "pabun", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        paramModel.LJJJIL = arrayList;
                    }
                }
            };
            Intrinsics.checkNotNullParameter(parser3, "parser");
            c979630bUU.LIZIZ.add(parser3);
        } else {
            return;
        }
        C979660bUX c979660bUX = new C979660bUX(c979630bUU);
        C993790brK paramModel = this.underTakeParamsModel;
        Intrinsics.checkNotNullParameter(paramModel, "paramModel");
        Iterator<InterfaceC979720bUd> it = c979660bUX.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(paramModel, obj, c979660bUX.LIZIZ);
        }
    }

    public final void updateNearbyStateIn(boolean z) {
        NearbyBubbleStruct nearbyBubbleStructLIZ;
        NearbyPageType pageType = this.pageType;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Keva keva = C1003980c7l.LIZ;
        NearbyGeneralBubbleManager nearbyGeneralBubbleManager = NearbyGeneralBubbleManager.LIZ;
        if (C1003980c7l.LJIIJJI(NearbyGeneralBubbleManager.LJIIJJI(pageType), pageType)) {
            int iLJIIJJI = NearbyGeneralBubbleManager.LJIIJJI(pageType);
            C1003870c7a c1003870c7aLJI = C1003980c7l.LJI(pageType);
            String bubbleId = null;
            if (c1003870c7aLJI != null && (nearbyBubbleStructLIZ = c1003870c7aLJI.LIZ(iLJIIJJI)) != null) {
                Companion.getClass();
                NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(pageType);
                if (newNearbyUndertakeManagerLIZ != null) {
                    newNearbyUndertakeManagerLIZ.inState();
                }
                NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = nearbyBubbleStructLIZ.nearbyGeneralBubbleStruct;
                if (nearbyGeneralBubbleStruct != null) {
                    bubbleId = nearbyGeneralBubbleStruct.getBubbleId();
                }
                NearbyGeneralBubbleManager.LIZIZ(bubbleId);
            }
        }
        if (C1003980c7l.LIZJ(this.pageType)) {
            NearbyPageType pageType2 = this.pageType;
            Intrinsics.checkNotNullParameter(pageType2, "pageType");
            C1003870c7a c1003870c7aLJI2 = C1003980c7l.LJI(pageType2);
            if (c1003870c7aLJI2 != null) {
                c1003870c7aLJI2.LIZIZ.storeLong("nearby_mall_auto_refresh_last_time", System.currentTimeMillis());
            }
        }
        C1003980c7l.LIZLLL(this.pageType);
        if (!z) {
            C1003980c7l.LJIILJJIL(this.pageType);
        } else {
            C1003980c7l.LJIILIIL(this.pageType);
        }
    }

    public final ArrayList<C993850brQ> getNearbyMobList(Aweme aweme) {
        String aid;
        int i;
        PoiStruct poiStruct;
        PoiBackendType poiBackendType;
        String aid2;
        String aid3;
        final ArrayList<C993850brQ> arrayList = new ArrayList<>();
        this.underTakeParamsModel.getClass();
        this.underTakeParamsModel.getClass();
        arrayList.add(new C993850brQ("previous_enter_from", this.underTakeParamsModel.LJJIJIL));
        arrayList.add(new C993850brQ("previous_enter_method", this.underTakeParamsModel.LJJIJL));
        arrayList.add(new C993850brQ("from_group_id", this.underTakeParamsModel.LIZIZ));
        arrayList.add(new C993850brQ("from_poi_id", this.underTakeParamsModel.LIZJ));
        arrayList.add(new C993850brQ("from_poi_backend_type", this.underTakeParamsModel.LIZ));
        List<String> list = this.underTakeParamsModel.LJIIIIZZ;
        String code = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        int i2 = 1;
        if (StringUtilsKt.isNonNullOrEmpty(aid)) {
            if (aweme != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            final String strLJFF = C547560LSt.LJFF(aid2);
            new Object(strLJFF, arrayList) { // from class: X.01eq
                public final String LIZ;
                public final ArrayList<C993850brQ> LIZIZ;

                public final Object[] LIZ() {
                    return new Object[]{this.LIZ, this.LIZIZ};
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj instanceof C428501eq) {
                        return CheckNpe.checkEqual(((C428501eq) obj).LIZ(), LIZ());
                    }
                    return false;
                }

                public final int hashCode() {
                    return Objects.hash(LIZ());
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("NearbyMobStoreStruct:%s,%s", LIZ());
                }

                {
                    Intrinsics.checkNotNullParameter(strLJFF, "aid");
                    Intrinsics.checkNotNullParameter(arrayList, "list");
                    this.LIZ = strLJFF;
                    this.LIZIZ = arrayList;
                }
            };
            if (!list.isEmpty()) {
                if (aweme != null) {
                    aid3 = aweme.getAid();
                } else {
                    aid3 = null;
                }
                if (list.contains(C547560LSt.LJFF(aid3))) {
                    arrayList.add(new C993850brQ("is_landing_life_video", ProfileManager.VERSION));
                }
            }
        }
        arrayList.add(new C993850brQ("search_guide_text", this.underTakeParamsModel.LJJII));
        if (aweme != null && (poiStruct = aweme.getPoiStruct()) != null && (poiBackendType = poiStruct.poiBackendType) != null) {
            code = poiBackendType.getCode();
        }
        String strLJFF2 = C547560LSt.LJFF(code);
        String str = this.underTakeParamsModel.LIZ;
        if (StringUtilsKt.isNonNullOrEmpty(str) && StringUtilsKt.isNonNullOrEmpty(strLJFF2)) {
            boolean nearbyMobList$substring2CharEqual = getNearbyMobList$substring2CharEqual(strLJFF2, str, 0, 0);
            if (nearbyMobList$substring2CharEqual && getNearbyMobList$substring2CharEqual(strLJFF2, str, 2, 2)) {
                i = 1;
                if (!getNearbyMobList$substring2CharEqual(strLJFF2, str, 4, 4)) {
                }
                arrayList.add(new C993850brQ("same_typecode_l1", String.valueOf(nearbyMobList$substring2CharEqual ? 1 : 0)));
                arrayList.add(new C993850brQ("same_typecode_l2", String.valueOf(i)));
                arrayList.add(new C993850brQ("same_typecode_l3", String.valueOf(i2)));
            } else {
                i = 0;
            }
            i2 = 0;
            arrayList.add(new C993850brQ("same_typecode_l1", String.valueOf(nearbyMobList$substring2CharEqual ? 1 : 0)));
            arrayList.add(new C993850brQ("same_typecode_l2", String.valueOf(i)));
            arrayList.add(new C993850brQ("same_typecode_l3", String.valueOf(i2)));
        }
        return arrayList;
    }

    public final void updateNearbyStateIn(boolean z, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C993830brO.LIZ(this.pageType);
        Keva keva = C1003980c7l.LIZ;
        if (C1003980c7l.LIZJ(this.pageType)) {
            NearbyPageType pageType = this.pageType;
            Intrinsics.checkNotNullParameter(pageType, "pageType");
            C1003870c7a c1003870c7aLJI = C1003980c7l.LJI(pageType);
            if (c1003870c7aLJI != null) {
                c1003870c7aLJI.LIZIZ.storeLong("nearby_mall_auto_refresh_last_time", System.currentTimeMillis());
            }
        }
        if (!z) {
            C1003980c7l.LJIILJJIL(this.pageType);
            C2401111IsM.LIZIZ.LJIILL(activity).h.setValue(null);
        } else {
            C1003980c7l.LJIILIIL(this.pageType);
        }
    }

    public static final boolean getNearbyMobList$substring2CharEqual(String str, String str2, int i, int i2) {
        int i3 = i + 2;
        if (str.length() >= i3 && str2.length() >= i2 + 2) {
            String strSubstring = str.substring(i, i3);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String strSubstring2 = str2.substring(i, i3);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            return Intrinsics.areEqual(strSubstring, strSubstring2);
        }
        return false;
    }
}
