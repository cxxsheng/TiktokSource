package com.bytedance.salamander.anniex;

/* loaded from: classes49.dex */
public enum ClientComponent {
    View(0),
    Activity(1),
    DialogFragment(2),
    Fragment(3);

    public final long value;

    public final long getValue() {
        return this.value;
    }

    ClientComponent(long j) {
        this.value = j;
    }
}
