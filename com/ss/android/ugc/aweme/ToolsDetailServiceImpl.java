package com.ss.android.ugc.aweme;

import O.O;
import X.AbstractC1023460cdB;
import X.AbstractC1338620kpV;
import X.AbstractC547890LUa;
import X.C0LMC;
import X.C1336150klW;
import X.C1336320kln;
import X.C1338580kpR;
import X.C1338720kpf;
import X.C1338760kpj;
import X.C20690415r1;
import X.C20722815wF;
import X.C433190Gry;
import X.C562600LvD;
import X.C699860RQn;
import X.InterfaceC1326460kVt;
import X.InterfaceC1336340klp;
import X.InterfaceC1668680tPr;
import X.InterfaceC21598119Xs;
import X.InterfaceC414700G7t;
import Y.AContinuationS661S0100000_9;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.interceptor.IInterceptor;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.anchor.MovieTagFeedsAnchor;
import com.ss.android.ugc.aweme.anchor.StickerFeedsAnchor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor;
import com.ss.android.ugc.aweme.base.ui.anchor.template.TemplateAnchorConfig;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.template_effect.LPPEffectHideModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.template_effect.LPPEffectPinModule;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.material.detailoperation.VegaDetailBottomView;
import com.ss.android.ugc.aweme.material.ui.MaterialDetailActivity;
import com.ss.android.ugc.aweme.panel.CleanInspireFeedPanel;
import com.ss.android.ugc.aweme.panel.MarqueeView2;
import com.ss.android.ugc.aweme.panel.prop.PropDetailFeedPanel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.serviceimpl.ProfileTemplateManagerImpl;
import com.ss.android.ugc.aweme.serviceimpl.ToolsDetailDiffDefaultServiceImpl;
import com.ss.android.ugc.aweme.serviceimpl.ToolsDetailDiffService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.share.ShareDependServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.model.MatchDonateResult;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tabs.effect.EffectDesignerProfileReworkManager;
import com.ss.android.ugc.aweme.tabs.effect.api.EffectApi;
import com.ss.android.ugc.aweme.tabs.effect.api.EffectApiManager;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.tools_detail.ToolsDetailRouteServiceImpl;
import com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService;
import com.ss.android.ugc.aweme.tools_detail.common.utils.ToolsDetailCache;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class ToolsDetailServiceImpl implements ToolsDetailService {
    public static volatile ToolsDetailServiceImpl LIZIZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(52));

    public static ToolsDetailServiceImpl LJJIJ() {
        if (LIZIZ == null) {
            synchronized (ToolsDetailServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ToolsDetailServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final boolean LJIIIZ() {
        Lazy lazy = EffectDesignerProfileReworkManager.LIZ;
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final InterfaceC1336340klp LIZLLL() {
        return C1338580kpR.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final Object LJII() {
        return new AbstractC547890LUa() { // from class: X.0LuK
            @Override // X.AbstractC547890LUa
            public final C0LUY LIZLLL(InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return new BaseDetailBottomOperation(managerContext) { // from class: X.0LuI
                    @Override // X.C0LUY
                    public final int getLayoutId() {
                        return R.layout.__res_0x7f0d0b5a;
                    }

                    @Override // X.C0LUY
                    public final String getTag() {
                        return "VideoCutDetailBottomOperation";
                    }

                    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
                    public final AbstractC550300LbN LIZLLL() {
                        View view = this.LIZIZ;
                        if (view != null) {
                            return new ViewOnClickListenerC1325380kU9(view, this.LIZ);
                        }
                        return null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(managerContext);
                        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                    }
                };
            }

            @Override // X.C0LUZ
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                if (!Intrinsics.areEqual(param.getFrom(), "from_video_cut_detail") && !Intrinsics.areEqual(param.getMusicFeedEnterFrom(), "jianying_mv_try_feed")) {
                    return false;
                }
                return true;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final InterfaceC1668680tPr LJIIIIZZ() {
        return new CleanInspireFeedPanel();
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final Object LJIILIIL() {
        return new AbstractC547890LUa() { // from class: X.0Lbo
            @Override // X.AbstractC547890LUa
            public final C0LUY LIZLLL(InterfaceC550250LbI managerContext) {
                Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                return new BaseDetailBottomOperation(managerContext) { // from class: X.0Lbn
                    @Override // X.C0LUY
                    public final int getLayoutId() {
                        return R.layout.__res_0x7f0d0b56;
                    }

                    @Override // X.C0LUY
                    public final String getTag() {
                        return "VegaDetailBottomOperation";
                    }

                    @Override // com.ss.android.ugc.aweme.feed.bottombar.components.BaseDetailBottomOperation
                    public final AbstractC550300LbN LIZLLL() {
                        View view = this.LIZIZ;
                        if (view != null) {
                            return new VegaDetailBottomView(view, this.LIZ);
                        }
                        return null;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(managerContext);
                        Intrinsics.checkNotNullParameter(managerContext, "managerContext");
                    }
                };
            }

            @Override // X.C0LUZ
            public final boolean LIZ(Aweme aweme, FeedParam param) {
                Intrinsics.checkNotNullParameter(param, "param");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Set<String> set = C554260Lhl.LIZ;
                return C554260Lhl.LIZ.contains(param.getEnterFrom());
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final void LIZ() {
        SmartRouter.addInterceptor(new IInterceptor() { // from class: X.0kfO
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final /* synthetic */ String getName() {
                return getClass().getName();
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                String host;
                Uri uri;
                if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                    host = uri.getHost();
                } else {
                    host = null;
                }
                return Intrinsics.areEqual(host, "stickers");
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                Uri uri;
                FragmentActivity fragmentActivity;
                String path;
                AVMusic aVMusic;
                List<String> listSplit;
                String[] strArr;
                Map map;
                Map map2;
                boolean z = false;
                if (context == null || routeIntent == null || (uri = routeIntent.getUri()) == null) {
                    return false;
                }
                String path2 = uri.getPath();
                if (path2 != null && StringsKt__StringsKt.contains$default((CharSequence) path2, (CharSequence) "/detail", false, 2, (Object) null)) {
                    Intent extra = routeIntent.getExtra();
                    String stringExtra = extra.getStringExtra("enter_from");
                    String stringExtra2 = extra.getStringExtra("preset_track_params_for_events");
                    if (!TextUtils.isEmpty(stringExtra2)) {
                        try {
                            map = (Map) GsonUtil.getGson().fromJson(stringExtra2, new TypeToken<Map<String, ? extends Map<String, ? extends String>>>() { // from class: X.0882
                            }.getType());
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ro.int2.sti41", "ointrou", "java/lang/Exception", ProfileManager.VERSION);
                            map = null;
                        }
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", stringExtra);
                        if (map != null && (map2 = (Map) map.get("enter_prop_detail")) != null) {
                            for (Map.Entry entry : map2.entrySet()) {
                                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
                            }
                        }
                        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).monitorService().provideMobService().onEventV3("enter_prop_detail", eventMapBuilderNewBuilder.builder());
                    }
                }
                Activity validTopActivity = ActivityStack.getValidTopActivity();
                if (validTopActivity instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) validTopActivity;
                } else {
                    fragmentActivity = null;
                }
                String stringExtra3 = routeIntent.getExtra().getStringExtra("is_feed_video_anchor");
                if (stringExtra3 == null) {
                    stringExtra3 = "0";
                }
                if (!C817120Vul.LIZIZ(fragmentActivity, stringExtra3) || C1238770iES.LIZ(context)) {
                    return false;
                }
                Intent extra2 = routeIntent.getExtra();
                Intrinsics.checkNotNullExpressionValue(extra2, "getExtra(...)");
                if (C817120Vul.LIZ(C544300LGf.LIZJ(extra2)) || (path = uri.getPath()) == null || !StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) "/detail", false, 2, (Object) null)) {
                    return false;
                }
                Intent extra3 = routeIntent.getExtra();
                Intrinsics.checkNotNull(extra3);
                String strLIZJ = C1326250kVY.LIZJ(extra3);
                String stringExtra4 = extra3.getStringExtra("extra_log_pb");
                Uri uri2 = (Uri) extra3.getParcelableExtra("extra_uri_data");
                String stringExtra5 = extra3.getStringExtra("extra_music_from");
                String strLIZIZ = C1332340kfN.LIZIZ(extra3, uri2);
                Serializable serializableExtra = extra3.getSerializableExtra("sticker_music");
                if (serializableExtra instanceof AVMusic) {
                    aVMusic = (AVMusic) serializableExtra;
                } else {
                    aVMusic = null;
                }
                Serializable serializableExtra2 = extra3.getSerializableExtra("music_model");
                String stringExtra6 = extra3.getStringExtra("previous_page");
                String stringExtra7 = extra3.getStringExtra("style_info_extra");
                String stringExtra8 = extra3.getStringExtra("extra_customized_prop");
                if (stringExtra8 == null) {
                    stringExtra8 = "";
                }
                boolean booleanExtra = extra3.getBooleanExtra("extra_is_ai_creation_sticker", false);
                int intExtra = extra3.getIntExtra("activity_video_type", -1);
                if (C817120Vul.LIZ(C544300LGf.LIZJ(extra3))) {
                    return false;
                }
                ArrayList<String> stringArrayListExtra = extra3.getStringArrayListExtra("extra_stickers");
                if (stringArrayListExtra == null || stringArrayListExtra.isEmpty()) {
                    stringArrayListExtra = new ArrayList<>();
                    String stringExtra9 = extra3.getStringExtra("id");
                    if (StringUtilsKt.isNonNullOrEmpty(stringExtra9) && stringExtra9 != null && (listSplit = new Regex(Constants.ACCEPT_TIME_SEPARATOR_SP).split(stringExtra9, 0)) != null && (strArr = (String[]) listSplit.toArray(new String[0])) != null) {
                        for (String str : strArr) {
                            if (StringUtilsKt.isNonNullOrEmpty(str)) {
                                stringArrayListExtra.add(str);
                            }
                        }
                    }
                    if (stringArrayListExtra.isEmpty()) {
                        String lastPathSegment = uri.getLastPathSegment();
                        if (!Intrinsics.areEqual("detail", lastPathSegment) && !Intrinsics.areEqual("0", lastPathSegment)) {
                            stringArrayListExtra.add(lastPathSegment);
                        }
                    }
                    if (stringArrayListExtra.isEmpty()) {
                        return false;
                    }
                    z = false;
                }
                Bundle bundleLIZ = C1332390kfS.LIZ(extra3);
                if (bundleLIZ == null) {
                    return z;
                }
                ToolsDetailRouteServiceImpl.LJI().LJ(C1332340kfN.LIZ(stringArrayListExtra, strLIZJ, stringExtra5, strLIZIZ, stringExtra4, aVMusic, serializableExtra2, stringExtra6, bundleLIZ, stringExtra8, Boolean.valueOf(booleanExtra), Integer.valueOf(intExtra), stringExtra7));
                return true;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final boolean LIZJ() {
        return ((Boolean) TemplateAnchorConfig.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final InterfaceC1326460kVt LJIIJJI() {
        Lazy<ProfileTemplateManagerImpl> lazy = ProfileTemplateManagerImpl.LIZ;
        return ProfileTemplateManagerImpl.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final boolean LJIJJ() {
        return ABManager.getInstance().getBooleanValue(true, "cut_same_template_detail_page_show_shoot_same_button", 31744, false);
    }

    public static ToolsDetailService LJJIJIIJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ToolsDetailService.class, false);
        if (serviceFromMap != null) {
            return (ToolsDetailService) serviceFromMap;
        }
        return LJJIJ();
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final List<String> LJJII() {
        List<String> list = C1338720kpf.LIZ;
        List<String> list2 = (List) ABManager.getInstance().getValueSafely(true, "music_feed_panel_white_list", 31744, List.class, C1338720kpf.LIZ);
        if (list2 == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list2;
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final boolean LJIIJ(InterfaceC21598119Xs interfaceC21598119Xs) {
        return interfaceC21598119Xs instanceof StickerFeedsAnchor;
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final boolean LJIIL(InterfaceC21598119Xs interfaceC21598119Xs) {
        return interfaceC21598119Xs instanceof MovieTagFeedsAnchor;
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final boolean LJFF(String str) {
        return C699860RQn.LJIILJJIL(str, "half_customized");
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final InterfaceC1668680tPr LJI(Bundle bundle) {
        return new C1336320kln(bundle);
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final View LJIJI(View view) {
        return C1338760kpj.LIZ(view);
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final boolean LJJIIJZLJL(C0LMC panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        return panel instanceof C1336320kln;
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final void setListModelForMemoryStation(AbstractC1023460cdB<?, ?> model) {
        Intrinsics.checkNotNullParameter(model, "model");
        C562600LvD.LIZ = model;
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final InterfaceC1668680tPr LJIILL(final Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return new AbstractC1338620kpV(bundle) { // from class: X.0ket
            public final String P2;
            public final UrlModel T2;
            public final FeedParam V2;
            public final Bundle o3;

            @Override // X.AbstractC1338620kpV, X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
            public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
                C1024360ced.LIZ(this, j, j2, str);
            }

            @Override // X.AbstractC1338620kpV
            public final void u(View view) {
                ToolsExternalBusinessServiceImpl.LJJJJZI().LJJJI(getActivity(), getCurrentAweme(), this.V2, this.o3).LIZ(new C1332050keu("mv_page", "mv_page", "mv_feed"));
            }

            {
                FeedParam feedParam;
                this.o3 = bundle;
                bundle.getString("id", "");
                bundle.getString("feed_data_movie_group_id", "");
                bundle.getString("track_params");
                this.P2 = bundle.getString("mv_name");
                bundle.getString("mv_id");
                bundle.getInt("mv_type");
                this.T2 = (UrlModel) bundle.getSerializable("mv_icon");
                Serializable serializable = bundle.getSerializable("feed_param");
                if (serializable instanceof FeedParam) {
                    feedParam = (FeedParam) serializable;
                } else {
                    feedParam = null;
                }
                this.V2 = feedParam;
            }

            @Override // X.AbstractC1338620kpV
            public final View z(RelativeLayout relativeLayout) throws Throwable {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d0b3c, relativeLayout, false);
                FrescoHelper.LJIIJJI(this.T2, (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rlp));
                MarqueeView2 marqueeView2 = (MarqueeView2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ih7);
                String string = getContext().getResources().getString(R.string.__res_0x7f112fc6);
                if (AvOutsideServiceImpl.LIZ().abTestService().abCutsameNameText() == 1) {
                    string = getContext().getResources().getString(R.string.__res_0x7f112fc7);
                }
                String string2 = getContext().getResources().getString(R.string.__res_0x7f1160cf, this.P2, string);
                marqueeView2.setText(string2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(marqueeView2.getViewTreeObserver(), new ViewTreeObserverOnGlobalLayoutListenerC1332010keq(this, marqueeView2, string2));
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vpt)).setText(R.string.__res_0x7f1123f5);
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final InterfaceC1668680tPr LJIJJLI(final Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return new AbstractC1338620kpV(bundle) { // from class: X.0kep
            public final String P2;
            public final String T2;
            public final String V2;
            public final UrlModel o3;

            @Override // X.AbstractC1338620kpV, X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
            public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
                C1024360ced.LIZ(this, j, j2, str);
            }

            {
                UrlModel urlModel;
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                Intrinsics.checkNotNullExpressionValue(bundle.getString("id", ""), "getString(...)");
                Intrinsics.checkNotNullExpressionValue(bundle.getString("feed_data_movie_group_id", ""), "getString(...)");
                String string = bundle.getString("solo_ktv_song_name", "");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                this.T2 = string;
                String string2 = bundle.getString("solo_ktv_author_name", "");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                this.V2 = string2;
                this.P2 = bundle.getString("solo_ktv_song_id", "");
                Serializable serializable = bundle.getSerializable("solo_ktv_song_icon");
                this.o3 = (!(serializable instanceof UrlModel) || (urlModel = (UrlModel) serializable) == null) ? new UrlModel() : urlModel;
            }

            @Override // X.AbstractC1338620kpV
            public final void u(View view) {
                Long lValueOf;
                String str;
                try {
                    str = this.P2;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pa.sol10", "clbut", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (str != null) {
                    lValueOf = Long.valueOf(Long.parseLong(str));
                } else {
                    lValueOf = null;
                }
                SmartRoute smartRoute = new SmartRoute(getContext());
                smartRoute.withUrl("sslocal://webcast_enter_solo_ktv?source=solo_ktv_detail_bottom&top_song_id=" + lValueOf);
                smartRoute.open();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
                eventMapBuilderNewBuilder.appendParam("enter_from", "solo_ktv_detail_bottom");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_solo_ktv_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.panel.SoloKtvSongFeedPanel", "com.ss.android.ugc.aweme.panel.SoloKtvSongFeedPanel", "clickButton", "(Landroid/view/View;)V", "0");
            }

            @Override // X.AbstractC1338620kpV
            public final View z(RelativeLayout relativeLayout) throws Throwable {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d0b4d, relativeLayout, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                FrescoHelper.LJIIJJI(this.o3, (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rlp));
                MarqueeView2 marqueeView2 = (MarqueeView2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ih7);
                new StringBuilder();
                String strC = O.C(this.T2, " - ", this.V2);
                marqueeView2.setText(strC);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(marqueeView2.getViewTreeObserver(), new ViewTreeObserverOnGlobalLayoutListenerC1332010keq(this, marqueeView2, strC));
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
                eventMapBuilderNewBuilder.appendParam("enter_from", "solo_ktv_detail_bottom");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_solo_ktv_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.panel.SoloKtvSongFeedPanel", "com.ss.android.ugc.aweme.panel.SoloKtvSongFeedPanel", "onCreateBottom", "(Landroid/widget/RelativeLayout;)Landroid/view/View;", "0");
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final boolean LJJIFFI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        Lazy lazy = EffectDesignerProfileReworkManager.LIZ;
        if (user.getVerificationType() != 3 && user.getVerificationType() != 5 && !user.isEffectArtist()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final boolean LJJI(Aweme aweme) {
        AnchorInfo anchorInfo;
        String extra;
        boolean z;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!((Boolean) TemplateAnchorConfig.LIZ.getValue()).booleanValue() && (anchorInfo = aweme.getAnchorInfo()) != null && (extra = anchorInfo.getExtra()) != null) {
            try {
                if (new JSONObject(extra).optInt("mv_type") != 14) {
                    z = true;
                } else {
                    z = false;
                }
                ToolsLogUtil.i(C433190Gry.LIZIZ, "MovieTagFeedsAnchor", "supportAnchor " + z + ' ' + extra);
                return z;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.an.mov8", "supanc", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
                    Result.m1865boximpl(objCreateFailure);
                }
            }
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final void LJIL(InterfaceC21598119Xs interfaceC21598119Xs, int i) {
        StickerFeedsAnchor stickerFeedsAnchor;
        if ((interfaceC21598119Xs instanceof StickerFeedsAnchor) && (stickerFeedsAnchor = (StickerFeedsAnchor) interfaceC21598119Xs) != null) {
            stickerFeedsAnchor.H0 = i;
        }
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final InterfaceC1668680tPr LJJIIZ(FeedParam feedParam, Bundle bundle) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return new PropDetailFeedPanel(feedParam, bundle);
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final InterfaceC1668680tPr LJJIIZI(FeedParam feedParam, Bundle bundle) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        return new C1336150klW(feedParam, bundle);
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final void LIZIZ(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.setClass(context, MaterialDetailActivity.class);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final boolean LJIILJJIL(Context context, String str) {
        ToolsDetailDiffService toolsDetailDiffServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ToolsDetailDiffService.class, false);
        if (serviceFromMap != null) {
            toolsDetailDiffServiceLIZIZ = (ToolsDetailDiffService) serviceFromMap;
        } else {
            toolsDetailDiffServiceLIZIZ = ToolsDetailDiffDefaultServiceImpl.LIZIZ();
        }
        toolsDetailDiffServiceLIZIZ.LIZ().getClass();
        return false;
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final boolean LJIJ(Aweme aweme, String str) {
        if (aweme == null) {
            return false;
        }
        Aweme awemeLJJLI = ShareDependServiceImpl.LJJLIIIJ().LJJLI(aweme);
        if (!C20722815wF.LIZIZ.LJFF(new C20690415r1(awemeLJJLI, "feed交互区合拍"))) {
            return false;
        }
        if ((awemeLJJLI.getGuideBtnType() != 3 && awemeLJJLI.getGuideBtnType() != 4) || !TextUtils.equals(str, "homepage_hot") || awemeLJJLI.isAd()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final BaseFeedsAnchor LJIIZILJ(ViewGroup parent, Activity activity, String str) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new MovieTagFeedsAnchor(parent, activity, str);
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final BaseFeedsAnchor LJJ(ViewGroup parent, Activity activity, String str) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new StickerFeedsAnchor(parent, activity, str);
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final void LJJIII(String effectId, boolean z, LPPEffectPinModule callback) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Lazy lazy = EffectApiManager.LIZ;
        ((EffectApi.API) EffectApiManager.LIZ.getValue()).pinEffectToTop(effectId, z ? 1 : 0).continueWith(new AContinuationS661S0100000_9(callback, 0));
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final void LJJIIJ(String effectId, boolean z, LPPEffectHideModule callback) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Lazy lazy = EffectApiManager.LIZ;
        ((EffectApi.API) EffectApiManager.LIZ.getValue()).hideEffect(effectId, z ? 1 : 0).continueWith(new AContinuationS661S0100000_9(callback, 0));
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final Dialog LJIILLIIL(AbsActivity activity, String str, MatchDonateResult matchDonateResult) {
        Boolean boolValueOf;
        Integer status;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (matchDonateResult == null || activity.isFinishing() || str == null || !StringUtilsKt.isNonNullOrEmpty(str)) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("welfare_");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        Lazy lazy = ToolsDetailCache.LIZ;
        if (Boolean.FALSE instanceof Integer) {
            boolValueOf = (Boolean) Integer.valueOf(((Keva) ToolsDetailCache.LIZ.getValue()).getInt(strRelease, 0));
        } else {
            boolValueOf = Boolean.valueOf(((Keva) ToolsDetailCache.LIZ.getValue()).getBoolean(strRelease, false));
        }
        if (!boolValueOf.booleanValue() || (status = matchDonateResult.getStatus()) == null || status.intValue() != 2) {
            return null;
        }
        DmtDialog.Builder builder = new DmtDialog.Builder(activity);
        builder.setTitle(R.string.__res_0x7f112248);
        builder.setMessage(R.string.__res_0x7f112247);
        builder.setPositiveButton(R.string.__res_0x7f1125ef, new DialogInterface.OnClickListener() { // from class: X.0kpg
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        return builder.create().showDmtDialog();
    }

    @Override // com.ss.android.ugc.aweme.tools_detail.api.ToolsDetailService
    public final void LJ(String effectId, String awemeId, boolean z, InterfaceC414700G7t callback) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Lazy lazy = EffectApiManager.LIZ;
        ((EffectApi.API) EffectApiManager.LIZ.getValue()).setEffectCover(effectId, awemeId, z ? 1 : 0).continueWith(new AContinuationS661S0100000_9(callback, 0));
    }
}
