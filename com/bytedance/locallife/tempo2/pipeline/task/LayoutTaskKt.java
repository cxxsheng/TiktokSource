package com.bytedance.locallife.tempo2.pipeline.task;

import X.C1869390yda;
import X.C1870500yfN;
import X.C318900CVh;
import X.C997220bwr;
import android.view.View;
import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.tree.StretchTree;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.yoga.YogaNode;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS88S0210000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class LayoutTaskKt {
    public static final String LIZ(int i) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(View.MeasureSpec.getSize(i));
        sb.append(',');
        int mode = View.MeasureSpec.getMode(i);
        if (mode != Integer.MIN_VALUE) {
            if (mode != 0) {
                if (mode != 1073741824) {
                    str = "unknown";
                } else {
                    str = "exactly";
                }
            } else {
                str = "unspecific";
            }
        } else {
            str = "atMost";
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static final boolean LIZIZ(TempoTemplateCard tempoTemplateCard, TempoView rootView, C997220bwr c997220bwr) {
        boolean z;
        String rootId;
        NodeHolder nodeHolder;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        if (tempoTemplateCard == null) {
            return false;
        }
        Integer numValueOf = rootView.getMeasureData().LIZ;
        Integer numValueOf2 = rootView.getMeasureData().LIZIZ;
        YogaNode yogaNode = null;
        if (numValueOf != null && numValueOf2 != null) {
            z = false;
        } else {
            if (c997220bwr != null) {
                numValueOf = Integer.valueOf(c997220bwr.LIZ);
                numValueOf2 = Integer.valueOf(c997220bwr.LIZIZ);
            } else {
                numValueOf = null;
                numValueOf2 = null;
            }
            z = true;
        }
        if (numValueOf != null && numValueOf2 != null) {
            if (z) {
                tempoTemplateCard.LIZJ.LJFF.LJII = 1;
                rootView.setPresetMeasureData(new C318900CVh(numValueOf, numValueOf2));
            }
            C1869390yda.LIZ("layoutLog", new ALambdaS88S0210000_29(z, numValueOf, numValueOf2, 0));
            StretchTree stretchTree = tempoTemplateCard.LJIIIIZZ;
            if (stretchTree != null && (rootId = stretchTree.getRootId()) != null && (nodeHolder = rootView.getNodeHolderMap().get(rootId)) != null) {
                yogaNode = nodeHolder.LJI;
            }
            return C1870500yfN.LIZIZ(rootView, numValueOf.intValue(), numValueOf2.intValue(), yogaNode, new ALambdaS868S0100000_37(rootView, 249));
        }
        C1869390yda.LIZ("layoutLog", AFLambdaS335S0000000_37.get$arr$(288));
        return false;
    }
}
