package com.ss.android.ugc.aweme.im.business.chat.feature.safetywarning.danger;

import X.C0FQE;
import X.C0MPA;
import X.C1720830uly;
import X.C1720840ulz;
import X.C1849320y7D;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C20437114rG;
import X.C576640Mcl;
import X.C785130UkG;
import X.InterfaceC557060LmH;
import Y.ACallableS19S1100000_34;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.PriorityLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS62S1300000_34;
import kotlin.jvm.internal.ALambdaS971S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes29.dex */
public class StrongDangerTopBarLogic extends PriorityLogic<C1720840ulz> {
    public static final C1720830uly Companion = new Object() { // from class: X.0uly
    };
    public static final String KEVA_KEY = "STRONG_TIPS_SHOW_INFO";
    public static final String PRE_KEY = "STRONG_";
    public final String conversationId;
    public final SessionInfo currentSessionInfo;
    public SystemContent newContent;
    public String uid;
    public String uniqueId;

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        requestToHide();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        IMLog.i("StrongDangerTopBarLogic", "onResume");
        requestStrongTipsBar(this.uid);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performHide() {
        IMLog.i("StrongDangerTopBarLogic", "performHide");
        setState(AFLambdaS392S0000000_34.get$arr$(105));
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicPriorityLogic, X.InterfaceC1723540uqL
    public void performShow() {
        IMLog.i("StrongDangerTopBarLogic", "performShow");
        setState(AFLambdaS392S0000000_34.get$arr$(106));
    }

    public final void closeTips() {
        requestToHide();
        String str = this.uniqueId;
        if (str == null) {
            str = "";
        }
        storeCloseBtnShow(str);
        String str2 = this.uid;
        SystemContent systemContent = this.newContent;
        String conversationId = this.currentSessionInfo.getConversationId();
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("warning_type", C1854550yFe.LLIL(systemContent));
        c1849320y7D.LJJIFFI("from_user_id", str2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C0FQE.LIZ());
        sb.append("");
        c1849320y7D.LJJIFFI("to_user_id", StringBuilderCache.release(sb));
        C1866710yZG.LJFF("im_warning_close", c1849320y7D.builder());
    }

    private final void storeCloseBtnShow(String str) {
        Keva repo = Keva.getRepo(KEVA_KEY);
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        repo.storeBoolean(str, true);
    }

    public final void requestStrongTipsBar(final String str) {
        IMLog.i("StrongDangerTopBarLogic", "requestStrongTipsBar");
        Task.call(new ACallableS19S1100000_34(this, str, 5)).continueWith(new Continuation() { // from class: X.0ulx
            /* JADX WARN: Multi-variable type inference failed */
            @Override // bolts.Continuation
            public final Object then(Task task) throws NumberFormatException {
                SystemContent systemContent;
                long j;
                if (task != null) {
                    systemContent = (SystemContent) task.getResult();
                } else {
                    systemContent = null;
                }
                if (systemContent == null) {
                    IMLog.i("StrongDangerTopBarLogic", "requestStrongTipsBar2");
                    C1720840ulz c1720840ulz = (C1720840ulz) this.a.getState();
                    if (c1720840ulz == null || !c1720840ulz.b) {
                        IMLog.i("StrongDangerTopBarLogic", "requestStrongTipsBar3");
                        this.a.requestToHide();
                    }
                } else {
                    InterfaceC557060LmH.LIZ.getClass();
                    C0MPA.LIZ();
                    Message messageBuild = C20437114rG.LIZIZ.LIZ().build();
                    messageBuild.setMsgType(1007);
                    String str2 = str;
                    if (str2 != null) {
                        j = Long.parseLong(str2);
                    } else {
                        j = 0;
                    }
                    messageBuild.setSender(j);
                    messageBuild.setConversationId(this.a.conversationId);
                    IMLog.i("StrongDangerTopBarLogic", "requestStrongTipsBar assembleState");
                    this.a.assembleState(systemContent, 0, messageBuild);
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StrongDangerTopBarLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        SessionInfo sessionInfo = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.currentSessionInfo = sessionInfo;
        this.conversationId = sessionInfo.getConversationId();
        EventBusWrapper.register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onShowStrongDangerFromResponse(C785130UkG c785130UkG) throws NumberFormatException {
        IMLog.i("StrongDangerTopBarLogic", "onShowStrongDangerFromResponse");
        if (c785130UkG != null && c785130UkG.LIZIZ != null && this.currentSessionInfo.isSameConversation(c785130UkG.LIZIZ.getConversationId())) {
            Message message = c785130UkG.LIZIZ;
            message.getSender();
            if (message.getSender() != 0) {
                IMLog.i("StrongDangerTopBarLogic", "onShowStrongDangerFromResponse2");
                InterfaceC557060LmH.LIZ.getClass();
                C0MPA.LIZ();
                Message messageBuild = C20437114rG.LIZIZ.LIZ().build();
                messageBuild.setMsgType(1007);
                messageBuild.setSender(message.getSender());
                messageBuild.setConversationId(this.conversationId);
                SystemContent extContent = C576640Mcl.LIZ(message).getExtContent();
                Intrinsics.checkNotNullExpressionValue(extContent, "getExtContent(...)");
                assembleState(extContent, c785130UkG.LIZ, messageBuild);
            }
        }
    }

    private final void clearDirtyData(String str, String str2) {
        if (str != null) {
            Keva repo = Keva.getRepo(KEVA_KEY);
            Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
            repo.storeStringArray(getStrongKey(str, str2), new String[0]);
        }
    }

    private final String getSpUniqueId(String str, String str2) {
        Keva repo = Keva.getRepo(KEVA_KEY);
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        String[] stringArray = repo.getStringArray(getStrongKey(str, str2), new String[0]);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        if (stringArray.length == 0) {
            return null;
        }
        return stringArray[0];
    }

    private final String getStrongKey(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(PRE_KEY);
            sb.append(str2);
            sb.append(str);
            sb.append(C0FQE.LIZ());
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    public final SystemContent getSpContent(String str, String str2) {
        Keva repo = Keva.getRepo(KEVA_KEY);
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        String[] stringArray = repo.getStringArray(getStrongKey(str, str2), new String[0]);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        if (stringArray.length != 0) {
            try {
                return (SystemContent) GsonUtil.LJ(SystemContent.class, stringArray[2]);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.safetywarning.dan30.str49", "gspcon2", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.i("StrongDangerTipHelper", "getSpContent parse exception " + e);
                return null;
            }
        }
        return null;
    }

    private final int doubleCheckStrongTipsShowType(String str, String str2, int i) throws NumberFormatException {
        Keva repo = Keva.getRepo(KEVA_KEY);
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        if (Intrinsics.areEqual(str, C0FQE.LIZ())) {
            return 1;
        }
        String[] stringArray = repo.getStringArray(getStrongKey(str, str2), new String[0]);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        if (stringArray.length != 0) {
            if (i != 0) {
                if (i == 2 || i == 3 || i == 4) {
                    long j = Long.parseLong(stringArray[1]);
                    if (i == 2 && repo.getBoolean(stringArray[0], false)) {
                        return 1;
                    }
                    long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - j;
                    long longValue = 21600;
                    try {
                        longValue = SettingsManager.getInstance().getLongValue("display_strong_tips_interval", 21600L);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.imd12", "gimdis10plstr20tipint6", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                    if (jCurrentTimeMillis < longValue) {
                        return 1;
                    }
                    return i;
                }
            } else if (repo.getBoolean(stringArray[0], false)) {
                return 1;
            }
        }
        return i;
    }

    public final void assembleState(SystemContent systemContent, int i, Message message) throws NumberFormatException {
        String secSender;
        Long lValueOf;
        String conversationId;
        String conversationId2;
        Long lValueOf2;
        Long lValueOf3;
        Long lValueOf4;
        String conversationId3;
        Long lValueOf5;
        String conversationId4;
        Long lValueOf6;
        String conversationId5 = null;
        if (this.uid == null) {
            if (message != null) {
                lValueOf6 = Long.valueOf(message.getSender());
            } else {
                lValueOf6 = null;
            }
            this.uid = String.valueOf(lValueOf6);
        }
        if (message != null) {
            secSender = message.getSecSender();
            lValueOf = Long.valueOf(message.getSender());
        } else {
            secSender = null;
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        if (message != null) {
            conversationId = message.getConversationId();
        } else {
            conversationId = null;
        }
        int iDoubleCheckStrongTipsShowType = doubleCheckStrongTipsShowType(strValueOf, String.valueOf(conversationId), i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("assembleState type = ");
        sb.append(iDoubleCheckStrongTipsShowType);
        IMLog.i("StrongDangerTopBarLogic", StringBuilderCache.release(sb));
        boolean z = true;
        if (iDoubleCheckStrongTipsShowType == 1) {
            IMLog.i("StrongDangerTopBarLogic", "assembleState hide");
            if (checkPriorityState() == -1) {
                requestToHide();
                return;
            }
            return;
        }
        this.newContent = systemContent;
        this.uniqueId = UUID.randomUUID().toString();
        if (i == 0) {
            if (message != null) {
                lValueOf4 = Long.valueOf(message.getSender());
            } else {
                lValueOf4 = null;
            }
            String strValueOf2 = String.valueOf(lValueOf4);
            if (message != null) {
                conversationId3 = message.getConversationId();
            } else {
                conversationId3 = null;
            }
            this.newContent = getSpContent(strValueOf2, String.valueOf(conversationId3));
            if (message != null) {
                lValueOf5 = Long.valueOf(message.getSender());
            } else {
                lValueOf5 = null;
            }
            String strValueOf3 = String.valueOf(lValueOf5);
            if (message != null) {
                conversationId4 = message.getConversationId();
            } else {
                conversationId4 = null;
            }
            this.uniqueId = getSpUniqueId(strValueOf3, String.valueOf(conversationId4));
        }
        if (iDoubleCheckStrongTipsShowType == 0 && (this.newContent == null || TextUtils.isEmpty(this.uniqueId))) {
            IMLog.i("StrongDangerTopBarLogic", "assembleState dirty");
            if (message != null) {
                lValueOf3 = Long.valueOf(message.getSender());
            } else {
                lValueOf3 = null;
            }
            String strValueOf4 = String.valueOf(lValueOf3);
            if (message != null) {
                conversationId5 = message.getConversationId();
            }
            clearDirtyData(strValueOf4, String.valueOf(conversationId5));
            requestToHide();
            return;
        }
        String str = this.uid;
        SystemContent systemContent2 = this.newContent;
        String str2 = "";
        if (message == null || (conversationId2 = message.getConversationId()) == null) {
            conversationId2 = "";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", conversationId2);
        c1849320y7D.LJJIFFI("warning_type", C1854550yFe.LLIL(systemContent2));
        c1849320y7D.LJJIFFI("from_user_id", str);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C0FQE.LIZ());
        sb2.append("");
        c1849320y7D.LJJIFFI("to_user_id", StringBuilderCache.release(sb2));
        c1849320y7D.LJJIFFI("hit_words", C1854550yFe.LLIIZ(systemContent2));
        C1866710yZG.LJFF("im_warning_show", c1849320y7D.builder());
        SystemContent systemContent3 = this.newContent;
        setState(new ALambdaS62S1300000_34(systemContent3, message, this, secSender, 5)).LIZ(new ALambdaS971S0100000_34(this, 24));
        String strLJIIJJI = GsonUtil.LJIIJJI(systemContent3);
        if (iDoubleCheckStrongTipsShowType == 0) {
            z = false;
        }
        if (message != null) {
            lValueOf2 = Long.valueOf(message.getSender());
        } else {
            lValueOf2 = null;
        }
        String strValueOf5 = String.valueOf(lValueOf2);
        if (message != null) {
            conversationId5 = message.getConversationId();
        }
        String strValueOf6 = String.valueOf(conversationId5);
        String str3 = this.uniqueId;
        if (str3 != null) {
            str2 = str3;
        }
        storeStrongTipsShow(strValueOf5, strValueOf6, str2, strLJIIJJI, z);
    }

    private final void storeStrongTipsShow(String str, String str2, String str3, String str4, boolean z) {
        Keva repo = Keva.getRepo(KEVA_KEY);
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        if (z) {
            IMLog.i("StrongDangerTopBarLogic", "storeStrongTipsShow");
            repo.storeStringArray(getStrongKey(str, str2), new String[]{str3, String.valueOf(System.currentTimeMillis() / 1000), str4});
        }
    }
}
