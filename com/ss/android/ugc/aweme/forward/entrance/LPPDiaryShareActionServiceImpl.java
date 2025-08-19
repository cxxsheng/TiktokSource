package com.ss.android.ugc.aweme.forward.entrance;

import X.C1067490dmC;
import X.C1068800doJ;
import X.C1079320e5H;
import X.C1093580eSH;
import X.C1337900koL;
import X.C1345490l0a;
import X.C14BS;
import X.C1972707hK;
import X.C545620LLh;
import X.C817760Vvn;
import X.C882420Ycn;
import X.InterfaceC1067450dm8;
import X.InterfaceC1067480dmB;
import X.InterfaceC1093480eS7;
import X.InterfaceC1655406Tl;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.IDspHelper;
import com.ss.android.ugc.aweme.dsp.settings.DspMusicSettings;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.long_press_panel.ILPPBizActionService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.share.ShareLocalData;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.feed.utils.MusicCardExtKt;
import com.ss.android.ugc.aweme.forward.share.DisableReason;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.tools.external.api.IToolsExternalBusinessService;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.MusicCardInfo;
import com.ss.ugc.aweme.MusicCardShareInfo;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.sharetostory.ShareImageToStoryModel;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class LPPDiaryShareActionServiceImpl implements ILPPBizActionService {
    public static volatile LPPDiaryShareActionServiceImpl LIZ;

    public static LPPDiaryShareActionServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (LPPDiaryShareActionServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LPPDiaryShareActionServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static ILPPBizActionService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILPPBizActionService.class, "diary_share", false);
        if (serviceFromMap != null) {
            return (ILPPBizActionService) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.ILPPBizActionService
    public final void LIZ(InterfaceC1093480eS7 provider) throws JSONException {
        String str;
        String aid;
        String aid2;
        String groupIdForMob;
        String authorUid;
        Integer numValueOf;
        String authorUid2;
        String str2;
        ShareLocalData shareLocalData;
        Music music;
        String mid;
        String str3;
        FragmentActivity fragmentActivity;
        IDspHelper iDspHelper;
        Serializable serializable;
        Integer numValueOf2;
        MusicCardInfo musicCardInfo;
        String str4;
        HashMap map;
        MusicCardInfo musicCardInfo2;
        MusicCardShareInfo musicCardShareInfo;
        String requestId;
        Intrinsics.checkNotNullParameter(provider, "provider");
        final C545620LLh c545620LLh = new C545620LLh(provider.LIZIZ(), provider.LIZ(), provider.LJ(), provider.LIZLLL(), provider.LIZJ());
        int dailyPhotosSharePos = 0;
        if (Intrinsics.areEqual(c545620LLh.LJ, "more_button")) {
            str = "click_share_button";
        } else if (c545620LLh.LJ.length() == 0) {
            str = "long_press";
        } else {
            str = c545620LLh.LJ;
        }
        HashMap<? extends String, ? extends String> map2 = new HashMap<>();
        C1067490dmC c1067490dmC = InterfaceC1067480dmB.h1;
        Activity activityLIZIZ = AhaUtil.Companion.activity().LIZIZ();
        String str5 = c545620LLh.LIZLLL;
        Aweme aweme = c545620LLh.LIZIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        InterfaceC1067450dm8 interfaceC1067450dm8LIZIZ = C1079320e5H.LIZIZ(activityLIZIZ, str5, aid);
        c1067490dmC.getClass();
        C1068800doJ.LJIIIIZZ(map2, C1067490dmC.LIZJ(interfaceC1067450dm8LIZIZ));
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", c545620LLh.LIZLLL);
        Aweme aweme2 = c545620LLh.LIZIZ;
        String str6 = "";
        if (aweme2 == null || (aid2 = aweme2.getAid()) == null) {
            aid2 = "";
        }
        eventMapBuilder.appendParam("from_group_id", aid2);
        eventMapBuilder.appendParam("enter_method", str);
        Aweme aweme3 = c545620LLh.LIZIZ;
        if (aweme3 == null || (groupIdForMob = aweme3.getGroupIdForMob()) == null) {
            groupIdForMob = "";
        }
        eventMapBuilder.appendParam("group_id", groupIdForMob);
        Aweme aweme4 = c545620LLh.LIZIZ;
        if (aweme4 == null || (authorUid = aweme4.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilder.appendParam("author_id", authorUid);
        eventMapBuilder.appendParam("share_type", UGCMonitor.TYPE_VIDEO);
        Aweme aweme5 = c545620LLh.LIZIZ;
        if (aweme5 != null) {
            numValueOf = Integer.valueOf(aweme5.getAwemeType());
        } else {
            numValueOf = null;
        }
        eventMapBuilder.appendParam("from_aweme_type", numValueOf);
        eventMapBuilder.appendParam("pinch_zoom", FeedPinchService.INSTANCE.isFromPinchStableView(c545620LLh.LIZ, c545620LLh.LIZLLL, c545620LLh.LIZIZ));
        Aweme aweme6 = c545620LLh.LIZIZ;
        if (aweme6 != null) {
            authorUid2 = aweme6.getAuthorUid();
        } else {
            authorUid2 = null;
        }
        if (!Intrinsics.areEqual(authorUid2, AccountProxyService.userService().getCurUserId())) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        eventMapBuilder.appendParam("is_own_video", str2);
        eventMapBuilder.appendParam(map2);
        if (Intrinsics.areEqual(c545620LLh.LIZLLL, "recommend_page")) {
            C882420Ycn c882420Ycn = C1972707hK.LIZ;
            Aweme aweme7 = c545620LLh.LIZIZ;
            if (aweme7 != null) {
                requestId = aweme7.getRequestId();
            } else {
                requestId = null;
            }
            eventMapBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        }
        MusicCardExtKt.appendMusicCardParams(eventMapBuilder, c545620LLh.LIZIZ);
        C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
        eventMapBuilder.appendParam("share_to_story_type", c1093580eSH.LJFF().LJIIIIZZ(c545620LLh.LIZIZ));
        Map<String, String> mapBuilder = eventMapBuilder.builder();
        c1093580eSH.LJFF().cacheMob(c545620LLh.LIZ, mapBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_share_to_diary", mapBuilder, "com.ss.android.ugc.aweme.forward.entrance.LPPDiaryShareAction", "com.ss.android.ugc.aweme.forward.entrance.LPPDiaryShareAction", "doClick", "()V", "0");
        Aweme aweme8 = c545620LLh.LIZIZ;
        if (aweme8 == null) {
            DmtToast.makeNeutralToast(c545620LLh.LIZ, C817760Vvn.LJFF(R.string.__res_0x7f1181c4)).show();
            return;
        }
        final Activity activity = c545620LLh.LIZ;
        if (!(activity instanceof Activity) || activity == null) {
            return;
        }
        if (c1093580eSH.getCommonService().LJIIIIZZ() && !NetworkUtils.isNetworkAvailable(c545620LLh.LIZ)) {
            DmtToast.makeNeutralToast(c545620LLh.LIZ, DisableReason.NETWORK_ERROR.getReason()).show();
            return;
        }
        if (C14BS.LIZIZ.LJII().LLLIILIL(activity)) {
            DmtToast.makeNeutralToast(c545620LLh.LIZ, R.string.__res_0x7f11340a).show();
            return;
        }
        if (MusicCardExtKt.LIZIZ(aweme8)) {
            Aweme aweme9 = c545620LLh.LIZIZ;
            if (aweme9 != null && (music = aweme9.getMusic()) != null && (mid = music.getMid()) != null && (true ^ Intrinsics.areEqual(mid, "0"))) {
                Aweme aweme10 = c545620LLh.LIZIZ;
                if (aweme10 == null || (musicCardInfo2 = aweme10.musicCardInfo) == null || (musicCardShareInfo = musicCardInfo2.shareInfo) == null || (str3 = musicCardShareInfo.openAnchorShareId) == null) {
                    EnsureManager.ensureNotReachHere("openAnchorShareId is null");
                    str3 = null;
                }
                Bundle bundle = new Bundle();
                C1337900koL c1337900koLLJIIIIZZ = DspMusicSettings.LJIIJ().LJIIIIZZ();
                if (c1337900koLLJIIIIZZ == null) {
                    c1337900koLLJIIIIZZ = new C1337900koL();
                }
                bundle.putString("_aweme_open_sdk_params_client_key", c1337900koLLJIIIIZZ.LIZ());
                bundle.putString("_aweme_open_sdk_params_state", str3);
                Bundle bundle2 = new Bundle();
                ShareContext shareContext = new ShareContext(bundle);
                shareContext.mNeedShowDialog = false;
                bundle2.putSerializable("extra_share_context", shareContext);
                bundle2.putSerializable("shoot_way", "others_share");
                try {
                    JSONObject jSONObject = new JSONObject();
                    Bundle extras = c545620LLh.LIZJ.getExtras();
                    if (extras != null) {
                        serializable = extras.getSerializable("biz_report_params");
                    } else {
                        serializable = null;
                    }
                    if ((serializable instanceof HashMap) && (map = (HashMap) serializable) != null) {
                        jSONObject.put("aid", map.get("aid"));
                    }
                    bundle2.putString("op_music_share_info_model", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    JSONObject jSONObject2 = new JSONObject();
                    Aweme aweme11 = c545620LLh.LIZIZ;
                    if (aweme11 != null && (musicCardInfo = aweme11.musicCardInfo) != null && (str4 = musicCardInfo.songId) != null) {
                        str6 = str4;
                    }
                    JSONObject jSONObjectPut = jSONObject2.put("meta_song_id", str6);
                    Aweme aweme12 = c545620LLh.LIZIZ;
                    if (aweme12 != null) {
                        numValueOf2 = Integer.valueOf(aweme12.getAwemeType());
                    } else {
                        numValueOf2 = null;
                    }
                    bundle2.putString("publish_track_json", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut.put("from_aweme_type", String.valueOf(numValueOf2))));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.for1.ent.lpp5", "shlunmu", "java/lang/Exception", ProfileManager.VERSION);
                }
                Activity activity2 = c545620LLh.LIZ;
                if (!(activity2 instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activity2) == null || (iDspHelper = (IDspHelper) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IDspHelper.class))) == null) {
                    return;
                }
                iDspHelper.LJI(fragmentActivity, mid, bundle2);
                return;
            }
            EnsureManager.ensureNotReachHere("music id is null can't be shared");
            return;
        }
        C1345490l0a c1345490l0a = DoubleBallLoadingDialog.Companion;
        Activity activity3 = c545620LLh.LIZ;
        Intrinsics.checkNotNull(activity3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        DoubleBallLoadingDialog.CancelType cancelType = DoubleBallLoadingDialog.CancelType.VISIBLE;
        InterfaceC1655406Tl interfaceC1655406Tl = new InterfaceC1655406Tl() { // from class: X.0eS9
            @Override // X.InterfaceC1655406Tl
            public final void LIZ() {
                c545620LLh.LJFF.set(true);
            }
        };
        c1345490l0a.getClass();
        final DoubleBallLoadingDialog doubleBallLoadingDialogLIZJ = C1345490l0a.LIZJ(activity3, cancelType, interfaceC1655406Tl, true);
        c545620LLh.LJI = doubleBallLoadingDialogLIZJ;
        doubleBallLoadingDialogLIZJ.setMessage(C817760Vvn.LJFF(R.string.__res_0x7f111aec));
        final Ref.LongRef longRef = new Ref.LongRef();
        final String str7 = str;
        VideoShareToDailyListener videoShareToDailyListener = new VideoShareToDailyListener() { // from class: X.0LLg
            @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
            public final void onStart() {
            }

            @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
            public final boolean onAllReady() {
                C545620LLh c545620LLh2 = c545620LLh;
                QmiHandler.removeCallbacks2(c545620LLh2.LJII, c545620LLh2.LJIIIIZZ);
                DoubleBallLoadingDialog doubleBallLoadingDialog = doubleBallLoadingDialogLIZJ;
                if (doubleBallLoadingDialog != null) {
                    c545620LLh.getClass();
                    C545620LLh.LIZ(doubleBallLoadingDialog);
                }
                c545620LLh.LJI = null;
                return c545620LLh.LJFF.get();
            }

            @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
            public final void onAnyFail() {
                C545620LLh c545620LLh2 = c545620LLh;
                QmiHandler.removeCallbacks2(c545620LLh2.LJII, c545620LLh2.LJIIIIZZ);
                DoubleBallLoadingDialog doubleBallLoadingDialog = doubleBallLoadingDialogLIZJ;
                if (doubleBallLoadingDialog != null) {
                    c545620LLh.getClass();
                    C545620LLh.LIZ(doubleBallLoadingDialog);
                }
                c545620LLh.LJI = null;
                DmtToast.makeNeutralToast(c545620LLh.LIZ, "出错了，请稍后再试").show();
            }

            @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
            public final void onProgress(final int i) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - longRef.element > 100) {
                    Activity activity4 = activity;
                    final DoubleBallLoadingDialog doubleBallLoadingDialog = doubleBallLoadingDialogLIZJ;
                    TimonTransmit.android_app_Activity_runOnUiThread(activity4, new Runnable() { // from class: X.0LLj
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            DoubleBallLoadingDialog doubleBallLoadingDialog2 = doubleBallLoadingDialog;
                            if (doubleBallLoadingDialog2 != null) {
                                doubleBallLoadingDialog2.setProgress(i);
                            }
                        }
                    });
                    longRef.element = jCurrentTimeMillis;
                }
            }

            @Override // com.ss.android.ugc.aweme.services.share_story.VideoShareToDailyListener
            public final void onBeforeCompose(Object obj) {
                String aid3;
                Pair[] pairArr = new Pair[4];
                pairArr[0] = TuplesKt.to("share_to_story_enter_method", str7);
                Aweme aweme13 = c545620LLh.LIZIZ;
                if (aweme13 == null || (aid3 = aweme13.getAid()) == null) {
                    aid3 = "";
                }
                pairArr[1] = TuplesKt.to("share_group_id", aid3);
                pairArr[2] = TuplesKt.to("share_to_story_enter_from", c545620LLh.LIZLLL);
                pairArr[3] = TuplesKt.to("test", "DairyShareAction");
                Map<? extends String, ? extends String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                if (obj instanceof ShareVideoToStoryModel) {
                    ShareVideoToStoryModel shareVideoToStoryModel = (ShareVideoToStoryModel) obj;
                    BizData bizdata = shareVideoToStoryModel.getBizdata();
                    if (bizdata == null) {
                        bizdata = new BizData(null, null, new LinkedHashMap(), null, new LinkedHashMap(), null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, new ArrayList(), null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null, null, null);
                    }
                    bizdata.getCoreTrackParams().putAll(mapMapOf);
                    shareVideoToStoryModel.setBizdata(bizdata);
                    return;
                }
                if (!(obj instanceof ShareImageToStoryModel)) {
                    return;
                }
                ShareImageToStoryModel shareImageToStoryModel = (ShareImageToStoryModel) obj;
                BizData bizdata2 = shareImageToStoryModel.getBizdata();
                if (bizdata2 == null) {
                    bizdata2 = new BizData(null, null, new LinkedHashMap(), null, new LinkedHashMap(), null, null, null, null, null, null, null, null, new LinkedHashMap(), null, null, new ArrayList(), null, null, null, null, new LinkedHashMap(), null, null, null, null, null, null, null, null, null, null, null, null, null);
                }
                bizdata2.getCoreTrackParams().putAll(mapMapOf);
                shareImageToStoryModel.setBizdata(bizdata2);
            }
        };
        IToolsExternalBusinessService iToolsExternalBusinessServiceLJJJJZI = ToolsExternalBusinessServiceImpl.LJJJJZI();
        Aweme aweme13 = c545620LLh.LIZIZ;
        if (aweme13 != null && (shareLocalData = aweme13.getShareLocalData()) != null) {
            dailyPhotosSharePos = shareLocalData.getDailyPhotosSharePos();
        }
        if (iToolsExternalBusinessServiceLJJJJZI.LJJJIL(activity, aweme8, dailyPhotosSharePos, c545620LLh.LJFF, videoShareToDailyListener, c545620LLh.LIZLLL, "press", false, null)) {
            return;
        }
        ToolsExternalBusinessServiceImpl.LJJJJZI().LJIIJJI(activity, aweme8, c545620LLh.LJFF, videoShareToDailyListener, c545620LLh.LIZLLL, "press", false, null);
    }
}
