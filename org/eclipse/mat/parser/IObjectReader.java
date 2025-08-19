package org.eclipse.mat.parser;

import org.eclipse.mat.parser.model.ObjectArrayImpl;
import org.eclipse.mat.parser.model.PrimitiveArrayImpl;
import org.eclipse.mat.snapshot.ISnapshot;
import org.eclipse.mat.snapshot.model.IObject;

/* loaded from: classes49.dex */
public interface IObjectReader {
    void close();

    <A> A getAddon(Class<A> cls);

    void open(ISnapshot iSnapshot);

    IObject read(int i, ISnapshot iSnapshot);

    long[] readObjectArrayContent(ObjectArrayImpl objectArrayImpl, int i, int i2);

    Object readPrimitiveArrayContent(PrimitiveArrayImpl primitiveArrayImpl, int i, int i2);
}
