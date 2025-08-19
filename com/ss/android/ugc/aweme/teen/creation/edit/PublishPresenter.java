package com.ss.android.ugc.aweme.teen.creation.edit;

import X.C08VT;
import X.C1F3X;
import X.C2275201Dul;
import X.C680150QfK;
import X.C680170QfM;
import X.InterfaceC680210QfQ;
import X.InterfaceC716520Rwt;
import android.graphics.Bitmap;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.toast.CircleLoadingDialog;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.creation.base.space.OldImpl;
import com.ss.android.vesdk.VERecordData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes47.dex */
public final class PublishPresenter implements InterfaceC680210QfQ, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ KProperty<Object>[] B;
    public volatile int A;
    public final ObjectContainer a;
    public final VERecordData b;
    public final AVMusic c;
    public final Integer d;
    public final String e;
    public final C680150QfK f;
    public final Lazy g;
    public final Lazy h;
    public final int i;
    public final int j;
    public final Workspace k;
    public C2275201Dul l;

    /* renamed from: m, reason: collision with root package name */
    public String f12946m;
    public ExtractFramesModel n;
    public boolean o;
    public String p;
    public boolean q;
    public final Lazy r;
    public CircleLoadingDialog s;

    /* renamed from: t, reason: collision with root package name */
    public CircleLoadingDialog f12947t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public NetworkUtils.NetworkType x;
    public final Lazy y;
    public final Lazy z;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final FragmentActivity LIZJ() {
        return (FragmentActivity) this.f.getValue(this, B[0]);
    }

    public final C1F3X LIZLLL() {
        return (C1F3X) this.g.getValue();
    }

    public final InterfaceC716520Rwt LJ() {
        return (InterfaceC716520Rwt) this.h.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PublishPresenter.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        B = new KProperty[]{propertyReference1Impl};
    }

    public final void LIZ() {
        C2275201Dul c2275201Dul = this.l;
        if (c2275201Dul != null) {
            c2275201Dul.LIZ();
        }
        if (this.o) {
            PublishScheduler.cancelAndRemovePublish(this.p, false);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        LIZLLL().f60().LJ((C08VT) this.u.getValue());
        LIZLLL().LLZLLIL().LJ((C08VT) this.v.getValue());
        LIZLLL().W5().LJ((C08VT) this.w.getValue());
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        ThreadUtils.LIZ((Runnable) this.z.getValue());
        NetworkStateManager.getInstance().unRegisterChangeListener((NetworkStateManager.NetworkStateChangeListener) this.y.getValue());
        LIZ();
        LIZLLL().f60().LIZ((C08VT) this.u.getValue());
        LIZLLL().LLZLLIL().LIZ((C08VT) this.v.getValue());
        LIZLLL().W5().LIZ((C08VT) this.w.getValue());
    }

    public static void LJFF(String str, String str2, boolean z) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        int i = 1;
        eventMapBuilderNewBuilder.appendParam("private_type", 1);
        if (!z) {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_success", i);
        eventMapBuilderNewBuilder.appendParam("error_code", str);
        eventMapBuilderNewBuilder.appendParam("error_desc", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dev_teen_creation_publish", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.creation.edit.PublishPresenter", "com.ss.android.ugc.aweme.teen.creation.edit.PublishPresenter", "monitorPublishEvent", "(ZLjava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final void LIZIZ(Bitmap bitmap, String str, ExtractFramesModel extractFramesModel, boolean z) {
        this.f12946m = str;
        this.o = z;
        this.n = extractFramesModel;
        this.l = new C2275201Dul();
        if (z) {
            if (this.f12947t == null) {
                CircleLoadingDialog circleLoadingDialog = new CircleLoadingDialog(LIZJ(), new DuxToast.onLoadingCancelListener() { // from class: X.1FEQ
                    @Override // com.bytedance.dux.toast.DuxToast.onLoadingCancelListener
                    public final void LIZ(PopupToast popupToast) {
                        this.LIZ.LIZ();
                    }
                });
                circleLoadingDialog.LIZIZ(UiExtKt.LJIILJJIL(R.string.__res_0x7f118820));
                circleLoadingDialog.setAllowOutsideClick(false);
                this.f12947t = circleLoadingDialog;
            }
            CircleLoadingDialog circleLoadingDialog2 = this.f12947t;
            if (circleLoadingDialog2 != null) {
                circleLoadingDialog2.LIZJ(0);
            }
            CircleLoadingDialog circleLoadingDialog3 = this.f12947t;
            if (circleLoadingDialog3 != null) {
                circleLoadingDialog3.setCancelVisible(false);
            }
            CircleLoadingDialog circleLoadingDialog4 = this.f12947t;
            if (circleLoadingDialog4 != null) {
                circleLoadingDialog4.LIZLLL();
            }
        } else {
            if (this.s == null) {
                CircleLoadingDialog circleLoadingDialog5 = new CircleLoadingDialog(LIZJ(), new DuxToast.onLoadingCancelListener() { // from class: X.1FER
                    @Override // com.bytedance.dux.toast.DuxToast.onLoadingCancelListener
                    public final void LIZ(PopupToast popupToast) {
                        this.LIZ.LIZ();
                    }
                });
                circleLoadingDialog5.LIZIZ(UiExtKt.LJIILJJIL(R.string.__res_0x7f118830));
                circleLoadingDialog5.setAllowOutsideClick(false);
                this.s = circleLoadingDialog5;
            }
            CircleLoadingDialog circleLoadingDialog6 = this.s;
            if (circleLoadingDialog6 != null) {
                circleLoadingDialog6.LIZJ(0);
            }
            CircleLoadingDialog circleLoadingDialog7 = this.s;
            if (circleLoadingDialog7 != null) {
                circleLoadingDialog7.LIZLLL();
            }
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new PublishPresenter$compileActually$1(this, z, bitmap, null), 2, null);
    }

    public PublishPresenter(ObjectContainer diContainer, VERecordData vERecordData, AVMusic aVMusic, Integer num, String str) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = vERecordData;
        this.c = aVMusic;
        this.d = num;
        this.e = str;
        this.f = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.g = GamoraAlsExtKt.LIZ(this, C1F3X.class);
        this.h = GamoraAlsExtKt.LIZ(this, InterfaceC716520Rwt.class);
        this.i = UiExtKt.LJIIIIZZ(R.dimen.__res_0x7f070a8a);
        this.j = UiExtKt.LJIIIIZZ(R.dimen.__res_0x7f070a89);
        this.k = new Workspace(new OldImpl());
        this.p = "";
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 333));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 327));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 325));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 326));
        this.x = NetworkUtils.NetworkType.UNKNOWN;
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 328));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 329));
    }
}
