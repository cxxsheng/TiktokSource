package com.ss.android.ugc.aweme.xiaoyi;

import X.C439140H3t;
import X.InterfaceC20029413Ij;
import X.InterfaceC463880I0x;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hmf.tasks.Task;
import com.huawei.hms.kit.awareness.Awareness;
import com.huawei.hms.kit.awareness.DonateClient;
import com.huawei.hms.kit.awareness.donate.DonateResponse;
import com.huawei.hms.kit.awareness.donate.message.Content;
import com.huawei.hms.kit.awareness.donate.message.ContentData;
import com.huawei.hms.kit.awareness.donate.message.Message;
import com.huawei.hms.kit.awareness.donate.message.Session;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.xiaoyi.report.DonationReportHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class DonationServiceImpl implements InterfaceC20029413Ij {
    public static final DonationServiceImpl LIZ = new DonationServiceImpl();
    public static final Pattern LIZIZ;

    static {
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile;
        try {
            patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("Error Code: (\\d+)\\s+Desc: (\\S+)");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xia.DonationServiceImpl", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = null;
        }
        LIZIZ = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile;
    }

    @Override // X.InterfaceC20029413Ij
    public final void removeAll() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        SessionType type = SessionType.REMOVE;
        Intrinsics.checkNotNullParameter(type, "type");
        Session session = new Session();
        session.setMessageName(type.getTypeKey());
        session.setMessageId(String.valueOf(jCurrentTimeMillis));
        ContentData contentData = new ContentData();
        contentData.setHeader("namespace", "event");
        contentData.setHeader("name", "removeData");
        contentData.setPayload("eventCommonInfo", contentData.getDefaultEventCommonInfo());
        List<ContentData> list = CollectionsKt__CollectionsJVMKt.listOf(contentData);
        Intrinsics.checkNotNullParameter(list, "list");
        Content content = new Content();
        content.setContentVersion("2.1");
        content.setContentData(list);
        LIZIZ(session, content, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x01ee A[LOOP:1: B:25:0x01e8->B:27:0x01ee, LOOP_END] */
    @Override // X.InterfaceC20029413Ij
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.util.List<X.C20030613Iv> r25, X.InterfaceC463880I0x r26) {
        /*
            Method dump skipped, instructions count: 573
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xiaoyi.DonationServiceImpl.LIZ(java.util.List, X.0I0x):void");
    }

    public static void LIZIZ(Session session, final Content content, final List list, final InterfaceC463880I0x interfaceC463880I0x) {
        long j = DonationInfoStore.LIZ().getLong("total_count_date", 0L);
        long jLIZJ = DonationInfoStore.LIZJ();
        if (j < jLIZJ) {
            DonationInfoStore.LIZ().storeLong("total_count_date", jLIZJ);
            DonationInfoStore.LIZ().storeInt("total_count", 1);
        } else {
            DonationInfoStore.LIZ().storeInt("total_count", DonationInfoStore.LIZ().getInt("total_count", 0) + 1);
        }
        DonateClient donateClient = Awareness.getDonateClient(ApplicationHolder.getApplication());
        final Message message = new Message();
        message.setSession(session);
        message.setContent(content);
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list == null) {
            linkedHashMap.put("content_type", GeckoXAdapter.INVALID_BUCKET_ID);
        } else {
            linkedHashMap.put("content_type", GsonUtil.toJson(list));
        }
        String jsonString = content.toJsonString();
        Intrinsics.checkNotNullExpressionValue(jsonString, "toJsonString(...)");
        DonationReportHelper.LJFF(jsonString);
        Task<DonateResponse> taskSendMessage = donateClient.sendMessage(message);
        taskSendMessage.addOnSuccessListener(new OnSuccessListener() { // from class: X.13EW
            @Override // com.huawei.hmf.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                C439140H3t.LIZ(new ALambdaS870S0100000_39((DonateResponse) obj, 531));
                DonationReportHelper.LIZLLL(content, list, interfaceC463880I0x);
                if (list == null) {
                    C13EY.LIZ.getClass();
                    C13EX.LIZ().onCancelSuccess();
                    return;
                }
                C13EY.LIZ.getClass();
                C13EX.LIZ().LIZLLL();
                if (!C135E.LIZ()) {
                    return;
                }
                Map<String, String> sendMap = linkedHashMap;
                Intrinsics.checkNotNullParameter(sendMap, "sendMap");
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                if (C135E.LIZLLL != null) {
                    linkedHashMap2.put("frequentBrowse", GsonProtectorUtils.toJson(new Gson(), C135E.LIZLLL));
                }
                if (C135E.LIZJ != null) {
                    linkedHashMap2.put("videoRecommend", GsonProtectorUtils.toJson(new Gson(), C135E.LIZJ));
                }
                if (C135E.LJ != null) {
                    linkedHashMap2.put("friendUpdate", GsonProtectorUtils.toJson(new Gson(), C135E.LJ));
                }
                linkedHashMap2.put("send_map", GsonProtectorUtils.toJson(new Gson(), sendMap));
                linkedHashMap2.put("donation_time", String.valueOf(System.currentTimeMillis()));
                String json = GsonProtectorUtils.toJson(new Gson(), linkedHashMap2);
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                C135E.LJFF = json;
                C199926134f.LJIILIIL("xiaoyi_donation_info_store_key", C135E.LJFF);
                ArrayList<InterfaceC20018113Ea> arrayList = C135E.LIZ;
                if (!(!arrayList.isEmpty())) {
                    return;
                }
                Iterator<InterfaceC20018113Ea> it = arrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    InterfaceC20018113Ea next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    next.LIZ();
                }
            }
        });
        taskSendMessage.addOnFailureListener(new OnFailureListener() { // from class: com.ss.android.ugc.aweme.xiaoyi.DonationServiceImpl$sendMessage$2
            @Override // com.huawei.hmf.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                Matcher matcher;
                C439140H3t.LIZ(new ALambdaS529S0200000_4(exc, message, 106));
                linkedHashMap.put("result", "failure");
                try {
                    String message2 = exc.getMessage();
                    if (message2 == null) {
                        message2 = "";
                    }
                    Pattern pattern = DonationServiceImpl.LIZIZ;
                    if (pattern != null) {
                        matcher = pattern.matcher(message2);
                    } else {
                        matcher = null;
                    }
                    if (matcher != null && matcher.find()) {
                        Map<String, String> map = linkedHashMap;
                        String strGroup = matcher.group(1);
                        if (strGroup == null) {
                            strGroup = GeckoXAdapter.INVALID_BUCKET_ID;
                        }
                        map.put("errorCode", strGroup);
                    } else {
                        linkedHashMap.put("errorCode", GeckoXAdapter.INVALID_BUCKET_ID);
                    }
                    if (StringExtKt.isNotNullOrEmpty(message2)) {
                        try {
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xia.ex.XiaoyiDonateErrorEventSettings", "isena", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        if (SettingsManager.getInstance().getBooleanValue("xiaoyi_donation_error_event", true)) {
                            linkedHashMap.put("errorMsg", message2);
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.xia.DonationServiceImpl$sendMessage$2", "ofai1", "java/lang/Exception", ProfileManager.VERSION);
                    linkedHashMap.put("errorCode", GeckoXAdapter.INVALID_BUCKET_ID);
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("huawei_xiaoyi_suggestion_donation", linkedHashMap, "com.ss.android.ugc.aweme.xiaoyi.DonationServiceImpl", "com.ss.android.ugc.aweme.xiaoyi.DonationServiceImpl$sendMessage$2", "onFailure", "(Ljava/lang/Exception;)V", "0");
            }
        });
    }
}
