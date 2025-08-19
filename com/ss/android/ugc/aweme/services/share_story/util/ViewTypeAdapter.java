package com.ss.android.ugc.aweme.services.share_story.util;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.ss.android.ugc.aweme.services.share_story.layout.ImageView;
import com.ss.android.ugc.aweme.services.share_story.layout.ShareContent;
import com.ss.android.ugc.aweme.services.share_story.layout.TextView;
import com.ss.android.ugc.aweme.services.share_story.layout.View;
import com.ss.android.ugc.aweme.services.share_story.layout.ViewContainer;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;

/* loaded from: classes11.dex */
public final class ViewTypeAdapter implements JsonSerializer<View>, JsonDeserializer<View> {
    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.gson.JsonDeserializer
    public View deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        JsonObject asJsonObject;
        JsonElement jsonElement2;
        View view;
        View view2;
        View view3;
        View view4;
        String asString = null;
        if (jsonElement != null && (asJsonObject = jsonElement.getAsJsonObject()) != null && (jsonElement2 = asJsonObject.get("type")) != null && (asString = jsonElement2.getAsString()) != null) {
            switch (asString.hashCode()) {
                case -410956671:
                    if (asString.equals("container")) {
                        if (jsonDeserializationContext == null || (view2 = (View) jsonDeserializationContext.deserialize(asJsonObject, ViewContainer.class)) == null) {
                            return new ViewContainer();
                        }
                        return view2;
                    }
                    break;
                case 3556653:
                    if (asString.equals("text")) {
                        if (jsonDeserializationContext == null || (view3 = (View) jsonDeserializationContext.deserialize(asJsonObject, TextView.class)) == null) {
                            return new TextView();
                        }
                        return view3;
                    }
                    break;
                case 100313435:
                    if (asString.equals("image")) {
                        if (jsonDeserializationContext == null || (view4 = (View) jsonDeserializationContext.deserialize(asJsonObject, ImageView.class)) == null) {
                            return new ImageView();
                        }
                        return view4;
                    }
                    break;
                case 533312410:
                    if (asString.equals("shareContent")) {
                        if (jsonDeserializationContext == null || (view = (View) jsonDeserializationContext.deserialize(asJsonObject, ShareContent.class)) == null) {
                            return new ShareContent();
                        }
                        return view;
                    }
                    break;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unknown view type: ");
        sb.append(asString);
        throw new JsonParseException(StringBuilderCache.release(sb));
    }

    @Override // com.google.gson.JsonSerializer
    public JsonElement serialize(View view, Type type, JsonSerializationContext jsonSerializationContext) {
        String id;
        String type2;
        JsonElement jsonElementSerialize;
        JsonElement jsonElementSerialize2;
        ArrayList arrayList;
        JsonElement jsonElementSerialize3;
        Object style;
        Object constraints;
        JsonObject jsonObject = new JsonObject();
        JsonElement jsonElementSerialize4 = null;
        if (view != null) {
            id = view.getId();
        } else {
            id = null;
        }
        jsonObject.addProperty("id", id);
        if (view != null) {
            type2 = view.getType();
        } else {
            type2 = null;
        }
        jsonObject.addProperty("type", type2);
        if (jsonSerializationContext != null) {
            if (view != null) {
                constraints = view.getConstraints();
            } else {
                constraints = null;
            }
            jsonElementSerialize = jsonSerializationContext.serialize(constraints);
        } else {
            jsonElementSerialize = null;
        }
        jsonObject.add("constraints", jsonElementSerialize);
        if (jsonSerializationContext != null) {
            if (view != null) {
                style = view.getStyle();
            } else {
                style = null;
            }
            jsonElementSerialize2 = jsonSerializationContext.serialize(style);
        } else {
            jsonElementSerialize2 = null;
        }
        jsonObject.add("style", jsonElementSerialize2);
        if (view instanceof TextView) {
            jsonObject.addProperty(MiPushMessage.KEY_CONTENT, ((TextView) view).getContent());
        } else {
            if (view instanceof ImageView) {
                ImageView imageView = (ImageView) view;
                jsonObject.addProperty("url", imageView.getUrl());
                if (jsonSerializationContext != null) {
                    jsonElementSerialize4 = jsonSerializationContext.serialize(imageView.getExtra());
                }
                jsonObject.add(MiPushMessage.KEY_EXTRA, jsonElementSerialize4);
                return jsonObject;
            }
            if (view instanceof ViewContainer) {
                List<View> subviews = ((ViewContainer) view).getSubviews();
                if (subviews != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(subviews, 10));
                    for (Object obj : subviews) {
                        if (jsonSerializationContext != null) {
                            jsonElementSerialize3 = jsonSerializationContext.serialize(obj);
                        } else {
                            jsonElementSerialize3 = null;
                        }
                        arrayList.add(jsonElementSerialize3);
                    }
                } else {
                    arrayList = null;
                }
                if (jsonSerializationContext != null) {
                    jsonElementSerialize4 = jsonSerializationContext.serialize(arrayList);
                }
                jsonObject.add("subviews", jsonElementSerialize4);
                return jsonObject;
            }
        }
        return jsonObject;
    }
}
