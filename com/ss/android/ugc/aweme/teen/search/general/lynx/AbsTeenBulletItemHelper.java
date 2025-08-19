package com.ss.android.ugc.aweme.teen.search.general.lynx;

import X.C1310450k64;
import X.C1489330oka;
import X.InterfaceC1310170k5c;
import X.InterfaceC1310660k6P;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.event.UpdateDataEvent;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.teen.search.general.lynx.AbsTeenBulletItemHelper;
import com.ss.android.ugc.aweme.teen.search.general.lynx.TeenBulletItemContainerView;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public abstract class AbsTeenBulletItemHelper<DATA> implements InterfaceC1310170k5c {
    public final C1310450k64 a;
    public List<? extends View> b;
    public TeenBulletItemContainerView c;
    public boolean d;
    public DATA e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 950));

    public void LIZ() {
    }

    public abstract InterfaceC1310660k6P<DATA> LIZJ(Context context, C1310450k64 c1310450k64);

    public abstract Object LIZLLL(DATA data);

    public abstract String LJ();

    public abstract String LJFF();

    @Override // X.InterfaceC1310170k5c
    public void a0() {
    }

    @Override // X.InterfaceC1310170k5c
    public final List<View> getMobShowDetectViews() {
        return this.b;
    }

    public final void LJI() {
        BulletContainerView bulletContainerView;
        TeenBulletItemContainerView teenBulletItemContainerView = this.c;
        if (teenBulletItemContainerView != null && (bulletContainerView = teenBulletItemContainerView.getBulletContainerView()) != null) {
            String strLJFF = LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme://lynxview/?surl=");
            sb.append(strLJFF);
            sb.append("&dynamic=3&use_gecko_first=1");
            bulletContainerView.loadUri(C1489330oka.LIZIZ(StringBuilderCache.release(sb)), null, null, new IBulletLifeCycle.Base(this) { // from class: X.0k95
                public final /* synthetic */ AbsTeenBulletItemHelper<Object> a;

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
                public final void onBulletViewCreate() {
                    super.onBulletViewCreate();
                    C1310040k5P.LIZ(this.a.LJ(), "onBulletViewCreate");
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
                public final void onBulletViewRelease() {
                    super.onBulletViewRelease();
                    C1310040k5P.LIZ(this.a.LJ(), "onBulletViewRelease");
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
                public final void onClose() {
                    super.onClose();
                    C1310040k5P.LIZ(this.a.LJ(), "onClose");
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
                public final void onOpen() {
                    super.onOpen();
                    C1310040k5P.LIZ(this.a.LJ(), "onOpen");
                }

                {
                    this.a = this;
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onKitViewCreate(Uri uri, IKitViewService iKitViewService) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    super.onKitViewCreate(uri, iKitViewService);
                    C1310040k5P.LIZ(this.a.LJ(), "onKitViewCreate");
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    super.onLoadStart(uri, iBulletContainer);
                    C1310040k5P.LIZ(this.a.LJ(), "onLoadStart");
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onRuntimeReady(Uri uri, IKitViewService iKitViewService) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    super.onRuntimeReady(uri, iKitViewService);
                    C1310040k5P.LIZ(this.a.LJ(), "onRuntimeReady");
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onFallback(Uri uri, Throwable e) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    Intrinsics.checkNotNullParameter(e, "e");
                    super.onFallback(uri, e);
                    String strLJ = this.a.LJ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onFallback ");
                    sb2.append(e.getMessage());
                    C1310040k5P.LIZ(strLJ, StringBuilderCache.release(sb2));
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                    BulletContainerView bulletContainerView2;
                    TeenBulletItemContainerView teenBulletItemContainerView2;
                    BulletContainerView bulletContainerView3;
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    super.onLoadUriSuccess(uri, iKitViewService);
                    AbsTeenBulletItemHelper<Object> absTeenBulletItemHelper = this.a;
                    Object obj = absTeenBulletItemHelper.e;
                    if (obj != null && (teenBulletItemContainerView2 = absTeenBulletItemHelper.c) != null && (bulletContainerView3 = teenBulletItemContainerView2.getBulletContainerView()) != null) {
                        bulletContainerView3.onEvent(new UpdateDataEvent(absTeenBulletItemHelper.LIZLLL(obj)));
                    }
                    C1310040k5P.LIZ(this.a.LJ(), "onLoadUriSuccess");
                    C821360W3v.LIZJ("teen_mode_lynx_load_monitor", MapsKt__MapsKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, this.a.LJ()), TuplesKt.to("status", 0)));
                    TeenBulletItemContainerView teenBulletItemContainerView3 = this.a.c;
                    if (teenBulletItemContainerView3 != null) {
                        bulletContainerView2 = teenBulletItemContainerView3.getBulletContainerView();
                    } else {
                        bulletContainerView2 = null;
                    }
                    C1526500piX.LIZ(bulletContainerView2, iKitViewService);
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadFail(Uri uri, Throwable e) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    Intrinsics.checkNotNullParameter(e, "e");
                    super.onLoadFail(uri, e);
                    String strLJ = this.a.LJ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onLoadFail ");
                    sb2.append(e.getMessage());
                    C1310040k5P.LIZ(strLJ, StringBuilderCache.release(sb2));
                    AbsTeenBulletItemHelper<Object> absTeenBulletItemHelper = this.a;
                    absTeenBulletItemHelper.d = true;
                    TeenBulletItemContainerView teenBulletItemContainerView2 = absTeenBulletItemHelper.c;
                    if (teenBulletItemContainerView2 != null) {
                        BulletContainerView bulletContainerView2 = teenBulletItemContainerView2.getBulletContainerView();
                        if (bulletContainerView2 != null) {
                            bulletContainerView2.setVisibility(8);
                        }
                        InterfaceC1310660k6P<Object> interfaceC1310660k6P = (InterfaceC1310660k6P) absTeenBulletItemHelper.f.getValue();
                        if (interfaceC1310660k6P != null) {
                            absTeenBulletItemHelper.LJII(interfaceC1310660k6P, true, absTeenBulletItemHelper.e);
                        }
                    }
                    Pair[] pairArr = new Pair[4];
                    pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, this.a.LJ());
                    pairArr[1] = TuplesKt.to("status", 1);
                    pairArr[2] = TuplesKt.to("nativeBackup", 1);
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    pairArr[3] = TuplesKt.to("errorDesc", message);
                    C821360W3v.LIZJ("teen_mode_lynx_load_monitor", MapsKt__MapsKt.mapOf(pairArr));
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onKitViewDestroy(Uri uri, IKitViewService iKitViewService, Throwable th) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    super.onKitViewDestroy(uri, iKitViewService, th);
                    C1310040k5P.LIZ(this.a.LJ(), "onKitViewDestroy");
                }

                @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                public final void onLoadModelSuccess(Uri uri, IKitViewService iKitViewService, SchemaModelUnion schemaModelUnion) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    Intrinsics.checkNotNullParameter(schemaModelUnion, "schemaModelUnion");
                    super.onLoadModelSuccess(uri, iKitViewService, schemaModelUnion);
                    C1310040k5P.LIZ(this.a.LJ(), "onLoadParamsSuccess");
                }
            });
        }
    }

    public AbsTeenBulletItemHelper(C1310450k64 c1310450k64) {
        this.a = c1310450k64;
    }

    public final void LIZIZ(DATA data) {
        BulletContainerView bulletContainerView;
        BulletContainerView bulletContainerView2;
        this.e = data;
        if (this.d) {
            TeenBulletItemContainerView teenBulletItemContainerView = this.c;
            if (teenBulletItemContainerView != null && (bulletContainerView2 = teenBulletItemContainerView.getBulletContainerView()) != null) {
                bulletContainerView2.setVisibility(8);
            }
            InterfaceC1310660k6P<DATA> interfaceC1310660k6P = (InterfaceC1310660k6P) this.f.getValue();
            if (interfaceC1310660k6P != null) {
                LJII(interfaceC1310660k6P, true, data);
                return;
            }
            return;
        }
        TeenBulletItemContainerView teenBulletItemContainerView2 = this.c;
        if (teenBulletItemContainerView2 != null && (bulletContainerView = teenBulletItemContainerView2.getBulletContainerView()) != null) {
            bulletContainerView.setVisibility(0);
            LIZ();
            bulletContainerView.onEvent(new UpdateDataEvent(LIZLLL(data)));
        }
        InterfaceC1310660k6P<DATA> interfaceC1310660k6P2 = (InterfaceC1310660k6P) this.f.getValue();
        if (interfaceC1310660k6P2 == null) {
            return;
        }
        LJII(interfaceC1310660k6P2, false, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJII(InterfaceC1310660k6P<DATA> interfaceC1310660k6P, boolean z, DATA data) {
        View view;
        TeenBulletItemContainerView teenBulletItemContainerView;
        if ((interfaceC1310660k6P instanceof View) && (view = (View) interfaceC1310660k6P) != null) {
            if (z) {
                view.setVisibility(0);
                if (view.getParent() == null && (teenBulletItemContainerView = this.c) != null) {
                    teenBulletItemContainerView.addView(view, new FrameLayout.LayoutParams(-1, -1));
                }
                if (data != null) {
                    interfaceC1310660k6P.LJJJI(data);
                    return;
                }
                return;
            }
            view.setVisibility(8);
        }
    }
}
