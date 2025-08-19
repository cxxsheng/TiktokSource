package org.bouncycastle.eac.jcajce;

import java.security.KeyFactory;

/* loaded from: classes41.dex */
public class NamedEACHelper implements EACHelper {
    public final String providerName;

    public NamedEACHelper(String str) {
        this.providerName = str;
    }

    @Override // org.bouncycastle.eac.jcajce.EACHelper
    public KeyFactory createKeyFactory(String str) {
        return KeyFactory.getInstance(str, this.providerName);
    }
}
