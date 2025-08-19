package com.ss.android.ugc.aweme.feed.danmaku;

import O.O;
import X.C0WZ0;
import X.C0WZ1;
import X.C0X91;
import X.C0X96;
import X.C0X97;
import X.C0X9C;
import X.C1025120cfr;
import X.C1972707hK;
import X.C2396821IlR;
import X.C398430Fd0;
import X.C399900FfN;
import X.C404890FnQ;
import X.C409450Fum;
import X.C817760Vvn;
import X.C828730WWe;
import X.C829100WXp;
import X.C830350Wb0;
import X.C830360Wb1;
import X.C830370Wb2;
import X.C830390Wb4;
import X.C830580WbN;
import X.C830680WbX;
import X.C830700WbZ;
import X.C847920X7z;
import X.C848010X8i;
import X.C848150X8w;
import X.C848300X9l;
import X.C848310X9m;
import X.C848350X9q;
import X.C848490XAe;
import X.C855850Xb2;
import X.C882420Ycn;
import X.InterfaceC2038207rt;
import X.InterfaceC2232808iB;
import X.InterfaceC2311808uv;
import X.InterfaceC830320Wax;
import X.InterfaceC831630Wd4;
import Y.AConsumerS107S0100000_20;
import android.content.Context;
import android.graphics.PointF;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.Toast;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.ultra.danmaku.util.DanmakuLogInstanceHolder;
import com.bytedance.common.ultra.danmaku.util.IDanmakuALog;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuActionBubbleDiggAnimationUrlAB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuActionBubbleLightStyleAB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuEntranceHotSpotAb;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuInputHintTextAb;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuPadUIAB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuSingleVideoCloseAb;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuSurfaceViewAndroid11AnrFixAB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuSurfaceViewEventTypes;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuSurfaceViewFixCrashAB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuSurfaceViewOverlapAB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuUltraSurfaceViewAB;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuUseNewIcon;
import com.ss.android.ugc.aweme.feed.danmaku.ab.DanmakuVerticalToggleAB;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuPrivilegeResp;
import com.ss.android.ugc.aweme.feed.danmaku.presenter.DanProxyPresenter;
import com.ss.android.ugc.aweme.feed.danmaku.setting.DanmakuOptionItemSettings;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuLandscapeSettingPanel;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuPermissionPanel;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuSettingPanel;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DanmakuQuickSettingPanel;
import com.ss.android.ugc.aweme.feed.danmaku.uimodule.DanProxyModule;
import com.ss.android.ugc.aweme.feed.danmaku.uimodule.JXDanProxyModule;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuModule;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.DanmakuMonitor;
import com.ss.android.ugc.aweme.feed.danmaku.utils.ActivityDanmakuUtils;
import com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuConfigSaveUtil;
import com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuInputUtils;
import com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils;
import com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew;
import com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuLandscapeFragment;
import com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuPortraitFragment;
import com.ss.android.ugc.aweme.feed.danmaku.viewmodel.DanOutInteractiveVM;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.experiment.PadLongPressSpeedExperiment;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.DanmakuControlStruct;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS178S1100000_1;
import kotlin.jvm.internal.ALambdaS181S1100000_4;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes14.dex */
public final class DanmakuService implements IDanmakuService {
    public static volatile DanmakuService LJ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(247));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(250));
    public boolean LIZLLL;

    public static DanmakuService LIZIZ() {
        if (LJ == null) {
            synchronized (DanmakuService.class) {
                if (LJ == null) {
                    LJ = new DanmakuService();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final void F() {
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final int Q() {
        return R.drawable.__res_0x7f081eda;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final int a0() {
        return R.drawable.__res_0x7f081ed4;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final int x0(boolean z) {
        return z ? R.drawable.__res_0x7f081eef : R.drawable.__res_0x7f081eee;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final void d0() {
        TrackUtils.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final MutableStateFlow H() {
        DanmakuMonitor.LIZ.getClass();
        return DanmakuMonitor.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final int U() {
        Lazy lazy = DanmakuOptionItemSettings.LIZ;
        return DanmakuOptionItemSettings.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean g0() {
        return DanmakuPadUIAB.LIZ();
    }

    public final String LIZJ() {
        return (String) this.LIZJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean h0() {
        return ((Boolean) DanmakuSurfaceViewFixCrashAB.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean m0() {
        Lazy lazy = DanmakuEntranceHotSpotAb.LIZ;
        return ((Boolean) DanmakuEntranceHotSpotAb.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean n0() {
        return ((Boolean) DanmakuUseNewIcon.LIZ.getValue()).booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean t0() {
        return ((Boolean) DanmakuSurfaceViewAndroid11AnrFixAB.LIZ.getValue()).booleanValue();
    }

    public static IDanmakuService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDanmakuService.class, false);
        if (serviceFromMap != null) {
            return (IDanmakuService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean M() {
        List<C404890FnQ> list = C828730WWe.LIZ;
        if (ABManager.getInstance().getIntValue(true, "danmaku_setting_panel_style", 31744, 0) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean O() {
        if (!DanmakuPadUIAB.LIZ() && IPadCommonServiceDelegate.INSTANCE.isPad()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final int S() {
        String strLIZJ = LIZJ();
        Lazy<Float> lazy = DanmakuConfig.LJIILJJIL;
        DanmakuConfig danmakuConfigLIZJ = C848010X8i.LIZJ(strLIZJ);
        return danmakuConfigLIZJ != null ? danmakuConfigLIZJ.LJFF(null) ? 1 : 0 : this.LIZLLL ? 1 : 0;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final void f0() {
        Lazy lazy = DanmakuConfigSaveUtil.LIZ;
        DanmakuConfigSaveUtil.LIZ(LIZJ());
        this.LIZLLL = DanmakuConfigSaveUtil.LIZIZ().getSwitch();
        ActivityDanmakuUtils activityDanmakuUtils = ActivityDanmakuUtils.LIZ;
        ActivityDanmakuUtils.LIZIZ();
        C830700WbZ c830700WbZ = C830680WbX.c;
        if (DanmakuActionBubbleLightStyleAB.LIZ()) {
            Fresco.getImagePipeline().prefetchToBitmapCache(ImageRequest.fromUri((String) DanmakuActionBubbleDiggAnimationUrlAB.LIZ.getValue()), c830700WbZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean W(Aweme aweme) {
        return DanmakuInputUtils.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final CharSequence P(Aweme aweme) {
        String strLIZ = C399900FfN.LIZ(aweme);
        if (strLIZ == null) {
            return (String) DanmakuInputHintTextAb.LIZ.getValue();
        }
        return strLIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final InterfaceC831630Wd4 b0(String configKey) {
        Intrinsics.checkNotNullParameter(configKey, "configKey");
        Lazy<Float> lazy = DanmakuConfig.LJIILJJIL;
        return C848010X8i.LIZIZ(configKey);
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final QUIModule e0(DanmakuParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return new DanmakuModule(params);
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final InterfaceC2311808uv i0(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C830390Wb4.LIZ(context);
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean isAnyDanmakuShown(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        return C0X91.LIZ.containsKey(aid);
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean c0(Aweme aweme) {
        if (aweme != null) {
            DanmakuControlStruct danmakuControlStruct = aweme.danmakuControl;
            if (danmakuControlStruct != null && danmakuControlStruct.postPrivilegeLevel == 1) {
                return true;
            }
            DanmakuControlStruct danmakuControlStruct2 = aweme.danmakuControl;
            if (danmakuControlStruct2 != null && danmakuControlStruct2.postPrivilegeLevel == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final QUIModule j0(int i) {
        return new DanProxyModule(i, new DanProxyPresenter(AFLambdaS297S0000000_1.get$arr$(293)));
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final InterfaceC2038207rt u0(C1025120cfr fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return (InterfaceC2038207rt) ViewModelProviders.of(fragment).get(DanOutInteractiveVM.class);
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean v0(Aweme aweme) {
        DanmakuControlStruct danmakuControlStruct;
        if (aweme != null && (danmakuControlStruct = aweme.danmakuControl) != null && danmakuControlStruct.enableDanmaku) {
            ((FetchDanmakuConfigRunnable) this.LIZIZ.getValue()).run();
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean L(String str) {
        if (DanmakuUltraSurfaceViewAB.LIZ() && !C2396821IlR.LIZIZ.LJIIIZ()) {
            if (((Boolean) DanmakuSurfaceViewOverlapAB.LIZ.getValue()).booleanValue() || ArraysKt___ArraysKt.contains((String[]) DanmakuSurfaceViewEventTypes.LIZIZ.getValue(), str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final InterfaceC2232808iB N(C0X9C params) {
        String aid;
        Intrinsics.checkNotNullParameter(params, "params");
        Aweme aweme = params.LIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (aid == null || StringsKt__StringsKt.isBlank(aid)) {
            CrashlyticsWrapper.catchException(new IllegalArgumentException("未传aid"));
        }
        if (params.LJIILJJIL == null) {
            params.LJIILJJIL = new C0X96() { // from class: X.0X90
                @Override // X.C0X96
                public final void LIZ(Aweme aweme2, String str) {
                    IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
                    Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
                    if (str == null) {
                        str = "";
                    }
                    iDanmakuServiceLIZ.s0(aweme2, str);
                }
            };
        }
        String str = params.LJIILL;
        if (str != null) {
            StringsKt__StringsKt.isBlank(str);
        }
        if (params.LIZJ == 2) {
            DanmakuLandscapeFragment.Companion.getClass();
            DanmakuLandscapeFragment danmakuLandscapeFragment = new DanmakuLandscapeFragment();
            danmakuLandscapeFragment.setParams(params);
            return danmakuLandscapeFragment;
        }
        DanmakuPortraitFragment.Companion.getClass();
        DanmakuPortraitFragment danmakuPortraitFragment = new DanmakuPortraitFragment();
        danmakuPortraitFragment.setParams(params);
        return danmakuPortraitFragment;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.lang.Integer] */
    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final int o0(boolean z) {
        if (!((Boolean) DanmakuUseNewIcon.LIZ.getValue()).booleanValue()) {
            if (z) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Integer.valueOf(R.drawable.__res_0x7f081edc);
                }
                return ((Number) callScope.getCallResult().value).intValue();
            }
            return R.drawable.__res_0x7f081edb;
        }
        if (z) {
            CallScope callScope2 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope2.getHasMatched()) {
                callScope2.getCallResult().value = Integer.valueOf(R.drawable.__res_0x7f081ed6);
            }
            return ((Number) callScope2.getCallResult().value).intValue();
        }
        return R.drawable.__res_0x7f081ed3;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final Single<? extends BaseResponse> w0(Aweme aweme) {
        String highlightItemId;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        VideoHighLightIds videoHighLightIdsLIZ = VideoHighLightIdsKt.LIZ(aweme);
        if (videoHighLightIdsLIZ != null) {
            aid = videoHighLightIdsLIZ.getParentAid();
        }
        DanmakuApi.LIZ.getClass();
        DanmakuApi danmakuApiLIZ = C398430Fd0.LIZ();
        String highlightAuthToken = null;
        if (videoHighLightIdsLIZ != null) {
            highlightItemId = videoHighLightIdsLIZ.getHighlightItemId();
            highlightAuthToken = videoHighLightIdsLIZ.getHighlightAuthToken();
        } else {
            highlightItemId = null;
        }
        Single<DanmakuPrivilegeResp> singleDoOnSuccess = danmakuApiLIZ.getDanmakuPrivilege(aid, highlightItemId, highlightAuthToken).observeOn(AndroidSchedulers.mainThread()).doOnSuccess(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(aweme, 130), 19));
        Intrinsics.checkNotNullExpressionValue(singleDoOnSuccess, "doOnSuccess(...)");
        return singleDoOnSuccess;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean G(Aweme aweme) {
        DanmakuControlStruct danmakuControlStruct;
        User author;
        if (c0(aweme) && aweme != null && (danmakuControlStruct = aweme.danmakuControl) != null) {
            int i = danmakuControlStruct.postPrivilegeLevel;
            String uid = null;
            if (i != 1) {
                if (i == 2) {
                    User author2 = aweme.getAuthor();
                    if ((author2 == null || author2.getFollowerStatus() != 2) && ((author = aweme.getAuthor()) == null || author.getFollowerStatus() != 3)) {
                        User author3 = aweme.getAuthor();
                        if (author3 != null) {
                            uid = author3.getUid();
                        }
                        if (!Intrinsics.areEqual(uid, AccountProxyService.userService().getCurUserId())) {
                            DanmakuControlStruct danmakuControlStruct2 = aweme.danmakuControl;
                            if (danmakuControlStruct2 != null && danmakuControlStruct2.isPostDenied) {
                                return false;
                            }
                            return true;
                        }
                    }
                    DanmakuControlStruct danmakuControlStruct3 = aweme.danmakuControl;
                    if (danmakuControlStruct3 == null || danmakuControlStruct3.isPostDenied) {
                        return true;
                    }
                }
            } else {
                User author4 = aweme.getAuthor();
                if (author4 != null && author4.getFollowStatus() == 0) {
                    User author5 = aweme.getAuthor();
                    if (author5 != null) {
                        uid = author5.getUid();
                    }
                    if (!Intrinsics.areEqual(uid, AccountProxyService.userService().getCurUserId())) {
                        DanmakuControlStruct danmakuControlStruct4 = aweme.danmakuControl;
                        if (danmakuControlStruct4 != null && danmakuControlStruct4.isPostDenied) {
                            return false;
                        }
                        return true;
                    }
                }
                DanmakuControlStruct danmakuControlStruct5 = aweme.danmakuControl;
                if (danmakuControlStruct5 != null && !danmakuControlStruct5.isPostDenied) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean J(String configKey, String str) {
        Intrinsics.checkNotNullParameter(configKey, "configKey");
        return T(configKey, str);
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final boolean T(String configKey, String str) {
        Intrinsics.checkNotNullParameter(configKey, "configKey");
        return ((DanmakuConfig) b0(configKey)).LJFF(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final void Y(Context context, Aweme aweme) {
        Intrinsics.checkNotNullParameter(context, "context");
        C855850Xb2.LIZ.getClass();
        C855850Xb2.LIZ(context, aweme, "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final void Z(InterfaceC2232808iB danmakuInputFragment, Fragment fragment) {
        Intrinsics.checkNotNullParameter(danmakuInputFragment, "danmakuInputFragment");
        if (fragment == null || !(danmakuInputFragment instanceof DanmakuInputFragmentNew) || !fragment.isAdded() || ((Fragment) danmakuInputFragment).isAdded()) {
            return;
        }
        try {
            ((DialogFragment) danmakuInputFragment).show(fragment.getChildFragmentManager(), "DanmakuInputFragmentNew");
            TrackUtils.LIZJ = SystemClock.uptimeMillis();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.dan8", "sdaninpfr", "java/lang/IllegalStateException", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final Map<String, Object> R(Aweme aweme, String configKey) {
        long j;
        Intrinsics.checkNotNullParameter(configKey, "configKey");
        if (aweme == null) {
            return null;
        }
        Pair[] pairArr = new Pair[3];
        long j2 = 1;
        long j3 = 0;
        if (T(configKey, aweme.getAid())) {
            j = 1;
        } else {
            j = 0;
        }
        pairArr[0] = TuplesKt.to("danmaku_switch", Long.valueOf(j));
        DanmakuControlStruct danmakuControlStruct = aweme.danmakuControl;
        if (danmakuControlStruct == null || !danmakuControlStruct.enableDanmaku) {
            j2 = 0;
        }
        pairArr[1] = TuplesKt.to("danmaku_enable", Long.valueOf(j2));
        DanmakuControlStruct danmakuControlStruct2 = aweme.danmakuControl;
        if (danmakuControlStruct2 != null) {
            j3 = danmakuControlStruct2.danmakuCnt;
        }
        pairArr[2] = TuplesKt.to("danmaku_count", Long.valueOf(j3));
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final void r0(Object key, boolean z) {
        IDanmakuALog debugALog;
        Intrinsics.checkNotNullParameter(key, "key");
        ArrayList<Integer> arrayList = C848350X9q.LIZIZ;
        DanmakuLogInstanceHolder danmakuLogInstanceHolder = DanmakuLogInstanceHolder.INSTANCE;
        if (danmakuLogInstanceHolder.getLevel() <= 3 && (debugALog = danmakuLogInstanceHolder.getDebugALog()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handlePageVisible:key=");
            sb.append(key.hashCode());
            sb.append(",visible=");
            sb.append(z);
            IDanmakuALog.DefaultImpls.log$default(debugALog, "danmaku_render", StringBuilderCache.release(sb), null, 4, null);
        }
        int iHashCode = key.hashCode();
        if (z) {
            ArrayList<Integer> arrayList2 = C848350X9q.LIZIZ;
            if (!arrayList2.contains(Integer.valueOf(iHashCode))) {
                arrayList2.add(Integer.valueOf(iHashCode));
                return;
            }
            return;
        }
        C848350X9q.LIZIZ.remove(Integer.valueOf(iHashCode));
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final CharSequence K(long j, Aweme aweme) {
        String str;
        String strLIZ = C399900FfN.LIZ(aweme);
        if (strLIZ == null) {
            if (ABManager.getInstance().getIntValue(true, "danmaku_replace_input_text", 31744, 0) == 1) {
                long j2 = j / 1000;
                if (j2 < 3600) {
                    long j3 = 60;
                    str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2 / j3), Long.valueOf(j2 % j3)}, 2));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                } else {
                    long j4 = 3600;
                    long j5 = j2 % j4;
                    long j6 = 60;
                    str = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2 / j4), Long.valueOf(j5 / j6), Long.valueOf(j2 % j6)}, 3));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                }
                return O.C("弹幕会在视频 ", str, " 出现");
            }
            String str2 = (String) DanmakuInputHintTextAb.LIZ.getValue();
            Intrinsics.checkNotNull(str2);
            return str2;
        }
        return strLIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final void s0(Aweme aweme, String enterFrom) {
        String strLJFF;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if ((!DanmakuSingleVideoCloseAb.LIZ() || C0WZ0.LIZJ) && aweme != null) {
            if (DanmakuSingleVideoCloseAb.LIZ() && C0WZ0.LIZJ) {
                strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f112f91);
            } else if (Intrinsics.areEqual(enterFrom, "related_video_page")) {
                if (aweme.isCopyRightLongVideo()) {
                    strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f112f82);
                } else {
                    strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f112f83);
                }
            } else if (PadLongPressSpeedExperiment.LIZ().LIZ()) {
                strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f112fa1);
            } else if (((Boolean) DanmakuVerticalToggleAB.LIZ.getValue()).booleanValue()) {
                strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f112f9a);
            } else {
                strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f112fa0);
            }
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            Toast toast = DuxToast.lastShownToast.get();
            if (toast != null) {
                toast.cancel();
            }
            DuxToast.showText(applicationContext, strLJFF);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_open_guide_toast", (Map<String, String>) MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_from", enterFrom)), "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "reportDanmakuToastNoticeShow", "(Ljava/lang/String;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final QUIModule l0(int i, EntStyle style, View view) {
        Intrinsics.checkNotNullParameter(style, "style");
        int i2 = C848490XAe.LIZ[style.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3 && i2 != 4) {
                    if (i2 == 5) {
                        return new DanProxyModule(i, new DanProxyPresenter(AFLambdaS297S0000000_1.get$arr$(294)));
                    }
                    return null;
                }
                return new JXDanProxyModule(i, new DanProxyPresenter(new ALambdaS181S1100000_4(style, LIZJ(), 18)));
            }
            String strLIZJ = LIZJ();
            if (DanmakuPadUIAB.LIZ() || !IPadCommonServiceDelegate.INSTANCE.isPad()) {
                return new DanProxyModule(i, new DanProxyPresenter(new ALambdaS178S1100000_1(strLIZJ, view, 26)));
            }
            return null;
        }
        return new DanProxyModule(i, new DanProxyPresenter(new ALambdaS526S0200000_1(this, style, 27)));
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final void p0(FragmentManager fragmentManager, LifecycleOwner lifecycleOwner, final Function1<? super Integer, Unit> onItemSelect, final Function1<? super Boolean, Unit> onDisableChange) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(onItemSelect, "onItemSelect");
        Intrinsics.checkNotNullParameter(onDisableChange, "onDisableChange");
        fragmentManager.setFragmentResultListener("permission_fake", lifecycleOwner, new FragmentResultListener() { // from class: X.0X8z
            @Override // androidx.fragment.app.FragmentResultListener
            public final void LIZ(Bundle result, String request) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(result, "result");
                if (!Intrinsics.areEqual(request, "permission_fake")) {
                    return;
                }
                onDisableChange.invoke(Boolean.valueOf(result.getBoolean("permission_disable_change", false)));
            }
        });
        fragmentManager.setFragmentResultListener("permission_click", lifecycleOwner, new FragmentResultListener() { // from class: X.0X8y
            @Override // androidx.fragment.app.FragmentResultListener
            public final void LIZ(Bundle result, String request) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(result, "result");
                if (!Intrinsics.areEqual(request, "permission_click")) {
                    return;
                }
                onItemSelect.invoke(Integer.valueOf(result.getInt("permission_index")));
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final void I(FragmentActivity fragmentActivity, Aweme aweme, String str, String str2, String str3, Function0<Unit> function0) {
        FragmentManager supportFragmentManager;
        C830370Wb2 c830370Wb2 = DanmakuLandscapeSettingPanel.Companion;
        if (fragmentActivity != null) {
            supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        } else {
            supportFragmentManager = null;
        }
        c830370Wb2.getClass();
        C830370Wb2.LIZ(supportFragmentManager, aweme, str, str2, str3, function0);
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final void k0(String str, String str2, LifecycleOwner lifecycleOwner, FragmentManager fragmentManager, int i, boolean z) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        DanmakuPermissionPanel.Companion.getClass();
        C0X97.LIZ(str, str2, "privacy_setting", fragmentManager, "谁可以在该视频发弹幕", i, z);
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final void V(FragmentActivity fragmentActivity, Aweme aweme, String str, String str2, String str3, String str4, Map<String, String> map) {
        FragmentManager supportFragmentManager = null;
        if (M()) {
            DanmakuQuickSettingPanel.Companion companion = DanmakuQuickSettingPanel.Companion;
            if (fragmentActivity != null) {
                supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            }
            companion.getClass();
            DanmakuQuickSettingPanel.Companion.LIZ(supportFragmentManager, aweme, str, str2, str3, str4, map);
            return;
        }
        C830360Wb1 c830360Wb1 = DanmakuSettingPanel.Companion;
        if (fragmentActivity != null) {
            supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        }
        c830360Wb1.getClass();
        C830360Wb1.LIZ(supportFragmentManager, aweme, str, str2, str3, str4, map);
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final void q0(Fragment fragment, IDanmakuController controller, C847920X7z data, PointF clickPoint, String str, boolean z, String str2) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(clickPoint, "clickPoint");
        try {
            C830580WbN.LIZ(controller, data, clickPoint, str, z, str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.dan8", "sdanactbub", "java/lang/Exception", ProfileManager.VERSION);
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.07lh
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    CrashlyticsWrapper.catchException(e);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService
    public final void X(Aweme aweme, String configKey, String str, String str2, Map map, boolean z, boolean z2) {
        InterfaceC831630Wd4 interfaceC831630Wd4B0;
        boolean zLIZIZ;
        String str3;
        String aid;
        String str4;
        String aid2;
        String str5;
        String authorUid;
        Intrinsics.checkNotNullParameter(configKey, "configKey");
        if (Intrinsics.areEqual(configKey, "landscape")) {
            interfaceC831630Wd4B0 = b0(LIZJ());
        } else {
            interfaceC831630Wd4B0 = b0(configKey);
        }
        if (Intrinsics.areEqual(configKey, "landscape")) {
            zLIZIZ = true;
        } else if (Intrinsics.areEqual(configKey, "pad")) {
            zLIZIZ = PadCommonServiceImpl.LIZJ().LIZIZ();
        } else {
            zLIZIZ = false;
        }
        String requestId = null;
        if (!DanmakuSingleVideoCloseAb.LIZ()) {
            InterfaceC830320Wax.LIZ.getClass();
            C830350Wb0.LIZ((DanmakuConfig) interfaceC831630Wd4B0).LIZ(str2, z);
            str3 = null;
        } else {
            if (z) {
                InterfaceC830320Wax.LIZ.getClass();
                C830350Wb0.LIZ((DanmakuConfig) interfaceC831630Wd4B0).LIZ(str2, z);
                C0WZ0.LIZJ = false;
                C829100WXp.LIZ.storeBoolean("close_all_video_danmaku", false);
                str3 = null;
            } else if (C0WZ0.LIZJ) {
                InterfaceC830320Wax.LIZ.getClass();
                C830350Wb0.LIZ((DanmakuConfig) interfaceC831630Wd4B0).LIZ(str2, z);
                str3 = "all_video";
            } else {
                str3 = "current_video";
            }
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (DanmakuSingleVideoCloseAb.LIZ() && aid != null) {
                C0WZ0.LIZ.setValue(new C409450Fum(Long.valueOf(System.currentTimeMillis()), z, aid, str));
                if (z) {
                    C0WZ0.LIZIZ.remove(aid);
                    Schedulers.io().scheduleDirect(C0WZ1.a);
                } else {
                    AhaUtil.Companion.getClass();
                    C0WZ0.LIZIZ.put(aid, Long.valueOf(C848150X8w.LIZ().LIZ));
                    Schedulers.io().scheduleDirect(C0WZ1.a);
                }
            }
        }
        if (z2) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String str6 = "";
            if (str == null) {
                str4 = "";
            } else {
                str4 = str;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str4);
            eventMapBuilderNewBuilder.appendParam("enter_method", str2);
            if (aweme == null || (aid2 = aweme.getAid()) == null) {
                aid2 = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid2);
            if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
                str6 = authorUid;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", str6);
            if (z) {
                str5 = "on";
            } else {
                str5 = "off";
            }
            eventMapBuilderNewBuilder.appendParam("danmaku_switch_status", str5);
            C882420Ycn c882420Ycn = C1972707hK.LIZ;
            if (aweme != null) {
                requestId = aweme.getRequestId();
            }
            eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
            C848310X9m.LIZIZ(eventMapBuilderNewBuilder, zLIZIZ);
            eventMapBuilderNewBuilder.appendParam("ad_type", C848300X9l.LIZ(aweme));
            eventMapBuilderNewBuilder.appendParam("is_from_pinch_mode", FeedPinchService.INSTANCE.isPinchStableView(ActivityStack.getTopActivity(), str) ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("off_range", str3);
            C848310X9m.LIZLLL(eventMapBuilderNewBuilder, aweme);
            C848310X9m.LJ(eventMapBuilderNewBuilder, aweme);
            if (Intrinsics.areEqual(str2, "feed_player_mode")) {
                eventMapBuilderNewBuilder.appendParam("is_pause_mode", ProfileManager.VERSION);
            }
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_switch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "reportDanSwitchSetting", "(Ljava/lang/String;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZZLjava/lang/String;Ljava/util/Map;)V", "0");
        }
    }
}
