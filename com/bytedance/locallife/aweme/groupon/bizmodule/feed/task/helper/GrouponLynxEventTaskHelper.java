package com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.helper;

import X.C972830bJW;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.bullet.core.event.UpdateDataEvent;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.constants.AtomicTaskProvider;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.LynxCardInfo;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.LynxEventInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class GrouponLynxEventTaskHelper {
    public static final C972830bJW<GrouponLynxEventTaskHelper> LIZLLL = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(53));
    public final NearbyPageType LIZ;
    public final List<Runnable> LIZIZ;
    public final List<Runnable> LIZJ;

    public GrouponLynxEventTaskHelper(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new ArrayList();
    }

    public static void LIZ(BulletContainerView bulletContainerView, LynxCardInfo cardInfo, LynxEventInfo eventInfo, String sendType) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        Intrinsics.checkNotNullParameter(eventInfo, "eventInfo");
        Intrinsics.checkNotNullParameter(sendType, "sendType");
        if (bulletContainerView != null) {
            try {
                if (TextUtils.equals(sendType, "send_event")) {
                    final String eventName = eventInfo.getEventName();
                    if (eventName == null) {
                        return;
                    }
                    final JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(eventInfo.getEventData());
                    bulletContainerView.onEvent(new IEvent(eventName, jSONObjectAnyToJSONObject) { // from class: X.0beW
                        public final String LIZ;
                        public final JSONObject LIZIZ;

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final String getName() {
                            return this.LIZ;
                        }

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        public final Object getParams() {
                            return this.LIZIZ;
                        }

                        {
                            this.LIZ = eventName;
                            Intrinsics.checkNotNull(jSONObjectAnyToJSONObject);
                            this.LIZIZ = jSONObjectAnyToJSONObject;
                        }
                    });
                    String taskId = AtomicTaskProvider.grouponLynxEventTask.getTaskId();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sendLynxEvent send eventName");
                    sb.append(eventName);
                    sb.append(" eventData");
                    sb.append(jSONObjectAnyToJSONObject);
                    CrashlyticsWrapper.log(4, taskId, StringBuilderCache.release(sb));
                    return;
                }
                if (TextUtils.equals(sendType, "update_data")) {
                    JSONObject jSONObjectAnyToJSONObject2 = FastJSONObject.anyToJSONObject(eventInfo.getEventData());
                    bulletContainerView.onEvent(new UpdateDataEvent(jSONObjectAnyToJSONObject2));
                    String taskId2 = AtomicTaskProvider.grouponLynxEventTask.getTaskId();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("sendLynxEvent update eventData");
                    sb2.append(jSONObjectAnyToJSONObject2);
                    CrashlyticsWrapper.log(4, taskId2, StringBuilderCache.release(sb2));
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bi.f.ta.h.gro45", "senlyeinn", "java/lang/Exception", ProfileManager.VERSION);
                String taskId3 = AtomicTaskProvider.grouponLynxEventTask.getTaskId();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("sendLynxEvent failed, e: ");
                sb3.append(e.getMessage());
                CrashlyticsWrapper.log(4, taskId3, StringBuilderCache.release(sb3));
                return;
            }
        }
        String taskId4 = AtomicTaskProvider.grouponLynxEventTask.getTaskId();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("sendLynxEvent failed, no lynx view, cardType");
        sb4.append(cardInfo.getCardType());
        CrashlyticsWrapper.log(4, taskId4, StringBuilderCache.release(sb4));
    }
}
