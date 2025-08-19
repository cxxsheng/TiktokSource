package com.ss.android.ugc.aweme.share.config;

import X.C20648215kD;
import X.C20671215nv;
import com.bytedance.dux.toast.DuxToastLocation;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ShareLinkConfig {
    public HashMap<String, String> activityInfo;
    public final String belong;
    public final String channel;
    public final boolean copyToClipBoard;
    public final String desc;
    public String enterFrom;
    public final Map<String, String> extraKey;
    public HashMap<String, String> extraParams;
    public String identifier;
    public final boolean isOptToast;
    public final String longUrl;
    public final C20648215kD monitorModel;
    public final boolean saveToSp;
    public final int schemaType;
    public final boolean showToast;
    public final String tail;
    public final String tips;
    public final Integer toastId;
    public DuxToastLocation toastPosition;
    public final boolean withloadDialog;

    public final HashMap<String, String> getActivityInfo() {
        return this.activityInfo;
    }

    public final String getBelong() {
        return this.belong;
    }

    public final String getChannel() {
        return this.channel;
    }

    public final boolean getCopyToClipBoard() {
        return this.copyToClipBoard;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final Map<String, String> getExtraKey() {
        return this.extraKey;
    }

    public final HashMap<String, String> getExtraParams() {
        return this.extraParams;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    public final String getLongUrl() {
        return this.longUrl;
    }

    public final C20648215kD getMonitorModel() {
        return this.monitorModel;
    }

    public final boolean getSaveToSp() {
        return this.saveToSp;
    }

    public final int getSchemaType() {
        return this.schemaType;
    }

    public final boolean getShowToast() {
        return this.showToast;
    }

    public final String getTail() {
        return this.tail;
    }

    public final String getTips() {
        return this.tips;
    }

    public final Integer getToastId() {
        return this.toastId;
    }

    public final DuxToastLocation getToastPosition() {
        return this.toastPosition;
    }

    public final boolean getWithloadDialog() {
        return this.withloadDialog;
    }

    public final boolean isOptToast() {
        return this.isOptToast;
    }

    public final void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public final void setIdentifier(String str) {
        this.identifier = str;
    }

    public final void setToastPosition(DuxToastLocation duxToastLocation) {
        this.toastPosition = duxToastLocation;
    }

    public final void setActivityInfo(HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.activityInfo = map;
    }

    public final void setExtraParams(HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.extraParams = map;
    }

    public ShareLinkConfig(C20671215nv builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        C20648215kD c20648215kD = new C20648215kD(-1);
        this.monitorModel = c20648215kD;
        this.longUrl = builder.LIZ;
        this.belong = builder.LIZLLL;
        this.activityInfo = builder.LIZIZ;
        this.extraParams = builder.LIZJ;
        this.extraKey = builder.LJ;
        this.withloadDialog = false;
        int i = builder.LJFF;
        this.schemaType = i;
        this.desc = builder.LJIIIIZZ;
        this.copyToClipBoard = builder.LJI;
        this.toastId = builder.LJIIIZ;
        this.isOptToast = builder.LJIIJ;
        this.saveToSp = builder.LJII;
        this.channel = builder.LJIIJJI;
        this.tips = builder.LJIIL;
        c20648215kD.LIZ = i;
        this.showToast = builder.LJIILIIL;
        this.tail = builder.LJIILL;
        this.toastPosition = builder.LJIILJJIL;
        this.identifier = builder.LJIILLIIL;
        this.enterFrom = builder.LJIIZILJ;
    }
}
