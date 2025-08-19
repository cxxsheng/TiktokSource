package kotlin.jvm.internal;

import X.AnonymousClass1258;
import X.C122J;
import X.C124W;
import X.C197349123c;
import X.C19770812Gx;
import X.C19770912Gy;
import X.C826900WPd;
import X.InterfaceC1162304Zu;
import X.InterfaceC197421125w;
import android.content.Context;
import android.content.DialogInterface;
import android.view.KeyEvent;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.comment.adapter.CommentReplyListAdapter;
import com.bytedance.android.gamecp.business.comment.data.CommentReplyDetail;
import com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel;
import com.bytedance.android.gamecp.business.comment.data.ReplyInfo;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.livesdkapi.minigame.IPushStream;
import com.bytedance.gamecp.cloudgame_impl.CloudGameLaunchCommon;
import com.bytedance.gamecp.cloudgame_impl.activity.CGAheadInitActivity;
import com.bytedance.gamecp.cloudgame_impl.dialog.CloudGameSimpleDialog;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGamePlayEventHelper;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.minigame.merge.bdp.service.live.LiveStreamProxyImpl;
import com.ss.android.ugc.aweme.update.UpdateManager;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes35.dex */
public class ALambdaS40S1101000_39 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static final Object invoke$5(ALambdaS40S1101000_39 aLambdaS40S1101000_39) {
        UpdateManager.LIZ.getClass();
        return new C19770912Gy(UpdateManager.LJII, aLambdaS40S1101000_39.i2, aLambdaS40S1101000_39.s0, (C19770812Gx) aLambdaS40S1101000_39.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS40S1101000_39 aLambdaS40S1101000_39) {
        Context context;
        AnonymousClass1258 anonymousClass1258 = ((CloudGamePlayEventHelper) aLambdaS40S1101000_39.l1).a;
        CloudGameDialogHelper cloudGameDialogHelper = anonymousClass1258.LJ;
        InterfaceC197421125w interfaceC197421125w = anonymousClass1258.LIZ;
        if (interfaceC197421125w != null) {
            context = interfaceC197421125w.context();
        } else {
            context = null;
        }
        cloudGameDialogHelper.LJIIZILJ(aLambdaS40S1101000_39.i2, context, aLambdaS40S1101000_39.s0, new ALambdaS870S0100000_39((CloudGamePlayEventHelper) aLambdaS40S1101000_39.l1, 238));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS40S1101000_39 r7) {
        /*
            java.lang.Object r3 = r7.l1
            com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper r3 = (com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper) r3
            X.1258 r0 = r3.a
            X.125w r5 = r0.LIZ
            if (r5 == 0) goto L5a
            com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason$Companion r6 = com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason.Companion
            int r2 = r7.i2
            java.lang.String r1 = r7.s0
            r3.getClass()
            r0 = 2016(0x7e0, float:2.825E-42)
            if (r2 != r0) goto L37
            if (r1 == 0) goto L37
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L2b
            r2.<init>(r1)     // Catch: java.lang.Exception -> L2b
            java.lang.String r1 = "sub_code"
            r0 = -1
            int r1 = r2.optInt(r1, r0)     // Catch: java.lang.Exception -> L2b
            r0 = 1
            if (r1 != r0) goto L37
            java.lang.String r3 = "anti_addiction_quit"
            goto L39
        L2b:
            r4 = move-exception
            java.lang.String r3 = "c.b.g.cl.h.clo25"
            java.lang.String r2 = "gerrea3fotra"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L37:
            java.lang.String r3 = "launch_fali_quit"
        L39:
            com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseStatus r2 = com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseStatus.FAIL
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "init fail(errorCode: "
            r1.append(r0)
            int r0 = r7.i2
            r1.append(r0)
            r0 = 41
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason r0 = r6.fromFail(r3, r2, r1, r0)
            r5.LJJIIZ(r0)
        L5a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS40S1101000_39.invoke$2(kotlin.jvm.internal.ALambdaS40S1101000_39):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS40S1101000_39 aLambdaS40S1101000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call showSeiMessage:type=");
        sb.append(aLambdaS40S1101000_39.i2);
        sb.append(", msg=");
        sb.append(aLambdaS40S1101000_39.s0);
        sb.append(", proxy=");
        sb.append(((LiveStreamProxyImpl) aLambdaS40S1101000_39.l1).LIZ);
        AppBrandLogger.i("GLive.host.stream", StringBuilderCache.release(sb));
        IPushStream iPushStream = ((LiveStreamProxyImpl) aLambdaS40S1101000_39.l1).LIZ;
        if (iPushStream != null) {
            iPushStream.showSeiMessage(LiveStreamProxyImpl.LIZ(aLambdaS40S1101000_39.i2), aLambdaS40S1101000_39.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS40S1101000_39 aLambdaS40S1101000_39) {
        String str;
        final CGAheadInitActivity cGAheadInitActivity = (CGAheadInitActivity) aLambdaS40S1101000_39.l1;
        int i = aLambdaS40S1101000_39.i2;
        String str2 = aLambdaS40S1101000_39.s0;
        CloudGameStartParam cloudGameStartParam = cGAheadInitActivity.d;
        if (cloudGameStartParam != null && (str = cloudGameStartParam.LIZLLL) != null) {
            Triple tripleLIZIZ = CloudGameLaunchCommon.LIZIZ(C197349123c.LIZ(str), i, str2);
            String str3 = (String) tripleLIZIZ.getFirst();
            String str4 = (String) tripleLIZIZ.getSecond();
            boolean zBooleanValue = ((Boolean) tripleLIZIZ.getThird()).booleanValue();
            final CloudGameSimpleDialog cloudGameSimpleDialog = new CloudGameSimpleDialog(cGAheadInitActivity);
            cloudGameSimpleDialog.setTitle(str3);
            cloudGameSimpleDialog.setDesc(str4);
            if (zBooleanValue) {
                cloudGameSimpleDialog.setMainBtn(C826900WPd.LJIIJ(R.string.__res_0x7f1134f6), new ALambdaS47S2200000_39(str, cloudGameSimpleDialog, cGAheadInitActivity, "launch_fail", 3));
            }
            cloudGameSimpleDialog.setSubBtn(C826900WPd.LJIIJ(R.string.__res_0x7f1134ab), new ALambdaS165S1200000_39(str, cloudGameSimpleDialog, cGAheadInitActivity, 16));
            cloudGameSimpleDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.123K
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i2, KeyEvent keyEvent) {
                    if (i2 != 4 || keyEvent == null || keyEvent.getAction() != 1) {
                        return false;
                    }
                    C122J.LIZIZ(cloudGameSimpleDialog);
                    cGAheadInitActivity.D();
                    return true;
                }
            });
            cloudGameSimpleDialog.setCanceledOnTouchOutside(false);
            C122J.LIZJ(cloudGameSimpleDialog);
            C124W c124wLIZ = C197349123c.LIZ(str);
            if (c124wLIZ != null) {
                c124wLIZ.f.LIZ.LJL("livesdk_cg_launch_fail_show", MapsKt__MapsKt.emptyMap());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS40S1101000_39 aLambdaS40S1101000_39) {
        String str;
        long j;
        String str2;
        GamePromoteCommentViewModel gamePromoteCommentViewModel;
        InterfaceC1162304Zu interfaceC1162304Zu;
        String str3;
        GamePromoteCommentViewModel gamePromoteCommentViewModel2;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        CommentReplyListAdapter commentReplyListAdapter = (CommentReplyListAdapter) aLambdaS40S1101000_39.l1;
        String str4 = aLambdaS40S1101000_39.s0;
        int i = aLambdaS40S1101000_39.i2;
        commentReplyListAdapter.getClass();
        ToastUtil.LIZIZ(C826900WPd.LJIIJ(R.string.__res_0x7f119820), 0);
        ArrayList<CommentReplyDetail> arrayList = commentReplyListAdapter.c;
        if (arrayList != 0) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(arrayList);
            if (((CommentReplyDetail) arrayList2.get(i)).a == 2) {
                arrayList.remove(i);
                commentReplyListAdapter.notifyDataSetChanged();
            } else {
                ReplyInfo replyInfo = ((CommentReplyDetail) arrayList2.get(i)).k;
                if (replyInfo != null) {
                    str = replyInfo.a;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, str4)) {
                    Object obj = arrayList2.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    CommentReplyDetail commentReplyDetail = (CommentReplyDetail) obj;
                    if (commentReplyDetail != null && commentReplyDetail.k != null) {
                        Iterator it = arrayList2.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        boolean z = false;
                        j = 0;
                        while (it.hasNext()) {
                            Object next = it.next();
                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                            CommentReplyDetail commentReplyDetail2 = (CommentReplyDetail) next;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("type : ");
                            sb.append(commentReplyDetail2.a);
                            sb.append(' ');
                            GameCPLogger.LIZJ("CommentReplyListAdapter", StringBuilderCache.release(sb));
                            if (Intrinsics.areEqual(commentReplyDetail2, commentReplyDetail)) {
                                GameCPLogger.LIZIZ("CommentReplyListAdapter", "cur");
                                z = true;
                            } else {
                                int i2 = commentReplyDetail2.a;
                                if (i2 == 3) {
                                    j = (-1) + commentReplyDetail2.c;
                                    commentReplyDetail2.c = j;
                                } else if (!z) {
                                    continue;
                                } else {
                                    if (i2 == 1 || i2 == 5) {
                                        break;
                                    }
                                    it.remove();
                                    GameCPLogger.LIZIZ("CommentReplyListAdapter", "remove");
                                }
                            }
                        }
                    } else {
                        j = 0;
                    }
                    arrayList2.remove(i);
                    arrayList.clear();
                    if (j > 0) {
                        commentReplyListAdapter.h.invoke(Long.valueOf(j));
                        arrayList.addAll(arrayList2);
                    } else {
                        arrayList.add(arrayList2.get(0));
                        CommentReplyDetail commentReplyDetail3 = new CommentReplyDetail();
                        commentReplyDetail3.a = 5;
                        commentReplyDetail3.d = false;
                        arrayList.add(commentReplyDetail3);
                    }
                    ReplyInfo replyInfo2 = commentReplyDetail.k;
                    if (replyInfo2 != null && (str3 = replyInfo2.a) != null && (gamePromoteCommentViewModel2 = commentReplyListAdapter.d) != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) gamePromoteCommentViewModel2.f5386t.LIZ(gamePromoteCommentViewModel2, GamePromoteCommentViewModel.N[4])) != null) {
                        interfaceC1162304Zu2.setValue(str3);
                    }
                    ReplyInfo replyInfo3 = commentReplyDetail.k;
                    if (replyInfo3 != null && (str2 = replyInfo3.b) != null && (gamePromoteCommentViewModel = commentReplyListAdapter.d) != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) gamePromoteCommentViewModel.u.LIZ(gamePromoteCommentViewModel, GamePromoteCommentViewModel.N[5])) != null) {
                        interfaceC1162304Zu.setValue(str2);
                    }
                    commentReplyListAdapter.notifyDataSetChanged();
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S1101000_39(CloudGamePlayEventHelper cloudGamePlayEventHelper, int i, String str, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = cloudGamePlayEventHelper;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S1101000_39(CommentReplyListAdapter commentReplyListAdapter, String str, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = commentReplyListAdapter;
        this.s0 = str;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S1101000_39(CGAheadInitActivity cGAheadInitActivity, int i, String str, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = cGAheadInitActivity;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S1101000_39(CloudGameDialogHelper cloudGameDialogHelper, int i, String str, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = cloudGameDialogHelper;
        this.i2 = i;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S1101000_39(int i, String str, C19770812Gx c19770812Gx, int i2) {
        super(0);
        this.$t = i2;
        this.i2 = i;
        this.s0 = str;
        this.l1 = c19770812Gx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S1101000_39(int i, String str, LiveStreamProxyImpl liveStreamProxyImpl, int i2) {
        super(0);
        this.$t = i2;
        this.i2 = i;
        this.s0 = str;
        this.l1 = liveStreamProxyImpl;
    }
}
