package com.ss.android.ugc.aweme.base.ui.anchor;

import X.C1031790cqc;
import X.C1340550ksc;
import X.C1540170q4a;
import X.C1690690tzM;
import X.C1972707hK;
import X.C543870LEo;
import X.C816200VtH;
import android.app.Activity;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior;
import com.bytedance.ies.bullet.service.popup.PopupFragmentConfig;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import com.bytedance.ies.bullet.service.sdk.param.PopupType;
import com.bytedance.ies.hunter.popup.HunterPopup;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.anchor.MediumFeedsAnchorInfo;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.FeedUiOptAB;
import com.ss.android.ugc.aweme.feed.IInterceptVideoPlay;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelConfig;
import com.ss.android.ugc.aweme.feed.experiment.MediumAndFilmAnchorOptimizeExperiment;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.panel.video_intercept.InterceptVideoPlayImpl;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.views.CustomVerticalCenterSpan;
import com.ss.ugc.aweme.AnchorStyleInfo;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS126S0101000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class MediumFeedsAnchorInfo extends BaseFeedsAnchor {
    public final QUIModuleBusinessScene A;
    public Integer B;
    public String C;
    public String D;
    public Boolean E;
    public boolean F;
    public boolean G;
    public final Activity x;
    public final String y;
    public final String z;

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void LJJ() {
        LJJIIJ("anchor_entrance_show");
    }

    public final String LJJI() {
        LogPbBean logPbBean = new LogPbBean();
        logPbBean.setImprId("");
        String strLIZ = C1972707hK.LIZ.LIZ(logPbBean);
        Intrinsics.checkNotNullExpressionValue(strLIZ, "formatLogPb(...)");
        return strLIZ;
    }

    public final boolean LJJIFFI() {
        if ((!TextUtils.isEmpty(this.D) || !TextUtils.isEmpty(this.C)) && Intrinsics.areEqual(this.E, Boolean.TRUE)) {
            C1340550ksc c1340550ksc = C1340550ksc.LIZ;
            String str = this.y;
            c1340550ksc.getClass();
            if (!Intrinsics.areEqual(str, "related_video_page")) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LIZLLL() {
        int duration;
        Integer num;
        Video video;
        super.LIZLLL();
        Aweme aweme = this.l;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            duration = video.getDuration();
        } else {
            duration = 0;
        }
        if (!TextUtils.isEmpty(this.D)) {
            LJJII(true);
        } else if (duration > 0 && (num = this.B) != null && duration <= num.intValue() * 1000) {
            LJJII(true);
        } else {
            LJJII(false);
        }
        LJIL().registerObserverTask(new ALambdaS126S0101000_24(this, duration, 3));
    }

    public final void LJJII(boolean z) {
        JSONObject jSONObject;
        float f;
        int iOptInt;
        String str;
        int length;
        int i;
        AnchorInfo anchorInfo;
        String str2;
        AnchorInfo anchorInfo2;
        AnchorStyleInfo anchorStyleInfo;
        this.E = Boolean.valueOf(z);
        String title = null;
        try {
            Aweme aweme = this.l;
            if (aweme == null || (anchorInfo2 = aweme.getAnchorInfo()) == null || (anchorStyleInfo = anchorInfo2.styleInfo) == null || (str2 = anchorStyleInfo.extra) == null) {
                str2 = "{}";
            }
            jSONObject = new JSONObject(new JSONObject(str2).optString("style", "{}"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.an.med12", "res6anctit", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = null;
        }
        int iOptInt2 = 13;
        if (jSONObject != null) {
            try {
                iOptInt2 = jSONObject.optInt("title_size", 13);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ba.ui.an.med12", "res6anctit", "java/lang/Exception", ProfileManager.VERSION);
                f = 13.0f;
            }
        }
        f = iOptInt2;
        if (jSONObject != null) {
            try {
                iOptInt = jSONObject.optInt("delimiter", 2);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ba.ui.an.med12", "res6anctit", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            iOptInt = 2;
        }
        float fLIZ = FeedUiOptAB.LIZ(f);
        this.f.setTextSize(2, fLIZ);
        Aweme aweme2 = this.l;
        if (aweme2 != null && (anchorInfo = aweme2.getAnchorInfo()) != null) {
            title = anchorInfo.getTitle();
        }
        if (LJJIFFI()) {
            LJJIIJ("anchor_entrance_plus_show");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(title);
            if (iOptInt == 2) {
                spannableStringBuilder.append((CharSequence) " · ");
            } else {
                spannableStringBuilder.append((CharSequence) "  ");
            }
            if (!TextUtils.isEmpty(this.D)) {
                str = this.D;
            } else {
                str = this.C;
            }
            spannableStringBuilder.append((CharSequence) str);
            AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan((int) fLIZ, true);
            int length2 = 0;
            if (title != null) {
                length = title.length();
            } else {
                length = 0;
            }
            spannableStringBuilder.setSpan(absoluteSizeSpan, 0, length, 33);
            C816200VtH c816200VtH = DetailPagePanelConfig.LIZ;
            if ((!DetailPagePanelConfig.LIZ(this.y) || this.A != QUIModuleBusinessScene.FEED_LAYER_MASK) && this.A != QUIModuleBusinessScene.COMMENT) {
                i = R.color.__res_0x7f060096;
            } else {
                i = R.color.__res_0x7f0601ae;
            }
            CustomVerticalCenterSpan customVerticalCenterSpan = new CustomVerticalCenterSpan(this.a.getContext(), 11, i);
            if (title != null) {
                length2 = title.length();
            }
            spannableStringBuilder.setSpan(customVerticalCenterSpan, length2, spannableStringBuilder.length(), 33);
            this.f.setText(spannableStringBuilder);
            return;
        }
        this.f.setText(title);
    }

    public final void LJJIII(String str) {
        String aid;
        String authorUid;
        String id;
        String id2;
        float currentPosition;
        String title;
        AnchorInfo anchorInfo;
        String titleTag;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        AnchorInfo anchorInfo4;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.y);
        eventMapBuilderNewBuilder.appendParam("log_pb", LJJI());
        Aweme aweme = this.l;
        String str2 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = this.l;
        if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("anchor_type", "entertainment");
        Aweme aweme3 = this.l;
        if (aweme3 == null || (anchorInfo4 = aweme3.getAnchorInfo()) == null || (id = anchorInfo4.getId()) == null) {
            id = "";
        }
        eventMapBuilderNewBuilder.appendParam("entertainment_id", id);
        Aweme aweme4 = this.l;
        if (aweme4 == null || (anchorInfo3 = aweme4.getAnchorInfo()) == null || (id2 = anchorInfo3.getId()) == null) {
            id2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", id2);
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_label");
        eventMapBuilderNewBuilder.appendParam("entrance_duration", ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getWatchedDuration());
        long duration = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getDuration();
        if (duration > 0) {
            currentPosition = (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition() * 1.0f) / duration;
        } else {
            currentPosition = 0.0f;
        }
        eventMapBuilderNewBuilder.appendParam("entrance_duration_rate", Float.valueOf(currentPosition));
        Aweme aweme5 = this.l;
        if (aweme5 == null || (anchorInfo2 = aweme5.getAnchorInfo()) == null || (title = anchorInfo2.getTitle()) == null) {
            title = "";
        }
        eventMapBuilderNewBuilder.appendParam("anchor_title", title);
        Aweme aweme6 = this.l;
        if (aweme6 != null && (anchorInfo = aweme6.getAnchorInfo()) != null && (titleTag = anchorInfo.getTitleTag()) != null) {
            str2 = titleTag;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_title_tag", str2);
        eventMapBuilderNewBuilder.appendParam("maidian_type", 1);
        C1031790cqc.LIZ(eventMapBuilderNewBuilder, this.o);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.ui.anchor.MediumFeedsAnchorInfo", "com.ss.android.ugc.aweme.base.ui.anchor.MediumFeedsAnchorInfo", "sendMobClickEvent", "(Ljava/lang/String;)V", "0");
    }

    public final void LJJIIJ(String str) {
        String aid;
        String authorUid;
        String id;
        String id2;
        String title;
        AnchorInfo anchorInfo;
        String titleTag;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        AnchorInfo anchorInfo4;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.y);
        eventMapBuilderNewBuilder.appendParam("log_pb", LJJI());
        Aweme aweme = this.l;
        String str2 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = this.l;
        if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("anchor_type", "entertainment");
        Aweme aweme3 = this.l;
        if (aweme3 == null || (anchorInfo4 = aweme3.getAnchorInfo()) == null || (id = anchorInfo4.getId()) == null) {
            id = "";
        }
        eventMapBuilderNewBuilder.appendParam("entertainment_id", id);
        Aweme aweme4 = this.l;
        if (aweme4 == null || (anchorInfo3 = aweme4.getAnchorInfo()) == null || (id2 = anchorInfo3.getId()) == null) {
            id2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", id2);
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_label");
        Aweme aweme5 = this.l;
        if (aweme5 == null || (anchorInfo2 = aweme5.getAnchorInfo()) == null || (title = anchorInfo2.getTitle()) == null) {
            title = "";
        }
        eventMapBuilderNewBuilder.appendParam("anchor_title", title);
        Aweme aweme6 = this.l;
        if (aweme6 != null && (anchorInfo = aweme6.getAnchorInfo()) != null && (titleTag = anchorInfo.getTitleTag()) != null) {
            str2 = titleTag;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_title_tag", str2);
        eventMapBuilderNewBuilder.appendParam("maidian_type", 1);
        C1031790cqc.LIZ(eventMapBuilderNewBuilder, this.o);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.ui.anchor.MediumFeedsAnchorInfo", "com.ss.android.ugc.aweme.base.ui.anchor.MediumFeedsAnchorInfo", "sendMobShowEvent", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void mobAnchorClickRealImpl(Integer num) {
        String aid;
        String authorUid;
        String id;
        String title;
        AnchorInfo anchorInfo;
        String titleTag;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.y);
        eventMapBuilderNewBuilder.appendParam("log_pb", LJJI());
        Aweme aweme = this.l;
        String str = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = this.l;
        if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("anchor_type", "entertainment");
        Aweme aweme3 = this.l;
        if (aweme3 == null || (anchorInfo3 = aweme3.getAnchorInfo()) == null || (id = anchorInfo3.getId()) == null) {
            id = "";
        }
        eventMapBuilderNewBuilder.appendParam("entertainment_id", id);
        Aweme aweme4 = this.l;
        if (aweme4 == null || (anchorInfo2 = aweme4.getAnchorInfo()) == null || (title = anchorInfo2.getTitle()) == null) {
            title = "";
        }
        eventMapBuilderNewBuilder.appendParam("anchor_title", title);
        Aweme aweme5 = this.l;
        if (aweme5 != null && (anchorInfo = aweme5.getAnchorInfo()) != null && (titleTag = anchorInfo.getTitleTag()) != null) {
            str = titleTag;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_title_tag", str);
        eventMapBuilderNewBuilder.appendParam("maidian_type", 1);
        C1031790cqc.LIZ(eventMapBuilderNewBuilder, this.o);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_entertainment_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.base.ui.anchor.MediumFeedsAnchorInfo", "com.ss.android.ugc.aweme.base.ui.anchor.MediumFeedsAnchorInfo", "mobAnchorClickRealImpl", "(Ljava/lang/Integer;)V", "0");
        LJJIII("anchor_entrance_click");
        if (LJJIFFI()) {
            LJJIII("anchor_entrance_plus_click");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onClick(View view) {
        String openUrl;
        String id;
        String title;
        String id2;
        String titleTag;
        String aid;
        String string;
        final FragmentActivity fragmentActivity;
        Object obj;
        Unit unit;
        String authorUid;
        AnchorInfo anchorInfo;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        AnchorInfo anchorInfo4;
        AnchorInfo anchorInfo5;
        super.onClick(view);
        if (this.x == null) {
            return;
        }
        AnchorsServiceImpl.LIZ().setOtherAnchorIsPlaying();
        Aweme aweme = this.l;
        if (aweme == null || (anchorInfo5 = aweme.getAnchorInfo()) == null || (openUrl = anchorInfo5.getOpenUrl()) == null) {
            openUrl = "aweme://lynxview_popup/?use_bdx=1&use_gecko_first=1&popup_enter_type=bottom&drag_by_gesture=1&close_by_gesture=1&height_percent=75&drag_height_percent=90&drag_back=0&radius=20&close_by_mask=1&surl=https%3A%2F%2Ftosv.byted.org%2Fobj%2Fgecko-internal%2Fies%2Fdouyin%2Ffe_app_lynx%2Ffe_app_lynx%2Fpages%2Fmovie_popup_modal%2Ftemplate.js&channel=fe_app_lynx&bundle=pages/movie_popup_modal/template.js";
        }
        Uri uri = Uri.parse(openUrl);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        String str = this.z;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Intrinsics.checkNotNullExpressionValue(builderClearQuery, "clearQuery(...)");
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
        for (String str3 : queryParameterNames) {
            if (!Intrinsics.areEqual(str3, "previous_page")) {
                builderClearQuery.appendQueryParameter(str3, uri.getQueryParameter(str3));
            }
        }
        builderClearQuery.appendQueryParameter("previous_page", str);
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        Uri.Builder builderAppendQueryParameter = uriBuild.buildUpon().appendQueryParameter("radius", "50");
        Aweme aweme2 = this.l;
        if (aweme2 == null || (anchorInfo4 = aweme2.getAnchorInfo()) == null || (id = anchorInfo4.getId()) == null) {
            id = "";
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("id_str", id);
        String str4 = this.y;
        if (str4 == null) {
            str4 = "";
        }
        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("from", str4);
        Aweme aweme3 = this.l;
        if (aweme3 == null || (anchorInfo3 = aweme3.getAnchorInfo()) == null || (title = anchorInfo3.getTitle()) == null) {
            title = "";
        }
        Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("anchor_title", title);
        Aweme aweme4 = this.l;
        if (aweme4 == null || (anchorInfo2 = aweme4.getAnchorInfo()) == null || (id2 = anchorInfo2.getId()) == null) {
            id2 = "";
        }
        Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("anchor_id", id2);
        Aweme aweme5 = this.l;
        if (aweme5 == null || (anchorInfo = aweme5.getAnchorInfo()) == null || (titleTag = anchorInfo.getTitleTag()) == null) {
            titleTag = "";
        }
        Uri.Builder builderAppendQueryParameter6 = builderAppendQueryParameter5.appendQueryParameter("anchor_title_tag", titleTag);
        Aweme aweme6 = this.l;
        if (aweme6 == null || (aid = aweme6.getAid()) == null) {
            aid = "";
        }
        Uri.Builder builderAppendQueryParameter7 = builderAppendQueryParameter6.appendQueryParameter("group_id", aid);
        Aweme aweme7 = this.l;
        if (aweme7 != null && (authorUid = aweme7.getAuthorUid()) != null) {
            str2 = authorUid;
        }
        Uri.Builder builderAppendQueryParameter8 = builderAppendQueryParameter7.appendQueryParameter("author_id", str2);
        if (builderAppendQueryParameter8 != null && (string = builderAppendQueryParameter8.toString()) != null) {
            if (!StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "hunter_popup", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "lynxview_popup", false, 2, (Object) null)) {
                SmartRouter.buildRoute(this.x, string).open();
                return;
            }
            final Activity activity = this.x;
            if (!(activity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activity) == null) {
                return;
            }
            Uri uri2 = Uri.parse(string);
            BottomSheetBehavior.BottomSheetCallback bottomSheetCallback = new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0e74
                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View bottomSheet, float f) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                public final void onBottomSheetDismissed() {
                    if (MediumAndFilmAnchorOptimizeExperiment.LIZ()) {
                        IInterceptVideoPlay iInterceptVideoPlayLIZJ = InterceptVideoPlayImpl.LIZJ();
                        String str5 = this.a.y;
                        if (str5 == null) {
                            str5 = "";
                        }
                        iInterceptVideoPlayLIZJ.LIZIZ(false, str5, "MediumFeedsAnchorInfo", (FragmentActivity) activity, true, false, null);
                        this.a.G = false;
                    } else {
                        EventBusWrapper.post(new C1080450e76());
                    }
                    DialogShowingManager.Companion.getInstance(fragmentActivity).setMovieAnchorDialogShowing(false);
                }

                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                public final void onEnterInProgressUpdate(float f) {
                    if (MediumAndFilmAnchorOptimizeExperiment.LIZ() && f == 1.0f) {
                        if (!this.a.G) {
                            IInterceptVideoPlay iInterceptVideoPlayLIZJ = InterceptVideoPlayImpl.LIZJ();
                            String str5 = this.a.y;
                            if (str5 == null) {
                                str5 = "";
                            }
                            iInterceptVideoPlayLIZJ.LIZIZ(true, str5, "MediumFeedsAnchorInfo", (FragmentActivity) activity, true, false, null);
                            this.a.G = true;
                        }
                        DialogShowingManager.Companion.getInstance(fragmentActivity).setMovieAnchorDialogShowing(true);
                    }
                }

                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View bottomSheet, int i) {
                    boolean zIsPlaying;
                    ISimPlayer.IPlayState playState;
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    String str5 = "";
                    if (i != 3 && i != 4) {
                        if (i == 5) {
                            if (MediumAndFilmAnchorOptimizeExperiment.LIZ()) {
                                IInterceptVideoPlay iInterceptVideoPlayLIZJ = InterceptVideoPlayImpl.LIZJ();
                                String str6 = this.a.y;
                                if (str6 != null) {
                                    str5 = str6;
                                }
                                iInterceptVideoPlayLIZJ.LIZIZ(false, str5, "MediumFeedsAnchorInfo", (FragmentActivity) activity, true, false, null);
                                this.a.G = false;
                            } else {
                                EventBusWrapper.post(new C1080450e76());
                            }
                            DialogShowingManager.Companion.getInstance(fragmentActivity).setMovieAnchorDialogShowing(false);
                            return;
                        }
                        return;
                    }
                    if (MediumAndFilmAnchorOptimizeExperiment.LIZ()) {
                        if (!this.a.G) {
                            IInterceptVideoPlay iInterceptVideoPlayLIZJ2 = InterceptVideoPlayImpl.LIZJ();
                            String str7 = this.a.y;
                            if (str7 != null) {
                                str5 = str7;
                            }
                            iInterceptVideoPlayLIZJ2.LIZIZ(true, str5, "MediumFeedsAnchorInfo", (FragmentActivity) activity, true, false, null);
                            this.a.G = true;
                        }
                    } else {
                        MediumFeedsAnchorInfo mediumFeedsAnchorInfo = this.a;
                        C1690690tzM.LIZJ().getClass();
                        ISimPlayer iSimPlayerLJI = DPlayerFeedUtilsKt.LJI();
                        if (iSimPlayerLJI != null && (playState = iSimPlayerLJI.getPlayState()) != null) {
                            zIsPlaying = playState.isPlaying();
                        } else {
                            zIsPlaying = true;
                        }
                        mediumFeedsAnchorInfo.F = zIsPlaying;
                        if (this.a.F) {
                            C1690690tzM.LIZJ().getClass();
                            ISimPlayer iSimPlayerLJI2 = DPlayerFeedUtilsKt.LJI();
                            if (iSimPlayerLJI2 != null) {
                                iSimPlayerLJI2.pause();
                            }
                        }
                    }
                    DialogShowingManager.Companion.getInstance(fragmentActivity).setMovieAnchorDialogShowing(true);
                }
            };
            try {
                if (!TextUtils.equals(uri2.getHost(), "hunter_popup")) {
                    Intrinsics.checkNotNull(uri2);
                    PopupFragmentConfig popupFragmentConfig = new PopupFragmentConfig("default_bid", uri2, new Bundle(), fragmentActivity);
                    popupFragmentConfig.setType(PopupType.DRAGGABLE);
                    C1540170q4a c1540170q4a = AbsPopupFragment.Companion;
                    C543870LEo c543870LEo = new C543870LEo();
                    c1540170q4a.getClass();
                    AbsPopupFragment absPopupFragmentLIZ = C1540170q4a.LIZ(popupFragmentConfig, c543870LEo, AbsPopupFragment.class);
                    absPopupFragmentLIZ.addPopupDragCallback(bottomSheetCallback);
                    absPopupFragmentLIZ.show(fragmentActivity.getSupportFragmentManager(), "BulletPopUp");
                    unit = absPopupFragmentLIZ;
                } else {
                    HunterPopup.Companion companion = HunterPopup.Companion;
                    Intrinsics.checkNotNull(uri2);
                    companion.showPopup(activity, uri2, null, null, bottomSheetCallback);
                    unit = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(unit);
                obj = unit;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.ui.an.med12", "spopfr", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            Result.m1873isSuccessimpl(obj);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJIILLIIL(JSONObject jSONObject, Aweme aweme) throws Resources.NotFoundException {
        String extra;
        AnchorInfo anchorInfo;
        super.LJIILLIIL(jSONObject, aweme);
        if (aweme == null || (anchorInfo = aweme.getAnchorInfo()) == null || (extra = anchorInfo.getExtra()) == null) {
            extra = "";
        }
        try {
            String strOptString = new JSONObject(extra).optString("suffix_title");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            this.C = strOptString;
            this.B = Integer.valueOf(new JSONObject(extra).optInt("escalation_threshold"));
            String strOptString2 = new JSONObject(extra).optString("ent_anchor_suffix");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
            this.D = strOptString2;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ba.ui.an.med12", "bi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediumFeedsAnchorInfo(ViewGroup parent, Activity activity, String str, String str2, QUIModuleBusinessScene businessScene) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(businessScene, "businessScene");
        this.x = activity;
        this.y = str;
        this.z = str2;
        this.A = businessScene;
        this.B = 0;
        this.C = "";
        this.D = "";
        this.E = Boolean.FALSE;
        this.F = true;
    }
}
