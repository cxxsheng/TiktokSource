package com.ss.android.ugc.aweme.closefriends.moment3.feed.model.post;

import X.InterfaceC1400720mRf;
import X.InterfaceC1401270mSY;
import X.InterfaceC1402750mUw;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes24.dex */
public interface IMomentPost extends InterfaceC1400720mRf, InterfaceC1401270mSY, InterfaceC1402750mUw, IMomentPublishState {
    String LJFF();

    void LJIIIZ(int i);

    String LJIILIIL();

    boolean LJIILJJIL();

    int LJIJJ();

    UPLOAD_SOURCE LJIL();

    User author();

    String authorId();

    String id();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SCENE {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SCENE[] $VALUES;
        public static final SCENE HIGH_RES;
        public static final SCENE LOW_RES;

        public static EnumEntries<SCENE> getEntries() {
            return $ENTRIES;
        }

        public static SCENE[] values() {
            return (SCENE[]) $VALUES.clone();
        }

        static {
            SCENE scene = new SCENE("HIGH_RES", 0);
            HIGH_RES = scene;
            SCENE scene2 = new SCENE("LOW_RES", 1);
            LOW_RES = scene2;
            SCENE[] sceneArr = {scene, scene2};
            $VALUES = sceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sceneArr);
        }

        public static SCENE valueOf(String str) {
            return (SCENE) Enum.valueOf(SCENE.class, str);
        }

        public SCENE(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes42.dex */
    public static final class UPLOAD_SOURCE {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UPLOAD_SOURCE[] $VALUES;
        public static final UPLOAD_SOURCE FROM_ALBUM;
        public static final UPLOAD_SOURCE OTHER;
        public static final UPLOAD_SOURCE SHOOT;

        public static EnumEntries<UPLOAD_SOURCE> getEntries() {
            return $ENTRIES;
        }

        public static UPLOAD_SOURCE[] values() {
            return (UPLOAD_SOURCE[]) $VALUES.clone();
        }

        static {
            UPLOAD_SOURCE upload_source = new UPLOAD_SOURCE("FROM_ALBUM", 0);
            FROM_ALBUM = upload_source;
            UPLOAD_SOURCE upload_source2 = new UPLOAD_SOURCE("SHOOT", 1);
            SHOOT = upload_source2;
            UPLOAD_SOURCE upload_source3 = new UPLOAD_SOURCE("OTHER", 2);
            OTHER = upload_source3;
            UPLOAD_SOURCE[] upload_sourceArr = {upload_source, upload_source2, upload_source3};
            $VALUES = upload_sourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(upload_sourceArr);
        }

        public static UPLOAD_SOURCE valueOf(String str) {
            return (UPLOAD_SOURCE) Enum.valueOf(UPLOAD_SOURCE.class, str);
        }

        public UPLOAD_SOURCE(String str, int i) {
        }
    }
}
