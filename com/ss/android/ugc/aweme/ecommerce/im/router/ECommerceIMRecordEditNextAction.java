package com.ss.android.ugc.aweme.ecommerce.im.router;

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
import com.ss.android.ugc.aweme.ecommerce.im.router.ECommerceIMRecordEditNextAction;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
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
public final class ECommerceIMRecordEditNextAction implements C0R5G, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final Lazy e;
    public final C680150QfK f;
    public boolean g;
    public long h;
    public final List<InterfaceC694960R7r> i;
    public C1764500vuP j;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final Activity LIZJ() {
        return (Activity) this.f.getValue(this, k[3]);
    }

    public final InterfaceC687550QrG LIZLLL() {
        return (InterfaceC687550QrG) this.b.getValue(this, k[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ECommerceIMRecordEditNextAction.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ECommerceIMRecordEditNextAction.class, "recordControlCoreComponent", "getRecordControlCoreComponent()Lcom/bytedance/creativex/recorder/camera/api/RecordControlApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ECommerceIMRecordEditNextAction.class, "stickerCoreApiComponent", "getStickerCoreApiComponent()Lcom/bytedance/creativex/recorder/sticker/api/StickerCoreApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ECommerceIMRecordEditNextAction.class, "activity", "getActivity()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl4);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // X.C0R5G
    public final void LIZ(RecordDuetComponent.AnonymousClass8 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        ((ArrayList) this.i).add(interceptor);
    }

    public ECommerceIMRecordEditNextAction(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
        this.c = C680170QfM.LIZ(diContainer, InterfaceC692890Qzs.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC697230RGk.class);
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 276));
        this.f = C680170QfM.LIZ(diContainer, Activity.class);
        this.i = new ArrayList();
    }

    @Override // X.C0R5G
    public final void LIZIZ(C0R5P event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.g) {
            return;
        }
        boolean z = true;
        if (LIZLLL().vD0().LIZJ() >= 1000) {
            Iterator it = ((ArrayList) this.i).iterator();
            while (it.hasNext()) {
                if (((InterfaceC694960R7r) it.next()).LIZ(event)) {
                    return;
                }
            }
            this.g = true;
            LIZLLL().D40();
            this.h = System.currentTimeMillis();
            final CameraComponentModel cameraComponentModelVD0 = LIZLLL().vD0();
            LIZJ();
            String strLIZ = C1280490jJk.LIZ(cameraComponentModelVD0.j.sv().getPath(), Integer.valueOf((int) cameraComponentModelVD0.i), Integer.valueOf(cameraComponentModelVD0.d), Integer.valueOf(cameraComponentModelVD0.e), null);
            LIZLLL().oN().getClass();
            C695260R8v c695260R8v = new C695260R8v();
            c695260R8v.LIZ = cameraComponentModelVD0.j.sv().getPath();
            c695260R8v.LIZIZ = cameraComponentModelVD0.j.M4().getPath();
            c695260R8v.LJ = LIZLLL().l0().getMediaController();
            c695260R8v.LIZLLL = false;
            c695260R8v.LJI = true;
            c695260R8v.LJFF = false;
            c695260R8v.LIZJ = strLIZ;
            C0R91 c0r91 = new C0R91() { // from class: X.0R8t
                @Override // X.C0R91
                public final void LIZ(int i, String str, String str2, String str3) {
                    C695040R7z c695040R7z = new C695040R7z(str, str2, str3, i);
                    ECommerceIMRecordEditNextAction eCommerceIMRecordEditNextAction = this.LIZ;
                    CameraComponentModel cameraComponentModel = cameraComponentModelVD0;
                    ((InterfaceC692890Qzs) eCommerceIMRecordEditNextAction.c.getValue(eCommerceIMRecordEditNextAction, ECommerceIMRecordEditNextAction.k[1])).NT0().LIZ();
                    Intrinsics.checkNotNullExpressionValue(str3, "getMetadata(...)");
                    Observable observableObserveOn = Observable.create(new AOSubscribeS52S1200000_16(eCommerceIMRecordEditNextAction, cameraComponentModel, str3, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                    Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
                    Observable observableObserveOn2 = Observable.create(new AOSubscribeS365S0200000_16(c695040R7z, eCommerceIMRecordEditNextAction, 2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                    Intrinsics.checkNotNullExpressionValue(observableObserveOn2, "observeOn(...)");
                    Observable.zip(observableObserveOn2, observableObserveOn, new BiFunction() { // from class: X.06tw
                        @Override // io.reactivex.functions.BiFunction
                        public final Object apply(Object t1, Object t2) {
                            Intrinsics.checkNotNullParameter(t1, "t1");
                            Intrinsics.checkNotNullParameter(t2, "t2");
                            return new Pair(t1, t2);
                        }
                    }).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS239S0300000_16(eCommerceIMRecordEditNextAction, c695040R7z, cameraComponentModel, 37), 5));
                }
            };
            Workspace mWorkspace = cameraComponentModelVD0.j;
            Intrinsics.checkNotNullExpressionValue(mWorkspace, "mWorkspace");
            C1764500vuP c1764500vuP = this.j;
            if (c1764500vuP == null) {
                c1764500vuP = new C1764500vuP(new ASRecorderWorkspaceProvider(mWorkspace));
                this.j = c1764500vuP;
            }
            if (cameraComponentModelVD0.getMusicPath() == null) {
                z = false;
            }
            c695260R8v.LIZ(c0r91, c1764500vuP, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData LJ(com.ss.android.ugc.aweme.shortvideo.CameraComponentModel r15, java.lang.String r16) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ecommerce.im.router.ECommerceIMRecordEditNextAction.LJ(com.ss.android.ugc.aweme.shortvideo.CameraComponentModel, java.lang.String):com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData");
    }
}
