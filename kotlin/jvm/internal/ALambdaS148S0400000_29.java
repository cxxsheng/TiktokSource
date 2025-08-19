package kotlin.jvm.internal;

import X.AbstractC1388270m7a;
import X.AbstractC2194381Anh;
import X.C1358030lKo;
import X.C1369260lcv;
import X.C1369280lcx;
import X.C1374070lkg;
import X.C1388290m7c;
import X.C1390790mBe;
import X.C1391540mCr;
import X.C1391630mD0;
import X.C1391640mD1;
import X.C1391650mD2;
import X.C1391680mD5;
import X.C1391820mDJ;
import X.C1391870mDO;
import X.C1391910mDS;
import X.C1391920mDT;
import X.C1FSY;
import X.C2193431AmA;
import X.C2325508x8;
import X.C698360RKt;
import X.C700900RUn;
import X.C712910Rr4;
import X.InterfaceC1392410mEG;
import X.InterfaceC2193541AmL;
import X.InterfaceC698250RKi;
import X.InterfaceC741680SwN;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEExporter;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dependence.download.persistence.PrioritySerialTaskScheduler;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaPlayParams;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiUtil;
import com.ss.android.ugc.aweme.property.CreationModelRefactor;
import com.ss.android.ugc.aweme.property.EditPageAddBeauty;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.AdvKevaHelper;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterParamsNewType;
import com.ss.android.ugc.aweme.tools.infini.beauty.network.InfiniBeautyDataFetcher;
import com.ss.android.ugc.aweme.tools.infini.filter.FilterExtKt;
import com.ss.android.ugc.aweme.tools.infini.filter.feature.logic.FilterAbilityComponent;
import com.ss.android.ugc.aweme.tools.infini.filter.feature.model.FilterConfig;
import com.ss.android.ugc.aweme.util.CKBeautyLog;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.dynamic.cklynx.nle.TemplateVideoSynthesizer;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.ugc.aweme.creative.FilterModel;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public class ALambdaS148S0400000_29 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS148S0400000_29(InterfaceC741680SwN interfaceC741680SwN, InterfaceC741680SwN interfaceC741680SwN2, FilterAbilityComponent filterAbilityComponent, C1369280lcx c1369280lcx, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = interfaceC741680SwN;
        this.l3 = interfaceC741680SwN2;
        this.l0 = filterAbilityComponent;
        this.l2 = c1369280lcx;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Boolean] */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS148S0400000_29 aLambdaS148S0400000_29) {
        ((Ref.ObjectRef) aLambdaS148S0400000_29.l1).element = Boolean.TRUE;
        DanmuEmojiUtil.LJFF((Ref.ObjectRef) aLambdaS148S0400000_29.l0, (Function1) aLambdaS148S0400000_29.l3, (Ref.ObjectRef) aLambdaS148S0400000_29.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS148S0400000_29 aLambdaS148S0400000_29) {
        return new C1358030lKo((Function0) aLambdaS148S0400000_29.l3, (Function0) aLambdaS148S0400000_29.l2, (Function0) aLambdaS148S0400000_29.l1, (Function0) aLambdaS148S0400000_29.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS148S0400000_29 aLambdaS148S0400000_29) {
        return new C1358030lKo((Function0) aLambdaS148S0400000_29.l3, (Function0) aLambdaS148S0400000_29.l2, (Function0) aLambdaS148S0400000_29.l1, (Function0) aLambdaS148S0400000_29.l0);
    }

    public static final Object invoke$0(ALambdaS148S0400000_29 aLambdaS148S0400000_29) {
        Object obj = aLambdaS148S0400000_29.l2;
        if (obj != null) {
            C1FSY c1fsy = (C1FSY) aLambdaS148S0400000_29.l0;
            PrioritySerialTaskScheduler prioritySerialTaskScheduler = (PrioritySerialTaskScheduler) aLambdaS148S0400000_29.l3;
            if (c1fsy != null) {
                prioritySerialTaskScheduler.LJ().put(obj, c1fsy);
            }
        }
        Function0 function0 = (Function0) aLambdaS148S0400000_29.l1;
        if (function0 != null) {
            function0.invoke();
            return function0;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS148S0400000_29 aLambdaS148S0400000_29) {
        MiniLunaPlayParams miniLunaPlayParamsLJIIJJI;
        InterfaceC2193541AmL interfaceC2193541AmL;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        MiniLunaCommonParams miniLunaCommonParams = (MiniLunaCommonParams) aLambdaS148S0400000_29.l0;
        WeakReference weakReference = (WeakReference) aLambdaS148S0400000_29.l2;
        if (weakReference == null || (interfaceC2193541AmL = (InterfaceC2193541AmL) weakReference.get()) == null || (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) == null || (miniLunaPlayParamsLJIIJJI = abstractC2194381AnhLJLLLL.LJIIJJI()) == null) {
            miniLunaPlayParamsLJIIJJI = (MiniLunaPlayParams) aLambdaS148S0400000_29.l3;
        }
        HashMap map = (HashMap) aLambdaS148S0400000_29.l1;
        map.put("status", "success");
        MiniLunaLoggerUtil.LJIIJ(miniLunaCommonParams, miniLunaPlayParamsLJIIJJI, 0, map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS148S0400000_29 aLambdaS148S0400000_29) {
        if (((Ref.BooleanRef) aLambdaS148S0400000_29.l3).element) {
            ((INLEExporter) aLambdaS148S0400000_29.l1).LJLLJ();
            TemplateVideoSynthesizer.LJ((AtomicBoolean) aLambdaS148S0400000_29.l2, (Continuation) aLambdaS148S0400000_29.l0, new C1388290m7c(-1, "startCompile compile timed out"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS148S0400000_29 aLambdaS148S0400000_29) {
        MiniLunaPlayParams miniLunaPlayParams;
        MiniLunaCommonParams miniLunaCommonParams = (MiniLunaCommonParams) aLambdaS148S0400000_29.l0;
        AbstractC2194381Anh abstractC2194381Anh = ((C2193431AmA) aLambdaS148S0400000_29.l3).c;
        if (abstractC2194381Anh == null || (miniLunaPlayParams = abstractC2194381Anh.LJIIJJI()) == null) {
            miniLunaPlayParams = new MiniLunaPlayParams(null, "", "", "", "", "", "", false, null, null, null, null, null, null, null);
        }
        HashMap map = (HashMap) aLambdaS148S0400000_29.l1;
        map.put("status", "success");
        MiniLunaLoggerUtil.LJIIJ(miniLunaCommonParams, miniLunaPlayParams, 0, map);
        Function2 function2 = (Function2) aLambdaS148S0400000_29.l2;
        if (function2 != null) {
            function2.invoke(Boolean.TRUE, Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS148S0400000_29 aLambdaS148S0400000_29) {
        FilterModel filterModel;
        List<FilterConfig.FilterConfigItem> items;
        FilterConfig.FilterConfigItem filterConfigItem;
        String tag;
        FilterAbilityComponent filterAbilityComponent = (FilterAbilityComponent) aLambdaS148S0400000_29.l3;
        C1369280lcx c1369280lcx = (C1369280lcx) aLambdaS148S0400000_29.l0;
        InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) aLambdaS148S0400000_29.l1;
        Function0 function0 = (Function0) aLambdaS148S0400000_29.l2;
        KProperty<Object>[] kPropertyArr = FilterAbilityComponent.k;
        filterAbilityComponent.getClass();
        float fX0 = FilterAbilityComponent.x0(c1369280lcx);
        c1369280lcx.LJFF = (int) (100 * fX0);
        Lazy lazy = AdvKevaHelper.LIZ;
        AdvKevaHelper.LIZLLL(fX0, String.valueOf(c1369280lcx.LIZLLL.LIZ));
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = interfaceC741680SwN.getEditor().LIZ.LJIIIZ().LJJJLL().LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
        Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
        while (it.hasNext()) {
            NLETrackSlot next = it.next();
            C712910Rr4 c712910Rr4 = new C712910Rr4(FilterParamsNewType.COLOR, 2046);
            c712910Rr4.LJ = c1369280lcx.LIZJ;
            c712910Rr4.LJFF = String.valueOf(c1369280lcx.LIZLLL.LIZ);
            C1369260lcv c1369260lcv = c1369280lcx.LIZLLL;
            c712910Rr4.LJIIJ = c1369260lcv.LJFF;
            FilterConfig filterConfig = c1369260lcv.LJIIL;
            if (filterConfig != null && (items = filterConfig.getItems()) != null && (filterConfigItem = (FilterConfig.FilterConfigItem) CollectionsKt___CollectionsKt.firstOrNull((List) items)) != null && (tag = filterConfigItem.getTag()) != null) {
                c712910Rr4.LJIIIIZZ = tag;
            }
            c712910Rr4.LJIIIZ = fX0;
            c712910Rr4.LIZIZ = next.getUUID();
            arrayList.add(c712910Rr4);
            if (CreationModelRefactor.LIZ()) {
                String strValueOf = String.valueOf(c1369280lcx.LIZLLL.LIZ);
                C1369260lcv c1369260lcv2 = c1369280lcx.LIZLLL;
                filterModel = new FilterModel(strValueOf, Boolean.TRUE, Float.valueOf(fX0), null, 1, c1369260lcv2.LIZIZ, c1369260lcv2.LJFF, null, next.getUUID());
            } else {
                filterModel = new FilterModel(null, null, null, null, 0, null, null, null, null);
                boolean z = true;
                filterModel.setFilter(1);
                filterModel.setEditFilterId(String.valueOf(c1369280lcx.LIZLLL.LIZ));
                String str = c1369280lcx.LIZLLL.LJFF;
                if (str != null) {
                    filterModel.setEditFilterLabel(str);
                }
                filterModel.setSelectedFilterResId(c1369280lcx.LIZLLL.LIZIZ);
                if (filterModel.getEditFilterId() == null) {
                    z = false;
                }
                filterModel.setEditedWithLightingFilter(Boolean.valueOf(z));
                filterModel.setFilterIntensity(Float.valueOf(fX0));
                filterModel.setSlotId(next.getUUID());
            }
            arrayList2.add(filterModel);
        }
        interfaceC741680SwN.getEditor().LJIIIIZZ().LJJJIL(arrayList);
        if (CreationModelRefactor.LIZ()) {
            filterAbilityComponent.t0(interfaceC741680SwN.getData().getUuid(), new ALambdaS502S0200000_29(filterAbilityComponent, (FilterAbilityComponent) arrayList2, (List<FilterModel>) 158));
        } else {
            interfaceC741680SwN.getData().updateFilterList(arrayList2);
        }
        filterAbilityComponent.j.setValue(Unit.INSTANCE);
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS148S0400000_29 aLambdaS148S0400000_29) {
        Object obj;
        Object next;
        FilterModel filterModel;
        List<FilterConfig.FilterConfigItem> items;
        FilterConfig.FilterConfigItem filterConfigItem;
        String tag;
        InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) aLambdaS148S0400000_29.l1;
        FilterAbilityComponent filterAbilityComponent = (FilterAbilityComponent) aLambdaS148S0400000_29.l3;
        C1369280lcx c1369280lcx = (C1369280lcx) aLambdaS148S0400000_29.l0;
        Function0 function0 = (Function0) aLambdaS148S0400000_29.l2;
        KProperty<Object>[] kPropertyArr = FilterAbilityComponent.k;
        String strLJJIJIIJI = interfaceC741680SwN.getEditor().LJIIJ().LJJLIIIIJ().LJJIJIIJI();
        filterAbilityComponent.getClass();
        float fX0 = FilterAbilityComponent.x0(c1369280lcx);
        c1369280lcx.LJFF = (int) (100 * fX0);
        Lazy lazy = AdvKevaHelper.LIZ;
        AdvKevaHelper.LIZLLL(fX0, String.valueOf(c1369280lcx.LIZLLL.LIZ));
        C712910Rr4 c712910Rr4 = new C712910Rr4(FilterParamsNewType.COLOR, 2046);
        c712910Rr4.LJ = c1369280lcx.LIZJ;
        c712910Rr4.LJFF = String.valueOf(c1369280lcx.LIZLLL.LIZ);
        FilterConfig filterConfig = c1369280lcx.LIZLLL.LJIIL;
        if (filterConfig != null && (items = filterConfig.getItems()) != null && (filterConfigItem = (FilterConfig.FilterConfigItem) CollectionsKt___CollectionsKt.firstOrNull((List) items)) != null && (tag = filterConfigItem.getTag()) != null) {
            c712910Rr4.LJIIIIZZ = tag;
        }
        c712910Rr4.LJIIIZ = fX0;
        c712910Rr4.LIZIZ = strLJJIJIIJI;
        c712910Rr4.LJIIJ = c1369280lcx.LIZLLL.LJFF;
        Iterator<T> it = interfaceC741680SwN.getEditor().LJIIIIZZ().LJJIIJZLJL().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C712910Rr4) next).LIZIZ, strLJJIJIIJI)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C712910Rr4 c712910Rr42 = (C712910Rr4) next;
        if (c712910Rr42 == null || !FilterExtKt.LJI(c712910Rr42, c712910Rr4)) {
            interfaceC741680SwN.getEditor().LJIIIIZZ().LJLJJLL(c712910Rr4);
        }
        if (CreationModelRefactor.LIZ()) {
            String strValueOf = String.valueOf(c1369280lcx.LIZLLL.LIZ);
            C1369260lcv c1369260lcv = c1369280lcx.LIZLLL;
            filterModel = new FilterModel(strValueOf, Boolean.TRUE, Float.valueOf(fX0), null, 1, c1369260lcv.LIZIZ, c1369260lcv.LJFF, null, strLJJIJIIJI);
        } else {
            filterModel = new FilterModel(null, null, null, null, 0, null, null, null, null);
            boolean z = true;
            filterModel.setFilter(1);
            filterModel.setEditFilterId(String.valueOf(c1369280lcx.LIZLLL.LIZ));
            String str = c1369280lcx.LIZLLL.LJFF;
            if (str != null) {
                filterModel.setEditFilterLabel(str);
            }
            filterModel.setSelectedFilterResId(c1369280lcx.LIZLLL.LIZIZ);
            if (filterModel.getEditFilterId() == null) {
                z = false;
            }
            filterModel.setEditedWithLightingFilter(Boolean.valueOf(z));
            filterModel.setFilterIntensity(Float.valueOf(fX0));
            filterModel.setSlotId(strLJJIJIIJI);
        }
        if (CreationModelRefactor.LIZ()) {
            filterAbilityComponent.t0(interfaceC741680SwN.getData().getUuid(), new ALambdaS111S1200000_29(filterAbilityComponent, filterModel, strLJJIJIIJI, 6));
        } else {
            Iterator<T> it2 = interfaceC741680SwN.getData().getFilterList().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (Intrinsics.areEqual(((FilterModel) next2).getSlotId(), strLJJIJIIJI)) {
                    obj = next2;
                    break;
                }
            }
            FilterModel filterModel2 = (FilterModel) obj;
            if (filterModel2 != null) {
                interfaceC741680SwN.getData().removeFilter(filterModel2);
            }
            interfaceC741680SwN.getData().addFilter(filterModel);
        }
        filterAbilityComponent.j.setValue(Unit.INSTANCE);
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS148S0400000_29 aLambdaS148S0400000_29) {
        C1391680mD5 c1391680mD5;
        Pair pair;
        C1391920mDT c1391920mDT;
        C1391920mDT extra;
        int iLIZ;
        InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreFetchBeautyData# CKBeautyDataFetcher success Thread=");
        sb.append(ThreadMethodProxy.currentThread());
        CKBeautyLog.LIZ(StringBuilderCache.release(sb));
        EffectChannelResponse effectChannelResponse = (EffectChannelResponse) aLambdaS148S0400000_29.l1;
        if (effectChannelResponse != null) {
            InfiniBeautyDataFetcher infiniBeautyDataFetcher = (InfiniBeautyDataFetcher) aLambdaS148S0400000_29.l2;
            InterfaceC698250RKi interfaceC698250RKi = (InterfaceC698250RKi) aLambdaS148S0400000_29.l0;
            boolean z = ((C1391820mDJ) aLambdaS148S0400000_29.l3).LIZ;
            infiniBeautyDataFetcher.getClass();
            if (effectChannelResponse.getCategoryResponseList().isEmpty() && effectChannelResponse.getAllCategoryEffects().isEmpty()) {
                infiniBeautyDataFetcher.LIZJ("data is empty", interfaceC698250RKi, z);
            } else {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                Iterator<EffectCategoryResponse> it = effectChannelResponse.getCategoryResponseList().iterator();
                while (true) {
                    boolean z2 = false;
                    C1391920mDT c1391920mDT2 = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    EffectCategoryResponse next = it.next();
                    String extra2 = next.getExtra();
                    if (extra2 != null && extra2.length() != 0) {
                        try {
                            extra = (C1391920mDT) infiniBeautyDataFetcher.LIZIZ.LIZLLL.fromJson(next.getExtra(), C1391920mDT.class);
                            try {
                                C1391910mDS c1391910mDS = (C1391910mDS) infiniBeautyDataFetcher.LIZLLL.getValue();
                                int i = infiniBeautyDataFetcher.LIZ.LIZ;
                                Intrinsics.checkNotNull(extra);
                                c1391910mDS.getClass();
                                Intrinsics.checkNotNullParameter(extra, "extra");
                                String strLIZ = extra.LIZ();
                                if (strLIZ != null) {
                                    iLIZ = C700900RUn.LIZ(strLIZ);
                                } else {
                                    iLIZ = 0;
                                }
                                if (iLIZ == i || i == -1) {
                                    C1391910mDS c1391910mDS2 = (C1391910mDS) infiniBeautyDataFetcher.LIZLLL.getValue();
                                    int i2 = infiniBeautyDataFetcher.LIZ.LIZIZ;
                                    Intrinsics.checkNotNull(extra);
                                    c1391910mDS2.getClass();
                                    if (C1391910mDS.LIZ(i2, extra)) {
                                        z2 = true;
                                    }
                                }
                            } catch (Exception e) {
                                e = e;
                                c1391920mDT2 = extra;
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.bea.n.inf34", "pacatex", "java/lang/Exception", ProfileManager.VERSION);
                                extra = c1391920mDT2;
                                pair = TuplesKt.to(Boolean.valueOf(z2), extra);
                                arrayList2.add(pair.getSecond());
                                if (!((Boolean) pair.getFirst()).booleanValue()) {
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                        pair = TuplesKt.to(Boolean.valueOf(z2), extra);
                    } else {
                        pair = TuplesKt.to(Boolean.FALSE, null);
                    }
                    arrayList2.add(pair.getSecond());
                    if (!((Boolean) pair.getFirst()).booleanValue() && pair.getSecond() != null && (c1391920mDT = (C1391920mDT) pair.getSecond()) != null) {
                        ArrayList arrayList3 = new ArrayList();
                        Iterator<T> it2 = next.getTotalEffects().iterator();
                        while (it2.hasNext()) {
                            arrayList3.add(infiniBeautyDataFetcher.LIZLLL((Effect) it2.next()));
                        }
                        String name = next.getName();
                        String id = next.getId();
                        List<String> url_prefix = effectChannelResponse.getUrl_prefix();
                        ArrayList arrayList4 = new ArrayList();
                        for (String str : url_prefix) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(str);
                            sb2.append(c1391920mDT.LIZJ());
                            arrayList4.add(StringBuilderCache.release(sb2));
                        }
                        arrayList.add(new C1391680mD5(new C1390790mBe(name, id, arrayList4), c1391920mDT, arrayList3, 24));
                    }
                }
                List<C1391680mD5> list = new C1391870mDO(arrayList, CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS387S0000000_29.get$arr$(257), 30, null)).LIZ;
                if (list.isEmpty()) {
                    infiniBeautyDataFetcher.LIZJ("data is not valid", interfaceC698250RKi, z);
                } else {
                    if (z && !infiniBeautyDataFetcher.LIZ.LJIILLIIL) {
                        CKBeautyLog.LIZ("fetch data success from cache, then request for next");
                        infiniBeautyDataFetcher.LIZ();
                    }
                    CollectionsKt__MutableCollectionsKt.removeAll((List) list, (Function1) AFLambdaS387S0000000_29.get$arr$(258));
                    C1391680mD5 c1391680mD52 = (C1391680mD5) CollectionsKt___CollectionsKt.getOrNull(list, 0);
                    if (c1391680mD52 != null) {
                        List<C1391640mD1> list2 = c1391680mD52.LIZJ;
                        ArrayList arrayList5 = new ArrayList();
                        for (Object obj : list2) {
                            if (((C1391640mD1) obj).LJIIZILJ()) {
                                arrayList5.add(obj);
                            }
                        }
                        c1391680mD52.LIZJ.removeAll(arrayList5);
                        ArrayList arrayList6 = new ArrayList();
                        arrayList6.add(C1391630mD0.LIZ(24, "none_style_id", "无", "fake_style_id", null, null));
                        Iterator it3 = arrayList5.iterator();
                        while (it3.hasNext()) {
                            C1391640mD1 c1391640mD1 = (C1391640mD1) it3.next();
                            c1391640mD1.LIZ.setParentId("fake_style_id");
                            arrayList6.add(c1391640mD1);
                        }
                        c1391680mD52.LIZJ.add(0, C1391630mD0.LIZ(20, "fake_style_id", "风格", null, null, arrayList6));
                        if (EditPageAddBeauty.LIZJ() && arrayList5.size() >= 2) {
                            List<C1391640mD1> list3 = c1391680mD52.LIZJ;
                            Effect effect = (Effect) C2325508x8.LIZ(C2325508x8.LIZJ(((C1391640mD1) arrayList5.get(0)).LIZ), Effect.class);
                            effect.setEffectId("external_style_id_v1");
                            effect.setParentId(null);
                            list3.add(0, new C1391640mD1(effect, ((C1391640mD1) arrayList5.get(0)).LIZIZ, ((C1391640mD1) arrayList5.get(0)).LIZJ, ((C1391640mD1) arrayList5.get(0)).LIZLLL, new C1391540mCr(false, false, false, false, ((C1391640mD1) arrayList5.get(0)).LJ.LJII, ((C1391640mD1) arrayList5.get(0)).LJ.LJIIIIZZ, NitaOptAB.OPEN_ALL)));
                            List<C1391640mD1> list4 = c1391680mD52.LIZJ;
                            Effect effect2 = (Effect) C2325508x8.LIZ(C2325508x8.LIZJ(((C1391640mD1) arrayList5.get(1)).LIZ), Effect.class);
                            effect2.setEffectId("external_style_id_v2");
                            effect2.setParentId(null);
                            list4.add(1, new C1391640mD1(effect2, ((C1391640mD1) arrayList5.get(1)).LIZIZ, ((C1391640mD1) arrayList5.get(1)).LIZJ, ((C1391640mD1) arrayList5.get(1)).LIZLLL, new C1391540mCr(false, false, false, false, ((C1391640mD1) arrayList5.get(1)).LJ.LJII, ((C1391640mD1) arrayList5.get(1)).LJ.LJIIIIZZ, NitaOptAB.OPEN_ALL)));
                        }
                    }
                    if (infiniBeautyDataFetcher.LIZ.LIZJ && (c1391680mD5 = (C1391680mD5) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
                        List<C1391640mD1> list5 = c1391680mD5.LIZJ;
                        Effect effect3 = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
                        effect3.setName("无");
                        list5.add(0, new C1391640mD1(effect3, new C1391650mD2(false, null, false, false), null, null, null, 28));
                    }
                    interfaceC698250RKi.LIZ(new C698360RKt(list));
                    InterfaceC1392410mEG interfaceC1392410mEG2 = CKBeautyLog.LIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("fetch data success on thread");
                    sb3.append(ThreadMethodProxy.currentThread());
                    sb3.append(", group:");
                    sb3.append(infiniBeautyDataFetcher.LIZ.LIZ);
                    sb3.append(" region:");
                    sb3.append(infiniBeautyDataFetcher.LIZ.LIZIZ);
                    sb3.append(" dataSize:");
                    sb3.append(list.size());
                    CKBeautyLog.LIZ(StringBuilderCache.release(sb3));
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS148S0400000_29(Ref.ObjectRef objectRef, Ref.ObjectRef<Boolean> objectRef2, Ref.ObjectRef<Boolean> objectRef3, Ref.ObjectRef<Boolean> objectRef4, Function1<? super C1374070lkg, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = objectRef;
        this.l0 = objectRef2;
        this.l2 = objectRef3;
        this.l3 = objectRef4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS148S0400000_29(Function0 function0, Function0<String> function02, Function0<String> function03, Function0<String> function04, Function0<String> function05) {
        super(0);
        this.$t = function05;
        this.l3 = function0;
        this.l2 = function02;
        this.l1 = function03;
        this.l0 = function04;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS148S0400000_29(Object obj, Object obj2, Function0<? extends Object> function0, C1FSY<Object, Object> c1fsy, PrioritySerialTaskScheduler<Object, Object> prioritySerialTaskScheduler) {
        super(0);
        this.$t = prioritySerialTaskScheduler;
        this.l2 = obj;
        this.l1 = obj2;
        this.l0 = function0;
        this.l3 = c1fsy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS148S0400000_29(MiniLunaCommonParams miniLunaCommonParams, MiniLunaCommonParams miniLunaCommonParams2, WeakReference<InterfaceC2193541AmL> weakReference, MiniLunaPlayParams miniLunaPlayParams, HashMap<String, String> map) {
        super(0);
        this.$t = map;
        this.l0 = miniLunaCommonParams;
        this.l2 = miniLunaCommonParams2;
        this.l3 = weakReference;
        this.l1 = miniLunaPlayParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS148S0400000_29(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, INLEExporter iNLEExporter, AtomicBoolean atomicBoolean, Continuation<? super AbstractC1388270m7a<String>> continuation) {
        super(0);
        this.$t = continuation;
        this.l3 = booleanRef;
        this.l1 = booleanRef2;
        this.l2 = iNLEExporter;
        this.l0 = atomicBoolean;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS148S0400000_29(MiniLunaCommonParams miniLunaCommonParams, MiniLunaCommonParams miniLunaCommonParams2, C2193431AmA c2193431AmA, HashMap<String, String> map, Function2<? super Boolean, ? super Boolean, Unit> function2) {
        super(0);
        this.$t = function2;
        this.l0 = miniLunaCommonParams;
        this.l3 = miniLunaCommonParams2;
        this.l1 = c2193431AmA;
        this.l2 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS148S0400000_29(EffectChannelResponse effectChannelResponse, InfiniBeautyDataFetcher infiniBeautyDataFetcher, InterfaceC698250RKi interfaceC698250RKi, C1391820mDJ c1391820mDJ, int i) {
        super(0);
        this.$t = i;
        this.l1 = effectChannelResponse;
        this.l2 = infiniBeautyDataFetcher;
        this.l0 = interfaceC698250RKi;
        this.l3 = c1391820mDJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS148S0400000_29(FilterAbilityComponent filterAbilityComponent, FilterAbilityComponent filterAbilityComponent2, C1369280lcx c1369280lcx, InterfaceC741680SwN interfaceC741680SwN, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l3 = filterAbilityComponent;
        this.l0 = filterAbilityComponent2;
        this.l1 = c1369280lcx;
        this.l2 = interfaceC741680SwN;
    }
}
