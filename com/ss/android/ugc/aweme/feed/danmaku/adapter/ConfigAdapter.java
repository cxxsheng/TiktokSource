package com.ss.android.ugc.aweme.feed.danmaku.adapter;

import X.C0UN2;
import X.C0X8N;
import X.C398430Fd0;
import X.C817760Vvn;
import X.C831620Wd3;
import X.InterfaceC830320Wax;
import X.InterfaceC830340Waz;
import X.InterfaceC831630Wd4;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.api.GlobalApiKt;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuApi;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;
import com.ss.android.ugc.aweme.feed.danmaku.model.bean.ConfEndType;
import com.ss.android.ugc.aweme.feed.danmaku.model.bean.ConfigContentBean;
import com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuConfigSaveUtil;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.BiConsumer;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS422S0000000_9;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class ConfigAdapter implements InterfaceC830320Wax, InterfaceC830340Waz {
    public static final Lazy<Pair<Float, Float>> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(227));
    public final /* synthetic */ InterfaceC830340Waz LIZIZ;
    public final InterfaceC831630Wd4 LIZJ;
    public final Lazy LIZLLL;

    @Override // X.InterfaceC830340Waz
    public final List<String> LJ() {
        return this.LIZIZ.LJ();
    }

    @Override // X.InterfaceC830340Waz
    public final List<Float> LJI() {
        return this.LIZIZ.LJI();
    }

    @Override // X.InterfaceC830340Waz
    public final int LJII() {
        return this.LIZIZ.LJII();
    }

    @Override // X.InterfaceC830340Waz
    public final int LJIIIZ() {
        return this.LIZIZ.LJIIIZ();
    }

    @Override // X.InterfaceC830340Waz
    public final long LJIJ() {
        return this.LIZIZ.LJIJ();
    }

    @Override // X.InterfaceC830340Waz
    public final float LJIJI() {
        return this.LIZIZ.LJIJI();
    }

    @Override // X.InterfaceC830340Waz
    public final List<Pair<Long, String>> LJIJJLI() {
        return this.LIZIZ.LJIJJLI();
    }

    @Override // X.InterfaceC830340Waz
    public final List<Triple<Integer, Float, String>> LJIL() {
        return this.LIZIZ.LJIL();
    }

    @Override // X.InterfaceC830340Waz
    public final List<Integer> LJJIII() {
        return this.LIZIZ.LJJIII();
    }

    @Override // X.InterfaceC830340Waz
    public final int LJJIJ() {
        return this.LIZIZ.LJJIJ();
    }

    @Override // X.InterfaceC830320Wax
    public final float LJJ() {
        return LJIJI();
    }

    @Override // X.InterfaceC830320Wax
    public final double LJIIL() {
        return LJIJ() * 1.0d;
    }

    @Override // X.InterfaceC830320Wax
    public final int LJIJJ() {
        return LJIJJLI().size();
    }

    @Override // X.InterfaceC830320Wax
    public final int LJJII() {
        return LJIL().size();
    }

    @Override // X.InterfaceC830320Wax
    public final Pair<Float, Float> LJJIJIIJI() {
        return LJ.getValue();
    }

    @Override // X.InterfaceC830320Wax
    public final int LJJIJIIJIL() {
        List<Integer> listLJJIII = LJJIII();
        if (listLJJIII != null) {
            return listLJJIII.size();
        }
        return 0;
    }

    @Override // X.InterfaceC830320Wax
    public final float getAlpha() {
        return this.LIZJ.getCommonConfig().LIZ * 100;
    }

    @Override // X.InterfaceC830320Wax
    public final void restore() {
        ThreadUtilsKt.runOnMainThread(new ALambdaS545S0200000_20(this, DanmakuConfigSaveUtil.LIZIZ(), 42));
    }

    @Override // X.InterfaceC830320Wax
    public final boolean LIZJ() {
        return Intrinsics.areEqual(this.LIZJ.LIZJ().getValue(), Boolean.TRUE);
    }

    @Override // X.InterfaceC830320Wax
    public final int LJIIJJI() {
        List<Pair<Long, String>> listLJIJJLI = LJIJJLI();
        int iLJII = LJII();
        Iterator<Pair<Long, String>> it = listLJIJJLI.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (it.next().getFirst().longValue() == this.LIZJ.LJ().LJ) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() >= 0) {
            return numValueOf.intValue();
        }
        return iLJII;
    }

    @Override // X.InterfaceC830320Wax
    public final int LJIILJJIL() {
        List<Triple<Integer, Float, String>> listLJIL = LJIL();
        int iLJIIIZ = LJIIIZ();
        Iterator<Triple<Integer, Float, String>> it = listLJIL.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (it.next().getSecond().floatValue() == this.LIZJ.LLJI().LIZ) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() >= 0) {
            return numValueOf.intValue();
        }
        return iLJIIIZ;
    }

    @Override // X.InterfaceC830320Wax
    public final boolean LJFF() throws Throwable {
        ConfigContentBean configContentBeanLIZIZ = DanmakuConfigSaveUtil.LIZIZ();
        Set<String> set = this.LIZJ.LIZLLL().LIZIZ;
        String jSONString = FormatExtensionKtKt.toJSONString(set);
        if (this.LIZJ.LIZLLL().LIZ == configContentBeanLIZIZ.getBlockingWordsSwitch() && Intrinsics.areEqual(set, DanmakuConfigSaveUtil.LJ)) {
            return false;
        }
        ConfigContentBean configContentBeanCopy = configContentBeanLIZIZ.copy(configContentBeanLIZIZ.confEndType, configContentBeanLIZIZ.opacity, configContentBeanLIZIZ.fontSize, configContentBeanLIZIZ.speed, configContentBeanLIZIZ.region, configContentBeanLIZIZ.f36switch, configContentBeanLIZIZ.fromDefault, configContentBeanLIZIZ.isMaskEnabled, this.LIZJ.LIZLLL().LIZ, jSONString, configContentBeanLIZIZ.landScapeRegion, configContentBeanLIZIZ.switchFrom, configContentBeanLIZIZ.smartModeSwitch, configContentBeanLIZIZ.opacityFromDefault, configContentBeanLIZIZ.fontSizeFromDefault, configContentBeanLIZIZ.speedFromDefault, configContentBeanLIZIZ.regionFromDefault, configContentBeanLIZIZ.smartModeSwitchFromDefault, configContentBeanLIZIZ.sourceFrom);
        DanmakuConfigSaveUtil.LJI(configContentBeanCopy);
        String key = this.LIZJ.getKey();
        if (Intrinsics.areEqual(key, "landscape")) {
            DanmakuConfigSaveUtil.LJII(configContentBeanCopy, "portrait");
        } else if (Intrinsics.areEqual(key, "portrait")) {
            DanmakuConfigSaveUtil.LJII(configContentBeanCopy, "landscape");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("conf_end_type", String.valueOf(((ConfEndType) this.LIZLLL.getValue()).getValue()));
        linkedHashMap.put("blocking_words_switch", String.valueOf(this.LIZJ.LIZLLL().LIZ));
        linkedHashMap.put("blocking_word_list", jSONString);
        linkedHashMap.put("enter_method", "block_works");
        LJJIJLIJ(linkedHashMap);
        return true;
    }

    @Override // X.InterfaceC830320Wax
    public final ConfigContentBean LJIIZILJ() {
        int iLJJIJ;
        int region;
        boolean regionFromDefault;
        Object next;
        int iIntValue;
        ConfigContentBean configContentBeanLIZIZ = DanmakuConfigSaveUtil.LIZIZ();
        if (this.LIZJ.LJ().LIZJ <= 0.0f && LJJIII() != null) {
            List<Integer> listLJJIII = LJJIII();
            iLJJIJ = LJJIJ();
            Iterator<Integer> it = listLJJIII.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    if (it.next().intValue() == this.LIZJ.LJ().LIZ) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            Integer numValueOf = Integer.valueOf(i);
            if (numValueOf.intValue() >= 0) {
                iLJJIJ = numValueOf.intValue();
            }
        } else {
            List<Float> listLJI = LJI();
            iLJJIJ = LJJIJ();
            Iterator<Float> it2 = listLJI.iterator();
            int i2 = 0;
            while (true) {
                if (it2.hasNext()) {
                    if (it2.next().floatValue() == this.LIZJ.LJ().LIZJ) {
                        break;
                    }
                    i2++;
                } else {
                    i2 = -1;
                    break;
                }
            }
            Integer numValueOf2 = Integer.valueOf(i2);
            if (numValueOf2.intValue() >= 0) {
                iLJJIJ = numValueOf2.intValue();
            }
        }
        int landScapeRegion = iLJJIJ + 1;
        boolean zAreEqual = Intrinsics.areEqual(this.LIZJ.getKey(), "landscape");
        int i3 = (int) (this.LIZJ.getCommonConfig().LIZ * 100.0f);
        boolean zAreEqual2 = Intrinsics.areEqual(this.LIZJ.LIZJ().getValue(), Boolean.TRUE);
        if (zAreEqual) {
            region = configContentBeanLIZIZ.getRegion();
            regionFromDefault = configContentBeanLIZIZ.getRegionFromDefault();
        } else {
            region = landScapeRegion;
            regionFromDefault = this.LIZJ.LJ().LIZIZ;
        }
        Iterator<T> it3 = LJIL().iterator();
        while (true) {
            if (it3.hasNext()) {
                next = it3.next();
                if (((Number) ((Triple) next).getSecond()).floatValue() == this.LIZJ.LLJI().LIZ) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Triple triple = (Triple) next;
        if (triple != null) {
            iIntValue = ((Number) triple.getFirst()).intValue();
        } else {
            iIntValue = LJIL().get(LJIIIZ()).getFirst().intValue();
        }
        List<Pair<Long, String>> listLJIJJLI = LJIJJLI();
        int iLJII = LJII();
        Iterator<Pair<Long, String>> it4 = listLJIJJLI.iterator();
        int i4 = 0;
        while (true) {
            if (it4.hasNext()) {
                if (it4.next().getFirst().longValue() == this.LIZJ.LJ().LJ) {
                    break;
                }
                i4++;
            } else {
                i4 = -1;
                break;
            }
        }
        Integer numValueOf3 = Integer.valueOf(i4);
        if (numValueOf3.intValue() >= 0) {
            iLJII = numValueOf3.intValue();
        }
        int i5 = iLJII + 1;
        if (!zAreEqual) {
            landScapeRegion = configContentBeanLIZIZ.getLandScapeRegion();
        }
        return configContentBeanLIZIZ.copy(configContentBeanLIZIZ.confEndType, i3, iIntValue, i5, region, configContentBeanLIZIZ.f36switch, configContentBeanLIZIZ.fromDefault, configContentBeanLIZIZ.isMaskEnabled, configContentBeanLIZIZ.blockingWordsSwitch, configContentBeanLIZIZ.blockingWords, landScapeRegion, configContentBeanLIZIZ.switchFrom, zAreEqual2, configContentBeanLIZIZ.opacityFromDefault, configContentBeanLIZIZ.fontSizeFromDefault, configContentBeanLIZIZ.speedFromDefault, regionFromDefault, configContentBeanLIZIZ.smartModeSwitchFromDefault, configContentBeanLIZIZ.sourceFrom);
    }

    @Override // X.InterfaceC830320Wax
    public final void LJIIJ(boolean z) {
        this.LIZJ.LIZJ().postValue(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC830320Wax
    public final void LJIILLIIL(boolean z) {
        this.LIZJ.LIZLLL().LIZIZ(z);
    }

    @Override // X.InterfaceC830320Wax
    public final void LJJI(ConfigContentBean snapshot) {
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        C831620Wd3.LIZ(this.LIZJ, this, snapshot);
    }

    @Override // X.InterfaceC830320Wax
    public final void setAlpha(float f) {
        this.LIZJ.getCommonConfig().LIZ(f / 100.0f);
    }

    @Override // X.InterfaceC830320Wax
    public final String LJJIIJ(float f) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(MathKt__MathJVMKt.roundToInt(f));
        sb.append('%');
        return StringBuilderCache.release(sb);
    }

    public static void LJJIJLIJ(Map map) throws Throwable {
        if (!AccountProxyService.userService().isLogin()) {
            return;
        }
        DanmakuApi.LIZ.getClass();
        Single<BaseResponse> singleObserveOn = C398430Fd0.LIZ().postDanmakuConfig(map).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        final AFLambdaS422S0000000_9 aFLambdaS422S0000000_9 = AFLambdaS422S0000000_9.get$arr$(8);
        singleObserveOn.subscribe(new BiConsumer(aFLambdaS422S0000000_9) { // from class: X.0X8n
            public final /* synthetic */ Function2 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS422S0000000_9, "function");
                this.a = aFLambdaS422S0000000_9;
            }

            @Override // io.reactivex.functions.BiConsumer
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                this.a.invoke(obj, obj2);
            }
        });
    }

    @Override // X.InterfaceC830320Wax
    public final void LJIILIIL(int i) {
        Triple<Integer, Float, String> triple = (Triple) CollectionsKt___CollectionsKt.getOrNull(LJIL(), i);
        if (triple == null) {
            triple = LJIL().get(LJIIIZ());
        }
        this.LIZJ.LLJI().LIZ(triple.getSecond().floatValue());
    }

    @Override // X.InterfaceC830320Wax
    public final String LJJIFFI(int i) {
        Triple<Integer, Float, String> triple = (Triple) CollectionsKt___CollectionsKt.getOrNull(LJIL(), i);
        if (triple == null) {
            triple = LJIL().get(LJIIIZ());
        }
        return triple.getThird();
    }

    @Override // X.InterfaceC830320Wax
    public final String LJJIIJZLJL(int i) {
        Pair<Long, String> pair = (Pair) CollectionsKt___CollectionsKt.getOrNull(LJIJJLI(), i);
        if (pair == null) {
            pair = LJIJJLI().get(LJII());
        }
        return pair.getSecond();
    }

    @Override // X.InterfaceC830320Wax
    public final void LJJIIZI(int i) {
        Pair<Long, String> pair = (Pair) CollectionsKt___CollectionsKt.getOrNull(LJIJJLI(), i);
        if (pair == null) {
            pair = LJIJJLI().get(LJII());
        }
        this.LIZJ.LJ().LJ(pair.getFirst().longValue());
    }

    @Override // X.InterfaceC830320Wax
    public final void LIZLLL(C0X8N action) {
        Intrinsics.checkNotNullParameter(action, "action");
        final List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.LIZJ.LIZLLL().LIZIZ);
        int i = C0UN2.LIZ[action.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                GlobalApiKt.ifNotNull(action.LIZIZ, action.LIZJ, new Function2<String, String, Unit>() { // from class: com.ss.android.ugc.aweme.feed.danmaku.adapter.ConfigAdapter$modifyBlockingWords$4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
                        String origin = str;
                        String text = str2;
                        Intrinsics.checkNotNullParameter(origin, "origin");
                        Intrinsics.checkNotNullParameter(text, "text");
                        mutableList.set(mutableList.indexOf(origin), text);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                String str = action.LIZJ;
                if (str != null) {
                    mutableList.remove(str);
                }
            }
        } else {
            Iterator<T> it = this.LIZJ.LIZLLL().LIZIZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(next, action.LIZJ)) {
                    if (next == null) {
                        break;
                    }
                }
            }
            String str2 = action.LIZJ;
            if (str2 != null) {
                mutableList.add(0, str2);
            }
        }
        this.LIZJ.LIZLLL().LIZ(CollectionsKt___CollectionsKt.toSet(mutableList));
    }

    @Override // X.InterfaceC830320Wax
    public final int LJJIIZ(boolean z) {
        List<Integer> listLJJIII = LJJIII();
        if (listLJJIII != null) {
            int iLJJIJ = LJJIJ();
            Iterator<Integer> it = listLJJIII.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    if (it.next().intValue() == this.LIZJ.LJ().LIZ) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            Integer numValueOf = Integer.valueOf(i);
            if (numValueOf.intValue() >= 0) {
                return numValueOf.intValue();
            }
            return iLJJIJ;
        }
        return LJJIJ();
    }

    @Override // X.InterfaceC830320Wax
    public final String LJJIJIL(int i) {
        float f = this.LIZJ.LJ().LIZJ;
        if (f == 0.25f) {
            return String.valueOf(C817760Vvn.LJFF(R.string.__res_0x7f112fa9));
        }
        if (f == 0.5f) {
            return String.valueOf(C817760Vvn.LJFF(R.string.__res_0x7f112f96));
        }
        if (f == 0.75f) {
            return String.valueOf(C817760Vvn.LJFF(R.string.__res_0x7f112f95));
        }
        if (f == 1.0f) {
            return String.valueOf(C817760Vvn.LJFF(R.string.__res_0x7f112f87));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ.LJ().LIZ);
        sb.append(C817760Vvn.LJFF(R.string.__res_0x7f112fad));
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    @Override // X.InterfaceC830320Wax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(boolean r36) {
        /*
            Method dump skipped, instructions count: 361
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.adapter.ConfigAdapter.LIZIZ(boolean):boolean");
    }

    public ConfigAdapter(DanmakuConfig config, Lazy origin) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.LIZIZ = (InterfaceC830340Waz) origin.getValue();
        this.LIZJ = config;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 329));
    }

    @Override // X.InterfaceC830320Wax
    public final void LJIILL(int i, boolean z) {
        float fFloatValue;
        Float f = (Float) CollectionsKt___CollectionsKt.getOrNull(LJI(), i);
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = LJI().get(LJJIJ()).floatValue();
        }
        this.LIZJ.LJ().LIZ(fFloatValue);
        if (fFloatValue == 0.0f) {
            this.LIZJ.LJ().LIZIZ(1);
        }
    }

    @Override // X.InterfaceC830320Wax
    public final void LIZ(String enterMethod, boolean z) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZJ.LJII().postValue(Boolean.valueOf(z));
        ConfigContentBean configContentBeanLIZIZ = DanmakuConfigSaveUtil.LIZIZ();
        if (configContentBeanLIZIZ.getSwitch() != z) {
            DanmakuConfigSaveUtil.LJI(configContentBeanLIZIZ.copy(configContentBeanLIZIZ.confEndType, configContentBeanLIZIZ.opacity, configContentBeanLIZIZ.fontSize, configContentBeanLIZIZ.speed, configContentBeanLIZIZ.region, z, configContentBeanLIZIZ.fromDefault, configContentBeanLIZIZ.isMaskEnabled, configContentBeanLIZIZ.blockingWordsSwitch, configContentBeanLIZIZ.blockingWords, configContentBeanLIZIZ.landScapeRegion, configContentBeanLIZIZ.switchFrom, configContentBeanLIZIZ.smartModeSwitch, configContentBeanLIZIZ.opacityFromDefault, configContentBeanLIZIZ.fontSizeFromDefault, configContentBeanLIZIZ.speedFromDefault, configContentBeanLIZIZ.regionFromDefault, configContentBeanLIZIZ.smartModeSwitchFromDefault, configContentBeanLIZIZ.sourceFrom));
            if (Intrinsics.areEqual(enterMethod, "power")) {
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("conf_end_type", String.valueOf(((ConfEndType) this.LIZLLL.getValue()).getValue()));
            linkedHashMap.put("switch", String.valueOf(z));
            linkedHashMap.put("enter_method", enterMethod);
            LJJIJLIJ(linkedHashMap);
        }
    }

    public static void LJJIJL(Map map, ConfigContentBean configContentBean, ConfigContentBean configContentBean2) {
        if (configContentBean2 == null) {
            return;
        }
        if (configContentBean.getRegion() == configContentBean2.getRegion()) {
            map.remove("region");
            map.put("delete_region", "true");
        }
        if (configContentBean.getOpacity() == configContentBean2.getOpacity()) {
            map.remove("opacity");
            map.put("delete_opacity", "true");
        }
        if (configContentBean.getSmartModeSwitch() == configContentBean2.getSmartModeSwitch()) {
            map.remove("smart_mode_switch");
            map.put("delete_smart_mode_switch", "true");
        }
        if (configContentBean.getSpeed() == configContentBean2.getSpeed()) {
            map.remove("speed");
            map.put("delete_speed", "true");
        }
        if (configContentBean.getFontSize() == configContentBean2.getFontSize()) {
            map.remove("font_size");
            map.put("delete_font_size", "true");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00b8  */
    @Override // X.InterfaceC830320Wax
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(com.ss.android.ugc.aweme.feed.danmaku.model.bean.ConfigContentBean r39, com.ss.android.ugc.aweme.feed.danmaku.model.bean.ConfigContentBean r40, java.lang.String r41) {
        /*
            Method dump skipped, instructions count: 728
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.adapter.ConfigAdapter.LJIIIIZZ(com.ss.android.ugc.aweme.feed.danmaku.model.bean.ConfigContentBean, com.ss.android.ugc.aweme.feed.danmaku.model.bean.ConfigContentBean, java.lang.String):void");
    }
}
