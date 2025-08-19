package com.ss.android.ugc.aweme.im.consult.rips;

import X.AbstractC1859050yMu;
import X.AbstractC1861480yQp;
import X.C0FF8;
import X.C1747030vSE;
import X.C1750780vYH;
import X.C1858640yMF;
import X.C1858690yMK;
import X.InterfaceC1857260yK1;
import com.bytedance.im.core.live.LiveConsultBox;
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
public final class IMConsultCustomBoxInteract extends AbstractC1861480yQp implements InterfaceC1857260yK1 {
    public static final /* synthetic */ int q = 0;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final String f10566m;
    public final String n;
    public final Conversation o;
    public final LiveConsultBox p;

    @Override // X.InterfaceC1857260yK1
    public final AbstractC1859050yMu LJ() {
        ConversationCoreInfo coreInfo;
        LiveConsultBox liveConsultBox = this.p;
        PlatformAbility.LIZIZ.getHostEnv().LJIIZILJ().getClass();
        if (C1858640yMF.LJIIJJI && liveConsultBox != null) {
            IMBaseSession iMBaseSessionLIZJ = C1747030vSE.LIZJ(liveConsultBox.LIZIZ, "IMConsultCustomBoxSession", true, true);
            if (iMBaseSessionLIZJ == null) {
                IMLog.e("IMCustomBoxSession", "onConversationBoxUpdate session null");
            } else {
                long j = liveConsultBox.LIZ;
                if (j >= 0) {
                    iMBaseSessionLIZJ.LJJJJLL((int) j);
                }
                C1858690yMK c1858690yMK = new C1858690yMK();
                c1858690yMK.z = iMBaseSessionLIZJ.LJIIZILJ();
                c1858690yMK.LJJJ(iMBaseSessionLIZJ.LJFF());
                c1858690yMK.LJJJJL(iMBaseSessionLIZJ.LJIL());
                c1858690yMK.LJJJJLL(iMBaseSessionLIZJ.LJJII());
                c1858690yMK.w = liveConsultBox.LIZIZ;
                c1858690yMK.LJJIL(Integer.valueOf(R.drawable.im_session_custom_box));
                Conversation conversation = liveConsultBox.LIZIZ;
                if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null) {
                    String str = coreInfo.getExt().get("a:s_service_provider_uid");
                    String str2 = coreInfo.getExt().get("a:s_service_provider_sec_uid");
                    c1858690yMK.LJJLJLI(str);
                    c1858690yMK.LJJLJ(str2);
                    C0FF8 c0ff8 = new C0FF8();
                    UserRequestParam userRequestParam = c0ff8.LIZ;
                    userRequestParam.LIZ = str;
                    userRequestParam.LIZIZ = str2;
                    UserRequestParam userRequestParam2 = c0ff8.LIZ;
                    userRequestParam2.LJ = "consult-box-SPUser";
                    IMUserRepository.LJIILJJIL(userRequestParam2, null);
                }
                c1858690yMK.LJJJJJL();
                return c1858690yMK;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0108  */
    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC1857730yKm LJII() {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.consult.rips.IMConsultCustomBoxInteract.LJII():X.0yKm");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public IMConsultCustomBoxInteract(int i, String str, String str2, Conversation conversation, LiveConsultBox box) {
        long jCoerceAtLeast;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(box, "box");
        if (conversation.getLastMessage() != null) {
            jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(conversation.getDraftTime(), C1750780vYH.LIZ(conversation.getLastMessage()));
        } else {
            jCoerceAtLeast = 0;
        }
        super("cusser_custom_box", 44, jCoerceAtLeast, 0);
        this.l = i;
        this.f10566m = str;
        this.n = str2;
        this.o = conversation;
        this.p = box;
    }
}
