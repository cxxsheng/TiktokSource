package kotlin.jvm.internal;

import X.C016Y;
import X.C03WC;
import X.C1137930fbo;
import X.C2121508Cs;
import X.C2121608Ct;
import X.C964640b6J;
import Y.AConsumerS112S0100000_25;
import Y.AFunctionS458S0100000_25;
import android.content.Intent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsSplashActivity;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsDataCompactService;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.dylite_assistant.model.DyliteAssistantViewModel;
import com.ss.android.ugc.aweme.dylite_assistant.trigger.AssistantComponent;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.following.model.FollowWidgetUpdateResponse;
import com.ss.android.ugc.aweme.following.model.WidgetUserInfo;
import com.ss.android.ugc.aweme.following.utils.FollowUpdateWidgetManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.campaign.coin.manager.CoinGlobalManager;
import com.ss.android.ugc.campaign.coin.manager.CoinHideManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.BiFunction;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class ALambdaS95S0110000_25 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS95S0110000_25 aLambdaS95S0110000_25, Object obj) {
        FollowWidgetUpdateResponse followWidgetUpdateResponse = (FollowWidgetUpdateResponse) obj;
        if (followWidgetUpdateResponse.getStatusCode() == 0) {
            Intrinsics.checkNotNull(followWidgetUpdateResponse);
            boolean z = aLambdaS95S0110000_25.z1;
            List<WidgetUserInfo> userList = followWidgetUpdateResponse.getUserList();
            if (userList != null && !userList.isEmpty()) {
                FollowUpdateWidgetManager.LJI(LiveAudienceAvatarConfig.DEFAULT, followWidgetUpdateResponse, z);
            } else {
                FollowUpdateWidgetManager.LJI("empty_follow", followWidgetUpdateResponse, z);
            }
        } else {
            FollowUpdateWidgetManager.LIZ.LIZ(aLambdaS95S0110000_25.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS95S0110000_25 aLambdaS95S0110000_25, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            if (aLambdaS95S0110000_25.z1) {
                CoinHideManager.LJ("操作失败，请稍候重试");
            }
            Function1 function1 = (Function1) aLambdaS95S0110000_25.l0;
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
        } else {
            Function1 function12 = (Function1) aLambdaS95S0110000_25.l0;
            if (function12 != null) {
                function12.invoke(Boolean.TRUE);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS95S0110000_25 aLambdaS95S0110000_25, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            RelationLog.i("CloseFriendsSplashActivity", "gotoCloseFriendsActivity");
            CloseFriendsSplashActivity closeFriendsSplashActivity = (CloseFriendsSplashActivity) aLambdaS95S0110000_25.l0;
            if (!closeFriendsSplashActivity.Y3(aLambdaS95S0110000_25.z1)) {
                try {
                    closeFriendsSplashActivity.X3();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.clo35", "gotclofriac", "java/lang/Throwable", ProfileManager.VERSION);
                    closeFriendsSplashActivity.W3("catch");
                }
            }
            closeFriendsSplashActivity.finish();
        } else {
            RelationLog.i("CloseFriendsSplashActivity", "enterMain");
            ((CloseFriendsSplashActivity) aLambdaS95S0110000_25.l0).W3("timeout");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS95S0110000_25 aLambdaS95S0110000_25, Object obj) {
        String strLIZ;
        C2121608Ct c2121608Ct = (C2121608Ct) obj;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestHideService, res=");
        sb.append(c2121608Ct);
        campaignLogger.i("CoinHideManager", StringBuilderCache.release(sb));
        if (c2121608Ct.LIZIZ()) {
            CoinGlobalManager.LIZ().setUserClose(true, true, true);
            if (aLambdaS95S0110000_25.z1) {
                C2121508Cs c2121508CsLIZ = c2121608Ct.LIZ();
                if (c2121508CsLIZ != null) {
                    strLIZ = c2121508CsLIZ.LIZ();
                } else {
                    strLIZ = null;
                }
                CoinHideManager.LJ(strLIZ);
            }
            Function1 function1 = (Function1) aLambdaS95S0110000_25.l0;
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
        } else {
            Function1 function12 = (Function1) aLambdaS95S0110000_25.l0;
            if (function12 != null) {
                function12.invoke(Boolean.FALSE);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS95S0110000_25 aLambdaS95S0110000_25, Object obj) {
        Observable map;
        Observable observableOnErrorReturn;
        if (((Boolean) obj).booleanValue()) {
            CloseFriendsSplashActivity closeFriendsSplashActivity = (CloseFriendsSplashActivity) aLambdaS95S0110000_25.l0;
            boolean z = aLambdaS95S0110000_25.z1;
            closeFriendsSplashActivity.getClass();
            RelationLog.i("CloseFriendsSplashActivity", "waitPreloadInRefactor");
            if (CloseFriendsDataCompactService.INSTANCE.LJ().LIZJ()) {
                observableOnErrorReturn = Observable.just(Boolean.FALSE);
            } else {
                Observable<Boolean> observableEnsureCacheLoaded = CloseFriendsDataService.INSTANCE.ensureCacheLoaded();
                if (CloseFriendsRelationService.LIZIZ.n8()) {
                    map = Observable.just(Boolean.TRUE);
                    Intrinsics.checkNotNull(map);
                } else {
                    map = Observable.just(Unit.INSTANCE).delay(closeFriendsSplashActivity.a, TimeUnit.MILLISECONDS).map(new AFunctionS458S0100000_25(AFLambdaS383S0000000_25.get$arr$(271), 2));
                    Intrinsics.checkNotNull(map);
                }
                final AFLambdaS426S0000000_13 aFLambdaS426S0000000_13 = AFLambdaS426S0000000_13.get$arr$(11);
                observableOnErrorReturn = Observable.zip(observableEnsureCacheLoaded, map, new BiFunction(aFLambdaS426S0000000_13) { // from class: X.0ftu
                    public final /* synthetic */ Function2 LIZ;

                    {
                        Intrinsics.checkNotNullParameter(aFLambdaS426S0000000_13, "function");
                        this.LIZ = aFLambdaS426S0000000_13;
                    }

                    @Override // io.reactivex.functions.BiFunction
                    public final /* synthetic */ Object apply(Object obj2, Object obj3) {
                        return this.LIZ.invoke(obj2, obj3);
                    }
                }).onErrorReturn(new AFunctionS458S0100000_25(AFLambdaS356S0000000_4.get$arr$(198), 2));
            }
            C03WC.LIZ(observableOnErrorReturn.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS95S0110000_25(closeFriendsSplashActivity, z, 1), 32), new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(closeFriendsSplashActivity, 58), 32)), closeFriendsSplashActivity.k);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS95S0110000_25 aLambdaS95S0110000_25, Object obj) {
        QArchLiveData<C964640b6J> qArchLiveDataYk1;
        C964640b6J value;
        QArchLiveData<C964640b6J> qArchLiveDataYk12;
        int iIntValue;
        Integer numLIZ;
        Integer numLIZIZ;
        QArchLiveData<C964640b6J> qArchLiveDataYk13;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (C016Y.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doRequest onFailed is called, error msg = ");
            sb.append(it);
            sb.append('.');
            ALog.i("AssistantComponent", StringBuilderCache.release(sb));
            ((AssistantComponent) aLambdaS95S0110000_25.l0).LJL();
            C1137930fbo.LIZ("-201", it, Boolean.valueOf(aLambdaS95S0110000_25.z1), false);
        } else {
            int iIntValue2 = -1;
            if (Intrinsics.areEqual(it, "invalid_interval_time")) {
                DyliteAssistantViewModel dyliteAssistantViewModel = ((AssistantComponent) aLambdaS95S0110000_25.l0).o;
                if (dyliteAssistantViewModel != null && (qArchLiveDataYk13 = dyliteAssistantViewModel.Yk1()) != null) {
                    value = qArchLiveDataYk13.getValue();
                } else {
                    value = null;
                }
                DyliteAssistantViewModel dyliteAssistantViewModel2 = ((AssistantComponent) aLambdaS95S0110000_25.l0).o;
                if (dyliteAssistantViewModel2 != null && (qArchLiveDataYk12 = dyliteAssistantViewModel2.Yk1()) != null) {
                    if (value != null && (numLIZIZ = value.LIZIZ()) != null) {
                        iIntValue = numLIZIZ.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    Integer numValueOf = Integer.valueOf(iIntValue);
                    if (value != null && (numLIZ = value.LIZ()) != null) {
                        iIntValue2 = numLIZ.intValue();
                    }
                    Integer numValueOf2 = Integer.valueOf(iIntValue2);
                    Integer.valueOf(-1);
                    qArchLiveDataYk12.setValue(new C964640b6J(numValueOf, numValueOf2, null, 60L));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("doRequest onFailed, ");
                sb2.append(it);
                ALog.i("AssistantComponent", StringBuilderCache.release(sb2));
            } else {
                DyliteAssistantViewModel dyliteAssistantViewModel3 = ((AssistantComponent) aLambdaS95S0110000_25.l0).o;
                if (dyliteAssistantViewModel3 != null && (qArchLiveDataYk1 = dyliteAssistantViewModel3.Yk1()) != null) {
                    Integer.valueOf(-1);
                    qArchLiveDataYk1.setValue(new C964640b6J(-1, -1, null, 60L));
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("doRequest onFailed is called, error msg = ");
                sb3.append(it);
                sb3.append(". don't request again");
                ALog.i("AssistantComponent", StringBuilderCache.release(sb3));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS95S0110000_25 r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS95S0110000_25.invoke$2(kotlin.jvm.internal.ALambdaS95S0110000_25, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0110000_25(Intent intent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = intent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0110000_25(AssistantComponent assistantComponent, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = assistantComponent;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0110000_25(CloseFriendsSplashActivity closeFriendsSplashActivity, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = closeFriendsSplashActivity;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS95S0110000_25(boolean z, AssistantComponent assistantComponent, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = assistantComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS95S0110000_25(boolean z, boolean z2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.z1 = z;
        this.l0 = z2;
    }
}
