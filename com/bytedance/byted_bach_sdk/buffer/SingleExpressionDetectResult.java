package com.bytedance.byted_bach_sdk.buffer;

import java.util.Vector;

/* loaded from: classes49.dex */
public class SingleExpressionDetectResult {
    public float age;
    public float attractive;
    public float boy_prob;
    public Vector<Float> exp_probs;
    public float happy_score;
    public float quality;
    public float real_face_prob;
    public int ID = -1;
    public FaceGender gender = FaceGender.UNKNOWN;
    public FaceExpression exp_type = FaceExpression.UNKNOWN;

    /* loaded from: classes42.dex */
    public enum FaceExpression {
        ANGRY,
        DISGUST,
        FEAR,
        HAPPY,
        SAD,
        SURPRISE,
        NEUTRAL,
        NUM_EXPRESSION,
        UNKNOWN
    }

    /* loaded from: classes39.dex */
    public enum FaceGender {
        MALE,
        FEMALE,
        UNKNOWN
    }
}
