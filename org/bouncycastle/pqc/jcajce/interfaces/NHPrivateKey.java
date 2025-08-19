package org.bouncycastle.pqc.jcajce.interfaces;

import java.security.PrivateKey;

/* loaded from: classes41.dex */
public interface NHPrivateKey extends NHKey, PrivateKey {
    short[] getSecretData();
}
