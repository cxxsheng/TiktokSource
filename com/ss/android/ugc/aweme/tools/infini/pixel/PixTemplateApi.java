package com.ss.android.ugc.aweme.tools.infini.pixel;

import X.InterfaceC383470Ety;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes11.dex */
public interface PixTemplateApi extends InterfaceC383470Ety {
    void OL(TemplateScene templateScene, ArrayList<TrackChangeInfo> arrayList, String str, Function0<Unit> function0);

    void aN(TemplateScene templateScene, String str, Function0<Unit> function0);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes10.dex */
    public static final class TemplateScene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TemplateScene[] $VALUES;
        public static final TemplateScene DEPRECATED;
        public static final TemplateScene MEMORISE_AUTO_FILM;
        public static final TemplateScene PHOTO_NOTE_EDIT;
        public static final TemplateScene VIDEO_ALBUM_AUTO_FILM;
        public static final TemplateScene VIDEO_MULTI_PHOTO;
        public static final TemplateScene VIDEO_MULTI_VIDEO;
        public static final TemplateScene VIDEO_SLIDE_BAR;
        public final String uniqueName;

        public static EnumEntries<TemplateScene> getEntries() {
            return $ENTRIES;
        }

        public final String getUniqueName() {
            return this.uniqueName;
        }

        public static TemplateScene[] values() {
            return (TemplateScene[]) $VALUES.clone();
        }

        static {
            TemplateScene templateScene = new TemplateScene("VIDEO_SLIDE_BAR", 0, "video_slide_bar");
            VIDEO_SLIDE_BAR = templateScene;
            TemplateScene templateScene2 = new TemplateScene("VIDEO_ALBUM_AUTO_FILM", 1, "video_album_auto_film");
            VIDEO_ALBUM_AUTO_FILM = templateScene2;
            TemplateScene templateScene3 = new TemplateScene("VIDEO_MULTI_PHOTO", 2, "video_multi_photo");
            VIDEO_MULTI_PHOTO = templateScene3;
            TemplateScene templateScene4 = new TemplateScene("VIDEO_MULTI_VIDEO", 3, "video_multi_video");
            VIDEO_MULTI_VIDEO = templateScene4;
            TemplateScene templateScene5 = new TemplateScene("PHOTO_NOTE_EDIT", 4, "photo_note_edit");
            PHOTO_NOTE_EDIT = templateScene5;
            TemplateScene templateScene6 = new TemplateScene("DEPRECATED", 5, "deprecated");
            DEPRECATED = templateScene6;
            TemplateScene templateScene7 = new TemplateScene("MEMORISE_AUTO_FILM", 6, "memorise_auto_film");
            MEMORISE_AUTO_FILM = templateScene7;
            TemplateScene[] templateSceneArr = {templateScene, templateScene2, templateScene3, templateScene4, templateScene5, templateScene6, templateScene7};
            $VALUES = templateSceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(templateSceneArr);
        }

        public static TemplateScene valueOf(String str) {
            return (TemplateScene) Enum.valueOf(TemplateScene.class, str);
        }

        public TemplateScene(String str, int i, String str2) {
            this.uniqueName = str2;
        }
    }
}
