package com.ss.android.ugc.aweme.shortvideo.ui.common.components.reedit;

import X.C0TF3;
import X.C0TMB;
import X.C680150QfK;
import X.C680170QfM;
import X.C759820TkX;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import Y.AConsumerS105S0100000_18;
import com.bytedance.als.LogicComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.experiment.HashTagCountLimitLevelExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia.ReeditData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.reedit.ReeditApi;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.ReeditHelper;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.ReeditTaskError;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class ReeditComponent extends LogicComponent<ReeditApi> implements InterfaceC1882870yzK, ReeditApi, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C0TF3 e;
    public final String f;
    public final Boolean g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.f;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    public final PublishData s0() {
        return ((PublishPageParams) this.b.getValue(this, h[0])).a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ReeditComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ReeditComponent.class, "navigatorManager", "getNavigatorManager()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/utils/NavigatorManager;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ReeditComponent.class, "titleEditorApi", "getTitleEditorApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/titleeditor/TitleEditorApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public ReeditComponent(ObjectContainer diContainer) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        this.c = C680170QfM.LIZ(diContainer, C759820TkX.class);
        this.d = C680170QfM.LIZ(diContainer, C0TMB.class);
        this.e = new C0TF3("ReeditComponent");
        this.f = "ReeditComponent";
        ReeditData reeditData = s0().getReeditData();
        if (reeditData != null) {
            boolValueOf = Boolean.valueOf(reeditData.j);
        } else {
            boolValueOf = null;
        }
        this.g = boolValueOf;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.components.reedit.ReeditApi
    public final void Tb0(ReeditApi.ReeditFrom from) {
        Intrinsics.checkNotNullParameter(from, "from");
        C0TF3 c0tf3 = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toReedit from ");
        sb.append(from);
        c0tf3.LIZJ(StringBuilderCache.release(sb));
        C0TF3 c0tf32 = ReeditHelper.LIZ;
        final ObjectContainer diContainer = this.a;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Single singleSubscribeOn = Single.create(new SingleOnSubscribe() { // from class: X.0T96
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Unit> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ReeditHelper.LIZ.LIZJ("createPreCheckSingle");
                Intrinsics.checkNotNullExpressionValue(diContainer.LJII(null, PublishPageParams.class), "get(...)");
                diContainer.LJIILIIL(null, C0TMB.class);
                if (HashTagCountLimitLevelExperiment.LIZIZ()) {
                    C0GEE.LIZ(it, ReeditTaskError.HashTagCountError.INSTANCE);
                    return;
                }
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = (T) Unit.INSTANCE;
                }
                callScope.getCallResult();
                C0GEE.LIZIZ(it, Unit.INSTANCE);
            }
        }).subscribeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "subscribeOn(...)");
        singleSubscribeOn.doOnSuccess(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 284), 25)).doOnSuccess(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 285), 25)).subscribe(new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 286), 25), new AConsumerS105S0100000_18((Function1) new ALambdaS902S0100000_18(this, 287), 25));
    }
}
