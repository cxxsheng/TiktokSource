package com.ss.android.ugc.aweme.tools.draft.utils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializer;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;

/* loaded from: classes5.dex */
public final class CanvasVideoDataUpdateAdapter implements JsonDeserializer<CanvasVideoData> {
    public final Gson LIZ;

    public CanvasVideoDataUpdateAdapter() {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.enableComplexMapKeySerialization();
        this.LIZ = gsonBuilder.create();
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x01ac A[Catch: Exception -> 0x01b2, TRY_LEAVE, TryCatch #0 {Exception -> 0x01b2, blocks: (B:4:0x001b, B:6:0x0021, B:8:0x0057, B:9:0x005b, B:11:0x008c, B:13:0x0092, B:14:0x00a2, B:16:0x00a8, B:18:0x00b4, B:19:0x00df, B:21:0x00e5, B:23:0x00f4, B:25:0x0105, B:27:0x010b, B:28:0x012b, B:30:0x0131, B:31:0x0143, B:33:0x0154, B:35:0x015a, B:36:0x0167, B:38:0x016d, B:39:0x017f, B:40:0x0188, B:42:0x018e, B:43:0x0198, B:44:0x01ac), top: B:49:0x001b }] */
    @Override // com.google.gson.JsonDeserializer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData deserialize(com.google.gson.JsonElement r21, java.lang.reflect.Type r22, com.google.gson.JsonDeserializationContext r23) {
        /*
            Method dump skipped, instructions count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.utils.CanvasVideoDataUpdateAdapter.deserialize(com.google.gson.JsonElement, java.lang.reflect.Type, com.google.gson.JsonDeserializationContext):java.lang.Object");
    }
}
