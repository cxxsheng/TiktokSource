package com.ss.android.ugc.aweme.sticker.repository.api.util;

import X.C0GDR;
import com.ss.android.ugc.aweme.sticker.utils.StickerBindMusicKeva;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class StickerFileFunctions {
    public static final String fetchMusicPathById(Effect effect) {
        List<String> music;
        String str;
        if (effect != null && (music = effect.getMusic()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) music)) != null) {
            return StickerBindMusicKeva.LIZIZ(str);
        }
        return null;
    }

    public static final boolean checkEffectDownloaded(Effect effect, C0GDR c0gdr) {
        Intrinsics.checkNotNullParameter(c0gdr, "<this>");
        return checkEffectDownloaded(c0gdr, effect, false, false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean checkEffectExist(X.C0GDR r7, com.ss.android.ugc.effectmanager.effect.model.Effect r8, boolean r9, boolean r10) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r6 = 1
            r5 = 0
            if (r9 != 0) goto L1a
            if (r8 == 0) goto L18
            int r0 = r8.getEffectType()
            if (r0 != 0) goto L17
            boolean r0 = r7.LJJ(r8, r10, r5)
            if (r0 == 0) goto L18
        L17:
            return r6
        L18:
            r6 = 0
            return r6
        L1a:
            if (r8 != 0) goto L1d
            return r5
        L1d:
            com.ss.android.ugc.aweme.sticker.repository.api.util.EffectDownloadedMemoryCache r0 = com.ss.android.ugc.aweme.sticker.repository.api.util.EffectDownloadedMemoryCache.LIZ
            java.lang.String r1 = r8.getEffectId()
            r0.getClass()
            java.lang.String r0 = "effectId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0RWL> r0 = com.ss.android.ugc.aweme.sticker.repository.api.util.EffectDownloadedMemoryCache.LIZIZ
            java.lang.Object r1 = r0.get(r1)
            X.0RWL r1 = (X.C0RWL) r1
            if (r1 == 0) goto L6a
            java.lang.Boolean r0 = r1.LIZIZ
            if (r0 == 0) goto L6a
            boolean r2 = r0.booleanValue()
            java.lang.Long r0 = r1.LIZ
            if (r0 == 0) goto L6a
            long r0 = r0.longValue()
            if (r2 != 0) goto L5b
            long r3 = java.lang.System.currentTimeMillis()
            long r3 = r3 - r0
            r1 = 500(0x1f4, double:2.47E-321)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L6a
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
        L54:
            if (r0 == 0) goto L6a
            boolean r0 = r0.booleanValue()
            return r0
        L5b:
            long r3 = java.lang.System.currentTimeMillis()
            long r3 = r3 - r0
            r1 = 3600000(0x36ee80, double:1.7786363E-317)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L6a
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            goto L54
        L6a:
            int r0 = r8.getEffectType()
            if (r0 != 0) goto L77
            boolean r0 = r7.LJJ(r8, r10, r5)
            if (r0 != 0) goto L77
            r6 = 0
        L77:
            java.lang.String r0 = r8.getEffectId()
            com.ss.android.ugc.aweme.sticker.repository.api.util.EffectDownloadedMemoryCache.LIZ(r0, r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.repository.api.util.StickerFileFunctions.checkEffectExist(X.0GDR, com.ss.android.ugc.effectmanager.effect.model.Effect, boolean, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean checkEffectDownloaded(X.C0GDR r8, com.ss.android.ugc.effectmanager.effect.model.Effect r9, boolean r10, boolean r11, boolean r12) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r7 = "effectId"
            r6 = 0
            if (r10 != 0) goto L3c
            boolean r0 = checkEffectExist(r8, r9, r6, r11)
            if (r0 == 0) goto L25
            boolean r0 = X.C699860RQn.LJIL(r9)
            if (r0 == 0) goto L24
            if (r12 == 0) goto L26
            java.util.List r0 = r9.getMusic()
            if (r0 == 0) goto L24
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L26
        L24:
            r6 = 1
        L25:
            return r6
        L26:
            java.lang.String r1 = r9.getEffectId()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r7)
            java.util.HashMap<java.lang.String, X.0lKW> r0 = X.C0RBG.LIZ
            boolean r0 = r0.containsKey(r1)
            if (r0 != 0) goto L24
            java.lang.String r0 = fetchMusicPathById(r9)
            if (r0 == 0) goto L25
            goto L24
        L3c:
            if (r9 != 0) goto L3f
            return r6
        L3f:
            com.ss.android.ugc.aweme.sticker.repository.api.util.EffectDownloadedMemoryCache r1 = com.ss.android.ugc.aweme.sticker.repository.api.util.EffectDownloadedMemoryCache.LIZ
            java.lang.String r0 = r9.getEffectId()
            r1.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r7)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0RWL> r5 = com.ss.android.ugc.aweme.sticker.repository.api.util.EffectDownloadedMemoryCache.LIZIZ
            java.lang.Object r1 = r5.get(r0)
            X.0RWL r1 = (X.C0RWL) r1
            if (r1 == 0) goto L8a
            java.lang.Boolean r0 = r1.LIZLLL
            if (r0 == 0) goto L8a
            boolean r2 = r0.booleanValue()
            java.lang.Long r0 = r1.LIZJ
            if (r0 == 0) goto L8a
            long r0 = r0.longValue()
            if (r2 != 0) goto L7b
            long r3 = java.lang.System.currentTimeMillis()
            long r3 = r3 - r0
            r1 = 500(0x1f4, double:2.47E-321)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L8a
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
        L74:
            if (r0 == 0) goto L8a
            boolean r0 = r0.booleanValue()
            return r0
        L7b:
            long r3 = java.lang.System.currentTimeMillis()
            long r3 = r3 - r0
            r1 = 3600000(0x36ee80, double:1.7786363E-317)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L8a
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            goto L74
        L8a:
            boolean r0 = checkEffectExist(r8, r9, r10, r11)
            if (r0 == 0) goto La5
            boolean r0 = X.C699860RQn.LJIL(r9)
            if (r0 == 0) goto La4
            if (r12 == 0) goto Ld5
            java.util.List r0 = r9.getMusic()
            if (r0 == 0) goto La4
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Ld5
        La4:
            r6 = 1
        La5:
            java.lang.String r8 = r9.getEffectId()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r7)
            java.lang.Object r2 = r5.get(r8)
            X.0RWL r2 = (X.C0RWL) r2
            if (r2 != 0) goto Leb
            X.0RWL r4 = new X.0RWL
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r6)
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            r4.<init>(r2, r0, r3, r1)
            r5.put(r8, r4)
            return r6
        Ld5:
            java.lang.String r1 = r9.getEffectId()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r7)
            java.util.HashMap<java.lang.String, X.0lKW> r0 = X.C0RBG.LIZ
            boolean r0 = r0.containsKey(r1)
            if (r0 != 0) goto La4
            java.lang.String r0 = fetchMusicPathById(r9)
            if (r0 == 0) goto La5
            goto La4
        Leb:
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.LIZJ = r0
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            r2.LIZLLL = r0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.repository.api.util.StickerFileFunctions.checkEffectDownloaded(X.0GDR, com.ss.android.ugc.effectmanager.effect.model.Effect, boolean, boolean, boolean):boolean");
    }
}
