package com.ss.android.ugc.gamora.editor.effectsticker.fetcher;

import X.C0G6M;
import X.C2306281F9b;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateScene;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class DefaultImageTemplateRepository implements C0G6M {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(821));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(820));

    @Override // X.C0G6M
    public final DefaultImageTemplateResourceDownloader LIZ() {
        return new DefaultImageTemplateResourceDownloader();
    }

    @Override // X.C0G6M
    public final Observable<C2306281F9b> LIZIZ() {
        JsonObject jsonObject = new JsonObject();
        for (Map.Entry entry : ((Map) this.LIZIZ.getValue()).entrySet()) {
            Object value = entry.getValue();
            if (value instanceof Number) {
                String str = (String) entry.getKey();
                Object value2 = entry.getValue();
                Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.Number");
                jsonObject.addProperty(str, (Number) value2);
            } else if (value instanceof String) {
                String str2 = (String) entry.getKey();
                Object value3 = entry.getValue();
                Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.String");
                jsonObject.addProperty(str2, (String) value3);
            } else if (value instanceof Boolean) {
                String str3 = (String) entry.getKey();
                Object value4 = entry.getValue();
                Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type kotlin.Boolean");
                jsonObject.addProperty(str3, (Boolean) value4);
            }
        }
        jsonObject.addProperty("count", (Number) 1000);
        jsonObject.addProperty("cursor", (Number) 0);
        jsonObject.addProperty(Scene.SCENE_SERVICE, Integer.valueOf(ImageTemplateScene.IMAGE_EFFECT.getValue()));
        jsonObject.addProperty("template_version", NLEImageSwigJNI.NLEImage_getMaxVersion());
        return ((ImageTemplateApi) this.LIZ.getValue()).getTemplatePanel(jsonObject, "");
    }
}
