package com.ss.android.ugc.gamora.editor.v2.sticker.core;

import X.C694510R5y;
import X.InterfaceC730710Seg;
import X.InterfaceC733870Sjm;
import X.InterfaceC733880Sjn;
import X.InterfaceC733950Sju;
import X.InterfaceC741090SvQ;
import android.graphics.RectF;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import java.util.Objects;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public interface EditStickerAdaptApi extends InterfaceC730710Seg {
    void AX();

    MutableLiveData Ak();

    C694510R5y Br0();

    StickerEnvironmentConfig F41();

    RectF F91(boolean z);

    void Ga0(BaseSticker baseSticker, String str, StickerEventType stickerEventType);

    C694510R5y K71();

    boolean LJLJJLL();

    InterfaceC733950Sju M6(String str);

    boolean Mf0();

    void QW0(boolean z);

    C694510R5y Qi0();

    C694510R5y Ri0();

    C694510R5y Rt0();

    void SI0(String str);

    C694510R5y TI();

    C694510R5y U71();

    C694510R5y a70();

    InterfaceC733870Sjm hT0();

    C694510R5y iR();

    C694510R5y jo0();

    IEditPageEventsDelegate jy();

    void onStickerEvent(BaseSticker baseSticker, String str, StickerEventType stickerEventType);

    C694510R5y rO0();

    InterfaceC733880Sjn x60();

    void yL0(InterfaceC741090SvQ interfaceC741090SvQ);

    public static final class StickerEnvironmentConfig {
        public PageType LIZ;

        public StickerEnvironmentConfig() {
            this(0);
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class PageType {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ PageType[] $VALUES;
            public static final PageType COVER_CHANGE_PAGE;
            public static final PageType COVER_EDIT_PAGE;
            public static final PageType INFINI_EDIT_PAGE;
            public static final PageType INFINI_PUBLISH_PREVIEW_PAGE;
            public static final PageType VIDEO_COVER_EDIT_PAGE;
            public static final PageType VIDEO_EDIT_PAGE;
            public static final PageType VIDEO_RECORD_PAGE;

            public static EnumEntries<PageType> getEntries() {
                return $ENTRIES;
            }

            public static PageType[] values() {
                return (PageType[]) $VALUES.clone();
            }

            static {
                PageType pageType = new PageType("INFINI_PUBLISH_PREVIEW_PAGE", 0);
                INFINI_PUBLISH_PREVIEW_PAGE = pageType;
                PageType pageType2 = new PageType("INFINI_EDIT_PAGE", 1);
                INFINI_EDIT_PAGE = pageType2;
                PageType pageType3 = new PageType("VIDEO_RECORD_PAGE", 2);
                VIDEO_RECORD_PAGE = pageType3;
                PageType pageType4 = new PageType("VIDEO_EDIT_PAGE", 3);
                VIDEO_EDIT_PAGE = pageType4;
                PageType pageType5 = new PageType("COVER_EDIT_PAGE", 4);
                COVER_EDIT_PAGE = pageType5;
                PageType pageType6 = new PageType("COVER_CHANGE_PAGE", 5);
                COVER_CHANGE_PAGE = pageType6;
                PageType pageType7 = new PageType("VIDEO_COVER_EDIT_PAGE", 6);
                VIDEO_COVER_EDIT_PAGE = pageType7;
                PageType[] pageTypeArr = {pageType, pageType2, pageType3, pageType4, pageType5, pageType6, pageType7};
                $VALUES = pageTypeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(pageTypeArr);
            }

            public static PageType valueOf(String str) {
                return (PageType) Enum.valueOf(PageType.class, str);
            }

            public PageType(String str, int i) {
            }
        }

        public final boolean LIZ() {
            PageType pageType = this.LIZ;
            if (pageType != PageType.COVER_EDIT_PAGE && pageType != PageType.VIDEO_COVER_EDIT_PAGE) {
                return false;
            }
            return true;
        }

        public final boolean LIZIZ() {
            if (this.LIZ == PageType.VIDEO_RECORD_PAGE) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(this.LIZ);
        }

        public final String toString() {
            return CheckNpe.toStringFormat("EditStickerAdaptApi$StickerEnvironmentConfig:%s", this.LIZ);
        }

        public final boolean LIZJ() {
            PageType pageType = this.LIZ;
            if (pageType == PageType.INFINI_EDIT_PAGE || pageType == PageType.INFINI_PUBLISH_PREVIEW_PAGE || LIZ() || this.LIZ == PageType.COVER_CHANGE_PAGE) {
                return true;
            }
            return false;
        }

        public final void LIZLLL(PageType pageType) {
            Intrinsics.checkNotNullParameter(pageType, "<set-?>");
            this.LIZ = pageType;
        }

        public StickerEnvironmentConfig(PageType curPage) {
            Intrinsics.checkNotNullParameter(curPage, "curPage");
            this.LIZ = curPage;
        }

        public /* synthetic */ StickerEnvironmentConfig(int i) {
            this(PageType.VIDEO_EDIT_PAGE);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StickerEnvironmentConfig)) {
                return false;
            }
            return CheckNpe.checkEqual(new Object[]{((StickerEnvironmentConfig) obj).LIZ}, new Object[]{this.LIZ});
        }
    }

    public static final class WindowStateChangeEvent {
        public final WindowScrollState LIZ;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class WindowScrollDirection {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ WindowScrollDirection[] $VALUES;
            public static final WindowScrollDirection SCROLL_DIRECTION_LEFT;
            public static final WindowScrollDirection SCROLL_DIRECTION_NONE;
            public static final WindowScrollDirection SCROLL_DIRECTION_RIGHT;

            public static EnumEntries<WindowScrollDirection> getEntries() {
                return $ENTRIES;
            }

            public static WindowScrollDirection[] values() {
                return (WindowScrollDirection[]) $VALUES.clone();
            }

            static {
                WindowScrollDirection windowScrollDirection = new WindowScrollDirection("SCROLL_DIRECTION_NONE", 0);
                SCROLL_DIRECTION_NONE = windowScrollDirection;
                WindowScrollDirection windowScrollDirection2 = new WindowScrollDirection("SCROLL_DIRECTION_LEFT", 1);
                SCROLL_DIRECTION_LEFT = windowScrollDirection2;
                WindowScrollDirection windowScrollDirection3 = new WindowScrollDirection("SCROLL_DIRECTION_RIGHT", 2);
                SCROLL_DIRECTION_RIGHT = windowScrollDirection3;
                WindowScrollDirection[] windowScrollDirectionArr = {windowScrollDirection, windowScrollDirection2, windowScrollDirection3};
                $VALUES = windowScrollDirectionArr;
                $ENTRIES = EnumEntriesKt.enumEntries(windowScrollDirectionArr);
            }

            public static WindowScrollDirection valueOf(String str) {
                return (WindowScrollDirection) Enum.valueOf(WindowScrollDirection.class, str);
            }

            public WindowScrollDirection(String str, int i) {
            }
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class WindowScrollState {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ WindowScrollState[] $VALUES;
            public static final WindowScrollState SCROLL_STATE_DRAGGING;
            public static final WindowScrollState SCROLL_STATE_IDLE;
            public static final WindowScrollState SCROLL_STATE_SETTLING;
            public static final WindowScrollState SCROLL_STATE_UNKNOWN;

            public static EnumEntries<WindowScrollState> getEntries() {
                return $ENTRIES;
            }

            public static WindowScrollState[] values() {
                return (WindowScrollState[]) $VALUES.clone();
            }

            static {
                WindowScrollState windowScrollState = new WindowScrollState("SCROLL_STATE_IDLE", 0);
                SCROLL_STATE_IDLE = windowScrollState;
                WindowScrollState windowScrollState2 = new WindowScrollState("SCROLL_STATE_DRAGGING", 1);
                SCROLL_STATE_DRAGGING = windowScrollState2;
                WindowScrollState windowScrollState3 = new WindowScrollState("SCROLL_STATE_SETTLING", 2);
                SCROLL_STATE_SETTLING = windowScrollState3;
                WindowScrollState windowScrollState4 = new WindowScrollState("SCROLL_STATE_UNKNOWN", 3);
                SCROLL_STATE_UNKNOWN = windowScrollState4;
                WindowScrollState[] windowScrollStateArr = {windowScrollState, windowScrollState2, windowScrollState3, windowScrollState4};
                $VALUES = windowScrollStateArr;
                $ENTRIES = EnumEntriesKt.enumEntries(windowScrollStateArr);
            }

            public static WindowScrollState valueOf(String str) {
                return (WindowScrollState) Enum.valueOf(WindowScrollState.class, str);
            }

            public WindowScrollState(String str, int i) {
            }
        }

        public WindowStateChangeEvent(WindowScrollState state, WindowScrollDirection direction) {
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(direction, "direction");
            this.LIZ = state;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class StickerEventType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ StickerEventType[] $VALUES;
        public static final StickerEventType POSITION_CHANGE;
        public static final StickerEventType READ_TEXT;
        public static final StickerEventType SET_TIME;
        public static final StickerEventType STICKER_ADD;
        public static final StickerEventType STICKER_ADD_AND_LAYOUT;
        public static final StickerEventType STICKER_REMOVE;
        public static final StickerEventType STICKER_UPDATE;
        public static final StickerEventType TEXT_CHANGE;

        public static EnumEntries<StickerEventType> getEntries() {
            return $ENTRIES;
        }

        public static StickerEventType[] values() {
            return (StickerEventType[]) $VALUES.clone();
        }

        static {
            StickerEventType stickerEventType = new StickerEventType("STICKER_ADD", 0);
            STICKER_ADD = stickerEventType;
            StickerEventType stickerEventType2 = new StickerEventType("STICKER_ADD_AND_LAYOUT", 1);
            STICKER_ADD_AND_LAYOUT = stickerEventType2;
            StickerEventType stickerEventType3 = new StickerEventType("STICKER_REMOVE", 2);
            STICKER_REMOVE = stickerEventType3;
            StickerEventType stickerEventType4 = new StickerEventType("SET_TIME", 3);
            SET_TIME = stickerEventType4;
            StickerEventType stickerEventType5 = new StickerEventType("READ_TEXT", 4);
            READ_TEXT = stickerEventType5;
            StickerEventType stickerEventType6 = new StickerEventType("TEXT_CHANGE", 5);
            TEXT_CHANGE = stickerEventType6;
            StickerEventType stickerEventType7 = new StickerEventType("POSITION_CHANGE", 6);
            POSITION_CHANGE = stickerEventType7;
            StickerEventType stickerEventType8 = new StickerEventType("STICKER_UPDATE", 7);
            STICKER_UPDATE = stickerEventType8;
            StickerEventType[] stickerEventTypeArr = {stickerEventType, stickerEventType2, stickerEventType3, stickerEventType4, stickerEventType5, stickerEventType6, stickerEventType7, stickerEventType8};
            $VALUES = stickerEventTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stickerEventTypeArr);
        }

        public static StickerEventType valueOf(String str) {
            return (StickerEventType) Enum.valueOf(StickerEventType.class, str);
        }

        public StickerEventType(String str, int i) {
        }
    }
}
