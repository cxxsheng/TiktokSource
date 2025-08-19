package com.bytedance.mobsec.matrix;

import com.bytedance.timon.scenecontext.SceneContextTracker;
import ms.bd.c.u0;

/* loaded from: classes3.dex */
public class a {
    public static native Object a(int i, int i2, long j, String str, Object obj);

    public static Object b(int i, int i2, long j, String str, Object obj) {
        boolean zPush = SceneContextTracker.push(a.class, "b", "business");
        try {
            return com_bytedance_mobsec_matrix_a_fork_by_sceneContext_b(i, i2, j, str, obj);
        } finally {
            SceneContextTracker.pop(zPush);
        }
    }

    public static Object com_bytedance_mobsec_matrix_a_fork_by_sceneContext_b(int i, int i2, long j, String str, Object obj) {
        return u0.b(i, i2, j, str, obj);
    }
}
