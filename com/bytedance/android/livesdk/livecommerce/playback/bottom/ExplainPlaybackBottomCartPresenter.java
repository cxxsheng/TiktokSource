package com.bytedance.android.livesdk.livecommerce.playback.bottom;

import X.C0OF1;
import X.C2308241FGp;
import X.C620230OEg;
import X.C620250OEi;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams;
import com.bytedance.android.ec.model.live.model.IBTMInfo;
import com.bytedance.android.ec.model.live.model.ILiveRoomInfo;
import com.bytedance.android.ec.model.playback.ECReplayVideo;
import com.bytedance.android.ec.model.playback.ExplainPlaybackRequest;
import com.bytedance.android.ec.model.playback.ExplainPlaybackVideoInfo;
import com.bytedance.android.ec.model.playback.ExplainReplaySubTitle;
import com.bytedance.android.ec.model.playback.LogExtraData;
import com.bytedance.android.ec.model.playback.ReplayCards;
import com.bytedance.android.ec.model.playback.ReplayParams;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel;
import com.bytedance.android.livesdk.livecommerce.playback.model.ExplainPlaybackFinalParams;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ExplainPlaybackBottomCartPresenter extends QFragmentPresenter {
    public final Lazy a;

    public final ExplainPlaybackViewModel LLJL() {
        return (ExplainPlaybackViewModel) this.a.getValue();
    }

    public final JSONObject LLJJL() throws JSONException {
        JSONObject jSONObjectLIZJ;
        String str = LLJL().j;
        if (str != null && (jSONObjectLIZJ = C620250OEi.LIZJ(str)) != null) {
            jSONObjectLIZJ.remove("ecom_entrance_form");
            jSONObjectLIZJ.put("ecom_entrance_form", "replay_list_card");
            jSONObjectLIZJ.remove("source_method");
            jSONObjectLIZJ.put("source_method", "replay_list_card");
            return jSONObjectLIZJ;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExplainPlaybackBottomCartPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 136));
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.0OEw] */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0OEx] */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0OFV] */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        final BtmModel btmModelLIZLLL = BtmUtilsKt.LIZLLL(PageFinder.via(getFragment()), "a1.b3390.c784170.d737985");
        ExplainPlaybackViewModel explainPlaybackViewModelLLJL = LLJL();
        if (explainPlaybackViewModelLLJL != null) {
            C2308241FGp.LIZ(explainPlaybackViewModelLLJL, C620230OEg.LIZ(getQContext()), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.playback.bottom.ExplainPlaybackBottomCartPresenter.onBind.1
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return Boolean.valueOf(((C0OF1) obj).LJIILL);
                }
            }, new ALambdaS487S0200000_14(this, btmModelLIZLLL, 21));
        }
        View view = getQuery().view();
        final ?? r6 = new ILiveRoomInfo() { // from class: X.0OEw
            @Override // com.bytedance.android.ec.model.live.model.ILiveRoomInfo
            public final String broadcastId() {
                ExplainPlaybackRequest explainPlaybackRequest;
                String authorId;
                C620530OFk c620530OFk = this.LIZ.LLJL().h;
                if (c620530OFk == null || (explainPlaybackRequest = c620530OFk.LIZ) == null || (authorId = explainPlaybackRequest.getAuthorId()) == null) {
                    return "";
                }
                return authorId;
            }

            @Override // com.bytedance.android.ec.model.live.model.ILiveRoomInfo
            public final String broadcastSecId() {
                ExplainPlaybackRequest explainPlaybackRequest;
                String secAuthorId;
                C620530OFk c620530OFk = this.LIZ.LLJL().h;
                if (c620530OFk == null || (explainPlaybackRequest = c620530OFk.LIZ) == null || (secAuthorId = explainPlaybackRequest.getSecAuthorId()) == null) {
                    return "";
                }
                return secAuthorId;
            }

            @Override // com.bytedance.android.ec.model.live.model.ILiveRoomInfo
            public final String roomId() {
                ExplainPlaybackRequest explainPlaybackRequest;
                String roomId;
                C620530OFk c620530OFk = this.LIZ.LLJL().h;
                if (c620530OFk == null || (explainPlaybackRequest = c620530OFk.LIZ) == null || (roomId = explainPlaybackRequest.getRoomId()) == null) {
                    return "";
                }
                return roomId;
            }
        };
        final ?? r7 = new IBTMInfo() { // from class: X.0OEx
            @Override // com.bytedance.android.ec.model.live.model.IBTMInfo
            public final String get3DBtm(Integer num) {
                return "";
            }

            @Override // com.bytedance.android.ec.model.live.model.IBTMInfo
            public final String getGivenProductBtm(Integer num) {
                return "";
            }

            @Override // com.bytedance.android.ec.model.live.model.IBTMInfo
            public final String getMatchingBtm(Integer num) {
                return "";
            }

            @Override // com.bytedance.android.ec.model.live.model.IBTMInfo
            public final String getPlayBackBtm(Integer num) {
                return "";
            }

            @Override // com.bytedance.android.ec.model.live.model.IBTMInfo
            public final String getSimpleSkuBtm(Integer num) {
                return "";
            }

            @Override // com.bytedance.android.ec.model.live.model.IBTMInfo
            public final String getStepperBtm(Integer num) {
                return "";
            }

            @Override // com.bytedance.android.ec.model.live.model.IBTMInfo
            public final String getAddCartBtm(Integer num) {
                if (num != null) {
                    int iIntValue = num.intValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("a1.b351259.c047786.d343934_i");
                    sb.append(iIntValue);
                    String strRelease = StringBuilderCache.release(sb);
                    if (strRelease != null) {
                        return strRelease;
                    }
                }
                return "a1.b351259.c047786.d343934";
            }

            @Override // com.bytedance.android.ec.model.live.model.IBTMInfo
            public final String getButtonBtm(Integer num) {
                if (num != null) {
                    int iIntValue = num.intValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("a1.b351259.c047786.d668903_i");
                    sb.append(iIntValue);
                    String strRelease = StringBuilderCache.release(sb);
                    if (strRelease != null) {
                        return strRelease;
                    }
                }
                return "a1.b351259.c047786.d668903";
            }

            @Override // com.bytedance.android.ec.model.live.model.IBTMInfo
            public final String getItemBtm(Integer num) {
                if (num != null) {
                    int iIntValue = num.intValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("a1.b351259.c047786.d68099_i");
                    sb.append(iIntValue);
                    String strRelease = StringBuilderCache.release(sb);
                    if (strRelease != null) {
                        return strRelease;
                    }
                }
                return "a1.b351259.c047786.d68099";
            }
        };
        final ?? r8 = new IECLiveReplayParams() { // from class: X.0OFV
            @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
            public final void LIZ(int i, ECUIPromotion eCUIPromotion) {
            }

            @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
            public final void addReplayProgressListener(Function2<? super Long, ? super Boolean, Unit> listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
            }

            @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
            public final String getEnterFrom() {
                return "live_fragment_replay";
            }

            @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
            public final ReplayCards getInitialReplayCards() {
                return null;
            }

            @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
            public final long getReplayProgress() {
                return 0L;
            }

            @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
            public final void onChangeFold(boolean z) {
            }

            @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
            public final void removeReplayProgressListener(Function2<? super Long, ? super Boolean, Unit> listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
            }

            @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
            public final void seekReplayProgress(long j) {
            }

            @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
            public final void seekReplayVideo(ECUIPromotion eCUIPromotion, ExplainPlaybackVideoInfo explainPlaybackVideoInfo, ECReplayVideo eCReplayVideo, List<ExplainReplaySubTitle> list) {
            }

            @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
            public final ExplainPlaybackRequest getCommentaryV2QuestParams() {
                C620530OFk c620530OFk = this.LIZ.LLJL().h;
                if (c620530OFk != null) {
                    return c620530OFk.LIZ;
                }
                return null;
            }

            @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
            public final JSONObject getEcomLiveParams() throws JSONException {
                String eComEntranceForm;
                LogExtraData logExtraData;
                JSONObject jSONObject = new JSONObject();
                C620530OFk c620530OFk = this.LIZ.LLJL().h;
                if (c620530OFk != null && (logExtraData = c620530OFk.LIZLLL) != null) {
                    eComEntranceForm = logExtraData.getEComEntranceForm();
                } else {
                    eComEntranceForm = null;
                }
                jSONObject.put("enter_from_merge", eComEntranceForm);
                return jSONObject;
            }

            @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
            public final long getInitialReplayCardsServerTime() {
                ExplainPlaybackFinalParams explainPlaybackFinalParams = this.LIZ.LLJL().i;
                if (explainPlaybackFinalParams != null) {
                    return explainPlaybackFinalParams.getServerTime();
                }
                return 0L;
            }

            @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
            public final String getReplayType() {
                int productReplayCnt;
                ReplayCards replayCards;
                C0OG0 c0og0 = C0OG0.LIZ;
                ExplainPlaybackFinalParams explainPlaybackFinalParams = this.LIZ.LLJL().i;
                if (explainPlaybackFinalParams != null && (replayCards = explainPlaybackFinalParams.getReplayCards()) != null) {
                    productReplayCnt = replayCards.getProductReplayCnt();
                } else {
                    productReplayCnt = 0;
                }
                return C0OG0.LIZ(productReplayCnt);
            }

            @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
            public final Map<String, String> reportParams() throws JSONException {
                Map<String, String> map;
                JSONObject jSONObjectLLJJL = this.LIZ.LLJJL();
                if (jSONObjectLLJJL == null || (map = StringExtensionsKt.toMap(jSONObjectLLJJL)) == null) {
                    return MapsKt__MapsKt.emptyMap();
                }
                return map;
            }

            @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
            public final Map<String, String> getClickProductEventParams() {
                String str;
                String string;
                C0OG0 c0og0 = C0OG0.LIZ;
                Double dLIZIZ = C0OG0.LIZIZ();
                Pair[] pairArr = new Pair[3];
                if (C0OG0.LIZJ) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                pairArr[0] = TuplesKt.to("subtitle_status", str);
                if (dLIZIZ == null || (string = dLIZIZ.toString()) == null) {
                    string = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                pairArr[1] = TuplesKt.to("system_volume_pct", string);
                pairArr[2] = TuplesKt.to("end_volume_pct", String.valueOf(C0HHS.LIZ()));
                return MapsKt__MapsKt.mapOf(pairArr);
            }

            @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
            public final ReplayParams getReplayExtraParams() throws JSONException {
                String str;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                ReplayParams replayParams = new ReplayParams();
                replayParams.setFromProductDetail(Boolean.valueOf(this.LIZ.LLJL().dl1()));
                replayParams.setFromLive(Boolean.valueOf(this.LIZ.LLJL().cl1()));
                if (this.LIZ.LLJL().cl1()) {
                    str = "live_button";
                } else {
                    str = "";
                }
                replayParams.setNewSourceType(str);
                JSONObject jSONObjectLLJJL = this.LIZ.LLJJL();
                if (jSONObjectLLJJL != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLLJJL);
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                }
                replayParams.setTargetEntranceInfo(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                return replayParams;
            }

            @Override // com.bytedance.android.ec.live.api.commerce.livereplay.IECLiveReplayParams
            public final Map<String, String> getShowProductEventParams() {
                String str;
                String string;
                C0OG0 c0og0 = C0OG0.LIZ;
                Double dLIZIZ = C0OG0.LIZIZ();
                Pair[] pairArr = new Pair[3];
                if (C0OG0.LIZJ) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                pairArr[0] = TuplesKt.to("subtitle_status", str);
                if (dLIZIZ == null || (string = dLIZIZ.toString()) == null) {
                    string = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                pairArr[1] = TuplesKt.to("system_volume_pct", string);
                pairArr[2] = TuplesKt.to("end_volume_pct", String.valueOf(C0HHS.LIZ()));
                return MapsKt__MapsKt.mapOf(pairArr);
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: X.0OEy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC620410OEy.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC620410OEy viewOnClickListenerC620410OEy, View view2) {
                String simpleName;
                viewOnClickListenerC620410OEy.getClass();
                FragmentManager supportFragmentManager = viewOnClickListenerC620410OEy.a.getQContext().activity().getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                C620390OEw roomInfo = r6;
                C620400OEx btmInfo = r7;
                String ecomSceneId = viewOnClickListenerC620410OEy.a.LLJL().l;
                C0OFV replayParams = r8;
                C620530OFk c620530OFk = viewOnClickListenerC620410OEy.a.LLJL().h;
                Intrinsics.checkNotNullParameter(roomInfo, "roomInfo");
                Intrinsics.checkNotNullParameter(btmInfo, "btmInfo");
                Intrinsics.checkNotNullParameter(ecomSceneId, "ecomSceneId");
                Intrinsics.checkNotNullParameter(replayParams, "replayParams");
                C620420OEz c620420OEz = new C620420OEz(roomInfo, btmInfo, ecomSceneId, replayParams, c620530OFk);
                C0OG9 c0og9 = new C0OG9();
                c0og9.g = c620420OEz;
                c0og9.commitNow(supportFragmentManager, "playback_list");
                c0og9.show();
                C0OG0 c0og0 = C0OG0.LIZ;
                C0OG0.LJIIIZ(btmModelLIZLLL, true);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC620410OEy.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pla14.bot.ExplainPlaybackBottomCartPresenter$onBind$3", "com_bytedance_android_livesdk_livecommerce_playback_bottom_ExplainPlaybackBottomCartPresenter$onBind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
