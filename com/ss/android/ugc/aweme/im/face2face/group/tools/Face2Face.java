package com.ss.android.ugc.aweme.im.face2face.group.tools;

/* loaded from: classes24.dex */
public final class Face2Face {
    /* JADX WARN: Removed duplicated region for block: B:15:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ugc.aweme.im.face2face.group.tools.Face2FaceFollowUserBlock r7, androidx.fragment.app.FragmentActivity r8, com.ss.android.ugc.aweme.profile.model.User r9, boolean r10, X.InterfaceC1382090lxc r11) {
        /*
            boolean r0 = r8.isFinishing()
            if (r0 != 0) goto L104
            java.lang.String r0 = r9.getUid()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L11
            return
        L11:
            if (r10 == 0) goto L100
            java.lang.String r0 = "group_chat"
        L15:
            r7.getClass()
            r7.g = r0
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r8)
            java.lang.Class<com.ss.android.ugc.aweme.im.face2face.group.model.F2fFollowWaitViewModel> r0 = com.ss.android.ugc.aweme.im.face2face.group.model.F2fFollowWaitViewModel.class
            androidx.lifecycle.ViewModel r6 = r1.get(r0)
            com.ss.android.ugc.aweme.im.face2face.group.model.F2fFollowWaitViewModel r6 = (com.ss.android.ugc.aweme.im.face2face.group.model.F2fFollowWaitViewModel) r6
            r7.f = r6
            java.lang.String r1 = r9.getUid()
            if (r1 != 0) goto Lb2
            r6.getClass()
        L31:
            r2 = r9
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "bind remote "
            r1.append(r0)
            java.lang.String r0 = r9.getUid()
            r1.append(r0)
            java.lang.String r0 = " , follow "
            r1.append(r0)
            int r0 = r9.getFollowStatus()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ(r0)
        L55:
            X.0lxS r4 = new X.0lxS
            r4.<init>(r8, r11)
            r7.d = r2
            int r6 = r2.getFollowStatus()
            java.lang.String r1 = r2.getUid()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r0 = r0.getCurUserId()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            r5 = 0
            r3 = 1
            if (r0 == 0) goto L89
            X.0lxW r1 = r7.a
            int r0 = r2.getFollowerStatus()
            if (r0 != r3) goto L7d
            r5 = 1
        L7d:
            r0 = 3
            r1.LJIIIZ(r0, r5)
        L81:
            X.0lxX r0 = new X.0lxX
            r0.<init>(r10, r9)
            r7.e = r0
            return
        L89:
            X.0lxW r1 = r7.a
            int r0 = r2.getFollowerStatus()
            if (r0 != r3) goto L92
            r5 = 1
        L92:
            r1.LJIIIZ(r6, r5)
            com.ss.android.ugc.aweme.userservice.api.IUserService r3 = X.C556160Lkp.LIZ
            kotlin.jvm.internal.ALambdaS913S0100000_29 r1 = new kotlin.jvm.internal.ALambdaS913S0100000_29
            r0 = 364(0x16c, float:5.1E-43)
            r1.<init>(r7, r0)
            X.08CQ r0 = X.C08CP.LIZ(r1)
            r3.LJJJ(r0, r7)
            X.0lxW r3 = r7.a
            Y.ACListenerS14S0300000_13 r1 = new Y.ACListenerS14S0300000_13
            r0 = 9
            r1.<init>(r2, r7, r4, r0)
            r3.setOnClickListener(r1)
            goto L81
        Lb2:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, kotlin.Pair<com.ss.android.ugc.aweme.profile.model.User, java.lang.Long>> r0 = r6.a
            java.lang.Object r5 = r0.get(r1)
            kotlin.Pair r5 = (kotlin.Pair) r5
            if (r5 == 0) goto L31
            long r2 = java.lang.System.currentTimeMillis()
            java.lang.Object r0 = r5.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            long r2 = r2 - r0
            long r3 = java.lang.Math.abs(r2)
            long r0 = r6.b
            int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r2 >= 0) goto L31
            java.lang.Object r2 = r5.getFirst()
            com.ss.android.ugc.aweme.profile.model.User r2 = (com.ss.android.ugc.aweme.profile.model.User) r2
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getWaitingFollowResultUser "
            r1.append(r0)
            java.lang.String r0 = r2.getUid()
            r1.append(r0)
            java.lang.String r0 = ", follow:"
            r1.append(r0)
            int r0 = r2.getFollowStatus()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ(r0)
            goto L55
        L100:
            java.lang.String r0 = "face_to_face"
            goto L15
        L104:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.face2face.group.tools.Face2Face.LIZ(com.ss.android.ugc.aweme.im.face2face.group.tools.Face2FaceFollowUserBlock, androidx.fragment.app.FragmentActivity, com.ss.android.ugc.aweme.profile.model.User, boolean, X.0lxc):void");
    }
}
