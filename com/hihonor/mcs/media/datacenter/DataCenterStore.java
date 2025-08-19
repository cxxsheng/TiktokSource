package com.hihonor.mcs.media.datacenter;

import android.content.ContentUris;
import android.net.Uri;
import java.util.List;

/* loaded from: classes43.dex */
public class DataCenterStore {
    public static final String TAG = "DataCenterStore";
    public static final Uri AUTHORITY_URI = Uri.parse("content://com.hihonor.mediadatacenter.provider");

    public interface BaseAlbumColumns {
    }

    public interface BaseColumns {
    }

    public static final class CategoryAlbums {

        public interface CategoryColumns extends BaseAlbumColumns {
        }

        public enum CategoryId {
            UNKNOWN(-1),
            PORTRAIT(264),
            FOOD(541),
            LANDSCAPE(64),
            DOCUMENT(1310),
            FESTIVAL(1238),
            ACTIVITY(1196),
            ANIMAL(343),
            SPORT(1245),
            TRANSPORTION(187),
            HOUSEHOLD(931),
            APPLIANCE(775),
            ART(1145),
            TOOL(885),
            APPAREL(811),
            ACCESSORIES(856),
            TOY(1099),
            BIRTHDAY_CAKE(706),
            MOUNTAIN(176),
            FLOWER(310),
            CITY_OVERLOOK(66),
            OCEAN(155),
            NIGHT(179),
            BUILDING(65),
            WATERFALL(153),
            RAINBOW(177),
            FOUNTAIN(131),
            FIREWORKS(132),
            STATUE_OF_LIBERTY(105),
            EIFFEL_TOWER(113),
            ORIENTAL_PEARL_TOWER(114),
            BUSINESS_CARD(1328),
            PPT(1327),
            ID_CARD(1325),
            PASSPORT(1319),
            DEBIT_CARD(1326),
            DIPLOMA(1241),
            DINE_TOGETHER(1361),
            CAT(345),
            PANDA(432),
            AIRPLANE(204),
            WATCH(870);

            public final int mIndex;

            public int getIndex() {
                return this.mIndex;
            }

            public static CategoryId getValue(int i) {
                if (i > 0 && i < values().length) {
                    return values()[i];
                }
                return UNKNOWN;
            }

            CategoryId(int i) {
                this.mIndex = i;
            }
        }

        public static Uri getLocalCategoryListUri() {
            return DataCenterStore.AUTHORITY_URI.buildUpon().appendPath("local").appendPath("common").appendPath("categoryList").build();
        }

        public static Uri getLocalCategoryAlbumUri(int i) {
            return DataCenterStore.AUTHORITY_URI.buildUpon().appendPath("local").appendPath("common").appendPath("category").appendPath(String.valueOf(i)).build();
        }
    }

    public interface ThumbType {
    }

    public static final class Favourite {
        public static Uri getLocalUri() {
            return DataCenterStore.AUTHORITY_URI.buildUpon().appendPath("local").appendPath("favourite").build();
        }
    }

    public static final class Files {

        public interface FileColumns extends BaseColumns {
        }

        public static Uri getLocalUri() {
            return DataCenterStore.AUTHORITY_URI.buildUpon().appendPath("local").appendPath("files").build();
        }

        public static Uri getLocalUri(long j) {
            return ContentUris.withAppendedId(getLocalUri(), j);
        }

        public static Uri getLocalOpenFileUri(String str) {
            return DataCenterStore.AUTHORITY_URI.buildUpon().appendPath("local").appendPath("file").appendPath(str).build();
        }
    }

    public static final class GeoAlbum {

        public interface GeoColumns extends BaseAlbumColumns {
        }

        public static Uri getLocalGeoAlbumListUri() {
            return DataCenterStore.AUTHORITY_URI.buildUpon().appendPath("local").appendPath("common").appendPath("geoList").build();
        }

        public static Uri getLocalGeoAlbumUri(String str) {
            return DataCenterStore.AUTHORITY_URI.buildUpon().appendPath("local").appendPath("common").appendPath("geo").appendPath(str).build();
        }
    }

    public static final class Images {

        public interface ImageColumns extends BaseColumns {
        }

        public static Uri getLocalUri() {
            return DataCenterStore.AUTHORITY_URI.buildUpon().appendPath("local").appendPath("images").build();
        }

        public static Uri getLocalUri(long j) {
            return ContentUris.withAppendedId(getLocalUri(), j);
        }
    }

    public static final class LivePhotos {

        public interface LivePhotoColumns extends BaseColumns {
        }

        public static Uri getLocalUri() {
            return DataCenterStore.AUTHORITY_URI.buildUpon().appendPath("local").appendPath("livephotos").build();
        }

        public static Uri getLocalUri(long j) {
            return ContentUris.withAppendedId(getLocalUri(), j);
        }
    }

    public static final class PortraitAlbums {

        public interface PortraitColumns extends BaseAlbumColumns {
        }

        public static Uri getLocalPortraitAlbumListUri() {
            return DataCenterStore.AUTHORITY_URI.buildUpon().appendPath("local").appendPath("common").appendPath("portraitList").build();
        }

        public static Uri getLocalPortraitGroupListUri() {
            return DataCenterStore.AUTHORITY_URI.buildUpon().appendPath("local").appendPath("common").appendPath("portraitGroupList").build();
        }

        public static Uri getLocalPortraitAlbumUri(String str) {
            return DataCenterStore.AUTHORITY_URI.buildUpon().appendPath("local").appendPath("common").appendPath("portrait").appendPath(str).build();
        }

        public static Uri getLocalPortraitGroupUri(List<String> list) {
            StringBuilder sb = new StringBuilder();
            if (list != null && list.size() != 0) {
                int size = list.size();
                if (size > 10) {
                    return null;
                }
                sb.append(list.get(0));
                for (int i = 1; i < size; i++) {
                    sb.append("&");
                    sb.append(list.get(i));
                }
            } else {
                sb.append("ALL");
            }
            return DataCenterStore.AUTHORITY_URI.buildUpon().appendPath("local").appendPath("common").appendPath("portraitGroup").appendPath(sb.toString()).build();
        }
    }

    public static final class Videos {

        public interface VideoColumns extends BaseColumns {
        }

        public static Uri getLocalUri() {
            return DataCenterStore.AUTHORITY_URI.buildUpon().appendPath("local").appendPath("videos").build();
        }

        public static Uri getLocalUri(long j) {
            return ContentUris.withAppendedId(getLocalUri(), j);
        }
    }
}
