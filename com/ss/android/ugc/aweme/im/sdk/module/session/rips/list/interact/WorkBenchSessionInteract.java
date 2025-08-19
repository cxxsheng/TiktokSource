package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact;

import X.AbstractC1859050yMu;
import X.AbstractC1861480yQp;
import X.AnonymousClass1591;
import X.C1740710vI2;
import X.C1754050vdY;
import X.C1857690yKi;
import X.C1859550yNi;
import X.C1859600yNn;
import X.C1859830yOA;
import X.C1860070yOY;
import X.C1860220yOn;
import X.C1863050yTM;
import X.C1866560yZ1;
import X.InterfaceC1857260yK1;
import X.InterfaceC1857730yKm;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.abtest.ImBizCellTopStatusMigrationExp;
import com.ss.android.ugc.aweme.im.sdk.module.session.event.SessionPageEventUtils;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.sdk.utils.bizCell.stickTop.BizStickTopCommonAbility;
import com.ss.android.ugc.aweme.im.sdk.utils.bizCell.stickTop.ExternalSessionStickTopManager;
import com.ss.android.ugc.aweme.im.sdk.utils.report.RedPointReporter;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchCellModel;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchCellSession;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchMessage;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchModel;
import com.ss.android.ugc.aweme.im.service.experiment.ABMessageTabUnreadOptExpr2;
import com.ss.android.ugc.aweme.im.service.rips.ContentState;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS125S0110000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class WorkBenchSessionInteract extends AbstractC1861480yQp implements InterfaceC1857260yK1 {
    public static final /* synthetic */ int n = 0;
    public final WorkBenchModel l;

    /* renamed from: m, reason: collision with root package name */
    public final WorkBenchCellModel f10760m;

    @Override // X.InterfaceC1857260yK1
    public final AbstractC1859050yMu LJ() {
        return new WorkBenchCellSession();
    }

    public final Pair<Long, Long> LJIJJLI() {
        long j;
        long jLongValue;
        long jLongValue2;
        List<WorkBenchCellModel> cardsInfo = this.l.getCardsInfo();
        if (cardsInfo != null && !cardsInfo.isEmpty()) {
            List<WorkBenchCellModel> cardsInfo2 = this.l.getCardsInfo();
            long j2 = 0;
            if (cardsInfo2 != null) {
                j = 0;
                j2 = 0;
                for (WorkBenchCellModel workBenchCellModel : cardsInfo2) {
                    if (workBenchCellModel.isMute()) {
                        Long unreadCnt = workBenchCellModel.getUnreadCnt();
                        if (unreadCnt != null) {
                            jLongValue = unreadCnt.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        j += jLongValue;
                    } else {
                        Long unreadCnt2 = workBenchCellModel.getUnreadCnt();
                        if (unreadCnt2 != null) {
                            jLongValue2 = unreadCnt2.longValue();
                        } else {
                            jLongValue2 = 0;
                        }
                        j2 += jLongValue2;
                    }
                }
            } else {
                j = 0;
            }
            return new Pair<>(Long.valueOf(j2), Long.valueOf(j));
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final InterfaceC1857730yKm LJII() {
        String content;
        ContentState contentState;
        long jLongValue;
        long jLongValue2;
        UnreadState unreadState;
        boolean z;
        WorkBenchMessage cardsInfo;
        Long timeStamp;
        Matcher matcher;
        WorkBenchMessage cardsInfo2;
        String markContent;
        WorkBenchMessage cardsInfo3;
        String str = this.a;
        int i = this.b;
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114d36);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        AppImageUri appImageUri = AppImageUri.parse(R.drawable.__res_0x7f082886);
        WorkBenchCellModel workBenchCellModel = this.f10760m;
        String str2 = "";
        if (workBenchCellModel == null || (cardsInfo3 = workBenchCellModel.getCardsInfo()) == null || (content = cardsInfo3.getContent()) == null) {
            content = "";
        }
        WorkBenchCellModel workBenchCellModel2 = this.f10760m;
        if (workBenchCellModel2 != null && (cardsInfo2 = workBenchCellModel2.getCardsInfo()) != null && (markContent = cardsInfo2.getMarkContent()) != null) {
            str2 = markContent;
        }
        String createTimeDescriptionForSessionList = null;
        if (!TextUtils.isEmpty(content) && !TextUtils.isEmpty(str2)) {
            try {
                Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(str2);
                Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(...)");
                matcher = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(content);
                Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.ri.lis.int3.wor9", "gcon2", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (matcher.find()) {
                contentState = new ContentState(content, CollectionsKt__CollectionsJVMKt.listOf(new C1863050yTM(matcher.start(), matcher.end(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(C1740710vI2.LIZJ(), R.color.__res_0x7f060180))));
            } else {
                contentState = new ContentState(content, CollectionsKt__CollectionsKt.emptyList());
            }
        } else {
            contentState = new ContentState(content, CollectionsKt__CollectionsKt.emptyList());
        }
        WorkBenchCellModel workBenchCellModel3 = this.f10760m;
        if (workBenchCellModel3 != null && (cardsInfo = workBenchCellModel3.getCardsInfo()) != null && (timeStamp = cardsInfo.getTimeStamp()) != null) {
            createTimeDescriptionForSessionList = TimeUtils.getCreateTimeDescriptionForSessionList(C1740710vI2.LIZJ(), timeStamp.longValue() * 1000);
            if (!TextUtils.isEmpty(createTimeDescriptionForSessionList)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" · ");
                sb.append(createTimeDescriptionForSessionList);
                createTimeDescriptionForSessionList = StringBuilderCache.release(sb);
            }
        }
        Pair<Long, Long> pairLJIJJLI = LJIJJLI();
        if (pairLJIJJLI != null) {
            jLongValue = pairLJIJJLI.getFirst().longValue();
            jLongValue2 = pairLJIJJLI.getSecond().longValue();
        } else {
            jLongValue = 0;
            jLongValue2 = 0;
        }
        if (jLongValue > 0) {
            if (PlatformAbility.LIZIZ.getAwemeNotice().LJJIJIIJIL(106)) {
                unreadState = new UnreadState((int) jLongValue, UnreadState.UnreadStyle.Dot, 0, 0);
            } else {
                unreadState = new UnreadState((int) jLongValue, UnreadState.UnreadStyle.Number, 0, 0);
            }
        } else {
            unreadState = new UnreadState((int) jLongValue2, UnreadState.UnreadStyle.Dot, 0, 0);
        }
        if (ABMessageTabUnreadOptExpr2.LIZ().LIZLLL()) {
            RedPointReporter.a.LJIIIZ(this.a, unreadState.LIZLLL(), false, this.b, null);
        }
        if (this.i > 0) {
            z = true;
        } else {
            z = false;
        }
        return new C1857690yKi(C1859550yNi.LJII(z), str, i, string, appImageUri, contentState, createTimeDescriptionForSessionList, unreadState, false, new Function5<View, View, Integer, Integer, Map<String, ? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.WorkBenchSessionInteract$buildUIState$1
            {
                super(5);
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(View view, View view2, Integer num, Integer num2, Map<String, ? extends String> map) {
                boolean z2;
                int i2;
                int i3;
                Integer cardType;
                int iLIZLLL;
                View itemView = view;
                View view3 = view2;
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                Map<String, ? extends String> extraParam = map;
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Intrinsics.checkNotNullParameter(view3, "view");
                Intrinsics.checkNotNullParameter(extraParam, "extraParam");
                if (iIntValue2 != 0) {
                    if (iIntValue2 == 1 || iIntValue2 == 2) {
                        SessionPageEventUtils.LJIILJJIL("task_workbench_click", new ALambdaS843S0100000_12(this.this$0, 163), this.this$0.f10760m);
                        WorkBenchSessionInteract workBenchSessionInteract = this.this$0;
                        AnonymousClass1591 anonymousClass1591 = workBenchSessionInteract.j;
                        if (anonymousClass1591 != null) {
                            UnreadState unreadStateLIZIZ = workBenchSessionInteract.LJIIJ().LIZIZ();
                            if (unreadStateLIZIZ != null) {
                                iLIZLLL = unreadStateLIZIZ.LIZLLL();
                            } else {
                                iLIZLLL = 0;
                            }
                            anonymousClass1591.LIZJ(new C1859600yNn((String) null, -1, iIntValue, (String) null, (String) null, iLIZLLL, "inner_message", false, "0", (String) null, this.this$0.LJIIIZ(), this.this$0.LJIJI(), (String) null, (String) null, (Map) extraParam, (String) null, 91264));
                        }
                        WorkBenchCellModel workBenchCellModel4 = this.this$0.f10760m;
                        if (workBenchCellModel4 != null) {
                            workBenchCellModel4.setUnRead(Boolean.FALSE);
                        }
                        WorkBenchModel workBenchModel = this.this$0.l;
                        Context context = view3.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        WorkBenchCellModel workBenchCellModel5 = this.this$0.f10760m;
                        if (workBenchCellModel5 != null) {
                            cardType = workBenchCellModel5.getCardType();
                        } else {
                            cardType = null;
                        }
                        C1860070yOY.LIZ(workBenchModel, context, cardType);
                    }
                } else {
                    Context context2 = view3.getContext();
                    if (this.this$0.i > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    C1866560yZ1 c1866560yZ1 = C1866560yZ1.LIZ;
                    if (z2) {
                        i2 = R.drawable.__res_0x7f08285a;
                        i3 = R.string.__res_0x7f113bf7;
                    } else {
                        i2 = R.drawable.__res_0x7f082858;
                        i3 = R.string.__res_0x7f114b3a;
                    }
                    String string2 = context2.getString(i3);
                    ALambdaS125S0110000_12 aLambdaS125S0110000_12 = new ALambdaS125S0110000_12(z2, this.this$0, 2);
                    c1866560yZ1.getClass();
                    C1866560yZ1.LIZ(i2, string2, false, aLambdaS125S0110000_12);
                    C1866560yZ1.LIZ(R.drawable.__res_0x7f082852, context2.getString(R.string.__res_0x7f113e57), true, new ALambdaS843S0100000_12(this.this$0, 164));
                    SessionPageEventUtils.LJIILJJIL("workbench_delete_show", AFLambdaS309S0000000_12.get$arr$(254), null);
                    SessionPageEventUtils.LJIILJJIL("workbench_top_show", AFLambdaS309S0000000_12.get$arr$(255), null);
                    C1866560yZ1.LJI(ActivityStack.getTopActivity());
                }
                return Unit.INSTANCE;
            }
        }, "", false, null);
    }

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final void LJIILLIIL(C1860220yOn mobContext) {
        Intrinsics.checkNotNullParameter(mobContext, "mobContext");
        SessionPageEventUtils.LJIILJJIL("task_workbench_show", new ALambdaS843S0100000_12(this, 165), this.f10760m);
    }

    @Override // X.AbstractC1861480yQp
    public final void LJIJJ(boolean z) {
        boolean zLJJLIIIJJI;
        String strLIZ;
        String strLIZ2;
        int i = 0;
        if (ImBizCellTopStatusMigrationExp.LIZ()) {
            if (z) {
                boolean z2 = ExternalSessionStickTopManager.LIZ;
                boolean z3 = C1754050vdY.LJ().LIZ.getBoolean("key_workbench_is_stick", false);
                if (ExternalSessionStickTopManager.LIZ && (strLIZ2 = ExternalSessionStickTopManager.LIZ()) != null) {
                    boolean z4 = BizStickTopCommonAbility.a;
                    Integer num = BizStickTopCommonAbility.f.get(strLIZ2);
                    if (num == null || num.intValue() == 0) {
                        BizStickTopCommonAbility.LIZJ(strLIZ2, z3, false).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe();
                    }
                }
            }
            boolean z5 = ExternalSessionStickTopManager.LIZ;
            zLJJLIIIJJI = C1754050vdY.LJ().LIZ.getBoolean("key_workbench_is_stick", false);
            if (ExternalSessionStickTopManager.LIZ && (strLIZ = ExternalSessionStickTopManager.LIZ()) != null) {
                zLJJLIIIJJI = BizStickTopCommonAbility.LIZIZ(strLIZ, zLJJLIIIJJI);
            }
        } else {
            zLJJLIIIJJI = C1754050vdY.LJ().LJJLIIIJJI();
        }
        IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "WorkBenchSessionInteract_updatePriority", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("isStickTop", Boolean.valueOf(zLJJLIIIJJI))));
        if (zLJJLIIIJJI) {
            i = 50;
        }
        this.i = i;
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("WorkBenchSessionInteract_updateStatus", true);
        C1859830yOA.LJIIIIZZ().getClass();
        C1859830yOA.LJIIL(this, traceLog);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public WorkBenchSessionInteract(WorkBenchModel model, long j) {
        int i;
        boolean z;
        WorkBenchMessage cardsInfo;
        long jLongValue;
        Long timeStamp;
        Long timeStamp2;
        Intrinsics.checkNotNullParameter(model, "model");
        if (C1754050vdY.LJ().LJJLIIIJJI()) {
            i = 50;
        } else {
            i = 0;
        }
        super("work_bench_cell_session_id", 33, j, i);
        this.l = model;
        List<WorkBenchCellModel> cardsInfo2 = model.getCardsInfo();
        if (cardsInfo2 != null && !cardsInfo2.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        WorkBenchCellModel workBenchCellModel = null;
        if (!z) {
            for (WorkBenchCellModel workBenchCellModel2 : cardsInfo2) {
                if (workBenchCellModel2.getCardType() != null && workBenchCellModel2.getCardsInfo() != null && (cardsInfo = workBenchCellModel2.getCardsInfo()) != null && cardsInfo.getTimeStamp() != null) {
                    if (workBenchCellModel != null) {
                        WorkBenchMessage cardsInfo3 = workBenchCellModel.getCardsInfo();
                        long jLongValue2 = 0;
                        if (cardsInfo3 != null && (timeStamp2 = cardsInfo3.getTimeStamp()) != null) {
                            jLongValue = timeStamp2.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        WorkBenchMessage cardsInfo4 = workBenchCellModel2.getCardsInfo();
                        if (cardsInfo4 != null && (timeStamp = cardsInfo4.getTimeStamp()) != null) {
                            jLongValue2 = timeStamp.longValue();
                        }
                        if (jLongValue < jLongValue2) {
                        }
                    }
                    workBenchCellModel = workBenchCellModel2;
                }
            }
        }
        this.f10760m = workBenchCellModel;
        LJIJJ(false);
    }
}
