package com.ss.android.ugc.aweme.discover.commodity.mob;

import X.C8398039t;
import X.InterfaceC1992507kW;
import com.ss.android.ugc.aweme.search.mob.BaseMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class ExtendAlbumMobEvent {
    public static final /* synthetic */ int LIZ = 0;

    public static final class AlbumShow extends BaseMobEvent<AlbumShow> {
        public AlbumShow() {
            super("album_extend_show");
        }
    }

    public static final class AlbumSlide extends BaseMobEvent<AlbumSlide> {
        public AlbumSlide() {
            super("album_extend_slide");
        }
    }

    public static final class PhotoClick extends BaseMobEvent<PhotoClick> {
        public PhotoClick() {
            super("album_photo_click");
        }
    }

    public static void LIZIZ(String previousPage, String enterFrom) {
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        AlbumShow albumShow = new AlbumShow();
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        albumShow.LJ("enter_from", enterFrom, c8398039t);
        albumShow.LJ("previous_page", previousPage, c8398039t);
        albumShow.post();
    }

    public static void LIZJ(String previousPage, String enterFrom, String direction) {
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(direction, "direction");
        AlbumSlide albumSlide = new AlbumSlide();
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        albumSlide.LJ("enter_from", enterFrom, c8398039t);
        albumSlide.LJ("previous_page", previousPage, c8398039t);
        albumSlide.LJ("slide_direction", direction, c8398039t);
        albumSlide.post();
    }

    public static void LIZ(int i, String previousPage, String enterFrom, String albumType) {
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(albumType, "albumType");
        PhotoClick photoClick = new PhotoClick();
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        photoClick.LJ("enter_from", enterFrom, c8398039t);
        photoClick.LJ("previous_page", previousPage, c8398039t);
        photoClick.LJ("album_type", albumType, c8398039t);
        photoClick.LJ("photo_position", String.valueOf(i), c8398039t);
        photoClick.post();
    }
}
