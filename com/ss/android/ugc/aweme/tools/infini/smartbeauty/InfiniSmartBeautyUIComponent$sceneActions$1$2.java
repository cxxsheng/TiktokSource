package com.ss.android.ugc.aweme.tools.infini.smartbeauty;

import X.C1776250wDM;
import X.C1G59;
import X.C425660Gfp;
import X.C712320Rq7;
import X.InterfaceC741680SwN;
import com.ss.android.ugc.asve.recorder.effect.composer.ComposerInfo;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterParams;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftApi;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniSmartBeautyUIComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniSmartBeautyUIComponent$sceneActions$1$2(Object obj) {
        super(0, obj, InfiniSmartBeautyUIComponent.class, "clearSmartBeauty", "clearSmartBeauty()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        CompositeDisposable compositeDisposable;
        InfiniSmartBeautyUIComponent infiniSmartBeautyUIComponent = (InfiniSmartBeautyUIComponent) this.receiver;
        infiniSmartBeautyUIComponent.getClass();
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        C1G59.LJIILJJIL(c1776250wDM, "InfiniSmartBeauty", "clearSmartBeauty");
        CompositeDisposable compositeDisposable2 = infiniSmartBeautyUIComponent.l;
        if (compositeDisposable2 != null && !compositeDisposable2.isDisposed() && (compositeDisposable = infiniSmartBeautyUIComponent.l) != null) {
            compositeDisposable.dispose();
        }
        infiniSmartBeautyUIComponent.setState(AFLambdaS387S0000000_29.get$arr$(348));
        InterfaceC741680SwN interfaceC741680SwNR5 = infiniSmartBeautyUIComponent.A0().r5();
        List<ComposerInfo> list = infiniSmartBeautyUIComponent.k;
        if (list != null && !((ArrayList) list).isEmpty()) {
            C1G59.LJIILJJIL(c1776250wDM, "InfiniSmartBeauty", " deleteComposerFilter colorBeautyComposer");
            List<ComposerInfo> list2 = infiniSmartBeautyUIComponent.k;
            Intrinsics.checkNotNull(list2);
            FilterParams filterParamsLJJJJZI = interfaceC741680SwNR5.getEditor().LJIIIZ().LJJJJZI();
            Iterator it = ((ArrayList) list2).iterator();
            while (it.hasNext()) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) ((ComposerInfo) it.next()).a, new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
                if (listSplit$default.size() >= 2) {
                    Object nodePath = listSplit$default.get(0);
                    filterParamsLJJJJZI.getClass();
                    Intrinsics.checkNotNullParameter(nodePath, "nodePath");
                    if (filterParamsLJJJJZI.LJI.get(nodePath) == null) {
                        filterParamsLJJJJZI.LJI.put(nodePath, new C712320Rq7());
                    }
                    filterParamsLJJJJZI.LJFF.remove(nodePath);
                }
            }
            interfaceC741680SwNR5.getEditor().LJIIIZ().LLILLIZIL();
            InfiniSaveDraftApi infiniSaveDraftApi = (InfiniSaveDraftApi) infiniSmartBeautyUIComponent.j.getValue(infiniSmartBeautyUIComponent, InfiniSmartBeautyUIComponent.f13464t[8]);
            if (infiniSaveDraftApi != null) {
                infiniSaveDraftApi.xi0(InfiniSaveDraftApi.SaveDraftThrottleModule.SMART_BEAUTY, "delete_color_composer", new ALambdaS860S0100000_29(infiniSmartBeautyUIComponent, 1029), null, C425660Gfp.LIZ(infiniSmartBeautyUIComponent.getCreationData()));
            }
        }
        interfaceC741680SwNR5.getData().getSmartBeautyData().setSmartBeauty(false);
        interfaceC741680SwNR5.getData().getSmartBeautyData().setColor(false);
        interfaceC741680SwNR5.getData().getSmartBeautyData().setColorID(null);
        infiniSmartBeautyUIComponent.A0().rV("smart beauty", false);
        infiniSmartBeautyUIComponent.B0();
        infiniSmartBeautyUIComponent.q = null;
    }
}
