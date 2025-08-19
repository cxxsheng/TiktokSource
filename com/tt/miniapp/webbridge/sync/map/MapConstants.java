package com.tt.miniapp.webbridge.sync.map;

/* loaded from: classes4.dex */
public class MapConstants {

    public enum MapParam {
        MAPID("mapid"),
        LATITUDE("latitude"),
        LONGITUDE("longitude"),
        SCALE("scale"),
        PADDING("padding");

        public final String key;

        public String getKey() {
            return this.key;
        }

        MapParam(String str) {
            this.key = str;
        }
    }
}
