package com.ss.android.ugc.push.permission_dialog.unionview;

import X.C0HAY;
import X.C0HZA;
import X.C0I1O;
import X.C20532215Ft;
import X.C447300HZd;
import X.C447390HZm;
import X.C447410HZo;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.service.manager.PushServiceManager;
import com.bytedance.android.service.manager.permission.boot.GoogleCustomSysAlertDialogStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ActivityLifecycleObserver;
import com.bytedance.common.push.interfaze.RequestResultCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.PushImpl;
import com.bytedance.push.third.PushChannelHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.push.permission_dialog.PushPermissionGuideResponse;
import com.ss.android.ugc.push.permission_dialog.unionview.GoogleUnionDialogFragment;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public abstract class GoogleUnionDialogFragment extends BaseUnionDialogFragment {
    public static final C20532215Ft Companion = new Object() { // from class: X.15Ft
    };
    public final String TAG = "GoogleUnionDialogFragment";
    public GoogleCustomSysAlertDialogStatus googleDialogStatus;
    public boolean hasReportShow;
    public View mAppDialogView;
    public SpannableString mCustomSysDialogTitle;
    public boolean mIsCustomSysDialogFromPushSdk;

    public int getLayoutResource() {
        return R.layout.__res_0x7f0d2c21;
    }

    @Override // com.ss.android.ugc.push.permission_dialog.unionview.BaseUnionDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/push/permission_dialog/unionview/GoogleUnionDialogFragment";
    }

    @Override // com.ss.android.ugc.push.permission_dialog.unionview.BaseUnionDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "GoogleUnionDialogFragment";
    }

    public void initCustomView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    public void setViewToCustomDialogView(View originAppDialogView) {
        Intrinsics.checkNotNullParameter(originAppDialogView, "originAppDialogView");
    }

    public final GoogleCustomSysAlertDialogStatus getGoogleDialogStatus() {
        return this.googleDialogStatus;
    }

    public final SpannableString getMCustomSysDialogTitle() {
        return this.mCustomSysDialogTitle;
    }

    public final boolean getMIsCustomSysDialogFromPushSdk() {
        return this.mIsCustomSysDialogFromPushSdk;
    }

    public final void onUnionDialogShow() {
        C0I1O.LIZIZ(getPushGuideParams().getEnterFrom());
        if (!this.hasReportShow) {
            reportDialogShow();
            this.hasReportShow = true;
        }
    }

    private final void initCustomSysDialogFromPushSdk() {
        PushPermissionGuideResponse pushPermissionGuideResponse;
        boolean z = true;
        if (getPushGuideParams().LJJIIZ() != 2 && !getPushGuideParams().LJJJLL()) {
            CrashlyticsWrapper.log(4, this.TAG, "[initCustomSysDialogFromPushSdk]allowCustomSysDialogFromTargetLandingType is false");
            this.mIsCustomSysDialogFromPushSdk = false;
            return;
        }
        if (getPushGuideParams().LJJJLL()) {
            IPushPermissionGuideData pushGuideParams = getPushGuideParams();
            GoogleCustomSysAlertDialogStatus googleCustomSysAlertDialogStatus = null;
            if ((pushGuideParams instanceof PushPermissionGuideResponse) && (pushPermissionGuideResponse = (PushPermissionGuideResponse) pushGuideParams) != null) {
                googleCustomSysAlertDialogStatus = pushPermissionGuideResponse.f14082m;
            }
            this.googleDialogStatus = googleCustomSysAlertDialogStatus;
            if (googleCustomSysAlertDialogStatus == null || !googleCustomSysAlertDialogStatus.isSupportGoogleCustomAlertDialog) {
                z = false;
            }
            this.mIsCustomSysDialogFromPushSdk = z;
            return;
        }
        if (getPushGuideParams().LJJIIZ() != 2) {
            return;
        }
        this.mIsCustomSysDialogFromPushSdk = C447300HZd.LIZ.LIZ(getContext());
    }

    private final boolean initFakeSysDialogView() {
        if (getPushGuideParams().LJJJLL()) {
            CrashlyticsWrapper.log(4, this.TAG, "google dialog, default title ....");
            return true;
        }
        String strLJIILL = getPushGuideParams().LJIILL();
        if (strLJIILL != null) {
            ArrayList<String> arrayListLJJJJLL = getPushGuideParams().LJJJJLL();
            ArrayList<String> arrayListLJJIIZI = getPushGuideParams().LJJIIZI();
            if (arrayListLJJJJLL.size() != arrayListLJJIIZI.size()) {
                C0HZA.LJI(this.TAG, "[initFakeSysDialogView]return null because sysDialogTitleHighlightList#size != sysDialogTitleHighlightList#size");
                this.mIsCustomSysDialogFromPushSdk = false;
                return false;
            }
            this.mCustomSysDialogTitle = getTitleSpannableString(strLJIILL, arrayListLJJJJLL, arrayListLJJIIZI);
            return true;
        }
        C0HZA.LJI(this.TAG, "[initFakeSysDialogView]return null because SysDialogTitle is empty");
        this.mIsCustomSysDialogFromPushSdk = false;
        return false;
    }

    public final void requestNotificationPermissionBySysAlertInternal() {
        IActivityResult iActivityResult;
        boolean zLJIIL;
        AmeActivity ameActivity;
        View view = this.mAppDialogView;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAppDialogView");
        } else {
            view2 = view;
        }
        Activity topActivity = ActivityLifecycleObserver.getIns().getTopActivity();
        if ((topActivity instanceof AmeActivity) && (ameActivity = (AmeActivity) topActivity) != null) {
            ameActivity.putAmeActivityResultListener("callback_system_notification", new AmeSSActivity.IOnActivityResultListener() { // from class: X.15GW
                @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity.IOnActivityResultListener
                public final void onActivityResult(int i, int i2, Intent intent) {
                    C447300HZd.LIZ.LJ(i, i2, intent);
                }
            });
        } else {
            ComponentCallbacks2 topActivity2 = ActivityLifecycleObserver.getIns().getTopActivity();
            if ((topActivity2 instanceof IActivityResult) && (iActivityResult = (IActivityResult) topActivity2) != null) {
                iActivityResult.setActivityResultListener(new ActivityResultListener() { // from class: X.15GX
                    @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
                    public final boolean onActivityResult(int i, int i2, Intent intent) {
                        C447300HZd.LIZ.LJ(i, i2, intent);
                        return false;
                    }
                });
            }
        }
        ViewParent parent = view2.getParent();
        if (parent != null) {
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view2);
        }
        setViewToCustomDialogView(view2);
        RequestResultCallback requestResultCallback = new RequestResultCallback() { // from class: X.15GV
            @Override // com.bytedance.common.push.interfaze.RequestResultCallback
            public final void onUserReject() {
                C0HZA.LJI(this.LIZ.TAG, "[onUserReject]");
                this.LIZ.onNegativeClick();
            }

            @Override // com.bytedance.common.push.interfaze.RequestResultCallback
            public final void onUserAgree(boolean z) {
                String str = this.LIZ.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[onUserAgree]  and openResult = ");
                sb.append(z);
                CrashlyticsWrapper.log(4, str, StringBuilderCache.release(sb));
                if (z) {
                    this.LIZ.onPositiveClick();
                    return;
                }
                View view3 = this.LIZ.mAppDialogView;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAppDialogView");
                    view3 = null;
                }
                final GoogleUnionDialogFragment googleUnionDialogFragment = this.LIZ;
                TimonTransmit.android_view_View_postDelayed(view3, new Runnable() { // from class: X.15GY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        googleUnionDialogFragment.tryOpenNotificationPermission();
                    }
                }, 300L);
            }

            @Override // com.bytedance.common.push.interfaze.RequestResultCallback
            public final void onRequestResult(boolean z, String str) {
                String str2 = this.LIZ.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[onRequestResult]result:");
                sb.append(z);
                sb.append(",msg:");
                sb.append(str);
                C0HZA.LJI(str2, StringBuilderCache.release(sb));
                if (!z) {
                    this.LIZ.handleDownGrade("show result = false");
                } else {
                    this.LIZ.onUnionDialogShow();
                }
            }
        };
        boolean zLIZ = false;
        if (getPushGuideParams().LJJJLL()) {
            boolean z = C0I1O.LIZ().getBoolean("last_show_result_google_dialog", false);
            PushImpl pushImpl = C447300HZd.LIZ;
            String enterFrom = getPushGuideParams().getEnterFrom();
            C447390HZm c447390HZmLIZ = C447410HZo.LIZ();
            if (c447390HZmLIZ != null) {
                zLIZ = c447390HZmLIZ.LIZ();
            }
            pushImpl.getClass();
            PushServiceManager.get().getIPermissionBootExternalService().requestNotificationPermissionByGoogleAlert(enterFrom, view2, true, z, zLIZ, requestResultCallback);
            zLJIIL = true;
        } else {
            PushImpl pushImpl2 = C447300HZd.LIZ;
            String enterFrom2 = getPushGuideParams().getEnterFrom();
            pushImpl2.getClass();
            zLJIIL = PushChannelHelper.LJIIJJI(C0HAY.LIZ).LJIIL(enterFrom2, view2, false, requestResultCallback);
        }
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[requestNotificationPermissionBySysAlertInternal]requestNotificationPermissionBySysAlertResult:");
        sb.append(zLJIIL);
        C0HZA.LJI(str, StringBuilderCache.release(sb));
        if (!zLJIIL) {
            handleDownGrade("request failed");
        }
    }

    public final void setGoogleDialogStatus(GoogleCustomSysAlertDialogStatus googleCustomSysAlertDialogStatus) {
        this.googleDialogStatus = googleCustomSysAlertDialogStatus;
    }

    public final void setMCustomSysDialogTitle(SpannableString spannableString) {
        this.mCustomSysDialogTitle = spannableString;
    }

    public final void setMIsCustomSysDialogFromPushSdk(boolean z) {
        this.mIsCustomSysDialogFromPushSdk = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004f A[PHI: r1
      0x004f: PHI (r1v3 androidx.fragment.app.FragmentActivity) = (r1v2 androidx.fragment.app.FragmentActivity), (r1v7 androidx.fragment.app.FragmentActivity) binds: [B:9:0x0041, B:13:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleDownGrade(java.lang.String r4) {
        /*
            r3 = this;
            r0 = 1
            r3.setHandleDownGrade(r0)
            com.ss.android.ugc.awemepushapi.IPushPermissionGuideData r0 = r3.getPushGuideParams()
            int r1 = r0.LJJIIZ()
            r0 = 2
            if (r1 != r0) goto L1e
            java.lang.String r2 = r3.TAG
            java.lang.String r1 = "update target landing type to TARGET_LANDING_TYPE_SYS"
            r0 = 4
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r2, r1)
            com.ss.android.ugc.awemepushapi.IPushPermissionGuideData r0 = r3.getPushGuideParams()
            r0.LJJLIIIJL()
        L1e:
            com.ss.android.ugc.awemepushapi.IPushPermissionGuideData r0 = r3.getPushGuideParams()
            boolean r0 = r0.LJJJLL()
            if (r0 == 0) goto L2f
            com.ss.android.ugc.awemepushapi.IPushPermissionGuideData r0 = r3.getPushGuideParams()
            r0.LJJ()
        L2f:
            java.util.concurrent.ExecutorService r0 = com.ss.android.ugc.push.permission_dialog.PushPermissionDialogManager.LIZ
            com.ss.android.ugc.awemepushapi.IPushPermissionGuideData r1 = r3.getPushGuideParams()
            X.15GR r0 = r3.getPushPermissionDialogAttr()
            androidx.fragment.app.DialogFragment r2 = com.ss.android.ugc.push.permission_dialog.PushPermissionDialogManager.LIZIZ(r1, r0)
            androidx.fragment.app.FragmentActivity r1 = r3.getActivity()
            if (r1 != 0) goto L4f
            android.app.Activity r1 = com.ss.android.ugc.aweme.utils.ActivityStack.getValidTopActivity()
            boolean r0 = r1 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L71
            androidx.fragment.app.FragmentActivity r1 = (androidx.fragment.app.FragmentActivity) r1
            if (r1 == 0) goto L71
        L4f:
            androidx.fragment.app.FragmentManager r1 = r1.getSupportFragmentManager()
            if (r1 == 0) goto L71
            java.lang.String r0 = "down grade"
            r2.show(r1, r0)
            boolean r0 = r2.isResumed()
            if (r0 == 0) goto L6d
            androidx.lifecycle.Lifecycle r1 = r2.getLifecycle()
            X.15Gq r0 = new X.15Gq
            r0.<init>()
            r1.addObserver(r0)
            return
        L6d:
            r3.dismissAllowingStateLoss()
            return
        L71:
            r3.dismissAllowingStateLoss()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.push.permission_dialog.unionview.GoogleUnionDialogFragment.handleDownGrade(java.lang.String):void");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        initCustomSysDialogFromPushSdk();
        if (!this.mIsCustomSysDialogFromPushSdk) {
            handleDownGrade("google flag not support");
            return super.onCreateView(inflater, viewGroup, bundle);
        }
        if (!initFakeSysDialogView()) {
            handleDownGrade("dialog params not support");
            return super.onCreateView(inflater, viewGroup, bundle);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, getLayoutResource(), viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.mAppDialogView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        initCustomView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return null;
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.pus.per3.unionview.GoogleUnionDialogFragment", "getTitleSpannableString", "java/lang/Throwable", ProfileManager.VERSION);
            String str4 = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[getTitleSpannableString]exception:");
            sb.append(th.getLocalizedMessage());
            C0HZA.LJI(str4, StringBuilderCache.release(sb));
        }
        return spannableString;
    }
}
