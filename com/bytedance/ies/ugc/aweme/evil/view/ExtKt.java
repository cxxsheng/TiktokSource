package com.bytedance.ies.ugc.aweme.evil.view;

import X.C438710H2c;
import X.InterfaceC1872570yii;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.evil.node.EvilProtoNode;
import com.bytedance.ies.ugc.aweme.evil.node.EvilStretchNode;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ExtKt {
    public static final void LIZ(View runAfterLayout, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(runAfterLayout, "$this$runAfterLayout");
        Intrinsics.checkNotNullParameter(action, "action");
        TransmitHandler transmitHandler = C438710H2c.LIZ;
        C438710H2c.LIZ(new ALambdaS562S0200000_37(runAfterLayout, action, 51));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZJ(View view, ViewGroup tryAddEvilView) {
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        EvilProtoNode protoNode;
        EvilProtoNode protoNode2;
        Intrinsics.checkNotNullParameter(tryAddEvilView, "$this$tryAddEvilView");
        if (view instanceof InterfaceC1872570yii) {
            ViewParent parent = view.getParent();
            if (!(parent instanceof ViewGroup)) {
                parent = null;
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            if (!Intrinsics.areEqual(viewGroup, tryAddEvilView)) {
                if (viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                }
                if (view instanceof InterfaceC1872570yii) {
                    if (tryAddEvilView.getChildCount() == 0) {
                        LIZIZ(tryAddEvilView, view, null);
                        return;
                    }
                    int childCount = tryAddEvilView.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        KeyEvent.Callback childAt = tryAddEvilView.getChildAt(i);
                        if (!(childAt instanceof InterfaceC1872570yii)) {
                            childAt = null;
                        }
                        InterfaceC1872570yii interfaceC1872570yii = (InterfaceC1872570yii) childAt;
                        if (interfaceC1872570yii != null) {
                            EvilStretchNode nodeData = interfaceC1872570yii.getNodeData();
                            if (nodeData != null && (protoNode2 = nodeData.getProtoNode()) != null) {
                                numValueOf = Integer.valueOf(protoNode2.getIndexOfPostOrder());
                            } else {
                                numValueOf = null;
                            }
                            InterfaceC1872570yii interfaceC1872570yii2 = (InterfaceC1872570yii) view;
                            EvilStretchNode nodeData2 = interfaceC1872570yii2.getNodeData();
                            if (nodeData2 != null && (protoNode = nodeData2.getProtoNode()) != null) {
                                numValueOf2 = Integer.valueOf(protoNode.getIndexOfPostOrder());
                            } else {
                                numValueOf2 = null;
                            }
                            if (numValueOf != null && numValueOf2 != null) {
                                if (numValueOf.intValue() > numValueOf2.intValue()) {
                                    LIZIZ(tryAddEvilView, view, Integer.valueOf(i));
                                    return;
                                }
                                if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                                    EvilStretchNode nodeData3 = interfaceC1872570yii.getNodeData();
                                    if (nodeData3 != null) {
                                        numValueOf3 = Integer.valueOf(nodeData3.getChildIndex());
                                    } else {
                                        numValueOf3 = null;
                                    }
                                    EvilStretchNode nodeData4 = interfaceC1872570yii2.getNodeData();
                                    if (nodeData4 != null) {
                                        numValueOf4 = Integer.valueOf(nodeData4.getChildIndex());
                                    } else {
                                        numValueOf4 = null;
                                    }
                                    if (numValueOf3 != null && numValueOf4 != null && numValueOf3.intValue() > numValueOf4.intValue()) {
                                        LIZIZ(tryAddEvilView, view, Integer.valueOf(i));
                                        return;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    }
                    LIZIZ(tryAddEvilView, view, null);
                }
            }
        }
    }

    public static final void LIZIZ(ViewGroup safeAddView, View view, Integer num) {
        Intrinsics.checkNotNullParameter(safeAddView, "$this$safeAddView");
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getParent() != null) {
            ViewParent parent = view.getParent();
            if (!(parent instanceof ViewGroup)) {
                parent = null;
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
        }
        if (num != null) {
            safeAddView.addView(view, num.intValue());
        } else {
            safeAddView.addView(view);
        }
    }
}
