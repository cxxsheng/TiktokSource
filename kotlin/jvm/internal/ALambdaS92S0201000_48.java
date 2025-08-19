package kotlin.jvm.internal;

import X.C1D3Z;
import X.C1D4H;
import X.C1D4I;
import X.C1D4K;
import X.C1D4N;
import X.C1D4T;
import X.C1DCK;
import X.C1DCN;
import X.C1DCO;
import X.C1DQS;
import X.C1DRL;
import X.C1DTH;
import X.C2246341CpJ;
import X.C2264761Ddv;
import X.C537801wT;
import X.C821320W3r;
import X.C821330W3s;
import X.InterfaceC2265001DeJ;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.familiar.dot.registry.NewFriendRegistry;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.ImInnerPushManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.music.aimusic.IAIChooseMusicManager;
import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.panel.list.tabs.RecommendMusicListView;
import com.ss.android.ugc.aweme.privacy.DuetAndDownloadPermissionDialog;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.projectscreen_impl.data.CastDataHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.ugc.aweme.XiGuaBaseInfo;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public class ALambdaS92S0201000_48 extends Lambda implements Function1 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS92S0201000_48(int i, int i2, C1DCO<User> c1dco, C1DCO<User> c1dco2) {
        super(1);
        this.$t = c1dco2;
        this.i2 = i;
        this.l1 = i2;
        this.l0 = c1dco;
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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS92S0201000_48 aLambdaS92S0201000_48, Object obj) {
        final Message message = (Message) obj;
        final NotificationContent notificationContent = (NotificationContent) aLambdaS92S0201000_48.l1;
        final int i = aLambdaS92S0201000_48.i2;
        final Context context = (Context) aLambdaS92S0201000_48.l0;
        C537801wT.LIZIZ(new Runnable() { // from class: X.1Cnl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                NotificationContent.enterCurrentConversation$jumpWithTargetMsg(notificationContent, i, context, message);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS92S0201000_48 aLambdaS92S0201000_48, Object obj) {
        ((DuetAndDownloadPermissionDialog) aLambdaS92S0201000_48.l1).showToast(R.string.__res_0x7f116bd8);
        DuetAndDownloadPermissionDialog duetAndDownloadPermissionDialog = (DuetAndDownloadPermissionDialog) aLambdaS92S0201000_48.l1;
        duetAndDownloadPermissionDialog.reportXGPermissionEvent((Aweme) aLambdaS92S0201000_48.l0, false, duetAndDownloadPermissionDialog.getMPermission(), Integer.valueOf(aLambdaS92S0201000_48.i2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS92S0201000_48 aLambdaS92S0201000_48, Object obj) {
        PrivacyPermissionService.LIZIZ.LJJIFFI(new C821330W3s(new C821320W3r("awe_privacy_panel_data_request_result", 0, "friends_list")));
        C1DCK.LIZ(C1DCN.LIZ(aLambdaS92S0201000_48.i2, (C1DCO) aLambdaS92S0201000_48.l1, (C1DCO) aLambdaS92S0201000_48.l0, new ALambdaS932S0100000_48((Throwable) obj, 334)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS92S0201000_48 aLambdaS92S0201000_48, Object obj) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_code", -300012);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playInfo为空:Get video info failed. Message : ");
        sb.append(((Throwable) obj).getMessage());
        jSONObject.put("failed_reason", StringBuilderCache.release(sb));
        C2264761Ddv.LIZLLL(jSONObject);
        ICastService iCastService = CastDataHelper.LIZ;
        CastDataHelper.LJII((Aweme) aLambdaS92S0201000_48.l0, aLambdaS92S0201000_48.i2, (InterfaceC2265001DeJ) aLambdaS92S0201000_48.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS92S0201000_48 aLambdaS92S0201000_48, Object obj) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_code", -300012);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playInfo为空:Get video info failed. Message : ");
        sb.append(((Throwable) obj).getMessage());
        jSONObject.put("failed_reason", StringBuilderCache.release(sb));
        C2264761Ddv.LIZLLL(jSONObject);
        ICastService iCastService = CastDataHelper.LIZ;
        CastDataHelper.LJII((Aweme) aLambdaS92S0201000_48.l0, aLambdaS92S0201000_48.i2, (InterfaceC2265001DeJ) aLambdaS92S0201000_48.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS92S0201000_48 aLambdaS92S0201000_48, Object obj) {
        String str;
        C1D4N build = (C1D4N) obj;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        C1D4I c1d4i = ((C1D4K) aLambdaS92S0201000_48.l0).LIZIZ;
        if (c1d4i != null) {
            Bundle bundle = new Bundle();
            NewFriendRegistry newFriendRegistry = (NewFriendRegistry) aLambdaS92S0201000_48.l1;
            int i = aLambdaS92S0201000_48.i2;
            newFriendRegistry.getClass();
            if (NewFriendRegistry.LJIIIIZZ()) {
                str = "familiar_friends_request_icon_bubble";
            } else {
                str = "familiar_friends_request_avatar_bubble";
            }
            C1D4H.LJ(bundle, str);
            bundle.putString("dot_type", "new_mate_bubble");
            bundle.putString("familiar_ui_count", "click_mate_bubble");
            bundle.putInt("number_in_bubble", i);
            build.LIZIZ = CollectionsKt__CollectionsJVMKt.listOf(new C1D4T(bundle, c1d4i));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS92S0201000_48 aLambdaS92S0201000_48, Object obj) {
        if (((BaseResponse) obj).error_code == 0) {
            XiGuaBaseInfo xiGuaBaseInfo = ((Aweme) aLambdaS92S0201000_48.l0).xiguaBaseInfo;
            if (xiGuaBaseInfo != null) {
                xiGuaBaseInfo.status = ((DuetAndDownloadPermissionDialog) aLambdaS92S0201000_48.l1).mXGPermission;
            }
            IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
            if (iAwemeServiceLJIJI != null) {
                iAwemeServiceLJIJI.LLIIIZ(((DuetAndDownloadPermissionDialog) aLambdaS92S0201000_48.l1).mAweme);
            }
            ((DuetAndDownloadPermissionDialog) aLambdaS92S0201000_48.l1).showToast(R.string.__res_0x7f116bd9);
            DuetAndDownloadPermissionDialog duetAndDownloadPermissionDialog = (DuetAndDownloadPermissionDialog) aLambdaS92S0201000_48.l1;
            duetAndDownloadPermissionDialog.reportXGPermissionEvent((Aweme) aLambdaS92S0201000_48.l0, true, duetAndDownloadPermissionDialog.getMPermission(), Integer.valueOf(aLambdaS92S0201000_48.i2));
        } else {
            ((DuetAndDownloadPermissionDialog) aLambdaS92S0201000_48.l1).showToast(R.string.__res_0x7f116bd8);
            DuetAndDownloadPermissionDialog duetAndDownloadPermissionDialog2 = (DuetAndDownloadPermissionDialog) aLambdaS92S0201000_48.l1;
            duetAndDownloadPermissionDialog2.reportXGPermissionEvent((Aweme) aLambdaS92S0201000_48.l0, false, duetAndDownloadPermissionDialog2.getMPermission(), Integer.valueOf(aLambdaS92S0201000_48.i2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS92S0201000_48 aLambdaS92S0201000_48, Object obj) {
        CheckResult it = (CheckResult) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getPass()) {
            IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushManager_addToImAssembleList success", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(((TraceLog) aLambdaS92S0201000_48.l1).LIZ)), TuplesKt.to("cid", ((Message) aLambdaS92S0201000_48.l0).getConversationId())));
            ImInnerPushManager.mIMAssembleMessageList.add(new C2246341CpJ((Message) aLambdaS92S0201000_48.l0, aLambdaS92S0201000_48.i2));
        } else {
            IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushManager_addToImAssembleList failed", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(((TraceLog) aLambdaS92S0201000_48.l1).LIZ)), TuplesKt.to("cid", ((Message) aLambdaS92S0201000_48.l0).getConversationId()), TuplesKt.to(MiPushCommandMessage.KEY_REASON, it.getReason())));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.1DTF] */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS92S0201000_48 aLambdaS92S0201000_48, Object obj) {
        String mid;
        Integer channelId;
        Music music;
        ((Number) obj).intValue();
        final C1DTH adapter = ((RecommendMusicListView) aLambdaS92S0201000_48.l1).getAdapter();
        if (adapter != null) {
            int i = aLambdaS92S0201000_48.i2;
            final RecommendMusicListView recommendMusicListView = (RecommendMusicListView) aLambdaS92S0201000_48.l1;
            final Activity activity = (Activity) aLambdaS92S0201000_48.l0;
            final MusicBuzModel musicBuzModelLLLLLLJ = adapter.LLLLLLJ(i);
            String mid2 = null;
            if (musicBuzModelLLLLLLJ != null && (music = musicBuzModelLLLLLLJ.getMusic()) != null) {
                mid = music.getMid();
            } else {
                mid = null;
            }
            String musicId = String.valueOf(mid);
            MusicEditMobParams params = adapter.n;
            Intrinsics.checkNotNullParameter(musicId, "musicId");
            Intrinsics.checkNotNullParameter(params, "params");
            C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
            HashMap map = new HashMap();
            map.put("creation_id", params.LIZ);
            map.put("enter_from", params.LJ.invoke());
            map.put("music_id", musicId);
            map.put("user_id", IMusicExternalServiceKt.LIZ().LJI().getCurUserId());
            c1dqsLJIIJ.onEventV3("dislike_music_click", map);
            IAIChooseMusicManager iAIChooseMusicManager = adapter.v;
            if (iAIChooseMusicManager != 0) {
                boolean z = recommendMusicListView.h;
                if (musicBuzModelLLLLLLJ != null) {
                    channelId = musicBuzModelLLLLLLJ.getChannelId();
                    Music music2 = musicBuzModelLLLLLLJ.getMusic();
                    if (music2 != null) {
                        mid2 = music2.getMid();
                    }
                } else {
                    channelId = null;
                }
                iAIChooseMusicManager.LJIIL(z, channelId, mid2, new C1DRL() { // from class: X.1DTF
                    @Override // X.C1DRL
                    public final void onFail() throws Resources.NotFoundException {
                        InterfaceC2259521DPf interfaceC2259521DPfLIZJ = IMusicExternalServiceKt.LIZ().LIZJ();
                        Activity activity2 = activity;
                        String string = activity2.getResources().getString(R.string.__res_0x7f112546);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        interfaceC2259521DPfLIZJ.LIZ(activity2, string);
                    }

                    @Override // X.C1DRL
                    public final void LIZ(Integer num) throws Resources.NotFoundException {
                        boolean z2;
                        Music music3;
                        if (num != null) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2 && num != null && num.intValue() == 0) {
                            MusicBuzModel musicBuzModel = musicBuzModelLLLLLLJ;
                            if (musicBuzModel != null && (music3 = musicBuzModel.getMusic()) != null && music3.getMid() != null) {
                                RecommendMusicListView recommendMusicListView2 = recommendMusicListView;
                                MusicBuzModel musicBuzModel2 = musicBuzModelLLLLLLJ;
                                C1DTH c1dth = adapter;
                                int iLIZ = C2259101DNp.LIZ(recommendMusicListView2.getAdapter().i, musicBuzModel2);
                                if (iLIZ > -1) {
                                    List<T> list = c1dth.i;
                                    if (list != 0) {
                                        list.remove(iLIZ);
                                    }
                                    c1dth.notifyItemRemoved(iLIZ);
                                    int i2 = c1dth.q;
                                    if (iLIZ == i2) {
                                        C1DTC musicContentViewListener = recommendMusicListView2.getMusicContentViewListener();
                                        if (musicContentViewListener != null) {
                                            musicContentViewListener.LJII(-1);
                                        }
                                        C1DTC musicContentViewListener2 = recommendMusicListView2.getMusicContentViewListener();
                                        if (musicContentViewListener2 != null) {
                                            musicContentViewListener2.LJIIIIZZ();
                                        }
                                    } else if (iLIZ < i2) {
                                        int i3 = i2 - 1;
                                        c1dth.q = i3;
                                        c1dth.LLLLLLL(i3, false);
                                    }
                                }
                            }
                            C1DRJ c1drj = recommendMusicListView.H;
                            List<MusicBuzModel> list2 = null;
                            if (c1drj != null) {
                                list2 = c1drj.LIZ;
                            }
                            if (TypeIntrinsics.isMutableList(list2) && list2 != null) {
                                TypeIntrinsics.asMutableCollection(list2).remove(musicBuzModelLLLLLLJ);
                            }
                            InterfaceC2259521DPf interfaceC2259521DPfLIZJ = IMusicExternalServiceKt.LIZ().LIZJ();
                            Activity activity2 = activity;
                            String string = activity2.getResources().getString(R.string.__res_0x7f112547);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            interfaceC2259521DPfLIZJ.LIZIZ(activity2, string);
                            return;
                        }
                        InterfaceC2259521DPf interfaceC2259521DPfLIZJ2 = IMusicExternalServiceKt.LIZ().LIZJ();
                        Activity activity3 = activity;
                        String string2 = activity3.getResources().getString(R.string.__res_0x7f112546);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        interfaceC2259521DPfLIZJ2.LIZ(activity3, string2);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b8  */
    /* JADX WARN: Type inference failed for: r4v4, types: [X.1D4Q] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS92S0201000_48 r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS92S0201000_48.invoke$0(kotlin.jvm.internal.ALambdaS92S0201000_48, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS92S0201000_48(C1D4K c1d4k, NewFriendRegistry newFriendRegistry, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c1d4k;
        this.l1 = newFriendRegistry;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS92S0201000_48(NewFriendRegistry newFriendRegistry, C1D3Z c1d3z, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = newFriendRegistry;
        this.l0 = c1d3z;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS92S0201000_48(RecommendMusicListView recommendMusicListView, int i, Activity activity, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = recommendMusicListView;
        this.i2 = i;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS92S0201000_48(Aweme aweme, DuetAndDownloadPermissionDialog duetAndDownloadPermissionDialog, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = aweme;
        this.l1 = duetAndDownloadPermissionDialog;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS92S0201000_48(TraceLog traceLog, Message message, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = traceLog;
        this.l0 = message;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS92S0201000_48(DuetAndDownloadPermissionDialog duetAndDownloadPermissionDialog, Aweme aweme, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = duetAndDownloadPermissionDialog;
        this.l0 = aweme;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS92S0201000_48(Aweme aweme, int i, InterfaceC2265001DeJ interfaceC2265001DeJ, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = aweme;
        this.i2 = i;
        this.l1 = interfaceC2265001DeJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS92S0201000_48(NotificationContent notificationContent, int i, Context context, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = notificationContent;
        this.i2 = i;
        this.l0 = context;
    }
}
