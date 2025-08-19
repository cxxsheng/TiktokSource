package kotlin.jvm.internal;

import X.AbstractC745520T6d;
import X.C0GHI;
import X.C0TQ7;
import X.C0U3P;
import X.C1G59;
import X.C2268221DjV;
import X.C751240TSd;
import X.C759900Tkf;
import X.C763990TrG;
import X.C764000TrH;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.als.ui.state.UIEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.services.composer.editor.Audio;
import com.ss.android.ugc.aweme.tools.draft.database.core.DraftQueryComponent;
import com.ss.android.ugc.aweme.tools.draft.database.tables.DraftEntity;
import com.ss.android.ugc.aweme.tools.draft.database.tables.base.BaseTableEntity;
import com.ss.android.ugc.aweme.tools.draft.monitor.tracker.EcgTraceSpans;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class ALambdaS69S1000000_18 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS69S1000000_18(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS69S1000000_18 aLambdaS69S1000000_18, Object obj) {
        Audio audio = (Audio) obj;
        Intrinsics.checkNotNullParameter(audio, "$this$audio");
        audio.setAutoLoadMusicId(aLambdaS69S1000000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS69S1000000_18 aLambdaS69S1000000_18, Object obj) {
        C764000TrH setState = (C764000TrH) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C764000TrH.LIZ(setState, new UIEvent(aLambdaS69S1000000_18.s0), null, null, null, 30);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS69S1000000_18 aLambdaS69S1000000_18, Object obj) {
        C763990TrG setState = (C763990TrG) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C763990TrG.LIZ(setState, new UIEvent(aLambdaS69S1000000_18.s0), null, null, null, null, 509);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS69S1000000_18 aLambdaS69S1000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("action_type", "show");
        creativeMobEvent.appendParam("user_declaration_select_from", aLambdaS69S1000000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS69S1000000_18 aLambdaS69S1000000_18, Object obj) {
        EventMapBuilder sendEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        sendEvent.appendParam("enter_method", aLambdaS69S1000000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS69S1000000_18 aLambdaS69S1000000_18, Object obj) {
        final Function1 it = (Function1) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C2268221DjV.LIZ().LJIJ();
        CreationXBizServiceImpl.LIZ.LIZLLL(aLambdaS69S1000000_18.s0, new Function1<List<? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.tools.draft.security.fragment.XBizLocalCheckFragment$onPublishSuccess$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends String> list) {
                List<? extends String> data = list;
                Intrinsics.checkNotNullParameter(data, "data");
                it.invoke(data);
                return Unit.INSTANCE;
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS69S1000000_18 aLambdaS69S1000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("frame_check", aLambdaS69S1000000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS69S1000000_18 aLambdaS69S1000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam(MiPushCommandMessage.KEY_REASON, aLambdaS69S1000000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS69S1000000_18 aLambdaS69S1000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", aLambdaS69S1000000_18.s0);
        creativeMobEvent.appendParam("enter_method", "privacy_setting");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS69S1000000_18 aLambdaS69S1000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("action_type", "show");
        creativeMobEvent.appendParam("user_declaration_select_from", aLambdaS69S1000000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS69S1000000_18 aLambdaS69S1000000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("action_type", "click");
        creativeMobEvent.appendParam("user_declaration_select_from", aLambdaS69S1000000_18.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS69S1000000_18 aLambdaS69S1000000_18, Object obj) {
        C0U3P postState = (C0U3P) obj;
        Intrinsics.checkNotNullParameter(postState, "$this$postState");
        return C0U3P.LIZ(postState, false, null, null, new UIEvent(new C759900Tkf(0, aLambdaS69S1000000_18.s0)), null, 3071);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS69S1000000_18 aLambdaS69S1000000_18, Object obj) {
        C763990TrG setState = (C763990TrG) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C763990TrG.LIZ(setState, new UIEvent(aLambdaS69S1000000_18.s0), null, null, null, null, 509);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$11(kotlin.jvm.internal.ALambdaS69S1000000_18 r4, java.lang.Object r5) {
        /*
            X.0Ssi r5 = (X.C739410Ssi) r5
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r4 = r4.s0
            if (r4 == 0) goto L1e
            com.ss.android.ugc.aweme.profile.model.User r0 = r5.LIZ
            java.lang.String r3 = r0.getNickname()
            if (r3 != 0) goto L15
            java.lang.String r3 = ""
        L15:
            r2 = 2
            r0 = 0
            r1 = 0
            boolean r0 = kotlin.text.StringsKt.contains$default(r4, r3, r1, r2, r0)
            if (r0 != 0) goto L1f
        L1e:
            r1 = 1
        L1f:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS69S1000000_18.invoke$11(kotlin.jvm.internal.ALambdaS69S1000000_18, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS69S1000000_18 aLambdaS69S1000000_18, Object obj) {
        AbstractC745520T6d it = (AbstractC745520T6d) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AsyncCompile | Event:[");
        sb.append(it);
        sb.append("] creationIdKey:");
        sb.append(aLambdaS69S1000000_18.s0);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS69S1000000_18 aLambdaS69S1000000_18, Object obj) {
        AbstractC745520T6d it = (AbstractC745520T6d) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AsyncCompile | Event:[");
        sb.append(it);
        sb.append("] creationIdKey:");
        sb.append(aLambdaS69S1000000_18.s0);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS69S1000000_18 aLambdaS69S1000000_18, Object obj) {
        Object objCreateFailure;
        SQLiteDatabase readDB = (SQLiteDatabase) obj;
        Intrinsics.checkNotNullParameter(readDB, "$this$readDB");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n                    SELECT * FROM ");
        DraftQueryComponent draftQueryComponent = DraftQueryComponent.LJFF;
        sb.append(draftQueryComponent.LJ().getTableName());
        sb.append(" \n                    WHERE video_path = '");
        sb.append(aLambdaS69S1000000_18.s0);
        sb.append("' \n                ");
        Object obj2 = null;
        try {
            Cursor cursorRawQuery = readDB.rawQuery(StringBuilderCache.release(sb), null);
            try {
                Intrinsics.checkNotNull(cursorRawQuery);
                if (C751240TSd.LIZIZ(cursorRawQuery) > 0 && C751240TSd.LIZJ(cursorRawQuery)) {
                    Intrinsics.checkNotNullParameter(cursorRawQuery, "<this>");
                    Object objNewInstance = draftQueryComponent.LJ.newInstance();
                    Intrinsics.checkNotNullExpressionValue(objNewInstance, "newInstance(...)");
                    BaseTableEntity baseTableEntity = (BaseTableEntity) objNewInstance;
                    baseTableEntity.resetByCursor(cursorRawQuery);
                    objCreateFailure = C0TQ7.LIZ((DraftEntity) baseTableEntity);
                } else {
                    objCreateFailure = null;
                }
                CloseableKt.closeFinally(cursorRawQuery, null);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.dr.dat1.co.DraftQueryComponent$queryDraft$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        th = th2;
                        CloseableKt.closeFinally(cursorRawQuery, th);
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = null;
                }
            }
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.t.dr.dat1.co.DraftQueryComponent$queryDraft$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th4);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1873isSuccessimpl(objCreateFailure);
        String str = aLambdaS69S1000000_18.s0;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            EcgTraceSpans.LIZ.LIZJ(str, "数据库v2", "查询草稿", thM1869exceptionOrNullimpl);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj2 = objCreateFailure;
        }
        return (AwemeDraft) obj2;
    }
}
