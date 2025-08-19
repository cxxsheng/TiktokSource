package org.bouncycastle.eac.operator.jcajce;

import java.security.Signature;

/* loaded from: classes41.dex */
public class NamedEACHelper extends EACHelper {
    public final String providerName;

    public NamedEACHelper(String str) {
        this.providerName = str;
    }

    @Override // org.bouncycastle.eac.operator.jcajce.EACHelper
    public Signature createSignature(String str) {
        return Signature.getInstance(str, this.providerName);
    }
}
