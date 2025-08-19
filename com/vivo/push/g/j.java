package com.vivo.push.g;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;

/* loaded from: classes43.dex */
public final class j extends com.vivo.push.s {
    public CallbackRunnable _d_p;

    public j(com.vivo.push.v vVar) {
        super(vVar);
    }

    public static List<ResolveInfo> c(Context context) {
        List<ResolveInfo> listQueryBroadcastReceivers;
        Intent intent = new Intent("com.vivo.pushservice.action.RECEIVE");
        intent.setPackage(context.getPackageName());
        try {
            listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 576);
        } catch (Exception unused) {
            listQueryBroadcastReceivers = null;
        }
        if (listQueryBroadcastReceivers == null || listQueryBroadcastReceivers.size() <= 0) {
            Intent intent2 = new Intent("com.vivo.pushclient.action.RECEIVE");
            intent2.setPackage(context.getPackageName());
            try {
                return context.getPackageManager().queryBroadcastReceivers(intent2, 576);
            } catch (Exception unused2) {
                return listQueryBroadcastReceivers;
            }
        }
        return listQueryBroadcastReceivers;
    }

    public static boolean a(Context context) {
        Intent intent = new Intent("com.vivo.pushservice.action.PUSH_SERVICE");
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 576);
        if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
            PackageManager packageManager = context.getPackageManager();
            ComponentName componentName = new ComponentName(context, listQueryIntentServices.get(0).serviceInfo.name);
            if (packageManager.getComponentEnabledSetting(componentName) != 1) {
                packageManager.setComponentEnabledSetting(componentName, 1, 1);
                com.vivo.push.util.t.d("OnChangePushStatusTask", "enableService push service.");
                return true;
            }
            com.vivo.push.util.t.d("OnChangePushStatusTask", "push service has enabled");
            return false;
        }
        com.vivo.push.util.t.a("OnChangePushStatusTask", "enableService error: can not find push service.");
        return false;
    }

    public static boolean b(Context context) {
        Intent intent = new Intent("com.vivo.pushservice.action.PUSH_SERVICE");
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 576);
        if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
            PackageManager packageManager = context.getPackageManager();
            ComponentName componentName = new ComponentName(context, listQueryIntentServices.get(0).serviceInfo.name);
            if (packageManager.getComponentEnabledSetting(componentName) != 2) {
                packageManager.setComponentEnabledSetting(componentName, 2, 1);
                com.vivo.push.util.t.d("OnChangePushStatusTask", "disableService push service.");
                return true;
            }
            com.vivo.push.util.t.d("OnChangePushStatusTask", "push service has disabled");
            return false;
        }
        com.vivo.push.util.t.a("OnChangePushStatusTask", "disableService error: can not find push service.");
        return false;
    }

    @Override // com.vivo.push.s
    public final void a(com.vivo.push.v vVar) {
        if (this.a.getPackageName().equals(com.vivo.push.util.z.a(this.a))) {
            return;
        }
        com.vivo.push.b.j jVar = (com.vivo.push.b.j) vVar;
        int iD = jVar.d();
        int iE = jVar.e();
        com.vivo.push.util.t.d("OnChangePushStatusTask", "OnChangePushStatusTask serviceStatus is " + iD + " ; receiverStatus is " + iE);
        if (iD == 2) {
            b(this.a);
        } else if (iD == 1) {
            a(this.a);
        } else if (iD == 0) {
            Context context = this.a;
            Intent intent = new Intent("com.vivo.pushservice.action.PUSH_SERVICE");
            intent.setPackage(context.getPackageName());
            List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 576);
            if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                PackageManager packageManager = context.getPackageManager();
                ComponentName componentName = new ComponentName(context, listQueryIntentServices.get(0).serviceInfo.name);
                if (packageManager.getComponentEnabledSetting(componentName) != 0) {
                    packageManager.setComponentEnabledSetting(componentName, 0, 1);
                    com.vivo.push.util.t.d("OnChangePushStatusTask", "defaultService push service.");
                } else {
                    com.vivo.push.util.t.d("OnChangePushStatusTask", "push service has defaulted");
                }
            } else {
                com.vivo.push.util.t.a("OnChangePushStatusTask", "defaultService error: can not find push service.");
            }
        }
        if (iE == 2) {
            Context context2 = this.a;
            List<ResolveInfo> listC = c(context2);
            if (listC != null && listC.size() > 0) {
                String str = listC.get(0).activityInfo.name;
                if (TextUtils.isEmpty(str)) {
                    com.vivo.push.util.t.d("OnChangePushStatusTask", "disableReceiver error: className is null. ");
                    return;
                }
                PackageManager packageManager2 = context2.getPackageManager();
                ComponentName componentName2 = new ComponentName(context2, str);
                if (packageManager2.getComponentEnabledSetting(componentName2) != 2) {
                    packageManager2.setComponentEnabledSetting(componentName2, 2, 1);
                    com.vivo.push.util.t.d("OnChangePushStatusTask", "push service disableReceiver ");
                    return;
                } else {
                    com.vivo.push.util.t.d("OnChangePushStatusTask", "push service has disableReceiver ");
                    return;
                }
            }
            com.vivo.push.util.t.a("OnChangePushStatusTask", "disableReceiver error: can not find push service.");
            return;
        }
        if (iE == 1) {
            Context context3 = this.a;
            List<ResolveInfo> listC2 = c(context3);
            if (listC2 != null && listC2.size() > 0) {
                String str2 = listC2.get(0).activityInfo.name;
                if (TextUtils.isEmpty(str2)) {
                    com.vivo.push.util.t.d("OnChangePushStatusTask", "enableReceiver error: className is null. ");
                    return;
                }
                PackageManager packageManager3 = context3.getPackageManager();
                ComponentName componentName3 = new ComponentName(context3, str2);
                if (packageManager3.getComponentEnabledSetting(componentName3) != 1) {
                    packageManager3.setComponentEnabledSetting(componentName3, 1, 1);
                    com.vivo.push.util.t.d("OnChangePushStatusTask", "push service enableReceiver ");
                    return;
                } else {
                    com.vivo.push.util.t.d("OnChangePushStatusTask", "push service has enableReceiver ");
                    return;
                }
            }
            com.vivo.push.util.t.a("OnChangePushStatusTask", "enableReceiver error: can not find push service.");
            return;
        }
        if (iE == 0) {
            Context context4 = this.a;
            List<ResolveInfo> listC3 = c(context4);
            if (listC3 != null && listC3.size() > 0) {
                String str3 = listC3.get(0).activityInfo.name;
                if (TextUtils.isEmpty(str3)) {
                    com.vivo.push.util.t.d("OnChangePushStatusTask", "defaultReceiver error: className is null. ");
                    return;
                }
                PackageManager packageManager4 = context4.getPackageManager();
                ComponentName componentName4 = new ComponentName(context4, str3);
                if (packageManager4.getComponentEnabledSetting(componentName4) != 0) {
                    packageManager4.setComponentEnabledSetting(componentName4, 0, 1);
                    com.vivo.push.util.t.d("OnChangePushStatusTask", "push service defaultReceiver ");
                    return;
                } else {
                    com.vivo.push.util.t.d("OnChangePushStatusTask", "push service has defaulted");
                    return;
                }
            }
            com.vivo.push.util.t.a("OnChangePushStatusTask", "defaultReceiver error: can not find push service.");
        }
    }
}
