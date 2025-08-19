package com.bytedance.ies.ugc.aweme.evil.widget;

import X.AbstractC1868520ycB;
import X.C1872180yi5;
import X.InterfaceC1868460yc5;
import X.InterfaceC1868480yc7;
import X.InterfaceC1868490yc8;
import X.InterfaceC1868500yc9;
import X.InterfaceC1868510ycA;
import X.InterfaceC1868530ycC;
import Y.ACListenerS40S0100000_2;
import android.animation.ObjectAnimator;
import android.view.KeyEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.evil.node.Content;
import com.bytedance.ies.ugc.aweme.evil.tree.Css;
import com.bytedance.ies.ugc.aweme.evil.view.DrawDecorator;
import com.bytedance.ies.ugc.aweme.evil.view.animation.AnimationParser;
import com.bytedance.ies.ugc.aweme.evil.view.css.FuncStringParser;
import com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder;
import com.bytedance.ies.ugc.aweme.evil.widget.TempoUnit;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS86S1200000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public class EvilViewWidget extends AbstractC1868520ycB {

    public enum Position {
        RELATIVE("relative"),
        ABSOLUTE("absolute");

        public final String pName;

        public final String getPName() {
            return this.pName;
        }

        Position(String str) {
            this.pName = str;
        }
    }

    @Override // X.AbstractC1868520ycB
    public void LIZLLL() {
        LJIIIZ(new String[]{"border-radius", "border-top-left-radius", "border-top-right-radius", "border-bottom-right-radius", "border-bottom-left-radius"}, new InterfaceC1868490yc8() { // from class: X.0yik
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Object obj, NodeHolder holder) {
                Number number;
                Number number2;
                Number number3;
                Number number4;
                DrawDecorator drawDecorator;
                Number number5;
                List value = (List) obj;
                Intrinsics.checkNotNullParameter(value, "value");
                Intrinsics.checkNotNullParameter(holder, "holder");
                Pair pair = (Pair) CollectionsKt___CollectionsKt.getOrNull(value, 0);
                if (pair == null || (number = (Number) pair.getFirst()) == null) {
                    number = 0;
                }
                Pair pair2 = (Pair) CollectionsKt___CollectionsKt.getOrNull(value, 1);
                if (pair2 == null || (number2 = (Number) pair2.getFirst()) == null) {
                    number2 = number;
                }
                Pair pair3 = (Pair) CollectionsKt___CollectionsKt.getOrNull(value, 2);
                if (pair3 == null || (number3 = (Number) pair3.getFirst()) == null) {
                    number3 = number;
                }
                Pair pair4 = (Pair) CollectionsKt___CollectionsKt.getOrNull(value, 3);
                if (pair4 == null || (number4 = (Number) pair4.getFirst()) == null) {
                    number4 = number;
                }
                Pair pair5 = (Pair) CollectionsKt___CollectionsKt.getOrNull(value, 4);
                if (pair5 != null && (number5 = (Number) pair5.getFirst()) != null) {
                    number = number5;
                }
                KeyEvent.Callback callbackLJIL = holder.LJIL();
                if ((callbackLJIL instanceof InterfaceC1872570yii) && (drawDecorator = ((InterfaceC1872570yii) callbackLJIL).getDrawDecorator()) != null) {
                    float fLIZJ = C1868950ycs.LIZJ(number2);
                    float fLIZJ2 = C1868950ycs.LIZJ(number3);
                    float fLIZJ3 = C1868950ycs.LIZJ(number4);
                    float fLIZJ4 = C1868950ycs.LIZJ(number);
                    float[] fArr = drawDecorator.LIZ.LIZ;
                    fArr[0] = fLIZJ;
                    fArr[1] = fLIZJ;
                    fArr[2] = fLIZJ2;
                    fArr[3] = fLIZJ2;
                    fArr[4] = fLIZJ3;
                    fArr[5] = fLIZJ3;
                    fArr[6] = fLIZJ4;
                    fArr[7] = fLIZJ4;
                    float[] fArr2 = drawDecorator.LIZIZ.LIZ;
                    fArr2[0] = fLIZJ;
                    fArr2[1] = fLIZJ;
                    fArr2[2] = fLIZJ2;
                    fArr2[3] = fLIZJ2;
                    fArr2[4] = fLIZJ3;
                    fArr2[5] = fLIZJ3;
                    fArr2[6] = fLIZJ4;
                    fArr2[7] = fLIZJ4;
                }
            }
        }, C1872180yi5.LIZ);
        LJIIIZ(new String[]{"border-color", "border-width"}, new InterfaceC1868510ycA() { // from class: X.0yij
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Object obj, NodeHolder holder) {
                String strLIZ;
                double d;
                int iLIZ;
                Object first;
                String string;
                List value = (List) obj;
                Intrinsics.checkNotNullParameter(value, "value");
                Intrinsics.checkNotNullParameter(holder, "holder");
                Pair pair = (Pair) CollectionsKt___CollectionsKt.getOrNull(value, 0);
                Object first2 = null;
                if (pair != null && (first = pair.getFirst()) != null && (string = first.toString()) != null) {
                    strLIZ = C2404901IyT.LIZ(string, null);
                } else {
                    strLIZ = null;
                }
                Pair pair2 = (Pair) CollectionsKt___CollectionsKt.getOrNull(value, 1);
                if (pair2 != null) {
                    first2 = pair2.getFirst();
                }
                TempoUnit tempoUnitLIZIZ = C1872210yi8.LIZIZ(first2, AFLambdaS395S0000000_37.get$arr$(27));
                if (tempoUnitLIZIZ != null) {
                    d = tempoUnitLIZIZ.LIZ;
                } else {
                    d = 0.0d;
                }
                View viewLJIL = holder.LJIL();
                if (viewLJIL instanceof InterfaceC1872570yii) {
                    InterfaceC1872570yii interfaceC1872570yii = (InterfaceC1872570yii) viewLJIL;
                    DrawDecorator drawDecorator = interfaceC1872570yii.getDrawDecorator();
                    if (drawDecorator != null) {
                        if (strLIZ != null) {
                            iLIZ = C470930ISa.LIZ(strLIZ);
                        } else {
                            iLIZ = ViewCompat.MEASURED_STATE_MASK;
                        }
                        drawDecorator.LIZIZ.LJ = iLIZ;
                    }
                    DrawDecorator drawDecorator2 = interfaceC1872570yii.getDrawDecorator();
                    if (drawDecorator2 != null) {
                        float fLIZJ = C1868950ycs.LIZJ(Double.valueOf(d));
                        if (fLIZJ < 0.0f) {
                            fLIZJ = C1868950ycs.LIZJ(0);
                        }
                        drawDecorator2.LIZ.LIZLLL = fLIZJ;
                        drawDecorator2.LIZIZ.LIZLLL = fLIZJ;
                    }
                    if (viewLJIL.getBackground() == null) {
                        viewLJIL.setBackgroundColor(0);
                    }
                }
            }
        }, null);
        LJIIIIZZ("border-style", new InterfaceC1868480yc7() { // from class: X.0yis
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(String str, NodeHolder holder) {
                DrawDecorator drawDecorator;
                String str2 = str;
                Intrinsics.checkNotNullParameter(holder, "holder");
                KeyEvent.Callback callbackLJIL = holder.LJIL();
                if ((callbackLJIL instanceof InterfaceC1872570yii) && str2 != null && str2.hashCode() == 109618859 && str2.equals("solid") && (drawDecorator = ((InterfaceC1872570yii) callbackLJIL).getDrawDecorator()) != null) {
                    DrawDecorator.BorderStyle borderStyle = DrawDecorator.BorderStyle.SOLID;
                    Intrinsics.checkNotNullParameter(borderStyle, "borderStyle");
                    C1872730yiy c1872730yiy = drawDecorator.LIZIZ;
                    c1872730yiy.getClass();
                    c1872730yiy.LIZJ = borderStyle;
                }
            }
        }, null);
        LJIIIIZZ("visibility", new InterfaceC1868480yc7() { // from class: X.0yie
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(String str, NodeHolder holder) {
                int i;
                Intrinsics.checkNotNullParameter(holder, "holder");
                View viewLJIL = holder.LJIL();
                if (viewLJIL != null) {
                    if (Intrinsics.areEqual(str, "hidden")) {
                        i = 4;
                    } else {
                        i = 0;
                    }
                    viewLJIL.setVisibility(i);
                }
            }
        }, null);
        LJIIIZ(new String[]{"animation-name", "animation-duration", "animation-iteration-count", "animation-timing-function", "animation-fill-mode", "animation-direction", "animation-delay", "animation-play-state", "opacity", "background-color", "background-image"}, new InterfaceC1868500yc9() { // from class: X.0yid
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Object obj, final NodeHolder holder) {
                String str;
                final double dDoubleValue;
                String str2;
                String str3;
                String str4;
                String str5;
                String str6;
                String str7;
                String str8;
                String str9;
                float fDoubleValue;
                Float fValueOf;
                String str10;
                Double dLIZ;
                String str11;
                Double dLIZ2;
                List value = (List) obj;
                Intrinsics.checkNotNullParameter(value, "value");
                Intrinsics.checkNotNullParameter(holder, "holder");
                final View viewLJIL = holder.LJIL();
                if (viewLJIL != 0) {
                    Pair pair = (Pair) CollectionsKt___CollectionsKt.getOrNull(value, 0);
                    if (pair != null) {
                        str = (String) pair.getFirst();
                    } else {
                        str = null;
                    }
                    Pair pair2 = (Pair) CollectionsKt___CollectionsKt.getOrNull(value, 1);
                    final double dDoubleValue2 = 0.0d;
                    if (pair2 != null && (str11 = (String) pair2.getFirst()) != null && (dLIZ2 = C1872210yi8.LIZ(str11)) != null) {
                        dDoubleValue = dLIZ2.doubleValue();
                    } else {
                        dDoubleValue = 0.0d;
                    }
                    Pair pair3 = (Pair) CollectionsKt___CollectionsKt.getOrNull(value, 2);
                    if (pair3 == null || (str2 = (String) pair3.getFirst()) == null) {
                        str2 = ProfileManager.VERSION;
                    }
                    Pair pair4 = (Pair) CollectionsKt___CollectionsKt.getOrNull(value, 3);
                    if (pair4 == null || (str3 = (String) pair4.getFirst()) == null) {
                        str3 = "ease";
                    }
                    Pair pair5 = (Pair) CollectionsKt___CollectionsKt.getOrNull(value, 4);
                    if (pair5 == null || (str4 = (String) pair5.getFirst()) == null) {
                        str4 = "none";
                    }
                    Pair pair6 = (Pair) CollectionsKt___CollectionsKt.getOrNull(value, 5);
                    if (pair6 == null || (str5 = (String) pair6.getFirst()) == null) {
                        str5 = LiveAudienceAvatarConfig.DEFAULT;
                    }
                    Pair pair7 = (Pair) CollectionsKt___CollectionsKt.getOrNull(value, 6);
                    if (pair7 != null && (str10 = (String) pair7.getFirst()) != null && (dLIZ = C1872210yi8.LIZ(str10)) != null) {
                        dDoubleValue2 = dLIZ.doubleValue();
                    }
                    Pair pair8 = (Pair) CollectionsKt___CollectionsKt.getOrNull(value, 7);
                    if (pair8 == null || (str6 = (String) pair8.getFirst()) == null) {
                        str6 = "running";
                    }
                    Pair pair9 = (Pair) CollectionsKt___CollectionsKt.getOrNull(value, 8);
                    if (pair9 == null || (str7 = (String) pair9.getFirst()) == null) {
                        str7 = ProfileManager.VERSION;
                    }
                    Pair pair10 = (Pair) CollectionsKt___CollectionsKt.getOrNull(value, 9);
                    if (pair10 != null) {
                        str8 = (String) pair10.getFirst();
                    } else {
                        str8 = null;
                    }
                    Pair pair11 = (Pair) CollectionsKt___CollectionsKt.getOrNull(value, 10);
                    if (pair11 != null) {
                        str9 = (String) pair11.getFirst();
                    } else {
                        str9 = null;
                    }
                    Double dLIZ3 = C0IOD.LIZ(str7);
                    if (dLIZ3 != null) {
                        fDoubleValue = (float) dLIZ3.doubleValue();
                    } else {
                        fDoubleValue = 1.0f;
                    }
                    viewLJIL.setAlpha(fDoubleValue);
                    View viewLJIL2 = holder.LJIL();
                    if (viewLJIL2 != null) {
                        fValueOf = Float.valueOf(viewLJIL2.getAlpha());
                    } else {
                        fValueOf = null;
                    }
                    viewLJIL.setTag(R.id.zs1, fValueOf);
                    this.LIZ.getClass();
                    if (viewLJIL instanceof InterfaceC1872570yii) {
                        if (str9 != null && str9.length() > 0) {
                            try {
                                C1250330iX6 c1250330iX6LIZIZ = FuncStringParser.LIZIZ(str9);
                                List<String> list = c1250330iX6LIZIZ.LIZIZ;
                                if (Intrinsics.areEqual(c1250330iX6LIZIZ.LIZ, "linear-gradient")) {
                                    C1873010yjQ c1873010yjQ = C1874560ylv.LJFF;
                                    List<String> list2 = c1250330iX6LIZIZ.LIZIZ;
                                    c1873010yjQ.getClass();
                                    ((InterfaceC1872570yii) viewLJIL).setLinearGradientDrawer(C1873010yjQ.LIZ(list2));
                                    viewLJIL.setBackgroundColor(0);
                                } else if (Intrinsics.areEqual(c1250330iX6LIZIZ.LIZ, "url")) {
                                    if (list.size() == 1) {
                                        String str12 = list.get(0);
                                        viewLJIL.setBackground(null);
                                        viewLJIL.setTag(R.id.blm, str12);
                                        C1873190yji.LIZ(str12, new ALambdaS86S1200000_4(new WeakReference(viewLJIL), str12, holder, 0));
                                    } else {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("Require arguments size ==1 :");
                                        sb.append(list);
                                        String strRelease = StringBuilderCache.release(sb);
                                        strRelease.toString();
                                        throw new IllegalArgumentException(strRelease);
                                    }
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.evi.w.EvilViewWidget", "setImageBackground", "java/lang/Exception", ProfileManager.VERSION);
                                throw new RuntimeException("Failed to parse style background-image:" + str9 + ' ', e);
                            }
                        } else if (str8 != null && str8.length() > 0) {
                            ((InterfaceC1872570yii) viewLJIL).setLinearGradientDrawer(null);
                            viewLJIL.setBackgroundColor(C470930ISa.LIZ(C2404901IyT.LIZ(str8, null)));
                        } else {
                            ((InterfaceC1872570yii) viewLJIL).setLinearGradientDrawer(null);
                            viewLJIL.setBackgroundColor(0);
                        }
                    }
                    final String str13 = str6;
                    final String str14 = str3;
                    final String str15 = str4;
                    final String str16 = str5;
                    final String str17 = str2;
                    final String str18 = str;
                    final String str19 = str7;
                    final String str20 = str8;
                    final String str21 = str9;
                    TimonTransmit.android_view_View_post(viewLJIL, new Runnable() { // from class: X.0ykr
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String str22;
                            int iLIZ;
                            Integer numValueOf;
                            float fFloatValue;
                            double dDoubleValue3;
                            Integer intOrNull;
                            List<Content> list3;
                            ObjectAnimator objectAnimator;
                            Css css;
                            Map<String, List<Content>> keyframes;
                            Float fValueOf2;
                            C1873940ykv c1873940ykv;
                            Object tag = viewLJIL.getTag(R.id.zs2);
                            if (!(tag instanceof C1873910yks)) {
                                tag = null;
                            }
                            C1873910yks c1873910yksLIZ = (C1873910yks) tag;
                            if (c1873910yksLIZ != null && (c1873940ykv = c1873910yksLIZ.LIZIZ) != null) {
                                str22 = c1873940ykv.LIZ;
                            } else {
                                str22 = null;
                            }
                            String str23 = str21;
                            if (str23 != null && !StringsKt__StringsKt.isBlank(str23)) {
                                numValueOf = null;
                            } else {
                                String str24 = str20;
                                if (str24 != null) {
                                    iLIZ = C470930ISa.LIZ(C2404901IyT.LIZ(str24, null));
                                } else {
                                    iLIZ = 0;
                                }
                                numValueOf = Integer.valueOf(iLIZ);
                            }
                            Double dLIZ4 = C0IOD.LIZ(str19);
                            if (dLIZ4 != null && (fValueOf2 = Float.valueOf((float) dLIZ4.doubleValue())) != null) {
                                fFloatValue = fValueOf2.floatValue();
                            } else {
                                fFloatValue = 1.0f;
                            }
                            Object tag2 = viewLJIL.getTag(R.id.zs4);
                            if (!(tag2 instanceof Number)) {
                                tag2 = null;
                            }
                            Number number = (Number) tag2;
                            double dDoubleValue4 = 0.0d;
                            if (number != null) {
                                dDoubleValue3 = number.doubleValue();
                            } else {
                                dDoubleValue3 = 0.0d;
                            }
                            Object tag3 = viewLJIL.getTag(R.id.zs5);
                            if (!(tag3 instanceof Number)) {
                                tag3 = null;
                            }
                            Number number2 = (Number) tag3;
                            if (number2 != null) {
                                dDoubleValue4 = number2.doubleValue();
                            }
                            if (str18 != null && (!Intrinsics.areEqual(str22, r0))) {
                                C1873940ykv c1873940ykv2 = new C1873940ykv(str18, dDoubleValue, str17, str14, str15, str16, dDoubleValue2, str13);
                                AnimationParser animationParser = new AnimationParser();
                                C1868280ybn c1868280ybn = holder.LJFF().LJ;
                                if (c1868280ybn != null && (css = c1868280ybn.getCss()) != null && (keyframes = css.getKeyframes()) != null) {
                                    list3 = keyframes.get(c1873940ykv2.LIZ);
                                } else {
                                    list3 = null;
                                }
                                if (c1873910yksLIZ != null && (objectAnimator = c1873910yksLIZ.LIZ) != null) {
                                    objectAnimator.cancel();
                                }
                                float f = (float) dDoubleValue3;
                                float f2 = (float) dDoubleValue4;
                                c1873910yksLIZ = animationParser.LIZ(c1873940ykv2, new WeakReference<>(viewLJIL), list3, numValueOf, fFloatValue, f, f2);
                                if (c1873910yksLIZ == null) {
                                    C2134508Hs.LIZ(viewLJIL, f, f2, fFloatValue, numValueOf);
                                }
                                viewLJIL.setTag(R.id.zs2, c1873910yksLIZ);
                            } else if (str18 == null) {
                                C2134508Hs.LIZ(viewLJIL, (float) dDoubleValue3, (float) dDoubleValue4, fFloatValue, numValueOf);
                            }
                            if (c1873910yksLIZ != null) {
                                if (c1873910yksLIZ.LIZJ && !c1873910yksLIZ.LIZ.isStarted()) {
                                    return;
                                }
                                ObjectAnimator objectAnimator2 = c1873910yksLIZ.LIZ;
                                if (objectAnimator2 != null && objectAnimator2.isRunning() && Intrinsics.areEqual(str13, "paused")) {
                                    c1873910yksLIZ.LIZ.pause();
                                    return;
                                }
                            }
                            if (!Intrinsics.areEqual(str13, "running") || c1873910yksLIZ == null) {
                                return;
                            }
                            ObjectAnimator objectAnimator3 = c1873910yksLIZ.LIZ;
                            if (objectAnimator3 != null && objectAnimator3.isPaused()) {
                                c1873910yksLIZ.LIZ.resume();
                            }
                            ObjectAnimator objectAnimator4 = c1873910yksLIZ.LIZ;
                            if (objectAnimator4 == null || objectAnimator4.isStarted()) {
                                return;
                            }
                            String str25 = c1873910yksLIZ.LIZIZ.LIZJ;
                            if (str25 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str25)) != null && intOrNull.intValue() == 0) {
                                return;
                            }
                            c1873910yksLIZ.LIZ.start();
                            c1873910yksLIZ.LIZJ = true;
                        }
                    });
                }
            }
        }, null);
        AbstractC1868520ycB.LJI(this, "countdown-display", new InterfaceC1868480yc7() { // from class: X.0yh7
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(String str, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                holder.LIZLLL.put("countdown-display", str);
            }
        });
        AbstractC1868520ycB.LJI(this, "slot", new InterfaceC1868480yc7() { // from class: X.0yih
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(String str, NodeHolder holder) {
                String str2 = str;
                Intrinsics.checkNotNullParameter(holder, "holder");
                KeyEvent.Callback callbackLJIL = holder.LJIL();
                if (callbackLJIL instanceof InterfaceC1872570yii) {
                    ((InterfaceC1872570yii) callbackLJIL).setSlot(str2);
                }
            }
        });
        AbstractC1868520ycB.LJI(this, "clips-to-bounds", new InterfaceC1868460yc5() { // from class: X.0yig
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Boolean bool, NodeHolder holder) {
                boolean zBooleanValue;
                Boolean bool2 = bool;
                Intrinsics.checkNotNullParameter(holder, "holder");
                KeyEvent.Callback callbackLJIL = holder.LJIL();
                if (!(callbackLJIL instanceof InterfaceC1872570yii)) {
                    callbackLJIL = null;
                }
                InterfaceC1872570yii interfaceC1872570yii = (InterfaceC1872570yii) callbackLJIL;
                if (interfaceC1872570yii != null) {
                    if (bool2 != null) {
                        zBooleanValue = bool2.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    interfaceC1872570yii.setClipsToBounds(zBooleanValue);
                }
            }
        });
        AbstractC1868520ycB.LJI(this, "clipsToBounds", new InterfaceC1868460yc5() { // from class: X.0yim
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(Boolean bool, NodeHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
            }
        });
        LJFF(new String[]{"accessibility-enable", "accessibility-label", "accessibility-traits"}, new InterfaceC1868500yc9() { // from class: X.0yiw
            /* JADX WARN: Removed duplicated region for block: B:39:0x00a5  */
            /* JADX WARN: Removed duplicated region for block: B:48:0x00cc  */
            @Override // X.InterfaceC1870790yfq
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(java.lang.Object r9, com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder r10) {
                /*
                    r8 = this;
                    java.util.List r9 = (java.util.List) r9
                    java.lang.String r0 = "value"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    java.lang.String r0 = "holder"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                    android.view.View r1 = r10.LJIL()
                    if (r1 == 0) goto L82
                    r3 = 0
                    java.lang.Object r2 = kotlin.collections.CollectionsKt.getOrNull(r9, r3)
                    kotlin.Pair r2 = (kotlin.Pair) r2
                    r6 = 0
                    if (r2 == 0) goto Lcc
                    java.lang.Object r0 = r2.getSecond()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 == 0) goto Lb2
                    boolean r0 = r1 instanceof android.widget.TextView
                    if (r0 == 0) goto Laa
                    java.lang.Boolean r4 = java.lang.Boolean.TRUE
                L2e:
                    r5 = 1
                    java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r9, r5)
                    kotlin.Pair r0 = (kotlin.Pair) r0
                    if (r0 == 0) goto La8
                    java.lang.Object r3 = r0.getFirst()
                    java.lang.String r3 = (java.lang.String) r3
                L3d:
                    r2 = 2
                    java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r9, r2)
                    kotlin.Pair r0 = (kotlin.Pair) r0
                    if (r0 == 0) goto L6f
                    java.lang.Object r7 = r0.getFirst()
                    java.lang.String r7 = (java.lang.String) r7
                    if (r7 == 0) goto L6f
                    int r6 = r7.hashCode()
                    r0 = -1377687758(0xffffffffade22732, float:-2.5710632E-11)
                    if (r6 == r0) goto L96
                    r0 = 3556653(0x36452d, float:4.983932E-39)
                    if (r6 == r0) goto L87
                    r0 = 100313435(0x5faa95b, float:2.3572098E-35)
                    if (r6 != r0) goto La5
                    java.lang.String r0 = "image"
                    boolean r0 = r7.equals(r0)
                    if (r0 == 0) goto La5
                    java.lang.Class<android.widget.ImageView> r0 = android.widget.ImageView.class
                    java.lang.String r6 = r0.getName()
                L6f:
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
                    if (r0 == 0) goto L83
                    r1.setImportantForAccessibility(r5)
                L7a:
                    X.0nhj r0 = new X.0nhj
                    r0.<init>()
                    androidx.core.view.ViewCompat.setAccessibilityDelegate(r1, r0)
                L82:
                    return
                L83:
                    r1.setImportantForAccessibility(r2)
                    goto L7a
                L87:
                    java.lang.String r0 = "text"
                    boolean r0 = r7.equals(r0)
                    if (r0 == 0) goto La5
                    java.lang.Class<android.widget.TextView> r0 = android.widget.TextView.class
                    java.lang.String r6 = r0.getName()
                    goto L6f
                L96:
                    java.lang.String r0 = "button"
                    boolean r0 = r7.equals(r0)
                    if (r0 == 0) goto La5
                    java.lang.Class<android.widget.Button> r0 = android.widget.Button.class
                    java.lang.String r6 = r0.getName()
                    goto L6f
                La5:
                    java.lang.String r6 = ""
                    goto L6f
                La8:
                    r3 = r6
                    goto L3d
                Laa:
                    boolean r0 = r1 instanceof android.widget.ImageView
                    if (r0 == 0) goto Lcc
                    java.lang.Boolean r4 = java.lang.Boolean.TRUE
                    goto L2e
                Lb2:
                    java.lang.Object r0 = r2.getSecond()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 != 0) goto Lc6
                    java.lang.Object r0 = r2.getFirst()
                    boolean r3 = X.C520301te.LIZIZ(r0)
                Lc6:
                    java.lang.Boolean r4 = java.lang.Boolean.valueOf(r3)
                    goto L2e
                Lcc:
                    r4 = r6
                    goto L2e
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1872710yiw.LIZ(java.lang.Object, com.bytedance.ies.ugc.aweme.evil.view.holder.NodeHolder):void");
            }
        }, null);
        AbstractC1868520ycB.LJI(this, "id", new InterfaceC1868480yc7() { // from class: X.0yfv
            @Override // X.InterfaceC1870790yfq
            public final void LIZ(String str, NodeHolder holder) {
                String str2 = str;
                Intrinsics.checkNotNullParameter(holder, "holder");
                if (str2 == null) {
                    str2 = "";
                }
                holder.LIZ = str2;
            }
        });
        LJII("onClick", new InterfaceC1868530ycC() { // from class: X.0yiq
            @Override // X.InterfaceC1868530ycC
            public final void LIZ(NodeHolder holder, Function0<Unit> action) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(action, "action");
                View viewLJIL = holder.LJIL();
                if (viewLJIL != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJIL, new ACListenerS40S0100000_2(action, 1107));
                }
            }
        });
        LJII("onLongClick", new InterfaceC1868530ycC() { // from class: X.0yir
            @Override // X.InterfaceC1868530ycC
            public final void LIZ(NodeHolder holder, final Function0<Unit> action) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(action, "action");
                View viewLJIL = holder.LJIL();
                if (viewLJIL != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(viewLJIL, new View.OnLongClickListener() { // from class: X.0513
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                return LIZ(this, view);
                            }
                            OperateMonitor.onLongClick(view, AnonymousClass0513.class.getName());
                            return LIZ(this, view);
                        }

                        public static boolean LIZ(AnonymousClass0513 anonymousClass0513, View view) {
                            String simpleName;
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",3,");
                                    sb.append(anonymousClass0513.toString());
                                    sb.append(',');
                                    if (view == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.evi.w.EvilViewWidget$initWidget$13$1", "com_bytedance_ies_ugc_aweme_evil_widget_EvilViewWidget$initWidget$13$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            action.invoke();
                            if (Boolean.TRUE != null) {
                                return true;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    });
                }
            }
        });
        LJII("onBind", new InterfaceC1868530ycC() { // from class: X.0yiN
            @Override // X.InterfaceC1868530ycC
            public final void LIZ(NodeHolder nodeHolder, Function0<Unit> action) {
                Intrinsics.checkNotNullParameter(nodeHolder, "<anonymous parameter 0>");
                Intrinsics.checkNotNullParameter(action, "action");
                action.invoke();
            }
        });
        LJII("onLoad", new InterfaceC1868530ycC() { // from class: com.bytedance.ies.ugc.aweme.evil.widget.EvilViewWidget$initWidget$15
            @Override // X.InterfaceC1868530ycC
            public final void LIZ(NodeHolder holder, Function0<Unit> action) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(action, "action");
                holder.LJIJJ("onLoad", new ALambdaS868S0100000_37(action, (Function0<Unit>) 141));
            }
        });
        LJII("onShow", new InterfaceC1868530ycC() { // from class: com.bytedance.ies.ugc.aweme.evil.widget.EvilViewWidget$initWidget$16
            @Override // X.InterfaceC1868530ycC
            public final void LIZ(NodeHolder holder, Function0<Unit> action) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(action, "action");
                holder.LJIJJ("onShow", new ALambdaS868S0100000_37(action, (Function0<Unit>) 142));
            }
        });
        LJII("onCompleteShow", new InterfaceC1868530ycC() { // from class: com.bytedance.ies.ugc.aweme.evil.widget.EvilViewWidget$initWidget$17
            @Override // X.InterfaceC1868530ycC
            public final void LIZ(NodeHolder holder, Function0<Unit> action) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(action, "action");
                holder.LJIJJ("onCompleteShow", new ALambdaS868S0100000_37(action, (Function0<Unit>) 143));
            }
        });
        LJII("onHide", new InterfaceC1868530ycC() { // from class: com.bytedance.ies.ugc.aweme.evil.widget.EvilViewWidget$initWidget$18
            @Override // X.InterfaceC1868530ycC
            public final void LIZ(NodeHolder holder, Function0<Unit> action) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(action, "action");
                holder.LJIJJ("onHide", new ALambdaS868S0100000_37(action, (Function0<Unit>) 144));
            }
        });
        LJII("onOffload", new InterfaceC1868530ycC() { // from class: com.bytedance.ies.ugc.aweme.evil.widget.EvilViewWidget$initWidget$19
            @Override // X.InterfaceC1868530ycC
            public final void LIZ(NodeHolder holder, Function0<Unit> action) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(action, "action");
                holder.LJIJJ("onOffload", new ALambdaS868S0100000_37(action, (Function0<Unit>) 145));
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EvilViewWidget(String name) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
    }
}
