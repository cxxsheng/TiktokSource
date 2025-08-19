package com.bytedance.locallife.tempo2.view.holder;

import X.AbstractC1870310yf4;
import X.C1869320ydT;
import X.C1870220yev;
import X.C1870730yfk;
import X.C1870770yfo;
import X.C1871290yge;
import X.InterfaceC1870800yfr;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.crash.Ensure;
import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.annotation.CallFromDsl;
import com.bytedance.locallife.tempo2.node.BaseProtoNode;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.utils.TempoException;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.yoga.YogaNode;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public abstract class NodeHolder {
    public Context LIZ;
    public final AbstractC1870310yf4 LIZIZ;
    public TempoTemplateCard LIZJ;
    public String LIZLLL;
    public String LJ;
    public C1869320ydT LJFF;
    public final YogaNode LJI;
    public StretchNode LJII;
    public BaseProtoNode LJIIIIZZ;
    public final Map<String, String> LJIIIZ;
    public final HashMap<InterfaceC1870800yfr<?>, SetCallbackType> LJIIJ;
    public NodeHolder LJIIJJI;
    public final List<NodeHolder> LJIIL;
    public TempoView LJIILIIL;

    public enum SetCallbackType {
        STATIC,
        DYNAMIC
    }

    public void LIZLLL() {
    }

    public void LJ() {
    }

    public boolean LJI() {
        return false;
    }

    public void LJII(NodeHolder childViewHolder) {
        Intrinsics.checkNotNullParameter(childViewHolder, "childViewHolder");
    }

    public void LJIIIIZZ() {
    }

    public void LJIIIZ() {
    }

    public void LJIIJ(NodeHolder childViewHolder, StretchNode childStretchNode) {
        Intrinsics.checkNotNullParameter(childViewHolder, "childViewHolder");
        Intrinsics.checkNotNullParameter(childStretchNode, "childStretchNode");
    }

    public void LJIILIIL() {
    }

    public Object LJIILJJIL() {
        return null;
    }

    public View LJIILL() {
        return null;
    }

    @CallFromDsl(methodName = "isExist")
    public final int isExist() {
        return 1;
    }

    public void LJIIL() {
        this.LJII = null;
        this.LJIIIIZZ = null;
        synchronized (this.LJIIL) {
            ((ArrayList) this.LJIIL).clear();
        }
        YogaNode yogaNode = this.LJI;
        if (yogaNode != null) {
            while (yogaNode.getChildCount() != 0) {
                yogaNode.removeChildAt(0);
            }
            yogaNode.setMeasureFunction(new C1871290yge());
        }
    }

    @CallFromDsl(methodName = "boundingClientRect")
    public final Map<String, Integer> boundingClientRect() {
        View viewLJIILL = LJIILL();
        if (viewLJIILL == null) {
            return new LinkedHashMap();
        }
        Context context = viewLJIILL.getContext();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Rect rectLJFF = LJFF(viewLJIILL);
        linkedHashMap.put("left", Integer.valueOf(C1870770yfo.LIZIZ(context, rectLJFF.left)));
        linkedHashMap.put("top", Integer.valueOf(C1870770yfo.LIZIZ(context, rectLJFF.top)));
        linkedHashMap.put("right", Integer.valueOf(C1870770yfo.LIZIZ(context, rectLJFF.right)));
        linkedHashMap.put("bottom", Integer.valueOf(C1870770yfo.LIZIZ(context, rectLJFF.bottom)));
        linkedHashMap.put("width", Integer.valueOf(C1870770yfo.LIZIZ(context, rectLJFF.width())));
        linkedHashMap.put("height", Integer.valueOf(C1870770yfo.LIZIZ(context, rectLJFF.height())));
        return linkedHashMap;
    }

    public void LIZIZ(NodeHolder childViewHolder) {
        Intrinsics.checkNotNullParameter(childViewHolder, "childViewHolder");
        childViewHolder.LJIIJJI = this;
        synchronized (this.LJIIL) {
            ((ArrayList) this.LJIIL).add(childViewHolder);
        }
    }

    public static Rect LJFF(View view) {
        View view2;
        int scrollX;
        if (view == null) {
            return new Rect();
        }
        int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = 0;
        if (view instanceof TempoView) {
            return new Rect(0, 0, view.getWidth(), view.getHeight());
        }
        Object parent = view.getParent();
        if (parent instanceof ViewGroup) {
            view2 = (View) parent;
        } else {
            view2 = null;
        }
        Rect rectLJFF = LJFF(view2);
        int i = rectLJFF.left;
        int x = (int) view.getX();
        if (view2 != null) {
            scrollX = view2.getScrollX();
        } else {
            scrollX = 0;
        }
        rectLJFF.left = i + (x - scrollX);
        int i2 = rectLJFF.top;
        int y = (int) view.getY();
        if (view2 != null) {
            iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view2);
        }
        rectLJFF.top = i2 + (y - iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY);
        rectLJFF.right = rectLJFF.left + view.getWidth();
        rectLJFF.bottom = rectLJFF.top + view.getHeight();
        return rectLJFF;
    }

    public void LIZ(NodeHolder childViewHolder) {
        String id;
        String id2;
        Object data;
        Object obj;
        NodeHolder nodeHolder;
        Integer numValueOf;
        Integer numValueOf2;
        String id3;
        YogaNode yogaNode;
        StretchNode stretchNode;
        Reference reference;
        YogaNode owner;
        Intrinsics.checkNotNullParameter(childViewHolder, "childViewHolder");
        YogaNode yogaNode2 = this.LJI;
        YogaNode yogaNode3 = childViewHolder.LJI;
        if (yogaNode2 != null && yogaNode3 != null) {
            Integer numValueOf3 = null;
            yogaNode2.setMeasureFunction(null);
            if (yogaNode3.getOwner() != null) {
                StretchNode stretchNode2 = childViewHolder.LJII;
                if (stretchNode2 != null) {
                    id = stretchNode2.getId();
                } else {
                    id = null;
                }
                StretchNode stretchNode3 = this.LJII;
                if (stretchNode3 != null) {
                    id2 = stretchNode3.getId();
                } else {
                    id2 = null;
                }
                YogaNode yogaNode4 = childViewHolder.LJI;
                if (yogaNode4 != null && (owner = yogaNode4.getOwner()) != null) {
                    data = owner.getData();
                } else {
                    data = null;
                }
                if ((data instanceof WeakReference) && (reference = (Reference) data) != null) {
                    obj = reference.get();
                } else {
                    obj = null;
                }
                if (obj instanceof NodeViewHolder) {
                    nodeHolder = (NodeHolder) obj;
                } else {
                    nodeHolder = null;
                }
                C1870220yev.LIZJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("childNode[Id=");
                sb.append(id);
                sb.append(",yogaNode=");
                YogaNode yogaNode5 = childViewHolder.LJI;
                if (yogaNode5 != null) {
                    numValueOf = Integer.valueOf(yogaNode5.hashCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append("],rightParentNode[Id=");
                sb.append(id2);
                sb.append(",yogaNode=");
                YogaNode yogaNode6 = this.LJI;
                if (yogaNode6 != null) {
                    numValueOf2 = Integer.valueOf(yogaNode6.hashCode());
                } else {
                    numValueOf2 = null;
                }
                sb.append(numValueOf2);
                sb.append("],wrongParentNode[Id=");
                if (nodeHolder != null && (stretchNode = nodeHolder.LJII) != null) {
                    id3 = stretchNode.getId();
                } else {
                    id3 = null;
                }
                sb.append(id3);
                sb.append(",yogaNode=");
                if (nodeHolder != null && (yogaNode = nodeHolder.LJI) != null) {
                    numValueOf3 = Integer.valueOf(yogaNode.hashCode());
                }
                sb.append(numValueOf3);
                sb.append(']');
                Ensure.ensureNotReachHere(new TempoException(StringBuilderCache.release(sb)));
                YogaNode owner2 = yogaNode3.getOwner();
                if (owner2 != null) {
                    int childCount = owner2.getChildCount();
                    int i = 0;
                    while (true) {
                        if (i >= childCount) {
                            break;
                        }
                        if (Intrinsics.areEqual(owner2.getChildAt(i), yogaNode3)) {
                            owner2.removeChildAt(i);
                            break;
                        }
                        i++;
                    }
                }
            }
            yogaNode2.addChildAt(yogaNode3, yogaNode2.getChildCount());
        }
    }

    public void LIZJ(C1869320ydT loadConfig, TempoView tempoView) {
        Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
        this.LJFF = loadConfig;
        this.LJIILIIL = tempoView;
    }

    public NodeHolder(Context context, AbstractC1870310yf4 widgetBuilder) {
        YogaNode yogaNodeLIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetBuilder, "widgetBuilder");
        this.LIZ = context;
        this.LIZIZ = widgetBuilder;
        this.LIZLLL = "";
        if (widgetBuilder.LIZJ()) {
            yogaNodeLIZJ = C1870730yfk.LIZJ();
        } else {
            yogaNodeLIZJ = null;
        }
        this.LJI = yogaNodeLIZJ;
        this.LJIIIZ = new LinkedHashMap();
        this.LJIIJ = new HashMap<>();
        this.LJIIL = new ArrayList();
        new ArrayList();
    }

    public void LJIIJJI(C1869320ydT loadConfig, StretchNode node, TempoTemplateCard tempoTemplateCard) {
        Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(tempoTemplateCard, "tempoTemplateCard");
        this.LJII = node;
        this.LJIIIIZZ = node.getProtoNode();
        this.LIZJ = tempoTemplateCard;
        YogaNode yogaNode = this.LJI;
        if (yogaNode != null) {
            yogaNode.setData(new WeakReference(this));
        }
    }
}
