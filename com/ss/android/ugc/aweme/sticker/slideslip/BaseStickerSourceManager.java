package com.ss.android.ugc.aweme.sticker.slideslip;

import X.C0G6E;
import X.C0RVK;
import X.C0RWK;
import X.C0UAZ;
import X.C2301241Evf;
import X.C2301251Evg;
import X.C2301271Evi;
import X.C2301281Evj;
import X.C2301291Evk;
import X.C2306271F9a;
import X.C2306281F9b;
import X.C2306291F9c;
import X.C430820Go9;
import X.C694510R5y;
import X.C699860RQn;
import X.C707190Rhq;
import X.C771660U8r;
import X.C771930U9s;
import X.InterfaceC699930RQu;
import X.InterfaceC700130RRo;
import Y.AObjectS185S0100000_50;
import Y.AObjectS99S0200000_50;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModelKt;
import com.ss.android.ugc.aweme.sticker.image.DefaultTemplates;
import com.ss.android.ugc.aweme.sticker.image.ImageEffect;
import com.ss.android.ugc.aweme.sticker.image.TemplateItem;
import com.ss.android.ugc.aweme.sticker.image.TemplatesPanelModel;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateFetcherRequest;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData;
import com.ss.android.ugc.aweme.sticker.repository.params.MaterialFeatureSource;
import com.ss.android.ugc.aweme.sticker.repository.params.TemplateRequestModel;
import com.ss.android.ugc.aweme.sticker.slideslip.BaseStickerSourceManager;
import com.ss.android.ugc.aweme.sticker.slideslip.config.EditInsertPropConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.config.MobConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.config.RecommendRefreshConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.config.UIConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.model.GenericEffectPanelRecommendEvent;
import com.ss.android.ugc.aweme.sticker.slideslip.model.ImageTemplateRecommendEvent;
import com.ss.android.ugc.aweme.sticker.slideslip.model.PresetResource;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.sticker.util.NoteTemplateExtKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.AFLambdaS414S0000000_1;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public class BaseStickerSourceManager {
    public static final /* synthetic */ int LJLJJL = 0;
    public final LifecycleOwner LIZ;
    public final SlideSlipBottomStickerScene LIZIZ;
    public final UIConfig LIZJ;
    public final Function1<C0RVK<?>, Unit> LIZLLL;
    public final C694510R5y<Boolean> LJ;
    public InterfaceC700130RRo LJFF;
    public Function0<? extends Effect> LJI;
    public Function0<String> LJII;
    public MobConfig LJIIIIZZ;
    public Function2<? super Effect, ? super String, Integer> LJIIIZ;
    public List<String> LJIIJ;
    public Function1<? super Effect, Boolean> LJIIJJI;
    public boolean LJIIL;
    public long LJIILIIL;
    public int LJIILJJIL;
    public Function0<Integer> LJIILL;
    public Map<String, String> LJIILLIIL;
    public boolean LJIIZILJ;
    public RecommendRefreshConfig LJIJ;
    public boolean LJIJI;
    public String LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;
    public MaterialFeatureSource LJJ;
    public boolean LJJI;
    public EditInsertPropConfig LJJIFFI;
    public Function1<? super Effect, Boolean> LJJII;
    public Function5<? super String, ? super Long, ? super String, ? super Integer, ? super String, Unit> LJJIII;
    public long LJJIIJ;
    public long LJJIIJZLJL;
    public Map<String, String> LJJIIZ;
    public boolean LJJIIZI;
    public final List<C2301281Evj> LJJIJ;
    public final List<SlipEffect.SlipHotEffect> LJJIJIIJI;
    public final List<SlipEffect.SlipHotEffect> LJJIJIIJIL;
    public final List<SlipEffect.SlipHotEffect> LJJIJIL;
    public final List<C2301271Evi> LJJIJL;
    public final List<C2301241Evf> LJJIJLIJ;
    public final List<SlipEffect> LJJIL;
    public final List<C2301251Evg> LJJIZ;
    public final List<SlipEffect.SlipHotEffect> LJJJ;
    public SlipEffect LJJJI;
    public List<SlipEffect> LJJJIL;
    public SlipEffect LJJJJ;
    public SlipEffect.SlipHotEffect LJJJJI;
    public final CopyOnWriteArrayList<Effect> LJJJJIZL;
    public final CopyOnWriteArrayList<Effect> LJJJJJ;
    public SlipEffect.SlipHotEffect LJJJJJL;
    public long LJJJJL;
    public long LJJJJLI;
    public long LJJJJLL;
    public String LJJJJZ;
    public boolean LJJJJZI;
    public boolean LJJJLIIL;
    public boolean LJJJLL;
    public boolean LJJJLZIJ;
    public boolean LJJJZ;
    public boolean LJJL;
    public boolean LJJLI;
    public boolean LJJLIIIIJ;
    public final Lazy LJJLIIIJ;
    public PresetResource LJJLIIIJILLIZJL;
    public AObjectS185S0100000_50 LJJLIIIJJI;
    public AObjectS185S0100000_50 LJJLIIIJJIZ;
    public AObjectS185S0100000_50 LJJLIIIJL;
    public AObjectS99S0200000_50 LJJLIIIJLJLI;
    public AObjectS185S0100000_50 LJJLIIIJLLLLLLLZ;
    public C2306271F9a LJJLIIJ;
    public AObjectS185S0100000_50 LJJLIL;
    public AObjectS185S0100000_50 LJJLJ;
    public AObjectS185S0100000_50 LJJLJLI;
    public final Lazy LJJLL;
    public boolean LJJZ;
    public int LJJZZI;
    public int LJJZZIII;
    public int LJL;
    public C2301291Evk LJLI;
    public boolean LJLIIIL;
    public final Lazy LJLIIL;
    public final MutableLiveData<Unit> LJLIL;
    public final MutableLiveData<Boolean> LJLILLLLZI;
    public final C694510R5y<ImageTemplateRecommendEvent> LJLJI;
    public final C694510R5y<GenericEffectPanelRecommendEvent> LJLJJI;

    public final void clearAutoAddToHot() {
        this.LJJJJJL = null;
    }

    public final void pausePreloadEffects() {
    }

    /* loaded from: classes11.dex */
    public static final class EffectScene {
        public final String effect_scene;

        private Object[] getObjects() {
            return new Object[]{this.effect_scene};
        }

        public final EffectScene copy(String effect_scene) {
            Intrinsics.checkNotNullParameter(effect_scene, "effect_scene");
            return new EffectScene(effect_scene);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof EffectScene) {
                return CheckNpe.checkEqual(((EffectScene) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("BaseStickerSourceManager$EffectScene:%s", getObjects());
        }

        public final String getEffect_scene() {
            return this.effect_scene;
        }

        public EffectScene(String effect_scene) {
            Intrinsics.checkNotNullParameter(effect_scene, "effect_scene");
            this.effect_scene = effect_scene;
        }
    }

    public final SlipEffect.SlipHotEffect getAutoAddHotEffect() {
        return this.LJJJJJL;
    }

    public final C694510R5y<GenericEffectPanelRecommendEvent> getGenericEffectPanelRecommendEvent() {
        return this.LJLJJI;
    }

    public final List<SlipEffect.SlipHotEffect> getHotSticker() {
        return this.LJJIJIIJI;
    }

    public final SlipEffect getLastScrollSlipEffect() {
        return this.LJJJJ;
    }

    public final MutableLiveData<Unit> getObserveHotChangeData() {
        return this.LJLIL;
    }

    public final MutableLiveData<Boolean> getObserveInsertAndHotDataReady() {
        return this.LJLILLLLZI;
    }

    public final C694510R5y<ImageTemplateRecommendEvent> getShowImageTemplateRecommendEvent() {
        return this.LJLJI;
    }

    public final boolean hotLoadDataIng() {
        return this.LJJZ;
    }

    public final C2301291Evk hotLoadNextPageData() {
        return this.LJLI;
    }

    /* JADX WARN: Code restructure failed: missing block: B:250:0x0686, code lost:
    
        if (r3 == null) goto L251;
     */
    /* JADX WARN: Removed duplicated region for block: B:223:0x05ed  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0639  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x068c  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x06bb  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x06de  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x077e  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x07a3  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x07b7  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x07ca  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x07d4  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x083b  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x089c  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x08cb  */
    /* JADX WARN: Removed duplicated region for block: B:375:0x095e  */
    /* JADX WARN: Type inference failed for: r0v352, types: [T, java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r14v5, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v13, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v12, types: [T, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIL(com.ss.android.ugc.aweme.sticker.slideslip.BaseStickerSourceManager r13, boolean r14, boolean r15, boolean r16, java.lang.String r17, boolean r18, int r19) {
        /*
            Method dump skipped, instructions count: 2401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.slideslip.BaseStickerSourceManager.LJIL(com.ss.android.ugc.aweme.sticker.slideslip.BaseStickerSourceManager, boolean, boolean, boolean, java.lang.String, boolean, int):void");
    }

    public final int LJIIL() {
        return ((Number) this.LJLIIL.getValue()).intValue();
    }

    public final boolean LIZ() {
        if (this.LJJJLZIJ || this.LIZJ.LJI.invoke().booleanValue()) {
            return true;
        }
        return !this.LJJIJ.isEmpty();
    }

    public final boolean LIZIZ() {
        if (this.LJJJZ || this.LIZJ.LJIIZILJ.invoke().booleanValue()) {
            return true;
        }
        return !this.LJJIJL.isEmpty();
    }

    public final boolean LIZJ() {
        if (this.LJJLI || this.LIZJ.LJJIJ.invoke().booleanValue()) {
            return true;
        }
        return !this.LJJIZ.isEmpty();
    }

    public final boolean LIZLLL() {
        if (this.LJJL || this.LIZJ.LJJ.invoke() == null) {
            return true;
        }
        return !this.LJJIJLIJ.isEmpty();
    }

    public final LiveData<LiveDataWrapper<CategoryEffectModel>> LJI() {
        LinkedHashMap linkedHashMap;
        if (this.LJIILJJIL > 0) {
            linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("limit_count", String.valueOf(this.LJIILJJIL));
        } else {
            linkedHashMap = null;
        }
        return LJIIIIZZ(this, "sticker_category:favorite", linkedHashMap, 6);
    }

    public final Observer<LiveDataWrapper<CategoryEffectModel>> LJIILL() {
        AObjectS185S0100000_50 aObjectS185S0100000_50 = this.LJJLIIIJJI;
        if (aObjectS185S0100000_50 != null) {
            Intrinsics.checkNotNull(aObjectS185S0100000_50, "null cannot be cast to non-null type com.ss.android.ugc.aweme.compat.nullable.Observer<com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel>>");
            return aObjectS185S0100000_50;
        }
        AObjectS185S0100000_50 aObjectS185S0100000_502 = new AObjectS185S0100000_50(this, 27);
        this.LJJLIIIJJI = aObjectS185S0100000_502;
        Intrinsics.checkNotNull(aObjectS185S0100000_502, "null cannot be cast to non-null type com.ss.android.ugc.aweme.compat.nullable.Observer<com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel>>");
        return aObjectS185S0100000_502;
    }

    public final boolean LJIJJ() {
        String first;
        Pair<String, String> pairInvoke = this.LIZJ.LJJ.invoke();
        if (pairInvoke != null) {
            first = pairInvoke.getFirst();
        } else {
            first = null;
        }
        if (Intrinsics.areEqual(first, "image_template")) {
            return true;
        }
        return false;
    }

    public final String LJJIFFI() {
        String second;
        Pair<String, String> pairInvoke = this.LIZJ.LJJIJIIJIL.invoke();
        if (pairInvoke == null || (second = pairInvoke.getSecond()) == null) {
            return "";
        }
        return second;
    }

    public final boolean LJJII() {
        String first;
        Pair<String, String> pairInvoke = this.LIZJ.LJJI.invoke();
        if (pairInvoke != null) {
            first = pairInvoke.getFirst();
        } else {
            first = null;
        }
        if (Intrinsics.areEqual(first, "generic_template")) {
            return true;
        }
        return false;
    }

    public final boolean LJJIII() {
        Pair<String, String> pairInvoke = this.LIZJ.LJJI.invoke();
        String first = pairInvoke.getFirst();
        pairInvoke.getSecond();
        if (Intrinsics.areEqual(first, "image_template")) {
            return true;
        }
        return false;
    }

    public final boolean LJJIIJ() {
        String first;
        Pair<String, String> pairInvoke = this.LIZJ.LJJI.invoke();
        if (pairInvoke != null) {
            first = pairInvoke.getFirst();
        } else {
            first = null;
        }
        if (Intrinsics.areEqual(first, "pixel_image_template")) {
            return true;
        }
        return false;
    }

    public final Effect getNextEffect() {
        List<SlipEffect> list = this.LJJIL;
        SlipEffect slipEffect = (SlipEffect) CollectionsKt___CollectionsKt.getOrNull(list, CollectionsKt___CollectionsKt.indexOf((List<? extends SlipEffect>) list, this.LIZIZ.getCurrentChooseEffect()) + 1);
        if (slipEffect != null) {
            return C2306291F9c.LIZ(slipEffect);
        }
        return null;
    }

    public final Observer<LiveDataWrapper<CategoryEffectModel>> LJII() {
        if (!this.LIZJ.LJI.invoke().booleanValue()) {
            AObjectS185S0100000_50 aObjectS185S0100000_50 = this.LJJLIIIJJIZ;
            if (aObjectS185S0100000_50 != null) {
                Intrinsics.checkNotNull(aObjectS185S0100000_50, "null cannot be cast to non-null type com.ss.android.ugc.aweme.compat.nullable.Observer<com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel>>");
                return aObjectS185S0100000_50;
            }
            AObjectS185S0100000_50 aObjectS185S0100000_502 = new AObjectS185S0100000_50(this, 26);
            this.LJJLIIIJJIZ = aObjectS185S0100000_502;
            return aObjectS185S0100000_502;
        }
        return null;
    }

    public final Observer<LiveDataWrapper<CategoryEffectModel>> LJJ() {
        if (!this.LIZJ.LJIIZILJ.invoke().booleanValue()) {
            AObjectS185S0100000_50 aObjectS185S0100000_50 = this.LJJLIIIJL;
            if (aObjectS185S0100000_50 != null) {
                Intrinsics.checkNotNull(aObjectS185S0100000_50, "null cannot be cast to non-null type com.ss.android.ugc.aweme.compat.nullable.Observer<com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel>>");
                return aObjectS185S0100000_50;
            }
            AObjectS185S0100000_50 aObjectS185S0100000_502 = new AObjectS185S0100000_50(this, 28);
            this.LJJLIIIJL = aObjectS185S0100000_502;
            return aObjectS185S0100000_502;
        }
        return null;
    }

    public final Observer<LiveDataWrapper<CategoryEffectModel>> LJJI() {
        if (this.LIZJ.LJJIJ.invoke().booleanValue()) {
            return null;
        }
        AObjectS185S0100000_50 aObjectS185S0100000_50 = this.LJJLIIIJLLLLLLLZ;
        if (aObjectS185S0100000_50 != null) {
            Intrinsics.checkNotNull(aObjectS185S0100000_50, "null cannot be cast to non-null type com.ss.android.ugc.aweme.compat.nullable.Observer<com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel>>");
            return aObjectS185S0100000_50;
        }
        AObjectS185S0100000_50 aObjectS185S0100000_502 = new AObjectS185S0100000_50(this, 29);
        this.LJJLIIIJLLLLLLLZ = aObjectS185S0100000_502;
        return aObjectS185S0100000_502;
    }

    public final Observer<LiveDataWrapper<CategoryEffectModel>> LJJIIZ() {
        Pair<String, String> pairInvoke = this.LIZJ.LJJ.invoke();
        if (pairInvoke != null) {
            AObjectS99S0200000_50 aObjectS99S0200000_50 = this.LJJLIIIJLJLI;
            if (aObjectS99S0200000_50 != null) {
                Intrinsics.checkNotNull(aObjectS99S0200000_50, "null cannot be cast to non-null type com.ss.android.ugc.aweme.compat.nullable.Observer<com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel>>");
                return aObjectS99S0200000_50;
            }
            AObjectS99S0200000_50 aObjectS99S0200000_502 = new AObjectS99S0200000_50(this, pairInvoke, 2);
            this.LJJLIIIJLJLI = aObjectS99S0200000_502;
            return aObjectS99S0200000_502;
        }
        return null;
    }

    public final boolean isDataEmpty() {
        if (!((ArrayList) this.LJJIL).isEmpty()) {
            List<SlipEffect> list = this.LJJIL;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<SlipEffect> it = list.iterator();
                while (it.hasNext()) {
                    if (!(it.next() instanceof C0UAZ)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public final void preloadEffects() {
        Object orNull;
        ArrayList arrayList = new ArrayList();
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends SlipEffect>) this.LJJIL, this.LIZIZ.getCurrentChooseEffect());
        UIConfig uIConfig = this.LIZJ;
        int i = uIConfig.LJJJJLL + iIndexOf + 1;
        for (int i2 = iIndexOf - uIConfig.LJJJJLI; i2 < i; i2++) {
            if (i2 != iIndexOf && (orNull = CollectionsKt___CollectionsKt.getOrNull(this.LJJIL, i2)) != null) {
                arrayList.add(orNull);
            }
        }
        ThreadExtensionKt.LIZIZ(new ALambdaS575S0200000_50((List) arrayList, (List<SlipEffect>) this, (BaseStickerSourceManager) 62));
    }

    public final void fetchForceInsertEffects() {
        boolean z;
        EditInsertPropConfig editInsertPropConfig = this.LJJIFFI;
        if (editInsertPropConfig != null) {
            List<String> inheritPropList = editInsertPropConfig.getInheritPropList();
            final boolean z2 = true;
            final boolean z3 = false;
            if (inheritPropList != null && !inheritPropList.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                final List<String> effectIds = editInsertPropConfig.getInheritPropList();
                Intrinsics.checkNotNullParameter(effectIds, "effectIds");
                this.LJJJJLI = System.currentTimeMillis();
                InterfaceC700130RRo interfaceC700130RRo = this.LJFF;
                if (interfaceC700130RRo != null) {
                    interfaceC700130RRo.LIZJ(effectIds, true, null, new IFetchEffectListListener() { // from class: X.0UAR
                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
                        public final void onFail(ExceptionResult exceptionResult) {
                            Function6<Long, String, String, String, String, String, Unit> function6;
                            String str;
                            String msg;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("fetchInsertEffectList onFail, e = ");
                            sb.append(exceptionResult);
                            sb.append(", effectIds = ");
                            sb.append(effectIds);
                            C707190Rhq.LIZ(StringBuilderCache.release(sb));
                            this.getClass();
                            MobConfig mobConfig = this.LJIIIIZZ;
                            if (mobConfig != null && (function6 = mobConfig.LIZIZ) != null) {
                                Long lValueOf = Long.valueOf(System.currentTimeMillis() - this.LJJJJLI);
                                String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(effectIds, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                                if (z3) {
                                    str = ProfileManager.VERSION;
                                } else {
                                    str = "0";
                                }
                                if (exceptionResult == null || (msg = exceptionResult.getMsg()) == null) {
                                    msg = "fetch insert effect list fail!";
                                }
                                function6.invoke(lValueOf, "0", strJoinToString$default, "", str, msg);
                            }
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(List<Effect> list) {
                            Function6<Long, String, String, String, String, String, Unit> function6;
                            Function6<Long, String, String, String, String, String, Unit> function62;
                            SlipEffect slipHotEffect;
                            List<Effect> list2 = list;
                            ArrayList arrayList = new ArrayList();
                            if (list2 != null) {
                                BaseStickerSourceManager baseStickerSourceManager = this;
                                ArrayList arrayList2 = new ArrayList();
                                for (Object obj : list2) {
                                    if (!baseStickerSourceManager.LJJII.invoke(obj).booleanValue()) {
                                        arrayList2.add(obj);
                                    }
                                }
                                BaseStickerSourceManager baseStickerSourceManager2 = this;
                                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                                Iterator it = arrayList2.iterator();
                                while (it.hasNext()) {
                                    Effect effect = (Effect) it.next();
                                    if (baseStickerSourceManager2.LJIIJJI.invoke(effect).booleanValue()) {
                                        slipHotEffect = new SlipEffect.SlipUnusableEffect(effect);
                                    } else {
                                        slipHotEffect = new SlipEffect.SlipHotEffect(effect, "insert_Effect");
                                    }
                                    arrayList3.add(slipHotEffect);
                                }
                                arrayList.addAll(arrayList3);
                            }
                            boolean z4 = !arrayList.isEmpty();
                            String str = ProfileManager.VERSION;
                            if (z4) {
                                C707190Rhq.LIZ("fetchInsertEffectList onSuccess");
                                if (z3) {
                                    this.LJJJI = (SlipEffect) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
                                } else {
                                    BaseStickerSourceManager baseStickerSourceManager3 = this;
                                    baseStickerSourceManager3.getClass();
                                    baseStickerSourceManager3.LJJJIL = arrayList;
                                }
                                BaseStickerSourceManager baseStickerSourceManager4 = this;
                                if (!baseStickerSourceManager4.LJJJJZI) {
                                    BaseStickerSourceManager.LJIL(baseStickerSourceManager4, true, false, false, baseStickerSourceManager4.LJJJJZ, false, 54);
                                    this.getObserveInsertAndHotDataReady().setValue(Boolean.TRUE);
                                }
                                MobConfig mobConfig = this.LJIIIIZZ;
                                if (mobConfig != null && (function62 = mobConfig.LIZIZ) != null) {
                                    Long lValueOf = Long.valueOf(System.currentTimeMillis() - this.LJJJJLI);
                                    String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(effectIds, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                                    String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS375S0000000_18.get$arr$(170), 30, null);
                                    if (!z3) {
                                        str = "0";
                                    }
                                    function62.invoke(lValueOf, ProfileManager.VERSION, strJoinToString$default, strJoinToString$default2, str, "");
                                    return;
                                }
                                return;
                            }
                            C707190Rhq.LIZ("fetchInsertEffectList onSuccess, but all effect be filtered");
                            MobConfig mobConfig2 = this.LJIIIIZZ;
                            if (mobConfig2 == null || (function6 = mobConfig2.LIZIZ) == null) {
                                return;
                            }
                            Long lValueOf2 = Long.valueOf(System.currentTimeMillis() - this.LJJJJLI);
                            String strJoinToString$default3 = CollectionsKt___CollectionsKt.joinToString$default(effectIds, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                            if (!z3) {
                                str = "0";
                            }
                            function6.invoke(lValueOf2, "0", strJoinToString$default3, "", str, "all effects be filtered");
                        }
                    });
                    return;
                }
                return;
            }
            String propId = editInsertPropConfig.getPropId();
            if (propId == null || propId.length() == 0) {
                return;
            }
            final ArrayList effectIds2 = CollectionsKt__CollectionsKt.arrayListOf(editInsertPropConfig.getPropId());
            Intrinsics.checkNotNullParameter(effectIds2, "effectIds");
            this.LJJJJLI = System.currentTimeMillis();
            InterfaceC700130RRo interfaceC700130RRo2 = this.LJFF;
            if (interfaceC700130RRo2 == null) {
                return;
            }
            interfaceC700130RRo2.LIZJ(effectIds2, true, null, new IFetchEffectListListener() { // from class: X.0UAR
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
                public final void onFail(ExceptionResult exceptionResult) {
                    Function6<Long, String, String, String, String, String, Unit> function6;
                    String str;
                    String msg;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetchInsertEffectList onFail, e = ");
                    sb.append(exceptionResult);
                    sb.append(", effectIds = ");
                    sb.append(effectIds2);
                    C707190Rhq.LIZ(StringBuilderCache.release(sb));
                    this.getClass();
                    MobConfig mobConfig = this.LJIIIIZZ;
                    if (mobConfig != null && (function6 = mobConfig.LIZIZ) != null) {
                        Long lValueOf = Long.valueOf(System.currentTimeMillis() - this.LJJJJLI);
                        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(effectIds2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                        if (z2) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        if (exceptionResult == null || (msg = exceptionResult.getMsg()) == null) {
                            msg = "fetch insert effect list fail!";
                        }
                        function6.invoke(lValueOf, "0", strJoinToString$default, "", str, msg);
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(List<Effect> list) {
                    Function6<Long, String, String, String, String, String, Unit> function6;
                    Function6<Long, String, String, String, String, String, Unit> function62;
                    SlipEffect slipHotEffect;
                    List<Effect> list2 = list;
                    ArrayList arrayList = new ArrayList();
                    if (list2 != null) {
                        BaseStickerSourceManager baseStickerSourceManager = this;
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : list2) {
                            if (!baseStickerSourceManager.LJJII.invoke(obj).booleanValue()) {
                                arrayList2.add(obj);
                            }
                        }
                        BaseStickerSourceManager baseStickerSourceManager2 = this;
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            Effect effect = (Effect) it.next();
                            if (baseStickerSourceManager2.LJIIJJI.invoke(effect).booleanValue()) {
                                slipHotEffect = new SlipEffect.SlipUnusableEffect(effect);
                            } else {
                                slipHotEffect = new SlipEffect.SlipHotEffect(effect, "insert_Effect");
                            }
                            arrayList3.add(slipHotEffect);
                        }
                        arrayList.addAll(arrayList3);
                    }
                    boolean z4 = !arrayList.isEmpty();
                    String str = ProfileManager.VERSION;
                    if (z4) {
                        C707190Rhq.LIZ("fetchInsertEffectList onSuccess");
                        if (z2) {
                            this.LJJJI = (SlipEffect) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
                        } else {
                            BaseStickerSourceManager baseStickerSourceManager3 = this;
                            baseStickerSourceManager3.getClass();
                            baseStickerSourceManager3.LJJJIL = arrayList;
                        }
                        BaseStickerSourceManager baseStickerSourceManager4 = this;
                        if (!baseStickerSourceManager4.LJJJJZI) {
                            BaseStickerSourceManager.LJIL(baseStickerSourceManager4, true, false, false, baseStickerSourceManager4.LJJJJZ, false, 54);
                            this.getObserveInsertAndHotDataReady().setValue(Boolean.TRUE);
                        }
                        MobConfig mobConfig = this.LJIIIIZZ;
                        if (mobConfig != null && (function62 = mobConfig.LIZIZ) != null) {
                            Long lValueOf = Long.valueOf(System.currentTimeMillis() - this.LJJJJLI);
                            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(effectIds2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                            String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS375S0000000_18.get$arr$(170), 30, null);
                            if (!z2) {
                                str = "0";
                            }
                            function62.invoke(lValueOf, ProfileManager.VERSION, strJoinToString$default, strJoinToString$default2, str, "");
                            return;
                        }
                        return;
                    }
                    C707190Rhq.LIZ("fetchInsertEffectList onSuccess, but all effect be filtered");
                    MobConfig mobConfig2 = this.LJIIIIZZ;
                    if (mobConfig2 == null || (function6 = mobConfig2.LIZIZ) == null) {
                        return;
                    }
                    Long lValueOf2 = Long.valueOf(System.currentTimeMillis() - this.LJJJJLI);
                    String strJoinToString$default3 = CollectionsKt___CollectionsKt.joinToString$default(effectIds2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                    if (!z2) {
                        str = "0";
                    }
                    function6.invoke(lValueOf2, "0", strJoinToString$default3, "", str, "all effects be filtered");
                }
            });
        }
    }

    public final void initObserver() {
        LJIILL();
        LJII();
        LJJ();
        LJJIIZ();
        LJJI();
        AObjectS185S0100000_50 aObjectS185S0100000_50 = this.LJJLIL;
        if (aObjectS185S0100000_50 != null) {
            Intrinsics.checkNotNull(aObjectS185S0100000_50, "null cannot be cast to non-null type com.ss.android.ugc.aweme.compat.nullable.Observer<com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.ss.android.ugc.aweme.sticker.image.TemplatesPanelResp>>");
        } else {
            this.LJJLIL = new AObjectS185S0100000_50(this, 32);
        }
        AObjectS185S0100000_50 aObjectS185S0100000_502 = this.LJJLJ;
        if (aObjectS185S0100000_502 != null) {
            Intrinsics.checkNotNull(aObjectS185S0100000_502, "null cannot be cast to non-null type com.ss.android.ugc.aweme.compat.nullable.Observer<kotlin.Pair<com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateFetcherRequest, com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData>>>");
        } else {
            this.LJJLJ = new AObjectS185S0100000_50(this, 30);
        }
        AObjectS185S0100000_50 aObjectS185S0100000_503 = this.LJJLJLI;
        if (aObjectS185S0100000_503 != null) {
            Intrinsics.checkNotNull(aObjectS185S0100000_503, "null cannot be cast to non-null type com.ss.android.ugc.aweme.compat.nullable.Observer<kotlin.Pair<com.ss.android.ugc.aweme.sticker.repository.params.TemplateRequestModel, com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData>>>");
        } else {
            this.LJJLJLI = new AObjectS185S0100000_50(this, 31);
        }
    }

    public final void changeDataWithHotEffectIfNeeded() {
        Function4<Long, Long, String, String, Unit> function4;
        Function4<Long, String, Integer, String, Unit> function42;
        if (LJJII() && this.LJJI && ((ArrayList) this.LJJJ).isEmpty()) {
            this.LJIJI = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("recommend result timeout, hotEffect list size = ");
            sb.append(((ArrayList) this.LJJIJIIJI).size());
            C707190Rhq.LIZ(StringBuilderCache.release(sb));
            MobConfig mobConfig = this.LJIIIIZZ;
            if (mobConfig != null && (function42 = mobConfig.LJ) != null) {
                function42.invoke(Long.valueOf(System.currentTimeMillis()), "stage_wait_recommend_list", -1006, "slide_slip_wait_recommend_data_time_out");
            }
            if (true ^ ((ArrayList) this.LJJIJIIJI).isEmpty()) {
                C707190Rhq.LIZ("recommend result timeout, refresh list with default hot effects");
                LJIL(this, false, false, false, null, false, 63);
                long jCurrentTimeMillis = System.currentTimeMillis() - this.LJJIIJ;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - this.LJJIIJZLJL;
                MobConfig mobConfig2 = this.LJIIIIZZ;
                if (mobConfig2 != null && (function4 = mobConfig2.LIZJ) != null) {
                    function4.invoke(Long.valueOf(jCurrentTimeMillis), Long.valueOf(jCurrentTimeMillis2), "generic_template", "default");
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIJ() {
        IStickerRepository iStickerRepositoryLJJIJIIJIL;
        C0G6E c0g6eLJIIIZ;
        MutableLiveData mutableLiveDataLJIJJ;
        LiveDataWrapper liveDataWrapper;
        CategoryEffectModel categoryEffectModel;
        List<Effect> effects;
        IStickerRepository iStickerRepositoryLJJIJIIJIL2;
        C0G6E c0g6eLJIIIZ2;
        MutableLiveData mutableLiveDataLJIILLIIL;
        LiveDataWrapper liveDataWrapper2;
        C2306281F9b c2306281F9b;
        TemplatesPanelModel templatesPanelModelLIZ;
        List<TemplateItem> templateItemList;
        if (LIZ() && LIZIZ() && LIZJ() && (!((ArrayList) this.LJJIJIIJI).isEmpty()) && this.LJJJJZI) {
            if (LJJIII()) {
                InterfaceC700130RRo interfaceC700130RRo = this.LJFF;
                if (interfaceC700130RRo != null && (iStickerRepositoryLJJIJIIJIL2 = interfaceC700130RRo.LJJIJIIJIL()) != null && (c0g6eLJIIIZ2 = iStickerRepositoryLJJIJIIJIL2.LJIIIZ()) != null && (mutableLiveDataLJIILLIIL = c0g6eLJIIIZ2.LJIILLIIL()) != null && (liveDataWrapper2 = (LiveDataWrapper) mutableLiveDataLJIILLIIL.getValue()) != null && (c2306281F9b = (C2306281F9b) liveDataWrapper2.LIZ) != null && (templatesPanelModelLIZ = c2306281F9b.LIZ()) != null) {
                    ((ArrayList) this.LJJIJIIJI).clear();
                    DefaultTemplates defaultTemplates = templatesPanelModelLIZ.getDefaultTemplates();
                    if (defaultTemplates != null && (templateItemList = defaultTemplates.getTemplateItemList()) != null) {
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(templateItemList, 10));
                        Iterator<T> it = templateItemList.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new SlipEffect.SlipHotEffect(new ImageEffect((TemplateItem) it.next(), null, 0L, 0L, 0L, 0L, 0L, false), this.LIZJ.LJJI.invoke().getSecond()));
                        }
                        ((ArrayList) this.LJJIJIIJI).addAll(arrayList);
                        return;
                    }
                    return;
                }
                return;
            }
            Pair<String, String> pairInvoke = this.LIZJ.LJJI.invoke();
            String first = pairInvoke.getFirst();
            String second = pairInvoke.getSecond();
            InterfaceC700130RRo interfaceC700130RRo2 = this.LJFF;
            if (interfaceC700130RRo2 != null && (iStickerRepositoryLJJIJIIJIL = interfaceC700130RRo2.LJJIJIIJIL()) != null && (c0g6eLJIIIZ = iStickerRepositoryLJJIJIIJIL.LJIIIZ()) != null && (mutableLiveDataLJIJJ = c0g6eLJIIIZ.LJIJJ(null, first, false, false)) != null && (liveDataWrapper = (LiveDataWrapper) mutableLiveDataLJIJJ.getValue()) != null && (categoryEffectModel = (CategoryEffectModel) liveDataWrapper.LIZ) != null && (effects = categoryEffectModel.getEffects()) != null) {
                int iLJIIL = LJIIL();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : effects) {
                    Effect effect = (Effect) obj;
                    if (!LJIIIZ(effect) && !LJIIZILJ(effect) && !LJIJ(effect) && !LJIJI(effect)) {
                        arrayList2.add(obj);
                    }
                    if (arrayList2.size() >= iLJIIL) {
                        break;
                    }
                }
                ((ArrayList) this.LJJIJIIJI).clear();
                List<SlipEffect.SlipHotEffect> list = this.LJJIJIIJI;
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(new SlipEffect.SlipHotEffect((Effect) it2.next(), second));
                }
                ((ArrayList) list).addAll(arrayList3);
            }
        }
    }

    public final void fetchSticker() {
        boolean z;
        String strInvoke;
        MutableLiveData mutableLiveDataLJIILLIIL;
        IStickerRepository iStickerRepositoryLJJIJIIJIL;
        C0G6E c0g6eLJIIIZ;
        String first;
        String strInvoke2;
        boolean z2;
        List<C2301241Evf> list;
        fetchForceInsertEffects();
        LJIILJJIL(LJIILL());
        boolean z3 = true;
        if (this.LIZJ.LJJ.invoke() != null && ((list = this.LJJIJLIJ) == null || ((ArrayList) list).isEmpty())) {
            z = true;
        } else {
            z = false;
            if (!this.LIZJ.LJJLIL.invoke().booleanValue() && (!this.LIZJ.LJI.invoke().booleanValue() || (this.LIZJ.LJI.invoke().booleanValue() && !this.LJJLIIIIJ))) {
                LiveData<LiveDataWrapper<CategoryEffectModel>> liveDataLJI = LJI();
                Observer<LiveDataWrapper<CategoryEffectModel>> observerLJII = LJII();
                if (observerLJII != null && liveDataLJI != null) {
                    liveDataLJI.removeObserver(observerLJII);
                    liveDataLJI.observe(this.LIZ, observerLJII);
                }
                this.LJJLIIIIJ = true;
            }
        }
        if (!this.LIZJ.LJIIZILJ.invoke().booleanValue()) {
            LiveData liveDataLJIIIIZZ = LJIIIIZZ(this, "sticker_category:recent_used", null, 14);
            Observer<LiveDataWrapper<CategoryEffectModel>> observerLJJ = LJJ();
            if (observerLJJ != null && liveDataLJIIIIZZ != null) {
                liveDataLJIIIIZZ.removeObserver(observerLJJ);
                liveDataLJIIIIZZ.observe(this.LIZ, observerLJJ);
            }
        }
        if (LJJII() && (((strInvoke2 = this.LIZJ.LJIL.invoke()) == null || StringsKt__StringsKt.isBlank(strInvoke2)) && !LJJIIJ())) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!this.LJIL && this.LJJI) {
                z2 = false;
            } else {
                z2 = true;
            }
            genericTemplateMixSortFetchSticker(new GenericTemplateFetcherRequest(z2, this.LJIJJ, false, jCurrentTimeMillis, 0L, this.LJJ, null, 1489));
        }
        if ((LJIJJ() || LJJIII()) && ((strInvoke = this.LIZJ.LJIL.invoke()) == null || StringsKt__StringsKt.isBlank(strInvoke))) {
            InterfaceC700130RRo interfaceC700130RRo = this.LJFF;
            if (interfaceC700130RRo != null && (iStickerRepositoryLJJIJIIJIL = interfaceC700130RRo.LJJIJIIJIL()) != null && (c0g6eLJIIIZ = iStickerRepositoryLJJIJIIJIL.LJIIIZ()) != null) {
                mutableLiveDataLJIILLIIL = c0g6eLJIIIZ.LJIILLIIL();
            } else {
                mutableLiveDataLJIILLIIL = null;
            }
            AObjectS185S0100000_50 aObjectS185S0100000_50 = this.LJJLIL;
            if (aObjectS185S0100000_50 != null) {
                Intrinsics.checkNotNull(aObjectS185S0100000_50, "null cannot be cast to non-null type com.ss.android.ugc.aweme.compat.nullable.Observer<com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.ss.android.ugc.aweme.sticker.image.TemplatesPanelResp>>");
            } else {
                aObjectS185S0100000_50 = new AObjectS185S0100000_50(this, 32);
                this.LJJLIL = aObjectS185S0100000_50;
            }
            if (mutableLiveDataLJIILLIIL != null) {
                mutableLiveDataLJIILLIIL.removeObserver(aObjectS185S0100000_50);
                mutableLiveDataLJIILLIIL.observe(this.LIZ, aObjectS185S0100000_50);
            }
        }
        if (z && !LJIJJ()) {
            String strInvoke3 = this.LIZJ.LJIL.invoke();
            if (strInvoke3 != null && !StringsKt__StringsKt.isBlank(strInvoke3)) {
                z3 = false;
            }
            UIConfig uIConfig = this.LIZJ;
            if (!z3) {
                first = uIConfig.LJIL.invoke();
                Intrinsics.checkNotNull(first);
            } else {
                Pair<String, String> pairInvoke = uIConfig.LJJ.invoke();
                Intrinsics.checkNotNull(pairInvoke);
                first = pairInvoke.getFirst();
            }
            LiveData liveDataLJIIIIZZ2 = LJIIIIZZ(this, first, null, 14);
            Observer<LiveDataWrapper<CategoryEffectModel>> observerLJJIIZ = LJJIIZ();
            if (observerLJJIIZ != null && liveDataLJIIIIZZ2 != null) {
                liveDataLJIIIIZZ2.removeObserver(observerLJJIIZ);
                liveDataLJIIIIZZ2.observe(this.LIZ, observerLJJIIZ);
            }
        }
        if (!this.LIZJ.LJJIJ.invoke().booleanValue()) {
            LiveData liveDataLJIIIIZZ3 = LJIIIIZZ(this, this.LIZJ.LJJIJIIJI.invoke().getFirst(), null, 14);
            Observer<LiveDataWrapper<CategoryEffectModel>> observerLJJI = LJJI();
            if (observerLJJI != null && liveDataLJIIIIZZ3 != null) {
                liveDataLJIIIIZZ3.removeObserver(observerLJJI);
                liveDataLJIIIIZZ3.observe(this.LIZ, observerLJJI);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03be  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x064e  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x065a A[PHI: r11
      0x065a: PHI (r11v1 com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect$SlipHotEffect) = 
      (r11v0 com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect$SlipHotEffect)
      (r11v2 com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect$SlipHotEffect)
     binds: [B:73:0x00dd, B:360:0x0654] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0120  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<com.ss.android.ugc.effectmanager.effect.model.Effect, com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect> LJIILIIL() {
        /*
            Method dump skipped, instructions count: 1633
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.slideslip.BaseStickerSourceManager.LJIILIIL():kotlin.Pair");
    }

    public final void setEditFrameStartTime(long j) {
        this.LJJIIJ = j;
    }

    public final void setEnableFetchGenericTemplateData(boolean z) {
        this.LJJI = z;
    }

    public final void setClearPresetResource(boolean z) {
        this.LJJJLL = z;
        if (z) {
            clearAutoAddToHot();
        }
    }

    public final void setRecommendFramesUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LJIJJ = url;
    }

    public final void setSlideSlipPanelPerfMobMap(Map<String, String> panelPerfMobMap) {
        Intrinsics.checkNotNullParameter(panelPerfMobMap, "panelPerfMobMap");
        this.LJJIIZ = panelPerfMobMap;
    }

    public final void updateHotExtraParam(Map<String, String> extraParams) {
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        this.LJIILLIIL = extraParams;
    }

    public final boolean LJIIZILJ(Effect effect) {
        Iterator<C2301281Evj> it = this.LJJIJ.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().LIZ, effect)) {
                return true;
            }
        }
        return false;
    }

    public final boolean LJIJ(Effect effect) {
        Iterator<C2301271Evi> it = this.LJJIJL.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().LIZ, effect)) {
                return true;
            }
        }
        return false;
    }

    public final boolean LJIJI(Effect effect) {
        Iterator<C2301241Evf> it = this.LJJIJLIJ.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().LIZ, effect)) {
                return true;
            }
        }
        return false;
    }

    public final void LJJIIZI(Effect effect) {
        if (!this.LJJJJJ.contains(effect)) {
            LJIJJLI(effect);
            this.LJJJJIZL.add(effect);
        }
    }

    public final boolean LJIIIZ(Effect effect) {
        if (!C699860RQn.LJIIJJI(effect) && !this.LJIIJJI.invoke(effect).booleanValue()) {
            if ((!this.LJIIZILJ || !effect.isBusiness()) && !LJIIJJI(effect)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean LJIIJ(Effect effect) {
        if (!C699860RQn.LJIIJJI(effect) && !this.LJIIJJI.invoke(effect).booleanValue()) {
            if (!this.LJIIZILJ || !effect.isBusiness()) {
                if (!NoteTemplateExtKt.isNoteTemplate(effect) && LJIIJJI(effect)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return true;
    }

    public final void setNeedRefresh(boolean z) {
        List<SlipEffect> list;
        this.LJJJJZI = z;
        if (!z) {
            Boolean value = this.LJLILLLLZI.getValue();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(value, bool) && this.LJJIFFI != null && (this.LJJJI != null || ((list = this.LJJJIL) != null && !list.isEmpty()))) {
                this.LJLILLLLZI.setValue(bool);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setNeedRefresh = ");
        sb.append(this.LJJJJZI);
        C707190Rhq.LIZ(StringBuilderCache.release(sb));
    }

    public final boolean LJIIJJI(Effect effect) {
        String effectId;
        CKGenericTemplateModel genericTemplateModel;
        String modelId;
        ArrayList arrayList = new ArrayList();
        EditInsertPropConfig editInsertPropConfig = this.LJJIFFI;
        if (editInsertPropConfig != null) {
            String propId = editInsertPropConfig.getPropId();
            if (propId != null && propId.length() != 0) {
                arrayList.add(editInsertPropConfig.getPropId());
            }
            List<String> inheritPropList = editInsertPropConfig.getInheritPropList();
            if (inheritPropList != null && !inheritPropList.isEmpty()) {
                arrayList.addAll(editInsertPropConfig.getInheritPropList());
            }
        }
        SlipEffect slipEffectInvoke = this.LIZJ.LJJZZI.invoke();
        if (slipEffectInvoke != null && (modelId = GenericEffectPanelModelKt.getModelId(C2306291F9c.LIZ(slipEffectInvoke))) != null && modelId.length() != 0) {
            arrayList.add(GenericEffectPanelModelKt.getModelId(C2306291F9c.LIZ(slipEffectInvoke)));
        }
        if (GenericTemplateExtKt.isGenericTemplate(effect)) {
            GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect);
            if (genericTemplate == null || (genericTemplateModel = genericTemplate.getGenericTemplateModel()) == null || (effectId = genericTemplateModel.getTemplate_id()) == null) {
                effectId = "";
            }
        } else {
            effectId = effect.getEffectId();
        }
        return arrayList.contains(effectId);
    }

    public final LiveData<Pair<GenericTemplateFetcherRequest, LiveDataWrapper<CKGenericTemplateRecommendData>>> genericTemplateMixSortFetchSticker(GenericTemplateFetcherRequest request) {
        MutableLiveData mutableLiveDataLJIIL;
        IStickerRepository iStickerRepositoryLJJIJIIJIL;
        C0G6E c0g6eLJIIIZ;
        Intrinsics.checkNotNullParameter(request, "request");
        request.LJIIIIZZ = this.LJIL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericTemplate, genericTemplateMixSortFetchSticker: request = ");
        sb.append(request);
        C707190Rhq.LIZ(StringBuilderCache.release(sb));
        InterfaceC700130RRo interfaceC700130RRo = this.LJFF;
        if (interfaceC700130RRo != null && (iStickerRepositoryLJJIJIIJIL = interfaceC700130RRo.LJJIJIIJIL()) != null && (c0g6eLJIIIZ = iStickerRepositoryLJJIJIIJIL.LJIIIZ()) != null) {
            mutableLiveDataLJIIL = c0g6eLJIIIZ.LJIIL(request);
        } else {
            mutableLiveDataLJIIL = null;
        }
        AObjectS185S0100000_50 aObjectS185S0100000_50 = this.LJJLJ;
        if (aObjectS185S0100000_50 != null) {
            Intrinsics.checkNotNull(aObjectS185S0100000_50, "null cannot be cast to non-null type com.ss.android.ugc.aweme.compat.nullable.Observer<kotlin.Pair<com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateFetcherRequest, com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateRecommendData>>>");
        } else {
            aObjectS185S0100000_50 = new AObjectS185S0100000_50(this, 30);
            this.LJJLJ = aObjectS185S0100000_50;
        }
        if (mutableLiveDataLJIIL != null) {
            mutableLiveDataLJIIL.removeObserver(aObjectS185S0100000_50);
            mutableLiveDataLJIIL.observe(this.LIZ, aObjectS185S0100000_50);
        }
        if (this.LJIL) {
            this.LJIL = false;
        }
        return mutableLiveDataLJIIL;
    }

    public final LiveData<Pair<TemplateRequestModel, LiveDataWrapper<GenericTemplatePanelData>>> pixelImageTemplateFetcher(TemplateRequestModel request) {
        MutableLiveData mutableLiveDataLJIILL;
        IStickerRepository iStickerRepositoryLJJIJIIJIL;
        C0G6E c0g6eLJIIIZ;
        Intrinsics.checkNotNullParameter(request, "request");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenericTemplate, genericTemplateMixSortFetchSticker: request = ");
        sb.append(request);
        C707190Rhq.LIZ(StringBuilderCache.release(sb));
        InterfaceC700130RRo interfaceC700130RRo = this.LJFF;
        if (interfaceC700130RRo != null && (iStickerRepositoryLJJIJIIJIL = interfaceC700130RRo.LJJIJIIJIL()) != null && (c0g6eLJIIIZ = iStickerRepositoryLJJIJIIJIL.LJIIIZ()) != null) {
            mutableLiveDataLJIILL = c0g6eLJIIIZ.LJIILL(request);
        } else {
            mutableLiveDataLJIILL = null;
        }
        AObjectS185S0100000_50 aObjectS185S0100000_50 = this.LJJLJLI;
        if (aObjectS185S0100000_50 != null) {
            Intrinsics.checkNotNull(aObjectS185S0100000_50, "null cannot be cast to non-null type com.ss.android.ugc.aweme.compat.nullable.Observer<kotlin.Pair<com.ss.android.ugc.aweme.sticker.repository.params.TemplateRequestModel, com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper<com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData>>>");
        } else {
            aObjectS185S0100000_50 = new AObjectS185S0100000_50(this, 31);
            this.LJJLJLI = aObjectS185S0100000_50;
        }
        if (mutableLiveDataLJIILL != null) {
            mutableLiveDataLJIILL.removeObserver(aObjectS185S0100000_50);
            mutableLiveDataLJIILL.observe(this.LIZ, aObjectS185S0100000_50);
        }
        return mutableLiveDataLJIILL;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(com.ss.android.ugc.aweme.compat.nullable.Observer r13) {
        /*
            r12 = this;
            boolean r0 = r12.LJJIII()
            if (r0 != 0) goto Le9
            boolean r0 = r12.LJJII()
            if (r0 != 0) goto Le9
            boolean r0 = r12.LJJIIJ()
            if (r0 != 0) goto Le9
            boolean r0 = r12.LJJZ
            if (r0 == 0) goto L17
            return
        L17:
            r4 = 1
            r12.LJJZ = r4
            long r5 = r12.LJIILIIL
            r1 = -1
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 <= 0) goto Le6
            long r5 = java.lang.System.currentTimeMillis()
            kotlin.Lazy r0 = r12.LJJLL
            java.lang.Object r3 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            com.bytedance.keva.Keva r3 = (com.bytedance.keva.Keva) r3
            java.lang.String r2 = "list_cache_interval"
            r0 = 0
            long r0 = r3.getLong(r2, r0)
            long r5 = r5 - r0
            long r1 = r12.LJIILIIL
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 >= 0) goto Le6
            r5 = 1
        L43:
            com.ss.android.ugc.aweme.sticker.slideslip.config.UIConfig r0 = r12.LIZJ
            kotlin.jvm.functions.Function0<java.lang.String> r0 = r0.LJIL
            java.lang.Object r0 = r0.invoke()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            if (r0 == 0) goto Ld6
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 != 0) goto Ld6
            com.ss.android.ugc.aweme.sticker.slideslip.config.UIConfig r0 = r12.LIZJ
            kotlin.jvm.functions.Function0<java.lang.String> r0 = r0.LJIL
            java.lang.Object r6 = r0.invoke()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
        L60:
            java.lang.String r6 = (java.lang.String) r6
            com.ss.android.ugc.aweme.sticker.slideslip.config.UIConfig r0 = r12.LIZJ
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r0.LJIJ
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2 = 0
            if (r0 == 0) goto Lba
            r12.LJJJLIIL = r4
            int r0 = r12.LJJZZI
            if (r0 != 0) goto Lb5
            com.ss.android.ugc.aweme.sticker.slideslip.config.UIConfig r0 = r12.LIZJ
            kotlin.jvm.functions.Function0<java.lang.Integer> r0 = r0.LJIJI
        L7d:
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            int r10 = r0.intValue()
            int r0 = r12.LJJZZI
            if (r0 == 0) goto L8c
            r5 = 0
        L8c:
            X.0RRo r0 = r12.LJFF
            if (r0 == 0) goto La8
            com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository r0 = r0.LJJIJIIJIL()
            if (r0 == 0) goto La8
            X.0G6E r3 = r0.LJIIIZ()
            if (r3 == 0) goto La8
            int r7 = r12.LJJZZI
            int r8 = r12.LJJZZIII
            int r9 = r12.LJL
            r4 = 1
            r11 = 0
            androidx.lifecycle.LiveData r2 = r3.LIZIZ(r4, r5, r6, r7, r8, r9, r10, r11)
        La8:
            if (r13 == 0) goto Le9
            if (r2 == 0) goto Le9
            r2.removeObserver(r13)
            androidx.lifecycle.LifecycleOwner r0 = r12.LIZ
            r2.observe(r0, r13)
            return
        Lb5:
            com.ss.android.ugc.aweme.sticker.slideslip.config.UIConfig r0 = r12.LIZJ
            kotlin.jvm.functions.Function0<java.lang.Integer> r0 = r0.LJIJJ
            goto L7d
        Lba:
            java.util.Map<java.lang.String, java.lang.String> r1 = r12.LJIILLIIL
            java.lang.String r0 = "category"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0RRo r0 = r12.LJFF
            if (r0 == 0) goto La8
            com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository r0 = r0.LJJIJIIJIL()
            if (r0 == 0) goto La8
            X.0G6E r0 = r0.LJIIIZ()
            if (r0 == 0) goto La8
            androidx.lifecycle.MutableLiveData r2 = r0.LJIJJ(r1, r6, r4, r5)
            goto La8
        Ld6:
            com.ss.android.ugc.aweme.sticker.slideslip.config.UIConfig r0 = r12.LIZJ
            kotlin.jvm.functions.Function0<kotlin.Pair<java.lang.String, java.lang.String>> r0 = r0.LJJI
            java.lang.Object r0 = r0.invoke()
            kotlin.Pair r0 = (kotlin.Pair) r0
            java.lang.Object r6 = r0.getFirst()
            goto L60
        Le6:
            r5 = 0
            goto L43
        Le9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.slideslip.BaseStickerSourceManager.LJIILJJIL(com.ss.android.ugc.aweme.compat.nullable.Observer):void");
    }

    public final void LJIJJLI(final Effect effect) {
        IStickerRepository iStickerRepositoryLJJIJIIJIL;
        C0RWK c0rwkLJIIJ;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        String template_id = null;
        if (GenericTemplateExtKt.isGenericTemplate(effect)) {
            GenericTemplate genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(effect);
            InterfaceC700130RRo interfaceC700130RRo = this.LJFF;
            if (interfaceC700130RRo != null && interfaceC700130RRo.isGenericTemplateReady(genericTemplate2)) {
                this.LJJJJJ.add(effect);
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GenericTemplate, preload is Successes: ");
                if (effect != null && (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect)) != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
                    template_id = genericTemplateModel.getTemplate_id();
                }
                sb.append(template_id);
                interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb));
                return;
            }
            InterfaceC700130RRo interfaceC700130RRo2 = this.LJFF;
            if (interfaceC700130RRo2 == null) {
                return;
            }
            interfaceC700130RRo2.LJJIL(genericTemplate2, new IFetchEffectListener() { // from class: X.0Ri4
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect2) {
                    String template_id2;
                    GenericTemplate genericTemplate3;
                    CKGenericTemplateModel genericTemplateModel2;
                    if (GenericTemplateExtKt.isGenericTemplate(effect2)) {
                        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("GenericTemplate, preload onStart: ");
                        if (effect2 != null && (genericTemplate3 = GenericTemplateExtKt.toGenericTemplate(effect2)) != null && (genericTemplateModel2 = genericTemplate3.getGenericTemplateModel()) != null) {
                            template_id2 = genericTemplateModel2.getTemplate_id();
                        } else {
                            template_id2 = null;
                        }
                        sb2.append(template_id2);
                        interfaceC699930RQuLJFF2.d(StringBuilderCache.release(sb2));
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect2) {
                    Effect effect3 = effect2;
                    if (GenericTemplateExtKt.isGenericTemplate(effect3)) {
                        this.LIZ.LJJJJIZL.remove(effect3);
                        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("GenericTemplate, preload on Success ");
                        sb2.append(effect3);
                        interfaceC699930RQuLJFF2.d(StringBuilderCache.release(sb2));
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect2, ExceptionResult e) {
                    String template_id2;
                    GenericTemplate genericTemplate3;
                    CKGenericTemplateModel genericTemplateModel2;
                    Intrinsics.checkNotNullParameter(e, "e");
                    if (GenericTemplateExtKt.isGenericTemplate(effect2)) {
                        this.LIZ.LJJJJIZL.remove(effect2);
                        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("GenericTemplate, preload onFail: ");
                        if (effect2 != null && (genericTemplate3 = GenericTemplateExtKt.toGenericTemplate(effect2)) != null && (genericTemplateModel2 = genericTemplate3.getGenericTemplateModel()) != null) {
                            template_id2 = genericTemplateModel2.getTemplate_id();
                        } else {
                            template_id2 = null;
                        }
                        sb2.append(template_id2);
                        sb2.append(' ');
                        sb2.append(e.getMsg());
                        interfaceC699930RQuLJFF2.e(StringBuilderCache.release(sb2));
                    }
                }
            });
            return;
        }
        if (effect instanceof ImageEffect) {
            ImageEffect imageEffectLIZ = C771660U8r.LIZ(effect);
            if (imageEffectLIZ != null && imageEffectLIZ.getResourceInfo() != null) {
                this.LJJJJJ.add(effect);
                return;
            }
            InterfaceC700130RRo interfaceC700130RRo3 = this.LJFF;
            if (interfaceC700130RRo3 == null) {
                return;
            }
            interfaceC700130RRo3.LJJIJL(C771660U8r.LIZ(effect), new C771930U9s(this));
            return;
        }
        InterfaceC700130RRo interfaceC700130RRo4 = this.LJFF;
        if (interfaceC700130RRo4 != null && (iStickerRepositoryLJJIJIIJIL = interfaceC700130RRo4.LJJIJIIJIL()) != null && (c0rwkLJIIJ = iStickerRepositoryLJJIJIIJIL.LJIIJ()) != null && c0rwkLJIIJ.LIZIZ(effect, true)) {
            this.LJJJJJ.add(effect);
            return;
        }
        InterfaceC700130RRo interfaceC700130RRo5 = this.LJFF;
        if (interfaceC700130RRo5 == null) {
            return;
        }
        interfaceC700130RRo5.fetchEffect(effect, new IFetchEffectListener() { // from class: X.1F9L
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect2) {
                String name;
                InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Effect, preload onStart: ");
                if (effect2 != null) {
                    name = effect2.getName();
                } else {
                    name = null;
                }
                sb2.append(name);
                interfaceC699930RQuLJFF2.d(StringBuilderCache.release(sb2));
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect2) {
                String name;
                Effect effect3 = effect2;
                BaseStickerSourceManager baseStickerSourceManager = this.LIZ;
                if (baseStickerSourceManager.LIZJ.LJJJJJ) {
                    ThreadExtensionKt.LIZIZ(new ALambdaS575S0200000_50(baseStickerSourceManager, effect, 61));
                }
                this.LIZ.LIZIZ.onEffectDownloadFinish(effect);
                InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Effect, preload on Success ");
                if (effect3 != null) {
                    name = effect3.getName();
                } else {
                    name = null;
                }
                sb2.append(name);
                interfaceC699930RQuLJFF2.d(StringBuilderCache.release(sb2));
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect2, ExceptionResult e) {
                String name;
                Intrinsics.checkNotNullParameter(e, "e");
                InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Effect, preload onFail: ");
                if (effect2 != null) {
                    name = effect2.getName();
                } else {
                    name = null;
                }
                sb2.append(name);
                sb2.append("  ");
                sb2.append(e.getMsg());
                interfaceC699930RQuLJFF2.d(StringBuilderCache.release(sb2));
            }
        });
    }

    public static final void LJIILLIIL(BaseStickerSourceManager baseStickerSourceManager, LiveDataWrapper<CategoryEffectModel> liveDataWrapper) {
        if (baseStickerSourceManager.LIZJ.LJIJ.invoke().booleanValue() && baseStickerSourceManager.LJJJLIIL) {
            baseStickerSourceManager.LJJZZI++;
            CategoryEffectModel categoryEffectModel = liveDataWrapper.LIZ;
            if (categoryEffectModel != null) {
                baseStickerSourceManager.LJJZZIII = categoryEffectModel.getCursor();
                baseStickerSourceManager.LJL = categoryEffectModel.getSortingPosition();
            }
            baseStickerSourceManager.LJJJLIIL = false;
        }
    }

    public final Pair<List<SlipEffect.SlipHotEffect>, List<SlipEffect.SlipHotEffect>> LJFF(List<SlipEffect.SlipHotEffect> list, List<SlipEffect.SlipHotEffect> list2) {
        String template_id;
        CKGenericTemplateModel genericTemplateModel;
        if (list.isEmpty()) {
            return TuplesKt.to(CollectionsKt__CollectionsKt.emptyList(), list2);
        }
        RecommendRefreshConfig recommendRefreshConfig = this.LJIJ;
        if (recommendRefreshConfig != null) {
            ArrayList arrayList = (ArrayList) list;
            List listSubList = arrayList.subList(0, Math.min(arrayList.size(), recommendRefreshConfig.LIZIZ.invoke().intValue()));
            Map mapLIZ = C430820Go9.LIZ(listSubList);
            ArrayList arrayList2 = new ArrayList();
            for (SlipEffect.SlipHotEffect slipHotEffect : list2) {
                SlipEffect.SlipHotEffect slipHotEffect2 = slipHotEffect;
                if (GenericTemplateExtKt.isGenericTemplate(C2306291F9c.LIZ(slipHotEffect2))) {
                    GenericTemplate genericTemplate = GenericTemplateExtKt.toGenericTemplate(C2306291F9c.LIZ(slipHotEffect2));
                    if (genericTemplate != null && (genericTemplateModel = genericTemplate.getGenericTemplateModel()) != null) {
                        template_id = genericTemplateModel.getTemplate_id();
                    } else {
                        template_id = null;
                    }
                    if (((LinkedHashMap) mapLIZ).get(template_id) == null) {
                        arrayList2.add(slipHotEffect);
                    }
                } else if (((LinkedHashMap) mapLIZ).get(C2306291F9c.LIZ(slipHotEffect2).getEffectId()) == null) {
                    arrayList2.add(slipHotEffect);
                }
            }
            return TuplesKt.to(listSubList, arrayList2);
        }
        return TuplesKt.to(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public static LiveData LJIIIIZZ(BaseStickerSourceManager baseStickerSourceManager, String category, Map map, int i) {
        boolean z;
        IStickerRepository iStickerRepositoryLJJIJIIJIL;
        C0G6E c0g6eLJIIIZ;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 8) != 0) {
            map = null;
        }
        baseStickerSourceManager.getClass();
        Intrinsics.checkNotNullParameter(category, "category");
        InterfaceC700130RRo interfaceC700130RRo = baseStickerSourceManager.LJFF;
        if (interfaceC700130RRo == null || (iStickerRepositoryLJJIJIIJIL = interfaceC700130RRo.LJJIJIIJIL()) == null || (c0g6eLJIIIZ = iStickerRepositoryLJJIJIIJIL.LJIIIZ()) == null) {
            return null;
        }
        return c0g6eLJIIIZ.LJIJJ(map, category, z, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BaseStickerSourceManager(LifecycleOwner lifeCycleOwner, SlideSlipBottomStickerScene slideSlipBottomStickerScene, UIConfig uiConfig, Function1<? super C0RVK<?>, Unit> submitEffectRequest, C694510R5y<Boolean> c694510R5y) {
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        Intrinsics.checkNotNullParameter(slideSlipBottomStickerScene, "slideSlipBottomStickerScene");
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        Intrinsics.checkNotNullParameter(submitEffectRequest, "submitEffectRequest");
        this.LIZ = lifeCycleOwner;
        this.LIZIZ = slideSlipBottomStickerScene;
        this.LIZJ = uiConfig;
        this.LIZLLL = submitEffectRequest;
        this.LJ = c694510R5y;
        this.LJI = AFLambdaS348S0000000_50.get$arr$(467);
        AFLambdaS348S0000000_50.get$arr$(466);
        this.LJIIIZ = AFLambdaS414S0000000_1.get$arr$(110);
        this.LJIIJ = new ArrayList();
        this.LJIIJJI = AFLambdaS362S0000000_9.get$arr$(430);
        this.LJIILIIL = -1L;
        this.LJIILJJIL = -1;
        this.LJIILL = AFLambdaS323S0000000_25.get$arr$(481);
        this.LJIJJLI = true;
        this.LJIL = true;
        this.LJJ = MaterialFeatureSource.Preset;
        this.LJJI = true;
        this.LJJII = AFLambdaS362S0000000_9.get$arr$(431);
        this.LJJIIZ = new LinkedHashMap();
        this.LJJIJ = new ArrayList();
        this.LJJIJIIJI = new ArrayList();
        this.LJJIJIIJIL = new ArrayList();
        this.LJJIJIL = new ArrayList();
        this.LJJIJL = new ArrayList();
        this.LJJIJLIJ = new ArrayList();
        this.LJJIL = new ArrayList();
        this.LJJIZ = new ArrayList();
        this.LJJJ = new ArrayList();
        this.LJJJIL = new ArrayList();
        this.LJJJJIZL = new CopyOnWriteArrayList<>();
        this.LJJJJJ = new CopyOnWriteArrayList<>();
        this.LJJJJZ = "";
        this.LJJLIIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 287));
        this.LJJLL = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(487));
        this.LJLIIIL = true;
        this.LJLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 286));
        this.LJLIL = new MutableLiveData<>();
        this.LJLILLLLZI = new MutableLiveData<>();
        this.LJLJI = new C694510R5y<>();
        this.LJLJJI = new C694510R5y<>();
    }

    public static void LJJIIJZLJL(BaseStickerSourceManager baseStickerSourceManager, SlipEffect slipEffect, boolean z, String str, boolean z2, boolean z3, int i) {
        String parent;
        String effectId;
        InterfaceC700130RRo interfaceC700130RRo;
        Effect effectLIZ;
        Effect effectLJJJJIZL;
        boolean z4 = z;
        boolean z5 = z3;
        String enterMethod = str;
        SlipEffect lastScrollSlipEffectNormal = slipEffect;
        Effect effectLJJJJIZL2 = null;
        if ((i & 1) != 0) {
            lastScrollSlipEffectNormal = null;
        }
        if ((i & 4) != 0) {
            z4 = false;
        }
        if ((i & 8) != 0) {
            enterMethod = "";
        }
        if ((i & 16) != 0) {
            z2 = false;
        }
        if ((i & 32) != 0) {
            z5 = false;
        }
        baseStickerSourceManager.getClass();
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (lastScrollSlipEffectNormal == null && (lastScrollSlipEffectNormal = baseStickerSourceManager.LIZIZ.getLastScrollSlipEffectNormal()) == null) {
            if (z2) {
                lastScrollSlipEffectNormal = baseStickerSourceManager.LJJJJ;
            } else {
                lastScrollSlipEffectNormal = baseStickerSourceManager.LJJJJI;
            }
        }
        SlideSlipBottomStickerScene slideSlipBottomStickerScene = baseStickerSourceManager.LIZIZ;
        List<SlipEffect> list = baseStickerSourceManager.LJJIL;
        InterfaceC700130RRo interfaceC700130RRo2 = baseStickerSourceManager.LJFF;
        if (interfaceC700130RRo2 != null && (effectLJJJJIZL = interfaceC700130RRo2.LJJJJIZL()) != null) {
            parent = effectLJJJJIZL.getParent();
        } else {
            parent = null;
        }
        if (lastScrollSlipEffectNormal != null && (effectLIZ = C2306291F9c.LIZ(lastScrollSlipEffectNormal)) != null) {
            effectId = effectLIZ.getEffectId();
        } else {
            effectId = null;
        }
        if (Intrinsics.areEqual(parent, effectId) && (interfaceC700130RRo = baseStickerSourceManager.LJFF) != null) {
            effectLJJJJIZL2 = interfaceC700130RRo.LJJJJIZL();
        }
        slideSlipBottomStickerScene.scrollGeneralEntrance(list, lastScrollSlipEffectNormal, effectLJJJJIZL2, -1, false, z4, enterMethod, z5);
    }

    public static void LJ(SlideSlipStickerSourceManager slideSlipStickerSourceManager, InterfaceC700130RRo interfaceC700130RRo, Function0 function0, Function0 function02, MobConfig mobConfig, Function2 function2, List list, boolean z, Function1 function1, long j, int i, Function0 function03, Map map, boolean z2, RecommendRefreshConfig recommendRefreshConfig, EditInsertPropConfig editInsertPropConfig, Function5 function5, Function1 function12, boolean z3, int i2) {
        AFLambdaS348S0000000_50 getCurrentEffect = function0;
        InterfaceC700130RRo interfaceC700130RRo2 = interfaceC700130RRo;
        AFLambdaS362S0000000_9 forceFilter = function1;
        AFLambdaS348S0000000_50 fromPropEffectId = function02;
        boolean z4 = z;
        List filterEffectIds = list;
        AFLambdaS414S0000000_1 defaultSelectType = function2;
        MobConfig mobConfig2 = mobConfig;
        Map map2 = map;
        boolean z5 = z2;
        AFLambdaS323S0000000_25 placeHolderCount = function03;
        int i3 = i;
        long j2 = j;
        boolean z6 = z3;
        EditInsertPropConfig editInsertPropConfig2 = editInsertPropConfig;
        AFLambdaS362S0000000_9 needFilterEditInsertProp = function12;
        Function5 mobForAIRecommendDataTimeout = function5;
        RecommendRefreshConfig recommendRefreshConfig2 = recommendRefreshConfig;
        if ((i2 & 1) != 0) {
            interfaceC700130RRo2 = null;
        }
        if ((i2 & 2) != 0) {
            getCurrentEffect = AFLambdaS348S0000000_50.get$arr$(464);
        }
        if ((i2 & 4) != 0) {
            fromPropEffectId = AFLambdaS348S0000000_50.get$arr$(465);
        }
        if ((i2 & 8) != 0) {
            mobConfig2 = null;
        }
        if ((i2 & 16) != 0) {
            defaultSelectType = AFLambdaS414S0000000_1.get$arr$(109);
        }
        if ((i2 & 32) != 0) {
            filterEffectIds = new ArrayList();
        }
        if ((i2 & 64) != 0) {
            z4 = false;
        }
        if ((i2 & 128) != 0) {
            forceFilter = AFLambdaS362S0000000_9.get$arr$(428);
        }
        if ((i2 & 256) != 0) {
            j2 = -1;
        }
        if ((i2 & 512) != 0) {
            i3 = -1;
        }
        if ((i2 & 1024) != 0) {
            placeHolderCount = AFLambdaS323S0000000_25.get$arr$(480);
        }
        if ((i2 & 2048) != 0) {
            map2 = null;
        }
        if ((i2 & 4096) != 0) {
            z5 = false;
        }
        if ((i2 & 8192) != 0) {
            recommendRefreshConfig2 = null;
        }
        if ((i2 & 16384) != 0) {
            editInsertPropConfig2 = null;
        }
        if ((32768 & i2) != 0) {
            mobForAIRecommendDataTimeout = (BaseStickerSourceManager$configData$6) new Function5() { // from class: com.ss.android.ugc.aweme.sticker.slideslip.BaseStickerSourceManager$configData$6
                @Override // kotlin.jvm.functions.Function5
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                    ((Number) obj2).longValue();
                    ((Number) obj4).intValue();
                    Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
                    Intrinsics.checkNotNullParameter((String) obj3, "<unused var>");
                    Intrinsics.checkNotNullParameter((String) obj5, "<unused var>");
                    return null;
                }
            };
        }
        if ((65536 & i2) != 0) {
            needFilterEditInsertProp = AFLambdaS362S0000000_9.get$arr$(429);
        }
        if ((i2 & 131072) != 0) {
            z6 = false;
        }
        Intrinsics.checkNotNullParameter(getCurrentEffect, "getCurrentEffect");
        Intrinsics.checkNotNullParameter(fromPropEffectId, "fromPropEffectId");
        Intrinsics.checkNotNullParameter(defaultSelectType, "defaultSelectType");
        Intrinsics.checkNotNullParameter(filterEffectIds, "filterEffectIds");
        Intrinsics.checkNotNullParameter(forceFilter, "forceFilter");
        Intrinsics.checkNotNullParameter(placeHolderCount, "placeHolderCount");
        Intrinsics.checkNotNullParameter(mobForAIRecommendDataTimeout, "mobForAIRecommendDataTimeout");
        Intrinsics.checkNotNullParameter(needFilterEditInsertProp, "needFilterEditInsertProp");
        slideSlipStickerSourceManager.LJFF = interfaceC700130RRo2;
        slideSlipStickerSourceManager.LJI = getCurrentEffect;
        slideSlipStickerSourceManager.LJII = fromPropEffectId;
        slideSlipStickerSourceManager.LJIIIIZZ = mobConfig2;
        slideSlipStickerSourceManager.LJIIIZ = defaultSelectType;
        slideSlipStickerSourceManager.LJIIJ = filterEffectIds;
        slideSlipStickerSourceManager.LJIIL = z4;
        slideSlipStickerSourceManager.LJIIJJI = forceFilter;
        slideSlipStickerSourceManager.LJIILIIL = j2;
        slideSlipStickerSourceManager.LJIILJJIL = i3;
        slideSlipStickerSourceManager.LJIILL = placeHolderCount;
        slideSlipStickerSourceManager.LJIILLIIL = map2;
        slideSlipStickerSourceManager.LJIIZILJ = z5;
        slideSlipStickerSourceManager.LJIJ = recommendRefreshConfig2;
        slideSlipStickerSourceManager.LJJIFFI = editInsertPropConfig2;
        slideSlipStickerSourceManager.LJJIII = mobForAIRecommendDataTimeout;
        slideSlipStickerSourceManager.LJJII = needFilterEditInsertProp;
        slideSlipStickerSourceManager.LJJIIZI = z6;
    }
}
