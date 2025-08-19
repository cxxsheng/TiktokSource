package com.ss.android.ugc.gamora.editor.redpacket;

import X.AbstractC2274651Dts;
import X.C0GR3;
import X.C0GX3;
import X.C1385380m2v;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C500380Jd3;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import android.content.ComponentCallbacks2;
import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS946S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class EditRedPacketComponent extends UiComponent<EditRedPacketViewModel> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] p;
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final Function1<Lifecycle, EditRedPacketViewModel> j;
    public final C680150QfK k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13856m;
    public final C680150QfK n;
    public final Lazy o;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, EditRedPacketViewModel> x0() {
        return this.j;
    }

    public final VideoPublishEditModel D0() {
        return (VideoPublishEditModel) this.k.getValue(this, p[0]);
    }

    public final C1385380m2v E0() {
        return (C1385380m2v) this.l.getValue();
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        if (this.h.isAdded(E0())) {
            this.h.remove(E0());
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditRedPacketComponent.class, "editModel", "getEditModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(EditRedPacketComponent.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(EditRedPacketComponent.class, "redPacketApi", "getRedPacketApi()Lcom/ss/android/ugc/gamora/editor/redpacket/EditRedPacketApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        p = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() throws Resources.NotFoundException {
        if (!this.h.isAdded(E0())) {
            this.h.add(this.i, E0(), "EditRedPacketScene");
        } else {
            this.h.show(E0());
        }
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        EditRedPacketApiImpl.LIZIZ().Rp();
        if (C2274291DtI.LJ(this) instanceof C0GX3) {
            ComponentCallbacks2 componentCallbacks2LJ = C2274291DtI.LJ(this);
            Intrinsics.checkNotNull(componentCallbacks2LJ, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.activity.AVListenableActivityRegistry");
            ((C0GX3) componentCallbacks2LJ).LJJIJIIJIL((C0GR3) this.o.getValue());
        }
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        String couponId;
        super.onCreate();
        EditRedPacketApiImpl.LIZIZ().Xz((EditRedPacketViewModel) this.f13856m.getValue());
        RedPacketInfo redPacketInfo = D0().redPacketInfo;
        if (redPacketInfo != null && (couponId = redPacketInfo.getCouponId()) != null) {
            couponId.length();
        }
        String creationId = D0().getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        EditRedPacketViewModel editRedPacketViewModel = (EditRedPacketViewModel) this.f13856m.getValue();
        RedPacketInfo redPacketInfo2 = D0().redPacketInfo;
        String shootWay = D0().getEditReportModel().getShootWay();
        String str = "";
        if (shootWay == null) {
            shootWay = "";
        }
        String shootEnterFrom = D0().getEditReportModel().getShootEnterFrom();
        if (shootEnterFrom != null) {
            str = shootEnterFrom;
        }
        editRedPacketViewModel.getClass();
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        editRedPacketViewModel.d = redPacketInfo2;
        editRedPacketViewModel.a = creationId;
        editRedPacketViewModel.b = shootWay;
        editRedPacketViewModel.c = str;
        ISubscriber.DefaultImpls.selectSubscribe$default(this, (JediViewModel) this.f13856m.getValue(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.gamora.editor.redpacket.EditRedPacketComponent.onCreate.2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((EditRedPacketState) obj).getResult();
            }
        }, null, new ALambdaS946S0100000_9(this, 90), 2, null);
        if (C2274291DtI.LJ(this) instanceof C0GX3) {
            ComponentCallbacks2 componentCallbacks2LJ = C2274291DtI.LJ(this);
            Intrinsics.checkNotNull(componentCallbacks2LJ, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.activity.AVListenableActivityRegistry");
            ((C0GX3) componentCallbacks2LJ).LJJLIL((C0GR3) this.o.getValue());
        }
        C2268221DjV.LIZ().getHybridService().LIZIZ();
        C2268221DjV.LIZ().getHybridService().LIZ();
    }

    public EditRedPacketComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.hhr;
        this.j = AFLambdaS387S0000000_29.get$arr$(425);
        this.k = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1199));
        this.f13856m = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1200));
        this.n = C680170QfM.LIZ(diContainer, EditRedPacketApi.class);
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1196));
    }
}
