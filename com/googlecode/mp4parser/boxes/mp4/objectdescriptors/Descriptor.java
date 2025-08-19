package com.googlecode.mp4parser.boxes.mp4.objectdescriptors;

/* loaded from: classes41.dex */
public @interface Descriptor {
    int objectTypeIndication() default -1;

    int[] tags();
}
