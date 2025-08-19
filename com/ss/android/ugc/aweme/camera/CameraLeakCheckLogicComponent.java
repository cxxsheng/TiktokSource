package com.ss.android.ugc.aweme.camera;

import X.C1339120kqJ;
import X.C1G59;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C683830QlG;
import X.C739390Ssg;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC681950QiE;
import X.InterfaceC686340QpJ;
import X.InterfaceC687510QrC;
import X.InterfaceC689590QuY;
import Y.AConsumerS103S0100000_16;
import android.text.TextUtils;
import com.bytedance.als.LogicComponent;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class CameraLeakCheckLogicComponent extends LogicComponent<InterfaceC686340QpJ> implements InterfaceC686340QpJ, InterfaceC680210QfQ {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f8853m;
    public final ObjectContainer a;
    public final String b;
    public final C680150QfK c;
    public final C683830QlG d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final CompositeDisposable g;
    public CharSequence h;
    public CharSequence i;
    public Disposable j;
    public boolean k;
    public final String l;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        C1G59.LJIILJJIL(C1339120kqJ.LIZIZ, this.b, "onDestroy");
        this.g.clear();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        whenReady(this, InterfaceC689590QuY.class, new ALambdaS900S0100000_16(this, 222));
        whenReady(this, InterfaceC687510QrC.class, new ALambdaS900S0100000_16(this, 223));
        whenReady(this, InterfaceC681950QiE.class, new ALambdaS900S0100000_16(this, 224));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CameraLeakCheckLogicComponent.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CameraLeakCheckLogicComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/ui/component/DMTCameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(CameraLeakCheckLogicComponent.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(CameraLeakCheckLogicComponent.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        f8853m = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public CameraLeakCheckLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = "CameraLeakCheckComp";
        this.c = C680170QfM.LIZ(diContainer, ShortVideoContext.class);
        this.d = new C683830QlG(diContainer);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.g = new CompositeDisposable();
        this.l = "MvChoosePhotoActivity";
    }

    public final void s0(CharSequence charSequence, CharSequence toTag) {
        Intrinsics.checkNotNullParameter(toTag, "toTag");
        if (!TextUtils.isEmpty(this.i) && !TextUtils.equals(toTag, this.i)) {
            this.k = true;
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        String str = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bottomTabIndexChangeEvent, fromTag: ");
        sb.append((Object) charSequence);
        sb.append(", toTag: ");
        sb.append((Object) toTag);
        sb.append(",  lastCheckFromTag: ");
        sb.append((Object) this.h);
        sb.append(", lastCheckToTag: ");
        sb.append((Object) this.i);
        sb.append(", isTabChange:");
        sb.append(this.k);
        C1G59.LJIILJJIL(c1339120kqJ, str, StringBuilderCache.release(sb));
        if ((FamiliarRecordPageUtil.LJIIL(toTag) || TextUtils.equals(toTag, this.l)) && !TextUtils.equals(toTag, C739390Ssg.LIZJ(R.string.__res_0x7f11743f))) {
            CameraShootMode cameraShootMode = CameraShootMode.SHOOT_MODE_STORY;
            if (!TextUtils.equals(toTag, cameraShootMode.getUiTag()) && !TextUtils.equals(charSequence, cameraShootMode.getUiTag())) {
                this.k = false;
                this.h = charSequence;
                this.i = toTag;
                Disposable disposable = this.j;
                if (disposable != null) {
                    disposable.dispose();
                }
                Disposable disposableSubscribe = Observable.timer(ABManager.getInstance().getIntValue(true, "camera_audio_scenes_check_time", 31744, 5), TimeUnit.SECONDS).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 220), 3), new AConsumerS103S0100000_16((Function1) new ALambdaS900S0100000_16(this, 221), 3));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                this.g.add(disposableSubscribe);
                this.j = disposableSubscribe;
            }
        }
    }
}
