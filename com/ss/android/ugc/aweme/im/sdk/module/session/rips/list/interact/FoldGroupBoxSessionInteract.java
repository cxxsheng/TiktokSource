package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact;

import X.AbstractC1861480yQp;
import X.AnonymousClass1591;
import X.C1740710vI2;
import X.C1754050vdY;
import X.C1837890xom;
import X.C1857660yKf;
import X.C1859550yNi;
import X.C1859600yNn;
import X.C1859610yNo;
import X.C1859620yNp;
import X.C1859770yO4;
import X.C1859830yOA;
import X.C1860180yOj;
import X.C1860220yOn;
import X.C1860750yPe;
import X.C1860780yPh;
import X.C1866560yZ1;
import X.C20433614qh;
import X.InterfaceC1857730yKm;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.FoldGroupBox;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMClearMsgExp;
import com.ss.android.ugc.aweme.im.sdk.module.session.fold.FoldListActivity;
import com.ss.android.ugc.aweme.im.service.rips.ContentState;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS125S0201000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class FoldGroupBoxSessionInteract extends AbstractC1861480yQp {
    public static final C1859770yO4 s = new Object() { // from class: X.0yO4
    };
    public final FoldGroupBox l;

    /* renamed from: m, reason: collision with root package name */
    public final String f10754m;
    public long n;
    public final Conversation o;
    public final Message p;
    public final Lazy q;
    public int r;

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final InterfaceC1857730yKm LJII() {
        String strLJI;
        Conversation conversation;
        String str = this.a;
        int i = this.b;
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11498e);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ContentState contentState = (ContentState) this.q.getValue();
        AppImageUri appImageUri = AppImageUri.parse(R.drawable.im_session_fold);
        if (IMClearMsgExp.LIZ() && (conversation = this.o) != null) {
            strLJI = C1859550yNi.LJ(conversation, ((ContentState) this.q.getValue()).LIZIZ());
        } else {
            strLJI = C1859550yNi.LJI(this.h, ((ContentState) this.q.getValue()).LIZIZ());
        }
        return new C1857660yKf(str, i, string, appImageUri, contentState, strLJI, new UnreadState(this.r, UnreadState.UnreadStyle.Dot, 0, 0), new C1860750yPe(false, false, null, null), null, new Function5<View, View, Integer, Integer, Map<String, ? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.FoldGroupBoxSessionInteract$buildUIState$1
            {
                super(5);
            }

            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(View view, View view2, Integer num, Integer num2, Map<String, ? extends String> map) {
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
                    if (iIntValue2 != 1 && iIntValue2 != 2) {
                        if (iIntValue2 == 5) {
                            FoldGroupBoxSessionInteract foldGroupBoxSessionInteract = this.this$0;
                            Context context = view3.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            foldGroupBoxSessionInteract.LJIJJLI(context, true);
                        }
                    } else {
                        this.this$0.getClass();
                        FoldGroupBoxSessionInteract foldGroupBoxSessionInteract2 = this.this$0;
                        AnonymousClass1591 anonymousClass1591 = foldGroupBoxSessionInteract2.j;
                        if (anonymousClass1591 != null) {
                            UnreadState unreadStateLIZIZ = foldGroupBoxSessionInteract2.LJIIJ().LIZIZ();
                            if (unreadStateLIZIZ != null) {
                                iLIZLLL = unreadStateLIZIZ.LIZLLL();
                            } else {
                                iLIZLLL = 0;
                            }
                            anonymousClass1591.LIZJ(new C1859600yNn((String) null, -1, iIntValue, (String) null, (String) null, iLIZLLL, "fold_group", false, "0", (String) null, this.this$0.LJIIIZ(), this.this$0.LJIJI(), (String) null, (String) null, (Map) extraParam, (String) null, 91264));
                        }
                        Bundle bundle = new Bundle();
                        FoldGroupBoxSessionInteract foldGroupBoxSessionInteract3 = this.this$0;
                        Context context2 = view3.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        foldGroupBoxSessionInteract3.getClass();
                        Bundle bundle2 = new Bundle();
                        bundle2.putAll(bundle);
                        Intent intent = new Intent(context2, (Class<?>) FoldListActivity.class);
                        intent.putExtras(bundle2);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context2, intent);
                        FoldGroupBoxSessionInteract foldGroupBoxSessionInteract4 = this.this$0;
                        long j = foldGroupBoxSessionInteract4.h;
                        if (j > foldGroupBoxSessionInteract4.n) {
                            foldGroupBoxSessionInteract4.n = j;
                            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                            c1754050vdYLJ.LIZ.storeLong("fold_box_read_time", foldGroupBoxSessionInteract4.h);
                        }
                        this.this$0.r = 0;
                        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
                        traceLog.LIZIZ("FoldGroupBoxSession_Click", true);
                        C1859830yOA c1859830yOALJIIIIZZ = C1859830yOA.LJIIIIZZ();
                        FoldGroupBoxSessionInteract foldGroupBoxSessionInteract5 = this.this$0;
                        c1859830yOALJIIIIZZ.getClass();
                        C1859830yOA.LJIIL(foldGroupBoxSessionInteract5, traceLog);
                    }
                } else {
                    FoldGroupBoxSessionInteract foldGroupBoxSessionInteract6 = this.this$0;
                    Context context3 = view3.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    foldGroupBoxSessionInteract6.getClass();
                    C1866560yZ1 c1866560yZ1 = C1866560yZ1.LIZ;
                    String string2 = context3.getString(R.string.__res_0x7f11465f);
                    ALambdaS125S0201000_36 aLambdaS125S0201000_36 = new ALambdaS125S0201000_36(context3, iIntValue, foldGroupBoxSessionInteract6, 8);
                    c1866560yZ1.getClass();
                    C1866560yZ1.LIZ(R.drawable.__res_0x7f082856, string2, false, aLambdaS125S0201000_36);
                    C1866560yZ1.LJI(ActivityStack.getTopActivity());
                    C1859610yNo.LIZJ(new C1859620yNp("chat_cell_quick_access_toolbar", "long_press", "fold_group", "", "陌生人消息", "message", "", false, true, 1536));
                }
                return Unit.INSTANCE;
            }
        }, "", "", new C1860780yPh("", 0, 0.0f, ""), true, false, false, new C1860180yOj(0, 0, (String) null, (String) null, 31), -1, null, false, null);
    }

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final void LJIILLIIL(C1860220yOn mobContext) {
        int iLIZLLL;
        Intrinsics.checkNotNullParameter(mobContext, "mobContext");
        UnreadState unreadStateLIZIZ = LJIIJ().LIZIZ();
        if (unreadStateLIZIZ != null) {
            iLIZLLL = unreadStateLIZIZ.LIZLLL();
        } else {
            iLIZLLL = 0;
        }
        mobContext.LIZJ.LIZIZ(new C1859600yNn((String) null, -1, this.g, (String) null, this.a, iLIZLLL, "fold_group", false, (String) null, (String) null, 1, mobContext.LIZLLL, mobContext.LJ, (String) null, (Map) null, (String) null, 83712));
    }

    public final void LJIJJLI(Context context, boolean z) {
        C1837890xom.LIZ().getClass();
        C20433614qh.LJIIIZ().deleteBox();
        C1859610yNo.LIZJ(new C1859620yNp("chat_disappear_click", "long_press", "fold_group", "", "", "message", "", false, true, 1536));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FoldGroupBoxSessionInteract(com.bytedance.im.core.model.FoldGroupBox r21, java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.FoldGroupBoxSessionInteract.<init>(com.bytedance.im.core.model.FoldGroupBox, java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final void LJIILIIL(RecyclerView.ViewHolder vh, int i, C1860220yOn mobContext) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(mobContext, "mobContext");
        super.LJIILIIL(vh, i, mobContext);
    }

    @JvmStatic
    public static final void LJIL(FoldGroupBox foldBox, Conversation conversation, int i) {
        Intrinsics.checkNotNullParameter(foldBox, "foldBox");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        NoticeSessionUtilsKt.LIZJ("FoldGroupBoxSessionInteract_updateSessionData", new ALambdaS125S0201000_36(foldBox, conversation, i, 7), true);
    }
}
