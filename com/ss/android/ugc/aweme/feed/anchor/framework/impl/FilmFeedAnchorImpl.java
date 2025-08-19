package com.ss.android.ugc.aweme.feed.anchor.framework.impl;

import X.C1540170q4a;
import X.C543870LEo;
import X.C946520ad5;
import X.InterfaceC21639419fh;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior;
import com.bytedance.ies.bullet.service.popup.PopupFragmentConfig;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.bullet.service.sdk.param.PopupType;
import com.bytedance.ies.hunter.popup.HunterPopup;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.base.ui.anchor.AnchorsServiceImpl;
import com.ss.android.ugc.aweme.feed.IInterceptVideoPlay;
import com.ss.android.ugc.aweme.feed.anchor.framework.impl.FilmFeedAnchorImpl;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService;
import com.ss.android.ugc.aweme.feed.experiment.MediumAndFilmAnchorOptimizeExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.video_intercept.InterceptVideoPlayImpl;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.ugc.aweme.AnchorAction;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes18.dex */
public final class FilmFeedAnchorImpl implements IFeedAnchorFrameworkService {
    public static volatile FilmFeedAnchorImpl c;
    public boolean a;
    public boolean b;

    public static FilmFeedAnchorImpl LIZJ() {
        if (c == null) {
            synchronized (FilmFeedAnchorImpl.class) {
                if (c == null) {
                    c = new FilmFeedAnchorImpl();
                }
            }
        }
        return c;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 13003;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final InterfaceC21639419fh LJIIJ() {
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final HashMap<String, String> LIZLLL(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        String eventType;
        String aid;
        String authorUid;
        String str;
        String str2;
        String str3;
        String str4;
        Pair[] pairArr = new Pair[4];
        FeedParam feedParamLJJ = videoItemParams.LJJ();
        String strRelease = "";
        if (feedParamLJJ == null || (eventType = feedParamLJJ.getEventType()) == null) {
            eventType = "";
        }
        pairArr[0] = TuplesKt.to("enter_from", eventType);
        Aweme aweme = videoItemParams.getAweme();
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        pairArr[1] = TuplesKt.to("group_id", aid);
        pairArr[2] = TuplesKt.to("enter_method", "click_label");
        Aweme aweme2 = videoItemParams.getAweme();
        if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
            authorUid = "";
        }
        pairArr[3] = TuplesKt.to("author_id", authorUid);
        HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        try {
            HashMap map = (HashMap) GsonUtil.fromJson(commonAnchorBasicInfoStruct.tracerInfo, (Class) new HashMap().getClass());
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    mapHashMapOf.put(entry.getKey(), entry.getValue().toString());
                }
            }
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.fra1.im.fil23", "pro12mp", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
        }
        AnchorTextInfo anchorTextInfo = commonAnchorBasicInfoStruct.suffix;
        String str5 = null;
        if (anchorTextInfo != null) {
            str = anchorTextInfo.content;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            AnchorTextInfo anchorTextInfo2 = commonAnchorBasicInfoStruct.desc;
            if (anchorTextInfo2 != null && (str4 = anchorTextInfo2.content) != null) {
                strRelease = str4;
            }
            sb.append(strRelease);
            sb.append('-');
            AnchorTextInfo anchorTextInfo3 = commonAnchorBasicInfoStruct.suffix;
            if (anchorTextInfo3 != null) {
                str5 = anchorTextInfo3.content;
            }
            sb.append(str5);
            strRelease = StringBuilderCache.release(sb);
        } else {
            AnchorTextInfo anchorTextInfo4 = commonAnchorBasicInfoStruct.desc;
            if (anchorTextInfo4 != null && (str2 = anchorTextInfo4.content) != null) {
                strRelease = str2;
            }
        }
        mapHashMapOf.put("anchor_title", strRelease);
        AnchorAction anchorAction = commonAnchorBasicInfoStruct.action;
        if (anchorAction != null && (str3 = anchorAction.schema) != null) {
            Uri uri = Uri.parse(str3);
            Intrinsics.checkNotNull(uri);
            String queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(uri, "cid");
            if (queryParameterSafely != null) {
                mapHashMapOf.put("anchor_id", queryParameterSafely);
            }
        }
        mapHashMapOf.put("anchor_type", "entertainment_movie_ticket");
        return mapHashMapOf;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJIIL(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, QUIModuleBusinessScene qUIModuleBusinessScene) {
        C946520ad5.LIZLLL(videoItemParams, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap<String, String> LJI(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct anchorInfo, QUIModuleBusinessScene mUiModuleBusinessScene) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        return LIZLLL(videoItemParams, anchorInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIJJI(VideoItemParams videoItemParams, View view, QUIModuleBusinessScene qUIModuleBusinessScene, boolean z) {
        C946520ad5.LJII(videoItemParams, view, qUIModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJJ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJIIIIZZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILLIIL(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LIZIZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIILIIL(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        this.a = false;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILJJIL(View clickView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(clickView, "clickView");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        return LIZLLL(videoItemParams, anchorInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJI(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        this.a = false;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIZILJ(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        String str;
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        try {
            Aweme aweme = videoItemParams.getAweme();
            if (aweme == null || (commonAnchorStruct = aweme.commonAnchor) == null || (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) == null || (str = commonAnchorBasicInfoStruct.tracerInfo) == null) {
                str = "";
            }
            GsonUtil.fromJson(str, (Class) new HashMap().getClass());
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.fra1.im.fil23", "oancbi", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJFF(View anchorView, final VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        final Activity activity;
        String str;
        String eventType;
        String eventType2;
        String str2;
        String str3;
        String str4;
        String aid;
        boolean z;
        final FragmentActivity fragmentActivity;
        Object obj;
        Unit unit;
        String authorUid;
        CommonAnchorStruct commonAnchorStruct;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        AnchorTextInfo anchorTextInfo;
        CommonAnchorStruct commonAnchorStruct2;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct2;
        CommonAnchorStruct commonAnchorStruct3;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct3;
        AnchorTextInfo anchorTextInfo2;
        CommonAnchorStruct commonAnchorStruct4;
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct4;
        AnchorAction anchorAction;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        Context context = anchorView.getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        if (activity == null || videoItemParams.getAweme() == null) {
            return false;
        }
        AnchorsServiceImpl.LIZ().setOtherAnchorIsPlaying();
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && (commonAnchorStruct4 = aweme.commonAnchor) != null && (commonAnchorBasicInfoStruct4 = commonAnchorStruct4.basicInfo) != null && (anchorAction = commonAnchorBasicInfoStruct4.action) != null) {
            str = anchorAction.schema;
        } else {
            str = null;
        }
        Uri.Builder builderAppendQueryParameter = Uri.parse(str).buildUpon().appendQueryParameter("from", "anchor_entrance");
        FeedParam feedParamLJJ = videoItemParams.LJJ();
        String str5 = "";
        if (feedParamLJJ == null || (eventType = feedParamLJJ.getEventType()) == null) {
            eventType = "";
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("life_enter_from", eventType);
        FeedParam feedParamLJJ2 = videoItemParams.LJJ();
        if (feedParamLJJ2 == null || (eventType2 = feedParamLJJ2.getEventType()) == null) {
            eventType2 = "";
        }
        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("previous_page", eventType2);
        Aweme aweme2 = videoItemParams.getAweme();
        if (aweme2 == null || (commonAnchorStruct3 = aweme2.commonAnchor) == null || (commonAnchorBasicInfoStruct3 = commonAnchorStruct3.basicInfo) == null || (anchorTextInfo2 = commonAnchorBasicInfoStruct3.desc) == null || (str2 = anchorTextInfo2.content) == null) {
            str2 = "";
        }
        Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("anchor_title", str2);
        Aweme aweme3 = videoItemParams.getAweme();
        if (aweme3 == null || (commonAnchorStruct2 = aweme3.commonAnchor) == null || (commonAnchorBasicInfoStruct2 = commonAnchorStruct2.basicInfo) == null || (str3 = commonAnchorBasicInfoStruct2.id) == null) {
            str3 = "";
        }
        Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("anchor_id", str3);
        Aweme aweme4 = videoItemParams.getAweme();
        if (aweme4 == null || (commonAnchorStruct = aweme4.commonAnchor) == null || (commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo) == null || (anchorTextInfo = commonAnchorBasicInfoStruct.title) == null || (str4 = anchorTextInfo.content) == null) {
            str4 = "";
        }
        Uri.Builder builderAppendQueryParameter6 = builderAppendQueryParameter5.appendQueryParameter("anchor_title_tag", str4);
        Aweme aweme5 = videoItemParams.getAweme();
        if (aweme5 == null || (aid = aweme5.getAid()) == null) {
            aid = "";
        }
        Uri.Builder builderAppendQueryParameter7 = builderAppendQueryParameter6.appendQueryParameter("group_id", aid);
        Aweme aweme6 = videoItemParams.getAweme();
        if (aweme6 != null && (authorUid = aweme6.getAuthorUid()) != null) {
            str5 = authorUid;
        }
        String string = builderAppendQueryParameter7.appendQueryParameter("author_id", str5).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "lynxview_popup", false, 2, (Object) null)) {
            z = true;
        } else {
            z = false;
        }
        if (z || (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "hunter_popup", false, 2, (Object) null))) {
            if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
                Uri uri = Uri.parse(string);
                BottomSheetBehavior.BottomSheetCallback bottomSheetCallback = new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0e73
                    @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                    public final void onSlide(View bottomSheet, float f) {
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    }

                    @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                    public final void onBottomSheetDismissed() {
                        String eventType3;
                        if (MediumAndFilmAnchorOptimizeExperiment.LIZ()) {
                            IInterceptVideoPlay iInterceptVideoPlayLIZJ = InterceptVideoPlayImpl.LIZJ();
                            FeedParam feedParamLJJ3 = videoItemParams.LJJ();
                            if (feedParamLJJ3 == null || (eventType3 = feedParamLJJ3.getEventType()) == null) {
                                eventType3 = "";
                            }
                            iInterceptVideoPlayLIZJ.LIZIZ(false, eventType3, "FilmFeedAnchorImpl", (FragmentActivity) activity, false, false, null);
                            this.a.b = false;
                        } else {
                            EventBusWrapper.post(new C1080450e76());
                        }
                        DialogShowingManager.Companion.getInstance(fragmentActivity).setMovieAnchorDialogShowing(false);
                    }

                    @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                    public final void onEnterInProgressUpdate(float f) {
                        String eventType3;
                        if (MediumAndFilmAnchorOptimizeExperiment.LIZ() && f == 1.0f) {
                            if (!this.a.b) {
                                IInterceptVideoPlay iInterceptVideoPlayLIZJ = InterceptVideoPlayImpl.LIZJ();
                                FeedParam feedParamLJJ3 = videoItemParams.LJJ();
                                if (feedParamLJJ3 == null || (eventType3 = feedParamLJJ3.getEventType()) == null) {
                                    eventType3 = "";
                                }
                                iInterceptVideoPlayLIZJ.LIZIZ(true, eventType3, "FilmFeedAnchorImpl", (FragmentActivity) activity, false, false, null);
                                this.a.b = true;
                            }
                            DialogShowingManager.Companion.getInstance(fragmentActivity).setMovieAnchorDialogShowing(true);
                        }
                    }

                    @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                    public final void onStateChanged(View bottomSheet, int i) {
                        boolean zIsPlaying;
                        ISimPlayer.IPlayState playState;
                        String eventType3;
                        String eventType4;
                        Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                        String str6 = "";
                        if (i != 3 && i != 4) {
                            if (i == 5) {
                                if (MediumAndFilmAnchorOptimizeExperiment.LIZ()) {
                                    IInterceptVideoPlay iInterceptVideoPlayLIZJ = InterceptVideoPlayImpl.LIZJ();
                                    FeedParam feedParamLJJ3 = videoItemParams.LJJ();
                                    if (feedParamLJJ3 != null && (eventType4 = feedParamLJJ3.getEventType()) != null) {
                                        str6 = eventType4;
                                    }
                                    iInterceptVideoPlayLIZJ.LIZIZ(false, str6, "FilmFeedAnchorImpl", (FragmentActivity) activity, false, false, null);
                                    this.a.b = false;
                                } else {
                                    EventBusWrapper.post(new C1080450e76());
                                }
                                DialogShowingManager.Companion.getInstance(fragmentActivity).setMovieAnchorDialogShowing(false);
                                return;
                            }
                            return;
                        }
                        if (MediumAndFilmAnchorOptimizeExperiment.LIZ()) {
                            if (!this.a.b) {
                                IInterceptVideoPlay iInterceptVideoPlayLIZJ2 = InterceptVideoPlayImpl.LIZJ();
                                FeedParam feedParamLJJ4 = videoItemParams.LJJ();
                                if (feedParamLJJ4 != null && (eventType3 = feedParamLJJ4.getEventType()) != null) {
                                    str6 = eventType3;
                                }
                                iInterceptVideoPlayLIZJ2.LIZIZ(true, str6, "FilmFeedAnchorImpl", (FragmentActivity) activity, false, false, null);
                                this.a.b = true;
                            }
                        } else {
                            FilmFeedAnchorImpl filmFeedAnchorImpl = this.a;
                            C1690690tzM.LIZJ().getClass();
                            ISimPlayer iSimPlayerLJI = DPlayerFeedUtilsKt.LJI();
                            if (iSimPlayerLJI != null && (playState = iSimPlayerLJI.getPlayState()) != null) {
                                zIsPlaying = playState.isPlaying();
                            } else {
                                zIsPlaying = true;
                            }
                            filmFeedAnchorImpl.a = zIsPlaying;
                            if (this.a.a) {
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
                    if (TextUtils.equals(uri.getHost(), "hunter_popup")) {
                        HunterPopup.Companion companion = HunterPopup.Companion;
                        Intrinsics.checkNotNull(uri);
                        companion.showPopup(activity, uri, null, null, bottomSheetCallback);
                        unit = Unit.INSTANCE;
                    } else {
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
                    }
                    Result.m1866constructorimpl(unit);
                    obj = unit;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.an.fra1.im.fil23", "spopfr", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    obj = objCreateFailure;
                }
                Result.m1873isSuccessimpl(obj);
                return true;
            }
        } else {
            SmartRouter.buildRoute(activity, string).open();
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LIZIZ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, boolean z) {
        C946520ad5.LJIIJ(videoItemParams, view, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, String str) {
        C946520ad5.LJI(videoItemParams, view, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
        return false;
    }
}
