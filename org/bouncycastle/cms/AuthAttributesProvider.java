package org.bouncycastle.cms;

import org.bouncycastle.asn1.ASN1Set;

/* loaded from: classes41.dex */
public interface AuthAttributesProvider {
    ASN1Set getAuthAttributes();

    boolean isAead();
}
