package kotlin.jvm.internal;

import X.AbstractC801020VNp;
import X.AnonymousClass1164;
import X.C02TN;
import X.C0VMD;
import X.C0VO1;
import X.C0W2T;
import X.C0X1W;
import X.C1465205hf;
import X.C2323751Fqs;
import X.C784920Ujv;
import X.C800990VNm;
import X.C801000VNn;
import X.C801010VNo;
import X.C801030VNq;
import X.C801070VNu;
import X.C801500VPl;
import X.InterfaceC793790UyE;
import X.InterfaceC800920VNf;
import X.InterfaceC821540W4n;
import Y.AActionS203S0300000_19;
import Y.AConsumerS106S0100000_19;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.livesdk.dslservice.util.DSLMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.logout.AccountSwitcher;
import com.ss.android.ugc.aweme.account.business.switchaccount.PushSwitchAccountManager;
import com.ss.android.ugc.aweme.account.business.twostep.fragments.OnTwoStepFaceLiveAuthResult;
import com.ss.android.ugc.aweme.account.service.VerifyFaceLiveResponse;
import com.ss.android.ugc.aweme.account.ui.dialog.AccountStatusViewDialog;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.commerce.ChallengeLivePreviewManager;
import com.ss.android.ugc.aweme.face2face.v2.F2FSettingDialogFragmentV2;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.platformplayer.LivePlatformPlayer;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatPermission;
import com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragment;
import com.ss.android.ugc.aweme.setting.ui.PrivacyManagerChatSettingFragmentV2;
import com.ss.android.ugc.aweme.setting.ui.widget.PrivacyManagerChatSettingItem;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.pendant_base.playlet_incentive.FetchPendantEnter;
import com.ss.android.ugc.pendant_base.playlet_incentive.PlayletIncentiveComponent;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes13.dex */
public class ALambdaS101S1200000_19 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S1200000_19(Room room, ChallengeLivePreviewManager challengeLivePreviewManager, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = room;
        this.l2 = challengeLivePreviewManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S1200000_19(Room room, LivePlatformPlayer livePlatformPlayer, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = room;
        this.l2 = livePlatformPlayer;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS101S1200000_19(String str, String str2, User user, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = user;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS101S1200000_19 aLambdaS101S1200000_19, Object obj) {
        ((PrivacyManagerChatSettingFragmentV2) aLambdaS101S1200000_19.l2).HV(aLambdaS101S1200000_19.s0, (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS101S1200000_19 aLambdaS101S1200000_19, Object obj) {
        ((PlayletIncentiveComponent) aLambdaS101S1200000_19.l2).LJL((FetchPendantEnter) aLambdaS101S1200000_19.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS101S1200000_19 aLambdaS101S1200000_19, Object obj) {
        C784920Ujv error = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(error, "$this$error");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(((C2323751Fqs) aLambdaS101S1200000_19.l1).LIZ);
        sb.append("] Load Error: ");
        sb.append(aLambdaS101S1200000_19.s0);
        error.LIZIZ = StringBuilderCache.release(sb);
        error.LIZJ = (Throwable) aLambdaS101S1200000_19.l2;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS101S1200000_19 aLambdaS101S1200000_19, Object obj) {
        PrivacyManagerChatSettingFragment privacyManagerChatSettingFragment = (PrivacyManagerChatSettingFragment) aLambdaS101S1200000_19.l2;
        CommonItemView commonItemView = (CommonItemView) aLambdaS101S1200000_19.l1;
        String str = aLambdaS101S1200000_19.s0;
        privacyManagerChatSettingFragment.AV((Throwable) obj);
        commonItemView.setChecked(!commonItemView.LJIIIZ());
        privacyManagerChatSettingFragment.uV(str);
        privacyManagerChatSettingFragment.f.remove(str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS101S1200000_19 aLambdaS101S1200000_19, Object obj) {
        C784920Ujv logDebugInfo = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(logDebugInfo, "$this$logDebugInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS101S1200000_19.s0);
        sb.append("  ---  ");
        DSLMonitor dSLMonitor = (DSLMonitor) aLambdaS101S1200000_19.l2;
        Map map = (Map) aLambdaS101S1200000_19.l1;
        dSLMonitor.getClass();
        StringBuilder sb2 = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('[');
            sb3.append((String) entry.getKey());
            sb3.append(' ');
            sb3.append((String) entry.getValue());
            sb3.append("], ");
            sb2.append(StringBuilderCache.release(sb3));
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(string);
        logDebugInfo.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS101S1200000_19 aLambdaS101S1200000_19, Object obj) {
        C801500VPl vcdUser = (C801500VPl) obj;
        Intrinsics.checkNotNullParameter(vcdUser, "vcdUser");
        String uid = null;
        if (TextUtils.equals(vcdUser.LJII(), aLambdaS101S1200000_19.s0)) {
            vcdUser.LJIILJJIL = true;
            InterfaceC793790UyE interfaceC793790UyEVcdService = AccountProxyService.vcdService();
            ALambdaS338S0300000_19 aLambdaS338S0300000_19 = new ALambdaS338S0300000_19((User) aLambdaS101S1200000_19.l2, (User) vcdUser, (C801500VPl) aLambdaS101S1200000_19.l1, (Function1<? super Boolean, Unit>) 1);
            interfaceC793790UyEVcdService.getClass();
            AccountSwitcher.LIZ.getClass();
            AccountSwitcher.LJIILJJIL(null, vcdUser, false, aLambdaS338S0300000_19);
        } else {
            User user = (User) aLambdaS101S1200000_19.l2;
            if (user != null) {
                uid = user.getUid();
            }
            PushSwitchAccountManager.LIZJ("目标账号不是 vcd 账号", uid, vcdUser.LJIIIZ());
            ((Function1) aLambdaS101S1200000_19.l1).invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS101S1200000_19 aLambdaS101S1200000_19, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C1465205hf.LIZLLL.LIZIZ(aLambdaS101S1200000_19.s0) == null) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context context = ((CommonItemView) aLambdaS101S1200000_19.l1).getContext();
            if (context == null) {
                context = AppContextManager.INSTANCE.getApplicationContext();
            }
            DuxToastV2.makeShowSystemToast$default(duxToastV2, context, "网络失败，请稍后再试", null, null, 0, false, null, false, 252, null);
            AnonymousClass1164.LIZIZ.LJIIJJI().LIZJ("f2f_video_share_setting");
        } else {
            ((F2FSettingDialogFragmentV2) aLambdaS101S1200000_19.l2).changeSetting();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS101S1200000_19 aLambdaS101S1200000_19, Object obj) {
        Integer numValueOf;
        InterfaceC821540W4n spService;
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null && baseResponse.status_code == 0) {
            PrivacyManagerChatSettingFragment privacyManagerChatSettingFragment = (PrivacyManagerChatSettingFragment) aLambdaS101S1200000_19.l2;
            String str = aLambdaS101S1200000_19.s0;
            privacyManagerChatSettingFragment.getClass();
            IIMService iIMService = IMProxy.get();
            if (iIMService != null && (spService = iIMService.getSpService()) != null) {
                String json = GsonUtil.toJson(privacyManagerChatSettingFragment.xV());
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                spService.LJIIIZ(json);
            }
            EventBusWrapper.post(new C0W2T());
            privacyManagerChatSettingFragment.f.remove(str);
        } else {
            PrivacyManagerChatSettingFragment privacyManagerChatSettingFragment2 = (PrivacyManagerChatSettingFragment) aLambdaS101S1200000_19.l2;
            CommonItemView commonItemView = (CommonItemView) aLambdaS101S1200000_19.l1;
            String str2 = aLambdaS101S1200000_19.s0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("status_code = ");
            if (baseResponse != null) {
                numValueOf = Integer.valueOf(baseResponse.status_code);
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            privacyManagerChatSettingFragment2.AV(new Exception(StringBuilderCache.release(sb)));
            commonItemView.setChecked(!commonItemView.LJIIIZ());
            privacyManagerChatSettingFragment2.uV(str2);
            privacyManagerChatSettingFragment2.f.remove(str2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS101S1200000_19 aLambdaS101S1200000_19, Object obj) {
        boolean z;
        InterfaceC821540W4n spService;
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse != null && baseResponse.status_code == 0) {
            z = true;
        } else {
            z = false;
        }
        ChatPermission chatPermission = null;
        Integer numValueOf = null;
        if (!z) {
            PrivacyManagerChatSettingFragmentV2 privacyManagerChatSettingFragmentV2 = (PrivacyManagerChatSettingFragmentV2) aLambdaS101S1200000_19.l2;
            String str = aLambdaS101S1200000_19.s0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("status_code = ");
            if (baseResponse != null) {
                numValueOf = Integer.valueOf(baseResponse.status_code);
            }
            sb.append(numValueOf);
            privacyManagerChatSettingFragmentV2.HV(str, new Exception(StringBuilderCache.release(sb)));
        } else {
            PrivacyManagerChatSettingFragmentV2 privacyManagerChatSettingFragmentV22 = (PrivacyManagerChatSettingFragmentV2) aLambdaS101S1200000_19.l2;
            String str2 = aLambdaS101S1200000_19.s0;
            ChatPermission chatPermission2 = privacyManagerChatSettingFragmentV22.r;
            if (chatPermission2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lastChatPermission");
                chatPermission2 = null;
            }
            chatPermission2.LJIIJ(privacyManagerChatSettingFragmentV22.xV().LJ());
            ChatPermission chatPermission3 = privacyManagerChatSettingFragmentV22.r;
            if (chatPermission3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lastChatPermission");
                chatPermission3 = null;
            }
            chatPermission3.LJIIJJI(privacyManagerChatSettingFragmentV22.xV().LJFF());
            ChatPermission chatPermission4 = privacyManagerChatSettingFragmentV22.r;
            if (chatPermission4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lastChatPermission");
                chatPermission4 = null;
            }
            chatPermission4.LJIIIIZZ(privacyManagerChatSettingFragmentV22.xV().LIZIZ());
            ChatPermission chatPermission5 = privacyManagerChatSettingFragmentV22.r;
            if (chatPermission5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lastChatPermission");
                chatPermission5 = null;
            }
            chatPermission5.LJII(privacyManagerChatSettingFragmentV22.xV().LIZ());
            ChatPermission chatPermission6 = privacyManagerChatSettingFragmentV22.r;
            if (chatPermission6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lastChatPermission");
            } else {
                chatPermission = chatPermission6;
            }
            chatPermission.LJIIIZ(privacyManagerChatSettingFragmentV22.xV().LIZJ());
            IIMService iIMService = IMProxy.get();
            if (iIMService != null && (spService = iIMService.getSpService()) != null) {
                String json = GsonUtil.toJson(privacyManagerChatSettingFragmentV22.xV());
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                spService.LJIIIZ(json);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("yyyyyyyyyy mChatPermission is ");
            sb2.append(privacyManagerChatSettingFragmentV22.xV());
            IMLog.LIZ(StringBuilderCache.release(sb2));
            EventBusWrapper.post(new C0W2T());
            privacyManagerChatSettingFragmentV22.q.remove(str2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS101S1200000_19 aLambdaS101S1200000_19, Object obj) {
        int iIntValue;
        String string;
        Integer numLIZIZ;
        Integer numLIZ;
        String strLIZLLL;
        VerifyFaceLiveResponse verifyFaceLiveResponse = (VerifyFaceLiveResponse) obj;
        C800990VNm c800990VNmLJJLIIIJLJLI = verifyFaceLiveResponse.LJJLIIIJLJLI();
        if (c800990VNmLJJLIIIJLJLI != null && (numLIZ = c800990VNmLJJLIIIJLJLI.LIZ()) != null && numLIZ.intValue() == 1) {
            C801070VNu c801070VNu = (C801070VNu) aLambdaS101S1200000_19.l2;
            String str = aLambdaS101S1200000_19.s0;
            C800990VNm c800990VNmLJJLIIIJLJLI2 = verifyFaceLiveResponse.LJJLIIIJLJLI();
            if (c800990VNmLJJLIIIJLJLI2 != null) {
                strLIZLLL = c800990VNmLJJLIIIJLJLI2.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            AccountStatusViewDialog accountStatusViewDialog = c801070VNu.LIZJ;
            if (accountStatusViewDialog != null) {
                C0X1W.LIZ(accountStatusViewDialog);
            }
            C02TN.LIZ(0, "", true);
            c801070VNu.LIZIZ.LIZ(new C0VO1(strLIZLLL, null, 0, null, str));
            ((Ref.BooleanRef) aLambdaS101S1200000_19.l1).element = true;
        } else {
            C800990VNm c800990VNmLJJLIIIJLJLI3 = verifyFaceLiveResponse.LJJLIIIJLJLI();
            if (c800990VNmLJJLIIIJLJLI3 != null && (numLIZIZ = c800990VNmLJJLIIIJLJLI3.LIZIZ()) != null) {
                iIntValue = numLIZIZ.intValue();
            } else {
                iIntValue = -1;
            }
            C801070VNu c801070VNu2 = (C801070VNu) aLambdaS101S1200000_19.l2;
            C800990VNm c800990VNmLJJLIIIJLJLI4 = verifyFaceLiveResponse.LJJLIIIJLJLI();
            if (c800990VNmLJJLIIIJLJLI4 == null || (string = c800990VNmLJJLIIIJLJLI4.LIZJ()) == null) {
                string = ((C801070VNu) aLambdaS101S1200000_19.l2).LIZ.getString(R.string.__res_0x7f110878);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            c801070VNu2.LIZ(iIntValue, string);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS101S1200000_19 aLambdaS101S1200000_19, Object obj) {
        InterfaceC800920VNf interfaceC800920VNf;
        String string;
        AbstractC801020VNp abstractC801020VNp = (AbstractC801020VNp) obj;
        if (abstractC801020VNp instanceof C801030VNq) {
            Bundle arguments = ((OnTwoStepFaceLiveAuthResult) aLambdaS101S1200000_19.l2).a.getArguments();
            String str = "";
            if (arguments == null || (string = arguments.getString("verify_ticket", "")) == null) {
                string = "";
            }
            C0VMD c0vmd = new C0VMD(0);
            String str2 = aLambdaS101S1200000_19.s0;
            OnTwoStepFaceLiveAuthResult onTwoStepFaceLiveAuthResult = (OnTwoStepFaceLiveAuthResult) aLambdaS101S1200000_19.l2;
            c0vmd.LIZ = string;
            c0vmd.LIZJ = "account_verify_native";
            c0vmd.LIZLLL = ProfileManager.VERSION;
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            c0vmd.LIZIZ = str2;
            String str3 = onTwoStepFaceLiveAuthResult.c.get("flow");
            if (str3 != null) {
                str = str3;
            }
            c0vmd.LJ = str;
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            C801000VNn.LIZIZ(((OnTwoStepFaceLiveAuthResult) aLambdaS101S1200000_19.l2).a, c0vmd).LJIILIIL(new AConsumerS106S0100000_19((Function1) new ALambdaS242S0300000_19((OnTwoStepFaceLiveAuthResult) aLambdaS101S1200000_19.l2, (Context) aLambdaS101S1200000_19.l1, booleanRef, 12), 97), new AConsumerS106S0100000_19((Function1) new ALambdaS492S0200000_19((Context) aLambdaS101S1200000_19.l1, (OnTwoStepFaceLiveAuthResult) aLambdaS101S1200000_19.l2, 59), 97), new AActionS203S0300000_19(booleanRef, (Context) aLambdaS101S1200000_19.l1, (OnTwoStepFaceLiveAuthResult) aLambdaS101S1200000_19.l2, 1));
        } else if ((abstractC801020VNp instanceof C801010VNo) && (interfaceC800920VNf = ((OnTwoStepFaceLiveAuthResult) aLambdaS101S1200000_19.l2).b) != null) {
            C801010VNo c801010VNo = (C801010VNo) abstractC801020VNp;
            interfaceC800920VNf.onError(c801010VNo.LIZ, c801010VNo.LIZIZ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS101S1200000_19 r9, java.lang.Object r10) {
        /*
            com.ss.android.ugc.aweme.live.feedpage.CheckUserLiveStatusResponse r10 = (com.ss.android.ugc.aweme.live.feedpage.CheckUserLiveStatusResponse) r10
            java.util.List r0 = r10.getData()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r6 = r0.iterator()
        Lf:
            boolean r0 = r6.hasNext()
            r4 = 0
            if (r0 == 0) goto L2d
            java.lang.Object r5 = r6.next()
            r0 = r5
            X.0UXu r0 = (X.C778190UXu) r0
            if (r0 == 0) goto Lf
            long r3 = r0.LIZ()
            r1 = 443(0x1bb, double:2.19E-321)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto Lf
            r7.add(r5)
            goto Lf
        L2d:
            int r0 = r7.size()
            if (r0 <= 0) goto L6d
            java.lang.Object r0 = r7.get(r4)
        L37:
            X.0UXu r0 = (X.C778190UXu) r0
            r7 = 0
            if (r0 == 0) goto Lb6
            java.util.List r0 = r0.LIZIZ()
            if (r0 == 0) goto Lb6
            java.lang.String r6 = r9.s0
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r3 = r0.iterator()
        L4e:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L6f
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus r0 = (com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus) r0
            long r0 = r0.LIZLLL()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto L4e
            r5.add(r2)
            goto L4e
        L6d:
            r0 = 0
            goto L37
        L6f:
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r5, r0)
            r3.<init>(r0)
            java.util.Iterator r2 = r5.iterator()
        L7e:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L96
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus r0 = (com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus) r0
            long r0 = r0.LIZJ()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r3.add(r0)
            goto L7e
        L96:
            int r0 = r3.size()
            if (r0 <= 0) goto Lc7
            java.lang.Object r0 = r3.get(r4)
        La0:
            java.lang.Number r0 = (java.lang.Number) r0
            long r3 = r0.longValue()
            int r0 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r0 == 0) goto Lb6
            java.lang.Object r0 = r9.l1
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            long r1 = r0.getId()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto Lc4
        Lb6:
            r2 = 0
            java.lang.Object r1 = r9.l2
            com.ss.android.ugc.aweme.challenge.ui.header.widget.commerce.ChallengeLivePreviewManager r1 = (com.ss.android.ugc.aweme.challenge.ui.header.widget.commerce.ChallengeLivePreviewManager) r1
            boolean r0 = r1.o
            if (r0 == r2) goto Lc4
            r1.o = r2
            r1.LJIILIIL()
        Lc4:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lc7:
            java.lang.Long r0 = java.lang.Long.valueOf(r7)
            goto La0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS101S1200000_19.invoke$5(kotlin.jvm.internal.ALambdaS101S1200000_19, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$7(kotlin.jvm.internal.ALambdaS101S1200000_19 r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS101S1200000_19.invoke$7(kotlin.jvm.internal.ALambdaS101S1200000_19, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S1200000_19(String str, CommonItemView commonItemView, F2FSettingDialogFragmentV2 f2FSettingDialogFragmentV2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = commonItemView;
        this.l2 = f2FSettingDialogFragmentV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S1200000_19(PlayletIncentiveComponent playletIncentiveComponent, FetchPendantEnter fetchPendantEnter, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = playletIncentiveComponent;
        this.l1 = fetchPendantEnter;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S1200000_19(OnTwoStepFaceLiveAuthResult onTwoStepFaceLiveAuthResult, String str, Context context, int i) {
        super(1);
        this.$t = i;
        this.l2 = onTwoStepFaceLiveAuthResult;
        this.s0 = str;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S1200000_19(PrivacyManagerChatSettingFragmentV2 privacyManagerChatSettingFragmentV2, PrivacyManagerChatSettingItem privacyManagerChatSettingItem, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = privacyManagerChatSettingFragmentV2;
        this.l1 = privacyManagerChatSettingItem;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS101S1200000_19(String str, String str2, DSLMonitor dSLMonitor, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.s0 = str;
        this.l2 = str2;
        this.l1 = dSLMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S1200000_19(C2323751Fqs c2323751Fqs, String str, Throwable th, int i) {
        super(1);
        this.$t = i;
        this.l1 = c2323751Fqs;
        this.s0 = str;
        this.l2 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S1200000_19(C801070VNu c801070VNu, String str, Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.l2 = c801070VNu;
        this.s0 = str;
        this.l1 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS101S1200000_19(PrivacyManagerChatSettingFragment privacyManagerChatSettingFragment, CommonItemView commonItemView, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = privacyManagerChatSettingFragment;
        this.l1 = commonItemView;
        this.s0 = str;
    }
}
