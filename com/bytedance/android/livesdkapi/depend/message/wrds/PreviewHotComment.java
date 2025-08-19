package com.bytedance.android.livesdkapi.depend.message.wrds;

import X.AbstractC915910Zpi;
import X.C0A19;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.PreviewFeaturedChatSyncData.ChatItem")
/* loaded from: classes51.dex */
public final class PreviewHotComment extends AbstractC915910Zpi implements InterfaceC2508409lX {
    public static final C0A19 Companion = new C0A19();
    public static final InterfaceC21248117ym<PreviewHotComment> META;
    public static final InterfaceC21252217zR meta_event_time;
    public static final InterfaceC21252217zR meta_featured_chat;
    public static final InterfaceC21252217zR meta_guide_text;
    public static final InterfaceC21252217zR meta_msg_id;
    public static final InterfaceC21252217zR meta_type;
    public transient FlexDataNode dataNode;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreviewHotComment(ProtoReader reader) {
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

    public PreviewHotComment() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("msg_id", 1, c0a2z, null);
        meta_msg_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("type", 5, c0a2z, null);
        meta_type = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("featured_chat", 2, c260390A2g, null);
        meta_featured_chat = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("event_time", 3, c0a2z, null);
        meta_event_time = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("guide_text", 4, c260390A2g, null);
        meta_guide_text = c21247917yk5;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk5, c21247917yk, c21247917yk2, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PreviewHotComment.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.PreviewFeaturedChatSyncData.ChatItem");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 5);
        META = new C21247717yi(PreviewHotComment.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
