package org.eclipse.mat.parser.internal.snapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.eclipse.mat.snapshot.PathsFromGCRootsTree;

/* loaded from: classes.dex */
public class PathsFromGCRootsTreeBuilder {
    public ArrayList<Integer> objectIds = new ArrayList<>();
    public HashMap<Integer, PathsFromGCRootsTreeBuilder> objectInboundReferers = new HashMap<>();
    public int ownId;

    public HashMap<Integer, PathsFromGCRootsTreeBuilder> getObjectReferers() {
        return this.objectInboundReferers;
    }

    public int getOwnId() {
        return this.ownId;
    }

    public PathsFromGCRootsTree toPathsFromGCRootsTree() {
        HashMap map = new HashMap(this.objectInboundReferers.size());
        for (Map.Entry<Integer, PathsFromGCRootsTreeBuilder> entry : this.objectInboundReferers.entrySet()) {
            map.put(entry.getKey(), entry.getValue().toPathsFromGCRootsTree());
        }
        int size = this.objectIds.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = this.objectIds.get(i).intValue();
        }
        return new PathsFromGCRootsTree(this.ownId, map, iArr);
    }

    public PathsFromGCRootsTreeBuilder(int i) {
        this.ownId = i;
    }

    public void addObjectReferer(PathsFromGCRootsTreeBuilder pathsFromGCRootsTreeBuilder) {
        if (this.objectInboundReferers.put(Integer.valueOf(pathsFromGCRootsTreeBuilder.getOwnId()), pathsFromGCRootsTreeBuilder) == null) {
            this.objectIds.add(Integer.valueOf(pathsFromGCRootsTreeBuilder.getOwnId()));
        }
    }
}
