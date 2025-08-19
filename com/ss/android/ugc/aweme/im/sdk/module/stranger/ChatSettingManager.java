package com.ss.android.ugc.aweme.im.sdk.module.stranger;

import X.C0FEA;
import X.C0W2T;
import X.C1233080i5H;
import X.C1754050vdY;
import X.C1849320y7D;
import X.C1849750y7u;
import X.C1849760y7v;
import X.C1866710yZG;
import X.InterfaceC1651906Sc;
import Y.AConsumerS123S0100000_36;
import android.graphics.drawable.Drawable;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.module.stranger.ChatSettingManager;
import com.ss.android.ugc.aweme.im.sdk.view.SettingControlItemDialog;
import com.ss.android.ugc.aweme.im.service.experiment.StrangerDisturbForceUpdateSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatPermission;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS152S1100000_27;
import kotlin.jvm.internal.ALambdaS76S2100000_36;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ChatSettingManager {
    public static boolean LJIIIIZZ;
    public final FragmentActivity LIZ;
    public final C1233080i5H LIZIZ;
    public final ConcurrentHashSet<String> LIZJ = new ConcurrentHashSet<>();
    public SettingControlItemDialog LIZLLL;
    public ChatPermission LJ;
    public final Lazy LJFF;
    public ChatPermission LJI;
    public final Lazy LJII;

    public final ChatPermission LJI() {
        return (ChatPermission) this.LJFF.getValue();
    }

    public final void LIZJ() {
        MutableLiveData<Integer> mutableLiveData;
        int i;
        C1233080i5H c1233080i5H = this.LIZIZ;
        if (c1233080i5H != null && (mutableLiveData = c1233080i5H.a) != null) {
            if (this.LJ.LJ()) {
                i = 0;
            } else if (!this.LJ.LJFF() && !this.LJ.LIZ()) {
                if (this.LJ.LIZIZ()) {
                    i = 2;
                } else if (this.LJ.LIZJ()) {
                    i = 4;
                } else {
                    i = 3;
                }
            } else {
                i = 1;
            }
            mutableLiveData.setValue(Integer.valueOf(i));
        }
    }

    public final void LJFF() {
        if (((Boolean) StrangerDisturbForceUpdateSetting.LIZ.getValue()).booleanValue() && !this.LJ.LJ() && !this.LJ.LJFF() && !this.LJ.LIZ() && !this.LJ.LIZIZ() && !this.LJ.LIZJ()) {
            LJ("friend");
        } else {
            if (this.LJ.LJ() || !this.LJ.LJFF()) {
                return;
            }
            LJ("follow");
        }
    }

    public final void LJIIJJI() {
        ChatPermission chatPermissionLJI = LJI();
        if (chatPermissionLJI != null) {
            chatPermissionLJI.LJIIJ(this.LJ.LJ());
        }
        ChatPermission chatPermissionLJI2 = LJI();
        if (chatPermissionLJI2 != null) {
            chatPermissionLJI2.LJIIJJI(this.LJ.LJFF());
        }
        ChatPermission chatPermissionLJI3 = LJI();
        if (chatPermissionLJI3 != null) {
            chatPermissionLJI3.LJIIIIZZ(this.LJ.LIZIZ());
        }
        ChatPermission chatPermissionLJI4 = LJI();
        if (chatPermissionLJI4 != null) {
            chatPermissionLJI4.LJII(this.LJ.LIZ());
        }
        ChatPermission chatPermissionLJI5 = LJI();
        if (chatPermissionLJI5 != null) {
            chatPermissionLJI5.LJIIIZ(this.LJ.LIZJ());
        }
    }

    public static String LJII(ChatPermission chatPermission) {
        if (chatPermission.LJ()) {
            return "total";
        }
        if (chatPermission.LJFF()) {
            return "familiar";
        }
        if (chatPermission.LIZ()) {
            return "following";
        }
        if (chatPermission.LIZIZ()) {
            return "friends";
        }
        return "nobody";
    }

    public final void LIZLLL(String str) {
        ChatPermission chatPermissionLJI = LJI();
        if (chatPermissionLJI != null) {
            this.LJ.LJIIJ(chatPermissionLJI.LJ());
            this.LJ.LJIIJJI(chatPermissionLJI.LJFF());
            this.LJ.LJIIIIZZ(chatPermissionLJI.LIZIZ());
            this.LJ.LJII(chatPermissionLJI.LIZ());
            this.LJ.LJIIIZ(chatPermissionLJI.LIZJ());
        }
        LIZJ();
        this.LIZJ.remove(str);
    }

    public final void LJ(String str) {
        LIZ(str);
        Observable<BaseResponse> observableLIZIZ = PlatformAbility.LIZIZ.getSettings().LIZIZ(this.LJ);
        if (observableLIZIZ != null) {
            observableLIZIZ.observeOn(AndroidSchedulers.mainThread()).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS152S1100000_27(this, str, 3), 57), new AConsumerS123S0100000_36((Function1) new ALambdaS152S1100000_27(this, str, 4), 57));
        }
    }

    public final void LJIIL(String str) {
        LJIIJJI();
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        String json = GsonUtil.toJson(this.LJ);
        c1754050vdYLJ.LIZLLL = null;
        c1754050vdYLJ.LIZ.storeString("key_chat_permission", json);
        EventBusWrapper.post(new C0W2T());
        this.LIZJ.remove(str);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public final void LIZ(String str) {
        switch (str.hashCode()) {
            case -1268958287:
                if (str.equals("follow")) {
                    LJIIJ(false, false, true, true, true);
                    return;
                }
                break;
            case -1266283874:
                if (str.equals("friend")) {
                    LJIIJ(false, false, true, false, true);
                    return;
                }
                break;
            case 3344133:
                if (str.equals("mate")) {
                    LJIIJ(false, false, false, false, true);
                    return;
                }
                break;
            case 1787621494:
                if (str.equals("stranger")) {
                    LJIIJ(true, true, true, true, true);
                    return;
                }
                break;
        }
        LJIIJ(false, false, false, false, false);
    }

    public ChatSettingManager(FragmentActivity fragmentActivity, C1233080i5H c1233080i5H) {
        this.LIZ = fragmentActivity;
        this.LIZIZ = c1233080i5H;
        ChatPermission chatPermissionLJIIIIZZ = C1754050vdY.LJ().LJIIIIZZ();
        Intrinsics.checkNotNullExpressionValue(chatPermissionLJIIIIZZ, "getChatPermission(...)");
        this.LJ = chatPermissionLJIIIIZZ;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 509));
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(612));
        LIZJ();
    }

    public final void LIZIZ(int i, String str) {
        if (i >= 0 && i < 5) {
            this.LIZJ.add(str);
            LIZ(str);
            LIZJ();
            ChatPermission chatPermission = this.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set chat set ");
            sb.append(chatPermission);
            IMLog.LIZIZ("yyyyyyyy", StringBuilderCache.release(sb));
            Observable<BaseResponse> observableLIZIZ = PlatformAbility.LIZIZ.getSettings().LIZIZ(chatPermission);
            if (observableLIZIZ != null) {
                observableLIZIZ.observeOn(AndroidSchedulers.mainThread()).subscribeOn(ImThreadManager.LIZLLL()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS152S1100000_27(this, str, 5), 57), new AConsumerS123S0100000_36((Function1) new ALambdaS152S1100000_27(this, str, 6), 57));
            }
        }
    }

    public final void LJIIIIZZ(String str, String str2) {
        ChatPermission chatPermission = this.LJI;
        if (chatPermission == null) {
            return;
        }
        Intrinsics.checkNotNull(chatPermission);
        String strLJII = LJII(chatPermission);
        String strLJII2 = LJII(this.LJ);
        if (!Intrinsics.areEqual(strLJII, strLJII2)) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("from_button_status", strLJII);
            c1849320y7D.LJJIFFI("to_button_status", strLJII2);
            if (str2 == null) {
                str2 = "";
            }
            c1849320y7D.LJJIFFI("enter_from", str2);
            if (str == null) {
                str = "";
            }
            c1849320y7D.LJJIFFI("enter_method", str);
            C1866710yZG.LJFF("message_privacy_button_click", c1849320y7D.builder());
        }
    }

    public final void LJIIIZ(String str, final String str2) {
        int iIntValue;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        final String str3 = str;
        if (this.LIZ == null) {
            return;
        }
        SettingControlItemDialog settingControlItemDialog = this.LIZLLL;
        if ((settingControlItemDialog == null || !settingControlItemDialog.isShowing()) && this.LIZ != null) {
            ArrayList arrayList = new ArrayList();
            FragmentActivity fragmentActivity = this.LIZ;
            C1233080i5H c1233080i5H = this.LIZIZ;
            if (c1233080i5H != null && (mutableLiveData = c1233080i5H.a) != null && (value = mutableLiveData.getValue()) != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            final SettingControlItemDialog settingControlItemDialog2 = new SettingControlItemDialog(fragmentActivity, iIntValue, arrayList, C0FEA.LIZ(R.string.__res_0x7f114d1f), true, R.style.__res_0x7f120897);
            this.LIZLLL = settingControlItemDialog2;
            settingControlItemDialog2.setOnDismissListener(new ALambdaS76S2100000_36(this, str2, str3, 1));
            final boolean z = C1754050vdY.LJ().LIZ.getBoolean("key_chat_setting_every_protected", false);
            InterfaceC1651906Sc interfaceC1651906Sc = new InterfaceC1651906Sc() { // from class: X.0yIN
                @Override // X.InterfaceC1651906Sc
                public final void onItemClick(final int i) {
                    final String str4;
                    C1233080i5H c1233080i5H2;
                    MutableLiveData<Integer> mutableLiveData2;
                    Integer value2;
                    this.LIZ.getClass();
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    str4 = "nobody";
                                } else if (i != 4) {
                                    str4 = "";
                                } else {
                                    str4 = "mate";
                                }
                            } else {
                                str4 = "friend";
                            }
                        } else {
                            str4 = "follow";
                        }
                    } else {
                        str4 = "stranger";
                    }
                    FragmentManager supportFragmentManager = null;
                    if (z && i >= 0 && i < 2) {
                        DuxToast.showToast(C1740710vI2.LIZJ(), R.string.__res_0x7f114c54, (Drawable) null);
                        return;
                    }
                    final ChatSettingManager chatSettingManager = this.LIZ;
                    final String str5 = str3;
                    final String str6 = str2;
                    if (!chatSettingManager.LIZJ.contains(str4) && ((c1233080i5H2 = chatSettingManager.LIZIZ) == null || (mutableLiveData2 = c1233080i5H2.a) == null || (value2 = mutableLiveData2.getValue()) == null || value2.intValue() != i)) {
                        if (Intrinsics.areEqual(str4, "nobody")) {
                            InterfaceC1856270yIQ settings = PlatformAbility.LIZIZ.getSettings();
                            FragmentActivity fragmentActivity2 = chatSettingManager.LIZ;
                            if (fragmentActivity2 != null) {
                                supportFragmentManager = fragmentActivity2.getSupportFragmentManager();
                            }
                            settings.LIZJ(supportFragmentManager, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.stranger.ChatSettingManager$syncToNet$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                    if (bool.booleanValue()) {
                                        chatSettingManager.LIZIZ(i, str4);
                                    }
                                    chatSettingManager.LIZJ.remove(str4);
                                    chatSettingManager.LJIIIIZZ(str6, str5);
                                    return Unit.INSTANCE;
                                }
                            });
                        } else {
                            chatSettingManager.LIZIZ(i, str4);
                        }
                    }
                    settingControlItemDialog2.dismiss();
                }
            };
            for (Pair pair : (Pair[]) this.LJII.getValue()) {
                C1849760y7v c1849760y7v = new C1849760y7v();
                String title = (String) pair.getSecond();
                Intrinsics.checkNotNullParameter(title, "title");
                c1849760y7v.LIZ = title;
                c1849760y7v.LIZIZ = ((Number) pair.getFirst()).intValue();
                c1849760y7v.LIZJ = interfaceC1651906Sc;
                arrayList.add(new C1849750y7u(c1849760y7v));
            }
            settingControlItemDialog2.setNeedCancelButton(false);
            this.LJI = new ChatPermission(this.LJ.LIZIZ(), this.LJ.LIZ(), this.LJ.LJFF(), this.LJ.LJ(), false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(settingControlItemDialog2);
            String strLJII = LJII(this.LJ);
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("button_status", strLJII);
            String str4 = "";
            if (str3 == null) {
                str3 = "";
            }
            c1849320y7D.LJJIFFI("enter_from", str3);
            if (str2 != null) {
                str4 = str2;
            }
            c1849320y7D.LJJIFFI("enter_method", str4);
            C1866710yZG.LJFF("message_privacy_enter", c1849320y7D.builder());
        }
    }

    public final void LJIIJ(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.LJ.LJIIJ(z);
        this.LJ.LJIIJJI(z2);
        this.LJ.LJIIIIZZ(z3);
        this.LJ.LJII(z4);
        this.LJ.LJIIIZ(z5);
    }
}
