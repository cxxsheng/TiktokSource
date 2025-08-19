package com.ss.android.ugc.aweme.shortvideo.ui.common.components.draftandpublish;

import X.C0TCD;
import X.C694510R5y;
import X.InterfaceC383470Ety;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes11.dex */
public interface DraftAndPublishApi extends InterfaceC383470Ety {
    void OM(SaveDraftFrom saveDraftFrom);

    C694510R5y T9();

    void U81(C0TCD c0tcd);

    void WX0();

    int a10();

    void cancelPrePublish(String str);

    boolean isPublishing();

    void xj0(PublishFrom publishFrom);

    String y50();

    void zI(PublishFrom publishFrom);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes2.dex */
    public static final class SaveDraftFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SaveDraftFrom[] $VALUES;
        public static final SaveDraftFrom PUBLISH_ERROR;
        public static final SaveDraftFrom USER;
        public final String uniqueName;

        public static EnumEntries<SaveDraftFrom> getEntries() {
            return $ENTRIES;
        }

        public final String getUniqueName() {
            return this.uniqueName;
        }

        public static SaveDraftFrom[] values() {
            return (SaveDraftFrom[]) $VALUES.clone();
        }

        public final DraftSaveFrom toDraftSaveFrom() {
            if (this == USER) {
                return DraftSaveFrom.CLICK_SAVE_IN_INFINI_PUBLISH;
            }
            return DraftSaveFrom.PUBLISH_ELIGIBLE_CHECK;
        }

        static {
            SaveDraftFrom saveDraftFrom = new SaveDraftFrom("USER", 0, "user");
            USER = saveDraftFrom;
            SaveDraftFrom saveDraftFrom2 = new SaveDraftFrom("PUBLISH_ERROR", 1, "publish_error");
            PUBLISH_ERROR = saveDraftFrom2;
            SaveDraftFrom[] saveDraftFromArr = {saveDraftFrom, saveDraftFrom2};
            $VALUES = saveDraftFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(saveDraftFromArr);
        }

        public static SaveDraftFrom valueOf(String str) {
            return (SaveDraftFrom) Enum.valueOf(SaveDraftFrom.class, str);
        }

        public SaveDraftFrom(String str, int i, String str2) {
            this.uniqueName = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EventType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EventType[] $VALUES;
        public static final EventType ON_PRE_PUBLISH_FAIL;
        public static final EventType ON_PRE_PUBLISH_START;
        public static final EventType ON_PUBLISH_START;
        public static final EventType ON_QUICK_PUBLISH_START;
        public static final EventType ON_SAVE_DRAFT_DONE;

        public static EnumEntries<EventType> getEntries() {
            return $ENTRIES;
        }

        public static EventType[] values() {
            return (EventType[]) $VALUES.clone();
        }

        static {
            EventType eventType = new EventType("ON_PRE_PUBLISH_START", 0);
            ON_PRE_PUBLISH_START = eventType;
            EventType eventType2 = new EventType("ON_PRE_PUBLISH_FAIL", 1);
            ON_PRE_PUBLISH_FAIL = eventType2;
            EventType eventType3 = new EventType("ON_PUBLISH_START", 2);
            ON_PUBLISH_START = eventType3;
            EventType eventType4 = new EventType("ON_QUICK_PUBLISH_START", 3);
            ON_QUICK_PUBLISH_START = eventType4;
            EventType eventType5 = new EventType("ON_SAVE_DRAFT_DONE", 4);
            ON_SAVE_DRAFT_DONE = eventType5;
            EventType[] eventTypeArr = {eventType, eventType2, eventType3, eventType4, eventType5};
            $VALUES = eventTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(eventTypeArr);
        }

        public static EventType valueOf(String str) {
            return (EventType) Enum.valueOf(EventType.class, str);
        }

        public EventType(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PublishFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PublishFrom[] $VALUES;
        public static final PublishFrom ACTION_BAR;
        public static final PublishFrom BOTTOM_BAR;
        public static final PublishFrom BOTTOM_BAR_FRIENDS_DAILY;
        public static final PublishFrom BOTTOM_BAR_SCHOOL_CIRCLE;
        public static final PublishFrom NONE;
        public static final PublishFrom PREVIEW_PAGE;
        public static final PublishFrom SKIP_EDIT_PAGE;

        public static EnumEntries<PublishFrom> getEntries() {
            return $ENTRIES;
        }

        public static PublishFrom[] values() {
            return (PublishFrom[]) $VALUES.clone();
        }

        static {
            PublishFrom publishFrom = new PublishFrom("BOTTOM_BAR", 0);
            BOTTOM_BAR = publishFrom;
            PublishFrom publishFrom2 = new PublishFrom("BOTTOM_BAR_SCHOOL_CIRCLE", 1);
            BOTTOM_BAR_SCHOOL_CIRCLE = publishFrom2;
            PublishFrom publishFrom3 = new PublishFrom("BOTTOM_BAR_FRIENDS_DAILY", 2);
            BOTTOM_BAR_FRIENDS_DAILY = publishFrom3;
            PublishFrom publishFrom4 = new PublishFrom("ACTION_BAR", 3);
            ACTION_BAR = publishFrom4;
            PublishFrom publishFrom5 = new PublishFrom("PREVIEW_PAGE", 4);
            PREVIEW_PAGE = publishFrom5;
            PublishFrom publishFrom6 = new PublishFrom("SKIP_EDIT_PAGE", 5);
            SKIP_EDIT_PAGE = publishFrom6;
            PublishFrom publishFrom7 = new PublishFrom("NONE", 6);
            NONE = publishFrom7;
            PublishFrom[] publishFromArr = {publishFrom, publishFrom2, publishFrom3, publishFrom4, publishFrom5, publishFrom6, publishFrom7};
            $VALUES = publishFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(publishFromArr);
        }

        public static PublishFrom valueOf(String str) {
            return (PublishFrom) Enum.valueOf(PublishFrom.class, str);
        }

        public PublishFrom(String str, int i) {
        }
    }
}
