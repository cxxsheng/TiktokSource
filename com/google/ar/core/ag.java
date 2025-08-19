package com.google.ar.core;

/* loaded from: classes30.dex */
public enum ag {
    BASE_TRACKABLE(Trackable.class, 1095893248),
    UNKNOWN_TO_JAVA(null, -1),
    PLANE(Plane.class, 1095893249),
    POINT(Point.class, 1095893250),
    AUGMENTED_IMAGE(AugmentedImage.class, 1095893252),
    FACE(AugmentedFace.class, 1095893253),
    DEPTH_POINT(DepthPoint.class, 1095893265),
    INSTANT_PLACEMENT_POINT(InstantPlacementPoint.class, 1095893266);

    public final int i;
    public final Class<?> j;

    public static ag a(Class<? extends Trackable> cls) {
        for (ag agVar : values()) {
            Class<?> cls2 = agVar.j;
            if (cls2 != null && cls2.equals(cls)) {
                return agVar;
            }
        }
        return UNKNOWN_TO_JAVA;
    }

    ag(Class cls, int i) {
        this.i = i;
        this.j = cls;
    }
}
