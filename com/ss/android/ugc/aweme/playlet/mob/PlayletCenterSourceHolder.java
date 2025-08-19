package com.ss.android.ugc.aweme.playlet.mob;

import X.C1698570uC4;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Stack;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayletCenterSourceHolder {
    public static final PlayletCenterSourceHolder INSTANCE = new PlayletCenterSourceHolder();
    public static final Stack<C1698570uC4> LIZ = new Stack<>();

    public static void LIZJ() {
        Stack<C1698570uC4> stack = LIZ;
        if (!stack.isEmpty()) {
            C1698570uC4 c1698570uC4Pop = stack.pop();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("leavePage: ");
            sb.append(c1698570uC4Pop.LIZ);
            StringBuilderCache.release(sb);
        }
    }

    public static HashMap LIZIZ() {
        boolean z;
        Stack<C1698570uC4> stack = LIZ;
        if (!stack.isEmpty()) {
            C1698570uC4 c1698570uC4Peek = stack.peek();
            c1698570uC4Peek.getClass();
            HashMap map = new HashMap();
            if (c1698570uC4Peek.LIZ.length() > 0) {
                map.put("first_page", c1698570uC4Peek.LIZ);
            }
            if (c1698570uC4Peek.LIZIZ.length() > 0) {
                map.put("sub_enter_method", c1698570uC4Peek.LIZIZ);
            }
            if (c1698570uC4Peek.LIZJ.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z && (TextUtils.equals(c1698570uC4Peek.LIZ, "homepage_playlet_cinema") || TextUtils.equals(c1698570uC4Peek.LIZ, "homepage_playlet_stream") || TextUtils.equals(c1698570uC4Peek.LIZ, "playlet_center_page_stream") || TextUtils.equals(c1698570uC4Peek.LIZ, "playlet_center_page_cinema"))) {
                map.put("entrance", c1698570uC4Peek.LIZJ);
            }
            if (TextUtils.equals(c1698570uC4Peek.LIZ, "homepage_playlet_cinema") || TextUtils.equals(c1698570uC4Peek.LIZ, "homepage_playlet_stream")) {
                map.put("rank_num", String.valueOf(c1698570uC4Peek.LIZLLL));
            }
            return map;
        }
        return null;
    }

    public static void LIZLLL(int i) {
        Stack<C1698570uC4> stack = LIZ;
        if (!stack.isEmpty()) {
            stack.peek().LIZLLL = i;
        }
    }

    public final void updateEntrance(String entrance) {
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        Stack<C1698570uC4> stack = LIZ;
        if (!stack.isEmpty()) {
            C1698570uC4 c1698570uC4Peek = stack.peek();
            c1698570uC4Peek.getClass();
            c1698570uC4Peek.LIZJ = entrance;
        }
    }

    public final void updateSubEnterMethod(String subEnterMethod) {
        Intrinsics.checkNotNullParameter(subEnterMethod, "subEnterMethod");
        Stack<C1698570uC4> stack = LIZ;
        if (!stack.isEmpty()) {
            C1698570uC4 c1698570uC4Peek = stack.peek();
            c1698570uC4Peek.getClass();
            c1698570uC4Peek.LIZIZ = subEnterMethod;
        }
    }

    public static void LIZ(int i, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Stack<C1698570uC4> stack = LIZ;
        C1698570uC4 c1698570uC4 = new C1698570uC4();
        c1698570uC4.LIZ = enterFrom;
        c1698570uC4.LIZLLL = i;
        stack.push(c1698570uC4);
    }
}
