package kotlin.jvm.internal;

import X.C1314860kDB;
import X.C1314890kDE;
import X.C1332460kfZ;
import X.C1343680kxf;
import X.C19270310Kk;
import X.InterfaceC1662260tFV;
import X.InterfaceC2178708Ys;
import X.InterfaceC2178808Yt;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.aggregation.story.module.newstyle.FeedSocialDiggCommentModule;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MusicCollectListResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.teen.protection.TeenTimeManager;
import com.ss.android.ugc.aweme.teen.protection.ui.TeenTimeLockActivity;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.music_legacy.DownloadException;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes22.dex */
public class AFLambdaS441S0000000_28 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(8);
    public final int $t;

    public static AFLambdaS441S0000000_28 get$arr$(int i) {
        AFLambdaS441S0000000_28 aFLambdaS441S0000000_28 = (AFLambdaS441S0000000_28) arr$.get(i);
        if (aFLambdaS441S0000000_28 != null) {
            return aFLambdaS441S0000000_28;
        }
        arr$.compareAndSet(i, null, new AFLambdaS441S0000000_28(i));
        return (AFLambdaS441S0000000_28) arr$.get(i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS441S0000000_28(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS441S0000000_28 aFLambdaS441S0000000_28, Object obj, Object obj2) {
        String s = (String) obj;
        InterfaceC1662260tFV iPlayer = (InterfaceC1662260tFV) obj2;
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(iPlayer, "iPlayer");
        iPlayer.pause();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS441S0000000_28 aFLambdaS441S0000000_28, Object obj, Object obj2) {
        List collectListResponse = (List) obj;
        MusicCollectListResponse musicIdList = (MusicCollectListResponse) obj2;
        Intrinsics.checkNotNullParameter(collectListResponse, "collectListResponse");
        Intrinsics.checkNotNullParameter(musicIdList, "musicIdList");
        return TuplesKt.to(collectListResponse, musicIdList);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS441S0000000_28 aFLambdaS441S0000000_28, Object obj, Object obj2) {
        C19270310Kk.LIZIZ.LJJIZ().LIZ(((Boolean) obj).booleanValue(), (FavoritesFolderInfo) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS441S0000000_28 aFLambdaS441S0000000_28, Object obj, Object obj2) {
        IExternalService loadServiceByUser = (IExternalService) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
        Intrinsics.checkNotNullParameter(it, "it");
        C1332460kfZ.LIZ = Float.valueOf(loadServiceByUser.benchmarkService().getByteBenchDeviceScore());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.AFLambdaS441S0000000_28 r0, java.lang.Object r1, java.lang.Object r2) {
        /*
            com.ss.android.ugc.aweme.kiwi.model.QModel r1 = (com.ss.android.ugc.aweme.kiwi.model.QModel) r1
            android.content.Context r2 = (android.content.Context) r2
            java.lang.String r0 = "qModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.aggregation.story.module.newstyle.FeedSocialDiggCommentModule.LIZ
            int r1 = com.ss.android.ugc.aweme.story.NewStoryNewStyleIconType.LIZ()
            if (r1 == 0) goto L1f
            r0 = 1
            if (r1 == r0) goto L2b
            r0 = 2
            if (r1 == r0) goto L27
            r0 = 3
            if (r1 == r0) goto L2b
        L1f:
            r0 = 2131254342(0x7f085c46, float:1.8125412E38)
        L22:
            android.graphics.drawable.Drawable r0 = androidx.core.content.ContextCompat.getDrawable(r2, r0)
            return r0
        L27:
            r0 = 2131254344(0x7f085c48, float:1.8125416E38)
            goto L22
        L2b:
            r0 = 2131254343(0x7f085c47, float:1.8125414E38)
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS441S0000000_28.invoke$1(kotlin.jvm.internal.AFLambdaS441S0000000_28, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS441S0000000_28 aFLambdaS441S0000000_28, Object obj, Object obj2) {
        C1343680kxf t1 = (C1343680kxf) obj;
        C1343680kxf t2 = (C1343680kxf) obj2;
        Intrinsics.checkNotNullParameter(t1, "t1");
        Intrinsics.checkNotNullParameter(t2, "t2");
        String str = t1.LIZ;
        if (str == null) {
            str = t2.LIZ;
        }
        MusicWaveBean musicWaveBean = t1.LIZIZ;
        if (musicWaveBean == null) {
            musicWaveBean = t2.LIZIZ;
        }
        Integer num = t1.LIZJ;
        if (num == null) {
            num = t2.LIZJ;
        }
        DownloadException downloadException = t1.LIZLLL;
        if (downloadException == null) {
            downloadException = t2.LIZLLL;
        }
        Effect effect = t1.LJ;
        if (effect == null) {
            effect = t2.LJ;
        }
        Integer num2 = t1.LJFF;
        if (num2 == null) {
            num2 = t2.LJFF;
        }
        ExceptionResult exceptionResult = t1.LJI;
        if (exceptionResult == null) {
            exceptionResult = t2.LJI;
        }
        return new C1343680kxf(str, musicWaveBean, num, downloadException, effect, num2, exceptionResult);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS441S0000000_28 aFLambdaS441S0000000_28, Object obj, Object obj2) {
        long commentCount;
        Aweme aweme;
        AwemeStatistics statistics;
        InterfaceC2178808Yt interfaceC2178808Yt;
        QModel qModel = (QModel) obj;
        ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter(qModel, "qModel");
        InterfaceC2178708Ys interfaceC2178708YsLIZLLL = null;
        if ((qModel instanceof InterfaceC2178808Yt) && (interfaceC2178808Yt = (InterfaceC2178808Yt) qModel) != null) {
            interfaceC2178708YsLIZLLL = interfaceC2178808Yt.LIZLLL();
        }
        if (interfaceC2178708YsLIZLLL != null && (aweme = interfaceC2178708YsLIZLLL.getAweme()) != null && (statistics = aweme.getStatistics()) != null) {
            commentCount = statistics.getCommentCount();
        } else {
            commentCount = 0;
        }
        Lazy lazy = FeedSocialDiggCommentModule.LIZ;
        if (commentCount <= 0) {
            return "评论";
        }
        if (commentCount <= 99) {
            return String.valueOf(commentCount);
        }
        return "99+";
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS441S0000000_28 aFLambdaS441S0000000_28, Object obj, Object obj2) {
        TeenTimeLockActivity teenTimeLockActivityLJIIIIZZ;
        TeenTimeLockActivity teenTimeLockActivityLJIIIIZZ2;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        long jLongValue = ((Number) obj2).longValue();
        if (zBooleanValue) {
            if (C1314890kDE.LIZ().LJIIIIZZ()) {
                if ((!ComplianceServiceProvider.teenModeService().isTeenModeON() || !TeenTimeManager.LJIILIIL()) && (teenTimeLockActivityLJIIIIZZ2 = TeenTimeManager.LJIIIIZZ()) != null && !teenTimeLockActivityLJIIIIZZ2.isFinishing()) {
                    if (teenTimeLockActivityLJIIIIZZ2.Y3()) {
                        C1314860kDB.LIZIZ("time_lock", SyncSampleEntry.TYPE);
                    } else {
                        C1314860kDB.LIZIZ("curfew", SyncSampleEntry.TYPE);
                    }
                    ALog.i("TeenTimeLock", "sync success and close lock page");
                    teenTimeLockActivityLJIIIIZZ2.finish();
                }
            } else if (jLongValue + 2000 < TeenTimeManager.LJIIIZ() && (teenTimeLockActivityLJIIIIZZ = TeenTimeManager.LJIIIIZZ()) != null && teenTimeLockActivityLJIIIIZZ.Y3()) {
                ALog.i("TeenTimeLock", "sync success and close lock page");
                C1314860kDB.LIZIZ("time_lock", SyncSampleEntry.TYPE);
                teenTimeLockActivityLJIIIIZZ.finish();
            }
        }
        return Unit.INSTANCE;
    }
}
