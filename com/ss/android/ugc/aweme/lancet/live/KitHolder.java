package com.ss.android.ugc.aweme.lancet.live;

import X.C2272511DqQ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.web.WebKitView;
import com.bytedance.ies.bullet.lynx.LynxKitView;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.experiment.SettingLiveKitLeakOptControlExp;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes46.dex */
public final class KitHolder {
    public static boolean isEnable;
    public static final KitHolder INSTANCE = new KitHolder();
    public static final Lazy lynxViewMap$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(139));
    public static final Lazy kitViewMap$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(325));
    public static final Lazy webKitViewMap$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(140));
    public static final Lazy widgets$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(141));

    public final boolean isEnable() {
        return isEnable;
    }

    public final ConcurrentHashMap<String, WeakReference<LynxKitView>> getKitViewMap() {
        return (ConcurrentHashMap) kitViewMap$delegate.getValue();
    }

    public final ConcurrentHashMap<String, WeakReference<LynxView>> getLynxViewMap() {
        return (ConcurrentHashMap) lynxViewMap$delegate.getValue();
    }

    public final ConcurrentHashMap<String, WeakReference<WebKitView>> getWebKitViewMap() {
        return (ConcurrentHashMap) webKitViewMap$delegate.getValue();
    }

    public final List<WeakReference<Widget>> getWidgets() {
        return (List) widgets$delegate.getValue();
    }

    public final void setEnable(boolean z) {
        isEnable = z;
    }

    private final boolean isInLynxWhite(String str) {
        List<String> listLJIIJJI;
        if (str.length() == 0) {
            return false;
        }
        C2272511DqQ c2272511DqQLIZ = SettingLiveKitLeakOptControlExp.LIZ();
        List<String> listLIZJ = null;
        if (c2272511DqQLIZ != null) {
            listLIZJ = c2272511DqQLIZ.LIZJ();
        }
        C2272511DqQ c2272511DqQLIZ2 = SettingLiveKitLeakOptControlExp.LIZ();
        if (c2272511DqQLIZ2 != null && (listLJIIJJI = c2272511DqQLIZ2.LJIIJJI()) != null && !listLJIIJJI.isEmpty()) {
            if (isInList(listLJIIJJI, str) && !isInList(listLIZJ, str)) {
                return true;
            }
            return false;
        }
        return !isInList(listLIZJ, str);
    }

    private final boolean isInWhite(Widget widget) {
        List<String> listLJIIJ;
        String name = widget.getClass().getName();
        C2272511DqQ c2272511DqQLIZ = SettingLiveKitLeakOptControlExp.LIZ();
        List<String> listLIZIZ = null;
        if (c2272511DqQLIZ != null) {
            listLIZIZ = c2272511DqQLIZ.LIZIZ();
        }
        C2272511DqQ c2272511DqQLIZ2 = SettingLiveKitLeakOptControlExp.LIZ();
        if (c2272511DqQLIZ2 != null && (listLJIIJ = c2272511DqQLIZ2.LJIIJ()) != null && !listLJIIJ.isEmpty()) {
            if (isInList(listLJIIJ, name) && !isInList(listLIZIZ, name)) {
                return true;
            }
            return false;
        }
        return !isInList(listLIZIZ, name);
    }

    public final void add(Widget widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        if (isEnable && SettingLiveKitLeakOptControlExp.LIZJ() && isInWhite(widget)) {
            try {
                getWidgets().add(new WeakReference<>(widget));
                LiveLeakOpt.INSTANCE.log("leakFix_wAdd", widget.getClass().getName());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.l.KitHolder", "a", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("LiveLeakOpt", "add error", e);
            }
        }
    }

    private final boolean isInList(List<String> list, String str) {
        if (list == null || list.isEmpty() || StringsKt__StringsKt.isBlank(str)) {
            return false;
        }
        for (Object obj : list) {
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) obj, false, 2, (Object) null)) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public final void add(String str, String str2, LynxView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (isEnable && SettingLiveKitLeakOptControlExp.LIZIZ() && str != null && str.length() != 0 && isInLynxWhite(str)) {
            ConcurrentHashMap<String, WeakReference<LynxView>> lynxViewMap = getLynxViewMap();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(str);
            lynxViewMap.put(StringBuilderCache.release(sb), new WeakReference<>(view));
        }
    }

    public final void add(String str, String str2, LynxKitView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (isEnable && SettingLiveKitLeakOptControlExp.LIZIZ() && str != null && str.length() != 0 && isInLynxWhite(str)) {
            ConcurrentHashMap<String, WeakReference<LynxKitView>> kitViewMap = getKitViewMap();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(str);
            kitViewMap.put(StringBuilderCache.release(sb), new WeakReference<>(view));
        }
    }

    public final void add(String str, String str2, WebKitView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (isEnable && SettingLiveKitLeakOptControlExp.LIZIZ() && str != null && str.length() != 0 && isInLynxWhite(str)) {
            ConcurrentHashMap<String, WeakReference<WebKitView>> webKitViewMap = getWebKitViewMap();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(str);
            webKitViewMap.put(StringBuilderCache.release(sb), new WeakReference<>(view));
        }
    }
}
