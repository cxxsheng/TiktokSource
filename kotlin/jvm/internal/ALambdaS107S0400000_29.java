package kotlin.jvm.internal;

import X.AbstractC2194381Anh;
import X.AbstractC2274651Dts;
import X.C0GW1;
import X.C0S0Y;
import X.C0SKB;
import X.C1357880lKZ;
import X.C1370250leW;
import X.C1371340lgH;
import X.C1371370lgK;
import X.C1371380lgL;
import X.C1375620lnB;
import X.C1385760m3X;
import X.C1385790m3a;
import X.C1385800m3b;
import X.C1385810m3c;
import X.C1385840m3f;
import X.C1392800mEt;
import X.C1826230xVy;
import X.C2188271Adq;
import X.C2193431AmA;
import X.C2274291DtI;
import X.C318960CVn;
import X.C701120RVj;
import X.C744740T3d;
import X.InterfaceC1371330lgG;
import X.InterfaceC1371360lgJ;
import X.InterfaceC1375630lnC;
import X.InterfaceC1379550ltW;
import X.InterfaceC1380650lvI;
import X.InterfaceC1393770mGS;
import X.InterfaceC2193541AmL;
import X.InterfaceC290650BKq;
import android.app.Activity;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyExtraBeautify;
import com.ss.android.ugc.aweme.dependence.beauty.data.BeautifyInfo;
import com.ss.android.ugc.aweme.dependence.beauty.data.BeautifyTag;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaPlayParams;
import com.ss.android.ugc.aweme.effectplatforn.EffectPlatformFactory;
import com.ss.android.ugc.aweme.infoSticker.LogNewDownloadObserver;
import com.ss.android.ugc.aweme.infoSticker.LogNewDownloadObserver$onDownloadFailed$2$1;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.CustomSticker;
import com.ss.android.ugc.aweme.tools.beauty.manager.BeautySource;
import com.ss.android.ugc.aweme.tools.beauty.manager.PrimaryPanelBeautySource;
import com.ss.android.ugc.aweme.tools.beauty.service.impl.RecordBeautyBuriedManager;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.effect.mob.ADVEditLogStickerDownloadObserver;
import com.ss.android.ugc.aweme.tools.infini.core.InfiniBusinessRootComponent;
import com.ss.android.ugc.aweme.tools.infini.core.SolidInfiniBusinessRootComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.mob.EditLogStickerDownloadObserver;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.InfiniGenericEffectComponent;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.listview.MyStickerListView;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer;
import com.ss.android.ugc.gamora.editor.sticker.panel.utils.EditStickerPanelMobHelperKt$mobDeleteSticker$$inlined$mobOpti$1;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes24.dex */
public class ALambdaS107S0400000_29 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS107S0400000_29(MiniLunaCommonParams miniLunaCommonParams, MiniLunaCommonParams miniLunaCommonParams2, WeakReference<InterfaceC2193541AmL> weakReference, MiniLunaPlayParams miniLunaPlayParams, HashMap<String, String> map) {
        super(1);
        this.$t = map;
        this.l0 = miniLunaCommonParams;
        this.l2 = miniLunaCommonParams2;
        this.l3 = weakReference;
        this.l1 = miniLunaPlayParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS107S0400000_29(RecordBeautyBuriedManager recordBeautyBuriedManager, RecordBeautyBuriedManager recordBeautyBuriedManager2, InterfaceC290650BKq interfaceC290650BKq, Function0<Integer> function0, Function1<? super InterfaceC1393770mGS, ? extends InterfaceC1393770mGS> function1) {
        super(1);
        this.$t = function1;
        this.l0 = recordBeautyBuriedManager;
        this.l1 = recordBeautyBuriedManager2;
        this.l3 = interfaceC290650BKq;
        this.l2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS107S0400000_29(MyStickerListView.MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter, MyStickerListView myStickerListView, CustomSticker customSticker, InterfaceC1380650lvI interfaceC1380650lvI, int i) {
        super(1);
        this.$t = i;
        this.l2 = myStickerRecyclerViewAdapter;
        this.l3 = myStickerListView;
        this.l1 = customSticker;
        this.l0 = interfaceC1380650lvI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS107S0400000_29(Effect effect, Long l, ADVEditLogStickerDownloadObserver aDVEditLogStickerDownloadObserver, C701120RVj c701120RVj, int i) {
        super(1);
        this.$t = i;
        this.l1 = effect;
        this.l0 = l;
        this.l3 = aDVEditLogStickerDownloadObserver;
        this.l2 = c701120RVj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS107S0400000_29(MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter, MyStickerRecyclerViewContainer myStickerRecyclerViewContainer, CustomSticker customSticker, InterfaceC1380650lvI interfaceC1380650lvI, int i) {
        super(1);
        this.$t = i;
        this.l2 = myStickerRecyclerViewAdapter;
        this.l3 = myStickerRecyclerViewContainer;
        this.l1 = customSticker;
        this.l0 = interfaceC1380650lvI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS107S0400000_29(Long l, Effect effect, C701120RVj c701120RVj, EditLogStickerDownloadObserver editLogStickerDownloadObserver, int i) {
        super(1);
        this.$t = i;
        this.l0 = l;
        this.l1 = effect;
        this.l2 = c701120RVj;
        this.l3 = editLogStickerDownloadObserver;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS107S0400000_29(Long l, Effect effect, C1357880lKZ c1357880lKZ, C701120RVj c701120RVj, int i) {
        super(1);
        this.$t = i;
        this.l0 = l;
        this.l1 = effect;
        this.l2 = c1357880lKZ;
        this.l3 = c701120RVj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS107S0400000_29(Long l, InfoStickerEffect infoStickerEffect, C318960CVn c318960CVn, LogNewDownloadObserver logNewDownloadObserver, int i) {
        super(1);
        this.$t = i;
        this.l0 = l;
        this.l2 = infoStickerEffect;
        this.l1 = c318960CVn;
        this.l3 = logNewDownloadObserver;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS107S0400000_29(ArrayList arrayList, ArrayList<BeautifyInfo> arrayList2, BeautySource beautySource, Ref.IntRef intRef, Ref.IntRef intRef2) {
        super(1);
        this.$t = intRef2;
        this.l2 = arrayList;
        this.l3 = arrayList2;
        this.l0 = beautySource;
        this.l1 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS107S0400000_29(Function1 function1, Function1<? super View, ? extends InterfaceC1375630lnC> function12, ViewGroup viewGroup, View view, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l3 = function1;
        this.l1 = function12;
        this.l2 = viewGroup;
        this.l0 = view;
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
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS107S0400000_29 aLambdaS107S0400000_29, Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        Object objInvoke = ((Function1) aLambdaS107S0400000_29.l3).invoke(view);
        final ViewGroup viewGroup = (ViewGroup) aLambdaS107S0400000_29.l1;
        final View view2 = (View) aLambdaS107S0400000_29.l2;
        final Function0 function0 = (Function0) aLambdaS107S0400000_29.l0;
        InterfaceC1375630lnC interfaceC1375630lnC = (InterfaceC1375630lnC) objInvoke;
        interfaceC1375630lnC.setTransitionListener(new C0SKB() { // from class: X.0lnA
            @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
            public final void LIZ() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view2);
                function0.invoke();
            }
        });
        return new C1375620lnB((ViewGroup) aLambdaS107S0400000_29.l1, (View) aLambdaS107S0400000_29.l2, interfaceC1375630lnC);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS107S0400000_29 aLambdaS107S0400000_29, Object obj) {
        Triple tripe = (Triple) obj;
        Intrinsics.checkNotNullParameter(tripe, "tripe");
        C1371380lgL c1371380lgL = (C1371380lgL) tripe.getFirst();
        if (c1371380lgL != null) {
            C1371370lgK.LIZ(c1371380lgL, (Map) aLambdaS107S0400000_29.l3, (Map) aLambdaS107S0400000_29.l2, (Typeface) tripe.getSecond(), (String) tripe.getThird(), (Function3) aLambdaS107S0400000_29.l1);
        }
        Function0 function0 = (Function0) aLambdaS107S0400000_29.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS107S0400000_29 aLambdaS107S0400000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS107S0400000_29.l1;
        Activity activityLJ = C2274291DtI.LJ((InfiniBusinessRootComponent) aLambdaS107S0400000_29.l2);
        Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        InfiniGenericEffectComponent infiniGenericEffectComponent = new InfiniGenericEffectComponent(abstractC2274651Dts, (AppCompatActivity) activityLJ, it);
        ((AlsComponentBuilder) aLambdaS107S0400000_29.l3).getClass();
        infiniGenericEffectComponent.afterInit$als_release(jUptimeMillis);
        return infiniGenericEffectComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS107S0400000_29 aLambdaS107S0400000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) aLambdaS107S0400000_29.l1;
        Activity activityLJ = C2274291DtI.LJ((SolidInfiniBusinessRootComponent) aLambdaS107S0400000_29.l2);
        Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        InfiniGenericEffectComponent infiniGenericEffectComponent = new InfiniGenericEffectComponent(abstractC2274651Dts, (AppCompatActivity) activityLJ, it);
        ((AlsComponentBuilder) aLambdaS107S0400000_29.l3).getClass();
        infiniGenericEffectComponent.afterInit$als_release(jUptimeMillis);
        return infiniGenericEffectComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS107S0400000_29 aLambdaS107S0400000_29, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C1826230xVy c1826230xVy = new C1826230xVy(((InfiniGenericEffectComponent) aLambdaS107S0400000_29.l2).j, it, (AbstractC2274651Dts) aLambdaS107S0400000_29.l1);
        ((AlsComponentBuilder) aLambdaS107S0400000_29.l3).getClass();
        c1826230xVy.afterInit$als_release(jUptimeMillis);
        return c1826230xVy;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS107S0400000_29 aLambdaS107S0400000_29, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C744740T3d c744740T3d = ((MyStickerListView.MyStickerRecyclerViewAdapter) aLambdaS107S0400000_29.l2).e;
        if (c744740T3d != null) {
            c744740T3d.LIZJ();
        }
        ((MyStickerListView) aLambdaS107S0400000_29.l3).getUiAction().LIZIZ.invoke(((CustomSticker) aLambdaS107S0400000_29.l1).getId(), (InterfaceC1380650lvI) aLambdaS107S0400000_29.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS107S0400000_29 aLambdaS107S0400000_29, Object obj) {
        C1392800mEt config = (C1392800mEt) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        RecordBeautyBuriedManager recordBeautyBuriedManager = (RecordBeautyBuriedManager) aLambdaS107S0400000_29.l0;
        config.getClass();
        Intrinsics.checkNotNullParameter(recordBeautyBuriedManager, "<set-?>");
        config.LIZIZ = recordBeautyBuriedManager;
        config.LIZJ = (InterfaceC290650BKq) aLambdaS107S0400000_29.l1;
        config.LIZLLL = (Function0) aLambdaS107S0400000_29.l3;
        config.LJ = (Function1) aLambdaS107S0400000_29.l2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS107S0400000_29 aLambdaS107S0400000_29, Object obj) {
        MiniLunaPlayParams miniLunaPlayParamsLJIIJJI;
        InterfaceC2193541AmL interfaceC2193541AmL;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MiniLunaCommonParams miniLunaCommonParams = (MiniLunaCommonParams) aLambdaS107S0400000_29.l0;
        WeakReference weakReference = (WeakReference) aLambdaS107S0400000_29.l2;
        if (weakReference == null || (interfaceC2193541AmL = (InterfaceC2193541AmL) weakReference.get()) == null || (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) == null || (miniLunaPlayParamsLJIIJJI = abstractC2194381AnhLJLLLL.LJIIJJI()) == null) {
            miniLunaPlayParamsLJIIJJI = (MiniLunaPlayParams) aLambdaS107S0400000_29.l3;
        }
        int iLIZ = C2188271Adq.LIZ(0, it);
        HashMap map = (HashMap) aLambdaS107S0400000_29.l1;
        map.put("status", "fail");
        MiniLunaLoggerUtil.LJIIJ(miniLunaCommonParams, miniLunaPlayParamsLJIIJJI, iLIZ, map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS107S0400000_29 aLambdaS107S0400000_29, Object obj) {
        MiniLunaPlayParams miniLunaPlayParamsLJIIJJI;
        InterfaceC2193541AmL interfaceC2193541AmL;
        AbstractC2194381Anh abstractC2194381AnhLJLLLL;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MiniLunaCommonParams miniLunaCommonParams = (MiniLunaCommonParams) aLambdaS107S0400000_29.l0;
        WeakReference weakReference = (WeakReference) aLambdaS107S0400000_29.l2;
        if (weakReference == null || (interfaceC2193541AmL = (InterfaceC2193541AmL) weakReference.get()) == null || (abstractC2194381AnhLJLLLL = interfaceC2193541AmL.LJLLLL()) == null || (miniLunaPlayParamsLJIIJJI = abstractC2194381AnhLJLLLL.LJIIJJI()) == null) {
            miniLunaPlayParamsLJIIJJI = (MiniLunaPlayParams) aLambdaS107S0400000_29.l3;
        }
        int iLIZ = C2188271Adq.LIZ(0, it);
        HashMap map = (HashMap) aLambdaS107S0400000_29.l1;
        map.put("status", "fail");
        MiniLunaLoggerUtil.LJIIJJI(miniLunaCommonParams, miniLunaPlayParamsLJIIJJI, iLIZ, map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS107S0400000_29 aLambdaS107S0400000_29, Object obj) {
        long jLongValue;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("template_id", ((Effect) aLambdaS107S0400000_29.l1).getEffectId());
        creativeMobEvent.appendParam("template_type", 1);
        creativeMobEvent.appendParam("template_name", ((Effect) aLambdaS107S0400000_29.l1).getName());
        Long l = (Long) aLambdaS107S0400000_29.l0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        creativeMobEvent.appendParam("total", jLongValue);
        creativeMobEvent.appendParam("call_from", ((ADVEditLogStickerDownloadObserver) aLambdaS107S0400000_29.l3).LIZ);
        creativeMobEvent.appendParam("success", 1);
        creativeMobEvent.appendParam("from_prefetch", ((C701120RVj) aLambdaS107S0400000_29.l2).LIZIZ ? 1 : 0);
        creativeMobEvent.appendParam("effect_provider", ((Effect) aLambdaS107S0400000_29.l1).getProvider());
        creativeMobEvent.appendParam("model_names", ((Effect) aLambdaS107S0400000_29.l1).getModelNames());
        ((ADVEditLogStickerDownloadObserver) aLambdaS107S0400000_29.l3).LIZLLL(creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS107S0400000_29 aLambdaS107S0400000_29, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("resource_type", "effect");
        creativeMobEvent.appendParam("duration", (Long) aLambdaS107S0400000_29.l0);
        creativeMobEvent.appendParam("status", 0);
        creativeMobEvent.appendParam("resource_id", ((Effect) aLambdaS107S0400000_29.l1).getEffectId());
        creativeMobEvent.appendParam("is_auto_download", Boolean.valueOf(((C701120RVj) aLambdaS107S0400000_29.l2).LIZIZ));
        creativeMobEvent.appendParam("effect_provider", ((Effect) aLambdaS107S0400000_29.l1).getProvider());
        creativeMobEvent.appendParam("model_names", ((Effect) aLambdaS107S0400000_29.l1).getModelNames());
        creativeMobEvent.appendParam("from", ((EditLogStickerDownloadObserver) aLambdaS107S0400000_29.l3).LIZ);
        creativeMobEvent.appendParam("zip_size", ((Effect) aLambdaS107S0400000_29.l1).getZipSize());
        ((EditLogStickerDownloadObserver) aLambdaS107S0400000_29.l3).LIZLLL(creativeMobEvent);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS107S0400000_29 aLambdaS107S0400000_29, Object obj) {
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        ((Function1) aLambdaS107S0400000_29.l1).invoke(view);
        CreationData creationDataLIZ = ((C1385790m3a) aLambdaS107S0400000_29.l3).LIZ();
        C1385760m3X c1385760m3X = (C1385760m3X) aLambdaS107S0400000_29.l2;
        String string = ((C0S0Y) aLambdaS107S0400000_29.l0).LIZ.toString();
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        C1385810m3c c1385810m3cLIZJ = C1385800m3b.LIZJ(c1385760m3X);
        if (c1385810m3cLIZJ != null) {
            C1385840m3f c1385840m3f = new C1385840m3f(c1385810m3cLIZJ, string);
            Intrinsics.checkNotNull(eventJsonBuilderNewBuilder);
            eventJsonBuilderNewBuilder.addValuePair("show_exit_dialog_clicked_button", c1385840m3f.LIZIZ);
            C1385800m3b.LIZIZ(c1385840m3f.LIZ, eventJsonBuilderNewBuilder);
            C1385800m3b.LIZ(creationDataLIZ, eventJsonBuilderNewBuilder);
            CreativeMonitorExperiment.LJII("infini_return_do_action", new ALambdaS893S0100000_9(eventJsonBuilderNewBuilder.build(), 926));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS107S0400000_29 aLambdaS107S0400000_29, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C744740T3d c744740T3d = ((MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter) aLambdaS107S0400000_29.l2).e;
        if (c744740T3d != null) {
            c744740T3d.LIZJ();
        }
        ((MyStickerRecyclerViewContainer) aLambdaS107S0400000_29.l3).a.LJIILL(((CustomSticker) aLambdaS107S0400000_29.l1).getId(), (InterfaceC1380650lvI) aLambdaS107S0400000_29.l0);
        InterfaceC1379550ltW datas = ((MyStickerRecyclerViewContainer) aLambdaS107S0400000_29.l3).c;
        String id = ((CustomSticker) aLambdaS107S0400000_29.l1).getId();
        Intrinsics.checkNotNullParameter(datas, "datas");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new EditStickerPanelMobHelperKt$mobDeleteSticker$$inlined$mobOpti$1(null, "我的", "导入的贴纸", datas, id), 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS107S0400000_29 aLambdaS107S0400000_29, Object obj) {
        InterfaceC1371330lgG interfaceC1371330lgG;
        C1371380lgL c1371380lgLLIZ;
        InterfaceC1371330lgG interfaceC1371330lgG2;
        InterfaceC1371330lgG interfaceC1371330lgG3;
        Triple tripe = (Triple) obj;
        Intrinsics.checkNotNullParameter(tripe, "tripe");
        if (tripe.getFirst() == null) {
            InterfaceC1371360lgJ interfaceC1371360lgJ = (InterfaceC1371360lgJ) aLambdaS107S0400000_29.l0;
            if (interfaceC1371360lgJ != null && (interfaceC1371330lgG3 = ((C1371340lgH) interfaceC1371360lgJ).LIZ.LIZ) != null) {
                interfaceC1371330lgG3.onError();
            }
        } else {
            C1371380lgL c1371380lgL = (C1371380lgL) tripe.getFirst();
            if (c1371380lgL != null && (c1371380lgLLIZ = C1371370lgK.LIZ(c1371380lgL, (Map) aLambdaS107S0400000_29.l3, (Map) aLambdaS107S0400000_29.l2, (Typeface) tripe.getSecond(), (String) tripe.getThird(), (Function3) aLambdaS107S0400000_29.l1)) != null) {
                InterfaceC1371360lgJ interfaceC1371360lgJ2 = (InterfaceC1371360lgJ) aLambdaS107S0400000_29.l0;
                if (interfaceC1371360lgJ2 != null && (interfaceC1371330lgG2 = ((C1371340lgH) interfaceC1371360lgJ2).LIZ.LIZ) != null) {
                    interfaceC1371330lgG2.LIZ(c1371380lgLLIZ, true);
                }
            } else {
                InterfaceC1371360lgJ interfaceC1371360lgJ3 = (InterfaceC1371360lgJ) aLambdaS107S0400000_29.l0;
                if (interfaceC1371360lgJ3 != null && (interfaceC1371330lgG = ((C1371340lgH) interfaceC1371360lgJ3).LIZ.LIZ) != null) {
                    interfaceC1371330lgG.onError();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS107S0400000_29 aLambdaS107S0400000_29, Object obj) {
        MiniLunaPlayParams miniLunaPlayParams;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MiniLunaCommonParams miniLunaCommonParams = (MiniLunaCommonParams) aLambdaS107S0400000_29.l0;
        AbstractC2194381Anh abstractC2194381Anh = ((C2193431AmA) aLambdaS107S0400000_29.l3).c;
        if (abstractC2194381Anh == null || (miniLunaPlayParams = abstractC2194381Anh.LJIIJJI()) == null) {
            miniLunaPlayParams = new MiniLunaPlayParams(null, "", "", "", "", "", "", false, null, null, null, null, null, null, null);
        }
        int iLIZ = C2188271Adq.LIZ(0, it);
        HashMap map = (HashMap) aLambdaS107S0400000_29.l1;
        map.put("status", "fail");
        MiniLunaLoggerUtil.LJIIJ(miniLunaCommonParams, miniLunaPlayParams, iLIZ, map);
        Function2 function2 = (Function2) aLambdaS107S0400000_29.l2;
        if (function2 != null) {
            Boolean bool = Boolean.FALSE;
            function2.invoke(bool, bool);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS107S0400000_29 aLambdaS107S0400000_29, Object obj) {
        MiniLunaPlayParams miniLunaPlayParams;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MiniLunaCommonParams miniLunaCommonParams = (MiniLunaCommonParams) aLambdaS107S0400000_29.l0;
        AbstractC2194381Anh abstractC2194381Anh = ((C2193431AmA) aLambdaS107S0400000_29.l3).c;
        if (abstractC2194381Anh == null || (miniLunaPlayParams = abstractC2194381Anh.LJIIJJI()) == null) {
            miniLunaPlayParams = new MiniLunaPlayParams(null, "", "", "", "", "", "", false, null, null, null, null, null, null, null);
        }
        int iLIZ = C2188271Adq.LIZ(0, it);
        HashMap map = (HashMap) aLambdaS107S0400000_29.l1;
        map.put("status", "fail");
        MiniLunaLoggerUtil.LJIIJJI(miniLunaCommonParams, miniLunaPlayParams, iLIZ, map);
        Function2 function2 = (Function2) aLambdaS107S0400000_29.l2;
        if (function2 != null) {
            Boolean bool = Boolean.FALSE;
            function2.invoke(bool, bool);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS107S0400000_29 aLambdaS107S0400000_29, Object obj) {
        int iIntValue;
        String str;
        Integer num;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("resource_type", "effect");
        creativeMobEvent.appendParam("duration", (Long) aLambdaS107S0400000_29.l0);
        creativeMobEvent.appendParam("status", 1);
        creativeMobEvent.appendParam("resource_id", ((Effect) aLambdaS107S0400000_29.l1).getEffectId());
        creativeMobEvent.appendParam("error_domain", EffectPlatformFactory.LIZ().getHosts().get(0));
        C1357880lKZ c1357880lKZ = (C1357880lKZ) aLambdaS107S0400000_29.l2;
        if (c1357880lKZ != null && (num = c1357880lKZ.LIZ) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 10080824;
        }
        creativeMobEvent.appendParam("error_code", iIntValue);
        C1357880lKZ c1357880lKZ2 = (C1357880lKZ) aLambdaS107S0400000_29.l2;
        if (c1357880lKZ2 == null || (str = c1357880lKZ2.LIZIZ) == null) {
            str = "default error msg";
        }
        creativeMobEvent.appendParam("error_msg", str);
        creativeMobEvent.appendParam("is_auto_download", Boolean.valueOf(((C701120RVj) aLambdaS107S0400000_29.l3).LIZIZ));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS107S0400000_29 aLambdaS107S0400000_29, Object obj) {
        ComposerBeauty it = (ComposerBeauty) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = (ArrayList) aLambdaS107S0400000_29.l2;
        PrimaryPanelBeautySource primaryPanelBeautySource = (PrimaryPanelBeautySource) aLambdaS107S0400000_29.l3;
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS107S0400000_29.l0;
        Ref.IntRef intRef2 = (Ref.IntRef) aLambdaS107S0400000_29.l1;
        ArrayList arrayList2 = new ArrayList();
        primaryPanelBeautySource.getClass();
        if (!it.getExtra().isNone() && (primaryPanelBeautySource.LIZLLL(it) || it.getAdd2Nodes())) {
            List<ComposerBeautyExtraBeautify.ItemsBean> items = it.getBeautifyExtra().getItems();
            if (items != null) {
                for (ComposerBeautyExtraBeautify.ItemsBean itemsBean : items) {
                    arrayList2.add(new BeautifyTag(itemsBean.getTag(), primaryPanelBeautySource.LJJLIIIJLJLI(it).LIZ.intValue()));
                    if (primaryPanelBeautySource.LJJJJJ(it, itemsBean.getTag(), itemsBean.getValue()) != itemsBean.getValue()) {
                        intRef2.element = 1;
                    }
                }
            }
            intRef.element = 1;
        }
        arrayList.add(new BeautifyInfo(it.getEffect().getEffectId(), arrayList2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS107S0400000_29 aLambdaS107S0400000_29, Object obj) {
        Integer num;
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("resource_type", C1370250leW.LIZ("info_effect"));
        creativeMobEvent.appendParam("duration", (Long) aLambdaS107S0400000_29.l0);
        creativeMobEvent.appendParam("status", 1);
        creativeMobEvent.appendParam("resource_id", ((InfoStickerEffect) aLambdaS107S0400000_29.l2).getEffectId());
        creativeMobEvent.appendParam("error_domain", EffectPlatformFactory.LIZ().getHosts().get(0));
        C318960CVn c318960CVn = (C318960CVn) aLambdaS107S0400000_29.l1;
        if (c318960CVn != null) {
            num = c318960CVn.LIZ;
        } else {
            num = null;
        }
        creativeMobEvent.appendParam("error_code", String.valueOf(num));
        creativeMobEvent.appendParam("is_auto_download", Boolean.FALSE);
        creativeMobEvent.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) ((LogNewDownloadObserver) aLambdaS107S0400000_29.l3).LIZ.getValue()));
        C318960CVn c318960CVn2 = (C318960CVn) aLambdaS107S0400000_29.l1;
        if (c318960CVn2 == null || (str = c318960CVn2.LIZIZ) == null) {
            str = "unknown error";
        }
        creativeMobEvent.appendParam("error_msg", str);
        CreativeMonitorExperiment.LJII("info_sticker_res_download", (LogNewDownloadObserver$onDownloadFailed$2$1) new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.infoSticker.LogNewDownloadObserver$onDownloadFailed$2$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent2 = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent2, "$this$creativeMobEvent");
                creativeMobEvent2.appendParam(creativeMobEvent2.builder());
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS107S0400000_29 aLambdaS107S0400000_29, Object obj) {
        boolean z;
        ComposerBeauty it = (ComposerBeauty) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ArrayList arrayList = (ArrayList) aLambdaS107S0400000_29.l2;
        BeautySource beautySource = (BeautySource) aLambdaS107S0400000_29.l3;
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS107S0400000_29.l0;
        Ref.IntRef intRef2 = (Ref.IntRef) aLambdaS107S0400000_29.l1;
        ArrayList arrayList2 = new ArrayList();
        beautySource.getClass();
        if (!it.getExtra().isNone() && (beautySource.LIZLLL(it) || it.getAdd2Nodes())) {
            List<ComposerBeautyExtraBeautify.ItemsBean> items = it.getBeautifyExtra().getItems();
            if (items != null) {
                for (ComposerBeautyExtraBeautify.ItemsBean itemsBean : items) {
                    arrayList2.add(new BeautifyTag(itemsBean.getTag(), beautySource.LJJLIIIIJ(it).LIZ.intValue()));
                    float fLJJJJJ = beautySource.LJJJJJ(it, itemsBean.getTag(), itemsBean.getValue());
                    if (itemsBean.getValue() == fLJJJJJ) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        if (fLJJJJJ == 0.0f) {
                            if (intRef2.element != 1) {
                                intRef2.element = 2;
                            }
                        } else {
                            intRef2.element = 1;
                        }
                    } else if (fLJJJJJ != 0.0f && intRef2.element == 2) {
                        intRef2.element = 1;
                    }
                }
            }
            intRef.element = 1;
        }
        arrayList.add(new BeautifyInfo(it.getEffect().getEffectId(), arrayList2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS107S0400000_29(Function1 function1, Function1<? super View, Unit> function12, C1385790m3a c1385790m3a, C1385760m3X c1385760m3X, C0S0Y c0s0y) {
        super(1);
        this.$t = c0s0y;
        this.l1 = function1;
        this.l3 = function12;
        this.l2 = c1385790m3a;
        this.l0 = c1385760m3X;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS107S0400000_29(Map map, Map<String, Typeface> map2, Map<String, C1371380lgL> map3, Function3<? super C1371380lgL, ? super Boolean, ? super Exception, Unit> function3, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l3 = map;
        this.l2 = map2;
        this.l1 = map3;
        this.l0 = function3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS107S0400000_29(InterfaceC1371360lgJ interfaceC1371360lgJ, InterfaceC1371360lgJ interfaceC1371360lgJ2, Map<String, Typeface> map, Map<String, C1371380lgL> map2, Function3<? super C1371380lgL, ? super Boolean, ? super Exception, Unit> function3) {
        super(1);
        this.$t = function3;
        this.l0 = interfaceC1371360lgJ;
        this.l3 = interfaceC1371360lgJ2;
        this.l2 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS107S0400000_29(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, InfiniGenericEffectComponent infiniGenericEffectComponent, AbstractC2274651Dts abstractC2274651Dts, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l2 = infiniGenericEffectComponent;
        this.l1 = abstractC2274651Dts;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS107S0400000_29(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, InfiniBusinessRootComponent infiniBusinessRootComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l1 = abstractC2274651Dts;
        this.l2 = infiniBusinessRootComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS107S0400000_29(MiniLunaCommonParams miniLunaCommonParams, MiniLunaCommonParams miniLunaCommonParams2, C2193431AmA c2193431AmA, HashMap<String, String> map, Function2<? super Boolean, ? super Boolean, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l0 = miniLunaCommonParams;
        this.l3 = miniLunaCommonParams2;
        this.l1 = c2193431AmA;
        this.l2 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS107S0400000_29(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, SolidInfiniBusinessRootComponent solidInfiniBusinessRootComponent, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l3 = alsComponentBuilder;
        this.l1 = abstractC2274651Dts;
        this.l2 = solidInfiniBusinessRootComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS107S0400000_29(ArrayList arrayList, ArrayList<BeautifyInfo> arrayList2, PrimaryPanelBeautySource primaryPanelBeautySource, Ref.IntRef intRef, Ref.IntRef intRef2) {
        super(1);
        this.$t = intRef2;
        this.l2 = arrayList;
        this.l3 = arrayList2;
        this.l0 = primaryPanelBeautySource;
        this.l1 = intRef;
    }
}
