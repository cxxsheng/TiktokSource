package com.ss.android.ugc.aweme.tools.draft.service;

import X.C425890GgC;
import X.C426470Gh8;
import X.C426860Ghl;
import X.C427190GiI;
import X.C427280GiR;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import com.ss.android.ugc.aweme.draft.repository.DraftCode;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.CurdTrackNode;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.DraftTrackEvent;
import com.ss.android.ugc.aweme.tools.draft.repository.HandlerCenter;
import com.ss.ugc.aweme.AwemeDraftModel;
import com.ss.ugc.aweme.creative.ContextModel;
import com.ss.ugc.aweme.creative.ReportModel;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class InfiniDraftMobService {
    public static final InfiniDraftMobService LIZ = new InfiniDraftMobService();

    public final void LIZ(final int i, final int i2, final String enterFrom, final String str) {
        final boolean z = false;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CreativeMonitorExperiment.LJII("draft_data_converter", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.draft.service.InfiniDraftMobService$mobDraftDataConverter$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str2;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("draft_type", i);
                creativeMobEvent.appendParam("status", i2);
                creativeMobEvent.appendParam("enter_from", enterFrom);
                String str3 = str;
                if (str3 == null) {
                    str3 = "no message";
                }
                creativeMobEvent.appendParam("msg", str3);
                if (z) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                creativeMobEvent.appendParam("to_draft", str2);
                return Unit.INSTANCE;
            }
        });
    }

    public final void LIZIZ(final AwemeDraft draft, final DraftLoadFrom from, long j, final int i, final String str) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        Intrinsics.checkNotNullParameter(from, "from");
        final long jCurrentTimeMillis = System.currentTimeMillis() - j;
        DraftCode.Companion.getClass();
        final int i2 = C427280GiR.LIZ(i) ? 1 : 0;
        CreativeMonitorExperiment.LJII("draft_load", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.draft.service.InfiniDraftMobService$mobDraftLoad$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String contentType;
                int iIntValue;
                int iIntValue2;
                String createAppVersion;
                ContextModel context;
                Integer numLJIIIIZZ;
                Integer numLJI;
                ReportModel report;
                String contentSource;
                ReportModel report2;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("creation_id", draft.LJJIJIIJI());
                creativeMobEvent.appendParam("shoot_way", draft.LJLZ());
                creativeMobEvent.appendParam("load_draft_from", from.getEditDraftFrom());
                creativeMobEvent.appendParam("is_manual", from.isManual() ? 1 : 0);
                AwemeDraftModel awemeDraftModelLJJIJ = draft.LJJIJ();
                String str2 = "";
                if (awemeDraftModelLJJIJ == null || (report2 = awemeDraftModelLJJIJ.getReport()) == null || (contentType = report2.getContentType()) == null) {
                    contentType = "";
                }
                creativeMobEvent.appendParam("content_type", contentType);
                AwemeDraftModel awemeDraftModelLJJIJ2 = draft.LJJIJ();
                if (awemeDraftModelLJJIJ2 != null && (report = awemeDraftModelLJJIJ2.getReport()) != null && (contentSource = report.getContentSource()) != null) {
                    str2 = contentSource;
                }
                creativeMobEvent.appendParam("content_source", str2);
                creativeMobEvent.appendParam("draft_type", draft.LJJIJIL());
                creativeMobEvent.appendParam("status", i2);
                creativeMobEvent.appendParam("duration", jCurrentTimeMillis);
                C425890GgC c425890GgCLIZ = draft.LIZ();
                int shootMode = -1;
                if (c425890GgCLIZ != null && (numLJI = c425890GgCLIZ.LJI()) != null) {
                    iIntValue = numLJI.intValue();
                } else {
                    iIntValue = -1;
                }
                creativeMobEvent.appendParam("draft_save_from", iIntValue);
                C425890GgC c425890GgCLIZ2 = draft.LIZ();
                if (c425890GgCLIZ2 != null && (numLJIIIIZZ = c425890GgCLIZ2.LJIIIIZZ()) != null) {
                    iIntValue2 = numLJIIIIZZ.intValue();
                } else {
                    iIntValue2 = -1;
                }
                creativeMobEvent.appendParam("publish_stage", iIntValue2);
                ContextModel contextModelLJJIFFI = draft.LJJIFFI();
                if (contextModelLJJIFFI != null) {
                    shootMode = contextModelLJJIFFI.getShootMode();
                }
                creativeMobEvent.appendParam("shoot_mode", shootMode);
                creativeMobEvent.appendParam("is_fast_import", draft.LLJILJIL() ? 1 : 0);
                creativeMobEvent.appendParam("save_draft_time", C427190GiI.LIZ(draft.LIZLLL()));
                AwemeDraftModel awemeDraftModelLJJIJ3 = draft.LJJIJ();
                if (awemeDraftModelLJJIJ3 == null || (context = awemeDraftModelLJJIJ3.getContext()) == null || (createAppVersion = context.getCreateAppVersion()) == null) {
                    createAppVersion = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
                }
                creativeMobEvent.appendParam("save_draft_version", createAppVersion);
                creativeMobEvent.appendParam("validity", String.valueOf(i));
                creativeMobEvent.appendParam("fail_reason", str);
                if (i2 == 1) {
                    AwemeDraft awemeDraft = draft;
                    DraftLoadFrom draftLoadFrom = from;
                    int i3 = i;
                    String str3 = str;
                    try {
                        List listLIZ = HandlerCenter.LIZ(awemeDraft);
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
                        Iterator it = ((ArrayList) listLIZ).iterator();
                        while (it.hasNext()) {
                            arrayList.add(((C426470Gh8) it.next()).LIZIZ);
                        }
                        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.toList(arrayList), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                        creativeMobEvent.appendParam("failed_handler", strJoinToString$default);
                        CurdTrackNode curdTrackNode = CurdTrackNode.RESTORE;
                        String strValueOf = String.valueOf(draftLoadFrom.getEditDraftFrom());
                        DraftTrackEvent.NodeStatus nodeStatus = DraftTrackEvent.NodeStatus.ERROR;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("handlers", strJoinToString$default);
                        jSONObject.put(MiPushCommandMessage.KEY_REASON, str3);
                        C426860Ghl.LIZIZ(awemeDraft, curdTrackNode, strValueOf, nodeStatus, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), Integer.valueOf(i3));
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.se.InfiniDraftMobService$mobDraftLoad$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(int r11, com.ss.android.ugc.aweme.draft.model.AwemeDraft r12, com.ss.android.ugc.aweme.shortvideo.infini.CreationData r13, com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r14, long r15, java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 531
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.draft.service.InfiniDraftMobService.LIZJ(int, com.ss.android.ugc.aweme.draft.model.AwemeDraft, com.ss.android.ugc.aweme.shortvideo.infini.CreationData, com.ss.android.ugc.aweme.draft.model.DraftSaveFrom, long, java.lang.String):void");
    }
}
