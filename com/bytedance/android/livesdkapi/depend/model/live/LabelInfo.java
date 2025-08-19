package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0AF1;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.ILabelInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.LabelInfo")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LabelInfo extends FlexModelBase<ILabelInfo> implements ILabelInfo, InterfaceC2508409lX {
    public static final C0AF1 Companion = new C0AF1();
    public static final InterfaceC21248117ym<LabelInfo> META;
    public static final InterfaceC21252217zR meta_display_type;
    public static final InterfaceC21252217zR meta_extra;
    public static final InterfaceC21252217zR meta_label_type;
    public static final InterfaceC21252217zR meta_profile_pic_splice_label;
    public static final InterfaceC21252217zR meta_splice_label;
    public static final InterfaceC21252217zR meta_whole_label;

    @SerializedName("display_type")
    public final long displayType;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName("label_type")
    public long labelType;

    @SerializedName("profile_pic_splice_label")
    public final ProfilePicSpliceLabel profilePicSpliceLabel;

    @SerializedName("splice_label")
    public final SpliceLabel spliceLabel;

    @SerializedName("whole_label")
    public final ImageModel wholeLabel;

    public final LabelInfo copy(long j, long j2, SpliceLabel spliceLabel, ImageModel imageModel, String str, ProfilePicSpliceLabel profilePicSpliceLabel) {
        return new LabelInfo(j, j2, spliceLabel, imageModel, str, profilePicSpliceLabel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LabelInfo)) {
            return false;
        }
        LabelInfo labelInfo = (LabelInfo) obj;
        return this.labelType == labelInfo.labelType && this.displayType == labelInfo.displayType && Intrinsics.areEqual(this.spliceLabel, labelInfo.spliceLabel) && Intrinsics.areEqual(this.wholeLabel, labelInfo.wholeLabel) && Intrinsics.areEqual(this.extra, labelInfo.extra) && Intrinsics.areEqual(this.profilePicSpliceLabel, labelInfo.profilePicSpliceLabel);
    }

    public int hashCode() {
        long j = this.labelType;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.displayType;
        int i2 = (i + ((int) ((j2 >>> 32) ^ j2))) * 31;
        SpliceLabel spliceLabel = this.spliceLabel;
        int iHashCode = (i2 + (spliceLabel == null ? 0 : spliceLabel.hashCode())) * 31;
        ImageModel imageModel = this.wholeLabel;
        int iHashCode2 = (iHashCode + (imageModel == null ? 0 : imageModel.hashCode())) * 31;
        String str = this.extra;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        ProfilePicSpliceLabel profilePicSpliceLabel = this.profilePicSpliceLabel;
        return iHashCode3 + (profilePicSpliceLabel != null ? profilePicSpliceLabel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LabelInfo(labelType=");
        sb.append(this.labelType);
        sb.append(", displayType=");
        sb.append(this.displayType);
        sb.append(", spliceLabel=");
        sb.append(this.spliceLabel);
        sb.append(", wholeLabel=");
        sb.append(this.wholeLabel);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(", profilePicSpliceLabel=");
        sb.append(this.profilePicSpliceLabel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILabelInfo
    public long getDisplayType() {
        return this.displayType;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILabelInfo
    public String getExtra() {
        return this.extra;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILabelInfo
    public long getLabelType() {
        return this.labelType;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILabelInfo
    public ProfilePicSpliceLabel getProfilePicSpliceLabel() {
        return this.profilePicSpliceLabel;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILabelInfo
    public SpliceLabel getSpliceLabel() {
        return this.spliceLabel;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILabelInfo
    public ImageModel getWholeLabel() {
        return this.wholeLabel;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LabelInfo() {
        this(0L, 0L, null, null, null, null);
        ILabelInfo.Companion.getClass();
        ILabelInfo.Companion.getClass();
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("label_type", 1, c0a2z, null);
        meta_label_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("display_type", 2, c0a2z, null);
        meta_display_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("splice_label", 3, new C21247617yh("webcast.data.SpliceLabel"), AFLambdaS301S0000000_5.get$arr$(2553));
        meta_splice_label = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("whole_label", 4, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2554));
        meta_whole_label = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk(MiPushMessage.KEY_EXTRA, 5, C260390A2g.LIZJ, null);
        meta_extra = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("profile_pic_splice_label", 6, new C21247617yh("webcast.data.ProfilePicSpliceLabel"), AFLambdaS301S0000000_5.get$arr$(2552));
        meta_profile_pic_splice_label = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk6, c21247917yk5, c21247917yk, c21247917yk4, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LabelInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LabelInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(LabelInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILabelInfo
    public void setLabelType(long j) {
        this.labelType = j;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LabelInfo(ProtoReader reader) {
        this(0L, 0L, null, null, null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILabelInfo.Companion companion = ILabelInfo.Companion;
        companion.getClass();
        companion.getClass();
        getDataNode().initWith(reader, META);
    }

    public LabelInfo(long j, long j2, SpliceLabel spliceLabel, ImageModel imageModel, String str, ProfilePicSpliceLabel profilePicSpliceLabel) {
        super(ILabelInfo.class);
        this.labelType = j;
        this.displayType = j2;
        this.spliceLabel = spliceLabel;
        this.wholeLabel = imageModel;
        this.extra = str;
        this.profilePicSpliceLabel = profilePicSpliceLabel;
    }
}
