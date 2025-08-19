package com.squareup.wire;

/* loaded from: classes21.dex */
public @interface WireField {
    String adapter();

    String keyAdapter() default "";

    Label label() default Label.OPTIONAL;

    boolean redacted() default false;

    int tag();

    public enum Label {
        REQUIRED,
        OPTIONAL,
        REPEATED,
        ONE_OF,
        PACKED;

        public boolean isOneOf() {
            if (this == ONE_OF) {
                return true;
            }
            return false;
        }

        public boolean isPacked() {
            if (this == PACKED) {
                return true;
            }
            return false;
        }

        public boolean isRepeated() {
            if (this != REPEATED && this != PACKED) {
                return false;
            }
            return true;
        }
    }
}
