package com.ss.android.ugc.aweme.userservice;

import X.C19342310f4;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.SyncConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class BasicUserHelper {
    public static C19342310f4 LIZ(SyncConfig config, User user) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(user, "user");
        C19342310f4 c19342310f4 = new C19342310f4();
        if (config.getAvatarTrust()) {
            c19342310f4.LJI.LIZ(user.getAvatarMedium());
            c19342310f4.LJFF.LIZ(user.getAvatarThumb());
        }
        if (config.getFollowerStatusTrust()) {
            c19342310f4.LIZ(Integer.valueOf(user.getFollowerStatus()));
        }
        if (config.getFollowStatusTrust()) {
            c19342310f4.LJIIIIZZ.LIZ(Integer.valueOf(user.getFollowStatus()));
        }
        if (config.getRemarkNameTrust()) {
            c19342310f4.LJII.LIZ(user.getRemarkName());
        }
        if (config.getBlockStatusTrust()) {
            c19342310f4.LJIIJ.LIZ(Boolean.valueOf(user.isBlock));
        }
        c19342310f4.LIZJ = user.getSignature();
        c19342310f4.LIZLLL = user.getNickname();
        c19342310f4.LIZ = user.getUid();
        c19342310f4.LIZIZ = user.getSecUid();
        c19342310f4.LJ = user.getUniqueId();
        return c19342310f4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01c0  */
    /* JADX WARN: Type inference failed for: r0v61, types: [T, com.ss.android.ugc.aweme.base.model.UrlModel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v69, types: [T, com.ss.android.ugc.aweme.base.model.UrlModel, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C19342410f5 LIZIZ(com.ss.android.ugc.aweme.userservice.api.SyncConfig r8, X.C19342310f4 r9, com.ss.android.ugc.aweme.profile.model.User r10) {
        /*
            Method dump skipped, instructions count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.userservice.BasicUserHelper.LIZIZ(com.ss.android.ugc.aweme.userservice.api.SyncConfig, X.10f4, com.ss.android.ugc.aweme.profile.model.User):X.10f5");
    }
}
