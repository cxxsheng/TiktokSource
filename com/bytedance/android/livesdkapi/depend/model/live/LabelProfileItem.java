package com.bytedance.android.livesdkapi.depend.model.live;

import X.C0A2Z;
import X.C0A64;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.LabelProfileItem")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LabelProfileItem extends FlexModelBase<ILabelProfileItem> implements ILabelProfileItem, InterfaceC2508409lX {
    public static final C0A64 Companion = new C0A64();
    public static final InterfaceC21248117ym<LabelProfileItem> META;
    public static final InterfaceC21252217zR meta_nick_name;
    public static final InterfaceC21252217zR meta_profile_pic;
    public static final InterfaceC21252217zR meta_user_id;

    @SerializedName("nick_name")
    public String nickName;

    @SerializedName("profile_pic")
    public IImageModel profilePic;

    @SerializedName("user_id")
    public long userId;

    public final LabelProfileItem copy(long j, String str, IImageModel iImageModel) {
        return new LabelProfileItem(j, str, iImageModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LabelProfileItem)) {
            return false;
        }
        LabelProfileItem labelProfileItem = (LabelProfileItem) obj;
        return this.userId == labelProfileItem.userId && Intrinsics.areEqual(this.nickName, labelProfileItem.nickName) && Intrinsics.areEqual(this.profilePic, labelProfileItem.profilePic);
    }

    public int hashCode() {
        long j = this.userId;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.nickName;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        IImageModel iImageModel = this.profilePic;
        return iHashCode + (iImageModel != null ? iImageModel.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LabelProfileItem(userId=");
        sb.append(this.userId);
        sb.append(", nickName=");
        sb.append(this.nickName);
        sb.append(", profilePic=");
        sb.append(this.profilePic);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILabelProfileItem
    public String getNickName() {
        return this.nickName;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILabelProfileItem
    public IImageModel getProfilePic() {
        return this.profilePic;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILabelProfileItem
    public long getUserId() {
        return this.userId;
    }

    public LabelProfileItem() {
        this(0L, null, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("user_id", 1, C0A2Z.LIZJ, null);
        meta_user_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("nick_name", 2, C260390A2g.LIZJ, null);
        meta_nick_name = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("profile_pic", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(2555));
        meta_profile_pic = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LabelProfileItem.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LabelProfileItem");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(LabelProfileItem.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILabelProfileItem
    public void setNickName(String str) {
        this.nickName = str;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILabelProfileItem
    public void setProfilePic(IImageModel iImageModel) {
        this.profilePic = iImageModel;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.ILabelProfileItem
    public void setUserId(long j) {
        this.userId = j;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LabelProfileItem(ProtoReader reader) {
        this(0L, null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    public LabelProfileItem(long j, String str, IImageModel iImageModel) {
        super(ILabelProfileItem.class);
        this.userId = j;
        this.nickName = str;
        this.profilePic = iImageModel;
    }
}
