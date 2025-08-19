package com.bytedance.bdp.service.plug.event.applog.timeline;

import X.C02FJ;
import X.C02FM;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class TreeNode {
    public final C02FM LIZ;
    public final C02FJ LIZIZ;
    public final boolean LIZJ;
    public final long LIZLLL;
    public final boolean LJ;
    public HashSet<TreeNode> LJFF;
    public HashSet<TreeNode> LJI;
    public final HashMap<String, String> LJII;
    public int LJIIIIZZ;
    public TreeNode LJIIIZ;

    public final boolean LIZ(TreeNode treeNode) {
        Set<Map.Entry<String, String>> setEntrySet = treeNode.LJII.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "otherTreeNode.indexFildsKVs.entries");
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (this.LJII.containsKey(entry.getKey()) && !Intrinsics.areEqual(this.LJII.get(entry.getKey()), entry.getValue())) {
                return false;
            }
        }
        return true;
    }

    public final void LIZIZ(TreeNode child) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (child.LJIIIIZZ != 1) {
            if (this.LJI == null) {
                this.LJI = new HashSet<>();
            }
            HashSet<TreeNode> hashSet = this.LJI;
            if (hashSet != null) {
                hashSet.add(child);
            }
        }
        HashSet<TreeNode> hashSet2 = this.LJFF;
        if (hashSet2 != null) {
            hashSet2.remove(child);
        }
        LIZJ(child, new Function1<TreeNode, Unit>() { // from class: com.bytedance.bdp.service.plug.event.applog.timeline.TreeNode$removeChild$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(TreeNode treeNode) {
                TreeNode node = treeNode;
                Intrinsics.checkNotNullParameter(node, "node");
                C02FM c02fm = this.this$0.LIZ;
                c02fm.getClass();
                HashSet<TreeNode> hashSet3 = c02fm.LJ.get(Integer.valueOf(node.LJIIIIZZ));
                if (hashSet3 != null) {
                    hashSet3.remove(node);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZJ(TreeNode treeNode, Function1 function1) {
        if (treeNode != null) {
            function1.invoke(treeNode);
            HashSet<TreeNode> hashSet = treeNode.LJFF;
            if (hashSet != null) {
                Iterator<TreeNode> it = hashSet.iterator();
                while (it.hasNext()) {
                    TreeNode next = it.next();
                    next.getClass();
                    LIZJ(next, function1);
                }
            }
        }
    }

    public TreeNode(C02FM tree, HashSet<String> hashSet, C02FJ eventData, boolean z) {
        String strOptString;
        Intrinsics.checkNotNullParameter(tree, "tree");
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        this.LIZ = tree;
        this.LIZIZ = eventData;
        this.LIZJ = z;
        this.LJ = true;
        this.LJII = new HashMap<>();
        this.LIZLLL = SystemClock.elapsedRealtime();
        if (hashSet != null) {
            Iterator<String> it = hashSet.iterator();
            while (it.hasNext()) {
                String next = it.next();
                JSONObject jSONObject = this.LIZIZ.LIZIZ;
                if (jSONObject != null && (strOptString = jSONObject.optString(next)) != null) {
                    this.LJII.put(next, strOptString);
                    if (Unit.INSTANCE == null) {
                    }
                }
                this.LJ = false;
            }
        }
    }
}
