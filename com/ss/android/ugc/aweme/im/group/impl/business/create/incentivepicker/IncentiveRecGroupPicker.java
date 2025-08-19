package com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker;

import X.AbstractC1838200xpH;
import X.AbstractC1838680xq3;
import X.C0FXG;
import X.C0LU9;
import X.C0LUB;
import X.C0LUD;
import X.C0LUG;
import X.C0LUI;
import X.C0LUN;
import X.C0LUQ;
import X.C0M2X;
import X.C0MQ7;
import X.C0MQC;
import X.C0MQE;
import X.C0MQR;
import X.C0MR9;
import X.C0ODW;
import X.C1754270vdu;
import X.C1841150xu2;
import X.C1841170xu4;
import X.C1841250xuC;
import X.C1841420xuT;
import X.C1841430xuU;
import X.C1841570xui;
import X.C1841750xv0;
import X.C1841760xv1;
import X.C1841770xv2;
import X.C1841790xv4;
import X.C1842060xvV;
import X.C1842120xvb;
import X.C1843580xxx;
import X.C1843620xy1;
import X.C1845260y0f;
import X.C559780Lqf;
import X.C572400MQh;
import X.C572430MQk;
import X.C572480MQp;
import X.C817760Vvn;
import X.InterfaceC1838040xp1;
import X.InterfaceC1841240xuB;
import X.InterfaceC1841320xuJ;
import X.InterfaceC555920LkR;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bd.im.model.group.join.GetGroupNormalRecommendResponse;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.picker.business.migrate.datasource.RecentDataSource;
import com.ss.android.ugc.aweme.im.picker.business.migrate.datasource.RecentOneDayDataSource;
import com.ss.android.ugc.aweme.im.picker.business.migrate.datasource.RecommendDataSource;
import com.ss.android.ugc.aweme.im.picker.data.datasource.provider.CombineDataSource;
import com.ss.android.ugc.aweme.im.picker.data.processor.provider.CombineFilter;
import com.ss.android.ugc.aweme.im.picker.data.processor.provider.FilterScope;
import com.ss.android.ugc.aweme.im.picker.params.PickerTheme;
import com.ss.android.ugc.aweme.im.picker.params.provided.render.DefaultHeadRender;
import com.ss.android.ugc.aweme.im.picker.rips.list.decoration.SectionPickerDecoration;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.feedmore.PickerTitleTagRender;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.AFLambdaS415S0000000_2;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlin.jvm.internal.AFLambdaS475S0000000_13;
import kotlin.jvm.internal.ALambdaS1016S0100000_31;
import kotlin.jvm.internal.ALambdaS43S0010000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes31.dex */
public final class IncentiveRecGroupPicker extends C1841170xu4 implements InterfaceC1841240xuB {
    public static final /* synthetic */ int k = 0;
    public final Context d;
    public final GetGroupNormalRecommendResponse.RecommendNormalGroupStruct e;
    public final IncentiveGroupRecommendDataSource f;
    public final Function2<AbstractC1838200xpH, BottomSheetDialog, Unit> g;
    public final C1841150xu2 h;
    public final IncentiveRecGroupBottomRender i;
    public final IncentiveRecGroupLogic j;

    @Override // X.C1841170xu4, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1841240xuB
    public final InterfaceC1838040xp1 LIZ() {
        return this.b;
    }

    @Override // X.InterfaceC1841240xuB
    public final Function2<AbstractC1838200xpH, BottomSheetDialog, Unit> LIZIZ() {
        return this.g;
    }

    @Override // X.InterfaceC1841240xuB
    public final C1841150xu2 LIZJ() {
        return this.h;
    }

    @Override // X.InterfaceC1841240xuB
    public final IncentiveGroupRecommendDataSource LIZLLL() {
        return this.f;
    }

    @Override // X.InterfaceC1841240xuB
    public final GetGroupNormalRecommendResponse.RecommendNormalGroupStruct LJI() {
        return this.e;
    }

    @Override // X.InterfaceC1841240xuB
    public final IncentiveRecGroupBottomRender LJII() {
        return this.i;
    }

    @Override // X.C1841170xu4
    public final InterfaceC1841320xuJ LJIIJ() {
        return this.j;
    }

    @Override // X.InterfaceC1841240xuB
    public final Context getContext() {
        return this.d;
    }

    @Override // X.C1841170xu4
    public final C0MR9 LJIIJJI() {
        return new C0M2X() { // from class: X.0M2Z
            @Override // X.AbstractC555800LkF, X.C0MRD
            public final InterfaceC1838620xpx LIZ() {
                PickerTitleTagRender pickerTitleTagRenderLJIIL = C1754270vdu.LJFF().LJIIL("incentive_recommend_group", false);
                if (!(pickerTitleTagRenderLJIIL instanceof InterfaceC1838620xpx)) {
                    return null;
                }
                return pickerTitleTagRenderLJIIL;
            }
        };
    }

    @Override // X.C1841170xu4
    public final C0MQR LJIILL() {
        return new DefaultHeadRender() { // from class: X.0MQS
            @Override // com.ss.android.ugc.aweme.im.picker.params.provided.render.DefaultHeadRender, X.C0MQR
            public final Map<String, C0MQN> LJ(List<C1842120xvb> modelList) {
                Intrinsics.checkNotNullParameter(modelList, "modelList");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (C1842120xvb c1842120xvb : modelList) {
                    if (c1842120xvb.LIZIZ.length() != 0 && !linkedHashMap.containsKey(c1842120xvb.LIZIZ) && !linkedHashMap.containsKey(c1842120xvb.LIZIZ) && C1748690vUu.LIZ(c1842120xvb.LIZIZ)) {
                        String str = c1842120xvb.LIZIZ;
                        linkedHashMap.put(str, new C0MQN(str, str, (C0MQP) null, 12));
                    }
                }
                return linkedHashMap;
            }
        };
    }

    @Override // X.InterfaceC1841240xuB
    public final int LJFF() {
        return ((Number) this.j.LJ.getValue()).intValue();
    }

    @Override // X.C1841170xu4
    public final C1841750xv0 LJIIIZ() {
        C1841750xv0 c1841750xv0 = new C1841750xv0();
        c1841750xv0.LIZ = CollectionsKt__CollectionsJVMKt.listOf(this.i);
        return c1841750xv0;
    }

    @Override // X.C1841170xu4
    public final C1843620xy1 LJIJJ() {
        return new C1843620xy1(null, null, null, null, 243);
    }

    @Override // X.C1841170xu4
    public final C1841770xv2 LJIL() {
        C1841770xv2 c1841770xv2 = new C1841770xv2();
        c1841770xv2.LIZ = CollectionsKt__CollectionsJVMKt.listOf(this.h);
        return c1841770xv2;
    }

    @Override // X.C1841170xu4
    public final C1841760xv1 LJIIL() {
        List<? extends AbstractC1838680xq3> listListOf;
        C1841760xv1 c1841760xv1 = new C1841760xv1();
        if (LJFF() > 0) {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(new AbstractC1838680xq3(this) { // from class: X.0xu9
                public final InterfaceC1841240xuB LIZIZ;

                {
                    Intrinsics.checkNotNullParameter(this, "recPickerContext");
                    this.LIZIZ = this;
                }

                @Override // X.AbstractC1838680xq3
                public final View LIZ(Context context) throws Throwable {
                    Intrinsics.checkNotNullParameter(context, "context");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1898, null, false);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lpd);
                    if (textView != null) {
                        textView.setText(this.LIZIZ.getContext().getString(R.string.__res_0x7f114111, String.valueOf(C1490220om1.LIZ(this.LIZIZ))));
                    }
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                }
            });
        } else {
            listListOf = null;
        }
        c1841760xv1.LIZ = listListOf;
        return c1841760xv1;
    }

    @Override // X.InterfaceC1841240xuB
    public final void LJ() {
        InterfaceC555920LkR interfaceC555920LkRLIZ;
        List<C1842120xvb> listLIZ;
        IncentiveRecGroupLogic incentiveRecGroupLogic = this.j;
        if (!incentiveRecGroupLogic.LIZJ) {
            incentiveRecGroupLogic.LIZJ = true;
            InterfaceC1838040xp1 interfaceC1838040xp1LIZ = incentiveRecGroupLogic.LIZ.LIZ();
            if (interfaceC1838040xp1LIZ != null && (interfaceC555920LkRLIZ = interfaceC1838040xp1LIZ.LIZ()) != null && (listLIZ = interfaceC555920LkRLIZ.LIZ()) != null) {
                incentiveRecGroupLogic.LJFF(listLIZ);
            }
        }
    }

    @Override // X.C1841170xu4
    public final C1841790xv4 LJIILIIL() {
        C1841790xv4 c1841790xv4 = new C1841790xv4();
        C572480MQp c572480MQp = new C572480MQp();
        c572480MQp.LIZ = IncentiveRecEmptySearchFactoryKt.LIZ;
        c1841790xv4.LIZIZ = c572480MQp;
        C572480MQp c572480MQp2 = new C572480MQp();
        c572480MQp2.LIZIZ = AFLambdaS426S0000000_13.get$arr$(24);
        c1841790xv4.LIZ = c572480MQp2;
        return c1841790xv4;
    }

    @Override // X.InterfaceC1841240xuB
    public final void onDismiss() {
        ValueAnimator valueAnimator;
        C1841150xu2 c1841150xu2 = this.h;
        c1841150xu2.getClass();
        try {
            ValueAnimator valueAnimator2 = c1841150xu2.LIZLLL;
            if (valueAnimator2 != null && valueAnimator2.isRunning() && (valueAnimator = c1841150xu2.LIZLLL) != null) {
                valueAnimator.cancel();
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.gr.im.bu.cre44.incentivepicker.IncentiveRecGroupTopBgRender", "odis", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.C1841170xu4
    public final C1843580xxx LJIJ() {
        List listEmptyList;
        Function1 function1 = null;
        Drawable drawable = ContextCompat.getDrawable(this.d, R.drawable.im_bg_incentive_recommend_search_bg_radius_8);
        String string = ContextCompat.getString(this.d, R.string.__res_0x7f114110);
        boolean z = false;
        this.j.getClass();
        C559780Lqf c559780LqfLJIL = C1754270vdu.LJFF().LJIL();
        if ((c559780LqfLJIL instanceof C0LUQ) && c559780LqfLJIL != null) {
            listEmptyList = CollectionsKt__CollectionsJVMKt.listOf(new C0LUN(c559780LqfLJIL, IncentiveRecGroupLogic.LJIIL(new C0LUI(FilterScope.PAGE, AFLambdaS394S0000000_36.get$arr$(57))), new C1842060xvV(true, z, (Function3) AFLambdaS475S0000000_13.get$arr$(5), function1, 24), 20));
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return new C1843580xxx(null, drawable, string, false, null, null, listEmptyList, false, 7283);
    }

    @Override // X.C1841170xu4
    public final C1841250xuC LJIJI() {
        return new C1841250xuC(PickerTheme.LIGHT, null, new C1841570xui(null, new IncentiveRecGroupPicker$onGetStyleParams$bgParams$1(this), 11), new C572430MQk(null, ContextCompat.getDrawable(this.d, R.drawable.im_bg_incentive_recommend_search_bg), new RectF(UnitExtKt.getDp2px(16.0f), UnitExtKt.getDp2px(12.0f), UnitExtKt.getDp2px(16.0f), UnitExtKt.getDp2px(12.0f)), 1), 446);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0079  */
    @Override // X.InterfaceC1841240xuB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onInviteClick() {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.group.impl.business.create.incentivepicker.IncentiveRecGroupPicker.onInviteClick():void");
    }

    @Override // X.C1841170xu4
    public final C0MQE LJIIZILJ() {
        float f;
        IncentiveRecGroupLogic incentiveRecGroupLogic = this.j;
        incentiveRecGroupLogic.getClass();
        ArrayList arrayList = new ArrayList();
        FilterScope filterScope = FilterScope.PAGE;
        CombineFilter combineFilterLJIIL = IncentiveRecGroupLogic.LJIIL(new C0LUI(filterScope, AFLambdaS394S0000000_36.get$arr$(57)));
        ArrayList arrayList2 = new ArrayList();
        C1842060xvV c1842060xvV = new C1842060xvV(true, false, (Function3) new ALambdaS1016S0100000_31(incentiveRecGroupLogic, 1), (Function1) new ALambdaS43S0010000_36(false, 1), 8);
        arrayList2.add(new C0LUG(incentiveRecGroupLogic.LIZ.LIZLLL(), combineFilterLJIIL, null, c1842060xvV, 0, 0, 116));
        arrayList2.add(new C0LUG(new RecentDataSource(), combineFilterLJIIL, new C1841430xuU(), c1842060xvV, 25, 30000, 64));
        arrayList2.add(new C0LUG(new RecommendDataSource(), combineFilterLJIIL, null, c1842060xvV, 3, 30000, 68));
        arrayList2.add(new C0LUG(new RecentOneDayDataSource(), combineFilterLJIIL, new C1841430xuU(), c1842060xvV, 30000, 30000, 64));
        arrayList2.add(new C0LUG(new RecommendDataSource(), combineFilterLJIIL, null, c1842060xvV, 30000, 30000, 68));
        final C0LUI c0lui = new C0LUI(filterScope, AFLambdaS394S0000000_36.get$arr$(58));
        final AFLambdaS394S0000000_36 aFLambdaS394S0000000_36 = AFLambdaS394S0000000_36.get$arr$(60);
        C0LU9<DataType> c0lu9 = new C0LU9<DataType>(c0lui, aFLambdaS394S0000000_36) { // from class: X.0LUH
            public final C0LUI<String> LIZ;
            public final Function1<DataType, String> LIZIZ;

            @Override // X.C0LU9
            public final Object LIZIZ(C0LUJ c0luj, Continuation<? super Unit> continuation) {
                Object objLIZIZ = this.LIZ.LIZIZ(c0luj, continuation);
                if (objLIZIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objLIZIZ;
                }
                return Unit.INSTANCE;
            }

            @Override // X.C0LU9
            public final Object LIZLLL(C0LUJ c0luj, Continuation<? super Unit> continuation) {
                this.LIZ.getClass();
                Unit unit = Unit.INSTANCE;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                return unit;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(c0lui, "baseFilter");
                Intrinsics.checkNotNullParameter(aFLambdaS394S0000000_36, "idGetter");
                this.LIZ = c0lui;
                this.LIZIZ = aFLambdaS394S0000000_36;
            }

            @Override // X.C0LU9
            public final Object LIZ(C0LUJ c0luj, DataType datatype, Continuation<? super Boolean> continuation) {
                return this.LIZ.LIZ(c0luj, this.LIZIZ.invoke(datatype), continuation);
            }

            @Override // X.C0LU9
            public final Object LIZJ(C0LUJ c0luj, List<? extends DataType> list, Continuation<? super Unit> continuation) {
                C0LUI<String> c0lui2 = this.LIZ;
                Function1<DataType, String> function1 = this.LIZIZ;
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList3.add(function1.invoke(it.next()));
                }
                Object objLIZJ = c0lui2.LIZJ(c0luj, arrayList3, continuation);
                if (objLIZJ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objLIZJ;
                }
                return Unit.INSTANCE;
            }
        };
        final AFLambdaS394S0000000_36 aFLambdaS394S0000000_362 = AFLambdaS394S0000000_36.get$arr$(59);
        CombineFilter combineFilterLJIIL2 = IncentiveRecGroupLogic.LJIIL(new C0LU9<DataType>(c0lui, aFLambdaS394S0000000_362) { // from class: X.0LUH
            public final C0LUI<String> LIZ;
            public final Function1<DataType, String> LIZIZ;

            @Override // X.C0LU9
            public final Object LIZIZ(C0LUJ c0luj, Continuation<? super Unit> continuation) {
                Object objLIZIZ = this.LIZ.LIZIZ(c0luj, continuation);
                if (objLIZIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objLIZIZ;
                }
                return Unit.INSTANCE;
            }

            @Override // X.C0LU9
            public final Object LIZLLL(C0LUJ c0luj, Continuation<? super Unit> continuation) {
                this.LIZ.getClass();
                Unit unit = Unit.INSTANCE;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                return unit;
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(c0lui, "baseFilter");
                Intrinsics.checkNotNullParameter(aFLambdaS394S0000000_362, "idGetter");
                this.LIZ = c0lui;
                this.LIZIZ = aFLambdaS394S0000000_362;
            }

            @Override // X.C0LU9
            public final Object LIZ(C0LUJ c0luj, DataType datatype, Continuation<? super Boolean> continuation) {
                return this.LIZ.LIZ(c0luj, this.LIZIZ.invoke(datatype), continuation);
            }

            @Override // X.C0LU9
            public final Object LIZJ(C0LUJ c0luj, List<? extends DataType> list, Continuation<? super Unit> continuation) {
                C0LUI<String> c0lui2 = this.LIZ;
                Function1<DataType, String> function1 = this.LIZIZ;
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList3.add(function1.invoke(it.next()));
                }
                Object objLIZJ = c0lui2.LIZJ(c0luj, arrayList3, continuation);
                if (objLIZJ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objLIZJ;
                }
                return Unit.INSTANCE;
            }
        });
        arrayList.add(new C0LUG(new CombineDataSource(arrayList2), c0lu9, null, new C0LUD(), 25, 30000, 68));
        arrayList.add(new C0LUG(new C1845260y0f(0), combineFilterLJIIL2, new C1841420xuT(), new C1842060xvV(true, false, (Function3) new ALambdaS1016S0100000_31(incentiveRecGroupLogic, 1), (Function1) new ALambdaS43S0010000_36(true, 1), 8), 30000, 30000, 64));
        int dp2px = UnitExtKt.getDp2px(8.0f);
        int dp2px2 = UnitExtKt.getDp2px(12.0f);
        int dp2px3 = UnitExtKt.getDp2px(20.0f);
        float dp2px4 = UnitExtKt.getDp2px(16.0f);
        float dp2px5 = UnitExtKt.getDp2px(2.0f);
        int[] iArr = {GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.d, R.color.__res_0x7f060fb5), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.d, R.color.__res_0x7f060fb6), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.d, R.color.__res_0x7f060fb7), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.d, R.color.__res_0x7f060fb8)};
        ArrayList arrayList3 = new ArrayList();
        if (LJFF() > 0) {
            arrayList3.add(new C0ODW(dp2px4, dp2px5, 0, LJFF(), dp2px2, dp2px, dp2px3, dp2px3, C817760Vvn.LIZIZ(R.color.__res_0x7f060fb4), iArr));
            f = 0.0f;
            arrayList3.add(new C0ODW(dp2px4, 0.0f, LJFF() + 1, UserPublishActiveness.INVALID_VALUE, dp2px, dp2px, dp2px3, dp2px3, C817760Vvn.LIZIZ(R.color.__res_0x7f060fb4), new int[0]));
        } else {
            f = 0.0f;
            arrayList3.add(new C0ODW(dp2px4, 0.0f, 0, UserPublishActiveness.INVALID_VALUE, dp2px, dp2px, dp2px3, dp2px3, C817760Vvn.LIZIZ(R.color.__res_0x7f060fb4), new int[0]));
        }
        return new C0MQE(CollectionsKt__CollectionsJVMKt.listOf(new C572400MQh("", arrayList, new C572430MQk(new SectionPickerDecoration(arrayList3, AFLambdaS415S0000000_2.get$arr$(29)), null, new RectF(UnitExtKt.getDp2px(16.0f), f, UnitExtKt.getDp2px(16.0f), f), 2), null, 8)), CollectionsKt__CollectionsJVMKt.listOf(new C0MQ7(new C0MQC<Long>(this) { // from class: X.0xu8
            public final InterfaceC1841240xuB LIZ;

            @Override // X.C0MQC
            public final void onInit() {
            }

            @Override // X.C0MQC
            public final void onRelease() {
            }

            @Override // X.C0MQC
            public final C0LUA LIZ() {
                int iIntValue;
                List<Long> recommendUserIds = this.LIZ.LJI().getRecommendUserIds();
                if (recommendUserIds != null && !recommendUserIds.isEmpty()) {
                    Integer selectedInviteeNumber = this.LIZ.LJI().getSelectedInviteeNumber();
                    if (selectedInviteeNumber != null) {
                        iIntValue = selectedInviteeNumber.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(iIntValue, this.LIZ.LJFF());
                    if (iCoerceAtMost == 0 && Intrinsics.areEqual(this.LIZ.LJI().getNeedDefaultInviteeSelected(), Boxing.boxBoolean(true))) {
                        iCoerceAtMost = this.LIZ.LJFF();
                    }
                    return new C0LUA(recommendUserIds.subList(0, iCoerceAtMost), false, -1L, null);
                }
                return new C0LUA(CollectionsKt__CollectionsKt.emptyList(), false, -1L, null);
            }

            {
                Intrinsics.checkNotNullParameter(this, "recPickerContext");
                this.LIZ = this;
            }
        }, new C0LUB<Long, C1842120xvb>(this) { // from class: X.0xvZ
            {
                Intrinsics.checkNotNullParameter(this, "recPickerContext");
            }

            @Override // X.C0LUB
            public final Object LIZIZ(C0LUJ c0luj, Continuation<? super Unit> continuation) {
                return Unit.INSTANCE;
            }

            @Override // X.C0LUB
            public final Object LIZJ(C0LUJ c0luj, Continuation<? super Unit> continuation) {
                return Unit.INSTANCE;
            }

            @Override // X.C0LUB
            public final Object LIZ(C0LUJ c0luj, Long l, Continuation<? super C1842120xvb> continuation) {
                long jLongValue = l.longValue();
                return new C1842120xvb(String.valueOf(jLongValue), "", Boxing.boxLong(jLongValue), new C1842150xve((UrlModel) null, (C1838640xpz) null, (String) null, (String) null, (C1838600xpv) null, 63), 112);
            }
        })), 10);
    }

    /* loaded from: classes54.dex */
    public static final class Companion {
        public static void LIZ(Context context, GetGroupNormalRecommendResponse.RecommendNormalGroupStruct recommendStruct, Function2 createGroupCallback) {
            LifecycleCoroutineScope lifecycleScope;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(recommendStruct, "recommendStruct");
            Intrinsics.checkNotNullParameter(createGroupCallback, "createGroupCallback");
            IncentiveGroupRecommendDataSource incentiveGroupRecommendDataSource = new IncentiveGroupRecommendDataSource(recommendStruct);
            LifecycleOwner lifecycleOwnerLIZJ = C0FXG.LIZJ(context);
            if (lifecycleOwnerLIZJ == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwnerLIZJ)) == null) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new IncentiveRecGroupPicker$Companion$showDialog$2(incentiveGroupRecommendDataSource, context, recommendStruct, createGroupCallback, null), 3, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IncentiveRecGroupPicker(Context context, GetGroupNormalRecommendResponse.RecommendNormalGroupStruct recommendStruct, IncentiveGroupRecommendDataSource recommendDataSource, Function2<? super AbstractC1838200xpH, ? super BottomSheetDialog, Unit> createGroupCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recommendStruct, "recommendStruct");
        Intrinsics.checkNotNullParameter(recommendDataSource, "recommendDataSource");
        Intrinsics.checkNotNullParameter(createGroupCallback, "createGroupCallback");
        this.d = context;
        this.e = recommendStruct;
        this.f = recommendDataSource;
        this.g = createGroupCallback;
        this.h = new C1841150xu2(this);
        this.i = new IncentiveRecGroupBottomRender(context, this);
        this.j = new IncentiveRecGroupLogic(this);
    }
}
