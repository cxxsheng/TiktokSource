package com.ss.android.ugc.aweme.shortvideo.ui.common.components.horizontalhashtag;

import X.C0TMB;
import X.C0U4F;
import X.C0U4L;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C692300Qyv;
import X.C770100U2r;
import X.C770120U2t;
import X.InterfaceC1882870yzK;
import X.InterfaceC680210QfQ;
import X.InterfaceC746870TBi;
import X.InterfaceC747040TBz;
import X.InterfaceC747680TEl;
import X.InterfaceC758860Tiz;
import Y.AObjectS288S0100000_18;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.als.ui.state.LiveState;
import com.bytedance.jedi.arch.JediPairEvent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.AVRecommendHashTagResponse;
import com.ss.android.ugc.aweme.shortvideo.experiment.HashTagCountLimitLevelExperiment;
import com.ss.android.ugc.aweme.shortvideo.mob.HashTagMobHelper;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene;
import com.ss.android.ugc.aweme.video.hashtag.helper.HashTagDataHandler;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes11.dex */
public final class HorizontalHashTagComponent extends UISlotComponent<InterfaceC747680TEl, HorizontalHashTagScene, C770100U2r, C770120U2t> implements InterfaceC747680TEl, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680150QfK f;
    public final Lazy g;
    public AVRecommendHashTagResponse h;
    public String i;
    public final Lazy j;
    public final Function0<HorizontalHashTagScene> k;
    public final Function0<C770100U2r> l;

    /* renamed from: m, reason: collision with root package name */
    public final Function0<C770120U2t> f12607m;
    public final String n;

    @Override // X.InterfaceC747680TEl
    public final void L60() {
    }

    @Override // X.InterfaceC747680TEl
    public final void WJ() {
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C770100U2r> getDefaultStates() {
        return this.l;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.n;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.PUBLISH_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C770120U2t> getSceneActions() {
        return this.f12607m;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final Function0<HorizontalHashTagScene> getSceneInstance() {
        return this.k;
    }

    @Override // X.InterfaceC747680TEl
    public final String U50() {
        String str = this.i;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC747680TEl
    public final void ZX() {
        setState(AFLambdaS375S0000000_18.get$arr$(110));
    }

    public final C0TMB s0() {
        return (C0TMB) this.c.getValue(this, o[1]);
    }

    @Override // X.InterfaceC747680TEl
    public final void v80() {
        setState(AFLambdaS375S0000000_18.get$arr$(107));
    }

    public final void t0() {
        if (((RecyclerView.Adapter) ((HorizontalHashTagScene) this.g.getValue()).e.getValue()).getItemCount() <= 2) {
            setState(AFLambdaS375S0000000_18.get$arr$(109));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(HorizontalHashTagComponent.class, "pageParams", "getPageParams()Lcom/ss/android/ugc/aweme/shortvideo/publish/pageparams/PublishPageParams;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(HorizontalHashTagComponent.class, "titleEditorApi", "getTitleEditorApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/titleeditor/TitleEditorApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(HorizontalHashTagComponent.class, "recommendHashTagApi", "getRecommendHashTagApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/recommendhashtag/RecommendHashTagApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(HorizontalHashTagComponent.class, "atFriendApi", "getAtFriendApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/atfriend/AtFriendApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(HorizontalHashTagComponent.class, "settingsListApi", "getSettingsListApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/common/components/settingslist/SettingsListApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        o = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        C692300Qyv c692300QyvDJ0;
        C692300Qyv c692300QyvRf0;
        LiveState liveStateI01;
        super.onCreate();
        C0TMB c0tmbS0 = s0();
        if (c0tmbS0 != null && (liveStateI01 = c0tmbS0.i01()) != null) {
            liveStateI01.observe(this, new AObjectS288S0100000_18(this, 6));
        }
        ALambdaS902S0100000_18 aLambdaS902S0100000_18 = new ALambdaS902S0100000_18(this, 271);
        C680160QfL c680160QfL = this.d;
        KProperty<?>[] kPropertyArr = o;
        InterfaceC747040TBz interfaceC747040TBz = (InterfaceC747040TBz) c680160QfL.getValue(this, kPropertyArr[2]);
        if (interfaceC747040TBz != null && (c692300QyvRf0 = interfaceC747040TBz.rf0()) != null) {
            c692300QyvRf0.observe(this, new AObjectS288S0100000_18((Function1) aLambdaS902S0100000_18, 5));
        }
        InterfaceC758860Tiz interfaceC758860Tiz = (InterfaceC758860Tiz) this.e.getValue(this, kPropertyArr[3]);
        if (interfaceC758860Tiz != null && (c692300QyvDJ0 = interfaceC758860Tiz.DJ0()) != null) {
            c692300QyvDJ0.observe(this, new AObjectS288S0100000_18((Function1) aLambdaS902S0100000_18, 5));
        }
        setState(AFLambdaS375S0000000_18.get$arr$(108));
    }

    @Override // X.InterfaceC747680TEl
    public final void NN0(AVRecommendHashTagResponse aVRecommendHashTagResponse) {
        ArrayList arrayList;
        if (this.h != null) {
            return;
        }
        AVRecommendHashTagResponse aVRecommendHashTagResponse2 = new AVRecommendHashTagResponse();
        List<C0U4L> listLIZ = aVRecommendHashTagResponse.LIZ();
        int i = 0;
        if (listLIZ != null) {
            arrayList = new ArrayList();
            for (Object obj : listLIZ) {
                if (((C0U4L) obj).LIZ != 2) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        aVRecommendHashTagResponse2.LJI(arrayList);
        aVRecommendHashTagResponse2.LJIIJ(aVRecommendHashTagResponse.LJ());
        aVRecommendHashTagResponse2.LJIIJJI(aVRecommendHashTagResponse.LJFF());
        aVRecommendHashTagResponse2.LJIIIZ(aVRecommendHashTagResponse.LIZLLL());
        aVRecommendHashTagResponse2.LJII(aVRecommendHashTagResponse.LIZIZ());
        aVRecommendHashTagResponse2.LJIIIIZZ(aVRecommendHashTagResponse.LIZJ());
        this.h = aVRecommendHashTagResponse2;
        List<C0U4L> listLIZ2 = aVRecommendHashTagResponse2.LIZ();
        if (listLIZ2 != null && !listLIZ2.isEmpty()) {
            if (this.h != null) {
                setState(AFLambdaS375S0000000_18.get$arr$(111));
            }
            ArrayList arrayList2 = new ArrayList();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            HashTagCountLimitLevelExperiment.LIZLLL();
            List<C0U4F> listLIZIZ = HashTagDataHandler.LIZIZ(this.h);
            if (((LinkedList) listLIZIZ).size() > 20) {
                listLIZIZ = listLIZIZ.subList(0, 20);
            }
            arrayList2.addAll(listLIZIZ);
            setState(new ALambdaS491S0200000_18(arrayList2, (ArrayList<C0U4F>) objectRef, (Ref.ObjectRef<JediPairEvent<C0U4F, Boolean>>) 77));
            t0();
            if (((RecyclerView.Adapter) ((HorizontalHashTagScene) this.g.getValue()).e.getValue()).getItemCount() > 2) {
                ((HashTagMobHelper) this.j.getValue()).dl1();
            }
            ArrayList arrayList3 = new ArrayList(arrayList2);
            if (this.i == null) {
                StringBuilder sb = new StringBuilder();
                Iterator it = arrayList3.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    sb.append(((C0U4F) next).LIZ.getChallengeName());
                    if (i < arrayList3.size() - 1) {
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                    i = i2;
                }
                this.i = sb.toString();
                return;
            }
            return;
        }
        setState(AFLambdaS375S0000000_18.get$arr$(111));
        t0();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HorizontalHashTagComponent(BasePublishRootScene parentScene, ObjectContainer diContainer) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, PublishPageParams.class);
        this.c = C680170QfM.LIZIZ(diContainer, C0TMB.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC747040TBz.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC758860Tiz.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC746870TBi.class);
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 197));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 196));
        this.k = new ALambdaS849S0100000_18(this, 199);
        this.l = new ALambdaS849S0100000_18(this, 195);
        this.f12607m = new ALambdaS849S0100000_18(this, 198);
        this.n = "HorizontalHashTagComponent";
    }
}
