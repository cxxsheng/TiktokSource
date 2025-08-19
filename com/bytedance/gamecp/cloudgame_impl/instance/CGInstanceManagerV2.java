package com.bytedance.gamecp.cloudgame_impl.instance;

import X.C197347123a;
import X.C197352123f;
import X.C197358123l;
import X.C19758012Bz;
import X.InterfaceC197359123m;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseStatus;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGCoreProvider;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes35.dex */
public final class CGInstanceManagerV2 implements InterfaceC197359123m {
    public static final CGInstanceManagerV2 LIZIZ = new CGInstanceManagerV2();
    public static final HashMap<String, C197352123f> LIZJ = new HashMap<>();

    public final void LIZ() {
        LJ();
    }

    public static C197358123l LIZIZ() {
        C197352123f c197352123f;
        Set<Map.Entry<String, C197352123f>> setEntrySet = LIZJ.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Map.Entry entry = (Map.Entry) CollectionsKt___CollectionsKt.firstOrNull(setEntrySet);
        if (entry != null && (c197352123f = (C197352123f) entry.getValue()) != null) {
            return c197352123f.LIZ;
        }
        return null;
    }

    public static void LJ() {
        Iterator<Map.Entry<String, C197352123f>> it = LIZJ.entrySet().iterator();
        while (it.hasNext()) {
            C197352123f value = it.next().getValue();
            CGCoreProvider cGCoreProvider = (CGCoreProvider) value.LIZ.LIZ.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class));
            if (cGCoreProvider != null) {
                cGCoreProvider.LJJJJZI(CloudGameCloseReason.Companion.fromSuc("launch_click_quit", CloudGameCloseStatus.USER_STOP), false);
            }
            if (new SettingKey<Boolean>() { // from class: X.0FqQ
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                UtilityKotlinExtentionsKt.LJI(0L, false, true, new ALambdaS870S0100000_39(value, 255));
            } else {
                value.LIZ.LIZ.LIZJ();
            }
        }
        LIZJ.clear();
    }

    public static C197358123l LIZJ(String gameId) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        C197352123f c197352123f = LIZJ.get(gameId);
        if (c197352123f != null) {
            return c197352123f.LIZ;
        }
        return null;
    }

    public static void LJFF(String gameId) {
        C197358123l c197358123l;
        C19758012Bz c19758012Bz;
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        C197352123f c197352123fRemove = LIZJ.remove(gameId);
        if (c197352123fRemove != null) {
            c197358123l = c197352123fRemove.LIZ;
            if (c197358123l != null && (c19758012Bz = c197358123l.LIZ) != null) {
                c19758012Bz.LIZJ();
            }
        } else {
            c197358123l = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("releaseInstance ");
        sb.append(gameId);
        sb.append(' ');
        sb.append(c197358123l);
        C197347123a.LIZLLL("CGInstanceManagerV2", StringBuilderCache.release(sb));
    }

    public static C197358123l LIZLLL(String gameId, String suffix) {
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        HashMap<String, C197352123f> map = LIZJ;
        C197352123f c197352123f = map.get(gameId);
        if (c197352123f == null || !Intrinsics.areEqual(c197352123f.LIZIZ, suffix)) {
            LJ();
            c197352123f = new C197352123f(new C197358123l(), suffix);
            map.put(gameId, c197352123f);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create instance ");
            sb.append(gameId);
            sb.append(" suffix = ");
            sb.append(suffix);
            sb.append(' ');
            sb.append(c197352123f.LIZ);
            C197347123a.LIZLLL("CGInstanceManagerV2", StringBuilderCache.release(sb));
        }
        return c197352123f.LIZ;
    }
}
