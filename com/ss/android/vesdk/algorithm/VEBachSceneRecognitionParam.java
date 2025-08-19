package com.ss.android.vesdk.algorithm;

/* loaded from: classes30.dex */
public class VEBachSceneRecognitionParam extends VEBachAlgorithmParam {
    public String applicationName;
    public String modelPath;
    public RECONGNITION_TYPE sceneType;

    /* loaded from: classes43.dex */
    public enum RECONGNITION_TYPE {
        BABY,
        BEACH,
        BUILDING,
        CAR,
        CARTOON,
        CAT,
        DOG,
        FLOWER,
        FOOD,
        GROUP,
        HILL,
        INDOOR,
        LAKE,
        NIGHTSCAPE,
        SELFIE,
        SKY,
        STATUE,
        STREET,
        SUNSET,
        TEXT,
        TREE
    }

    public final String LIZ() {
        return this.applicationName;
    }

    public final RECONGNITION_TYPE LIZIZ() {
        return this.sceneType;
    }

    public final String getModelPath() {
        return this.modelPath;
    }

    public VEBachSceneRecognitionParam() {
        super(15, "SceneRecognition");
    }

    public void setApplicationName(String str) {
        this.applicationName = str;
    }

    public void setModelPath(String str) {
        this.modelPath = str;
    }

    public void setSceneType(RECONGNITION_TYPE recongnition_type) {
        this.sceneType = recongnition_type;
    }
}
