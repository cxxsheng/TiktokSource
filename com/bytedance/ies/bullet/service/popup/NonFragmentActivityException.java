package com.bytedance.ies.bullet.service.popup;

/* loaded from: classes26.dex */
public final class NonFragmentActivityException extends Exception {
    public NonFragmentActivityException() {
        super("context must be FragmentActivity or it's child class");
    }
}
