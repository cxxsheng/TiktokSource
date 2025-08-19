package com.ss.android.ugc.aweme.shortvideo.xbiz;

import X.C0UTX;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import java.util.ArrayList;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public abstract class XBizEvent {
    public final transient String LIZ;
    public final transient C0UTX LIZIZ = new C0UTX(0);

    /* loaded from: classes42.dex */
    public static abstract class CoreEvent extends XBizEvent {
        public final BaseShortVideoContext LIZJ;
        public final FromPage LIZLLL;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class FromPage {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ FromPage[] $VALUES;
            public static final FromPage EDIT_PAGE;
            public static final FromPage LEGACY_CREATION;
            public static final FromPage PUBLISH_END;
            public static final FromPage PUBLISH_PAGE;
            public final int page;

            public static EnumEntries<FromPage> getEntries() {
                return $ENTRIES;
            }

            public final int getPage() {
                return this.page;
            }

            public static FromPage[] values() {
                return (FromPage[]) $VALUES.clone();
            }

            static {
                FromPage fromPage = new FromPage("EDIT_PAGE", 0, 1);
                EDIT_PAGE = fromPage;
                FromPage fromPage2 = new FromPage("PUBLISH_PAGE", 1, 2);
                PUBLISH_PAGE = fromPage2;
                FromPage fromPage3 = new FromPage("PUBLISH_END", 2, 3);
                PUBLISH_END = fromPage3;
                FromPage fromPage4 = new FromPage("LEGACY_CREATION", 3, 4);
                LEGACY_CREATION = fromPage4;
                FromPage[] fromPageArr = {fromPage, fromPage2, fromPage3, fromPage4};
                $VALUES = fromPageArr;
                $ENTRIES = EnumEntriesKt.enumEntries(fromPageArr);
            }

            public static FromPage valueOf(String str) {
                return (FromPage) Enum.valueOf(FromPage.class, str);
            }

            public FromPage(String str, int i, int i2) {
                this.page = i2;
            }
        }

        public CoreEvent(String str, BaseShortVideoContext baseShortVideoContext, FromPage fromPage) {
            super(str);
            this.LIZJ = baseShortVideoContext;
            this.LIZLLL = fromPage;
        }
    }

    /* loaded from: classes11.dex */
    public static final class EditEffectEvent extends XBizEvent {
        public final ArrayList<String> LIZJ;
        public final boolean LIZLLL;
        public final FromType LJ;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class FromType {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ FromType[] $VALUES;
            public static final FromType AI;
            public static final FromType Effect;
            public static final FromType UNCLASSIFIED;
            public final int type;

            public static EnumEntries<FromType> getEntries() {
                return $ENTRIES;
            }

            public final int getType() {
                return this.type;
            }

            public static FromType[] values() {
                return (FromType[]) $VALUES.clone();
            }

            static {
                FromType fromType = new FromType("UNCLASSIFIED", 0, 0);
                UNCLASSIFIED = fromType;
                FromType fromType2 = new FromType("Effect", 1, 1);
                Effect = fromType2;
                FromType fromType3 = new FromType("AI", 2, 2);
                AI = fromType3;
                FromType[] fromTypeArr = {fromType, fromType2, fromType3};
                $VALUES = fromTypeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(fromTypeArr);
            }

            public static FromType valueOf(String str) {
                return (FromType) Enum.valueOf(FromType.class, str);
            }

            public FromType(String str, int i, int i2) {
                this.type = i2;
            }
        }

        public /* synthetic */ EditEffectEvent(String str, ArrayList arrayList, boolean z) {
            this(str, arrayList, z, FromType.Effect);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public EditEffectEvent(String creationId, ArrayList<String> ids, boolean z, FromType fromType) {
            super(creationId);
            Intrinsics.checkNotNullParameter(creationId, "creationId");
            Intrinsics.checkNotNullParameter(ids, "ids");
            Intrinsics.checkNotNullParameter(fromType, "fromType");
            this.LIZJ = ids;
            this.LIZLLL = z;
            this.LJ = fromType;
        }
    }

    /* loaded from: classes33.dex */
    public static abstract class EditTemplateEvent extends XBizEvent {
        public final ArrayList<String> LIZJ;
        public final boolean LIZLLL;
        public final FromType LJ;

        public EditTemplateEvent() {
            throw null;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class FromType {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ FromType[] $VALUES;
            public static final FromType IMAGES_CUTSAME;
            public static final FromType NOTE_TEMPLATE;
            public static final FromType ORIGINAL_CUTSAME;
            public final int type;

            public static EnumEntries<FromType> getEntries() {
                return $ENTRIES;
            }

            public final int getType() {
                return this.type;
            }

            public static FromType[] values() {
                return (FromType[]) $VALUES.clone();
            }

            static {
                FromType fromType = new FromType("ORIGINAL_CUTSAME", 0, 1);
                ORIGINAL_CUTSAME = fromType;
                FromType fromType2 = new FromType("IMAGES_CUTSAME", 1, 2);
                IMAGES_CUTSAME = fromType2;
                FromType fromType3 = new FromType("NOTE_TEMPLATE", 2, 3);
                NOTE_TEMPLATE = fromType3;
                FromType[] fromTypeArr = {fromType, fromType2, fromType3};
                $VALUES = fromTypeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(fromTypeArr);
            }

            public static FromType valueOf(String str) {
                return (FromType) Enum.valueOf(FromType.class, str);
            }

            public FromType(String str, int i, int i2) {
                this.type = i2;
            }
        }

        public EditTemplateEvent(String str, ArrayList arrayList, boolean z, FromType fromType) {
            super(str);
            this.LIZJ = arrayList;
            this.LIZLLL = z;
            this.LJ = fromType;
        }
    }

    public static abstract class FileEvent extends XBizEvent {

        public static final class ShootFileEvent extends FileEvent {
            public final ArrayList<String> LIZJ;
            public final FileType LIZLLL;
            public final String LJ;
            public final String LJFF;
            public boolean LJI;
            public boolean LJII;

            /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
            /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
            /* loaded from: classes9.dex */
            public static final class FileType {
                public static final /* synthetic */ EnumEntries $ENTRIES;
                public static final /* synthetic */ FileType[] $VALUES;
                public static final FileType LIVE_PHOTO;
                public static final FileType PHOTO;
                public static final FileType UNKNOWN;
                public static final FileType VIDEO;
                public final int type;

                public static EnumEntries<FileType> getEntries() {
                    return $ENTRIES;
                }

                public final int getType() {
                    return this.type;
                }

                public static FileType[] values() {
                    return (FileType[]) $VALUES.clone();
                }

                static {
                    FileType fileType = new FileType("UNKNOWN", 0, 0);
                    UNKNOWN = fileType;
                    FileType fileType2 = new FileType("VIDEO", 1, 1);
                    VIDEO = fileType2;
                    FileType fileType3 = new FileType("PHOTO", 2, 2);
                    PHOTO = fileType3;
                    FileType fileType4 = new FileType("LIVE_PHOTO", 3, 3);
                    LIVE_PHOTO = fileType4;
                    FileType[] fileTypeArr = {fileType, fileType2, fileType3, fileType4};
                    $VALUES = fileTypeArr;
                    $ENTRIES = EnumEntriesKt.enumEntries(fileTypeArr);
                }

                public static FileType valueOf(String str) {
                    return (FileType) Enum.valueOf(FileType.class, str);
                }

                public FileType(String str, int i, int i2) {
                    this.type = i2;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ShootFileEvent(String creationId, ArrayList paths, FileType fileType, String str, String str2) {
                super(creationId);
                Intrinsics.checkNotNullParameter(creationId, "creationId");
                Intrinsics.checkNotNullParameter(paths, "paths");
                Intrinsics.checkNotNullParameter(fileType, "fileType");
                this.LIZJ = paths;
                this.LIZLLL = fileType;
                this.LJ = str;
                this.LJFF = str2;
            }
        }

        public FileEvent() {
            throw null;
        }

        public FileEvent(String str) {
            super(str);
        }
    }

    public XBizEvent(String str) {
        this.LIZ = str;
    }
}
