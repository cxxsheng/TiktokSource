package com.ss.android.ugc.aweme.live.feedpage;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;

/* loaded from: classes36.dex */
public final class SkylightUnreadResp extends BaseResponse {

    @SerializedName("no_update")
    public final boolean a;

    @SerializedName("update_user_count")
    public final long b;

    @SerializedName("update_item_count")
    public final long c;

    @SerializedName("user_list")
    public final List<User> d;

    @SerializedName("high_value_follow_user_list")
    public final List<User> e;

    @SerializedName("watch_activeness_level_1")
    public final int f;

    @SerializedName("special_follow")
    public final boolean g;
    public Throwable h;
    public boolean i;

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkylightUnreadResp(noUpdate=");
        sb.append(this.a);
        sb.append(", updateUserCount=");
        sb.append(this.b);
        sb.append(", updateItemCount=");
        sb.append(this.c);
        sb.append(", userList=");
        sb.append(this.d);
        sb.append(", highValueUserList=");
        sb.append(this.e);
        sb.append(", activeLevel=");
        sb.append(this.f);
        sb.append(", isSpecialFollow=");
        sb.append(this.g);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<User> LJJLIIJ() {
        return this.e;
    }

    public final boolean LJJLJ() {
        return this.a;
    }

    public final long LJJLJLI() {
        return this.c;
    }

    public final long LJJLL() {
        return this.b;
    }

    public final boolean LJJZ() {
        return this.g;
    }

    public final List<User> getUserList() {
        return this.d;
    }

    public SkylightUnreadResp() {
        this(false, 0L, 0L, null, null, -1, false);
    }

    public final int hashCode() {
        int i;
        int size;
        User user;
        String uid;
        int iHashCode;
        User user2;
        String uid2;
        int iHashCode2 = 0;
        if (this.a) {
            i = 2;
        } else {
            i = 0;
        }
        int i2 = i + ((int) this.b) + ((int) this.c) + this.f;
        List<User> list = this.d;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (size >= 2) {
            List<User> list2 = this.d;
            if (list2 != null && (user2 = list2.get(1)) != null && (uid2 = user2.getUid()) != null) {
                iHashCode = uid2.hashCode();
            } else {
                iHashCode = 0;
            }
            i2 += iHashCode;
        }
        List<User> list3 = this.d;
        if (list3 != null && list3.size() >= 1) {
            List<User> list4 = this.d;
            if (list4 != null && (user = list4.get(0)) != null && (uid = user.getUid()) != null) {
                iHashCode2 = uid.hashCode();
            }
            i2 += iHashCode2;
        }
        if (this.g) {
            return i2 + 2;
        }
        return i2;
    }

    public static SkylightUnreadResp LJJLIIIJLJLI(SkylightUnreadResp skylightUnreadResp) {
        return new SkylightUnreadResp(skylightUnreadResp.a, skylightUnreadResp.b, skylightUnreadResp.c, skylightUnreadResp.d, skylightUnreadResp.e, skylightUnreadResp.f, skylightUnreadResp.g);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJLIIIJLLLLLLLZ(com.ss.android.ugc.aweme.live.feedpage.SkylightUnreadResp r10) {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.feedpage.SkylightUnreadResp.LJJLIIIJLLLLLLLZ(com.ss.android.ugc.aweme.live.feedpage.SkylightUnreadResp):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.live.feedpage.SkylightUnreadResp
            r2 = 0
            if (r0 == 0) goto L5a
            boolean r1 = r7.a
            com.ss.android.ugc.aweme.live.feedpage.SkylightUnreadResp r8 = (com.ss.android.ugc.aweme.live.feedpage.SkylightUnreadResp) r8
            boolean r0 = r8.a
            if (r1 != r0) goto L5a
            long r5 = r7.b
            long r3 = r8.b
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 != 0) goto L5a
            long r5 = r7.c
            long r3 = r8.c
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 != 0) goto L5a
            java.util.List<com.ss.android.ugc.aweme.profile.model.User> r0 = r7.d
            r3 = 0
            if (r0 == 0) goto Ldf
            int r0 = r0.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L2a:
            java.util.List<com.ss.android.ugc.aweme.profile.model.User> r0 = r8.d
            if (r0 == 0) goto Ldc
            int r0 = r0.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L36:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L5a
            int r1 = r7.f
            int r0 = r8.f
            if (r1 != r0) goto L5a
            java.util.List<com.ss.android.ugc.aweme.profile.model.User> r0 = r7.d
            r4 = 1
            if (r0 == 0) goto L5b
            int r0 = r0.size()
            if (r0 != 0) goto L5b
        L4d:
            boolean r1 = r7.g
            boolean r0 = r8.g
            if (r1 != r0) goto L5a
            boolean r1 = r7.i
            boolean r0 = r8.i
            if (r1 != r0) goto L5a
            r2 = 1
        L5a:
            return r2
        L5b:
            java.util.List<com.ss.android.ugc.aweme.profile.model.User> r0 = r7.d
            if (r0 == 0) goto L87
            int r0 = r0.size()
            if (r0 != r4) goto L87
            java.util.List<com.ss.android.ugc.aweme.profile.model.User> r0 = r7.d
            java.lang.Object r0 = r0.get(r2)
            com.ss.android.ugc.aweme.profile.model.User r0 = (com.ss.android.ugc.aweme.profile.model.User) r0
            java.lang.String r1 = r0.getUid()
            java.util.List<com.ss.android.ugc.aweme.profile.model.User> r0 = r8.d
            if (r0 == 0) goto Lda
            java.lang.Object r0 = r0.get(r2)
            com.ss.android.ugc.aweme.profile.model.User r0 = (com.ss.android.ugc.aweme.profile.model.User) r0
            if (r0 == 0) goto Lda
            java.lang.String r0 = r0.getUid()
        L81:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L4d
        L87:
            java.util.List<com.ss.android.ugc.aweme.profile.model.User> r0 = r7.d
            if (r0 == 0) goto L5a
            int r1 = r0.size()
            r0 = 2
            if (r1 != r0) goto L5a
            java.util.List<com.ss.android.ugc.aweme.profile.model.User> r0 = r7.d
            java.lang.Object r0 = r0.get(r2)
            com.ss.android.ugc.aweme.profile.model.User r0 = (com.ss.android.ugc.aweme.profile.model.User) r0
            java.lang.String r1 = r0.getUid()
            java.util.List<com.ss.android.ugc.aweme.profile.model.User> r0 = r8.d
            if (r0 == 0) goto Ld8
            java.lang.Object r0 = r0.get(r2)
            com.ss.android.ugc.aweme.profile.model.User r0 = (com.ss.android.ugc.aweme.profile.model.User) r0
            if (r0 == 0) goto Ld8
            java.lang.String r0 = r0.getUid()
        Lae:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L5a
            java.util.List<com.ss.android.ugc.aweme.profile.model.User> r0 = r7.d
            java.lang.Object r0 = r0.get(r4)
            com.ss.android.ugc.aweme.profile.model.User r0 = (com.ss.android.ugc.aweme.profile.model.User) r0
            java.lang.String r1 = r0.getUid()
            java.util.List<com.ss.android.ugc.aweme.profile.model.User> r0 = r8.d
            if (r0 == 0) goto Ld0
            java.lang.Object r0 = r0.get(r4)
            com.ss.android.ugc.aweme.profile.model.User r0 = (com.ss.android.ugc.aweme.profile.model.User) r0
            if (r0 == 0) goto Ld0
            java.lang.String r3 = r0.getUid()
        Ld0:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r0 == 0) goto L5a
            goto L4d
        Ld8:
            r0 = r3
            goto Lae
        Lda:
            r0 = r3
            goto L81
        Ldc:
            r0 = r3
            goto L36
        Ldf:
            r1 = r3
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.feedpage.SkylightUnreadResp.equals(java.lang.Object):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SkylightUnreadResp(boolean z, long j, long j2, List<? extends User> list, List<? extends User> list2, int i, boolean z2) {
        this.a = z;
        this.b = j;
        this.c = j2;
        this.d = list;
        this.e = list2;
        this.f = i;
        this.g = z2;
        this.i = true;
    }
}
