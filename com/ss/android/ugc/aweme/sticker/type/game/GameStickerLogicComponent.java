package com.ss.android.ugc.aweme.sticker.type.game;

import X.AbstractC696080RBz;
import X.C0QQ7;
import X.C0R63;
import X.C680160QfL;
import X.C680170QfM;
import X.C680360Qff;
import X.C693860R3l;
import X.C694510R5y;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC680500Qft;
import X.InterfaceC688550Qss;
import X.InterfaceC697230RGk;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.sticker.inteceptor.GameUsageInterceptor;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS541S0200000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class GameStickerLogicComponent extends LogicComponent<InterfaceC680500Qft> implements InterfaceC680500Qft, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer a;
    public final Function0<Scene> b;
    public final Function0<GameUsageInterceptor> c;
    public final int d;
    public final GameStickerLogicComponent e;
    public final C694510R5y<AbstractC696080RBz> f;
    public final C680360Qff g;
    public final FragmentActivity h;
    public final C680160QfL i;
    public final ShortVideoContext j;
    public C693860R3l k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f12838m;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC680500Qft
    public final C694510R5y qa1() {
        return this.f;
    }

    public final InterfaceC697230RGk s0() {
        return (InterfaceC697230RGk) this.g.getValue(this, n[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        InterfaceC697230RGk interfaceC697230RGkS0;
        super.onDestroy();
        this.f12838m.clear();
        C693860R3l c693860R3l = this.k;
        if (c693860R3l != null && (interfaceC697230RGkS0 = s0()) != null) {
            interfaceC697230RGkS0.LLLLLJLJLL(c693860R3l);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GameStickerLogicComponent.class, "stickerApiComponent", "getStickerApiComponent()Lcom/bytedance/creativex/recorder/sticker/api/StickerCoreApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GameStickerLogicComponent.class, "recordLogic", "getRecordLogic()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC680500Qft
    public final boolean Xc1() {
        FrameLayout frameLayoutSJ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        InterfaceC688550Qss interfaceC688550Qss = (InterfaceC688550Qss) this.i.getValue(this, n[1]);
        if (interfaceC688550Qss != null && (frameLayoutSJ = interfaceC688550Qss.sJ()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayoutSJ, this.d)) != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        Scene sceneInvoke = this.b.invoke();
        if (sceneInvoke == null) {
            return;
        }
        C0QQ7 c0qq7 = (C0QQ7) C0R63.LIZLLL(sceneInvoke, this.h, null).get(C0QQ7.class);
        if (this.a.LIZLLL(InterfaceC697230RGk.class)) {
            whenReadyOrThrowInternal(this.a, InterfaceC697230RGk.class, new ALambdaS489S0200000_16(this, c0qq7, 300));
        }
    }

    public GameStickerLogicComponent(ObjectContainer diContainer, Function0 parentScene, GameStickerDependenciesKt$gameUsageInterceptor$1 gameUsageInterceptorCreator, GameStickerDependenciesKt$changeRecordSceneViewVisibility$1 changeRecordSceneViewVisibility) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(gameUsageInterceptorCreator, "gameUsageInterceptorCreator");
        Intrinsics.checkNotNullParameter(changeRecordSceneViewVisibility, "changeRecordSceneViewVisibility");
        this.a = diContainer;
        this.b = parentScene;
        this.c = gameUsageInterceptorCreator;
        this.d = R.id.oct;
        this.e = this;
        this.f = new C694510R5y<>();
        this.g = new C680360Qff(diContainer);
        this.h = (FragmentActivity) diContainer.LJII(null, FragmentActivity.class);
        this.i = C680170QfM.LIZIZ(diContainer, InterfaceC688550Qss.class);
        this.j = (ShortVideoContext) diContainer.LJII(null, ShortVideoContext.class);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS541S0200000_16(this, (GameStickerLogicComponent) changeRecordSceneViewVisibility, (Function1<? super Boolean, Unit>) 98));
        this.f12838m = new CompositeDisposable();
    }
}
