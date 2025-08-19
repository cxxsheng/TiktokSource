package com.ss.android.ugc.aweme.sticker.slideslip.config;

import X.C0RVP;
import X.C2301291Evk;
import android.view.MotionEvent;
import android.view.View;
import com.ss.android.ugc.aweme.sticker.slideslip.ApplyEffectConfig;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipBottomStatus;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public interface IActionConfig {

    /* loaded from: classes9.dex */
    public static final class DefaultImpls {
        public static void LIZIZ(Effect effect, String tab) {
            Intrinsics.checkNotNullParameter(effect, "effect");
            Intrinsics.checkNotNullParameter(tab, "tab");
        }

        public static void LIZLLL(SlipBottomStatus willStatus, String enterMethod) {
            Intrinsics.checkNotNullParameter(willStatus, "willStatus");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        }

        public static void mobApplyStepTime(IActionConfig iActionConfig, String str, Long l) {
        }

        public static void mobPropSkip(IActionConfig iActionConfig, List<? extends Effect> propList, List<String> tabNameList, List<Integer> imprPositionList) {
            Intrinsics.checkNotNullParameter(propList, "propList");
            Intrinsics.checkNotNullParameter(tabNameList, "tabNameList");
            Intrinsics.checkNotNullParameter(imprPositionList, "imprPositionList");
        }

        public static void onSlotMaskViewClick(IActionConfig iActionConfig, int i, SlipEffect slipEffect) {
            Intrinsics.checkNotNullParameter(slipEffect, "slipEffect");
        }

        public static void showBubbleView(IActionConfig iActionConfig, boolean z, View view, float f, int i, int i2) {
        }
    }

    void LJI(List<? extends Effect> list, List<String> list2, List<Integer> list3);

    void LJJ();

    void LJJI();

    void LJJIII(String str);

    void LJJJJJ(int i, SlipEffect slipEffect);

    void LJJLI();

    C2301291Evk LJJLJLI();

    void LJLIIL(String str);

    void LJLLILLLL(float f, float f2);

    boolean LLFF();

    void LLFFF(SlipBottomStatus slipBottomStatus, String str, boolean z);

    void LLILZ();

    void LLIZLLLIL(Long l, String str);

    void LLJILJILJ(String str, boolean z);

    void LLJJIII();

    boolean LLJLLIL();

    boolean LLLII(MotionEvent motionEvent);

    void LLLIILIL(int i, SlipEffect slipEffect);

    void LLLILZ(Map<String, String> map);

    void LLLILZJ();

    void LLLJL(SlipEffect slipEffect);

    void LLLLLLIL();

    void LLLLLLZ();

    void LLLLLZ();

    void LLLLZI(boolean z, View view, float f, int i, int i2);

    void LLLZ();

    boolean LLZLL(SlipEffect slipEffect, Effect effect, C0RVP c0rvp, ApplyEffectConfig applyEffectConfig);

    void a(String str, int i, Effect effect);

    void a0(Effect effect);

    void cancelEffect();

    void d(String str, boolean z);

    boolean h();

    boolean h0(Effect effect);

    void l(Effect effect);

    void n(int i, SlipEffect slipEffect);

    void onEffectDownloadFinish(Effect effect);

    void s(boolean z);

    void startMonitorFps(String str);
}
