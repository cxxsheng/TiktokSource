package com.ss.android.ugc.aweme.openplatform.im.handler;

import X.C0LG2;
import X.C0LG9;
import X.C0LGB;
import X.C0LHN;
import X.C0LHO;
import X.C0LHP;
import X.C543730LEa;
import X.C544660LHp;
import X.C544770LIa;
import X.C544910LIo;
import android.app.Activity;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactSelectPanelService;
import com.ss.android.ugc.aweme.im.service.service.IImShareServiceKt;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class IMShareDspMusicHandler extends IMShareHandler {
    public final Lazy LJIIIZ;
    public final String LJIIJ;
    public final int LJIIJJI;
    public final String LJIIL;

    @Override // com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler
    public final String LIZLLL() {
        return this.LJIIL;
    }

    @Override // com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler
    public final String LJ() {
        return this.LJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler
    public final int LJFF() {
        return this.LJIIJJI;
    }

    @Override // com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler
    public final boolean LJI() {
        if (C544660LHp.LIZ().LIZLLL() == 1) {
            return true;
        }
        return false;
    }

    public final C544770LIa LJIILIIL() {
        return (C544770LIa) this.LJIIIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler
    public final boolean LIZIZ() {
        if (LJIILIIL() == null) {
            LJIIIIZZ(20002, "Params parsing error, media resource type difference you pass");
            return false;
        }
        C544770LIa c544770LIaLJIILIIL = LJIILIIL();
        if (c544770LIaLJIILIIL != null && c544770LIaLJIILIIL.checkArgs()) {
            return super.LIZIZ();
        }
        LJIIIIZZ(20002, "Params parsing error, media resource type difference you pass");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.openplatform.im.handler.IMShareHandler
    public final Object LIZJ(Activity activity, C543730LEa c543730LEa, Continuation<? super Unit> continuation) {
        String strLJFF;
        String strLJ;
        String str;
        String str2;
        String str3;
        String str4;
        int i;
        String str5;
        C0LGB c0lgbLJIIIIZZ;
        C0LG9 c0lg9LJ;
        C0LGB c0lgbLJIIIIZZ2;
        C0LG9 c0lg9LJ2;
        C0LG2 c0lg2LJ = c543730LEa.LJ();
        String str6 = "";
        if (c0lg2LJ == null || (c0lgbLJIIIIZZ2 = c0lg2LJ.LJIIIIZZ()) == null || (c0lg9LJ2 = c0lgbLJIIIIZZ2.LJ()) == null || (strLJFF = c0lg9LJ2.LJFF()) == null) {
            strLJFF = "";
        }
        C0LG2 c0lg2LJ2 = c543730LEa.LJ();
        if (c0lg2LJ2 == null || (c0lgbLJIIIIZZ = c0lg2LJ2.LJIIIIZZ()) == null || (c0lg9LJ = c0lgbLJIIIIZZ.LJ()) == null || (strLJ = c0lg9LJ.LJ()) == null) {
            strLJ = "";
        }
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.itemType("luna_page");
        C544770LIa c544770LIaLJIILIIL = LJIILIIL();
        if (c544770LIaLJIILIIL == null || (str = c544770LIaLJIILIIL.LIZ) == null) {
            str = "";
        }
        builder.LIZJ("music_id", str);
        C544770LIa c544770LIaLJIILIIL2 = LJIILIIL();
        if (c544770LIaLJIILIIL2 == null || (str2 = c544770LIaLJIILIIL2.LIZIZ) == null) {
            str2 = "";
        }
        builder.LIZJ("music_name", str2);
        C544770LIa c544770LIaLJIILIIL3 = LJIILIIL();
        if (c544770LIaLJIILIIL3 == null || (str3 = c544770LIaLJIILIIL3.LIZJ) == null) {
            str3 = "";
        }
        builder.LIZJ("music_author_name", str3);
        C544770LIa c544770LIaLJIILIIL4 = LJIILIIL();
        if (c544770LIaLJIILIIL4 == null || (str4 = c544770LIaLJIILIIL4.LIZLLL) == null) {
            str4 = "";
        }
        builder.LIZJ("thumb_url", str4);
        C544770LIa c544770LIaLJIILIIL5 = LJIILIIL();
        if (c544770LIaLJIILIIL5 != null) {
            i = c544770LIaLJIILIIL5.LJ;
        } else {
            i = 0;
        }
        builder.LIZIZ("music_msg_type", Boxing.boxInt(i));
        String callerPackage = this.LIZJ.callerPackage;
        Intrinsics.checkNotNullExpressionValue(callerPackage, "callerPackage");
        builder.LIZJ(Constants.PACKAGE_NAME, callerPackage);
        builder.LIZJ("app_name", strLJFF);
        builder.LIZJ("app_icon", strLJ);
        String mClientKey = this.LIZJ.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(mClientKey, "mClientKey");
        builder.LIZJ("client_key", mClientKey);
        builder.LJIIJ.putBoolean("from_third_part", true);
        builder.LJIIJ.putInt("third_share_type", this.LJIIJJI);
        builder.LJIIJ.putBoolean("hideToast", true);
        C544910LIo c544910LIo = new C544910LIo();
        c544910LIo.LIZ.setShareType(this.LJIIJJI);
        c544910LIo.LIZ.setAppName(strLJFF);
        c544910LIo.LIZ.setAppIcon(strLJ);
        String str7 = this.LIZJ.callerPackage;
        if (str7 == null) {
            str7 = "";
        }
        c544910LIo.LIZ.setPackageName(str7);
        String str8 = this.LIZJ.LIZIZ;
        if (str8 == null) {
            str8 = "";
        }
        c544910LIo.LIZ.setClientKey(str8);
        String callerVersion = this.LIZJ.getCallerVersion();
        if (callerVersion != null) {
            str6 = callerVersion;
        }
        c544910LIo.LIZIZ(str6);
        if (C0LHO.LIZ()) {
            str5 = ProfileManager.VERSION;
        } else {
            str5 = "0";
        }
        c544910LIo.LIZ(str5);
        c544910LIo.LIZ.setSdkLaunchTime(Boxing.boxLong(this.LIZ));
        c544910LIo.LIZ.setShareLaunchTime(Boxing.boxLong(this.LIZIZ));
        builder.LJIIJ.putSerializable("third_share_param", c544910LIo.LIZ);
        SharePackage sharePackage = new SharePackage(builder);
        IImShareServiceKt.appendSendMsgResponseParams(sharePackage, MapsKt__MapsKt.mapOf(TuplesKt.to("local_share_id", this.LIZJ.LJIIIIZZ), TuplesKt.to("is_open_platform", ProfileManager.VERSION)));
        IExternalContactSelectPanelService contactSelectPanelService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getContactSelectPanelService();
        EnterRelationParams.V2.getClass();
        EnterRelationParams enterRelationParams = EnterRelationParams.Companion.LIZ(1, null).LIZ;
        enterRelationParams.b = sharePackage;
        contactSelectPanelService.enterChooseContact(activity, enterRelationParams);
        LJIIIZ();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMShareDspMusicHandler(long j, long j2, C0LHN request, Bundle intentBundle, Function2<? super C0LHN, ? super C0LHP, Unit> onSuccess, Function2<? super C0LHN, ? super C0LHP, Unit> onFail) {
        String str;
        super(j, j2, request, intentBundle, onSuccess, onFail);
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(intentBundle, "intentBundle");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(request, 228));
        this.LJIIJ = "im.share";
        this.LJIIJJI = 12;
        C544770LIa c544770LIaLJIILIIL = LJIILIIL();
        this.LJIIL = (c544770LIaLJIILIIL == null || (str = c544770LIaLJIILIIL.LIZ) == null) ? "" : str;
    }
}
