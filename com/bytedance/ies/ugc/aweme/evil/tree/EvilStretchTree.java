package com.bytedance.ies.ugc.aweme.evil.tree;

import com.bytedance.ies.ugc.aweme.evil.node.EvilStretchNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class EvilStretchTree {
    public Css css;
    public Map<String, EvilStretchNode> nodeMap = new LinkedHashMap();
    public List<String> postOrderArray = new ArrayList();
    public String rootId = "";

    public final Css getCss() {
        return this.css;
    }

    public final Map<String, EvilStretchNode> getNodeMap() {
        return this.nodeMap;
    }

    public final List<String> getPostOrderArray() {
        return this.postOrderArray;
    }

    public final String getRootId() {
        return this.rootId;
    }

    public final void onDestroy() {
        Iterator<T> it = this.nodeMap.values().iterator();
        while (it.hasNext()) {
            ((EvilStretchNode) it.next()).onDestroy();
        }
    }

    public final void setCss(Css css) {
        this.css = css;
    }

    public final void setNodeMap(Map<String, EvilStretchNode> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.nodeMap = map;
    }

    public final void setPostOrderArray(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.postOrderArray = list;
    }

    public final void setRootId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.rootId = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.bytedance.ies.ugc.aweme.evil.tree.EvilStretchTree
            r3 = 0
            if (r0 == 0) goto L5a
            com.bytedance.ies.ugc.aweme.evil.tree.Css r0 = r4.css
            if (r0 == 0) goto L63
            java.util.Map r0 = r0.getKeyframes()
            if (r0 == 0) goto L63
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L63
            r0 = 0
        L16:
            r1 = r0 ^ 1
            com.bytedance.ies.ugc.aweme.evil.tree.EvilStretchTree r5 = (com.bytedance.ies.ugc.aweme.evil.tree.EvilStretchTree) r5
            com.bytedance.ies.ugc.aweme.evil.tree.Css r0 = r5.css
            if (r0 == 0) goto L61
            java.util.Map r0 = r0.getKeyframes()
            if (r0 == 0) goto L61
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L61
            r0 = 0
        L2b:
            r0 = r0 ^ 1
            if (r1 == 0) goto L5b
            if (r0 == 0) goto L5f
            com.bytedance.ies.ugc.aweme.evil.tree.Css r1 = r4.css
            com.bytedance.ies.ugc.aweme.evil.tree.Css r0 = r5.css
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
        L39:
            java.util.Map<java.lang.String, com.bytedance.ies.ugc.aweme.evil.node.EvilStretchNode> r1 = r5.nodeMap
            java.util.Map<java.lang.String, com.bytedance.ies.ugc.aweme.evil.node.EvilStretchNode> r0 = r4.nodeMap
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L5a
            java.util.List<java.lang.String> r1 = r5.postOrderArray
            java.util.List<java.lang.String> r0 = r4.postOrderArray
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L5a
            java.lang.String r1 = r4.rootId
            java.lang.String r0 = r5.rootId
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L5a
            if (r2 == 0) goto L5a
            r3 = 1
        L5a:
            return r3
        L5b:
            if (r0 != 0) goto L5f
            r2 = 1
            goto L39
        L5f:
            r2 = 0
            goto L39
        L61:
            r0 = 1
            goto L2b
        L63:
            r0 = 1
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.evil.tree.EvilStretchTree.equals(java.lang.Object):boolean");
    }
}
