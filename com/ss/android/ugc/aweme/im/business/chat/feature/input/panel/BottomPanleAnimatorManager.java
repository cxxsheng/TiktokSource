package com.ss.android.ugc.aweme.im.business.chat.feature.input.panel;

import X.C1734570v88;
import X.C1734740v8P;
import X.C1734750v8Q;
import X.C1749930vWu;
import X.C470940ISb;
import X.C558860LpB;
import X.C559630LqQ;
import X.C568800MCl;
import X.HandlerC1734460v7x;
import X.InterfaceC1216830hf4;
import X.InterfaceC1734620v8D;
import X.InterfaceC1734660v8H;
import X.InterfaceC1734670v8I;
import X.InterfaceC1734730v8O;
import Y.AUListenerS218S0100000_34;
import Y.AUListenerS7S0102000_34;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.EditText;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.abtest.ImABVoiceAndTextAppearInTimeFix;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.BottomPanleAnimatorManager;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public final class BottomPanleAnimatorManager {
    public InterfaceC1734670v8I LIZ;
    public View LIZIZ;
    public View LIZJ;
    public Pair<Integer, Integer> LJFF;
    public SessionInfo LJI;
    public InterfaceC1734660v8H LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public final FpsTracer LJIILIIL;
    public final Interpolator LJIILJJIL;
    public Animator.AnimatorListener LJIILL;
    public InterfaceC1734620v8D LJIILLIIL;
    public Boolean LJIIZILJ;
    public final HandlerC1734460v7x LJIJ;
    public final C1734570v88 LJIJI;
    public long LJIJJ;
    public long LJIJJLI;
    public boolean LIZLLL = true;
    public int LJ = -1;
    public final SparseArray<InterfaceC1734730v8O> LJII = new SparseArray<>();
    public final SparseArray<View> LJIIIIZZ = new SparseArray<>();
    public final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(349));

    public final Integer LIZLLL() {
        int size = this.LJIIIIZZ.size();
        Integer numValueOf = null;
        for (int i = 0; i < size; i++) {
            int iKeyAt = this.LJIIIIZZ.keyAt(i);
            if (this.LJIIIIZZ.get(iKeyAt).getVisibility() == 0) {
                numValueOf = Integer.valueOf(iKeyAt);
            } else {
                this.LJIIIIZZ.get(iKeyAt).setVisibility(8);
            }
        }
        return numValueOf;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0v88] */
    public BottomPanleAnimatorManager() {
        FpsTracer fpsTracer = new FpsTracer("switch_panel");
        fpsTracer.setDropFrameCallback(new FpsTracer.IDropFrameCallback() { // from class: X.0v8A
            @Override // com.bytedance.apm.trace.fps.FpsTracer.IDropFrameCallback
            public final void LIZ(JSONObject jSONObject) {
                C1737970vDc c1737970vDc = (C1737970vDc) this.LIZ.LJIIL.getValue();
                Intrinsics.checkNotNull(jSONObject);
                SessionInfo sessionInfo = this.LIZ.LJI;
                Intrinsics.checkNotNull(sessionInfo);
                C1737970vDc.LIZ(c1737970vDc, jSONObject, "switch_panel", sessionInfo, 0, false, 24);
            }
        });
        this.LJIILIIL = fpsTracer;
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.15f, 0.12f, 0.0f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        this.LJIILJJIL = interpolatorCreate;
        final Looper looperLIZ = C558860LpB.LIZ();
        TransmitHandler transmitHandler = new TransmitHandler(looperLIZ) { // from class: X.0v7x
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                InterfaceC1734660v8H interfaceC1734660v8H;
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    int i = msg.what;
                    this.r.LIZIZ(i, (Integer) msg.obj);
                    if (i == -1 && (interfaceC1734660v8H = this.r.LJIIIZ) != null) {
                        interfaceC1734660v8H.onPanelChange(-1, null);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "BottomPanleAnimatorManager_<init>");
        this.LJIJ = (HandlerC1734460v7x) transmitHandler;
        this.LJIJI = new InterfaceC1216830hf4() { // from class: X.0v88
            public int LIZ;
            public int LIZIZ;

            @Override // X.InterfaceC1216830hf4
            public final long LIZJ(boolean z) {
                BottomPanleAnimatorManager bottomPanleAnimatorManager = this.LIZJ;
                if (Intrinsics.areEqual(bottomPanleAnimatorManager.LJIIZILJ, Boolean.TRUE)) {
                    if (z) {
                        long j = bottomPanleAnimatorManager.LJIJJ;
                        if (j > 0) {
                            return j;
                        }
                        return 200L;
                    }
                    long j2 = bottomPanleAnimatorManager.LJIJJLI;
                    if (j2 > 0) {
                        return j2;
                    }
                    return 200L;
                }
                return 200L;
            }

            @Override // X.InterfaceC1216830hf4
            public final void LIZ(long j) {
                IMModuleTag iMModuleTag = IMModuleTag.SWITCH_PANEL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onKeyboardAnimationEnd ");
                sb.append(this.LIZJ.LJ());
                sb.append(" duration=");
                sb.append(j);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (this.LIZJ.LJ()) {
                    BottomPanleAnimatorManager bottomPanleAnimatorManager = this.LIZJ;
                    if (this.LIZ == 0) {
                        bottomPanleAnimatorManager.LJIJJ = j;
                        IMKevaConfig.Companion.getClass();
                        C1750190vXK.LIZ().getUidKeva().storeLong("key_board_animator_duration_down", j);
                    } else {
                        bottomPanleAnimatorManager.LJIJJLI = j;
                        IMKevaConfig.Companion.getClass();
                        C1750190vXK.LIZ().getUidKeva().storeLong("key_board_animator_duration_up", j);
                    }
                    InterfaceC1734620v8D interfaceC1734620v8D = this.LIZJ.LJIILLIIL;
                    if (interfaceC1734620v8D != null) {
                        interfaceC1734620v8D.onAnimationEnd();
                    }
                    this.LIZJ.getClass();
                }
            }

            @Override // X.InterfaceC1216830hf4
            public final void LIZLLL(int i) {
                int iLIZ;
                IMModuleTag iMModuleTag = IMModuleTag.SWITCH_PANEL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onKeyboardAnimationStart ");
                sb.append(this.LIZJ.LJ());
                sb.append(" currentPanelType=");
                sb.append(this.LIZJ.LJ);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                BottomPanleAnimatorManager bottomPanleAnimatorManager = this.LIZJ;
                if (bottomPanleAnimatorManager.LJ == -1) {
                    bottomPanleAnimatorManager.LJFF = new Pair<>(-1, -2);
                }
                if (this.LIZJ.LJ()) {
                    if (this.LIZIZ > 0) {
                        iLIZ = this.LIZJ.LIZ(-2);
                    } else {
                        iLIZ = 0;
                    }
                    this.LIZ = iLIZ;
                    View view = this.LIZJ.LIZIZ;
                    if (view != null) {
                        C1707880uR5.LJFF(view);
                    }
                    BottomPanleAnimatorManager bottomPanleAnimatorManager2 = this.LIZJ;
                    InterfaceC1734620v8D interfaceC1734620v8D = bottomPanleAnimatorManager2.LJIILLIIL;
                    if (interfaceC1734620v8D != null) {
                        Pair<Integer, Integer> pair = bottomPanleAnimatorManager2.LJFF;
                        if (pair != null) {
                            pair.getSecond().intValue();
                        }
                        interfaceC1734620v8D.onAnimationStart();
                    }
                    this.LIZJ.getClass();
                }
            }

            @Override // X.InterfaceC1216830hf4
            public final void LIZIZ(int i, int i2) {
                boolean z;
                int i3;
                InterfaceC1734670v8I interfaceC1734670v8I;
                if (this.LIZIZ < i) {
                    z = true;
                } else {
                    z = false;
                }
                this.LIZIZ = i;
                if (this.LIZJ.LJ()) {
                    if (i2 > 0 && z) {
                        i3 = i - i2;
                    } else {
                        i3 = i;
                    }
                    IMViewExtKt.LIZIZ(this.LIZJ.LIZIZ, i3);
                    if (z && (interfaceC1734670v8I = this.LIZJ.LIZ) != null) {
                        interfaceC1734670v8I.LIZIZ(i3, true);
                    }
                    IMViewExtKt.setBottomMargin(this.LIZJ.LIZJ, i3);
                    IMModuleTag iMModuleTag = IMModuleTag.SWITCH_PANEL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onKeyboardProgress keyboardHeight");
                    sb.append(i);
                    sb.append(" bottomHeight ");
                    sb.append(i3);
                    sb.append(" fromValue");
                    sb.append(this.LIZ);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    InterfaceC1734620v8D interfaceC1734620v8D = this.LIZJ.LJIILLIIL;
                    if (interfaceC1734620v8D != null) {
                        interfaceC1734620v8D.LIZ(i3, this.LIZ);
                    }
                    this.LIZJ.getClass();
                }
            }
        };
    }

    public final boolean LJ() {
        boolean z;
        Pair<Integer, Integer> pair;
        Pair<Integer, Integer> pair2;
        if (!Intrinsics.areEqual(this.LJIIZILJ, Boolean.TRUE)) {
            return false;
        }
        Pair<Integer, Integer> pair3 = this.LJFF;
        if (pair3 != null && pair3.getFirst().intValue() == -1) {
            z = true;
        } else {
            z = false;
        }
        if (z && (pair2 = this.LJFF) != null && pair2.getSecond().intValue() == -2) {
            return true;
        }
        Pair<Integer, Integer> pair4 = this.LJFF;
        if (pair4 == null || pair4.getFirst().intValue() != -2 || (pair = this.LJFF) == null || pair.getSecond().intValue() != -1) {
            return false;
        }
        return true;
    }

    public final int LIZ(int i) {
        Integer numValueOf;
        InterfaceC1734730v8O interfaceC1734730v8O = this.LJII.get(i);
        if (interfaceC1734730v8O != null && (numValueOf = Integer.valueOf(interfaceC1734730v8O.LIZ())) != null) {
            return numValueOf.intValue();
        }
        IMModuleTag iMModuleTag = IMModuleTag.SWITCH_PANEL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPanelHeight=0,panelType=");
        sb.append(i);
        IMLog2.LJIIL(iMModuleTag, StringBuilderCache.release(sb));
        return 0;
    }

    public final void LJI(int i, Integer num) {
        InterfaceC1734660v8H interfaceC1734660v8H;
        if (Intrinsics.areEqual(this.LJIIZILJ, Boolean.TRUE) && C470940ISb.LIZ()) {
            LIZIZ(i, num);
            if (i == -1 && (interfaceC1734660v8H = this.LJIIIZ) != null) {
                interfaceC1734660v8H.onPanelChange(-1, null);
                return;
            }
            return;
        }
        QmiHandler.removeCallbacksAndMessages2(this.LJIJ, null);
        Message messageObtainMessage = obtainMessage(i);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        messageObtainMessage.obj = num;
        sendMessage(messageObtainMessage);
    }

    public final void LIZIZ(int i, Integer num) {
        IMModuleTag iMModuleTag = IMModuleTag.SWITCH_PANEL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleAnimator curPanelType:");
        sb.append(this.LJ);
        sb.append("   panelType:");
        sb.append(i);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (this.LJ == i) {
            return;
        }
        if (this.LIZLLL) {
            this.LIZLLL = false;
            InterfaceC1734670v8I interfaceC1734670v8I = this.LIZ;
            if (interfaceC1734670v8I == null || interfaceC1734670v8I.LIZ()) {
                HashMap map = new HashMap();
                map.put("error_stack", Log.getStackTraceString(new Throwable()));
                C568800MCl.LJIIJ("im_handle_animator_error", map);
                return;
            }
        }
        LIZJ(i, LIZ(this.LJ), num, LIZ(i));
    }

    public final void LIZJ(int i, int i2, Integer num, int i3) {
        IMModuleTag iMModuleTag = IMModuleTag.SWITCH_PANEL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePanelSwitchAnimator panelType=");
        sb.append(i);
        sb.append(" fromValue = ");
        sb.append(i2);
        sb.append(" toValue = ");
        sb.append(i3);
        sb.append(" gonePanelType = ");
        sb.append(num);
        sb.append(" isKeyBoardNoneSwitch = ");
        sb.append(LJ());
        final View view = null;
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (LJ()) {
            this.LJIIJJI = LIZ(i);
            this.LJIIJ = i3;
            this.LJ = i;
            return;
        }
        this.LJIILIIL.start();
        List<Long> list = ImDropMonitor.LIZ;
        ImDropMonitor.LJI("200");
        int i4 = this.LJIIJJI;
        int iLIZ = LIZ(i);
        this.LJIIJJI = iLIZ;
        int i5 = this.LJIIJ;
        this.LJIIJ = i3;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i4, iLIZ);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS218S0100000_34(this, 1));
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(i5, i3);
        valueAnimatorOfInt2.addUpdateListener(new AUListenerS7S0102000_34(i5, i, this, 2));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfInt, valueAnimatorOfInt2);
        animatorSet.setInterpolator(this.LJIILJJIL);
        animatorSet.setDuration(200L);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0v89
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Animator.AnimatorListener animatorListener = this.a.LJIILL;
                if (animatorListener != null) {
                    animatorListener.onAnimationCancel(animation);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Animator.AnimatorListener animatorListener = this.a.LJIILL;
                if (animatorListener != null) {
                    animatorListener.onAnimationRepeat(animation);
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                Animator.AnimatorListener animatorListener = this.a.LJIILL;
                if (animatorListener != null) {
                    animatorListener.onAnimationEnd(animator);
                }
                this.a.LJIILIIL.stop();
                InterfaceC1734620v8D interfaceC1734620v8D = this.a.LJIILLIIL;
                if (interfaceC1734620v8D != null) {
                    interfaceC1734620v8D.onAnimationEnd();
                }
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                View view2 = this.a.LIZIZ;
                if (view2 != null) {
                    C1707880uR5.LJFF(view2);
                }
                Animator.AnimatorListener animatorListener = this.a.LJIILL;
                if (animatorListener != null) {
                    animatorListener.onAnimationStart(animator);
                }
                InterfaceC1734620v8D interfaceC1734620v8D = this.a.LJIILLIIL;
                if (interfaceC1734620v8D != null) {
                    interfaceC1734620v8D.onAnimationStart();
                }
            }
        });
        animatorSet.start();
        ArrayList arrayList = new ArrayList();
        if (num != null) {
            view = this.LJIIIIZZ.get(num.intValue());
        }
        final View view2 = this.LJIIIIZZ.get(i);
        if (view != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(100L);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0Lkj
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C1707880uR5.LIZLLL(view);
                    View view3 = view2;
                    if (view3 != null) {
                        C1707880uR5.LJFF(view3);
                    }
                }
            });
            Intrinsics.checkNotNull(objectAnimatorOfFloat);
            arrayList.add(objectAnimatorOfFloat);
        }
        if (view2 != null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat2.setDuration(100L);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.0v8B
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C1707880uR5.LJFF(view2);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    C1707880uR5.LJFF(view2);
                }
            });
            Intrinsics.checkNotNull(objectAnimatorOfFloat2);
            arrayList.add(objectAnimatorOfFloat2);
        }
        if (!arrayList.isEmpty()) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playSequentially(arrayList);
            animatorSet2.start();
        }
        this.LJ = i;
    }

    public final void LJFF(Context context, int i, EditText editText, Map<String, String> map, String str, boolean z) {
        String string;
        String string2;
        Object obj;
        IMModuleTag iMModuleTag = IMModuleTag.SWITCH_PANEL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("realSwitchPanel panelType =");
        sb.append(i);
        sb.append(" currentPanelType = ");
        sb.append(this.LJ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        IMModuleTag iMModuleTag2 = IMModuleTag.InputDrawer;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#realSwitchPanel() clear=");
        sb2.append(z);
        sb2.append(", panelType =");
        sb2.append(i);
        sb2.append(" currentPanelType = ");
        sb2.append(this.LJ);
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
        if (z) {
            this.LJFF = null;
        } else {
            this.LJFF = new Pair<>(Integer.valueOf(this.LJ), Integer.valueOf(i));
        }
        if (i != -2) {
            if (i != -1) {
                if (i != 1 && i != 2 && i != 8) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("panelType = ");
                    sb3.append(i);
                    sb3.append(" not register animator");
                    C559630LqQ.LJFF(StringBuilderCache.release(sb3), false, false, false, 14);
                    return;
                }
                View view = this.LJIIIIZZ.get(i);
                if (view != null) {
                    view.setAlpha(0.0f);
                    C1749930vWu.LIZJ((Activity) context, editText);
                    InterfaceC1734660v8H interfaceC1734660v8H = this.LJIIIZ;
                    if (interfaceC1734660v8H != null) {
                        interfaceC1734660v8H.onPanelChange(i, view);
                    }
                    LJI(i, LIZLLL());
                    return;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("panelType = ");
                sb4.append(i);
                sb4.append(" but view not add");
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb4));
                return;
            }
            InputLayoutStates.LIZ = false;
            if (map != null) {
                obj = ((HashMap) map).get("keepKeyboard");
            } else {
                obj = null;
            }
            if (!Intrinsics.areEqual(obj, ProfileManager.VERSION)) {
                C1749930vWu.LIZJ((Activity) context, editText);
            }
            InterfaceC1734660v8H interfaceC1734660v8H2 = this.LJIIIZ;
            if (interfaceC1734660v8H2 != null) {
                interfaceC1734660v8H2.onPanelChange(-1, null);
            }
            LJI(-1, LIZLLL());
            return;
        }
        if (((Boolean) ImABVoiceAndTextAppearInTimeFix.LIZ.getValue()).booleanValue()) {
            InterfaceC1734660v8H interfaceC1734660v8H3 = this.LJIIIZ;
            if (interfaceC1734660v8H3 != null) {
                interfaceC1734660v8H3.resetToTextPanel();
            }
            if (editText != null) {
                editText.requestFocus();
            }
        } else if (editText != null) {
            editText.setVisibility(0);
            editText.requestFocus();
        }
        InputLayoutStates.LIZ = true;
        if (editText != null) {
            SessionInfo sessionInfo = this.LJI;
            int i2 = this.LJ;
            C1734740v8P c1734740v8P = C1734750v8Q.LIZ;
            if (c1734740v8P.LIZLLL() && RangesKt___RangesKt.random(new IntRange(1, c1734740v8P.LJ()), Random.Default) == 1) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                linkedHashMap.put("enter_method", str);
                if (sessionInfo == null || (string = Integer.valueOf(sessionInfo.getEnterFrom()).toString()) == null) {
                    string = "";
                }
                linkedHashMap.put("enter_from", string);
                if (sessionInfo != null && (string2 = Integer.valueOf(sessionInfo.getChatType()).toString()) != null) {
                    str2 = string2;
                }
                linkedHashMap.put("chat_type", str2);
                linkedHashMap.put("before_panel", String.valueOf(i2));
                C1749930vWu.LJ(editText, 0, 0, linkedHashMap);
            } else {
                C1749930vWu.LJ(editText, 0, 0, null);
            }
        }
        InterfaceC1734660v8H interfaceC1734660v8H4 = this.LJIIIZ;
        if (interfaceC1734660v8H4 != null) {
            interfaceC1734660v8H4.onPanelChange(-2, null);
        }
        LJI(-2, LIZLLL());
    }
}
