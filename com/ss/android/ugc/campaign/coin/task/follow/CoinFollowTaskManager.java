package com.ss.android.ugc.campaign.coin.task.follow;

import X.AnonymousClass0875;
import X.C0X1P;
import X.C1039703vE;
import X.C1102850ehE;
import X.C1105240el5;
import X.C1105470elS;
import X.C1105480elT;
import X.C1105490elU;
import X.C1107550eoo;
import X.InterfaceC1102830ehC;
import X.InterfaceC1105230el4;
import X.InterfaceC1106530enA;
import Y.ACallableS10S1000000_25;
import Y.ACallableS13S0210000_25;
import Y.ACallableS412S0100000_25;
import Y.ACallableS58S0300000_25;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.core.content.ContextCompat;
import bolts.Task;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushConfig;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.api.coin.bean.CoinReplaceTaskData;
import com.ss.android.ugc.campaign.api.coin.common.type.CoinReplaceTaskStatus;
import com.ss.android.ugc.campaign.api.coin.common.type.ReplaceType;
import com.ss.android.ugc.campaign.coin.manager.BaseCoinManager;
import com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.push.permission_dialog.pushnotification.CommonPushContent;
import com.ss.android.ugc.push.permission_dialog.pushnotification.CommonPushWidget;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS120S1000000_25;
import kotlin.jvm.internal.ALambdaS150S1100000_25;
import kotlin.jvm.internal.ALambdaS44S2000000_25;
import kotlin.jvm.internal.ALambdaS76S1000000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes19.dex */
public final class CoinFollowTaskManager implements InterfaceC1105230el4, IInnerPushHandler {
    public static final C1105490elU Companion = new Object() { // from class: X.0elU
    };
    public BaseCoinManager coinManager;
    public CoinReplaceTaskData coinReplaceTaskData;
    public final InterfaceC1102830ehC followTaskConnector;

    public void followTaskDone(Function0<Unit> onSuccess, Function1<? super Exception, Unit> onFailed) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
    }

    public void onDestroy() {
        this.coinManager = null;
    }

    public void startColdStart() {
        CampaignLogger.INSTANCE.d("CoinFollowTaskManager", "startColdStart");
        startFollowTask(new C1102850ehE("serial_follow:from_recommend_list", 6), false);
    }

    public void onBubbleShow(Integer num) {
        C1105240el5 c1105240el5LIZ;
        C1107550eoo c1107550eooLIZIZ;
        CoinReplaceTaskData coinReplaceTaskData = this.coinReplaceTaskData;
        if (coinReplaceTaskData != null && (c1105240el5LIZ = coinReplaceTaskData.LIZ()) != null && (c1107550eooLIZIZ = c1105240el5LIZ.LIZIZ()) != null) {
            Task.call(new ACallableS58S0300000_25(num, c1107550eooLIZIZ, this, 3), Task.UI_THREAD_EXECUTOR);
        }
    }

    public void onCoinToast(String str) {
        CampaignLogger.INSTANCE.d("CoinFollowTaskManager", "showCoinToast");
        Task.call(new ACallableS10S1000000_25(str, 2), Task.UI_THREAD_EXECUTOR);
    }

    public CoinFollowTaskManager(BaseCoinManager coinManager) {
        Intrinsics.checkNotNullParameter(coinManager, "coinManager");
        this.followTaskConnector = new CoinFollowTaskConnector();
        CoinShareManagerServiceImpl.LJJIJLIJ().LJ(ReplaceType.F_COIN_FEED, CoinReplaceTaskStatus.UNDEFINED);
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0el7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CoinShareManagerServiceImpl.LJJIJLIJ().LJIILIIL(this.a);
            }
        });
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) (obj instanceof InterfaceC1106530enA ? obj : null);
        if (interfaceC1106530enA != null && interfaceC1106530enA.isLogin()) {
            startFollowTask(new C1102850ehE(null, 7), true);
        }
        this.coinManager = coinManager;
    }

    public final boolean innerNotification(final C1105470elS c1105470elS) {
        C1105480elT c1105480elT;
        final String strLIZ;
        final String strLIZIZ;
        if (c1105470elS != null) {
            c1105480elT = c1105470elS.LJII;
        } else {
            c1105480elT = null;
        }
        if (c1105480elT == null) {
            ALog.i("CoinFollowTaskManager", "popup is null");
            return false;
        }
        final String strLIZLLL = c1105480elT.LIZLLL();
        String str = "";
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        final String strLIZJ = c1105480elT.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        AnonymousClass0875 anonymousClass0875LIZ = c1105480elT.LIZ();
        if (anonymousClass0875LIZ == null || (strLIZ = anonymousClass0875LIZ.LIZ()) == null) {
            strLIZ = "";
        }
        AnonymousClass0875 anonymousClass0875LIZ2 = c1105480elT.LIZ();
        if (anonymousClass0875LIZ2 == null || (strLIZIZ = anonymousClass0875LIZ2.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        String strLIZIZ2 = c1105480elT.LIZIZ();
        if (strLIZIZ2 != null) {
            str = strLIZIZ2;
        }
        if (strLIZIZ.length() != 0 && strLIZLLL.length() != 0 && strLIZJ.length() != 0 && strLIZ.length() != 0 && str.length() != 0) {
            downloadIconAndShow(str, new Function1<Bitmap, Unit>() { // from class: com.ss.android.ugc.campaign.coin.task.follow.CoinFollowTaskManager$innerNotification$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                    BitmapDrawable bitmapDrawable;
                    Bitmap bitmap2 = bitmap;
                    CoinFollowTaskManager coinFollowTaskManager = this.this$0;
                    String str2 = strLIZLLL;
                    String str3 = strLIZJ;
                    String str4 = strLIZ;
                    String str5 = strLIZIZ;
                    if (bitmap2 != null) {
                        bitmapDrawable = new BitmapDrawable(UGFileUtilsKt.getContext().getResources(), bitmap2);
                    } else {
                        bitmapDrawable = null;
                    }
                    String str6 = c1105470elS.LJI;
                    if (str6 == null) {
                        str6 = "";
                    }
                    coinFollowTaskManager.realInnerPush(str2, str3, str4, str5, bitmapDrawable, str6);
                    return Unit.INSTANCE;
                }
            });
            return true;
        }
        ALog.i("CoinFollowTaskManager", "can show is false");
        return false;
    }

    @Override // X.InterfaceC1105190el0
    public void onCoinFollowTaskSuccess(C1105470elS coinFollowTaskSuccessBean) {
        C1105240el5 c1105240el5LIZ;
        String strLJFF;
        Intrinsics.checkNotNullParameter(coinFollowTaskSuccessBean, "coinFollowTaskSuccessBean");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCoinFollowTaskSuccess, coinFollowTaskSuccessBean:");
        sb.append(coinFollowTaskSuccessBean);
        campaignLogger.d("CoinFollowTaskManager", StringBuilderCache.release(sb));
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(coinFollowTaskSuccessBean.LIZJ)) {
            campaignLogger.d("CoinFollowTaskManager", "onCoinFollowTaskSuccess: coinToast");
            Task.call(new ACallableS412S0100000_25(coinFollowTaskSuccessBean, 31), Task.UI_THREAD_EXECUTOR);
        }
        innerNotification(coinFollowTaskSuccessBean);
        CoinReplaceTaskData coinReplaceTaskData = this.coinReplaceTaskData;
        if (coinReplaceTaskData != null && (c1105240el5LIZ = coinReplaceTaskData.LIZ()) != null && Intrinsics.areEqual(c1105240el5LIZ.LIZJ(), Boolean.TRUE)) {
            CoinReplaceTaskData coinReplaceTaskData2 = this.coinReplaceTaskData;
            C1105240el5 c1105240el5LIZ2 = null;
            if (coinReplaceTaskData2 != null) {
                strLJFF = coinReplaceTaskData2.LJFF();
            } else {
                strLJFF = null;
            }
            CoinReplaceTaskData coinReplaceTaskData3 = this.coinReplaceTaskData;
            if (coinReplaceTaskData3 != null) {
                c1105240el5LIZ2 = coinReplaceTaskData3.LIZ();
            }
            startFollowTask(new C1102850ehE("serial_follow:task_done", strLJFF, c1105240el5LIZ2), false);
        }
    }

    public void onFollowTaskReceived(CoinReplaceTaskData coinReplaceTaskData) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(coinReplaceTaskData, "coinReplaceTaskData");
        C1105240el5 c1105240el5LIZ = coinReplaceTaskData.LIZ();
        if (c1105240el5LIZ != null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFollowTaskReceived, activityId: ");
            C1105240el5 c1105240el5LIZ2 = coinReplaceTaskData.LIZ();
            if (c1105240el5LIZ2 != null) {
                strLIZ = c1105240el5LIZ2.LIZ();
            } else {
                strLIZ = null;
            }
            sb.append(strLIZ);
            campaignLogger.d("CoinFollowTaskManager", StringBuilderCache.release(sb));
            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(c1105240el5LIZ.LJ())) {
                this.coinReplaceTaskData = coinReplaceTaskData;
                CoinShareManagerServiceImpl.LJJIJLIJ().LJJIFFI(c1105240el5LIZ);
            }
        }
    }

    public void downloadIconAndShow(String imageUrl, final Function1<? super Bitmap, Unit> function1) {
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(imageUrl);
        lightenImageRequestBuilderLoad.with(UGFileUtilsKt.getContext());
        lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.08ZT
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                Function1<Bitmap, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(bitmap);
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                Function1<Bitmap, Unit> function12 = function1;
                if (function12 != null) {
                    function12.invoke(null);
                }
            }
        });
    }

    @Override // X.InterfaceC1105190el0
    public void onCoinFollowTaskFailed(int i, String str) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCoinFollowTaskFailed ");
        sb.append(i);
        sb.append(" uid ");
        sb.append(str);
        campaignLogger.e("CoinFollowTaskManager", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1105230el4
    public void startFollowTask(C1102850ehE c1102850ehE, boolean z) {
        CampaignLogger.INSTANCE.d("CoinFollowTaskManager", "startFollowTask");
        Task.callInBackground(new ACallableS13S0210000_25(this, c1102850ehE, z, 1));
    }

    public C0X1P buildDuxPush(String title, String subTitle, String button, String schema, BitmapDrawable bitmapDrawable) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(schema, "schema");
        C0X1P c0x1p = new C0X1P(UGFileUtilsKt.getContext());
        c0x1p.LJ(title, subTitle);
        c0x1p.LJFF = 2;
        if (bitmapDrawable != null) {
            c0x1p.LJ = bitmapDrawable;
        } else {
            c0x1p.LJ = ContextCompat.getDrawable(c0x1p.LIZ, R.drawable.__res_0x7f084ab3);
        }
        c0x1p.LJI = button;
        c0x1p.LJIIIZ = true;
        c0x1p.LJIIJJI = false;
        c0x1p.LIZJ(new ALambdaS150S1100000_25(schema, c0x1p, 14));
        return c0x1p;
    }

    public final void realInnerPush(String title, String subTitle, String button, String schema, BitmapDrawable bitmapDrawable, String topic) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(topic, "topic");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("realInnerPush title:");
        sb.append(title);
        ALog.i("CoinFollowTaskManager", StringBuilderCache.release(sb));
        InnerPushService.createIInnerPushServicebyMonsterPlugin(false).showLocalInnerPush(new InnerPushConfig(new CommonPushContent(new ALambdaS120S1000000_25(topic, 7), new ALambdaS44S2000000_25(schema, topic, 1), new ALambdaS76S1000000_25(topic, 10), buildDuxPush(title, subTitle, button, schema, bitmapDrawable)), new CommonPushWidget(UGFileUtilsKt.getContext()), "ug_follow_task_reward", InnerPushPriority.PriorityMax, 5000, true, KickInnerPushPolicy.None, false, true, false, 180000, 30, 0, AFLambdaS346S0000000_48.get$arr$(359)), this);
    }
}
