package com.bytedance.android.livesdk.paidlive;

import X.C914360ZnD;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowLayoutAbility;
import com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowLogAbility;
import com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowWidgetAbility;
import com.bytedance.android.livesdkapi.service.vs.IPaidInRoomFloatWindowAbilityCenter;
import java.util.Map;

/* loaded from: classes16.dex */
public final class PaidInRoomFloatWindowAbilityCenterImpl implements IPaidInRoomFloatWindowAbilityCenter {
    public static final C914360ZnD Companion = new Object() { // from class: X.0ZnD
    };
    public AbsLiveBizWindowLayoutAbility currentWindowLayoutAbility;
    public AbsLiveBizWindowLogAbility currentWindowLogAbility;
    public AbsLiveBizWindowWidgetAbility currentWindowWidgetAbility;

    @Override // com.bytedance.android.livesdkapi.service.vs.IPaidInRoomFloatWindowAbilityCenter
    public AbsLiveBizWindowLayoutAbility provideWindowLayoutAbility() {
        return new AbsLiveBizWindowLayoutAbility() { // from class: X.0ZnB
            @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.ILiveBizWindowAbility
            public final boolean enable() {
                AbsLiveBizWindowLayoutAbility absLiveBizWindowLayoutAbility = this.LIZIZ.currentWindowLayoutAbility;
                if (absLiveBizWindowLayoutAbility != null) {
                    return absLiveBizWindowLayoutAbility.enable();
                }
                return false;
            }

            @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.ILiveBizWindowAbility
            public final String getBizTag() {
                String bizTag;
                AbsLiveBizWindowLayoutAbility absLiveBizWindowLayoutAbility = this.LIZIZ.currentWindowLayoutAbility;
                if (absLiveBizWindowLayoutAbility == null || (bizTag = absLiveBizWindowLayoutAbility.getBizTag()) == null) {
                    return "paid_inroom_small_window";
                }
                return bizTag;
            }

            @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowLayoutAbility, com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.ILiveBizWindowAbility
            public final int getPriority() {
                AbsLiveBizWindowLayoutAbility absLiveBizWindowLayoutAbility = this.LIZIZ.currentWindowLayoutAbility;
                if (absLiveBizWindowLayoutAbility != null) {
                    return absLiveBizWindowLayoutAbility.getPriority();
                }
                return 11;
            }

            @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowLayoutAbility
            public final FrameLayout.LayoutParams getCloseBtnLayoutParams(FrameLayout.LayoutParams layoutParams) {
                AbsLiveBizWindowLayoutAbility absLiveBizWindowLayoutAbility = this.LIZIZ.currentWindowLayoutAbility;
                if (absLiveBizWindowLayoutAbility != null) {
                    return absLiveBizWindowLayoutAbility.getCloseBtnLayoutParams(layoutParams);
                }
                return null;
            }

            @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowLayoutAbility
            public final FrameLayout.LayoutParams getMuteBtnLayoutParams(FrameLayout.LayoutParams layoutParams) {
                AbsLiveBizWindowLayoutAbility absLiveBizWindowLayoutAbility = this.LIZIZ.currentWindowLayoutAbility;
                if (absLiveBizWindowLayoutAbility != null) {
                    return absLiveBizWindowLayoutAbility.getMuteBtnLayoutParams(layoutParams);
                }
                return null;
            }

            @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowLayoutAbility
            public final RelativeLayout.LayoutParams getBizWindowLayoutParams(int i, int i2, RelativeLayout.LayoutParams layoutParams) {
                AbsLiveBizWindowLayoutAbility absLiveBizWindowLayoutAbility = this.LIZIZ.currentWindowLayoutAbility;
                if (absLiveBizWindowLayoutAbility != null) {
                    return absLiveBizWindowLayoutAbility.getBizWindowLayoutParams(i, i2, layoutParams);
                }
                return null;
            }
        };
    }

    @Override // com.bytedance.android.livesdkapi.service.vs.IPaidInRoomFloatWindowAbilityCenter
    public AbsLiveBizWindowLogAbility provideWindowLogAbility() {
        return new AbsLiveBizWindowLogAbility() { // from class: X.0ZnC
            @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.ILiveBizWindowAbility
            public final boolean enable() {
                AbsLiveBizWindowLogAbility absLiveBizWindowLogAbility = this.LIZIZ.currentWindowLogAbility;
                if (absLiveBizWindowLogAbility != null) {
                    return absLiveBizWindowLogAbility.enable();
                }
                return false;
            }

            @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.ILiveBizWindowAbility
            public final String getBizTag() {
                String bizTag;
                AbsLiveBizWindowLogAbility absLiveBizWindowLogAbility = this.LIZIZ.currentWindowLogAbility;
                if (absLiveBizWindowLogAbility == null || (bizTag = absLiveBizWindowLogAbility.getBizTag()) == null) {
                    return "paid_inroom_small_window";
                }
                return bizTag;
            }

            @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowLogAbility, com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.ILiveBizWindowAbility
            public final int getPriority() {
                AbsLiveBizWindowLogAbility absLiveBizWindowLogAbility = this.LIZIZ.currentWindowLogAbility;
                if (absLiveBizWindowLogAbility != null) {
                    return absLiveBizWindowLogAbility.getPriority();
                }
                return 11;
            }

            @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowLogAbility
            public final Map<String, String> getBizExtra(boolean z) {
                AbsLiveBizWindowLogAbility absLiveBizWindowLogAbility = this.LIZIZ.currentWindowLogAbility;
                if (absLiveBizWindowLogAbility != null) {
                    return absLiveBizWindowLogAbility.getBizExtra(z);
                }
                return null;
            }
        };
    }

    @Override // com.bytedance.android.livesdkapi.service.vs.IPaidInRoomFloatWindowAbilityCenter
    public AbsLiveBizWindowWidgetAbility provideWindowWidgetAbility() {
        return new AbsLiveBizWindowWidgetAbility() { // from class: X.0ZnA
            @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.ILiveBizWindowAbility
            public final boolean enable() {
                AbsLiveBizWindowWidgetAbility absLiveBizWindowWidgetAbility = this.LIZIZ.currentWindowWidgetAbility;
                if (absLiveBizWindowWidgetAbility != null) {
                    return absLiveBizWindowWidgetAbility.enable();
                }
                return false;
            }

            @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.ILiveBizWindowAbility
            public final String getBizTag() {
                String bizTag;
                AbsLiveBizWindowWidgetAbility absLiveBizWindowWidgetAbility = this.LIZIZ.currentWindowWidgetAbility;
                if (absLiveBizWindowWidgetAbility == null || (bizTag = absLiveBizWindowWidgetAbility.getBizTag()) == null) {
                    return "paid_inroom_small_window";
                }
                return bizTag;
            }

            @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowWidgetAbility, com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.ILiveBizWindowAbility
            public final int getPriority() {
                AbsLiveBizWindowWidgetAbility absLiveBizWindowWidgetAbility = this.LIZIZ.currentWindowWidgetAbility;
                if (absLiveBizWindowWidgetAbility != null) {
                    return absLiveBizWindowWidgetAbility.getPriority();
                }
                return 11;
            }

            @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowWidgetAbility
            public final void onAttach() {
                AbsLiveBizWindowWidgetAbility absLiveBizWindowWidgetAbility = this.LIZIZ.currentWindowWidgetAbility;
                if (absLiveBizWindowWidgetAbility != null) {
                    absLiveBizWindowWidgetAbility.onAttach();
                }
            }

            @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowWidgetAbility
            public final void onBizInteractViewClick() {
                AbsLiveBizWindowWidgetAbility absLiveBizWindowWidgetAbility = this.LIZIZ.currentWindowWidgetAbility;
                if (absLiveBizWindowWidgetAbility != null) {
                    absLiveBizWindowWidgetAbility.onBizInteractViewClick();
                }
            }

            @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowWidgetAbility
            public final void onDetach() {
                AbsLiveBizWindowWidgetAbility absLiveBizWindowWidgetAbility = this.LIZIZ.currentWindowWidgetAbility;
                if (absLiveBizWindowWidgetAbility != null) {
                    absLiveBizWindowWidgetAbility.onDetach();
                }
            }

            @Override // com.bytedance.android.livesdkapi.service.floatwindow.platform.ablity.AbsLiveBizWindowWidgetAbility
            public final View getBizInteractView(Context context, int i, int i2) {
                AbsLiveBizWindowWidgetAbility absLiveBizWindowWidgetAbility = this.LIZIZ.currentWindowWidgetAbility;
                if (absLiveBizWindowWidgetAbility != null) {
                    return absLiveBizWindowWidgetAbility.getBizInteractView(context, i, i2);
                }
                return null;
            }
        };
    }

    @Override // com.bytedance.android.livesdkapi.service.vs.IPaidInRoomFloatWindowAbilityCenter
    public void registerWindowLayoutAbility(AbsLiveBizWindowLayoutAbility absLiveBizWindowLayoutAbility) {
        this.currentWindowLayoutAbility = absLiveBizWindowLayoutAbility;
    }

    @Override // com.bytedance.android.livesdkapi.service.vs.IPaidInRoomFloatWindowAbilityCenter
    public void registerWindowLogAbility(AbsLiveBizWindowLogAbility absLiveBizWindowLogAbility) {
        this.currentWindowLogAbility = absLiveBizWindowLogAbility;
    }

    @Override // com.bytedance.android.livesdkapi.service.vs.IPaidInRoomFloatWindowAbilityCenter
    public void registerWindowWidgetAbility(AbsLiveBizWindowWidgetAbility absLiveBizWindowWidgetAbility) {
        this.currentWindowWidgetAbility = absLiveBizWindowWidgetAbility;
    }
}
