package com.bytedance.ies.dmt.ui.toast;

import X.C0I7Z;
import X.C697600RHv;
import X.InterfaceC1121850fBs;
import Y.ARunnableS385S0100000_49;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.ICustomToast;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.refact.DesignBugFixInvoker;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* loaded from: classes46.dex */
public class DmtToast {
    public static C0I7Z sDelegate;
    public static InterfaceC1121850fBs toastMonitor;
    public String mContent;
    public Context mContext;
    public int mDuration;
    public int mMarginTop;
    public int mStyle;
    public Toast mToast;
    public int mType;

    public static int com_bytedance_ies_dmt_ui_toast_DmtToast_568474683_android_app_ActivityManager$RunningAppProcessInfo_importance(ActivityManager.RunningAppProcessInfo runningAppProcessInfo) {
        if (HeliosOptimize.shouldSkip(10000003, runningAppProcessInfo)) {
            return runningAppProcessInfo.importance;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(10000003, runningAppProcessInfo, objArr)) {
            return runningAppProcessInfo.importance;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "I");
        extraInfo.setHashTokenValue(568474683);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int i = runningAppProcessInfo.importance;
        heliosApiHook.postInvoke(10000003, "android/app/ActivityManager$RunningAppProcessInfo", "importance", runningAppProcessInfo, objArr, Integer.valueOf(i), extraInfo, true);
        return i;
    }

    private boolean isTestEnv() {
        return false;
    }

    public static int getFullScreenPlayerPageIntValue() {
        if (C697600RHv.LIZ) {
            return 2;
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$cancel$0() {
        ((IDuxToastOperation) this.mToast).dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$show$1() {
        Object objLJIIIIZZ = DuxToastV2.INSTANCE.LJIIIIZZ(this.mContext, this.mContent);
        if (objLJIIIIZZ instanceof Toast) {
            this.mToast = (Toast) objLJIIIIZZ;
        }
    }

    public void cancel() {
        Toast toast = this.mToast;
        if (toast instanceof IDuxToastOperation) {
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                ((IDuxToastOperation) this.mToast).dismiss();
                return;
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "DmtToast_cancel");
            transmitHandler.post(new ARunnableS385S0100000_49(this, 14));
            return;
        }
        Object obj = this.mContext;
        if (obj instanceof ICustomToast) {
            ((ICustomToast) obj).dismissCustomToast();
        } else {
            if (toast == null) {
                return;
            }
            toast.cancel();
        }
    }

    public void show() {
        CrashlyticsWrapper.log("start to show toast!");
        try {
            if (this.mContext == null) {
                return;
            }
            CrashlyticsWrapper.log("context check!");
            if (TextUtils.isEmpty(this.mContent)) {
                return;
            }
            CrashlyticsWrapper.log("content check!");
            Context context = this.mContext;
            if (!isApplicationForeground(context, context.getPackageName())) {
                return;
            }
            CrashlyticsWrapper.log("foreground check!");
            if (!isTestEnv() && !((Boolean) ToastReplaceAb.LIZ.getValue()).booleanValue()) {
                if (this.mContext instanceof ICustomToast) {
                    if (sDelegate != null) {
                        CrashlyticsWrapper.log("actually show toast in delegate for customToast");
                        sDelegate.LIZ(this.mContext, this.mContent);
                        return;
                    } else {
                        CrashlyticsWrapper.log("actually show toast in D!");
                        monitorToast(this.mContent, 2);
                        UIUtils.displayToast(this.mContext, this.mContent);
                        return;
                    }
                }
                if (sDelegate != null) {
                    CrashlyticsWrapper.log("actually show toast in delegate");
                    sDelegate.LIZ(this.mContext, this.mContent);
                    return;
                }
                CrashlyticsWrapper.log("actually show toast in System!");
                try {
                    monitorToast(this.mContent, 3);
                    View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.__res_0x7f0d212d, (ViewGroup) null);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rl_rootview);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f0873b7);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.iv_icon).setVisibility(8);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_content);
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.mContext, R.color.ConstTextInverse));
                    textView.setText(this.mContent);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(1.0f);
                    Toast toast = new Toast(this.mContext);
                    this.mToast = toast;
                    toast.setDuration(0);
                    this.mToast.setGravity(17, 0, 0);
                    this.mToast.setView(viewInflate);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(this.mToast);
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.toa.dmt", "s", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("show system toast fail! ");
                    sb.append(e.getMessage());
                    CrashlyticsWrapper.log(StringBuilderCache.release(sb));
                    Logger.throwException(e);
                    return;
                }
            }
            if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                Object objLJIIIIZZ = DuxToastV2.INSTANCE.LJIIIIZZ(this.mContext, this.mContent);
                if (objLJIIIIZZ instanceof Toast) {
                    this.mToast = (Toast) objLJIIIIZZ;
                    return;
                }
                return;
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "DmtToast_show");
            transmitHandler.post(new ARunnableS385S0100000_49(this, 15));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.dm.ui.toa.dmt", "s", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("show toast fail ");
            sb2.append(e2.getMessage());
            CrashlyticsWrapper.log(StringBuilderCache.release(sb2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public static void setDelegate(C0I7Z c0i7z) {
        sDelegate = c0i7z;
    }

    public static void setToastMonitor(InterfaceC1121850fBs interfaceC1121850fBs) {
        toastMonitor = interfaceC1121850fBs;
    }

    public static void monitorToast(String str, int i) {
        InterfaceC1121850fBs interfaceC1121850fBs = toastMonitor;
        if (interfaceC1121850fBs != null) {
            interfaceC1121850fBs.LIZ(i, str);
        }
    }

    public static boolean isApplicationForeground(Context context, String str) {
        if (context == null || StringUtils.isEmpty(str)) {
            return false;
        }
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        ActivityManager.getMyMemoryState(runningAppProcessInfo);
        if (com_bytedance_ies_dmt_ui_toast_DmtToast_568474683_android_app_ActivityManager$RunningAppProcessInfo_importance(runningAppProcessInfo) != 100) {
            return false;
        }
        return true;
    }

    public static DmtToast makeNegativeToast(Context context, int i) {
        DmtToast dmtToastMakeNegativeToast = DesignBugFixInvoker.createIDesignBugFixInvokerbyMonsterPlugin(false).makeNegativeToast(context, i);
        if (dmtToastMakeNegativeToast != null) {
            return dmtToastMakeNegativeToast;
        }
        return makeNegativeToast(context, context.getString(i), 1, getFullScreenPlayerPageIntValue());
    }

    public static DmtToast makeNeutralToast(Context context, int i) {
        DmtToast dmtToastMakeNeutralToast = DesignBugFixInvoker.createIDesignBugFixInvokerbyMonsterPlugin(false).makeNeutralToast(context, i);
        if (dmtToastMakeNeutralToast != null) {
            return dmtToastMakeNeutralToast;
        }
        return makeNeutralToast(context, context.getString(i), 1, getFullScreenPlayerPageIntValue());
    }

    public static DmtToast makePositiveToast(Context context, int i) {
        DmtToast dmtToastMakePositiveToast = DesignBugFixInvoker.createIDesignBugFixInvokerbyMonsterPlugin(false).makePositiveToast(context, i);
        if (dmtToastMakePositiveToast != null) {
            return dmtToastMakePositiveToast;
        }
        return makePositiveToast(context, context.getString(i), 1, getFullScreenPlayerPageIntValue());
    }

    public static DmtToast makeNegativeToast(Context context, String str) {
        DmtToast dmtToastMakeNegativeToast = DesignBugFixInvoker.createIDesignBugFixInvokerbyMonsterPlugin(false).makeNegativeToast(context, str);
        if (dmtToastMakeNegativeToast != null) {
            return dmtToastMakeNegativeToast;
        }
        return makeNegativeToast(context, str, 1, getFullScreenPlayerPageIntValue());
    }

    public static DmtToast makeNeutralToast(Context context, String str) {
        DmtToast dmtToastMakeNeutralToast = DesignBugFixInvoker.createIDesignBugFixInvokerbyMonsterPlugin(false).makeNeutralToast(context, str);
        if (dmtToastMakeNeutralToast != null) {
            return dmtToastMakeNeutralToast;
        }
        return makeNeutralToast(context, str, 1, getFullScreenPlayerPageIntValue());
    }

    public static DmtToast makePositiveToast(Context context, String str) {
        DmtToast dmtToastMakePositiveToast = DesignBugFixInvoker.createIDesignBugFixInvokerbyMonsterPlugin(false).makePositiveToast(context, str);
        if (dmtToastMakePositiveToast != null) {
            return dmtToastMakePositiveToast;
        }
        return makePositiveToast(context, str, 1, getFullScreenPlayerPageIntValue());
    }

    public static DmtToast makeNegativeToast(Context context, String str, int i) {
        return makeNegativeToast(context, str, i, getFullScreenPlayerPageIntValue());
    }

    public static DmtToast makeNeutralToast(Context context, int i, int i2) {
        return makeNeutralToast(context, i, i2, getFullScreenPlayerPageIntValue());
    }

    public static DmtToast makePositiveToast(Context context, String str, int i) {
        return makePositiveToast(context, str, i, getFullScreenPlayerPageIntValue());
    }

    public static DmtToast makeNegativeToast(Context context, int i, int i2) {
        return makeNegativeToast(context, i, i2, getFullScreenPlayerPageIntValue());
    }

    public static DmtToast makeNeutralToast(Context context, String str, int i) {
        return makeNeutralToast(context, str, i, getFullScreenPlayerPageIntValue());
    }

    public static DmtToast makePositiveToast(Context context, int i, int i2) {
        return makePositiveToast(context, i, i2, getFullScreenPlayerPageIntValue());
    }

    public static DmtToast makeNegativeToast(Context context, int i, int i2, int i3) {
        return new DmtToast(context, context.getString(i), i2, 2, i3, 0);
    }

    public static DmtToast makeNeutralToast(Context context, int i, int i2, int i3) {
        return new DmtToast(context, context.getString(i), i2, 3, i3, 0);
    }

    public static DmtToast makePositiveToast(Context context, int i, int i2, int i3) {
        return new DmtToast(context, context.getString(i), i2, 1, i3, 0);
    }

    public static DmtToast makeNegativeToast(Context context, String str, int i, int i2) {
        return new DmtToast(context, str, i, 2, i2, 0);
    }

    public static DmtToast makeNeutralToast(Context context, String str, int i, int i2) {
        return new DmtToast(context, str, i, 3, i2, 0);
    }

    public static DmtToast makePositiveToast(Context context, String str, int i, int i2) {
        return new DmtToast(context, str, i, 1, i2, 0);
    }

    public static DmtToast makeNegativeToast(Context context, int i, int i2, int i3, int i4) {
        return new DmtToast(context, context.getString(i), i2, 2, i3, i4);
    }

    public static DmtToast makeNeutralToast(Context context, int i, int i2, int i3, int i4) {
        return new DmtToast(context, context.getString(i), i2, 3, i3, i4);
    }

    public static DmtToast makePositiveToast(Context context, int i, int i2, int i3, int i4) {
        return new DmtToast(context, context.getString(i), i2, 1, i3, i4);
    }

    public static DmtToast makeNegativeToast(Context context, String str, int i, int i2, int i3) {
        return new DmtToast(context, str, i, 2, i2, i3);
    }

    public static DmtToast makeNeutralToast(Context context, String str, int i, int i2, int i3) {
        return new DmtToast(context, str, i, 3, i2, i3);
    }

    public static DmtToast makePositiveToast(Context context, String str, int i, int i2, int i3) {
        return new DmtToast(context, str, i, 1, i2, i3);
    }

    public DmtToast(Context context, String str, int i, int i2, int i3, int i4) {
        this.mContent = str;
        this.mDuration = i;
        this.mType = i2;
        this.mContext = context;
        this.mStyle = i3;
        this.mMarginTop = i4;
    }
}
