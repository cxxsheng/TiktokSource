package com.ss.android.ugc.aweme.im.sdk.verify;

import X.C0FQE;
import X.C1728540uyP;
import X.C1740710vI2;
import Y.AConsumerS123S0100000_36;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImNewCertExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.UnderAgeVerifySetting;
import com.ss.android.ugc.aweme.im.sdk.setting.RealNameCheckSetting;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.verify.RealNameManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS49S0001000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class RealNameManager {
    public static DmtDialog LIZIZ;
    public static boolean LIZJ;
    public static final RealNameManager LIZ = new RealNameManager();
    public static final Set<Integer> LIZLLL = SetsKt__SetsKt.setOf((Object[]) new Integer[]{Integer.valueOf(IMCMD.ADD_CONVERSATION_PARTICIPANTS.getValue()), Integer.valueOf(IMCMD.CREATE_CONVERSATION_V2.getValue()), Integer.valueOf(IMCMD.SET_CONVERSATION_CORE_INFO.getValue()), Integer.valueOf(IMCMD.UPDATE_GROUP.getValue())});

    @JvmStatic
    public static final void LIZLLL(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processForXr:");
        sb.append(i);
        IMLog.i("RealNameManager", StringBuilderCache.release(sb));
        Observable.just(Integer.valueOf(i)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS49S0001000_36(i, 1), 77), new AConsumerS123S0100000_36(new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.verify.RealNameManager$processForXr$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                CrashlyticsWrapper.catchException(new RuntimeException(th));
                return Unit.INSTANCE;
            }
        }, 77));
    }

    @JvmStatic
    public static final void LIZIZ(Integer num) {
        final String str;
        String str2;
        LIZ.getClass();
        DmtDialog dmtDialog = LIZIZ;
        if ((dmtDialog == null || !dmtDialog.isShowing()) && num != null) {
            if (num.intValue() != 8400 && num.intValue() != 8401) {
                return;
            }
            if (C0FQE.LIZIZ() != null && C0FQE.LIZIZ().getAgeStage() == 1) {
                str = "teen";
            } else {
                str = "adult";
            }
            final Activity activityLIZ = C1728540uyP.LIZ();
            if (activityLIZ == null) {
                CrashlyticsWrapper.log("CheckCodeManager checkAndShowRealNameConfirm activity is null");
                return;
            }
            int iIntValue = num.intValue();
            if (iIntValue != 8400) {
                if (iIntValue != 8401) {
                    str2 = (String) UnderAgeVerifySetting.LIZ.getValue();
                } else {
                    str2 = "系统正在实名认证中，请稍后再试";
                }
            } else {
                str2 = "为保护你的信息与身份安全，请在完成实名认证后再执行操作，你可以点击去认证进行认证";
            }
            DmtDialog.Builder builder = new DmtDialog.Builder(activityLIZ);
            builder.setTitle(R.string.__res_0x7f11b4d6);
            builder.setMessage(str2);
            if (num.intValue() == 8400) {
                PlatformAbility.LIZIZ.getHostEnv().LJIIIIZZ();
                builder.setPositiveButton("去认证", new DialogInterface.OnClickListener() { // from class: X.0yJW
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        if (C0FQE.LIZIZ() != null && C0FQE.LIZIZ().getBindPhone() != null) {
                            String bindPhone = C0FQE.LIZIZ().getBindPhone();
                            Intrinsics.checkNotNull(bindPhone);
                            if (bindPhone.length() == 0) {
                                PlatformAbility.LIZIZ.getAccount().LJIIJJI(activityLIZ, null, null);
                                return;
                            }
                        }
                        if (((Boolean) ImNewCertExperiment.LIZ.getValue()).booleanValue()) {
                            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", "chat"), TuplesKt.to("popup_type", str));
                            RealNameManager realNameManager = RealNameManager.LIZ;
                            Activity activity = activityLIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("im_");
                            sb.append("chat");
                            String strRelease = StringBuilderCache.release(sb);
                            realNameManager.getClass();
                            RealNameManager.LIZJ(activity, strRelease, mapMutableMapOf);
                            return;
                        }
                        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                        String str3 = platformAbility.getCommonFeed().LIZ(activityLIZ) + "&enter_from=chat&popup_type=" + str;
                        Intrinsics.checkNotNullExpressionValue(str3, "toString(...)");
                        platformAbility.getLive().openLiveBrowser(str3, new Bundle(), activityLIZ);
                    }
                });
                builder.setNegativeButton(R.string.__res_0x7f113d12, (DialogInterface.OnClickListener) null);
            } else if (num.intValue() == 8401) {
                builder.setPositiveButton("我知道了", new DialogInterface.OnClickListener() { // from class: X.0yJa
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                    }
                });
            }
            DmtDialog dmtDialogCreate = builder.create();
            LIZIZ = dmtDialogCreate;
            if (dmtDialogCreate != null) {
                dmtDialogCreate.showDmtDialog();
            }
        }
    }

    @JvmStatic
    public static final void LIZ(final int i, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errorCode: ");
        sb.append(i);
        sb.append(" scence: ");
        sb.append(scene);
        IMLog.i(StringBuilderCache.release(sb));
        if (i == -1) {
            return;
        }
        LIZ.getClass();
        if (!LIZJ) {
            LIZJ = true;
            ImTask.callInBackground("RealNameManager_showAppVerifyDialog", new Callable() { // from class: X.0FVi
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    InterfaceC1745400vPb account = PlatformAbility.LIZIZ.getAccount();
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject());
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    account.LJIIZILJ(i, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, MapsKt__MapsKt.emptyMap());
                    RealNameManager.LIZJ = false;
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public static void LIZJ(Activity activity, String str, Map map) {
        String strRelease;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, str);
        if (((Boolean) RealNameCheckSetting.LIZ.getValue()).booleanValue() && Intrinsics.areEqual(str, "im_chat")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(C1740710vI2.LIZ());
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "1128";
        }
        pairArr[1] = TuplesKt.to("cert_app_id", strRelease);
        pairArr[2] = TuplesKt.to("flow", "webcast_common");
        pairArr[3] = TuplesKt.to(MiPushMessage.KEY_EXTRA, GsonUtil.LJIIJJI(map));
        PlatformAbility.LIZIZ.getCert().LIZIZ(activity, MapsKt__MapsKt.hashMapOf(pairArr), null);
    }
}
