package org.commonmark.node;

import X.InterfaceC2328501FyX;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes46.dex */
public abstract class Node {
    public Node LIZ;
    public Node LIZIZ;
    public final Map<String, Object> LIZJ = new HashMap();
    public Node firstChild;
    public Node lastChild;
    public Node prev;

    public abstract void LIZ(InterfaceC2328501FyX interfaceC2328501FyX);

    public String LJ() {
        return "";
    }

    public Node LIZIZ() {
        return this.LIZ;
    }

    public Node getFirstChild() {
        return this.firstChild;
    }

    public Node getLastChild() {
        return this.lastChild;
    }

    public Node getPrevious() {
        return this.prev;
    }

    public final void LJFF() {
        Node node = this.prev;
        if (node != null) {
            node.LIZIZ = this.LIZIZ;
        } else {
            Node node2 = this.LIZ;
            if (node2 != null) {
                node2.firstChild = this.LIZIZ;
            }
        }
        Node node3 = this.LIZIZ;
        if (node3 != null) {
            node3.prev = node;
        } else {
            Node node4 = this.LIZ;
            if (node4 != null) {
                node4.lastChild = node;
            }
        }
        this.LIZ = null;
        this.LIZIZ = null;
        this.prev = null;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(LJ());
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public void LIZLLL(Node node) {
        this.LIZ = node;
    }

    public final void LIZJ(Node node) {
        node.LJFF();
        Node node2 = this.LIZIZ;
        node.LIZIZ = node2;
        if (node2 != null) {
            node2.prev = node;
        }
        node.prev = this;
        this.LIZIZ = node;
        Node node3 = this.LIZ;
        node.LIZ = node3;
        if (node.LIZIZ == null) {
            node3.lastChild = node;
        }
    }

    public void appendChild(Node node) {
        node.LJFF();
        node.LIZLLL(this);
        Node node2 = this.lastChild;
        if (node2 != null) {
            node2.LIZIZ = node;
            node.prev = node2;
            this.lastChild = node;
        } else {
            this.firstChild = node;
            this.lastChild = node;
        }
    }

    public void prependChild(Node node) {
        node.LJFF();
        node.LIZLLL(this);
        Node node2 = this.firstChild;
        if (node2 != null) {
            node2.prev = node;
            node.LIZIZ = node2;
            this.firstChild = node;
        } else {
            this.firstChild = node;
            this.lastChild = node;
        }
    }
}
