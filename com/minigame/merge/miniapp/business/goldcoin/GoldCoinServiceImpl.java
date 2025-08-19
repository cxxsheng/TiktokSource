package com.minigame.merge.miniapp.business.goldcoin;

import X.C0IZ9;
import X.C1412905Ye;
import X.C473260IaP;
import X.C484670Iso;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.service.protocol.goldcoin.GoldCoinDialogCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.goldcoin.GoldCoinService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS31S0300100_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes4.dex */
public final class GoldCoinServiceImpl extends GoldCoinService {
    public final C484670Iso context;
    public volatile boolean isShowingDialog;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoldCoinServiceImpl(C484670Iso context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public final void LIZIZ(C1412905Ye c1412905Ye, long j, GoldCoinDialogCallback goldCoinDialogCallback) {
        if (!this.isShowingDialog) {
            if (((AuthorizationService) this.context.getService(AuthorizationService.class)).getAuthorizeManager().isGranted(MiniGamePermissions.GOLD_COIN_PAY)) {
                goldCoinDialogCallback.onComplete();
            } else {
                LIZ(c1412905Ye, j, goldCoinDialogCallback);
            }
        }
    }

    public final void LIZ(C1412905Ye c1412905Ye, long j, GoldCoinDialogCallback goldCoinDialogCallback) {
        String str;
        if (!this.isShowingDialog) {
            int iLIZJ = c1412905Ye.LIZJ();
            C484670Iso c484670Iso = this.context;
            C473260IaP c473260IaP = new C473260IaP("mp_payment_pop_show", c484670Iso, c484670Iso.e.getSchemeInfo(), null);
            if (iLIZJ == PopBoxType.NONE.getType()) {
                str = "coin_payment_notice";
            } else if (iLIZJ == PopBoxType.CONFIRM.getType()) {
                str = "coin_large_payment_notice";
            } else {
                str = "";
            }
            c473260IaP.LIZ.kv("pop_type", str);
            c473260IaP.LIZ();
            this.isShowingDialog = true;
            BdpPool.runOnMain(new ALambdaS31S0300100_11(this, j, c1412905Ye, goldCoinDialogCallback, 0));
        }
    }

    public final void reportMpPaymentPopClick(int i, boolean z, boolean z2) {
        String str;
        String str2;
        String str3;
        C484670Iso c484670Iso = this.context;
        C473260IaP c473260IaP = new C473260IaP("mp_payment_pop_click", c484670Iso, c484670Iso.e.getSchemeInfo(), null);
        PopBoxType popBoxType = PopBoxType.NONE;
        if (i == popBoxType.getType()) {
            str = "coin_payment_notice";
        } else if (i == PopBoxType.CONFIRM.getType()) {
            str = "coin_large_payment_notice";
        } else {
            str = "";
        }
        c473260IaP.LIZ.kv("pop_type", str);
        if (z) {
            str2 = "agree";
        } else {
            str2 = "cancel";
        }
        c473260IaP.LIZ.kv("btn_type", str2);
        if (z && i == popBoxType.getType()) {
            if (z2) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            c473260IaP.LIZIZ(str3, "is_default_agree");
        }
        c473260IaP.LIZ();
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.goldcoin.GoldCoinService
    public void requestGoldCoinPayConfirmResult(JSONArray jSONArray, long j, GoldCoinDialogCallback callback) {
        Object objCreateFailure;
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.isShowingDialog) {
            callback.onError(1);
            return;
        }
        if (jSONArray != null) {
            try {
                objCreateFailure = (List) new Gson().fromJson(jSONArray.toString(), new TypeToken<List<? extends C1412905Ye>>() { // from class: X.089o
                }.getType());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.bu.gol22.gol23", "regolcoipaycon13res", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = listEmptyList;
            }
            List list = (List) objCreateFailure;
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((C1412905Ye) next).LIZJ() == PopBoxType.CONFIRM.getType()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1412905Ye c1412905Ye = (C1412905Ye) next;
            if (c1412905Ye != null) {
                LIZ(c1412905Ye, j, callback);
            } else {
                LIZIZ(new C1412905Ye(PopBoxType.NONE.getType(), ""), j, callback);
            }
            Iterator it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (((C1412905Ye) next2).LIZJ() == PopBoxType.TOAST.getType()) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            C1412905Ye c1412905Ye2 = (C1412905Ye) next2;
            if (c1412905Ye2 != null) {
                ((BasicUiService) this.context.getService(BasicUiService.class)).showToast(c1412905Ye2.LIZ(), 0L);
                C484670Iso c484670Iso = this.context;
                C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_payment_toast_show", c484670Iso, c484670Iso.e.getSchemeInfo(), null);
                c473260IaPLIZ.LIZ.kv("toast_type", "coin_payment_exceed");
                c473260IaPLIZ.LIZ();
                return;
            }
            return;
        }
        LIZIZ(new C1412905Ye(PopBoxType.NONE.getType(), ""), j, callback);
    }
}
