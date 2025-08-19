package com.ss.android.ugc.aweme.payment.service;

import X.C1108310eq2;
import X.C1460105gq;
import X.C1690790tzW;
import X.C1692890u2u;
import X.C1693220u3R;
import X.C1693230u3S;
import X.C1693240u3T;
import X.C1693620u45;
import X.C1694360u5H;
import X.C1697090u9g;
import X.C967520bAx;
import X.InterfaceC1297420jl3;
import X.InterfaceC1672340tVl;
import X.InterfaceC2332408yF;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.ies.xbridge.XReadableArray;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.exp.PaymentVideoRefreshOptimize;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.payment.adcharge.ADChargeAPI;
import com.ss.android.ugc.aweme.payment.adcharge.PlayletDetailGuideResponse;
import com.ss.android.ugc.aweme.payment.adcharge.PlayletIAATaskExperiment;
import com.ss.android.ugc.aweme.payment.adcharge.PlayletIAATaskUtils;
import com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService;
import com.ss.android.ugc.aweme.payment.experiment.FeedPaymentSegmentDistributeExperiment;
import com.ss.android.ugc.aweme.payment.experiment.PlayletSpringFestivalSetting;
import com.ss.android.ugc.aweme.payment.feed.PaymentVideoDelegate;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.PayStatus;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.VideoType;
import com.ss.android.ugc.aweme.payment.guide.PaymentPaySuccessGuideUtil;
import com.ss.android.ugc.aweme.payment.popup.PopupInfoManager;
import com.ss.android.ugc.aweme.playlet.api.CampaignAdExtra;
import com.ss.android.ugc.playerkit.model.MediaError;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes28.dex */
public final class PaymentUtilsService implements IPaymentUtilsService {
    public static volatile PaymentUtilsService LIZ;

    public static PaymentUtilsService LJJII() {
        if (LIZ == null) {
            synchronized (PaymentUtilsService.class) {
                if (LIZ == null) {
                    LIZ = new PaymentUtilsService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final void LJIJI() {
        List<String> list = C1692890u2u.LJIIIZ;
        ALog.i("AutoOpenPayPageChecker", "stopOpenPayPage");
        C1692890u2u.LJIIJJI = false;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final void LJIJJ() {
        LJIJI();
        int i = C1692890u2u.LJIILIIL;
        if (i > 0) {
            C1692890u2u.LJIILIIL = i - 1;
        } else {
            C1692890u2u.LJIIL--;
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final boolean LJIJJLI() {
        IAccountUserService iAccountUserServiceUserService;
        Lazy lazy = PlayletIAATaskUtils.LIZ;
        if (!((Boolean) PlayletIAATaskExperiment.LIZ.getValue()).booleanValue() || (iAccountUserServiceUserService = AccountProxyService.userService()) == null || !iAccountUserServiceUserService.isLogin()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final boolean LJIILIIL() {
        IAccountUserService iAccountUserServiceUserService;
        Lazy lazy = PlayletIAATaskUtils.LIZ;
        boolean z = ((Keva) lazy.getValue()).getBoolean("has_iaa_task_dialog_showed", false);
        long j = ((Keva) lazy.getValue()).getLong("iaa_task_dialog_last_show_time", 0L);
        int intValue = 3;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "playlet_iaa_task_interval", 31744, 3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.adc.pla71", "gint6", "java/lang/Exception", ProfileManager.VERSION);
        }
        long j2 = intValue * 24 * 60 * 60 * 1000;
        if ((z && System.currentTimeMillis() - j <= j2) || !((Boolean) PlayletIAATaskExperiment.LIZ.getValue()).booleanValue() || (iAccountUserServiceUserService = AccountProxyService.userService()) == null || !iAccountUserServiceUserService.isLogin()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final Object LJIIIZ(String str) {
        return PopupInfoManager.LIZIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final void LJIIIIZZ(String awemeId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        C1690790tzW.LIZ(awemeId);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final boolean LJIIJ(Object obj) {
        VideoItemParams videoItemParams;
        if ((obj instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) obj) != null) {
            return C1693230u3S.LIZ(videoItemParams);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final JsEventSubscriber LJJ(final C1693620u45 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return new JsEventSubscriber(listener) { // from class: X.0u4C
            public final InterfaceC1693990u4g a;

            {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.a = listener;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v2, types: [X.0u47] */
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Map<String, Object> map;
                List<Integer> listLIZ;
                List<Object> arrayList;
                String string;
                LinkedHashMap linkedHashMap;
                Object obj;
                C1693940u4b c1693640u47;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceiveJsEvent param=");
                XReadableMap params = jsEvent.getParams();
                List arrayList2 = null;
                if (params != null) {
                    map = params.toMap();
                } else {
                    map = null;
                }
                sb.append(map);
                ALog.i("GiftPaymentRefreshSubscribe", StringBuilderCache.release(sb));
                XReadableMap params2 = jsEvent.getParams();
                if (params2 == null) {
                    c1693640u47 = new C1693640u47();
                } else {
                    C1693940u4b c1693940u4b = new C1693940u4b();
                    c1693940u4b.LIZ = params2.getInt("status");
                    c1693940u4b.LIZIZ = params2.getString("a_id");
                    c1693940u4b.LJIILIIL = params2.getString("event_id");
                    c1693940u4b.LJIIZILJ = params2.getString("content_id");
                    c1693940u4b.LIZLLL = params2.getInt("order_type");
                    c1693940u4b.LIZJ = params2.getInt("video_type");
                    c1693940u4b.LJ = params2.getString("container_id");
                    XReadableArray array = params2.getArray("unlock_episodes");
                    if (array != null) {
                        arrayList2 = array.toList();
                    }
                    if (!(arrayList2 instanceof List) || arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    c1693940u4b.LJFF = arrayList2;
                    C1692840u2p c1692840u2pLIZ = PaymentVideoRefreshOptimize.LIZ();
                    if (c1692840u2pLIZ != null && (listLIZ = c1692840u2pLIZ.LIZ()) != null && listLIZ.contains(Integer.valueOf(VideoType.AWEME.getType()))) {
                        XReadableArray array2 = params2.getArray("unlock_items");
                        if (array2 == null || (arrayList = array2.toList()) == null) {
                            arrayList = new ArrayList<>();
                        }
                        for (Object obj2 : arrayList) {
                            List<String> list = c1693940u4b.LJIILL;
                            if (TypeIntrinsics.isMutableList(list) && list != null) {
                                if (!(obj2 instanceof LinkedHashMap) || (linkedHashMap = (LinkedHashMap) obj2) == null || (obj = linkedHashMap.get("a_id")) == null || (string = obj.toString()) == null) {
                                    string = "";
                                }
                                list.add(string);
                            }
                        }
                    }
                    c1693940u4b.LJIILLIIL = params2.getString("order_id");
                    c1693940u4b.LJIILJJIL = params2.getString("log_extra");
                    c1693640u47 = c1693940u4b;
                }
                int i = c1693640u47.LIZ;
                if (i != 0) {
                    if (i != 1) {
                        c1693640u47.LJIIJJI = "fe";
                        if (i == PayStatus.SUCCESS.getType()) {
                            ALog.i("GiftPaymentRefreshSubscribe", "onReceiveJsEvent paid success");
                            C1695620u7J.LIZIZ.LJIL(c1693640u47, "fe");
                            this.a.Ws0(c1693640u47);
                            return;
                        } else {
                            ALog.i("GiftPaymentRefreshSubscribe", "onReceiveJsEvent paid failed");
                            if (c1693640u47.LIZ == PayStatus.TIME_OUT.getType()) {
                                C1695620u7J.LIZIZ.LJIL(c1693640u47, "fe");
                            }
                            this.a.Vv0(c1693640u47);
                            return;
                        }
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onReceiveJsEvent status ");
                    sb2.append(i);
                    sb2.append(" 取消领取好友券");
                    ALog.i("GiftPaymentRefreshSubscribe", StringBuilderCache.release(sb2));
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onReceiveJsEvent status ");
                sb3.append(i);
                sb3.append(" 领取好友券失败");
                ALog.i("GiftPaymentRefreshSubscribe", StringBuilderCache.release(sb3));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final Object LJII(String str) {
        if (str != null) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) PopupInfoManager.LIZIZ;
            if (linkedHashMap.get(str) != null) {
                return linkedHashMap.get(str);
            }
        }
        return ((LinkedHashMap) PopupInfoManager.LIZIZ).get("");
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final boolean LJJIFFI(Aweme aweme) {
        if (FeedPaymentSegmentDistributeExperiment.LIZ() && !TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn()) {
            if (C1693220u3R.LIZIZ(aweme) || C1693220u3R.LIZ(aweme)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final boolean LIZJ(String str) {
        Integer num;
        if (str != null && str.length() != 0) {
            Map<String, Integer> map = C1693220u3R.LIZ;
            if (map.containsKey(str) && (num = (Integer) ((LinkedHashMap) map).get(str)) != null && num.intValue() > 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final int LJ(String str) {
        boolean z;
        int iIntValue;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return -1;
        }
        Map<String, Integer> map = C1693220u3R.LIZ;
        if (map.containsKey(str)) {
            Integer num = (Integer) ((LinkedHashMap) map).get(str);
            map.put(str, -1);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getRecordProgress for aid=");
            sb.append(str);
            sb.append(",In hasPayedMap, progress=");
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            sb.append(iIntValue);
            ALog.i("PreviewPlayHelper", StringBuilderCache.release(sb));
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getRecordProgress for aid=");
        sb2.append(str);
        sb2.append(", defaultTime, progress=");
        sb2.append(-1);
        ALog.i("PreviewPlayHelper", StringBuilderCache.release(sb2));
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final void LJIIZILJ(String str, String str2) {
        C1690790tzW.LIZLLL(str, null, str2);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final void LJIILJJIL(String str, InterfaceC2332408yF callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        PopupInfoManager.LIZ(str, callback);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final boolean LJI(Aweme aweme, MediaError mediaError) {
        if (mediaError != null && aweme != null && mediaError.errorCode == -203) {
            if ((aweme.getSeriesPaidStatus() == 2 || aweme.getSeriesPaidStatus() == 3) && C967520bAx.LIZ(aweme.getAid())) {
                if (aweme.isSeriesAweme() || aweme.isMixAweme()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final boolean LJIJ(Aweme aweme, String str) {
        String seriesTabInsertType;
        if (!TextUtils.equals(str, "homepage_playlet_stream") && !TextUtils.equals(str, "playlet_center_page_stream")) {
            return false;
        }
        if (aweme != null) {
            seriesTabInsertType = aweme.getSeriesTabInsertType();
        } else {
            seriesTabInsertType = null;
        }
        if (!TextUtils.equals(seriesTabInsertType, "this_episode") && !TextUtils.equals(seriesTabInsertType, "next_episode")) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final boolean LJIILLIIL(Context context, String enterFrom) {
        C1693240u3T c1693240u3T;
        C1693240u3T c1693240u3T2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (Intrinsics.areEqual(enterFrom, "playlet") && PopupInfoManager.LJ != 2) {
            try {
                long jLJI = SharedPrefHelper.LIZJ(context, "Popup_Controller").LJI("SeriesAwemeEnter", -1L);
                ALog.i(PopupInfoManager.LIZLLL, "getNeedShowPopupCouponFirst nextPopupTime:" + jLJI);
                if ((jLJI * 1000 < System.currentTimeMillis() || ((c1693240u3T2 = (C1693240u3T) PlayletSpringFestivalSetting.LIZIZ.getValue()) != null && c1693240u3T2.LIZJ())) && (c1693240u3T = (C1693240u3T) PlayletSpringFestivalSetting.LIZIZ.getValue()) != null && c1693240u3T.LIZ()) {
                    return true;
                }
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.po.pop22", "gneespopcou1fir", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00bd  */
    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIIL(int r9, com.ss.android.ugc.aweme.feed.model.Aweme r10) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.service.PaymentUtilsService.LJIIL(int, com.ss.android.ugc.aweme.feed.model.Aweme):int");
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final InterfaceC1297420jl3 LJIILL(Aweme aweme, FeedParam feedParam, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1694360u5H(aweme, feedParam, context);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final InterfaceC1672340tVl LJJI(Fragment fragment, Object obj, Context context) {
        VideoItemParams videoItemParams;
        if (obj instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) obj;
        } else {
            videoItemParams = null;
        }
        return new PaymentVideoDelegate(fragment, videoItemParams, context);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final void LIZIZ(Activity activity, Fragment fragment, boolean z) {
        int i;
        if (activity != null && fragment != null) {
            if (z) {
                i = 2;
            } else {
                i = 1;
            }
            C1460105gq c1460105gq = new C1460105gq(1, i);
            PaymentPaySuccessGuideUtil.LIZ.getClass();
            PaymentPaySuccessGuideUtil.LIZIZ(activity, fragment, "", c1460105gq);
        }
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final void LJIIJJI(Aweme aweme, TicketEntrance ticketEntrance, VideoItemParams videoItemParams) {
        String type;
        String eventType = null;
        if (!(videoItemParams instanceof VideoItemParams)) {
            videoItemParams = null;
        }
        Map<String, String> mapLIZIZ = C1108310eq2.LIZ(aweme, videoItemParams).LIZIZ();
        mapLIZIZ.put("load_type", "buy_panel");
        if (ticketEntrance == null || (type = ticketEntrance.getType()) == null) {
            type = "";
        }
        mapLIZIZ.put("ticket_entrance", type);
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        }
        C1697090u9g.LJIILJJIL(eventType, "ce_ent_bill_client_preload_use_status", mapLIZIZ, aweme, null);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final void LJFF(Aweme aweme, String str, String eventName, Map param) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(param, "param");
        C1690790tzW.LIZIZ(aweme, str, eventName, null, param);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final void LIZLLL(Aweme aweme, String enterFrom, String previousPage, String str) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        C1690790tzW.LIZJ(aweme, enterFrom, previousPage, str, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00c4 A[PHI: r3
      0x00c4: PHI (r3v6 float) = (r3v5 float), (r3v13 float) binds: [B:53:0x00c1, B:37:0x0094] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00fc A[PHI: r8
      0x00fc: PHI (r8v2 long) = (r8v1 long), (r8v6 long) binds: [B:68:0x00f8, B:14:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIL(com.ss.android.ugc.aweme.feed.model.Aweme r16, android.widget.SeekBar r17, java.lang.String r18, com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Integer> r19) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.service.PaymentUtilsService.LJIL(com.ss.android.ugc.aweme.feed.model.Aweme, android.widget.SeekBar, java.lang.String, com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData):int");
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final void LIZ(Aweme aweme, Object obj, boolean z, long j, long j2, int i, String errorMsg) {
        VideoItemParams videoItemParams;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        String eventType = null;
        if (obj instanceof VideoItemParams) {
            videoItemParams = (VideoItemParams) obj;
        } else {
            videoItemParams = null;
        }
        Map<String, String> mapLIZIZ = C1108310eq2.LIZ(aweme, videoItemParams).LIZIZ();
        mapLIZIZ.put("load_type", "buy_panel");
        mapLIZIZ.put("load_status", String.valueOf(z ? 1 : 0));
        mapLIZIZ.put("load_duration", String.valueOf(j));
        mapLIZIZ.put("receive_length", String.valueOf(j2));
        mapLIZIZ.put("error_code", String.valueOf(i));
        mapLIZIZ.put("error_msg", errorMsg);
        if (videoItemParams != null) {
            eventType = videoItemParams.getEventType();
        }
        C1697090u9g.LJIILJJIL(eventType, "ce_ent_bill_client_preload_status", mapLIZIZ, aweme, null);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final Observable<PlayletDetailGuideResponse> getPlayletDetailGuide(String spuId, String contentId, long j, String str, long j2, int i, CampaignAdExtra campaignAdExtra, long j3, int i2) {
        Intrinsics.checkNotNullParameter(spuId, "spuId");
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        Object value = ADChargeAPI.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((ADChargeAPI.API) value).getPlayletDetailGuide(spuId, contentId, j, str, j2, i, campaignAdExtra, j3, i2);
    }
}
