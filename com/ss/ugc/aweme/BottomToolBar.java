package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class BottomToolBar implements Serializable, Parcelable {
    public static final Parcelable.Creator<BottomToolBar> CREATOR = new C445510HSg(BottomToolBar.class);
    public final Lazy bizData$delegate;
    public final Lazy bizLogExtra$delegate;
    public final Lazy bottomBarShowNumThreshold$delegate;

    @SerializedName("desc")
    public final String desc;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName("icon")
    public final String icon;

    @SerializedName("id")
    public final Long id;
    public final Lazy isBottomBarUiSwitch$delegate;
    public final Lazy popupNumThreshold$delegate;
    public final Lazy replaceComponentId$delegate;

    @SerializedName("resident_type")
    public final int residentType;

    @SerializedName("scheme")
    public final String scheme;

    @SerializedName("source")
    public final String source;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;
    public final Lazy uniqueId$delegate;
    public final Lazy updateType$delegate;

    public final BottomToolBar copy(String str, Long l, String str2, String str3, String str4, String str5, int i, String str6) {
        return new BottomToolBar(str, l, str2, str3, str4, str5, i, str6);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BottomToolBar)) {
            return false;
        }
        BottomToolBar bottomToolBar = (BottomToolBar) obj;
        return Intrinsics.areEqual(this.source, bottomToolBar.source) && Intrinsics.areEqual(this.id, bottomToolBar.id) && Intrinsics.areEqual(this.icon, bottomToolBar.icon) && Intrinsics.areEqual(this.title, bottomToolBar.title) && Intrinsics.areEqual(this.desc, bottomToolBar.desc) && Intrinsics.areEqual(this.scheme, bottomToolBar.scheme) && this.residentType == bottomToolBar.residentType && Intrinsics.areEqual(this.extra, bottomToolBar.extra);
    }

    public int hashCode() {
        String str = this.source;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.id;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.icon;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.desc;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.scheme;
        int iHashCode6 = (((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.residentType) * 31;
        String str6 = this.extra;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomToolBar(source=");
        sb.append(this.source);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(", scheme=");
        sb.append(this.scheme);
        sb.append(", residentType=");
        sb.append(this.residentType);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.source);
        if (this.id == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.id.longValue());
        }
        parcel.writeString(this.icon);
        parcel.writeString(this.title);
        parcel.writeString(this.desc);
        parcel.writeString(this.scheme);
        parcel.writeInt(this.residentType);
        parcel.writeString(this.extra);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final Long getId() {
        return this.id;
    }

    public final int getResidentType() {
        return this.residentType;
    }

    public final String getScheme() {
        return this.scheme;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getTitle() {
        return this.title;
    }

    public BottomToolBar() {
        this(null, null, null, null, null, null, -1, null);
    }

    public final String getBizData() {
        return (String) this.bizData$delegate.getValue();
    }

    public final String getBizLogExtra() {
        return (String) this.bizLogExtra$delegate.getValue();
    }

    public final int getBottomBarShowNumThreshold() {
        return ((Number) this.bottomBarShowNumThreshold$delegate.getValue()).intValue();
    }

    public final int getPopupNumThreshold() {
        return ((Number) this.popupNumThreshold$delegate.getValue()).intValue();
    }

    public final String getReplaceComponentId() {
        return (String) this.replaceComponentId$delegate.getValue();
    }

    public final String getUniqueId() {
        return (String) this.uniqueId$delegate.getValue();
    }

    public final int getUpdateType() {
        return ((Number) this.updateType$delegate.getValue()).intValue();
    }

    public final boolean isBottomBarUiSwitch() {
        return ((Boolean) this.isBottomBarUiSwitch$delegate.getValue()).booleanValue();
    }

    public final int getBanBackupAndExit() {
        try {
            if (this.extra == null) {
                return -1;
            }
            return new JSONObject(this.extra).optInt("ban_backup_and_exit", -1);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.u.aw.bot4", "gban1bac1andexi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return -1;
        }
    }

    public final int getDiagnoseStyle() {
        try {
            if (this.extra == null) {
                return -1;
            }
            return new JSONObject(this.extra).optInt("diagnose_style", -1);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.u.aw.bot4", "gdiasty", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return -1;
        }
    }

    public final String getDisableExtra() {
        try {
            if (this.extra == null) {
                return "";
            }
            String strOptString = new JSONObject(this.extra).optString("disable_extra");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            return strOptString;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.u.aw.bot4", "gdis4ex", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return "";
        }
    }

    public final int getPopupType() {
        try {
            if (this.extra == null) {
                return -1;
            }
            return new JSONObject(this.extra).optInt("popup_type", -1);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.u.aw.bot4", "gpopty", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return -1;
        }
    }

    public final String getTabDesc() {
        try {
            if (this.extra == null) {
                return "";
            }
            String strOptString = new JSONObject(this.extra).optString("tab_desc");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            return strOptString;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.u.aw.bot4", "gtabdes1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return "";
        }
    }

    public final String getTypeDesc() {
        try {
            if (this.extra == null) {
                return "";
            }
            String strOptString = new JSONObject(this.extra).optString("type_desc");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            return strOptString;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.u.aw.bot4", "gtydes1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return "";
        }
    }

    public BottomToolBar(Parcel parcel) {
        Long lValueOf;
        this(null, null, null, null, null, null, -1, null);
        this.source = parcel.readString();
        if (parcel.readByte() == 0) {
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(parcel.readLong());
        }
        this.id = lValueOf;
        this.icon = parcel.readString();
        this.title = parcel.readString();
        this.desc = parcel.readString();
        this.scheme = parcel.readString();
        this.residentType = parcel.readInt();
        this.extra = parcel.readString();
    }

    public BottomToolBar(String str, Long l, String str2, String str3, String str4, String str5, int i, String str6) {
        this.source = str;
        this.id = l;
        this.icon = str2;
        this.title = str3;
        this.desc = str4;
        this.scheme = str5;
        this.residentType = i;
        this.extra = str6;
        this.uniqueId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 718));
        this.bottomBarShowNumThreshold$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 716));
        this.popupNumThreshold$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 717));
        this.bizData$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 714));
        this.bizLogExtra$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 715));
        this.replaceComponentId$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 621));
        this.isBottomBarUiSwitch$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 620));
        this.updateType$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 622));
    }
}
