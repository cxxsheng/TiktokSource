package com.bytedance.android.livesdk.message.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.chatroom.model.LinkerConfirmUnsilenceContent;
import com.bytedance.android.livesdk.chatroom.model.LinkerPrepareInviteContent;
import com.bytedance.android.livesdk.chatroom.model.LinkerPrepareReplyContent;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IMainLinkerMessage extends InterfaceC21248217yn<ILinkerMessageBridge>, ILinkerMessageBridge {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    /* synthetic */ String getExtraStr();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    LinkerConfirmUnsilenceContent getLinkerConfirmUnsilenceContent();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    LinkerPrepareInviteContent getLinkerPrepareInviteContent();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge
    LinkerPrepareReplyContent getLinkerPrepareReplyContent();

    void setLinkerConfirmUnsilenceContent(LinkerConfirmUnsilenceContent linkerConfirmUnsilenceContent);

    void setLinkerPrepareInviteContent(LinkerPrepareInviteContent linkerPrepareInviteContent);

    void setLinkerPrepareReplyContent(LinkerPrepareReplyContent linkerPrepareReplyContent);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247817yj LJ;

        static {
            C21247917yk c21247917yk = new C21247917yk("linker_confirm_unsilence_content", 59, new C21247617yh("webcast.im.LinkerConfirmUnsilenceContent"), AFLambdaS301S0000000_5.get$arr$(1562));
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("linker_prepare_invite_content", 57, new C21247617yh("webcast.im.LinkerPrepareInviteContent"), AFLambdaS301S0000000_5.get$arr$(1563));
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk("linker_prepare_reply_content", 58, new C21247617yh("webcast.im.LinkerPrepareReplyContent"), AFLambdaS301S0000000_5.get$arr$(1564));
            LIZLLL = c21247917yk3;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk3, c21247917yk2};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IMainLinkerMessageExtensionImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkMessage");
            ArrayList arrayList = new ArrayList();
            Class cls = new Class[]{ILinkerMessageBridge.class}[0];
            if (cls instanceof Class) {
                arrayList.add(cls);
            }
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 3);
            LJ = new C21247817yj(IMainLinkerMessageExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
