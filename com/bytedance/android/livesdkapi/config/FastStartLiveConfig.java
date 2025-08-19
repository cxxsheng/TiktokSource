package com.bytedance.android.livesdkapi.config;

import X.C1446530ndY;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class FastStartLiveConfig implements Serializable {
    public static final C1446530ndY Companion = new Object() { // from class: X.0ndY
    };
    public static final long serialVersionUID = 0;
    public boolean isAutoFinishOnLiveStarted;
    public boolean isTransparentPageForSchema;
    public LiveMode liveMode;
    public ArrayList<Integer> playMode;
    public String sourcePrams;
    public String[] targetPermissions;
    public boolean isAutoEnterBroadcast = true;
    public boolean isNeedVerify = true;
    public boolean isPreInitUserPermission = true;
    public boolean isPreInitCreateInfo = true;
    public boolean isNeeVcdAuthorize = true;
    public int startType = 1;

    public static /* synthetic */ void getStartType$annotations() {
    }

    public final LiveMode getLiveMode() {
        return this.liveMode;
    }

    public final ArrayList<Integer> getPlayMode() {
        return this.playMode;
    }

    public final String getSourcePrams() {
        return this.sourcePrams;
    }

    public final int getStartType() {
        return this.startType;
    }

    public final String[] getTargetPermissions() {
        return this.targetPermissions;
    }

    public final boolean isAutoEnterBroadcast() {
        return this.isAutoEnterBroadcast;
    }

    public final boolean isAutoFinishOnLiveStarted() {
        return this.isAutoFinishOnLiveStarted;
    }

    public final boolean isNeeVcdAuthorize() {
        return this.isNeeVcdAuthorize;
    }

    public final boolean isNeedVerify() {
        return this.isNeedVerify;
    }

    public final boolean isPreInitCreateInfo() {
        return this.isPreInitCreateInfo;
    }

    public final boolean isPreInitUserPermission() {
        return this.isPreInitUserPermission;
    }

    public final boolean isTransparentPageForSchema() {
        return this.isTransparentPageForSchema;
    }

    public final ArrayList<Integer> getPlayModes() {
        ArrayList<Integer> arrayList = null;
        if (this.sourcePrams == null) {
            return null;
        }
        ArrayList<Integer> arrayList2 = this.playMode;
        if (arrayList2 != null) {
            return arrayList2;
        }
        try {
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(new JSONObject(this.sourcePrams), "play_mode");
            if (jSONArray != null) {
                ArrayList<Integer> arrayList3 = new ArrayList<>();
                try {
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        arrayList3.add(Integer.valueOf(JSONArrayProtectorUtils.getInt(jSONArray, i)));
                    }
                    arrayList = arrayList3;
                } catch (Exception e) {
                    e = e;
                    arrayList = arrayList3;
                    CatcherTrace.reportThrowable(e, "c.b.a.liv4.con1.fas13", "gplmod5", "java/lang/Exception", ProfileManager.VERSION);
                    this.playMode = arrayList;
                    return arrayList;
                }
            }
        } catch (Exception e2) {
            e = e2;
        }
        this.playMode = arrayList;
        return arrayList;
    }

    public final void setAutoEnterBroadcast(boolean z) {
        this.isAutoEnterBroadcast = z;
    }

    public final void setAutoFinishOnLiveStarted(boolean z) {
        this.isAutoFinishOnLiveStarted = z;
    }

    public final void setLiveMode(LiveMode liveMode) {
        this.liveMode = liveMode;
    }

    public final void setNeeVcdAuthorize(boolean z) {
        this.isNeeVcdAuthorize = z;
    }

    public final void setNeedVerify(boolean z) {
        this.isNeedVerify = z;
    }

    public final void setPlayMode(ArrayList<Integer> arrayList) {
        this.playMode = arrayList;
    }

    public final void setPreInitCreateInfo(boolean z) {
        this.isPreInitCreateInfo = z;
    }

    public final void setPreInitUserPermission(boolean z) {
        this.isPreInitUserPermission = z;
    }

    public final void setSourcePrams(String str) {
        this.sourcePrams = str;
    }

    public final void setStartType(int i) {
        this.startType = i;
    }

    public final void setTargetPermissions(String[] strArr) {
        this.targetPermissions = strArr;
    }

    public final void setTransparentPageForSchema(boolean z) {
        this.isTransparentPageForSchema = z;
    }
}
