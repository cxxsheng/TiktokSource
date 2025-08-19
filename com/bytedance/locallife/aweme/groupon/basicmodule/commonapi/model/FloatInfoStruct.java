package com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model;

import X.C989900bl3;
import X.C998260byX;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.NearbyOpenSubPageHandler;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2AtomicTaskExperiment;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class FloatInfoStruct {
    public int taskEnable;
    public int floatStyle = -1;
    public String entranceName = "";
    public String showName = "";

    public final String getEntranceName() {
        return this.entranceName;
    }

    public final int getFloatStyle() {
        return this.floatStyle;
    }

    public final String getShowName() {
        return this.showName;
    }

    public final int getTaskEnable() {
        return this.taskEnable;
    }

    public FloatInfoStruct() {
        Lazy lazy = NearbyC2AtomicTaskExperiment.LIZ;
        this.taskEnable = ((Boolean) NearbyC2AtomicTaskExperiment.LIZ.getValue()).booleanValue() ? 1 : 0;
    }

    public final String toJSONStr() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("float_style", this.floatStyle);
            jSONObject.put("entrance_name", this.entranceName);
            jSONObject.put("show_name", this.showName);
            Result.m1866constructorimpl(jSONObject.put("task_enable", this.taskEnable));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas2.com67.mo.flo27", "tjsonstr2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final void setEntranceName(String str) {
        this.entranceName = str;
    }

    public final void setFloatStyle(int i) {
        this.floatStyle = i;
    }

    public final void setShowName(String str) {
        this.showName = str;
    }

    public final void setTaskEnable(int i) {
        this.taskEnable = i;
    }

    public final FloatInfoStruct convert(NearbyHalfScreenStruct nearbyHalfScreenStruct) {
        int iIntValue;
        String id;
        Integer style;
        if (nearbyHalfScreenStruct != null && (style = nearbyHalfScreenStruct.getStyle()) != null) {
            iIntValue = style.intValue();
        } else {
            iIntValue = -1;
        }
        this.floatStyle = iIntValue;
        String id2 = null;
        if (nearbyHalfScreenStruct != null) {
            id = nearbyHalfScreenStruct.getId();
        } else {
            id = null;
        }
        this.entranceName = id;
        if (nearbyHalfScreenStruct != null) {
            id2 = nearbyHalfScreenStruct.getId();
        }
        this.showName = id2;
        return this;
    }

    public final FloatInfoStruct convert(NearbyPageType pageType, NearbyHalfScreenStruct nearbyHalfScreenStruct) {
        Integer style;
        C998260byX c998260byX;
        int i;
        String id;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        String id2 = null;
        if (nearbyHalfScreenStruct != null) {
            style = nearbyHalfScreenStruct.getStyle();
        } else {
            style = null;
        }
        int iIntValue = -1;
        if (style != null) {
            Integer style2 = nearbyHalfScreenStruct.getStyle();
            if (style2 != null) {
                iIntValue = style2.intValue();
            }
        } else {
            NearbyOpenSubPageHandler nearbyOpenSubPageHandlerLJIIJ = C989900bl3.LJIIJ(pageType);
            if (nearbyOpenSubPageHandlerLJIIJ != null && (c998260byX = nearbyOpenSubPageHandlerLJIIJ.LJIIIIZZ) != null && (i = c998260byX.LIZ) >= 0 && i < 3) {
                iIntValue = 2;
            }
        }
        this.floatStyle = iIntValue;
        if (nearbyHalfScreenStruct != null) {
            id = nearbyHalfScreenStruct.getId();
        } else {
            id = null;
        }
        this.entranceName = id;
        if (nearbyHalfScreenStruct != null) {
            id2 = nearbyHalfScreenStruct.getId();
        }
        this.showName = id2;
        return this;
    }
}
