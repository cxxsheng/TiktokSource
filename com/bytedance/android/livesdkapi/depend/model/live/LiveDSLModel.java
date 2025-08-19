package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AII;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.C264550AIg;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes51.dex */
public final class LiveDSLModel implements InterfaceC2508409lX {
    public static final C0AII Companion = new C0AII();
    public static final InterfaceC21248117ym<LiveDSLModel> META;
    public static final InterfaceC21252217zR meta_dsl_data;
    public static final InterfaceC21252217zR meta_dsl_gecko_download_uri;
    public static final InterfaceC21252217zR meta_dsl_id;
    public static final InterfaceC21252217zR meta_dsl_slice_info;
    public static final InterfaceC21252217zR meta_dsl_type;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_version;

    @SerializedName("dsl_data")
    public String _dslData;

    @SerializedName("dsl_type")
    public long _dslType;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public ExtraInfo _extra;

    @SerializedName("version")
    public long _hashCode;

    @SerializedName("dsl_id")
    public long _id;

    @SerializedName("dsl_slice_info")
    public String _sliceContent;

    @SerializedName("dsl_gecko_download_uri")
    public String _url;
    public transient FlexDataNode dataNode;

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public final String getDslData() {
        return this._dslData;
    }

    public final long getDslType() {
        return this._dslType;
    }

    public final ExtraInfo getExtra() {
        return this._extra;
    }

    public final long getHashCode() {
        return this._hashCode;
    }

    public final long getId() {
        return this._id;
    }

    public final String getSliceContent() {
        return this._sliceContent;
    }

    public final String getUrl() {
        return this._url;
    }

    public final String get_dslData() {
        return this._dslData;
    }

    public final long get_dslType() {
        return this._dslType;
    }

    public final ExtraInfo get_extra() {
        return this._extra;
    }

    public final long get_hashCode() {
        return this._hashCode;
    }

    public final long get_id() {
        return this._id;
    }

    public final String get_sliceContent() {
        return this._sliceContent;
    }

    public final String get_url() {
        return this._url;
    }

    public final void setDslData(String str) {
        this._dslData = str;
    }

    public final void setDslType(long j) {
        this._dslType = j;
    }

    public final void setExtra(ExtraInfo extraInfo) {
        this._extra = extraInfo;
    }

    public final void setHashCode(long j) {
        this._hashCode = j;
    }

    public final void setId(long j) {
        this._id = j;
    }

    public final void setSliceContent(String str) {
        this._sliceContent = str;
    }

    public final void setUrl(String str) {
        this._url = str;
    }

    public final void set_dslData(String str) {
        this._dslData = str;
    }

    public final void set_dslType(long j) {
        this._dslType = j;
    }

    public final void set_extra(ExtraInfo extraInfo) {
        this._extra = extraInfo;
    }

    public final void set_hashCode(long j) {
        this._hashCode = j;
    }

    public final void set_id(long j) {
        this._id = j;
    }

    public final void set_sliceContent(String str) {
        this._sliceContent = str;
    }

    public final void set_url(String str) {
        this._url = str;
    }

    public static final Type meta_extra$_anonymous_() {
        ExtraInfo.Companion.getClass();
        return ExtraInfo.META;
    }

    public static final class ExtraInfo implements InterfaceC2508409lX {
        public static final C264550AIg Companion = new C264550AIg();
        public static final InterfaceC21248117ym<ExtraInfo> META;
        public static final InterfaceC21252217zR meta_height;
        public static final InterfaceC21252217zR meta_width;

        @SerializedName("height")
        public long _height;

        @SerializedName("width")
        public long _width;
        public transient FlexDataNode dataNode;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ExtraInfo(ProtoReader reader) {
            this();
            Intrinsics.checkNotNullParameter(reader, "reader");
            this.dataNode = new ReflectiveFlexDataNode(this);
            getDataNode().initWith(reader, META);
        }

        public static /* synthetic */ void getDataNode$annotations() {
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.dataNode;
        }

        public final long getHeight() {
            return this._height;
        }

        public final long getWidth() {
            return this._width;
        }

        public final long get_height() {
            return this._height;
        }

        public final long get_width() {
            return this._width;
        }

        public final void setHeight(long j) {
            this._height = j;
        }

        public final void setWidth(long j) {
            this._width = j;
        }

        public final void set_height(long j) {
            this._height = j;
        }

        public final void set_width(long j) {
            this._width = j;
        }

        public ExtraInfo() {
            this.dataNode = new ReflectiveFlexDataNode(this);
        }

        static {
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("height", 1, c0a2z, null);
            meta_height = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("width", 2, c0a2z, null);
            meta_width = c21247917yk2;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ExtraInfo.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.DSLDetail.ExtraInfo");
            ArrayList arrayList = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 2);
            META = new C21247717yi(ExtraInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }
    }

    public LiveDSLModel() {
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._url = "";
        this._sliceContent = "";
        this._dslData = "";
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("dsl_id", 1, c0a2z, null);
        meta_dsl_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("dsl_type", 2, c0a2z, null);
        meta_dsl_type = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("dsl_gecko_download_uri", 3, c260390A2g, null);
        meta_dsl_gecko_download_uri = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("dsl_slice_info", 4, c260390A2g, null);
        meta_dsl_slice_info = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("version", 5, c0a2z, null);
        meta_version = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("dsl_data", 6, c260390A2g, null);
        meta_dsl_data = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk(MiPushMessage.KEY_EXTRA, 7, new C21247617yh("webcast.data.DSLDetail.ExtraInfo"), new AObjectS15S0000000_5(372));
        meta_extra = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk7, c21247917yk4, c21247917yk6, c21247917yk5, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LiveDSLModel.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.DSLDetail");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(LiveDSLModel.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveDSLModel(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        this._url = "";
        this._sliceContent = "";
        this._dslData = "";
        getDataNode().initWith(reader, META);
    }
}
