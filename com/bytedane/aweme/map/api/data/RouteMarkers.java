package com.bytedane.aweme.map.api.data;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class RouteMarkers {
    public final List<Pair<SimpleLatLng, String>> changeStations;
    public SimpleLatLng endPoint;
    public Pair<SimpleLatLng, String> endStation;
    public SimpleLatLng startPoint;
    public Pair<SimpleLatLng, String> startStation;

    public final RouteMarkers copy(Pair<SimpleLatLng, String> pair, Pair<SimpleLatLng, String> pair2, List<Pair<SimpleLatLng, String>> list, SimpleLatLng simpleLatLng, SimpleLatLng simpleLatLng2) {
        return new RouteMarkers(pair, pair2, list, simpleLatLng, simpleLatLng2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RouteMarkers)) {
            return false;
        }
        RouteMarkers routeMarkers = (RouteMarkers) obj;
        return Intrinsics.areEqual(this.startStation, routeMarkers.startStation) && Intrinsics.areEqual(this.endStation, routeMarkers.endStation) && Intrinsics.areEqual(this.changeStations, routeMarkers.changeStations) && Intrinsics.areEqual(this.startPoint, routeMarkers.startPoint) && Intrinsics.areEqual(this.endPoint, routeMarkers.endPoint);
    }

    public int hashCode() {
        Pair<SimpleLatLng, String> pair = this.startStation;
        int iHashCode = (pair == null ? 0 : pair.hashCode()) * 31;
        Pair<SimpleLatLng, String> pair2 = this.endStation;
        int iHashCode2 = (iHashCode + (pair2 == null ? 0 : pair2.hashCode())) * 31;
        List<Pair<SimpleLatLng, String>> list = this.changeStations;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        SimpleLatLng simpleLatLng = this.startPoint;
        int iHashCode4 = (iHashCode3 + (simpleLatLng == null ? 0 : simpleLatLng.hashCode())) * 31;
        SimpleLatLng simpleLatLng2 = this.endPoint;
        return iHashCode4 + (simpleLatLng2 != null ? simpleLatLng2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RouteMarkers(startStation=");
        sb.append(this.startStation);
        sb.append(", endStation=");
        sb.append(this.endStation);
        sb.append(", changeStations=");
        sb.append(this.changeStations);
        sb.append(", startPoint=");
        sb.append(this.startPoint);
        sb.append(", endPoint=");
        sb.append(this.endPoint);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Pair<SimpleLatLng, String>> getChangeStations() {
        return this.changeStations;
    }

    public final SimpleLatLng getEndPoint() {
        return this.endPoint;
    }

    public final Pair<SimpleLatLng, String> getEndStation() {
        return this.endStation;
    }

    public final SimpleLatLng getStartPoint() {
        return this.startPoint;
    }

    public final Pair<SimpleLatLng, String> getStartStation() {
        return this.startStation;
    }

    public RouteMarkers() {
        this(null, null, null, null, null);
    }

    public final void setEndPoint(SimpleLatLng simpleLatLng) {
        this.endPoint = simpleLatLng;
    }

    public final void setEndStation(Pair<SimpleLatLng, String> pair) {
        this.endStation = pair;
    }

    public final void setStartPoint(SimpleLatLng simpleLatLng) {
        this.startPoint = simpleLatLng;
    }

    public final void setStartStation(Pair<SimpleLatLng, String> pair) {
        this.startStation = pair;
    }

    public RouteMarkers(Pair<SimpleLatLng, String> pair, Pair<SimpleLatLng, String> pair2, List<Pair<SimpleLatLng, String>> list, SimpleLatLng simpleLatLng, SimpleLatLng simpleLatLng2) {
        this.startStation = pair;
        this.endStation = pair2;
        this.changeStations = list;
        this.startPoint = simpleLatLng;
        this.endPoint = simpleLatLng2;
    }
}
