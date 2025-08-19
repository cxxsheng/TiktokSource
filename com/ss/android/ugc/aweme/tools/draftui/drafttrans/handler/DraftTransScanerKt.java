package com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler;

import X.C0MDT;
import X.C2317371Fga;
import X.C755520Tdb;
import X.C765500Tth;
import X.C765970TuS;
import X.InterfaceC1382700lyb;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransActivity;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes24.dex */
public final class DraftTransScanerKt {
    public static final Object LIZIZ(Continuation<? super AwemeDraft> continuation) {
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new DraftTransScanerKt$getFirstAwemeDraft$2(null), continuation);
    }

    public static final boolean LIZ(String encryptContent, WeakReference activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(encryptContent, "encryptContent");
        try {
            if (!StringsKt__StringsJVMKt.startsWith$default(encryptContent, "aweme://draft/migrate?info=", false, 2, null)) {
                return false;
            }
            byte[] bArrDecode = Base64.decode(URLDecoder.decode(StringsKt__StringsKt.removePrefix(encryptContent, (CharSequence) "aweme://draft/migrate?info="), "UTF-8"), 2);
            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
            String str = new String(bArrDecode, Charsets.UTF_8);
            InterfaceC1382700lyb interfaceC1382700lybLIZJ = C765970TuS.LIZJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("analyzeDraftTransQRCode , content : ");
            sb.append(str);
            interfaceC1382700lybLIZJ.d(StringBuilderCache.release(sb));
            DraftTransQrCodeContent draftTransQrCodeContent = (DraftTransQrCodeContent) C765970TuS.LIZIZ().fromJson(str, DraftTransQrCodeContent.class);
            if (!draftTransQrCodeContent.LJII()) {
                return false;
            }
            if (draftTransQrCodeContent.LIZ() == C755520Tdb.LIZ) {
                if (C765500Tth.LJ() >= draftTransQrCodeContent.LIZIZ()) {
                    if (!Intrinsics.areEqual(C2317371Fga.LJJIII.getAccountService().getCurrentSecUserID(), draftTransQrCodeContent.LJFF())) {
                        DraftTransManager.LIZIZ().LIZIZ("receiver", "user", null);
                        Activity activity2 = (Activity) activity.get();
                        if (activity2 != null) {
                            DraftTransDialog.LJIIJJI(activity2);
                        }
                        return true;
                    }
                    Context context = (Context) activity.get();
                    Intrinsics.checkNotNull(draftTransQrCodeContent);
                    if (context != null) {
                        Intent intent = new Intent(context, (Class<?>) DraftTransActivity.class);
                        intent.putExtra("draft_trans_sender", false);
                        intent.putExtra("draft_trans_qr_code", draftTransQrCodeContent);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                    }
                    Activity activity3 = (Activity) activity.get();
                    if (activity3 != null) {
                        activity3.finish();
                        return true;
                    }
                    return true;
                }
                BuildersKt__Builders_commonKt.launch$default(C0MDT.LIZ(), C0MDT.LIZ, null, new DraftTransScanerKt$analyzeDraftTransQRCode$1$1(activity, null), 2, null);
                return true;
            }
            Activity activity4 = (Activity) activity.get();
            if (activity4 != null) {
                DraftTransDialog.LJII(activity4);
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dra.dra2.ha.dra57", "ana2drtra5qrcod", "java/lang/Exception", ProfileManager.VERSION);
            C765970TuS.LIZJ().LIZ(e);
            return false;
        }
    }
}
