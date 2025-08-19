package com.ss.android.ugc.aweme.im.business.chat.feature.publish;

import X.C1712300uYD;
import X.C1719090ujA;
import X.C1727130uw8;
import X.C1750190vXK;
import X.C1830880xdT;
import X.C1830900xdV;
import X.C1830910xdW;
import X.C1831000xdf;
import X.C1831010xdg;
import android.app.Activity;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMMsgPublishConfigSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.GroupMsgPublishCheckDialog;
import com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.GroupValidateInfoResponse;
import com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.ValidateResult;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickRedPointKey;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GroupMsgPublishHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C1831000xdf params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C1712300uYD.LIZIZ(LongClickRedPointKey.PUBLISH);
        LIZIZ(new C1831010xdg(params.LIZ, params.LIZIZ, params.LIZLLL, params.LJI, params.LJII, params.LJIIIZ), new ALambdaS920S0100000_36(params, 118));
    }

    public static void LIZJ(C1727130uw8 params) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(params, "params");
        if (!(params.LIZ instanceof SessionInfo)) {
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_MSG_PUBLISH;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enterPublishPreviewPage, error sessionInfo = ");
            sb.append(params.LIZ);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            return;
        }
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        ALambdaS559S0200000_34 aLambdaS559S0200000_34 = new ALambdaS559S0200000_34(params, validTopActivity, 28);
        C1719090ujA c1719090ujALJIJI = IMMsgPublishConfigSetting.LIZJ().LJIJI();
        if (c1719090ujALJIJI != null && c1719090ujALJIJI.LIZ()) {
            aLambdaS559S0200000_34.invoke();
            return;
        }
        List<Message> list = params.LIZIZ;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((Message) obj).getCreatedAt() < IMMsgPublishConfigSetting.LIZ()) {
                arrayList.add(obj);
            }
        }
        if (params.LIZIZ.isEmpty()) {
            IMLog2.LIZJ(IMModuleTag.GROUP_MSG_PUBLISH, "enterPublishPreviewPage, msgList is empty");
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Intrinsics.checkNotNull(validTopActivity);
            DuxToastV2.makeShowSystemToast$default(duxToastV2, validTopActivity, validTopActivity.getString(R.string.__res_0x7f1144e6), null, null, 0, false, null, false, 252, null);
            return;
        }
        if (!arrayList.isEmpty()) {
            IMModuleTag iMModuleTag2 = IMModuleTag.GROUP_MSG_PUBLISH;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("enterPublishPreviewPage, has outDateMsg, msg = ");
            Message message = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
            if (message != null) {
                lValueOf = Long.valueOf(message.getMsgId());
            } else {
                lValueOf = null;
            }
            sb2.append(lValueOf);
            IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
            DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
            Intrinsics.checkNotNull(validTopActivity);
            DuxToastV2.makeShowSystemToast$default(duxToastV22, validTopActivity, IMMsgPublishConfigSetting.LIZIZ(), null, null, 0, false, null, false, 252, null);
            return;
        }
        aLambdaS559S0200000_34.invoke();
    }

    public static void LIZLLL(C1830900xdV c1830900xdV) {
        boolean z;
        GroupValidateInfoResponse groupValidateInfoResponse = c1830900xdV.LJ;
        if (groupValidateInfoResponse == null) {
            c1830900xdV.LJFF.invoke(Boolean.FALSE);
            IMLog2.LIZJ(IMModuleTag.GROUP_MSG_PUBLISH, "getGroupValidateInfo, response = null");
            return;
        }
        if (groupValidateInfoResponse.status_code != 0) {
            c1830900xdV.LJFF.invoke(Boolean.FALSE);
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            Intrinsics.checkNotNullExpressionValue(validTopActivity, "getValidTopActivity(...)");
            String str = c1830900xdV.LJ.status_msg;
            if (str == null) {
                str = "获取校验信息失败，请稍后再试";
            }
            DuxToastV2.makeShowSystemToast$default(duxToastV2, validTopActivity, str, null, null, 0, false, null, false, 252, null);
            IMModuleTag iMModuleTag = IMModuleTag.GROUP_MSG_PUBLISH;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getGroupValidateInfo, statusCode != 0, response = ");
            sb.append(c1830900xdV.LJ);
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            return;
        }
        List<ValidateResult> listLJJLIIJ = groupValidateInfoResponse.LJJLIIJ();
        if (listLJJLIIJ != null && !listLJJLIIJ.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            IMLog2.LJIIJ(IMModuleTag.GROUP_MSG_PUBLISH, "getGroupValidateInfo, validateResults empty, pass", null);
            c1830900xdV.LJFF.invoke(Boolean.TRUE);
            return;
        }
        C1830910xdW c1830910xdW = new C1830910xdW(c1830900xdV.LIZ, c1830900xdV.LIZIZ, c1830900xdV.LIZJ, c1830900xdV.LIZLLL, c1830900xdV.LJ, c1830900xdV.LJFF);
        List<ValidateResult> listLJJLIIJ2 = c1830910xdW.LJ.LJJLIIJ();
        if (listLJJLIIJ2 != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJJLIIJ2) {
                if (Intrinsics.areEqual(((ValidateResult) obj).LIZIZ(), Boolean.FALSE)) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                IMLog2.LJIIJ(IMModuleTag.GROUP_MSG_PUBLISH, "getGroupValidateInfo, validateResults not all pass", null);
                IMKevaConfig.Companion.getClass();
                C1750190vXK.LIZ().setGroupMsgGuideShowStatus(false);
                GroupMsgPublishCheckDialog.Companion companion = GroupMsgPublishCheckDialog.Companion;
                C1830880xdT c1830880xdT = new C1830880xdT(ActivityStack.getValidTopActivity(), c1830910xdW.LIZ, c1830910xdW.LIZIZ, c1830910xdW.LIZLLL, c1830910xdW.LJ, new ALambdaS920S0100000_36(c1830910xdW, 120));
                companion.getClass();
                GroupMsgPublishCheckDialog.Companion.LIZ(c1830880xdT);
                return;
            }
        }
        IMLog2.LJIIJ(IMModuleTag.GROUP_MSG_PUBLISH, "getGroupValidateInfo, validateResults all pass", null);
        IMKevaConfig.Companion.getClass();
        if (C1750190vXK.LIZ().isGroupMsgGuideHasShown()) {
            c1830910xdW.LJFF.invoke(Boolean.TRUE);
            return;
        }
        GroupMsgPublishCheckDialog.Companion companion2 = GroupMsgPublishCheckDialog.Companion;
        C1830880xdT c1830880xdT2 = new C1830880xdT(ActivityStack.getValidTopActivity(), c1830910xdW.LIZ, c1830910xdW.LIZIZ, c1830910xdW.LIZLLL, c1830910xdW.LJ, new ALambdaS920S0100000_36(c1830910xdW, 119));
        companion2.getClass();
        GroupMsgPublishCheckDialog.Companion.LIZ(c1830880xdT2);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(X.C1831010xdg r6, kotlin.jvm.functions.Function1 r7) {
        /*
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r6.LIZJ
            com.bytedance.im.core.model.Conversation r5 = r1.LJII(r0)
            if (r5 != 0) goto L2e
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.GROUP_MSG_PUBLISH
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "checkEnterPublish, conversation = null, cid = "
            r1.append(r0)
            java.lang.String r0 = r6.LIZJ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZJ(r2, r0)
            return
        L2e:
            X.0uwE r0 = com.ss.android.ugc.aweme.im.abtest.IMMsgPublishConfigSetting.LIZJ()
            X.0ujA r0 = r0.LJIJI()
            if (r0 == 0) goto L5f
            boolean r1 = r0.LIZ()
            r0 = 1
            if (r1 != r0) goto L5f
        L3f:
            r3 = 0
            if (r0 == 0) goto L61
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.GROUP_MSG_PUBLISH
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "checkEnterPublish, jump by config, cid = "
            r1.append(r0)
            java.lang.String r0 = r6.LIZJ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r0, r3)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r7.invoke(r0)
            return
        L5f:
            r0 = 0
            goto L3f
        L61:
            android.content.Context r2 = r6.LIZ
            java.lang.Class<com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.GroupMsgPublishCheckServiceLogic> r1 = com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.GroupMsgPublishCheckServiceLogic.class
            com.ss.android.ugc.aweme.RipsScene r0 = com.ss.android.ugc.aweme.RipsScene.ChatRoom
            java.lang.Object r2 = com.ss.android.ugc.aweme.rips.RipsDslKt.getRipsService(r2, r1, r0)
            com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.GroupMsgPublishCheckServiceLogic r2 = (com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.GroupMsgPublishCheckServiceLogic) r2
            if (r2 == 0) goto L7a
            android.view.View r1 = r6.LIZIZ
            X.0xdh r0 = new X.0xdh
            r0.<init>(r6, r7)
            r2.LJIILLIIL(r1, r0)
            return
        L7a:
            Y.AConsumerS284S0200000_36 r4 = new Y.AConsumerS284S0200000_36
            r0 = 0
            r4.<init>(r6, r7, r0)
            com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.IMMsgPublishApi$Companion r0 = com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.IMMsgPublishApi.LIZ
            r0.getClass()
            kotlin.Lazy<com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.IMMsgPublishApi> r0 = com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.IMMsgPublishApi.Companion.LIZIZ
            java.lang.Object r2 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.IMMsgPublishApi r2 = (com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.IMMsgPublishApi) r2
            long r0 = r5.getConversationShortId()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.ValidateScene r0 = com.ss.android.ugc.aweme.im.business.chat.feature.publish.check.ValidateScene.MSG_PUBLISH
            int r0 = r0.getValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            io.reactivex.Observable r1 = r2.getGroupValidateInfo(r1, r0, r3)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r3 = r1.observeOn(r0)
            kotlin.jvm.internal.ALambdaS885S0100000_1 r2 = new kotlin.jvm.internal.ALambdaS885S0100000_1
            r0 = 184(0xb8, float:2.58E-43)
            r2.<init>(r7, r0)
            Y.AConsumerS123S0100000_36 r1 = new Y.AConsumerS123S0100000_36
            r0 = 11
            r1.<init>(r2, r0)
            r3.subscribe(r4, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.publish.GroupMsgPublishHelper.LIZIZ(X.0xdg, kotlin.jvm.functions.Function1):void");
    }
}
