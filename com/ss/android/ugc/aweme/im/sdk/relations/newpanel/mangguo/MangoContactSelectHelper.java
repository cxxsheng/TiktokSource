package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo;

import X.C0LKR;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1752360vap;
import X.C1754270vdu;
import X.C1838710xq6;
import X.C1838840xqJ;
import X.C1838980xqX;
import X.C1840110xsM;
import X.C1841960xvL;
import X.C575850MbU;
import X.InterfaceC1831370xeG;
import X.InterfaceC1838970xqW;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABMangoContactWithActivitySetting;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.crossproess.ContactSelectActivity;
import com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.settings.IMMangoSharePanelGroupCheckEnableSettings;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.mango.MangoClickInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.ALambdaS155S0400000_36;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes31.dex */
public final class MangoContactSelectHelper {
    public static final MangoContactSelectHelper LIZ = new MangoContactSelectHelper();
    public static Job LIZIZ;

    public static String LIZ(C575850MbU c575850MbU) {
        MangoClickInfo mangoClickInfo;
        String schema;
        String strLIZ;
        if (c575850MbU == null || (mangoClickInfo = c575850MbU.LJIIJ) == null || (schema = mangoClickInfo.getSchema()) == null || (strLIZ = IMExtKt.LIZ(schema, "task_info", FormatExtensionKtKt.toJSONString(c575850MbU.LJIIIIZZ))) == null) {
            return "";
        }
        return strLIZ;
    }

    public static Boolean LIZLLL(IMContact iMContact) {
        if (iMContact instanceof IMUser) {
            return Boolean.TRUE;
        }
        if (iMContact instanceof IMConversation) {
            return Boolean.valueOf(!((IMConversation) iMContact).isGroupChat());
        }
        return null;
    }

    public static boolean LIZIZ(IMContact iMContact) {
        String str;
        if (iMContact instanceof IMConversation) {
            IMConversation iMConversation = (IMConversation) iMContact;
            if (iMConversation.isGroupChat()) {
                C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
                if (c1838840xqJ.LIZJ().LIZIZ(iMConversation.getConversationId())) {
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(iMConversation.getConversationId());
                    if (c1838840xqJ.LIZJ().LJII(conversationLJII)) {
                        str = "本群已封禁，无法分享";
                    } else if (!c1838840xqJ.LIZJ().LJIIIZ(conversationLJII)) {
                        str = "非本群成员，无法分享";
                    } else {
                        str = "本群已解散，无法分享";
                    }
                    DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                    Context applicationContext = C1740710vI2.LIZJ().getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    DuxToastV2.makeShowSystemToast$default(duxToastV2, applicationContext, str, null, null, 0, false, null, false, 252, null);
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static void LJIIIZ(FragmentActivity context, C575850MbU c575850MbU) {
        IMLog2.LJIIJ(IMModuleTag.MANGO_CONTACT, "startMangoContactSelectPanelNormally", null);
        if (ABMangoContactWithActivitySetting.LIZ()) {
            ALambdaS509S0200000_36 aLambdaS509S0200000_36 = new ALambdaS509S0200000_36(context, c575850MbU, 68);
            Intrinsics.checkNotNullParameter(context, "context");
            ContactSelectActivity.e = aLambdaS509S0200000_36;
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent(context, (Class<?>) ContactSelectActivity.class));
            return;
        }
        LJFF(context, context, c575850MbU, false);
    }

    public static void LJIIIIZZ(FragmentActivity activity, C575850MbU c575850MbU) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Job job = LIZIZ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        IMModuleTag iMModuleTag = IMModuleTag.MANGO_CONTACT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startMangoContactSelectPanel  params = ");
        sb.append(c575850MbU);
        sb.append(' ');
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (c575850MbU == null) {
            return;
        }
        if (c575850MbU.LJIJ && ((Boolean) IMMangoSharePanelGroupCheckEnableSettings.LIZ.getValue()).booleanValue()) {
            ImThreadManager imThreadManager = ImThreadManager.LIZ;
            LIZIZ = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(ImThreadManager.LIZIZ()), null, null, new MangoContactSelectHelper$startMangoContactSelectPanel$1(c575850MbU, activity, null), 3, null);
        } else {
            IMLog2.LJIIJ(iMModuleTag, "startMangoContactSelectPanel online", null);
            LJIIIZ(activity, c575850MbU);
        }
    }

    public static void LIZJ(IMConversation iMConversation, InterfaceC1838970xqW interfaceC1838970xqW, C575850MbU c575850MbU) {
        BottomSheetDialog bottomSheetDialog;
        C1838980xqX pageInfo;
        if (interfaceC1838970xqW != null && (pageInfo = interfaceC1838970xqW.getPageInfo()) != null) {
            bottomSheetDialog = pageInfo.LIZ.u;
        } else {
            bottomSheetDialog = null;
        }
        InterfaceC1831370xeG interfaceC1831370xeG = c575850MbU.LJIIL;
        if (interfaceC1831370xeG != null) {
            interfaceC1831370xeG.LIZ(null, iMConversation, new ALambdaS155S0400000_36(iMConversation, c575850MbU, bottomSheetDialog, interfaceC1838970xqW, 12));
        } else {
            LJIIJJI(iMConversation, c575850MbU, bottomSheetDialog, null, true);
        }
    }

    public static void LJ(boolean z, String str, C575850MbU c575850MbU) {
        ChatRoomEnterType chatRoomEnterType;
        boolean needHalfFloat;
        IMModuleTag iMModuleTag = IMModuleTag.MANGO_CONTACT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("realEnterChatAndSchema  isSingleChat = ");
        sb.append(z);
        sb.append(" conversationId = ");
        sb.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (c575850MbU == null) {
            IMLog2.LIZJ(iMModuleTag, "realEnterChatAndSchema params == null");
            return;
        }
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        Context contextLIZJ = C1740710vI2.LIZJ();
        if (z) {
            chatRoomEnterType = ChatRoomEnterType.TypeFriend;
        } else {
            chatRoomEnterType = ChatRoomEnterType.TypeGroup;
        }
        C0LKR c0lkr = new C0LKR(chatRoomEnterType.getIntValue());
        c0lkr.LIZLLL = str;
        c0lkr.LJI = c575850MbU.LJFF;
        c0lkr.LJII = c575850MbU.LJI;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> map = c575850MbU.LJII;
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        linkedHashMap.put("params_for_activity", "2025mango");
        c0lkr.LIZIZ(linkedHashMap);
        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
        MangoClickInfo mangoClickInfo = c575850MbU.LJIIJ;
        if (mangoClickInfo != null) {
            needHalfFloat = mangoClickInfo.getNeedHalfFloat();
        } else {
            needHalfFloat = false;
        }
        businessExtra.setNeedHalfScreen(needHalfFloat);
        businessExtra.setEnterFromEnum(40);
        if (ABMangoContactWithActivitySetting.LIZ()) {
            businessExtra.setHalfContainerType(1);
        }
        businessExtra.setActionType(4);
        businessExtra.setOpenSchema(LIZ(c575850MbU));
        businessExtra.setMangoTaskInfo(c575850MbU.LJIIIIZZ);
        businessExtra.setSkipMultiActivityChecking(true);
        c0lkr.LJIIIIZZ = businessExtra;
        iChatRoomServiceLIZIZ.LJJLIIIJJI(contextLIZJ, c0lkr.LIZ(), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03a8  */
    /* JADX WARN: Type inference failed for: r11v15, types: [X.0xsJ] */
    /* JADX WARN: Type inference failed for: r11v19, types: [T, com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.entrance.OutShareListEntrance, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(final androidx.fragment.app.FragmentActivity r20, final androidx.fragment.app.FragmentActivity r21, final X.C575850MbU r22, final boolean r23) {
        /*
            Method dump skipped, instructions count: 957
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoContactSelectHelper.LJFF(androidx.fragment.app.FragmentActivity, androidx.fragment.app.FragmentActivity, X.0MbU, boolean):void");
    }

    public static void LJIIJ(C575850MbU c575850MbU, IMContact iMContact, FragmentActivity fragmentActivity, FragmentActivity fragmentActivity2, InterfaceC1838970xqW interfaceC1838970xqW) {
        int i;
        Integer num;
        C1840110xsM c1840110xsMLIZ;
        FragmentActivity fragmentActivity3 = fragmentActivity2;
        MangoClickInfo mangoClickInfo = c575850MbU.LJIIJ;
        if (mangoClickInfo != null && mangoClickInfo.getNeedHalfFloatAfterSendMessage()) {
            i = 2;
        } else {
            i = 0;
        }
        C1838710xq6 c1838710xq6 = null;
        if (ABMangoContactWithActivitySetting.LIZ()) {
            num = 1;
        } else {
            num = null;
        }
        MangoClickInfo mangoClickInfo2 = c575850MbU.LJIIJ;
        if ((mangoClickInfo2 != null && mangoClickInfo2.getHideSnackBar()) || ABMangoContactWithActivitySetting.LIZ()) {
            c1838710xq6 = new C1838710xq6(0);
        }
        if (!LIZIZ(iMContact)) {
            if (iMContact != null) {
                C1752360vap c1752360vap = C1752360vap.LIZ;
                if (!ABMangoContactWithActivitySetting.LIZ()) {
                    fragmentActivity3 = fragmentActivity;
                }
                C1752360vap.LIZ(c1752360vap, null, iMContact, null, fragmentActivity3, null, null, null, c1838710xq6, Integer.valueOf(i), num, 112);
            }
            if (interfaceC1838970xqW != null && (c1840110xsMLIZ = interfaceC1838970xqW.LIZ()) != null) {
                c1840110xsMLIZ.LIZIZ();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e7  */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, io.reactivex.disposables.Disposable] */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0Fsj] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJII(com.ss.android.ugc.aweme.im.service.model.IMContact r12, final java.lang.String r13, final java.lang.String r14, final java.lang.String r15, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.model.SharePanelInviteAction> r16) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoContactSelectHelper.LJII(com.ss.android.ugc.aweme.im.service.model.IMContact, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void LJIIJJI(IMContact iMContact, C575850MbU c575850MbU, BottomSheetDialog bottomSheetDialog, InterfaceC1838970xqW interfaceC1838970xqW, boolean z) {
        boolean zBooleanValue;
        C1840110xsM c1840110xsMLIZ;
        String schema;
        Activity topActivity;
        int i;
        String strReplace$default;
        String str;
        IMModuleTag iMModuleTag = IMModuleTag.MANGO_CONTACT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryEnterChatAndSchema params = ");
        sb.append(c575850MbU);
        String strReplace$default2 = null;
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (iMContact != null && c575850MbU != null) {
            MangoClickInfo mangoClickInfo = c575850MbU.LJIIJ;
            if (mangoClickInfo != null && !mangoClickInfo.getNeedEnter()) {
                MangoClickInfo mangoClickInfo2 = c575850MbU.LJIIJ;
                if (mangoClickInfo2 != null) {
                    schema = mangoClickInfo2.getSchema();
                } else {
                    schema = null;
                }
                if (!TextUtils.isEmpty(schema)) {
                    String strLIZ = LIZ(c575850MbU);
                    Boolean boolLIZLLL = LIZLLL(iMContact);
                    String strLIZIZ = C1841960xvL.LIZIZ(iMContact);
                    String secUid = iMContact.getSecUid();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("realExecuteSchema  schema = ");
                    sb2.append(strLIZ);
                    sb2.append(" conversationId = ");
                    sb2.append(strLIZIZ);
                    sb2.append(" secUid = ");
                    sb2.append(secUid);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                    if (strLIZ.length() != 0 && (topActivity = ActivityStack.getTopActivity()) != null) {
                        String str2 = "";
                        if (!TextUtils.isEmpty(strLIZIZ) && StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) "CONVERSATION_ID", false, 2, (Object) null)) {
                            if (strLIZIZ == null) {
                                strLIZIZ = "";
                            }
                            i = 2;
                            strReplace$default = StringsKt__StringsJVMKt.replace$default(strLIZ, "CONVERSATION_ID", strLIZIZ, false, 4, (Object) null);
                        } else {
                            i = 2;
                            strReplace$default = strLIZ;
                        }
                        if (!TextUtils.isEmpty(secUid) && StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) "OTHER_SEC_ID", false, i, (Object) null)) {
                            if (strReplace$default != null) {
                                if (secUid != null) {
                                    str2 = secUid;
                                }
                                strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, "OTHER_SEC_ID", str2, false, 4, (Object) null);
                            } else {
                                strReplace$default = null;
                            }
                        }
                        if (boolLIZLLL != null && StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) "TYPE", false, i, (Object) null)) {
                            if (strReplace$default != null) {
                                if (Intrinsics.areEqual(boolLIZLLL, Boolean.TRUE)) {
                                    str = "0";
                                } else {
                                    str = ProfileManager.VERSION;
                                }
                                strReplace$default2 = StringsKt__StringsJVMKt.replace$default(strReplace$default, "TYPE", str, false, 4, (Object) null);
                            }
                            strReplace$default = strReplace$default2;
                        }
                        SmartRouter.buildRoute(topActivity, strReplace$default).open();
                    }
                }
            } else {
                Boolean boolLIZLLL2 = LIZLLL(iMContact);
                if (boolLIZLLL2 != null) {
                    zBooleanValue = boolLIZLLL2.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                String strLIZIZ2 = C1841960xvL.LIZIZ(iMContact);
                if (!TextUtils.isEmpty(strLIZIZ2)) {
                    LJ(zBooleanValue, strLIZIZ2, c575850MbU);
                }
            }
            MangoClickInfo mangoClickInfo3 = c575850MbU.LJIIJ;
            if ((mangoClickInfo3 == null || mangoClickInfo3.getClosePage()) && bottomSheetDialog != null) {
                bottomSheetDialog.dismiss();
            }
            MangoClickInfo mangoClickInfo4 = c575850MbU.LJIIJ;
            if (mangoClickInfo4 != null && mangoClickInfo4.getNeedWithText() && !z && interfaceC1838970xqW != null && (c1840110xsMLIZ = interfaceC1838970xqW.LIZ()) != null) {
                c1840110xsMLIZ.LJ(iMContact);
                return;
            }
            return;
        }
        IMLog2.LIZJ(iMModuleTag, "tryEnterChatAndSchema null");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004b A[PHI: r13
      0x004b: PHI (r13v4 java.lang.String) = (r13v0 java.lang.String), (r13v5 java.lang.String) binds: [B:22:0x0049, B:20:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0055 A[PHI: r13
      0x0055: PHI (r13v1 java.lang.String) = (r13v0 java.lang.String), (r13v4 java.lang.String), (r13v4 java.lang.String) binds: [B:22:0x0049, B:24:0x004d, B:26:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058 A[PHI: r13 r14
      0x0058: PHI (r13v3 java.lang.String) = (r13v1 java.lang.String), (r13v4 java.lang.String) binds: [B:28:0x0056, B:26:0x0053] A[DONT_GENERATE, DONT_INLINE]
      0x0058: PHI (r14v2 java.lang.String) = (r14v0 java.lang.String), (r14v3 java.lang.String) binds: [B:28:0x0056, B:26:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(X.C575850MbU r18, com.ss.android.ugc.aweme.im.service.model.PanelEvent r19, com.google.android.material.bottomsheet.BottomSheetDialog r20, X.InterfaceC1838970xqW r21, X.InterfaceC1840100xsL r22, kotlin.coroutines.Continuation<? super kotlin.Unit> r23) {
        /*
            r17 = this;
            r4 = r23
            r9 = r19
            r10 = r20
            r6 = r21
            r8 = r22
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoContactSelectHelper$selectClick$1
            r11 = r17
            if (r0 == 0) goto Lb4
            r3 = r4
            com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoContactSelectHelper$selectClick$1 r3 = (com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoContactSelectHelper$selectClick$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto Lb4
            int r2 = r2 - r1
            r3.label = r2
        L1e:
            java.lang.Object r5 = r3.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r1 = 2
            r4 = 1
            if (r0 == 0) goto L32
            if (r0 == r4) goto L79
            if (r0 != r1) goto Lbb
            kotlin.ResultKt.throwOnFailure(r5)
        L31:
            return r5
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            com.ss.android.ugc.aweme.im.service.model.IMContact r7 = r9.getImContact()
            if (r7 != 0) goto L3e
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3e:
            java.lang.String r15 = ""
            r5 = r18
            if (r5 == 0) goto L48
            java.lang.String r13 = r5.LJFF
            if (r13 != 0) goto L4b
        L48:
            r13 = r15
            if (r5 == 0) goto L55
        L4b:
            com.ss.android.ugc.aweme.im.service.model.mango.MangoClickInfo r0 = r5.LJIIJ
            if (r0 == 0) goto L55
            java.lang.String r14 = r0.getRequestScene()
            if (r14 != 0) goto L58
        L55:
            r14 = r15
            if (r5 == 0) goto L63
        L58:
            com.ss.android.ugc.aweme.im.service.model.mango.MangoClickInfo r0 = r5.LJIIJ
            if (r0 == 0) goto L63
            java.lang.String r0 = r0.getRequestExtra()
            if (r0 == 0) goto L63
            r15 = r0
        L63:
            r3.L$0 = r9
            r3.L$1 = r10
            r3.L$2 = r6
            r3.L$3 = r8
            r3.L$4 = r7
            r3.label = r4
            r12 = r7
            r16 = r3
            java.lang.Object r5 = r11.LJII(r12, r13, r14, r15, r16)
            if (r5 != r2) goto L90
            return r2
        L79:
            java.lang.Object r7 = r3.L$4
            com.ss.android.ugc.aweme.im.service.model.IMContact r7 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r7
            java.lang.Object r8 = r3.L$3
            X.0xsL r8 = (X.InterfaceC1840100xsL) r8
            java.lang.Object r6 = r3.L$2
            X.0xqW r6 = (X.InterfaceC1838970xqW) r6
            java.lang.Object r10 = r3.L$1
            com.google.android.material.bottomsheet.BottomSheetDialog r10 = (com.google.android.material.bottomsheet.BottomSheetDialog) r10
            java.lang.Object r9 = r3.L$0
            com.ss.android.ugc.aweme.im.service.model.PanelEvent r9 = (com.ss.android.ugc.aweme.im.service.model.PanelEvent) r9
            kotlin.ResultKt.throwOnFailure(r5)
        L90:
            com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.model.SharePanelInviteAction r5 = (com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.model.SharePanelInviteAction) r5
            if (r5 != 0) goto L97
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L97:
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoContactSelectHelper$selectClick$2 r4 = new com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoContactSelectHelper$selectClick$2
            r11 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            r3.L$0 = r11
            r3.L$1 = r11
            r3.L$2 = r11
            r3.L$3 = r11
            r3.L$4 = r11
            r3.label = r1
            java.lang.Object r5 = kotlinx.coroutines.BuildersKt.withContext(r0, r4, r3)
            if (r5 != r2) goto L31
            return r2
        Lb4:
            com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoContactSelectHelper$selectClick$1 r3 = new com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoContactSelectHelper$selectClick$1
            r3.<init>(r11, r4)
            goto L1e
        Lbb:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.mangguo.MangoContactSelectHelper.LJI(X.0MbU, com.ss.android.ugc.aweme.im.service.model.PanelEvent, com.google.android.material.bottomsheet.BottomSheetDialog, X.0xqW, X.0xsL, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
