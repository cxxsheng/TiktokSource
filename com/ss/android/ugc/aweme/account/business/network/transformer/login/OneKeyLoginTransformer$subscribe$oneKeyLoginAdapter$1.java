package com.ss.android.ugc.aweme.account.business.network.transformer.login;

import X.AbstractC794690Uzg;
import X.C0V2E;
import X.C793860UyL;
import X.C793990UyY;
import X.C795040V0p;
import X.C795740V3h;
import X.C797950VBu;
import X.C798360VDj;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.log.AccountLoginAlogHelper;
import io.reactivex.MaybeEmitter;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;

/* loaded from: classes13.dex */
public final class OneKeyLoginTransformer$subscribe$oneKeyLoginAdapter$1 extends AbstractC794690Uzg {
    public final /* synthetic */ C795740V3h LJFF;
    public final /* synthetic */ OneKeyLoginTransformer LJI;
    public final /* synthetic */ MaybeEmitter<C795040V0p> LJII;

    public final void LJIIIIZZ(C795040V0p c795040V0p) {
        this.LJFF.LIZIZ();
        C797950VBu c797950VBu = C798360VDj.LIZIZ;
        c797950VBu.LJ();
        if (c795040V0p != null) {
            C793990UyY.LIZ = "success";
            C0V2E.LIZJ(0, this.LJI.LJII(c795040V0p.LIZ));
            OneKeyLoginTransformer oneKeyLoginTransformer = this.LJI;
            oneKeyLoginTransformer.getClass();
            c797950VBu.LJI("carrier_one_key");
            c797950VBu.LIZ(oneKeyLoginTransformer.LJII(c795040V0p.LIZ));
            AccountLoginAlogHelper.ALogLoginPart aLogLoginPart = AccountLoginAlogHelper.ALogLoginPart.ONE_LOGIN_BY_TOKEN;
            AccountLoginAlogHelper.ALogLoginMethod aLogLoginMethod = AccountLoginAlogHelper.ALogLoginMethod.ONE_LOGIN;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJI.LIZLLL.getFrom());
            sb.append(this.LJI.LIZLLL.getMobile());
            AccountLoginAlogHelper.LJ(aLogLoginPart, aLogLoginMethod, StringBuilderCache.release(sb));
            MaybeEmitter<C795040V0p> maybeEmitter = this.LJII;
            C793860UyL.LIZ(maybeEmitter, new ALambdaS544S0200000_19((MaybeEmitter) maybeEmitter, (MaybeEmitter<C795040V0p>) c795040V0p, (C795040V0p) 23));
        } else {
            MaybeEmitter<C795040V0p> maybeEmitter2 = this.LJII;
            C793860UyL.LIZ(maybeEmitter2, new ALambdaS850S0100000_19(maybeEmitter2, (MaybeEmitter<C795040V0p>) 196));
        }
        MaybeEmitter<C795040V0p> maybeEmitter3 = this.LJII;
        C793860UyL.LIZ(maybeEmitter3, new ALambdaS850S0100000_19(maybeEmitter3, (MaybeEmitter<C795040V0p>) 197));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:4|(15:15|(1:17)|14|41|18|21|(1:23)|24|(1:40)(1:30)|31|(1:33)|34|(1:36)(1:39)|37|38)(1:10)|11|(1:13)|14|41|18|21|(0)|24|(2:26|40)(0)|31|(0)|34|(0)(0)|37|38) */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r11, "c.s.a.u.aw.ac.bu.n.tra19.log4.OneKeyLoginTransformer$subscribe$oneKeyLoginAdapter$1", "onLoginError", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r11, "aweme-account-throwable");
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0148  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(final X.C0V1C r20) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.network.transformer.login.OneKeyLoginTransformer$subscribe$oneKeyLoginAdapter$1.LJII(X.0V1C):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneKeyLoginTransformer$subscribe$oneKeyLoginAdapter$1(C795740V3h c795740V3h, OneKeyLoginTransformer oneKeyLoginTransformer, MaybeEmitter<C795040V0p> maybeEmitter, Context context) {
        super(context);
        this.LJFF = c795740V3h;
        this.LJI = oneKeyLoginTransformer;
        this.LJII = maybeEmitter;
    }
}
