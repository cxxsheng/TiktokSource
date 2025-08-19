package com.bytedance.locallife.tempo2.view.holder;

import X.AbstractC1870310yf4;
import X.C1869320ydT;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.tree.StretchTree;
import com.bytedance.locallife.tempo2.view.ExtKt;
import com.bytedance.locallife.tempo2.yoga.AndroidView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public class TempoYogaNodeHolder extends NodeViewHolder {
    public final Lazy<AndroidView> LJIILJJIL;
    public boolean LJIILL;

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final void LJIILIIL() {
        this.LJIILJJIL.getValue();
    }

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final View LJIILL() {
        if (this.LJIILL) {
            return this.LJIILJJIL.getValue();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [T, java.util.ArrayList] */
    @Override // com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final void LIZLLL() {
        AndroidView value;
        if (this.LJIILL) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            synchronized (this.LJIIL) {
                List<NodeHolder> list = this.LJIIL;
                ?? arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    NodeHolder nodeHolder = (NodeHolder) it.next();
                    ArrayList arrayList2 = new ArrayList();
                    LJIL(arrayList2, nodeHolder);
                    arrayList.add(arrayList2);
                }
                objectRef.element = arrayList;
                ((ArrayList) this.LJIIL).clear();
            }
            if (this.LJIILL) {
                value = this.LJIILJJIL.getValue();
            } else {
                value = null;
            }
            List list2 = (List) objectRef.element;
            if (list2 != null) {
                Iterator it2 = list2.iterator();
                while (it2.hasNext()) {
                    for (NodeHolder nodeHolder2 : (List) it2.next()) {
                        LIZIZ(nodeHolder2);
                        if (value != null) {
                            ExtKt.LIZLLL(nodeHolder2.LJIILL(), value);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TempoYogaNodeHolder(Context context, AbstractC1870310yf4 widget) {
        super(context, widget);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(context, 261));
    }

    @Override // com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public final void LJIIJ(NodeHolder childViewHolder, StretchNode childStretchNode) {
        Intrinsics.checkNotNullParameter(childViewHolder, "childViewHolder");
        Intrinsics.checkNotNullParameter(childStretchNode, "childStretchNode");
        super.LJIIJ(childViewHolder, childStretchNode);
        View viewLJIILL = childViewHolder.LJIILL();
        if (viewLJIILL != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJIILL, new ViewGroup.LayoutParams(-2, -2));
        }
    }

    public static void LJIL(List list, NodeHolder nodeHolder) {
        if ((nodeHolder instanceof TempoYogaNodeHolder) && !((TempoYogaNodeHolder) nodeHolder).LJIILL) {
            synchronized (nodeHolder.LJIIL) {
                Iterator it = ((ArrayList) nodeHolder.LJIIL).iterator();
                while (it.hasNext()) {
                    NodeHolder nodeHolder2 = (NodeHolder) it.next();
                    LJIL(list, nodeHolder2);
                    ((ArrayList) list).add(nodeHolder2);
                }
            }
            return;
        }
        ((ArrayList) list).add(nodeHolder);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // com.bytedance.locallife.tempo2.view.holder.NodeViewHolder, com.bytedance.locallife.tempo2.view.holder.NodeHolder
    public void LJIIJJI(C1869320ydT loadConfig, StretchNode node, TempoTemplateCard tempoTemplateCard) {
        StretchTree stretchTree;
        Map<String, StretchNode> nodeMap;
        StretchNode stretchNode;
        Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(tempoTemplateCard, "tempoTemplateCard");
        boolean z = true;
        if (!this.LJIILL) {
            String id = node.getId();
            StretchTree stretchTree2 = tempoTemplateCard.LJIIIIZZ;
            String rootId = null;
            if (stretchTree2 != null) {
                rootId = stretchTree2.getRootId();
            }
            if (!Intrinsics.areEqual(id, rootId) && !node.isComponentRoot() && ((stretchTree = tempoTemplateCard.LJIIIIZZ) == null || (nodeMap = stretchTree.getNodeMap()) == null || (stretchNode = nodeMap.get(node.getParentId())) == null || Intrinsics.areEqual(stretchNode.getTagName(), "view"))) {
                Map<String, Object> styleMap = node.getStyleMap();
                if (!styleMap.isEmpty()) {
                    Iterator<Map.Entry<String, Object>> it = styleMap.entrySet().iterator();
                    while (it.hasNext()) {
                        String key = it.next().getKey();
                        switch (key.hashCode()) {
                            case -1802976921:
                                if (!key.equals("flex-grow")) {
                                    break;
                                } else {
                                    break;
                                }
                            case -1802500706:
                                if (!key.equals("flex-wrap")) {
                                    break;
                                } else {
                                    break;
                                }
                            case -1662432227:
                                if (!key.equals("max-width")) {
                                    break;
                                } else {
                                    break;
                                }
                            case -1502084711:
                                if (!key.equals("padding-top")) {
                                    break;
                                } else {
                                    break;
                                }
                            case -1454606755:
                                if (!key.equals("flex-shrink")) {
                                    break;
                                } else {
                                    break;
                                }
                            case -1383228885:
                                if (!key.equals("bottom")) {
                                    break;
                                } else {
                                    break;
                                }
                            case -1221029593:
                                if (!key.equals("height")) {
                                    break;
                                } else {
                                    break;
                                }
                            case -1089145580:
                                if (!key.equals("align-self")) {
                                    break;
                                } else {
                                    break;
                                }
                            case -1081309778:
                                if (!key.equals("margin")) {
                                    break;
                                } else {
                                    break;
                                }
                            case -887955139:
                                if (!key.equals("margin-right")) {
                                    break;
                                } else {
                                    break;
                                }
                            case -806339567:
                                if (!key.equals("padding")) {
                                    break;
                                } else {
                                    break;
                                }
                            case -428786256:
                                if (!key.equals("max-height")) {
                                    break;
                                } else {
                                    break;
                                }
                            case -396426912:
                                if (!key.equals("padding-right")) {
                                    break;
                                } else {
                                    break;
                                }
                            case -62830230:
                                if (!key.equals("flex-basis")) {
                                    break;
                                } else {
                                    break;
                                }
                            case 115029:
                                if (!key.equals("top")) {
                                    break;
                                } else {
                                    break;
                                }
                            case 3317767:
                                if (!key.equals("left")) {
                                    break;
                                } else {
                                    break;
                                }
                            case 108511772:
                                if (!key.equals("right")) {
                                    break;
                                } else {
                                    break;
                                }
                            case 113126854:
                                if (!key.equals("width")) {
                                    break;
                                } else {
                                    break;
                                }
                            case 122090044:
                                if (!key.equals("justify-content")) {
                                    break;
                                } else {
                                    break;
                                }
                            case 143541095:
                                if (!key.equals("padding-bottom")) {
                                    break;
                                } else {
                                    break;
                                }
                            case 587430648:
                                if (!key.equals("align-items")) {
                                    break;
                                } else {
                                    break;
                                }
                            case 679766083:
                                if (!key.equals("padding-left")) {
                                    break;
                                } else {
                                    break;
                                }
                            case 695731883:
                                if (!key.equals("flex-direction")) {
                                    break;
                                } else {
                                    break;
                                }
                            case 747804969:
                                if (!key.equals("position")) {
                                    break;
                                } else {
                                    break;
                                }
                            case 941004998:
                                if (!key.equals("margin-left")) {
                                    break;
                                } else {
                                    break;
                                }
                            case 1671764162:
                                if (!key.equals("display")) {
                                    break;
                                } else {
                                    break;
                                }
                            case 1970025654:
                                if (!key.equals("margin-top")) {
                                    break;
                                } else {
                                    break;
                                }
                            case 2086035242:
                                if (!key.equals("margin-bottom")) {
                                    break;
                                } else {
                                    break;
                                }
                        }
                    }
                    if (!(!node.getAttributeMap().isEmpty()) && !(!node.getInteractionMap().isEmpty())) {
                        z = false;
                    }
                } else if (!(!node.getAttributeMap().isEmpty())) {
                    z = false;
                }
            }
        }
        this.LJIILL = z;
        super.LJIIJJI(loadConfig, node, tempoTemplateCard);
    }
}
