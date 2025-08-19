package com.ss.android.mannor_data.model;

import X.C445510HSg;
import X.InterfaceC891803Tt;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.coremedia.iso.boxes.MetaBox;
import com.google.gson.Gson;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.ss.android.mannor_data.utils.JsonToStringAdapter;
import com.ss.android.ugc.parcel.runtime.AutoParcelManager;
import java.io.Serializable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class ComponentData implements Serializable, Parcelable {
    public static final Parcelable.Creator<ComponentData> CREATOR = new C445510HSg(ComponentData.class);

    @SerializedName("atp_config")
    public String atpConfig;

    @SerializedName("atp_config_compress")
    public boolean atpConfigCompress;
    public int componentIndex;

    @SerializedName("data")
    @JsonAdapter(JsonToStringAdapter.class)
    public String data;
    public Object dataModel;

    /* renamed from: default, reason: not valid java name */
    @SerializedName("default")
    public boolean f25default;

    @SerializedName("id")
    public long id;

    @SerializedName("is_generic_component")
    public final boolean isGenericComponent;

    @SerializedName("layout")
    public LayoutInformation layoutInformation;

    @SerializedName("template_url")
    public String lynxButtonUrl;

    @SerializedName("mannor_enable")
    public boolean mannorEnable;

    @SerializedName(MetaBox.TYPE)
    @JsonAdapter(JsonToStringAdapter.class)
    @Expose(deserialize = true, serialize = false)
    public String meta;

    @SerializedName("name_space")
    public Object nameSpace;

    @SerializedName("render_type")
    public int renderType;

    @SerializedName(Scene.SCENE_SERVICE)
    public String scene;

    @SerializedName("type")
    public int type;

    @SerializedName("uri")
    public String uri;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.componentIndex);
        parcel.writeLong(this.id);
        parcel.writeInt(this.type);
        parcel.writeByte(this.mannorEnable ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isGenericComponent ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f25default ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.layoutInformation, i);
        parcel.writeString(this.atpConfig);
        parcel.writeByte(this.atpConfigCompress ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.renderType);
        parcel.writeString(this.scene);
        parcel.writeString(this.lynxButtonUrl);
        AutoParcelManager autoParcelManager = AutoParcelManager.getInstance();
        Object obj = this.nameSpace;
        autoParcelManager.getClass();
        AutoParcelManager.LIZJ(obj, i, parcel);
        parcel.writeString(this.uri);
        parcel.writeString(this.data);
        parcel.writeString(this.meta);
        AutoParcelManager autoParcelManager2 = AutoParcelManager.getInstance();
        Object obj2 = this.dataModel;
        autoParcelManager2.getClass();
        AutoParcelManager.LIZJ(obj2, i, parcel);
    }

    public static final class LayoutInformation implements Serializable, Parcelable {
        public static final Parcelable.Creator<LayoutInformation> CREATOR = new C445510HSg(LayoutInformation.class);

        @SerializedName("background")
        public String background;

        @SerializedName("bottom_to_bottom_of")
        public final String bottomToBottomOf;

        @SerializedName("bottom_to_top_of")
        public final String bottomToTopOf;

        @SerializedName("click_auto_track")
        public final boolean clickAutoTrack;

        @SerializedName("component_id")
        public String componentId;

        @SerializedName("height")
        public Integer height;

        @SerializedName("left_to_left_of")
        public final String leftToLeftOf;

        @SerializedName("left_to_right_of")
        public final String leftToRightOf;

        @SerializedName("name")
        public String name;

        @SerializedName("offset_bottom")
        public final Integer offsetBottom;

        @SerializedName("offset_left")
        public Integer offsetLeft;

        @SerializedName("offset_right")
        public Integer offsetRight;

        @SerializedName("offset_top")
        public Integer offsetTop;

        @SerializedName("render_delay_time")
        public int renderDelayTime;

        @SerializedName("render_mode")
        public int renderMode;

        @SerializedName("right_to_left_of")
        public final String rightToLeftOf;

        @SerializedName("right_to_right_of")
        public final String rightToRightOf;

        @SerializedName("show_auto_track")
        public final boolean showAutoTrack;

        @SerializedName("slot_name")
        public String slotName;

        @SerializedName("top_to_bottom_of")
        public final String topToBottomOf;

        @SerializedName("top_to_top_of")
        public String topToTopOf;

        @SerializedName("visible")
        public final Boolean visible;

        @SerializedName("visible_delay_time")
        public final int visibleDelayTime;

        @SerializedName("width")
        public Integer width;

        @SerializedName("z_position")
        public Integer zPosition;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.name);
            if (this.zPosition == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeInt(this.zPosition.intValue());
            }
            parcel.writeString(this.componentId);
            parcel.writeString(this.slotName);
            if (this.width == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeInt(this.width.intValue());
            }
            if (this.height == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeInt(this.height.intValue());
            }
            parcel.writeString(this.topToTopOf);
            parcel.writeString(this.topToBottomOf);
            parcel.writeString(this.bottomToTopOf);
            parcel.writeString(this.bottomToBottomOf);
            parcel.writeString(this.leftToLeftOf);
            parcel.writeString(this.leftToRightOf);
            parcel.writeString(this.rightToRightOf);
            parcel.writeString(this.rightToLeftOf);
            if (this.offsetLeft == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeInt(this.offsetLeft.intValue());
            }
            if (this.offsetRight == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeInt(this.offsetRight.intValue());
            }
            if (this.offsetTop == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeInt(this.offsetTop.intValue());
            }
            if (this.offsetBottom == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeInt(this.offsetBottom.intValue());
            }
            parcel.writeInt(this.renderMode);
            parcel.writeInt(this.renderDelayTime);
            if (this.visible == null) {
                parcel.writeByte((byte) 0);
            } else {
                parcel.writeByte((byte) 1);
                parcel.writeByte(this.visible.booleanValue() ? (byte) 1 : (byte) 0);
            }
            parcel.writeString(this.background);
            parcel.writeInt(this.visibleDelayTime);
            parcel.writeByte(this.showAutoTrack ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.clickAutoTrack ? (byte) 1 : (byte) 0);
        }

        public final String getBackground() {
            return this.background;
        }

        public final String getBottomToBottomOf() {
            return this.bottomToBottomOf;
        }

        public final String getBottomToTopOf() {
            return this.bottomToTopOf;
        }

        public final boolean getClickAutoTrack() {
            return this.clickAutoTrack;
        }

        public final String getComponentId() {
            return this.componentId;
        }

        public final Integer getHeight() {
            return this.height;
        }

        public final String getLeftToLeftOf() {
            return this.leftToLeftOf;
        }

        public final String getLeftToRightOf() {
            return this.leftToRightOf;
        }

        public final String getName() {
            return this.name;
        }

        public final Integer getOffsetBottom() {
            return this.offsetBottom;
        }

        public final Integer getOffsetLeft() {
            return this.offsetLeft;
        }

        public final Integer getOffsetRight() {
            return this.offsetRight;
        }

        public final Integer getOffsetTop() {
            return this.offsetTop;
        }

        public final int getRenderDelayTime() {
            return this.renderDelayTime;
        }

        public final int getRenderMode() {
            return this.renderMode;
        }

        public final String getRightToLeftOf() {
            return this.rightToLeftOf;
        }

        public final String getRightToRightOf() {
            return this.rightToRightOf;
        }

        public final boolean getShowAutoTrack() {
            return this.showAutoTrack;
        }

        public final String getSlotName() {
            return this.slotName;
        }

        public final String getTopToBottomOf() {
            return this.topToBottomOf;
        }

        public final String getTopToTopOf() {
            return this.topToTopOf;
        }

        public final Boolean getVisible() {
            return this.visible;
        }

        public final int getVisibleDelayTime() {
            return this.visibleDelayTime;
        }

        public final Integer getWidth() {
            return this.width;
        }

        public final Integer getZPosition() {
            return this.zPosition;
        }

        public LayoutInformation() {
            this.background = "";
            this.showAutoTrack = true;
            this.clickAutoTrack = true;
        }

        public final void setComponentId(String str) {
            this.componentId = str;
        }

        public final void setHeight(Integer num) {
            this.height = num;
        }

        public final void setName(String str) {
            this.name = str;
        }

        public final void setOffsetLeft(Integer num) {
            this.offsetLeft = num;
        }

        public final void setOffsetRight(Integer num) {
            this.offsetRight = num;
        }

        public final void setOffsetTop(Integer num) {
            this.offsetTop = num;
        }

        public final void setRenderDelayTime(int i) {
            this.renderDelayTime = i;
        }

        public final void setRenderMode(int i) {
            this.renderMode = i;
        }

        public final void setSlotName(String str) {
            this.slotName = str;
        }

        public final void setTopToTopOf(String str) {
            this.topToTopOf = str;
        }

        public final void setWidth(Integer num) {
            this.width = num;
        }

        public final void setZPosition(Integer num) {
            this.zPosition = num;
        }

        public final void setBackground(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.background = str;
        }

        public LayoutInformation(Parcel parcel) {
            boolean z;
            boolean z2;
            this.background = "";
            this.showAutoTrack = true;
            this.clickAutoTrack = true;
            this.name = parcel.readString();
            if (parcel.readByte() == 0) {
                this.zPosition = null;
            } else {
                this.zPosition = Integer.valueOf(parcel.readInt());
            }
            this.componentId = parcel.readString();
            this.slotName = parcel.readString();
            if (parcel.readByte() == 0) {
                this.width = null;
            } else {
                this.width = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readByte() == 0) {
                this.height = null;
            } else {
                this.height = Integer.valueOf(parcel.readInt());
            }
            this.topToTopOf = parcel.readString();
            this.topToBottomOf = parcel.readString();
            this.bottomToTopOf = parcel.readString();
            this.bottomToBottomOf = parcel.readString();
            this.leftToLeftOf = parcel.readString();
            this.leftToRightOf = parcel.readString();
            this.rightToRightOf = parcel.readString();
            this.rightToLeftOf = parcel.readString();
            if (parcel.readByte() == 0) {
                this.offsetLeft = null;
            } else {
                this.offsetLeft = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readByte() == 0) {
                this.offsetRight = null;
            } else {
                this.offsetRight = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readByte() == 0) {
                this.offsetTop = null;
            } else {
                this.offsetTop = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readByte() == 0) {
                this.offsetBottom = null;
            } else {
                this.offsetBottom = Integer.valueOf(parcel.readInt());
            }
            this.renderMode = parcel.readInt();
            this.renderDelayTime = parcel.readInt();
            if (parcel.readByte() == 0) {
                this.visible = null;
            } else {
                if (parcel.readByte() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.visible = Boolean.valueOf(z);
            }
            this.background = parcel.readString();
            this.visibleDelayTime = parcel.readInt();
            if (parcel.readByte() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.showAutoTrack = z2;
            this.clickAutoTrack = parcel.readByte() != 0;
        }
    }

    public final String getAtpConfig() {
        return this.atpConfig;
    }

    public final boolean getAtpConfigCompress() {
        return this.atpConfigCompress;
    }

    public final int getComponentIndex() {
        return this.componentIndex;
    }

    public final String getData() {
        return this.data;
    }

    public final Object getDataModel() {
        return this.dataModel;
    }

    public final boolean getDefault() {
        return this.f25default;
    }

    public final long getId() {
        return this.id;
    }

    public final LayoutInformation getLayoutInformation() {
        return this.layoutInformation;
    }

    public final String getLynxButtonUrl() {
        return this.lynxButtonUrl;
    }

    public final boolean getMannorEnable() {
        return this.mannorEnable;
    }

    public final String getMeta() {
        return this.meta;
    }

    public final Object getNameSpace() {
        return this.nameSpace;
    }

    public final int getRenderType() {
        return this.renderType;
    }

    public final String getScene() {
        return this.scene;
    }

    public final int getType() {
        return this.type;
    }

    public final String getUri() {
        return this.uri;
    }

    public final boolean isGenericComponent() {
        return this.isGenericComponent;
    }

    public ComponentData() {
        this.f25default = true;
        this.layoutInformation = new LayoutInformation();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("id: ");
        sb.append(this.id);
        sb.append(", type: ");
        sb.append(this.type);
        sb.append(", scene: ");
        sb.append((Object) this.scene);
        sb.append(", mannorEnable ");
        sb.append(this.mannorEnable);
        sb.append(", renderType: ");
        sb.append(this.renderType);
        return StringBuilderCache.release(sb);
    }

    public final /* synthetic */ <T extends InterfaceC891803Tt> T getDecodedDataModel() {
        Object objCreateFailure;
        if (getDataModel() != null) {
            Object dataModel = getDataModel();
            Intrinsics.reifiedOperationMarker(2, "T");
            return (T) dataModel;
        }
        try {
            Gson gson = new Gson();
            String data = getData();
            Intrinsics.needClassReification();
            objCreateFailure = (InterfaceC891803Tt) gson.fromJson(data, new TypeToken<T>() { // from class: X.14WD
            }.getType());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.mannor_data.mo.ComponentData", "getDecodedDataModel", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        T t2 = (T) objCreateFailure;
        setDataModel(t2);
        return t2;
    }

    public final void setAtpConfig(String str) {
        this.atpConfig = str;
    }

    public final void setAtpConfigCompress(boolean z) {
        this.atpConfigCompress = z;
    }

    public final void setComponentIndex(int i) {
        this.componentIndex = i;
    }

    public final void setData(String str) {
        this.data = str;
    }

    public final void setDataModel(Object obj) {
        this.dataModel = obj;
    }

    public final void setDefault(boolean z) {
        this.f25default = z;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final void setLayoutInformation(LayoutInformation layoutInformation) {
        this.layoutInformation = layoutInformation;
    }

    public final void setLynxButtonUrl(String str) {
        this.lynxButtonUrl = str;
    }

    public final void setMannorEnable(boolean z) {
        this.mannorEnable = z;
    }

    public final void setMeta(String str) {
        this.meta = str;
    }

    public final void setNameSpace(Object obj) {
        this.nameSpace = obj;
    }

    public final void setRenderType(int i) {
        this.renderType = i;
    }

    public final void setScene(String str) {
        this.scene = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setUri(String str) {
        this.uri = str;
    }

    public final /* synthetic */ <T extends InterfaceC891803Tt> T getDecodedDataModel(Function1<? super Throwable, Unit> errorHandler) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(errorHandler, "errorHandler");
        if (getDataModel() != null) {
            Object dataModel = getDataModel();
            Intrinsics.reifiedOperationMarker(2, "T");
            return (T) dataModel;
        }
        try {
            Gson gson = new Gson();
            String data = getData();
            Intrinsics.needClassReification();
            objCreateFailure = (InterfaceC891803Tt) gson.fromJson(data, new TypeToken<T>() { // from class: X.14WE
            }.getType());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.mannor_data.mo.ComponentData", "getDecodedDataModel", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            errorHandler.invoke(thM1869exceptionOrNullimpl);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        T t2 = (T) objCreateFailure;
        setDataModel(t2);
        return t2;
    }

    public ComponentData(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        this.f25default = true;
        this.layoutInformation = new LayoutInformation();
        this.componentIndex = parcel.readInt();
        this.id = parcel.readLong();
        this.type = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.mannorEnable = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isGenericComponent = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f25default = z3;
        this.layoutInformation = (LayoutInformation) parcel.readParcelable(LayoutInformation.class.getClassLoader());
        this.atpConfig = parcel.readString();
        this.atpConfigCompress = parcel.readByte() != 0;
        this.renderType = parcel.readInt();
        this.scene = parcel.readString();
        this.lynxButtonUrl = parcel.readString();
        this.nameSpace = AutoParcelManager.getInstance().LIZIZ(parcel);
        this.uri = parcel.readString();
        this.data = parcel.readString();
        this.meta = parcel.readString();
        this.dataModel = AutoParcelManager.getInstance().LIZIZ(parcel);
    }
}
