package org.bouncycastle.est;

/* loaded from: classes41.dex */
public interface ESTClientProvider {
    boolean isTrusted();

    ESTClient makeClient();
}
