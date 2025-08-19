package kotlin.jvm.internal;

import X.AbstractC1838200xpH;
import X.C1070370dqq;
import X.C1084600eDn;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1822560xQ3;
import X.C1822740xQL;
import X.C1823000xQl;
import X.C1828710xZy;
import X.C1832160xfX;
import X.C1832960xgp;
import X.C1835810xlQ;
import X.C1839010xqa;
import X.C1842410xw4;
import X.C1847250y3s;
import X.C1848800y6N;
import X.C2018907om;
import X.C320180Ca5;
import X.C397450FbQ;
import X.RunnableC1822850xQW;
import Y.ACallableS65S0300000_36;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import com.bytedance.android.xr.interaction.XROpService;
import com.bytedance.android.xr.interaction.model.OpSendState;
import com.bytedance.android.xr.interaction.model.OperationRequest;
import com.bytedance.android.xr.interaction.utils.FrequencyController;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.vibrator.VibratorAdComponent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupSettingMultiSelect;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.IMIncentiveChatInvitePanelServiceImpl;
import com.ss.android.ugc.aweme.im.picker.ActionChain;
import com.ss.android.ugc.aweme.im.picker.ChainAction;
import com.ss.android.ugc.aweme.im.sdk.searchshare.CreateGroupAndShareSelectFragment;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.GroupCreateFrom;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.RelationPanelData;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import org.json.JSONException;

/* loaded from: classes31.dex */
public class ALambdaS612S0200000_36 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS612S0200000_36(ActionChain actionChain, ChainAction chainAction, int i) {
        super(2);
        this.$t = i;
        this.l0 = actionChain;
        this.l1 = chainAction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS612S0200000_36(Function3 function3, Function3<? super Boolean, ? super String, ? super String, Unit> function32, Context context) {
        super(2);
        this.$t = context;
        this.l0 = function3;
        this.l1 = function32;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS612S0200000_36(OperationRequest operationRequest, OperationRequest operationRequest2, Function2<? super Boolean, ? super OperationRequest, Unit> function2) {
        super(2);
        this.$t = function2;
        this.l1 = operationRequest;
        this.l0 = operationRequest2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS612S0200000_36(C1839010xqa c1839010xqa, BottomSheetDialog bottomSheetDialog, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1839010xqa;
        this.l0 = bottomSheetDialog;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS612S0200000_36 aLambdaS612S0200000_36, Object obj, Object obj2) {
        DialogInterface dialogInterface = (DialogInterface) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        C1832160xfX c1832160xfX = (C1832160xfX) aLambdaS612S0200000_36.l1;
        Conversation conversation = (Conversation) aLambdaS612S0200000_36.l0;
        c1832160xfX.getClass();
        C1832160xfX.LIZ(conversation, "click_confirm");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS612S0200000_36(CreateGroupAndShareSelectFragment createGroupAndShareSelectFragment, SharePackage sharePackage, int i) {
        super(2);
        this.$t = i;
        this.l1 = createGroupAndShareSelectFragment;
        this.l0 = sharePackage;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS612S0200000_36 aLambdaS612S0200000_36, Object obj, Object obj2) {
        AbstractC1838200xpH status = (AbstractC1838200xpH) obj;
        Intrinsics.checkNotNullParameter(status, "status");
        ((Function1) aLambdaS612S0200000_36.l1).invoke(status);
        if (status instanceof C1070370dqq) {
            DuxToast.showText((Context) aLambdaS612S0200000_36.l0, "创建群聊成功");
        } else {
            DuxToast.showText((Context) aLambdaS612S0200000_36.l0, "创建群聊失败");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS612S0200000_36 aLambdaS612S0200000_36, Object obj, Object obj2) {
        Map<String, String> paramsForNext = (Map) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(paramsForNext, "paramsForNext");
        if (zBooleanValue) {
            ActionChain actionChain = (ActionChain) aLambdaS612S0200000_36.l0;
            ChainAction chainAction = (ChainAction) aLambdaS612S0200000_36.l1;
            actionChain.LIZLLL(chainAction.LIZIZ, chainAction);
        } else {
            ((ActionChain) aLambdaS612S0200000_36.l0).LIZJ(((ChainAction) aLambdaS612S0200000_36.l1).LIZIZ + 1, paramsForNext);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS612S0200000_36(C1832160xfX c1832160xfX, Conversation conversation, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1832160xfX;
        this.l0 = conversation;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS612S0200000_36 aLambdaS612S0200000_36, Object obj, Object obj2) {
        AbstractC1838200xpH callbackStatus = (AbstractC1838200xpH) obj;
        BottomSheetDialog bottomSheetDialog = (BottomSheetDialog) obj2;
        Intrinsics.checkNotNullParameter(callbackStatus, "callbackStatus");
        if (callbackStatus instanceof C1070370dqq) {
            String string = ((C1839010xqa) aLambdaS612S0200000_36.l1).LJIILLIIL;
            if (string == null) {
                Context context = ((BottomSheetDialog) aLambdaS612S0200000_36.l0).getContext();
                if (context != null) {
                    string = context.getString(R.string.__res_0x7f113dbf);
                } else {
                    string = null;
                }
            }
            DuxToast.showText(((BottomSheetDialog) aLambdaS612S0200000_36.l0).getContext(), string);
        }
        C1839010xqa c1839010xqa = (C1839010xqa) aLambdaS612S0200000_36.l1;
        int i = c1839010xqa.LIZ;
        if (i != 1 && i != 5) {
            if (i == 3) {
                callbackStatus.LIZIZ = GroupCreateFrom.QQ;
            }
        } else {
            callbackStatus.LIZIZ = GroupCreateFrom.WE_CHAT;
        }
        Function2<? super AbstractC1838200xpH, ? super BottomSheetDialog, Unit> function2 = c1839010xqa.LJII;
        if (function2 != null) {
            function2.invoke(callbackStatus, bottomSheetDialog);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS612S0200000_36 aLambdaS612S0200000_36, Object obj, Object obj2) {
        String str;
        ((Boolean) obj).booleanValue();
        ShareParams shareParams = (ShareParams) aLambdaS612S0200000_36.l1;
        SharePackage sharePackage = shareParams.c;
        if (sharePackage != null) {
            ImTask.callInBackground("ContactSelectHelper_onPanelEvent", new ACallableS65S0300000_36(shareParams, sharePackage, (IMContact) aLambdaS612S0200000_36.l0, 3));
            String str2 = shareParams.e;
            if (str2 == null) {
                str2 = "";
            }
            List<IMContact> list = shareParams.b;
            Intrinsics.checkNotNull(list);
            C1848800y6N.LJLJLLL(sharePackage, str2, list, shareParams.g);
            List<IMContact> list2 = shareParams.b;
            Map<String, String> map = shareParams.g;
            if (map == null || (str = map.get("share_way")) == null) {
                str = "";
            }
            C1084600eDn.LIZIZ(sharePackage, list2, str, false, shareParams.g, 4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS612S0200000_36 aLambdaS612S0200000_36, Object obj, Object obj2) {
        String str;
        ((Boolean) obj).booleanValue();
        ShareParams shareParams = (ShareParams) aLambdaS612S0200000_36.l1;
        SharePackage sharePackage = shareParams.c;
        if (sharePackage != null) {
            ImTask.callInBackground("ContactSelectHelper_onPanelEvent", new ACallableS65S0300000_36(shareParams, sharePackage, (IMContact) aLambdaS612S0200000_36.l0, 4));
            String str2 = shareParams.e;
            if (str2 == null) {
                str2 = "";
            }
            List<IMContact> list = shareParams.b;
            Intrinsics.checkNotNull(list);
            C1848800y6N.LJLJLLL(sharePackage, str2, list, shareParams.g);
            List<IMContact> list2 = shareParams.b;
            Map<String, String> map = shareParams.g;
            if (map == null || (str = map.get("share_way")) == null) {
                str = "";
            }
            C1084600eDn.LIZIZ(sharePackage, list2, str, false, shareParams.g, 4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS612S0200000_36 aLambdaS612S0200000_36, Object obj, Object obj2) {
        String string;
        Bundle extras;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Aweme aweme = (Aweme) obj2;
        SharePackage sharePackage = ((CreateGroupAndShareSelectFragment) aLambdaS612S0200000_36.l1).x;
        if (sharePackage == null || (extras = sharePackage.getExtras()) == null || (string = extras.getString("enter_from")) == null) {
            string = "";
        }
        PlatformAbility.LIZIZ.getFamiliarFeed().LJIIIIZZ(aweme, string);
        if (zBooleanValue) {
            C1842410xw4 c1842410xw4 = ((CreateGroupAndShareSelectFragment) aLambdaS612S0200000_36.l1).L;
            if (c1842410xw4 != null) {
                RelationPanelData relationPanelData = new RelationPanelData();
                relationPanelData.setShareStatus(1);
                c1842410xw4.run(relationPanelData);
            }
            if (!((SharePackage) aLambdaS612S0200000_36.l0).getExtras().getBoolean("hideToast", false)) {
                C1745020vOz.LJ(C1740710vI2.LIZJ(), C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113dd8));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS612S0200000_36(Function1 function1, Function1<? super AbstractC1838200xpH, Unit> function12, Context context) {
        super(2);
        this.$t = context;
        this.l1 = function1;
        this.l0 = function12;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS612S0200000_36 aLambdaS612S0200000_36, Object obj, Object obj2) throws JSONException, InterruptedException {
        boolean z;
        Integer num;
        OpSendState opSendState;
        FrequencyController.SendState actionType = (FrequencyController.SendState) obj;
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        int i = C1823000xQl.LIZ[actionType.ordinal()];
        Integer num2 = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4 && i != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (actionType == FrequencyController.SendState.STATE_SUCCESS) {
                        z = true;
                        num = null;
                    } else {
                        z = false;
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                        num = (Integer) obj2;
                    }
                    Function2 function2 = (Function2) aLambdaS612S0200000_36.l0;
                    if (function2 != null) {
                        function2.invoke(Boolean.valueOf(z), (OperationRequest) aLambdaS612S0200000_36.l1);
                    }
                    FrequencyController frequencyController = XROpService.LIZIZ;
                    long sequenceId = ((OperationRequest) aLambdaS612S0200000_36.l1).getSequenceId();
                    frequencyController.getClass();
                    XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("invokeLatestRequest lastRequestSequenceId: ");
                    sb.append(sequenceId);
                    C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_frequency] FrequencyController", StringBuilderCache.release(sb), 1);
                    RunnableC1822850xQW runnableC1822850xQW = frequencyController.LIZLLL;
                    if (runnableC1822850xQW != null) {
                        runnableC1822850xQW.run();
                    }
                    OperationRequest operationRequest = (OperationRequest) aLambdaS612S0200000_36.l1;
                    if (z) {
                        opSendState = OpSendState.SENT;
                    } else {
                        opSendState = OpSendState.FAIL;
                        num2 = num;
                    }
                    C1822740xQL.LIZIZ(operationRequest, opSendState, num2, 8);
                } else {
                    C1822740xQL.LIZIZ((OperationRequest) aLambdaS612S0200000_36.l1, OpSendState.CANCEL, null, 12);
                }
            } else {
                C1822740xQL.LIZIZ((OperationRequest) aLambdaS612S0200000_36.l1, OpSendState.SENDING, null, 12);
            }
        } else {
            C1822740xQL.LIZIZ((OperationRequest) aLambdaS612S0200000_36.l1, OpSendState.PREPARE, null, 12);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS612S0200000_36 aLambdaS612S0200000_36, Object obj, Object obj2) {
        String aid;
        C320180Ca5 c320180Ca5 = (C320180Ca5) obj;
        String str = (String) obj2;
        if (c320180Ca5 != null) {
            Aweme aweme = (Aweme) aLambdaS612S0200000_36.l0;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str, aid)) {
                C1828710xZy c1828710xZyLJJLIIIJL = ((VibratorAdComponent) aLambdaS612S0200000_36.l1).LJJLIIIJL();
                List<Long> timings = c320180Ca5.LIZIZ();
                if (timings == null) {
                    timings = CollectionsKt__CollectionsKt.emptyList();
                }
                List<Integer> amplitudes = c320180Ca5.LIZ();
                if (amplitudes == null) {
                    amplitudes = CollectionsKt__CollectionsKt.emptyList();
                }
                c1828710xZyLJJLIIIJL.getClass();
                Intrinsics.checkNotNullParameter(timings, "timings");
                Intrinsics.checkNotNullParameter(amplitudes, "amplitudes");
                if (Build.VERSION.SDK_INT >= 26) {
                    List<Long> list = c1828710xZyLJJLIIIJL.LIZLLL;
                    Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Long>");
                    TypeIntrinsics.asMutableList(list).clear();
                    List<Integer> list2 = c1828710xZyLJJLIIIJL.LJ;
                    Intrinsics.checkNotNull(list2, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Int>");
                    TypeIntrinsics.asMutableList(list2).clear();
                    if (C2018907om.LIZ(timings, amplitudes)) {
                        ((ArrayList) c1828710xZyLJJLIIIJL.LIZLLL).addAll(timings);
                        ((ArrayList) c1828710xZyLJJLIIIJL.LJ).addAll(amplitudes);
                    }
                    c1828710xZyLJJLIIIJL.LJFF = CollectionsKt___CollectionsKt.toLongArray(c1828710xZyLJJLIIIJL.LIZLLL);
                    c1828710xZyLJJLIIIJL.LJI = CollectionsKt___CollectionsKt.toIntArray(c1828710xZyLJJLIIIJL.LJ);
                    if (c1828710xZyLJJLIIIJL.LJII) {
                        c1828710xZyLJJLIIIJL.LIZ();
                    }
                    c1828710xZyLJJLIIIJL.LIZIZ();
                }
                VibratorAdComponent vibratorAdComponent = (VibratorAdComponent) aLambdaS612S0200000_36.l1;
                if (vibratorAdComponent.B > 0) {
                    VibratorAdComponent.LJJLIIIJLLLLLLLZ(vibratorAdComponent);
                    VibratorAdComponent vibratorAdComponent2 = (VibratorAdComponent) aLambdaS612S0200000_36.l1;
                    if (vibratorAdComponent2.B != 2) {
                        vibratorAdComponent2.LJJLIIJ(VibratorAdComponent.LJJLIIIJJIZ(), false);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS612S0200000_36 aLambdaS612S0200000_36, Object obj, Object obj2) {
        String strLJ;
        String strLJ2;
        List<C397450FbQ> listLJIIIIZZ;
        String strLIZJ;
        String strLIZJ2;
        C1832960xgp c1832960xgp = (C1832960xgp) obj;
        String str = (String) obj2;
        String strLJ3 = ((C1832960xgp) aLambdaS612S0200000_36.l0).LJ();
        if (c1832960xgp != null) {
            strLJ = c1832960xgp.LJ();
        } else {
            strLJ = null;
        }
        if (!Intrinsics.areEqual(strLJ3, strLJ) || !Intrinsics.areEqual(((GroupSettingMultiSelect) aLambdaS612S0200000_36.l1).i, str)) {
            C1832960xgp c1832960xgp2 = (C1832960xgp) aLambdaS612S0200000_36.l0;
            if (c1832960xgp != null) {
                strLJ2 = c1832960xgp.LJ();
            } else {
                strLJ2 = null;
            }
            c1832960xgp2.LJIILJJIL(strLJ2);
            if (c1832960xgp != null && (listLJIIIIZZ = c1832960xgp.LJIIIIZZ()) != null) {
                GroupSettingMultiSelect groupSettingMultiSelect = (GroupSettingMultiSelect) aLambdaS612S0200000_36.l1;
                for (C397450FbQ c397450FbQ : listLJIIIIZZ) {
                    if (c397450FbQ != null) {
                        strLIZJ = c397450FbQ.LIZJ();
                    } else {
                        strLIZJ = null;
                    }
                    if (Intrinsics.areEqual(strLIZJ, str)) {
                        if (c397450FbQ != null) {
                            strLIZJ2 = c397450FbQ.LIZJ();
                        } else {
                            strLIZJ2 = null;
                        }
                        groupSettingMultiSelect.i = strLIZJ2;
                        groupSettingMultiSelect.H1(c1832960xgp, c397450FbQ);
                    }
                }
            }
            Map<String, String> map = ((GroupSettingMultiSelect) aLambdaS612S0200000_36.l1).j;
            if (map != null) {
                map.put(((C1832960xgp) aLambdaS612S0200000_36.l0).LJ(), str);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS612S0200000_36(ShareParams shareParams, IMContact iMContact, int i) {
        super(2);
        this.$t = i;
        this.l1 = shareParams;
        this.l0 = iMContact;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS612S0200000_36 aLambdaS612S0200000_36, Object obj, Object obj2) {
        CheckMsgInfo checkMsgInfoLIZ;
        boolean z;
        String string;
        String conversationId;
        String statusMsg;
        Integer statusCode;
        CheckMsgInfo checkMsgInfoLIZ2;
        String string2;
        String conversationId2;
        String string3;
        String conversationId3;
        IMConversation iMConversation = (IMConversation) obj;
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj2;
        String statusMsg2 = null;
        if (c1835810xlQ != null) {
            checkMsgInfoLIZ = c1835810xlQ.LIZ();
        } else {
            checkMsgInfoLIZ = null;
        }
        if (c1835810xlQ != null && c1835810xlQ.LIZIZ == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && c1835810xlQ.LIZ == 0 && c1835810xlQ.LIZLLL == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create group success, conv_id=");
            if (iMConversation != null) {
                string2 = Long.valueOf(iMConversation.getConversationShortId()).toString();
            } else {
                string2 = null;
            }
            sb.append(string2);
            IMLog.i("IncentiveChatService", StringBuilderCache.release(sb));
            Function3 function3 = (Function3) aLambdaS612S0200000_36.l0;
            if (function3 != null) {
                Boolean bool = Boolean.TRUE;
                if (iMConversation != null) {
                    string3 = Long.valueOf(iMConversation.getConversationShortId()).toString();
                    conversationId3 = iMConversation.getConversationId();
                    if (conversationId3 == null) {
                    }
                    function3.invoke(bool, string3, conversationId3);
                } else {
                    string3 = null;
                }
                conversationId3 = null;
                function3.invoke(bool, string3, conversationId3);
            }
            IMIncentiveChatInvitePanelServiceImpl iMIncentiveChatInvitePanelServiceImpl = IMIncentiveChatInvitePanelServiceImpl.LIZ;
            if (iMConversation != null) {
                conversationId2 = iMConversation.getConversationId();
            } else {
                conversationId2 = null;
            }
            String str = IMIncentiveChatInvitePanelServiceImpl.LJ;
            String str2 = IMIncentiveChatInvitePanelServiceImpl.LJFF;
            if (iMConversation != null) {
                statusMsg2 = iMConversation.getConversationName();
            }
            iMIncentiveChatInvitePanelServiceImpl.getClass();
            IMIncentiveChatInvitePanelServiceImpl.LJJIJIL(conversationId2, "success", str, str2, statusMsg2);
            C1847250y3s.LJ(0, null, "token", "group", "create_chat", "");
        } else {
            Function3 function32 = (Function3) aLambdaS612S0200000_36.l0;
            if (function32 != null) {
                function32.invoke(Boolean.FALSE, "0", "0");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("create group fail, ");
            if (c1835810xlQ != null) {
                string = c1835810xlQ.toString();
            } else {
                string = null;
            }
            sb2.append(string);
            IMLog.i("IncentiveChatService", StringBuilderCache.release(sb2));
            IMIncentiveChatInvitePanelServiceImpl iMIncentiveChatInvitePanelServiceImpl2 = IMIncentiveChatInvitePanelServiceImpl.LIZ;
            if (iMConversation != null) {
                conversationId = iMConversation.getConversationId();
            } else {
                conversationId = null;
            }
            String str3 = IMIncentiveChatInvitePanelServiceImpl.LJ;
            String str4 = IMIncentiveChatInvitePanelServiceImpl.LJFF;
            iMIncentiveChatInvitePanelServiceImpl2.getClass();
            IMIncentiveChatInvitePanelServiceImpl.LJJIJIL(conversationId, "fail", str3, str4, null);
            Context context = (Context) aLambdaS612S0200000_36.l1;
            if (c1835810xlQ == null || (checkMsgInfoLIZ2 = c1835810xlQ.LIZ()) == null || (statusMsg = checkMsgInfoLIZ2.getStatusMsg()) == null) {
                statusMsg = "创建失败，请稍后再试";
            }
            IMIncentiveChatInvitePanelServiceImpl.LJJIL(context, statusMsg);
            if (checkMsgInfoLIZ != null) {
                statusCode = checkMsgInfoLIZ.getStatusCode();
                statusMsg2 = checkMsgInfoLIZ.getStatusMsg();
            } else {
                statusCode = null;
            }
            C1847250y3s.LJ(statusCode, null, "token", "group", "create_chat", statusMsg2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS612S0200000_36(C1832960xgp c1832960xgp, GroupSettingMultiSelect groupSettingMultiSelect, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1832960xgp;
        this.l1 = groupSettingMultiSelect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS612S0200000_36(Aweme aweme, VibratorAdComponent vibratorAdComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = vibratorAdComponent;
    }
}
