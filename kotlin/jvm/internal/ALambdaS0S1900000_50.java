package kotlin.jvm.internal;

import X.C1383040lz9;
import X.C2268221DjV;
import X.C2301101EvR;
import X.C2301111EvS;
import X.C743850Szs;
import android.util.LruCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import com.ss.android.ugc.gamora.editor.sticker.texttemplate.TextTemplateEffectHelper;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* loaded from: classes47.dex */
public class ALambdaS0S1900000_50 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public Object l7;
    public Object l8;
    public Object l9;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S1900000_50 aLambdaS0S1900000_50) {
        List<Effect> data = ((EffectListResponse) aLambdaS0S1900000_50.l8).getData();
        String str = aLambdaS0S1900000_50.s0;
        TextTemplateEffectHelper textTemplateEffectHelper = (TextTemplateEffectHelper) aLambdaS0S1900000_50.l9;
        ArrayList arrayList = (ArrayList) aLambdaS0S1900000_50.l6;
        ArrayList arrayList2 = (ArrayList) aLambdaS0S1900000_50.l7;
        JsonArray jsonArray = (JsonArray) aLambdaS0S1900000_50.l3;
        for (Effect effect : data) {
            String unzipPath = effect.getUnzipPath();
            if (Intrinsics.areEqual(str, "fonts")) {
                textTemplateEffectHelper.getClass();
                unzipPath = TextTemplateEffectHelper.LJIIL(unzipPath);
            }
            arrayList.add(effect.getResourceId());
            arrayList2.add(unzipPath);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("resource_id", effect.getResourceId());
            jsonObject.addProperty(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, unzipPath);
            jsonArray.add(jsonObject);
        }
        if (((AtomicInteger) aLambdaS0S1900000_50.l1).decrementAndGet() == 0) {
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.add("depend_resource_list", (JsonArray) aLambdaS0S1900000_50.l3);
            String json = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), (JsonElement) jsonObject2);
            LruCache<String, C2301101EvR> lruCache = ((TextTemplateEffectHelper) aLambdaS0S1900000_50.l9).LIZJ;
            String effectId = ((Effect) aLambdaS0S1900000_50.l2).getEffectId();
            Intrinsics.checkNotNull(json);
            C1383040lz9.LIZIZ(lruCache, effectId, new C2301101EvR(json, (ArrayList) aLambdaS0S1900000_50.l6, (ArrayList) aLambdaS0S1900000_50.l7));
            Disposable disposableRemove = ((TextTemplateEffectHelper) aLambdaS0S1900000_50.l9).LJ.remove(((Effect) aLambdaS0S1900000_50.l2).getEffectId());
            if (disposableRemove != null) {
                disposableRemove.dispose();
            }
            Function1 function1 = (Function1) aLambdaS0S1900000_50.l4;
            if (function1 != null) {
                function1.invoke(100);
            }
            Function4 function4 = (Function4) aLambdaS0S1900000_50.l5;
            if (function4 != null) {
                function4.invoke((Effect) aLambdaS0S1900000_50.l2, json, (ArrayList) aLambdaS0S1900000_50.l6, (ArrayList) aLambdaS0S1900000_50.l7);
            }
            TextTemplateEffectHelper textTemplateEffectHelper2 = (TextTemplateEffectHelper) aLambdaS0S1900000_50.l9;
            long jCurrentTimeMillis = System.currentTimeMillis() - ((TextTemplateEffectHelper) aLambdaS0S1900000_50.l9).LIZLLL;
            textTemplateEffectHelper2.getClass();
            TextTemplateEffectHelper.LJIIJJI(jCurrentTimeMillis, "text_template_download_res");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS0S1900000_50 aLambdaS0S1900000_50) {
        List<Effect> data = ((EffectListResponse) aLambdaS0S1900000_50.l8).getData();
        String str = aLambdaS0S1900000_50.s0;
        TextTemplateEffectHelper textTemplateEffectHelper = (TextTemplateEffectHelper) aLambdaS0S1900000_50.l9;
        ArrayList arrayList = (ArrayList) aLambdaS0S1900000_50.l6;
        ArrayList arrayList2 = (ArrayList) aLambdaS0S1900000_50.l7;
        JsonArray jsonArray = (JsonArray) aLambdaS0S1900000_50.l3;
        for (Effect effect : data) {
            String unzipPath = effect.getUnzipPath();
            if (Intrinsics.areEqual(str, "fonts")) {
                textTemplateEffectHelper.getClass();
                unzipPath = TextTemplateEffectHelper.LJIIL(unzipPath);
            }
            arrayList.add(effect.getResourceId());
            arrayList2.add(unzipPath);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("resource_id", effect.getResourceId());
            jsonObject.addProperty(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, unzipPath);
            jsonArray.add(jsonObject);
        }
        if (((AtomicInteger) aLambdaS0S1900000_50.l1).decrementAndGet() == 0) {
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.add("depend_resource_list", (JsonArray) aLambdaS0S1900000_50.l3);
            String json = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), (JsonElement) jsonObject2);
            LruCache<String, C2301111EvS> lruCache = TextTemplateEffectHelper.LJIIIZ;
            String effectId = ((Effect) aLambdaS0S1900000_50.l2).getEffectId();
            Effect effect2 = (Effect) aLambdaS0S1900000_50.l2;
            Intrinsics.checkNotNull(json);
            C1383040lz9.LIZIZ(lruCache, effectId, new C2301111EvS(effect2, json, (ArrayList) aLambdaS0S1900000_50.l6, (ArrayList) aLambdaS0S1900000_50.l7));
            Disposable disposableRemove = ((TextTemplateEffectHelper) aLambdaS0S1900000_50.l9).LJ.remove(((Effect) aLambdaS0S1900000_50.l2).getEffectId());
            if (disposableRemove != null) {
                disposableRemove.dispose();
            }
            Function1 function1 = (Function1) aLambdaS0S1900000_50.l4;
            if (function1 != null) {
                function1.invoke(100);
            }
            Function4 function4 = (Function4) aLambdaS0S1900000_50.l5;
            if (function4 != null) {
                function4.invoke((Effect) aLambdaS0S1900000_50.l2, json, (ArrayList) aLambdaS0S1900000_50.l6, (ArrayList) aLambdaS0S1900000_50.l7);
            }
            TextTemplateEffectHelper textTemplateEffectHelper2 = (TextTemplateEffectHelper) aLambdaS0S1900000_50.l9;
            long jCurrentTimeMillis = System.currentTimeMillis() - ((TextTemplateEffectHelper) aLambdaS0S1900000_50.l9).LIZLLL;
            textTemplateEffectHelper2.getClass();
            TextTemplateEffectHelper.LJIIJJI(jCurrentTimeMillis, "text_template_download_res");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S1900000_50 aLambdaS0S1900000_50) {
        List<Effect> data = ((EffectListResponse) aLambdaS0S1900000_50.l8).getData();
        String str = aLambdaS0S1900000_50.s0;
        TextTemplateEffectHelper textTemplateEffectHelper = (TextTemplateEffectHelper) aLambdaS0S1900000_50.l9;
        ArrayList arrayList = (ArrayList) aLambdaS0S1900000_50.l6;
        ArrayList arrayList2 = (ArrayList) aLambdaS0S1900000_50.l7;
        JsonArray jsonArray = (JsonArray) aLambdaS0S1900000_50.l3;
        for (Effect effect : data) {
            String unzipPath = effect.getUnzipPath();
            if (Intrinsics.areEqual(str, "fonts")) {
                textTemplateEffectHelper.getClass();
                unzipPath = TextTemplateEffectHelper.LJIIL(unzipPath);
            }
            arrayList.add(effect.getResourceId());
            arrayList2.add(unzipPath);
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("resource_id", effect.getResourceId());
            jsonObject.addProperty(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, unzipPath);
            jsonArray.add(jsonObject);
        }
        if (((AtomicInteger) aLambdaS0S1900000_50.l1).decrementAndGet() == 0) {
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.add("depend_resource_list", (JsonArray) aLambdaS0S1900000_50.l3);
            String json = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), (JsonElement) jsonObject2);
            LruCache<String, C2301101EvR> lruCache = ((TextTemplateEffectHelper) aLambdaS0S1900000_50.l9).LIZJ;
            String effectId = ((Effect) aLambdaS0S1900000_50.l2).getEffectId();
            Intrinsics.checkNotNull(json);
            C1383040lz9.LIZIZ(lruCache, effectId, new C2301101EvR(json, (ArrayList) aLambdaS0S1900000_50.l6, (ArrayList) aLambdaS0S1900000_50.l7));
            Disposable disposableRemove = ((TextTemplateEffectHelper) aLambdaS0S1900000_50.l9).LJ.remove(((Effect) aLambdaS0S1900000_50.l2).getEffectId());
            if (disposableRemove != null) {
                disposableRemove.dispose();
            }
            Function1 function1 = (Function1) aLambdaS0S1900000_50.l4;
            if (function1 != null) {
                function1.invoke(100);
            }
            Function4 function4 = (Function4) aLambdaS0S1900000_50.l5;
            if (function4 != null) {
                function4.invoke((Effect) aLambdaS0S1900000_50.l2, json, (ArrayList) aLambdaS0S1900000_50.l6, (ArrayList) aLambdaS0S1900000_50.l7);
            }
            TextTemplateEffectHelper textTemplateEffectHelper2 = (TextTemplateEffectHelper) aLambdaS0S1900000_50.l9;
            long jCurrentTimeMillis = System.currentTimeMillis() - ((TextTemplateEffectHelper) aLambdaS0S1900000_50.l9).LIZLLL;
            textTemplateEffectHelper2.getClass();
            TextTemplateEffectHelper.LJIIJJI(jCurrentTimeMillis, "text_template_download_res");
            C743850Szs.LIZJ.LJIIL("fetchNewTextTemplateDependenceInfo", ">>>下载完了所有资源 <<<");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S1900000_50(EffectListResponse effectListResponse, EffectListResponse effectListResponse2, AtomicInteger atomicInteger, TextTemplateEffectHelper textTemplateEffectHelper, Effect effect, ArrayList<String> arrayList, ArrayList<String> arrayList2, Function1<? super Integer, Unit> function1, Function4<? super Effect, ? super String, ? super List<String>, ? super List<String>, Unit> function4, String str, JsonArray jsonArray) {
        super(0);
        this.$t = jsonArray;
        this.l8 = effectListResponse;
        this.l1 = effectListResponse2;
        this.l9 = atomicInteger;
        this.l2 = textTemplateEffectHelper;
        this.l6 = effect;
        this.l7 = arrayList;
        this.l4 = arrayList2;
        this.l5 = function1;
        this.s0 = function4;
        this.l3 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS0S1900000_50(EffectListResponse effectListResponse, EffectListResponse effectListResponse2, AtomicInteger atomicInteger, Effect effect, ArrayList<String> arrayList, ArrayList<String> arrayList2, TextTemplateEffectHelper textTemplateEffectHelper, Function1<? super Integer, Unit> function1, Function4<? super Effect, ? super String, ? super List<String>, ? super List<String>, Unit> function4, String str, JsonArray jsonArray) {
        super(0);
        this.$t = jsonArray;
        this.l8 = effectListResponse;
        this.l1 = effectListResponse2;
        this.l2 = atomicInteger;
        this.l6 = effect;
        this.l7 = arrayList;
        this.l9 = arrayList2;
        this.l4 = textTemplateEffectHelper;
        this.l5 = function1;
        this.s0 = function4;
        this.l3 = str;
    }
}
