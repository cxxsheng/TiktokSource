package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2584909xs;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.PreviewExposeData.ChatMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class PreviewChatMessage extends FlexModelBase<IPreviewChatMessage> implements IPreviewChatMessage, InterfaceC2508409lX, C07WH {
    public static final C2584909xs Companion = new C2584909xs();
    public static final InterfaceC21248117ym<PreviewChatMessage> META;
    public static final InterfaceC21252217zR meta_content;
    public static final InterfaceC21252217zR meta_nick_name;
    public static final InterfaceC21252217zR meta_nick_name_color;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("nick_name")
    public String nickName;

    @SerializedName("nick_name_color")
    public String nickNameColor;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreviewChatMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewChatMessage
    public String getContent() {
        return (String) getDataNode().get(meta_content, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewChatMessage
    public String getNickName() {
        return (String) getDataNode().get(meta_nick_name, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IPreviewChatMessage
    public String getNickNameColor() {
        return (String) getDataNode().get(meta_nick_name_color, null);
    }

    public void setContent(String str) {
        getDataNode().set(meta_content, str);
    }

    public void setNickName(String str) {
        getDataNode().set(meta_nick_name, str);
    }

    public void setNickNameColor(String str) {
        getDataNode().set(meta_nick_name_color, str);
    }

    public PreviewChatMessage() {
        super(IPreviewChatMessage.class);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("nick_name", 1, c260390A2g, null);
        meta_nick_name = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("nick_name_color", 2, c260390A2g, null);
        meta_nick_name_color = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_CONTENT, 3, c260390A2g, null);
        meta_content = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PreviewChatMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PreviewExposeData.ChatMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(PreviewChatMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
