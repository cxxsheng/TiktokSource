package com.ss.android.ugc.aweme.compliance;

import X.C1257840ijD;
import X.C1882740yz7;
import X.InterfaceC1882800yzD;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes32.dex */
public final class StyleRecommendTextManager {
    public static final StyleRecommendTextManager LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C1257840ijD LIZJ;
    public static final HashMap<Integer, String> LIZLLL;
    public static final HashMap<Integer, String> LJ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(StyleRecommendTextManager.class, "styleRecommendConfig", "getStyleRecommendConfig()Lcom/ss/android/ugc/aweme/compliance/StyleRecommendTextManager$IStyleRecommendConfig;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZ = new StyleRecommendTextManager();
        LIZJ = new C1257840ijD(AFLambdaS335S0000000_37.get$arr$(443));
        LIZLLL = MapsKt__MapsKt.hashMapOf(TuplesKt.to(1, "猜你想搜"), TuplesKt.to(2, "推荐"), TuplesKt.to(3, "推荐"), TuplesKt.to(4, "推荐模板"), TuplesKt.to(5, "推荐话题"), TuplesKt.to(6, "添加推荐标题，能获得更多播放"), TuplesKt.to(7, "使用推荐音量"), TuplesKt.to(8, "为你推荐"), TuplesKt.to(9, "选择照片或视频，智能推荐模板"), TuplesKt.to(10, "猜你想搜"), TuplesKt.to(11, "推荐"), TuplesKt.to(12, "推荐特效"), TuplesKt.to(13, "猜你想搜"), TuplesKt.to(14, "为你推荐其他热门素材"), TuplesKt.to(15, "猜你想用"));
        LJ = MapsKt__MapsKt.hashMapOf(TuplesKt.to(1, "大家都在搜"), TuplesKt.to(2, "热门"), TuplesKt.to(3, "热门"), TuplesKt.to(4, "模板列表"), TuplesKt.to(5, "话题"), TuplesKt.to(6, "添加标题，能获得更多播放"), TuplesKt.to(7, "使用建议音量"), TuplesKt.to(8, "大家都在搜"), TuplesKt.to(9, "选择图片或视频，一键匹配模板"), TuplesKt.to(10, "大家都在搜"), TuplesKt.to(11, "探索"), TuplesKt.to(12, "精选特效"), TuplesKt.to(13, "大家都在搜"), TuplesKt.to(14, "为你精选其他热门素材"), TuplesKt.to(15, "猜你想用"));
    }

    @JvmStatic
    public static final String LIZ(int i) {
        InterfaceC1882800yzD interfaceC1882800yzD;
        HashMap<Integer, String> map;
        C1882740yz7 c1882740yz7Config;
        C1882740yz7 c1882740yz7Config2;
        StyleRecommendTextManager styleRecommendTextManager = LIZ;
        styleRecommendTextManager.getClass();
        C1257840ijD c1257840ijD = LIZJ;
        KProperty<?>[] kPropertyArr = LIZIZ;
        InterfaceC1882800yzD interfaceC1882800yzD2 = (InterfaceC1882800yzD) c1257840ijD.getValue(styleRecommendTextManager, kPropertyArr[0]);
        if ((interfaceC1882800yzD2 == null || (c1882740yz7Config2 = interfaceC1882800yzD2.config()) == null || !c1882740yz7Config2.LIZIZ) && (interfaceC1882800yzD = (InterfaceC1882800yzD) c1257840ijD.getValue(styleRecommendTextManager, kPropertyArr[0])) != null && (c1882740yz7Config = interfaceC1882800yzD.config()) != null && c1882740yz7Config.LIZ) {
            map = LIZLLL;
        } else {
            map = LJ;
        }
        String str = map.get(Integer.valueOf(i));
        if (str == null) {
            return "";
        }
        return str;
    }
}
