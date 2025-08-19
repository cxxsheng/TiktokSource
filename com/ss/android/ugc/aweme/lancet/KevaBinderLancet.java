package com.ss.android.ugc.aweme.lancet;

import X.C01ED;
import android.content.Context;
import com.bytedance.keva.Keva;
import com.bytedance.keva.ext.fast.KevaMultiProcessFast;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class KevaBinderLancet {
    public static Keva initInstance(String str) {
        if (shouldHook(str, 1)) {
            return KevaMultiProcessFast.getRepoSync(str);
        }
        return (Keva) Origin.call();
    }

    public static Keva getRepo(String str, int i) {
        if (shouldHook(str, i)) {
            return KevaMultiProcessFast.getRepo(str);
        }
        return (Keva) Origin.call();
    }

    public static Keva getRepoSync(String str, int i) {
        if (shouldHook(str, i)) {
            return KevaMultiProcessFast.getRepoSync(str);
        }
        return (Keva) Origin.call();
    }

    public static boolean shouldHook(String str, int i) {
        if (i == 1 && KevaMultiProcessFast.enable() && C01ED.LIZ && !"keva_fast_binder_repo".equals(str)) {
            return true;
        }
        return false;
    }

    public static Keva getRepoFromSp(Context context, String str, int i) {
        if (shouldHook(str, i)) {
            return KevaMultiProcessFast.getRepoFromSp(context, str);
        }
        return (Keva) Origin.call();
    }

    public static Keva getRepoFromSpSync(Context context, String str, int i) {
        if (shouldHook(str, i)) {
            return KevaMultiProcessFast.getRepoFromSpSync(context, str);
        }
        return (Keva) Origin.call();
    }
}
