package com.ss.android.ugc.aweme.legoImp.task.uiaction;

import X.C1249310iVS;
import X.C1249320iVT;
import X.InterfaceC1248840iUh;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.douyin.IUITrackerService;
import com.lynx.tasm.LynxView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class UIActionUtil implements InterfaceC1248840iUh {
    public static Activity LIZIZ;
    public static final UIActionUtil INSTANCE = new UIActionUtil();
    public static final String LIZ = "ui_action_util_dd";
    public static final Map<Activity, String> LIZJ = new LinkedHashMap();
    public static final Map<Activity, String> LIZLLL = new LinkedHashMap();
    public static volatile HashMap<String, ArrayList<C1249320iVT>> LJ = new HashMap<>();
    public static final HashMap<String, C1249320iVT> LJFF = new HashMap<>();
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1290));
    public static final Set<String> LJII = new LinkedHashSet();
    public static final C1249310iVS LJIIIIZZ = new Application.ActivityLifecycleCallbacks() { // from class: X.0iVS
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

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
        public final void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            UIActionUtil.LIZIZ = activity;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (Intrinsics.areEqual(activity, UIActionUtil.LIZIZ)) {
                UIActionUtil.LIZIZ = null;
            }
            UIActionUtil uIActionUtil = UIActionUtil.INSTANCE;
            uIActionUtil.getClass();
            UIActionUtil.LIZJ.remove(activity);
            uIActionUtil.getClass();
            UIActionUtil.LIZLLL.remove(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Bundle extras = activity.getIntent().getExtras();
            if ((extras == null || extras.getString("ui_action_last_page_name_source") == null) && UIActionUtil.LIZIZ != null) {
                UIActionUtil uIActionUtil = UIActionUtil.INSTANCE;
                Intent intent = activity.getIntent();
                Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
                Activity activity2 = UIActionUtil.LIZIZ;
                Intrinsics.checkNotNull(activity2);
                uIActionUtil.LIZLLL(activity2, intent);
            }
            UIActionUtil.LIZIZ = activity;
        }
    };

    @Override // X.InterfaceC1248840iUh
    public final String LIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String str = (String) ((LinkedHashMap) LIZJ).get(activity);
        if (str == null) {
            String str2 = (String) ((LinkedHashMap) LIZLLL).get(activity);
            if (str2 == null) {
                return null;
            }
            return str2;
        }
        return str;
    }

    public final void callStartDialog(Dialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Object value = LJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((IUITrackerService) value).reportUIActionEvent(dialog, "Page_Appear");
    }

    @Override // X.InterfaceC1248840iUh
    public final String LIZIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String name = activity.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "com.tt.miniapphost.placeholder", false, 2, (Object) null)) {
            return "micro_app";
        }
        if (((LinkedHashMap) LIZJ).get(activity) != null) {
            return "webview";
        }
        if (((LinkedHashMap) LIZLLL).get(activity) == null) {
            return null;
        }
        return "lynx";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZJ(LynxView lynxView, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        Context context = lynxView.getContext();
        if (context instanceof Activity) {
            LIZLLL.put(context, url);
            String str = LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(url);
            sb.append(',');
            sb.append(context.getClass().getName());
            ALog.d(str, StringBuilderCache.release(sb));
            return;
        }
        if (context instanceof ContextThemeWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            if (!(baseContext instanceof Activity)) {
                return;
            }
            LIZLLL.put(baseContext, url);
            String str2 = LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(url);
            sb2.append(',');
            sb2.append(baseContext.getClass().getName());
            ALog.d(str2, StringBuilderCache.release(sb2));
            return;
        }
        if (!(context instanceof MutableContextWrapper)) {
            return;
        }
        Context baseContext2 = ((ContextWrapper) context).getBaseContext();
        if (!(baseContext2 instanceof Activity)) {
            return;
        }
        LIZLLL.put(baseContext2, url);
        String str3 = LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(url);
        sb3.append(',');
        sb3.append(baseContext2.getClass().getName());
        ALog.d(str3, StringBuilderCache.release(sb3));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(android.app.Activity r13, android.content.Intent r14) {
        /*
            r12 = this;
            java.lang.String r0 = "intent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            android.content.ComponentName r6 = r14.getComponent()
            r11 = 0
            if (r6 == 0) goto Ld9
            r2 = 101322(0x18bca, float:1.41982E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto Ld4
            r1 = 0
            java.lang.Object[] r7 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto Ld4
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()Ljava/lang/String;"
            r9.<init>(r1, r0)
            r0 = -1628985719(0xffffffff9ee7a689, float:-2.4526954E-20)
            r9.setHashTokenValue(r0)
            r0 = 1
            r9.psm = r0
            r3 = 101322(0x18bca, float:1.41982E-40)
            java.lang.String r4 = "android/content/ComponentName"
            java.lang.String r5 = "getPackageName"
            java.lang.String r8 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto Lc7
            java.lang.String r4 = "android/content/ComponentName"
            java.lang.String r5 = "getPackageName"
            java.lang.Object r8 = r1.getReturnValue()
            r10 = 0
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r8 = r1.getReturnValue()
        L5b:
            java.lang.String r6 = java.lang.String.valueOf(r8)
            java.lang.String r7 = "com.ss.android.ugc"
            r8 = 0
            r10 = 6
            r9 = r8
            int r1 = kotlin.text.StringsKt.indexOf$default(r6, r7, r8, r9, r10, r11)
            r0 = -1
            if (r1 == r0) goto Lb4
            java.lang.Class r0 = r13.getClass()
            java.lang.String r1 = r0.getName()
            java.lang.String r0 = "ui_action_last_page_name_source"
            r14.putExtra(r0, r1)
            java.lang.String r1 = r12.LIZ(r13)
            if (r1 == 0) goto L83
            java.lang.String r0 = "ui_action_last_page_name_url"
            r14.putExtra(r0, r1)
        L83:
            java.lang.String r1 = r12.LIZIZ(r13)
            if (r1 == 0) goto L8e
            java.lang.String r0 = "ui_action_last_page_name_type"
            r14.putExtra(r0, r1)
        L8e:
            com.bytedance.timon.scenecontext.api.ISceneContextService r2 = com.bytedance.timon.scenecontext.SceneContextServiceImpl.LJI()
            com.bytedance.timon.scenecontext.api.SceneInfoNode r0 = r2.getCurrentFragment()
            java.lang.String r1 = "ui_action_last_sub_page_name_source"
            if (r0 == 0) goto Lb5
            com.bytedance.timon.scenecontext.api.SceneInfoNode r0 = r2.getCurrentFragment()
            if (r0 == 0) goto La4
            java.lang.String r11 = r0.getName()
        La4:
            r14.putExtra(r1, r11)
        La7:
            java.lang.String r1 = com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil.LIZ
            java.lang.Class r0 = r13.getClass()
            java.lang.String r0 = r0.getName()
            com.ss.android.agilelogger.ALog.d(r1, r0)
        Lb4:
            return
        Lb5:
            com.bytedance.timon.scenecontext.api.ISceneContextService r0 = com.bytedance.timon.scenecontext.SceneContextServiceImpl.LJI()
            com.bytedance.timon.scenecontext.api.SceneInfoNode r0 = r0.getCurrentFragment()
            if (r0 == 0) goto La7
            java.lang.String r0 = r0.getName()
            r14.putExtra(r1, r0)
            goto La7
        Lc7:
            java.lang.String r8 = r6.getPackageName()
            java.lang.String r4 = "android/content/ComponentName"
            java.lang.String r5 = "getPackageName"
            r10 = 1
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            goto L5b
        Ld4:
            java.lang.String r8 = r6.getPackageName()
            goto L5b
        Ld9:
            r8 = r11
            goto L5b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil.LIZLLL(android.app.Activity, android.content.Intent):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void callLoadWebViewUrl(String url, WebView webView) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(webView, "webView");
        Context context = webView.getContext();
        if (context instanceof Activity) {
            LIZJ.put(context, url);
            String str = LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(url);
            sb.append(',');
            sb.append(context.getClass().getName());
            ALog.d(str, StringBuilderCache.release(sb));
            return;
        }
        if (context instanceof ContextThemeWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            if (!(baseContext instanceof Activity)) {
                return;
            }
            LIZJ.put(baseContext, url);
            String str2 = LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(url);
            sb2.append(',');
            sb2.append(baseContext.getClass().getName());
            ALog.d(str2, StringBuilderCache.release(sb2));
            return;
        }
        if (!(context instanceof MutableContextWrapper)) {
            return;
        }
        Context baseContext2 = ((ContextWrapper) context).getBaseContext();
        if (!(baseContext2 instanceof Activity)) {
            return;
        }
        LIZJ.put(baseContext2, url);
        String str3 = LIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(url);
        sb3.append(',');
        sb3.append(baseContext2.getClass().getName());
        ALog.d(str3, StringBuilderCache.release(sb3));
    }

    public static void LJFF(Fragment fragment, C1249320iVT entry, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(entry, "entry");
        if (!entry.LIZLLL && entry.LJ && !entry.LJFF) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && z2 && !entry.LJI) {
            Object value = LJI.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((IUITrackerService) value).reportUIActionEvent(fragment, "Page_Appear");
            entry.LJI = true;
        }
    }

    public static void LJ(UIActionUtil uIActionUtil, Fragment fragment, Boolean bool, Boolean bool2, Boolean bool3, int i) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        boolean zBooleanValue3;
        boolean z;
        Boolean bool4 = null;
        if ((i & 2) != 0) {
            bool = null;
        }
        if ((i & 4) != 0) {
            bool2 = null;
        }
        if ((i & 8) == 0) {
            bool4 = bool3;
        }
        synchronized (uIActionUtil) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            if (LJII.contains(fragment.getClass().getName())) {
                return;
            }
            String strValueOf = String.valueOf(System.identityHashCode(fragment.getActivity()));
            String strValueOf2 = String.valueOf(System.identityHashCode(fragment));
            if (fragment.getActivity() == null) {
                HashMap<String, C1249320iVT> map = LJFF;
                C1249320iVT c1249320iVT = map.get(strValueOf2);
                if (c1249320iVT == null) {
                    String name = fragment.getClass().getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    c1249320iVT = new C1249320iVT(false, false, false, name, strValueOf2, 124);
                }
                if (bool != null) {
                    c1249320iVT.LIZLLL = bool.booleanValue();
                }
                if (bool4 != null) {
                    c1249320iVT.LJ = bool4.booleanValue();
                }
                if (bool2 != null) {
                    c1249320iVT.LJFF = bool2.booleanValue();
                }
                map.put(strValueOf2, c1249320iVT);
                return;
            }
            ArrayList<C1249320iVT> arrayList = LJ.get(strValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            Iterator<C1249320iVT> it = arrayList.iterator();
            boolean z2 = true;
            while (it.hasNext()) {
                C1249320iVT next = it.next();
                if (Intrinsics.areEqual(next.LIZIZ, strValueOf2)) {
                    if (next.LIZLLL || !next.LJ || next.LJFF) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (bool != null) {
                        next.LIZLLL = bool.booleanValue();
                    }
                    if (bool4 != null) {
                        next.LJ = bool4.booleanValue();
                    }
                    if (bool2 != null) {
                        next.LJFF = bool2.booleanValue();
                    }
                    INSTANCE.getClass();
                    LJFF(fragment, next, z);
                    z2 = false;
                }
            }
            if (z2) {
                HashMap<String, C1249320iVT> map2 = LJFF;
                if (map2.get(strValueOf2) != null) {
                    if (bool != null) {
                        boolean zBooleanValue4 = bool.booleanValue();
                        C1249320iVT c1249320iVT2 = map2.get(strValueOf2);
                        Intrinsics.checkNotNull(c1249320iVT2);
                        c1249320iVT2.LIZLLL = zBooleanValue4;
                    }
                    if (bool4 != null) {
                        boolean zBooleanValue5 = bool4.booleanValue();
                        C1249320iVT c1249320iVT3 = map2.get(strValueOf2);
                        Intrinsics.checkNotNull(c1249320iVT3);
                        c1249320iVT3.LJ = zBooleanValue5;
                    }
                    if (bool2 != null) {
                        boolean zBooleanValue6 = bool2.booleanValue();
                        C1249320iVT c1249320iVT4 = map2.get(strValueOf2);
                        Intrinsics.checkNotNull(c1249320iVT4);
                        c1249320iVT4.LJFF = zBooleanValue6;
                    }
                }
                C1249320iVT c1249320iVT5 = map2.get(strValueOf2);
                if (c1249320iVT5 == null) {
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
                    if (bool4 == null) {
                        zBooleanValue3 = true;
                    } else {
                        zBooleanValue3 = bool4.booleanValue();
                    }
                    c1249320iVT5 = new C1249320iVT(zBooleanValue, zBooleanValue3, zBooleanValue2, name2, strValueOf2, 68);
                }
                map2.remove(strValueOf2);
                arrayList.add(c1249320iVT5);
                LJFF(fragment, c1249320iVT5, false);
            }
            LJ.put(strValueOf, arrayList);
        }
    }
}
