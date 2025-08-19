package com.ss.android.ugc.aweme.hotspot.xtab.skylight.component;

import X.C1009330cGO;
import X.C1328480kZ9;
import X.C1666160tLn;
import X.C788130Up6;
import X.InterfaceC1656330t5w;
import X.InterfaceC1666170tLo;
import X.InterfaceC2202321B1f;
import X.InterfaceC861103Hy;
import android.graphics.Outline;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeService;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.ui.SkyLightTouchEventFrameLayout;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ContentStateComponent implements InterfaceC2202321B1f {
    public final WeakReference<C1009330cGO> LIZ;
    public final SkyLightTouchEventFrameLayout LIZIZ;
    public C1666160tLn LIZJ = new C1666160tLn();

    @Override // X.InterfaceC2202321B1f
    public final void LIZ(boolean z) {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onCreate() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onPause() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onResume() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onStart() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void onStop() {
    }

    @Override // X.InterfaceC2202321B1f
    public final void LIZJ() {
        SkyLightTouchEventFrameLayout skyLightTouchEventFrameLayout = this.LIZIZ;
        if (skyLightTouchEventFrameLayout != null) {
            skyLightTouchEventFrameLayout.setCallBack(AFLambdaS321S0000000_23.get$arr$(648));
        }
    }

    @Override // X.InterfaceC2202321B1f
    public final void onDestroy() {
        LJII(false);
        SkyLightTouchEventFrameLayout skyLightTouchEventFrameLayout = this.LIZIZ;
        if (skyLightTouchEventFrameLayout != null) {
            skyLightTouchEventFrameLayout.setNeedIntercept(false);
        }
    }

    public final <T extends InterfaceC861103Hy> T LJFF(Class<T> cls) {
        C1009330cGO c1009330cGO;
        Fragment fragment;
        WeakReference<C1009330cGO> weakReference = this.LIZ;
        if (weakReference != null && (c1009330cGO = weakReference.get()) != null && (fragment = c1009330cGO.getFragment()) != null) {
            return (T) C1328480kZ9.LIZ(fragment).getAbility(cls);
        }
        return null;
    }

    public final void LJII(boolean z) {
        if (z) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ContentStateComponent_troggleCleanMode");
            transmitHandler.post(new Runnable() { // from class: X.0tLm
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJI(true);
                }
            });
            return;
        }
        LJI(false);
    }

    public ContentStateComponent(WeakReference<C1009330cGO> weakReference) {
        KeyEvent.Callback callbackLLLZLZ;
        C1009330cGO c1009330cGO;
        Fragment fragment;
        C1009330cGO c1009330cGO2;
        this.LIZ = weakReference;
        if (weakReference != null && (c1009330cGO2 = weakReference.get()) != null) {
            callbackLLLZLZ = c1009330cGO2.LLLZLZ(R.id.r0k);
        } else {
            callbackLLLZLZ = null;
        }
        SkyLightTouchEventFrameLayout skyLightTouchEventFrameLayout = callbackLLLZLZ instanceof SkyLightTouchEventFrameLayout ? (SkyLightTouchEventFrameLayout) callbackLLLZLZ : null;
        this.LIZIZ = skyLightTouchEventFrameLayout;
        this.LIZJ.a = skyLightTouchEventFrameLayout;
        if (weakReference != null && (c1009330cGO = weakReference.get()) != null && (fragment = c1009330cGO.getFragment()) != null) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            C1666160tLn c1666160tLn = this.LIZJ;
            c788130Up6.getClass();
            C788130Up6.LIZ(InterfaceC1666170tLo.class, c1666160tLn, fragment);
        }
    }

    public final void LJ(boolean z) {
        C1009330cGO c1009330cGO;
        VerticalViewPager verticalViewPagerLJFF;
        WeakReference<C1009330cGO> weakReference = this.LIZ;
        if (weakReference != null && (c1009330cGO = weakReference.get()) != null) {
            c1009330cGO.getFeedContext();
            FeedViewPagerContext feedViewPagerContext = c1009330cGO.feedViewPagerContext();
            if (feedViewPagerContext != null && (verticalViewPagerLJFF = feedViewPagerContext.LJFF()) != null) {
                if (z) {
                    verticalViewPagerLJFF.setClipToOutline(true);
                    verticalViewPagerLJFF.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0461
                        @Override // android.view.ViewOutlineProvider
                        public final void getOutline(View view, Outline outline) {
                            Intrinsics.checkNotNullParameter(view, "view");
                            Intrinsics.checkNotNullParameter(outline, "outline");
                            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 12.0f));
                        }
                    });
                    InterfaceC1656330t5w interfaceC1656330t5w = (InterfaceC1656330t5w) LJFF(InterfaceC1656330t5w.class);
                    if (interfaceC1656330t5w != null) {
                        interfaceC1656330t5w.LLILIL();
                        return;
                    }
                    return;
                }
                verticalViewPagerLJFF.setClipToOutline(false);
                InterfaceC1656330t5w interfaceC1656330t5w2 = (InterfaceC1656330t5w) LJFF(InterfaceC1656330t5w.class);
                if (interfaceC1656330t5w2 == null) {
                    return;
                }
                interfaceC1656330t5w2.LLJZIJLIL();
            }
        }
    }

    public final void LJI(boolean z) {
        C1009330cGO c1009330cGO;
        Fragment fragment;
        String eventType;
        C1009330cGO c1009330cGO2;
        WeakReference<C1009330cGO> weakReference = this.LIZ;
        if (weakReference != null && (c1009330cGO = weakReference.get()) != null && (fragment = c1009330cGO.getFragment()) != null) {
            CleanModeCommand cleanModeCommand = new CleanModeCommand(true, "hotspot_channel");
            cleanModeCommand.LIZLLL();
            cleanModeCommand.LIZ();
            cleanModeCommand.LJFF = false;
            ICleanModeService iCleanModeServiceLJJIIJZLJL = CleanModeServiceImpl.LJJIIJZLJL();
            WeakReference<C1009330cGO> weakReference2 = this.LIZ;
            if (weakReference2 != null && (c1009330cGO2 = weakReference2.get()) != null) {
                eventType = c1009330cGO2.getEventType();
            } else {
                eventType = null;
            }
            if (!z) {
                cleanModeCommand = cleanModeCommand.LJ();
            }
            iCleanModeServiceLJJIIJZLJL.toggleCleanMode(fragment, eventType, cleanModeCommand);
        }
    }

    @Override // X.InterfaceC2202321B1f
    public final void LIZIZ(int i, boolean z) {
        LJII(false);
        SkyLightTouchEventFrameLayout skyLightTouchEventFrameLayout = this.LIZIZ;
        if (skyLightTouchEventFrameLayout != null) {
            skyLightTouchEventFrameLayout.setNeedIntercept(false);
        }
        LJ(false);
    }

    @Override // X.InterfaceC2202321B1f
    public final void LIZLLL(int i, boolean z) {
        LJII(true);
        SkyLightTouchEventFrameLayout skyLightTouchEventFrameLayout = this.LIZIZ;
        if (skyLightTouchEventFrameLayout != null) {
            skyLightTouchEventFrameLayout.setNeedIntercept(true);
        }
        LJ(true);
    }
}
