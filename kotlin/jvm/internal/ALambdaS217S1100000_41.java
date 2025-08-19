package kotlin.jvm.internal;

import X.C14W9;
import X.C20329214Zr;
import X.C20332614aP;
import X.C20484914yy;
import X.InterfaceC20414614nd;
import android.util.Log;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.exp.ImSdkDeleteConversationOptAB;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMConversationDaoSplitDelegate;
import com.bytedance.im.core.live.BoxManager;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.utils.DeleteConversationUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.v4.presistence.AppDatabaseV4;
import com.bytedance.sync.v4.presistence.DBServiceImplV4;
import com.ss.android.ugc.aweme.feed.mensa.config.JxTailLayoutOpt;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS217S1100000_41;

/* loaded from: classes37.dex */
public class ALambdaS217S1100000_41 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS217S1100000_41(String str, FrameLayout frameLayout, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = frameLayout;
    }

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
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS217S1100000_41 aLambdaS217S1100000_41) {
        SDKManager.a.LJIIJ(aLambdaS217S1100000_41.s0, (IMEnum.LoginSdkSource) aLambdaS217S1100000_41.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS217S1100000_41 aLambdaS217S1100000_41) {
        return ((InterfaceC20414614nd) aLambdaS217S1100000_41.l1).LIZ(aLambdaS217S1100000_41.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS217S1100000_41 aLambdaS217S1100000_41) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChainRecordCallback btm=");
        sb.append(aLambdaS217S1100000_41.s0);
        sb.append(" content=");
        sb.append((C14W9) aLambdaS217S1100000_41.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS217S1100000_41 aLambdaS217S1100000_41) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChainRecordCallback btm=");
        sb.append(aLambdaS217S1100000_41.s0);
        sb.append(" snapshot=");
        sb.append((C14W9) aLambdaS217S1100000_41.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS217S1100000_41 aLambdaS217S1100000_41) {
        C20484914yy c20484914yy = C20484914yy.B;
        String str = aLambdaS217S1100000_41.s0;
        FrameLayout frameLayout = (FrameLayout) aLambdaS217S1100000_41.l1;
        c20484914yy.getClass();
        C20484914yy.LJJIFFI(str, frameLayout);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS217S1100000_41 aLambdaS217S1100000_41) {
        return Boolean.valueOf(((IMConversationDaoSplitDelegate) aLambdaS217S1100000_41.l1).s3().forceDeleteAllMsg(aLambdaS217S1100000_41.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS217S1100000_41 aLambdaS217S1100000_41) {
        return ((BoxManager) aLambdaS217S1100000_41.l1).getIMConversationDaoDelegate().getConversation(((BoxManager) aLambdaS217S1100000_41.l1).getIMConversationCoreDaoDelegate().getConsultConversationId(aLambdaS217S1100000_41.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS217S1100000_41 aLambdaS217S1100000_41) {
        return Long.valueOf(((BoxManager) aLambdaS217S1100000_41.l1).getIMConversationDaoDelegate().getConversationUnreadCount(((BoxManager) aLambdaS217S1100000_41.l1).getIMConversationCoreDaoDelegate().getConsultConversationId(aLambdaS217S1100000_41.s0)));
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS217S1100000_41 aLambdaS217S1100000_41) {
        if (JxTailLayoutOpt.LIZ()) {
            TextView textView = (TextView) aLambdaS217S1100000_41.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" · ");
            sb.append(aLambdaS217S1100000_41.s0);
            sb.append(' ');
            textView.setText(StringBuilderCache.release(sb));
        } else {
            TextView textView2 = (TextView) aLambdaS217S1100000_41.l1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" · ");
            sb2.append(aLambdaS217S1100000_41.s0);
            textView2.setText(StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS217S1100000_41 aLambdaS217S1100000_41) {
        try {
            AppDatabaseV4 appDatabaseV4LJLJJLL = ((DBServiceImplV4) aLambdaS217S1100000_41.l1).LJLJJLL();
            final DBServiceImplV4 dBServiceImplV4 = (DBServiceImplV4) aLambdaS217S1100000_41.l1;
            final String str = aLambdaS217S1100000_41.s0;
            return (Boolean) appDatabaseV4LJLJJLL.runInTransaction(new Callable() { // from class: X.14bA
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return ALambdaS217S1100000_41.m3125lambda$semisugar$invoke$lambda0$0$0(dBServiceImplV4, str);
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sy.v4.presistence.DBServiceImplV4$deleteLocalData$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C20332614aP.LIZIZ(Intrinsics.stringPlus(((DBServiceImplV4) aLambdaS217S1100000_41.l1).b, Log.getStackTraceString(e)));
            C20329214Zr.LIZJ().ensureNotReachHere(e, Intrinsics.stringPlus("error when delete ", aLambdaS217S1100000_41.s0));
            return Boolean.FALSE;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS217S1100000_41 aLambdaS217S1100000_41) {
        boolean zDeleteConversation = ((IMConversationDaoSplitDelegate) aLambdaS217S1100000_41.l1).n3().deleteConversation(aLambdaS217S1100000_41.s0);
        if (zDeleteConversation) {
            ((IMConversationDaoSplitDelegate) aLambdaS217S1100000_41.l1).getIMConversationMemberDaoDelegate().deleteConversation(aLambdaS217S1100000_41.s0);
            ((IMConversationDaoSplitDelegate) aLambdaS217S1100000_41.l1).getGroupMemberHelper().i3(aLambdaS217S1100000_41.s0);
            ((IMConversationDaoSplitDelegate) aLambdaS217S1100000_41.l1).p3().deleteConversation(aLambdaS217S1100000_41.s0);
            ((IMConversationDaoSplitDelegate) aLambdaS217S1100000_41.l1).q3().delete(aLambdaS217S1100000_41.s0);
            ((IMConversationDaoSplitDelegate) aLambdaS217S1100000_41.l1).getIMConversationCoreDaoDelegate().delete(aLambdaS217S1100000_41.s0);
        }
        return Boolean.valueOf(zDeleteConversation);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS217S1100000_41 aLambdaS217S1100000_41) {
        DeleteConversationUtil deleteConversationUtil = (DeleteConversationUtil) aLambdaS217S1100000_41.l1;
        String str = aLambdaS217S1100000_41.s0;
        deleteConversationUtil.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePendingDeleteConvMsgInner convId=");
        sb.append(str);
        deleteConversationUtil.logi("DeleteConversationUtil", StringBuilderCache.release(sb));
        long jB3 = deleteConversationUtil.getSPUtils().B3(str);
        IMSdkContext context = deleteConversationUtil.imSdkContext;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!deleteConversationUtil.getIMMsgDaoDelegate().LJJJI(ImSdkDeleteConversationOptAB.LIZ(context).LIZLLL(), jB3, str) && !deleteConversationUtil.getIMMsgDaoDelegate().LJJJZ(jB3, str)) {
            DeleteConversationUtil.PendingDeleteConvMsgManager pendingDeleteConvMsgManagerL3 = deleteConversationUtil.l3();
            pendingDeleteConvMsgManagerL3.remove(str);
            pendingDeleteConvMsgManagerL3.k3();
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS217S1100000_41 aLambdaS217S1100000_41) {
        DeleteConversationUtil deleteConversationUtil = (DeleteConversationUtil) aLambdaS217S1100000_41.l1;
        String str = aLambdaS217S1100000_41.s0;
        deleteConversationUtil.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePendingDeleteThreadInner threadI=");
        sb.append(str);
        deleteConversationUtil.logi("DeleteConversationUtil", StringBuilderCache.release(sb));
        boolean z = false;
        Conversation conversation = deleteConversationUtil.getIMConversationDaoDelegate().getConversation(str, false);
        boolean z2 = true;
        if (conversation == null) {
            deleteConversationUtil.logi("DeleteConversationUtil", "handlePendingDeleteThreadInner thread is null");
        } else if (deleteConversationUtil.getIMMsgDaoDelegate().B("", conversation.getRootMessageClientId())) {
            deleteConversationUtil.logi("DeleteConversationUtil", "handlePendingDeleteThreadInner root msg exists");
        } else {
            if (deleteConversationUtil.i3(CollectionsKt__CollectionsJVMKt.listOf(str)) || !deleteConversationUtil.getIMConversationDaoDelegate().hasLocalConversation(str)) {
                z = true;
                DeleteConversationUtil.PendingDeleteThreadManager pendingDeleteThreadManagerM3 = deleteConversationUtil.m3();
                pendingDeleteThreadManagerM3.remove(str);
                pendingDeleteThreadManagerM3.k3();
            }
            z2 = z;
        }
        return Boolean.valueOf(z2);
    }

    /* renamed from: lambda$semisugar$invoke$lambda-0$0$0, reason: not valid java name */
    public static Boolean m3125lambda$semisugar$invoke$lambda0$0$0(DBServiceImplV4 this$0, String syncId) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(syncId, "$syncId");
        this$0.LJLJLJ().LIZJ(syncId);
        this$0.LJLJLJ().LJIIIIZZ(syncId);
        this$0.LJJJIL().LJ(syncId);
        return Boolean.TRUE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS217S1100000_41(DBServiceImplV4 dBServiceImplV4, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = dBServiceImplV4;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS217S1100000_41(IMConversationDaoSplitDelegate iMConversationDaoSplitDelegate, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = iMConversationDaoSplitDelegate;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS217S1100000_41(InterfaceC20414614nd interfaceC20414614nd, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC20414614nd;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS217S1100000_41(BoxManager boxManager, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = boxManager;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS217S1100000_41(DeleteConversationUtil deleteConversationUtil, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = deleteConversationUtil;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS217S1100000_41(TextView textView, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = textView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS217S1100000_41(String str, IMEnum.LoginSdkSource loginSdkSource, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = loginSdkSource;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS217S1100000_41(String str, C14W9 c14w9, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = c14w9;
    }
}
