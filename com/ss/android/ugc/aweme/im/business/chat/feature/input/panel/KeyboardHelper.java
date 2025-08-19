package com.ss.android.ugc.aweme.im.business.chat.feature.input.panel;

import X.C1299040jnf;
import X.C1720620uld;
import X.C1754050vdY;
import X.C2021107p8;
import X.C518610KFk;
import X.C518620KFl;
import X.InterfaceC1216840hf5;
import X.ViewTreeObserverOnGlobalLayoutListenerC1216860hf7;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.KeyboardHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbTestBugfixKeyBoard;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public class KeyboardHelper {
    public static final Companion Companion = new Companion();
    public static int LJI = C1754050vdY.LJ().LIZ.getInt("key_imbase_keyboardheight", 0);
    public final String LIZ;
    public Context LIZIZ;
    public ViewGroup LIZJ;
    public ViewTreeObserverOnGlobalLayoutListenerC1216860hf7 LIZLLL;
    public boolean LJ;
    public PanelApi LJFF;

    public int LIZIZ() {
        return 0;
    }

    public boolean LIZJ() {
        return false;
    }

    public static final class Companion {
        public final int getKeyboardHeight() {
            return KeyboardHelper.LJI;
        }
    }

    public final void LIZLLL() {
        ViewGroup viewGroup;
        if (this.LJ) {
            this.LJ = false;
            PanelApi panelApi = this.LJFF;
            if (panelApi != null && panelApi.getPanelType() == -2 && (viewGroup = this.LIZJ) != null) {
                TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0ulc
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        KeyboardUtils.dismissKeyboard(this.a.LIZJ);
                        PanelApi panelApi2 = this.a.LJFF;
                        if (panelApi2 != null) {
                            panelApi2.switchPanel(-1, "onResume", true);
                        }
                    }
                });
            }
        }
        ViewTreeObserverOnGlobalLayoutListenerC1216860hf7 viewTreeObserverOnGlobalLayoutListenerC1216860hf7 = this.LIZLLL;
        if (viewTreeObserverOnGlobalLayoutListenerC1216860hf7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC1216860hf7.getContentView().getViewTreeObserver(), viewTreeObserverOnGlobalLayoutListenerC1216860hf7);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC1216860hf7.getContentView().getViewTreeObserver(), viewTreeObserverOnGlobalLayoutListenerC1216860hf7);
        }
    }

    public KeyboardHelper(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = conversationId;
    }

    public final void LIZ(final ViewGroup rootLayout, Window window) {
        Intrinsics.checkNotNullParameter(rootLayout, "rootLayout");
        this.LIZJ = rootLayout;
        Context context = this.LIZIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        ViewTreeObserverOnGlobalLayoutListenerC1216860hf7 viewTreeObserverOnGlobalLayoutListenerC1216860hf7 = new ViewTreeObserverOnGlobalLayoutListenerC1216860hf7(context, rootLayout, window, Boolean.FALSE);
        this.LIZLLL = viewTreeObserverOnGlobalLayoutListenerC1216860hf7;
        viewTreeObserverOnGlobalLayoutListenerC1216860hf7.r = new InterfaceC1216840hf5() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.KeyboardHelper$bindRootLayout$1
            @Override // X.InterfaceC1216840hf5
            public final void onClosed() {
                View viewLIZIZ;
                if (this.LIZ.LIZJ()) {
                    IMLog2.LJIIJ(IMModuleTag.SWITCH_PANEL, "needInterrupted true return", null);
                    return;
                }
                IMModuleTag iMModuleTag = IMModuleTag.SWITCH_PANEL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onClosed keyboardHeight=");
                KeyboardHelper.Companion companion = KeyboardHelper.Companion;
                sb.append(companion.getKeyboardHeight());
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                EventBusWrapper.post(new C1299040jnf(Integer.MIN_VALUE, this.LIZ.LIZ));
                PanelApi panelApi = this.LIZ.LJFF;
                if (panelApi != null && panelApi.interceptKeyboardListener()) {
                    return;
                }
                if (C1720620uld.LIZ(rootLayout) && (viewLIZIZ = C1720620uld.LIZIZ(rootLayout)) != null) {
                    viewLIZIZ.clearFocus();
                }
                PanelApi panelApi2 = this.LIZ.LJFF;
                if (panelApi2 != null) {
                    panelApi2.switchPanelNoneDependOnCurrentPanel();
                }
                EventBusWrapper.post(new C2021107p8());
                PlatformAbility.LIZIZ.getXrtcAwemeService().LJIILL(companion.getKeyboardHeight(), false);
            }

            @Override // X.InterfaceC1216840hf5
            public final void onOpened(int i) {
                boolean z;
                if (this.LIZ.LIZJ()) {
                    IMLog2.LJIIJ(IMModuleTag.SWITCH_PANEL, "needInterrupted true return", null);
                    return;
                }
                List<Long> list = ImDropMonitor.LIZ;
                ImDropMonitor.LJI("100");
                int iLIZIZ = this.LIZ.LIZIZ() + i;
                IMModuleTag iMModuleTag = IMModuleTag.SWITCH_PANEL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onOpened keyboardHeight=");
                sb.append(i);
                sb.append("  keyboardHeightAfterOffset=");
                sb.append(iLIZIZ);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                PanelApi panelApi = this.LIZ.LJFF;
                if (panelApi != null && panelApi.interceptKeyboardListener()) {
                    return;
                }
                boolean zLIZ = C1720620uld.LIZ(rootLayout);
                if (iLIZIZ != KeyboardHelper.Companion.getKeyboardHeight()) {
                    C1754050vdY.LJ().LIZ.storeInt("key_imbase_keyboardheight", iLIZIZ);
                    KeyboardHelper.LJI = iLIZIZ;
                    z = true;
                } else {
                    z = false;
                }
                if (zLIZ) {
                    PanelApi panelApi2 = this.LIZ.LJFF;
                    if (panelApi2 != null && panelApi2.getPanelType() == -1) {
                        C518620KFl c518620KFl = C518610KFk.LIZ;
                        if (c518620KFl != null) {
                            EventBusWrapper.post(c518620KFl);
                            C518610KFk.LIZ = null;
                        }
                    } else {
                        PanelApi panelApi3 = this.LIZ.LJFF;
                        if (panelApi3 != null) {
                            panelApi3.setOnPanelResetCompleteListener(AFLambdaS309S0000000_12.get$arr$(180));
                        }
                    }
                    PanelApi panelApi4 = this.LIZ.LJFF;
                    if (panelApi4 != null) {
                        panelApi4.switchPanel(-1, "onOpened1", false);
                        return;
                    }
                    return;
                }
                if (z && ((Boolean) AbTestBugfixKeyBoard.LIZ.getValue()).booleanValue()) {
                    PanelApi panelApi5 = this.LIZ.LJFF;
                    if (panelApi5 == null) {
                        return;
                    }
                    panelApi5.changeKeyboardHeight(iLIZIZ, -2);
                    return;
                }
                PanelApi panelApi6 = this.LIZ.LJFF;
                if (panelApi6 != null) {
                    panelApi6.switchPanel(-2, "onOpened2", false);
                }
                PlatformAbility.LIZIZ.getXrtcAwemeService().LJIILL(iLIZIZ, true);
            }
        };
    }
}
