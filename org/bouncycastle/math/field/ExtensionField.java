package org.bouncycastle.math.field;

/* loaded from: classes41.dex */
public interface ExtensionField extends FiniteField {
    int getDegree();

    FiniteField getSubfield();
}
