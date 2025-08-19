package com.ss.android.ugc.gamora.editor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public class NextStepType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NextStepType[] $VALUES;
    public static final NextStepType CHOOSE_COVER;
    public static final NextStepType IM_CAMERA_SEND_MEDIA_WITHOUT_PUBLISH;
    public static final NextStepType IM_CAMERA_SEND_MEDIA_WITH_PUBLISH;
    public static final NextStepType JUST_SAVE_IMAGE_TO_LOCAL;
    public static final NextStepType JUST_SAVE_VIDEO_TO_LOCAL;
    public static final NextStepType NORMAL_PUBLISH;
    public static final NextStepType RED_PACKET_SAVE_DRAFT;
    public static final NextStepType SAVE_AND_QUIT_FOR_DRAFT;
    public static final NextStepType SAVE_DRAFT;
    public static final NextStepType SAVE_DRAFT_IN_BEGGING_FOR_STAY_EDIT;
    public static final NextStepType SAVE_EDIT_FOR_DRAFT;
    public static final NextStepType SHORT_CUT_PUBLISH;
    public boolean asStory;

    public static EnumEntries<NextStepType> getEntries() {
        return $ENTRIES;
    }

    public boolean isPublish() {
        return false;
    }

    public boolean getAsStory() {
        return this.asStory;
    }

    public static NextStepType[] values() {
        return (NextStepType[]) $VALUES.clone();
    }

    static {
        NextStepType nextStepType = new NextStepType("NORMAL_PUBLISH", 0) { // from class: com.ss.android.ugc.gamora.editor.NextStepType.NORMAL_PUBLISH
            @Override // com.ss.android.ugc.gamora.editor.NextStepType
            public boolean isPublish() {
                return true;
            }
        };
        NORMAL_PUBLISH = nextStepType;
        NextStepType nextStepType2 = new NextStepType("SHORT_CUT_PUBLISH", 1) { // from class: com.ss.android.ugc.gamora.editor.NextStepType.SHORT_CUT_PUBLISH
            public boolean asStory = true;

            @Override // com.ss.android.ugc.gamora.editor.NextStepType
            public boolean isPublish() {
                return true;
            }

            @Override // com.ss.android.ugc.gamora.editor.NextStepType
            public boolean getAsStory() {
                return this.asStory;
            }

            @Override // com.ss.android.ugc.gamora.editor.NextStepType
            public void setAsStory(boolean z) {
                this.asStory = z;
            }
        };
        SHORT_CUT_PUBLISH = nextStepType2;
        NextStepType nextStepType3 = new NextStepType("SAVE_DRAFT", 2);
        SAVE_DRAFT = nextStepType3;
        NextStepType nextStepType4 = new NextStepType("SAVE_DRAFT_IN_BEGGING_FOR_STAY_EDIT", 3);
        SAVE_DRAFT_IN_BEGGING_FOR_STAY_EDIT = nextStepType4;
        NextStepType nextStepType5 = new NextStepType("RED_PACKET_SAVE_DRAFT", 4);
        RED_PACKET_SAVE_DRAFT = nextStepType5;
        NextStepType nextStepType6 = new NextStepType("JUST_SAVE_VIDEO_TO_LOCAL", 5);
        JUST_SAVE_VIDEO_TO_LOCAL = nextStepType6;
        NextStepType nextStepType7 = new NextStepType("JUST_SAVE_IMAGE_TO_LOCAL", 6);
        JUST_SAVE_IMAGE_TO_LOCAL = nextStepType7;
        NextStepType nextStepType8 = new NextStepType("SAVE_AND_QUIT_FOR_DRAFT", 7);
        SAVE_AND_QUIT_FOR_DRAFT = nextStepType8;
        NextStepType nextStepType9 = new NextStepType("SAVE_EDIT_FOR_DRAFT", 8);
        SAVE_EDIT_FOR_DRAFT = nextStepType9;
        NextStepType nextStepType10 = new NextStepType("IM_CAMERA_SEND_MEDIA_WITH_PUBLISH", 9) { // from class: com.ss.android.ugc.gamora.editor.NextStepType.IM_CAMERA_SEND_MEDIA_WITH_PUBLISH
            @Override // com.ss.android.ugc.gamora.editor.NextStepType
            public boolean isPublish() {
                return true;
            }
        };
        IM_CAMERA_SEND_MEDIA_WITH_PUBLISH = nextStepType10;
        NextStepType nextStepType11 = new NextStepType("IM_CAMERA_SEND_MEDIA_WITHOUT_PUBLISH", 10);
        IM_CAMERA_SEND_MEDIA_WITHOUT_PUBLISH = nextStepType11;
        NextStepType nextStepType12 = new NextStepType("CHOOSE_COVER", 11);
        CHOOSE_COVER = nextStepType12;
        NextStepType[] nextStepTypeArr = {nextStepType, nextStepType2, nextStepType3, nextStepType4, nextStepType5, nextStepType6, nextStepType7, nextStepType8, nextStepType9, nextStepType10, nextStepType11, nextStepType12};
        $VALUES = nextStepTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nextStepTypeArr);
    }

    public void setAsStory(boolean z) {
        this.asStory = z;
    }

    public static NextStepType valueOf(String str) {
        return (NextStepType) Enum.valueOf(NextStepType.class, str);
    }

    public NextStepType(String str, int i) {
    }

    public NextStepType(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
    }
}
