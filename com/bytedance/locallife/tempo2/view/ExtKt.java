package com.bytedance.locallife.tempo2.view;

import X.C438730H2e;
import X.InterfaceC1871030ygE;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.node.BaseProtoNode;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.view.holder.NodeViewHolder;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ExtKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final TempoView LIZJ(View view) {
        View view2;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view instanceof InterfaceC1871030ygE) {
            NodeViewHolder viewHolder = ((InterfaceC1871030ygE) view).getViewHolder();
            if (viewHolder == null) {
                return null;
            }
            return viewHolder.LJIILIIL;
        }
        Object parent = view.getParent();
        if (!(parent instanceof View) || (view2 = (View) parent) == null) {
            return null;
        }
        return LIZJ(view2);
    }

    public static final void LIZ(View view, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        TransmitHandler transmitHandler = C438730H2e.LIZ;
        C438730H2e.LIZ(new ALambdaS529S0200000_4(view, (View) action, (Function0<Unit>) 15));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZLLL(View view, ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        Integer numValueOf;
        InterfaceC1871030ygE interfaceC1871030ygE;
        StretchNode nodeData;
        BaseProtoNode protoNode;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        BaseProtoNode protoNode2;
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        if (view instanceof InterfaceC1871030ygE) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) parent;
            } else {
                viewGroup2 = null;
            }
            if (!Intrinsics.areEqual(viewGroup2, viewGroup)) {
                if (viewGroup2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view);
                }
                if (view instanceof InterfaceC1871030ygE) {
                    if (viewGroup.getChildCount() == 0) {
                        LIZIZ(viewGroup, view, null);
                        return;
                    }
                    InterfaceC1871030ygE interfaceC1871030ygE2 = (InterfaceC1871030ygE) view;
                    StretchNode nodeData2 = interfaceC1871030ygE2.getNodeData();
                    if (nodeData2 != null && (protoNode2 = nodeData2.getProtoNode()) != null) {
                        numValueOf = Integer.valueOf(protoNode2.getIndexOfPostOrder());
                    } else {
                        numValueOf = null;
                    }
                    int childCount = viewGroup.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        KeyEvent.Callback childAt = viewGroup.getChildAt(i);
                        if ((childAt instanceof InterfaceC1871030ygE) && (interfaceC1871030ygE = (InterfaceC1871030ygE) childAt) != null && (nodeData = interfaceC1871030ygE.getNodeData()) != null && (protoNode = nodeData.getProtoNode()) != null && (numValueOf2 = Integer.valueOf(protoNode.getIndexOfPostOrder())) != null && numValueOf != null) {
                            if (numValueOf2.intValue() > numValueOf.intValue()) {
                                LIZIZ(viewGroup, view, Integer.valueOf(i));
                                return;
                            }
                            if (Intrinsics.areEqual(numValueOf2, numValueOf)) {
                                StretchNode nodeData3 = interfaceC1871030ygE.getNodeData();
                                if (nodeData3 != null) {
                                    numValueOf3 = Integer.valueOf(nodeData3.getChildIndex());
                                } else {
                                    numValueOf3 = null;
                                }
                                StretchNode nodeData4 = interfaceC1871030ygE2.getNodeData();
                                if (nodeData4 != null) {
                                    numValueOf4 = Integer.valueOf(nodeData4.getChildIndex());
                                } else {
                                    numValueOf4 = null;
                                }
                                if (numValueOf3 != null && numValueOf4 != null && numValueOf3.intValue() > numValueOf4.intValue()) {
                                    LIZIZ(viewGroup, view, Integer.valueOf(i));
                                    return;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    LIZIZ(viewGroup, view, null);
                }
            }
        }
    }

    public static final void LIZIZ(ViewGroup viewGroup, View view, Integer num) {
        ViewGroup viewGroup2;
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getParent() != null) {
            ViewParent parent = view.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, view);
            }
        }
        if (num != null) {
            viewGroup.addView(view, num.intValue());
        } else {
            viewGroup.addView(view);
        }
    }
}
