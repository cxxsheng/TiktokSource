package com.ss.android.ugc.aweme.service.core;

import O.O;
import X.InterfaceC1337680knz;
import X.InterfaceC1337710ko2;
import X.InterfaceC1337740ko5;
import X.InterfaceC1338170kom;
import X.InterfaceC1338190koo;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.model.VerificationFilter;
import com.ss.android.ugc.aweme.dsp.luna.EnterMiniMethod;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.FeedBottomMusicAnchorLayout;
import com.ss.android.ugc.aweme.flashmob.AbsFlashMobDetailBottomSheet;
import com.ss.android.ugc.aweme.flashmob.FlashMobDetailBottomSheet;
import com.ss.android.ugc.aweme.flashmob.FlashMobDetailDefaultPresenter;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailCommonData;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.material.service.FamiliarVideoCutServiceImpl;
import com.ss.android.ugc.aweme.music.api.MusicAwemeApi;
import com.ss.android.ugc.aweme.music.model.MatchedSongStruct;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicAwemeList;
import com.ss.android.ugc.aweme.music.model.MusicPerformanceResponse;
import com.ss.android.ugc.aweme.music.model.OriginalMusicList;
import com.ss.android.ugc.aweme.music.model.template.AwemeTemplate;
import com.ss.android.ugc.aweme.music.model.template.LvTemplateAweme;
import com.ss.android.ugc.aweme.music.model.template.TemplateResponseItem;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.service.IMusicRecordService;
import com.ss.android.ugc.aweme.music.ui.MusicDetailActivity;
import com.ss.android.ugc.aweme.music.ui.pad.v2.PadSplitMusicDetailFragment;
import com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel;
import com.ss.android.ugc.aweme.panel.MarqueeView2;
import com.ss.android.ugc.aweme.panel.flashmob.FlashMobTopBoardFeedPanel;
import com.ss.android.ugc.aweme.panel.music.MusicDetailFeedPanel;
import com.ss.android.ugc.aweme.panel.prop.PropDetailFeedPanel;
import com.ss.android.ugc.aweme.panel.trends.TrendsDetailFeedPanel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.TrendsInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class FollowShotMainServiceImpl implements IFollowShotMainService {
    public static volatile FollowShotMainServiceImpl LIZ;

    public static FollowShotMainServiceImpl LJFF() {
        if (LIZ == null) {
            synchronized (FollowShotMainServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new FollowShotMainServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.service.core.IFollowShotMainService
    public final InterfaceC1337710ko2 LIZ() {
        return new InterfaceC1337710ko2() { // from class: X.0kkG
            @Override // X.InterfaceC1337710ko2
            public final InterfaceC1668680tPr LIZ(FeedParam feedParam) {
                Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                return new C1331290kdg(feedParam);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.core.IFollowShotMainService
    public final InterfaceC1338190koo LIZIZ() {
        return new InterfaceC1338190koo() { // from class: X.0kkE
            @Override // X.InterfaceC1338190koo
            public final String LIZJ(Aweme aweme) {
                return TrendsDetailMobUtils.LJFF(aweme);
            }

            @Override // X.InterfaceC1338190koo
            public final InterfaceC1668680tPr LIZLLL(FeedParam feedParam, Bundle bundle) {
                Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                return new TrendsDetailFeedPanel(feedParam, bundle);
            }

            @Override // X.InterfaceC1338190koo
            public final boolean LIZ(Bundle bundle, String str) {
                List listFilterNotNull;
                C1335340kkD.LIZ.getClass();
                if (Intrinsics.areEqual(str, "general_search")) {
                    String string = bundle.getString("search_mix_card_ugc_feed_shoot_btn_type");
                    if (Intrinsics.areEqual(string, "trends") || Intrinsics.areEqual(string, "sticker")) {
                        ArrayList<String> stringArrayList = bundle.getStringArrayList("need_base_input_bar_aid");
                        if (stringArrayList == null) {
                            listFilterNotNull = CollectionsKt__CollectionsKt.emptyList();
                        } else {
                            listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(stringArrayList);
                        }
                        if (!listFilterNotNull.isEmpty()) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.InterfaceC1338190koo
            public final InterfaceC1668680tPr LJ(FeedParam feedParam, Bundle bundle) {
                String str;
                BaseCollectAndRecordFeedPanel baseCollectAndRecordFeedPanel;
                Map map;
                Pair pair;
                Object objCreateFailure;
                Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                C1335340kkD.LIZ.getClass();
                String string = bundle.getString("search_mix_card_ugc_feed_shoot_btn_type");
                Boolean boolValueOf = null;
                CommonUtilsKt.LJ(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"previous_page", "shoot_way"}), bundle, C1340540ksb.LIZ(feedParam), null);
                if (Intrinsics.areEqual(string, "trends")) {
                    CommonUtilsKt.LJ(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"trends_type", "trends_id", "flash_mob_id", "ugid", "music_id", "trends_name", "flash_mob_title", "collect_status"}), bundle, C1340540ksb.LIZ(feedParam), null);
                    try {
                        String str2 = feedParam.logExtra.get("trends_id");
                        if (str2 != null) {
                            objCreateFailure = Long.valueOf(Long.parseLong(str2));
                        } else {
                            objCreateFailure = null;
                        }
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pa.sea61", "cgenseadetbtpan", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    Long l = (Long) objCreateFailure;
                    if (l != null) {
                        feedParam.setTrendsId(Long.valueOf(l.longValue()));
                    }
                    BaseCollectAndRecordFeedPanel trendsDetailFeedPanel = new TrendsDetailFeedPanel(feedParam, bundle);
                    CommonUtilsKt.LJ(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"trends_type", "trends_id", "trends_name"}), C1340540ksb.LIZ(feedParam), trendsDetailFeedPanel.C(), null);
                    baseCollectAndRecordFeedPanel = trendsDetailFeedPanel;
                } else {
                    if (!Intrinsics.areEqual(string, "sticker")) {
                        return null;
                    }
                    PropDetailFeedPanel propDetailFeedPanel = new PropDetailFeedPanel(feedParam, bundle);
                    HashMap<String, String> mapC = propDetailFeedPanel.C();
                    Pair[] pairArr = new Pair[2];
                    NewFaceStickerBean newFaceStickerBeanO = propDetailFeedPanel.O();
                    if (newFaceStickerBeanO == null || (str = newFaceStickerBeanO.id) == null) {
                        str = "";
                    }
                    pairArr[0] = TuplesKt.to("prop_id", str);
                    NewFaceStickerBean newFaceStickerBeanO2 = propDetailFeedPanel.O();
                    if (newFaceStickerBeanO2 != null) {
                        boolValueOf = Boolean.valueOf(C0GY1.LJII(newFaceStickerBeanO2));
                    }
                    pairArr[1] = TuplesKt.to("is_sticker_aigc", String.valueOf(ObjectExtKt.toInt(C0G0D.LIZLLL(boolValueOf))));
                    mapC.putAll(MapsKt__MapsKt.mapOf(pairArr));
                    baseCollectAndRecordFeedPanel = propDetailFeedPanel;
                }
                Serializable serializable = bundle.getSerializable("search_mix_card_ugc_feed_shoot_mob_params");
                if ((serializable instanceof Map) && (map = (Map) serializable) != null) {
                    Set<Map.Entry> setEntrySet = map.entrySet();
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry entry : setEntrySet) {
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        if ((key instanceof String) && (value instanceof String) && (pair = TuplesKt.to(key, value)) != null) {
                            arrayList.add(pair);
                        }
                    }
                    Map<? extends String, ? extends String> map2 = MapsKt__MapsKt.toMap(arrayList);
                    if (map2 != null) {
                        baseCollectAndRecordFeedPanel.C().putAll(map2);
                    }
                }
                baseCollectAndRecordFeedPanel.n4 = true;
                return baseCollectAndRecordFeedPanel;
            }

            /* JADX WARN: Removed duplicated region for block: B:49:0x00c7  */
            /* JADX WARN: Removed duplicated region for block: B:71:0x011b  */
            /* JADX WARN: Removed duplicated region for block: B:86:0x0152  */
            @Override // X.InterfaceC1338190koo
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(android.os.Bundle r15, org.json.JSONObject r16, java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r17) {
                /*
                    Method dump skipped, instructions count: 615
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1335350kkE.LIZIZ(android.os.Bundle, org.json.JSONObject, java.util.List):void");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.core.IFollowShotMainService
    public final InterfaceC1337680knz LIZJ() {
        return new InterfaceC1337680knz() { // from class: X.0klw
            @Override // X.InterfaceC1337680knz
            public final InterfaceC545930LMm LJFF() {
                return new InterfaceC545930LMm() { // from class: X.0klx
                    @Override // X.InterfaceC545930LMm
                    public final boolean LIZ(Aweme aweme) {
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        return Intrinsics.areEqual("live_ktv_inner_entrance", aweme.getExtra());
                    }
                };
            }

            @Override // X.InterfaceC1337680knz
            public final IMusicRecordService getRecordService() {
                return new C1337310knO();
            }

            @Override // X.InterfaceC1337680knz
            public final boolean LJ(C0LMC panel) {
                Intrinsics.checkNotNullParameter(panel, "panel");
                return panel instanceof C1336440klz;
            }

            @Override // X.InterfaceC1337680knz
            public final boolean LJIIL(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                return activity instanceof MusicDetailActivity;
            }

            @Override // X.InterfaceC1337680knz
            public final Fragment LIZLLL(Bundle bundle) {
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                C1336460km1 c1336460km1 = new C1336460km1(bundle);
                PadSplitMusicDetailFragment padSplitMusicDetailFragment = new PadSplitMusicDetailFragment();
                padSplitMusicDetailFragment.setArguments(c1336460km1.LIZ);
                return padSplitMusicDetailFragment;
            }

            @Override // X.InterfaceC1337680knz
            public final void LJIILIIL(Aweme aweme) throws JSONException {
                NewMvItem newMvItem;
                String uid;
                CutsameDataItem cutsameDataItem;
                User author;
                if (aweme != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("group_id", aweme.getRepostFromGroupId());
                    jSONObject.put("enter_from", "music_detail");
                    Object objValueOf = null;
                    if (aweme instanceof LvTemplateAweme) {
                        LvTemplateAweme lvTemplateAweme = (LvTemplateAweme) aweme;
                        jSONObject.put("music_id", lvTemplateAweme.getMusicId());
                        User userLIZ = lvTemplateAweme.getTemplate().LIZ();
                        if (userLIZ != null) {
                            objValueOf = userLIZ.getUid();
                        }
                        jSONObject.put("author_id", objValueOf);
                        jSONObject.put("template_type", "jianying");
                        jSONObject.put("jianying_mv_id", lvTemplateAweme.getTemplate().LJFF());
                        jSONObject.put("is_videocut_ready", FamiliarVideoCutServiceImpl.LJIJJ().LJIILJJIL(AppContextManager.INSTANCE.getApplicationContext()));
                    } else if (aweme instanceof AwemeTemplate) {
                        AwemeTemplate awemeTemplate = (AwemeTemplate) aweme;
                        TemplateResponseItem cutsameInfo = awemeTemplate.getTemplate().getCutsameInfo();
                        if (cutsameInfo == null || (newMvItem = cutsameInfo.toNewMvItem(awemeTemplate.getTemplate().getTemplateType(), "")) == null) {
                            newMvItem = awemeTemplate.getTemplate().toNewMvItem();
                        }
                        jSONObject.put("music_id", awemeTemplate.getMusicId());
                        if (newMvItem != null && (cutsameDataItem = newMvItem.getCutsameDataItem()) != null && (author = cutsameDataItem.getAuthor()) != null) {
                            uid = author.getUid();
                        } else {
                            uid = null;
                        }
                        jSONObject.put("author_id", uid);
                        jSONObject.put("template_type", "mv");
                        if (newMvItem != null) {
                            objValueOf = Long.valueOf(newMvItem.getId());
                        }
                        jSONObject.put("mv_id", objValueOf);
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("quit_mv_card", jSONObject, "com.ss.android.ugc.aweme.music.utils.TemplateUtilsKt", "com.ss.android.ugc.aweme.music.utils.TemplateUtilsKt", "reportQuitMvCard", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", ProfileManager.VERSION);
                }
            }

            @Override // X.InterfaceC1337680knz
            public final InterfaceC1668680tPr LIZJ(final FeedParam feedParam, final Bundle bundle) {
                Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                return new AbstractC1338620kpV(feedParam, bundle) { // from class: X.0klz
                    public final FeedParam C3;
                    public final Bundle G3;
                    public final String H3;
                    public final boolean P2;
                    public View P3;
                    public Music T2;
                    public final String V2;
                    public FeedBottomMusicAnchorLayout V3;
                    public MarqueeView2 b4;
                    public final boolean k4;
                    public final String o3;

                    @Override // X.AbstractC1338620kpV, X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel, X.InterfaceC20053613Rr
                    public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
                        C1024360ced.LIZ(this, j, j2, str);
                    }

                    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC20128713ic
                    public final String getTickerIconType() {
                        return this.H3;
                    }

                    @Override // X.C0LMC
                    public final void LLLZLL() {
                        Aweme currentAweme = getCurrentAweme();
                        if (currentAweme != null && currentAweme.getAwemeType() == 7600) {
                            C1337670kny.LIZIZ.LJIILIIL(getCurrentAweme());
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
                    public final boolean isLiveMixAdaptEnable() {
                        if ("single_song".equals(getEventType())) {
                            return true;
                        }
                        return super.isLiveMixAdaptEnable();
                    }

                    @Override // X.AbstractC1338620kpV, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.InterfaceC1978907iK
                    public final void onAdapterFinish() {
                        View view;
                        super.onAdapterFinish();
                        if (isAwemeLiveMode(getCurrentAweme()) && (view = this.P3) != null && this.mBottomSpace != null) {
                            view.setTranslationY(view.getLayoutParams().height);
                            this.mBottomSpace.getLayoutParams().height = 0;
                            this.mBottomSpace.requestLayout();
                        }
                    }

                    public final void B() {
                        Music music = this.T2;
                        if (music != null) {
                            if (!this.P2 && music.getMatchedPGCSoundInfo() != null && !TextUtils.isEmpty(this.T2.getMatchedPGCSoundInfo().getShowInfo())) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("（");
                                sb.append(getContext().getResources().getString(R.string.__res_0x7f1184dd));
                                sb.append("：");
                                sb.append(this.T2.getMatchedPGCSoundInfo().getShowInfo());
                                sb.append("）");
                                String strRelease = StringBuilderCache.release(sb);
                                MarqueeView2 marqueeView2 = this.b4;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(getContext().getResources().getString(R.string.__res_0x7f1160d1, this.T2.getMusicName(), this.T2.getAuthorName()));
                                sb2.append(strRelease);
                                marqueeView2.setText(StringBuilderCache.release(sb2));
                            } else {
                                this.b4.setText(getContext().getResources().getString(R.string.__res_0x7f1160d1, this.T2.getMusicName(), this.T2.getAuthorName()));
                            }
                            this.b4.LIZIZ();
                            FeedBottomMusicAnchorLayout feedBottomMusicAnchorLayout = this.V3;
                            if (feedBottomMusicAnchorLayout != null) {
                                feedBottomMusicAnchorLayout.LIZ(new C1339240kqV(this.T2, Boolean.valueOf(this.P2), this.V2, this.o3, getEventType()));
                            }
                        }
                    }

                    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
                    public final void onPageSelected() {
                        String enterFrom;
                        long id;
                        String aid;
                        String authorUid;
                        super.onPageSelected();
                        A(getCurrentAweme());
                        FeedParam feedParam2 = this.C3;
                        if (feedParam2 != null && (enterFrom = feedParam2.getEnterFrom()) != null) {
                            if (TextUtils.equals(enterFrom, "music_list")) {
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("enter_from", "music_list");
                                eventMapBuilderNewBuilder.appendParam("bottom_page", "video_feed_enter");
                                eventMapBuilderNewBuilder.appendParam("btn_type", ProfileManager.VERSION);
                                Aweme currentAweme = getCurrentAweme();
                                if (currentAweme != null) {
                                    aid = currentAweme.getAid();
                                    authorUid = currentAweme.getAuthorUid();
                                } else {
                                    aid = null;
                                    authorUid = null;
                                }
                                int i = 1;
                                int i2 = this.mCurrentPosition + 1;
                                if (i2 > 0) {
                                    i = i2;
                                }
                                eventMapBuilderNewBuilder.appendParam("group_id", aid);
                                eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                                eventMapBuilderNewBuilder.appendParam("video_rank", String.valueOf(i));
                                HashMap<String, String> logExtra = this.C3.getLogExtra();
                                if (logExtra != null) {
                                    for (Map.Entry<String, String> entry : logExtra.entrySet()) {
                                        if (entry.getKey() != null) {
                                            eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
                                        }
                                    }
                                }
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("shoot_btn_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.panel.music.MusicFeedPanel", "com.ss.android.ugc.aweme.panel.music.MusicFeedPanel", "logMusicListShootBtnShow", "()V", "0");
                                return;
                            }
                            if (TextUtils.equals(enterFrom, "see_music_2023")) {
                                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder2.appendParam("enter_from", "see_music_2023");
                                Music music = this.T2;
                                if (music != null) {
                                    id = music.getId();
                                } else {
                                    id = 0;
                                }
                                eventMapBuilderNewBuilder2.appendParam("music_id", id);
                                eventMapBuilderNewBuilder2.appendParam("group_id", this.o3);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("shoot_btn_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.panel.music.MusicFeedPanel", "com.ss.android.ugc.aweme.panel.music.MusicFeedPanel", "logSeeMusic2023ShootBtnShow", "()V", "0");
                            }
                        }
                    }

                    @Override // X.C0LMC
                    public final void LLLZLZ(int i) {
                        View view = this.P3;
                        if (view != null) {
                            view.setTranslationY(i);
                        }
                    }

                    public final void A(Aweme aweme) {
                        if (aweme == null || !this.k4) {
                            return;
                        }
                        this.T2 = aweme.getMusic();
                        B();
                    }

                    @Override // com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
                    public final boolean isAwemeLiveMode(Aweme aweme) {
                        if (super.isAwemeLiveMode(aweme) || (aweme != null && aweme.getAwemeType() == 7600)) {
                            return true;
                        }
                        return false;
                    }

                    @Override // X.AbstractC1338620kpV
                    public final void u(View view) {
                        new C1337380knV(getActivity(), getFragment(), this.T2, getCurrentAweme(), this.C3, "single_song", this.G3, this.mCurrentPosition).LIZ(false);
                    }

                    @Override // X.AbstractC1338620kpV
                    public final View z(RelativeLayout relativeLayout) throws Throwable {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d0b3e, relativeLayout, false);
                        this.P3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                        this.V3 = (FeedBottomMusicAnchorLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b76);
                        this.b4 = (MarqueeView2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.P3, R.id.ih7);
                        FeedBottomMusicAnchorLayout feedBottomMusicAnchorLayout = this.V3;
                        if (feedBottomMusicAnchorLayout != null) {
                            feedBottomMusicAnchorLayout.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.P3, R.id.i1q);
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d0b23, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.P3, R.id.b01), true);
                        B();
                        if (!this.H2) {
                            View view = this.P3;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ihu);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ij1);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                            }
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                            }
                        }
                        return this.P3;
                    }

                    @Override // X.C0LMC, com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel, X.AbstractC1970207gv, X.InterfaceC1403770mWa
                    public final void onAttach(Activity activity, Fragment fragment) throws Exception {
                        super.onAttach(activity, fragment);
                        try {
                            FragmentActivity fragmentActivity = (FragmentActivity) getActivity();
                            final HashMap map = (HashMap) this.G3.getSerializable("feed_data_video_log_extra");
                            ((ArrayList) ((C0M1U) ViewModelProviders.of(fragmentActivity).get(C0M1U.class)).a).add(new C03BA() { // from class: X.03B9
                                @Override // X.C03BA
                                public final void LIZ(C03B7 c03b7, Aweme aweme, IFeedViewHolder iFeedViewHolder) {
                                    HashMap map2 = map;
                                    if (map2 != null) {
                                        for (Map.Entry entry : map2.entrySet()) {
                                            c03b7.LIZIZ(entry.getValue(), (String) entry.getKey());
                                        }
                                    }
                                }
                            });
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pa.mu.mus77", "invimex", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }

                    @Override // X.C0LMC, com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
                    public final void onBatchDetailSuccess(List<Aweme> list, List<VerificationFilter> list2) {
                        super.onBatchDetailSuccess(list, list2);
                        Aweme currentAweme = getCurrentAweme();
                        if (currentAweme == null) {
                            int i = this.mCurIndex;
                            if (i >= 0 && i < list.size()) {
                                A(list.get(i));
                                return;
                            }
                            return;
                        }
                        A(currentAweme);
                    }

                    {
                        FeedParam feedParam2;
                        Music music = (Music) bundle.getSerializable("feed_data_music");
                        this.T2 = music;
                        if (music == null) {
                            this.k4 = true;
                        }
                        this.P2 = bundle.getBoolean("feed_data_is_ad", false);
                        this.o3 = bundle.getString("id");
                        bundle.getString("from_group_id");
                        this.V2 = bundle.getString("feed_data_author_id");
                        bundle.getString("track_params");
                        bundle.getString("previous_page");
                        Serializable serializable = bundle.getSerializable("feed_param");
                        if (serializable instanceof FeedParam) {
                            feedParam2 = (FeedParam) serializable;
                        } else {
                            feedParam2 = null;
                        }
                        this.C3 = feedParam2;
                        if (feedParam2 != null) {
                            feedParam2.getFrom();
                        }
                        bundle.getInt("origin_aweme_music_start_time", 0);
                        this.H3 = bundle.getString("ticker_icon_type", "");
                        this.G3 = bundle;
                    }
                };
            }

            @Override // X.InterfaceC1337680knz
            public final InterfaceC1668680tPr LJIILL(FeedParam feedParam, Bundle bundle) {
                Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                return new MusicDetailFeedPanel(feedParam, bundle);
            }

            @Override // X.InterfaceC1337680knz
            public final MusicAwemeList LJI(int i, String str) {
                C1338870kpu c1338870kpu = new C1338870kpu(0);
                c1338870kpu.LJFF(str);
                c1338870kpu.LJII(Long.valueOf(i));
                c1338870kpu.LJIILJJIL.LIZJ(c1338870kpu, C1338870kpu.LJJIFFI[2], 10);
                MusicAwemeList musicAwemeListLIZ = MusicAwemeApi.LIZ(c1338870kpu);
                Intrinsics.checkNotNullExpressionValue(musicAwemeListLIZ, "queryMusicAwemeList(...)");
                return musicAwemeListLIZ;
            }

            @Override // X.InterfaceC1337680knz
            public final void LIZIZ(FragmentActivity context, MatchedSongStruct matchedSongStruct, MusicDetailFragmentData pageData) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(pageData, "pageData");
                C1348040l4h.LIZJ(context, matchedSongStruct, pageData);
            }

            @Override // X.InterfaceC1337680knz
            public final void LIZ(Music music, MusicDetailFragmentData musicPageData, String str) {
                Intrinsics.checkNotNullParameter(music, "music");
                Intrinsics.checkNotNullParameter(musicPageData, "musicPageData");
                C1337530knk.LJ(music, musicPageData, "trends_page", str, null, 16);
            }

            @Override // X.InterfaceC1337680knz
            public final OriginalMusicList LJIIJ(String str, String str2, String loadOptions) {
                Intrinsics.checkNotNullParameter(loadOptions, "loadOptions");
                return MusicAwemeApi.LIZ.fetchOriginalNewStyleMusicList(str, str2, 3, 0, loadOptions).get();
            }

            @Override // X.InterfaceC1337680knz
            public final void LJIIJJI(Music music, MusicDetailFragmentData musicPageData, String str) {
                Intrinsics.checkNotNullParameter(music, "music");
                Intrinsics.checkNotNullParameter(musicPageData, "musicPageData");
                C1337530knk.LIZJ(music, musicPageData, str, "trends_page", null, 16);
            }

            @Override // X.InterfaceC1337680knz
            public final MusicPerformanceResponse LJIIIIZZ(int i, String str, String str2, String cursor) throws ExecutionException, InterruptedException {
                Intrinsics.checkNotNullParameter(cursor, "cursor");
                MusicPerformanceResponse musicPerformanceResponse = MusicAwemeApi.LIZ.fetchMusicPerformance(str, str2, cursor, i).get();
                Intrinsics.checkNotNullExpressionValue(musicPerformanceResponse, "fetchMusicPerformanceList(...)");
                return musicPerformanceResponse;
            }

            @Override // X.InterfaceC1337680knz
            public final void LJII(Context context, Music music, MusicDetailFragmentData pageData, EnterMiniMethod enterMiniMethod) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(music, "music");
                Intrinsics.checkNotNullParameter(pageData, "pageData");
                Intrinsics.checkNotNullParameter(enterMiniMethod, "enterMiniMethod");
                EnterMiniMethod.Companion.getClass();
                C1348040l4h.LIZLLL(context, music, pageData, C2196241Aqh.LIZ("music_detail_sname"), null);
            }

            @Override // X.InterfaceC1337680knz
            public final void LJIILJJIL(FragmentActivity context, Music music, GuideUseLunaScene oldUserScene, GuideUseLunaScene newUserScene, MusicDetailFragmentData pageData, C1345790l14 c1345790l14) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(music, "music");
                Intrinsics.checkNotNullParameter(oldUserScene, "oldUserScene");
                Intrinsics.checkNotNullParameter(newUserScene, "newUserScene");
                Intrinsics.checkNotNullParameter(pageData, "pageData");
                C1348040l4h.LIZ(context, music, oldUserScene, newUserScene, pageData, "trends_page", c1345790l14, null, 128);
            }

            @Override // X.InterfaceC1337680knz
            public final void LJIIIZ(Activity activity, Fragment fragment, Music music, Aweme aweme, FeedParam feedParam, Bundle bundle, int i, String str) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                if (feedParam != null) {
                    new MusicDetailFeedPanel(feedParam, bundle).S(activity, fragment, music, aweme, feedParam, bundle, i, str);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.core.IFollowShotMainService
    public final InterfaceC1338170kom LIZLLL() {
        return new InterfaceC1338170kom() { // from class: X.0kob
            @Override // X.InterfaceC1338170kom
            public final KClass<? extends AbsFlashMobDetailBottomSheet> LIZLLL() {
                return Reflection.getOrCreateKotlinClass(FlashMobDetailBottomSheet.class);
            }

            @Override // X.InterfaceC1338170kom
            public final AbsFlashMobDetailBottomSheet LIZ() {
                return new FlashMobDetailBottomSheet();
            }

            @Override // X.InterfaceC1338170kom
            public final String LIZIZ(FlashMobDetailCommonData flashMobDetailCommonData) {
                Intrinsics.checkNotNullParameter(flashMobDetailCommonData, "<this>");
                return C1338020koX.LIZIZ(flashMobDetailCommonData.getConfigRightButtonSchema(), flashMobDetailCommonData);
            }

            @Override // X.InterfaceC1338170kom
            public final InterfaceC1668680tPr LJFF(FeedParam feedParam) {
                Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                return new FlashMobTopBoardFeedPanel(feedParam);
            }

            @Override // X.InterfaceC1338170kom
            public final InterfaceC1668680tPr LJ(FeedParam feedParam, String str) {
                Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                return new C1338010koW(feedParam, new C1338030koY(null, str, null, null));
            }

            @Override // X.InterfaceC1338170kom
            public final InterfaceC1668680tPr LIZJ(FeedParam feedParam, String str) {
                C1338030koY c1338030koY;
                Intrinsics.checkNotNullParameter(feedParam, "feedParam");
                if (str != null && str.length() != 0) {
                    try {
                        c1338030koY = (C1338030koY) GsonUtil.fromJson(str, C1338030koY.class);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pa.fla1.fla26", "fj", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.log(6, "Tools-Client.sticker", Log.getStackTraceString(e));
                    }
                } else {
                    c1338030koY = null;
                }
                return new C1338010koW(feedParam, c1338030koY);
            }

            @Override // X.InterfaceC1338170kom
            public final void LJI(InteractStickerStruct interactStickerStruct, Aweme aweme, HashMap<String, Object> map) {
                new FlashMobDetailDefaultPresenter().LIZIZ(interactStickerStruct, aweme, map);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.service.core.IFollowShotMainService
    public final InterfaceC1337740ko5 LJ() {
        return new InterfaceC1337740ko5() { // from class: X.0kkw
            @Override // X.InterfaceC1337740ko5
            public final void LIZ() {
                SmartRouter.addInterceptor(new IInterceptor() { // from class: X.0kkv
                    @Override // com.bytedance.router.interceptor.IInterceptor
                    public final String getName() {
                        return "FlashMobSchemaInterceptor";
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
                        return Intrinsics.areEqual(host, "flash_mob");
                    }

                    public static InteractStickerStruct LIZ(Uri uri) {
                        try {
                            InteractStickerStruct[] interactStickerStructArr = (InteractStickerStruct[]) GsonUtil.fromJson(uri.getQueryParameter("sync_stickers"), InteractStickerStruct[].class);
                            if (interactStickerStructArr != null) {
                                for (InteractStickerStruct interactStickerStruct : interactStickerStructArr) {
                                    if (interactStickerStruct.getType() == 24) {
                                        return interactStickerStruct;
                                    }
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.ro.int2.fla9", "pafla1mp", "java/lang/Exception", ProfileManager.VERSION);
                            ToolsLogUtil.e(C418520GMl.LIZIZ, "parseFlashMobParams failed: " + e.getClass().getSimpleName() + ' ' + e.getMessage());
                        }
                        return null;
                    }

                    @Override // com.bytedance.router.interceptor.IInterceptor
                    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                        Uri uri;
                        FlashMobInfoStruct flashMobInfoStruct;
                        String str;
                        String str2;
                        String str3;
                        long jLongValue;
                        String str4;
                        String str5;
                        Object objCreateFailure;
                        FlashMobInfoStruct flashMobInfoStruct2;
                        FlashMobInfoStruct flashMobInfoStruct3;
                        Long longOrNull;
                        FlashMobInfoStruct flashMobInfoStruct4;
                        FlashMobInfoStruct flashMobInfoStruct5;
                        FlashMobInfoStruct flashMobInfoStruct6;
                        if (context == null || routeIntent == null || (uri = routeIntent.getUri()) == null || !Intrinsics.areEqual(uri.getPath(), "/detail")) {
                            return false;
                        }
                        String str6 = "";
                        if (C331201Ad.LIZ) {
                            InteractStickerStruct interactStickerStructLIZ = LIZ(uri);
                            String queryParameter = uri.getQueryParameter("activity_mob_json");
                            if (queryParameter == null) {
                                queryParameter = "";
                            }
                            C1335460kkP c1335460kkP = new C1335460kkP();
                            TrendsInfo trendsInfo = new TrendsInfo();
                            if (interactStickerStructLIZ == null || (flashMobInfoStruct6 = interactStickerStructLIZ.flashMobInfo) == null || (str = flashMobInfoStruct6.id) == null) {
                                str = "";
                            }
                            trendsInfo.flashMobId = str;
                            if (interactStickerStructLIZ == null || (flashMobInfoStruct5 = interactStickerStructLIZ.flashMobInfo) == null || (str2 = flashMobInfoStruct5.text) == null) {
                                str2 = "";
                            }
                            trendsInfo.flashMobTitle = str2;
                            if (interactStickerStructLIZ != null && (flashMobInfoStruct4 = interactStickerStructLIZ.flashMobInfo) != null) {
                                str3 = flashMobInfoStruct4.text;
                            } else {
                                str3 = null;
                            }
                            trendsInfo.title = str3;
                            String queryParameter2 = uri.getQueryParameter("music_id");
                            if (queryParameter2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(queryParameter2)) != null) {
                                jLongValue = longOrNull.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            trendsInfo.musicId = jLongValue;
                            c1335460kkP.LIZ.putSerializable("trends_info", trendsInfo);
                            c1335460kkP.LIZJ(3);
                            c1335460kkP.LIZ.putBoolean("trends_from_flash_mob", true);
                            Pair[] pairArr = new Pair[6];
                            String queryParameter3 = uri.getQueryParameter("enter_from");
                            if (queryParameter3 == null) {
                                queryParameter3 = "";
                            }
                            pairArr[0] = TuplesKt.to("enter_from", queryParameter3);
                            String queryParameter4 = uri.getQueryParameter("shoot_way");
                            if (queryParameter4 == null) {
                                queryParameter4 = "";
                            }
                            pairArr[1] = TuplesKt.to("shoot_way", queryParameter4);
                            String queryParameter5 = uri.getQueryParameter("enter_method");
                            if (queryParameter5 == null) {
                                queryParameter5 = "";
                            }
                            pairArr[2] = TuplesKt.to("enter_method", queryParameter5);
                            String queryParameter6 = uri.getQueryParameter("previous_page");
                            if (queryParameter6 == null) {
                                queryParameter6 = "";
                            }
                            pairArr[3] = TuplesKt.to("previous_page", queryParameter6);
                            String queryParameter7 = uri.getQueryParameter("shoot_previous_page");
                            if (queryParameter7 == null) {
                                queryParameter7 = "";
                            }
                            pairArr[4] = TuplesKt.to("shoot_previous_page", queryParameter7);
                            pairArr[5] = TuplesKt.to("activity_mob_json", queryParameter);
                            c1335460kkP.LIZIZ(MapsKt__MapsKt.hashMapOf(pairArr));
                            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://trends/detail/");
                            smartRouteBuildRoute.withParam(c1335460kkP.LIZ);
                            smartRouteBuildRoute.open();
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            if (interactStickerStructLIZ != null && (flashMobInfoStruct3 = interactStickerStructLIZ.flashMobInfo) != null) {
                                str4 = flashMobInfoStruct3.id;
                            } else {
                                str4 = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("flash_mob_id", str4);
                            if (interactStickerStructLIZ != null && (flashMobInfoStruct2 = interactStickerStructLIZ.flashMobInfo) != null) {
                                str5 = flashMobInfoStruct2.text;
                            } else {
                                str5 = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("flash_mob_title", str5);
                            eventMapBuilderNewBuilder.appendParam("trends_type", "ugc_flash");
                            eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
                            String queryParameter8 = uri.getQueryParameter("enter_method");
                            if (queryParameter8 != null) {
                                str6 = queryParameter8;
                            }
                            eventMapBuilderNewBuilder.appendParam("enter_method", str6);
                            try {
                                objCreateFailure = JSONObjectProtectorUtils.getString(new JSONObject(queryParameter), "is_from_homepage_publish_guide");
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext.ro.int2.fla9", "gparfacj", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = null;
                            }
                            eventMapBuilderNewBuilder.appendParamIfNotNull("is_from_homepage_publish_guide", (String) objCreateFailure);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_flash_mob_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.tools.external.router.interceptor.FlashMobSchemaInterceptor", "com.ss.android.ugc.aweme.tools.external.router.interceptor.FlashMobSchemaInterceptor", "onInterceptRoute", "(Landroid/content/Context;Lcom/bytedance/router/RouteIntent;)Z", "0");
                            return true;
                        }
                        InteractStickerStruct interactStickerStructLIZ2 = LIZ(uri);
                        if (interactStickerStructLIZ2 != null) {
                            Comparable queryParameter9 = uri.getQueryParameter("detail_page_only_title");
                            if (queryParameter9 == null && ((flashMobInfoStruct = interactStickerStructLIZ2.flashMobInfo) == null || (queryParameter9 = Integer.valueOf(flashMobInfoStruct.onlyTitle)) == null)) {
                                queryParameter9 = 0;
                            }
                            String queryParameter10 = uri.getQueryParameter("is_full_page");
                            HashMap<String, Object> map = new HashMap<>();
                            String queryParameter11 = uri.getQueryParameter("enter_from");
                            if (queryParameter11 == null) {
                                queryParameter11 = "";
                            }
                            map.put("enter_from", queryParameter11);
                            String queryParameter12 = uri.getQueryParameter("shoot_way");
                            if (queryParameter12 == null) {
                                queryParameter12 = "";
                            }
                            map.put("shoot_way", queryParameter12);
                            String queryParameter13 = uri.getQueryParameter("enter_method");
                            if (queryParameter13 != null) {
                                str6 = queryParameter13;
                            }
                            map.put("enter_method", str6);
                            Comparable queryParameter14 = uri.getQueryParameter("default_insert_video_source");
                            if (queryParameter14 == null) {
                                queryParameter14 = 0;
                            }
                            map.put("default_insert_video_source", queryParameter14);
                            String queryParameter15 = uri.getQueryParameter("pre_insert_aweme_ids");
                            if (queryParameter15 != null) {
                                map.put("pre_insert_aweme_ids", queryParameter15);
                            }
                            map.put("detail_page_only_title", queryParameter9);
                            String queryParameter16 = uri.getQueryParameter("music_id");
                            if (queryParameter16 != null) {
                                map.put("music_id", queryParameter16);
                            }
                            String queryParameter17 = uri.getQueryParameter("sticker_id");
                            if (queryParameter17 != null) {
                                map.put("sticker_id", queryParameter17);
                            }
                            String queryParameter18 = uri.getQueryParameter("activity_mob_json");
                            if (queryParameter18 != null) {
                                map.put("activity_mob_json", queryParameter18);
                            }
                            String queryParameter19 = uri.getQueryParameter("background_dim_enable");
                            if (queryParameter19 != null) {
                                map.put("background_dim_enable", queryParameter19);
                            }
                            String queryParameter20 = uri.getQueryParameter("config_title");
                            if (queryParameter20 != null) {
                                map.put("config_title", queryParameter20);
                            }
                            String queryParameter21 = uri.getQueryParameter("config_right_button_text");
                            if (queryParameter21 != null) {
                                map.put("config_right_button_text", queryParameter21);
                            }
                            String queryParameter22 = uri.getQueryParameter("config_right_button_schema");
                            if (queryParameter22 != null) {
                                map.put("config_right_button_schema", queryParameter22);
                            }
                            if (queryParameter10 != null) {
                                map.put("is_full_page", queryParameter10);
                            }
                            try {
                                if (Intrinsics.areEqual(ProfileManager.VERSION, queryParameter10)) {
                                    map.put("is_playing", Boolean.valueOf(((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()));
                                    ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIIIZ();
                                }
                                C1338160kol.LIZIZ.LJI(interactStickerStructLIZ2, null, map);
                                return true;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.ro.int2.fla9", "ointrou", "java/lang/Exception", ProfileManager.VERSION);
                                return true;
                            }
                        }
                        return true;
                    }
                });
                SmartRouter.addInterceptor(new IInterceptor() { // from class: X.0kkQ
                    @Override // com.bytedance.router.interceptor.IInterceptor
                    public final String getName() {
                        return "TrendsSchemaInterceptor";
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
                        return Intrinsics.areEqual(host, "trends");
                    }

                    @Override // com.bytedance.router.interceptor.IInterceptor
                    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                        Uri uri;
                        if (context == null || routeIntent == null || (uri = routeIntent.getUri()) == null || !Intrinsics.areEqual(uri.getPath(), "/detail")) {
                            return false;
                        }
                        C1335460kkP c1335460kkP = new C1335460kkP();
                        String queryParameter = uri.getQueryParameter("aweme_id");
                        if (queryParameter != null) {
                            c1335460kkP.LIZ.putString("aweme_id", queryParameter);
                        }
                        try {
                            TrendsInfo trendsInfo = (TrendsInfo) GsonUtil.fromJson(uri.getQueryParameter("trends_info"), TrendsInfo.class);
                            if (trendsInfo != null) {
                                c1335460kkP.LIZ.putSerializable("trends_info", trendsInfo);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext.ro.int2.tre11", "patre1i", "java/lang/Exception", ProfileManager.VERSION);
                            ToolsLogUtil.e(C1337940koP.LIZIZ, O.C("parseTrendsInfo failed: ", e.getClass().getSimpleName(), ", ", e.getMessage()));
                        }
                        c1335460kkP.LIZJ(3);
                        Pair[] pairArr = new Pair[6];
                        String queryParameter2 = uri.getQueryParameter("enter_from");
                        String str = "";
                        if (queryParameter2 == null) {
                            queryParameter2 = "";
                        }
                        pairArr[0] = TuplesKt.to("enter_from", queryParameter2);
                        String queryParameter3 = uri.getQueryParameter("shoot_way");
                        if (queryParameter3 == null) {
                            queryParameter3 = "";
                        }
                        pairArr[1] = TuplesKt.to("shoot_way", queryParameter3);
                        String queryParameter4 = uri.getQueryParameter("enter_method");
                        if (queryParameter4 == null) {
                            queryParameter4 = "";
                        }
                        pairArr[2] = TuplesKt.to("enter_method", queryParameter4);
                        String queryParameter5 = uri.getQueryParameter("previous_page");
                        if (queryParameter5 == null) {
                            queryParameter5 = "";
                        }
                        pairArr[3] = TuplesKt.to("previous_page", queryParameter5);
                        String queryParameter6 = uri.getQueryParameter("shoot_previous_page");
                        if (queryParameter6 == null) {
                            queryParameter6 = "";
                        }
                        pairArr[4] = TuplesKt.to("shoot_previous_page", queryParameter6);
                        String queryParameter7 = uri.getQueryParameter("activity_mob_json");
                        if (queryParameter7 != null) {
                            str = queryParameter7;
                        }
                        pairArr[5] = TuplesKt.to("activity_mob_json", str);
                        c1335460kkP.LIZIZ(MapsKt__MapsKt.hashMapOf(pairArr));
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://trends/detail/");
                        smartRouteBuildRoute.withParam(c1335460kkP.LIZ);
                        smartRouteBuildRoute.open();
                        return true;
                    }
                });
                SmartRouter.addInterceptor(new IInterceptor() { // from class: X.0kkz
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
                        if (LIZ(routeIntent) != null) {
                            return true;
                        }
                        return false;
                    }

                    public static InterfaceC1335830kl0 LIZ(RouteIntent routeIntent) {
                        Uri uri;
                        List<String> pathSegments;
                        Object orNull;
                        Object obj = null;
                        if (routeIntent == null || (uri = routeIntent.getUri()) == null || !Intrinsics.areEqual(uri.getAuthority(), "follow_shoot") || (pathSegments = uri.getPathSegments()) == null || !Intrinsics.areEqual(CollectionsKt___CollectionsKt.firstOrNull((List) pathSegments), "choose_popup") || (orNull = CollectionsKt___CollectionsKt.getOrNull(pathSegments, 1)) == null) {
                            return null;
                        }
                        InterfaceC1335830kl0.LIZ.getClass();
                        Iterator<T> it = C1335840kl1.LIZIZ.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (Intrinsics.areEqual(orNull, ((InterfaceC1335830kl0) next).getName())) {
                                obj = next;
                                break;
                            }
                        }
                        return (InterfaceC1335830kl0) obj;
                    }

                    @Override // com.bytedance.router.interceptor.IInterceptor
                    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                        Uri uri;
                        InterfaceC1335830kl0 interfaceC1335830kl0LIZ = LIZ(routeIntent);
                        if (interfaceC1335830kl0LIZ == null || routeIntent == null || (uri = routeIntent.getUri()) == null) {
                            return false;
                        }
                        Intent extra = routeIntent.getExtra();
                        Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
                        return interfaceC1335830kl0LIZ.LIZ(context, uri, extra);
                    }
                });
            }
        };
    }
}
