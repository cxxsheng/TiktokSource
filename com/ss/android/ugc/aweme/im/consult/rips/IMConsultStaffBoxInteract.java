package com.ss.android.ugc.aweme.im.consult.rips;

import X.AbstractC1859050yMu;
import X.AbstractC1861480yQp;
import X.C0FF8;
import X.C1747030vSE;
import X.C1750780vYH;
import X.C1858640yMF;
import X.C1858680yMJ;
import X.C1860220yOn;
import X.InterfaceC1857260yK1;
import com.bytedance.im.core.live.LiveUserBox;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes31.dex */
public final class IMConsultStaffBoxInteract extends AbstractC1861480yQp implements InterfaceC1857260yK1 {
    public static final /* synthetic */ int s = 0;
    public final String l;

    /* renamed from: m, reason: collision with root package name */
    public final String f10567m;
    public final Conversation n;
    public final LiveUserBox o;
    public String p;
    public String q;
    public final int r;

    @Override // X.InterfaceC1857260yK1
    public final AbstractC1859050yMu LJ() {
        ConversationCoreInfo coreInfo;
        LiveUserBox liveUserBox = this.o;
        PlatformAbility.LIZIZ.getHostEnv().LJIIZILJ().getClass();
        if (C1858640yMF.LJIIL && liveUserBox != null) {
            IMBaseSession iMBaseSessionLIZJ = C1747030vSE.LIZJ(liveUserBox.LIZIZ, "IMConsultStaffBoxSession", true, true);
            if (iMBaseSessionLIZJ == null) {
                IMLog.LIZJ("LiveUserBox session null");
            } else {
                long j = liveUserBox.LIZ;
                if (j >= 0) {
                    iMBaseSessionLIZJ.LJJJJLL((int) j);
                }
                C1858680yMJ c1858680yMJ = new C1858680yMJ();
                c1858680yMJ.z = iMBaseSessionLIZJ.LJIIZILJ();
                String strLJFF = iMBaseSessionLIZJ.LJFF();
                strLJFF.toString();
                c1858680yMJ.LJJJ(strLJFF);
                c1858680yMJ.LJJJJL(iMBaseSessionLIZJ.LJIL());
                c1858680yMJ.LJJJJLL(iMBaseSessionLIZJ.LJJII());
                c1858680yMJ.w = liveUserBox.LIZIZ;
                c1858680yMJ.LJJIL(Integer.valueOf(R.drawable.im_session_custom_box));
                Conversation conversation = liveUserBox.LIZIZ;
                if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null) {
                    String str = coreInfo.getExt().get("a:s_service_provider_uid");
                    String str2 = coreInfo.getExt().get("a:s_service_provider_sec_uid");
                    c1858680yMJ.LJJLJLI(str);
                    c1858680yMJ.LJJLJ(str2);
                    C0FF8 c0ff8 = new C0FF8();
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LIZ = str;
                    userRequestParam.LIZIZ = str2;
                    UserRequestParam userRequestParam2 = c0ff8.LIZ;
                    userRequestParam2.LJ = "IMConsultMsgManager-SPUser";
                    IMUserRepository.LJIILJJIL(userRequestParam2, null);
                }
                c1858680yMJ.LJJJJJL();
                return c1858680yMJ;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x014f  */
    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC1857730yKm LJII() {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.consult.rips.IMConsultStaffBoxInteract.LJII():X.0yKm");
    }

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final void LJIILJJIL(int i, C1860220yOn mobContext) {
        Intrinsics.checkNotNullParameter(mobContext, "mobContext");
        this.g = i;
        if (this.p != null || this.q != null) {
            LJIIZILJ();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public IMConsultStaffBoxInteract(int i, String str, String str2, Conversation conversation, LiveUserBox box) {
        long jCoerceAtLeast;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(box, "box");
        if (conversation.getLastMessage() != null) {
            jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(conversation.getDraftTime(), C1750780vYH.LIZ(conversation.getLastMessage()));
        } else {
            jCoerceAtLeast = 0;
        }
        super("consult_staff_box", 45, jCoerceAtLeast, 0);
        this.l = str;
        this.f10567m = str2;
        this.n = conversation;
        this.o = box;
        this.r = i < 0 ? (int) conversation.getUnreadCount() : i;
    }
}
