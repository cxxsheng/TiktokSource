package com.ss.android.ugc.aweme.im.business.chat.feature.input.panel;

import X.C0XNL;
import X.InterfaceC1734730v8O;
import Y.AObjectS513S0100000_34;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class SoftInputResizeFuncLayoutView extends FrameLayout {
    public static final /* synthetic */ int c = 0;
    public EditText a;
    public BottomPanleAnimatorManager b;

    public BottomPanleAnimatorManager getAnimatorHelper() {
        return this.b;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        super.setBackground(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        super.setBackgroundColor(i);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
    }

    public void setEditText(EditText editText) {
        this.a = editText;
    }

    public void setChatWallpaperSet(boolean z) {
        BottomPanleAnimatorManager bottomPanleAnimatorManager = this.b;
        if (bottomPanleAnimatorManager != null) {
            bottomPanleAnimatorManager.getClass();
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        PlatformAbility.LIZIZ.getPad().executeOperationInPadMode(new AObjectS513S0100000_34(this, 0));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.inp.pa.SoftInputResizeFuncLayoutView", "com_ss_android_ugc_aweme_im_business_chat_feature_input_panel_SoftInputResizeFuncLayoutView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public SoftInputResizeFuncLayoutView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.b = new BottomPanleAnimatorManager();
    }

    public final void LIZ(int i, InterfaceC1734730v8O panel) {
        BottomPanleAnimatorManager bottomPanleAnimatorManager = this.b;
        if (bottomPanleAnimatorManager != null) {
            bottomPanleAnimatorManager.getClass();
            Intrinsics.checkNotNullParameter(panel, "panel");
            bottomPanleAnimatorManager.LJII.put(i, panel);
        }
    }

    public final void LIZIZ(int i, View view) {
        BottomPanleAnimatorManager bottomPanleAnimatorManager = this.b;
        if (bottomPanleAnimatorManager != null) {
            bottomPanleAnimatorManager.getClass();
            Intrinsics.checkNotNullParameter(view, "view");
            if (i >= 0) {
                if (bottomPanleAnimatorManager.LJIIIIZZ.get(i) == null) {
                    bottomPanleAnimatorManager.LJIIIIZZ.put(i, view);
                    addView(view, new ViewGroup.LayoutParams(-1, -1));
                    view.setVisibility(8);
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("panelType must be more than 0 ");
        }
    }

    public final void LIZJ(int i, String str, boolean z) {
        BottomPanleAnimatorManager bottomPanleAnimatorManager = this.b;
        if (bottomPanleAnimatorManager != null) {
            Context context = getContext();
            EditText editText = this.a;
            IMModuleTag iMModuleTag = IMModuleTag.SWITCH_PANEL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("switchPanel panelType =");
            sb.append(i);
            sb.append(" currentPanelType = ");
            sb.append(bottomPanleAnimatorManager.LJ);
            sb.append(" enterMethod = ");
            sb.append(str);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (bottomPanleAnimatorManager.LJ == i) {
                IMModuleTag iMModuleTag2 = IMModuleTag.InputDrawer;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("#switchPanel() panelType =");
                sb2.append(i);
                sb2.append(" currentPanelType = ");
                sb2.append(bottomPanleAnimatorManager.LJ);
                sb2.append(" enterMethod = ");
                sb2.append(str);
                sb2.append(", so return");
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                return;
            }
            bottomPanleAnimatorManager.LJFF(context, i, editText, null, str, z);
        }
    }
}
