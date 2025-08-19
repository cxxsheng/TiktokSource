package com.ss.android.ugc.aweme.feed.anchor;

import X.C1340550ksc;
import X.C1540170q4a;
import X.C1544500qBZ;
import X.C1972707hK;
import X.C543870LEo;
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
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior;
import com.bytedance.ies.bullet.service.popup.PopupFragmentConfig;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import com.bytedance.ies.bullet.service.sdk.param.PopupType;
import com.bytedance.ies.hunter.popup.HunterPopup;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.anchor.AnchorsServiceImpl;
import com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor;
import com.ss.android.ugc.aweme.experiment.FeedUiOptAB;
import com.ss.android.ugc.aweme.feed.IInterceptVideoPlay;
import com.ss.android.ugc.aweme.feed.anchor.FilmFeedAnchor;
import com.ss.android.ugc.aweme.feed.experiment.MediumAndFilmAnchorOptimizeExperiment;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.panel.video_intercept.InterceptVideoPlayImpl;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.views.CustomVerticalCenterSpan;
import com.ss.ugc.aweme.AnchorStyleInfo;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS126S0101000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class FilmFeedAnchor extends BaseFeedsAnchor {
    public Integer A;
    public HashMap<String, Object> B;
    public Boolean C;
    public boolean D;
    public boolean E;
    public final Activity x;
    public final String y;
    public String z;

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJ() {
        super.LJ();
        this.C = Boolean.FALSE;
        this.D = false;
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void LJJ() {
        LJJII("anchor_entrance_show");
        LJJII("life_anchor_entrance_show");
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LIZLLL() {
        int duration;
        Video video;
        Integer num;
        super.LIZLLL();
        this.D = false;
        Aweme aweme = this.l;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            duration = video.getDuration();
            if (duration > 0 && (num = this.A) != null && duration < num.intValue() * 1000) {
                LJJIFFI(true);
            }
            LJIL().registerObserverTask(new ALambdaS126S0101000_24(this, duration, 13));
        }
        duration = 0;
        LJJIFFI(false);
        LJIL().registerObserverTask(new ALambdaS126S0101000_24(this, duration, 13));
    }

    public final boolean LJJI() {
        if (!TextUtils.isEmpty(this.z) && Intrinsics.areEqual(this.C, Boolean.TRUE)) {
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

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor
    public final void mobAnchorClickRealImpl(Integer num) {
        LJJII("anchor_entrance_click");
        LJJII("life_anchor_entrance_click");
        if (LJJI()) {
            LJJII("anchor_entrance_plus_click");
        }
    }

    public final void LJJIFFI(boolean z) {
        JSONObject jSONObject;
        float f;
        int iOptInt;
        int length;
        AnchorInfo anchorInfo;
        String str;
        AnchorInfo anchorInfo2;
        AnchorStyleInfo anchorStyleInfo;
        this.C = Boolean.valueOf(z);
        String title = null;
        try {
            Aweme aweme = this.l;
            if (aweme == null || (anchorInfo2 = aweme.getAnchorInfo()) == null || (anchorStyleInfo = anchorInfo2.styleInfo) == null || (str = anchorStyleInfo.extra) == null) {
                str = "{}";
            }
            jSONObject = new JSONObject(new JSONObject(str).optString("style", "{}"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.fil15", "res6anctit", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = null;
        }
        int iOptInt2 = 13;
        if (jSONObject != null) {
            try {
                iOptInt2 = jSONObject.optInt("title_size", 13);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.an.fil15", "res6anctit", "java/lang/Exception", ProfileManager.VERSION);
                f = 13.0f;
            }
        }
        f = iOptInt2;
        if (jSONObject != null) {
            try {
                iOptInt = jSONObject.optInt("delimiter", 2);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.f.an.fil15", "res6anctit", "java/lang/Exception", ProfileManager.VERSION);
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
        if (LJJI()) {
            LJJII("anchor_entrance_plus_show");
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(title);
            if (iOptInt == 2) {
                spannableStringBuilder.append((CharSequence) " · ");
            } else {
                spannableStringBuilder.append((CharSequence) "  ");
            }
            spannableStringBuilder.append((CharSequence) this.z);
            AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan((int) fLIZ, true);
            int length2 = 0;
            if (title != null) {
                length = title.length();
            } else {
                length = 0;
            }
            spannableStringBuilder.setSpan(absoluteSizeSpan, 0, length, 33);
            CustomVerticalCenterSpan customVerticalCenterSpan = new CustomVerticalCenterSpan(this.a.getContext(), 11, R.color.__res_0x7f060c00);
            if (title != null) {
                length2 = title.length();
            }
            spannableStringBuilder.setSpan(customVerticalCenterSpan, length2, spannableStringBuilder.length(), 33);
            this.f.setText(spannableStringBuilder);
            return;
        }
        this.f.setText(title);
    }

    public final void LJJII(String str) {
        String authorUid;
        String id;
        String aid;
        String title;
        String titleTag;
        String string;
        String string2;
        Object obj;
        String string3;
        Object obj2;
        Object obj3;
        AnchorInfo anchorInfo;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_label");
        eventMapBuilderNewBuilder.appendParam("enter_from", this.y);
        Aweme aweme = this.l;
        String str2 = "";
        if (aweme == null || (authorUid = aweme.getAuthorUid()) == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        Aweme aweme2 = this.l;
        if (aweme2 == null || (anchorInfo3 = aweme2.getAnchorInfo()) == null || (id = anchorInfo3.getId()) == null) {
            id = "";
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", id);
        eventMapBuilderNewBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZ(new LogPbBean()));
        Aweme aweme3 = this.l;
        if (aweme3 == null || (aid = aweme3.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme4 = this.l;
        if (aweme4 == null || (anchorInfo2 = aweme4.getAnchorInfo()) == null || (title = anchorInfo2.getTitle()) == null) {
            title = "";
        }
        eventMapBuilderNewBuilder.appendParam("anchor_title", title);
        Aweme aweme5 = this.l;
        if (aweme5 == null || (anchorInfo = aweme5.getAnchorInfo()) == null || (titleTag = anchorInfo.getTitleTag()) == null) {
            titleTag = "";
        }
        eventMapBuilderNewBuilder.appendParam("anchor_title_tag", titleTag);
        eventMapBuilderNewBuilder.appendParam("anchor_type", "entertainment_movie_ticket");
        HashMap<String, Object> map = this.B;
        if (map == null || (obj3 = map.get("status")) == null || (string = obj3.toString()) == null) {
            string = "";
        }
        eventMapBuilderNewBuilder.appendParam("status", string);
        HashMap<String, Object> map2 = this.B;
        if (map2 == null || (obj2 = map2.get("life_anchor_type")) == null || (string2 = obj2.toString()) == null) {
            string2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("life_anchor_type", string2);
        HashMap<String, Object> map3 = this.B;
        if (map3 != null && (obj = map3.get("life_movie_id")) != null && (string3 = obj.toString()) != null) {
            str2 = string3;
        }
        eventMapBuilderNewBuilder.appendParam("life_movie_id", str2);
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map(str, eventMapBuilderNewBuilder.builder());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void onClick(View view) {
        String openUrl;
        String title;
        String id;
        String titleTag;
        String aid;
        boolean z;
        final FragmentActivity fragmentActivity;
        Object obj;
        Unit unit;
        String authorUid;
        AnchorInfo anchorInfo;
        AnchorInfo anchorInfo2;
        AnchorInfo anchorInfo3;
        AnchorInfo anchorInfo4;
        super.onClick(view);
        if (this.x != null && this.l != null) {
            AnchorsServiceImpl.LIZ().setOtherAnchorIsPlaying();
            Aweme aweme = this.l;
            if (aweme != null && (anchorInfo4 = aweme.getAnchorInfo()) != null) {
                openUrl = anchorInfo4.getOpenUrl();
            } else {
                openUrl = null;
            }
            Uri.Builder builderAppendQueryParameter = Uri.parse(openUrl).buildUpon().appendQueryParameter("from", "anchor_entrance").appendQueryParameter("life_enter_from", this.y).appendQueryParameter("previous_page", this.y);
            Aweme aweme2 = this.l;
            String str = "";
            if (aweme2 == null || (anchorInfo3 = aweme2.getAnchorInfo()) == null || (title = anchorInfo3.getTitle()) == null) {
                title = "";
            }
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("anchor_title", title);
            Aweme aweme3 = this.l;
            if (aweme3 == null || (anchorInfo2 = aweme3.getAnchorInfo()) == null || (id = anchorInfo2.getId()) == null) {
                id = "";
            }
            Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("anchor_id", id);
            Aweme aweme4 = this.l;
            if (aweme4 == null || (anchorInfo = aweme4.getAnchorInfo()) == null || (titleTag = anchorInfo.getTitleTag()) == null) {
                titleTag = "";
            }
            Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("anchor_title_tag", titleTag);
            Aweme aweme5 = this.l;
            if (aweme5 == null || (aid = aweme5.getAid()) == null) {
                aid = "";
            }
            Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("group_id", aid);
            Aweme aweme6 = this.l;
            if (aweme6 != null && (authorUid = aweme6.getAuthorUid()) != null) {
                str = authorUid;
            }
            String string = builderAppendQueryParameter5.appendQueryParameter("author_id", str).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (openUrl != null && StringsKt__StringsKt.contains$default((CharSequence) openUrl, (CharSequence) "lynxview_popup", false, 2, (Object) null)) {
                z = true;
            } else {
                z = false;
            }
            if (z || (openUrl != null && StringsKt__StringsKt.contains$default((CharSequence) openUrl, (CharSequence) "hunter_popup", false, 2, (Object) null))) {
                final Activity activity = this.x;
                if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
                    Uri uri = Uri.parse(string);
                    BottomSheetBehavior.BottomSheetCallback bottomSheetCallback = new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0e75
                        @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                        public final void onSlide(View bottomSheet, float f) {
                            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                        }

                        @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                        public final void onBottomSheetDismissed() {
                            if (MediumAndFilmAnchorOptimizeExperiment.LIZ()) {
                                IInterceptVideoPlay iInterceptVideoPlayLIZJ = InterceptVideoPlayImpl.LIZJ();
                                String str2 = this.a.y;
                                if (str2 == null) {
                                    str2 = "";
                                }
                                iInterceptVideoPlayLIZJ.LIZIZ(false, str2, "FilmFeedAnchor", (FragmentActivity) activity, false, false, null);
                                this.a.E = false;
                            } else {
                                EventBusWrapper.post(new C1080450e76());
                            }
                            DialogShowingManager.Companion.getInstance(fragmentActivity).setMovieAnchorDialogShowing(false);
                        }

                        @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                        public final void onEnterInProgressUpdate(float f) {
                            if (MediumAndFilmAnchorOptimizeExperiment.LIZ() && f == 1.0f) {
                                if (!this.a.E) {
                                    IInterceptVideoPlay iInterceptVideoPlayLIZJ = InterceptVideoPlayImpl.LIZJ();
                                    String str2 = this.a.y;
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                    iInterceptVideoPlayLIZJ.LIZIZ(true, str2, "FilmFeedAnchor", (FragmentActivity) activity, false, false, null);
                                    this.a.E = true;
                                }
                                DialogShowingManager.Companion.getInstance(fragmentActivity).setMovieAnchorDialogShowing(true);
                            }
                        }

                        @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                        public final void onStateChanged(View bottomSheet, int i) {
                            boolean zIsPlaying;
                            ISimPlayer.IPlayState playState;
                            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                            String str2 = "";
                            if (i != 3 && i != 4) {
                                if (i == 5) {
                                    if (MediumAndFilmAnchorOptimizeExperiment.LIZ()) {
                                        IInterceptVideoPlay iInterceptVideoPlayLIZJ = InterceptVideoPlayImpl.LIZJ();
                                        String str3 = this.a.y;
                                        if (str3 != null) {
                                            str2 = str3;
                                        }
                                        iInterceptVideoPlayLIZJ.LIZIZ(false, str2, "FilmFeedAnchor", (FragmentActivity) activity, false, false, null);
                                        this.a.E = false;
                                    } else {
                                        EventBusWrapper.post(new C1080450e76());
                                    }
                                    DialogShowingManager.Companion.getInstance(fragmentActivity).setMovieAnchorDialogShowing(false);
                                    return;
                                }
                                return;
                            }
                            if (MediumAndFilmAnchorOptimizeExperiment.LIZ()) {
                                if (!this.a.E) {
                                    IInterceptVideoPlay iInterceptVideoPlayLIZJ2 = InterceptVideoPlayImpl.LIZJ();
                                    String str4 = this.a.y;
                                    if (str4 != null) {
                                        str2 = str4;
                                    }
                                    iInterceptVideoPlayLIZJ2.LIZIZ(true, str2, "FilmFeedAnchor", (FragmentActivity) activity, false, false, null);
                                    this.a.E = true;
                                }
                            } else {
                                FilmFeedAnchor filmFeedAnchor = this.a;
                                C1690690tzM.LIZJ().getClass();
                                ISimPlayer iSimPlayerLJI = DPlayerFeedUtilsKt.LJI();
                                if (iSimPlayerLJI != null && (playState = iSimPlayerLJI.getPlayState()) != null) {
                                    zIsPlaying = playState.isPlaying();
                                } else {
                                    zIsPlaying = true;
                                }
                                filmFeedAnchor.D = zIsPlaying;
                                if (this.a.D) {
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
                        if (!TextUtils.equals(uri.getHost(), "hunter_popup")) {
                            Intrinsics.checkNotNull(uri);
                            PopupFragmentConfig popupFragmentConfig = new PopupFragmentConfig("default_bid", uri, new Bundle(), fragmentActivity);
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
                            Intrinsics.checkNotNull(uri);
                            companion.showPopup(activity, uri, null, null, bottomSheetCallback);
                            unit = Unit.INSTANCE;
                        }
                        Result.m1866constructorimpl(unit);
                        obj = unit;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.an.fil15", "spopfr", "java/lang/Throwable", ProfileManager.VERSION);
                        Object objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                        obj = objCreateFailure;
                    }
                    Result.m1873isSuccessimpl(obj);
                    return;
                }
                return;
            }
            SmartRouter.buildRoute(this.x, string).open();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.ui.anchor.BaseFeedsAnchor, X.InterfaceC21598119Xs
    public final void LJIILLIIL(JSONObject jSONObject, Aweme aweme) throws Resources.NotFoundException {
        String extra;
        String logExtra;
        HashMap<String, Object> map;
        AnchorInfo anchorInfo;
        super.LJIILLIIL(jSONObject, aweme);
        String str = "";
        if (aweme == null || (anchorInfo = aweme.getAnchorInfo()) == null || (extra = anchorInfo.getExtra()) == null) {
            extra = "";
        }
        try {
            this.z = new JSONObject(extra).optString("suffix_title");
            this.A = Integer.valueOf(new JSONObject(extra).optInt("escalation_threshold"));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.fil15", "bi", "org/json/JSONException", ProfileManager.VERSION);
        }
        if (aweme != null) {
            try {
                AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
                if (anchorInfo2 != null && (logExtra = anchorInfo2.getLogExtra()) != null) {
                    str = logExtra;
                }
            } catch (JsonSyntaxException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.an.fil15", "bi", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                map = null;
            }
        }
        map = (HashMap) GsonUtil.fromJson(str, (Class) new HashMap().getClass());
        this.B = map;
        LJJIFFI(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilmFeedAnchor(ViewGroup parent, Activity activity, String str) {
        super(parent);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.x = activity;
        this.y = str;
        this.z = "";
        this.A = 0;
        this.C = Boolean.FALSE;
    }
}
