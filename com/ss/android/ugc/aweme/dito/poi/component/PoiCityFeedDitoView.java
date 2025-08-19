package com.ss.android.ugc.aweme.dito.poi.component;

import X.C0XNL;
import X.C1015870cQw;
import X.C1111404Gf;
import X.C160M;
import X.C16EO;
import X.C1HGI;
import X.C207536162x;
import X.C2227308hI;
import X.C2263808nB;
import Y.ACListenerS4S0300000_2;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.uikit.roundedlayout.RoundedFrameLayout;
import com.bytedance.commerce.uikit.roundedlayout.RoundedLinearLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.EventType;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.dito.poi.entity.PoiTagOptionType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.ImageInfo;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.metrics.ShowVideoMetricsEvent;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiExtJsonStruct;
import com.ss.android.ugc.aweme.poi.model.PoiItemAnchorInfo;
import com.ss.android.ugc.aweme.poi.model.PoiItemExtStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class PoiCityFeedDitoView extends BaseDitoView<C2263808nB> {
    public CircleImageView A;
    public DuxTextView B;
    public LinearLayout C;
    public DuxTextView D;
    public View E;
    public DuxTextView F;
    public RoundedLinearLayout G;
    public RemoteImageView H;
    public DuxTextView I;

    /* renamed from: J, reason: collision with root package name */
    public RoundedFrameLayout f9565J;
    public final Function1<Aweme, Unit> K;
    public final Function1<Aweme, Unit> L;
    public PoiBundle v;
    public PoiDetail w;
    public SmartImageView x;
    public RoundedLinearLayout y;
    public DuxTextView z;

    public final Function1<Aweme, Unit> getClickAnchorListener() {
        return this.L;
    }

    public final Function1<Aweme, Unit> getClickListener() {
        return this.K;
    }

    public final C207536162x getCoverData() {
        Aweme awemeLIZJ;
        UrlModel cover;
        List<String> urlList;
        C2263808nB model = getModel();
        if (model == null || (awemeLIZJ = model.LIZJ()) == null) {
            return null;
        }
        if (awemeLIZJ.isLive()) {
            User author = awemeLIZJ.getAuthor();
            if (author != null) {
                DataType dataType = DataType.LIVE;
                UrlModel avatarLarger = author.roomCover;
                if (avatarLarger == null) {
                    avatarLarger = author.getAvatarLarger();
                }
                return new C207536162x(dataType, 1.4545455f, avatarLarger);
            }
            return new C207536162x(DataType.LIVE, 4);
        }
        if (awemeLIZJ.isImage()) {
            List<ImageInfo> imageInfos = awemeLIZJ.getImageInfos();
            if (imageInfos != null && imageInfos.size() > 0 && imageInfos.get(0) != null) {
                return new C207536162x(DataType.IMAGE, 1.4545455f, imageInfos.get(0).getLabelLarge());
            }
            return new C207536162x(DataType.IMAGE, 4);
        }
        Video video = awemeLIZJ.getVideo();
        if (video != null) {
            UrlModel cover2 = video.getCover();
            if (cover2 != null && (urlList = cover2.getUrlList()) != null && urlList.isEmpty()) {
                cover = video.getOriginCover();
            } else {
                cover = video.getCover();
            }
            return new C207536162x(DataType.VIDEO, 1.4545455f, cover);
        }
        return new C207536162x(DataType.VIDEO, 4);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJIL() {
        Aweme awemeLIZJ;
        PoiStruct poiStruct;
        String str;
        String backendTypeCode;
        String poiId;
        String backendType;
        String str2;
        String str3;
        String str4;
        Integer num;
        Aweme awemeLIZJ2;
        C2263808nB model = getModel();
        if (model != null && (awemeLIZJ = model.LIZJ()) != null) {
            C2263808nB model2 = getModel();
            String str5 = null;
            if (model2 != null && (awemeLIZJ2 = model2.LIZJ()) != null) {
                poiStruct = awemeLIZJ2.getPoiStruct();
            } else {
                poiStruct = null;
            }
            Map<String, Object> params = getParams();
            Pair[] pairArr = new Pair[10];
            if (poiStruct != null) {
                str = poiStruct.poiId;
            } else {
                str = null;
            }
            pairArr[0] = TuplesKt.to("poi_id", str);
            if (poiStruct != null) {
                backendTypeCode = poiStruct.getBackendTypeCode();
            } else {
                backendTypeCode = null;
            }
            pairArr[1] = TuplesKt.to("poi_backend_type", backendTypeCode);
            PoiDetail poiDetail = this.w;
            if (poiDetail != null) {
                poiId = poiDetail.getPoiId();
            } else {
                poiId = null;
            }
            pairArr[2] = TuplesKt.to("page_poi_id", poiId);
            PoiDetail poiDetail2 = this.w;
            if (poiDetail2 != null) {
                backendType = poiDetail2.getBackendType();
            } else {
                backendType = null;
            }
            pairArr[3] = TuplesKt.to("page_poi_backend_type", backendType);
            if (C160M.LIZIZ(awemeLIZJ.getPoiStruct())) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            pairArr[4] = TuplesKt.to("poi_device_samecity", str2);
            PoiBundle poiBundle = this.v;
            if (poiBundle != null) {
                str3 = poiBundle.enterId;
            } else {
                str3 = null;
            }
            pairArr[5] = TuplesKt.to("poi_enter_id", str3);
            HashMap<String, String> mobParams = awemeLIZJ.getMobParams();
            if (mobParams != null) {
                str4 = mobParams.get("tt_log_id");
            } else {
                str4 = null;
            }
            pairArr[6] = TuplesKt.to("tt_log_id", str4);
            pairArr[7] = TuplesKt.to("group_id", awemeLIZJ.getAid());
            pairArr[8] = TuplesKt.to("order", String.valueOf(getPosition() + 1));
            pairArr[9] = TuplesKt.to("author_id", awemeLIZJ.getAuthorUid());
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            Object obj = getDitoViewModel().z.get("city_tab_rank");
            if (obj instanceof Integer) {
                num = (Integer) obj;
            } else {
                num = null;
            }
            Object obj2 = getDitoViewModel().z.get("city_tab_name");
            if (obj2 instanceof String) {
                str5 = (String) obj2;
            }
            if (num != null && num.intValue() != -1) {
                mapMutableMapOf.put("tab_rank", num.toString());
            }
            if (!TextUtils.isEmpty(str5)) {
                mapMutableMapOf.put("tab_name", str5);
            }
            C1015870cQw.LIZIZ(mapMutableMapOf, this, "c4045.d1949", false, false, -1);
            EventType eventType = EventType.VIEW;
            Intrinsics.checkNotNullParameter(mapMutableMapOf, "<this>");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            mapMutableMapOf.put("life_event_type", String.valueOf(eventType.getType()));
            params.put("component_mob_map", mapMutableMapOf);
            super.LJJIL();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        PoiBundle poiBundle;
        Map<String, Object> data;
        super.onCreate();
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2921, this);
        this.x = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t0t);
        this.y = (RoundedLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t00);
        this.z = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t03);
        this.A = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t08);
        this.B = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t09);
        this.C = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t0v);
        this.D = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t0u);
        this.E = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t0w);
        this.F = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t0s);
        this.G = (RoundedLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t0k);
        this.H = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t05);
        this.I = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t06);
        this.f9565J = (RoundedFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t0r);
        Object obj = getDitoViewModel().z.get("poi_bundle");
        PoiDetail poiDetail = null;
        if (obj instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj;
        } else {
            poiBundle = null;
        }
        this.v = poiBundle;
        Object obj2 = getDitoViewModel().z.get("poi_detail");
        if (obj2 instanceof PoiDetail) {
            poiDetail = (PoiDetail) obj2;
        }
        this.w = poiDetail;
        DitoPageInfo ditoPageInfo = getDitoViewModel().f;
        if (ditoPageInfo != null && (data = ditoPageInfo.getData()) != null && Intrinsics.areEqual(data.get("is_full_city_optimize"), Boolean.TRUE)) {
            setBackgroundResource(R.color.__res_0x7f060226);
        }
        C1111404Gf.LIZIZ(this.z, 12.0f);
        C1111404Gf.LIZIZ(this.B, 12.0f);
        C1111404Gf.LIZIZ(this.D, 12.0f);
        C1111404Gf.LIZIZ(this.F, 13.0f);
        C1111404Gf.LIZIZ(this.I, 12.0f);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() throws JSONException {
        final Aweme awemeLIZJ;
        UrlModel avatarMedium;
        Aweme awemeLIZJ2;
        String str;
        PoiStruct poiStruct;
        UrlModel urlModel;
        List<String> urlList;
        String str2;
        int i;
        RemoteImageView remoteImageView;
        PoiExtJsonStruct poiExtJsonStruct;
        PoiItemExtStruct poiItemExtStruct;
        PoiItemAnchorInfo poiItemAnchorInfo;
        UrlStruct cityPoiLandingIconUrl;
        List<String> urlListImpl;
        int i2;
        String string;
        String nickname;
        int i3;
        super.LJJJJI();
        C2263808nB model = getModel();
        if (model != null) {
            awemeLIZJ = model.LIZJ();
        } else {
            awemeLIZJ = null;
        }
        int i4 = 8;
        if (awemeLIZJ == null) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        C207536162x coverData = getCoverData();
        if (coverData != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(coverData.LIZJ));
            lightenImageRequestBuilderLoad.with(getContext());
            lightenImageRequestBuilderLoad.callerId("poi_city_feed");
            lightenImageRequestBuilderLoad.into(this.x);
            lightenImageRequestBuilderLoad.display();
        }
        RoundedFrameLayout roundedFrameLayout = this.f9565J;
        if (roundedFrameLayout != null) {
            ViewCompat.setAccessibilityDelegate(roundedFrameLayout, new AccessibilityDelegateCompat() { // from class: X.05JH
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    String nickname2;
                    long diggCount;
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    StringBuilder sb = StringBuilderCache.get();
                    User author = awemeLIZJ.getAuthor();
                    String strRelease = "";
                    if (author == null || (nickname2 = author.getNickname()) == null) {
                        nickname2 = "";
                    }
                    sb.append(nickname2);
                    sb.append((char) 65292);
                    if (!awemeLIZJ.isLive()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("点赞，");
                        AwemeStatistics statistics = awemeLIZJ.getStatistics();
                        if (statistics != null) {
                            diggCount = statistics.getDiggCount();
                        } else {
                            diggCount = 0;
                        }
                        sb2.append(C1HGI.LIZ(diggCount));
                        strRelease = StringBuilderCache.release(sb2);
                    }
                    sb.append(strRelease);
                    info.setContentDescription(StringBuilderCache.release(sb));
                    info.setClassName(Button.class.getName());
                }
            });
        }
        RoundedLinearLayout roundedLinearLayout = this.y;
        if (roundedLinearLayout != null) {
            if (awemeLIZJ.isLive()) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            roundedLinearLayout.setVisibility(i3);
        }
        CircleImageView circleImageView = this.A;
        User author = awemeLIZJ.getAuthor();
        if (author != null) {
            avatarMedium = author.getAvatarMedium();
        } else {
            avatarMedium = null;
        }
        FrescoHelper.LJIIJJI(avatarMedium, circleImageView);
        DuxTextView duxTextView = this.B;
        if (duxTextView != null) {
            User author2 = awemeLIZJ.getAuthor();
            if (author2 != null) {
                nickname = author2.getNickname();
            } else {
                nickname = null;
            }
            duxTextView.setText(nickname);
        }
        LinearLayout linearLayout = this.C;
        if (linearLayout != null) {
            if (!awemeLIZJ.isLive()) {
                long diggCount = 0;
                if (Intrinsics.areEqual(getDitoViewModel().z.get("city_tab_option_type"), Integer.valueOf(PoiTagOptionType.CityTravelRecentOnSite.getValue()))) {
                    View view = this.E;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    DuxTextView duxTextView2 = this.D;
                    if (duxTextView2 != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - awemeLIZJ.getCreatedTimeInMillSec();
                        if (jCurrentTimeMillis <= 0) {
                            string = "";
                        } else if (jCurrentTimeMillis <= 3600000) {
                            string = getContext().getString(R.string.minutes_ago, Long.valueOf(jCurrentTimeMillis / 60000));
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        } else if (jCurrentTimeMillis <= 86400000) {
                            string = getContext().getString(R.string.hours_ago, Long.valueOf(jCurrentTimeMillis / 3600000));
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        } else {
                            string = getContext().getString(R.string.__res_0x7f1122b9, Long.valueOf(jCurrentTimeMillis / 86400000));
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        }
                        duxTextView2.setText(string);
                    }
                } else {
                    View view2 = this.E;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                    DuxTextView duxTextView3 = this.D;
                    if (duxTextView3 != null) {
                        AwemeStatistics statistics = awemeLIZJ.getStatistics();
                        if (statistics != null) {
                            diggCount = statistics.getDiggCount();
                        }
                        String strLIZ = C1HGI.LIZ(diggCount);
                        strLIZ.toString();
                        duxTextView3.setText(strLIZ);
                    }
                }
                i4 = 0;
            }
            linearLayout.setVisibility(i4);
        }
        DuxTextView duxTextView4 = this.F;
        if (duxTextView4 != null) {
            String desc = awemeLIZJ.getDesc();
            if (desc != null && desc.length() != 0) {
                DuxTextView duxTextView5 = this.F;
                if (duxTextView5 != null) {
                    duxTextView5.setText(awemeLIZJ.getDesc());
                    ViewCompat.setAccessibilityDelegate(duxTextView5, new AccessibilityDelegateCompat() { // from class: X.05J1
                        @Override // androidx.core.view.AccessibilityDelegateCompat
                        public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                            Intrinsics.checkNotNullParameter(host, "host");
                            Intrinsics.checkNotNullParameter(info, "info");
                            super.onInitializeAccessibilityNodeInfo(host, info);
                            info.setContentDescription(awemeLIZJ.getDesc());
                            info.setClassName(Button.class.getName());
                        }
                    });
                }
                i2 = 0;
            } else {
                i2 = 8;
            }
            duxTextView4.setVisibility(i2);
        }
        RoundedLinearLayout roundedLinearLayout2 = this.G;
        if (roundedLinearLayout2 != null) {
            if (awemeLIZJ.getPoiStruct() == null) {
                i = 8;
            } else {
                PoiStruct poiStruct2 = awemeLIZJ.getPoiStruct();
                if (((poiStruct2 != null && (poiExtJsonStruct = poiStruct2.poiJsonStruct) != null && (poiItemExtStruct = poiExtJsonStruct.getPoiItemExtStruct()) != null && (poiItemAnchorInfo = poiItemExtStruct.getPoiItemAnchorInfo()) != null && (cityPoiLandingIconUrl = poiItemAnchorInfo.getCityPoiLandingIconUrl()) != null && (urlListImpl = cityPoiLandingIconUrl.getUrlListImpl()) != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlListImpl)) != null) || ((poiStruct = awemeLIZJ.getPoiStruct()) != null && (urlModel = poiStruct.iconOnEntry) != null && (urlList = urlModel.getUrlList()) != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null)) && (remoteImageView = this.H) != null) {
                    remoteImageView.setImageURI(str2);
                }
                DuxTextView duxTextView6 = this.I;
                if (duxTextView6 != null) {
                    duxTextView6.setText(awemeLIZJ.getPoiStruct().poiName);
                }
                RoundedLinearLayout roundedLinearLayout3 = this.G;
                if (roundedLinearLayout3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(roundedLinearLayout3, new ACListenerS4S0300000_2(roundedLinearLayout3, this, awemeLIZJ, 67));
                    ViewCompat.setAccessibilityDelegate(roundedLinearLayout3, new AccessibilityDelegateCompat() { // from class: X.0m1O
                        @Override // androidx.core.view.AccessibilityDelegateCompat
                        public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                            Intrinsics.checkNotNullParameter(host, "host");
                            Intrinsics.checkNotNullParameter(info, "info");
                            super.onInitializeAccessibilityNodeInfo(host, info);
                            info.setContentDescription(awemeLIZJ.getPoiStruct().poiName);
                            info.setClassName(Button.class.getName());
                        }
                    });
                }
                i = 0;
            }
            roundedLinearLayout2.setVisibility(i);
        }
        RoundedFrameLayout roundedFrameLayout2 = this.f9565J;
        if (roundedFrameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(roundedFrameLayout2, new ACListenerS4S0300000_2(roundedFrameLayout2, this, awemeLIZJ, 65));
        }
        DuxTextView duxTextView7 = this.F;
        if (duxTextView7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView7, new ACListenerS4S0300000_2(duxTextView7, this, awemeLIZJ, 66));
        }
        C2263808nB model2 = getModel();
        if (model2 != null && (awemeLIZJ2 = model2.LIZJ()) != null) {
            JSONObject jSONObjectLIZ = RequestIdService.LJ().LIZ(10, awemeLIZJ2);
            Intrinsics.checkNotNullExpressionValue(jSONObjectLIZ, "getRequestIdAndOrderJsonObject(...)");
            try {
                jSONObjectLIZ.put("display", "dual");
                jSONObjectLIZ.put("style", "text");
                jSONObjectLIZ.put("author_id", C16EO.LIZJ(awemeLIZJ2));
                jSONObjectLIZ.put("request_id", C16EO.LJJIIZ(10, awemeLIZJ2));
                Long lLJIJJ = C16EO.LJIJJ(awemeLIZJ2);
                Intrinsics.checkNotNullExpressionValue(lLJIJJ, "getMusicId(...)");
                jSONObjectLIZ.put("music_id", lLJIJJ.longValue());
                jSONObjectLIZ.put(MiPushMessage.KEY_CONTENT, C16EO.LJII(awemeLIZJ2));
                jSONObjectLIZ.put("display", "dual");
                if (!TextUtils.isEmpty(C16EO.LJJIFFI(awemeLIZJ2))) {
                    jSONObjectLIZ.put("poi_id", C16EO.LJJIFFI(awemeLIZJ2));
                }
                if (C16EO.LJJJJJ("poi_page")) {
                    jSONObjectLIZ.put("poi_type", C16EO.LJJII(awemeLIZJ2));
                    jSONObjectLIZ.put("poi_channel", "");
                    jSONObjectLIZ.put("city_info", C16EO.LJI());
                    jSONObjectLIZ.put("distance_info", C16EO.LJIIIZ(awemeLIZJ2));
                }
                jSONObjectLIZ.put("is_photo", C16EO.LJIILLIIL(awemeLIZJ2));
                jSONObjectLIZ.put("order", getPosition());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dit.p.com3.poi171", "hm", "org/json/JSONException", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
            MobClickHelper.onEvent(getContext(), "show", "poi_page", awemeLIZJ2.getAid(), 0L, jSONObjectLIZ);
            ShowVideoMetricsEvent showVideoMetricsEvent = new ShowVideoMetricsEvent();
            showVideoMetricsEvent.LIZJ = "poi_page";
            showVideoMetricsEvent.LJIJJLI(10, awemeLIZJ2);
            showVideoMetricsEvent.LJJIIJ = "dual";
            PoiBundle poiBundle = this.v;
            if (poiBundle != null) {
                str = poiBundle.from;
            } else {
                str = null;
            }
            showVideoMetricsEvent.LJJIJIL = str;
            showVideoMetricsEvent.LJJIL = "xiang_guang_shi_ping";
            showVideoMetricsEvent.post();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dit.p.com3.poi171", "com_ss_android_ugc_aweme_dito_poi_component_PoiCityFeedDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiCityFeedDitoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.K = new ALambdaS515S0200000_42(context, this, 45);
        this.L = new ALambdaS515S0200000_42(this, context, 44);
    }
}
