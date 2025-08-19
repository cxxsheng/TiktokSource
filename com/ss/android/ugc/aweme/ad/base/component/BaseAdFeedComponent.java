package com.ss.android.ugc.aweme.ad.base.component;

import X.C146D;
import X.C21401518iQ;
import X.C929260aBF;
import X.C951810alc;
import X.InterfaceC1573060qvd;
import X.InterfaceC21422818lr;
import X.InterfaceC21423018lt;
import X.InterfaceC929310aBK;
import X.InterfaceC944300aZV;
import X.InterfaceC944310aZW;
import X.InterfaceC951730alU;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.exp.ComponentBlockLogSetting;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.base.settings.ComponentRootViewSettings;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceConfig;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.commercialize.service.AdBaseQuickServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS959S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes16.dex */
public abstract class BaseAdFeedComponent extends BaseAdFeedLifecycleDispatcher implements InterfaceC1573060qvd<AwemeRawAd>, InterfaceC21423018lt {
    public final Lazy x;
    public AwemeRawAd y;
    public final Lazy z;

    public void LJIIZILJ(InterfaceC951730alU interfaceC951730alU) {
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJIL() {
    }

    public abstract InterfaceC944310aZW LJJL();

    public long LJJLIIIIJ() {
        return 0L;
    }

    public Set<InterfaceC21422818lr> LJJ() {
        return SetsKt__SetsKt.emptySet();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final Function2<ComponentTraceHelper.CommonProcess, Long, Unit> LJJIJIIJIL() {
        return new ALambdaS959S0100000_22(this, 28);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public void LJJJJLI() {
        LJJLIIIJILLIZJL(ComponentTraceHelper.CommonProcess.UN_SELECTED);
    }

    public List<View> LJJJZ() {
        return LJJLI();
    }

    public List<View> LJJLI() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public void LJJJJL() {
        InterfaceC944300aZV interfaceC944300aZV = (InterfaceC944300aZV) this.z.getValue();
        if (interfaceC944300aZV != null) {
            interfaceC944300aZV.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJ() {
        super.LJJIJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(LJJL());
        sb.append("] executeUnbind");
        AdALogHelper.LIZIZ("BaseAdFeedComponent", StringBuilderCache.release(sb));
        LJJLIIIJILLIZJL(ComponentTraceHelper.CommonProcess.UN_BIND);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public void LJJJJJL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(LJJL());
        sb.append("] onSelect");
        AdALogHelper.LIZIZ("BaseAdFeedComponent", StringBuilderCache.release(sb));
        LJJLIIIJILLIZJL(ComponentTraceHelper.CommonProcess.SELECTED);
    }

    public final void LJJLIIIJ() {
        if (!((Boolean) ComponentRootViewSettings.LIZ.getValue()).booleanValue()) {
            return;
        }
        for (View view : LJJLI()) {
            if (view != null && view.getVisibility() == 0) {
                view.setVisibility(8);
            }
        }
    }

    @Override // X.InterfaceC21423018lt
    public final void LIZIZ() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        final int measuredHeight;
        if (!((Boolean) ComponentBlockLogSetting.LIZ.getValue()).booleanValue() || (measuredHeight = (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id.vac)).getMeasuredHeight()) == 0) {
            return;
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iArr);
        final int i = iArr[1];
        this.a.LJIIIIZZ(0, null).postDelayed(new Runnable() { // from class: X.0alT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iCoerceAtMost;
                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a.getRootView(), R.id.bh4);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a.getRootView(), R.id.ig__res_0x7f0a3aac);
                BaseAdFeedComponent baseAdFeedComponent = this.a;
                Intrinsics.checkNotNull(viewGroup2);
                baseAdFeedComponent.getClass();
                int i2 = 2;
                int[] iArr2 = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewGroup2, iArr2);
                int i3 = 1;
                int i4 = iArr2[1];
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.a.getRootView(), R.id.b4a);
                BaseAdFeedComponent baseAdFeedComponent2 = this.a;
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                baseAdFeedComponent2.getClass();
                int[] iArr3 = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, iArr3);
                BaseAdFeedComponent baseAdFeedComponent3 = this.a;
                Intrinsics.checkNotNull(viewGroup);
                baseAdFeedComponent3.getClass();
                BaseAdFeedComponent.LJJJLZIJ(viewGroup, linkedHashMap);
                this.a.getClass();
                BaseAdFeedComponent.LJJJLZIJ(viewGroup2, linkedHashMap);
                List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(this.a.LJJJZ());
                ArrayList arrayList = new ArrayList();
                for (Object obj : listFilterNotNull) {
                    if (((View) obj).getVisibility() == 0) {
                        arrayList.add(obj);
                    }
                }
                BaseAdFeedComponent baseAdFeedComponent4 = this.a;
                int i5 = i;
                int i6 = measuredHeight;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    View view = (View) it.next();
                    int measuredHeight2 = view.getMeasuredHeight();
                    int measuredWidth = view.getMeasuredWidth();
                    if (measuredHeight2 != 0 && measuredWidth != 0) {
                        baseAdFeedComponent4.getClass();
                        int[] iArr4 = new int[i2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr4);
                        int i7 = iArr4[0];
                        int i8 = iArr4[i3];
                        if (viewGroup2.getVisibility() == 0 && i4 > 0) {
                            iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i8, i4);
                        } else {
                            iCoerceAtMost = i8;
                        }
                        AdBaseQuickServiceImpl.LJ().LIZLLL(new AnonymousClass1960(baseAdFeedComponent4.LJJL().toString(), measuredWidth, measuredHeight2, i7, i8, i4, iArr3[1], iCoerceAtMost, i3 - (Math.abs(i5 - iCoerceAtMost) / i6), linkedHashMap, baseAdFeedComponent4.a.getAweme(), i6, i5));
                    }
                    i2 = 2;
                    i3 = 1;
                }
            }
        }, LJJLIIIIJ());
    }

    @Override // X.InterfaceC1573060qvd
    public boolean LJFF() {
        AwemeRawAd awemeRawAdLIZIZ;
        Long creativeId;
        Long creativeId2 = null;
        if (this.y == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(LJJL());
            sb.append("] step: component render data is not record");
            AdALogHelper.LIZIZ("BaseAdFeedComponent", StringBuilderCache.release(sb));
            Lazy lazy = ComponentTraceHelper.LIZ;
            ComponentTraceHelper.LJ(LJJL(), 1, this.a.getAweme(), null);
            return true;
        }
        Aweme aweme = this.a.getAweme();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        AwemeRawAd awemeRawAd = this.y;
        if (awemeRawAd != null) {
            creativeId = awemeRawAd.getCreativeId();
        } else {
            creativeId = null;
        }
        if (awemeRawAdLIZIZ != null) {
            creativeId2 = awemeRawAdLIZIZ.getCreativeId();
        }
        if (Intrinsics.areEqual(creativeId, creativeId2)) {
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('[');
        sb2.append(LJJL());
        sb2.append("] step: component render data is not playing");
        AdALogHelper.LIZIZ("BaseAdFeedComponent", StringBuilderCache.release(sb2));
        Lazy lazy2 = ComponentTraceHelper.LIZ;
        ComponentTraceHelper.LJ(LJJL(), 3, this.a.getAweme(), this.y);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public void LJJIJLIJ() {
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(LJJL());
        sb.append("] onBind");
        AdALogHelper.LIZIZ("BaseAdFeedComponent", StringBuilderCache.release(sb));
        AwemeRawAd awemeRawAdLIZIZ2 = null;
        if (ComponentTraceConfig.LIZ().LIZLLL()) {
            Lazy lazy = ComponentTraceHelper.LIZ;
            InterfaceC929310aBK interfaceC929310aBKLIZIZ = ComponentTraceHelper.LIZIZ();
            if (interfaceC929310aBKLIZIZ != null) {
                Aweme aweme = this.a.getAweme();
                if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
                    creativeIdStr = "";
                }
                interfaceC929310aBKLIZIZ.LIZLLL(creativeIdStr, new ALambdaS906S0100000_22(this, 331));
            }
        }
        if (((Boolean) this.x.getValue()).booleanValue()) {
            Lazy lazy2 = ComponentTraceHelper.LIZ;
            Aweme aweme2 = this.a.getAweme();
            if (aweme2 != null) {
                awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
            }
            InterfaceC944310aZW component = LJJL();
            Intrinsics.checkNotNullParameter(component, "component");
            ComponentTraceHelper.LIZ(awemeRawAdLIZIZ2, component.toString());
            Unit.INSTANCE.toString();
            LJJLIIIJILLIZJL(ComponentTraceHelper.CommonProcess.BIND);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJIIJI(C929260aBF p) {
        Intrinsics.checkNotNullParameter(p, "p");
        super.LJJIJIIJI(p);
        if (p.LIZ) {
            LJJLIIIJILLIZJL(ComponentTraceHelper.CommonProcess.RESUME);
        } else {
            LJJLIIIJILLIZJL(ComponentTraceHelper.CommonProcess.PAUSE);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public void LJJJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(LJJL());
        sb.append("] step: onPausePlay");
        AdALogHelper.LIZIZ("BaseAdFeedComponent", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public void LJJJIL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(LJJL());
        sb.append("] step: onPlayCompleteFirstTime");
        AdALogHelper.LIZIZ("BaseAdFeedComponent", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public void LJJJJJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(LJJL());
        sb.append("] step: onResumePlay");
        AdALogHelper.LIZIZ("BaseAdFeedComponent", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1573060qvd
    /* renamed from: LJJLIIIJJI, reason: merged with bridge method [inline-methods] */
    public final void LJIJI(AwemeRawAd awemeRawAd) {
        this.y = awemeRawAd;
        Lazy lazy = ComponentTraceHelper.LIZ;
        ComponentTraceHelper.LJIIIIZZ(AwemeRawAdExtensions.LIZIZ(this.a.getAweme()), LJJL(), ComponentTraceHelper.CommonProcess.RECORD_DATA, new ALambdaS893S0100000_9(this, 40));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAdFeedComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 615));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS547S0200000_22(provider, this, 165));
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIIZI(boolean z) {
        super.LJJIIZI(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(LJJL());
        sb.append("] executeSelectChange ");
        sb.append(z);
        AdALogHelper.LIZIZ("BaseAdFeedComponent", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public void LJJIL(C21401518iQ command) {
        Intrinsics.checkNotNullParameter(command, "command");
        super.LJJIL(command);
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(LJJL());
        sb.append("] step: onEnterClear ");
        sb.append(command.LIZ);
        AdALogHelper.LIZIZ("BaseAdFeedComponent", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public void LJJJI(C951810alc params) {
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(LJJL());
        sb.append("] step: onPlayComplete");
        AdALogHelper.LIZIZ("BaseAdFeedComponent", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public void LJJJJI(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(LJJL());
        sb.append("] step: onRenderFirstFrame");
        AdALogHelper.LIZIZ("BaseAdFeedComponent", StringBuilderCache.release(sb));
        LJJLIIIJILLIZJL(ComponentTraceHelper.CommonProcess.FIRST_FRAME);
    }

    public final void LJJLIIIJILLIZJL(ComponentTraceHelper.CommonProcess commonProcess) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (!((Boolean) this.x.getValue()).booleanValue()) {
            return;
        }
        Lazy lazy = ComponentTraceHelper.LIZ;
        Aweme aweme = this.a.getAweme();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        ComponentTraceHelper.LJIIIIZZ(awemeRawAdLIZIZ, LJJL(), commonProcess, null);
    }

    public static void LJJJLZIJ(ViewGroup viewGroup, Map map) {
        for (View view : ViewGroupKt.getChildren(viewGroup)) {
            if (view.getVisibility() == 0 && view.getMeasuredHeight() > 0) {
                map.put(view.getResources().getResourceEntryName(view.getId()), Integer.valueOf(view.getMeasuredHeight()));
            }
        }
    }
}
