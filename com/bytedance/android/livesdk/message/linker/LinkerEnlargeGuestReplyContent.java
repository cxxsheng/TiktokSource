package com.bytedance.android.livesdk.message.linker;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2405109Nu;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.LinkerEnlargeGuestReplyContent")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkerEnlargeGuestReplyContent extends FlexModelBase<ILinkerEnlargeGuestReplyContent> implements ILinkerEnlargeGuestReplyContent, InterfaceC2508409lX, C07WH {
    public static final C2405109Nu Companion = new C2405109Nu();
    public static final InterfaceC21248117ym<LinkerEnlargeGuestReplyContent> META;
    public static final InterfaceC21252217zR meta_from_openid;
    public static final InterfaceC21252217zR meta_from_user_id;
    public static final InterfaceC21252217zR meta_reply_prompts;
    public static final InterfaceC21252217zR meta_reply_type;
    public static final InterfaceC21252217zR meta_to_openid;
    public static final InterfaceC21252217zR meta_to_user_id;

    @SerializedName("from_openid")
    public final String fromOpenUid;

    @SerializedName("from_user_id")
    public final long fromUid;

    @SerializedName("reply_prompts")
    public final String replyPrompts;

    @SerializedName("reply_type")
    public final int replyType;

    @SerializedName("to_openid")
    public final String toOpenUid;

    @SerializedName("to_user_id")
    public final long toUid;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkerEnlargeGuestReplyContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    public final String getFromOpenUid() {
        return (String) getDataNode().get(meta_from_openid, "");
    }

    public final long getFromUid() {
        return ((Long) getDataNode().get(meta_from_user_id, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.message.linker.ILinkerEnlargeGuestReplyContent
    public String getReplyPrompts() {
        return (String) getDataNode().get(meta_reply_prompts, null);
    }

    @Override // com.bytedance.android.livesdk.message.linker.ILinkerEnlargeGuestReplyContent
    public int getReplyType() {
        return ((Integer) getDataNode().get(meta_reply_type, 0)).intValue();
    }

    public final String getToOpenUid() {
        return (String) getDataNode().get(meta_to_openid, "");
    }

    public final long getToUid() {
        return ((Long) getDataNode().get(meta_to_user_id, 0L)).longValue();
    }

    public LinkerEnlargeGuestReplyContent() {
        super(ILinkerEnlargeGuestReplyContent.class);
    }

    @Override // com.bytedance.android.livesdk.message.linker.ILinkerEnlargeGuestReplyContent
    public String getFromUidString() {
        return UserIdCompat.Companion.userId(Long.valueOf(getFromUid()), getFromOpenUid());
    }

    @Override // com.bytedance.android.livesdk.message.linker.ILinkerEnlargeGuestReplyContent
    public String getToUidString() {
        return UserIdCompat.Companion.userId(Long.valueOf(getToUid()), getToOpenUid());
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("from_user_id", 1, c0a2z, null);
        meta_from_user_id = c21247917yk;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("from_openid", 5000, c260390A2g, null);
        meta_from_openid = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("to_user_id", 2, c0a2z, null);
        meta_to_user_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("to_openid", 5001, c260390A2g, null);
        meta_to_openid = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("reply_type", 3, C260330A2a.LIZJ, null);
        meta_reply_type = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("reply_prompts", 4, c260390A2g, null);
        meta_reply_prompts = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk3, c21247917yk2, c21247917yk6, c21247917yk5, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkerEnlargeGuestReplyContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerEnlargeGuestReplyContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(LinkerEnlargeGuestReplyContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
