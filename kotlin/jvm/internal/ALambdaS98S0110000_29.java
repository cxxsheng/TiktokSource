package kotlin.jvm.internal;

import X.C0R30;
import X.C1367960lap;
import X.C1374340ll7;
import X.C1380200luZ;
import X.C1380390lus;
import X.C1389420m9R;
import X.C1393780mGT;
import X.C1393790mGU;
import X.C1395270mIs;
import X.C1776250wDM;
import X.C1G59;
import X.C430810Go8;
import X.C693740R2z;
import X.C762210ToO;
import X.C777050UTk;
import X.InterfaceC1368210lbE;
import X.InterfaceC741680SwN;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.creativex.recorder.filter.api.PanelShownState;
import com.bytedance.creativex.recorder.filter.panel.FilterPanelState;
import com.bytedance.creativex.recorder.filter.panel.FilterPanelViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ui_component.UI;
import com.ss.android.ugc.asve.recorder.effect.composer.ComposerInfo;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyExtraBeautify;
import com.ss.android.ugc.aweme.property.TextPanelAndAdvanceSupportNewTextTemplate;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.infini.AdjustmentData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.toolbar.ToolbarMoreConfig;
import com.ss.android.ugc.aweme.tools.beauty.service.impl.RecordBeautyBuriedManager;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterParams;
import com.ss.android.ugc.aweme.tools.infini.cover.text.CoverTextRootComponent;
import com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.progressbar.OneClickFilmProgressBarComponent;
import com.ss.android.ugc.aweme.tools.infini.smartbeauty.InfiniSmartBeautyUIComponent;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.image.util.FilterWaiter;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS98S0110000_29 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S0110000_29(ToolbarMoreConfig toolbarMoreConfig, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = toolbarMoreConfig;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S0110000_29(CoverTextRootComponent coverTextRootComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = coverTextRootComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S0110000_29(FilterUIComponent filterUIComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = filterUIComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS98S0110000_29(Map map, Map<ComposerBeauty, Float> map2, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = map;
        this.z1 = map2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS98S0110000_29 aLambdaS98S0110000_29, Object obj) {
        FilterWaiter filterWaiter = (FilterWaiter) aLambdaS98S0110000_29.l0;
        boolean z = aLambdaS98S0110000_29.z1;
        filterWaiter.getClass();
        C1395270mIs.LIZJ(500L, new ALambdaS141S0110000_29(filterWaiter, z, 1));
        ((FilterWaiter) aLambdaS98S0110000_29.l0).LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS98S0110000_29 aLambdaS98S0110000_29, Object obj) {
        C1389420m9R setState = (C1389420m9R) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean z = aLambdaS98S0110000_29.z1;
        Triple triple = (Triple) aLambdaS98S0110000_29.l0;
        boolean z2 = setState.LIZJ;
        setState.getClass();
        return new C1389420m9R(z, triple, z2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS98S0110000_29 aLambdaS98S0110000_29, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderLIZ = C430810Go8.LIZ(((RecordBeautyBuriedManager) aLambdaS98S0110000_29.l0).LIZ);
        if (aLambdaS98S0110000_29.z1) {
            str = "on";
        } else {
            str = "off";
        }
        eventMapBuilderLIZ.appendParam("final_status", str);
        creativeMobEvent.appendParam(eventMapBuilderLIZ.builder());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$7(kotlin.jvm.internal.ALambdaS98S0110000_29 r13, java.lang.Object r14) {
        /*
            r3 = r14
            X.0ljl r3 = (X.C1373500ljl) r3
            java.lang.String r0 = "$this$setState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r4 = 0
            boolean r0 = r13.z1
            if (r0 == 0) goto L3a
            java.lang.Object r2 = r13.l0
            com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.progressbar.OneClickFilmProgressBarComponent r2 = (com.ss.android.ugc.aweme.tools.infini.generictemplate.slide.progressbar.OneClickFilmProgressBarComponent) r2
            boolean r1 = r2.s0()
            boolean r0 = r2.d
            if (r0 == 0) goto L37
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r2.getCreationData()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()
            boolean r0 = r0.isSingleVideo()
            if (r0 == 0) goto L37
        L27:
            r5 = 1
        L28:
            r8 = 0
            r14 = 1021(0x3fd, float:1.431E-42)
            r6 = r4
            r7 = r4
            r9 = r4
            r10 = r4
            r11 = r4
            r12 = r4
            r13 = r4
            X.0ljl r0 = X.C1373500ljl.LIZ(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return r0
        L37:
            if (r1 == 0) goto L3a
            goto L27
        L3a:
            r5 = 0
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS98S0110000_29.invoke$7(kotlin.jvm.internal.ALambdaS98S0110000_29, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS98S0110000_29 aLambdaS98S0110000_29, Object obj) {
        C1380390lus setState = (C1380390lus) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1380390lus.LIZ(setState, null, null, null, new UIEvent(Boolean.FALSE), null, null, null, new UIEvent(new C777050UTk(aLambdaS98S0110000_29.z1, (List) aLambdaS98S0110000_29.l0)), null, null, null, 3959);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS98S0110000_29 aLambdaS98S0110000_29, Object obj) {
        UI c693740R2z;
        InterfaceC1368210lbE interfaceC1368210lbEInvoke;
        FilterPanelState setStateImmediate = (FilterPanelState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        if (aLambdaS98S0110000_29.z1) {
            c693740R2z = new C0R30();
            FilterPanelViewModel filterPanelViewModel = (FilterPanelViewModel) aLambdaS98S0110000_29.l0;
            filterPanelViewModel.l.setValue(PanelShownState.ON_SHOWN);
            if (filterPanelViewModel.k != -1 && (interfaceC1368210lbEInvoke = filterPanelViewModel.b.invoke()) != null) {
                interfaceC1368210lbEInvoke.LJIIIZ(-1, true);
            }
        } else {
            c693740R2z = new C693740R2z();
            FilterPanelViewModel filterPanelViewModel2 = (FilterPanelViewModel) aLambdaS98S0110000_29.l0;
            filterPanelViewModel2.l.setValue(PanelShownState.ON_DISMISSED);
            InterfaceC1368210lbE interfaceC1368210lbEInvoke2 = filterPanelViewModel2.b.invoke();
            if (interfaceC1368210lbEInvoke2 != null) {
                interfaceC1368210lbEInvoke2.LJIJJ();
            }
        }
        return setStateImmediate.copy(c693740R2z, setStateImmediate.selectedFilter, setStateImmediate.disableFilter, setStateImmediate.data, setStateImmediate.enterFilterBoxEvent, setStateImmediate.pendingSelected);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS98S0110000_29 aLambdaS98S0110000_29, Object obj) {
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String strLJJLIIIIJ = "";
        if (((ToolbarMoreConfig) aLambdaS98S0110000_29.l0).LJIIJ().getPageType() == 1) {
            str = "video_shoot_page";
        } else if (((ToolbarMoreConfig) aLambdaS98S0110000_29.l0).LJIIJ().getPageType() != 2) {
            str = "";
        } else {
            str = "video_edit_page";
        }
        creativeMobEvent.appendParam("enter_from", str);
        if (aLambdaS98S0110000_29.z1) {
            str2 = "less";
        } else {
            str2 = "more";
        }
        creativeMobEvent.appendParam("event_type", str2);
        ToolbarMoreConfig toolbarMoreConfig = (ToolbarMoreConfig) aLambdaS98S0110000_29.l0;
        ShortVideoContext shortVideoContext = (ShortVideoContext) toolbarMoreConfig.p.getValue(toolbarMoreConfig, ToolbarMoreConfig.w[0]);
        if (shortVideoContext != null) {
            strLJJLIIIIJ = MobUtilsKt.LJJLIIIIJ(shortVideoContext);
        }
        creativeMobEvent.appendParam("tab_name", strLJJLIIIIJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS98S0110000_29 aLambdaS98S0110000_29, Object obj) {
        float fLIZ;
        ComposerBeautyExtraBeautify.ItemsBean itemsBean;
        ComposerBeauty beauty = (ComposerBeauty) obj;
        Intrinsics.checkNotNullParameter(beauty, "beauty");
        Map map = (Map) aLambdaS98S0110000_29.l0;
        if (aLambdaS98S0110000_29.z1) {
            int progressValue = beauty.getProgressValue();
            List<ComposerBeautyExtraBeautify.ItemsBean> items = beauty.getBeautifyExtra().getItems();
            if (items != null && (itemsBean = (ComposerBeautyExtraBeautify.ItemsBean) CollectionsKt___CollectionsKt.firstOrNull((List) items)) != null) {
                fLIZ = C1393780mGT.LIZ(new C1393790mGU(itemsBean.getDoubleDirection(), itemsBean.getMax(), itemsBean.getMin(), 0.0f, progressValue, 0.0f, 1870));
            } else {
                fLIZ = progressValue;
            }
        } else {
            fLIZ = 0.0f;
        }
        map.put(beauty, Float.valueOf(fLIZ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS98S0110000_29 aLambdaS98S0110000_29, Object obj) {
        C1367960lap setState = (C1367960lap) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        if (aLambdaS98S0110000_29.z1) {
            return C1367960lap.LIZ(setState, null, null, new UIEvent((AdjustmentData) aLambdaS98S0110000_29.l0), null, null, null, new UIEvent(new Pair(Boolean.FALSE, (AdjustmentData) aLambdaS98S0110000_29.l0)), null, null, null, false, 0, null, null, 521151);
        }
        return C1367960lap.LIZ(setState, null, null, new UIEvent((AdjustmentData) aLambdaS98S0110000_29.l0), null, null, null, null, null, null, null, false, 0, null, null, 523199);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS98S0110000_29 r22, java.lang.Object r23) {
        /*
            r6 = r23
            X.0ld8 r6 = (X.C1369390ld8) r6
            java.lang.String r0 = "$this$setState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r7 = 0
            com.bytedance.als.ui.state.UIEvent r4 = new com.bytedance.als.ui.state.UIEvent
            r5 = r22
            java.lang.Object r3 = r5.l0
            com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIComponent r3 = (com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIComponent) r3
            X.0QfL r2 = r3.g
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = com.ss.android.ugc.aweme.tools.infini.filter.feature.ui.FilterUIComponent.z
            r0 = 5
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r3, r0)
            X.0lcg r0 = (X.InterfaceC1369110lcg) r0
            if (r0 == 0) goto L58
            boolean r1 = r0.vQ()
            r0 = 1
            if (r1 != r0) goto L58
        L28:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r4.<init>(r0)
            com.bytedance.als.ui.state.UIEvent r1 = new com.bytedance.als.ui.state.UIEvent
            boolean r0 = r5.z1
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r1.<init>(r0)
            r23 = 106495(0x19fff, float:1.49231E-40)
            r8 = r7
            r9 = r7
            r10 = r7
            r11 = r7
            r12 = r7
            r13 = r7
            r14 = r7
            r15 = r7
            r16 = r7
            r17 = r7
            r18 = r7
            r19 = r4
            r20 = r1
            r21 = r7
            r22 = r7
            X.0ld8 r0 = X.C1369390ld8.LIZ(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            return r0
        L58:
            r0 = 0
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS98S0110000_29.invoke$6(kotlin.jvm.internal.ALambdaS98S0110000_29, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS98S0110000_29 aLambdaS98S0110000_29, Object obj) {
        List<Effect> effects;
        CategoryPageModel it = (CategoryPageModel) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        CategoryEffectModel categoryEffects = it.getCategoryEffects();
        if (categoryEffects != null && (effects = categoryEffects.getEffects()) != null && (!effects.isEmpty())) {
            ((ArrayList) ((CoverTextRootComponent) aLambdaS98S0110000_29.l0).f13257m).clear();
            List<Effect> list = ((CoverTextRootComponent) aLambdaS98S0110000_29.l0).f13257m;
            Intrinsics.checkNotNull(effects);
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : effects) {
                Effect effect = (Effect) obj2;
                if (!((Boolean) TextPanelAndAdvanceSupportNewTextTemplate.LIZIZ.getValue()).booleanValue() || !C762210ToO.LIZ(effect)) {
                    arrayList.add(obj2);
                }
            }
            ((ArrayList) list).addAll(arrayList);
            if (!aLambdaS98S0110000_29.z1) {
                CoverTextRootComponent coverTextRootComponent = (CoverTextRootComponent) aLambdaS98S0110000_29.l0;
                coverTextRootComponent.setState(new ALambdaS913S0100000_29(coverTextRootComponent, 737));
            }
            Iterator it2 = ((ArrayList) ((CoverTextRootComponent) aLambdaS98S0110000_29.l0).B).iterator();
            while (it2.hasNext()) {
                ((Function0) it2.next()).invoke();
            }
            ((ArrayList) ((CoverTextRootComponent) aLambdaS98S0110000_29.l0).B).clear();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS98S0110000_29 aLambdaS98S0110000_29, Object obj) {
        Effect effect = (Effect) obj;
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" EDIT_SMART_COLOR_PANEL_KEY apply: ");
        sb.append(aLambdaS98S0110000_29.z1);
        C1G59.LIZLLL(c1776250wDM, "InfiniSmartBeauty", StringBuilderCache.release(sb));
        if (!aLambdaS98S0110000_29.z1) {
            InterfaceC741680SwN interfaceC741680SwNR5 = ((InfiniSmartBeautyUIComponent) aLambdaS98S0110000_29.l0).A0().r5();
            InfiniSmartBeautyUIComponent infiniSmartBeautyUIComponent = (InfiniSmartBeautyUIComponent) aLambdaS98S0110000_29.l0;
            Intrinsics.checkNotNull(effect);
            ((InfiniSmartBeautyUIComponent) aLambdaS98S0110000_29.l0).getClass();
            List listZ0 = InfiniSmartBeautyUIComponent.z0(effect);
            infiniSmartBeautyUIComponent.getClass();
            infiniSmartBeautyUIComponent.k = InfiniSmartBeautyUIComponent.x0(effect, listZ0);
            FilterParams filterParamsLJJJJZI = interfaceC741680SwNR5.getEditor().LJIIIZ().LJJJJZI();
            InfiniSmartBeautyUIComponent infiniSmartBeautyUIComponent2 = (InfiniSmartBeautyUIComponent) aLambdaS98S0110000_29.l0;
            List<ComposerInfo> list = infiniSmartBeautyUIComponent2.k;
            Intrinsics.checkNotNull(list);
            infiniSmartBeautyUIComponent2.t0(list, filterParamsLJJJJZI, interfaceC741680SwNR5);
            interfaceC741680SwNR5.getData().getSmartBeautyData().setColor(true);
            interfaceC741680SwNR5.getData().getSmartBeautyData().setColorID(effect.getEffectId());
            ((InfiniSmartBeautyUIComponent) aLambdaS98S0110000_29.l0).setState(AFLambdaS387S0000000_29.get$arr$(342));
            ((InfiniSmartBeautyUIComponent) aLambdaS98S0110000_29.l0).A0().rV("smart beauty", false);
            ((InfiniSmartBeautyUIComponent) aLambdaS98S0110000_29.l0).B0();
            InfiniSmartBeautyUIComponent infiniSmartBeautyUIComponent3 = (InfiniSmartBeautyUIComponent) aLambdaS98S0110000_29.l0;
            C1374340ll7 c1374340ll7 = infiniSmartBeautyUIComponent3.q;
            if (c1374340ll7 != null) {
                c1374340ll7.LJFF = 1;
                c1374340ll7.LIZIZ = effect.getEffectId();
                c1374340ll7.LIZJ = "color";
                CreativeMonitorExperiment.LJII("tool_edit_smart_beauty_apply_perf", new ALambdaS502S0200000_29(infiniSmartBeautyUIComponent3, c1374340ll7, 168));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S0110000_29(boolean z, AdjustmentData adjustmentData, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = adjustmentData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S0110000_29(boolean z, OneClickFilmProgressBarComponent oneClickFilmProgressBarComponent, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = oneClickFilmProgressBarComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS98S0110000_29(boolean z, boolean z2, List<C1380200luZ> list) {
        super(1);
        this.$t = list;
        this.z1 = z;
        this.l0 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S0110000_29(boolean z, InfiniSmartBeautyUIComponent infiniSmartBeautyUIComponent, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = infiniSmartBeautyUIComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S0110000_29(boolean z, FilterPanelViewModel filterPanelViewModel, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = filterPanelViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS98S0110000_29(boolean z, boolean z2, Triple<Integer, Integer, Integer> triple) {
        super(1);
        this.$t = triple;
        this.z1 = z;
        this.l0 = z2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S0110000_29(FilterWaiter filterWaiter, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = filterWaiter;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS98S0110000_29(RecordBeautyBuriedManager recordBeautyBuriedManager, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = recordBeautyBuriedManager;
        this.z1 = z;
    }
}
