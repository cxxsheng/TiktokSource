package com.ss.android.ugc.aweme.longvideoplus.feed.modules.presenter;

import X.C0XIK;
import X.C1025120cfr;
import X.C1080410e72;
import X.C10G3;
import X.C1299680joh;
import X.C1311604xz;
import X.C1689120twp;
import X.C1694610u5g;
import X.C1695730u7U;
import X.C1972707hK;
import X.C21629419e5;
import X.C850490XHw;
import X.InterfaceC2238708j8;
import X.RunnableC817300Vv3;
import Y.ACListenerS4S0300000_2;
import Y.AObserverS254S0100000_24;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.CenterImageSpan;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.exp.EntertainmentLargeFontAdaptationExp;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnUnitType;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.ml.video.panel.model.EpisodePanelEnterParams;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.playlet.inject.FontMode;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import com.ss.ugc.aweme.LVideoBriefStruct;
import com.ss.ugc.aweme.SelectEpisodeButtonStruct;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class FeedEpisodeActionPresenter extends FeedKtAsyncPresenter implements IFeedBottomBtnPresenter {
    public final IFeedBottomBtnAbility q;
    public final Lazy r;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        String openSelectionPanel;
        FeedParam feedParamLJJ;
        VideoItemParams videoItemParamsLJJIZ = LJJIZ();
        if (videoItemParamsLJJIZ != null && (feedParamLJJ = videoItemParamsLJJIZ.LJJ()) != null) {
            openSelectionPanel = feedParamLJJ.getOpenSelectionPanel();
        } else {
            openSelectionPanel = null;
        }
        if (TextUtils.equals(openSelectionPanel, ProfileManager.VERSION)) {
            Aweme awemeLJJIJLIJ = LJJIJLIJ();
            if (awemeLJJIJLIJ != null) {
                AwemeAdRankUtilsKt.runOnUIThread(new ALambdaS558S0200000_33(this, awemeLJJIJLIJ, 55));
            }
            FeedParam feedParamLJJ2 = LJJIZ().LJJ();
            if (feedParamLJJ2 != null) {
                feedParamLJJ2.setOpenSelectionPanel("");
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final Map<String, String> provideShowTrackParams() {
        String eventType;
        String previousPage;
        Aweme aweme;
        String eventType2;
        String aid;
        FeedParam feedParamLJJ;
        HashMap map = new HashMap();
        VideoItemParams videoItemParamsLJJIZ = LJJIZ();
        Aweme aweme2 = null;
        if (videoItemParamsLJJIZ != null) {
            eventType = videoItemParamsLJJIZ.getEventType();
        } else {
            eventType = null;
        }
        String str = "";
        if (eventType == null) {
            eventType = "";
        }
        map.put("enter_from", eventType);
        VideoItemParams videoItemParamsLJJIZ2 = LJJIZ();
        if (videoItemParamsLJJIZ2 == null || (feedParamLJJ = videoItemParamsLJJIZ2.LJJ()) == null || (previousPage = feedParamLJJ.getPreviousPage()) == null) {
            previousPage = "";
        }
        map.put("previous_page", previousPage);
        ILongVideoPlusService.LIZ.getClass();
        ILongVideoPlusService iLongVideoPlusServiceLIZ = ILongVideoPlusService.Companion.LIZ();
        VideoItemParams videoItemParamsLJJIZ3 = LJJIZ();
        if (videoItemParamsLJJIZ3 != null) {
            aweme = videoItemParamsLJJIZ3.getAweme();
        } else {
            aweme = null;
        }
        VideoItemParams videoItemParamsLJJIZ4 = LJJIZ();
        if (videoItemParamsLJJIZ4 != null) {
            eventType2 = videoItemParamsLJJIZ4.getEventType();
        } else {
            eventType2 = null;
        }
        map.putAll(iLongVideoPlusServiceLIZ.LJIJJ(null, aweme, eventType2));
        C1694610u5g c1694610u5g = C1694610u5g.LIZIZ;
        VideoItemParams videoItemParamsLJJIZ5 = LJJIZ();
        if (videoItemParamsLJJIZ5 != null) {
            aweme2 = videoItemParamsLJJIZ5.getAweme();
        }
        map.putAll(c1694610u5g.LJIILL(aweme2));
        Aweme aweme3 = LJJIZ().getAweme();
        if (aweme3 != null && (aid = aweme3.getAid()) != null) {
            str = aid;
        }
        map.put("ce_item_id", str);
        return map;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final void N(String btnName) {
        Intrinsics.checkNotNullParameter(btnName, "btnName");
    }

    public FeedEpisodeActionPresenter(IFeedBottomBtnAbility ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.q = ability;
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 479));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.r.getValue().getClass();
        ((FeedItemFragmentVM) this.r.getValue()).b.observe(fragment, new AObserverS254S0100000_24(this, 33));
        ((FeedItemFragmentVM) this.r.getValue()).c7.observe(fragment, new C1311604xz(new ALambdaS908S0100000_24(this, 552)));
        C10G3 c10g3 = C10G3.LIZIZ;
        QContext qContext = getQContext();
        String eventType = LJJIZ().getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        c10g3.LIZLLL(qContext, fragment, eventType, false, new ALambdaS903S0100000_19(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        SelectEpisodeButtonStruct selectEpisodeButtonStruct;
        String str;
        String str2;
        String str3;
        HashMap<String, String> map;
        HashMap<String, String> map2;
        FeedParam feedParamLJJ;
        String str4;
        FeedParam feedParamLJJ2;
        FeedParam feedParamLJJ3;
        Boolean value;
        QLiveData<Boolean> qLiveData;
        Integer numValueOf;
        Integer numValueOf2;
        if (!(qModel instanceof VideoItemParams) || (videoItemParams = (VideoItemParams) qModel) == null || (aweme = videoItemParams.getAweme()) == null || (selectEpisodeButtonStruct = aweme.selectEpisodeButton) == null) {
            return;
        }
        if (IPadCommonServiceDelegate.INSTANCE.isPad() && C10G3.LIZIZ.LIZJ() && !FeedLargeScreenAdaption.LIZIZ()) {
            TimonTransmit.android_view_View_post(getView(), new RunnableC817300Vv3(this));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        String str5 = selectEpisodeButtonStruct.titlePrefix;
        if (str5 != null) {
            spannableStringBuilder.append((CharSequence) str5);
        }
        spannableStringBuilder.append((CharSequence) "·");
        Drawable drawable = ContextCompat.getDrawable(getQContext().context(), R.drawable.__res_0x7f084405);
        if (drawable != null) {
            drawable.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            spannableStringBuilder.setSpan(new CenterImageSpan(drawable), StringsKt__StringsKt.getLastIndex(spannableStringBuilder), spannableStringBuilder.length(), 17);
        }
        String str6 = selectEpisodeButtonStruct.title;
        if (str6 != null) {
            spannableStringBuilder.append((CharSequence) str6);
        }
        AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.huj);
        asyncQueryLJIIJ.LJJIII(spannableStringBuilder);
        View viewLJJIJL = asyncQueryLJIIJ.LJJIJL();
        if (EntertainmentLargeFontAdaptationExp.LIZ() == FontMode.SCALE_100) {
            viewLJJIJL = null;
        }
        TextView textView = (TextView) viewLJJIJL;
        Float fLIZJ = C1080410e72.LIZJ(14.0f, 14.0f, 15.0f, 17.0f);
        if (fLIZJ != null) {
            float fFloatValue = fLIZJ.floatValue();
            if (textView != null) {
                textView.setTextSize(1, fFloatValue);
            }
        }
        View viewLJJIJL2 = getQuery().LJIIJ(R.id.huk).LJJIJL();
        if (viewLJJIJL2 != null) {
            Float fLIZJ2 = C1080410e72.LIZJ(20.0f, 20.0f, 18.0f, 18.0f);
            if (fLIZJ2 != null) {
                numValueOf = Integer.valueOf((int) UtilsKt.LIZ(fLIZJ2.floatValue()));
            } else {
                numValueOf = null;
            }
            Float fLIZJ3 = C1080410e72.LIZJ(20.0f, 20.0f, 18.0f, 18.0f);
            if (fLIZJ3 != null) {
                numValueOf2 = Integer.valueOf((int) UtilsKt.LIZ(fLIZJ3.floatValue()));
            } else {
                numValueOf2 = null;
            }
            if (numValueOf != null && numValueOf2 != null) {
                ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
                ((ViewGroup.MarginLayoutParams) layoutParams).width = numValueOf.intValue();
                ((ViewGroup.MarginLayoutParams) layoutParams).height = numValueOf2.intValue();
                layoutParams.topToTop = 0;
                layoutParams.bottomToBottom = 0;
                layoutParams.leftToLeft = 0;
                layoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJJIJL2, layoutParams);
                viewLJJIJL2.requestLayout();
            }
        }
        if (!this.q.isShowing()) {
            QContext qContext = getQContext();
            Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.VideoItemParams");
            C1025120cfr feedItemFragment = ((VideoItemParams) qModel).feedItemFragment;
            Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
            FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext.asyncVmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
            if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
                value = qLiveData.getValue();
            } else {
                value = null;
            }
            if (Intrinsics.areEqual(value, Boolean.TRUE)) {
                this.q.showBtn(AFLambdaS391S0000000_33.get$arr$(162));
            }
        }
        View view = getView();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS4S0300000_2(view, this, aweme, 118));
        String eventType = videoItemParams.getEventType();
        if (eventType != null && eventType.equals("theater_detaillist")) {
            VideoItemParams videoItemParamsLJJIZ = LJJIZ();
            String str7 = "";
            if (videoItemParamsLJJIZ == null || (feedParamLJJ3 = videoItemParamsLJJIZ.LJJ()) == null || (str = feedParamLJJ3.extra.get("feed_type")) == null) {
                str = "";
            }
            VideoItemParams videoItemParamsLJJIZ2 = LJJIZ();
            if (videoItemParamsLJJIZ2 == null || (feedParamLJJ2 = videoItemParamsLJJIZ2.LJJ()) == null || (str2 = feedParamLJJ2.extra.get("target_cursor")) == null) {
                str2 = "";
            }
            VideoItemParams videoItemParamsLJJIZ3 = LJJIZ();
            if (videoItemParamsLJJIZ3 != null && (feedParamLJJ = videoItemParamsLJJIZ3.LJJ()) != null && (str4 = feedParamLJJ.extra.get("target_album_id")) != null) {
                str7 = str4;
            }
            if (TextUtils.equals(str, "multiFeed") && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str7)) {
                FeedParam feedParamLJJ4 = videoItemParams.LJJ();
                if (feedParamLJJ4 != null && (map2 = feedParamLJJ4.extra) != null) {
                    str3 = map2.get("theater_episode_panel_default_show");
                } else {
                    str3 = null;
                }
                if (!StringsKt__StringsJVMKt.equals$default(str3, ProfileManager.VERSION, false, 2, null)) {
                    getView().performClick();
                    FeedParam feedParamLJJ5 = videoItemParams.LJJ();
                    if (feedParamLJJ5 != null && (map = feedParamLJJ5.extra) != null) {
                        map.put("theater_episode_panel_default_show", ProfileManager.VERSION);
                    }
                }
            }
        }
    }

    public final void LJJJJLI(Aweme aweme) {
        FeedParam feedParamLJJ;
        String eventType;
        Aweme aweme2;
        String eventType2;
        String str;
        int i;
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8;
        String aid;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        long j;
        Aweme aweme3;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        String str7;
        Aweme aweme4;
        LVideoBriefStruct lVideoBriefStruct2;
        Aweme aweme5;
        LVideoBriefStruct lVideoBriefStruct3;
        AlbumInfoStruct albumInfoStruct2;
        Aweme aweme6;
        LVideoBriefStruct lVideoBriefStruct4;
        EpisodeInfoStructNew episodeInfoStructNew;
        Aweme aweme7;
        LVideoBriefStruct lVideoBriefStruct5;
        AlbumInfoStruct albumInfoStruct3;
        Aweme aweme8;
        LVideoBriefStruct lVideoBriefStruct6;
        AlbumInfoStruct albumInfoStruct4;
        Aweme aweme9;
        LVideoBriefStruct lVideoBriefStruct7;
        AlbumInfoStruct albumInfoStruct5;
        Aweme aweme10;
        HashMap map = new HashMap();
        String eventType3 = LJJIZ().getEventType();
        String str8 = "";
        if (eventType3 == null) {
            eventType3 = "";
        }
        map.put("enter_from", eventType3);
        FeedParam feedParamLJJ2 = LJJIZ().LJJ();
        Aweme aweme11 = null;
        if ((feedParamLJJ2 == null || (eventType = feedParamLJJ2.getPreviousPage()) == null) && ((feedParamLJJ = LJJIZ().LJJ()) == null || (eventType = feedParamLJJ.getEventType()) == null)) {
            eventType = "";
        }
        map.put("previous_page", eventType);
        map.put("log_pb", C1972707hK.LIZ.LIZIZ(aweme.getRequestId()));
        String authorUid = aweme.getAuthorUid();
        if (authorUid == null) {
            authorUid = "";
        }
        map.put("author_id", authorUid);
        ILongVideoPlusService.LIZ.getClass();
        map.putAll(ILongVideoPlusService.Companion.LIZ().LJIJJ(null, aweme, LJJIZ().getEventType()));
        C1694610u5g c1694610u5g = C1694610u5g.LIZIZ;
        VideoItemParams videoItemParamsLJJIZ = LJJIZ();
        if (videoItemParamsLJJIZ != null) {
            aweme2 = videoItemParamsLJJIZ.getAweme();
        } else {
            aweme2 = null;
        }
        map.putAll(c1694610u5g.LJIILL(aweme2));
        VideoItemParams videoItemParamsLJJIZ2 = LJJIZ();
        if (videoItemParamsLJJIZ2 != null) {
            eventType2 = videoItemParamsLJJIZ2.getEventType();
        } else {
            eventType2 = null;
        }
        VideoItemParams videoItemParamsLJJIZ3 = LJJIZ();
        if (videoItemParamsLJJIZ3 != null) {
            aweme11 = videoItemParamsLJJIZ3.getAweme();
        }
        C1689120twp.LJ(eventType2, aweme11, map);
        if (TextUtils.equals("watch_later_play", LJJIZ().getEventType())) {
            VideoItemParams videoItemParamsLJJIZ4 = LJJIZ();
            Uri.Builder builderBuildUpon = Uri.parse("aweme://theater").buildUpon();
            VideoItemParams videoItemParamsLJJIZ5 = LJJIZ();
            if (videoItemParamsLJJIZ5 == null || (aweme10 = videoItemParamsLJJIZ5.getAweme()) == null || (aid = aweme10.getAid()) == null) {
                aid = "";
            }
            builderBuildUpon.appendQueryParameter("aweme_id", aid);
            builderBuildUpon.appendQueryParameter("previous_page", videoItemParamsLJJIZ4.getEventType());
            builderBuildUpon.appendQueryParameter("enter_method", "click");
            HashMap map2 = new HashMap();
            VideoItemParams videoItemParamsLJJIZ6 = LJJIZ();
            if (videoItemParamsLJJIZ6 == null || (aweme9 = videoItemParamsLJJIZ6.getAweme()) == null || (lVideoBriefStruct7 = aweme9.lvideoBrief) == null || (albumInfoStruct5 = lVideoBriefStruct7.albumInfo) == null || (str2 = albumInfoStruct5.compassId) == null) {
                str2 = "";
            }
            map2.put("from_ysz_cid", str2);
            VideoItemParams videoItemParamsLJJIZ7 = LJJIZ();
            if (videoItemParamsLJJIZ7 == null || (aweme8 = videoItemParamsLJJIZ7.getAweme()) == null || (lVideoBriefStruct6 = aweme8.lvideoBrief) == null || (albumInfoStruct4 = lVideoBriefStruct6.albumInfo) == null || (str3 = albumInfoStruct4.title) == null) {
                str3 = "";
            }
            map2.put("from_ysz_name", str3);
            VideoItemParams videoItemParamsLJJIZ8 = LJJIZ();
            if (videoItemParamsLJJIZ8 == null || (aweme7 = videoItemParamsLJJIZ8.getAweme()) == null || (lVideoBriefStruct5 = aweme7.lvideoBrief) == null || (albumInfoStruct3 = lVideoBriefStruct5.albumInfo) == null || (str4 = albumInfoStruct3.albumType) == null) {
                str4 = "";
            }
            map2.put("from_ysz_type", str4);
            VideoItemParams videoItemParamsLJJIZ9 = LJJIZ();
            if (videoItemParamsLJJIZ9 == null || (aweme6 = videoItemParamsLJJIZ9.getAweme()) == null || (lVideoBriefStruct4 = aweme6.lvideoBrief) == null || (episodeInfoStructNew = lVideoBriefStruct4.episodeInfo) == null || (str5 = episodeInfoStructNew.episodeId) == null) {
                str5 = "";
            }
            map2.put("from_episode_id", str5);
            VideoItemParams videoItemParamsLJJIZ10 = LJJIZ();
            if (videoItemParamsLJJIZ10 == null || (aweme5 = videoItemParamsLJJIZ10.getAweme()) == null || (lVideoBriefStruct3 = aweme5.lvideoBrief) == null || (albumInfoStruct2 = lVideoBriefStruct3.albumInfo) == null || (str6 = albumInfoStruct2.albumId) == null) {
                str6 = "";
            }
            map2.put("from_album_id", str6);
            builderBuildUpon.appendQueryParameter("from_ysz_info", FormatExtensionKtKt.toJSONString(map2));
            builderBuildUpon.appendQueryParameter("enter_scene", "18");
            builderBuildUpon.appendQueryParameter("feed_type", "multiFeed");
            VideoItemParams videoItemParamsLJJIZ11 = LJJIZ();
            if (videoItemParamsLJJIZ11 != null && (aweme4 = videoItemParamsLJJIZ11.getAweme()) != null && (lVideoBriefStruct2 = aweme4.lvideoBrief) != null) {
                j = lVideoBriefStruct2.cursor;
            } else {
                j = 0;
            }
            builderBuildUpon.appendQueryParameter("target_cursor", String.valueOf(j));
            VideoItemParams videoItemParamsLJJIZ12 = LJJIZ();
            if (videoItemParamsLJJIZ12 != null && (aweme3 = videoItemParamsLJJIZ12.getAweme()) != null && (lVideoBriefStruct = aweme3.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && (str7 = albumInfoStruct.albumId) != null) {
                str8 = str7;
            }
            builderBuildUpon.appendQueryParameter("target_album_id", str8);
            SmartRouter.buildRoute(getQContext().context(), builderBuildUpon.build().toString()).open();
            return;
        }
        C0XIK.LIZ(getQContext().activity()).WP(aweme, C1695730u7U.LJIJJ(aweme));
        CharSequence charSequenceLIZ = C850490XHw.LIZ(getQContext().context(), aweme, false);
        SelectEpisodeButtonStruct selectEpisodeButtonStruct = aweme.selectEpisodeButton;
        if (selectEpisodeButtonStruct == null || (str = selectEpisodeButtonStruct.albumId) == null) {
            str = "";
        }
        String strLJIJJ = C1695730u7U.LJIJJ(aweme);
        LVideoBriefStruct lVideoBriefStruct8 = aweme.lvideoBrief;
        if (lVideoBriefStruct8 != null) {
            i = (int) lVideoBriefStruct8.cursor;
        } else {
            i = 0;
        }
        EpisodePanelEnterParams episodePanelEnterParams = new EpisodePanelEnterParams(charSequenceLIZ, str, strLJIJJ, i, false, map, false, 80);
        VideoItemParams videoItemParamsLJJIZ13 = LJJIZ();
        if (videoItemParamsLJJIZ13 != null && (interfaceC2238708j8 = videoItemParamsLJJIZ13.mOnInternalEventListener) != null) {
            C1299680joh c1299680joh = new C1299680joh(episodePanelEnterParams, LJJIZ());
            c1299680joh.LJIIL = "click";
            interfaceC2238708j8.onInternalEvent(c1299680joh);
        }
        this.q.LIZJ(false, BtnUnitType.SINGLE, map);
    }
}
