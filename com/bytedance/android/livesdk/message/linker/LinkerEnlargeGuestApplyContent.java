package com.bytedance.android.livesdk.message.linker;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2405009Nt;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.LinkerEnlargeGuestApplyContent")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkerEnlargeGuestApplyContent extends FlexModelBase<ILinkerEnlargeGuestApplyContent> implements ILinkerEnlargeGuestApplyContent, InterfaceC2508409lX, C07WH {
    public static final C2405009Nt Companion = new C2405009Nt();
    public static final InterfaceC21248117ym<LinkerEnlargeGuestApplyContent> META;
    public static final InterfaceC21252217zR meta_apply_prompts;
    public static final InterfaceC21252217zR meta_from_openid;
    public static final InterfaceC21252217zR meta_from_user_id;
    public static final InterfaceC21252217zR meta_target_enlarge_guest_type;
    public static final InterfaceC21252217zR meta_ui_image;

    @SerializedName("apply_prompts")
    public final String applyPrompts;

    @SerializedName("from_openid")
    public final String fromOpenId;

    @SerializedName("from_user_id")
    public final long fromUid;

    @SerializedName("target_enlarge_guest_type")
    public final int targetEnlargeGuestType;

    @SerializedName("ui_image")
    public final IImageModel uiImage;
    public NullableCachedModelProperty<IImageModel> uiImageDelegate;

    @Override // com.bytedance.android.livesdk.message.linker.ILinkerEnlargeGuestApplyContent
    public String getApplyPrompts() {
        return (String) getDataNode().get(meta_apply_prompts, null);
    }

    public final String getFromOpenId() {
        return (String) getDataNode().get(meta_from_openid, "");
    }

    public final long getFromUid() {
        return ((Long) getDataNode().get(meta_from_user_id, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.message.linker.ILinkerEnlargeGuestApplyContent
    public IImageModel getUiImage() {
        return this.uiImageDelegate.getValue();
    }

    public LinkerEnlargeGuestApplyContent() {
        super(ILinkerEnlargeGuestApplyContent.class);
        this.uiImageDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_ui_image, null);
    }

    @Override // com.bytedance.android.livesdk.message.linker.ILinkerEnlargeGuestApplyContent
    public String getFromUidStr() {
        return UserIdCompat.Companion.userId(Long.valueOf(getFromUid()), getFromOpenId());
    }

    @Override // com.bytedance.android.livesdk.message.linker.ILinkerEnlargeGuestApplyContent
    public int getTargetEnlargeGuestType() {
        return ((Integer) getDataNode().get(meta_target_enlarge_guest_type, Integer.valueOf(EnlargeGuestInfo.EnlargeGuestType.EnlargeGuestType_Unkown.ordinal()))).intValue();
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("from_user_id", 1, C0A2Z.LIZJ, null);
        meta_from_user_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("from_openid", 5000, c260390A2g, null);
        meta_from_openid = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("apply_prompts", 2, c260390A2g, null);
        meta_apply_prompts = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("ui_image", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(1257));
        meta_ui_image = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("target_enlarge_guest_type", 4, C260330A2a.LIZJ, null);
        meta_target_enlarge_guest_type = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk2, c21247917yk4, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkerEnlargeGuestApplyContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerEnlargeGuestApplyContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247817yj(LinkerEnlargeGuestApplyContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkerEnlargeGuestApplyContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.uiImageDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_ui_image, null);
        getDataNode().initWith(reader, META);
    }
}
