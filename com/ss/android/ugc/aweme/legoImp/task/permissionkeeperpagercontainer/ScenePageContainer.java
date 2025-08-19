package com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer;

import X.C18QK;
import X.C18QP;
import X.C8299035y;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.permission_keeper.PermissionKeeperBusinessService;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainer;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes40.dex */
public final class ScenePageContainer {
    public static C8299035y LJ;
    public static boolean LJI;
    public static final ScenePageContainer LIZ = new ScenePageContainer();
    public static volatile String LIZIZ = "";
    public static volatile String LIZJ = "";
    public static final HashMap<String, String> LIZLLL = new HashMap<>();
    public static String LJFF = "";
    public static final HashMap<String, Boolean> LJII = new HashMap<>();
    public static final HashMap<String, String> LJIIIIZZ = new HashMap<>();
    public static final C18QK LJIIIZ = new Application.ActivityLifecycleCallbacks() { // from class: X.18QK
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(outState, "outState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            String strValueOf = String.valueOf(System.identityHashCode(activity));
            HashMap<String, String> map = ScenePageContainer.LIZLLL;
            if (map.containsKey(strValueOf)) {
                map.remove(strValueOf);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            List<C01NN> listLIZ;
            Intrinsics.checkNotNullParameter(activity, "activity");
            String name = activity.getClass().getName();
            C8299035y c8299035yLIZ = ScenePageContainer.LIZ.LIZ();
            if (c8299035yLIZ != null && (listLIZ = c8299035yLIZ.LIZ()) != null) {
                Iterator<T> it = listLIZ.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((C01NN) it.next()).LIZ(), name)) {
                        return;
                    }
                }
            }
            if (!Intrinsics.areEqual(ScenePageContainer.LJFF, "") && Intrinsics.areEqual(ScenePageContainer.LJFF, ScenePageContainer.LIZIZ)) {
                ScenePageContainer.LJFF = "";
                if (PermissionKeeperBusinessService.LIZ().LJJIIJZLJL("android.permission.ACCESS_FINE_LOCATION") == -1) {
                    ScenePageContainer.LJI = true;
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            List<C18QL> listLIZJ;
            String string;
            List<String> listLIZ;
            String string2;
            List<C01NN> listLIZ2;
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (ScenePageContainer.LJI) {
                ScenePageContainer.LJI = false;
                ScenePageContainer.LIZ.getClass();
                String strLJI = PermissionKeeperBusinessService.LIZ().LJI(null);
                if (strLJI != null) {
                    int iLJJIZ = PermissionKeeperBusinessService.LIZ().LJJIZ(strLJI, "android.permission.ACCESS_FINE_LOCATION");
                    if (PermissionKeeperBusinessService.LIZ().LJJIIJZLJL("android.permission.ACCESS_FINE_LOCATION") == 0 && iLJJIZ == -1) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_privacy_PermissionLancet_requestPermissionsActivity(activity, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, 0);
                    }
                }
            }
            String name = activity.getClass().getName();
            C8299035y c8299035yLIZ = ScenePageContainer.LIZ.LIZ();
            if (c8299035yLIZ != null && (listLIZ2 = c8299035yLIZ.LIZ()) != null) {
                Iterator<T> it = listLIZ2.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((C01NN) it.next()).LIZ(), name)) {
                        return;
                    }
                }
            }
            Intent intent = activity.getIntent();
            String strValueOf = String.valueOf(System.identityHashCode(activity));
            ScenePageContainer scenePageContainer = ScenePageContainer.LIZ;
            if (scenePageContainer.LIZ() != null) {
                HashMap<String, String> map = ScenePageContainer.LIZLLL;
                if (map.get(strValueOf) != null) {
                    String str = map.get(strValueOf);
                    if (str == null) {
                        Intrinsics.checkNotNull(name);
                    } else {
                        name = str;
                    }
                    ScenePageContainer.LIZIZ = name;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("currentPageName: ");
                    sb.append(ScenePageContainer.LIZIZ);
                    ALog.i("Timon_scenePageContainer", StringBuilderCache.release(sb));
                    return;
                }
                C8299035y c8299035yLIZ2 = scenePageContainer.LIZ();
                if (c8299035yLIZ2 != null && (listLIZJ = c8299035yLIZ2.LIZJ()) != null) {
                    for (C18QL c18ql : listLIZJ) {
                        if (Intrinsics.areEqual(c18ql.LJ(), name) && (c18ql.LIZLLL() == null || (c18ql.LIZLLL() != null && (c18ql.LIZLLL().contains(ScenePageContainer.LIZIZ) || CollectionsKt___CollectionsKt.contains(c18ql.LIZLLL(), ScenePageContainer.LJIIIIZZ.get(ScenePageContainer.LIZIZ)) || c18ql.LIZLLL().contains(ScenePageContainer.LIZJ))))) {
                            if (c18ql.LIZIZ() == null && c18ql.LIZ() == null) {
                                if (c18ql.LJFF() != null) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(name);
                                    sb2.append('.');
                                    sb2.append(c18ql.LJFF());
                                    name = StringBuilderCache.release(sb2);
                                } else {
                                    Intrinsics.checkNotNull(name);
                                }
                                ScenePageContainer.LIZIZ = name;
                            } else {
                                Bundle extras = intent.getExtras();
                                List<String> listLIZJ2 = c18ql.LIZJ();
                                if (listLIZJ2 != null) {
                                    for (String str2 : listLIZJ2) {
                                        if (extras != null && (string2 = extras.getString(str2)) != null && c18ql.LIZIZ() != null) {
                                            Iterator<T> it2 = c18ql.LIZIZ().iterator();
                                            while (it2.hasNext()) {
                                                if (StringsKt__StringsKt.contains$default((CharSequence) string2, (CharSequence) it2.next(), false, 2, (Object) null)) {
                                                    if (c18ql.LJFF() != null) {
                                                        StringBuilder sb3 = StringBuilderCache.get();
                                                        sb3.append(name);
                                                        sb3.append('.');
                                                        sb3.append(c18ql.LJFF());
                                                        name = StringBuilderCache.release(sb3);
                                                    } else {
                                                        Intrinsics.checkNotNull(name);
                                                    }
                                                    ScenePageContainer.LIZIZ = name;
                                                }
                                            }
                                        }
                                    }
                                }
                                Uri data = intent.getData();
                                if (data != null && (string = data.toString()) != null && (listLIZ = c18ql.LIZ()) != null) {
                                    Iterator<T> it3 = listLIZ.iterator();
                                    while (it3.hasNext()) {
                                        if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) it3.next(), false, 2, (Object) null)) {
                                            if (c18ql.LJFF() != null) {
                                                StringBuilder sb4 = StringBuilderCache.get();
                                                sb4.append(name);
                                                sb4.append('.');
                                                sb4.append(c18ql.LJFF());
                                                name = StringBuilderCache.release(sb4);
                                            } else {
                                                Intrinsics.checkNotNull(name);
                                            }
                                            ScenePageContainer.LIZIZ = name;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    Intrinsics.checkNotNull(name);
                    ScenePageContainer.LIZIZ = name;
                } else {
                    Intrinsics.checkNotNull(name);
                    ScenePageContainer.LIZIZ = name;
                }
            } else {
                Intrinsics.checkNotNull(name);
                ScenePageContainer.LIZIZ = name;
            }
            ScenePageContainer.LIZLLL.put(strValueOf, ScenePageContainer.LIZIZ);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("currentPageName: ");
            sb5.append(ScenePageContainer.LIZIZ);
            ALog.i("Timon_scenePageContainer", StringBuilderCache.release(sb5));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            List<C18QL> listLIZJ;
            String string;
            List<String> listLIZ;
            String string2;
            List<C01NN> listLIZ2;
            Intrinsics.checkNotNullParameter(activity, "activity");
            String name = activity.getClass().getName();
            C8299035y c8299035yLIZ = ScenePageContainer.LIZ.LIZ();
            if (c8299035yLIZ != null && (listLIZ2 = c8299035yLIZ.LIZ()) != null) {
                Iterator<T> it = listLIZ2.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((C01NN) it.next()).LIZ(), name)) {
                        return;
                    }
                }
            }
            Intent intent = activity.getIntent();
            String strValueOf = String.valueOf(System.identityHashCode(activity));
            ScenePageContainer scenePageContainer = ScenePageContainer.LIZ;
            if (scenePageContainer.LIZ() != null) {
                HashMap<String, String> map = ScenePageContainer.LIZLLL;
                if (map.get(strValueOf) != null) {
                    String str = map.get(strValueOf);
                    if (str == null) {
                        Intrinsics.checkNotNull(name);
                    } else {
                        name = str;
                    }
                    ScenePageContainer.LIZIZ = name;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("currentPageName: ");
                    sb.append(ScenePageContainer.LIZIZ);
                    ALog.i("Timon_scenePageContainer", StringBuilderCache.release(sb));
                    return;
                }
                C8299035y c8299035yLIZ2 = scenePageContainer.LIZ();
                if (c8299035yLIZ2 != null && (listLIZJ = c8299035yLIZ2.LIZJ()) != null) {
                    for (C18QL c18ql : listLIZJ) {
                        if (Intrinsics.areEqual(c18ql.LJ(), name) && (c18ql.LIZLLL() == null || (c18ql.LIZLLL() != null && (c18ql.LIZLLL().contains(ScenePageContainer.LIZIZ) || CollectionsKt___CollectionsKt.contains(c18ql.LIZLLL(), ScenePageContainer.LJIIIIZZ.get(ScenePageContainer.LIZIZ)) || c18ql.LIZLLL().contains(ScenePageContainer.LIZJ))))) {
                            if (c18ql.LIZIZ() == null && c18ql.LIZ() == null) {
                                if (c18ql.LJFF() != null) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(name);
                                    sb2.append('.');
                                    sb2.append(c18ql.LJFF());
                                    name = StringBuilderCache.release(sb2);
                                } else {
                                    Intrinsics.checkNotNull(name);
                                }
                                ScenePageContainer.LIZIZ = name;
                            } else {
                                Bundle extras = intent.getExtras();
                                List<String> listLIZJ2 = c18ql.LIZJ();
                                if (listLIZJ2 != null) {
                                    for (String str2 : listLIZJ2) {
                                        if (extras != null && (string2 = extras.getString(str2)) != null && c18ql.LIZIZ() != null) {
                                            Iterator<T> it2 = c18ql.LIZIZ().iterator();
                                            while (it2.hasNext()) {
                                                if (StringsKt__StringsKt.contains$default((CharSequence) string2, (CharSequence) it2.next(), false, 2, (Object) null)) {
                                                    if (c18ql.LJFF() != null) {
                                                        StringBuilder sb3 = StringBuilderCache.get();
                                                        sb3.append(name);
                                                        sb3.append('.');
                                                        sb3.append(c18ql.LJFF());
                                                        name = StringBuilderCache.release(sb3);
                                                    } else {
                                                        Intrinsics.checkNotNull(name);
                                                    }
                                                    ScenePageContainer.LIZIZ = name;
                                                }
                                            }
                                        }
                                    }
                                }
                                Uri data = intent.getData();
                                if (data != null && (string = data.toString()) != null && (listLIZ = c18ql.LIZ()) != null) {
                                    Iterator<T> it3 = listLIZ.iterator();
                                    while (it3.hasNext()) {
                                        if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) it3.next(), false, 2, (Object) null)) {
                                            if (c18ql.LJFF() != null) {
                                                StringBuilder sb4 = StringBuilderCache.get();
                                                sb4.append(name);
                                                sb4.append('.');
                                                sb4.append(c18ql.LJFF());
                                                name = StringBuilderCache.release(sb4);
                                            } else {
                                                Intrinsics.checkNotNull(name);
                                            }
                                            ScenePageContainer.LIZIZ = name;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    Intrinsics.checkNotNull(name);
                    ScenePageContainer.LIZIZ = name;
                } else {
                    Intrinsics.checkNotNull(name);
                    ScenePageContainer.LIZIZ = name;
                }
            } else {
                Intrinsics.checkNotNull(name);
                ScenePageContainer.LIZIZ = name;
            }
            ScenePageContainer.LIZLLL.put(strValueOf, ScenePageContainer.LIZIZ);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("currentPageName: ");
            sb5.append(ScenePageContainer.LIZIZ);
            ALog.i("Timon_scenePageContainer", StringBuilderCache.release(sb5));
        }
    };

    public final synchronized C8299035y LIZ() {
        return LJ;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onConfirmPrivacyDialog(C18QP event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventBusWrapper.unregister(this);
        ThreadPoolHelper.getBackgroundExecutor().execute(new Runnable() { // from class: X.18QM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    JsonObject jsonObject = C3054010f.LIZ;
                    if (jsonObject != null) {
                        Gson gson = new Gson();
                        ScenePageContainer scenePageContainer = ScenePageContainer.LIZ;
                        Object objFromJson = gson.fromJson((JsonElement) jsonObject, (Class<Object>) C8299035y.class);
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        C8299035y c8299035y = (C8299035y) objFromJson;
                        synchronized (scenePageContainer) {
                            ScenePageContainer.LJ = c8299035y;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.per4.ScenePageContainer$onConfirmPrivacyDialog$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("Timon_scenePageContainer", e.getMessage());
                }
            }
        });
    }

    public static void LIZJ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (Intrinsics.areEqual(LIZJ, name)) {
            LIZJ = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currentFragmentName: ");
        sb.append(LIZJ);
        ALog.i("Timon_scenePageContainer", StringBuilderCache.release(sb));
    }

    public static void LIZLLL(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!Intrinsics.areEqual(LIZJ, name)) {
            LIZJ = name;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currentFragmentName: ");
        sb.append(LIZJ);
        ALog.i("Timon_scenePageContainer", StringBuilderCache.release(sb));
    }

    public static JsonObject LIZIZ(Application application) throws IOException {
        InputStream inputStreamOpen;
        AssetManager assets;
        try {
            Resources resources = application.getResources();
            if (resources != null && (assets = resources.getAssets()) != null) {
                inputStreamOpen = assets.open("scene_page_container.json");
            } else {
                inputStreamOpen = null;
            }
            String text = TextStreamsKt.readText(new BufferedReader(new InputStreamReader(inputStreamOpen)));
            if (TextUtils.isEmpty(text)) {
                return null;
            }
            return GsonProtectorUtils.parse(new JsonParser(), text).getAsJsonObject();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.per4.sce2", "gconfloccon", "java/io/IOException", ProfileManager.VERSION);
            return null;
        }
    }

    @JvmStatic
    public static final void tryActiveSceneDialogSupplementAbility(Intent intent, Activity activity) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (activity == null) {
            return;
        }
        String name = activity.getClass().getName();
        if (!Intrinsics.areEqual(name, LIZIZ) || !StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "com.tt.miniapphost.placeholder", false, 2, (Object) null)) {
            return;
        }
        if (!Intrinsics.areEqual(intent.getAction(), "android.settings.APPLICATION_DETAILS_SETTINGS") && !Intrinsics.areEqual(intent.getAction(), "android.settings.LOCATION_SOURCE_SETTINGS") && !Intrinsics.areEqual(intent.getAction(), "miui.intent.action.APP_PERM_EDITOR") && !Intrinsics.areEqual(intent.getAction(), "com.meizu.safe.security.SHOW_APPSEC")) {
            ComponentName component = intent.getComponent();
            if (component != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("action: ");
                sb.append(component.getClassName());
                ALog.i("openSettingActivity", StringBuilderCache.release(sb));
                String className = component.getClassName();
                Intrinsics.checkNotNullExpressionValue(className, "getClassName(...)");
                switch (className.hashCode()) {
                    case -644823225:
                        if (!className.equals("com.sec.android.app.cm.ui.CMApplicationListActivity")) {
                            return;
                        }
                        break;
                    case -630386324:
                        if (!className.equals("com.vivo.permissionmanager.activity.PurviewTabActivity")) {
                            return;
                        }
                        break;
                    case -347181517:
                        if (!className.equals("com.vivo.permissionmanager.activity.SoftPermissionDetailActivity")) {
                            return;
                        }
                        break;
                    case -276822771:
                        if (!className.equals("com.iqoo.secure.safeguard.SoftPermissionDetailActivity")) {
                            return;
                        }
                        break;
                    case 164581382:
                        if (!className.equals("com.coloros.safecenter.permission.PermissionManagerActivity")) {
                            return;
                        }
                        break;
                    case 500820051:
                        if (!className.equals("com.android.packageinstaller.permission.ui.ManagePermissionsActivity")) {
                            return;
                        }
                        break;
                    case 1258937076:
                        if (!className.equals("com.coloros.safecenter.permission.PermissionAppAllPermissionActivity")) {
                            return;
                        }
                        break;
                    case 1535820958:
                        if (!className.equals("com.miui.permcenter.permissions.PermissionsEditorActivity")) {
                            return;
                        }
                        break;
                    case 1894591928:
                        if (!className.equals("com.huawei.permissionmanager.ui.MainActivity")) {
                            return;
                        }
                        break;
                    default:
                        return;
                }
                String name2 = activity.getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                LJFF = name2;
                return;
            }
            return;
        }
        String name3 = activity.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
        LJFF = name3;
    }
}
