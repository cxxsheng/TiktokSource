package com.ss.android.ugc.aweme.common.circle;

import com.bytedance.ies.abmock.datacenter.interceptor.PreABMockInterceptor;
import com.ss.android.ugc.aweme.common.circle.experiment.AbCircleAnnotationSettings;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class CircleConfigInterceptor implements PreABMockInterceptor {
    public static volatile CircleConfigInterceptor LIZIZ;
    public final HashSet<String> LIZ;

    public static CircleConfigInterceptor LIZIZ() {
        if (LIZIZ == null) {
            synchronized (CircleConfigInterceptor.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CircleConfigInterceptor();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.bytedance.ies.abmock.datacenter.interceptor.PreABMockInterceptor
    public final /* synthetic */ int getPriority() {
        return PreABMockInterceptor.CC.$default$getPriority(this);
    }

    public CircleConfigInterceptor() {
        this.LIZ = new HashSet<>();
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("find_friend_add_recommend");
        hashSet.add("friend_tab_add_recommend_ab_range");
        this.LIZ = hashSet;
    }

    @Override // com.bytedance.ies.abmock.datacenter.interceptor.PreABMockInterceptor
    public final boolean shouldIntercept(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!((Boolean) AbCircleAnnotationSettings.LIZ.getValue()).booleanValue()) {
            return false;
        }
        return this.LIZ.contains(key);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x028b A[LOOP:2: B:57:0x014c->B:103:0x028b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01a3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01a6 A[EDGE_INSN: B:141:0x01a6->B:68:0x01a6 BREAK  A[LOOP:2: B:57:0x014c->B:103:0x028b], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0250  */
    @Override // com.bytedance.ies.abmock.datacenter.interceptor.PreABMockInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> T LIZ(java.lang.String r33, com.google.gson.JsonElement r34, java.lang.Class<T> r35) {
        /*
            Method dump skipped, instructions count: 762
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.common.circle.CircleConfigInterceptor.LIZ(java.lang.String, com.google.gson.JsonElement, java.lang.Class):java.lang.Object");
    }
}
