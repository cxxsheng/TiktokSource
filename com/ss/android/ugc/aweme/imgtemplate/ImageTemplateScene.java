package com.ss.android.ugc.aweme.imgtemplate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class ImageTemplateScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ImageTemplateScene[] $VALUES;
    public static final ImageTemplateScene COVER;
    public static final ImageTemplateScene IMAGE;
    public static final ImageTemplateScene IMAGE_EFFECT;
    public static final ImageTemplateScene NEW_COVER;
    public static final ImageTemplateScene NONE;
    public int value;

    public static EnumEntries<ImageTemplateScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ImageTemplateScene[] values() {
        return (ImageTemplateScene[]) $VALUES.clone();
    }

    static {
        ImageTemplateScene imageTemplateScene = new ImageTemplateScene("IMAGE", 0, 0);
        IMAGE = imageTemplateScene;
        ImageTemplateScene imageTemplateScene2 = new ImageTemplateScene("COVER", 1, 1);
        COVER = imageTemplateScene2;
        ImageTemplateScene imageTemplateScene3 = new ImageTemplateScene("NEW_COVER", 2, 2);
        NEW_COVER = imageTemplateScene3;
        ImageTemplateScene imageTemplateScene4 = new ImageTemplateScene("IMAGE_EFFECT", 3, 4);
        IMAGE_EFFECT = imageTemplateScene4;
        ImageTemplateScene imageTemplateScene5 = new ImageTemplateScene("NONE", 4, -1);
        NONE = imageTemplateScene5;
        ImageTemplateScene[] imageTemplateSceneArr = {imageTemplateScene, imageTemplateScene2, imageTemplateScene3, imageTemplateScene4, imageTemplateScene5};
        $VALUES = imageTemplateSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(imageTemplateSceneArr);
    }

    public final void setValue(int i) {
        this.value = i;
    }

    public static ImageTemplateScene valueOf(String str) {
        return (ImageTemplateScene) Enum.valueOf(ImageTemplateScene.class, str);
    }

    public ImageTemplateScene(String str, int i, int i2) {
        this.value = i2;
    }
}
