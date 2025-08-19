package com.ss.android.ugc.aweme.hotspot.bottombar;

import X.C1044620dBJ;
import X.C1080210e6i;
import X.C1214150hak;
import X.C1331610keC;
import X.C1335880kl5;
import X.C19270310Kk;
import X.C19P7;
import X.C19PC;
import X.C21579419Qn;
import X.C21620319cc;
import X.C942440aWV;
import X.C942450aWW;
import X.InterfaceC1659530tB6;
import X.InterfaceC821610W4u;
import android.net.Uri;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarContent;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.BottomBarSeparator;
import com.ss.android.ugc.aweme.feed.model.BottomBarTitle;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.utils.LeftBottomBarHelper;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.hotspot.bottombar.HotSpotYellowBarProvider;
import com.ss.android.ugc.aweme.hotspot.bottombar.ab.FeedBottomBarYellowBarFitLargeAb;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.profile.model.HotListStruct;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBottomBarShowSwitchAB;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchMaskMobConfig;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.MvInfo;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class HotSpotYellowBarProvider implements IBottomBarProvider {
    public static volatile HotSpotYellowBarProvider o;
    public JSONObject a = new JSONObject();
    public String b = "";
    public BottomBarInfo c;
    public BottomBarInfo d;
    public boolean e;
    public final TransmitHandler f;
    public final C19P7 g;
    public boolean h;
    public String i;
    public boolean j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f10410m;
    public final C19PC n;

    public static HotSpotYellowBarProvider LJIJJ() {
        if (o == null) {
            synchronized (HotSpotYellowBarProvider.class) {
                if (o == null) {
                    o = new HotSpotYellowBarProvider();
                }
            }
        }
        return o;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final List<String> LJIILJJIL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIJI() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final String LJIJJLI() {
        return BottomBarName.TRENDING_PAGE.getNameValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIIIIZZ() {
        IHotSpotFeedService.Companion.getClass();
        if (C1331610keC.LIZIZ.isEnableHotSoonCommonBottomBar()) {
            return true;
        }
        return C1080210e6i.LIZJ();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.19PC] */
    public HotSpotYellowBarProvider() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "HotSpotYellowBarProvider_<init>_handler");
        this.f = transmitHandler;
        IHotSpotFeedService.Companion.getClass();
        C19P7 hotSpotYellowBarPreloadConfig = C1331610keC.LIZIZ.getHotSpotYellowBarPreloadConfig();
        this.g = hotSpotYellowBarPreloadConfig == null ? new C19P7(0, 0.0d, 0.0d, 0, 0, 0, 0.0d, 0, 0, 1.0d, 0) : hotSpotYellowBarPreloadConfig;
        this.h = true;
        this.l = "";
        this.f10410m = "";
        this.n = new Runnable() { // from class: X.19PC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                HotSpotYellowBarProvider hotSpotYellowBarProvider = this.a;
                if (!hotSpotYellowBarProvider.j && (str = hotSpotYellowBarProvider.i) != null) {
                    hotSpotYellowBarProvider.j = true;
                    HotSpotYellowBarProvider.LJJII(str, "timeout", hotSpotYellowBarProvider.k);
                    this.a.i = null;
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final BottomBarContent LJI(BottomBarInfo bottomBarInfo) {
        return C1080210e6i.LJ(bottomBarInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIILIIL(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LIZIZ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        if (!SearchMaskMobConfig.LIZ()) {
            return true;
        }
        return !Intrinsics.areEqual(this.a.optString("search_hide_words"), ProfileManager.VERSION);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap<String, String> LIZJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Aweme aweme = videoItemParams.getAweme();
        HashMap<String, String> map = new HashMap<>();
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        map.put("group_id", aid);
        return map;
    }

    public final HashMap<String, String> LJIIZILJ(VideoItemParams videoItemParams) {
        String str;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        HashMap<String, String> map = new HashMap<>();
        map.put("all_title_show", this.b);
        C942440aWV c942440aWV = C942450aWW.LIZ;
        if (C942450aWW.LIZ.LIZLLL() == 1) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_dislike_category", str);
        map.put("is_new_style", ProfileManager.VERSION);
        return map;
    }

    public final HashMap<String, String> LJJIIZI(VideoItemParams videoItemParams) {
        String str;
        Aweme aweme;
        HashMap<String, String> mobParams;
        String str2;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        HashMap<String, String> map = new HashMap<>();
        map.put("all_title_show", this.b);
        if (C942450aWW.LIZ.LIZLLL() == 1) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_dislike_category", str);
        map.put("is_new_style", ProfileManager.VERSION);
        if (Intrinsics.areEqual(videoItemParams.getEventType(), "homepage_square") && (aweme = videoItemParams.getAweme()) != null && (mobParams = aweme.getMobParams()) != null && (str2 = mobParams.get("current_position")) != null) {
            map.put("current_position", str2);
        }
        BottomBarInfo bottomBarInfo = this.c;
        if (bottomBarInfo != null) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new HotSpotYellowBarProvider$mobTrendingShow$1(videoItemParams, this, bottomBarInfo, "hot_search_video_guide", false, null), 3, null);
        }
        return map;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final BottomBarContent LJIIL(View view, BottomBarInfo bottomBarInfo) {
        return C1080210e6i.LIZLLL(view, bottomBarInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJIJ(View view, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final int LJIL(int i, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return i;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJJIFFI(View view, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public static void LJJIIZ(int i, View view) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap LIZ(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return LJJIIZI(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap LJIILLIIL(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return LJIIZILJ(videoItemParams);
    }

    public static String LJJIIJZLJL(String str, String str2) {
        if (str.length() > 0 && "hotlist_param".length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('(');
            sb.append("hotlist_param");
            sb.append("=[^&]*)");
            Regex regex = new Regex(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("hotlist_param");
            sb2.append('=');
            sb2.append(str2);
            return regex.replace(str, StringBuilderCache.release(sb2));
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIIJ(BottomBarInfo barInfo, VideoItemParams videoItemParams) {
        HotListStruct hotListStruct;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        InterfaceC821610W4u interfaceC821610W4uLJIILL = C19270310Kk.LIZIZ.LJIILL();
        String eventType = videoItemParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        if (interfaceC821610W4uLJIILL.LIZJ(videoItemParams.getAweme(), "hot_spot_bar_close", eventType)) {
            return false;
        }
        if (SearchBottomBarShowSwitchAB.LIZ() && Intrinsics.areEqual(videoItemParams.getEventType(), "general_search") && !videoItemParams.isInFlowFeed && (hotListStruct = videoItemParams.getAweme().getHotListStruct()) != null && hotListStruct.disableDisplayInner == 1) {
            return false;
        }
        boolean zAreEqual = Intrinsics.areEqual(videoItemParams.getEventType(), "trending_page");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(!zAreEqual);
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final String LJIILL(VideoItemParams videoItemParams, String schema) {
        IPlayerManager iPlayerManagerLJIIJ;
        long currentPosition;
        boolean z;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        FeedPlayerContext feedPlayerContext;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        if (Intrinsics.areEqual(Uri.parse(schema).getHost(), "search")) {
            try {
                InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
                if (interfaceC1659530tB6 != null && (feedPlayerContext = interfaceC1659530tB6.feedPlayerContext()) != null) {
                    iPlayerManagerLJIIJ = feedPlayerContext.LJIIJ();
                } else {
                    iPlayerManagerLJIIJ = null;
                }
                if (iPlayerManagerLJIIJ == null) {
                    currentPosition = 0;
                } else {
                    currentPosition = iPlayerManagerLJIIJ.getCurrentPosition();
                }
                String queryParameter = Uri.parse(schema).getQueryParameter("hotlist_param");
                if (queryParameter == null) {
                    queryParameter = "";
                }
                if (queryParameter.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("current_play_time", currentPosition));
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(queryParameter).put("current_play_time", currentPosition));
                }
                Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                schema = LJJIIJZLJL(schema, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                return schema;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.bo.hot9", "adjhotlip", "java/lang/Exception", ProfileManager.VERSION);
                return schema;
            }
        }
        C1080210e6i.LJI(schema, videoItemParams);
        return schema;
    }

    public static JSONObject LJ(Aweme aweme, String str) throws JSONException {
        String string;
        boolean z;
        boolean z2;
        AnchorInfo anchorInfo;
        String str2;
        MvInfo mvInfo;
        Integer type;
        String str3;
        MvInfo mvInfo2;
        MvInfo mvInfo3;
        String str4;
        List listSplit$default;
        String str5;
        List listSplit$default2;
        if (aweme != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Music music = aweme.getMusic();
                if (music == null || (string = Long.valueOf(music.getId()).toString()) == null) {
                    string = "0";
                }
                jSONObject.putOpt("music_id", string);
                boolean z3 = true;
                if (C1335880kl5.LIZIZ(aweme)) {
                    String strLIZ = C1335880kl5.LIZ(aweme);
                    if (strLIZ == null || (listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) strLIZ, new char[]{','}, false, 0, 6, (Object) null)) == null || (str5 = (String) CollectionsKt___CollectionsKt.firstOrNull(listSplit$default2)) == null) {
                        str5 = "0";
                    }
                    jSONObject.putOpt("effect_id", str5);
                    jSONObject.putOpt("is_ai_effect", Boolean.TRUE);
                    return jSONObject;
                }
                if (!TextUtils.isEmpty(aweme.getStickerIDs())) {
                    String stickerIDs = aweme.getStickerIDs();
                    if (stickerIDs == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) stickerIDs, new char[]{','}, false, 0, 6, (Object) null)) == null || (str4 = (String) CollectionsKt___CollectionsKt.firstOrNull(listSplit$default)) == null) {
                        str4 = "0";
                    }
                    jSONObject.putOpt("effect_id", str4);
                    jSONObject.putOpt("is_ai_effect", Boolean.FALSE);
                    return jSONObject;
                }
                List<MvInfo> list = aweme.mvInfo;
                if (list != null && !list.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                String id = null;
                boolValueOf = null;
                Boolean boolValueOf = null;
                if (!z) {
                    List<MvInfo> list2 = aweme.mvInfo;
                    if (list2 == null || (mvInfo3 = (MvInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) == null || (str3 = mvInfo3.id) == null) {
                        str3 = "0";
                    }
                    jSONObject.putOpt("anchor_id", str3);
                    List<MvInfo> list3 = aweme.mvInfo;
                    if (list3 != null && (mvInfo2 = (MvInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list3)) != null) {
                        boolValueOf = Boolean.valueOf(mvInfo2.isImageTemplate);
                    }
                    jSONObject.putOpt("is_image_text_template", boolValueOf);
                    return jSONObject;
                }
                AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
                if (anchorInfo2 != null && (type = anchorInfo2.getType()) != null && type.intValue() == 1003) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    AnchorInfo anchorInfo3 = aweme.getAnchorInfo();
                    if (anchorInfo3 != null) {
                        id = anchorInfo3.getId();
                    }
                    if (id != null && id.length() != 0) {
                        z3 = false;
                    }
                    if (!z3 && (anchorInfo = aweme.getAnchorInfo()) != null && anchorInfo.getId() != null) {
                        List<MvInfo> list4 = aweme.mvInfo;
                        if (list4 == null || (mvInfo = (MvInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list4)) == null || (str2 = mvInfo.id) == null) {
                            str2 = "0";
                        }
                        jSONObject.putOpt("anchor_id", str2);
                    }
                }
                return jSONObject;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.bo.hot9", "addStickerOrTemplate", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt("music_id", "0");
        jSONObject2.putOpt("effect_id", "0");
        return jSONObject2;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJJ(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo) {
        C1080210e6i.LJIIL(videoItemParams, view);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJJI(ArrayList<QUIModule> arrayList, QModel qModel, QUIAction qUIAction) {
        C1080210e6i.LJFF(arrayList, qUIAction);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJFF(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        C1080210e6i.LJIIJ(videoItemParams, bar, barInfo);
        this.c = null;
        this.e = false;
    }

    public static void LJJII(String str, String str2, String str3) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("preload_type", str);
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, str2);
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hot_yellow_bar_preload_cancel", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.bottombar.HotSpotYellowBarProvider", "com.ss.android.ugc.aweme.hotspot.bottombar.HotSpotYellowBarProvider", "mobPreloadCancelEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LIZLLL(VideoItemParams videoItemParams, View bar, BottomBarInfo bottomBarInfo) {
        String str;
        String str2;
        BottomBarContent bottomBarContent;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        C1080210e6i.LJIIJJI(videoItemParams, bar);
        this.d = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageUnselect = ");
        if (bottomBarInfo != null && (bottomBarContent = bottomBarInfo.mainContent) != null) {
            str = bottomBarContent.text;
        } else {
            str = null;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        QmiHandler.removeCallbacksAndMessages2(this.f, null);
        if (this.g.LIZIZ() == 1 && !this.j && !this.e && (str2 = this.i) != null) {
            LJJII(str2, "page_unselect", this.k);
        }
        if (!TextUtils.isEmpty(this.l) && this.i != null && !this.j) {
            C21579419Qn.LIZ(this.l, "slide");
        }
        this.l = "";
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean onBarClick(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        this.e = true;
        this.l = "";
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new HotSpotYellowBarProvider$mobTrendingShow$1(videoItemParams, this, barInfo, "hot_search_video_guide", true, null), 3, null);
        if (this.g.LIZIZ() == 1) {
            this.f.postDelayed(new Runnable() { // from class: X.19P9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    HotSpotYellowBarProvider hotSpotYellowBarProvider;
                    String str;
                    if ((Intrinsics.areEqual(this.a.f10410m, "smart") || Intrinsics.areEqual(this.a.f10410m, "press")) && (str = (hotSpotYellowBarProvider = this.a).i) != null && !hotSpotYellowBarProvider.j) {
                        String str2 = hotSpotYellowBarProvider.k;
                        hotSpotYellowBarProvider.getClass();
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("preload_type", str);
                        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("hot_yellow_bar_preload_hit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.bottombar.HotSpotYellowBarProvider", "com.ss.android.ugc.aweme.hotspot.bottombar.HotSpotYellowBarProvider", "mobPreloadHitEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                    }
                }
            }, (long) (this.g.LIZ() * 1000));
            QmiHandler.removeCallbacks2(this.f, this.n);
        }
        IHotSpotFeedService.Companion.getClass();
        if (C1331610keC.LIZIZ.isEnableClickSearchPrefetch()) {
            LJJIIJ(videoItemParams, C21579419Qn.LIZJ(), barInfo, "press");
        }
        C1080210e6i.LJIIIIZZ(videoItemParams, bar, barInfo);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009c  */
    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.HashMap<java.lang.String, java.lang.String> LJII(com.ss.android.ugc.aweme.feed.model.VideoItemParams r14, com.ss.android.ugc.aweme.feed.model.Aweme r15, int r16) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.bottombar.HotSpotYellowBarProvider.LJII(com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.android.ugc.aweme.feed.model.Aweme, int):java.util.HashMap");
    }

    /* JADX WARN: Type inference failed for: r14v0, types: [X.19PA] */
    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void onBarShow(final VideoItemParams videoItemParams, final View bar, final BottomBarInfo barInfo) {
        String str;
        String str2;
        String str3;
        String str4;
        final double dDoubleValue;
        String str5;
        Double doubleOrNull;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        C1080210e6i.LJIIIZ(videoItemParams, bar, barInfo);
        this.d = barInfo;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBarShow = ");
        BottomBarContent bottomBarContent = barInfo.mainContent;
        if (bottomBarContent != null) {
            str = bottomBarContent.text;
        } else {
            str = null;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("yellow_bar mainContent color = ");
        BottomBarContent bottomBarContent2 = barInfo.mainContent;
        if (bottomBarContent2 != null) {
            str2 = bottomBarContent2.fontColor;
        } else {
            str2 = null;
        }
        sb2.append(str2);
        sb2.append(", sub_content color = ");
        BottomBarContent bottomBarContent3 = barInfo.subContent;
        if (bottomBarContent3 != null) {
            str3 = bottomBarContent3.fontColor;
        } else {
            str3 = null;
        }
        sb2.append(str3);
        sb2.append(", title color = ");
        BottomBarTitle bottomBarTitle = barInfo.title;
        if (bottomBarTitle != null) {
            str4 = bottomBarTitle.fontColor;
        } else {
            str4 = null;
        }
        sb2.append(str4);
        ALog.i("HotSpotYellowBar", StringBuilderCache.release(sb2));
        IHotSpotFeedService.Companion.getClass();
        IHotSpotFeedService iHotSpotFeedService = C1331610keC.LIZIZ;
        if (iHotSpotFeedService.enableHotSpotXtab()) {
            this.b = LeftBottomBarHelper.LIZLLL((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.ods));
        } else {
            TimonTransmit.android_view_View_post(bar, new Runnable() { // from class: X.0kNo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b = LeftBottomBarHelper.LIZLLL((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.ods));
                }
            });
        }
        if (this.g.LIZIZ() == 1) {
            this.l = C21579419Qn.LIZJ();
            final ?? r14 = new Runnable() { // from class: X.19PA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    HotSpotYellowBarProvider hotSpotYellowBarProvider = this.a;
                    hotSpotYellowBarProvider.LJJIIJ(videoItemParams, hotSpotYellowBarProvider.l, barInfo, "press");
                    HotSpotYellowBarProvider hotSpotYellowBarProvider2 = this.a;
                    hotSpotYellowBarProvider2.f10410m = "press";
                    hotSpotYellowBarProvider2.j = false;
                    String eventType = videoItemParams.getEventType();
                    Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                    hotSpotYellowBarProvider2.LJJIII("mid_prob", "press", eventType, true);
                    C1IUN.LIZJ.LLLLZLLLI();
                }
            };
            HashMap<String, String> map = barInfo.tracerInfo;
            if (map != null && (str5 = map.get("hotspot_search_clk_prob")) != null && (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(str5)) != null) {
                dDoubleValue = doubleOrNull.doubleValue();
            } else {
                dDoubleValue = -0.1d;
            }
            if (dDoubleValue < this.g.LJI()) {
                String eventType = videoItemParams.getEventType();
                Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                LJJIII("low_probB", "", eventType, false);
                return;
            } else {
                if (dDoubleValue >= this.g.LJFF()) {
                    this.f10410m = "smart";
                    LJJIIJ(videoItemParams, this.l, barInfo, "smart");
                    String eventType2 = videoItemParams.getEventType();
                    Intrinsics.checkNotNullExpressionValue(eventType2, "getEventType(...)");
                    LJJIII("high_prob", "smart", eventType2, true);
                    this.f.postDelayed(this.n, 170000L);
                    return;
                }
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(bar, new View.OnTouchListener() { // from class: X.19P6
                    public long a;
                    public float b;
                    public float c;
                    public final double d;

                    /* JADX WARN: Removed duplicated region for block: B:25:0x007d  */
                    @Override // android.view.View.OnTouchListener
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean onTouch(android.view.View r18, android.view.MotionEvent r19) {
                        /*
                            Method dump skipped, instructions count: 454
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C19P6.onTouch(android.view.View, android.view.MotionEvent):boolean");
                    }

                    {
                        this.d = ViewConfiguration.get(AppContextManager.INSTANCE.getApplicationContext()).getScaledTouchSlop() * this.e.g.LJII();
                    }
                });
                return;
            }
        }
        if (!iHotSpotFeedService.isClientAIPrefetchSearch()) {
            return;
        }
        final String strLIZJ = C21579419Qn.LIZJ();
        long clientAIPrefetchDelayTime = iHotSpotFeedService.getClientAIPrefetchDelayTime();
        final SmartService service = SmartServiceManager.Companion.instance().getService("smart_user_intent_predict");
        if (service == null || !service.enable()) {
            return;
        }
        final SmartInputData smartInputData = new SmartInputData(0, 1, null);
        this.f.postDelayed(new Runnable() { // from class: X.19PB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SmartService smartService = service;
                SmartInputData smartInputData2 = smartInputData;
                final BottomBarInfo bottomBarInfo = barInfo;
                final HotSpotYellowBarProvider hotSpotYellowBarProvider = this;
                final VideoItemParams videoItemParams2 = videoItemParams;
                final String str6 = strLIZJ;
                smartService.runAsync(smartInputData2, new SmartService.Callback() { // from class: X.19P8
                    @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                    public final void onSmartResult(SmartOutputData smartOutputData) throws JSONException {
                        String str7;
                        String str8;
                        Object obj;
                        BottomBarContent bottomBarContent4;
                        if (smartOutputData != null) {
                            smartOutputData.success();
                        }
                        BottomBarContent bottomBarContent5 = bottomBarInfo.mainContent;
                        HotSpotYellowBarProvider hotSpotYellowBarProvider2 = hotSpotYellowBarProvider;
                        BottomBarInfo bottomBarInfo2 = hotSpotYellowBarProvider2.c;
                        BottomBarInfo bottomBarInfo3 = hotSpotYellowBarProvider2.d;
                        String str9 = null;
                        if (bottomBarInfo3 != null && (bottomBarContent4 = bottomBarInfo3.mainContent) != null) {
                            str7 = bottomBarContent4.text;
                        } else {
                            str7 = null;
                        }
                        if (bottomBarContent5 != null) {
                            str8 = bottomBarContent5.text;
                        } else {
                            str8 = null;
                        }
                        if (Intrinsics.areEqual(str7, str8) && smartOutputData != null && smartOutputData.success()) {
                            SmartOutputData smartOutputDataLJI = smartOutputData.LJI("hot_search_click_predict");
                            if (smartOutputDataLJI != null) {
                                obj = smartOutputDataLJI.LIZJ().get("label");
                            } else {
                                obj = null;
                            }
                            if (Intrinsics.areEqual(obj, "true")) {
                                HotSpotYellowBarProvider hotSpotYellowBarProvider3 = hotSpotYellowBarProvider;
                                hotSpotYellowBarProvider3.f10410m = "clientAI";
                                hotSpotYellowBarProvider3.LJJIIJ(videoItemParams2, str6, bottomBarInfo, "smart");
                            }
                        }
                        JSONObject jSONObject = new JSONObject();
                        BottomBarInfo bottomBarInfo4 = bottomBarInfo;
                        int i = 0;
                        if (smartOutputData != null && smartOutputData.success()) {
                            i = 1;
                        }
                        jSONObject.put("predict_result", i);
                        BottomBarContent bottomBarContent6 = bottomBarInfo4.mainContent;
                        if (bottomBarContent6 != null) {
                            str9 = bottomBarContent6.text;
                        }
                        jSONObject.put("predict_hot_text", str9);
                        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("hot_search_yellow_bar_predict_result", jSONObject, "com.ss.android.ugc.aweme.hotspot.bottombar.HotSpotYellowBarProvider", "com.ss.android.ugc.aweme.hotspot.bottombar.HotSpotYellowBarProvider$clientAIPredictClick$1$1", "onSmartResult", "(Lcom/ss/ugc/clientai/core/api/SmartOutputData;)V", "0");
                    }
                });
            }
        }, clientAIPrefetchDelayTime);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJIIJJI(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        boolean z;
        BottomBarSeparator bottomBarSeparator;
        int i;
        String str;
        boolean z2;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        C1080210e6i.LJII(videoItemParams, bar, barInfo);
        this.c = barInfo;
        this.k = videoItemParams.getEventType();
        this.e = false;
        String aid = null;
        this.i = null;
        this.j = false;
        this.f10410m = "";
        try {
            String str4 = barInfo.extra;
            if (str4 != null) {
                this.a = new JSONObject(str4);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.bo.hot9", "obarbi", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("HotSpotYellowBarProvider", th);
        }
        if (SearchMaskMobConfig.LIZ()) {
            if (Intrinsics.areEqual(this.a.optString("search_hide_words"), ProfileManager.VERSION)) {
                bar.setVisibility(8);
                Set setMutableSetOf = SetsKt__SetsKt.mutableSetOf(this.a.optString("sentence"));
                ISearchService iSearchServiceLIZ = ISearchService.Companion.LIZ(ISearchService.LIZ);
                Aweme aweme = videoItemParams.getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("key_hot_feed_bar", setMutableSetOf);
                iSearchServiceLIZ.LLILL(aid, linkedHashMap, false);
                return;
            }
            bar.setVisibility(0);
        }
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.z0k);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0813e5);
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display();
        if (smartImageView != null) {
            IndicatorExternalsKt.LIZ(smartImageView, UnitUtils.dp2px(10.0d));
        }
        if (smartImageView != null) {
            C1044620dBJ.LJJJLL(smartImageView, UnitUtils.dp2px(20.0d));
        }
        smartImageView.requestLayout();
        smartImageView.invalidate();
        BottomBarTitle bottomBarTitle = barInfo.title;
        if (bottomBarTitle != null && (str3 = bottomBarTitle.text) != null && str3.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.gaw);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.gaw);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                BottomBarSeparator bottomBarSeparator2 = barInfo.dotSeparator;
                if ((bottomBarSeparator2 == null || (str = bottomBarSeparator2.diffChar) == null || str.length() == 0) && (bottomBarSeparator = barInfo.dotSeparator) != null && bottomBarSeparator.show == 1) {
                    i = 0;
                } else {
                    i = 8;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(i);
            }
        }
        BottomBarContent bottomBarContent = barInfo.subContent;
        if (bottomBarContent != null && (str2 = bottomBarContent.text) != null && str2.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.divider);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.divider);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.ods);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
            C1214150hak.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, UnitUtils.dp2px(8.0d));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id._0b8_res_0x7f0aabba);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
            LayoutParamExtensionsKt.LJIILL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, -1);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.zcg);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 != null) {
            com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt.setLayoutGravity(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, 5);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.gaw);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.setVisibility(0);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.f51);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9.setVisibility(8);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.divider);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10.setVisibility(8);
        }
        if (C21620319cc.LIZIZ.LIZJ().LIZLLL() != null) {
            LJJIIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r2.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.kj8));
            LJJIIZ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r2.LIZLLL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.z0k));
            AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.title);
            if (appCompatTextView != null) {
                appCompatTextView.setTextSize(1, r2.LIZIZ);
            }
            AppCompatTextView appCompatTextView2 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.ods);
            if (appCompatTextView2 != null) {
                appCompatTextView2.setTextSize(1, r2.LIZIZ);
            }
            AppCompatTextView appCompatTextView3 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.zcf);
            if (appCompatTextView3 != null) {
                appCompatTextView3.setTextSize(1, r2.LIZJ);
                return;
            }
            return;
        }
        if (!((Boolean) FeedBottomBarYellowBarFitLargeAb.LIZ.getValue()).booleanValue()) {
            return;
        }
        if (LargeFontModeService.LIZ().isLargeFontMode()) {
            LJJIIZ(UnitUtils.dp2px(23.0d), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.kj8));
            LJJIIZ(UnitUtils.dp2px(14.0d), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.z0k));
            AppCompatTextView appCompatTextView4 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.title);
            if (appCompatTextView4 != null) {
                appCompatTextView4.setTextSize(1, 15.0f);
            }
            AppCompatTextView appCompatTextView5 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.ods);
            if (appCompatTextView5 != null) {
                appCompatTextView5.setTextSize(1, 15.0f);
            }
            AppCompatTextView appCompatTextView6 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.zcf);
            if (appCompatTextView6 == null) {
                return;
            }
            appCompatTextView6.setTextSize(1, 15.0f);
            return;
        }
        LJJIIZ(UnitUtils.dp2px(20.0d), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.kj8));
        LJJIIZ(UnitUtils.dp2px(12.0d), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.z0k));
        AppCompatTextView appCompatTextView7 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.title);
        if (appCompatTextView7 != null) {
            appCompatTextView7.setTextSize(1, 13.0f);
        }
        AppCompatTextView appCompatTextView8 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.ods);
        if (appCompatTextView8 != null) {
            appCompatTextView8.setTextSize(1, 13.0f);
        }
        AppCompatTextView appCompatTextView9 = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.zcf);
        if (appCompatTextView9 == null) {
            return;
        }
        appCompatTextView9.setTextSize(1, 13.0f);
    }

    public final void LJJIII(String str, String str2, String str3, boolean z) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enable", Boolean.valueOf(z));
        eventMapBuilderNewBuilder.appendParam("preload_type", str2);
        eventMapBuilderNewBuilder.appendParam(MiPushCommandMessage.KEY_REASON, str);
        eventMapBuilderNewBuilder.appendParam("sensitivity_factor", String.valueOf(this.g.LJII()));
        eventMapBuilderNewBuilder.appendParam("enter_from", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hot_yellow_bar_preload", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.bottombar.HotSpotYellowBarProvider", "com.ss.android.ugc.aweme.hotspot.bottombar.HotSpotYellowBarProvider", "mobPreloadEvent", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final Uri.Builder LJIIIZ(Aweme aweme, VideoItemParams videoItemParams, String str, BottomBarInfo bottomBarInfo) {
        String str2 = bottomBarInfo.schema;
        if (str2 == null) {
            str2 = "";
        }
        Uri.Builder builderBuildUpon = Uri.parse(str2).buildUpon();
        if (builderBuildUpon != null) {
            for (Map.Entry<String, String> entry : LJII(videoItemParams, aweme, 2).entrySet()) {
                builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
            }
            builderBuildUpon.appendQueryParameter("search_from", "homepage_trending").appendQueryParameter("enter_from", str).appendQueryParameter("enter_bar_from", BottomBarName.TRENDING_PAGE.getNameValue()).appendQueryParameter("search_style", LiveAudienceAvatarConfig.DEFAULT).appendQueryParameter("tab_status", ProfileManager.VERSION);
        }
        Intrinsics.checkNotNull(builderBuildUpon);
        return builderBuildUpon;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0142  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJ(com.ss.android.ugc.aweme.feed.model.VideoItemParams r31, java.lang.String r32, com.ss.android.ugc.aweme.feed.model.BottomBarInfo r33, java.lang.String r34) {
        /*
            Method dump skipped, instructions count: 597
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.bottombar.HotSpotYellowBarProvider.LJJIIJ(com.ss.android.ugc.aweme.feed.model.VideoItemParams, java.lang.String, com.ss.android.ugc.aweme.feed.model.BottomBarInfo, java.lang.String):void");
    }
}
