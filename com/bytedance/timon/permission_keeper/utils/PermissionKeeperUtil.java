package com.bytedance.timon.permission_keeper.utils;

import X.C0WGJ;
import X.C1243720iMR;
import X.C832920Wf9;
import X.C832930WfA;
import X.InterfaceC832770Weu;
import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.permission_keeper.manager.PermissionKeeperManager;
import com.bytedance.timonbase.utils.TMThreadUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class PermissionKeeperUtil {
    public static InterfaceC832770Weu LIZ;

    public static String LIZJ(String str) {
        return PermissionKeeperManager.LJIIJJI.get(str);
    }

    public static void LIZLLL(String str) {
        try {
            C1243720iMR.LJ("permission_keeper_log", str);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.tim.permission_keeper.ut.PermissionKeeperUtil", "i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static boolean LJ(String[] strArr) {
        for (String str : strArr) {
            if (LIZIZ(str, "") != null) {
                return true;
            }
        }
        return false;
    }

    public static String LIZ(String str) {
        List<C832920Wf9> listLJIIIZ;
        Object next;
        boolean z;
        String strInvoke = PermissionKeeperManager.LJIIIIZZ.invoke();
        C832930WfA c832930WfA = PermissionKeeperManager.LJIIJ;
        if (c832930WfA == null || (listLJIIIZ = c832930WfA.LJIIIZ()) == null) {
            return null;
        }
        Iterator<T> it = listLJIIIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C832920Wf9 c832920Wf9 = (C832920Wf9) next;
                if ((!c832920Wf9.LIZLLL().isEmpty()) && !c832920Wf9.LIZLLL().contains("*") && !c832920Wf9.LIZLLL().contains(strInvoke)) {
                    z = false;
                } else {
                    z = true;
                }
                if (!c832920Wf9.LJI().isEmpty()) {
                    if (z && CollectionsKt___CollectionsKt.contains(c832920Wf9.LJI(), str)) {
                        break;
                    }
                } else if (z) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C832920Wf9 c832920Wf92 = (C832920Wf9) next;
        if (c832920Wf92 == null) {
            return null;
        }
        return c832920Wf92.LIZIZ();
    }

    public static String LIZIZ(String str, String str2) {
        boolean z;
        Map<String, String> mapLJ;
        String str3;
        C832930WfA c832930WfA;
        List<C832920Wf9> listLJIIIZ;
        Object next;
        Map<String, String> mapLIZ;
        String str4;
        if (str2.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && (c832930WfA = PermissionKeeperManager.LJIIJ) != null && (listLJIIIZ = c832930WfA.LJIIIZ()) != null) {
            Iterator<T> it = listLJIIIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C832920Wf9) next).LIZIZ(), str2)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C832920Wf9 c832920Wf9 = (C832920Wf9) next;
            if (c832920Wf9 != null && (mapLIZ = c832920Wf9.LIZ()) != null && (str4 = mapLIZ.get(str)) != null) {
                return str4;
            }
        }
        C832930WfA c832930WfA2 = PermissionKeeperManager.LJIIJ;
        if (c832930WfA2 == null || (mapLJ = c832930WfA2.LJ()) == null || (str3 = mapLJ.get(str)) == null) {
            return PermissionKeeperManager.LJIIL.get(str);
        }
        return str3;
    }

    public static void LJFF(Activity activity, String[] strArr, int[] iArr) throws JSONException {
        String string;
        Bundle extras;
        Bundle extras2;
        String string2;
        Uri data;
        try {
            if (strArr.length == iArr.length && strArr.length != 0 && activity != null) {
                int length = strArr.length;
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("permission_name", strArr[i]);
                    jSONObject.put("container_name", activity.getClass().getName());
                    jSONObject.put("scene_switch_status", PermissionKeeperManager.LJ);
                    Intent intent = activity.getIntent();
                    String string3 = null;
                    if (intent != null && (data = intent.getData()) != null) {
                        string = data.toString();
                    } else {
                        string = null;
                    }
                    jSONObject.put("container_data_name", string);
                    Intent intent2 = activity.getIntent();
                    if (intent2 != null && (extras2 = intent2.getExtras()) != null && (string2 = extras2.getString("url")) != null) {
                        string3 = string2;
                    } else {
                        Intent intent3 = activity.getIntent();
                        if (intent3 != null && (extras = intent3.getExtras()) != null) {
                            string3 = extras.getString("surl");
                        }
                    }
                    jSONObject.put("container_url_name", string3);
                    if (iArr[i] != -1) {
                        jSONObject.put("permission_result", 0);
                    } else {
                        String str = C0WGJ.LIZ;
                        if (activity.shouldShowRequestPermissionRationale(strArr[i])) {
                            jSONObject.put("permission_result", 1);
                        } else {
                            jSONObject.put("permission_result", 2);
                        }
                    }
                    Lazy lazy = TMThreadUtils.LIZ;
                    TMThreadUtils.LIZ(new ALambdaS851S0100000_20(jSONObject, 227));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.permission_keeper.ut.PermissionKeeperUtil", "reportPermissionResultAppLog", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJI(String[] strArr, int[] iArr, Fragment fragment) throws JSONException {
        String string;
        Intent intent;
        Bundle extras;
        Intent intent2;
        Bundle extras2;
        String string2;
        Intent intent3;
        Uri data;
        try {
            if (strArr.length == iArr.length && strArr.length != 0 && fragment != null) {
                int length = strArr.length;
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("permission_name", strArr[i]);
                    jSONObject.put("container_name", fragment.getActivity().getClass().getName());
                    jSONObject.put("scene_switch_status", PermissionKeeperManager.LJ);
                    Activity activity = fragment.getActivity();
                    String string3 = null;
                    if (activity != null && (intent3 = activity.getIntent()) != null && (data = intent3.getData()) != null) {
                        string = data.toString();
                    } else {
                        string = null;
                    }
                    jSONObject.put("container_data_name", string);
                    Activity activity2 = fragment.getActivity();
                    if (activity2 != null && (intent2 = activity2.getIntent()) != null && (extras2 = intent2.getExtras()) != null && (string2 = extras2.getString("url")) != null) {
                        string3 = string2;
                    } else {
                        Activity activity3 = fragment.getActivity();
                        if (activity3 != null && (intent = activity3.getIntent()) != null && (extras = intent.getExtras()) != null) {
                            string3 = extras.getString("surl");
                        }
                    }
                    jSONObject.put("container_url_name", string3);
                    if (iArr[i] != -1) {
                        jSONObject.put("permission_result", 0);
                    } else {
                        String str = C0WGJ.LIZ;
                        if (fragment.shouldShowRequestPermissionRationale(strArr[i])) {
                            jSONObject.put("permission_result", 1);
                        } else {
                            jSONObject.put("permission_result", 2);
                        }
                    }
                    Lazy lazy = TMThreadUtils.LIZ;
                    TMThreadUtils.LIZ(new ALambdaS851S0100000_20(jSONObject, 228));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.tim.permission_keeper.ut.PermissionKeeperUtil", "reportPermissionResultAppLog", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
