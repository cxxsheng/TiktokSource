package com.bytedance.timon.permission_keeper.activity;

import O.O;
import X.C0WGJ;
import X.C1243490iM4;
import X.C1243720iMR;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C832930WfA;
import X.C832990WfG;
import X.C833010WfI;
import X.InterfaceC832770Weu;
import X.InterfaceC832960WfD;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.permission_keeper.manager.PermissionKeeperManager;
import com.bytedance.timon.permission_keeper.timon_system.PermissionVerifySystem;
import com.bytedance.timon.permission_keeper.utils.PermissionEventReporter;
import com.bytedance.timon.permission_keeper.utils.PermissionKeeperUtil;
import com.bytedance.timonbase.TMEnv;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes14.dex */
public final class RequestPermissionActivity extends Activity {
    public String[] a;
    public int b = -1000000;
    public String c = "";
    public int d = -1;
    public String e = "";
    public String f = "null";
    public C832990WfG g;
    public final TransmitHandler h;
    public final long i;
    public C833010WfI j;
    public Dialog k;
    public int[] l;

    /* renamed from: m, reason: collision with root package name */
    public volatile Map<String, Boolean> f8120m;
    public LinearLayout n;
    public TextView o;
    public TextView p;

    @Override // android.app.Activity
    public final void onDestroy() {
        int[] iArr;
        super.onDestroy();
        String[] strArr = this.a;
        if (strArr != null && (iArr = this.l) != null) {
            boolean z = PermissionKeeperManager.LIZ;
            PermissionKeeperManager.LIZIZ(this.b, strArr, iArr);
        } else {
            boolean z2 = PermissionKeeperManager.LIZ;
            PermissionKeeperManager.LIZIZ(this.b, new String[0], new int[0]);
        }
    }

    @Override // android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public RequestPermissionActivity() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "RequestPermissionActivity_<init>_handler");
        this.h = transmitHandler;
        this.i = 300L;
        this.f8120m = new LinkedHashMap();
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.tim.permission_keeper.act.RequestPermissionActivity", "com_bytedance_timon_permission_keeper_activity_RequestPermissionActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.tim.permission_keeper.act.RequestPermissionActivity", "com_bytedance_timon_permission_keeper_activity_RequestPermissionActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        int i;
        C832990WfG c832990WfG;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        C832930WfA c832930WfA;
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.tim.permission_keeper.act.RequestPermissionActivity", "INVOKESPECIAL_com_bytedance_timon_permission_keeper_activity_RequestPermissionActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        if (bundle != null && (c832930WfA = PermissionKeeperManager.LJIIJ) != null && !c832930WfA.LIZIZ()) {
            finish();
            return;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0138);
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 201326592);
        }
        Window window3 = getWindow();
        if (window3 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window3)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, 1792);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window4, Integer.MIN_VALUE);
        }
        Window window5 = getWindow();
        char c = 0;
        if (window5 != null) {
            window5.setStatusBarColor(0);
        }
        Window window6 = getWindow();
        if (window6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window6, 0);
        }
        Window window7 = getWindow();
        if (window7 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window7)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 1536);
        }
        String stringExtra = getIntent().getStringExtra(Scene.SCENE_SERVICE);
        String str = "";
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.c = stringExtra;
        String[] stringArrayExtra = getIntent().getStringArrayExtra("permission");
        C832990WfG c832990WfG2 = null;
        if (!(stringArrayExtra instanceof String[])) {
            stringArrayExtra = null;
        }
        this.a = stringArrayExtra;
        this.b = getIntent().getIntExtra("requestCode", -1000000);
        this.d = getIntent().getIntExtra("extra_api_id", -1);
        String stringExtra2 = getIntent().getStringExtra("extra_token");
        if (stringExtra2 != null) {
            str = stringExtra2;
        }
        this.e = str;
        this.f = PermissionKeeperManager.LJIIIZ.invoke();
        this.n = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.s_c);
        this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.title);
        this.p = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.content);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_findViewById(this, R.id.root);
        String[] strArr = this.a;
        if (strArr != null && (i = this.b) != -1000000) {
            List mutableList = ArraysKt___ArraysKt.toMutableList(strArr);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            if (mutableList.indexOf("android.permission.ACCESS_COARSE_LOCATION") != -1 && mutableList.indexOf("android.permission.ACCESS_FINE_LOCATION") != -1) {
                mutableList.remove("android.permission.ACCESS_COARSE_LOCATION");
                mutableList.remove("android.permission.ACCESS_FINE_LOCATION");
                arrayList3.add("android.permission.ACCESS_COARSE_LOCATION");
                arrayList3.add("android.permission.ACCESS_FINE_LOCATION");
            } else {
                arrayList3 = null;
            }
            ArrayList arrayList4 = new ArrayList();
            if (mutableList.indexOf("android.permission.READ_EXTERNAL_STORAGE") != -1) {
                arrayList4.add("android.permission.READ_EXTERNAL_STORAGE");
            }
            if (mutableList.indexOf("android.permission.WRITE_EXTERNAL_STORAGE") != -1) {
                arrayList4.add("android.permission.WRITE_EXTERNAL_STORAGE");
            }
            if (mutableList.indexOf("android.permission.READ_MEDIA_AUDIO") != -1) {
                arrayList4.add("android.permission.READ_MEDIA_AUDIO");
            }
            if (mutableList.indexOf("android.permission.READ_MEDIA_VIDEO") != -1) {
                arrayList4.add("android.permission.READ_MEDIA_VIDEO");
            }
            if (mutableList.indexOf("android.permission.READ_MEDIA_IMAGES") != -1) {
                arrayList4.add("android.permission.READ_MEDIA_IMAGES");
            }
            if (mutableList.indexOf("android.permission.READ_MEDIA_VISUAL_USER_SELECTED") != -1) {
                arrayList4.add("android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
            }
            int i2 = 1;
            if (arrayList4.size() > 1) {
                Iterator it = arrayList4.iterator();
                while (it.hasNext()) {
                    mutableList.remove(it.next());
                }
            } else {
                arrayList4 = null;
            }
            ArrayList arrayList5 = new ArrayList();
            if (mutableList.indexOf("android.permission.WRITE_CALENDAR") != -1 && mutableList.indexOf("android.permission.READ_CALENDAR") != -1) {
                mutableList.remove("android.permission.WRITE_CALENDAR");
                mutableList.remove("android.permission.READ_CALENDAR");
                arrayList5.add("android.permission.WRITE_CALENDAR");
                arrayList5.add("android.permission.READ_CALENDAR");
            } else {
                arrayList5 = null;
            }
            ArrayList arrayList6 = new ArrayList();
            if (mutableList.indexOf("android.permission.WRITE_CONTACTS") != -1 && mutableList.indexOf("android.permission.READ_CONTACTS") != -1) {
                mutableList.remove("android.permission.WRITE_CONTACTS");
                mutableList.remove("android.permission.READ_CONTACTS");
                arrayList6.add("android.permission.WRITE_CONTACTS");
                arrayList6.add("android.permission.READ_CONTACTS");
            } else {
                arrayList6 = null;
            }
            Iterator it2 = mutableList.iterator();
            while (it2.hasNext()) {
                String[] strArr2 = new String[i2];
                strArr2[c] = it2.next();
                C832990WfG c832990WfG3 = new C832990WfG(this, strArr2, i, arrayList, arrayList2);
                c832990WfG3.LIZ = c832990WfG2;
                c832990WfG2 = c832990WfG3;
                c = 0;
                i2 = 1;
            }
            if (arrayList6 != null) {
                Object[] array = arrayList6.toArray(new String[0]);
                if (array != null) {
                    c832990WfG = new C832990WfG(this, (String[]) array, i, arrayList, arrayList2);
                    c832990WfG.LIZ = c832990WfG2;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            } else {
                c832990WfG = c832990WfG2;
            }
            if (arrayList5 != null) {
                Object[] array2 = arrayList5.toArray(new String[0]);
                if (array2 != null) {
                    C832990WfG c832990WfG4 = new C832990WfG(this, (String[]) array2, i, arrayList, arrayList2);
                    c832990WfG4.LIZ = c832990WfG;
                    c832990WfG = c832990WfG4;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            }
            if (arrayList4 != null) {
                Object[] array3 = arrayList4.toArray(new String[0]);
                if (array3 != null) {
                    C832990WfG c832990WfG5 = new C832990WfG(this, (String[]) array3, i, arrayList, arrayList2);
                    c832990WfG5.LIZ = c832990WfG;
                    c832990WfG = c832990WfG5;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            }
            if (arrayList3 != null) {
                Object[] array4 = arrayList3.toArray(new String[0]);
                if (array4 != null) {
                    C832990WfG c832990WfG6 = new C832990WfG(this, (String[]) array4, i, arrayList, arrayList2);
                    c832990WfG6.LIZ = c832990WfG;
                    c832990WfG = c832990WfG6;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            }
            this.g = c832990WfG;
            if (c832990WfG != null) {
                c832990WfG.LIZ(this.c);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("permissionNullOrRequestCodeFinish,");
        sb.append(this.b);
        PermissionKeeperUtil.LIZLLL(StringBuilderCache.release(sb));
        finish();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), RequestPermissionActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) throws JSONException {
        String str;
        boolean z;
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-activity");
        }
        PermissionVerifySystem.Companion.LIZ();
        if (iArr.length != 0 && strArr.length != 0) {
            int length = strArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                String str2 = strArr[i2];
                int i4 = i3 + 1;
                if (iArr[i3] == -1) {
                    z = true;
                } else {
                    z = false;
                }
                if (PermissionKeeperUtil.LIZ == null) {
                    PermissionKeeperUtil.LIZ = C1243490iM4.LIZJ().LIZ(1, TMEnv.LJ, "timon_permission_preferences");
                }
                InterfaceC832770Weu interfaceC832770Weu = PermissionKeeperUtil.LIZ;
                if (interfaceC832770Weu != null) {
                    interfaceC832770Weu.putBoolean(str2, z);
                }
                this.f8120m.put(str2, Boolean.TRUE);
                boolean z2 = PermissionKeeperManager.LIZ;
                PermissionKeeperManager.LIZLLL(iArr[i3], "ScenePermissionSystemRequestDialog", this.c, str2);
                i2++;
                i3 = i4;
            }
            String string = Arrays.toString(strArr);
            Intrinsics.checkNotNullExpressionValue(string, "java.util.Arrays.toString(this)");
            String string2 = Arrays.toString(iArr);
            Intrinsics.checkNotNullExpressionValue(string2, "java.util.Arrays.toString(this)");
            C1243720iMR.LJ("permission_keeper_log", O.C("onRequestPermissionResult: ", string, ", ", string2));
        }
        LIZ(i, strArr, iArr);
        int i5 = this.d;
        String[] strArr2 = this.a;
        String str3 = this.c;
        String str4 = this.f;
        String str5 = this.e;
        int length2 = iArr.length;
        int i6 = 0;
        while (true) {
            if (i6 < length2) {
                if (iArr[i6] == 0) {
                    i6++;
                } else {
                    str = "denied";
                    break;
                }
            } else {
                str = "granted";
                break;
            }
        }
        PermissionEventReporter.LIZJ(i5, strArr2, str5, str3, str4, "system", str);
    }

    public final void LIZ(int i, String[] strArr, int[] iArr) throws JSONException {
        boolean z;
        int i2;
        int iCheckSelfPermission;
        ApplicationInfo applicationInfo;
        LinearLayout linearLayout = this.n;
        if (linearLayout != null) {
            linearLayout.clearAnimation();
        }
        LinearLayout linearLayout2 = this.n;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        C833010WfI c833010WfI = this.j;
        if (c833010WfI != null) {
            PermissionKeeperUtil.LIZLLL("dismissPopup");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c833010WfI);
        }
        Dialog dialog = this.k;
        if (dialog != null) {
            dialog.dismiss();
        }
        if (i != this.b) {
            return;
        }
        C832990WfG c832990WfG = this.g;
        C832990WfG c832990WfG2 = null;
        if (c832990WfG != null) {
            String str = this.c;
            int length = strArr.length;
            int i3 = 0;
            while (true) {
                z = true;
                if (i3 >= length) {
                    break;
                }
                c832990WfG.LJ.add(strArr[i3]);
                c832990WfG.LJFF.add(Integer.valueOf(iArr[i3]));
                if (str.length() > 0) {
                    RequestPermissionActivity requestPermissionActivity = c832990WfG.LIZIZ;
                    String str2 = strArr[i3];
                    int i4 = iArr[i3];
                    requestPermissionActivity.getClass();
                    boolean z2 = PermissionKeeperManager.LIZ;
                    if (i4 != 0) {
                        z = false;
                    }
                    PermissionKeeperManager.LJ(str, str2, z, false);
                }
                i3++;
            }
            int length2 = strArr.length;
            int i5 = 0;
            while (true) {
                if (i5 >= length2) {
                    break;
                }
                if (ArraysKt___ArraysKt.contains(new String[]{"android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_IMAGES"}, strArr[i5])) {
                    if (!ArraysKt___ArraysKt.contains(strArr, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
                        Application application = TMEnv.LJ;
                        if (application != null && (applicationInfo = application.getApplicationInfo()) != null) {
                            i2 = applicationInfo.targetSdkVersion;
                        } else {
                            i2 = 0;
                        }
                        if (Build.VERSION.SDK_INT >= 34 && i2 >= 33) {
                            RequestPermissionActivity requestPermissionActivity2 = c832990WfG.LIZIZ;
                            Application application2 = TMEnv.LJ;
                            if (application2 != null) {
                                String str3 = C0WGJ.LIZ;
                                iCheckSelfPermission = application2.checkSelfPermission("android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
                            } else {
                                iCheckSelfPermission = 0;
                            }
                            requestPermissionActivity2.getClass();
                            boolean z3 = PermissionKeeperManager.LIZ;
                            if (iCheckSelfPermission != 0) {
                                z = false;
                            }
                            PermissionKeeperManager.LJ(str, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED", z, false);
                        }
                    }
                } else {
                    i5++;
                }
            }
            C832990WfG c832990WfG3 = c832990WfG.LIZ;
            if (c832990WfG3 == null) {
                RequestPermissionActivity requestPermissionActivity3 = c832990WfG.LIZIZ;
                int i6 = c832990WfG.LIZLLL;
                Object[] array = c832990WfG.LJ.toArray(new String[0]);
                if (array != null) {
                    String[] strArr2 = (String[]) array;
                    int[] intArray = CollectionsKt___CollectionsKt.toIntArray(c832990WfG.LJFF);
                    requestPermissionActivity3.getClass();
                    String strRelease = "";
                    for (String str4 : strArr2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strRelease);
                        sb.append(str4);
                        sb.append(',');
                        strRelease = StringBuilderCache.release(sb);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("endRequestPermission,");
                    sb2.append(strRelease);
                    PermissionKeeperUtil.LIZLLL(StringBuilderCache.release(sb2));
                    requestPermissionActivity3.l = intArray;
                    requestPermissionActivity3.b = i6;
                    requestPermissionActivity3.a = strArr2;
                    C833010WfI c833010WfI2 = requestPermissionActivity3.j;
                    if (c833010WfI2 != null) {
                        PermissionKeeperUtil.LIZLLL("dismissPopup");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c833010WfI2);
                    }
                    requestPermissionActivity3.j = null;
                    Dialog dialog2 = requestPermissionActivity3.k;
                    if (dialog2 != null) {
                        dialog2.dismiss();
                    }
                    requestPermissionActivity3.k = null;
                    requestPermissionActivity3.finish();
                    for (InterfaceC832960WfD interfaceC832960WfD : PermissionKeeperManager.LJFF) {
                        if (interfaceC832960WfD.LIZ(i6)) {
                            interfaceC832960WfD.LIZIZ();
                        }
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                }
            } else {
                c832990WfG3.LIZ(str);
            }
            c832990WfG2 = c832990WfG.LIZ;
        }
        this.g = c832990WfG2;
    }
}
