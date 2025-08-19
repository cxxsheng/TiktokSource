package com.ss.android.ugc.aweme.search.ai.specificbiz.mob;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiTop1FoldViewEvent;
import com.ss.android.ugc.aweme.search.component.ui.event.SearchAiPageEvent;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public abstract class AiTop1FoldViewEvent<T extends AiTop1FoldViewEvent<T>> extends SearchAiPageEvent<T> {
    public final void LJLLI(JsonObject jsonObject) {
        String asString;
        if (jsonObject == null) {
            Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiTop1FoldViewEvent");
            return;
        }
        Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
            String str = (String) key;
            JsonElement jsonElement = (JsonElement) entry.getValue();
            if (jsonElement != null) {
                asString = jsonElement.getAsString();
            } else {
                asString = null;
            }
            LJJI(str, asString);
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.ai.specificbiz.mob.AiTop1FoldViewEvent");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiTop1FoldViewEvent(String eventName, FeedStructModel top1Struct, String str) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(top1Struct, "top1Struct");
        LJLLI(top1Struct.getLog());
        LJLLI(top1Struct.getFeedModel().getLog());
        LJJLIIIJL(String.valueOf(top1Struct.getLog()));
        LJLJL(str);
        LJLJLJ(ProfileManager.VERSION);
        LJJLIIJ(top1Struct.getIndexInFlatList());
        LJJIIJ("a1128.b9768.c222587.d0");
    }
}
