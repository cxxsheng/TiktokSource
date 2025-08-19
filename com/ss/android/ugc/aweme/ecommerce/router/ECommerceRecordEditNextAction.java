package com.ss.android.ugc.aweme.ecommerce.router;

import X.C0R5G;
import X.C0R5P;
import X.C0R91;
import X.C1280490jJk;
import X.C1764500vuP;
import X.C680150QfK;
import X.C680170QfM;
import X.C695260R8v;
import X.InterfaceC680210QfQ;
import X.InterfaceC687550QrG;
import X.InterfaceC692890Qzs;
import X.InterfaceC694960R7r;
import X.InterfaceC697230RGk;
import Y.AConsumerS103S0100000_16;
import Y.AOSubscribeS365S0200000_16;
import Y.AOSubscribeS52S1200000_16;
import android.app.Activity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.ecommerce.router.ECommerceRecordEditNextAction;
import com.ss.android.ugc.aweme.ecommerce.util.ECommerceTrackData;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoConfig;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.duet.RecordDuetComponent;
import com.ss.android.ugc.aweme.shortvideo.record.ASRecorderWorkspaceProvider;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.BiFunction;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ECommerceRecordEditNextAction implements C0R5G, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] l;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final Lazy f;
    public final C680150QfK g;
    public boolean h;
    public long i;
    public final List<InterfaceC694960R7r> j;
    public C1764500vuP k;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final Activity LIZJ() {
        return (Activity) this.g.getValue(this, l[4]);
    }

    public final InterfaceC687550QrG LIZLLL() {
        return (InterfaceC687550QrG) this.b.getValue(this, l[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ECommerceRecordEditNextAction.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ECommerceRecordEditNextAction.class, "recordControlCoreComponent", "getRecordControlCoreComponent()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ECommerceRecordEditNextAction.class, "stickerCoreApiComponent", "getStickerCoreApiComponent()Lcom/bytedance/creativex/recorder/sticker/api/StickerCoreApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ECommerceRecordEditNextAction.class, "ecommerceTrackData", "getEcommerceTrackData()Lcom/ss/android/ugc/aweme/ecommerce/util/ECommerceTrackData;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ECommerceRecordEditNextAction.class, "activity", "getActivity()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl5);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // X.C0R5G
    public final void LIZ(RecordDuetComponent.AnonymousClass8 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        ((ArrayList) this.j).add(interceptor);
    }

    public ECommerceRecordEditNextAction(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC697230RGk.class);
        this.e = C680170QfM.LIZ(diContainer, ECommerceTrackData.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 294));
        this.g = C680170QfM.LIZ(diContainer, Activity.class);
        this.j = new ArrayList();
    }

    @Override // X.C0R5G
    public final void LIZIZ(C0R5P event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.h) {
            return;
        }
        CameraComponentModel cameraComponentModelVD0 = LIZLLL().vD0();
        String str = ShortVideoConfig.LJJIIZI;
        boolean z = true;
        if (cameraComponentModelVD0.LIZJ() >= 0) {
            Iterator it = ((ArrayList) this.j).iterator();
            while (it.hasNext()) {
                if (((InterfaceC694960R7r) it.next()).LIZ(event)) {
                    return;
                }
            }
            this.h = true;
            LIZLLL().D40();
            this.i = System.currentTimeMillis();
            final CameraComponentModel cameraComponentModelVD02 = LIZLLL().vD0();
            LIZJ();
            String strLIZ = C1280490jJk.LIZ(cameraComponentModelVD02.j.sv().getPath(), Integer.valueOf((int) cameraComponentModelVD02.i), Integer.valueOf(cameraComponentModelVD02.d), Integer.valueOf(cameraComponentModelVD02.e), null);
            LIZLLL().oN().getClass();
            C695260R8v c695260R8v = new C695260R8v();
            c695260R8v.LIZ = cameraComponentModelVD02.j.sv().getPath();
            c695260R8v.LIZIZ = cameraComponentModelVD02.j.M4().getPath();
            c695260R8v.LJ = LIZLLL().l0().getMediaController();
            c695260R8v.LIZLLL = false;
            c695260R8v.LJI = true;
            c695260R8v.LJFF = false;
            c695260R8v.LIZJ = strLIZ;
            C0R91 c0r91 = new C0R91() { // from class: X.0R8r
                @Override // X.C0R91
                public final void LIZ(int i, String str2, String str3, String str4) {
                    C695040R7z c695040R7z = new C695040R7z(str2, str3, str4, i);
                    ECommerceRecordEditNextAction eCommerceRecordEditNextAction = this.LIZ;
                    CameraComponentModel cameraComponentModel = cameraComponentModelVD02;
                    ((InterfaceC692890Qzs) eCommerceRecordEditNextAction.c.getValue(eCommerceRecordEditNextAction, ECommerceRecordEditNextAction.l[1])).NT0().LIZ();
                    Intrinsics.checkNotNullExpressionValue(str4, "getMetadata(...)");
                    Observable observableObserveOn = Observable.create(new AOSubscribeS52S1200000_16(eCommerceRecordEditNextAction, cameraComponentModel, str4, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                    Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
                    Observable observableObserveOn2 = Observable.create(new AOSubscribeS365S0200000_16(c695040R7z, eCommerceRecordEditNextAction, 3)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                    Intrinsics.checkNotNullExpressionValue(observableObserveOn2, "observeOn(...)");
                    Observable.zip(observableObserveOn2, observableObserveOn, new BiFunction() { // from class: X.06tx
                        @Override // io.reactivex.functions.BiFunction
                        public final Object apply(Object t1, Object t2) {
                            Intrinsics.checkNotNullParameter(t1, "t1");
                            Intrinsics.checkNotNullParameter(t2, "t2");
                            return new Pair(t1, t2);
                        }
                    }).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS239S0300000_16(eCommerceRecordEditNextAction, c695040R7z, cameraComponentModel, 54), 6));
                }
            };
            Workspace mWorkspace = cameraComponentModelVD02.j;
            Intrinsics.checkNotNullExpressionValue(mWorkspace, "mWorkspace");
            C1764500vuP c1764500vuP = this.k;
            if (c1764500vuP == null) {
                c1764500vuP = new C1764500vuP(new ASRecorderWorkspaceProvider(mWorkspace));
                this.k = c1764500vuP;
            }
            if (cameraComponentModelVD02.getMusicPath() == null) {
                z = false;
            }
            c695260R8v.LIZ(c0r91, c1764500vuP, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x010e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData LJ(com.ss.android.ugc.aweme.shortvideo.CameraComponentModel r15, java.lang.String r16) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ecommerce.router.ECommerceRecordEditNextAction.LJ(com.ss.android.ugc.aweme.shortvideo.CameraComponentModel, java.lang.String):com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData");
    }
}
