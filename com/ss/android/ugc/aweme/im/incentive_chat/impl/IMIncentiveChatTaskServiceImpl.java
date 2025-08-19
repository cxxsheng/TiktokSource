package com.ss.android.ugc.aweme.im.incentive_chat.impl;

import X.C1723450uqC;
import X.C1748520vUd;
import X.C1841960xvL;
import X.C1844350xzC;
import X.C1847510y4I;
import X.C1849330y7E;
import X.C1855070yGU;
import X.C1855640yHP;
import X.C536801wJ;
import X.InterfaceC1120380f9V;
import X.InterfaceC1844340xzB;
import X.InterfaceC1844700xzl;
import Y.AConsumerS123S0100000_36;
import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatDialog;
import androidx.lifecycle.LiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.incentive_chat.api.model.InviteType;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IncentiveChatTaskSetting;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.network.IncentiveChatRequest;
import com.ss.android.ugc.aweme.im.sdk.abtest.HuolongguoEmojiTaskRefreshSetting;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar.incentivechat.IncentiveMessageTabTopUI;
import com.ss.android.ugc.aweme.im.sdk.service.ImF2fServiceImpl;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.PitayaTaskInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.share.command.Schema;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS11S1000100_36;
import kotlin.jvm.internal.ALambdaS24S0300100_36;
import kotlin.jvm.internal.ALambdaS27S1100100_36;
import kotlin.jvm.internal.ALambdaS40S0100100_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IMIncentiveChatTaskServiceImpl implements InterfaceC1844700xzl {
    public static final IMIncentiveChatTaskServiceImpl LIZ = new IMIncentiveChatTaskServiceImpl();

    @Override // X.InterfaceC1844700xzl
    public final String LIZLLL() {
        String strLIZJ = ((C1849330y7E) IncentiveChatTaskSetting.LIZIZ.getValue()).LIZJ();
        if (strLIZJ == null) {
            return PlatformAbility.LIZIZ.getApplication().getApplicationContext().getText(R.string.__res_0x7f111abb).toString();
        }
        return strLIZJ;
    }

    @Override // X.InterfaceC1844700xzl
    public final String LJIIIIZZ() {
        String strLIZIZ = ((C1849330y7E) IncentiveChatTaskSetting.LIZIZ.getValue()).LIZIZ();
        if (strLIZIZ == null) {
            return PlatformAbility.LIZIZ.getApplication().getApplicationContext().getText(R.string.__res_0x7f111b20).toString();
        }
        return strLIZIZ;
    }

    @Override // X.InterfaceC1844700xzl
    public final void LJIIIZ() {
        IncentiveMessageTabTopUI incentiveMessageTabTopUI;
        LiveData<State> uiState;
        C1847510y4I c1847510y4I;
        IncentiveMessageTabTopUI incentiveMessageTabTopUI2;
        IncentiveMessageTabTopUI.Companion.getClass();
        IMModuleTag iMModuleTag = IMModuleTag.INCENTIVE_CHAT;
        IMLog2.LJIIJ(iMModuleTag, "强制展示红包动画", null);
        WeakReference<IncentiveMessageTabTopUI> weakReference = IncentiveMessageTabTopUI.lastUIRef;
        if (weakReference != null && weakReference.get() != null) {
            WeakReference<IncentiveMessageTabTopUI> weakReference2 = IncentiveMessageTabTopUI.lastUIRef;
            if (weakReference2 != null && (incentiveMessageTabTopUI = weakReference2.get()) != null && (uiState = incentiveMessageTabTopUI.getUiState()) != 0 && (c1847510y4I = (C1847510y4I) uiState.getValue()) != null && c1847510y4I.a) {
                WeakReference<IncentiveMessageTabTopUI> weakReference3 = IncentiveMessageTabTopUI.lastUIRef;
                if (weakReference3 == null || (incentiveMessageTabTopUI2 = weakReference3.get()) == null || incentiveMessageTabTopUI2.tryShowLottieAnim(true) == null) {
                    IMLog2.LJIIJ(iMModuleTag, "没有找到IncentiveMessageTabTopUI", null);
                    return;
                }
                return;
            }
            IMLog2.LJIIJ(iMModuleTag, "背景挂件不展示, 直接返回", null);
            return;
        }
        IMLog2.LJIIJ(iMModuleTag, "未找到ui object, 直接返回", null);
    }

    @Override // X.InterfaceC1844700xzl
    public final void LIZJ(PitayaTaskInfo pitayaTaskInfo) {
        String tokenEnterFrom;
        if (pitayaTaskInfo != null) {
            tokenEnterFrom = pitayaTaskInfo.getTokenEnterFrom();
        } else {
            tokenEnterFrom = null;
        }
        if (Intrinsics.areEqual(tokenEnterFrom, "mango") || pitayaTaskInfo == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("token", pitayaTaskInfo.getTaskToken());
        map.put("unique_id", Long.valueOf(System.currentTimeMillis()));
        PlatformAbility.LIZIZ.getUg().LJIILIIL(map, new InterfaceC1120380f9V() { // from class: X.0xzP
            @Override // X.InterfaceC1120380f9V
            public final void LIZIZ(boolean z, Integer num, String str) {
            }

            @Override // X.InterfaceC1120380f9V
            public final void LIZ(Integer num, final List list, final boolean z) {
                C470940ISb.LIZIZ(new Runnable() { // from class: X.0FWX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        if (((Boolean) HuolongguoEmojiTaskRefreshSetting.LIZ.getValue()).booleanValue()) {
                            Event event = new Event("do_action_success", System.currentTimeMillis(), null);
                            event.setMapParams(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("from", "native_dialog")));
                            EventCenter.enqueueEvent(event);
                        }
                        if (z) {
                            IMLog.i("激励背包任务上报成功");
                            List<String> list2 = list;
                            if (list2 != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) != null) {
                                C1726060uuP.LIZJ(str, "jump_to_incentive_chat", "smart_router");
                                return;
                            }
                            return;
                        }
                        IMLog.i("激励背包任务上报失败");
                    }
                });
            }
        });
    }

    @Override // X.InterfaceC1844700xzl
    public final boolean LJII(IMContact iMContact) {
        Object next;
        Conversation conversationLIZ;
        boolean zLIZ = IncentiveChatTaskSetting.LIZ();
        List<C536801wJ> taskList = C1855070yGU.LIZIZ.LJI().getTaskList();
        if (!zLIZ || taskList == null) {
            return false;
        }
        Iterator<T> it = taskList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                Long lLIZIZ = ((C536801wJ) next).LIZIZ();
                if (lLIZIZ != null && lLIZIZ.longValue() == 600813) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C536801wJ c536801wJ = (C536801wJ) next;
        if (c536801wJ == null || iMContact == null || (conversationLIZ = C1841960xvL.LIZ(iMContact)) == null) {
            return false;
        }
        long conversationShortId = conversationLIZ.getConversationShortId();
        IMModuleTag iMModuleTag = IMModuleTag.INCENTIVE_CHAT_FEED_SHARE_TASK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canCompleteTask, hasQuota = ");
        sb.append(c536801wJ.LJ);
        sb.append(", chatId=");
        sb.append(conversationShortId);
        sb.append(", current feedShareTaskCompletedChatIdList=");
        sb.append(c536801wJ.LIZ());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (!c536801wJ.LJ || c536801wJ.LIZ().contains(Long.valueOf(conversationShortId))) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1844700xzl
    public final void LJ(PitayaTaskInfo pitayaTaskInfo, String str) {
        HashMap<String, String> map = new HashMap<>();
        map.put("im_incentive_chat_pitaya", ProfileManager.VERSION);
        if (str != null) {
            map.put("im_incentive_from", str);
        }
        if (pitayaTaskInfo != null) {
            String taskId = pitayaTaskInfo.getTaskId();
            String str2 = "";
            if (taskId == null) {
                taskId = "";
            }
            map.put("im_incentive_taskid", taskId);
            String taskToken = pitayaTaskInfo.getTaskToken();
            if (taskToken == null) {
                taskToken = "";
            }
            map.put("im_incentive_task_token", taskToken);
            String taskGroupId = pitayaTaskInfo.getTaskGroupId();
            if (taskGroupId != null) {
                str2 = taskGroupId;
            }
            map.put("im_incentive_task_group_id", str2);
        }
        Activity currentActivity = PlatformAbility.LIZIZ.getApplication().getCurrentActivity();
        if (currentActivity != null) {
            ImF2fServiceImpl.LIZJ().LIZIZ(currentActivity, "im_create_group", "inspire_chat", "inspire_chat", null, map);
        }
    }

    @Override // X.InterfaceC1844700xzl
    public final void LIZIZ(Context context, Schema schema, Function2<? super Boolean, ? super AppCompatDialog, Unit> dialogCallBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(dialogCallBack, "dialogCallBack");
        C1855070yGU.LIZIZ.LJFF().LJJIIZ(context, schema, dialogCallBack);
    }

    @Override // X.InterfaceC1844700xzl
    public final void LJI(String str, String str2, PitayaTaskInfo pitayaTaskInfo) {
        String string;
        Observable observableObserveOn;
        Observable observableSubscribeOn;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII == null || (string = Long.valueOf(conversationLJII.getConversationShortId()).toString()) == null) {
            string = str;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC1844340xzB interfaceC1844340xzBLJFF = C1855070yGU.LIZIZ.LJFF();
        if (str2 == null) {
            str2 = "";
        }
        Observable observableLJJ = interfaceC1844340xzBLJFF.LJJ(InviteType.ON_SITE_INVITED.getValue(), string, str, str2);
        if (observableLJJ != null && (observableObserveOn = observableLJJ.observeOn(AndroidSchedulers.mainThread())) != null && (observableSubscribeOn = observableObserveOn.subscribeOn(Schedulers.io())) != null) {
            observableSubscribeOn.subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS27S1100100_36(string, pitayaTaskInfo, jCurrentTimeMillis, 0), 23), new AConsumerS123S0100000_36((Function1) new ALambdaS11S1000100_36(string, jCurrentTimeMillis, 2), 23));
        }
    }

    @Override // X.InterfaceC1844700xzl
    public final void LJFF(IMContact iMContact, String str, String str2, Function2 function2) {
        Object next;
        int i;
        Observable observableObserveOn;
        Observable observableSubscribeOn;
        List<C536801wJ> taskList = C1855070yGU.LIZIZ.LJI().getTaskList();
        if (taskList != null) {
            Iterator<T> it = taskList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    Long lLIZIZ = ((C536801wJ) next).LIZIZ();
                    if (lLIZIZ != null && lLIZIZ.longValue() == 600813) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C536801wJ c536801wJ = (C536801wJ) next;
            if (c536801wJ != null && c536801wJ.LJ) {
                if (str != null && iMContact != null) {
                    C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
                    InterfaceC1844700xzl interfaceC1844700xzlLJ = c1855070yGU.LJ();
                    String strLIZLLL = C1748520vUd.LIZLLL(iMContact);
                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(strLIZLLL);
                    if (strLIZLLL != null && conversationLJII != null) {
                        ChatRelation chatRelationLJJIJIL = c1855070yGU.LJI().LJJIJIL(strLIZLLL);
                        if (conversationLJII.isSingleChat()) {
                            i = 1;
                        } else {
                            i = 2;
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (chatRelationLJJIJIL != null && C1855640yHP.LIZLLL(chatRelationLJJIJIL)) {
                            if (interfaceC1844700xzlLJ != null) {
                                Observable observableLIZ = interfaceC1844700xzlLJ.LIZ(Integer.valueOf(i), c536801wJ.LIZJ(), conversationLJII.getConversationId(), c536801wJ.LIZIZ(), String.valueOf(conversationLJII.getConversationShortId()), chatRelationLJJIJIL.getRelationId(), str2);
                                if (observableLIZ != null && (observableObserveOn = observableLIZ.observeOn(AndroidSchedulers.mainThread())) != null && (observableSubscribeOn = observableObserveOn.subscribeOn(Schedulers.io())) != null) {
                                    observableSubscribeOn.subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS24S0300100_36(function2, (Function2<? super Boolean, ? super String, Unit>) jCurrentTimeMillis, (long) conversationLJII, (Conversation) c536801wJ, (C536801wJ) 0), 23), new AConsumerS123S0100000_36((Function1) new ALambdaS40S0100100_12(function2, (Function2<? super Boolean, ? super String, Unit>) jCurrentTimeMillis, 10), 23));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (function2 != null) {
                            function2.invoke(Boolean.FALSE, null);
                        }
                        IMLog.i("feed_share_task error, relation is Not isEstablished");
                        return;
                    }
                    if (function2 == null) {
                        return;
                    }
                    function2.invoke(Boolean.FALSE, null);
                    return;
                }
                if (function2 != null) {
                    function2.invoke(Boolean.FALSE, null);
                    return;
                }
                return;
            }
        }
        if (function2 != null) {
            function2.invoke(Boolean.FALSE, null);
        }
    }

    @Override // X.InterfaceC1844700xzl
    public final Observable LIZ(Integer num, String str, String str2, Long l, String str3, String str4, String str5) {
        IncentiveChatRequest incentiveChatRequest = C1844350xzC.LIZ;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("task_id", l);
        jsonObject.addProperty("token", str);
        jsonObject.addProperty(Scene.SCENE_SERVICE, num);
        jsonObject.addProperty("conversation_id", str2);
        jsonObject.addProperty("conversation_short_id", str3);
        jsonObject.addProperty("relation_id", str4);
        jsonObject.addProperty("enter_from", str5);
        return C1844350xzC.LIZ.completeNormalTask(jsonObject);
    }
}
