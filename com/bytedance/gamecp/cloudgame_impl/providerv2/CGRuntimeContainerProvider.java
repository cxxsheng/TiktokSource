package com.bytedance.gamecp.cloudgame_impl.providerv2;

import X.AbstractC197420125v;
import X.AnonymousClass1258;
import X.C0X5S;
import X.C123Y;
import X.C124V;
import X.C126T;
import X.C1681000tjj;
import X.C197347123a;
import X.C197348123b;
import X.C197402125d;
import X.C197407125i;
import X.C197411125m;
import X.C19758012Bz;
import X.C1EWE;
import X.InterfaceC197421125w;
import X.InterfaceC197466127p;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.depend.GameOrientation;
import com.bytedance.android.gamecp.base.core.service.depend.IGameCloudGameStatusListener;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveFloatViewService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.float_view.ICloudGameFloatLayout;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameFeedbackHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameFloatViewHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGamePayHelper;
import com.bytedance.gamecp.cloudgame_impl.model.LiveCloudGameState;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.CloudGameRuntimeProvider;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;

@CloudGameRuntimeProvider(isLazyInit = false, priority = -2147483647)
/* loaded from: classes35.dex */
public final class CGRuntimeContainerProvider extends C123Y implements C0X5S {
    public boolean b;
    public final String c = "CGRuntimeContainerProvider";

    public final void onTouchEvent() {
        CGRuntimeProvider cGRuntimeProvider;
        AnonymousClass1258 anonymousClass1258LJJIJL;
        CloudGameFeedbackHelper cloudGameFeedbackHelper;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null && (anonymousClass1258LJJIJL = cGRuntimeProvider.LJJIJL()) != null && (cloudGameFeedbackHelper = anonymousClass1258LJJIJL.LJIJI) != null) {
            cloudGameFeedbackHelper.onTouchEvent();
        }
    }

    @Override // X.C0X5S
    public final void LJIIL() {
        CGRuntimeProvider cGRuntimeProvider;
        AnonymousClass1258 anonymousClass1258LJJIJL;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null && (anonymousClass1258LJJIJL = cGRuntimeProvider.LJJIJL()) != null) {
            Iterator it = ((ArrayList) anonymousClass1258LJJIJL.LIZIZ).iterator();
            while (it.hasNext()) {
                ((AbstractC197420125v) it.next()).LJ();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    @Override // X.C0X5S
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            r6 = this;
            X.12Bz r1 = r6.a
            r4 = 0
            if (r1 == 0) goto L51
            java.lang.Class<com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider> r0 = com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            com.bytedance.gamecp.cloudgame_impl.providerv2.base.ICloudGameRuntimeProvider r0 = r1.LIZ(r0)
            com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider r0 = (com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider) r0
            if (r0 == 0) goto L51
            X.1258 r5 = r0.LJJIJL()
            if (r5 == 0) goto L51
            com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper r3 = r5.LJ
            if (r3 == 0) goto L3f
            com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam r0 = r5.LJJJJ
            if (r0 == 0) goto L56
            java.lang.Integer r0 = r0.LJJJLL
            if (r0 == 0) goto L56
            int r0 = r0.intValue()
            r2 = 1
            if (r0 != r2) goto L56
        L2c:
            java.lang.String r1 = "continue_back_quit"
            if (r2 == 0) goto L52
            X.1258 r0 = r3.a
            X.125w r0 = r0.LIZ
            if (r0 == 0) goto L3f
            android.content.Context r0 = r0.context()
            if (r0 == 0) goto L3f
            r3.LJIILJJIL(r0, r1)
        L3f:
            com.bytedance.gamecp.cloudgame_impl.helper.CloudGameHybridHelper r0 = r5.LJIILJJIL
            if (r0 == 0) goto L51
            X.1268 r3 = r0.d
            com.bytedance.gamecp.cloudgame_impl.hybrid.CGGameContainerLifeCycle r0 = com.bytedance.gamecp.cloudgame_impl.hybrid.CGGameContainerLifeCycle.CONTAINER_BACK_PRESSED
            int r2 = r0.getValue()
            java.lang.String r1 = "cg.onGameContainerLifeCycle"
            r0 = 0
            r3.LJFF(r1, r2, r4, r0)
        L51:
            return
        L52:
            r3.LJIJJ(r1)
            goto L3f
        L56:
            r2 = 0
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContainerProvider.LIZJ():void");
    }

    @Override // X.C0X5S
    public final void LJJJJLL() {
        AnonymousClass1258 anonymousClass1258LJJIJL;
        CloudGameFloatViewHelper cloudGameFloatViewHelper;
        C19758012Bz c19758012Bz;
        CGRuntimeContextProvider cGRuntimeContextProvider;
        C124V c124vLJJJLIIL;
        InterfaceC197466127p interfaceC197466127p;
        FragmentActivity activity;
        CGRuntimeProvider cGRuntimeProvider;
        this.b = false;
        C1EWE.LIZIZ(4, this.c, "onStop");
        C19758012Bz c19758012Bz2 = this.a;
        Boolean boolValueOf = null;
        if (c19758012Bz2 != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz2.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null) {
            anonymousClass1258LJJIJL = cGRuntimeProvider.LJJIJL();
        } else {
            anonymousClass1258LJJIJL = null;
        }
        C19758012Bz c19758012Bz3 = this.a;
        if (c19758012Bz3 != null && (interfaceC197466127p = c19758012Bz3.LIZ) != null && (activity = interfaceC197466127p.getActivity()) != null) {
            boolValueOf = Boolean.valueOf(activity.isFinishing());
        }
        if (anonymousClass1258LJJIJL != null) {
            CloudGameFloatViewHelper cloudGameFloatViewHelper2 = anonymousClass1258LJJIJL.LIZJ;
            if (cloudGameFloatViewHelper2 != null) {
                cloudGameFloatViewHelper2.LJIJJLI();
            }
            Iterator it = ((ArrayList) anonymousClass1258LJJIJL.LIZIZ).iterator();
            while (it.hasNext()) {
                ((AbstractC197420125v) it.next()).LJI(false);
            }
        }
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && (c19758012Bz = this.a) != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (c124vLJJJLIIL = cGRuntimeContextProvider.LJJJLIIL()) != null) {
            Collection<IGameCloudGameStatusListener> collectionValues = c124vLJJJLIIL.LIZIZ.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator<T> it2 = collectionValues.iterator();
            while (it2.hasNext()) {
                ((IGameCloudGameStatusListener) it2.next()).onGameHide();
            }
        }
        if (anonymousClass1258LJJIJL != null && (cloudGameFloatViewHelper = anonymousClass1258LJJIJL.LIZJ) != null) {
            ILiveFloatViewService iLiveFloatViewServiceLJIILLIIL = cloudGameFloatViewHelper.LJIILLIIL();
            if (iLiveFloatViewServiceLJIILLIIL != null && iLiveFloatViewServiceLJIILLIIL.isFloatViewShowing()) {
                cloudGameFloatViewHelper.LJJIII(false, false);
            }
            cloudGameFloatViewHelper.LJIL();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    @Override // X.C0X5S
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJZ() {
        /*
            r6 = this;
            X.12Bz r1 = r6.a
            r5 = 0
            if (r1 == 0) goto L45
            java.lang.Class<com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider> r0 = com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            com.bytedance.gamecp.cloudgame_impl.providerv2.base.ICloudGameRuntimeProvider r0 = r1.LIZ(r0)
            com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider r0 = (com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider) r0
            if (r0 == 0) goto L45
            X.1258 r2 = r0.LJJIJL()
        L17:
            X.12Bz r1 = r6.a
            if (r1 == 0) goto L2b
            java.lang.Class<com.bytedance.gamecp.cloudgame_impl.providerv2.CGCoreProvider> r0 = com.bytedance.gamecp.cloudgame_impl.providerv2.CGCoreProvider.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            com.bytedance.gamecp.cloudgame_impl.providerv2.base.ICloudGameRuntimeProvider r0 = r1.LIZ(r0)
            com.bytedance.gamecp.cloudgame_impl.providerv2.CGCoreProvider r0 = (com.bytedance.gamecp.cloudgame_impl.providerv2.CGCoreProvider) r0
            if (r0 == 0) goto L2b
            com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive r5 = r0.c
        L2b:
            if (r2 == 0) goto L79
            java.util.List<X.125v> r0 = r2.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r1 = r0.iterator()
        L35:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L47
            java.lang.Object r0 = r1.next()
            X.125v r0 = (X.AbstractC197420125v) r0
            r0.LIZJ()
            goto L35
        L45:
            r2 = r5
            goto L17
        L47:
            r4 = 1
            r3 = 0
            if (r2 == 0) goto L79
            com.bytedance.gamecp.cloudgame_impl.helper.CloudGamePlayEventHelper r0 = r2.LJFF
            if (r0 == 0) goto L5a
            boolean r0 = r0.g
            if (r0 != r4) goto L5a
            if (r5 == 0) goto L58
            r5.pausePlay()
        L58:
            if (r2 == 0) goto L79
        L5a:
            com.bytedance.gamecp.cloudgame_impl.helper.CloudGameFloatViewHelper r1 = r2.LIZJ
            if (r1 == 0) goto L65
            boolean r0 = r1.LJIIZILJ()
            r1.LJJIII(r3, r0)
        L65:
            com.bytedance.gamecp.cloudgame_impl.helper.CloudGameFeedbackHelper r2 = r2.LJIJI
            if (r2 == 0) goto L79
            java.lang.String r1 = "CloudGameFeedbackHelper"
            java.lang.String r0 = "暂停检测"
            X.C197347123a.LIZLLL(r1, r0)
            r2.e = r3
            java.util.ArrayDeque<java.lang.Float> r0 = r2.l
            r0.clear()
            r2.u = r4
        L79:
            X.124W r0 = X.AnonymousClass1255.LIZ(r6)
            if (r0 == 0) goto L84
            X.124X r0 = r0.f
            r0.LJ()
        L84:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContainerProvider.LJJJJZ():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a5  */
    @Override // X.C0X5S
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContainerProvider.LJ():void");
    }

    @Override // X.C0X5S
    public final void LJJIIZI() throws JSONException {
        AnonymousClass1258 anonymousClass1258LJJIJL;
        IXPlayApiForLive iXPlayApiForLive;
        InterfaceC197421125w interfaceC197421125w;
        C197407125i c197407125iLIZ;
        CGRuntimeProvider cGRuntimeProvider;
        CGRuntimeContextProvider cGRuntimeContextProvider;
        C124V c124vLJJJLIIL;
        Context context;
        Activity activity;
        ViewGroup viewGroup;
        CGRuntimeContextProvider cGRuntimeContextProvider2;
        C124V c124vLJJJLIIL2;
        CGCoreProvider cGCoreProvider;
        CGRuntimeProvider cGRuntimeProvider2;
        C1EWE.LIZIZ(4, this.c, "onDestroy");
        C19758012Bz c19758012Bz = this.a;
        Unit unit = null;
        if (c19758012Bz != null && (cGRuntimeProvider2 = (CGRuntimeProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null) {
            anonymousClass1258LJJIJL = cGRuntimeProvider2.LJJIJL();
        } else {
            anonymousClass1258LJJIJL = null;
        }
        C19758012Bz c19758012Bz2 = this.a;
        if (c19758012Bz2 != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz2.LIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null) {
            iXPlayApiForLive = cGCoreProvider.c;
        } else {
            iXPlayApiForLive = null;
        }
        C19758012Bz c19758012Bz3 = this.a;
        if (c19758012Bz3 != null) {
            c19758012Bz3.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class));
        }
        C19758012Bz c19758012Bz4 = this.a;
        if ((c19758012Bz4 == null || (cGRuntimeContextProvider2 = (CGRuntimeContextProvider) c19758012Bz4.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) == null || (c124vLJJJLIIL2 = cGRuntimeContextProvider2.LJJJLIIL()) == null || c124vLJJJLIIL2.LIZLLL != LiveCloudGameState.GAME_CLOSE) && anonymousClass1258LJJIJL != null && (interfaceC197421125w = anonymousClass1258LJJIJL.LIZ) != null && (c197407125iLIZ = C197348123b.LIZ(interfaceC197421125w)) != null) {
            c197407125iLIZ.LJJLIIIIJ("cloud_container_destroy");
        }
        if (iXPlayApiForLive == null || !iXPlayApiForLive.hasInit()) {
            HostProxy.getHostService().getHostAction().LLF(new C1681000tjj());
        }
        if (anonymousClass1258LJJIJL != null) {
            InterfaceC197421125w interfaceC197421125w2 = anonymousClass1258LJJIJL.LIZ;
            if (interfaceC197421125w2 != null) {
                context = interfaceC197421125w2.context();
            } else {
                context = null;
            }
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                CloudGameFloatViewHelper cloudGameFloatViewHelper = anonymousClass1258LJJIJL.LIZJ;
                cloudGameFloatViewHelper.getClass();
                ICloudGameFloatLayout iCloudGameFloatLayoutLIZIZ = C126T.LIZIZ(activity);
                if (iCloudGameFloatLayoutLIZIZ != null) {
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
                    if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof FrameLayout) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
                        iCloudGameFloatLayoutLIZIZ.LJII();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, iCloudGameFloatLayoutLIZIZ);
                    }
                }
                cloudGameFloatViewHelper.LJIL();
                cloudGameFloatViewHelper.p = null;
                cloudGameFloatViewHelper.q = null;
                cloudGameFloatViewHelper.f = null;
                cloudGameFloatViewHelper.f7536m = null;
                cloudGameFloatViewHelper.e = null;
            }
            Iterator it = ((ArrayList) anonymousClass1258LJJIJL.LIZIZ).iterator();
            while (it.hasNext()) {
                ((AbstractC197420125v) it.next()).LJFF();
            }
            ((ArrayList) anonymousClass1258LJJIJL.LIZIZ).clear();
            CloudGamePayHelper cloudGamePayHelper = anonymousClass1258LJJIJL.LJII;
            if (cloudGamePayHelper != null) {
                C197411125m c197411125m = cloudGamePayHelper.LJIIIZ;
                if (c197411125m != null) {
                    c197411125m.LIZIZ();
                }
                cloudGamePayHelper.LJIIIZ = null;
                CompositeDisposable compositeDisposable = cloudGamePayHelper.LJFF;
                if (compositeDisposable != null) {
                    compositeDisposable.dispose();
                }
                cloudGamePayHelper.LJFF = null;
            }
            anonymousClass1258LJJIJL.LIZ = null;
            anonymousClass1258LJJIJL.LJJJJI = false;
        }
        if (anonymousClass1258LJJIJL != null) {
            try {
                CloudGameFloatViewHelper cloudGameFloatViewHelper2 = anonymousClass1258LJJIJL.LIZJ;
                if (cloudGameFloatViewHelper2 != null) {
                    cloudGameFloatViewHelper2.LJIJJLI();
                    unit = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.cgr", "dis2odes", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Result.m1866constructorimpl(unit);
        C19758012Bz c19758012Bz5 = this.a;
        if (c19758012Bz5 != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz5.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (c124vLJJJLIIL = cGRuntimeContextProvider.LJJJLIIL()) != null) {
            LiveCloudGameState state = LiveCloudGameState.GAME_CLOSE;
            Intrinsics.checkNotNullParameter(state, "state");
            if (c124vLJJJLIIL.LIZLLL != state) {
                c124vLJJJLIIL.LIZJ(state);
            }
        }
        C19758012Bz c19758012Bz6 = this.a;
        if (c19758012Bz6 != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz6.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null) {
            cGRuntimeProvider.LJJJJZI();
        }
    }

    @Override // X.C0X5S
    public final void LJIILLIIL(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.C0X5S
    public final void dg(Intent intent) {
        CGRuntimeProvider cGRuntimeProvider;
        C197402125d c197402125d;
        GameOrientation gameOrientationFrom;
        Intrinsics.checkNotNullParameter(intent, "intent");
        C197347123a.LIZLLL(this.c, "onNewIntent");
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) != null && (c197402125d = (C197402125d) cGRuntimeProvider.LJIJ(C197402125d.class)) != null && (gameOrientationFrom = GameOrientation.Companion.from(Integer.valueOf(intent.getIntExtra("orientation", GameOrientation.UNKNOWN.getType())))) == c197402125d.b) {
            c197402125d.LIZIZ(gameOrientationFrom, false, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x00ff  */
    @Override // X.C0X5S
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJ(android.content.res.Configuration r15) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContainerProvider.LJJJJ(android.content.res.Configuration):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ba  */
    @Override // X.C0X5S
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(android.os.Bundle r13) {
        /*
            Method dump skipped, instructions count: 655
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContainerProvider.LJJI(android.os.Bundle):void");
    }
}
