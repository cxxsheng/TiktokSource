package kotlin.jvm.internal;

import X.AbstractC20457614uZ;
import X.AnonymousClass1561;
import X.AnonymousClass1576;
import X.AnonymousClass1584;
import X.C0E4D;
import X.C1484260ocP;
import X.C1497905mw;
import X.C14P5;
import X.C14QH;
import X.C14UU;
import X.C14UX;
import X.C155P;
import X.C15AF;
import X.C15AX;
import X.C1710510uVK;
import X.C1748690vUu;
import X.C1859830yOA;
import X.C1863180yTZ;
import X.C20314914Ue;
import X.C20315014Uf;
import X.C20315214Uh;
import X.C20326414Yp;
import X.C20399714lE;
import X.C20437814rN;
import X.C20437914rO;
import X.C20460314v0;
import X.C20461914vG;
import X.C20463514vW;
import X.C205048155f;
import X.C205049155g;
import X.C205057155o;
import X.C205079156k;
import X.C205139158s;
import X.C21059086s;
import X.C574730MZg;
import X.C969810bEe;
import X.InterfaceC1094210eTI;
import X.InterfaceC20437614rL;
import android.app.Dialog;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LifecycleOwner;
import com.aweme.im.platform.host.basic.performance.log.IMTaskLog;
import com.bytedance.android.ec.core.address.AddressSDK;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.initialize.IWTOTask;
import com.bytedance.android.livesdkapi.test.HandleResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.im.core.api.model.RebootMiscModel;
import com.bytedance.ies.im.core.core.TokenManager;
import com.bytedance.ies.im.core.exp.RebootMiscDowngradeSettings;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.customer_box.db.dao.CSBConversationDao;
import com.bytedance.im.core.customer_box.db.dao.CSBMsgDao;
import com.bytedance.im.core.db.model.ConversationSubInfo;
import com.bytedance.im.core.internal.task.db.DbMonitorTask;
import com.bytedance.im.core.model.Attachment;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.stage.ActivityStageBean;
import com.bytedance.ug.sdk.luckydog.api.stage.IActivityStatusListener;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.IMAccountDataManager;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.service.HubbleUGLandingImpl;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterPriseChangeKeva;
import com.ss.android.ugc.aweme.im.sdk.core.registry.IMTemplateManager;
import com.ss.android.ugc.aweme.im.sdk.core.task2.PreloadTaskHelp;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.SubscriptionBoxSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription.DataSource;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription.SubscriptionArticle;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription.SubscriptionCard;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription.SubscriptionMessageManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.subscription.SubscriptionMessageRepo;
import com.ss.android.ugc.aweme.im.sdk.module.subscription.SubscriptionCardUIModel;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.location.permission.PermissionCheckResultKeeper;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import com.ss.android.ugc.aweme.notification.general.view.rips.state.LoadingState;
import com.ss.android.ugc.aweme.notification.session.storage.GeneralNoticeDiskCache;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.monitor.NoticeLatencyMonitor;
import com.ss.android.ugc.aweme.specact.f2.GlobalPopupManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.ugc.aweme.FriendRecommendLabelUserStruct;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class AFLambdaS399S0000000_41 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(98);
    public final int $t;

    public static AFLambdaS399S0000000_41 get$arr$(int i) {
        AFLambdaS399S0000000_41 aFLambdaS399S0000000_41 = (AFLambdaS399S0000000_41) arr$.get(i);
        if (aFLambdaS399S0000000_41 != null) {
            return aFLambdaS399S0000000_41;
        }
        arr$.compareAndSet(i, null, new AFLambdaS399S0000000_41(i));
        return (AFLambdaS399S0000000_41) arr$.get(i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        return aFLambdaS399S0000000_41.invoke$0((String) obj);
    }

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
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            case 64:
                return invoke$64(this, obj);
            case 65:
                return invoke$65(this, obj);
            case 66:
                return invoke$66(this, obj);
            case 67:
                return invoke$67(this, obj);
            case 68:
                return invoke$68(this, obj);
            case 69:
                return invoke$69(this, obj);
            case 70:
                return invoke$70(this, obj);
            case 71:
                return invoke$71(this, obj);
            case 72:
                return invoke$72(this, obj);
            case 73:
                return invoke$73(this, obj);
            case 74:
                return invoke$74(this, obj);
            case 75:
                return invoke$75(this, obj);
            case 76:
                return invoke$76(this, obj);
            case 77:
                return invoke$77(this, obj);
            case 78:
                return invoke$78(this, obj);
            case 79:
                return invoke$79(this, obj);
            case 80:
                return invoke$80(this, obj);
            case 81:
                return invoke$81(this, obj);
            case 82:
                return invoke$82(this, obj);
            case 83:
                return invoke$83(this, obj);
            case 84:
                return invoke$84(this, obj);
            case 85:
                return invoke$85(this, obj);
            case 86:
                return invoke$86(this, obj);
            case 87:
                return invoke$87(this, obj);
            case 88:
                return invoke$88(this, obj);
            case 89:
                return invoke$89(this, obj);
            case 90:
                return invoke$90(this, obj);
            case 91:
                return invoke$91(this, obj);
            case 92:
                return invoke$92(this, obj);
            case 93:
                return invoke$93(this, obj);
            case 94:
                return invoke$94(this, obj);
            case 95:
                return invoke$95(this, obj);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj);
            case 97:
                return invoke$97(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS399S0000000_41(int i) {
        super(1);
        this.$t = i;
    }

    public final String invoke$0(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('-');
        sb.append(C20326414Yp.LIZ.get());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        ((Number) obj).intValue();
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        String msg = (String) obj;
        Intrinsics.checkNotNullParameter(msg, "msg");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(it instanceof C0E4D);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        InterfaceC20437614rL it = (InterfaceC20437614rL) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onIMClientLogin();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        InterfaceC20437614rL it = (InterfaceC20437614rL) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        Attachment attachment = (Attachment) obj;
        Intrinsics.checkNotNullParameter(attachment, "attachment");
        return attachment.getMsgUuid();
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        DbMonitorTask it = (DbMonitorTask) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        ((C20314914Ue) obj).getClass();
        return new C14UU("key_type", "ree_ecdh_hmac");
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        ConversationSubInfo conversationSubInfo = (ConversationSubInfo) obj;
        Intrinsics.checkNotNull(conversationSubInfo);
        return new C20399714lE(conversationSubInfo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        Dialog it = (Dialog) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        Dialog it = (Dialog) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        FriendRecommendLabelUserStruct it = (FriendRecommendLabelUserStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.recommendTime);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        ((Boolean) obj).booleanValue();
        Keva keva = EnterPriseChangeKeva.LIZ;
        EnterPriseChangeKeva.LIZIZ(EnterPriseChangeKeva.ExitMethod.CLOSE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        C1484260ocP.LIZIZ("AnnounceAcbVM", "REQUEST ERROR", false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        IMLog.i("SubscriptionMessageMG", ((C205048155f) obj).LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        C205048155f it = (C205048155f) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C205049155g.LIZ(DataSource.NETWORK, it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        C205048155f it = (C205048155f) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C205049155g.LIZ(DataSource.NETWORK, it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        C205079156k it = (C205079156k) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return String.valueOf(it.LIZ());
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        return Boolean.valueOf(!((IWTOTask) obj).isEffective());
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        SharePackage newSharePackage = (SharePackage) obj;
        Intrinsics.checkNotNullParameter(newSharePackage, "newSharePackage");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        SharePackage newSharePackage = (SharePackage) obj;
        Intrinsics.checkNotNullParameter(newSharePackage, "newSharePackage");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        Dialog it = (Dialog) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        Dialog it = (Dialog) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        Dialog it = (Dialog) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        Dialog it = (Dialog) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        Dialog it = (Dialog) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        Dialog it = (Dialog) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        Intrinsics.checkNotNullParameter((InterfaceC1094210eTI) obj, "<unused var>");
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        Intrinsics.reifiedOperationMarker(3, "R");
        return Boolean.valueOf(obj instanceof Object);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            SDKManager sDKManager = SDKManager.a;
            SDKManager.o.onAppEnterBackground();
        } else {
            SDKManager sDKManager2 = SDKManager.a;
            SDKManager.o.onAppEnterForeground();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        String string;
        FriendRecommendLabelUserStruct it = (FriendRecommendLabelUserStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RelationLabelUser relationLabelUser = it.user;
        if (relationLabelUser != null && (string = Long.valueOf(relationLabelUser.getUid()).toString()) != null) {
            return string;
        }
        return "null";
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        Long lValueOf;
        RelationLabelUser relationLabelUser = ((FriendRecommendLabelUserStruct) obj).user;
        if (relationLabelUser != null) {
            lValueOf = Long.valueOf(relationLabelUser.getUid());
        } else {
            lValueOf = null;
        }
        return String.valueOf(lValueOf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        Long lValueOf;
        RelationLabelUser relationLabelUser = ((FriendRecommendLabelUserStruct) obj).user;
        if (relationLabelUser != null) {
            lValueOf = Long.valueOf(relationLabelUser.getUid());
        } else {
            lValueOf = null;
        }
        return String.valueOf(lValueOf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        ToastUtil.centerToast("提交失败");
        C1484260ocP.LIZIZ("AnnounceAcbVM", String.valueOf(((Throwable) obj).getMessage()), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        String string;
        FriendRecommendLabelUserStruct it = (FriendRecommendLabelUserStruct) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        RelationLabelUser relationLabelUser = it.user;
        if (relationLabelUser != null && (string = Long.valueOf(relationLabelUser.getUid()).toString()) != null) {
            return string;
        }
        return "";
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        if (Intrinsics.areEqual((String) obj, "handleVisibilityChanged") || !C205057155o.LIZ) {
            Keva keva = EnterPriseChangeKeva.LIZ;
            EnterPriseChangeKeva.LIZIZ(EnterPriseChangeKeva.ExitMethod.SHOW);
        }
        C205057155o.LIZ = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!PreloadTaskHelp.LIZIZ) {
            PreloadTaskHelp.LIZJ();
            IMTemplateManager.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        IMLog2.LIZLLL(IMModuleTag.LAUNCH, "executePreloadWorkV1(): error", error);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        IMLog2.LIZLLL(IMModuleTag.LAUNCH, "preloadOtherWorkAsync(): error", error);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        C969810bEe setState = (C969810bEe) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C969810bEe(false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        C969810bEe setState = (C969810bEe) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        setState.getClass();
        return new C969810bEe(true);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        boolean z;
        C205048155f rsp = (C205048155f) obj;
        Intrinsics.checkNotNullParameter(rsp, "rsp");
        if (rsp.LJI() == 0 && C1748690vUu.LIZIZ(rsp.LIZJ())) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        Object[] results = (Object[]) obj;
        Intrinsics.checkNotNullParameter(results, "results");
        C1484260ocP.LIZLLL("AnnounceAcbVM", "SEND RESULTS", false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        Boolean bool = (Boolean) obj;
        PermissionCheckResultKeeper.LIZIZ.set(new C14P5(0));
        Intrinsics.checkNotNull(bool);
        PermissionCheckResultKeeper.LIZJ = bool.booleanValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        C15AF setState = (C15AF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C15AF.LIZ(setState, LoadingState.ShowLoadMoreError, null, null, null, null, false, null, null, 254);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        C15AF setState = (C15AF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C15AF.LIZ(setState, LoadingState.ShowLoadError, null, null, null, null, false, null, null, 254);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        C15AF setState = (C15AF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C15AF.LIZ(setState, null, null, null, null, null, false, null, null, 239);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        C15AF setState = (C15AF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C15AF.LIZ(setState, LoadingState.LOAD_EMPTY, null, null, null, null, false, null, null, 254);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        C15AF setState = (C15AF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C15AF.LIZ(setState, LoadingState.RESET, null, null, null, null, false, null, null, 254);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        C15AF setState = (C15AF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C15AF.LIZ(setState, LoadingState.ShowLoadMoreLoading, null, null, null, null, false, null, null, 254);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        C15AF setState = (C15AF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C15AF.LIZ(setState, null, null, null, null, null, false, null, null, 239);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        C15AF setState = (C15AF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C15AF.LIZ(setState, LoadingState.RESET, null, null, null, null, false, null, null, 254);
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        C15AF setState = (C15AF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C15AF.LIZ(setState, null, null, null, null, null, true, null, null, 223);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        C15AF setState = (C15AF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C15AF.LIZ(setState, LoadingState.NET_ERROR, null, null, null, null, false, null, null, 254);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        C15AF setState = (C15AF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C15AF.LIZ(setState, null, null, null, null, null, false, null, null, 239);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        C15AF setState = (C15AF) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C15AF.LIZ(setState, null, null, null, null, setState.e, false, 0, null, 175);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        AnonymousClass1561 it = (AnonymousClass1561) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<BaseNotice> listLJIIL = it.LJIIL();
        boolean z = false;
        if (listLJIIL != null && listLJIIL.size() == 0) {
            z = true;
        }
        return Boolean.valueOf(!z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        C20460314v0 it = (C20460314v0) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Set<Integer> set = GeneralNoticeDiskCache.LIZIZ;
        return Boolean.valueOf(!GeneralNoticeDiskCache.Companion.LIZIZ(it.LIZ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        AnonymousClass1561 it = (AnonymousClass1561) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Set<Integer> set = GeneralNoticeDiskCache.LIZIZ;
        return Boolean.valueOf(!GeneralNoticeDiskCache.Companion.LIZIZ(it.LJ()));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$75(kotlin.jvm.internal.AFLambdaS399S0000000_41 r0, java.lang.Object r1) {
        /*
            X.1561 r1 = (X.AnonymousClass1561) r1
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r0 = com.ss.android.ugc.aweme.experiment.InvalidNoticeFixSetting.LIZ()
            if (r0 == 0) goto L1b
            java.util.Set<java.lang.Integer> r0 = com.ss.android.ugc.aweme.notification.session.storage.GeneralNoticeDiskCache.LIZIZ
            boolean r0 = com.ss.android.ugc.aweme.notification.session.storage.GeneralNoticeDiskCache.Companion.LIZJ(r1)
            if (r0 == 0) goto L1b
            r0 = 0
        L16:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L1b:
            r0 = 1
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS399S0000000_41.invoke$75(kotlin.jvm.internal.AFLambdaS399S0000000_41, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        HandleResult it = (HandleResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.getSuccess()) {
            ToastUtil.centerToast(it.getMessage());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        C15AX setState = (C15AX) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        boolean z = setState.LIZIZ;
        int i = setState.LIZJ;
        setState.getClass();
        return new C15AX("互动消息", z, i);
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        C15AX setState = (C15AX) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        String title = setState.LIZ;
        boolean z = setState.LIZIZ;
        setState.getClass();
        Intrinsics.checkNotNullParameter(title, "title");
        return new C15AX(title, z, -1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        AddressSDK.LJ("init error", th, 4);
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        C155P.LIZ(1001, "SDK_INIT_ERROR", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("detail", message)));
        Intrinsics.checkNotNull(th);
        ECExceptionMonitor.ensureNotReachHere(th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        CSBConversationDao.DBCSBConversationColumn it = (CSBConversationDao.DBCSBConversationColumn) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it.getKey());
        sb.append(' ');
        sb.append(it.getTypeAndConstraint());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        CSBMsgDao.DBCSBMsgColumn it = (CSBMsgDao.DBCSBMsgColumn) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it.getKey());
        sb.append(' ');
        sb.append(it.getTypeAndConstraint());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        String str;
        Boolean bool = (Boolean) obj;
        if (bool.booleanValue()) {
            HubbleUGLandingImpl.isAlreadyEnterBackground = true;
        }
        C14QH c14qh = HubbleUGLandingImpl.Companion;
        if (bool.booleanValue()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        HubbleUGLandingImpl.enterBackgroundStatus = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterBackground=");
        sb.append(bool);
        ALog.d("IUGLandingService", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        HashSet<IMEnum.ConversationChangeReason> hashSet;
        HashSet<IMEnum.ConversationChangeReason> hashSet2;
        String conversationId;
        C1710510uVK c1710510uVK = (C1710510uVK) obj;
        UpdateConversationInfo updateConversationInfo = c1710510uVK.LIZIZ;
        if (updateConversationInfo != null && (((hashSet = updateConversationInfo.LJFF) != null && hashSet.contains(IMEnum.ConversationChangeReason.SETTING_INFO_CHANGE)) || ((hashSet2 = updateConversationInfo.LJFF) != null && hashSet2.contains(IMEnum.ConversationChangeReason.REFRESH_ALL)))) {
            Conversation conversation = c1710510uVK.LIZ;
            if (conversation != null) {
                conversationId = conversation.getConversationId();
            } else {
                conversationId = null;
            }
            EventBusWrapper.post(new C574730MZg(conversationId));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        Integer it = (Integer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!PreloadTaskHelp.LIZIZ) {
            if (IMTaskLog.LIZ) {
                IMTaskLog.LIZ("other preload work execute");
            }
            PreloadTaskHelp.LIZJ();
            ((AbstractC20457614uZ) IMTemplateManager.LIZIZ.getValue()).run();
            ((AbstractC20457614uZ) IMTemplateManager.LIZJ.getValue()).run();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        NoticeCount it = (NoticeCount) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("group(");
        sb.append(it.getGroup());
        sb.append(")=");
        sb.append(it.getCount());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        AnonymousClass1576 it = (AnonymousClass1576) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("followTabChannel(");
        sb.append(it.LIZIZ());
        sb.append(")=");
        sb.append(it.LIZ());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        NoticeCount it = (NoticeCount) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("group(");
        sb.append(it.getGroup());
        sb.append(")=");
        sb.append(it.getCount());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        HandleResult it = (HandleResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.getSuccess()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mock失败,");
            sb.append(it.getMessage());
            ToastUtil.centerToast(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        C205079156k multiNotice = (C205079156k) obj;
        Intrinsics.checkNotNullParameter(multiNotice, "multiNotice");
        AnonymousClass1584 anonymousClass1584 = AnonymousClass1584.LIZ;
        boolean zContains = ((ArrayList) AnonymousClass1584.LJ()).contains(Integer.valueOf(multiNotice.LIZ()));
        if (zContains) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sidebar notice single filter multi：");
            sb.append(multiNotice.LIZ());
            IMLog.i(StringBuilderCache.release(sb));
        }
        return Boolean.valueOf(zContains);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        C1484260ocP.LIZLLL("Live:init", "live init getLiveInitObservable", false);
        if (((Boolean) obj).booleanValue()) {
            C1484260ocP.LIZLLL("Live:init", "live  getLiveWithoutInit liveGeckoRegister", false);
            ILive iLiveLLLFF = LiveOuterService.LLLLLLIL().LLLFF();
            if (iLiveLLLFF != null) {
                iLiveLLLFF.liveGeckoRegister();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        C20463514vW it = (C20463514vW) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it.LIZ);
        sb.append(", before: ");
        sb.append(it.LIZIZ);
        sb.append(", after: ");
        sb.append(it.LIZJ);
        sb.append('\n');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        C20463514vW it = (C20463514vW) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it.LIZ);
        sb.append(", before: ");
        sb.append(it.LIZIZ);
        sb.append(", after: ");
        sb.append(it.LIZJ);
        sb.append('\n');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        HandleResult response = (HandleResult) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (!response.getSuccess()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mock失败,");
            sb.append(response.getMessage());
            ToastUtil.centerToast(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        C20463514vW it = (C20463514vW) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it.LIZ);
        sb.append(", before: ");
        sb.append(it.LIZIZ);
        sb.append(", after: ");
        sb.append(it.LIZJ);
        sb.append('\n');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        C20463514vW it = (C20463514vW) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(it.LIZ);
        sb.append(", before: ");
        sb.append(it.LIZIZ);
        sb.append(", after: ");
        sb.append(it.LIZJ);
        sb.append('\n');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            NoticeLatencyMonitor.LIZ.getClass();
            SocialLog socialLog = SocialLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on clear ");
            ConcurrentHashMap<Long, List<C20461914vG>> concurrentHashMap = NoticeLatencyMonitor.LIZIZ;
            sb.append(concurrentHashMap);
            socialLog.LIZLLL("Notice_Latency", StringBuilderCache.release(sb));
            concurrentHashMap.clear();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        boolean zRegisterActivityStatus = LuckyDogSDK.registerActivityStatus("douyin_global_popup", 0L, new IActivityStatusListener() { // from class: X.154I
            @Override // com.bytedance.ug.sdk.luckydog.api.stage.IActivityStatusListener
            public final void LIZ(ArrayList<ActivityStageBean> arrayList) {
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.stage.IActivityStatusListener
            public final void onActivityBlock(ActivityStageBean activityStageBean) {
                Intrinsics.checkNotNullParameter(activityStageBean, "activityStageBean");
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.stage.IActivityStatusListener
            public final void onActivityEnd(ActivityStageBean activityStageBean) {
                Intrinsics.checkNotNullParameter(activityStageBean, "activityStageBean");
            }

            @Override // com.bytedance.ug.sdk.luckydog.api.stage.IActivityStatusListener
            public final void onActivityStart(ActivityStageBean activityStageBean, long j) {
                Intrinsics.checkNotNullParameter(activityStageBean, "activityStageBean");
            }
        });
        WeakReference<LifecycleOwner> weakReference = GlobalPopupManager.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GlobalPopupManager [registerActivityStage]: 二次检查 secondCheck=");
        sb.append(zRegisterActivityStatus);
        GlobalPopupManager.LJFF(StringBuilderCache.release(sb));
        if (!zRegisterActivityStatus) {
            TerminalMonitor.monitorStatusRate("ug_monitor_time_check", 0, EventJsonBuilder.newBuilder().build());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        String imToken;
        RebootMiscModel rebootMiscModel = (RebootMiscModel) obj;
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doFetchTask onResult=");
        sb.append(rebootMiscModel);
        c20437914rO.LIZJ("TokenManager", StringBuilderCache.release(sb));
        TokenManager tokenManager = TokenManager.r;
        TokenManager.u = false;
        if (rebootMiscModel != null && (imToken = rebootMiscModel.getImToken()) != null && imToken.length() != 0) {
            TokenManager tokenManager2 = TokenManager.r;
            Intrinsics.checkNotNull(rebootMiscModel);
            String imToken2 = rebootMiscModel.getImToken();
            if (imToken2 == null) {
                imToken2 = "";
            }
            tokenManager2.LJIILIIL(imToken2);
            TokenManager.s = 0;
            QmiHandler.removeMessages2(tokenManager2, 1);
            TokenManager.f7594t = false;
        } else {
            TokenManager.f7594t = false;
            TokenManager.r.LJIIL(PageSessionHandleDelay.DEFAULT);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        IMError iMError = (IMError) obj;
        C21059086s c21059086s = (C21059086s) RebootMiscDowngradeSettings.LIZIZ.getValue();
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doFetchTask onError=");
        sb.append(iMError);
        c20437914rO.LIZIZ("TokenManager", StringBuilderCache.release(sb));
        TokenManager tokenManager = TokenManager.r;
        TokenManager.f7594t = false;
        if (c21059086s.LIZIZ() && iMError != null && iMError.LJIIIZ == c21059086s.LIZJ()) {
            C20437814rN.LIZLLL();
            c20437914rO.LIZIZ("TokenManager", "doFetchTask downgrade");
            TokenManager.r.LJIIL(c21059086s.LIZ());
        } else {
            TokenManager.r.LJIIL(PageSessionHandleDelay.DEFAULT);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        SubscriptionCard subscriptionCard;
        List<SubscriptionArticle> articleList;
        String title;
        SubscriptionArticle subscriptionArticle;
        SubscriptionMessageRepo subscriptionMessageRepo;
        Keva keva;
        Long lValueOf;
        C205048155f it = (C205048155f) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        boolean zLJII = it.LJII();
        boolean zLJ = it.LJ();
        List<SubscriptionCard> listLIZJ = it.LIZJ();
        C1863180yTZ c1863180yTZ = null;
        if (listLIZJ != null && (subscriptionCard = listLIZJ.get(0)) != null && (articleList = subscriptionCard.getArticleList()) != null && !articleList.isEmpty()) {
            long receiveTime = subscriptionCard.getReceiveTime();
            if (zLJII && (subscriptionMessageRepo = IMAccountDataManager.a) != null && (keva = subscriptionMessageRepo.LIZ) != null && (lValueOf = Long.valueOf(keva.getLong("key_set_mute_time", -1L))) != null && lValueOf.longValue() != -1 && lValueOf != null) {
                receiveTime = lValueOf.longValue();
            }
            String nickName = subscriptionCard.getNickName();
            if (nickName == null) {
                nickName = "";
            }
            List<SubscriptionArticle> articleList2 = subscriptionCard.getArticleList();
            if (articleList2 == null || (subscriptionArticle = articleList2.get(0)) == null || (title = subscriptionArticle.getTitle()) == null) {
                title = "";
            }
            c1863180yTZ = new C1863180yTZ(zLJII, zLJ ? 1 : 0, nickName, it.LIZJ(), receiveTime, title);
        }
        return c1863180yTZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        String str;
        AnonymousClass1561 it = (AnonymousClass1561) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("group(");
        sb.append(it.LJ());
        sb.append(") ");
        List<BaseNotice> listLJIIL = it.LJIIL();
        if (listLJIIL != null && !listLJIIL.isEmpty()) {
            str = "is not";
        } else {
            str = "is";
        }
        sb.append(str);
        sb.append(" empty,updateType=");
        sb.append(it.LJIILL());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        boolean z;
        C205079156k it = (C205079156k) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C205139158s c205139158s = C205139158s.LIZIZ;
        if (c205139158s.LJIJ().contains(Integer.valueOf(it.LIZ()))) {
            c205139158s.LJIJJLI().LJ(it.LIZ());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("not allow group ");
            sb.append(it.LIZ());
            sb.append(" to request in 4 Tab,please contact xingjiaming");
            Ensure.ensureNotReachHere(new IllegalStateException(StringBuilderCache.release(sb)), "inter active group checker");
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        Long lValueOf;
        SubscriptionArticle subscriptionArticle;
        SubscriptionCardUIModel subscriptionCardUIModel;
        SubscriptionCard rawServerData;
        SubscriptionCardUIModel subscriptionCardUIModel2;
        SubscriptionCard rawServerData2;
        C1863180yTZ c1863180yTZ = (C1863180yTZ) obj;
        SubscriptionMessageManager.a.getClass();
        if (c1863180yTZ == null) {
            IMLog.e("SubscriptionMessageMG", "maybe map error,should check data");
        } else {
            C1497905mw c1497905mw = SubscriptionCardUIModel.Companion;
            List<SubscriptionCard> list = c1863180yTZ.LIZJ;
            c1497905mw.getClass();
            List listLIZ = C1497905mw.LIZ(list);
            HashMap map = new HashMap();
            List<SubscriptionArticle> articleList = null;
            if (listLIZ != null && (subscriptionCardUIModel2 = (SubscriptionCardUIModel) ((ArrayList) listLIZ).get(0)) != null && (rawServerData2 = subscriptionCardUIModel2.getRawServerData()) != null) {
                lValueOf = Long.valueOf(rawServerData2.getCardId());
            } else {
                lValueOf = null;
            }
            map.put("card_id", String.valueOf(lValueOf));
            if (listLIZ != null && (subscriptionCardUIModel = (SubscriptionCardUIModel) ((ArrayList) listLIZ).get(0)) != null && (rawServerData = subscriptionCardUIModel.getRawServerData()) != null) {
                articleList = rawServerData.getArticleList();
            }
            if (C1748690vUu.LIZIZ(articleList) && articleList != null && (subscriptionArticle = articleList.get(0)) != null) {
                map.put("article_id", String.valueOf(subscriptionArticle.getArticleId()));
            }
            TraceLog traceLog = new TraceLog(System.currentTimeMillis());
            traceLog.LIZIZ("SubscriptionMessageManager_updateSessionFromResponse", true);
            C1859830yOA c1859830yOALJIIIIZZ = C1859830yOA.LJIIIIZZ();
            SubscriptionBoxSessionInteract subscriptionBoxSessionInteract = new SubscriptionBoxSessionInteract(c1863180yTZ, map);
            c1859830yOALJIIIIZZ.getClass();
            C1859830yOA.LJIIL(subscriptionBoxSessionInteract, traceLog);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS399S0000000_41 aFLambdaS399S0000000_41, Object obj) {
        C20315214Uh c20315214Uh = (C20315214Uh) obj;
        int i = 0;
        Pair[] pairArr = {TuplesKt.to("bd_ticket_guard_downstream_use_ticket_fail", new C20315014Uf(c20315214Uh.LIZ, 100, 0, null, null, null, true, 116)), TuplesKt.to("bd_ticket_guard_downstream_use_ticket_fail_no_sign", new C20315014Uf(c20315214Uh.LIZ, 1000, 0, null, null, null, false, 244)), TuplesKt.to("bd_ticket_guard_use_ticket_fail", new C20315014Uf(c20315214Uh.LIZ, 0, 0, null, null, null, true, 126)), TuplesKt.to("bd_ticket_guard_use_ticket_fail_no_sign", new C20315014Uf(c20315214Uh.LIZ, 0, 0, null, null, null, true, 126)), TuplesKt.to("bd_ticket_guard_create_signature", new C20315014Uf(c20315214Uh.LIZ, 1000, 0, (C14UX) get$arr$(21).invoke(new Object() { // from class: X.14Ue
        }), null, null, false, 228)), TuplesKt.to("bd_ticket_guard_add_get_ticket_headers", new C20315014Uf(c20315214Uh.LIZ, 0, 0, null, null, null, false, 252)), TuplesKt.to("bd_ticket_guard_add_use_ticket_headers", new C20315014Uf(c20315214Uh.LIZ, 0, 0, null, null, null, false, 252)), TuplesKt.to("bd_ticket_guard_full_path", new C20315014Uf(c20315214Uh.LIZ, 20, 1, null, null, null, true, 116)), TuplesKt.to("passport_full_path", new C20315014Uf(c20315214Uh.LIZ, 20, 1, null, null, null, true, 116))};
        do {
            Pair pair = pairArr[i];
            c20315214Uh.LIZ.LIZ.put(pair.getFirst(), pair.getSecond());
            i++;
        } while (i < 9);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$36(kotlin.jvm.internal.AFLambdaS399S0000000_41 r5, java.lang.Object r6) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS399S0000000_41.invoke$36(kotlin.jvm.internal.AFLambdaS399S0000000_41, java.lang.Object):java.lang.Object");
    }
}
