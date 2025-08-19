package com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle;

import X.C765610Tts;
import X.C772300UBd;
import android.graphics.Bitmap;
import com.bytedance.ies.nleimage.jni.Resource;
import com.bytedance.ies.nleimage.jni.ResourceHandler;
import com.bytedance.ies.nleimage.jni.ResourceType;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PreviewNleResourceManager extends ResourceHandler {
    public String LIZJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final HashMap<String, Bitmap> LIZ = new HashMap<>();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(405));
    public final ArrayList<String> LIZLLL = new ArrayList<>();
    public final HashMap<String, String> LJ = new HashMap<>();

    public PreviewNleResourceManager() {
        MapsKt__MapsKt.hashMapOf(TuplesKt.to("6988020727135867428", "fb0a1e7db594084397b446b368a371c4"), TuplesKt.to("6979515763438653960", "fb0a1e7db594084397b446b368a371c4"), TuplesKt.to("6979515714705035806", "fb0a1e7db594084397b446b368a371c4"), TuplesKt.to("6979515714059112996", "fb0a1e7db594084397b446b368a371c4"), TuplesKt.to("6997981787771113998", "veimage/composer_fliter_02"), TuplesKt.to("7033757251093402143", "veimage/filter_chuxue"), TuplesKt.to("7021441398964490783", "veimage/filter_guaidan"), TuplesKt.to("7021440702017966628", "veimage/filter_nanguadeng"), TuplesKt.to("7002850353758605831", "veimage/effect_beijingtuoying"), TuplesKt.to("6961363953549054501", "veimage/effect_naiyoumianmo"), TuplesKt.to("6865215014387585544", "203ab0425f451ce775e39a3cc06736c4"), TuplesKt.to("6979848855202304549", "279d397d20e4e229f0ce9869eddb8375"), TuplesKt.to("821779", "c94628284fb8938fc62e121213de944b"), TuplesKt.to("899643", "34145a162af6db4c194af88da76c4619"), TuplesKt.to("965860", "e20e85373c4de45a72b4915838f4a268/默陌专辑手写体.ttf"), TuplesKt.to("1456277", "4ed8c63aa48a9958f3c2747e6f94fa2e"), TuplesKt.to("1126846", "96e8e74b61beae42f14d593e34aa1d95/DFPKingGothicGB-Medium.ttf"), TuplesKt.to("1437194", "3560af6a1c69774b0c1eaf7daac50baf"), TuplesKt.to("1127090", "ad362abbad0e065d3a66ddbb0a17751f/DFPKingGothic-Medium.ttf"), TuplesKt.to("1127088", "f260e4c632f48fca8b359a50ced3e3a7/DFPKingGothicTC-Medium.ttf"), TuplesKt.to("1127086", "f99fc339f73dbc50ff17261ae477bc2d/DFPKingGothicKR-Medium.ttf"), TuplesKt.to("897307", "3c4f5814b3e270dc3bd0b3bacdd15c5c/WenYue-XinQingNianTi-W8-J.otf"), TuplesKt.to("816875", "db101464d1c5ab5e07df6422b42da4c7"), TuplesKt.to("1210872", "2b5a64ac923c0e553232297bba8a0990"), TuplesKt.to("1102252", "1c62b92fcf52cc6d458e743d5c68d91b"));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(569));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(388));
    }

    @Override // com.bytedance.ies.nleimage.jni.ResourceHandler
    public final Object GetResourceObject(Resource resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        Bitmap bitmap = this.LIZ.get(resource.LIZJ());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetResourceObject ");
        sb.append(resource.LIZJ());
        sb.append(" result = ");
        sb.append(bitmap);
        C765610Tts.LIZ("NleResourceManager", StringBuilderCache.release(sb));
        return bitmap;
    }

    @Override // com.bytedance.ies.nleimage.jni.ResourceHandler
    public final String GetResource(Resource resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetResource ");
        sb.append(resource.LIZJ());
        sb.append(',');
        sb.append(resource.LIZIZ());
        sb.append(',');
        sb.append(resource.LIZLLL());
        C765610Tts.LIZ("NleResourceManager", StringBuilderCache.release(sb));
        ResourceType resourceTypeLIZLLL = resource.LIZLLL();
        Intrinsics.checkNotNull(resourceTypeLIZLLL);
        switch (C772300UBd.LIZ[resourceTypeLIZLLL.ordinal()]) {
            case 1:
                String strLIZJ = resource.LIZJ();
                Intrinsics.checkNotNullExpressionValue(strLIZJ, "getResource_id(...)");
                return strLIZJ;
            case 2:
            case 3:
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LIZJ);
                sb2.append('/');
                sb2.append(resource.LIZJ());
                return StringBuilderCache.release(sb2);
            case 4:
                if (this.LJ.containsKey(resource.LIZJ())) {
                    String str = this.LJ.get(resource.LIZJ());
                    Intrinsics.checkNotNull(str);
                    return str;
                }
                if (this.LIZLLL.size() <= 0) {
                    return "";
                }
                this.LJ.put(resource.LIZJ(), this.LIZLLL.get(0));
                String str2 = this.LJ.get(resource.LIZJ());
                Intrinsics.checkNotNull(str2);
                return str2;
            case 5:
                return "";
            case 6:
                String strLIZJ2 = resource.LIZJ();
                Intrinsics.checkNotNullExpressionValue(strLIZJ2, "getResource_id(...)");
                return strLIZJ2;
            case 7:
            case 8:
            case 9:
                String strLIZIZ = resource.LIZIZ();
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getEffect_id(...)");
                String str3 = (String) ((ConcurrentHashMap) this.LJFF.getValue()).get(strLIZIZ);
                if (str3 == null) {
                    Object value = this.LIZIZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    String string = ((Keva) value).getString(strLIZIZ, "");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    return string;
                }
                return str3;
            default:
                String strLIZJ3 = resource.LIZJ();
                Intrinsics.checkNotNullExpressionValue(strLIZJ3, "getResource_id(...)");
                return strLIZJ3;
        }
    }
}
