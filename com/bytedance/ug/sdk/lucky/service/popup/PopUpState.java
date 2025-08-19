package com.bytedance.ug.sdk.lucky.service.popup;

/* loaded from: classes41.dex */
public abstract class PopUpState {

    public static final class Blocking extends PopUpState {
        public Blocking() {
            super(0);
        }
    }

    public static final class Optional extends PopUpState {
        public static final Optional LIZ = new Optional();

        public Optional() {
            super(0);
        }
    }

    public static final class Safe extends PopUpState {
        public static final Safe LIZ = new Safe();

        public Safe() {
            super(0);
        }
    }

    public static final class Unsafe extends PopUpState {
        public static final Unsafe LIZ = new Unsafe();

        public Unsafe() {
            super(0);
        }
    }

    public PopUpState() {
    }

    public /* synthetic */ PopUpState(int i) {
        this();
    }
}
