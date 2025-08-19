package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema;

import X.C16ET;
import X.C1723450uqC;
import X.C1723970ur2;
import X.C1726060uuP;
import X.C1740710vI2;
import X.C1745020vOz;
import X.C1754620veT;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C446901ho;
import X.C559630LqQ;
import Y.AConsumerS106S0100000_19;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.experiment.FeedLiveSpringSetting;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS9S1200100_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ActionBarCallbackServerRoute extends BaseActionbarRoute {
    public static final C1723970ur2 Companion = new Object() { // from class: X.0ur2
    };

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public List<String> checkMustHadParam() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"conversation_id", "key"});
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (Intrinsics.areEqual(getParam("key"), "voip_together")) {
            if (sessionInfo == null) {
                return false;
            }
            try {
                return new InputPanelParams(sessionInfo).LJFF();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.act2.sc.act81", "doissup", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
            }
        }
        return super.doIsSupport(schema, sessionInfo);
    }

    public final void schemaAction(Context context, String str) {
        if (!PlatformAbility.LIZIZ.getNetwork().LJIIJJI(C1740710vI2.LIZJ())) {
            Activity activityLJ = C1740710vI2.LJ();
            if (activityLJ != null) {
                C1745020vOz.LJII(activityLJ, R.string.__res_0x7f116154, 0, 12);
                return;
            }
            return;
        }
        String string = Uri.parse(str).buildUpon().build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C16ET c16etLIZ = C1726060uuP.LIZ(string, "action_bar_action");
        c16etLIZ.LJFF = "smart_router";
        c16etLIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public Boolean doAction(Context context, String url, Bundle bundle) {
        int i;
        String name;
        String secUid;
        String displayName;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String param = getParam("conversation_id");
        if (TextUtils.isEmpty(param)) {
            IMLog.LIZJ("failed action, empty conversion id");
            return Boolean.FALSE;
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(param);
        if (conversationLJII == null) {
            IMLog.LIZJ("failed action, conversion is null");
            return Boolean.FALSE;
        }
        String param2 = getParam("key");
        if (param2 == null) {
            IMLog.LIZJ("failed action, key is null");
            return Boolean.FALSE;
        }
        int conversationType = conversationLJII.getConversationType();
        if (conversationType == IMEnum.ConversationType.SINGLE_CHAT) {
            i = 1;
        } else if (conversationType == IMEnum.ConversationType.GROUP_CHAT) {
            i = 0;
        } else {
            i = -1;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map = new HashMap();
        map.put("conv_id", String.valueOf(conversationLJII.getConversationShortId()));
        map.put("conv_type", String.valueOf(i));
        map.put("other_uid", String.valueOf(C1754620veT.LJ(param)));
        if (Intrinsics.areEqual(param2, "voip_together")) {
            FeedLiveSpringSetting.INSTANCE.getClass();
            if ((((Number) FeedLiveSpringSetting.LIZ.getValue()).intValue() & 1) > 0) {
                String param3 = getParam("voip_together");
                String str = "";
                if (param3 == null) {
                    param3 = "";
                }
                map.put("voip_together", param3);
                if (conversationLJII.isSingleChat()) {
                    IMUser iMUserLJIJJLI = ConversationExtKt.LJIJJLI(conversationLJII, "ActionBarCallbackServerRoute");
                    if (iMUserLJIJJLI == null || (secUid = iMUserLJIJJLI.getSecUid()) == null) {
                        secUid = "";
                    }
                    map.put("other_sec_uid", secUid);
                    if (iMUserLJIJJLI != null && (displayName = iMUserLJIJJLI.getDisplayName()) != null) {
                        str = displayName;
                    }
                    map.put("conversation_name", str);
                } else {
                    ConversationCoreInfo coreInfo = conversationLJII.getCoreInfo();
                    if (coreInfo != null && (name = coreInfo.getName()) != null) {
                        str = name;
                    }
                    map.put("conversation_name", str);
                }
            }
        }
        ChatRoomApiUtil.LIZ.getWatchBallMatchResponse(new C446901ho(param2, map)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS9S1200100_19(this, jCurrentTimeMillis, param2, context, 0), 151), new AConsumerS106S0100000_19((Function1) new ALambdaS9S1200100_19(this, jCurrentTimeMillis, param2, context, 1), 151));
        return Boolean.TRUE;
    }

    public final void mobNet(boolean z, int i, long j, String str) {
        if (FeedLiveSpringSetting.INSTANCE.isMobEnable()) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("key", str);
            c1849320y7D.LJI(Boolean.valueOf(z), "is_success");
            c1849320y7D.LJIL(i, "status_code");
            c1849320y7D.LJIJJLI(j, "duration");
            C1866710yZG.LJFF("im_acb_dynamic_schema_api_status", c1849320y7D.builder());
        }
    }
}
