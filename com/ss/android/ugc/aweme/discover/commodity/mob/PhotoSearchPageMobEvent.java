package com.ss.android.ugc.aweme.discover.commodity.mob;

import X.C8398039t;
import X.InterfaceC1992507kW;
import com.ss.android.ugc.aweme.search.mob.BaseMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class PhotoSearchPageMobEvent {
    public static String LIZ;
    public static String LIZIZ;
    public static String LIZJ;

    public static final class PhotoSearchPageClick extends BaseMobEvent<PhotoSearchPageClick> {
        public PhotoSearchPageClick() {
            super("photo_search_page_click");
        }
    }

    public static final class PhotoSearchPageShow extends BaseMobEvent<PhotoSearchPageShow> {
        public PhotoSearchPageShow() {
            super("photo_search_page_view");
        }
    }

    public static void LIZIZ(String str, String str2, String str3) {
        PhotoSearchPageShow photoSearchPageShow = new PhotoSearchPageShow();
        String str4 = LIZ;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        photoSearchPageShow.LJ("enter_from", str4, c8398039t);
        if (Intrinsics.areEqual(LIZ, "search_order_center")) {
            photoSearchPageShow.LIZLLL("enter_from_second", LIZIZ);
        }
        photoSearchPageShow.LJ("photo_search_previous_page", LIZJ, c8398039t);
        photoSearchPageShow.LJ("enter_method", str, c8398039t);
        photoSearchPageShow.LJ("camera_authorized", str2, c8398039t);
        photoSearchPageShow.LJ("album_authorized", str3, c8398039t);
        photoSearchPageShow.post();
    }

    public static void LIZ(String str, String str2, String str3, String str4, String str5) {
        PhotoSearchPageClick photoSearchPageClick = new PhotoSearchPageClick();
        String str6 = LIZ;
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        photoSearchPageClick.LJ("enter_from", str6, c8398039t);
        if (Intrinsics.areEqual(LIZ, "search_order_center")) {
            photoSearchPageClick.LIZLLL("enter_from_second", LIZIZ);
        }
        photoSearchPageClick.LJ("photo_search_previous_page", LIZJ, c8398039t);
        photoSearchPageClick.LJ("enter_method", str2, c8398039t);
        photoSearchPageClick.LJ("button_name", str, c8398039t);
        photoSearchPageClick.LJ("exit_after_search", str5, c8398039t);
        photoSearchPageClick.LJ("camera_authorized", str3, c8398039t);
        photoSearchPageClick.LJ("album_authorized", str4, c8398039t);
        photoSearchPageClick.post();
    }
}
