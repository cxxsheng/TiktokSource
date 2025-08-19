package com.ss.android.ugc.aweme.privacy;

import X.C0TDA;
import X.C0TFA;
import X.C0TFW;
import X.C0XNL;
import X.C1068980dob;
import X.C1340590ksg;
import X.C1395530mJI;
import X.C1DA0;
import X.C1DA1;
import X.C1DE0;
import X.C21629519e6;
import X.C2255521D9v;
import X.C2256591DDy;
import X.C2272281Dq3;
import X.C748020TFt;
import X.C821320W3r;
import X.InterfaceC1052400dNr;
import X.InterfaceC2256481DDn;
import X.InterfaceC497690JWy;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS105S0100000_18;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.CommentPermissionParam;
import com.ss.android.ugc.aweme.comment.model.CommentProtectionPanelParam;
import com.ss.android.ugc.aweme.comment.model.CommentProtectionSettingItem;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.api.IDuetAndDownloadPermissionApi;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuService;
import com.ss.android.ugc.aweme.feed.danmaku.IDanmakuService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStarAtlas;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.visual_speech.config.VisualSpeechConfig;
import com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechApi;
import com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechRepository;
import com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechTracker;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.homepage.tab.util.ViewExtKt;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy.commonpanel.RelatedSwitchApi;
import com.ss.android.ugc.aweme.privacy.experminent.RelatedBarTextAb;
import com.ss.android.ugc.aweme.privacy.experminent.XgPrivacyAwemeWhiteSettings;
import com.ss.android.ugc.aweme.privacy.experminent.XgPrivacyChangeWhenDyNonPublicSettings;
import com.ss.android.ugc.aweme.privacy.model.PrivacyConstants;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IPublishPrivacyPermissionBizService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.AdmireAuth;
import com.ss.ugc.aweme.CommentPermissionInfo;
import com.ss.ugc.aweme.DanmakuControlStruct;
import com.ss.ugc.aweme.XiGuaBaseInfo;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS144S0101000_48;
import kotlin.jvm.internal.ALambdaS1S3201000_48;
import kotlin.jvm.internal.ALambdaS25S1201000_40;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS69S0201000_18;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.ALambdaS92S0201000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class DuetAndDownloadPermissionDialog extends BottomSheetDialogFragment implements View.OnClickListener, InterfaceC2256481DDn {
    public static final C1DA0 Companion = new C1DA0();
    public boolean closeBeforeDialog;
    public boolean isDanmakuPermissionFakeDisable;
    public boolean isDownloadOpen;
    public boolean isGovUser;
    public boolean isOtherNoDownload;
    public boolean isPrivacyOrFriendVisibleAweme;
    public boolean isPrivateUser;
    public boolean isRelatedSwiching;
    public boolean isRewardloadOpen;
    public boolean mAweMeOrUserInWhiteList;
    public Aweme mAweme;
    public boolean mCallDismiss;
    public boolean mGovUserInWhiteList;
    public int mInitDuetPermission;
    public boolean mIsShowCommentIntemDetailEntry;
    public int mSelectedDuetPermission;
    public boolean mShowCommentPermission;
    public PermissionPanelParams newParams;
    public PopupWindow.OnDismissListener onClickCancelListener;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public boolean mShowDanPermission = true;
    public final Lazy mAwemeId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 394));
    public final Lazy mEnterType$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 396));
    public final Lazy mEnterFromString$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 395));
    public final Lazy mHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 397));
    public final Lazy enterMethod$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 393));
    public final Lazy mPermission$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 399));
    public final Lazy mIsPaidToWatch$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 398));
    public int mInitShareToDailyPermission;
    public int mSelectedShareToDailyPermission = this.mInitShareToDailyPermission;
    public String shareToDailyText = "";
    public int mInitDanmakuPermission;
    public int mSelectedDanmakuPermission = this.mInitDanmakuPermission;
    public int mXGPermission = -1;
    public final InterfaceC1052400dNr onCommentProtectionModeChangeListener = new InterfaceC1052400dNr() { // from class: X.0did
        @Override // X.InterfaceC1052400dNr
        public final void LIZ(CommentProtectionSettingItem mode) {
            Intrinsics.checkNotNullParameter(mode, "mode");
            CommonItemView commonItemView = (CommonItemView) this.LIZ._$_findCachedViewById(R.id.ebt);
            if (commonItemView != null) {
                commonItemView.setRightText(mode.LIZLLL());
            }
        }
    };

    private final String getDuetStatus(int i) {
        return i != 0 ? i != 1 ? i != 3 ? "" : "friends" : "private" : "public";
    }

    private final String getEnterType(int i) {
        return i != 2 ? i != 3 ? i != 4 ? "" : "long_press" : "outside_button" : "inside_button";
    }

    private final String getShareStatus(int i) {
        return i != 0 ? i != 1 ? i != 3 ? "" : "friends" : "private" : "public";
    }

    @JvmStatic
    public static final void show(FragmentManager fragmentManager, C1DA1 c1da1) {
        Companion.getClass();
        C1DA0.LIZ(fragmentManager, c1da1);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_privacy_DuetAndDownloadPermissionDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public final boolean isRelatedSwiching() {
        return this.isRelatedSwiching;
    }

    private final boolean isImagesWithAdvancedSettings() {
        return C21629519e6.LJJJIL(this.mAweme);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final String getMAwemeId() {
        return (String) this.mAwemeId$delegate.getValue();
    }

    private final String getMEnterFromString() {
        return (String) this.mEnterFromString$delegate.getValue();
    }

    private final int getMEnterType() {
        return ((Number) this.mEnterType$delegate.getValue()).intValue();
    }

    private final Integer getMHeight() {
        return (Integer) this.mHeight$delegate.getValue();
    }

    private final boolean getMIsPaidToWatch() {
        return ((Boolean) this.mIsPaidToWatch$delegate.getValue()).booleanValue();
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        _$_findCachedViewById(R.id.klx).setVisibility(8);
    }

    public final String getEnterMethod() {
        return (String) this.enterMethod$delegate.getValue();
    }

    public final Integer getMPermission() {
        return (Integer) this.mPermission$delegate.getValue();
    }

    private final void handleDanmakuItemClick() {
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
            iDanmakuServiceLIZ.k0(getMAwemeId(), getMEnterFromString(), this, fragmentManager, this.mSelectedDanmakuPermission, this.isDanmakuPermissionFakeDisable);
        }
    }

    private final boolean isCantSetDownloadForPrivateUser() {
        Aweme aweme;
        if (!this.isPrivateUser || PrivacyPermissionService.LIZIZ.isVisibleAndPermissionDecoupled() || ((aweme = this.mAweme) != null && aweme.isDownloadIgnoreVisibility())) {
            return false;
        }
        return true;
    }

    private final boolean isPhotosOrLivePlayBack() {
        Aweme aweme = this.mAweme;
        if (aweme != null && aweme.getAwemeType() == 68) {
            return true;
        }
        Aweme aweme2 = this.mAweme;
        if (aweme2 != null && aweme2.getAwemeType() == 59) {
            return true;
        }
        return false;
    }

    private final boolean shouldDisabledByPrivacyStrategy() {
        if ((this.isPrivateUser || this.isPrivacyOrFriendVisibleAweme) && !PrivacyPermissionService.LIZIZ.isVisibleAndPermissionDecoupled()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(R.color.__res_0x7f060123, false, new C1DE0(4.0f, 16.0f, 4.0f, 0.0f), null, false, false, false, false, false, false, 4090);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Integer mHeight = getMHeight();
        if (mHeight != null) {
            final int iIntValue = mHeight.intValue();
            final View view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.1DA2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.setPeekHeight(Math.max(iIntValue, view.getHeight()));
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1D9z] */
    private final void handleAllowVSItemClick() {
        final int i;
        final Aweme aweme = this.mAweme;
        if (aweme == null) {
            return;
        }
        final boolean zIsChecked = ((DmtSettingSwitch) _$_findCachedViewById(R.id.zm__res_0x7f0aa72f)).isChecked();
        if (zIsChecked) {
            i = 2;
        } else {
            i = 1;
        }
        ((DmtSettingSwitch) _$_findCachedViewById(R.id.zm__res_0x7f0aa72f)).setChecked(!zIsChecked);
        VisualSpeechApi.b.LIZ(this.mAweme, i, new Consumer() { // from class: X.1D9z
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                if (((C532140KnB) obj).LIZIZ()) {
                    VideoControl videoControl = aweme.getVideoControl();
                    if (videoControl != null) {
                        videoControl.allowTranscribe = i;
                    }
                    VisualSpeechTracker.LJIIL(aweme, !zIsChecked, this.getEnterMethod());
                    return;
                }
                Context context = this.getContext();
                if (context == null) {
                    return;
                }
                ((DmtSettingSwitch) this._$_findCachedViewById(R.id.zm__res_0x7f0aa72f)).setChecked(zIsChecked);
                DuxToast.showText(context, R.string.network_unavailable);
            }
        });
    }

    private final void handleCommentProtectSettingItemClick() {
        Aweme aweme;
        Context context = getContext();
        if (context != null && (aweme = this.mAweme) != null) {
            int i = aweme.commentProtectionMode;
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LJJLI(context, new CommentProtectionPanelParam(getMEnterFromString(), this.mAweme, i), this.onCommentProtectionModeChangeListener);
        }
    }

    private final void initCommentPermission() {
        int i;
        CommentPermissionInfo commentPermissionInfo;
        if (!this.mShowCommentPermission) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.ebi);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(8);
                return;
            }
            return;
        }
        Aweme aweme = this.mAweme;
        if (aweme != null && (commentPermissionInfo = aweme.commentPermissionInfo) != null) {
            i = commentPermissionInfo.commentPermissionStatus;
        } else {
            i = 0;
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.ebi);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setVisibility(0);
        }
        CommonItemView commonItemView = (CommonItemView) _$_findCachedViewById(R.id.ebh);
        if (commonItemView != null) {
            commonItemView.setRightText(getCommentPermissionText(i));
        }
    }

    private final void initItemHeight() {
        C1068980dob.LIZJ(_$_findCachedViewById(R.id.fx5));
        C1068980dob.LIZJ(_$_findCachedViewById(R.id.fx4));
        C1068980dob.LIZJ(_$_findCachedViewById(R.id.fx6));
        C1068980dob.LIZJ(_$_findCachedViewById(R.id.ebh));
        C1068980dob.LIZJ(_$_findCachedViewById(R.id.fnh));
        C1068980dob.LIZJ(_$_findCachedViewById(R.id._5a2_res_0x7f0acb23));
    }

    private final void initRewardSwitch() {
        if (!C1068980dob.LIZIZ(this.mAweme)) {
            _$_findCachedViewById(R.id.v8m).setVisibility(8);
        } else {
            ((DmtSettingSwitch) _$_findCachedViewById(R.id.zq6)).setEnableTouch(false);
            ((DmtSettingSwitch) _$_findCachedViewById(R.id.zq6)).setChecked(this.isRewardloadOpen);
        }
    }

    private final void initUnifyStyle() {
        ((RadiusLayout) _$_findCachedViewById(R.id.vcg)).setRadius(UnitUtils.dp2px(10.0d));
        ViewExtKt.LIZJ(UnitUtils.dp2px(16.0d), _$_findCachedViewById(R.id.vcg));
        ViewExtKt.setMarginStart(_$_findCachedViewById(R.id.vcg), UnitUtils.dp2px(16.0d));
        _$_findCachedViewById(R.id._8s_res_0x7f0a05c3).setVisibility(0);
        initItemHeight();
    }

    private final void initViews() {
        initUnifyStyle();
        initDuetAndShare();
        initDownloadSwitch();
        initCommentPermission();
        initRewardSwitch();
        initDanmakuPermission();
        initAllowVisualSpeech();
        initRelatedBarSwitch();
        initXGPermissionSwitch();
        initCommentProtectedSettings();
        initItemAlphaState();
    }

    private final boolean isCantSetDownloadForOther() {
        Aweme aweme;
        if ((!this.isOtherNoDownload || PrivacyPermissionService.LIZIZ.isVisibleAndPermissionDecoupled() || ((aweme = this.mAweme) != null && aweme.isDownloadIgnoreVisibility())) && !PrivacyPermissionService.LIZIZ.isDownloadSettingDisabled()) {
            return false;
        }
        return true;
    }

    private final void setDownloadItemDescription() {
        String str;
        if (((DmtSettingSwitch) _$_findCachedViewById(R.id.zor)).isChecked()) {
            str = "已开启";
        } else {
            str = "已关闭";
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.gen);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("允许下载，");
        sb.append(str);
        sb.append("，开关");
        view_$_findCachedViewById.setContentDescription(StringBuilderCache.release(sb));
    }

    private final void toggleRewardSetting() {
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            showToast(R.string.__res_0x7f116bd8);
        } else {
            ((DmtSettingSwitch) _$_findCachedViewById(R.id.zq6)).setChecked(!this.isRewardloadOpen);
            changeRewardRequest();
        }
    }

    public final void doDownloadSetting() {
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            showToast(R.string.__res_0x7f116bd8);
            return;
        }
        this.isDownloadOpen = !this.isDownloadOpen;
        ((DmtSettingSwitch) _$_findCachedViewById(R.id.zor)).setChecked(this.isDownloadOpen);
        C2255521D9v.LJ(getMEnterType(), this.mSelectedDuetPermission, "高级弹窗消失", this.isDownloadOpen);
        changeDownloadRequest();
        setDownloadItemDescription();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Window window;
        super.onStop();
        if (!this.mCallDismiss) {
            try {
                Dialog dialog = getDialog();
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    window.setWindowAnimations(0);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri.due4", "osto", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
    }

    private final void changeDownloadRequest() {
        String str;
        int i;
        boolean z = this.isDownloadOpen;
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            boolean z2 = false;
            if (z) {
                i = 0;
            } else {
                i = 3;
            }
            IDuetAndDownloadPermissionApi iDuetAndDownloadPermissionApi = C1395530mJI.LIZ;
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            if (PrivacyPermissionService.LIZIZ.isVisibleAndPermissionDecoupled() || aweme.isDownloadIgnoreVisibility()) {
                z2 = true;
            }
            C1395530mJI.LIZ.changeDownloadPermission(aid, i, z2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS25S1201000_40(this, aweme, i, str, 6), 10), new AConsumerS105S0100000_18((Function1) new ALambdaS144S0101000_48(this, i, 4), 10));
        }
    }

    private final void changeRewardRequest() {
        String aid;
        String str;
        boolean z = this.isRewardloadOpen;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (!this.isRewardloadOpen) {
            str = "on";
        } else {
            str = "off";
        }
        eventMapBuilderNewBuilder.appendParam("to_status", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("allow_zanshang", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog", "com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog", "changeRewardRequest", "()V", "0");
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        Integer numValueOf = Integer.valueOf(z ? 1 : 0);
        commentServiceLLLL.LLLFZ(new ALambdaS932S0100000_48(this, 306), getMAwemeId(), numValueOf);
    }

    private final boolean forbidDuet() {
        Aweme aweme;
        Aweme aweme2;
        if (this.isGovUser) {
            showToast(R.string.__res_0x7f116bf9);
            return true;
        }
        if (!this.isPrivateUser || PrivacyPermissionService.LIZIZ.isVisibleAndPermissionDecoupled() || ((aweme2 = this.mAweme) != null && aweme2.isDuetIgnoreVisibility())) {
            if ((!this.isPrivacyOrFriendVisibleAweme || PrivacyPermissionService.LIZIZ.isVisibleAndPermissionDecoupled() || ((aweme = this.mAweme) != null && aweme.isDuetIgnoreVisibility())) && !PrivacyPermissionService.LIZIZ.isDuetSettingDisabled()) {
                if (!getMIsPaidToWatch() && !C2272281Dq3.LIZIZ.LIZJ(this.mAweme)) {
                    return false;
                }
                showToast(R.string.__res_0x7f116c0e);
                return true;
            }
            showToast(R.string.__res_0x7f116c1c);
            return true;
        }
        showToast(R.string.__res_0x7f116c21);
        return true;
    }

    private final void handleDuetAndShare() {
        if (forbidDuet()) {
            return;
        }
        AsyncService.Companion companion = AsyncService.Companion;
        List<C0TFA> listLIZIZ = ((IExternalService) companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getPrivacySettingUtilProxy().LIZIZ(this.mSelectedDuetPermission);
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            IPublishPrivacyPermissionBizService iPublishPrivacyPermissionBizServicePublishPrivacyPermissionService = ((IExternalService) companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService();
            CharSequence textLeft = ((CommonItemView) _$_findCachedViewById(R.id.fx5)).getTextLeft();
            Intrinsics.checkNotNull(textLeft, "null cannot be cast to non-null type kotlin.String");
            iPublishPrivacyPermissionBizServicePublishPrivacyPermissionService.showShareToDailyPermissionDialog(fragmentManager, (String) textLeft, listLIZIZ, new ALambdaS932S0100000_48(this, 308));
        }
    }

    private final void handleDuetItemClick() {
        if (forbidDuet()) {
            return;
        }
        AsyncService.Companion companion = AsyncService.Companion;
        List<C0TFA> listLIZIZ = ((IExternalService) companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getPrivacySettingUtilProxy().LIZIZ(this.mSelectedDuetPermission);
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            ((IExternalService) companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().showShareToDailyPermissionDialog(fragmentManager, getString(R.string.__res_0x7f116c04), listLIZIZ, new ALambdaS932S0100000_48(this, 309));
        }
    }

    private final void handleShareToDailyItemClick() {
        if (forbidShareToDaily()) {
            return;
        }
        AsyncService.Companion companion = AsyncService.Companion;
        List<C0TFA> listLIZIZ = ((IExternalService) companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getPrivacySettingUtilProxy().LIZIZ(this.mSelectedShareToDailyPermission);
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            IPublishPrivacyPermissionBizService iPublishPrivacyPermissionBizServicePublishPrivacyPermissionService = ((IExternalService) companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getString(R.string.__res_0x7f116c05));
            sb.append(getString(R.string.__res_0x7f116c06));
            iPublishPrivacyPermissionBizServicePublishPrivacyPermissionService.showShareToDailyPermissionDialog(fragmentManager, StringBuilderCache.release(sb), listLIZIZ, new ALambdaS932S0100000_48(this, 310));
        }
    }

    private final void handleXGPermissionItemClick() {
        boolean z;
        Integer mPermission;
        AsyncService.Companion companion = AsyncService.Companion;
        C0TDA privacySettingUtilProxy = ((IExternalService) companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getPrivacySettingUtilProxy();
        int i = this.mXGPermission;
        if (((Boolean) XgPrivacyChangeWhenDyNonPublicSettings.LIZ.getValue()).booleanValue() && !PrivacyPermissionService.LIZIZ.LJIJJLI(getMPermission()) && ((mPermission = getMPermission()) == null || mPermission.intValue() != -1)) {
            z = true;
        } else {
            z = false;
        }
        List<C0TFA> listLIZ = privacySettingUtilProxy.LIZ(i, z);
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            ((IExternalService) companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().showShareToDailyPermissionDialog(fragmentManager, getString(R.string.__res_0x7f116c81), listLIZ, new ALambdaS932S0100000_48(this, 311));
        }
    }

    private final void initAllowVisualSpeech() {
        VideoControl videoControl;
        Aweme aweme = this.mAweme;
        if (aweme != null && (videoControl = aweme.getVideoControl()) != null) {
            VisualSpeechRepository visualSpeechRepository = VisualSpeechRepository.LIZ;
            if (!VisualSpeechConfig.LIZIZ()) {
                return;
            }
            ((DmtSettingSwitch) _$_findCachedViewById(R.id.zm__res_0x7f0aa72f)).setEnableTouch(false);
            int i = videoControl.allowTranscribe;
            if (i != 1) {
                if (i == 2) {
                    _$_findCachedViewById(R.id.ako).setVisibility(0);
                    ((DmtSettingSwitch) _$_findCachedViewById(R.id.zm__res_0x7f0aa72f)).setChecked(false);
                    return;
                }
                return;
            }
            _$_findCachedViewById(R.id.ako).setVisibility(0);
            ((DmtSettingSwitch) _$_findCachedViewById(R.id.zm__res_0x7f0aa72f)).setChecked(true);
        }
    }

    private final void initDanmakuPermission() {
        if (C21629519e6.LJJLIIIJLLLLLLLZ(this.mAweme)) {
            _$_findCachedViewById(R.id.fni).setVisibility(8);
            return;
        }
        if (PhotosService.LIZIZ.LJJJ().isSlides(this.mAweme)) {
            _$_findCachedViewById(R.id.fni).setVisibility(8);
            return;
        }
        IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
        Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
        getMEnterFromString();
        if (!iDanmakuServiceLIZ.v0(this.mAweme)) {
            _$_findCachedViewById(R.id.fni).setVisibility(8);
            return;
        }
        int i = this.mSelectedDanmakuPermission;
        _$_findCachedViewById(R.id.fni).setVisibility(0);
        CommonItemView commonItemView = (CommonItemView) _$_findCachedViewById(R.id.fnh);
        commonItemView.getTvwLeft().setTextSize(15.0f);
        commonItemView.setRightText(getDanPermissionText(i, this.isDanmakuPermissionFakeDisable));
        commonItemView.getTvwRight().setTextSize(14.0f);
    }

    private final void initDetachDuetItemView() {
        String string;
        Aweme aweme;
        int i = this.mSelectedDuetPermission;
        if (i != 0) {
            if (i != 3) {
                string = getString(R.string.__res_0x7f116c7b);
            } else {
                string = getString(R.string.__res_0x7f116c08);
            }
        } else {
            string = getString(R.string.__res_0x7f116c09);
        }
        Intrinsics.checkNotNull(string);
        boolean z = this.isGovUser;
        if ((shouldDisabledByPrivacyStrategy() && ((aweme = this.mAweme) == null || !aweme.isDuetIgnoreVisibility())) || z) {
            _$_findCachedViewById(R.id.fx4).setAlpha(0.5f);
            string = getString(R.string.__res_0x7f116c7b);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        ((CommonItemView) _$_findCachedViewById(R.id.fx4)).setRightText(string);
    }

    private final void initItemAlphaState() {
        if (getMIsPaidToWatch() || C2272281Dq3.LIZIZ.LIZJ(this.mAweme)) {
            _$_findCachedViewById(R.id.fx5).setVisibility(8);
            _$_findCachedViewById(R.id.fx4).setVisibility(8);
            _$_findCachedViewById(R.id.fx6).setVisibility(8);
            _$_findCachedViewById(R.id._5a2_res_0x7f0acb23).setVisibility(8);
            _$_findCachedViewById(R.id.zq5).setVisibility(8);
            _$_findCachedViewById(R.id.vva).setVisibility(8);
            _$_findCachedViewById(R.id.gen).setVisibility(8);
        }
    }

    private final void initShareToDailyItemView() {
        String string;
        boolean z;
        Aweme aweme;
        int i = this.mSelectedShareToDailyPermission;
        if (i != 0) {
            if (i != 3) {
                string = getString(R.string.__res_0x7f116c7b);
            } else {
                string = getString(R.string.__res_0x7f116c08);
            }
        } else {
            string = getString(R.string.__res_0x7f116c09);
        }
        Intrinsics.checkNotNull(string);
        if (this.isGovUser && !this.mGovUserInWhiteList) {
            z = true;
        } else {
            z = false;
        }
        if ((shouldDisabledByPrivacyStrategy() && ((aweme = this.mAweme) == null || !aweme.isShareIgnoreVisibility())) || z) {
            _$_findCachedViewById(R.id.fx6).setAlpha(0.5f);
            string = getString(R.string.__res_0x7f116c7b);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        CommonItemView commonItemView = (CommonItemView) _$_findCachedViewById(R.id.fx6);
        commonItemView.setRightText(string);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getString(R.string.__res_0x7f116c05));
        sb.append(this.shareToDailyText);
        commonItemView.setLeftText(StringBuilderCache.release(sb));
    }

    private final void toggleDownloadSetting() {
        Context context = getContext();
        if (context != null && getFragmentManager() != null && !this.isDownloadOpen) {
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            if (privacyPermissionService.isVisibleAndPermissionDecoupled()) {
                C748020TFt c748020TFt = C748020TFt.LIZ;
                Aweme aweme = this.mAweme;
                c748020TFt.getClass();
                if (C748020TFt.LJIILLIIL(aweme) && !privacyPermissionService.hasShowPrivateDownloadGuide()) {
                    PrivacyPermissionService privacyPermissionService2 = PrivacyPermissionService.LIZIZ;
                    privacyPermissionService2.showPermissionAlertDialog(getFragmentManager(), privacyPermissionService2.getPermissionAlertDialogParam(context, AdvanceSettingType.DOWNLOAD), new ALambdaS902S0100000_18(this, 71));
                    privacyPermissionService2.setShowPrivateDownloadGuide(true);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_method", "published");
                    eventMapBuilderNewBuilder.appendParam("enter_from", "others");
                    C0TFW.LIZ(eventMapBuilderNewBuilder, this.mAweme);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("allow_download_notify_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog", "com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog", "toggleDownloadSetting", "()V", "0");
                    return;
                }
            }
        }
        doDownloadSetting();
    }

    private final boolean forbidShareToDaily() {
        Aweme aweme;
        Aweme aweme2;
        if (this.isGovUser && !this.mGovUserInWhiteList) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getString(R.string.__res_0x7f116bfa));
            sb.append(this.shareToDailyText);
            showStrToast(StringBuilderCache.release(sb));
            return true;
        }
        if (!this.isPrivateUser || PrivacyPermissionService.LIZIZ.isVisibleAndPermissionDecoupled() || ((aweme2 = this.mAweme) != null && aweme2.isShareIgnoreVisibility())) {
            if (!this.isPrivacyOrFriendVisibleAweme || PrivacyPermissionService.LIZIZ.isVisibleAndPermissionDecoupled() || ((aweme = this.mAweme) != null && aweme.isShareIgnoreVisibility())) {
                if (!getMIsPaidToWatch() && !C2272281Dq3.LIZIZ.LIZJ(this.mAweme)) {
                    return false;
                }
                showToast(R.string.__res_0x7f116c0e);
                return true;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(getString(R.string.__res_0x7f116c1d));
            sb2.append(this.shareToDailyText);
            showStrToast(StringBuilderCache.release(sb2));
            return true;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(getString(R.string.__res_0x7f116c22));
        sb3.append(this.shareToDailyText);
        showStrToast(StringBuilderCache.release(sb3));
        return true;
    }

    private final void initActions() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.u59), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.fx6), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.fx4), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.gen), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.v8m), this);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.ebi);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, this);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.fnh), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ako), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._5a2_res_0x7f0acb23), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ebs), this);
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null) {
            IDanmakuService iDanmakuServiceLIZ = DanmakuService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iDanmakuServiceLIZ, "getService(...)");
            iDanmakuServiceLIZ.p0(fragmentManager, this, new ALambdaS932S0100000_48(this, 312), new ALambdaS932S0100000_48(this, 313));
        }
        C2255521D9v.LJ(getMEnterType(), this.mInitDuetPermission, "高级弹窗初始化", this.isDownloadOpen);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void initCommentProtectedSettings() {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.profile.model.User r5 = X.C10W6.LIZJ()
            int r0 = r5.enableCommentProtectionModeSetting
            r3 = 0
            r1 = 0
            r6 = 1
            if (r0 != r6) goto La4
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.mAweme
            if (r0 == 0) goto La1
            java.lang.String r0 = r0.getAuthorUid()
        L13:
            boolean r0 = X.C10W6.LJJ(r0)
            if (r0 == 0) goto La4
        L19:
            r0 = 2131370159(0x7f0a20af, float:1.8360317E38)
            android.view.View r0 = r7._$_findCachedViewById(r0)
            if (r6 != 0) goto L24
            r1 = 8
        L24:
            r0.setVisibility(r1)
            r4 = 2131370160(0x7f0a20b0, float:1.8360319E38)
            android.view.View r1 = r7._$_findCachedViewById(r4)
            com.bytedance.ies.dmt.ui.common.views.CommonItemView r1 = (com.bytedance.ies.dmt.ui.common.views.CommonItemView) r1
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.CommentProtectionModeTitleSettings.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            r1.setLeftText(r0)
            X.07hW r0 = com.ss.android.ugc.aweme.comment.services.CommentService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.comment.services.CommentService r1 = com.ss.android.ugc.aweme.comment.CommentServiceImpl.LLLL()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.mAweme
            java.lang.String r2 = r1.LLJIJIL(r0)
            android.view.View r0 = r7._$_findCachedViewById(r4)
            com.bytedance.ies.dmt.ui.common.views.CommonItemView r0 = (com.bytedance.ies.dmt.ui.common.views.CommonItemView) r0
            r0.setRightText(r2)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "CommentProtection=> SettingPanel canShow: "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = "(user_setting: "
            r1.append(r0)
            int r0 = r5.enableCommentProtectionModeSetting
            r1.append(r0)
            java.lang.String r0 = ", isSelf: "
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.mAweme
            if (r0 == 0) goto L9f
            java.lang.String r0 = r0.getAuthorUid()
        L76:
            boolean r0 = X.C10W6.LJJ(r0)
            r1.append(r0)
            java.lang.String r0 = "), curMode="
            r1.append(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.mAweme
            if (r0 == 0) goto L8c
            int r0 = r0.commentProtectionMode
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        L8c:
            r1.append(r3)
            r0 = 45
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1053000dOp.LJI(r0)
            return
        L9f:
            r0 = r3
            goto L76
        La1:
            r0 = r3
            goto L13
        La4:
            r6 = 0
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog.initCommentProtectedSettings():void");
    }

    private final void initDownloadSwitch() {
        boolean z;
        Aweme aweme;
        InterfaceC497690JWy interfaceC497690JWyAccountService;
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (interfaceC497690JWyAccountService = orNull.accountService()) != null && interfaceC497690JWyAccountService.isOverSeaUser()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            _$_findCachedViewById(R.id.gen).setVisibility(8);
            return;
        }
        if (C21629519e6.LJJLIIIJLLLLLLLZ(this.mAweme)) {
            _$_findCachedViewById(R.id.gen).setVisibility(8);
            return;
        }
        if (C21629519e6.LJJIJL(this.mAweme)) {
            _$_findCachedViewById(R.id.gen).setVisibility(8);
            return;
        }
        if (isPhotosOrLivePlayBack()) {
            if (isImagesWithAdvancedSettings()) {
                _$_findCachedViewById(R.id.gen).setVisibility(0);
            } else {
                _$_findCachedViewById(R.id.gen).setVisibility(8);
                return;
            }
        }
        ((DmtSettingSwitch) _$_findCachedViewById(R.id.zor)).setEnableTouch(false);
        if ((!shouldDisabledByPrivacyStrategy() || ((aweme = this.mAweme) != null && aweme.isDownloadIgnoreVisibility())) && !PrivacyPermissionService.LIZIZ.isDownloadSettingDisabled()) {
            ((DmtSettingSwitch) _$_findCachedViewById(R.id.zor)).setChecked(this.isDownloadOpen);
            setDownloadItemDescription();
        } else {
            _$_findCachedViewById(R.id.gen).setAlpha(0.5f);
            ((DmtSettingSwitch) _$_findCachedViewById(R.id.zor)).setChecked(false);
        }
    }

    private final void initRelatedBarSwitch() {
        Aweme aweme;
        if (C21629519e6.LJJIJL(this.mAweme)) {
            _$_findCachedViewById(R.id.vva).setVisibility(8);
            return;
        }
        if (C21629519e6.LJJLIIIJLLLLLLLZ(this.mAweme)) {
            _$_findCachedViewById(R.id.vva).setVisibility(8);
            return;
        }
        if (Intrinsics.areEqual(getMEnterFromString(), "personal_homepage") && (aweme = this.mAweme) != null && aweme.getDisableRelationBar() >= 0) {
            boolean z = false;
            _$_findCachedViewById(R.id.vva).setVisibility(0);
            ((DmtSettingSwitch) _$_findCachedViewById(R.id.zq5)).setEnableTouch(false);
            DmtSettingSwitch dmtSettingSwitch = (DmtSettingSwitch) _$_findCachedViewById(R.id.zq5);
            Aweme aweme2 = this.mAweme;
            if (aweme2 != null && aweme2.getDisableRelationBar() == 1) {
                z = true;
            }
            dmtSettingSwitch.setChecked(!z);
            TextView textView = (TextView) _$_findCachedViewById(R.id.nfu);
            Lazy lazy = RelatedBarTextAb.LIZ;
            textView.setText((String) RelatedBarTextAb.LIZ.getValue());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.vva), this);
            return;
        }
        _$_findCachedViewById(R.id.vva).setVisibility(8);
    }

    private final void initXGPermissionSwitch() {
        int awemeType;
        Aweme aweme;
        AwemeStarAtlas starAtlasInfo;
        XiGuaBaseInfo xiGuaBaseInfo;
        Integer numValueOf = null;
        if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishVideoToolsService().isPublishVideoExperOpenAll()) {
            _$_findCachedViewById(R.id._5a3_res_0x7f0acb24).setVisibility(8);
            return;
        }
        if (!AccountProxyService.userService().getCurUser().canChangedXGPermission()) {
            _$_findCachedViewById(R.id._5a3_res_0x7f0acb24).setVisibility(8);
            return;
        }
        Aweme aweme2 = this.mAweme;
        if (aweme2 != null && aweme2.xiguaBaseInfo != null) {
            int[] iArr = (int[]) XgPrivacyAwemeWhiteSettings.LIZIZ.getValue();
            Aweme aweme3 = this.mAweme;
            if (aweme3 != null) {
                awemeType = aweme3.getAwemeType();
            } else {
                awemeType = -1;
            }
            if (!ArraysKt___ArraysKt.contains(iArr, awemeType)) {
                _$_findCachedViewById(R.id._5a3_res_0x7f0acb24).setVisibility(8);
                return;
            }
            Aweme aweme4 = this.mAweme;
            if (aweme4 != null && aweme4.isStory()) {
                _$_findCachedViewById(R.id._5a3_res_0x7f0acb24).setVisibility(8);
                return;
            }
            Aweme aweme5 = this.mAweme;
            if (aweme5 != null && !aweme5.isVideoHorizontal()) {
                _$_findCachedViewById(R.id._5a3_res_0x7f0acb24).setVisibility(8);
                return;
            }
            Map<Integer, Integer> sXgPermissionRequestReflectMap = PrivacyConstants.INSTANCE.getSXgPermissionRequestReflectMap();
            Aweme aweme6 = this.mAweme;
            if (aweme6 != null && (xiGuaBaseInfo = aweme6.xiguaBaseInfo) != null) {
                numValueOf = Integer.valueOf(xiGuaBaseInfo.status);
            }
            if (!sXgPermissionRequestReflectMap.containsKey(numValueOf)) {
                _$_findCachedViewById(R.id._5a3_res_0x7f0acb24).setVisibility(8);
                return;
            }
            if (!AccountProxyService.userService().getCurUser().isDxVisibleSetPermission() && (aweme = this.mAweme) != null && (starAtlasInfo = aweme.getStarAtlasInfo()) != null && starAtlasInfo.isDyStar()) {
                _$_findCachedViewById(R.id._5a3_res_0x7f0acb24).setVisibility(8);
                return;
            }
            _$_findCachedViewById(R.id._5a3_res_0x7f0acb24).setVisibility(0);
            CommonItemView commonItemView = (CommonItemView) _$_findCachedViewById(R.id._5a2_res_0x7f0acb23);
            commonItemView.getTvwLeft().setTextSize(15.0f);
            commonItemView.setRightText(getXGPermissionText(this.mXGPermission));
            commonItemView.getTvwRight().setTextSize(14.0f);
            return;
        }
        _$_findCachedViewById(R.id._5a3_res_0x7f0acb24).setVisibility(8);
    }

    private final void toggleRelatedSwitch() {
        String str;
        Aweme aweme = this.mAweme;
        if (aweme != null && !this.isRelatedSwiching) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Aweme aweme2 = this.mAweme;
            if (aweme2 != null && aweme2.getDisableRelationBar() == 0) {
                str = "on";
            } else {
                str = "off";
            }
            eventMapBuilderNewBuilder.appendParam("unbind_status", str);
            eventMapBuilderNewBuilder.appendParam("enter_from", getMEnterFromString());
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("components_unbind_setting", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog", "com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog", "toggleRelatedSwitch", "()V", "0");
            changeRelatedSwitchLocal(aweme);
            this.isRelatedSwiching = true;
            RelatedSwitchApi.LIZ.getClass();
            Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(RelatedSwitchApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            ((RelatedSwitchApi) objCreate).setDisableRelated(aweme.getAid(), aweme.getDisableRelationBar()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS932S0100000_48(this, 315), 10), new AConsumerS105S0100000_18((Function1) new ALambdaS520S0200000_48(this, aweme, 89), 10));
        }
    }

    private final void initData() {
        boolean z;
        int i;
        int iIntValue;
        Boolean bool;
        boolean z2;
        boolean z3;
        Boolean bool2;
        boolean z4;
        boolean z5;
        if (this.mAweme == null && getMAwemeId() != null) {
            this.mAweme = ((C1340590ksg) AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getMainAwemeService()).LIZ(getMAwemeId());
        }
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            this.isPrivateUser = AccountProxyService.userService().getCurUser().isSecret();
            this.isGovUser = AccountProxyService.userService().getCurUser().isGovMediaVip();
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            if (!privacyPermissionService.LJIIJJI(aweme) && !privacyPermissionService.LIZ(aweme) && !privacyPermissionService.LJII(aweme) && !privacyPermissionService.LJJIJIL(aweme) && !privacyPermissionService.LJJIJIIJIL(aweme) && !privacyPermissionService.LJIJI(aweme)) {
                z = false;
            } else {
                z = true;
            }
            this.isPrivacyOrFriendVisibleAweme = z;
            int duetSetting = aweme.getDuetSetting();
            this.mInitDuetPermission = duetSetting;
            this.mSelectedDuetPermission = duetSetting;
            DanmakuControlStruct danmakuControlStruct = aweme.danmakuControl;
            if (danmakuControlStruct != null) {
                i = danmakuControlStruct.postPrivilegeLevel;
            } else {
                i = 0;
            }
            this.mInitDanmakuPermission = i;
            this.mSelectedDanmakuPermission = i;
            this.isDanmakuPermissionFakeDisable = false;
            Integer num = aweme.itemShare;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            this.mInitShareToDailyPermission = iIntValue;
            this.mSelectedShareToDailyPermission = iIntValue;
            XiGuaBaseInfo xiGuaBaseInfo = aweme.xiguaBaseInfo;
            if (xiGuaBaseInfo != null) {
                this.mXGPermission = xiGuaBaseInfo.status;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("modify page init data, duet=");
            sb.append(aweme.getDuetSetting());
            sb.append(", share=");
            sb.append(aweme.itemShare);
            CrashlyticsWrapper.log("duet_share", StringBuilderCache.release(sb));
            VideoControl videoControl = aweme.getVideoControl();
            if (videoControl != null) {
                if (videoControl.downloadSetting == 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                this.isDownloadOpen = z5;
            }
            AdmireAuth admireAuth = aweme.admireAuth;
            if (admireAuth != null) {
                if (admireAuth.admireButton == 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                this.isRewardloadOpen = z4;
            }
            this.isOtherNoDownload = this.isPrivacyOrFriendVisibleAweme;
            VideoControl videoControl2 = aweme.getVideoControl();
            if (videoControl2 != null && (bool2 = videoControl2.shareGrayed) != null && !bool2.booleanValue() && this.isGovUser) {
                this.mGovUserInWhiteList = true;
            }
            this.shareToDailyText = BrandService.INSTANCE.getString(R.string.__res_0x7f116c72);
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null) {
                this.shareToDailyText = orNull.abTestService().shareToDailyText();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("modify page2=>shareGrayed=");
            VideoControl videoControl3 = aweme.getVideoControl();
            if (videoControl3 != null) {
                bool = videoControl3.shareGrayed;
            } else {
                bool = null;
            }
            sb2.append(bool);
            sb2.append(" , isGovUser=");
            sb2.append(this.isGovUser);
            CrashlyticsWrapper.log("gov_share", StringBuilderCache.release(sb2));
            CommentPermissionInfo commentPermissionInfo = aweme.commentPermissionInfo;
            if (commentPermissionInfo != null) {
                z2 = commentPermissionInfo.itemDetailEntry;
            } else {
                z2 = false;
            }
            this.mIsShowCommentIntemDetailEntry = z2;
            CommentService.LIZ.getClass();
            if (CommentServiceImpl.LLLL().LJ(this.mAweme) && this.mIsShowCommentIntemDetailEntry) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.mShowCommentPermission = z3;
            C748020TFt.LIZ.getClass();
            if (C748020TFt.LJIILLIIL(aweme)) {
                if (!aweme.isDownloadIgnoreVisibility()) {
                    this.isDownloadOpen = false;
                }
                if (!aweme.isShareIgnoreVisibility()) {
                    this.mSelectedShareToDailyPermission = 1;
                }
                if (!aweme.isDuetIgnoreVisibility()) {
                    this.mSelectedDuetPermission = 1;
                }
            }
        }
    }

    private final void initDuetAndShare() {
        InterfaceC497690JWy interfaceC497690JWyAccountService;
        if (C21629519e6.LJJLIIIJLLLLLLLZ(this.mAweme)) {
            _$_findCachedViewById(R.id.pn4).setVisibility(8);
            _$_findCachedViewById(R.id.pn6).setVisibility(8);
        } else if (isPhotosOrLivePlayBack()) {
            if (isImagesWithAdvancedSettings()) {
                _$_findCachedViewById(R.id.pn6).setVisibility(8);
                _$_findCachedViewById(R.id.pn4).setVisibility(0);
                _$_findCachedViewById(R.id.fx4).setVisibility(8);
                if (C21629519e6.LJJIII(this.mAweme) && !SettingsManager.getInstance().getBooleanValue("show_shared_video_forward_settings", false)) {
                    _$_findCachedViewById(R.id.fx6).setVisibility(8);
                } else {
                    _$_findCachedViewById(R.id.fx6).setVisibility(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.fx6), this);
                    initShareToDailyItemView();
                }
            } else {
                _$_findCachedViewById(R.id.pn4).setVisibility(8);
                _$_findCachedViewById(R.id.pn6).setVisibility(8);
            }
        } else {
            _$_findCachedViewById(R.id.pn4).setVisibility(0);
            _$_findCachedViewById(R.id.pn6).setVisibility(8);
            initDetachDuetItemView();
            if (C21629519e6.LJJIII(this.mAweme) && !SettingsManager.getInstance().getBooleanValue("show_shared_video_forward_settings", false)) {
                _$_findCachedViewById(R.id.fx6).setVisibility(8);
            } else {
                initShareToDailyItemView();
            }
        }
        if (C21629519e6.LJJIJIIJI(this.mAweme)) {
            _$_findCachedViewById(R.id.pn4).setVisibility(0);
            _$_findCachedViewById(R.id.fx4).setVisibility(0);
            initDetachDuetItemView();
        }
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (interfaceC497690JWyAccountService = orNull.accountService()) != null && interfaceC497690JWyAccountService.isOverSeaUser()) {
            _$_findCachedViewById(R.id.pn6).setVisibility(8);
            _$_findCachedViewById(R.id.fx4).setVisibility(8);
        }
        if (C21629519e6.LJJIJL(this.mAweme)) {
            _$_findCachedViewById(R.id.pn4).setVisibility(8);
        }
    }

    public final void setRelatedSwiching(boolean z) {
        this.isRelatedSwiching = z;
    }

    private final void showStrToast(String str) {
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), str).show();
    }

    public final void doShareToDailySetting(int i) {
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            showToast(R.string.__res_0x7f116bd8);
            return;
        }
        int i2 = this.mSelectedShareToDailyPermission;
        this.mSelectedShareToDailyPermission = i;
        changeShareToDailyRequest(i, i2);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(R.style.__res_0x7f1204e0, true));
        initData();
    }

    public final void showToast(int i) {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        DmtToast.makeNeutralToast(appContextManager.getApplicationContext(), appContextManager.getApplicationContext().getResources().getString(i)).show();
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void changeRelatedSwitchLocal(Aweme aweme) {
        int i;
        boolean z = false;
        if (aweme.getDisableRelationBar() == 0) {
            i = 1;
        } else {
            i = 0;
        }
        aweme.setDisableRelationBar(i);
        DmtSettingSwitch dmtSettingSwitch = (DmtSettingSwitch) _$_findCachedViewById(R.id.zq5);
        if (aweme.getDisableRelationBar() != 1) {
            z = true;
        }
        dmtSettingSwitch.setChecked(z);
    }

    public final void doDuetSetting(int i) {
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            showToast(R.string.__res_0x7f116bd8);
            return;
        }
        int i2 = this.mSelectedDuetPermission;
        this.mSelectedDuetPermission = i;
        changeDuetRequest(i, i2);
        C2255521D9v.LJ(getMEnterType(), this.mSelectedDuetPermission, "高级弹窗消失", this.isDownloadOpen);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        View viewFindViewById;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.v9__res_0x7f0a9185)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 3446));
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.1DA3
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    return false;
                }
            });
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        PopupWindow.OnDismissListener onDismissListener;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        try {
            super.onDismiss(dialog);
            this.mCallDismiss = true;
            if (this.closeBeforeDialog && (onDismissListener = this.onClickCancelListener) != null) {
                onDismissListener.onDismiss();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri.due4", "odis", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
    }

    public final void setPeekHeight(int i) {
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.LayoutParams layoutParams2;
        BottomSheetBehavior bottomSheetBehavior;
        View view;
        View view2 = getView();
        CoordinatorLayout.Behavior behavior = null;
        if (view2 != null) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
            if (layoutParams2 != null) {
                behavior = layoutParams2.getBehavior();
            }
        } else {
            layoutParams2 = null;
        }
        if ((behavior instanceof BottomSheetBehavior) && (bottomSheetBehavior = (BottomSheetBehavior) behavior) != null) {
            bottomSheetBehavior.setPeekHeight(i);
        }
        if (layoutParams2 != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = i;
        }
    }

    private final String getXGPermissionText(int i) throws Resources.NotFoundException {
        if (i != 102) {
            if (i != 140) {
                if (i != 145) {
                    return "";
                }
                String string = AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f11b8e4);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            String string2 = AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f11b8e7);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        String string3 = AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f11b8e6);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    private final int permissionToServerParams(Integer num) {
        if (num != null) {
            if (num.intValue() == 0) {
                return 1;
            }
            int i = 2;
            if (num != null) {
                if (num.intValue() != 1) {
                    if (num != null) {
                        if (num.intValue() == 2) {
                            return 3;
                        }
                        if (num.intValue() == 3) {
                            return 1;
                        }
                        i = 4;
                        if (num.intValue() != 4) {
                            i = 5;
                            if (num.intValue() != 5) {
                                i = 163;
                                if (num.intValue() != 163) {
                                    if (num.intValue() == 164) {
                                        return 164;
                                    }
                                    return -1;
                                }
                            }
                        }
                    } else {
                        return -1;
                    }
                }
                return i;
            }
            return -1;
        }
        return -1;
    }

    public final String getCommentPermissionText(int i) throws Resources.NotFoundException {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return "";
                    }
                    String string = AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f116c7b);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    return string;
                }
                String string2 = AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f116c08);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            }
            String string3 = AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f116c07);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        String string4 = AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f116c09);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return string4;
    }

    public final void sendChangeXGPermissionRequest(int i) {
        int iIntValue;
        PrivacyConstants privacyConstants = PrivacyConstants.INSTANCE;
        if (!privacyConstants.getSXgPermissionRequestReflectMap().containsKey(Integer.valueOf(i))) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            showToast(R.string.__res_0x7f116bd8);
            return;
        }
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            IDuetAndDownloadPermissionApi iDuetAndDownloadPermissionApi = C1395530mJI.LIZ;
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            int iPermissionToServerParams = permissionToServerParams(getMPermission());
            Integer num = privacyConstants.getSXgPermissionRequestReflectMap().get(Integer.valueOf(i));
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            C1395530mJI.LIZ.changeXGPermission(aid, iPermissionToServerParams, iIntValue, 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS92S0201000_48(aweme, this, i, 5), 10), new AConsumerS105S0100000_18((Function1) new ALambdaS92S0201000_48(this, aweme, i, 6), 10));
        }
    }

    public void com_ss_android_ugc_aweme_privacy_DuetAndDownloadPermissionDialog__onClick$___twin___(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (NoDoubleClickUtils.LIZ(v, 500L)) {
            return;
        }
        int id = v.getId();
        if (id == R.id.u59) {
            dismissAllowingStateLoss();
        } else if (id == R.id.gen) {
            if (isCantSetDownloadForPrivateUser()) {
                showToast(R.string.__res_0x7f116c20);
                return;
            }
            if (isCantSetDownloadForOther()) {
                showToast(R.string.__res_0x7f116c0d);
                return;
            } else if (!getMIsPaidToWatch() && !C2272281Dq3.LIZIZ.LIZJ(this.mAweme)) {
                toggleDownloadSetting();
            } else {
                showToast(R.string.__res_0x7f116c0e);
                return;
            }
        } else if (id == R.id.vva) {
            if (!getMIsPaidToWatch() && !C2272281Dq3.LIZIZ.LIZJ(this.mAweme)) {
                toggleRelatedSwitch();
            } else {
                showToast(R.string.__res_0x7f116c0e);
                return;
            }
        } else if (id == R.id.v8m) {
            toggleRewardSetting();
        } else if (id == R.id.ebi) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", getMEnterFromString());
            eventMapBuilderNewBuilder.appendParam("group_id", getMAwemeId());
            eventMapBuilderNewBuilder.appendParam("enter_method", "privacy_setting");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_comment_privacy", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog", "com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog", "com_ss_android_ugc_aweme_privacy_DuetAndDownloadPermissionDialog__onClick$___twin___", "(Landroid/view/View;)V", "0");
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            String mAwemeId = getMAwemeId();
            Context context = getContext();
            if (context == null) {
                return;
            } else {
                commentServiceLLLL.LLF(new CommentPermissionParam(mAwemeId, context, new Pair(getMEnterFromString(), "privacy_setting"), null, 0, this.mAweme, new ALambdaS932S0100000_48(this, 314), 24));
            }
        } else if (id == R.id.ebs) {
            handleCommentProtectSettingItemClick();
        }
        if (Intrinsics.areEqual(v, _$_findCachedViewById(R.id.fx5))) {
            handleDuetAndShare();
            return;
        }
        if (Intrinsics.areEqual(v, _$_findCachedViewById(R.id.fx4))) {
            handleDuetItemClick();
            return;
        }
        if (Intrinsics.areEqual(v, _$_findCachedViewById(R.id.fx6))) {
            handleShareToDailyItemClick();
            return;
        }
        if (Intrinsics.areEqual(v, _$_findCachedViewById(R.id.fnh))) {
            handleDanmakuItemClick();
        } else if (Intrinsics.areEqual(v, _$_findCachedViewById(R.id.ako))) {
            handleAllowVSItemClick();
        } else {
            if (!Intrinsics.areEqual(v, _$_findCachedViewById(R.id._5a2_res_0x7f0acb23))) {
                return;
            }
            handleXGPermissionItemClick();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViews();
        initActions();
    }

    public static void com_ss_android_ugc_aweme_privacy_DuetAndDownloadPermissionDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(DuetAndDownloadPermissionDialog duetAndDownloadPermissionDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_privacy_DuetAndDownloadPermissionDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(duetAndDownloadPermissionDialog, view);
        } else {
            OperateMonitor.onClick(view, duetAndDownloadPermissionDialog.getClass().getName());
            com_ss_android_ugc_aweme_privacy_DuetAndDownloadPermissionDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(duetAndDownloadPermissionDialog, view);
        }
    }

    private final void changeDuetRequest(int i, int i2) {
        boolean z;
        String enterType = getEnterType(getMEnterType());
        String duetStatus = getDuetStatus(i2);
        String duetStatus2 = getDuetStatus(i);
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            IDuetAndDownloadPermissionApi iDuetAndDownloadPermissionApi = C1395530mJI.LIZ;
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            if (!PrivacyPermissionService.LIZIZ.isVisibleAndPermissionDecoupled() && !aweme.isDuetIgnoreVisibility()) {
                z = false;
            } else {
                z = true;
            }
            C1395530mJI.LIZ.changeDuetPermission(aid, i, z).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS1S3201000_48(aweme, i, duetStatus2, duetStatus, enterType, this, 1), 10), new AConsumerS105S0100000_18((Function1) new ALambdaS144S0101000_48(this, i, 5), 10));
        }
    }

    private final void changeShareToDailyRequest(int i, int i2) {
        boolean z;
        String enterType = getEnterType(getMEnterType());
        String shareStatus = getShareStatus(i2);
        String shareStatus2 = getShareStatus(i);
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            IDuetAndDownloadPermissionApi iDuetAndDownloadPermissionApi = C1395530mJI.LIZ;
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            if (!PrivacyPermissionService.LIZIZ.isVisibleAndPermissionDecoupled() && !aweme.isShareIgnoreVisibility()) {
                z = false;
            } else {
                z = true;
            }
            C1395530mJI.LIZ.changeShareToDailyPermission(aid, i, z).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS1S3201000_48(aweme, i, shareStatus2, shareStatus, enterType, this, 2), 10), new AConsumerS105S0100000_18((Function1) new ALambdaS932S0100000_48(this, 307), 10));
        }
    }

    public static void com_ss_android_ugc_aweme_privacy_DuetAndDownloadPermissionDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(DuetAndDownloadPermissionDialog duetAndDownloadPermissionDialog, View view) {
        String simpleName;
        duetAndDownloadPermissionDialog.com_ss_android_ugc_aweme_privacy_DuetAndDownloadPermissionDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(duetAndDownloadPermissionDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri.due4", "com_ss_android_ugc_aweme_privacy_DuetAndDownloadPermissionDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void changeDownloadRequestError(Throwable th, int i) {
        Exception exc;
        Exception exc2;
        showToast(R.string.__res_0x7f116bd8);
        this.isDownloadOpen = !this.isDownloadOpen;
        ((DmtSettingSwitch) _$_findCachedViewById(R.id.zor)).setChecked(this.isDownloadOpen);
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        boolean z = th instanceof Exception;
        Exception exc3 = null;
        if (z) {
            exc = (Exception) th;
        } else {
            exc = null;
        }
        int iLJJIIZI = privacyPermissionService.LJJIIZI(exc);
        if (z) {
            exc2 = (Exception) th;
        } else {
            exc2 = null;
        }
        String strLJJIJ = privacyPermissionService.LJJIJ(exc2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (z) {
            exc3 = (Exception) th;
        }
        linkedHashMap.put("log_id", privacyPermissionService.LJJI(exc3));
        C821320W3r c821320W3r = new C821320W3r("awe_privacy_published_permission_change_result", 0, "download");
        c821320W3r.LIZLLL = i;
        c821320W3r.LJ = iLJJIIZI;
        c821320W3r.LJFF = strLJJIJ;
        c821320W3r.LJI = linkedHashMap;
        privacyPermissionService.LJJIFFI(c821320W3r.LIZ());
    }

    public final String getDanPermissionText(int i, boolean z) throws Resources.NotFoundException {
        int iIntValue;
        Integer numValueOf = Integer.valueOf(i);
        numValueOf.intValue();
        if (z) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 3;
        }
        if (iIntValue != 0) {
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    if (iIntValue != 3) {
                        return "";
                    }
                    String string = AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f116c7b);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    return string;
                }
                String string2 = AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f116c08);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            }
            String string3 = AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f116c07);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        String string4 = AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f116c09);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return string4;
    }

    public final void toggleDuetSetting(int i, Function0<Unit> function0) {
        Aweme aweme;
        Context context = getContext();
        if (context != null && getFragmentManager() != null) {
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            if (privacyPermissionService.isVisibleAndPermissionDecoupled() && !privacyPermissionService.hasShowPrivateDuetGuide() && i != 1 && (aweme = this.mAweme) != null && aweme.getDuetSetting() == 1) {
                C748020TFt c748020TFt = C748020TFt.LIZ;
                Aweme aweme2 = this.mAweme;
                c748020TFt.getClass();
                if (C748020TFt.LJIILLIIL(aweme2)) {
                    PrivacyPermissionService privacyPermissionService2 = PrivacyPermissionService.LIZIZ;
                    privacyPermissionService2.showPermissionAlertDialog(getFragmentManager(), privacyPermissionService2.getPermissionAlertDialogParam(context, AdvanceSettingType.DUET), new ALambdaS69S0201000_18((Function0) function0, (Function0<Unit>) this, (DuetAndDownloadPermissionDialog) i, 2));
                    privacyPermissionService2.setShowPrivateDuetGuide(true);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_method", "published");
                    eventMapBuilderNewBuilder.appendParam("enter_from", "others");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("allow_duet_notify_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog", "com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog", "toggleDuetSetting", "(ILkotlin/jvm/functions/Function0;)V", "0");
                    return;
                }
            }
        }
        if (function0 != null) {
            function0.invoke();
        }
        doDuetSetting(i);
    }

    public final void toggleShareToDailySetting(int i, Function0<Unit> function0) {
        Aweme aweme;
        Integer num;
        Context context = getContext();
        if (context != null && getFragmentManager() != null) {
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            if (privacyPermissionService.isVisibleAndPermissionDecoupled() && !privacyPermissionService.hasShowPrivateShareGuide() && (aweme = this.mAweme) != null && (num = aweme.itemShare) != null && num.intValue() == 1 && i != 1) {
                C748020TFt c748020TFt = C748020TFt.LIZ;
                Aweme aweme2 = this.mAweme;
                c748020TFt.getClass();
                if (C748020TFt.LJIILLIIL(aweme2)) {
                    PrivacyPermissionService privacyPermissionService2 = PrivacyPermissionService.LIZIZ;
                    privacyPermissionService2.showPermissionAlertDialog(getFragmentManager(), privacyPermissionService2.getPermissionAlertDialogParam(context, AdvanceSettingType.DAILY), new ALambdaS69S0201000_18((Function0) function0, (Function0<Unit>) this, (DuetAndDownloadPermissionDialog) i, 3));
                    privacyPermissionService2.setShowPrivateShareGuide(true);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_method", "published");
                    eventMapBuilderNewBuilder.appendParam("enter_from", "others");
                    C0TFW.LIZ(eventMapBuilderNewBuilder, this.mAweme);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("allow_share_notify_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog", "com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog", "toggleShareToDailySetting", "(ILkotlin/jvm/functions/Function0;)V", "0");
                    return;
                }
            }
        }
        if (function0 != null) {
            function0.invoke();
        }
        doShareToDailySetting(i);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d102f, viewGroup, false);
    }

    public final void changeDownloadRequestFail(BaseResponse baseResponse, int i, Map<String, String> map) {
        showToast(R.string.__res_0x7f116bd8);
        this.isDownloadOpen = !this.isDownloadOpen;
        ((DmtSettingSwitch) _$_findCachedViewById(R.id.zor)).setChecked(this.isDownloadOpen);
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        C821320W3r c821320W3r = new C821320W3r("awe_privacy_published_permission_change_result", 0, "download");
        c821320W3r.LIZLLL = i;
        c821320W3r.LJ = baseResponse.error_code;
        c821320W3r.LJI = map;
        privacyPermissionService.LJJIFFI(c821320W3r.LIZ());
    }

    public final void changeDownloadRequestSuccess(Aweme aweme, int i, String str, Map<String, String> map) {
        String enterType = getEnterType(getMEnterType());
        VideoControl videoControl = aweme.getVideoControl();
        if (videoControl != null) {
            videoControl.downloadSetting = i;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", "published");
        eventMapBuilderNewBuilder.appendParam("enter_from", "others");
        eventMapBuilderNewBuilder.appendParam("aweme_type", aweme.getAwemeType());
        eventMapBuilderNewBuilder.appendParam("to_status", str);
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("type", enterType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("allow_download", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog", "com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog", "changeDownloadRequestSuccess", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;ILjava/lang/String;Ljava/util/Map;)V", "0");
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (privacyPermissionService.isVisibleAndPermissionDecoupled()) {
            aweme.setDownloadIgnoreVisibility(true);
        }
        C821320W3r c821320W3r = new C821320W3r("awe_privacy_published_permission_change_result", 1, "download");
        c821320W3r.LIZLLL = i;
        c821320W3r.LJI = map;
        privacyPermissionService.LJJIFFI(c821320W3r.LIZ());
    }

    public final void reportXGPermissionEvent(Aweme aweme, boolean z, Integer num, Integer num2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("item_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("author_id", AccountProxyService.userService().getCurUser().getUid());
        int i = 1;
        eventMapBuilderNewBuilder.appendParam("is_reedit", 1);
        eventMapBuilderNewBuilder.appendParam("aweme_type", aweme.getAwemeType());
        eventMapBuilderNewBuilder.appendParam("status", z ? 1 : 0);
        AwemeStarAtlas starAtlasInfo = aweme.getStarAtlasInfo();
        if (starAtlasInfo == null || !starAtlasInfo.isDyStar()) {
            XiGuaBaseInfo xiGuaBaseInfo = aweme.xiguaBaseInfo;
            if (xiGuaBaseInfo != null && xiGuaBaseInfo.starAltarType == 1) {
                i = 2;
            } else {
                i = 0;
            }
        }
        eventMapBuilderNewBuilder.appendParam("star_type", i);
        eventMapBuilderNewBuilder.appendParam("douyin_visibility", PrivacyPermissionService.LIZIZ.LJJJLZIJ(num));
        String str = PrivacyConstants.INSTANCE.getSXgPermissionMobReflectMap().get(num2);
        if (str == null) {
            str = "public";
        }
        eventMapBuilderNewBuilder.appendParam("xigua_visibility", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("douxi_visibility_type", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog", "com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog", "reportXGPermissionEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZLjava/lang/Integer;Ljava/lang/Integer;)V", "0");
    }
}
