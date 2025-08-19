package kotlin.jvm.internal;

import X.C14U3;
import X.C20309514Sc;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IChatGroupExtendData;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.callback.ITaskDispatchCallback;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel;
import com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ActionTaskManager;
import com.ss.android.ugc.aweme.im.sdk.chat.viewholder.ChatRoomLiveStateManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class ALambdaS54S2100000_41 extends Lambda implements Function1 {
    public final int $t;
    public Object l2;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS54S2100000_41 aLambdaS54S2100000_41, Object obj) {
        ((Boolean) obj).booleanValue();
        KProperty[] kPropertyArr = ActionTaskManager.a;
        String str = ActionTaskManager.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("持久化存储中未找到 identifier=");
        sb.append(aLambdaS54S2100000_41.s0);
        sb.append(", taskType=");
        sb.append(aLambdaS54S2100000_41.s1);
        sb.append(" 的任务");
        LuckyDogLogger.i(str, StringBuilderCache.release(sb));
        ITaskDispatchCallback iTaskDispatchCallback = (ITaskDispatchCallback) aLambdaS54S2100000_41.l2;
        if (iTaskDispatchCallback != null) {
            iTaskDispatchCallback.onDispatchFail("not find any task");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS54S2100000_41 aLambdaS54S2100000_41, Object obj) {
        Object objCreateFailure;
        ((Boolean) obj).booleanValue();
        ActionTaskManager.INSTANCE.LJIJI(aLambdaS54S2100000_41.s1);
        try {
            JSONObject jSONObject = new JSONObject();
            String str = aLambdaS54S2100000_41.s0;
            if (str == null) {
                str = "";
            }
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
            ActionTaskManager.LJJIIJZLJL((ActionTaskModel) aLambdaS54S2100000_41.l2, "luckydog_task_manager_failure", jSONObject);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.ta.taskmanager.ActionTaskManager$executeCallback$1$onOpenResult$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            LuckyDogLogger.e(ActionTaskManager.b, thM1869exceptionOrNullimpl.getLocalizedMessage());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS54S2100000_41 aLambdaS54S2100000_41, Object obj) {
        Integer numValueOf;
        List arrayList;
        List<IChatGroupExtendData> chatGroupExtendDataList;
        PreviewExposeData previewExposeData;
        List<IChatGroupExtendData> chatGroupExtendDataList2;
        Room room = (Room) obj;
        ((ChatRoomLiveStateManager) aLambdaS54S2100000_41.l2).v.put(aLambdaS54S2100000_41.s0, Long.valueOf(SystemClock.uptimeMillis()));
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchLiveRoomPendantInfo, chatGroupExtendDataList.size=");
        if (room != null && (previewExposeData = room.exposeData) != null && (chatGroupExtendDataList2 = previewExposeData.getChatGroupExtendDataList()) != null) {
            numValueOf = Integer.valueOf(chatGroupExtendDataList2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (room != null) {
            HashMap map = (HashMap) ((ChatRoomLiveStateManager) aLambdaS54S2100000_41.l2).q.getValue();
            String str = aLambdaS54S2100000_41.s1;
            PreviewExposeData previewExposeData2 = room.exposeData;
            if (previewExposeData2 == null || (chatGroupExtendDataList = previewExposeData2.getChatGroupExtendDataList()) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) chatGroupExtendDataList)) == null) {
                arrayList = new ArrayList();
            }
            map.put(str, arrayList);
            List<C20309514Sc> list = ((ChatRoomLiveStateManager) aLambdaS54S2100000_41.l2).u;
            String str2 = aLambdaS54S2100000_41.s0;
            Iterator it = ((ArrayList) list).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((C20309514Sc) next).LIZ, str2)) {
                    if (next != null) {
                        ChatRoomLiveStateManager chatRoomLiveStateManager = (ChatRoomLiveStateManager) aLambdaS54S2100000_41.l2;
                        String str3 = aLambdaS54S2100000_41.s1;
                        for (C14U3 c14u3 : (List) chatRoomLiveStateManager.w.getValue()) {
                            if (TextUtils.equals(str3, c14u3.getRoomOwnerId())) {
                                c14u3.updateRoomLivePendant();
                            }
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S2100000_41(String str, String str2, ActionTaskModel actionTaskModel, int i) {
        super(1);
        this.$t = i;
        this.s1 = str;
        this.s0 = str2;
        this.l2 = actionTaskModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S2100000_41(ChatRoomLiveStateManager chatRoomLiveStateManager, String str, String str2, int i) {
        super(1);
        this.$t = i;
        this.l2 = chatRoomLiveStateManager;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S2100000_41(String str, String str2, ITaskDispatchCallback iTaskDispatchCallback, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l2 = iTaskDispatchCallback;
    }
}
