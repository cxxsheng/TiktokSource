package com.ss.android.ugc.aweme.sticker.flash_mob;

import X.C1AAI;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class FlashMobRecScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FlashMobRecScene[] $VALUES;
    public static final FlashMobRecScene FLASH_MOB_EDIT_SCENE;
    public static final FlashMobRecScene TEXT_STICKER_EDIT_PANEL;
    public static final FlashMobRecScene VIDEO_EDIT_PAGE;
    public final String scene;

    public static EnumEntries<FlashMobRecScene> getEntries() {
        return $ENTRIES;
    }

    public final Void defaultNull() {
        return null;
    }

    public final String getScene() {
        return this.scene;
    }

    /* renamed from: com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobRecScene$whenBranch$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0 {
        public AnonymousClass1(Object obj) {
            super(0, obj, FlashMobRecScene.class, "defaultNull", "defaultNull()Ljava/lang/Void;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Void invoke() {
            return ((FlashMobRecScene) this.receiver).defaultNull();
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobRecScene$whenBranch$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0 {
        public AnonymousClass2(Object obj) {
            super(0, obj, FlashMobRecScene.class, "defaultNull", "defaultNull()Ljava/lang/Void;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Void invoke() {
            return ((FlashMobRecScene) this.receiver).defaultNull();
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobRecScene$whenBranch$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0 {
        public AnonymousClass3(Object obj) {
            super(0, obj, FlashMobRecScene.class, "defaultNull", "defaultNull()Ljava/lang/Void;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Void invoke() {
            return ((FlashMobRecScene) this.receiver).defaultNull();
        }
    }

    public static FlashMobRecScene[] values() {
        return (FlashMobRecScene[]) $VALUES.clone();
    }

    static {
        FlashMobRecScene flashMobRecScene = new FlashMobRecScene("FLASH_MOB_EDIT_SCENE", 0, "flash_mob_edit_page");
        FLASH_MOB_EDIT_SCENE = flashMobRecScene;
        FlashMobRecScene flashMobRecScene2 = new FlashMobRecScene("TEXT_STICKER_EDIT_PANEL", 1, "text_entrance");
        TEXT_STICKER_EDIT_PANEL = flashMobRecScene2;
        FlashMobRecScene flashMobRecScene3 = new FlashMobRecScene("VIDEO_EDIT_PAGE", 2, "video_edit_page");
        VIDEO_EDIT_PAGE = flashMobRecScene3;
        FlashMobRecScene[] flashMobRecSceneArr = {flashMobRecScene, flashMobRecScene2, flashMobRecScene3};
        $VALUES = flashMobRecSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(flashMobRecSceneArr);
    }

    public static FlashMobRecScene valueOf(String str) {
        return (FlashMobRecScene) Enum.valueOf(FlashMobRecScene.class, str);
    }

    public FlashMobRecScene(String str, int i, String str2) {
        this.scene = str2;
    }

    public final /* synthetic */ <T> T whenBranch(Function0<? extends T> flashMob, Function0<? extends T> textPanel, Function0<? extends T> videoEditPage) {
        Intrinsics.checkNotNullParameter(flashMob, "flashMob");
        Intrinsics.checkNotNullParameter(textPanel, "textPanel");
        Intrinsics.checkNotNullParameter(videoEditPage, "videoEditPage");
        int i = C1AAI.LIZ[ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return videoEditPage.invoke();
                }
                throw new NoWhenBranchMatchedException();
            }
            return textPanel.invoke();
        }
        return flashMob.invoke();
    }
}
