package com.ss.android.ugc.aweme.live.hostbusiness;

import O.O;
import X.C19EI;
import X.C19EV;
import X.C19FI;
import X.C19FM;
import X.C19FP;
import X.C19G7;
import X.C19G8;
import X.C19GB;
import X.C19GC;
import X.C19GD;
import X.C19GE;
import X.C21551219Fr;
import X.C2249061Cth;
import X.C912940Zkv;
import X.InterfaceC21543919Cw;
import X.InterfaceC2266941DhR;
import X.InterfaceC923230a1W;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS131S0100000_44;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.event.ISendCommentEvent;
import com.bytedance.android.livesdk.event.SendTextEvent;
import com.bytedance.android.livesdkapi.ILiveMiscService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.AdLiveWindowSession;
import com.ss.android.ugc.aweme.ad.DragRelativeLayout;
import com.ss.android.ugc.aweme.ad.LiveAdCardWebViewHolderImpl;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.commercialize.service.SendTrackServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.live.api.ILiveAdComponentApi;
import com.ss.android.ugc.aweme.live.api.ILiveAdGroupPhotoApi;
import com.ss.android.ugc.aweme.live.model.LiveAdComponentResp;
import com.ss.android.ugc.aweme.live_ad.model.LiveAdItem;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppService;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class LiveAdHostLiteService implements C19FI {
    public ILiveAdComponentApi liveAdComponentApi;

    @Override // X.C19FI
    public C19EI getAdLogService() {
        return new C19EI() { // from class: X.12Wm
            @Override // X.C19EI
            public final void onEventV3(String str, Map<String, String> map) {
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str, map, "com.ss.android.ugc.aweme.ad.AdLogServiceImpl", "com.ss.android.ugc.aweme.ad.AdLogServiceImpl", "onEventV3", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
            }

            @Override // X.C19EI
            public void onV1AdEvent(Context context, String tag, String label, JSONObject extJson, String creativeId, long j) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(extJson, "extJson");
                Intrinsics.checkNotNullParameter(creativeId, "creativeId");
                FeedRawAdLogServiceImpl.LJLLI().onV1AdEvent(context, tag, label, extJson, creativeId, Long.valueOf(j));
            }
        };
    }

    @Override // X.C19FI
    public InterfaceC21543919Cw getAdTrackService() {
        return new InterfaceC21543919Cw() { // from class: X.19Cv
            @Override // X.InterfaceC21543919Cw
            public final void LIZ(List list, Long l, String str) {
                long jLongValue;
                ISendTrackService iSendTrackServiceLJIIIIZZ = C21400218iD.LJIIIIZZ();
                UrlModel urlModel = new UrlModel();
                urlModel.setUrlList(list);
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                ((SendTrackServiceImpl) iSendTrackServiceLJIIIIZZ).LJ(urlModel, str, jLongValue);
            }
        };
    }

    @Override // X.C19FI
    public Context getApplicationContext() {
        return AppContextManager.INSTANCE.getApplicationContext();
    }

    public C19GE getImageViewHolder() {
        return new C19GE() { // from class: X.19G9
        };
    }

    @Override // X.C19FI
    public C19FM getLiveAdCardWebViewHolder() {
        return new LiveAdCardWebViewHolderImpl();
    }

    @Override // X.C19FI
    public C19EV getLiveWindowSessionHolder() {
        return new C19EV() { // from class: X.0BPf
            public DragRelativeLayout LIZ;
            public AdLiveWindowSession LIZIZ;
            public InterfaceC291870BPi LIZJ;

            @Override // X.C19EV
            public final void LIZIZ() {
                Lazy lazy = ServiceCache.LIZ;
                ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService();
                if (liveService != null) {
                    liveService.pauseLivePlayController();
                }
            }

            @Override // X.C19EV
            public final void LIZLLL() {
                Lazy lazy = ServiceCache.LIZ;
                ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true)).getLiveService();
                if (liveService != null) {
                    liveService.resumeLivePlayController();
                }
            }

            @Override // X.C19EV
            public final void onPause() {
                ILivePlayerClient iLivePlayerClientLIZ;
                AdLiveWindowSession adLiveWindowSession = this.LIZIZ;
                if (adLiveWindowSession != null && (iLivePlayerClientLIZ = adLiveWindowSession.LIZ()) != null) {
                    iLivePlayerClientLIZ.stop(adLiveWindowSession.LIZ.getContext());
                }
            }

            @Override // X.C19EV
            public final void release() {
                InterfaceC291870BPi interfaceC291870BPi = this.LIZJ;
                if (interfaceC291870BPi != null) {
                    interfaceC291870BPi.LIZ(false);
                }
                AdLiveWindowSession adLiveWindowSession = this.LIZIZ;
                if (adLiveWindowSession != null) {
                    adLiveWindowSession.LIZLLL();
                }
                this.LIZIZ = null;
            }

            @Override // X.C19EV
            public final void onResume() {
                String string;
                AdLiveWindowSession adLiveWindowSession = this.LIZIZ;
                if (adLiveWindowSession != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(adLiveWindowSession.LIZIZ(), adLiveWindowSession.LJFF);
                    Context context = adLiveWindowSession.LIZ.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C0ZP5 c0zp5 = adLiveWindowSession.LJII;
                    Room room = adLiveWindowSession.LJI;
                    if (room == null || (string = Long.valueOf(room.getRoomId()).toString()) == null) {
                        string = "";
                    }
                    adLiveWindowSession.LJFF = new LivePlayerView(context, C284040Axz.LIZ(c0zp5, string));
                    adLiveWindowSession.LIZIZ().addView(adLiveWindowSession.LJFF);
                    LivePlayerView livePlayerView = adLiveWindowSession.LJFF;
                    if (livePlayerView != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(livePlayerView, new RelativeLayout.LayoutParams(-1, -1));
                    }
                    adLiveWindowSession.LIZJ();
                }
            }

            @Override // X.C19EV
            public final DragRelativeLayout LIZ(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                View viewInflate = View.inflate(context, R.layout.__res_0x7f0d2219, null);
                Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ad.DragRelativeLayout");
                DragRelativeLayout dragRelativeLayout = (DragRelativeLayout) viewInflate;
                this.LIZ = dragRelativeLayout;
                if (dragRelativeLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    return null;
                }
                return dragRelativeLayout;
            }

            @Override // X.C19EV
            public final void LIZJ(final InterfaceC291870BPi interfaceC291870BPi) {
                Room currentRoom;
                String string;
                ILiveService liveService;
                ILiveRoomService iLiveRoomServiceRoomService;
                DragRelativeLayout dragRelativeLayout = this.LIZ;
                DragRelativeLayout dragRelativeLayout2 = null;
                if (dragRelativeLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    dragRelativeLayout = null;
                }
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(dragRelativeLayout, R.id.ssc);
                DragRelativeLayout dragRelativeLayout3 = this.LIZ;
                if (dragRelativeLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    dragRelativeLayout3 = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(dragRelativeLayout3, R.id.i_5_res_0x7f0a3fa9);
                Intrinsics.checkNotNull(viewGroup);
                DragRelativeLayout dragRelativeLayout4 = this.LIZ;
                if (dragRelativeLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                    dragRelativeLayout4 = null;
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                Lazy lazy = ServiceCache.LIZ;
                final AdLiveWindowSession adLiveWindowSession = new AdLiveWindowSession(viewGroup, dragRelativeLayout4, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, true));
                this.LIZIZ = adLiveWindowSession;
                ILiveSDKService iLiveSDKService = adLiveWindowSession.LIZLLL;
                if (iLiveSDKService != null && (liveService = iLiveSDKService.getLiveService()) != null && (iLiveRoomServiceRoomService = liveService.roomService()) != null) {
                    currentRoom = iLiveRoomServiceRoomService.getCurrentRoom();
                } else {
                    currentRoom = null;
                }
                adLiveWindowSession.LJI = currentRoom;
                Context context = adLiveWindowSession.LIZ.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C0ZP5 c0zp5 = adLiveWindowSession.LJII;
                Room room = adLiveWindowSession.LJI;
                if (room == null || (string = Long.valueOf(room.getRoomId()).toString()) == null) {
                    string = "";
                }
                adLiveWindowSession.LJFF = new LivePlayerView(context, C284040Axz.LIZ(c0zp5, string));
                adLiveWindowSession.LIZIZ.setVisibility(0);
                ViewGroup.LayoutParams layoutParams = adLiveWindowSession.LIZ.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = 1;
                    layoutParams.height = 1;
                }
                adLiveWindowSession.LIZIZ().addView(adLiveWindowSession.LJFF);
                LivePlayerView livePlayerView = adLiveWindowSession.LJFF;
                if (livePlayerView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(livePlayerView, new RelativeLayout.LayoutParams(-1, -1));
                }
                TimonTransmit.android_view_View_post(adLiveWindowSession.LIZ, new Runnable() { // from class: X.0B49
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0B48 c0b48;
                        adLiveWindowSession.LIZJ();
                        AdLiveWindowSession adLiveWindowSession2 = adLiveWindowSession;
                        Room room2 = adLiveWindowSession2.LJI;
                        if (room2 != null && (c0b48 = adLiveWindowSession2.LJIIIZ) != null) {
                            c0b48.LIZ(room2.getId());
                        }
                    }
                });
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(adLiveWindowSession.LIZJ, new ACListenerS43S0100000_6(adLiveWindowSession, 409));
                AdLiveWindowSession adLiveWindowSession2 = this.LIZIZ;
                if (adLiveWindowSession2 != null) {
                    adLiveWindowSession2.LJIIIZ = new C0B48() { // from class: X.0BPh
                        @Override // X.C0B48
                        public final void LIZ(long j) {
                            InterfaceC291870BPi interfaceC291870BPi2 = interfaceC291870BPi;
                            if (interfaceC291870BPi2 != null) {
                                interfaceC291870BPi2.onShow();
                            }
                        }

                        @Override // X.C0B48
                        public final void LIZIZ(long j) {
                            InterfaceC291870BPi interfaceC291870BPi2 = interfaceC291870BPi;
                            if (interfaceC291870BPi2 != null) {
                                interfaceC291870BPi2.onClick();
                            }
                        }

                        @Override // X.C0B48
                        public final void LIZJ(long j) {
                            InterfaceC291870BPi interfaceC291870BPi2 = interfaceC291870BPi;
                            if (interfaceC291870BPi2 != null) {
                                interfaceC291870BPi2.onClickClose();
                            }
                        }
                    };
                }
                DragRelativeLayout dragRelativeLayout5 = this.LIZ;
                if (dragRelativeLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                } else {
                    dragRelativeLayout2 = dragRelativeLayout5;
                }
                dragRelativeLayout2.setCallback(new InterfaceC291540BOb() { // from class: X.0BPg
                    @Override // X.InterfaceC291540BOb
                    public final void LIZ(boolean z) {
                        InterfaceC291870BPi interfaceC291870BPi2 = interfaceC291870BPi;
                        if (interfaceC291870BPi2 != null) {
                            interfaceC291870BPi2.LIZ(z);
                        }
                    }
                });
                this.LIZJ = interfaceC291870BPi;
            }
        };
    }

    @Override // X.C19FI
    public boolean isDigHole(Context context) {
        ILiveMiscService iLiveMiscServiceLIZJ;
        InterfaceC2266941DhR statusBarAdapterHelper;
        if (context == null || (iLiveMiscServiceLIZJ = C912940Zkv.LIZJ()) == null || (statusBarAdapterHelper = iLiveMiscServiceLIZJ.getStatusBarAdapterHelper()) == null || !statusBarAdapterHelper.isDigHole(context)) {
            return false;
        }
        return true;
    }

    public String setLaunchModeHostStask(String str) {
        SchemaInfo.Builder builder = new SchemaInfo.Builder(str);
        builder.launchMode(SchemaInfo.LaunchMode.HOST_STACK);
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild != null) {
            return schemaInfoBuild.toSchema();
        }
        return null;
    }

    private final String decodeAdParams(String str) throws UnsupportedEncodingException {
        String strDecode;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Uri uri = Uri.parse(str);
        try {
            strDecode = URLDecoder.decode(str, "UTF-8");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.hos2.liv302", "decadp", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
        }
        if (BdpApiUtils.isMicroAppSchema(strDecode)) {
            return Uri.parse(O.C("start_page://", uri.getQueryParameter("start_page"))).getQueryParameter("ad_params");
        }
        if (BdpApiUtils.isMicroGameSchema(strDecode)) {
            String queryParameter = uri.getQueryParameter("query");
            if (!TextUtils.isEmpty(queryParameter)) {
                return URLDecoder.decode(new JSONObject(queryParameter).optString("ad_params"), "UTF-8");
            }
        }
        return "";
    }

    @Override // X.C19FI
    public Bundle getCommonAdWebBundle(C19FP adInfo) {
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        Bundle bundle = new Bundle();
        bundle.putString("url", adInfo.LIZLLL);
        bundle.putString("bundle_web_title", adInfo.LJ);
        bundle.putLong("ad_id", adInfo.LIZ);
        bundle.putLong("aweme_creative_id", adInfo.LIZ);
        bundle.putString("bundle_download_app_log_extra", adInfo.LIZIZ);
        bundle.putString("group_id", String.valueOf(adInfo.LIZJ));
        bundle.putBoolean("bundle_forbidden_jump", true);
        if (!TextUtils.isEmpty(null)) {
            bundle.putString("bundle_download_url", null);
            bundle.putString("bundle_web_url", adInfo.LIZLLL);
            bundle.putBoolean("bundle_is_from_app_ad", true);
            bundle.putString("aweme_package_name", null);
            bundle.putString("bundle_download_app_name", null);
        }
        bundle.putString("ad_js_url", SharePrefCache.inst().getJsActlogUrl().getCache());
        return bundle;
    }

    @Override // X.C19FI
    public Bundle getDownloadGamePromoteBundle(Bundle params) throws NumberFormatException {
        long j;
        boolean z;
        int iHashCode;
        Intrinsics.checkNotNullParameter(params, "params");
        Bundle bundle = new Bundle();
        bundle.putString("url", params.getString("web_url"));
        bundle.putString("bundle_web_title", params.getString("web_title"));
        String string = params.getString("creative_id");
        long jHashCode = 0;
        if (string != null) {
            j = Long.parseLong(string);
        } else {
            j = 0;
        }
        bundle.putLong("ad_id", j);
        bundle.putString("aweme_creative_id", params.getString("creative_id"));
        bundle.putString("group_id", params.getString("group_id"));
        bundle.putBoolean("bundle_forbidden_jump", true);
        bundle.putString("ad_type", "live_landing_page");
        bundle.putString("bundle_download_app_log_extra", params.getString("log_extra"));
        bundle.putString("compliance_data", params.getString("compliance_data"));
        String string2 = params.getString("creative_id");
        if (string2 != null && string2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            String string3 = params.getString("web_url");
            if (string3 != null) {
                jHashCode = string3.hashCode();
            }
            bundle.putLong("ad_id", Math.abs(jHashCode));
            String string4 = params.getString("web_url");
            if (string4 != null) {
                iHashCode = string4.hashCode();
            } else {
                iHashCode = 0;
            }
            bundle.putString("aweme_creative_id", String.valueOf(Math.abs(iHashCode)));
            bundle.putBoolean("is_ad", false);
        } else {
            bundle.putBoolean("is_ad", true);
        }
        if (!TextUtils.isEmpty(params.getString("download_url"))) {
            bundle.putString("bundle_download_url", params.getString("download_url"));
            bundle.putBoolean("bundle_is_from_app_ad", true);
            bundle.putString("aweme_package_name", params.getString("pkg_name"));
            bundle.putString("bundle_download_app_name", params.getString("name"));
            bundle.putString("bundle_open_url", params.getString("open_url"));
            bundle.putString("bundle_web_url", params.getString("web_url"));
            if (TextUtils.isEmpty(params.getString("log_extra"))) {
                bundle.putString("bundle_download_app_log_extra", params.getString("log_extra"));
            }
        }
        bundle.putString("ad_js_url", SharePrefCache.inst().getJsActlogUrl().getCache());
        return bundle;
    }

    public C19GD getActivityOnKeyDownListener(Activity activity, C19GC listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return new C19G8(activity);
    }

    public void sendV3Log(String str, Bundle bundle) {
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, bundle, "com.ss.android.ugc.aweme.live.hostbusiness.LiveAdHostLiteService", "com.ss.android.ugc.aweme.live.hostbusiness.LiveAdHostLiteService", "sendV3Log", "(Ljava/lang/String;Landroid/os/Bundle;)V", "0");
    }

    @Override // X.C19FI
    public boolean open(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        C2249061Cth.LIZLLL();
        return C2249061Cth.LJFF.LJIIJJI(context, url);
    }

    @Override // X.C19FI
    public boolean startAdsAppActivity(Context context, String openUrl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        return AdOpenUtilsService.LIZ().startAdsAppActivity(context, openUrl);
    }

    @Override // X.C19FI
    public Bundle getDownloadAdWebBundle(JSONObject cardData, C19FP adInfo) {
        String strOptString;
        int iHashCode;
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        Intrinsics.checkNotNullParameter(adInfo, "adInfo");
        Bundle bundle = new Bundle();
        JSONObject jSONObjectOptJSONObject = cardData.optJSONObject("app_data");
        bundle.putString("url", adInfo.LIZLLL);
        bundle.putString("bundle_web_title", adInfo.LJ);
        bundle.putLong("ad_id", adInfo.LIZ);
        bundle.putString("aweme_creative_id", String.valueOf(adInfo.LIZ));
        bundle.putString("group_id", String.valueOf(adInfo.LIZJ));
        bundle.putBoolean("bundle_forbidden_jump", true);
        bundle.putString("ad_type", "live_landing_page");
        bundle.putString("bundle_download_app_log_extra", cardData.optString("log_extra"));
        bundle.putString("compliance_data", cardData.optString("compliance_data"));
        long jHashCode = 0;
        if (adInfo.LIZ == 0) {
            String str = adInfo.LIZLLL;
            if (str != null) {
                jHashCode = str.hashCode();
            }
            bundle.putLong("ad_id", Math.abs(jHashCode));
            String str2 = adInfo.LIZLLL;
            if (str2 != null) {
                iHashCode = str2.hashCode();
            } else {
                iHashCode = 0;
            }
            bundle.putString("aweme_creative_id", String.valueOf(Math.abs(iHashCode)));
            bundle.putBoolean("is_ad", false);
        } else {
            bundle.putBoolean("is_ad", true);
        }
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString("download_url");
        } else {
            strOptString = null;
        }
        if (!TextUtils.isEmpty(strOptString)) {
            bundle.putString("bundle_download_url", jSONObjectOptJSONObject.optString("download_url"));
            bundle.putBoolean("bundle_is_from_app_ad", true);
            bundle.putString("aweme_package_name", jSONObjectOptJSONObject.optString("pkg_name"));
            bundle.putString("bundle_download_app_name", jSONObjectOptJSONObject.optString("name"));
            bundle.putString("bundle_open_url", jSONObjectOptJSONObject.optString("open_url"));
            bundle.putString("bundle_web_url", cardData.optString("web_url"));
            if (TextUtils.isEmpty(adInfo.LIZIZ)) {
                bundle.putString("bundle_download_app_log_extra", jSONObjectOptJSONObject.optString("log_extra"));
            }
        }
        bundle.putString("ad_js_url", SharePrefCache.inst().getJsActlogUrl().getCache());
        return bundle;
    }

    public void preloadMiniApp(String str, String str2, Integer num) {
        if (!TextUtils.isEmpty(str)) {
            IMiniAppService service = MiniAppServiceProxy.inst().getService();
            if (service != null) {
                service.preloadMiniApp(str);
                return;
            }
            return;
        }
        if (!TextUtils.isEmpty(str2) && num != null) {
            IMiniAppService service2 = MiniAppServiceProxy.inst().getService();
            if (service2 == null) {
                return;
            }
            service2.preloadMiniApp(str2, num.intValue());
            return;
        }
        IMiniAppService service3 = MiniAppServiceProxy.inst().getService();
        if (service3 == null) {
            return;
        }
        service3.preloadMiniApp("");
    }

    @Override // X.C19FI
    public Boolean openMiniApp(Context context, String str, boolean z, C19G7 c19g7) throws JSONException {
        String str2;
        Object objCreateFailure;
        String str3;
        String str4;
        boolean z2;
        String str5;
        boolean z3;
        String str6;
        boolean z4;
        String str7;
        boolean z5;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        SchemaInfo.Builder builder = new SchemaInfo.Builder(str);
        if (z) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("normal_height_split_rate", "0.7");
            builder.customField("launch_config", jSONObject);
            builder.launchMode(SchemaInfo.LaunchMode.HOST_STACK);
        }
        String schema = null;
        if (c19g7 != null) {
            str2 = c19g7.LJIIIZ;
        } else {
            str2 = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            JSONObject jSONObject2 = new JSONObject();
            if (c19g7 != null) {
                str18 = c19g7.LJIIIZ;
            } else {
                str18 = null;
            }
            jSONObject2.put("live_url", str18);
            if (c19g7 != null) {
                str19 = c19g7.LJIIJ;
            } else {
                str19 = null;
            }
            jSONObject2.put("live_user_avatar", str19);
            if (c19g7 != null) {
                str20 = c19g7.LJIIJJI;
            } else {
                str20 = null;
            }
            jSONObject2.put("live_user_name", str20);
            builder.customField("live_info", jSONObject2);
        }
        if (!TextUtils.isEmpty(decodeAdParams(str))) {
            try {
                objCreateFailure = new JSONObject(decodeAdParams(str));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.hos2.liv302", "opmiapp", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            JSONObject jSONObject3 = (JSONObject) objCreateFailure;
            if (jSONObject3 == null) {
                jSONObject3 = new JSONObject();
            }
            jSONObject3.putOpt("is_half_page", Boolean.valueOf(z));
            builder.customField("ad_params", jSONObject3);
        }
        builder.customField("from_live", true);
        if (c19g7 != null) {
            str3 = c19g7.LIZJ;
        } else {
            str3 = null;
        }
        if (!TextUtils.isEmpty(str3)) {
            if (c19g7 == null || (str17 = c19g7.LIZJ) == null) {
                str17 = "";
            }
            builder.scene(str17);
        }
        if (c19g7 != null && (str16 = c19g7.LJ) != null && !TextUtils.isEmpty(str16)) {
            builder.bdpLogLaunchFrom(str16);
        }
        if (c19g7 != null && (str15 = c19g7.LJFF) != null && !TextUtils.isEmpty(str15)) {
            builder.bdpLogLocation(str15);
        }
        if (c19g7 != null) {
            str4 = c19g7.LJIIIIZZ;
        } else {
            str4 = null;
        }
        boolean z6 = false;
        if (str4 != null && str4.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!(!z2)) {
            str4 = null;
        }
        if (str4 != null) {
            builder.bdpLogField("room_id", str4);
        }
        if (c19g7 != null) {
            str5 = c19g7.LJIIL;
        } else {
            str5 = null;
        }
        if (str5 != null && str5.length() != 0) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!(!z3)) {
            str5 = null;
        }
        if (str5 != null) {
            builder.bdpLogField("request_id", str5);
        }
        if (c19g7 != null) {
            str6 = c19g7.LJIILIIL;
        } else {
            str6 = null;
        }
        if (str6 != null && str6.length() != 0) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!(!z4)) {
            str6 = null;
        }
        if (str6 != null) {
            builder.bdpLogField("enter_from_merge", str6);
        }
        if (c19g7 != null) {
            str7 = c19g7.LJIILJJIL;
        } else {
            str7 = null;
        }
        if (str7 != null && str7.length() != 0) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!(!z5)) {
            str7 = null;
        }
        if (str7 != null) {
            builder.bdpLogField("enter_method", str7);
        }
        if (c19g7 != null) {
            str8 = c19g7.LJIILL;
        } else {
            str8 = null;
        }
        if (str8 == null || str8.length() == 0) {
            z6 = true;
        }
        if (!(true ^ z6)) {
            str8 = null;
        }
        if (str8 != null) {
            builder.bdpLogField("action_type", str8);
        }
        ExtraParams.Builder builder2 = new ExtraParams.Builder();
        if (c19g7 != null) {
            str9 = c19g7.LIZ;
        } else {
            str9 = null;
        }
        builder2.position(str9);
        if (c19g7 != null) {
            str10 = c19g7.LIZIZ;
        } else {
            str10 = null;
        }
        builder2.enterFrom(str10);
        if (c19g7 != null) {
            str11 = c19g7.LIZJ;
        } else {
            str11 = null;
        }
        builder2.scene(str11);
        if (c19g7 != null) {
            str12 = c19g7.LJII;
        } else {
            str12 = null;
        }
        builder2.groupId(str12);
        if (c19g7 != null) {
            str13 = c19g7.LIZLLL;
        } else {
            str13 = null;
        }
        builder2.subScene(str13);
        if (c19g7 != null) {
            str14 = c19g7.LJI;
        } else {
            str14 = null;
        }
        builder2.openFrom(str14);
        ExtraParams extraParamsBuild = builder2.build();
        IMiniAppService service = MiniAppServiceProxy.inst().getService();
        if (service == null) {
            return null;
        }
        SchemaInfo schemaInfoBuild = builder.build();
        if (schemaInfoBuild != null) {
            schema = schemaInfoBuild.toSchema();
        }
        return Boolean.valueOf(service.openMiniApp(context, schema, extraParamsBuild));
    }

    @Override // X.C19FI
    public void sendSuccessfulParticipationRequest(Context context, long j, LiveAdItem liveAdItem, boolean z) {
        Observable<BaseResponse> observableRequestSuccessfulParticipation;
        Observable<BaseResponse> observableSubscribeOn;
        Observable<BaseResponse> observableObserveOn;
        ILiveMiscService iLiveMiscServiceLIZJ;
        InterfaceC923230a1W rxBus;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(liveAdItem, "liveAdItem");
        if (!z) {
            DmtToast.makePositiveToast(context, context.getResources().getString(R.string.__res_0x7f115203)).show();
            return;
        }
        List<C21551219Fr> liveComponent = liveAdItem.getLiveComponent();
        C21551219Fr c21551219Fr = null;
        if (liveComponent != null) {
            for (C21551219Fr c21551219Fr2 : liveComponent) {
                if (c21551219Fr2.LJI() == 1) {
                    c21551219Fr = c21551219Fr2;
                }
            }
            if (c21551219Fr != null) {
                String strLJFF = c21551219Fr.LJFF();
                Integer numValueOf = Integer.valueOf(c21551219Fr.LIZ());
                StringBuilder sb = StringBuilderCache.get();
                sb.append(AccountProxyService.userService().getCurUserId());
                sb.append(strLJFF);
                String strMd5Hex = DigestUtils.md5Hex(StringBuilderCache.release(sb));
                if (!TextUtils.isEmpty(strLJFF) && !TextUtils.isEmpty(strMd5Hex) && numValueOf != null && numValueOf.intValue() == 2) {
                    ILiveAdGroupPhotoApi iLiveAdGroupPhotoApi = (ILiveAdGroupPhotoApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(ILiveAdGroupPhotoApi.class);
                    if (!TextUtils.isEmpty(c21551219Fr.LIZIZ()) && (iLiveMiscServiceLIZJ = C912940Zkv.LIZJ()) != null && (rxBus = iLiveMiscServiceLIZJ.getRxBus()) != null) {
                        String strLIZIZ = c21551219Fr.LIZIZ();
                        if (strLIZIZ == null) {
                            strLIZIZ = "";
                        }
                        rxBus.LIZ(new SendTextEvent(strLIZIZ, ISendCommentEvent.Sender.Lottery, MapsKt__MapsKt.emptyMap(), null, null, false, 48));
                    }
                    DmtToast.makePositiveToast(context, context.getResources().getString(R.string.__res_0x7f115202)).show();
                    if (iLiveAdGroupPhotoApi != null && (observableRequestSuccessfulParticipation = iLiveAdGroupPhotoApi.requestSuccessfulParticipation(strLJFF, String.valueOf(j), numValueOf.intValue(), strMd5Hex)) != null && (observableSubscribeOn = observableRequestSuccessfulParticipation.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                        observableObserveOn.subscribe(new AConsumerS131S0100000_44((Function1) AFLambdaS403S0000000_44.get$arr$(167), 57), new AConsumerS131S0100000_44((Function1) AFLambdaS377S0000000_19.get$arr$(396), 57));
                    }
                }
            }
        }
    }

    public void requestCommerceComponent(String str, long j, String str2, String str3, C19GB c19gb) {
        Observable<LiveAdComponentResp> observableRequestLiveAdComponent;
        Observable<LiveAdComponentResp> observableSubscribeOn;
        Observable<LiveAdComponentResp> observableObserveOn;
        if (this.liveAdComponentApi == null) {
            this.liveAdComponentApi = (ILiveAdComponentApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(ILiveAdComponentApi.class);
        }
        ILiveAdComponentApi iLiveAdComponentApi = this.liveAdComponentApi;
        if (iLiveAdComponentApi != null && (observableRequestLiveAdComponent = iLiveAdComponentApi.requestLiveAdComponent(str, j, str2, str3)) != null && (observableSubscribeOn = observableRequestLiveAdComponent.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            observableObserveOn.subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(c19gb, 145), 57), new AConsumerS131S0100000_44((Function1) new ALambdaS928S0100000_44(c19gb, 146), 57));
        }
    }
}
