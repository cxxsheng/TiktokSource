package com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer;

import X.C1250870iXy;
import X.C18QJ;
import X.C18QP;
import X.C219000m9;
import X.C969340bDt;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.lite.AnnieXLiteFragment;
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
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainerNew;
import com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainerSettingsV2;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes40.dex */
public final class ScenePageContainerNew {
    public static C969340bDt LJIIIZ;
    public static List<String> LJIIJ;
    public static List<String> LJIIJJI;
    public static Map<String, List<String>> LJIIL;
    public static Map<String, Map<String, String>> LJIILIIL;
    public static Map<String, List<String>> LJIILJJIL;
    public static Map<String, List<String>> LJIILL;
    public static final ScenePageContainerNew LIZ = new ScenePageContainerNew();
    public static volatile String LIZIZ = "";
    public static String LIZJ = "";
    public static String LIZLLL = "";
    public static final String LJ = "DATA";
    public static final String LJFF = "default";
    public static volatile String LJI = "";
    public static final HashMap<String, String> LJII = new HashMap<>();
    public static final HashMap<String, String> LJIIIIZZ = new HashMap<>();
    public static String LJIILLIIL = "";
    public static volatile HashMap<String, ArrayList<C1250870iXy>> LJIIZILJ = new HashMap<>();
    public static final HashMap<String, C1250870iXy> LJIJ = new HashMap<>();
    public static final HashMap<String, Boolean> LJIJI = new HashMap<>();
    public static final HashMap<String, String> LJIJJ = new HashMap<>();
    public static final C18QJ LJIJJLI = new Application.ActivityLifecycleCallbacks() { // from class: X.18QJ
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
            HashMap<String, String> map = ScenePageContainerNew.LJII;
            if (map.containsKey(strValueOf)) {
                map.remove(strValueOf);
            }
            if (ScenePageContainerNew.LJIIZILJ.containsKey(strValueOf)) {
                ScenePageContainerNew.LJIIZILJ.remove(strValueOf);
            }
            if (Intrinsics.areEqual(ScenePageContainerNew.LIZLLL, strValueOf)) {
                String str = ScenePageContainerNew.LJIIIIZZ.get(strValueOf);
                if (str == null) {
                    str = "";
                }
                ScenePageContainerNew.LIZLLL = str;
            }
            ScenePageContainerNew.LJIIIIZZ.remove(strValueOf);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            String name = activity.getClass().getName();
            List<String> list = ScenePageContainerNew.LJIIJJI;
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(it.next(), name)) {
                        return;
                    }
                }
            }
            if (!Intrinsics.areEqual(ScenePageContainerNew.LJIILLIIL, "") && Intrinsics.areEqual(ScenePageContainerNew.LJIILLIIL, ScenePageContainerNew.LIZIZ)) {
                ScenePageContainerNew.LJIILLIIL = "";
                PermissionKeeperBusinessService.LIZ().LJJIIJZLJL("android.permission.ACCESS_FINE_LOCATION");
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:85:0x0248 A[EDGE_INSN: B:103:0x0248->B:85:0x0248 BREAK  A[LOOP:2: B:41:0x00c3->B:108:0x00c3]] */
        @Override // android.app.Application.ActivityLifecycleCallbacks
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onActivityResumed(android.app.Activity r14) {
            /*
                Method dump skipped, instructions count: 673
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C18QJ.onActivityResumed(android.app.Activity):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:85:0x0270  */
        @Override // android.app.Application.ActivityLifecycleCallbacks
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onActivityCreated(android.app.Activity r12, android.os.Bundle r13) {
            /*
                Method dump skipped, instructions count: 640
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C18QJ.onActivityCreated(android.app.Activity, android.os.Bundle):void");
        }
    };

    public static String LIZIZ() {
        String str;
        if (C219000m9.LIZ) {
            ArrayList<C1250870iXy> arrayList = LJIIZILJ.get(LIZJ);
            if (arrayList == null || arrayList.size() <= 0) {
                str = "";
            } else {
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    if (!arrayList.get(size).LIZLLL && arrayList.get(size).LJ && !arrayList.get(size).LJFF) {
                        if (StringsKt__StringsKt.contains$default((CharSequence) LJI, (CharSequence) arrayList.get(size).LIZ, false, 2, (Object) null)) {
                            str = LJI;
                        } else {
                            str = arrayList.get(size).LIZ;
                        }
                    }
                }
                str = "";
            }
        } else {
            str = LJI;
        }
        if (Intrinsics.areEqual(str, "")) {
            return LIZIZ;
        }
        return str;
    }

    public static String LIZLLL() {
        if (C219000m9.LIZ) {
            ArrayList<C1250870iXy> arrayList = LJIIZILJ.get(LIZLLL);
            if (arrayList != null && arrayList.size() > 0) {
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    if (arrayList.get(size).LJ && !arrayList.get(size).LJFF) {
                        return arrayList.get(size).LIZ;
                    }
                }
            }
            return "";
        }
        String str = LJIJJ.get(LIZIZ);
        if (str == null) {
            return "";
        }
        return str;
    }

    public static void LJIIIZ(String str) {
        LIZIZ = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currentPageName: ");
        sb.append(LIZIZ);
        ALog.i("Timon_scenePageContainerNew", StringBuilderCache.release(sb));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onConfirmPrivacyDialog(C18QP event) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventBusWrapper.unregister(this);
        ThreadPoolHelper.getBackgroundExecutor().execute(new Runnable() { // from class: X.18Q7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    ScenePageContainerSettingsV2.LIZ.getClass();
                    JsonObject jsonObject = (JsonObject) ScenePageContainerSettingsV2.LIZIZ.getValue();
                    if (jsonObject != null) {
                        Gson gson = new Gson();
                        ScenePageContainerNew scenePageContainerNew = ScenePageContainerNew.LIZ;
                        Object objFromJson = gson.fromJson((JsonElement) jsonObject, (Class<Object>) C969340bDt.class);
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        scenePageContainerNew.LJII((C969340bDt) objFromJson);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.per4.ScenePageContainerNew$onConfirmPrivacyDialog$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("Timon_scenePageContainerNew", e.getMessage());
                }
            }
        });
    }

    public static void LJI(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (StringsKt__StringsJVMKt.startsWith$default(LJI, name, false, 2, null)) {
            LJIIIIZZ("");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currentFragmentName: ");
        sb.append(LJI);
        ALog.i("Timon_scenePageContainerNew", StringBuilderCache.release(sb));
    }

    public static void LJIIIIZZ(String str) {
        if (!Intrinsics.areEqual(str, LJI)) {
            LJI = str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currentFragmentName: ");
        sb.append(LJI);
        ALog.i("Timon_scenePageContainerNew", StringBuilderCache.release(sb));
    }

    public static JsonObject LIZJ(Application application) throws IOException {
        InputStream inputStreamOpen;
        AssetManager assets;
        try {
            Resources resources = application.getResources();
            if (resources != null && (assets = resources.getAssets()) != null) {
                inputStreamOpen = assets.open("scene_page_container_new.json");
            } else {
                inputStreamOpen = null;
            }
            String text = TextStreamsKt.readText(new BufferedReader(new InputStreamReader(inputStreamOpen)));
            if (TextUtils.isEmpty(text)) {
                return null;
            }
            return GsonProtectorUtils.parse(new JsonParser(), text).getAsJsonObject();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.per4.sce1", "gconfloccon", "java/io/IOException", ProfileManager.VERSION);
            return null;
        }
    }

    public static String LJ(String str) {
        int i;
        int i2;
        try {
            String strDecode = URLDecoder.decode(str);
            strDecode.toString();
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strDecode, "surl=", 0, false, 6, (Object) null);
            int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) strDecode, "template.js", iIndexOf$default, false, 4, (Object) null);
            if (iIndexOf$default == -1 || iIndexOf$default2 == -1 || (i = iIndexOf$default + 5) > strDecode.length() - 1 || (i2 = iIndexOf$default2 + 11) > strDecode.length() - 1) {
                return null;
            }
            return strDecode.subSequence(i, i2).toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.per4.sce1", "gsur2fd", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static String LJFF(String str) {
        int i;
        try {
            String strDecode = URLDecoder.decode(str);
            strDecode.toString();
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strDecode, "url=", 0, false, 6, (Object) null);
            int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) strDecode, "?", iIndexOf$default, false, 4, (Object) null);
            if (iIndexOf$default == -1 || iIndexOf$default2 == -1 || (i = iIndexOf$default + 4) > strDecode.length() - 1 || iIndexOf$default2 > strDecode.length() - 1) {
                return null;
            }
            return strDecode.subSequence(i, iIndexOf$default2).toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.per4.sce1", "gurfd", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @JvmStatic
    public static final void LJIIJJI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (Intrinsics.areEqual(fragment.getClass().getName(), "com.bytedance.android.anniex.lite.AnnieXLiteFragment") || Intrinsics.areEqual(fragment.getClass().getName(), "com.bytedance.android.anniex.container.ui.AnnieXFragment")) {
            try {
                LJIJJ.put(LIZIZ, LJI);
                ScenePageContainerNew scenePageContainerNew = LIZ;
                String name = fragment.getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                scenePageContainerNew.getClass();
                LJI(name);
                LJIILJJIL(fragment);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.per4.sce1", "trdeaannxlitfropau", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @JvmStatic
    public static final void LJIIL(Fragment fragment) {
        String str;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        try {
            String name = fragment.getClass().getName();
            String str2 = "";
            if (Intrinsics.areEqual(name, "com.bytedance.android.anniex.lite.AnnieXLiteFragment")) {
                String currentSchema = ((AnnieXLiteFragment) fragment).getCurrentSchema();
                if (currentSchema != null) {
                    str2 = currentSchema;
                }
                ScenePageContainerNew scenePageContainerNew = LIZ;
                scenePageContainerNew.getClass();
                LIZ(name, str2);
                LJIILL(fragment);
                LJIIJ(scenePageContainerNew, fragment, Boolean.FALSE, null, null, 12);
                return;
            }
            if (Intrinsics.areEqual(name, "com.bytedance.android.anniex.container.ui.AnnieXFragment")) {
                Field declaredField = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.anniex.container.ui.AnnieXFragment").getDeclaredField("currentSchema");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(fragment);
                if ((obj instanceof String) && (str = (String) obj) != null) {
                    str2 = str;
                }
                ScenePageContainerNew scenePageContainerNew2 = LIZ;
                scenePageContainerNew2.getClass();
                LIZ(name, str2);
                LJIILL(fragment);
                LJIIJ(scenePageContainerNew2, fragment, Boolean.FALSE, null, null, 12);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.le.ta.per4.sce1", "trdeaannxlitfrores3", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @JvmStatic
    public static final void LJIILIIL(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        synchronized (LIZ) {
            String strValueOf = String.valueOf(System.identityHashCode(fragment.getActivity()));
            String strValueOf2 = String.valueOf(System.identityHashCode(fragment));
            ArrayList<C1250870iXy> arrayList = LJIIZILJ.get(strValueOf);
            if (arrayList == null) {
                return;
            }
            Iterator<C1250870iXy> it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C1250870iXy next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                if (Intrinsics.areEqual(next.LIZIZ, strValueOf2)) {
                    it.remove();
                }
            }
            LJIJ.remove(strValueOf2);
        }
    }

    @JvmStatic
    public static final void LJIILJJIL(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment.getActivity() == null) {
            return;
        }
        String strValueOf = String.valueOf(System.identityHashCode(fragment.getActivity()));
        String strValueOf2 = String.valueOf(System.identityHashCode(fragment));
        ArrayList<C1250870iXy> arrayList = LJIIZILJ.get(strValueOf);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        Iterator<C1250870iXy> it = arrayList.iterator();
        boolean z = true;
        while (it.hasNext()) {
            C1250870iXy next = it.next();
            if (Intrinsics.areEqual(next.LIZIZ, strValueOf2)) {
                next.LIZLLL = true;
                z = false;
            }
        }
        if (z) {
            String name = fragment.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            arrayList.add(new C1250870iXy(true, name, strValueOf2, false, false, 52));
        }
        LJIIZILJ.put(strValueOf, arrayList);
    }

    @JvmStatic
    public static final void LJIILL(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment.getActivity() == null) {
            return;
        }
        String strValueOf = String.valueOf(System.identityHashCode(fragment.getActivity()));
        String strValueOf2 = String.valueOf(System.identityHashCode(fragment));
        ArrayList<C1250870iXy> arrayList = LJIIZILJ.get(strValueOf);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        Iterator<C1250870iXy> it = arrayList.iterator();
        boolean z = true;
        while (it.hasNext()) {
            C1250870iXy next = it.next();
            if (Intrinsics.areEqual(next.LIZIZ, strValueOf2)) {
                z = false;
                next.LIZLLL = false;
            }
        }
        if (z) {
            String name = fragment.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            arrayList.add(new C1250870iXy(false, name, strValueOf2, false, false, 52));
        }
        LJIIZILJ.put(strValueOf, arrayList);
    }

    public final synchronized void LJII(C969340bDt c969340bDt) {
        LJIIIZ = c969340bDt;
        LJIIJ = c969340bDt.LIZ();
        LJIIJJI = c969340bDt.LIZJ();
        LJIIL = c969340bDt.LJII();
        LJIILIIL = c969340bDt.LJI();
        LJIILJJIL = c969340bDt.LJFF();
        LJIILL = c969340bDt.LJ();
        Set<String> setLIZLLL = c969340bDt.LIZLLL();
        if (setLIZLLL != null) {
            ComplianceBusinessServiceImpl.LIZ().setInterestedJSBs(setLIZLLL);
        }
        Set<String> setLIZIZ = c969340bDt.LIZIZ();
        if (setLIZIZ != null) {
            ComplianceBusinessServiceImpl.LIZ().setIgnoreActivityOrFragment(setLIZIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJIILLIIL(android.app.Activity r2, java.lang.String r3) {
        /*
            java.lang.String r0 = com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainerNew.LJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            r1 = 0
            if (r0 == 0) goto L26
            android.content.Intent r0 = r2.getIntent()
            android.net.Uri r0 = r0.getData()
            if (r0 == 0) goto L37
            java.lang.String r2 = r0.toString()
        L17:
            if (r2 == 0) goto L37
            java.lang.String r1 = LJFF(r2)
            java.lang.String r0 = LJ(r2)
            if (r1 != 0) goto L36
            if (r0 == 0) goto L35
            return r0
        L26:
            android.content.Intent r0 = r2.getIntent()
            android.os.Bundle r0 = r0.getExtras()
            if (r0 == 0) goto L37
            java.lang.String r2 = r0.getString(r3)
            goto L17
        L35:
            return r2
        L36:
            return r1
        L37:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainerNew.LJIILLIIL(android.app.Activity, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.String r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.legoImp.task.permissionkeeperpagercontainer.ScenePageContainerNew.LIZ(java.lang.String, java.lang.String):void");
    }

    @JvmStatic
    public static final void tryActiveSceneDialogSupplementAbility(Intent intent, Activity activity) {
        if (intent != null && activity != null) {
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
                    LJIILLIIL = name2;
                    return;
                }
                return;
            }
            String name3 = activity.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
            LJIILLIIL = name3;
        }
    }

    public static void LJIIJ(ScenePageContainerNew scenePageContainerNew, Fragment fragment, Boolean bool, Boolean bool2, Boolean bool3, int i) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        boolean zBooleanValue3;
        if ((i & 2) != 0) {
            bool = null;
        }
        if ((i & 4) != 0) {
            bool2 = null;
        }
        if ((i & 8) != 0) {
            bool3 = null;
        }
        synchronized (scenePageContainerNew) {
            String strValueOf = String.valueOf(System.identityHashCode(fragment.getActivity()));
            String strValueOf2 = String.valueOf(System.identityHashCode(fragment));
            if (fragment.getActivity() == null) {
                HashMap<String, C1250870iXy> map = LJIJ;
                C1250870iXy c1250870iXy = map.get(strValueOf2);
                if (c1250870iXy == null) {
                    String name = fragment.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    c1250870iXy = new C1250870iXy(false, name, strValueOf2, false, false, 60);
                }
                if (bool != null) {
                    c1250870iXy.LIZLLL = bool.booleanValue();
                }
                if (bool3 != null) {
                    c1250870iXy.LJ = bool3.booleanValue();
                }
                if (bool2 != null) {
                    c1250870iXy.LJFF = bool2.booleanValue();
                }
                map.put(strValueOf2, c1250870iXy);
                return;
            }
            ArrayList<C1250870iXy> arrayList = LJIIZILJ.get(strValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            Iterator<C1250870iXy> it = arrayList.iterator();
            boolean z = true;
            while (it.hasNext()) {
                C1250870iXy next = it.next();
                if (Intrinsics.areEqual(next.LIZIZ, strValueOf2)) {
                    if (bool != null) {
                        next.LIZLLL = bool.booleanValue();
                    }
                    if (bool3 != null) {
                        next.LJ = bool3.booleanValue();
                    }
                    if (bool2 != null) {
                        next.LJFF = bool2.booleanValue();
                    }
                    z = false;
                }
            }
            if (z) {
                HashMap<String, C1250870iXy> map2 = LJIJ;
                C1250870iXy c1250870iXy2 = map2.get(strValueOf2);
                if (c1250870iXy2 == null) {
                    String name2 = fragment.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    if (bool2 != null) {
                        zBooleanValue2 = bool2.booleanValue();
                    } else {
                        zBooleanValue2 = false;
                    }
                    if (bool3 == null) {
                        zBooleanValue3 = true;
                    } else {
                        zBooleanValue3 = bool3.booleanValue();
                    }
                    c1250870iXy2 = new C1250870iXy(zBooleanValue, name2, strValueOf2, zBooleanValue3, zBooleanValue2, 4);
                }
                map2.remove(strValueOf2);
                arrayList.add(c1250870iXy2);
            }
            LJIIZILJ.put(strValueOf, arrayList);
        }
    }
}
