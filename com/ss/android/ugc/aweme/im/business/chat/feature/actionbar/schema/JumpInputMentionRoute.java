package com.ss.android.ugc.aweme.im.business.chat.feature.actionbar.schema;

import X.C1710550uVO;
import X.C1710560uVP;
import X.C1723450uqC;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.ImInputDrawerExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IMentionCompatible;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.sdk.abtest.GroupAIAbilitySettings;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes29.dex */
public final class JumpInputMentionRoute extends BaseActionbarRoute {
    public static final C1710560uVP Companion = new Object() { // from class: X.0uVP
    };

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public boolean doIsSupport(String schema, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (((C1710550uVO) GroupAIAbilitySettings.LIZIZ.getValue()).LIZJ() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.BaseActionbarRoute
    public /* bridge */ /* synthetic */ Object doAction(Context context, String str, Bundle bundle) {
        m854doAction(context, str, bundle);
        return Unit.INSTANCE;
    }

    /* renamed from: doAction, reason: collision with other method in class */
    public void m854doAction(Context context, String url, Bundle bundle) {
        String strReplace$default;
        String conversationId;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (context == null) {
            IMLog2.LIZJ(IMModuleTag.GROUP_AI, "groupInputMention context is null");
            return;
        }
        String param = getParam("conversation_id");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(param);
        if (conversationLJII != null) {
            if (!conversationLJII.isGroupChat()) {
                IMModuleTag iMModuleTag = IMModuleTag.GROUP_AI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GroupAIMentionRoute conversationId:");
                sb.append(param);
                sb.append(" is not groupChat");
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                return;
            }
            boolean zAreEqual = Intrinsics.areEqual(getParam("check_incentive"), ProfileManager.VERSION);
            String param2 = getParam("uids");
            if (param2 != null) {
                strReplace$default = StringsKt__StringsJVMKt.replace$default(param2, "\\\"", "\"", false, 4, (Object) null);
            } else {
                strReplace$default = null;
            }
            String param3 = getParam(MiPushMessage.KEY_CONTENT);
            if (zAreEqual) {
                IMLog2.LIZJ(IMModuleTag.GROUP_AI, "not support");
            }
            String param4 = getParam("source");
            List<String> list = (List) GsonUtil.LJIIIIZZ(strReplace$default, new TypeToken<List<? extends String>>() { // from class: X.088X
            }.getType());
            if (list != null && !list.isEmpty() && param3 != null) {
                RipsScene ripsScene = RipsScene.ChatRoom;
                SessionInfo sessionInfo = (SessionInfo) RipsDslKt.getRipsValue(context, SessionInfo.class, null, ripsScene);
                if (sessionInfo != null) {
                    conversationId = sessionInfo.getConversationId();
                } else {
                    conversationId = null;
                }
                if (!Intrinsics.areEqual(conversationId, param)) {
                    IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_AI;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("GroupAIMentionRoute conversationId:");
                    sb2.append(param);
                    sb2.append(" context cid illegal");
                    IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
                    return;
                }
                InjectionAware injectionAwareClosestInjectionAware = RipsDslKt.closestInjectionAware(context, ripsScene);
                if (injectionAwareClosestInjectionAware == null) {
                    IMModuleTag iMModuleTag3 = IMModuleTag.GROUP_AI;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("GroupAIMentionRoute injectionAware is null,context=");
                    sb3.append(context);
                    IMLog2.LIZJ(iMModuleTag3, StringBuilderCache.release(sb3));
                    return;
                }
                Conversation conversation = (Conversation) injectionAwareClosestInjectionAware.LIZ(Conversation.class, "conversation");
                if (conversation != null && !Intrinsics.areEqual(conversation.getConversationId(), param)) {
                    IMModuleTag iMModuleTag4 = IMModuleTag.GROUP_AI;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("GroupAIMentionRoute conversationId:");
                    sb4.append(param);
                    sb4.append(" context:");
                    sb4.append(conversation.getConversationId());
                    sb4.append(" cid illegal");
                    IMLog2.LIZJ(iMModuleTag4, StringBuilderCache.release(sb4));
                    return;
                }
                if (ImInputDrawerExp.LIZ(3)) {
                    InputDrawerApi inputDrawerApi = (InputDrawerApi) injectionAwareClosestInjectionAware.LJ(InputDrawerApi.class, null);
                    if (inputDrawerApi != null) {
                        IMModuleTag iMModuleTag5 = IMModuleTag.GROUP_AI;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("click acb drawerexp ,source=");
                        sb5.append(param4);
                        sb5.append(",conversationId=");
                        sb5.append(param);
                        sb5.append(",uid=");
                        sb5.append(strReplace$default);
                        IMLog2.LJIIJ(iMModuleTag5, StringBuilderCache.release(sb5), null);
                        inputDrawerApi.jumpMentionInput(list, param3, true, param4);
                        return;
                    }
                } else {
                    IMentionCompatible iMentionCompatible = (IMentionCompatible) injectionAwareClosestInjectionAware.LJ(InputApi.class, null);
                    if (iMentionCompatible != null) {
                        IMModuleTag iMModuleTag6 = IMModuleTag.GROUP_AI;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("click acb ,source=");
                        sb6.append(param4);
                        sb6.append(",conversationId=");
                        sb6.append(param);
                        sb6.append(",uid=");
                        sb6.append(strReplace$default);
                        IMLog2.LJIIJ(iMModuleTag6, StringBuilderCache.release(sb6), null);
                        iMentionCompatible.jumpMentionInput(list, param3, true, param4);
                        return;
                    }
                }
                IMModuleTag iMModuleTag7 = IMModuleTag.GROUP_AI;
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("GroupAIMentionRoute inputApi is null,context=");
                sb7.append(context);
                IMLog2.LIZJ(iMModuleTag7, StringBuilderCache.release(sb7));
                return;
            }
            IMModuleTag iMModuleTag8 = IMModuleTag.GROUP_AI;
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("GroupAIMentionRoute conversationId:");
            sb8.append(param);
            sb8.append(" uid:");
            sb8.append(strReplace$default);
            sb8.append(" is nullor content:");
            sb8.append(param3);
            sb8.append(" is null,source:");
            sb8.append(param4);
            IMLog2.LIZJ(iMModuleTag8, StringBuilderCache.release(sb8));
        }
    }
}
