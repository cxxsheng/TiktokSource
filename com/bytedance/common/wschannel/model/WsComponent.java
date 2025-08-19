package com.bytedance.common.wschannel.model;

import android.content.ComponentName;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class WsComponent implements Parcelable {
    public static final Parcelable.Creator<WsComponent> CREATOR = new Parcelable.Creator<WsComponent>() { // from class: com.bytedance.common.wschannel.model.WsComponent.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WsComponent[] newArray(int i) {
            return new WsComponent[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WsComponent createFromParcel(Parcel parcel) {
            WsComponent wsComponent = new WsComponent();
            wsComponent.componentName = (ComponentName) parcel.readParcelable(AnonymousClass1.class.getClassLoader());
            wsComponent.acceptApis = parcel.createTypedArrayList(WsApi.CREATOR);
            return wsComponent;
        }
    };
    public List<WsApi> acceptApis;
    public ComponentName componentName;

    public static String com_bytedance_common_wschannel_model_WsComponent_1772826759_android_content_ComponentName_getPackageName(ComponentName componentName) {
        if (HeliosOptimize.shouldSkip(101322, componentName)) {
            return componentName.getPackageName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101322, componentName, objArr)) {
            return componentName.getPackageName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1772826759);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String packageName = componentName.getPackageName();
        heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, packageName, extraInfo, true);
        return packageName;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<WsApi> getAcceptApis() {
        return this.acceptApis;
    }

    public ComponentName getComponentName() {
        return this.componentName;
    }

    public JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        ComponentName componentName = this.componentName;
        if (componentName != null) {
            jSONObject.put(Constants.PACKAGE_NAME, com_bytedance_common_wschannel_model_WsComponent_1772826759_android_content_ComponentName_getPackageName(componentName));
            jSONObject.put(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, this.componentName.getClassName());
        }
        List<WsApi> list = this.acceptApis;
        if (list != null && list.size() > 0) {
            JSONArray jSONArray = new JSONArray();
            Iterator<WsApi> it = this.acceptApis.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().toJson());
            }
            jSONObject.put("accept_services", jSONArray);
        }
        return jSONObject;
    }

    public void setAcceptApis(List<WsApi> list) {
        this.acceptApis = list;
    }

    public void setComponentName(ComponentName componentName) {
        this.componentName = componentName;
    }

    public void parseFromJson(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString(Constants.PACKAGE_NAME);
        String strOptString2 = jSONObject.optString(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME);
        if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
            this.componentName = new ComponentName(strOptString, strOptString2);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("accept_services");
        if (jSONArrayOptJSONArray != null) {
            this.acceptApis = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                WsApi wsApi = new WsApi();
                wsApi.parseFromJson(jSONArrayOptJSONArray.optJSONObject(i));
                this.acceptApis.add(wsApi);
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.componentName, i);
        parcel.writeTypedList(this.acceptApis);
    }
}
