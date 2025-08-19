package com.tt.miniapp.component.nativeview.map;

import com.bytedance.bdp.appbase.json.JsonFieldConstraint;
import com.bytedance.bdp.appbase.json.JsonFieldUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class MapModelBuilder {
    public MapModel data;
    public JSONObject jsonObject;

    public MapModel data() {
        return this.data;
    }

    public JSONObject jsonObject() {
        return this.jsonObject;
    }

    public MapModelBuilder(MapModel mapModel) throws JSONException {
        this.data = mapModel;
        JSONObject jSONObject = new JSONObject();
        this.jsonObject = jSONObject;
        jSONObject.put("data", mapModel.data);
        this.jsonObject.put("top", mapModel.top);
        this.jsonObject.put("left", mapModel.left);
        this.jsonObject.put("width", mapModel.width);
        this.jsonObject.put("height", mapModel.height);
        this.jsonObject.put("longitude", mapModel.longitude);
        this.jsonObject.put("latitude", mapModel.latitude);
        this.jsonObject.put("markers", mapModel.markers);
        this.jsonObject.put("circles", mapModel.circles);
        this.jsonObject.put("showLocation", mapModel.showLocation);
        this.jsonObject.put("polyline", mapModel.polyline);
        this.jsonObject.put("includePoints", mapModel.includePoints);
        this.jsonObject.put("enableRotate", mapModel.enableRotate);
        this.jsonObject.put("enableOverlooking", mapModel.enableOverlooking);
        this.jsonObject.put("showCompass", mapModel.showCompass);
        this.jsonObject.put("rotate", mapModel.rotate);
        this.jsonObject.put("skew", mapModel.skew);
        this.jsonObject.put("scale", mapModel.scale);
        this.jsonObject.put("polygons", mapModel.polygons);
        this.jsonObject.put("minScale", mapModel.minScale);
        this.jsonObject.put("maxScale", mapModel.maxScale);
        this.jsonObject.put("enable3D", mapModel.enable3D);
        this.jsonObject.put("showScale", mapModel.showScale);
        this.jsonObject.put("enableZoom", mapModel.enableZoom);
        this.jsonObject.put("enableScroll", mapModel.enableScroll);
        this.jsonObject.put("enableSatellite", mapModel.enableSatellite);
        this.jsonObject.put("enableTraffic", mapModel.enableTraffic);
        this.jsonObject.put("enablePoi", mapModel.enablePoi);
        this.jsonObject.put("enableBuilding", mapModel.enableBuilding);
        this.jsonObject.put("outerLongitude", mapModel.outerLongitude);
        this.jsonObject.put("outerLatitude", mapModel.outerLatitude);
    }

    public MapModelBuilder(JSONObject jSONObject) {
        this.jsonObject = jSONObject;
        MapModel mapModel = new MapModel();
        this.data = mapModel;
        mapModel.data = (String) JsonFieldUtils.opt(jSONObject, true, "data", String.class, mapModel.data, new JsonFieldConstraint[0]);
        MapModel mapModel2 = this.data;
        Class cls = Integer.TYPE;
        mapModel2.top = ((Integer) JsonFieldUtils.opt(jSONObject, true, "top", cls, Integer.valueOf(mapModel2.top), new JsonFieldConstraint[0])).intValue();
        MapModel mapModel3 = this.data;
        mapModel3.left = ((Integer) JsonFieldUtils.opt(jSONObject, true, "left", cls, Integer.valueOf(mapModel3.left), new JsonFieldConstraint[0])).intValue();
        MapModel mapModel4 = this.data;
        mapModel4.width = ((Double) JsonFieldUtils.opt(jSONObject, true, "width", Double.TYPE, Double.valueOf(mapModel4.width), new JsonFieldConstraint[0])).doubleValue();
        MapModel mapModel5 = this.data;
        mapModel5.height = ((Double) JsonFieldUtils.opt(jSONObject, true, "height", Double.TYPE, Double.valueOf(mapModel5.height), new JsonFieldConstraint[0])).doubleValue();
        MapModel mapModel6 = this.data;
        mapModel6.longitude = ((Double) JsonFieldUtils.opt(jSONObject, true, "longitude", Double.TYPE, Double.valueOf(mapModel6.longitude), new JsonFieldConstraint[0])).doubleValue();
        MapModel mapModel7 = this.data;
        mapModel7.latitude = ((Double) JsonFieldUtils.opt(jSONObject, true, "latitude", Double.TYPE, Double.valueOf(mapModel7.latitude), new JsonFieldConstraint[0])).doubleValue();
        MapModel mapModel8 = this.data;
        mapModel8.markers = (JSONArray) JsonFieldUtils.opt(jSONObject, true, "markers", JSONArray.class, mapModel8.markers, new JsonFieldConstraint[0]);
        MapModel mapModel9 = this.data;
        mapModel9.circles = (JSONArray) JsonFieldUtils.opt(jSONObject, true, "circles", JSONArray.class, mapModel9.circles, new JsonFieldConstraint[0]);
        MapModel mapModel10 = this.data;
        Class cls2 = Boolean.TYPE;
        mapModel10.showLocation = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "showLocation", cls2, Boolean.valueOf(mapModel10.showLocation), new JsonFieldConstraint[0])).booleanValue();
        MapModel mapModel11 = this.data;
        mapModel11.polyline = (JSONArray) JsonFieldUtils.opt(jSONObject, true, "polyline", JSONArray.class, mapModel11.polyline, new JsonFieldConstraint[0]);
        MapModel mapModel12 = this.data;
        mapModel12.includePoints = (JSONArray) JsonFieldUtils.opt(jSONObject, true, "includePoints", JSONArray.class, mapModel12.includePoints, new JsonFieldConstraint[0]);
        MapModel mapModel13 = this.data;
        mapModel13.enableRotate = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "enableRotate", cls2, Boolean.valueOf(mapModel13.enableRotate), new JsonFieldConstraint[0])).booleanValue();
        MapModel mapModel14 = this.data;
        mapModel14.enableOverlooking = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "enableOverlooking", cls2, Boolean.valueOf(mapModel14.enableOverlooking), new JsonFieldConstraint[0])).booleanValue();
        MapModel mapModel15 = this.data;
        mapModel15.showCompass = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "showCompass", cls2, Boolean.valueOf(mapModel15.showCompass), new JsonFieldConstraint[0])).booleanValue();
        MapModel mapModel16 = this.data;
        mapModel16.rotate = ((Double) JsonFieldUtils.opt(jSONObject, true, "rotate", Double.TYPE, Double.valueOf(mapModel16.rotate), new JsonFieldConstraint[0])).doubleValue();
        MapModel mapModel17 = this.data;
        mapModel17.skew = ((Double) JsonFieldUtils.opt(jSONObject, true, "skew", Double.TYPE, Double.valueOf(mapModel17.skew), new JsonFieldConstraint[0])).doubleValue();
        MapModel mapModel18 = this.data;
        mapModel18.scale = ((Double) JsonFieldUtils.opt(jSONObject, true, "scale", Double.TYPE, Double.valueOf(mapModel18.scale), new JsonFieldConstraint[0])).doubleValue();
        MapModel mapModel19 = this.data;
        mapModel19.polygons = (JSONArray) JsonFieldUtils.opt(jSONObject, true, "polygons", JSONArray.class, mapModel19.polygons, new JsonFieldConstraint[0]);
        MapModel mapModel20 = this.data;
        mapModel20.minScale = ((Double) JsonFieldUtils.opt(jSONObject, true, "minScale", Double.TYPE, Double.valueOf(mapModel20.minScale), new JsonFieldConstraint[0])).doubleValue();
        MapModel mapModel21 = this.data;
        mapModel21.maxScale = ((Double) JsonFieldUtils.opt(jSONObject, true, "maxScale", Double.TYPE, Double.valueOf(mapModel21.maxScale), new JsonFieldConstraint[0])).doubleValue();
        MapModel mapModel22 = this.data;
        mapModel22.enable3D = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "enable3D", cls2, Boolean.valueOf(mapModel22.enable3D), new JsonFieldConstraint[0])).booleanValue();
        MapModel mapModel23 = this.data;
        mapModel23.showScale = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "showScale", cls2, Boolean.valueOf(mapModel23.showScale), new JsonFieldConstraint[0])).booleanValue();
        MapModel mapModel24 = this.data;
        mapModel24.enableZoom = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "enableZoom", cls2, Boolean.valueOf(mapModel24.enableZoom), new JsonFieldConstraint[0])).booleanValue();
        MapModel mapModel25 = this.data;
        mapModel25.enableScroll = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "enableScroll", cls2, Boolean.valueOf(mapModel25.enableScroll), new JsonFieldConstraint[0])).booleanValue();
        MapModel mapModel26 = this.data;
        mapModel26.enableSatellite = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "enableSatellite", cls2, Boolean.valueOf(mapModel26.enableSatellite), new JsonFieldConstraint[0])).booleanValue();
        MapModel mapModel27 = this.data;
        mapModel27.enableTraffic = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "enableTraffic", cls2, Boolean.valueOf(mapModel27.enableTraffic), new JsonFieldConstraint[0])).booleanValue();
        MapModel mapModel28 = this.data;
        mapModel28.enablePoi = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "enablePoi", cls2, Boolean.valueOf(mapModel28.enablePoi), new JsonFieldConstraint[0])).booleanValue();
        MapModel mapModel29 = this.data;
        mapModel29.enableBuilding = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "enableBuilding", cls2, Boolean.valueOf(mapModel29.enableBuilding), new JsonFieldConstraint[0])).booleanValue();
        MapModel mapModel30 = this.data;
        mapModel30.outerLongitude = ((Double) JsonFieldUtils.opt(jSONObject, true, "outerLongitude", Double.TYPE, Double.valueOf(mapModel30.outerLongitude), new JsonFieldConstraint[0])).doubleValue();
        MapModel mapModel31 = this.data;
        mapModel31.outerLatitude = ((Double) JsonFieldUtils.opt(jSONObject, true, "outerLatitude", Double.TYPE, Double.valueOf(mapModel31.outerLatitude), new JsonFieldConstraint[0])).doubleValue();
        this.data.hasData = JsonFieldUtils.has(jSONObject, true, "data");
        this.data.hasTop = JsonFieldUtils.has(jSONObject, true, "top");
        this.data.hasLeft = JsonFieldUtils.has(jSONObject, true, "left");
        this.data.hasWidth = JsonFieldUtils.has(jSONObject, true, "width");
        this.data.hasHeight = JsonFieldUtils.has(jSONObject, true, "height");
        this.data.hasLongitude = JsonFieldUtils.has(jSONObject, true, "longitude");
        this.data.hasLatitude = JsonFieldUtils.has(jSONObject, true, "latitude");
        this.data.hasMarkers = JsonFieldUtils.has(jSONObject, true, "markers");
        this.data.hasCircles = JsonFieldUtils.has(jSONObject, true, "circles");
        this.data.hasShowLocation = JsonFieldUtils.has(jSONObject, true, "showLocation");
        this.data.hasPolyline = JsonFieldUtils.has(jSONObject, true, "polyline");
        this.data.hasIncludePoints = JsonFieldUtils.has(jSONObject, true, "includePoints");
        this.data.hasEnableRotate = JsonFieldUtils.has(jSONObject, true, "enableRotate");
        this.data.hasEnableOverlooking = JsonFieldUtils.has(jSONObject, true, "enableOverlooking");
        this.data.hasShowCompass = JsonFieldUtils.has(jSONObject, true, "showCompass");
        this.data.hasRotate = JsonFieldUtils.has(jSONObject, true, "rotate");
        this.data.hasSkew = JsonFieldUtils.has(jSONObject, true, "skew");
        this.data.hasScale = JsonFieldUtils.has(jSONObject, true, "scale");
        this.data.hasPolygons = JsonFieldUtils.has(jSONObject, true, "polygons");
        this.data.hasMinScale = JsonFieldUtils.has(jSONObject, true, "minScale");
        this.data.hasMaxScale = JsonFieldUtils.has(jSONObject, true, "maxScale");
        this.data.hasEnable3D = JsonFieldUtils.has(jSONObject, true, "enable3D");
        this.data.hasShowScale = JsonFieldUtils.has(jSONObject, true, "showScale");
        this.data.hasEnableZoom = JsonFieldUtils.has(jSONObject, true, "enableZoom");
        this.data.hasEnableScroll = JsonFieldUtils.has(jSONObject, true, "enableScroll");
        this.data.hasEnableSatellite = JsonFieldUtils.has(jSONObject, true, "enableSatellite");
        this.data.hasEnableTraffic = JsonFieldUtils.has(jSONObject, true, "enableTraffic");
        this.data.hasEnablePoi = JsonFieldUtils.has(jSONObject, true, "enablePoi");
        this.data.hasEnableBuilding = JsonFieldUtils.has(jSONObject, true, "enableBuilding");
        this.data.hasOuterLongitude = JsonFieldUtils.has(jSONObject, true, "outerLongitude");
        this.data.hasOuterLatitude = JsonFieldUtils.has(jSONObject, true, "outerLatitude");
    }
}
