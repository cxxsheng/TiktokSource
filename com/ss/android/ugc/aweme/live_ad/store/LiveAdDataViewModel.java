package com.ss.android.ugc.aweme.live_ad.store;

import O.O;
import X.C0UNI;
import X.C1561390qco;
import X.C1561400qcp;
import X.C1561420qcr;
import X.C1569890qqW;
import X.C1569900qqX;
import X.C1569930qqa;
import X.C19FN;
import X.C19FO;
import X.C19FU;
import X.C19GG;
import X.C19GO;
import X.C20549915Mo;
import X.C21426618mT;
import X.C21550219Fh;
import X.C21550619Fl;
import X.C21550819Fn;
import X.C21550919Fo;
import X.C21551219Fr;
import X.C21552919Gi;
import X.C953120anj;
import X.InterfaceC21551019Fp;
import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.preload.session.AdPreloadSession;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.IAdLandPagePreloadService;
import com.ss.android.ugc.aweme.ad.preload.PreloadAdWebHelper;
import com.ss.android.ugc.aweme.commercialize.exp.FeedAdLandPageExp;
import com.ss.android.ugc.aweme.commercialize.exp.FeedOrangeLandPagePreload;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.live_ad.LiveAdOuterService;
import com.ss.android.ugc.aweme.live_ad.model.LiveAdItem;
import com.ss.android.ugc.aweme.live_ad.model.LiveNativeSiteConfig;
import com.ss.android.ugc.aweme.live_ad.store.LiveAdDataViewModel;
import com.ss.android.ugc.aweme.setting.AdAnchorChannelPreloadList;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS928S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class LiveAdDataViewModel extends ViewModel {
    public static final /* synthetic */ int g = 0;
    public MutableLiveData<LiveAdItem> a;
    public MutableLiveData<C19FN> b;
    public MutableLiveData<C21551219Fr> c;
    public final List<C0UNI> d = new ArrayList();
    public UpdateDataFrom e = UpdateDataFrom.NONE;
    public String f;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class UpdateDataFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UpdateDataFrom[] $VALUES;
        public static final UpdateDataFrom BACKEND;
        public static final UpdateDataFrom NONE;
        public static final UpdateDataFrom REQUEST;

        public static EnumEntries<UpdateDataFrom> getEntries() {
            return $ENTRIES;
        }

        public static UpdateDataFrom[] values() {
            return (UpdateDataFrom[]) $VALUES.clone();
        }

        static {
            UpdateDataFrom updateDataFrom = new UpdateDataFrom("NONE", 0);
            NONE = updateDataFrom;
            UpdateDataFrom updateDataFrom2 = new UpdateDataFrom("BACKEND", 1);
            BACKEND = updateDataFrom2;
            UpdateDataFrom updateDataFrom3 = new UpdateDataFrom("REQUEST", 2);
            REQUEST = updateDataFrom3;
            UpdateDataFrom[] updateDataFromArr = {updateDataFrom, updateDataFrom2, updateDataFrom3};
            $VALUES = updateDataFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(updateDataFromArr);
        }

        public static UpdateDataFrom valueOf(String str) {
            return (UpdateDataFrom) Enum.valueOf(UpdateDataFrom.class, str);
        }

        public UpdateDataFrom(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class UpdateDataType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UpdateDataType[] $VALUES;
        public static final UpdateDataType BottomRightCard;
        public static final UpdateDataType Lottery;

        public static EnumEntries<UpdateDataType> getEntries() {
            return $ENTRIES;
        }

        public static UpdateDataType[] values() {
            return (UpdateDataType[]) $VALUES.clone();
        }

        static {
            UpdateDataType updateDataType = new UpdateDataType("Lottery", 0);
            Lottery = updateDataType;
            UpdateDataType updateDataType2 = new UpdateDataType("BottomRightCard", 1);
            BottomRightCard = updateDataType2;
            UpdateDataType[] updateDataTypeArr = {updateDataType, updateDataType2};
            $VALUES = updateDataTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(updateDataTypeArr);
        }

        public static UpdateDataType valueOf(String str) {
            return (UpdateDataType) Enum.valueOf(UpdateDataType.class, str);
        }

        public UpdateDataType(String str, int i) {
        }
    }

    public final MutableLiveData<LiveAdItem> Zk1() {
        if (this.a == null) {
            this.a = new MutableLiveData<>();
        }
        return this.a;
    }

    public final void cl1(UpdateDataType updateDataType, C19FN c19fn) {
        Iterator<C0UNI> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().LIZ(updateDataType);
        }
        if (updateDataType == UpdateDataType.BottomRightCard) {
            C21552919Gi.LJ = false;
            if (this.b == null) {
                this.b = new MutableLiveData<>();
            }
            MutableLiveData<C19FN> mutableLiveData = this.b;
            if (mutableLiveData != null) {
                mutableLiveData.setValue(c19fn);
            }
        }
    }

    public final void dl1(LiveAdItem liveAdItem, UpdateDataFrom dataFrom) {
        C21551219Fr c21551219Fr;
        Intrinsics.checkNotNullParameter(dataFrom, "dataFrom");
        if (liveAdItem != null) {
            List<C21551219Fr> liveComponent = liveAdItem.getLiveComponent();
            C19FN c19fn = null;
            if (liveComponent != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : liveComponent) {
                    if (((C21551219Fr) obj).LJI() == 1) {
                        arrayList.add(obj);
                    }
                }
                if ((!arrayList.isEmpty()) && (c21551219Fr = (C21551219Fr) arrayList.get(0)) != null) {
                    if (c21551219Fr.LJII() - c21551219Fr.LIZJ() > 0) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        c21551219Fr.LJIIJ = jCurrentTimeMillis;
                        c21551219Fr.LJIIJ = jCurrentTimeMillis + ((c21551219Fr.LJII() - c21551219Fr.LIZJ()) * 1000);
                        cl1(UpdateDataType.Lottery, null);
                        if (this.c == null) {
                            this.c = new MutableLiveData<>();
                        }
                        MutableLiveData<C21551219Fr> mutableLiveData = this.c;
                        if (mutableLiveData != null) {
                            mutableLiveData.setValue(c21551219Fr);
                        }
                    }
                    Map<String, C19FN> cardsInfo = liveAdItem.getCardsInfo();
                    if (cardsInfo == null || cardsInfo.isEmpty()) {
                        return;
                    }
                }
            }
            if (liveAdItem.getCardsInfo() != null) {
                Map<String, C19FN> cardsInfo2 = liveAdItem.getCardsInfo();
                if (cardsInfo2 != null) {
                    c19fn = cardsInfo2.get("6");
                }
                cl1(UpdateDataType.BottomRightCard, c19fn);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update livedata from = ");
            sb.append(dataFrom);
            AdALogHelper.LIZIZ("LiveAdDataViewModel", StringBuilderCache.release(sb));
            if (this.e == UpdateDataFrom.NONE) {
                this.e = dataFrom;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("firstDataFrom = ");
                sb2.append(this.e);
                AdALogHelper.LIZIZ("LiveAdDataViewModel", StringBuilderCache.release(sb2));
            }
            AdALogHelper.LIZIZ("LiveAdDataViewModel", "update viewModel adItem...");
            MutableLiveData<LiveAdItem> mutableLiveDataZk1 = Zk1();
            if (mutableLiveDataZk1 != null) {
                mutableLiveDataZk1.setValue(liveAdItem);
            }
        }
    }

    public static LiveAdItem bl1(long j, String str) {
        int size;
        LiveAdItem liveAdItem;
        Map<String, C19FN> cardsInfo;
        String lynxScheme;
        String strLIZ;
        int iIntValue;
        String strLJIILJJIL;
        String str2;
        Integer num;
        C21426618mT.LIZ("直播间小风车", "解析获取到的数据");
        if (TextUtils.isEmpty(str)) {
            AdALogHelper.LIZIZ("LiveAdDataViewModel", "parse response, liveAdItemStr is empty");
            return null;
        }
        try {
            C21550219Fh c21550219Fh = (C21550219Fh) GsonHelper.get().fromJson(str, new TypeToken<C21550219Fh>() { // from class: X.19Fm
            }.getType());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parse response, adItems size = ");
            List<LiveAdItem> listLIZ = c21550219Fh.LIZ();
            if (listLIZ != null) {
                size = listLIZ.size();
            } else {
                size = 0;
            }
            sb.append(size);
            AdALogHelper.LIZIZ("LiveAdDataViewModel", StringBuilderCache.release(sb));
            if (c21550219Fh.LIZ() == null || !(!r0.isEmpty())) {
                return null;
            }
            C19FU c19fu = C19FO.LIZ;
            List<LiveAdItem> listLIZ2 = c21550219Fh.LIZ();
            if (listLIZ2 != null) {
                liveAdItem = listLIZ2.get(0);
            } else {
                liveAdItem = null;
            }
            c19fu.LIZJ(j, liveAdItem);
            List<LiveAdItem> listLIZ3 = c21550219Fh.LIZ();
            if (listLIZ3 != null && !listLIZ3.isEmpty()) {
                HashMap map = (HashMap) FeedAdLandPageExp.LIZIZ.getValue();
                for (LiveAdItem liveAdItem2 : listLIZ3) {
                    if (liveAdItem2 != null && (cardsInfo = liveAdItem2.getCardsInfo()) != null) {
                        for (Map.Entry<String, C19FN> entry : cardsInfo.entrySet()) {
                            entry.getKey();
                            final C19FN value = entry.getValue();
                            try {
                                Integer numLJFF = value.LJFF();
                                if (numLJFF != null && numLJFF.intValue() == 1) {
                                    LiveNativeSiteConfig nativeSiteConfig = liveAdItem2.getNativeSiteConfig();
                                    if (nativeSiteConfig != null) {
                                        lynxScheme = nativeSiteConfig.getLynxScheme();
                                    } else {
                                        lynxScheme = null;
                                    }
                                    C953120anj c953120anjLJI = value.LJI();
                                    if (c953120anjLJI != null) {
                                        strLIZ = c953120anjLJI.LIZ();
                                    } else {
                                        strLIZ = null;
                                    }
                                    final C1569890qqW c1569890qqW = new C1569890qqW(null, null, null, 0, 0, null, false, CollectionsKt__CollectionsJVMKt.listOf(new C1561400qcp("image", strLIZ, null, 0, 0)));
                                    String queryParameter = Uri.parse(lynxScheme).getQueryParameter("channel");
                                    Map<String, Integer> channel_names = AdAnchorChannelPreloadList.INSTANCE.get().getChannel_names();
                                    if (channel_names != null && (num = channel_names.get(queryParameter)) != null) {
                                        iIntValue = num.intValue();
                                    } else {
                                        iIntValue = 0;
                                    }
                                    IAdLandPagePreloadService iAdLandPagePreloadServiceLJIILL = AdLandPagePreloadServiceImpl.LJIILL();
                                    if (iAdLandPagePreloadServiceLJIILL != null) {
                                        if (iIntValue != 1) {
                                            if (iIntValue != 2) {
                                                str2 = "";
                                            } else {
                                                str2 = "clue";
                                            }
                                        } else {
                                            str2 = "lynx_splash";
                                        }
                                        strLJIILJJIL = iAdLandPagePreloadServiceLJIILL.LJIILJJIL(str2);
                                    } else {
                                        strLJIILJJIL = null;
                                    }
                                    if (queryParameter != null && queryParameter.length() != 0 && strLJIILJJIL != null && strLJIILJJIL.length() != 0) {
                                        c1569890qqW.LJIIIZ = new C1561390qco(CollectionsKt__CollectionsJVMKt.listOf(queryParameter), strLJIILJJIL);
                                    }
                                    final C1561420qcr c1561420qcr = new C1561420qcr(FeedOrangeLandPagePreload.LIZ().LIZ(), FeedOrangeLandPagePreload.LIZ().LIZIZ(), true, false, 56);
                                    C1569930qqa c1569930qqa = new C1569930qqa(value, c1569890qqW, c1561420qcr) { // from class: X.0qqf
                                        /* JADX WARN: Illegal instructions before constructor call */
                                        {
                                            List customizedChecker = CollectionsKt__CollectionsKt.emptyList();
                                            Intrinsics.checkNotNullParameter(c1569890qqW, "landingPagePreloadConfig");
                                            Intrinsics.checkNotNullParameter(customizedChecker, "customizedChecker");
                                            Intrinsics.checkNotNullParameter(c1561420qcr, "config");
                                            super(c1569890qqW, new ALambdaS928S0100000_44(value, 156), customizedChecker, CommercializeFeedServiceImpl.LJJJJZI().LJJIIZ(c1561420qcr), CommercializeFeedServiceImpl.LJJJJZI().LJIILL(), 10);
                                        }
                                    };
                                    c1569890qqW.LJIIJ = true;
                                    AdLandPagePreloadServiceImpl.LJIILL().LIZLLL();
                                    PreloadAdWebHelper.LIZ.LJIIIIZZ(null, lynxScheme);
                                    if (queryParameter == null) {
                                        queryParameter = "";
                                    }
                                    AdPreloadSession adPreloadSessionLIZ = C1569900qqX.LIZ(queryParameter, c1569930qqa, map);
                                    C21550819Fn.LIZ = adPreloadSessionLIZ;
                                    adPreloadSessionLIZ.checkUpdate();
                                    adPreloadSessionLIZ.LIZ();
                                }
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.liv9.uti.PreloadLiveWebUtils", "preloadLiveAdData", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    }
                }
            }
            List<LiveAdItem> listLIZ4 = c21550219Fh.LIZ();
            if (listLIZ4 == null) {
                return null;
            }
            return listLIZ4.get(0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv9.sto.liv476", "parerep21adv2", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("parse response, catch exception, msg: ");
            sb2.append(e.getMessage());
            AdALogHelper.LIZIZ("LiveAdDataViewModel", StringBuilderCache.release(sb2));
            return null;
        }
    }

    public final void al1(long j, String str, boolean z) throws JSONException {
        String strLIZIZ;
        C21426618mT.LIZ("直播间小风车", "收到server的push");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("message content = ");
        sb.append(str);
        AdALogHelper.LIZIZ("LiveAdDataViewModel", StringBuilderCache.release(sb));
        C21550619Fl c21550619FlLIZ = C20549915Mo.LIZ(str);
        if (c21550619FlLIZ != null) {
            strLIZIZ = c21550619FlLIZ.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        Yk1(j, "push", z, C19FO.LIZ.LIZ(j), strLIZIZ, false);
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [X.19Fj] */
    public final void Yk1(final long j, final String requestFrom, final boolean z, final String str, final String str2, final boolean z2) throws JSONException {
        final String str3;
        IRoomState iRoomStateLJIIZILJ;
        Map<String, String> reportParams;
        Intrinsics.checkNotNullParameter(requestFrom, "requestFrom");
        C19GO c19goLIZIZ = C19GG.LIZIZ(this.f);
        if (c19goLIZIZ == null || !c19goLIZIZ.LJIILIIL() || (iRoomStateLJIIZILJ = c19goLIZIZ.LJIIZILJ()) == null || (reportParams = iRoomStateLJIIZILJ.getReportParams()) == null || (str3 = reportParams.get("request_id")) == null) {
            str3 = "";
        }
        C21426618mT.LIZ("直播间小风车", "发送网络请求");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tag", "live_ad");
        jSONObject.put("refer", "icon");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("request_from", requestFrom);
        jSONObject.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("windmill_try_show", jSONObject, "com.ss.android.ugc.aweme.live_ad.store.LiveAdDataViewModel", "com.ss.android.ugc.aweme.live_ad.store.LiveAdDataViewModel", "fetchCommerceComponent", "(Ljava/lang/String;ZJLjava/lang/String;Ljava/lang/String;Z)V", "0");
        AdALogHelper.LIZIZ("LiveAdDataViewModel", "vm request cmm api");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestFrom = ");
        sb.append(requestFrom);
        sb.append(", fromAdEntrance = ");
        sb.append(z);
        AdALogHelper.LIZIZ("LiveAdDataViewModel", StringBuilderCache.release(sb));
        final ?? r11 = new InterfaceC21551019Fp() { // from class: X.19Fj
            @Override // X.InterfaceC21551019Fp
            public final void onFailed(String str4, Throwable th) throws JSONException {
                AdALogHelper.LIZIZ("LiveAdDataViewModel", O.C("request cmm api fail, message = ", th.getMessage(), ", logId = ", str4));
                JSONObject jSONObject3 = new JSONObject();
                String str5 = requestFrom;
                jSONObject3.put("tag", "live_ad");
                jSONObject3.put("refer", "icon");
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("err_code", 2);
                jSONObject4.put(MiPushCommandMessage.KEY_REASON, O.C("request_failed ", th.getMessage()));
                jSONObject4.put("request_from", str5);
                jSONObject4.put("logId", str4);
                jSONObject3.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("windmill_show_fail", jSONObject3, "com.ss.android.ugc.aweme.live_ad.store.LiveAdDataViewModel", "com.ss.android.ugc.aweme.live_ad.store.LiveAdDataViewModel$fetchCommerceComponent$2", "onFailed", "(Ljava/lang/Throwable;Ljava/lang/String;)V", "0");
            }

            @Override // X.InterfaceC21551019Fp
            public final void onSuccess(String str4, String str5) throws JSONException {
                long j2 = j;
                int i = C672070QHq.LIZ;
                Room roomLJII = LiveAdOuterService.LJIIL().LJII();
                if (roomLJII != null && j2 == roomLJII.getId()) {
                    AdALogHelper.LIZIZ("LiveAdDataViewModel", O.C("liveAdItemStr: ", str4));
                    AdALogHelper.LIZIZ("LiveAdDataViewModel", O.C("logId: ", str5));
                    LiveAdItem liveAdItemBl1 = LiveAdDataViewModel.bl1(j, str4);
                    if (liveAdItemBl1 == null) {
                        AdALogHelper.LIZIZ("LiveAdDataViewModel", O.C("request cmm api fail, adItem is NULL, logId = ", str5));
                        JSONObject jSONObject3 = new JSONObject();
                        String str6 = requestFrom;
                        jSONObject3.put("tag", "live_ad");
                        jSONObject3.put("refer", "icon");
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.put("err_code", 1);
                        jSONObject4.put("request_from", str6);
                        jSONObject4.put("logId", str5);
                        jSONObject4.put(MiPushCommandMessage.KEY_REASON, "data_is_invalid");
                        jSONObject3.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("windmill_show_fail", jSONObject3, "com.ss.android.ugc.aweme.live_ad.store.LiveAdDataViewModel", "com.ss.android.ugc.aweme.live_ad.store.LiveAdDataViewModel$fetchCommerceComponent$2", "onSuccess", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                    }
                    AdALogHelper.LIZIZ("LiveAdDataViewModel", "cmm api request result try save to viewModel");
                    if (z2 && this.e == LiveAdDataViewModel.UpdateDataFrom.BACKEND) {
                        AdALogHelper.LIZIZ("LiveAdDataViewModel", "backend result already saved to viewModel");
                    } else {
                        this.dl1(liveAdItemBl1, LiveAdDataViewModel.UpdateDataFrom.REQUEST);
                    }
                }
            }
        };
        C21550919Fo c21550919Fo = C21550919Fo.LIZ;
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.live_ad.network.CommerceRequestUtils$requestCommerceComponent$task$1
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:35:0x0083 A[Catch: all -> 0x010b, PHI: r3
              0x0083: PHI (r3v4 java.lang.String) = (r3v2 java.lang.String), (r3v6 java.lang.String) binds: [B:33:0x007f, B:31:0x007c] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x010b, blocks: (B:19:0x0043, B:21:0x004c, B:22:0x0061, B:24:0x0066, B:26:0x006c, B:30:0x0076, B:35:0x0083, B:36:0x0087, B:38:0x00a3, B:39:0x00a7, B:41:0x00ad, B:44:0x00c1, B:46:0x00c5, B:47:0x00d0), top: B:55:0x0043 }] */
            /* JADX WARN: Type inference failed for: r1v8, types: [T, java.lang.Object, java.lang.String] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 309
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live_ad.network.CommerceRequestUtils$requestCommerceComponent$task$1.run():void");
            }
        });
    }
}
