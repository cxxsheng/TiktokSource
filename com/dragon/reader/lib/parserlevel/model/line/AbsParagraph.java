package com.dragon.reader.lib.parserlevel.model.line;

import X.C2215661Bgv;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.model.BreakType;
import com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class AbsParagraph implements IDragonParagraph {
    public IDragonParagraph.Type LIZ;
    public BreakType LIZJ;
    public BreakType LIZLLL;
    public int length;
    public int index = -1;
    public int startOffset = -1;
    public int id = -1;
    public final LinkedList<MarkingElement> LIZIZ = new LinkedList<>();

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph
    public BreakType getBreakAfter() {
        return this.LIZLLL;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph
    public BreakType getBreakBefore() {
        return this.LIZJ;
    }

    public final List<MarkingElement> getElements() {
        return this.LIZIZ;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph
    public int getId() {
        return this.id;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph
    public int getIndex() {
        return this.index;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph
    public int getLength() {
        return this.length;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph
    public int getStartOffset() {
        return this.startOffset;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph
    public MarkingElement getEndElement() {
        return (MarkingElement) CollectionsKt___CollectionsKt.lastOrNull((List) this.LIZIZ);
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph
    public int getEndOffset() {
        if (this.startOffset < 0) {
            return -1;
        }
        return (r1 + this.length) - 1;
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph
    public MarkingElement getStartElement() {
        return (MarkingElement) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZIZ);
    }

    @Override // com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph
    public IDragonParagraph.Type getType() {
        IDragonParagraph.Type type = this.LIZ;
        if (type == null) {
            Intrinsics.throwUninitializedPropertyAccessException("type");
        }
        return type;
    }

    public AbsParagraph() {
        BreakType breakType = BreakType.Auto;
        this.LIZJ = breakType;
        this.LIZLLL = breakType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AbsParagraph(type=");
        IDragonParagraph.Type type = this.LIZ;
        if (type == null) {
            Intrinsics.throwUninitializedPropertyAccessException("type");
        }
        sb.append(type);
        sb.append(", index=");
        sb.append(this.index);
        sb.append(", startOffset=");
        sb.append(this.startOffset);
        sb.append(", length=");
        sb.append(this.length);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public void setBreakAfter(BreakType breakType) {
        this.LIZLLL = breakType;
    }

    public void setBreakBefore(BreakType breakType) {
        this.LIZJ = breakType;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final void setLength(int i) {
        this.length = i;
    }

    public final void setStartOffset(int i) {
        this.startOffset = i;
    }

    public final void setType(IDragonParagraph.Type type) {
        this.LIZ = type;
    }

    public final void addElement(MarkingElement markingElement) {
        this.LIZIZ.add(markingElement);
    }

    public final C2215661Bgv getMarkingEndpoint(int i, boolean z) {
        Object next;
        MarkingElement markingElement;
        Object next2;
        List<MarkingElement> elements = getElements();
        if (z) {
            Iterator<T> it = elements.iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    MarkingElement markingElement2 = (MarkingElement) next2;
                    if (markingElement2.LIZJ <= i && i < markingElement2.LIZLLL) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            markingElement = (MarkingElement) next2;
        } else {
            Iterator<T> it2 = elements.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    MarkingElement markingElement3 = (MarkingElement) next;
                    if (markingElement3.LIZJ <= i && i <= markingElement3.LIZLLL) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            markingElement = (MarkingElement) next;
        }
        if (markingElement == null) {
            if (!(!elements.isEmpty()) || i < ((MarkingElement) CollectionsKt___CollectionsKt.last((List) elements)).LIZLLL) {
                return null;
            }
            MarkingElement markingElement4 = (MarkingElement) CollectionsKt___CollectionsKt.last((List) elements);
            return new C2215661Bgv(getId(), markingElement4.LIZ, markingElement4.LIZLLL - markingElement4.LIZJ, markingElement4.LIZIZ);
        }
        return new C2215661Bgv(getId(), markingElement.LIZ, i - markingElement.LIZJ, markingElement.LIZIZ);
    }
}
