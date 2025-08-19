package com.bytedance.ies.hunter.bullet;

import X.C1561920qdf;
import X.C1678790tgA;
import X.C1EH3;
import X.C2214791BfW;
import X.C2322911FpW;
import X.C2322931FpY;
import X.C599002Fd;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.lynx.api.ThreadStrategyForRendering;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.bullet.ui.common.DebugTagTextView;
import com.bytedance.ies.hunter.ability.IHunterLifecycle;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterView;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.lynx.tasm.LynxView;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public final class HunterBulletDelegate implements IHunterView {
    public HunterContainerView LIZ;
    public BulletContainerView LIZIZ;
    public IKitViewService LIZJ;
    public HunterContext LIZLLL;
    public HunterContext LJ;
    public ContextProviderFactory LJFF;
    public Bundle LJI;
    public final HunterLoadParams LJII = new HunterLoadParams();
    public final C2322931FpY LJIIIIZZ = new C2322931FpY(this);

    @Override // com.bytedance.ies.hunter.base.IHunterView
    public final HunterContext getHunterContext() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.ies.hunter.base.IHunterView
    public final void enterBackground() {
        BulletContainerView bulletContainerView = this.LIZIZ;
        if (bulletContainerView != null) {
            bulletContainerView.onEnterBackground();
        }
    }

    @Override // com.bytedance.ies.hunter.base.IHunterView
    public final void enterForeground() {
        BulletContainerView bulletContainerView = this.LIZIZ;
        if (bulletContainerView != null) {
            bulletContainerView.onEnterForeground();
        }
    }

    @Override // com.bytedance.ies.hunter.base.IHunterView
    public final boolean LIZ() {
        BulletContainerView bulletContainerView = this.LIZIZ;
        if (bulletContainerView == null || !bulletContainerView.isLoadSuccess()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ies.hunter.base.IHunterView
    public final String getContainerId() {
        BulletContainerView bulletContainerView = this.LIZIZ;
        if (bulletContainerView != null) {
            return bulletContainerView.getSessionId();
        }
        return null;
    }

    @Override // com.bytedance.ies.hunter.base.IHunterView
    public final void release() {
        this.LIZJ = null;
        BulletContainerView bulletContainerView = this.LIZIZ;
        if (bulletContainerView != null) {
            bulletContainerView.release();
        }
    }

    @Override // com.bytedance.ies.hunter.base.IHunterView
    public final LynxView getLynxView() {
        View viewRealView;
        IKitViewService iKitViewService = this.LIZJ;
        if (iKitViewService != null) {
            viewRealView = iKitViewService.realView();
        } else {
            viewRealView = null;
        }
        if (!(viewRealView instanceof LynxView)) {
            return null;
        }
        return (LynxView) viewRealView;
    }

    public final Bundle LJI() {
        C2322911FpW c2322911FpW;
        Bundle bundle;
        HunterConfig hunterConfig;
        C1678790tgA c1678790tgA;
        HunterConfig hunterConfig2;
        C1678790tgA c1678790tgA2;
        Bundle bundle2 = new Bundle();
        HunterContext hunterContext = this.LIZLLL;
        if (hunterContext != null && (hunterConfig2 = hunterContext.LIZLLL) != null && (c1678790tgA2 = hunterConfig2.LIZJ) != null && c1678790tgA2.LIZ) {
            bundle2.putBoolean("render_temp_in_main", false);
            bundle2.putBoolean("read_res_info_in_main", false);
        }
        HunterContext hunterContext2 = this.LIZLLL;
        if (hunterContext2 != null && (hunterConfig = hunterContext2.LIZLLL) != null && (c1678790tgA = hunterConfig.LIZJ) != null && c1678790tgA.LIZLLL) {
            bundle2.putInt("thread_strategy", ThreadStrategyForRendering.MULTI_THREADS.id());
        }
        HunterContext hunterContext3 = this.LIZLLL;
        if (hunterContext3 != null && (c2322911FpW = hunterContext3.LIZJ) != null && (bundle = c2322911FpW.LJI) != null) {
            bundle2.putAll(bundle);
        }
        return bundle2;
    }

    public final void LJIIIZ() {
        C2214791BfW lifecycleManager;
        HunterContainerView hunterContainerView = this.LIZ;
        if (hunterContainerView != null && (lifecycleManager = hunterContainerView.getLifecycleManager()) != null) {
            C599002Fd c599002Fd = lifecycleManager.LIZIZ;
            if (c599002Fd != null) {
                c599002Fd.LIZLLL("hunter_ability", "onHunterLoadStart");
            }
            Set<Object> set = lifecycleManager.LIZ.get(IHunterLifecycle.class);
            if (set != null) {
                for (Object obj : set) {
                    if (obj instanceof IHunterLifecycle) {
                        try {
                            ((IHunterLifecycle) obj).onHunterLoadStart(this.LJII);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.hu.bul.hun", "olost", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th, "hunter " + IHunterLifecycle.class + ' ' + obj.getClass().getName() + " dispatch fail");
                        }
                    }
                }
            }
            C599002Fd c599002Fd2 = lifecycleManager.LIZIZ;
            if (c599002Fd2 != null) {
                c599002Fd2.LJ("hunter_ability", "onHunterLoadStart");
            }
        }
    }

    @Override // com.bytedance.ies.hunter.base.IHunterView
    public final void LJ(final C1EH3 c1eh3) {
        BulletContainerView bulletContainerView = this.LIZIZ;
        if (bulletContainerView != null) {
            bulletContainerView.onEvent(new IEvent() { // from class: X.1EH4
                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final Object getParams() {
                    return c1eh3.LIZIZ;
                }

                @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                public final String getName() {
                    String str = c1eh3.LIZ;
                    if (str == null) {
                        return "";
                    }
                    return str;
                }
            });
        }
    }

    @Override // com.bytedance.ies.hunter.base.IHunterView
    public final void LIZJ(C2322911FpW injectData) {
        Intrinsics.checkNotNullParameter(injectData, "injectData");
        LynxView lynxView = getLynxView();
        if (lynxView != null) {
            lynxView.updateData(HunterBulletDelegateKt.toTemplateData(LJII(injectData)));
        }
    }

    @Override // com.bytedance.ies.hunter.base.IHunterView
    public final void LIZLLL(final String str) {
        final BulletContainerView bulletContainerView;
        if ((C1561920qdf.LIZJ || C1561920qdf.LIZLLL) && (bulletContainerView = this.LIZIZ) != null) {
            TimonTransmit.android_view_View_post(bulletContainerView, new Runnable() { // from class: X.0hi9
                @Override // java.lang.Runnable
                public final void run() {
                    TextView textView;
                    BulletContainerView this_apply = bulletContainerView;
                    String str2 = str;
                    Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
                    int childCount = this_apply.getChildCount();
                    TextView textView2 = null;
                    for (int i = 1; i < childCount; i++) {
                        View childAt = this_apply.getChildAt(i);
                        if (childAt != null) {
                            if (childAt instanceof DebugTagTextView) {
                                textView = (TextView) childAt;
                            } else {
                                textView = null;
                            }
                            textView2 = textView;
                            if (textView2 != null) {
                                break;
                            }
                        }
                    }
                    if (str2 != null) {
                        if (textView2 != null) {
                            textView2.setText(str2);
                        } else {
                            return;
                        }
                    } else if (textView2 == null) {
                        return;
                    }
                    textView2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#550000FF"));
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0060 A[Catch: Exception -> 0x0076, TryCatch #1 {Exception -> 0x0076, blocks: (B:29:0x0060, B:31:0x0064, B:32:0x0066, B:37:0x0071, B:18:0x0033, B:20:0x0037, B:22:0x003f, B:25:0x004e, B:28:0x0053), top: B:135:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bf  */
    /* JADX WARN: Type inference failed for: r0v40, types: [X.1Fpc] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper LJII(X.C2322911FpW r14) {
        /*
            Method dump skipped, instructions count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.hunter.bullet.HunterBulletDelegate.LJII(X.1FpW):com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper");
    }

    public final void LJIIIIZZ(Uri uri, Bundle bundle) {
        C2214791BfW lifecycleManager;
        String bid;
        C2322911FpW c2322911FpW;
        Map<String, ? extends Object> map;
        Map<String, ? extends Object> linkedHashMap;
        HunterConfig hunterConfig;
        C2322931FpY c2322931FpY = this.LJIIIIZZ;
        HunterContainerView hunterContainerView = this.LIZ;
        Integer numValueOf = null;
        if (hunterContainerView != null) {
            lifecycleManager = hunterContainerView.getLifecycleManager();
        } else {
            lifecycleManager = null;
        }
        c2322931FpY.a = lifecycleManager;
        BulletContextManager companion = BulletContextManager.Companion.getInstance();
        BulletContainerView bulletContainerView = this.LIZIZ;
        if (bulletContainerView == null || (bid = bulletContainerView.getBid()) == null) {
            bid = "default_bid";
        }
        BulletContext orCreateContext = companion.getOrCreateContext(bid, uri, bundle, false, null);
        HunterContext hunterContext = this.LIZLLL;
        if (hunterContext != null && (hunterConfig = hunterContext.LIZLLL) != null) {
            numValueOf = Integer.valueOf(hunterConfig.LJII);
        }
        if (numValueOf == 1) {
            orCreateContext.setPrefetchUri(uri);
        }
        HunterContext hunterContext2 = this.LIZLLL;
        if (hunterContext2 != null && (c2322911FpW = hunterContext2.LIZJ) != null && (map = c2322911FpW.LJII) != null) {
            Map<String, Object> globalProps = orCreateContext.getContainerContext().getGlobalProps();
            if (globalProps == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(globalProps)) == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            linkedHashMap.putAll(map);
            orCreateContext.getContainerContext().setGlobalProps(linkedHashMap);
        }
        BulletContainerView bulletContainerView2 = this.LIZIZ;
        if (bulletContainerView2 != null) {
            bulletContainerView2.loadUri(uri, bundle, orCreateContext, this.LJFF, this.LJIIIIZZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0064  */
    @Override // com.bytedance.ies.hunter.base.IHunterView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.bytedance.ies.hunter.base.HunterContext r5, android.widget.FrameLayout r6) {
        /*
            r4 = this;
            java.lang.String r0 = "hunterContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "container"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.bytedance.ies.bullet.ui.common.BulletContainerView r0 = r4.LIZIZ
            if (r0 != 0) goto L19
            com.bytedance.ies.bullet.ui.common.BulletContainerView r3 = new com.bytedance.ies.bullet.ui.common.BulletContainerView
            android.content.Context r2 = r5.LIZ
            r1 = 0
            r0 = 0
            r3.<init>(r2, r1, r0)
            r4.LIZIZ = r3
        L19:
            com.bytedance.ies.hunter.data.HunterConfig r2 = r5.LIZLLL
            r1 = 1
            if (r2 == 0) goto L64
            int r0 = r2.LJII
            if (r0 != r1) goto L55
            com.bytedance.ies.bullet.ui.common.BulletContainerView r1 = r4.LIZIZ
            if (r1 == 0) goto L2b
            com.bytedance.ies.bullet.core.common.Scenes r0 = com.bytedance.ies.bullet.core.common.Scenes.AbsActivity
            r1.setMCurrentScene(r0)
        L2b:
            com.bytedance.ies.bullet.service.base.impl.ServiceCenter$Companion r0 = com.bytedance.ies.bullet.service.base.impl.ServiceCenter.Companion
            com.bytedance.ies.bullet.service.base.api.IServiceCenter r2 = r0.instance()
            java.lang.String r1 = "default_bid"
            java.lang.Class<com.bytedance.ies.bullet.service.base.IViewService> r0 = com.bytedance.ies.bullet.service.base.IViewService.class
            com.bytedance.ies.bullet.service.base.api.IBulletService r1 = r2.get(r1, r0)
            com.bytedance.ies.bullet.service.base.IViewService r1 = (com.bytedance.ies.bullet.service.base.IViewService) r1
            if (r1 == 0) goto L44
            com.bytedance.ies.bullet.ui.common.BulletContainerView r0 = r4.LIZIZ
            if (r0 == 0) goto L44
            r0.setLoadingView(r1)
        L44:
            com.bytedance.ies.bullet.ui.common.BulletContainerView r0 = r4.LIZIZ
            if (r0 == 0) goto L53
            android.view.ViewParent r0 = r0.getParent()
        L4c:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto L6e
            return
        L53:
            r0 = 0
            goto L4c
        L55:
            int r1 = r2.LJII
            r0 = 2
            if (r1 != r0) goto L64
            com.bytedance.ies.bullet.ui.common.BulletContainerView r1 = r4.LIZIZ
            if (r1 == 0) goto L44
            com.bytedance.ies.bullet.core.common.Scenes r0 = com.bytedance.ies.bullet.core.common.Scenes.PopupFragment
            r1.setMCurrentScene(r0)
            goto L44
        L64:
            com.bytedance.ies.bullet.ui.common.BulletContainerView r1 = r4.LIZIZ
            if (r1 == 0) goto L44
            com.bytedance.ies.bullet.core.common.Scenes r0 = com.bytedance.ies.bullet.core.common.Scenes.Card
            r1.setMCurrentScene(r0)
            goto L44
        L6e:
            int r0 = r6.getChildCount()
            if (r0 <= 0) goto L77
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r6)
        L77:
            com.bytedance.ies.bullet.ui.common.BulletContainerView r0 = r4.LIZIZ
            if (r0 == 0) goto L7e
            com.bytedance.ies.bullet.pool.util.PoolUtilKt.removeParent(r0)
        L7e:
            com.bytedance.ies.bullet.ui.common.BulletContainerView r0 = r4.LIZIZ
            r6.addView(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.hunter.bullet.HunterBulletDelegate.LIZIZ(com.bytedance.ies.hunter.base.HunterContext, android.widget.FrameLayout):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x04ba  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x04dc  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0524  */
    @Override // com.bytedance.ies.hunter.base.IHunterView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.bytedance.ies.hunter.base.HunterContext r23, com.bytedance.ies.hunter.base.HunterContainerView r24) {
        /*
            Method dump skipped, instructions count: 1821
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.hunter.bullet.HunterBulletDelegate.LJFF(com.bytedance.ies.hunter.base.HunterContext, com.bytedance.ies.hunter.base.HunterContainerView):void");
    }
}
