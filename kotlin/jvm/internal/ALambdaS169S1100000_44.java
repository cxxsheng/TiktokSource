package kotlin.jvm.internal;

import X.AbstractC20719615vj;
import X.C0GU1;
import X.C0RK7;
import X.C1629670sOw;
import X.C18JC;
import X.C18RI;
import X.C19RT;
import X.C19TR;
import X.C379090Emu;
import X.C778190UXu;
import X.C978530bSi;
import X.InterfaceC1270330j3M;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.downloadlib.utils.OpenAppUtils;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.familiar.model.FamiliarTaskResponse;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTaskServiceImpl;
import com.ss.android.ugc.aweme.feed.cocreate.CoCreateApi;
import com.ss.android.ugc.aweme.feed.cocreate.model.CoCreatorInvitationAction;
import com.ss.android.ugc.aweme.feed.experiment.AppMarketDownloadXiguaSettings;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.recommend.util.XiGuaRelativeVideoHelper;
import com.ss.android.ugc.aweme.im.feedguide.FastShareTarget;
import com.ss.android.ugc.aweme.im.feedguide.ForceFeedImShareGuidePresenter;
import com.ss.android.ugc.aweme.im.feedguide.mob.FeedImShareGuideStatistics;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.live.feedpage.CheckUserLiveStatusResponse;
import com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus;
import com.ss.android.ugc.aweme.live.liveat.LiveAtStatusObserver;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVEffectService;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.DailyStickerDialogGuide;
import com.ss.android.ugc.aweme.template.MusicBeatTemplateAnchor;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class ALambdaS169S1100000_44 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS169S1100000_44(MusicBeatTemplateAnchor musicBeatTemplateAnchor, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = musicBeatTemplateAnchor;
        this.s0 = str;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS169S1100000_44 aLambdaS169S1100000_44, Object obj) {
        OpenAppUtils.tryOpenByUrl(((XiGuaRelativeVideoHelper) aLambdaS169S1100000_44.l1).LIZIZ, aLambdaS169S1100000_44.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS169S1100000_44 aLambdaS169S1100000_44, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function1) aLambdaS169S1100000_44.l1).invoke(C18JC.LIZ(aLambdaS169S1100000_44.s0, "get video file info error"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS169S1100000_44 aLambdaS169S1100000_44, Object obj) {
        if (((Boolean) AppMarketDownloadXiguaSettings.LIZIZ.getValue()).booleanValue()) {
            DeepLinkServiceImpl.LIZ().jumpMarketByZLink((Context) aLambdaS169S1100000_44.l1, aLambdaS169S1100000_44.s0, new InterfaceC1270330j3M() { // from class: X.0igD
                @Override // X.InterfaceC1270330j3M
                public final void openMarketFail(String reason) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                }

                @Override // X.InterfaceC1270330j3M
                public final void startActivity(Context context, Intent intent) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(intent, "intent");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                }
            });
        } else {
            OpenAppUtils.tryOpenMarket((Context) aLambdaS169S1100000_44.l1, aLambdaS169S1100000_44.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS169S1100000_44 aLambdaS169S1100000_44, Object obj) {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.booleanValue()) {
            CoCreateApi.LIZ.getClass();
            return C379090Emu.LIZ().handleInvitation(aLambdaS169S1100000_44.s0, ((CoCreatorInvitationAction) aLambdaS169S1100000_44.l1).getValue()).toMaybe();
        }
        return C1629670sOw.a;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS169S1100000_44 aLambdaS169S1100000_44, Object obj) {
        String aid;
        Aweme aweme;
        Throwable exc = (Throwable) obj;
        Object obj2 = FeedImShareGuideStatistics.LIZ;
        VideoItemParams videoItemParams = ((ForceFeedImShareGuidePresenter) aLambdaS169S1100000_44.l1).videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        FeedImShareGuideStatistics.LIZ("error_occur", aid, aLambdaS169S1100000_44.s0, null, null, ((ForceFeedImShareGuidePresenter) aLambdaS169S1100000_44.l1).getClass().getSimpleName(), 24);
        if (exc == null) {
            exc = new Exception("query null");
        }
        IMLog.e("queryRelationDataAsync load fail", exc);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS169S1100000_44 aLambdaS169S1100000_44, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IAVEffectService iAVEffectServiceEffectService = execute.abilityService().effectService();
        Context applicationContext = ((DailyStickerDialogGuide) aLambdaS169S1100000_44.l1).getContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        final String str = aLambdaS169S1100000_44.s0;
        final DailyStickerDialogGuide dailyStickerDialogGuide = (DailyStickerDialogGuide) aLambdaS169S1100000_44.l1;
        iAVEffectServiceEffectService.buildEffectPlatform(applicationContext, new IAVEffectService.IAVEffectReadyCallback<C0GU1>() { // from class: X.199q
            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVEffectService.IAVEffectReadyCallback
            public final void finish(C0GU1 c0gu1) {
                C0GU1 c0gu12 = c0gu1;
                if (c0gu12 != null) {
                    String str2 = str;
                    final DailyStickerDialogGuide dailyStickerDialogGuide2 = dailyStickerDialogGuide;
                    c0gu12.LJIIJJI(str2, null, new IFetchEffectListener() { // from class: X.199r
                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                        public final void onFail(Effect effect, ExceptionResult e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                        }

                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                        public final void onStart(Effect effect) {
                        }

                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(Effect effect) {
                            Effect effect2 = effect;
                            if (dailyStickerDialogGuide2.isShowing() && effect2 != null) {
                                dailyStickerDialogGuide2.showEffectInfo(effect2);
                            }
                        }
                    });
                }
            }
        }, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS169S1100000_44 aLambdaS169S1100000_44, Object obj) {
        String strLIZ;
        FamiliarTaskResponse familiarTaskResponse = (FamiliarTaskResponse) obj;
        FamiliarTaskServiceImpl familiarTaskServiceImpl = (FamiliarTaskServiceImpl) aLambdaS169S1100000_44.l1;
        Intrinsics.checkNotNull(familiarTaskResponse);
        String str = aLambdaS169S1100000_44.s0;
        familiarTaskServiceImpl.getClass();
        if (familiarTaskResponse.LJJLIIIJLJLI() != null) {
            C18RI c18riLJJLIIIJLJLI = familiarTaskResponse.LJJLIIIJLJLI();
            String strLIZ2 = null;
            if (c18riLJJLIIIJLJLI != null && c18riLJJLIIIJLJLI.LIZ() != null) {
                C18RI c18riLJJLIIIJLJLI2 = familiarTaskResponse.LJJLIIIJLJLI();
                if (c18riLJJLIIIJLJLI2 != null) {
                    strLIZ = c18riLJJLIIIJLJLI2.LIZ();
                } else {
                    strLIZ = null;
                }
                if (!Intrinsics.areEqual(strLIZ, "")) {
                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    C18RI c18riLJJLIIIJLJLI3 = familiarTaskResponse.LJJLIIIJLJLI();
                    if (c18riLJJLIIIJLJLI3 != null) {
                        strLIZ2 = c18riLJJLIIIJLJLI3.LIZ();
                    }
                    SmartRouter.buildRoute(currentActivity, strLIZ2).open();
                    FamiliarTaskServiceImpl.LJIIIIZZ(str);
                    Disposable disposable = familiarTaskServiceImpl.LIZJ;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS169S1100000_44 aLambdaS169S1100000_44, Object obj) {
        String aid;
        Aweme aweme;
        List<FastShareTarget> it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((ForceFeedImShareGuidePresenter) aLambdaS169S1100000_44.l1).currentContactList = it;
        if (it.isEmpty()) {
            IMLog.i("no contact, reset gone");
            Object obj2 = FeedImShareGuideStatistics.LIZ;
            VideoItemParams videoItemParams = ((ForceFeedImShareGuidePresenter) aLambdaS169S1100000_44.l1).videoItemParams;
            if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            FeedImShareGuideStatistics.LIZ("empty_share", aid, aLambdaS169S1100000_44.s0, null, null, ((ForceFeedImShareGuidePresenter) aLambdaS169S1100000_44.l1).getClass().getSimpleName(), 24);
        } else {
            ForceFeedImShareGuidePresenter forceFeedImShareGuidePresenter = (ForceFeedImShareGuidePresenter) aLambdaS169S1100000_44.l1;
            VideoItemParams videoItemParams2 = forceFeedImShareGuidePresenter.videoItemParams;
            Intrinsics.checkNotNullExpressionValue(videoItemParams2, "access$getVideoItemParams$p$s1872926078(...)");
            forceFeedImShareGuidePresenter.tryShowModule(videoItemParams2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS169S1100000_44 aLambdaS169S1100000_44, Object obj) {
        String aid;
        Throwable th = (Throwable) obj;
        C0RK7 c0rk7 = C0RK7.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryTemplateInfo[] fail, ");
        sb.append(th);
        ToolsLogUtil.e(c0rk7, "MusicBeatTemplateAnchor_", StringBuilderCache.release(sb));
        BehaviorSubject<NewMvItem> behaviorSubject = ((MusicBeatTemplateAnchor) aLambdaS169S1100000_44.l1).z;
        if (behaviorSubject != null) {
            behaviorSubject.onError(th);
        }
        MusicBeatTemplateAnchor musicBeatTemplateAnchor = (MusicBeatTemplateAnchor) aLambdaS169S1100000_44.l1;
        String str = aLambdaS169S1100000_44.s0;
        Aweme aweme = musicBeatTemplateAnchor.l;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        MusicBeatTemplateAnchor.LJJIFFI(-1, str, aid, th.getMessage(), "", false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS169S1100000_44 aLambdaS169S1100000_44, Object obj) {
        Aweme awemeLIZIZ;
        User author;
        String nickname;
        Aweme awemeLIZIZ2;
        User author2;
        Aweme awemeLIZIZ3;
        List<TextExtraStruct> textExtra;
        boolean z;
        Object next;
        String userId;
        List<UserLiveStatus> listLIZIZ;
        LiveAtStatusObserver liveAtStatusObserver = LiveAtStatusObserver.LIZ;
        MensaContext mensaContext = (MensaContext) aLambdaS169S1100000_44.l1;
        List<C778190UXu> data = ((CheckUserLiveStatusResponse) obj).getData();
        liveAtStatusObserver.getClass();
        Aweme awemeLIZIZ4 = C19RT.LIZIZ(mensaContext);
        String nickname2 = null;
        boolean z2 = false;
        if (awemeLIZIZ4 != null && (awemeLIZIZ3 = C19RT.LIZIZ(mensaContext)) != null && (textExtra = awemeLIZIZ3.getTextExtra()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : textExtra) {
                if (((TextExtraStruct) obj2).getType() == 0) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : data) {
                C778190UXu c778190UXu = (C778190UXu) obj3;
                if (c778190UXu != null && c778190UXu.LIZ() == 2) {
                    arrayList3.add(obj3);
                }
            }
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                C778190UXu c778190UXu2 = (C778190UXu) it.next();
                if (c778190UXu2 != null && (listLIZIZ = c778190UXu2.LIZIZ()) != null) {
                    Iterator<T> it2 = listLIZIZ.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(it2.next());
                    }
                }
            }
            Iterator it3 = arrayList.iterator();
            while (true) {
                if (it3.hasNext()) {
                    TextExtraStruct textExtraStruct = (TextExtraStruct) it3.next();
                    Iterator it4 = arrayList2.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            next = it4.next();
                            UserLiveStatus userLiveStatus = (UserLiveStatus) next;
                            String userId2 = textExtraStruct.getUserId();
                            if (userId2 != null) {
                                long jLIZLLL = userLiveStatus.LIZLLL();
                                Long lSafeToLong = ExtKt.safeToLong(userId2);
                                if (lSafeToLong != null && jLIZLLL == lSafeToLong.longValue()) {
                                    break;
                                }
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    UserLiveStatus userLiveStatus2 = (UserLiveStatus) next;
                    if (userLiveStatus2 != null && userLiveStatus2.LIZJ() != 0 && (userId = textExtraStruct.getUserId()) != null) {
                        long jLIZLLL2 = userLiveStatus2.LIZLLL();
                        Long lSafeToLong2 = ExtKt.safeToLong(userId);
                        if (lSafeToLong2 != null && jLIZLLL2 == lSafeToLong2.longValue()) {
                            if (awemeLIZIZ4.liveAtStatusStart != textExtraStruct.getEnd()) {
                                awemeLIZIZ4.liveAtStatusStart = textExtraStruct.getEnd();
                                awemeLIZIZ4.liveAtRoomUserId = new Pair<>(Long.valueOf(userLiveStatus2.LIZJ()), Long.valueOf(userLiveStatus2.LIZLLL()));
                                z = true;
                            } else {
                                z = false;
                            }
                        }
                    }
                } else {
                    z = false;
                    if (awemeLIZIZ4.liveAtStatusStart != 0) {
                        awemeLIZIZ4.liveAtStatusStart = 0;
                        z2 = true;
                    }
                }
            }
            z2 = z;
        }
        if (z2) {
            LiveAtStatusObserver liveAtStatusObserver2 = LiveAtStatusObserver.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("from = ");
            sb.append(aLambdaS169S1100000_44.s0);
            sb.append("   开始更新  ");
            MensaContext mensaContext2 = (MensaContext) aLambdaS169S1100000_44.l1;
            if (mensaContext2 != null && (awemeLIZIZ2 = C19RT.LIZIZ(mensaContext2)) != null && (author2 = awemeLIZIZ2.getAuthor()) != null) {
                nickname = author2.getNickname();
            } else {
                nickname = null;
            }
            sb.append(nickname);
            String strRelease = StringBuilderCache.release(sb);
            liveAtStatusObserver2.getClass();
            LiveAtStatusObserver.LJIILLIIL(strRelease);
            C19TR c19tr = ((MensaContext) aLambdaS169S1100000_44.l1).getMParams().LJJIJIIJI;
            if (c19tr != null) {
                c19tr.clear();
            }
            ((MensaContext) aLambdaS169S1100000_44.l1).getTransformEngine().LIZJ("live_at", (MensaContext) aLambdaS169S1100000_44.l1, null);
            C978530bSi.LIZ.getClass();
            TransmitHandler transmitHandler = C978530bSi.LIZIZ;
            final MensaContext mensaContext3 = (MensaContext) aLambdaS169S1100000_44.l1;
            transmitHandler.postDelayed(new Runnable() { // from class: X.19TK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C19TR c19tr2 = mensaContext3.getMParams().LJJIJIIJI;
                    if (c19tr2 != null) {
                        c19tr2.LIZ();
                    }
                }
            }, 1300L);
        } else {
            LiveAtStatusObserver liveAtStatusObserver3 = LiveAtStatusObserver.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("from = ");
            sb2.append(aLambdaS169S1100000_44.s0);
            sb2.append("   没有需要更新的  ");
            MensaContext mensaContext4 = (MensaContext) aLambdaS169S1100000_44.l1;
            if (mensaContext4 != null && (awemeLIZIZ = C19RT.LIZIZ(mensaContext4)) != null && (author = awemeLIZIZ.getAuthor()) != null) {
                nickname2 = author.getNickname();
            }
            sb2.append(nickname2);
            String strRelease2 = StringBuilderCache.release(sb2);
            liveAtStatusObserver3.getClass();
            LiveAtStatusObserver.LJIILLIIL(strRelease2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS169S1100000_44(String str, CoCreatorInvitationAction coCreatorInvitationAction, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = coCreatorInvitationAction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS169S1100000_44(Function1 function1, Function1<? super AbstractC20719615vj, Unit> function12, String str) {
        super(1);
        this.$t = str;
        this.l1 = function1;
        this.s0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS169S1100000_44(ForceFeedImShareGuidePresenter forceFeedImShareGuidePresenter, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = forceFeedImShareGuidePresenter;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS169S1100000_44(DailyStickerDialogGuide dailyStickerDialogGuide, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = dailyStickerDialogGuide;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS169S1100000_44(XiGuaRelativeVideoHelper xiGuaRelativeVideoHelper, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = xiGuaRelativeVideoHelper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS169S1100000_44(FamiliarTaskServiceImpl familiarTaskServiceImpl, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = familiarTaskServiceImpl;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS169S1100000_44(Context context, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS169S1100000_44(MensaContext mensaContext, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = mensaContext;
        this.s0 = str;
    }
}
