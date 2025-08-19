package com.ss.android.ugc.aweme.hamlet.impl.anchor;

import X.C1540170q4a;
import X.C543870LEo;
import X.C946520ad5;
import X.InterfaceC21639419fh;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior;
import com.bytedance.ies.bullet.service.popup.PopupFragmentConfig;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.IInterceptVideoPlay;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.panel.video_intercept.InterceptVideoPlayImpl;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.ugc.aweme.AnchorAction;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes18.dex */
public final class HamletAnchorImpl implements IFeedAnchorFrameworkService {
    public static volatile HamletAnchorImpl a;

    public static HamletAnchorImpl LIZJ() {
        if (a == null) {
            synchronized (HamletAnchorImpl.class) {
                if (a == null) {
                    a = new HamletAnchorImpl();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final int LIZ() {
        return 13088;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJII() {
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final InterfaceC21639419fh LJIIJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap<String, String> LJI(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, QUIModuleBusinessScene qUIModuleBusinessScene) {
        C946520ad5.LIZJ(videoItemParams, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJIIL(VideoItemParams videoItemParams, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, QUIModuleBusinessScene qUIModuleBusinessScene) {
        C946520ad5.LIZLLL(videoItemParams, commonAnchorBasicInfoStruct, qUIModuleBusinessScene);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIJJI(VideoItemParams videoItemParams, View view, QUIModuleBusinessScene qUIModuleBusinessScene, boolean z) {
        C946520ad5.LJII(videoItemParams, view, qUIModuleBusinessScene);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIILIIL(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJIIJJI(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIIZILJ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    @Deprecated(message = "推荐使用 onPageSelect with 4 params")
    public final void LJIJI(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJIIIZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final void LJIJJ(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LJIIIIZZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILJJIL(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LIZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final HashMap LJIILLIIL(View view, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct) {
        C946520ad5.LIZIZ(view, videoItemParams, qUIModuleBusinessScene, commonAnchorBasicInfoStruct);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.anchor.framework.service.IFeedAnchorFrameworkService
    public final boolean LJFF(View anchorView, VideoItemParams videoItemParams, QUIModuleBusinessScene mUiModuleBusinessScene, CommonAnchorBasicInfoStruct anchorInfo) {
        String str;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(anchorInfo, "anchorInfo");
        Intrinsics.checkNotNullParameter(mUiModuleBusinessScene, "mUiModuleBusinessScene");
        AnchorAction anchorAction = anchorInfo.action;
        boolean zLIZLLL = false;
        if (anchorAction == null || (str = anchorAction.schema) == null) {
            return false;
        }
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("scale_video");
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "aweme://lynxview_popup", false, 2, null) || (!Intrinsics.areEqual("true", queryParameter) && !Intrinsics.areEqual(ProfileManager.VERSION, queryParameter))) {
            return false;
        }
        try {
            Context context = anchorView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Intrinsics.checkNotNull(uri);
            zLIZLLL = LIZLLL(context, uri, videoItemParams, mUiModuleBusinessScene);
            return zLIZLLL;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.an.HamletAnchorImpl", "oanccl", "java/lang/Throwable", ProfileManager.VERSION);
            LogUtil.LIZJ("HamletAnchorImpl", "onAnchorClick", th);
            return zLIZLLL;
        }
    }

    public static boolean LIZLLL(Context context, Uri uri, final VideoItemParams videoItemParams, final QUIModuleBusinessScene qUIModuleBusinessScene) throws IllegalAccessException, InstantiationException {
        final FragmentActivity fragmentActivity;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final OnShowHeightChangeListener onShowHeightChangeListener = null;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            final String eventType = videoItemParams.getEventType();
            if (eventType == null) {
                eventType = "";
            }
            Uri uriBuild = uri.buildUpon().appendQueryParameter("track_detail", eventType).build();
            Intrinsics.checkNotNull(uriBuild);
            PopupFragmentConfig popupFragmentConfig = new PopupFragmentConfig("default_bid", uriBuild, new Bundle(), fragmentActivity);
            C1540170q4a c1540170q4a = AbsPopupFragment.Companion;
            C543870LEo c543870LEo = new C543870LEo();
            c1540170q4a.getClass();
            AbsPopupFragment absPopupFragmentLIZ = C1540170q4a.LIZ(popupFragmentConfig, c543870LEo, AbsPopupFragment.class);
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            final Ref.BooleanRef booleanRef3 = new Ref.BooleanRef();
            final float dragHeight = popupFragmentConfig.getDragHeight();
            final float height = popupFragmentConfig.getHeight();
            ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate = videoItemParams.mContentConsumptionViewHolderDelegate;
            if (contentConsumptionViewHolderDelegate != null) {
                onShowHeightChangeListener = contentConsumptionViewHolderDelegate.getOnShowHeightChangeListener(AFLambdaS403S0000000_44.get$arr$(163));
            }
            absPopupFragmentLIZ.addPopupDragCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0e6q
                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                public final void onBottomSheetDismissed() {
                    booleanRef.element = true;
                    if (booleanRef2.element) {
                        IInterceptVideoPlay iInterceptVideoPlayLIZJ = InterceptVideoPlayImpl.LIZJ();
                        String str = eventType;
                        if (str == null) {
                            str = "";
                        }
                        iInterceptVideoPlayLIZJ.LIZIZ(false, str, "HamletFeedsAnchor", fragmentActivity, false, false, null);
                        booleanRef2.element = false;
                    }
                    DialogShowingManager.Companion.getInstance(fragmentActivity).setHamletAnchorPanelShowing(false);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    VideoItemParams videoItemParams2 = videoItemParams;
                    String strValueOf = String.valueOf(jCurrentTimeMillis2);
                    QUIModuleBusinessScene scene = qUIModuleBusinessScene;
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    Task.call(new CallableC1080270e6o(null, videoItemParams2, scene, strValueOf, false), MobClickHelper.getExecutorService());
                }

                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                public final void onExitOutProgressUpdate(float f) {
                    if (booleanRef.element) {
                        return;
                    }
                    float f2 = height;
                    float f3 = (1 - f) * f2;
                    OnShowHeightChangeListener onShowHeightChangeListener2 = onShowHeightChangeListener;
                    if (onShowHeightChangeListener2 != null) {
                        onShowHeightChangeListener2.onShowHeightChange(f3, f2);
                    }
                }

                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                public final void onEnterInProgressUpdate(float f) {
                    float f2 = height;
                    float f3 = f * f2;
                    OnShowHeightChangeListener onShowHeightChangeListener2 = onShowHeightChangeListener;
                    if (onShowHeightChangeListener2 != null) {
                        onShowHeightChangeListener2.onShowHeightChange(f3, f2);
                    }
                    if (f > 0.0f && !booleanRef3.element) {
                        DialogShowingManager.Companion.getInstance(fragmentActivity).setHamletAnchorPanelShowing(true);
                        booleanRef3.element = true;
                    }
                }

                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View bottomSheet, float f) {
                    float f2;
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    Ref.BooleanRef booleanRef4 = booleanRef;
                    if (booleanRef4.element) {
                        return;
                    }
                    boolean z = true;
                    if (f > 0.0f) {
                        float f3 = height;
                        f2 = f3 + ((dragHeight - f3) * f);
                    } else {
                        f2 = height * (1 + f);
                    }
                    if (f2 != 0.0f) {
                        z = false;
                    }
                    booleanRef4.element = z;
                    OnShowHeightChangeListener onShowHeightChangeListener2 = onShowHeightChangeListener;
                    if (onShowHeightChangeListener2 != null) {
                        onShowHeightChangeListener2.onShowHeightChange(f2, height);
                    }
                }

                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View bottomSheet, int i) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    String str = "";
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                if (booleanRef2.element) {
                                    IInterceptVideoPlay iInterceptVideoPlayLIZJ = InterceptVideoPlayImpl.LIZJ();
                                    String str2 = eventType;
                                    if (str2 != null) {
                                        str = str2;
                                    }
                                    iInterceptVideoPlayLIZJ.LIZIZ(false, str, "HamletFeedsAnchor", fragmentActivity, false, false, null);
                                    booleanRef2.element = false;
                                }
                                DialogShowingManager.Companion.getInstance(fragmentActivity).setHamletAnchorPanelShowing(false);
                                return;
                            }
                            return;
                        }
                        if (booleanRef2.element) {
                            IInterceptVideoPlay iInterceptVideoPlayLIZJ2 = InterceptVideoPlayImpl.LIZJ();
                            String str3 = eventType;
                            if (str3 != null) {
                                str = str3;
                            }
                            iInterceptVideoPlayLIZJ2.LIZIZ(false, str, "HamletFeedsAnchor", fragmentActivity, false, false, null);
                            booleanRef2.element = false;
                        }
                        DialogShowingManager.Companion.getInstance(fragmentActivity).setHamletAnchorPanelShowing(true);
                        return;
                    }
                    if (!booleanRef2.element) {
                        IInterceptVideoPlay iInterceptVideoPlayLIZJ3 = InterceptVideoPlayImpl.LIZJ();
                        String str4 = eventType;
                        if (str4 != null) {
                            str = str4;
                        }
                        iInterceptVideoPlayLIZJ3.LIZIZ(true, str, "HamletFeedsAnchor", fragmentActivity, false, false, null);
                        booleanRef2.element = true;
                    }
                    DialogShowingManager.Companion.getInstance(fragmentActivity).setHamletAnchorPanelShowing(true);
                }
            });
            absPopupFragmentLIZ.show(fragmentActivity.getSupportFragmentManager(), "BulletPopUp");
            return true;
        }
        return false;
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
