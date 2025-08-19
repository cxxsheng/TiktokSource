package com.ss.android.ugc.aweme.im.service.rips;

import X.AbstractC1860890yPs;
import X.C1860940yPx;
import X.C1860960yPz;
import X.C1861030yQ6;
import X.C1861260yQT;
import X.C1863050yTM;
import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class ContentState {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("description_span")
    public final List<AbstractC1860890yPs> LIZIZ;

    public final List<AbstractC1860890yPs> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public ContentState() {
        this("", CollectionsKt__CollectionsKt.emptyList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ContentState(String text, List<? extends AbstractC1860890yPs> descriptionSpan) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(descriptionSpan, "descriptionSpan");
        this.LIZ = text;
        this.LIZIZ = descriptionSpan;
    }

    public static final class DescriptionSpanDeserializer implements JsonDeserializer<List<? extends AbstractC1860890yPs>> {
        @Override // com.google.gson.JsonDeserializer
        public final List<? extends AbstractC1860890yPs> deserialize(JsonElement json, Type type, JsonDeserializationContext jsonDeserializationContext) {
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(json, "json");
            JsonArray asJsonArray = json.getAsJsonArray();
            Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
            ArrayList arrayList = new ArrayList();
            Iterator<JsonElement> it = asJsonArray.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                JsonObject asJsonObject = it.next().getAsJsonObject();
                int asInt = asJsonObject.get("type").getAsInt();
                if (asInt != 0) {
                    if (asInt != 1) {
                        if (asInt != 2) {
                            if (asInt != 3) {
                                if (asInt == 4) {
                                    arrayList.add(new C1861260yQT(asJsonObject.get("start").getAsInt(), asJsonObject.get("end").getAsInt()));
                                }
                            } else {
                                int asInt2 = asJsonObject.get("start").getAsInt();
                                int asInt3 = asJsonObject.get("end").getAsInt();
                                String asString = asJsonObject.get("url").getAsString();
                                int asInt4 = asJsonObject.get("width").getAsInt();
                                int asInt5 = asJsonObject.get("height").getAsInt();
                                Intrinsics.checkNotNull(asString);
                                arrayList.add(new C1860940yPx(asInt2, asInt3, asString, asInt4, asInt5));
                            }
                        } else {
                            arrayList.add(new C1861030yQ6(asJsonObject.get("start").getAsInt(), asJsonObject.get("end").getAsInt(), asJsonObject.get("resId").getAsInt()));
                        }
                    } else {
                        int asInt6 = asJsonObject.get("start").getAsInt();
                        int asInt7 = asJsonObject.get("end").getAsInt();
                        String asString2 = asJsonObject.get("emoji").getAsString();
                        Intrinsics.checkNotNull(asString2);
                        arrayList.add(new C1860960yPz(asInt6, asInt7, asString2));
                    }
                } else {
                    int asInt8 = asJsonObject.get("start").getAsInt();
                    int asInt9 = asJsonObject.get("end").getAsInt();
                    int asInt10 = asJsonObject.get("color").getAsInt();
                    JsonElement jsonElement = asJsonObject.get("is_fixed");
                    if (jsonElement != null) {
                        boolValueOf = Boolean.valueOf(jsonElement.getAsBoolean());
                    } else {
                        boolValueOf = null;
                    }
                    C1863050yTM c1863050yTM = new C1863050yTM(asInt8, asInt9, asInt10);
                    c1863050yTM.LJ(Intrinsics.areEqual(boolValueOf, Boolean.TRUE));
                    arrayList.add(c1863050yTM);
                }
            }
            return arrayList;
        }
    }
}
