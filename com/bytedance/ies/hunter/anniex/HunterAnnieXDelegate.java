package com.bytedance.ies.hunter.anniex;

import X.C1EH3;
import X.C2214791BfW;
import X.C2322911FpW;
import X.C2322951Fpa;
import X.C2323391FqI;
import X.C599002Fd;
import android.net.Uri;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.pool.util.PoolUtilKt;
import com.bytedance.ies.hunter.ability.IHunterLifecycle;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterView;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.lynx.tasm.LynxView;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class HunterAnnieXDelegate implements IHunterView {
    public HunterContainerView LIZ;
    public AnnieXLynxView LIZIZ;
    public HunterContext LIZJ;
    public HunterContext LIZLLL;
    public ContextProviderFactory LJ;
    public C2322951Fpa LJFF;
    public AnnieXLynxModel LJI;
    public boolean LJIIIIZZ;
    public final HunterLoadParams LJII = new HunterLoadParams();
    public final C2323391FqI LJIIIZ = new C2323391FqI(this);

    @Override // com.bytedance.ies.hunter.base.IHunterView
    public final void LIZLLL(String str) {
    }

    @Override // com.bytedance.ies.hunter.base.IHunterView
    public final boolean LIZ() {
        return this.LJIIIIZZ;
    }

    @Override // com.bytedance.ies.hunter.base.IHunterView
    public final HunterContext getHunterContext() {
        return this.LIZJ;
    }

    @Override // com.bytedance.ies.hunter.base.IHunterView
    public final LynxView getLynxView() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.ies.hunter.base.IHunterView
    public final void enterBackground() {
        AnnieXLynxView annieXLynxView = this.LIZIZ;
        if (annieXLynxView != null) {
            annieXLynxView.onEnterBackground();
        }
    }

    @Override // com.bytedance.ies.hunter.base.IHunterView
    public final void enterForeground() {
        AnnieXLynxView annieXLynxView = this.LIZIZ;
        if (annieXLynxView != null) {
            annieXLynxView.onEnterForeground();
        }
    }

    @Override // com.bytedance.ies.hunter.base.IHunterView
    public final String getContainerId() {
        AnnieXLynxModel annieXLynxModel = this.LJI;
        if (annieXLynxModel != null) {
            return annieXLynxModel.getSessionId();
        }
        return null;
    }

    @Override // com.bytedance.ies.hunter.base.IHunterView
    public final void release() {
        AnnieXLynxView annieXLynxView = this.LIZIZ;
        if (annieXLynxView != null) {
            annieXLynxView.destroy();
        }
        this.LIZIZ = null;
    }

    public final void LJII() {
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
                            CatcherTrace.reportThrowable(th, "c.b.ie.hu.ann1.hun1", "olost", "java/lang/Throwable", ProfileManager.VERSION);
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
    public final void LIZJ(C2322911FpW injectData) {
        Intrinsics.checkNotNullParameter(injectData, "injectData");
        AnnieXLynxView annieXLynxView = this.LIZIZ;
        if (annieXLynxView != null) {
            annieXLynxView.updateData(LJI(injectData));
        }
    }

    @Override // com.bytedance.ies.hunter.base.IHunterView
    public final void LJ(C1EH3 c1eh3) {
        AnnieXLynxView annieXLynxView = this.LIZIZ;
        if (annieXLynxView != null) {
            String str = c1eh3.LIZ;
            if (str == null) {
                str = "";
            }
            annieXLynxView.sendEvent(str, c1eh3.LIZIZ, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0062 A[Catch: Exception -> 0x0078, TryCatch #1 {Exception -> 0x0078, blocks: (B:29:0x0062, B:31:0x0066, B:32:0x0068, B:37:0x0073, B:18:0x0035, B:20:0x0039, B:22:0x0041, B:25:0x0050, B:28:0x0055), top: B:147:0x0035 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.lynx.tasm.TemplateData LJI(X.C2322911FpW r16) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.hunter.anniex.HunterAnnieXDelegate.LJI(X.1FpW):com.lynx.tasm.TemplateData");
    }

    @Override // com.bytedance.ies.hunter.base.IHunterView
    public final void LIZIZ(HunterContext hunterContext, FrameLayout container) {
        String str;
        boolean z;
        HunterConfig hunterConfig;
        ViewParent parent;
        Intrinsics.checkNotNullParameter(hunterContext, "hunterContext");
        Intrinsics.checkNotNullParameter(container, "container");
        AnnieX.INSTANCE.ensureLynxInitialized(hunterContext.LIZ);
        AnnieXLynxModel annieXLynxModelBuild = this.LJI;
        if (annieXLynxModelBuild == null || hunterContext.LJIILLIIL != IHunterView.LoadType.CACHE_ON_SHOW) {
            HunterDynamicData hunterDynamicData = hunterContext.LJIILIIL;
            if (hunterDynamicData == null || (str = hunterDynamicData.LJIIIZ) == null) {
                str = "default_bid";
            }
            AnnieXLynxModelBuilder annieXLynxModelBuilder = new AnnieXLynxModelBuilder(str, MapsKt__MapsKt.emptyMap(), LynxViewBuilderParams.Companion.parseUri(hunterContext.LIZIZ), false);
            Uri uri = hunterContext.LIZIZ;
            HunterContext hunterContext2 = this.LIZJ;
            if (hunterContext2 != null && (hunterConfig = hunterContext2.LIZLLL) != null) {
                z = hunterConfig.LJ;
            } else {
                z = false;
            }
            annieXLynxModelBuild = annieXLynxModelBuilder.build(uri, z, null, null, "annieXCard");
        }
        this.LJI = annieXLynxModelBuild;
        if (this.LIZIZ == null) {
            this.LIZIZ = AnnieXApiKt.createLynxView(AnnieX.INSTANCE, hunterContext.LIZ, annieXLynxModelBuild);
        }
        this.LJIIIIZZ = false;
        AnnieXLynxView annieXLynxView = this.LIZIZ;
        if (annieXLynxView != null) {
            parent = annieXLynxView.getParent();
        } else {
            parent = null;
        }
        if (Intrinsics.areEqual(parent, container)) {
            return;
        }
        if (container.getChildCount() > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(container);
        }
        AnnieXLynxView annieXLynxView2 = this.LIZIZ;
        if (annieXLynxView2 != null) {
            PoolUtilKt.removeParent(annieXLynxView2);
        }
        container.addView(this.LIZIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0369 A[LOOP:5: B:197:0x0363->B:199:0x0369, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x04d6  */
    @Override // com.bytedance.ies.hunter.base.IHunterView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.bytedance.ies.hunter.base.HunterContext r41, com.bytedance.ies.hunter.base.HunterContainerView r42) {
        /*
            Method dump skipped, instructions count: 1633
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.hunter.anniex.HunterAnnieXDelegate.LJFF(com.bytedance.ies.hunter.base.HunterContext, com.bytedance.ies.hunter.base.HunterContainerView):void");
    }
}
