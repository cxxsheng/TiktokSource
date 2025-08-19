package com.bytedance.bpea.basics;

/* loaded from: classes21.dex */
public interface CertChecker {
    CheckResult check(CertContext certContext);

    String name();
}
