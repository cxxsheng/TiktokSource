package com.ss.android.ugc.aweme.social.camera.service;

import android.view.View;
import android.widget.TextView;
import com.bytedance.dux.button.DuxButton;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Pair;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes22.dex */
public interface ISocialCameraFollowShootService {
    boolean LIZ(String str, String str2, EnterFrom enterFrom);

    void LIZIZ(View view, TextView textView, Page page);

    void LIZJ(View view, Page page);

    boolean LIZLLL(Aweme aweme, String str, String str2, String str3, Page page);

    boolean LJ(String str, String str2, EnterFrom enterFrom);

    void LJFF(DuxButton duxButton, Page page);

    boolean LJI(String str, String str2, String str3, String str4, Page page);

    void LJII(EventMapBuilder eventMapBuilder, String str, boolean z);

    Pair<String, String> LJIIIIZZ(String str);

    boolean LJIIIZ(String str, String str2, EnterFrom enterFrom);

    void LJIIJ(EventMapBuilder eventMapBuilder, boolean z, Aweme aweme);

    Pair<String, String> LJIIJJI(Aweme aweme);

    boolean LJIIL(Aweme aweme);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EnterFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EnterFrom[] $VALUES;
        public static final EnterFrom AI_CREATION_ENTER_ALBUM;
        public static final EnterFrom AI_CREATION_ENTER_RECORD;
        public static final EnterFrom MUSIC_DETAIL;
        public static final EnterFrom MUSIC_DETAIL_FEED;
        public static final EnterFrom PIXEL_PLASTIC;
        public static final EnterFrom PROP_AS_TEMPLATE_OR_IMAGE_TEMPLATE;
        public static final EnterFrom STICKER_DOWNLOAD;
        public static final EnterFrom STICKER_WITHOUT_DOWNLOAD;
        public static final EnterFrom TRENDS_DETAIL;
        public static final EnterFrom TRENDS_DETAIL_FEED;
        public final String value;

        public static EnumEntries<EnterFrom> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static EnterFrom[] values() {
            return (EnterFrom[]) $VALUES.clone();
        }

        static {
            EnterFrom enterFrom = new EnterFrom("PROP_AS_TEMPLATE_OR_IMAGE_TEMPLATE", 0, "prop_as_template_or_image_template");
            PROP_AS_TEMPLATE_OR_IMAGE_TEMPLATE = enterFrom;
            EnterFrom enterFrom2 = new EnterFrom("PIXEL_PLASTIC", 1, "pixel_plastic");
            PIXEL_PLASTIC = enterFrom2;
            EnterFrom enterFrom3 = new EnterFrom("AI_CREATION_ENTER_ALBUM", 2, "ai_creation_enter_album");
            AI_CREATION_ENTER_ALBUM = enterFrom3;
            EnterFrom enterFrom4 = new EnterFrom("AI_CREATION_ENTER_RECORD", 3, "ai_creation_enter_record");
            AI_CREATION_ENTER_RECORD = enterFrom4;
            EnterFrom enterFrom5 = new EnterFrom("STICKER_WITHOUT_DOWNLOAD", 4, "sticker_without_download");
            STICKER_WITHOUT_DOWNLOAD = enterFrom5;
            EnterFrom enterFrom6 = new EnterFrom("STICKER_DOWNLOAD", 5, "sticker_download");
            STICKER_DOWNLOAD = enterFrom6;
            EnterFrom enterFrom7 = new EnterFrom("MUSIC_DETAIL", 6, "music_detail");
            MUSIC_DETAIL = enterFrom7;
            EnterFrom enterFrom8 = new EnterFrom("TRENDS_DETAIL", 7, "trends_detail");
            TRENDS_DETAIL = enterFrom8;
            EnterFrom enterFrom9 = new EnterFrom("MUSIC_DETAIL_FEED", 8, "music_detail_feed");
            MUSIC_DETAIL_FEED = enterFrom9;
            EnterFrom enterFrom10 = new EnterFrom("TRENDS_DETAIL_FEED", 9, "trends_detail_feed");
            TRENDS_DETAIL_FEED = enterFrom10;
            EnterFrom[] enterFromArr = {enterFrom, enterFrom2, enterFrom3, enterFrom4, enterFrom5, enterFrom6, enterFrom7, enterFrom8, enterFrom9, enterFrom10};
            $VALUES = enterFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(enterFromArr);
        }

        public static EnterFrom valueOf(String str) {
            return (EnterFrom) Enum.valueOf(EnterFrom.class, str);
        }

        public EnterFrom(String str, int i, String str2) {
            this.value = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Page {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Page[] $VALUES;
        public static final Page MOVIE_DETAIL;
        public static final Page MUSIC_DETAIL;
        public static final Page MUSIC_DETAIL_FEED;
        public static final Page PROP_DETAIL;
        public static final Page PROP_DETAIL_FEED;
        public static final Page STICKER_DETAIL_FEED;
        public static final Page TEMPLATE_DETAIL_FEED;
        public static final Page TRENDS_DETAIL;
        public static final Page TRENDS_DETAIL_FEED;
        public final String value;

        public static EnumEntries<Page> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static Page[] values() {
            return (Page[]) $VALUES.clone();
        }

        static {
            Page page = new Page("MUSIC_DETAIL", 0, "music_detail");
            MUSIC_DETAIL = page;
            Page page2 = new Page("TRENDS_DETAIL", 1, "trends_detail");
            TRENDS_DETAIL = page2;
            Page page3 = new Page("MUSIC_DETAIL_FEED", 2, "music_detail_feed");
            MUSIC_DETAIL_FEED = page3;
            Page page4 = new Page("TRENDS_DETAIL_FEED", 3, "trends_detail_feed");
            TRENDS_DETAIL_FEED = page4;
            Page page5 = new Page("TEMPLATE_DETAIL_FEED", 4, "template_detail_feed");
            TEMPLATE_DETAIL_FEED = page5;
            Page page6 = new Page("PROP_DETAIL_FEED", 5, "prop_detail_feed");
            PROP_DETAIL_FEED = page6;
            Page page7 = new Page("STICKER_DETAIL_FEED", 6, "sticker_detail_feed");
            STICKER_DETAIL_FEED = page7;
            Page page8 = new Page("PROP_DETAIL", 7, "prop_detail");
            PROP_DETAIL = page8;
            Page page9 = new Page("MOVIE_DETAIL", 8, "movie_detail");
            MOVIE_DETAIL = page9;
            Page[] pageArr = {page, page2, page3, page4, page5, page6, page7, page8, page9};
            $VALUES = pageArr;
            $ENTRIES = EnumEntriesKt.enumEntries(pageArr);
        }

        public static Page valueOf(String str) {
            return (Page) Enum.valueOf(Page.class, str);
        }

        public Page(String str, int i, String str2) {
            this.value = str2;
        }
    }
}
