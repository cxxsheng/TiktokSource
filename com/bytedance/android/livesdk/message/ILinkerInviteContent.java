package com.bytedance.android.livesdk.message;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkerInviteContent extends InterfaceC21248217yn<ILinkerInviteContentBridge>, ILinkerInviteContentBridge {
    public static final Companion Companion = Companion.LIZ;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IAnchorLinkUserBridge getAnchorLinkUser();

    String getBattleAttachedInfoStr();

    String getClientAttachedInfoStr();

    @Override // X.InterfaceC21248217yn
    /* synthetic */ Object getFlexInstance();

    long getFromUserId();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge
    /* synthetic */ int getInviteSource();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge
    /* synthetic */ List<IAnchorLinkUserBridge> getInviteeFollowUsers();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge
    /* synthetic */ List<IAnchorLinkUserBridge> getInviterUsers();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge
    /* synthetic */ boolean getInviterWithAudience();

    String getSecFromUserId();

    long getWaitSec();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247917yk LJ;
        public static final C21247917yk LJFF;
        public static final C21247917yk LJI;
        public static final C21247817yj LJII;

        public static C21247817yj LIZ() {
            return LJII;
        }

        static {
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk = new C21247917yk("client_attached_info", 32, c260390A2g, null);
            LIZIZ = c21247917yk;
            C21247917yk c21247917yk2 = new C21247917yk("battle_attached_info", 38, c260390A2g, null);
            LIZJ = c21247917yk2;
            C0A2Z c0a2z = C0A2Z.LIZJ;
            C21247917yk c21247917yk3 = new C21247917yk("from_user_id", 1, c0a2z, null);
            LIZLLL = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("sec_from_user_id", 6, c260390A2g, null);
            LJ = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("wait_sec", 29, c0a2z, null);
            LJFF = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("invite_user", 31, new C21247617yh("webcast.data.ListUser"), AFLambdaS301S0000000_5.get$arr$(1243));
            LJI = c21247917yk6;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk6, c21247917yk5, c21247917yk4, c21247917yk, c21247917yk2, c21247917yk3};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ILinkerInviteContentExtensionImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkerInviteContent");
            ArrayList arrayList = new ArrayList();
            Class cls = new Class[]{ILinkerInviteContentBridge.class}[0];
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
            } while (i < 6);
            LJII = new C21247817yj(ILinkerInviteContentExtensionImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }
}
