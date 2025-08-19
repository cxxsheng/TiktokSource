package com.ss.android.ugc.aweme.sticker;

import X.C692300Qyv;
import X.C737920SqJ;
import X.InterfaceC383470Ety;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Deprecated(message = "代理给 DTextStickerEditApiV2")
/* loaded from: classes10.dex */
public interface ADVEditorTextStickerEditorApi extends InterfaceC383470Ety {
    @Deprecated(message = "内部逻辑已经转移到 InfiniEditTextPanelBottomAreaComponent")
    void Gs0(TextStickerV2 textStickerV2);

    @Deprecated(message = "")
    boolean IA0(TextStickerV2 textStickerV2);

    @Deprecated(message = "代理给 DTextStickerEditApiV2")
    void Tu0(HideEditorFrom hideEditorFrom);

    @Deprecated(message = "代理给 DTextStickerEditApiV2")
    void h81(ShowEditorFrom showEditorFrom, C737920SqJ c737920SqJ, TextStickerV2 textStickerV2, String str);

    @Deprecated(message = "内部逻辑已经转移到 ADVEditorStickerComponent")
    void iF0(TextStickerV2 textStickerV2);

    C692300Qyv isShowing();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class HideEditorFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ HideEditorFrom[] $VALUES;
        public static final HideEditorFrom CLICK_BACK;
        public static final HideEditorFrom CLICK_COMPLETE;
        public static final HideEditorFrom DELETE_STICKER;
        public static final HideEditorFrom KEYBOARD_HIDE;
        public static final HideEditorFrom TOUCH_OUTSIDE;

        public static EnumEntries<HideEditorFrom> getEntries() {
            return $ENTRIES;
        }

        public static HideEditorFrom[] values() {
            return (HideEditorFrom[]) $VALUES.clone();
        }

        static {
            HideEditorFrom hideEditorFrom = new HideEditorFrom("CLICK_COMPLETE", 0);
            CLICK_COMPLETE = hideEditorFrom;
            HideEditorFrom hideEditorFrom2 = new HideEditorFrom("TOUCH_OUTSIDE", 1);
            TOUCH_OUTSIDE = hideEditorFrom2;
            HideEditorFrom hideEditorFrom3 = new HideEditorFrom("KEYBOARD_HIDE", 2);
            KEYBOARD_HIDE = hideEditorFrom3;
            HideEditorFrom hideEditorFrom4 = new HideEditorFrom("CLICK_BACK", 3);
            CLICK_BACK = hideEditorFrom4;
            HideEditorFrom hideEditorFrom5 = new HideEditorFrom("DELETE_STICKER", 4);
            DELETE_STICKER = hideEditorFrom5;
            HideEditorFrom[] hideEditorFromArr = {hideEditorFrom, hideEditorFrom2, hideEditorFrom3, hideEditorFrom4, hideEditorFrom5};
            $VALUES = hideEditorFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(hideEditorFromArr);
        }

        public static HideEditorFrom valueOf(String str) {
            return (HideEditorFrom) Enum.valueOf(HideEditorFrom.class, str);
        }

        public HideEditorFrom(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ShowEditorFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ShowEditorFrom[] $VALUES;
        public static final ShowEditorFrom ADD_TEXT_CLICK;
        public static final ShowEditorFrom DOUBLE_CLICK;
        public static final ShowEditorFrom EDIT_CLICK;
        public static final ShowEditorFrom EDIT_TEXT_CLICK;
        public static final ShowEditorFrom EDIT_TEXT_STYLE_CLICK;
        public static final ShowEditorFrom TRACK_DOUBLE_CLICK;

        public static EnumEntries<ShowEditorFrom> getEntries() {
            return $ENTRIES;
        }

        public static ShowEditorFrom[] values() {
            return (ShowEditorFrom[]) $VALUES.clone();
        }

        static {
            ShowEditorFrom showEditorFrom = new ShowEditorFrom("DOUBLE_CLICK", 0);
            DOUBLE_CLICK = showEditorFrom;
            ShowEditorFrom showEditorFrom2 = new ShowEditorFrom("EDIT_CLICK", 1);
            EDIT_CLICK = showEditorFrom2;
            ShowEditorFrom showEditorFrom3 = new ShowEditorFrom("ADD_TEXT_CLICK", 2);
            ADD_TEXT_CLICK = showEditorFrom3;
            ShowEditorFrom showEditorFrom4 = new ShowEditorFrom("EDIT_TEXT_CLICK", 3);
            EDIT_TEXT_CLICK = showEditorFrom4;
            ShowEditorFrom showEditorFrom5 = new ShowEditorFrom("EDIT_TEXT_STYLE_CLICK", 4);
            EDIT_TEXT_STYLE_CLICK = showEditorFrom5;
            ShowEditorFrom showEditorFrom6 = new ShowEditorFrom("TRACK_DOUBLE_CLICK", 5);
            TRACK_DOUBLE_CLICK = showEditorFrom6;
            ShowEditorFrom[] showEditorFromArr = {showEditorFrom, showEditorFrom2, showEditorFrom3, showEditorFrom4, showEditorFrom5, showEditorFrom6};
            $VALUES = showEditorFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(showEditorFromArr);
        }

        public static ShowEditorFrom valueOf(String str) {
            return (ShowEditorFrom) Enum.valueOf(ShowEditorFrom.class, str);
        }

        public ShowEditorFrom(String str, int i) {
        }
    }
}
