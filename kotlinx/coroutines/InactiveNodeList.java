package kotlinx.coroutines;

/* loaded from: classes6.dex */
public final class InactiveNodeList implements Incomplete {
    public final NodeList list;

    @Override // kotlinx.coroutines.Incomplete
    public boolean isActive() {
        return false;
    }

    @Override // kotlinx.coroutines.Incomplete
    public NodeList getList() {
        return this.list;
    }

    public String toString() {
        return super.toString();
    }

    public InactiveNodeList(NodeList nodeList) {
        this.list = nodeList;
    }
}
