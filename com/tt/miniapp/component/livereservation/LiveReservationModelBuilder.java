package com.tt.miniapp.component.livereservation;

import com.bytedance.bdp.appbase.json.Constraints;
import com.bytedance.bdp.appbase.json.JsonFieldConstraint;
import com.bytedance.bdp.appbase.json.JsonFieldUtils;
import com.tt.miniapp.component.nativeview.api.ComponentPositionEntityBuilder;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class LiveReservationModelBuilder {
    public LiveReservationModel data;
    public JSONObject jsonObject;

    public LiveReservationModel data() {
        return this.data;
    }

    public JSONObject jsonObject() {
        return this.jsonObject;
    }

    public LiveReservationModelBuilder(LiveReservationModel liveReservationModel) throws JSONException {
        this.data = liveReservationModel;
        JSONObject jSONObject = new JSONObject();
        this.jsonObject = jSONObject;
        jSONObject.put("componentId", liveReservationModel.componentId);
        this.jsonObject.put("bookingId", liveReservationModel.bookingId);
        this.jsonObject.put("hidden", liveReservationModel.hidden);
        this.jsonObject.put("x", liveReservationModel.x);
        this.jsonObject.put("y", liveReservationModel.y);
        this.jsonObject.put("width", liveReservationModel.width);
        this.jsonObject.put("height", liveReservationModel.height);
        this.jsonObject.put("leftRightPadding", liveReservationModel.leftRightPadding);
        this.jsonObject.put("position", new ComponentPositionEntityBuilder(liveReservationModel.position).jsonObject());
    }

    public LiveReservationModelBuilder(JSONObject jSONObject) {
        this.jsonObject = jSONObject;
        LiveReservationModel liveReservationModel = new LiveReservationModel();
        this.data = liveReservationModel;
        liveReservationModel.componentId = (String) JsonFieldUtils.opt(jSONObject, true, "componentId", String.class, liveReservationModel.componentId, new JsonFieldConstraint[0]);
        LiveReservationModel liveReservationModel2 = this.data;
        liveReservationModel2.bookingId = (String) JsonFieldUtils.opt(jSONObject, true, "bookingId", String.class, liveReservationModel2.bookingId, new JsonFieldConstraint[0]);
        LiveReservationModel liveReservationModel3 = this.data;
        liveReservationModel3.hidden = ((Boolean) JsonFieldUtils.opt(jSONObject, true, "hidden", Boolean.TYPE, Boolean.valueOf(liveReservationModel3.hidden), new JsonFieldConstraint[0])).booleanValue();
        LiveReservationModel liveReservationModel4 = this.data;
        Class cls = Integer.TYPE;
        liveReservationModel4.x = ((Integer) JsonFieldUtils.opt(jSONObject, true, "x", cls, Integer.valueOf(liveReservationModel4.x), Constraints.DIMENSION_RX)).intValue();
        LiveReservationModel liveReservationModel5 = this.data;
        liveReservationModel5.y = ((Integer) JsonFieldUtils.opt(jSONObject, true, "y", cls, Integer.valueOf(liveReservationModel5.y), Constraints.DIMENSION_RX)).intValue();
        LiveReservationModel liveReservationModel6 = this.data;
        liveReservationModel6.width = ((Integer) JsonFieldUtils.opt(jSONObject, true, "width", cls, Integer.valueOf(liveReservationModel6.width), Constraints.DIMENSION_RX)).intValue();
        LiveReservationModel liveReservationModel7 = this.data;
        liveReservationModel7.height = ((Integer) JsonFieldUtils.opt(jSONObject, true, "height", cls, Integer.valueOf(liveReservationModel7.height), Constraints.DIMENSION_RX)).intValue();
        LiveReservationModel liveReservationModel8 = this.data;
        liveReservationModel8.leftRightPadding = ((Integer) JsonFieldUtils.opt(jSONObject, true, "leftRightPadding", cls, Integer.valueOf(liveReservationModel8.leftRightPadding), Constraints.DIMENSION_RX)).intValue();
        this.data.position = new ComponentPositionEntityBuilder(jSONObject.optJSONObject("position")).data();
        this.data.hasX = JsonFieldUtils.has(jSONObject, true, "x");
        this.data.hasY = JsonFieldUtils.has(jSONObject, true, "y");
        this.data.hasWidth = JsonFieldUtils.has(jSONObject, true, "width");
        this.data.hasHeight = JsonFieldUtils.has(jSONObject, true, "height");
        this.data.hasLeftRightPadding = JsonFieldUtils.has(jSONObject, true, "leftRightPadding");
        this.data.hasHidden = JsonFieldUtils.has(jSONObject, true, "hidden");
        this.data.hasComponentId = JsonFieldUtils.has(jSONObject, true, "componentId");
        this.data.hasBookingId = JsonFieldUtils.has(jSONObject, true, "bookingId");
        this.data.hasPosition = JsonFieldUtils.has(jSONObject, true, "position");
    }
}
