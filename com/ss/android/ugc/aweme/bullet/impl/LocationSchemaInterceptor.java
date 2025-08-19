package com.ss.android.ugc.aweme.bullet.impl;

import com.bytedance.ies.bullet.service.sdk.SchemaInterceptor;
import com.bytedance.timon.permission_keeper.PermissionKeeperBusinessService;
import com.bytedance.timon.permission_keeper.scene_store.SceneStore;

/* loaded from: classes21.dex */
public final class LocationSchemaInterceptor extends SchemaInterceptor {
    public static final Companion Companion = new Companion();
    public final String TAG = "LocationSchemaInterceptor";
    public final String name = "Location";

    public static final class Companion {
    }

    @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
    public String getName() {
        return this.name;
    }

    private final Boolean checkScenePermission(String str) {
        boolean z;
        boolean z2;
        if (str == null) {
            return null;
        }
        boolean z3 = false;
        if (PermissionKeeperBusinessService.LIZ().LJJIIJZLJL("android.permission.ACCESS_FINE_LOCATION") == 0) {
            z = true;
        } else {
            z = false;
        }
        if (SceneStore.LIZIZ.LIZ(str, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && z2) {
            z3 = true;
        }
        return Boolean.valueOf(z3);
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0111 A[EDGE_INSN: B:147:0x0111->B:58:0x0111 BREAK  A[LOOP:6: B:72:0x0153->B:149:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0159  */
    @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean convert(com.bytedance.ies.bullet.service.schema.ISchemaMutableData r12) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.impl.LocationSchemaInterceptor.convert(com.bytedance.ies.bullet.service.schema.ISchemaMutableData):boolean");
    }
}
