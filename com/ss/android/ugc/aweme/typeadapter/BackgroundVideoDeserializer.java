package com.ss.android.ugc.aweme.typeadapter;

import com.google.gson.JsonDeserializer;
import com.ss.android.ugc.aweme.sticker.model.BackgroundVideo;

/* loaded from: classes11.dex */
public final class BackgroundVideoDeserializer implements JsonDeserializer<BackgroundVideo> {
    /* JADX WARN: Removed duplicated region for block: B:12:0x000d A[PHI: r1 r7 r8
      0x000d: PHI (r1v6 com.google.gson.JsonObject) = (r1v2 com.google.gson.JsonObject), (r1v7 com.google.gson.JsonObject) binds: [B:22:0x0034, B:10:0x000a] A[DONT_GENERATE, DONT_INLINE]
      0x000d: PHI (r7v8 java.lang.String) = (r7v2 java.lang.String), (r7v9 java.lang.String) binds: [B:22:0x0034, B:10:0x000a] A[DONT_GENERATE, DONT_INLINE]
      0x000d: PHI (r8v7 java.lang.String) = (r8v1 java.lang.String), (r8v8 java.lang.String) binds: [B:22:0x0034, B:10:0x000a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x002a A[Catch: Exception -> 0x00a3, TryCatch #0 {Exception -> 0x00a3, blocks: (B:24:0x003a, B:26:0x0040, B:40:0x007f, B:42:0x0085, B:44:0x008b, B:29:0x0048, B:31:0x004e, B:32:0x0052, B:34:0x0058, B:37:0x0075, B:21:0x002e, B:23:0x0036, B:18:0x0022, B:20:0x002a, B:13:0x0010, B:15:0x0016, B:17:0x001e), top: B:50:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0036 A[Catch: Exception -> 0x00a3, TryCatch #0 {Exception -> 0x00a3, blocks: (B:24:0x003a, B:26:0x0040, B:40:0x007f, B:42:0x0085, B:44:0x008b, B:29:0x0048, B:31:0x004e, B:32:0x0052, B:34:0x0058, B:37:0x0075, B:21:0x002e, B:23:0x0036, B:18:0x0022, B:20:0x002a, B:13:0x0010, B:15:0x0016, B:17:0x001e), top: B:50:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0040 A[Catch: Exception -> 0x00a3, TryCatch #0 {Exception -> 0x00a3, blocks: (B:24:0x003a, B:26:0x0040, B:40:0x007f, B:42:0x0085, B:44:0x008b, B:29:0x0048, B:31:0x004e, B:32:0x0052, B:34:0x0058, B:37:0x0075, B:21:0x002e, B:23:0x0036, B:18:0x0022, B:20:0x002a, B:13:0x0010, B:15:0x0016, B:17:0x001e), top: B:50:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0046 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0058 A[Catch: Exception -> 0x00a3, TryCatch #0 {Exception -> 0x00a3, blocks: (B:24:0x003a, B:26:0x0040, B:40:0x007f, B:42:0x0085, B:44:0x008b, B:29:0x0048, B:31:0x004e, B:32:0x0052, B:34:0x0058, B:37:0x0075, B:21:0x002e, B:23:0x0036, B:18:0x0022, B:20:0x002a, B:13:0x0010, B:15:0x0016, B:17:0x001e), top: B:50:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0085 A[Catch: Exception -> 0x00a3, TryCatch #0 {Exception -> 0x00a3, blocks: (B:24:0x003a, B:26:0x0040, B:40:0x007f, B:42:0x0085, B:44:0x008b, B:29:0x0048, B:31:0x004e, B:32:0x0052, B:34:0x0058, B:37:0x0075, B:21:0x002e, B:23:0x0036, B:18:0x0022, B:20:0x002a, B:13:0x0010, B:15:0x0016, B:17:0x001e), top: B:50:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0009 A[PHI: r1 r7
      0x0009: PHI (r1v7 com.google.gson.JsonObject) = (r1v1 com.google.gson.JsonObject), (r1v8 com.google.gson.JsonObject) binds: [B:19:0x0028, B:7:0x0006] A[DONT_GENERATE, DONT_INLINE]
      0x0009: PHI (r7v9 java.lang.String) = (r7v1 java.lang.String), (r7v10 java.lang.String) binds: [B:19:0x0028, B:7:0x0006] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.gson.JsonDeserializer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.sticker.model.BackgroundVideo deserialize(com.google.gson.JsonElement r16, java.lang.reflect.Type r17, com.google.gson.JsonDeserializationContext r18) {
        /*
            r15 = this;
            r5 = 0
            if (r16 == 0) goto L4
            goto L10
        L4:
            r1 = r5
        L5:
            r7 = r5
            if (r1 == 0) goto L9
            goto L22
        L9:
            r8 = r5
            if (r1 == 0) goto Ld
            goto L2e
        Ld:
            r9 = 0
            goto L3a
        L10:
            com.google.gson.JsonObject r1 = r16.getAsJsonObject()     // Catch: java.lang.Exception -> La3
            if (r1 == 0) goto L5
            java.lang.String r0 = "videoPath"
            com.google.gson.JsonElement r0 = r1.get(r0)     // Catch: java.lang.Exception -> La3
            if (r0 == 0) goto L5
            java.lang.String r7 = r0.getAsString()     // Catch: java.lang.Exception -> La3
        L22:
            java.lang.String r0 = "audioPath"
            com.google.gson.JsonElement r0 = r1.get(r0)     // Catch: java.lang.Exception -> La3
            if (r0 == 0) goto L9
            java.lang.String r8 = r0.getAsString()     // Catch: java.lang.Exception -> La3
        L2e:
            java.lang.String r0 = "maxDuration"
            com.google.gson.JsonElement r0 = r1.get(r0)     // Catch: java.lang.Exception -> La3
            if (r0 == 0) goto Ld
            long r9 = r0.getAsLong()     // Catch: java.lang.Exception -> La3
        L3a:
            boolean r0 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Exception -> La3
            if (r0 != 0) goto L46
            boolean r0 = android.text.TextUtils.isEmpty(r8)     // Catch: java.lang.Exception -> La3
            if (r0 == 0) goto L7f
        L46:
            if (r1 == 0) goto L7f
            java.util.Set r0 = r1.entrySet()     // Catch: java.lang.Exception -> La3
            if (r0 == 0) goto L7f
            java.util.Iterator r3 = r0.iterator()     // Catch: java.lang.Exception -> La3
        L52:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Exception -> La3
            if (r0 == 0) goto L7f
            java.lang.Object r0 = r3.next()     // Catch: java.lang.Exception -> La3
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Exception -> La3
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Exception -> La3
            com.google.gson.JsonElement r0 = (com.google.gson.JsonElement) r0     // Catch: java.lang.Exception -> La3
            java.lang.String r2 = r0.getAsString()     // Catch: java.lang.Exception -> La3
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)     // Catch: java.lang.Exception -> La3
            java.lang.String r0 = "-bgv-v"
            r1 = 1
            boolean r0 = kotlin.text.StringsKt.endsWith(r2, r0, r1)     // Catch: java.lang.Exception -> La3
            if (r0 == 0) goto L75
            r7 = r2
        L75:
            java.lang.String r0 = "-bgv-a"
            boolean r0 = kotlin.text.StringsKt.endsWith(r2, r0, r1)     // Catch: java.lang.Exception -> La3
            if (r0 == 0) goto L52
            r8 = r2
            goto L52
        L7f:
            boolean r0 = android.text.TextUtils.isEmpty(r7)     // Catch: java.lang.Exception -> La3
            if (r0 != 0) goto La2
            boolean r0 = android.text.TextUtils.isEmpty(r8)     // Catch: java.lang.Exception -> La3
            if (r0 != 0) goto La2
            com.ss.android.ugc.aweme.sticker.model.BackgroundVideo r6 = new com.ss.android.ugc.aweme.sticker.model.BackgroundVideo     // Catch: java.lang.Exception -> La3
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)     // Catch: java.lang.Exception -> La3
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)     // Catch: java.lang.Exception -> La3
            r11 = 0
            r12 = 0
            java.util.UUID r0 = java.util.UUID.randomUUID()     // Catch: java.lang.Exception -> La3
            java.lang.String r14 = r0.toString()     // Catch: java.lang.Exception -> La3
            r6.<init>(r7, r8, r9, r11, r12, r14)     // Catch: java.lang.Exception -> La3
            return r6
        La2:
            return r5
        La3:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.typ8.bac29"
            java.lang.String r2 = "des2"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.typeadapter.BackgroundVideoDeserializer.deserialize(com.google.gson.JsonElement, java.lang.reflect.Type, com.google.gson.JsonDeserializationContext):java.lang.Object");
    }
}
