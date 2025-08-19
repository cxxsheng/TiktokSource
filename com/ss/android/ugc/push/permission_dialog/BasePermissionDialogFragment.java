package com.ss.android.ugc.push.permission_dialog;

import X.C0HAY;
import X.C0HDD;
import X.C0HZA;
import X.C0I1O;
import X.C1273204rn;
import X.C15E7;
import X.C15GE;
import X.C15GI;
import X.C15GR;
import X.C20526815Dr;
import X.C20533915Gk;
import X.C2256591DDy;
import X.C447300HZd;
import X.C460020Hu9;
import X.InterfaceC2256481DDn;
import android.app.Activity;
import android.app.Dialog;
import android.content.ComponentCallbacks2;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.android.service.manager.permission.boot.GoogleCustomSysAlertDialogStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.common.push.interfaze.RequestResultCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.push.PushImpl;
import com.bytedance.push.third.PushChannelHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.services.apm.api.EnsureManager;
import com.facebook.imagepipeline.listener.RequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.popview.pizza.PopViewClickType;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import com.ss.android.ugc.aweme.service.PizzaPopViewExtendService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.awemepushapi.FestivalRewardInfo;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushapi.settings.FoldPhoneOptExperiment;
import com.ss.android.ugc.awemepushapi.settings.PushGuidePopViewExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS316S0300000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public abstract class BasePermissionDialogFragment extends BottomSheetDialogFragment implements InterfaceC2256481DDn, SceneInterface {
    public static final C20533915Gk Companion = new Object() { // from class: X.15Gk
    };
    public final String TAG$1 = "BasePermissionDialogFragment";
    public HashMap<String, Object> dialogReportCommonData;
    public GoogleCustomSysAlertDialogStatus googleDialogStatus;
    public boolean hasReportShow;
    public View mAppDialogView;
    public SpannableString mCustomSysDialogTitle;
    public boolean mFinishImageDownload;
    public boolean mHasCreatedView;
    public boolean mHasShownCustomDialog;
    public boolean mIsCustomSysDialogFromPushSdk;
    public final RequestListener mRequestRequestListener;
    public int originImFrameLayoutVisibility;
    public final HashMap<String, String> popViewSceneMap;
    public IPushPermissionGuideData pushGuideParams;
    public C15GR pushPermissionDialogAttr;
    public IPushPermissionRequestCallback requestCallback;

    public boolean allowCustomSysDialog() {
        return false;
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    public abstract int[] getInvisibleViewIdArrayForCustomSysDialog();

    public abstract String getNotifyType();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/push/permission_dialog/BasePermissionDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BasePermissionDialogFragment";
    }

    public void onNegativeClick() {
    }

    public void onPositiveClick() {
    }

    @Override // androidx.fragment.app.DialogFragment
    public int show(FragmentTransaction transaction, String str) {
        Intrinsics.checkNotNullParameter(transaction, "transaction");
        return 0;
    }

    public final HashMap<String, Object> getDialogReportCommonData() {
        return this.dialogReportCommonData;
    }

    public final GoogleCustomSysAlertDialogStatus getGoogleDialogStatus() {
        return this.googleDialogStatus;
    }

    public final View getMAppDialogView() {
        return this.mAppDialogView;
    }

    public final SpannableString getMCustomSysDialogTitle() {
        return this.mCustomSysDialogTitle;
    }

    public final boolean getMFinishImageDownload() {
        return this.mFinishImageDownload;
    }

    public final boolean getMHasCreatedView() {
        return this.mHasCreatedView;
    }

    public final boolean getMIsCustomSysDialogFromPushSdk() {
        return this.mIsCustomSysDialogFromPushSdk;
    }

    public final RequestListener getMRequestRequestListener() {
        return this.mRequestRequestListener;
    }

    public final C15GR getPushPermissionDialogAttr() {
        return this.pushPermissionDialogAttr;
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    public void reportDialogShow() {
        reportDialogEvent("show");
    }

    public void reportPermissionOpen() {
        reportDialogEvent("open");
    }

    public String getImageUrl() {
        return getPushGuideParams().getImageUrl();
    }

    public final IPushPermissionGuideData getPushGuideParams() {
        IPushPermissionGuideData iPushPermissionGuideData = this.pushGuideParams;
        if (iPushPermissionGuideData != null) {
            return iPushPermissionGuideData;
        }
        Intrinsics.throwUninitializedPropertyAccessException("pushGuideParams");
        return null;
    }

    public void handlePermissionGranted() {
        if (!tryFinishIncentiveTask()) {
            showToast(R.string.__res_0x7f11726a);
        }
    }

    public void reportDialogClick() {
        reportDialogEvent("click");
        reportPopViewClick(PopViewClickType.ACCEPT);
    }

    public void reportPositiveBtnClick() {
        reportDialogClick();
        C15GE.LIZJ(getPushGuideParams());
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        try {
            super.dismissAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.BasePermissionDialogFragment", "disall1sta1los", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, this.TAG$1, "fragmentManager is null");
        }
    }

    public void reportDialogCancel() {
        showToast(R.string.__res_0x7f117268);
        reportDialogEvent("cancel");
        reportPopViewClose(PopViewCloseType.CLICK_OUTSIDE_CLOSE);
    }

    public final void tryOpenNotificationPermission() {
        C15GI.LJIIL(getPushGuideParams(), "modal_view", getNotifyType(), this.dialogReportCommonData, new IPushPermissionRequestCallback() { // from class: X.15Ge
            @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
            public final void onPermissionDenied() {
                this.LIZ.showToast(R.string.__res_0x7f117268);
                this.LIZ.dismissAllowingStateLoss();
            }

            @Override // com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback
            public final void onPermissionGranted() {
                this.LIZ.handlePermissionGranted();
                this.LIZ.dismissAllowingStateLoss();
            }
        });
        reportPopViewClick(PopViewClickType.ACCEPT);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        C0I1O.LIZIZ(getPushGuideParams().getEnterFrom());
        if (!this.hasReportShow) {
            View view = this.mAppDialogView;
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.15Gh
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.reportDialogShow();
                    }
                });
            } else {
                reportDialogShow();
            }
            this.hasReportShow = true;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Dialog dialog;
        View viewFindViewById;
        super.onStart();
        if (FoldPhoneOptExperiment.LIZ() && (dialog = getDialog()) != null && (viewFindViewById = dialog.findViewById(R.id.ehu)) != null) {
            BottomSheetBehavior.from(viewFindViewById).setState(3);
        }
    }

    public BasePermissionDialogFragment() {
        HashMap<String, String> map = new HashMap<>();
        map.put(PermissionScene.SCENE_AFTER_COMMENT.getScene(), "AfterCommentPushGuideRegistry");
        map.put(PermissionScene.SCENE_AFTER_PUBLISH.getScene(), "PushPermissionUseUgRegistry");
        map.put(PermissionScene.SCENE_ENTER_FRIEND_TAB.getScene(), "NoticePushGuideDialogRegistry");
        map.put(PermissionScene.SCENE_ENTER_MESSAGE_TAB.getScene(), "MessagePushGuideDialogRegistry");
        map.put(PermissionScene.SCENE_DAILY_FIRST_ENTER_MESSAGE_TAB.getScene(), "PushGuideCenterDialogRegistry");
        map.put(PermissionScene.SCENE_AFTER_SHARE_IM.getScene(), "AfterSharePushGuideRegistry");
        this.popViewSceneMap = map;
        this.mRequestRequestListener = new RequestListener() { // from class: X.15Gd
            @Override // com.facebook.imagepipeline.producers.ProducerListener
            public void onProducerEvent(String str, String str2, String str3) {
            }

            @Override // com.facebook.imagepipeline.producers.ProducerListener
            public final void onProducerFinishWithCancellation(String str, String str2, Map<String, String> map2) {
            }

            @Override // com.facebook.imagepipeline.producers.ProducerListener
            public final void onProducerFinishWithFailure(String str, String str2, Throwable th, Map<String, String> map2) {
            }

            @Override // com.facebook.imagepipeline.producers.ProducerListener
            public final void onProducerFinishWithSuccess(String str, String str2, Map<String, String> map2) {
            }

            @Override // com.facebook.imagepipeline.listener.RequestListener
            public final void onRequestCancellation(String str) {
            }

            @Override // com.facebook.imagepipeline.producers.ProducerListener
            public final void onUltimateProducerReached(String str, String str2, boolean z) {
            }

            @Override // com.facebook.imagepipeline.producers.ProducerListener
            public final boolean requiresExtraMap(String str) {
                return false;
            }

            @Override // com.facebook.imagepipeline.producers.ProducerListener
            public final void onProducerStart(String str, String str2) {
                String str3 = this.LIZ.TAG$1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[onProducerStart]onProducerStart,requestId:");
                sb.append(str);
                C0HZA.LJI(str3, StringBuilderCache.release(sb));
            }

            @Override // com.facebook.imagepipeline.listener.RequestListener
            public final void onRequestSuccess(ImageRequest imageRequest, String str, boolean z) {
                Uri sourceUri;
                String str2 = this.LIZ.TAG$1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[onRequestSuccess]requestId:");
                sb.append(str);
                sb.append(' ');
                if (imageRequest != null) {
                    sourceUri = imageRequest.getSourceUri();
                } else {
                    sourceUri = null;
                }
                sb.append(sourceUri);
                C0HZA.LJI(str2, StringBuilderCache.release(sb));
                this.LIZ.setMFinishImageDownload(true);
                if (this.LIZ.getMIsCustomSysDialogFromPushSdk() && this.LIZ.getMHasCreatedView()) {
                    this.LIZ.requestNotificationPermissionBySysAlertInternal();
                }
            }

            @Override // com.facebook.imagepipeline.listener.RequestListener
            public final void onRequestStart(ImageRequest imageRequest, Object obj, String str, boolean z) {
                String str2 = this.LIZ.TAG$1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[onRequestStart]requestId:");
                sb.append(str);
                C0HZA.LJI(str2, StringBuilderCache.release(sb));
            }

            @Override // com.facebook.imagepipeline.listener.RequestListener
            public final void onRequestFailure(ImageRequest imageRequest, String str, Throwable th, boolean z) {
                String str2 = this.LIZ.TAG$1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[onRequestFailure]requestId:");
                sb.append(str);
                C0HZA.LJI(str2, StringBuilderCache.release(sb));
                this.LIZ.setMFinishImageDownload(true);
                if (this.LIZ.getMIsCustomSysDialogFromPushSdk() && this.LIZ.getMHasCreatedView()) {
                    this.LIZ.requestNotificationPermissionBySysAlertInternal();
                }
            }
        };
        this.originImFrameLayoutVisibility = 8;
    }

    private final void initCustomSysDialogFromPushSdk() {
        if (getPushGuideParams().LJJIIZ() == 2) {
            if (allowCustomSysDialog()) {
                if (getPushGuideParams().LJJIIZ() == 2) {
                    this.mIsCustomSysDialogFromPushSdk = C447300HZd.LIZ.LIZ(getContext());
                }
                String str = this.TAG$1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[initCustomSysDialogFromPushSdk]mIsCustomSysDialogFromPushSdk:");
                sb.append(this.mIsCustomSysDialogFromPushSdk);
                C0HZA.LJI(str, StringBuilderCache.release(sb));
                return;
            }
            C0HZA.LJI(this.TAG$1, "[initCustomSysDialogFromPushSdk]allowCustomSysDialogFromHostApp is false");
        } else {
            C0HZA.LJI(this.TAG$1, "[initCustomSysDialogFromPushSdk]allowCustomSysDialogFromTargetLandingType is false");
        }
        this.mIsCustomSysDialogFromPushSdk = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int i;
        IMiddlewareLiveService iMiddlewareLiveService;
        super.onDestroy();
        boolean zLIZJ = C0HDD.LIZJ(getContext());
        if (zLIZJ) {
            IPushPermissionRequestCallback iPushPermissionRequestCallback = this.requestCallback;
            if (iPushPermissionRequestCallback != null) {
                iPushPermissionRequestCallback.onPermissionGranted();
            }
            i = 2;
        } else {
            IPushPermissionRequestCallback iPushPermissionRequestCallback2 = this.requestCallback;
            if (iPushPermissionRequestCallback2 != null) {
                iPushPermissionRequestCallback2.onPermissionDenied();
            }
            i = 3;
        }
        EventBusWrapper.post(new C20526815Dr(getPushGuideParams().LJJJIL(), i));
        if (CollectionsKt__CollectionsKt.arrayListOf("live_appointment", "live_start_notice").contains(getPushGuideParams().LJJJIL()) && (iMiddlewareLiveService = (IMiddlewareLiveService) ServiceManager.getService(IMiddlewareLiveService.class)) != null) {
            iMiddlewareLiveService.postDialogSuccess(zLIZJ);
        }
    }

    public boolean tryFinishIncentiveTask() {
        String taskToken;
        String taskId;
        String taskActivityId;
        Object obj;
        Map<String, Object> extraData = getPushGuideParams().getExtraData();
        String string = null;
        if (extraData != null && (obj = extraData.get("festival_reward_info")) != null) {
            string = obj.toString();
        }
        ExecutorService executorService = PushPermissionDialogManager.LIZ;
        if (string != null) {
            try {
                FestivalRewardInfo festivalRewardInfo = (FestivalRewardInfo) GsonProtectorUtils.fromJson(GsonUtil.getGson(), string, FestivalRewardInfo.class);
                if (festivalRewardInfo != null && (taskToken = festivalRewardInfo.getTaskToken()) != null && (taskId = festivalRewardInfo.getTaskId()) != null && (taskActivityId = festivalRewardInfo.getTaskActivityId()) != null) {
                    HashMap map = new HashMap();
                    map.put("token", taskToken);
                    map.put("task_id", taskId);
                    map.put("group", taskActivityId);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(AccountProxyService.userService().getCurUserId());
                    sb.append(':');
                    sb.append(System.currentTimeMillis());
                    map.put("unique_id", StringBuilderCache.release(sb));
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new PushPermissionDialogManager$tryFinishIncentiveTask$1(taskId, taskActivityId, map, festivalRewardInfo, null), 3, null);
                    return true;
                }
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pus.per3.pus32", "trfin1incta", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("parse festival info error ");
                sb2.append(e.getMessage());
                CrashlyticsWrapper.log(6, "PushPermission", StringBuilderCache.release(sb2));
            }
        }
        return false;
    }

    public final void requestNotificationPermissionBySysAlertInternal() {
        IActivityResult iActivityResult;
        AmeActivity ameActivity;
        final View view = this.mAppDialogView;
        if (view != null) {
            synchronized (this) {
                String str = this.TAG$1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[requestNotificationPermissionBySysAlertInternal]mHasShownCustomDialog:");
                sb.append(this.mHasShownCustomDialog);
                C0HZA.LJI(str, StringBuilderCache.release(sb));
                if (this.mHasShownCustomDialog) {
                    return;
                }
                this.mHasShownCustomDialog = true;
                int[] invisibleViewIdArrayForCustomSysDialog = getInvisibleViewIdArrayForCustomSysDialog();
                final ArrayList arrayList = new ArrayList();
                final int[] iArr = new int[invisibleViewIdArrayForCustomSysDialog.length];
                int length = invisibleViewIdArrayForCustomSysDialog.length;
                for (int i = 0; i < length; i++) {
                    arrayList.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, invisibleViewIdArrayForCustomSysDialog[i]));
                    iArr[i] = ((View) arrayList.get(i)).getVisibility();
                    ((View) arrayList.get(i)).setVisibility(8);
                }
                Activity topActivity = ActivityLifecycleObserver.getIns().getTopActivity();
                if ((topActivity instanceof AmeActivity) && (ameActivity = (AmeActivity) topActivity) != null) {
                    ameActivity.putAmeActivityResultListener("callback_system_notification", new AmeSSActivity.IOnActivityResultListener() { // from class: X.15Ga
                        @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity.IOnActivityResultListener
                        public final void onActivityResult(int i2, int i3, Intent intent) {
                            C447300HZd.LIZ.LJ(i2, i3, intent);
                        }
                    });
                } else {
                    ComponentCallbacks2 topActivity2 = ActivityLifecycleObserver.getIns().getTopActivity();
                    if ((topActivity2 instanceof IActivityResult) && (iActivityResult = (IActivityResult) topActivity2) != null) {
                        iActivityResult.setActivityResultListener(new ActivityResultListener() { // from class: X.15Gb
                            @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
                            public final boolean onActivityResult(int i2, int i3, Intent intent) {
                                C447300HZd.LIZ.LJ(i2, i3, intent);
                                return false;
                            }
                        });
                    }
                }
                ViewParent parent = view.getParent();
                if (parent != null) {
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
                }
                setViewToCustomDialogView(view);
                RequestResultCallback requestResultCallback = new RequestResultCallback() { // from class: com.ss.android.ugc.push.permission_dialog.BasePermissionDialogFragment$requestNotificationPermissionBySysAlertInternal$1$callback$1
                    @Override // com.bytedance.common.push.interfaze.RequestResultCallback
                    public final void onUserReject() {
                        C0HZA.LJI(this.LIZ.TAG$1, "[onUserReject]");
                        this.LIZ.onNegativeClick();
                    }

                    @Override // com.bytedance.common.push.interfaze.RequestResultCallback
                    public final void onUserAgree(boolean z) {
                        String str2 = this.LIZ.TAG$1;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[onUserAgree]  and openResult = ");
                        sb2.append(z);
                        CrashlyticsWrapper.log(4, str2, StringBuilderCache.release(sb2));
                        if (z) {
                            this.LIZ.onPositiveClick();
                            return;
                        }
                        View mAppDialogView = this.LIZ.getMAppDialogView();
                        if (mAppDialogView == null) {
                            return;
                        }
                        final BasePermissionDialogFragment basePermissionDialogFragment = this.LIZ;
                        TimonTransmit.android_view_View_postDelayed(mAppDialogView, new Runnable() { // from class: X.15GZ
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                basePermissionDialogFragment.tryOpenNotificationPermission();
                            }
                        }, 300L);
                    }

                    @Override // com.bytedance.common.push.interfaze.RequestResultCallback
                    public final void onRequestResult(boolean z, String str2) {
                        String str3 = this.LIZ.TAG$1;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[onRequestResult]result:");
                        sb2.append(z);
                        sb2.append(",msg:");
                        sb2.append(str2);
                        C0HZA.LJI(str3, StringBuilderCache.release(sb2));
                        if (!z) {
                            try {
                                if (this.LIZ.getPushGuideParams().LJJIIZ() == 2) {
                                    this.LIZ.getPushGuideParams().LJJLIIIJL();
                                    HashMap<String, Object> dialogReportCommonData = this.LIZ.getDialogReportCommonData();
                                    if (dialogReportCommonData != null) {
                                        dialogReportCommonData.put("target_landing_type", 1);
                                    }
                                }
                                View view2 = this.LIZ.getView();
                                Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
                                ViewGroup viewGroup = (ViewGroup) view2;
                                int size = arrayList.size();
                                for (int i2 = 0; i2 < size; i2++) {
                                    arrayList.get(i2).setVisibility(iArr[i2]);
                                }
                                this.LIZ.setMIsCustomSysDialogFromPushSdk(false);
                                View view3 = view;
                                MapModeKtxKt.runOnUiThread(view3, 0L, new ALambdaS316S0300000_42(this.LIZ, view3, viewGroup, 29));
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.pus.per3.BasePermissionDialogFragment$requestNotificationPermissionBySysAlertInternal$1$callback$1", "onRequestResult", "java/lang/Throwable", ProfileManager.VERSION);
                                String str4 = this.LIZ.TAG$1;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("[onRequestResult]exception:");
                                sb3.append(th.getLocalizedMessage());
                                C0HZA.LJ(str4, StringBuilderCache.release(sb3));
                                try {
                                    this.LIZ.dismissAllowingStateLoss();
                                    EnsureManager.ensureNotReachHere(th);
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.s.a.u.pus.per3.BasePermissionDialogFragment$requestNotificationPermissionBySysAlertInternal$1$callback$1", "onRequestResult", "java/lang/Throwable", ProfileManager.VERSION);
                                    String str5 = this.LIZ.TAG$1;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("[onRequestResult]error when dismissAllowingStateLoss:");
                                    sb4.append(th2.getLocalizedMessage());
                                    C0HZA.LJ(str5, StringBuilderCache.release(sb4));
                                }
                            }
                        }
                    }
                };
                PushImpl pushImpl = C447300HZd.LIZ;
                String enterFrom = getPushGuideParams().getEnterFrom();
                pushImpl.getClass();
                boolean zLJIIL = PushChannelHelper.LJIIJJI(C0HAY.LIZ).LJIIL(enterFrom, view, false, requestResultCallback);
                String str2 = this.TAG$1;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[requestNotificationPermissionBySysAlertInternal]requestNotificationPermissionBySysAlertResult:");
                sb2.append(zLJIIL);
                C0HZA.LJI(str2, StringBuilderCache.release(sb2));
                if (!zLJIIL) {
                    HashMap<String, Object> map = this.dialogReportCommonData;
                    if (map != null) {
                        map.put("target_landing_type", 1);
                    }
                    getPushGuideParams().LJJLIIIJL();
                    View view2 = getView();
                    Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.ViewGroup");
                    ViewGroup viewGroup = (ViewGroup) view2;
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        ((View) arrayList.get(i2)).setVisibility(iArr[i2]);
                    }
                    setViewToAppDialogView(view);
                    this.mIsCustomSysDialogFromPushSdk = false;
                    MapModeKtxKt.runOnUiThread(view, 0L, new ALambdaS316S0300000_42(this, view, viewGroup, 28));
                }
            }
        }
    }

    public final void setDialogReportCommonData(HashMap<String, Object> map) {
        this.dialogReportCommonData = map;
    }

    public final void setGoogleDialogStatus(GoogleCustomSysAlertDialogStatus googleCustomSysAlertDialogStatus) {
        this.googleDialogStatus = googleCustomSysAlertDialogStatus;
    }

    public final void setMAppDialogView(View view) {
        this.mAppDialogView = view;
    }

    public final void setMCustomSysDialogTitle(SpannableString spannableString) {
        this.mCustomSysDialogTitle = spannableString;
    }

    public final void setMFinishImageDownload(boolean z) {
        this.mFinishImageDownload = z;
    }

    public final void setMHasCreatedView(boolean z) {
        this.mHasCreatedView = z;
    }

    public final void setMIsCustomSysDialogFromPushSdk(boolean z) {
        this.mIsCustomSysDialogFromPushSdk = z;
    }

    public final void setPushPermissionDialogAttr(C15GR c15gr) {
        this.pushPermissionDialogAttr = c15gr;
    }

    public final void setPushGuideParams(IPushPermissionGuideData iPushPermissionGuideData) {
        Intrinsics.checkNotNullParameter(iPushPermissionGuideData, "<set-?>");
        this.pushGuideParams = iPushPermissionGuideData;
    }

    public final void setRequestCallback(IPushPermissionRequestCallback requestCallback) {
        Intrinsics.checkNotNullParameter(requestCallback, "requestCallback");
        this.requestCallback = requestCallback;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        reportDialogCancel();
    }

    public final void showToast(int i) {
        if (!getPushGuideParams().LJJIZ()) {
            return;
        }
        C15GI.LJIIJ(i);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCancelable(true);
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        C15E7 c15e7LIZIZ;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        C15GR c15gr = this.pushPermissionDialogAttr;
        if (c15gr != null && (c15e7LIZIZ = c15gr.LIZIZ()) != null) {
            c15e7LIZIZ.LIZ(this);
        }
    }

    public void reportDialogClose(boolean z) {
        PopViewClickType popViewClickType;
        showToast(R.string.__res_0x7f117268);
        reportDialogEvent("close");
        if (z) {
            popViewClickType = PopViewClickType.CLOSE;
        } else {
            popViewClickType = PopViewClickType.HOLD;
        }
        reportPopViewClick(popViewClickType);
    }

    public final void reportDialogEvent(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C15GE.LIZ(getPushGuideParams().getEnterFrom(), "modal_view", eventType, getNotifyType(), this.dialogReportCommonData);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.pushGuideParams == null) {
            setPushGuideParams(new PushPermissionGuideResponse());
            this.hasReportShow = true;
            dismissAllowingStateLoss();
        } else {
            this.dialogReportCommonData = C15GI.LIZJ(getPushGuideParams(), this.pushPermissionDialogAttr);
            setStyle(1, R.style.__res_0x7f120655);
        }
    }

    public final View initFakeSysDialogView(View originAppDialogView) {
        Intrinsics.checkNotNullParameter(originAppDialogView, "originAppDialogView");
        if (!this.mIsCustomSysDialogFromPushSdk) {
            C0HZA.LJI(this.TAG$1, "[initFakeSysDialogView]return null because mIsCustomSysDialogFromPushSdk is false");
            return null;
        }
        String strLJIILL = getPushGuideParams().LJIILL();
        if (strLJIILL != null) {
            ArrayList<String> arrayListLJJJJLL = getPushGuideParams().LJJJJLL();
            ArrayList<String> arrayListLJJIIZI = getPushGuideParams().LJJIIZI();
            if (arrayListLJJJJLL.size() != arrayListLJJIIZI.size()) {
                C0HZA.LJI(this.TAG$1, "[initFakeSysDialogView]return null because sysDialogTitleHighlightList#size != sysDialogTitleHighlightList#size");
                this.mIsCustomSysDialogFromPushSdk = false;
                return null;
            }
            this.mCustomSysDialogTitle = getTitleSpannableString(strLJIILL, arrayListLJJJJLL, arrayListLJJIIZI);
            this.mAppDialogView = originAppDialogView;
            if (TextUtils.isEmpty(getImageUrl())) {
                this.mFinishImageDownload = true;
            }
            C0HZA.LJI(this.TAG$1, "[initFakeSysDialogView]return null because allowCustomSysAlertDialog is true");
            FrameLayout frameLayout = new FrameLayout(requireContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
            return frameLayout;
        }
        C0HZA.LJI(this.TAG$1, "[initFakeSysDialogView]return null because SysDialogTitle is empty");
        this.mIsCustomSysDialogFromPushSdk = false;
        return null;
    }

    public final void reportPopViewClick(PopViewClickType popViewClickType) {
        Intrinsics.checkNotNullParameter(popViewClickType, "popViewClickType");
        if (PushGuidePopViewExperiment.LIZ()) {
            String str = this.popViewSceneMap.get(getPushGuideParams().LJJJIL());
            if (str == null) {
                str = "";
            }
            if (!TextUtils.isEmpty(str)) {
                PizzaPopViewExtendService.LJI().LIZIZ(str, popViewClickType);
                return;
            }
            String str2 = this.TAG$1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("disable scene ");
            sb.append(getPushGuideParams().LJJJIL());
            CrashlyticsWrapper.log(4, str2, StringBuilderCache.release(sb));
        }
    }

    public final void reportPopViewClose(PopViewCloseType popViewCloseType) {
        Intrinsics.checkNotNullParameter(popViewCloseType, "popViewCloseType");
        if (PushGuidePopViewExperiment.LIZ()) {
            String str = this.popViewSceneMap.get(getPushGuideParams().LJJJIL());
            if (str == null) {
                str = "";
            }
            if (!TextUtils.isEmpty(str)) {
                PizzaPopViewExtendService.LJI().LIZ(str, popViewCloseType);
                return;
            }
            String str2 = this.TAG$1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("disable scene ");
            sb.append(getPushGuideParams().LJJJIL());
            CrashlyticsWrapper.log(4, str2, StringBuilderCache.release(sb));
        }
    }

    public void setViewToAppDialogView(View originAppDialogView) {
        Intrinsics.checkNotNullParameter(originAppDialogView, "originAppDialogView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.ohg).setVisibility(8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.ohf);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        ((RelativeLayout.LayoutParams) layoutParams).topMargin = (int) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getResources().getDimension(R.dimen.__res_0x7f07098e);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.k8d).setVisibility(this.originImFrameLayoutVisibility);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.lal).setBackgroundResource(R.drawable.__res_0x7f0851c2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.n_v_res_0x7f0a5fbb).setBackgroundResource(R.drawable.__res_0x7f0851c3);
    }

    public void setViewToCustomDialogView(View originAppDialogView) {
        Intrinsics.checkNotNullParameter(originAppDialogView, "originAppDialogView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.ohg).setVisibility(0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.ohf);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        ((RelativeLayout.LayoutParams) layoutParams).topMargin = (int) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getResources().getDimension(R.dimen.__res_0x7f07098f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.k8d);
        this.originImFrameLayoutVisibility = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getVisibility();
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        if (Intrinsics.areEqual(getPushGuideParams().LJJJJI(), ProfileManager.VERSION)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.n_v_res_0x7f0a5fbb).setBackgroundResource(R.drawable.__res_0x7f0851c2);
        } else {
            if (!Intrinsics.areEqual(getPushGuideParams().LJJJJI(), "2")) {
                return;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(originAppDialogView, R.id.lal);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackground(new BitmapDrawable(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getResources(), C460020Hu9.LIZJ((int) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getResources().getDimension(R.dimen.__res_0x7f070990), BitmapFactory.decodeResource(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getResources(), R.drawable.__res_0x7f0851ac))));
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (!C15GI.LIZ(manager, getPushGuideParams())) {
            return;
        }
        super.show(manager, str);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (!C15GI.LIZ(manager, getPushGuideParams())) {
            return;
        }
        super.showNow(manager, str);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        String str = this.TAG$1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onViewCreated]mIsCustomSysDialogFromPushSdk:");
        sb.append(this.mIsCustomSysDialogFromPushSdk);
        C0HZA.LJI(str, StringBuilderCache.release(sb));
        if (this.mIsCustomSysDialogFromPushSdk && this.mFinishImageDownload) {
            requestNotificationPermissionBySysAlertInternal();
        } else {
            this.mHasCreatedView = true;
        }
    }

    public final void setDialogParams(IPushPermissionGuideData pushGuideParams, C15GR c15gr, IPushPermissionRequestCallback iPushPermissionRequestCallback) {
        Intrinsics.checkNotNullParameter(pushGuideParams, "pushGuideParams");
        setPushGuideParams(pushGuideParams);
        this.pushPermissionDialogAttr = c15gr;
        this.requestCallback = iPushPermissionRequestCallback;
    }

    public final SpannableString getTitleSpannableString(String originTitle, String str, int i) {
        Intrinsics.checkNotNullParameter(originTitle, "originTitle");
        if (str != null && StringsKt__StringsKt.contains$default((CharSequence) originTitle, (CharSequence) str, false, 2, (Object) null)) {
            SpannableString spannableString = new SpannableString(originTitle);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(i), StringsKt__StringsKt.indexOf$default((CharSequence) originTitle, str, 0, false, 6, (Object) null), StringsKt__StringsKt.indexOf$default((CharSequence) originTitle, str, 0, false, 6, (Object) null) + str.length(), 33);
            return spannableString;
        }
        return new SpannableString(originTitle);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        initCustomSysDialogFromPushSdk();
        if (!this.mIsCustomSysDialogFromPushSdk && getPushGuideParams().LJJIIZ() == 2) {
            C0HZA.LJI(this.TAG$1, "[initCustomSysDialogFromPushSdk]update target landing type to TARGET_LANDING_TYPE_SYS");
            getPushGuideParams().LJJLIIIJL();
        }
        return super.onCreateView(inflater, viewGroup, bundle);
    }

    private final SpannableString getTitleSpannableString(String str, ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        SpannableString spannableString = new SpannableString(str);
        try {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                String str2 = arrayList.get(i);
                Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                String str3 = str2;
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(arrayList2.get(i));
                if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str3, false, 2, (Object) null)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor), StringsKt__StringsKt.indexOf$default((CharSequence) str, str3, 0, false, 6, (Object) null), StringsKt__StringsKt.indexOf$default((CharSequence) str, str3, 0, false, 6, (Object) null) + str3.length(), 33);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.pus.per3.BasePermissionDialogFragment", "getTitleSpannableString", "java/lang/Throwable", ProfileManager.VERSION);
            String str4 = this.TAG$1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[getTitleSpannableString]exception:");
            sb.append(th.getLocalizedMessage());
            C0HZA.LJI(str4, StringBuilderCache.release(sb));
        }
        return spannableString;
    }

    public static /* synthetic */ void reportDialogClose$default(BasePermissionDialogFragment basePermissionDialogFragment, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            basePermissionDialogFragment.reportDialogClose(z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reportDialogClose");
    }

    public static /* synthetic */ void setDialogParams$default(BasePermissionDialogFragment basePermissionDialogFragment, IPushPermissionGuideData iPushPermissionGuideData, C15GR c15gr, IPushPermissionRequestCallback iPushPermissionRequestCallback, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                iPushPermissionRequestCallback = null;
            }
            basePermissionDialogFragment.setDialogParams(iPushPermissionGuideData, c15gr, iPushPermissionRequestCallback);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setDialogParams");
    }
}
