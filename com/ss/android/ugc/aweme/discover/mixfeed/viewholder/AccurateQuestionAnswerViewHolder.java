package com.ss.android.ugc.aweme.discover.mixfeed.viewholder;

import X.AbstractC1023460cdB;
import X.AbstractC888220Ym9;
import X.AnonymousClass0182;
import X.C012H;
import X.C0W41;
import X.C0Y06;
import X.C0Y1L;
import X.C0YFS;
import X.C0YNC;
import X.C0YQR;
import X.C0YR2;
import X.C0YSV;
import X.C0YWY;
import X.C0YXW;
import X.C1074360dxH;
import X.C10838045p;
import X.C1167820gO1;
import X.C1192970h2a;
import X.C1338790kpm;
import X.C14HI;
import X.C1697090u9g;
import X.C19893212lj;
import X.C1EAQ;
import X.C2251908lG;
import X.C2252208lJ;
import X.C405220Fnx;
import X.C562600LvD;
import X.C792870Uwk;
import X.C850710XIs;
import X.C860070Xhq;
import X.C860370XiK;
import X.C861680XkR;
import X.C863700Xnh;
import X.C865090Xpw;
import X.C865110Xpy;
import X.C866400Xs3;
import X.C867720XuB;
import X.C869560Xx9;
import X.C869900Xxh;
import X.C871580Y0z;
import X.C871740Y1p;
import X.C871930Y2i;
import X.C876050YIe;
import X.C877410YNk;
import X.C881450YbE;
import X.C890720YqB;
import X.C894790Ywk;
import X.InterfaceC871420Y0j;
import X.InterfaceC872300Y3t;
import X.InterfaceC887030YkE;
import X.InterfaceC887450Yku;
import X.InterfaceC887490Yky;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS1S0500000_4;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS12S1100000_21;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.detail.model.VideoViewLocation;
import com.ss.android.ugc.aweme.discover.absettings.SearchInitIndexFixAB;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.SearchLynxViewHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.SearchMixInnerRecyclerView;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.AccurateQuestionAnswerViewHolder;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.card.popular.api.PopularRecommendEvent;
import com.ss.android.ugc.aweme.dsp.settings.MusicSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.search.SearchAnchorStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchShopStruct;
import com.ss.android.ugc.aweme.feed.model.search.SearchViewControlStruct;
import com.ss.android.ugc.aweme.feed.model.search.ShortAnswer;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstractSections;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedTagLayout2;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.view.MixVideoAvatarImageWithVerify;
import com.ss.android.ugc.aweme.flowfeed.view.MusicTimeView;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.CreateTimeConfig;
import com.ss.android.ugc.aweme.search.SubTag;
import com.ss.android.ugc.aweme.search.UserTag;
import com.ss.android.ugc.aweme.search.components.tool.ChannelLogDataWrapper;
import com.ss.android.ugc.aweme.search.feedback.IFeedbackEntrance;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.utils.SearchRouter;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.search.utils.SearchTouchDelegate;
import com.ss.android.ugc.aweme.search.utils.channellog.handler.AnchorEntranceEventLogHandler;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPlayerProgressbar;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView;
import com.ss.android.ugc.aweme.views.MentionTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class AccurateQuestionAnswerViewHolder extends SearchMixCommonVideoViewHolder implements InterfaceC887450Yku, InterfaceC887490Yky {
    public static final /* synthetic */ int n6 = 0;
    public final FollowFeedLayout K5;
    public MentionTextView L5;
    public MentionTextView M5;
    public C865110Xpy N5;
    public C2251908lG O5;
    public long P5;
    public C865090Xpw Q5;
    public boolean R5;
    public int S5;
    public int T5;
    public final Lazy U5;
    public final Lazy V5;
    public final Lazy W5;
    public final Lazy X5;
    public final Lazy Y5;
    public View Z5;
    public final int a6;
    public final View b6;
    public final DmtTextView c6;
    public final Lazy d6;
    public final Lazy e6;
    public SearchLynxViewHolder f6;
    public SearchLynxViewHolder g6;
    public String h6;
    public boolean i6;
    public int j6;
    public int k6;
    public DmtToast l6;
    public ViewOutlineProvider m6;

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void F2() {
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void R3(long j) {
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void V3() {
    }

    @Override // X.InterfaceC887450Yku
    public final IFeedbackEntrance g() {
        return null;
    }

    @Override // X.C868340XvB
    public final String n4() {
        throw null;
    }

    @Override // X.InterfaceC887450Yku
    public final InterfaceC887030YkE LJJJJZI() {
        return LJLJI();
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void t3() {
        C5("click_pic");
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void D2() {
        ViewGroup viewGroup = this.f2482O;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void I3() {
        this.h6 = "videoinfo";
        super.I3();
        C5("click_video");
    }

    @Override // X.InterfaceC887450Yku
    public final IFeedbackEntrance LJLJI() {
        return (IFeedbackEntrance) this.U5.getValue();
    }

    @Override // X.InterfaceC887490Yky
    public final void LLLLZIL() {
        C869900Xxh.LIZ(this.P);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void H2() {
        super.H2();
        FollowFeedTagLayout2 followFeedTagLayout2 = this.f2486t;
        if (followFeedTagLayout2 != null) {
            followFeedTagLayout2.r = new ACListenerS40S0100000_2(this, 1861);
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final Context getContext() {
        Context context = super.getContext();
        if (context == null) {
            Lazy lazy = SearchTools.LIZ;
            FragmentActivity fragmentActivityLJIIIZ = SearchTools.LJIIIZ(this.itemView);
            if (fragmentActivityLJIIIZ == null) {
                return SearchTools.LIZIZ();
            }
            return fragmentActivityLJIIIZ;
        }
        return context;
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB
    public final void k4() {
        DetailFeedManager.LIZ.getClass();
        DetailFeedManager.LIZ().trackDetailPageLaunch("search");
        i4();
        InterfaceC871420Y0j interfaceC871420Y0j = this.t5;
        if (interfaceC871420Y0j != null) {
            interfaceC871420Y0j.onEvent(PopularRecommendEvent.EXPAND_VIDEO, null);
        }
    }

    @Override // X.C868340XvB
    public final Pair<Integer, Integer> l4() {
        CreateTimeConfig createTimeConfig;
        Integer position;
        Aweme aweme = this.b;
        if (aweme != null && (createTimeConfig = aweme.getCreateTimeConfig()) != null && (position = createTimeConfig.getPosition()) != null && position.intValue() == 2) {
            Pair<Integer, Integer> pairL4 = super.l4();
            Intrinsics.checkNotNull(pairL4);
            return pairL4;
        }
        return new Pair<>(20, 20);
    }

    public final void x5() {
        View view = this.Z5;
        if (view != null) {
            view.setVisibility(8);
        }
        this.n4.setOutlineProvider(new C10838045p(this.n4.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0705dd)));
        this.n4.setClipToOutline(true);
    }

    public final boolean F5() {
        SearchExtraStruct searchExtraStruct;
        Aweme aweme;
        String schema;
        SearchExtraStruct searchExtraStruct2;
        SearchAnchorStruct searchAnchorStruct;
        SearchExtraStruct searchExtraStruct3;
        SearchAnchorStruct searchAnchorStruct2;
        SearchExtraStruct searchExtraStruct4;
        SearchViewControlStruct searchViewControlStruct;
        Aweme aweme2 = this.b;
        if (aweme2 == null || (searchExtraStruct = aweme2.getSearchExtraStruct()) == null || searchExtraStruct.getSearchAnchorStruct() == null || ((aweme = this.b) != null && (searchExtraStruct4 = aweme.getSearchExtraStruct()) != null && (searchViewControlStruct = searchExtraStruct4.getSearchViewControlStruct()) != null && searchViewControlStruct.getHideAllAnchor())) {
            return false;
        }
        Aweme aweme3 = this.b;
        String rawData = null;
        if (aweme3 != null && (searchExtraStruct3 = aweme3.getSearchExtraStruct()) != null && (searchAnchorStruct2 = searchExtraStruct3.getSearchAnchorStruct()) != null) {
            schema = searchAnchorStruct2.getSchema();
        } else {
            schema = null;
        }
        if (!TextUtils.isEmpty(schema)) {
            Aweme aweme4 = this.b;
            if (aweme4 != null && (searchExtraStruct2 = aweme4.getSearchExtraStruct()) != null && (searchAnchorStruct = searchExtraStruct2.getSearchAnchorStruct()) != null) {
                rawData = searchAnchorStruct.getRawData();
            }
            if (!TextUtils.isEmpty(rawData)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void J2() {
        SearchExtraStruct searchExtraStruct;
        Aweme aweme;
        String scheme;
        SearchExtraStruct searchExtraStruct2;
        SearchShopStruct searchShopStruct;
        SearchLynxViewHolder searchLynxViewHolder;
        ViewStub viewStub;
        SearchExtraStruct searchExtraStruct3;
        SearchShopStruct searchShopStruct2;
        SearchExtraStruct searchExtraStruct4;
        SearchShopStruct searchShopStruct3;
        SearchExtraStruct searchExtraStruct5;
        SearchViewControlStruct searchViewControlStruct;
        Aweme aweme2 = this.b;
        if (aweme2 != null && (searchExtraStruct = aweme2.getSearchExtraStruct()) != null && searchExtraStruct.getSearchShopStruct() != null && ((aweme = this.b) == null || (searchExtraStruct5 = aweme.getSearchExtraStruct()) == null || (searchViewControlStruct = searchExtraStruct5.getSearchViewControlStruct()) == null || !searchViewControlStruct.getHideAllAnchor())) {
            Aweme aweme3 = this.b;
            String rawData = null;
            if (aweme3 != null && (searchExtraStruct4 = aweme3.getSearchExtraStruct()) != null && (searchShopStruct3 = searchExtraStruct4.getSearchShopStruct()) != null) {
                scheme = searchShopStruct3.getScheme();
            } else {
                scheme = null;
            }
            if (!TextUtils.isEmpty(scheme)) {
                Aweme aweme4 = this.b;
                if (aweme4 != null && (searchExtraStruct3 = aweme4.getSearchExtraStruct()) != null && (searchShopStruct2 = searchExtraStruct3.getSearchShopStruct()) != null) {
                    rawData = searchShopStruct2.getRawData();
                }
                if (!TextUtils.isEmpty(rawData)) {
                    View itemView = this.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    if (this.f6 == null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.y_1_res_0x7f0aa4ee)) != null) {
                        viewStub.setLayoutResource(R.layout.__res_0x7f0d30e5);
                        View viewInflate = viewStub.inflate();
                        if (viewInflate instanceof ViewGroup) {
                            this.f6 = C860070Xhq.LIZ((ViewGroup) viewInflate);
                        }
                        o2(4.0f, 0.0f, viewInflate);
                    }
                    Aweme aweme5 = this.b;
                    if (aweme5 != null && (searchExtraStruct2 = aweme5.getSearchExtraStruct()) != null && (searchShopStruct = searchExtraStruct2.getSearchShopStruct()) != null && (searchLynxViewHolder = this.f6) != null) {
                        String scheme2 = searchShopStruct.getScheme();
                        if (scheme2 == null) {
                            scheme2 = "";
                        }
                        String rawData2 = searchShopStruct.getRawData();
                        if (rawData2 == null) {
                            rawData2 = "";
                        }
                        searchLynxViewHolder.LIZ(new C894790Ywk(scheme2, rawData2, this.u5, l5(), this.b, 0, 0, 0L, null, null, 2016));
                    }
                    TextView textView = this.C;
                    if (textView != null) {
                        textView.setVisibility(8);
                    }
                    View view = this.D;
                    if (view == null) {
                        return;
                    }
                    view.setVisibility(8);
                    return;
                }
            }
        }
        SearchLynxViewHolder searchLynxViewHolder2 = this.f6;
        if (searchLynxViewHolder2 != null) {
            searchLynxViewHolder2.hide();
        }
        super.J2();
    }

    public final void z5() {
        String aid;
        Integer numValueOf;
        VideoAbstract videoAbstract;
        if (this.P5 < 0) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - this.P5);
        eventMapBuilderNewBuilder.appendParam("enter_from", "general_search");
        Aweme aweme = this.b;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = this.b;
        String aid2 = null;
        if (aweme2 != null && (videoAbstract = aweme2.videoAbstract) != null) {
            numValueOf = Integer.valueOf(videoAbstract.getSectionsType());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("has_part", numValueOf);
        eventMapBuilderNewBuilder.appendParam("is_fullscreen", "0");
        eventMapBuilderNewBuilder.appendParam("search_id", LJJJIL().LJIIL);
        Aweme aweme3 = this.b;
        if (aweme3 != null) {
            aid2 = aweme3.getAid();
        }
        eventMapBuilderNewBuilder.appendParam("search_result_id", String.valueOf(aid2));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("layer_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.discover.mixfeed.viewholder.AccurateQuestionAnswerViewHolder", "com.ss.android.ugc.aweme.discover.mixfeed.viewholder.AccurateQuestionAnswerViewHolder", "mobAbstractMaskDuration", "()V", "0");
        this.P5 = -1L;
    }

    @Override // X.C868340XvB
    public final void i4() throws JSONException {
        String keyword;
        boolean z;
        long jCurrentTimeMillis;
        String keyword2;
        String searchFrom;
        String str;
        int iHashCode;
        C1EAQ c1eaqLIZ;
        String creativeIdStr;
        String logExtra;
        String creativeIdStr2;
        boolean z2;
        AbstractC888220Ym9 abstractC888220Ym9;
        Aweme aweme = this.b;
        if (aweme == null) {
            return;
        }
        boolean zLIZIZ = C405220Fnx.LIZIZ(aweme);
        c5();
        Aweme aweme2 = this.b;
        String str2 = this.p1;
        Task.callInBackground(new ACallableS12S1100000_21(aweme2, str2, 1));
        C890720YqB c890720YqBLJIIJJI = CommercialFlowFeedService.LIZ().LJIIJJI();
        if (c890720YqBLJIIJJI != null) {
            c890720YqBLJIIJJI.LJ(this.b.getAid());
        }
        String creativeIdStr3 = null;
        if (SearchInitIndexFixAB.LIZ()) {
            AbstractC1023460cdB abstractC1023460cdBO4 = o4();
            if ((abstractC1023460cdBO4 instanceof AbstractC888220Ym9) && (abstractC888220Ym9 = (AbstractC888220Ym9) abstractC1023460cdBO4) != null) {
                abstractC888220Ym9.getAwemeList();
            }
        }
        C562600LvD.LIZ = o4();
        C0Y1L.LIZIZ().LIZLLL(q4());
        p pVarF3 = f3();
        C0Y1L.LIZIZ().LIZJ = -1L;
        C0Y1L.LIZIZ().LJII = true;
        if (pVarF3 != null) {
            wI();
            pVarF3.LJI = null;
        }
        this.m5 = true;
        V4(true);
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("search_id", LJJJIL().LJIIL);
        Aweme mAweme = this.b;
        Intrinsics.checkNotNullExpressionValue(mAweme, "mAweme");
        jSONObject.put("search_result_id", w5(mAweme));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        itemMobParamLJJJIL.LJIJJ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        j4();
        FollowFeedLayout followFeedLayout = this.K5;
        Aweme aweme3 = this.b;
        SearchResultParam searchResultParam = this.u5;
        if (searchResultParam != null) {
            keyword = searchResultParam.getKeyword();
        } else {
            keyword = null;
        }
        int iL5 = l5();
        Aweme aweme4 = this.b;
        if (aweme4 != null && aweme4.isAd()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            creativeIdStr3 = "";
        } else {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.b);
            if (awemeRawAdLIZIZ != null) {
                creativeIdStr3 = awemeRawAdLIZIZ.getCreativeIdStr();
            }
        }
        p pVarF32 = f3();
        if (pVarF32 != null && pVarF32.LIZLLL != -1) {
            jCurrentTimeMillis = System.currentTimeMillis() - pVarF32.LIZLLL;
        } else {
            jCurrentTimeMillis = 0;
        }
        C0YSV.LJFF(iL5, jCurrentTimeMillis, followFeedLayout, aweme3, "general_search", keyword, creativeIdStr3, "", this.h6, "", "", ProfileManager.VERSION, "");
        C19893212lj.LJI("general_search");
        Bundle bundle = new Bundle();
        SearchResultParam searchResultParam2 = this.u5;
        if (searchResultParam2 != null) {
            keyword2 = searchResultParam2.getKeyword();
        } else {
            keyword2 = null;
        }
        bundle.putString("search_keyword", keyword2);
        bundle.putString("id", this.b.getAid());
        SearchResultParam searchResultParam3 = this.u5;
        if (searchResultParam3 != null) {
            searchFrom = searchResultParam3.getSearchFrom();
        } else {
            searchFrom = null;
        }
        if (!Intrinsics.areEqual(searchFrom, "comment_named_entity_search")) {
            str = "";
        } else {
            str = "comment_named_entity";
        }
        bundle.putString("structure_enter_method", str);
        bundle.putString("refer", str2);
        bundle.putString("video_from", "from_search_mix");
        bundle.putInt("profile_enterprise_type", aweme2.getEnterpriseType());
        bundle.putInt("page_type", 1);
        bundle.putString("userid", null);
        boolean z3 = C860370XiK.LIZ;
        if (z3) {
            bundle.putBoolean("videodetail_watched_monitor", z3);
            bundle.putInt("adater_hash_code", C0YQR.LIZ);
        }
        bundle.putString("live_enter_method", "live_cell");
        bundle.putInt("search_result_level", 1);
        bundle.putString("search_id", LJJJIL().LJIIL);
        bundle.putString("search_result_id", String.valueOf(aweme2.getAid()));
        int iL52 = l5();
        int i = this.b.searchPositionToInternal;
        if (i >= 0) {
            iL52 = i;
        }
        bundle.putInt("init_index", iL52);
        bundle.putBoolean("report_play_time_in_detail", true);
        ActivityUtil activityUtilActivity = AhaUtil.Companion.activity();
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Activity activityByContext = activityUtilActivity.getActivityByContext(context);
        if (activityByContext != null) {
            iHashCode = activityByContext.hashCode();
        } else {
            iHashCode = -1;
        }
        bundle.putInt("enter_from_hash_code", iHashCode);
        if (!C0W41.LIZ(aweme2)) {
            if (this.i6 && Intrinsics.areEqual(this.h6, "textinfo")) {
                z2 = true;
            } else {
                z2 = false;
            }
            bundle.putBoolean("is_long_desc", z2);
            this.i6 = false;
        }
        Map<String, String> mapLJ = C0YR2.LJ(aweme2, "pass_to_feed_inner", str2, LJJJIL());
        Intrinsics.checkNotNull(mapLJ, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
        HashMap map = (HashMap) mapLJ;
        map.put("search_trace_button_type", "video_player");
        map.put("pipeline_version", ProfileManager.VERSION);
        map.put("enter_from", this.p1);
        map.put("is_fullscreen", ProfileManager.VERSION);
        if (C1338790kpm.LIZ(aweme2)) {
            map.put("search_enter_from", "general_search");
            map.put("search_enter_from_second", UGCMonitor.TYPE_VIDEO);
        }
        if (aweme2.isAd() && C861680XkR.LIZ()) {
            AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
            if (awemeRawAdLIZIZ2 == null || (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) == null) {
                creativeIdStr = "";
            }
            map.put("search_result_id", creativeIdStr);
            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2);
            if (awemeRawAdLIZIZ3 == null || (logExtra = awemeRawAdLIZIZ3.getLogExtra()) == null) {
                logExtra = "";
            }
            map.put("log_extra", logExtra);
            AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme2);
            if (awemeRawAdLIZIZ4 == null || (creativeIdStr2 = awemeRawAdLIZIZ4.getCreativeIdStr()) == null) {
                creativeIdStr2 = "";
            }
            map.put("value", creativeIdStr2);
            map.put("token_type", C877410YNk.LJIIJJI(AwemeRawAdExtensions.LIZIZ(aweme2)));
            map.put("result_source", "ad");
            String mEventType = this.p1;
            Intrinsics.checkNotNullExpressionValue(mEventType, "mEventType");
            bundle.putString("event_map_json", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C876050YIe.LIZJ(aweme2, mEventType)));
            bundle.putString("silent_param", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C0YFS.LIZIZ("general_search")));
        }
        String aid = aweme2.getAid();
        if (aid == null) {
            aid = "";
        }
        map.put("list_item_id", aid);
        bundle.putString("search_params", GsonUtil.toJson(map));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("search_result_id", "aweme_id");
        bundle.putString("search_track_map", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        p5();
        bundle.putBoolean("needAutoRecordAnchorDuration", zLIZIZ);
        bundle.putInt("showInnerCommentStyle", this.j6);
        this.j6 = 0;
        bundle.putInt("showVisualSpeechStyle", this.k6);
        this.k6 = 0;
        C1697090u9g.LJ(this.b, bundle, this.p1);
        LJJJIL().LJJIJL = true;
        C0Y06 c0y06 = C0Y06.LIZ;
        Bundle bundle2 = null;
        C0Y06.LJ(new AnchorEntranceEventLogHandler(new ChannelLogDataWrapper(LJJJIL().LJJJJI, (Set) SettingsManager.getInstance().getValueSafely("search_card_cover_white_list", Set.class, C871740Y1p.LIZ))));
        ViewGroup mVideoLayout = this.n4;
        Intrinsics.checkNotNullExpressionValue(mVideoLayout, "mVideoLayout");
        Aweme mAweme2 = this.b;
        Intrinsics.checkNotNullExpressionValue(mAweme2, "mAweme");
        VideoViewLocation videoViewLocationLIZ = C881450YbE.LIZ(mVideoLayout, mAweme2, true);
        if (videoViewLocationLIZ != null) {
            C867720XuB.LIZ(videoViewLocationLIZ, bundle);
            c1eaqLIZ = null;
        } else {
            c1eaqLIZ = ActivityOptionsCompat.LIZ(this.n4, this.K5.getWidth(), this.K5.getHeight());
        }
        SearchRouter searchRouter = SearchRouter.LIZ;
        Context context2 = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C0YXW c0yxwLIZIZ = SearchRouter.LIZIZ(searchRouter, context2);
        c0yxwLIZIZ.LIZIZ(bundle);
        if (c1eaqLIZ != null) {
            bundle2 = c1eaqLIZ.toBundle();
        }
        c0yxwLIZIZ.LIZLLL.withBundleAnimation(bundle2);
        c0yxwLIZIZ.LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00df  */
    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x2() {
        /*
            Method dump skipped, instructions count: 629
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.AccurateQuestionAnswerViewHolder.x2():void");
    }

    @Override // X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void G2() {
        float fLIZIZ;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        CreateTimeConfig createTimeConfig;
        Integer position;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        LinearLayout.LayoutParams layoutParams;
        GradientDrawable gradientDrawable;
        String text;
        TextView textView;
        String relationLabel;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        LinearLayout.LayoutParams layoutParams4;
        UserTag userTag;
        UserTag userTag2;
        Integer style;
        GradientDrawable gradientDrawable2;
        SubTag subTag;
        String name;
        LinearLayout.LayoutParams layoutParams5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        FrameLayout frameLayout;
        super.G2();
        AvatarImageView avatarImageView = this.l;
        if (avatarImageView != null && avatarImageView.getVisibility() == 8 && (frameLayout = this.j) != null) {
            frameLayout.requestLayout();
        }
        View view = (View) this.X5.getValue();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rf9)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        LiveCircleView liveCircleView = this.f2485m;
        if (liveCircleView != null) {
            liveCircleView.getLayoutParams().height = 0;
            liveCircleView.getLayoutParams().width = 0;
            liveCircleView.setVisibility(8);
        }
        Context context = getContext();
        String relationLabel2 = null;
        if (context != null) {
            String strLIZ = C866400Xs3.LIZ(this.b.getCreateTime() * 1000, context);
            if (strLIZ.length() > 0) {
                if (this.b.getCreateTimeConfig() == null) {
                    H5(strLIZ);
                }
                CreateTimeConfig createTimeConfig2 = this.b.getCreateTimeConfig();
                if (createTimeConfig2 != null) {
                    Integer position2 = createTimeConfig2.getPosition();
                    if (position2 != null && position2.intValue() == 1) {
                        H5(strLIZ);
                    } else {
                        Integer position3 = createTimeConfig2.getPosition();
                        if (position3 != null && position3.intValue() == 2) {
                            ViewGroup viewGroup = (ViewGroup) this.X5.getValue();
                            if (viewGroup != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.o);
                            }
                            ViewGroup viewGroup2 = (ViewGroup) this.Y5.getValue();
                            if (viewGroup2 != null) {
                                viewGroup2.setVisibility(0);
                                TextView textView2 = this.o;
                                if (textView2 != null) {
                                    textView2.setVisibility(0);
                                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._12h_res_0x7f0ab63c) == null) {
                                        viewGroup2.addView(textView2);
                                    }
                                }
                            }
                            User author = this.b.getAuthor();
                            if (author != null && (subTag = author.getSubTag()) != null && (name = subTag.getName()) != null && name.length() != 0) {
                                TextView textView3 = (TextView) this.V5.getValue();
                                if (textView3 != null) {
                                    textView3.setVisibility(0);
                                    textView3.setText(name);
                                }
                                TextView textView4 = this.o;
                                if (textView4 != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("· ");
                                    sb.append(strLIZ);
                                    textView4.setText(StringBuilderCache.release(sb));
                                    ViewGroup.LayoutParams layoutParams6 = textView4.getLayoutParams();
                                    if ((layoutParams6 instanceof LinearLayout.LayoutParams) && (layoutParams5 = (LinearLayout.LayoutParams) layoutParams6) != null) {
                                        layoutParams5.leftMargin = (int) UIUtils.dip2Px(textView4.getContext(), 4.0f);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView4, layoutParams5);
                                    }
                                }
                            } else {
                                View view2 = (View) this.V5.getValue();
                                if (view2 != null) {
                                    view2.setVisibility(8);
                                }
                                TextView textView5 = this.o;
                                if (textView5 != null) {
                                    textView5.setText(strLIZ);
                                    ViewGroup.LayoutParams layoutParams7 = textView5.getLayoutParams();
                                    if ((layoutParams7 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams7) != null) {
                                        layoutParams.leftMargin = 0;
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView5, layoutParams);
                                    }
                                }
                            }
                            TextView textView6 = this.o;
                            if (textView6 != null) {
                                if (Intrinsics.areEqual(createTimeConfig2.getFontColor(), "TextQuaternary")) {
                                    textView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060187));
                                } else {
                                    textView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
                                }
                            }
                            User author2 = this.b.getAuthor();
                            if (author2 != null && (userTag2 = author2.getUserTag()) != null && (style = userTag2.getStyle()) != null && style.intValue() == 2) {
                                this.M.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFBF994C"));
                                Drawable background = this.M.getBackground();
                                if ((background instanceof GradientDrawable) && (gradientDrawable2 = (GradientDrawable) background) != null) {
                                    gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1ABF994C"));
                                }
                            } else {
                                this.M.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
                                Drawable background2 = this.M.getBackground();
                                if ((background2 instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background2) != null) {
                                    gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060040));
                                }
                            }
                            User author3 = this.b.getAuthor();
                            if (author3 != null && (userTag = author3.getUserTag()) != null) {
                                text = userTag.getText();
                            } else {
                                text = null;
                            }
                            View view3 = (View) this.X5.getValue();
                            if (view3 != null) {
                                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.rf9);
                            } else {
                                textView = null;
                            }
                            if (text != null && text.length() != 0) {
                                this.M.setVisibility(0);
                                this.M.setText(text);
                                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) text, new char[]{183}, false, 0, 6, (Object) null);
                                if (listSplit$default.size() == 2 && textView == null) {
                                    float fLIZIZ2 = C850710XIs.LIZIZ(2);
                                    float[] fArr = {fLIZIZ2, fLIZIZ2, fLIZIZ2, fLIZIZ2, fLIZIZ2, fLIZIZ2, fLIZIZ2, fLIZIZ2};
                                    ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
                                    shapeDrawable.getPaint().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0618ab));
                                    this.M.setBackground(shapeDrawable);
                                    this.M.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white));
                                    int iLIZIZ = (int) C850710XIs.LIZIZ(1);
                                    int iLIZIZ2 = (int) C850710XIs.LIZIZ(3);
                                    this.M.setPadding(iLIZIZ2, iLIZIZ, iLIZIZ2, iLIZIZ);
                                    this.M.setTypeface(null, 1);
                                    this.M.setText((CharSequence) listSplit$default.get(0));
                                    TextView textView7 = new TextView(context);
                                    textView7.setId(R.id.rf9);
                                    SceneContextHookUtil.setViewInvokePoint(textView7, "com.ss.android.ugc.aweme.discover.mixfeed.viewholder.AccurateQuestionAnswerViewHolder.adjustHeadLayout()");
                                    ((ViewGroup) this.X5.getValue()).addView(textView7);
                                    textView7.setTextSize(10.0f);
                                    textView7.setSingleLine(true);
                                    ShapeDrawable shapeDrawable2 = new ShapeDrawable(new RoundRectShape(fArr, null, null));
                                    shapeDrawable2.getPaint().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0618ae));
                                    textView7.setBackground(shapeDrawable2);
                                    textView7.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white));
                                    textView7.setPadding(iLIZIZ2, iLIZIZ, iLIZIZ2, iLIZIZ);
                                    textView7.setTypeface(null, 1);
                                    textView7.setText((CharSequence) listSplit$default.get(1));
                                    ViewGroup.LayoutParams layoutParams8 = textView7.getLayoutParams();
                                    if ((layoutParams8 instanceof LinearLayout.LayoutParams) && (layoutParams4 = (LinearLayout.LayoutParams) layoutParams8) != null) {
                                        layoutParams4.leftMargin = (int) C850710XIs.LIZIZ(4);
                                        layoutParams4.gravity = 16;
                                    }
                                } else {
                                    float fLIZIZ3 = C850710XIs.LIZIZ(2);
                                    ShapeDrawable shapeDrawable3 = new ShapeDrawable(new RoundRectShape(new float[]{fLIZIZ3, fLIZIZ3, fLIZIZ3, fLIZIZ3, fLIZIZ3, fLIZIZ3, fLIZIZ3, fLIZIZ3}, null, null));
                                    shapeDrawable3.getPaint().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0618ab));
                                    this.M.setBackground(shapeDrawable3);
                                    this.M.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white));
                                    int iLIZIZ3 = (int) C850710XIs.LIZIZ(1);
                                    int iLIZIZ4 = (int) C850710XIs.LIZIZ(3);
                                    this.M.setPadding(iLIZIZ4, iLIZIZ3, iLIZIZ4, iLIZIZ3);
                                    this.M.setTypeface(null, 1);
                                    if (listSplit$default.size() == 2) {
                                        this.M.setText((CharSequence) listSplit$default.get(0));
                                        if (textView != null) {
                                            textView.setVisibility(0);
                                            textView.setText((CharSequence) listSplit$default.get(1));
                                        }
                                    }
                                }
                            } else {
                                User author4 = this.b.getAuthor();
                                if (author4 != null && (relationLabel = author4.getRelationLabel()) != null && relationLabel.length() != 0) {
                                    this.M.setVisibility(0);
                                    TextView textView8 = this.M;
                                    User author5 = this.b.getAuthor();
                                    if (author5 != null) {
                                        relationLabel2 = author5.getRelationLabel();
                                    }
                                    textView8.setText(relationLabel2);
                                } else {
                                    this.M.setVisibility(8);
                                    if (textView != null) {
                                        textView.setVisibility(8);
                                    }
                                }
                            }
                            CircleImageView circleImageView = this.k;
                            if (circleImageView != null && (layoutParams3 = circleImageView.getLayoutParams()) != null) {
                                int iLIZIZ5 = (int) C850710XIs.LIZIZ(32);
                                layoutParams3.height = iLIZIZ5;
                                layoutParams3.width = iLIZIZ5;
                            }
                            AvatarImageView avatarImageView2 = this.l;
                            if (avatarImageView2 != null && (layoutParams2 = avatarImageView2.getLayoutParams()) != null) {
                                int iLIZIZ6 = (int) C850710XIs.LIZIZ(32);
                                layoutParams2.height = iLIZIZ6;
                                layoutParams2.width = iLIZIZ6;
                            }
                            TextView textView9 = this.p;
                            if (textView9 != null) {
                                textView9.setTextSize(15.0f);
                            }
                            View view4 = this.i;
                            if (view4 != null) {
                                view4.setPadding(0, (int) C850710XIs.LIZIZ(9), 0, (int) C850710XIs.LIZIZ(13));
                            }
                        }
                    }
                }
            }
        }
        CircleImageView circleImageView2 = this.k;
        if (circleImageView2 != null) {
            circleImageView2.requestLayout();
        }
        MixVideoAvatarImageWithVerify mixVideoAvatarImageWithVerify = this.Z4;
        if (mixVideoAvatarImageWithVerify != null) {
            Aweme aweme = this.b;
            if (aweme != null && (createTimeConfig = aweme.getCreateTimeConfig()) != null && (position = createTimeConfig.getPosition()) != null && position.intValue() == 2) {
                ViewGroup.LayoutParams layoutParams9 = mixVideoAvatarImageWithVerify.getLayoutParams();
                if ((layoutParams9 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams9) != null) {
                    int iLIZIZ7 = (int) C850710XIs.LIZIZ(8);
                    marginLayoutParams2.leftMargin = iLIZIZ7;
                    marginLayoutParams2.topMargin = iLIZIZ7;
                }
                fLIZIZ = C850710XIs.LIZIZ(16);
            } else {
                ViewGroup.LayoutParams layoutParams10 = mixVideoAvatarImageWithVerify.getLayoutParams();
                if ((layoutParams10 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams10) != null) {
                    int iLIZIZ8 = (int) C850710XIs.LIZIZ(5);
                    marginLayoutParams.leftMargin = iLIZIZ8;
                    marginLayoutParams.topMargin = iLIZIZ8;
                }
                fLIZIZ = C850710XIs.LIZIZ(10);
            }
            mixVideoAvatarImageWithVerify.setVerifyIconSize((int) fLIZIZ);
            mixVideoAvatarImageWithVerify.requestLayout();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0109  */
    @Override // X.C868340XvB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g4() {
        /*
            Method dump skipped, instructions count: 1050
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.AccurateQuestionAnswerViewHolder.g4():void");
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void G3(View view) {
        super.G3(view);
        C5("click_pic");
    }

    @Override // X.C868340XvB
    public final void L4(int i) {
        String str;
        if (i != 0) {
            if (i != 1) {
                return;
            } else {
                str = "click_pause";
            }
        } else {
            str = "click_play";
        }
        C5(str);
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void w3(View view) {
        super.w3(view);
        C5("click_pic");
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        f3();
        SearchLynxViewHolder searchLynxViewHolder = this.f6;
        if (searchLynxViewHolder != null) {
            searchLynxViewHolder.onViewDetachedFromWindow();
        }
        SearchLynxViewHolder searchLynxViewHolder2 = this.g6;
        if (searchLynxViewHolder2 != null) {
            searchLynxViewHolder2.onViewDetachedFromWindow();
        }
        z5();
    }

    public final String w5(Aweme aweme) {
        if (aweme.isAd()) {
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                return awemeRawAdLIZIZ.getCreativeIdStr();
            }
            return null;
        }
        return aweme.getAid();
    }

    public final void G5(boolean z) {
        ViewOutlineProvider viewOutlineProvider;
        if (z) {
            this.m6 = this.n4.getOutlineProvider();
            this.n4.setOutlineProvider(new C869560Xx9(this.n4.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0709fc)));
        } else if ((this.n4.getOutlineProvider() instanceof C869560Xx9) && (viewOutlineProvider = this.m6) != null) {
            this.n4.setOutlineProvider(viewOutlineProvider);
        }
        this.n4.setClipToOutline(true);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void n3(FollowFeedLayout followFeedLayout) {
        super.n3(followFeedLayout);
        ViewGroup viewGroup = this.n4;
        if (viewGroup != null) {
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0XjN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.getContext() != null) {
                        AccurateQuestionAnswerViewHolder accurateQuestionAnswerViewHolder = this.a;
                        if (accurateQuestionAnswerViewHolder.n4 != null) {
                            int iIntValue = (C2303808td.LIZ(accurateQuestionAnswerViewHolder.getContext()).getFirst().intValue() - (((int) C850710XIs.LIZIZ(16)) * 2)) - this.a.n4.getWidth();
                            AccurateQuestionAnswerViewHolder accurateQuestionAnswerViewHolder2 = this.a;
                            SearchTouchDelegate searchTouchDelegateO5 = accurateQuestionAnswerViewHolder2.o5(accurateQuestionAnswerViewHolder2.n4);
                            if (searchTouchDelegateO5 != null) {
                                SearchTouchDelegate.LIZIZ(searchTouchDelegateO5, this.a.n4, 0, 0, iIntValue, 0, null, null, false, false, 480);
                            }
                        }
                    }
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS40S0100000_2(this, 1868));
        if (followFeedLayout == null) {
            return;
        }
        this.L5 = (MentionTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id._22s_res_0x7f0abc94);
        this.M5 = (MentionTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followFeedLayout, R.id._2_z_res_0x7f0abe07);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(final View v) {
        LinearLayout linearLayout;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(v, "v");
        C1192970h2a.LIZ(v, new Runnable() { // from class: X.0Xpv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                super/*com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder*/.onViewAttachedToWindow(v);
                this.a.J2();
                SearchLynxViewHolder searchLynxViewHolder = this.a.f6;
                if (searchLynxViewHolder != null) {
                    searchLynxViewHolder.onViewAttachedToWindow();
                }
                SearchLynxViewHolder searchLynxViewHolder2 = this.a.g6;
                if (searchLynxViewHolder2 != null) {
                    searchLynxViewHolder2.onViewAttachedToWindow();
                }
            }
        });
        View view = (View) this.W5.getValue();
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(this, v, 426));
        }
        C2251908lG c2251908lG = this.O5;
        if (c2251908lG != null && (linearLayout = c2251908lG.LJIIIIZZ) != null && (numValueOf = Integer.valueOf(linearLayout.getVisibility())) != null && numValueOf.intValue() == 0) {
            this.P5 = System.currentTimeMillis();
        }
    }

    public final void B5(String str) {
        String aid;
        String aid2;
        VideoAbstract videoAbstract;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("is_fullscreen", "0");
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        eventMapBuilderNewBuilder.appendParam("aweme_type", "video_abstract");
        eventMapBuilderNewBuilder.appendParam("enter_from", "general_search");
        Aweme aweme = this.b;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("search_id", LJJJIL().LJIIL);
        Aweme aweme2 = this.b;
        Integer numValueOf = null;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("search_result_id", String.valueOf(aid2));
        Aweme aweme3 = this.b;
        if (aweme3 != null && (videoAbstract = aweme3.videoAbstract) != null) {
            numValueOf = Integer.valueOf(videoAbstract.getSectionsType());
        }
        eventMapBuilderNewBuilder.appendParam("has_part", numValueOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_title", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.discover.mixfeed.viewholder.AccurateQuestionAnswerViewHolder", "com.ss.android.ugc.aweme.discover.mixfeed.viewholder.AccurateQuestionAnswerViewHolder", "mobAbstractVideoTitle", "(Ljava/lang/String;)V", "0");
    }

    @Override // X.C868340XvB
    public final void LLJJIJIIJIL(C871930Y2i c871930Y2i) {
        GlobalDoodleConfig globalDoodleConfig;
        Integer numValueOf;
        int duration;
        Video video;
        VideoAbstract videoAbstract;
        super.LLJJIJIIJIL(c871930Y2i);
        Aweme aweme = this.b;
        if ((aweme == null || (videoAbstract = aweme.videoAbstract) == null || videoAbstract.getSections() == null) && (globalDoodleConfig = this.P2) != null && (numValueOf = Integer.valueOf(globalDoodleConfig.displayMusicAnchor)) != null) {
            if (numValueOf.intValue() == 2 || numValueOf.intValue() == 3) {
                Aweme aweme2 = this.b;
                if (aweme2 != null && (video = aweme2.getVideo()) != null) {
                    duration = video.getDuration();
                } else {
                    duration = 0;
                }
                if (duration > this.a6 * 1000) {
                    ((MusicTimeView) this.e6.getValue()).LJIL((int) c871930Y2i.LIZ, c871930Y2i);
                }
            }
        }
    }

    @Override // X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void i3(View root) {
        Intrinsics.checkNotNullParameter(root, "root");
        C1167820gO1 c1167820gO1 = new C1167820gO1(root.getContext());
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_k_res_0x7f0aa506);
        viewStub.setLayoutInflater(c1167820gO1);
        viewStub.setLayoutResource(R.layout.__res_0x7f0d30fd);
        viewStub.inflate();
        ViewStub viewStub2 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_5_res_0x7f0aa4f3);
        viewStub2.setLayoutInflater(c1167820gO1);
        viewStub2.setLayoutResource(R.layout.__res_0x7f0d118c);
        viewStub2.inflate();
        ViewStub viewStub3 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_e_res_0x7f0aa500);
        viewStub3.setLayoutInflater(c1167820gO1);
        viewStub3.setLayoutResource(R.layout.__res_0x7f0d2ebf);
        viewStub3.inflate();
        ViewStub viewStub4 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_d_res_0x7f0aa4ff);
        viewStub4.setLayoutInflater(c1167820gO1);
        viewStub4.setLayoutResource(R.layout.__res_0x7f0d117e);
        viewStub4.inflate();
        ViewStub viewStub5 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.y_z_res_0x7f0aa4ec);
        viewStub5.setLayoutInflater(c1167820gO1);
        viewStub5.setLayoutResource(R.layout.__res_0x7f0d1180);
        p2(viewStub5.inflate(), 4.0f);
        ViewStub viewStub6 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.zaj);
        viewStub6.setLayoutInflater(c1167820gO1);
        viewStub6.setLayoutResource(R.layout.__res_0x7f0d1186);
        viewStub6.inflate();
        ViewStub viewStub7 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.zac);
        viewStub7.setLayoutInflater(c1167820gO1);
        viewStub7.setLayoutResource(R.layout.__res_0x7f0d1195);
        this.Z5 = viewStub7.inflate();
    }

    public final void C5(String str) {
        ShortAnswer shortAnswer;
        MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView;
        String str2;
        String strLIZJ;
        String str3;
        int i;
        int i2;
        String strLIZLLL;
        C863700Xnh c863700XnhLJ;
        String contentText;
        String answerText;
        Aweme aweme = this.b;
        if (aweme == null) {
            return;
        }
        VideoAbstract videoAbstract = aweme.videoAbstract;
        Integer numValueOf = null;
        if (videoAbstract != null) {
            shortAnswer = videoAbstract.getShortAnswer();
        } else {
            shortAnswer = null;
        }
        SearchResultClickMobEvent searchResultClickMobEvent = new SearchResultClickMobEvent(LJJJIL());
        searchResultClickMobEvent.LJJIFFI(aweme.getAuthorUid());
        searchResultClickMobEvent.LJJI("button_type", str);
        searchResultClickMobEvent.LJJIJIIJI("general_search");
        searchResultClickMobEvent.LJJIJIL(aweme.getAid());
        searchResultClickMobEvent.LJJLIIIJ(LJJJIL().LJIILJJIL);
        searchResultClickMobEvent.LJJLIIIJL(LJJJIL().LJIILLIIL);
        searchResultClickMobEvent.LJJLIIJ(Integer.valueOf(l5()));
        searchResultClickMobEvent.LJJLL(LJJJIL().LJIIL);
        searchResultClickMobEvent.LJJZ(LJJJIL().LJFF);
        searchResultClickMobEvent.LJLI(w5(aweme));
        searchResultClickMobEvent.LJZ("deepqa");
        MentionTextView mentionTextView = this.u;
        if (mentionTextView instanceof MaxLinesEllipsizeEndTextView) {
            maxLinesEllipsizeEndTextView = (MaxLinesEllipsizeEndTextView) mentionTextView;
        } else {
            maxLinesEllipsizeEndTextView = null;
        }
        int i3 = 0;
        if (maxLinesEllipsizeEndTextView != null && maxLinesEllipsizeEndTextView.getMisLongDesc()) {
            str2 = "long_text";
        } else {
            str2 = "short_text";
        }
        searchResultClickMobEvent.LJJI("with_feature", str2);
        Intrinsics.checkNotNull(searchResultClickMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
        C865110Xpy c865110Xpy = this.N5;
        if (c865110Xpy != null) {
            strLIZJ = c865110Xpy.LIZJ();
        } else {
            strLIZJ = null;
        }
        searchResultClickMobEvent.LJJI("video_deepqa_type", strLIZJ);
        searchResultClickMobEvent.LJJI("has_highlight_text", String.valueOf(this.T5));
        boolean z = this.R5;
        String str4 = ProfileManager.VERSION;
        if (!z) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        searchResultClickMobEvent.LJJI("has_abstract", str3);
        if (shortAnswer != null && (answerText = shortAnswer.getAnswerText()) != null && answerText.length() != 0) {
            i = 0;
        } else {
            i = 1;
        }
        searchResultClickMobEvent.LJJI("has_summary_answer", String.valueOf(i ^ 1));
        if (shortAnswer != null && (contentText = shortAnswer.getContentText()) != null && contentText.length() != 0) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        searchResultClickMobEvent.LJJI("has_topic_sentence", String.valueOf(i2 ^ 1));
        if (shortAnswer != null) {
            i3 = 1;
        }
        searchResultClickMobEvent.LJJI("is_search_selected", String.valueOf(i3));
        C865110Xpy c865110Xpy2 = this.N5;
        if (c865110Xpy2 != null) {
            strLIZLLL = c865110Xpy2.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        if (!StringUtilsKt.isNonNullOrEmpty(strLIZLLL)) {
            str4 = "0";
        }
        searchResultClickMobEvent.LJJI("has_short_answer", str4);
        C865110Xpy c865110Xpy3 = this.N5;
        if (c865110Xpy3 != null && (c863700XnhLJ = c865110Xpy3.LJ()) != null) {
            numValueOf = Integer.valueOf(c863700XnhLJ.LIZIZ());
        }
        searchResultClickMobEvent.LJJI("deepqa_title_type", String.valueOf(numValueOf));
        searchResultClickMobEvent.post();
    }

    public final void H5(String str) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        String relationLabel;
        GradientDrawable gradientDrawable;
        TextView textView;
        LinearLayout.LayoutParams layoutParams3;
        ViewGroup viewGroup = (ViewGroup) this.Y5.getValue();
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.o);
            viewGroup.setVisibility(8);
        }
        ViewGroup viewGroup2 = (ViewGroup) this.X5.getValue();
        String relationLabel2 = null;
        if (viewGroup2 != null && (textView = this.o) != null) {
            textView.setVisibility(0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("· ");
            sb.append(str);
            textView.setText(StringBuilderCache.release(sb));
            ViewGroup.LayoutParams layoutParams4 = textView.getLayoutParams();
            if ((layoutParams4 instanceof LinearLayout.LayoutParams) && (layoutParams3 = (LinearLayout.LayoutParams) layoutParams4) != null) {
                layoutParams3.leftMargin = (int) UIUtils.dip2Px(getContext(), 4.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams3);
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._12h_res_0x7f0ab63c) == null) {
                viewGroup2.addView(textView);
            }
        }
        Context context = getContext();
        if (context != null) {
            this.M.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
            Drawable background = this.M.getBackground();
            if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060040));
            }
        }
        User author = this.b.getAuthor();
        if (author != null && (relationLabel = author.getRelationLabel()) != null && relationLabel.length() != 0) {
            this.M.setVisibility(0);
            TextView textView2 = this.M;
            User author2 = this.b.getAuthor();
            if (author2 != null) {
                relationLabel2 = author2.getRelationLabel();
            }
            textView2.setText(relationLabel2);
        } else {
            this.M.setVisibility(8);
        }
        CircleImageView circleImageView = this.k;
        if (circleImageView != null && (layoutParams2 = circleImageView.getLayoutParams()) != null) {
            int iLIZIZ = (int) C850710XIs.LIZIZ(20);
            layoutParams2.height = iLIZIZ;
            layoutParams2.width = iLIZIZ;
        }
        AvatarImageView avatarImageView = this.l;
        if (avatarImageView != null && (layoutParams = avatarImageView.getLayoutParams()) != null) {
            int iLIZIZ2 = (int) C850710XIs.LIZIZ(20);
            layoutParams.height = iLIZIZ2;
            layoutParams.width = iLIZIZ2;
        }
        TextView textView3 = this.p;
        if (textView3 != null) {
            textView3.setTextSize(12.0f);
        }
        View view = this.i;
        if (view != null) {
            view.setPadding(0, (int) C850710XIs.LIZIZ(8), 0, (int) C850710XIs.LIZIZ(12));
        }
    }

    public final void y5(ViewGroup viewGroup, Aweme aweme) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        List<VideoAbstractSections> sections;
        boolean z;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (this.O5 == null) {
            this.O5 = new C2251908lG();
        }
        final C2251908lG c2251908lG = this.O5;
        if (c2251908lG != null) {
            ViewGroup viewGroup2 = this.n4;
            String string = null;
            if (viewGroup2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id._4cs_res_0x7f0ac519);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            ALambdaS852S0100000_21 aLambdaS852S0100000_21 = new ALambdaS852S0100000_21(this, 384);
            ALambdaS852S0100000_21 aLambdaS852S0100000_212 = new ALambdaS852S0100000_21(this, 385);
            ALambdaS905S0100000_21 aLambdaS905S0100000_21 = new ALambdaS905S0100000_21(this, 59);
            ALambdaS852S0100000_21 aLambdaS852S0100000_213 = new ALambdaS852S0100000_21(this, 386);
            FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4b8_res_0x7f0ac500);
            c2251908lG.LIZ = frameLayout;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            VideoAbstract videoAbstract = aweme.videoAbstract;
            if (videoAbstract != null && (sections = videoAbstract.getSections()) != null) {
                FrameLayout frameLayout2 = c2251908lG.LIZ;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(0);
                }
                c2251908lG.LJIILJJIL = sections;
                Video video = aweme.getVideo();
                if (video != null) {
                    if (video.getHeight() >= video.getWidth()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c2251908lG.LJIIJJI = z;
                }
                c2251908lG.LJIIZILJ = aLambdaS905S0100000_21;
                c2251908lG.LJIIL = aLambdaS852S0100000_213;
                c2251908lG.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View view = c2251908lG.LJI;
                if (view != null) {
                    view.setVisibility(8);
                }
                LinearLayout linearLayout = c2251908lG.LJIIIIZZ;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                View view2 = c2251908lG.LJII;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                TextView textView = c2251908lG.LJIIIZ;
                if (textView != null) {
                    Context context = textView.getContext();
                    if (context != null) {
                        string = context.getString(R.string.__res_0x7f1179e0, String.valueOf(sections.size()));
                    }
                    textView.setText(string);
                }
                C2252208lJ c2252208lJ = c2251908lG.LJIILL;
                if (c2252208lJ != null) {
                    c2252208lJ.c = sections;
                }
                SearchMixInnerRecyclerView searchMixInnerRecyclerView = c2251908lG.LJIILIIL;
                if (searchMixInnerRecyclerView != null) {
                    if (!searchMixInnerRecyclerView.isComputingLayout() && searchMixInnerRecyclerView.getScrollState() == 0) {
                        C2252208lJ c2252208lJ2 = c2251908lG.LJIILL;
                        if (c2252208lJ2 != null) {
                            c2252208lJ2.notifyDataSetChanged();
                        }
                    } else {
                        searchMixInnerRecyclerView.stopScroll();
                        TimonTransmit.android_view_View_post(searchMixInnerRecyclerView, new Runnable() { // from class: X.08lF
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    C2252208lJ c2252208lJ3 = c2251908lG.LJIILL;
                                    if (c2252208lJ3 != null) {
                                        c2252208lJ3.notifyDataSetChanged();
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.SearchVideoAbstractWidget$initAndShow$2$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    EnsureManager.ensureNotReachHere(e);
                                }
                            }
                        });
                    }
                }
                LinearLayout linearLayout2 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4bx_res_0x7f0ac4f5);
                if (linearLayout2 != null) {
                    c2251908lG.LIZIZ = linearLayout2;
                    linearLayout2.setVisibility(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new ACListenerS1S0500000_4(linearLayout2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, c2251908lG, aLambdaS852S0100000_21, aLambdaS852S0100000_212, 0));
                }
                SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4bq_res_0x7f0ac4ee);
                if (smartImageView != null) {
                    c2251908lG.LIZJ = smartImageView;
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0815d1);
                    lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                    lightenImageRequestBuilderLoad.autoPlayAnimations(true);
                    lightenImageRequestBuilderLoad.into(smartImageView);
                    lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
                    lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0z1r
                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onFailed(Uri uri, View view3, Throwable th) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onComplete(Uri uri, View view3, ImageInfo imageInfo, Animatable animatable) {
                            AnimatedDrawable2 animatedDrawable2;
                            if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null) {
                                animatedDrawable2.setPrivateFrameScheduler(new C1890170zB6(((AnimatedDrawable2) animatable).getAnimationBackend()));
                            }
                        }
                    });
                }
                c2251908lG.LIZLLL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4b5_res_0x7f0ac4fd);
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4b4_res_0x7f0ac4fc);
                if (textView2 != null) {
                    c2251908lG.LJ = textView2;
                    textView2.setText(textView2.getContext().getString(R.string.__res_0x7f1179e1, String.valueOf(sections.size())));
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4bw_res_0x7f0ac4f4);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    if (C012H.LIZ == 1 && AnonymousClass0182.LIZ == 2) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
                    }
                }
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._4bv_res_0x7f0ac4f3);
                if (imageView != null) {
                    if (C012H.LIZ == 1) {
                        imageView.setImageResource(R.drawable.__res_0x7f0856f6);
                    } else {
                        imageView.setImageResource(R.drawable.__res_0x7f0856f5);
                    }
                }
                c2251908lG.LIZ();
            }
        }
    }

    @Override // X.ViewOnAttachStateChangeListenerC868360XvD
    public final void a4(int i, int i2, View view) {
        float fLIZIZ;
        float fLIZIZ2;
        ViewGroup.LayoutParams layoutParams;
        int i3 = AnonymousClass0182.LIZ;
        if (i3 != 0 && i <= i2) {
            float f = i2 / i;
            if (i3 != 1) {
                if (i3 != 2) {
                    fLIZIZ = C850710XIs.LIZIZ(247);
                } else {
                    fLIZIZ = C14HI.LIZIZ(getContext(), null, null) - C850710XIs.LIZIZ((this.S5 + 16) * 2);
                }
            } else {
                fLIZIZ = C850710XIs.LIZIZ(176);
            }
            float f2 = f * fLIZIZ;
            if (i3 != 1) {
                if (i3 != 2) {
                    fLIZIZ2 = C850710XIs.LIZIZ(432);
                } else {
                    fLIZIZ2 = (4 * fLIZIZ) / 3;
                }
            } else {
                fLIZIZ2 = C850710XIs.LIZIZ(308);
            }
            if (f2 > fLIZIZ2) {
                f2 = fLIZIZ2;
            }
            if (view != null && (layoutParams = view.getLayoutParams()) != null) {
                layoutParams.width = (int) fLIZIZ;
                layoutParams.height = (int) f2;
                return;
            }
            return;
        }
        super.a4(i, i2, view);
    }

    public static final void I5(Aweme aweme, AccurateQuestionAnswerViewHolder accurateQuestionAnswerViewHolder, long j) {
        int duration;
        long jumpTime = j;
        VideoAbstract videoAbstract = aweme.videoAbstract;
        if (videoAbstract != null) {
            Video video = aweme.getVideo();
            if (video != null) {
                duration = video.getDuration();
            } else {
                duration = 0;
            }
            if (jumpTime == -1) {
                jumpTime = videoAbstract.getJumpTime();
            }
            if (duration > 0) {
                long j2 = duration;
                if (jumpTime < j2) {
                    float f = (jumpTime * 100.0f) / duration;
                    C0YWY c0ywy = accurateQuestionAnswerViewHolder.U4;
                    if (c0ywy != null) {
                        c0ywy.LJIIL(f);
                    }
                    VideoPlayerProgressbar videoPlayerProgressbar = accurateQuestionAnswerViewHolder.t4;
                    if (videoPlayerProgressbar != null) {
                        videoPlayerProgressbar.setProgress((int) ((f * videoPlayerProgressbar.getMax()) / 100));
                    }
                    accurateQuestionAnswerViewHolder.LLJJIJIIJIL(new C871930Y2i(11, j2, jumpTime));
                }
            }
            Context context = accurateQuestionAnswerViewHolder.getContext();
            if (context != null) {
                DmtToast dmtToast = accurateQuestionAnswerViewHolder.l6;
                if (dmtToast != null) {
                    dmtToast.cancel();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append((Object) context.getResources().getText(R.string.__res_0x7f111c79));
                sb.append(C792870Uwk.LIZ.LIZ(C792870Uwk.LIZJ((int) jumpTime), false));
                DmtToast dmtToastMakeNeutralToast = DmtToast.makeNeutralToast(context, StringBuilderCache.release(sb));
                accurateQuestionAnswerViewHolder.l6 = dmtToastMakeNeutralToast;
                if (dmtToastMakeNeutralToast != null) {
                    dmtToastMakeNeutralToast.show();
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v9, types: [com.ss.android.ugc.aweme.discover.mixfeed.viewholder.AccurateQuestionAnswerViewHolder] */
    public final SpannableStringBuilder D5(MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView, CharSequence charSequence, List list) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        AccurateQuestionAnswerViewHolder accurateQuestionAnswerViewHolder;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2;
        String strLIZIZ;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        if (list == null) {
            return spannableStringBuilder;
        }
        int length = spannableStringBuilder.length();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TextExtraStruct textExtraStruct = (TextExtraStruct) it.next();
            if (textExtraStruct.getType() == 13) {
                String searchText = textExtraStruct.getSearchText();
                int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(textExtraStruct.getStart(), 0);
                int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(textExtraStruct.getEnd(), length);
                if (iCoerceAtLeast < iCoerceAtMost) {
                    String str = (String) charSequence;
                    if (iCoerceAtMost <= str.length() && TextUtils.equals(searchText, str.subSequence(iCoerceAtLeast, iCoerceAtMost).toString())) {
                        TextPaint paint = maxLinesEllipsizeEndTextView.getPaint();
                        ?? r8 = "getPaint(...)";
                        Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
                        String strLIZJ = null;
                        try {
                            r8 = this;
                            C865090Xpw c865090Xpw = r8.Q5;
                            if (c865090Xpw != null) {
                                strLIZIZ = c865090Xpw.LIZIZ();
                            } else {
                                strLIZIZ = null;
                            }
                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZIZ);
                            accurateQuestionAnswerViewHolder = r8;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.vie.acc3", "seviabs3hig1", "java/lang/Exception", ProfileManager.VERSION);
                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = -16776961;
                            accurateQuestionAnswerViewHolder = r8;
                        }
                        try {
                            C865090Xpw c865090Xpw2 = accurateQuestionAnswerViewHolder.Q5;
                            if (c865090Xpw2 != null) {
                                strLIZJ = c865090Xpw2.LIZJ();
                            }
                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZJ);
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.mix.vie.acc3", "seviabs3hig1", "java/lang/Exception", ProfileManager.VERSION);
                            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = -16776961;
                        }
                        spannableStringBuilder.setSpan(new C0YNC(new C871580Y0z(paint, false, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, C850710XIs.LIZIZ(2), C850710XIs.LIZIZ(9))), iCoerceAtLeast, iCoerceAtMost, 33);
                        accurateQuestionAnswerViewHolder.T5 = 1;
                    }
                }
            }
        }
        return spannableStringBuilder;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0118 A[PHI: r3
      0x0118: PHI (r3v1 int) = (r3v0 int), (r3v4 int) binds: [B:60:0x0117, B:46:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPlayProgressChange(java.lang.String r11, long r12, long r14) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.mixfeed.viewholder.AccurateQuestionAnswerViewHolder.onPlayProgressChange(java.lang.String, long, long):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccurateQuestionAnswerViewHolder(FollowFeedLayout view, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C1074360dxH c1074360dxH) {
        super(view, interfaceC872300Y3t, a0Var, c1074360dxH);
        Intrinsics.checkNotNullParameter(view, "view");
        this.K5 = view;
        this.P5 = -1L;
        this.U5 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 383));
        this.V5 = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 314));
        this.W5 = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 313));
        this.X5 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 382));
        this.Y5 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 381));
        this.a6 = MusicSettings.LIZIZ().LIZ();
        this.b6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jrj);
        this.c6 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jri);
        this.d6 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 387));
        this.e6 = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 388));
        this.h6 = "videoinfo";
    }
}
