package com.bytedance.android.livesdk.message.model;

import X.C09O0;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.AnchorUpdateLayoutContent")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class AnchorUpdateLayoutContent extends FlexModelBase<IAnchorUpdateLayoutContent> implements IAnchorUpdateLayoutContent, InterfaceC2508409lX {
    public static final C09O0 Companion = new C09O0();
    public static final InterfaceC21248117ym<AnchorUpdateLayoutContent> META;
    public static final InterfaceC21252217zR meta_anchor_layout_range;
    public static final InterfaceC21252217zR meta_anchor_ui_layout;
    public static final InterfaceC21252217zR meta_layout_type;
    public static final InterfaceC21252217zR meta_operator_open_id;
    public static final InterfaceC21252217zR meta_update_open_user_id;
    public static final InterfaceC21252217zR meta_update_user_id;

    @SerializedName("update_open_user_id")
    public String __updateOpenUserID;

    @SerializedName("update_user_id")
    public long __updateUserID;

    @SerializedName("operator_open_id")
    public String _operatorOpenId;

    @SerializedName("anchor_layout_range")
    public int anchorLayoutRange;

    @SerializedName("anchor_ui_layout")
    public int anchorUILayout;

    @SerializedName("layout_type")
    public int updateLayoutType;

    public final String getOperatorOpenId() {
        return this._operatorOpenId;
    }

    public final String get__updateOpenUserID() {
        return this.__updateOpenUserID;
    }

    public final long get__updateUserID() {
        return this.__updateUserID;
    }

    public final String get_operatorOpenId() {
        return this._operatorOpenId;
    }

    public final String get_updateOpenUserID$livemessage_api_release() {
        return this.__updateOpenUserID;
    }

    public final long get_updateUserID$livemessage_api_release() {
        return this.__updateUserID;
    }

    public final void set__updateOpenUserID(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.__updateOpenUserID = value;
    }

    public final void set__updateUserID(long j) {
        this.__updateUserID = j;
    }

    public final void set_operatorOpenId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._operatorOpenId = value;
    }

    public final void set_updateOpenUserID$livemessage_api_release(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.__updateOpenUserID = str;
    }

    public final void set_updateUserID$livemessage_api_release(long j) {
        this.__updateUserID = j;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AnchorLayoutRange {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AnchorLayoutRange[] $VALUES;
        public static final AnchorLayoutRange AnchorLayoutRangeAllRoom;
        public static final AnchorLayoutRange AnchorLayoutRangeMyRoom;

        public static EnumEntries<AnchorLayoutRange> getEntries() {
            return $ENTRIES;
        }

        public static AnchorLayoutRange[] values() {
            return (AnchorLayoutRange[]) $VALUES.clone();
        }

        static {
            AnchorLayoutRange anchorLayoutRange = new AnchorLayoutRange("AnchorLayoutRangeMyRoom", 0);
            AnchorLayoutRangeMyRoom = anchorLayoutRange;
            AnchorLayoutRange anchorLayoutRange2 = new AnchorLayoutRange("AnchorLayoutRangeAllRoom", 1);
            AnchorLayoutRangeAllRoom = anchorLayoutRange2;
            AnchorLayoutRange[] anchorLayoutRangeArr = {anchorLayoutRange, anchorLayoutRange2};
            $VALUES = anchorLayoutRangeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(anchorLayoutRangeArr);
        }

        public static AnchorLayoutRange valueOf(String str) {
            return (AnchorLayoutRange) Enum.valueOf(AnchorLayoutRange.class, str);
        }

        public AnchorLayoutRange(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes45.dex */
    public static final class AnchorUILayout {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AnchorUILayout[] $VALUES;
        public static final AnchorUILayout AnchorUILayout1V3;
        public static final AnchorUILayout AnchorUILayout2V2Equal;
        public static final AnchorUILayout AnchorUILayoutSmall;

        public static EnumEntries<AnchorUILayout> getEntries() {
            return $ENTRIES;
        }

        public static AnchorUILayout[] values() {
            return (AnchorUILayout[]) $VALUES.clone();
        }

        static {
            AnchorUILayout anchorUILayout = new AnchorUILayout("AnchorUILayout2V2Equal", 0);
            AnchorUILayout2V2Equal = anchorUILayout;
            AnchorUILayout anchorUILayout2 = new AnchorUILayout("AnchorUILayout1V3", 1);
            AnchorUILayout1V3 = anchorUILayout2;
            AnchorUILayout anchorUILayout3 = new AnchorUILayout("AnchorUILayoutSmall", 2);
            AnchorUILayoutSmall = anchorUILayout3;
            AnchorUILayout[] anchorUILayoutArr = {anchorUILayout, anchorUILayout2, anchorUILayout3};
            $VALUES = anchorUILayoutArr;
            $ENTRIES = EnumEntriesKt.enumEntries(anchorUILayoutArr);
        }

        public static AnchorUILayout valueOf(String str) {
            return (AnchorUILayout) Enum.valueOf(AnchorUILayout.class, str);
        }

        public AnchorUILayout(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes39.dex */
    public static final class UpdateAnchorLayoutType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ UpdateAnchorLayoutType[] $VALUES;
        public static final UpdateAnchorLayoutType EnlargeAllStream;
        public static final UpdateAnchorLayoutType EnlargeMyStream;
        public static final UpdateAnchorLayoutType UnEnlargeAllStream;
        public static final UpdateAnchorLayoutType UnEnlargeMyStream;
        public static final UpdateAnchorLayoutType UpdateAnchorLayoutTypeUnknown;

        public static EnumEntries<UpdateAnchorLayoutType> getEntries() {
            return $ENTRIES;
        }

        public static UpdateAnchorLayoutType[] values() {
            return (UpdateAnchorLayoutType[]) $VALUES.clone();
        }

        static {
            UpdateAnchorLayoutType updateAnchorLayoutType = new UpdateAnchorLayoutType("UpdateAnchorLayoutTypeUnknown", 0);
            UpdateAnchorLayoutTypeUnknown = updateAnchorLayoutType;
            UpdateAnchorLayoutType updateAnchorLayoutType2 = new UpdateAnchorLayoutType("EnlargeAllStream", 1);
            EnlargeAllStream = updateAnchorLayoutType2;
            UpdateAnchorLayoutType updateAnchorLayoutType3 = new UpdateAnchorLayoutType("UnEnlargeAllStream", 2);
            UnEnlargeAllStream = updateAnchorLayoutType3;
            UpdateAnchorLayoutType updateAnchorLayoutType4 = new UpdateAnchorLayoutType("EnlargeMyStream", 3);
            EnlargeMyStream = updateAnchorLayoutType4;
            UpdateAnchorLayoutType updateAnchorLayoutType5 = new UpdateAnchorLayoutType("UnEnlargeMyStream", 4);
            UnEnlargeMyStream = updateAnchorLayoutType5;
            UpdateAnchorLayoutType[] updateAnchorLayoutTypeArr = {updateAnchorLayoutType, updateAnchorLayoutType2, updateAnchorLayoutType3, updateAnchorLayoutType4, updateAnchorLayoutType5};
            $VALUES = updateAnchorLayoutTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(updateAnchorLayoutTypeArr);
        }

        public static UpdateAnchorLayoutType valueOf(String str) {
            return (UpdateAnchorLayoutType) Enum.valueOf(UpdateAnchorLayoutType.class, str);
        }

        public UpdateAnchorLayoutType(String str, int i) {
        }
    }

    public AnchorUpdateLayoutContent() {
        super(IAnchorUpdateLayoutContent.class);
        this.__updateOpenUserID = "";
        this._operatorOpenId = "";
    }

    public final String getUpdateUserID() {
        return UserIdCompat.Companion.userId(Long.valueOf(get_updateUserID$livemessage_api_release()), get_updateOpenUserID$livemessage_api_release());
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("layout_type", 1, c260330A2a, null);
        meta_layout_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("update_user_id", 2, C0A2Z.LIZJ, null);
        meta_update_user_id = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("update_open_user_id", 5000, c260390A2g, null);
        meta_update_open_user_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("anchor_ui_layout", 3, c260330A2a, null);
        meta_anchor_ui_layout = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("anchor_layout_range", 4, c260330A2a, null);
        meta_anchor_layout_range = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("operator_open_id", 5001, c260390A2g, null);
        meta_operator_open_id = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk4, c21247917yk2, c21247917yk, c21247917yk6, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(AnchorUpdateLayoutContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.AnchorUpdateLayoutContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(AnchorUpdateLayoutContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnchorUpdateLayoutContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.__updateOpenUserID = "";
        this._operatorOpenId = "";
        getDataNode().initWith(reader, META);
    }
}
