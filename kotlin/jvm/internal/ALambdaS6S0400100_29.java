package kotlin.jvm.internal;

import X.C0LKR;
import X.C1376660lor;
import X.C1376800lp5;
import X.C1376850lpA;
import X.C1376910lpG;
import X.C1387700m6f;
import X.C676990QaE;
import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.face2face.bean.GroupTaskInfo;
import com.ss.android.ugc.aweme.face2face.group.model.EnterF2fParams;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.face2face.group.api.F2fEnterGroupResponse;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.PitayaTaskInfo;
import com.ss.android.ugc.aweme.im.service.service.IExternalConversationService;
import com.ss.android.ugc.aweme.memories.data.pastmemory.LocalMemoryHelperImpl;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalData;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalMemoryInfo;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.Result;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes24.dex */
public class ALambdaS6S0400100_29 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS6S0400100_29 aLambdaS6S0400100_29, Object obj) {
        long j;
        LocalMemoryInfo localMemoryInfoLJII;
        LocalData localData = (LocalData) obj;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((Ref.BooleanRef) aLambdaS6S0400100_29.l1).element = true;
        Function1 function1 = (Function1) aLambdaS6S0400100_29.l2;
        String uri = null;
        if (function1 != null) {
            if (localData != null) {
                ((LocalMemoryHelperImpl) aLambdaS6S0400100_29.l3).getClass();
                localMemoryInfoLJII = LocalMemoryHelperImpl.LJII(localData, "2024");
            } else {
                localMemoryInfoLJII = null;
            }
            function1.invoke(new Result.Known(localMemoryInfoLJII));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[LocalMemoryHelperImpl:getLocalMemoryCover] from invoke cover:");
        if (localData != null) {
            uri = localData.getUri();
        }
        sb.append(uri);
        sb.append(" cost:");
        sb.append(jCurrentTimeMillis - aLambdaS6S0400100_29.j4);
        C1387700m6f.LJI(StringBuilderCache.release(sb));
        if (localData != null) {
            j = 1;
        } else {
            j = 0;
        }
        MemoriesPlayerMob.LIZIZ(jCurrentTimeMillis - aLambdaS6S0400100_29.j4, j, "query_cover", ((C676990QaE) aLambdaS6S0400100_29.l0).LJI, AFLambdaS365S0000000_12.get$arr$(507));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.038P] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS6S0400100_29 aLambdaS6S0400100_29, Object obj) {
        int iLJJLIIJ;
        String enterFrom;
        String str;
        String enterFromLog;
        String enterMethodLog;
        PitayaTaskInfo mango2025TaskInfo;
        GroupTaskInfo groupTaskInfo;
        String taskToken;
        String activityId;
        Activity activity;
        String enterFrom2;
        F2fEnterGroupResponse f2fEnterGroupResponse = (F2fEnterGroupResponse) obj;
        C1376800lp5 c1376800lp5 = (C1376800lp5) aLambdaS6S0400100_29.l3;
        if (f2fEnterGroupResponse != null) {
            iLJJLIIJ = f2fEnterGroupResponse.LJJLIIJ();
        } else {
            iLJJLIIJ = -1;
        }
        c1376800lp5.Zk1(iLJJLIIJ, aLambdaS6S0400100_29.j4);
        String enterFrom3 = null;
        ((C1376800lp5) aLambdaS6S0400100_29.l3).al1(f2fEnterGroupResponse, null, aLambdaS6S0400100_29.j4);
        if (f2fEnterGroupResponse.LJJLL()) {
            if (f2fEnterGroupResponse.LJJLIIIJLLLLLLLZ() == 0) {
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("conversation_id", f2fEnterGroupResponse.LJJLJLI());
                Map<String, String> mapBuilder = eventMapBuilder.builder();
                EnterF2fParams enterF2fParams = ((C1376800lp5) aLambdaS6S0400100_29.l3).a;
                if (enterF2fParams != null) {
                    enterFrom2 = enterF2fParams.getEnterFrom();
                } else {
                    enterFrom2 = null;
                }
                String str2 = "douyidou";
                if (!Intrinsics.areEqual(enterFrom2, "douyidou") && Intrinsics.areEqual(enterFrom2, "im_create_group")) {
                    str2 = "message_plus";
                }
                mapBuilder.put("enter_from", str2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("group_create_success", mapBuilder, "com.ss.android.ugc.aweme.im.face2face.group.model.F2fGroupEnterViewModel", "com.ss.android.ugc.aweme.im.face2face.group.model.F2fGroupEnterViewModel$enterGroup$1", "invoke", "(Lcom/ss/android/ugc/aweme/im/face2face/group/api/F2fEnterGroupResponse;)V", "0");
                IMProxy.get().getGroupService().LJJIIZI(f2fEnterGroupResponse.LJJLJLI());
                Function2 function2 = (Function2) aLambdaS6S0400100_29.l2;
                if (function2 != null) {
                    function2.invoke(Boolean.TRUE, f2fEnterGroupResponse.LJJLJLI());
                }
            }
            Function2 function22 = (Function2) aLambdaS6S0400100_29.l0;
            if (function22 != null) {
                function22.invoke(Boolean.TRUE, f2fEnterGroupResponse.LJJLJLI());
            }
        } else {
            C1376850lpA c1376850lpA = ((C1376800lp5) aLambdaS6S0400100_29.l3).c;
            if (c1376850lpA != null) {
                c1376850lpA.LIZIZ("enter_group");
            }
            Intrinsics.checkNotNull(f2fEnterGroupResponse);
            C1376910lpG.LIZJ("enter_group", f2fEnterGroupResponse, f2fEnterGroupResponse);
            float f = C1376660lor.LIZ;
            C1376660lor.LIZIZ(AppContextManager.INSTANCE.getApplicationContext(), f2fEnterGroupResponse.LJJLJ());
            Function2 function23 = (Function2) aLambdaS6S0400100_29.l2;
            if (function23 != null) {
                function23.invoke(Boolean.FALSE, f2fEnterGroupResponse.LJJLJLI());
            }
            Function2 function24 = (Function2) aLambdaS6S0400100_29.l0;
            if (function24 != null) {
                function24.invoke(Boolean.FALSE, f2fEnterGroupResponse.LJJLJLI());
            }
        }
        EnterF2fParams enterF2fParams2 = ((C1376800lp5) aLambdaS6S0400100_29.l3).a;
        if (enterF2fParams2 != null) {
            enterFrom = enterF2fParams2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        if (Intrinsics.areEqual(enterFrom, "im_create_group_callback")) {
            EnterF2fParams enterF2fParams3 = ((C1376800lp5) aLambdaS6S0400100_29.l3).a;
            if (enterF2fParams3 != null) {
                enterF2fParams3.setLeaveMethod("click_group_enter");
            }
            Context context = (Context) aLambdaS6S0400100_29.l1;
            if ((context instanceof Activity) && (activity = (Activity) context) != null && !activity.isFinishing()) {
                activity.finish();
            }
        } else {
            EnterF2fParams enterF2fParams4 = ((C1376800lp5) aLambdaS6S0400100_29.l3).a;
            if ((enterF2fParams4 == null || enterF2fParams4.getCallback() == null) && f2fEnterGroupResponse.LJJLL()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C1376800lp5 c1376800lp52 = (C1376800lp5) aLambdaS6S0400100_29.l3;
                HashMap<String, String> map = new HashMap<>();
                EnterF2fParams enterF2fParams5 = c1376800lp52.a;
                if (enterF2fParams5 != null) {
                    enterF2fParams5.tryAddMob("params_for_activity", map);
                }
                EnterF2fParams enterF2fParams6 = c1376800lp52.a;
                if (enterF2fParams6 != null) {
                    enterF2fParams6.tryAddMob("pitaya_create_group_type", map);
                }
                EnterF2fParams enterF2fParams7 = c1376800lp52.a;
                if (enterF2fParams7 != null) {
                    enterF2fParams7.tryAddMob("chat_game_type", map);
                }
                EnterF2fParams enterF2fParams8 = c1376800lp52.a;
                if (enterF2fParams8 != null) {
                    enterF2fParams8.tryAddMob("task_type", map);
                }
                if (f2fEnterGroupResponse.LJJLIIIJLLLLLLLZ() == 0) {
                    str = "10";
                } else {
                    str = "11";
                }
                map.put("enter_chat_create_group_type", str);
                Set<Map.Entry<String, String>> setEntrySet = map.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object value = entry.getValue();
                    if (value != null) {
                        Object key = entry.getKey();
                        Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
                        linkedHashMap.put(key, value);
                    }
                }
                final ALambdaS502S0200000_29 aLambdaS502S0200000_29 = new ALambdaS502S0200000_29((C1376800lp5) aLambdaS6S0400100_29.l3, (Context) aLambdaS6S0400100_29.l1, 33);
                Context context2 = (Context) aLambdaS6S0400100_29.l1;
                C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
                c0lkr.LIZLLL = f2fEnterGroupResponse.LJJLJLI();
                EnterF2fParams enterF2fParams9 = ((C1376800lp5) aLambdaS6S0400100_29.l3).a;
                if (enterF2fParams9 != null) {
                    enterFromLog = enterF2fParams9.getEnterFromLog();
                } else {
                    enterFromLog = null;
                }
                c0lkr.LJI = enterFromLog;
                EnterF2fParams enterF2fParams10 = ((C1376800lp5) aLambdaS6S0400100_29.l3).a;
                if (enterF2fParams10 != null) {
                    enterMethodLog = enterF2fParams10.getEnterMethodLog();
                } else {
                    enterMethodLog = null;
                }
                c0lkr.LJII = enterMethodLog;
                EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
                EnterF2fParams enterF2fParams11 = ((C1376800lp5) aLambdaS6S0400100_29.l3).a;
                if (enterF2fParams11 != null) {
                    mango2025TaskInfo = enterF2fParams11.getMango2025TaskInfo();
                } else {
                    mango2025TaskInfo = null;
                }
                businessExtra.setMangoF2FTaskInfo(mango2025TaskInfo);
                c0lkr.LJIIIIZZ = businessExtra;
                c0lkr.LIZIZ(linkedHashMap);
                EnterChatParamsV2 enterChatParamsV2LIZ = c0lkr.LIZ();
                EnterF2fParams enterF2fParams12 = ((C1376800lp5) aLambdaS6S0400100_29.l3).a;
                if (enterF2fParams12 != null) {
                    groupTaskInfo = enterF2fParams12.getGroupTaskInfo();
                } else {
                    groupTaskInfo = null;
                }
                Intrinsics.checkNotNullParameter(context2, "context");
                IExternalConversationService conversationService = IMProxy.get().getConversationService();
                if (groupTaskInfo != null) {
                    taskToken = groupTaskInfo.getTaskToken();
                    activityId = groupTaskInfo.getActivityId();
                    enterFrom3 = groupTaskInfo.getEnterFrom();
                } else {
                    taskToken = null;
                    activityId = null;
                }
                conversationService.LIZJ(context2, enterChatParamsV2LIZ, taskToken, activityId, enterFrom3, new Callback() { // from class: X.038P
                    @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
                    public final void run(Object obj2) {
                        final Boolean bool = (Boolean) obj2;
                        final Function1<Boolean, Unit> function1 = aLambdaS502S0200000_29;
                        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.037i
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Function1<Boolean, Unit> function12 = function1;
                                Boolean bool2 = bool;
                                Intrinsics.checkNotNull(bool2);
                                function12.invoke(bool2);
                            }
                        });
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS6S0400100_29) (LINE:100859911) kotlin.jvm.internal.ALambdaS6S0400100_29.l2 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS6S0400100_29(C1376800lp5 c1376800lp5, C1376800lp5 c1376800lp52, long j, Function2<? super Boolean, ? super String, Unit> function2, Function2<? super Boolean, ? super String, Unit> function22, Context context) {
        Object obj;
        super(1);
        this.$t = context;
        this.l3 = c1376800lp5;
        this.j4 = c1376800lp52;
        this.l2 = obj;
        this.l0 = function2;
        this.l1 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x000b: IPUT (r8 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS6S0400100_29) (LINE:100925451) kotlin.jvm.internal.ALambdaS6S0400100_29.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS6S0400100_29(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Function1<? super Result.Known, Unit> function1, LocalMemoryHelperImpl localMemoryHelperImpl, long j, C676990QaE c676990QaE) {
        Object obj;
        super(1);
        this.$t = c676990QaE;
        this.l1 = booleanRef;
        this.l2 = booleanRef2;
        this.l3 = function1;
        this.j4 = localMemoryHelperImpl;
        this.l0 = obj;
    }
}
