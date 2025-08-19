package kotlin.jvm.internal;

import X.C0BBM;
import X.C0BBV;
import X.C0C07;
import X.C0C3F;
import X.C0C3I;
import X.C0C58;
import X.C0CAI;
import X.C0CB7;
import X.C0PZH;
import X.C0Q6W;
import X.C12M5;
import X.C1430760nE7;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C267220ASn;
import X.C271010Acy;
import X.C274780Aj3;
import X.C280800Asl;
import X.C288390BBy;
import X.C289760BHf;
import X.C289770BHg;
import X.C289860BHp;
import X.C289870BHq;
import X.C289910BHu;
import X.C295200Bat;
import X.C297250BeC;
import X.C307070Bu2;
import X.C307640Bux;
import X.C309360Bxj;
import X.C309420Bxp;
import X.C668970Q5s;
import X.InterfaceC1162204Zt;
import X.InterfaceC1448280ngN;
import X.InterfaceC1591810rPs;
import X.InterfaceC271210AdI;
import Y.AConsumerS94S0100000_6;
import Y.AObjectS67S0200000_6;
import android.util.Pair;
import android.view.Display;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.broadcast.widget.PreviewLiveInfoLocationWidget;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.ktv.common.model.api.GetHighScoreSungSongsResponse;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.AudioTalkSettingFragment;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.SettingLynxContainerFragment;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.VideoTalkSettingFragment;
import com.bytedance.android.live.liveinteract.plantform.core.LinkUserInfoCenterV2;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData;
import com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.revenue.battle.GuestBattleWidget;
import com.bytedance.android.live.liveinteract.videotalk.MultiLinkVideoTalkRoomGuestWidget;
import com.bytedance.android.live.liveinteract.videotalk.dialog.VideoTalkIntegrationPanelDailog;
import com.bytedance.android.live.liveinteract.wrds.LinkWRDSHelper;
import com.bytedance.android.live.livepkaudience.dialog.PkWithAudienceSettingDialog;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelite.view.LiveLiteCoverView;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel;
import com.bytedance.android.livesdk.link.model.bridge.IJoinChannelResultBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.microom.MicRoomAudienceTimeControlWidget;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS23S0200100_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public class ALambdaS77S0110000_6 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S0110000_6(PkWithAudienceSettingDialog pkWithAudienceSettingDialog, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = pkWithAudienceSettingDialog;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S0110000_6(boolean z, C289770BHg c289770BHg, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = c289770BHg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S0110000_6(boolean z, AudioTalkSettingFragment audioTalkSettingFragment, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = audioTalkSettingFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S0110000_6(boolean z, SettingLynxContainerFragment settingLynxContainerFragment, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = settingLynxContainerFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S0110000_6(boolean z, MultiLinkVideoTalkRoomGuestWidget multiLinkVideoTalkRoomGuestWidget, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = multiLinkVideoTalkRoomGuestWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S0110000_6(boolean z, VideoTalkIntegrationPanelDailog videoTalkIntegrationPanelDailog, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = videoTalkIntegrationPanelDailog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S0110000_6(boolean z, BaseOrderSongViewModel baseOrderSongViewModel, int i) {
        super(1);
        this.$t = i;
        this.z1 = z;
        this.l0 = baseOrderSongViewModel;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS77S0110000_6 aLambdaS77S0110000_6, Object obj) {
        if (aLambdaS77S0110000_6.z1) {
            ((MultiLinkVideoTalkRoomGuestWidget) aLambdaS77S0110000_6.l0).Hl("on particular white page show");
        } else {
            ((MultiLinkVideoTalkRoomGuestWidget) aLambdaS77S0110000_6.l0).Fl("on particular white page close", false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS77S0110000_6 aLambdaS77S0110000_6, Object obj) {
        Throwable th = (Throwable) obj;
        ((C0BBM) aLambdaS77S0110000_6.l0).LJFF = false;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        C0BBV c0bbv = ((C0BBM) aLambdaS77S0110000_6.l0).LIZ;
        Intrinsics.checkNotNull(th);
        c0bbv.LIZ(th, aLambdaS77S0110000_6.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS77S0110000_6 aLambdaS77S0110000_6, Object obj) {
        if (((IBaseUser) ((C1430760nE7) obj).data).getSecret() == 1) {
            PreviewLiveInfoLocationWidget previewLiveInfoLocationWidget = (PreviewLiveInfoLocationWidget) aLambdaS77S0110000_6.l0;
            previewLiveInfoLocationWidget.r = true;
            previewLiveInfoLocationWidget.contentView.setAlpha(0.5f);
        }
        PreviewLiveInfoLocationWidget previewLiveInfoLocationWidget2 = (PreviewLiveInfoLocationWidget) aLambdaS77S0110000_6.l0;
        previewLiveInfoLocationWidget2.s = true;
        if (previewLiveInfoLocationWidget2.r) {
            ToastUtil.centerToast(R.string.__res_0x7f11ab67);
        } else {
            previewLiveInfoLocationWidget2.vh(aLambdaS77S0110000_6.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS77S0110000_6 aLambdaS77S0110000_6, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof CustomApiServerException) {
            ToastUtil.centerToast(((ApiServerException) th).getPrompt());
        }
        ((Switch) ((AudioTalkSettingFragment) aLambdaS77S0110000_6.l0)._$_findCachedViewById(R.id.zo3)).setChecked(!aLambdaS77S0110000_6.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS77S0110000_6 aLambdaS77S0110000_6, Object obj) {
        final C0PZH c0pzhLIZIZ;
        final C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LinkUserInfoCenterV2 linkUserInfoCenterV2 = (LinkUserInfoCenterV2) aLambdaS77S0110000_6.l0;
        boolean z = aLambdaS77S0110000_6.z1;
        linkUserInfoCenterV2.getClass();
        if (C0Q6W.LJLJJI().LJFF() && z) {
            c0pzhLIZIZ = null;
        } else {
            c0pzhLIZIZ = LinkWRDSHelper.LIZIZ();
        }
        Set<Integer> set = LinkWRDSHelper.LIZ;
        Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: com.bytedance.android.live.liveinteract.wrds.LinkWRDSHelper$getWrdsObservableForListV2$1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<C12M5<NewPlayerInfoListData>> singleEmitter) {
                Intrinsics.checkNotNullParameter(singleEmitter, "singleEmitter");
                if (LinkWRDSHelper.LIZ() && c0pzhLIZIZ != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    c0pzhLIZIZ.al1().LIZLLL(it.LIZJ.getVersion(), LinkWRDSHelper.LIZJ()).take(1L).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(jCurrentTimeMillis, (long) it, (C12M5<IJoinChannelResultBridge>) singleEmitter, (SingleEmitter<C12M5<IJoinChannelResultBridge>>) 19), 217), new AConsumerS94S0100000_6((Function1) new ALambdaS23S0200100_6(jCurrentTimeMillis, (long) it, (C12M5<IJoinChannelResultBridge>) singleEmitter, (SingleEmitter<C12M5<IJoinChannelResultBridge>>) 20), 217));
                } else {
                    singleEmitter.onSuccess(it);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS77S0110000_6 aLambdaS77S0110000_6, Object obj) {
        PluginProperty<Boolean> pluginProperty = C0C07.LLJJ;
        Boolean boolValueOf = Boolean.valueOf(aLambdaS77S0110000_6.z1);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        TalkRoomLogUtils.LJJLIIIJJI(((CompoundButton) ((VideoTalkIntegrationPanelDailog) aLambdaS77S0110000_6.l0).findViewById(R.id.zpk)).isChecked(), aLambdaS77S0110000_6.z1, ((CompoundButton) ((VideoTalkIntegrationPanelDailog) aLambdaS77S0110000_6.l0).findViewById(R.id.zqm)).isChecked());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS77S0110000_6 aLambdaS77S0110000_6, Object obj) {
        PluginProperty<Boolean> pluginProperty = C0C07.LJLLILLLL;
        Boolean boolValueOf = Boolean.valueOf(aLambdaS77S0110000_6.z1);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        DataCenter dataCenter = ((AudioTalkSettingFragment) aLambdaS77S0110000_6.l0).l;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_voice_chat_pre_online_on", Boolean.valueOf(aLambdaS77S0110000_6.z1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS77S0110000_6 aLambdaS77S0110000_6, Object obj) {
        DataCenter dataCenter;
        PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.VIDEO_TALK_ROOM_PRE_LINKMIC;
        Boolean boolValueOf = Boolean.valueOf(aLambdaS77S0110000_6.z1);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        if (!aLambdaS77S0110000_6.z1 && (dataCenter = ((SettingLynxContainerFragment) aLambdaS77S0110000_6.l0).n) != null) {
            dataCenter.lambda$put$1("data_video_talk_dot_with_number_show", "");
        }
        ((SettingLynxContainerFragment) aLambdaS77S0110000_6.l0).c.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS77S0110000_6 aLambdaS77S0110000_6, Object obj) {
        Throwable th = (Throwable) obj;
        if (th instanceof CustomApiServerException) {
            ToastUtil.centerToast(((ApiServerException) th).getPrompt());
        }
        ((Switch) ((VideoTalkSettingFragment) aLambdaS77S0110000_6.l0)._$_findCachedViewById(R.id.zo3)).setChecked(!aLambdaS77S0110000_6.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS77S0110000_6 aLambdaS77S0110000_6, Object obj) {
        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119465));
        Switch r2 = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((VideoTalkSettingFragment) aLambdaS77S0110000_6.l0).JV(), R.id.zm2);
        Boolean boolLIZ = LiveInfraPluginProperties.VIDEO_TALK_ROOM_PRE_LINKMIC.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        r2.setChecked(boolLIZ.booleanValue());
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((VideoTalkSettingFragment) aLambdaS77S0110000_6.l0).JV(), R.id.zm2)).setEnabled(true);
        ALogger.e("err api", ((Throwable) obj).toString());
        if (aLambdaS77S0110000_6.z1) {
            ((VideoTalkSettingFragment) aLambdaS77S0110000_6.l0).c.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS77S0110000_6 aLambdaS77S0110000_6, Object obj) {
        NewPlayerInfoListData response = (NewPlayerInfoListData) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        LinkUserInfoCenterV2 linkUserInfoCenterV2 = (LinkUserInfoCenterV2) aLambdaS77S0110000_6.l0;
        linkUserInfoCenterV2.n = false;
        linkUserInfoCenterV2.LJIIJJI(response, "WRDS");
        if (new SSettingKey<Boolean>() { // from class: X.0CAK
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            RxBus.LIZJ().LIZ(new Object() { // from class: X.0Aie
            });
        }
        if (aLambdaS77S0110000_6.z1) {
            LinkUserInfoCenterV2 linkUserInfoCenterV22 = (LinkUserInfoCenterV2) aLambdaS77S0110000_6.l0;
            if (!linkUserInfoCenterV22.L) {
                linkUserInfoCenterV22.LJJIIJ(linkUserInfoCenterV22.e);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS77S0110000_6 aLambdaS77S0110000_6, Object obj) throws JSONException {
        Throwable e = (Throwable) obj;
        C309420Bxp c309420Bxp = C309420Bxp.LIZ;
        Intrinsics.checkNotNull(e);
        String currentState = ((GuestBattleWidget) aLambdaS77S0110000_6.l0).vh().LIZIZ;
        boolean z = aLambdaS77S0110000_6.z1;
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        if (z) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("current_state", currentState);
            C309420Bxp.LJIJ(e, jSONObject);
            c309420Bxp.LJIJJ("fetch_battle_info_failed", jSONObject);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#GuestBattleDebug# [preEnterRoom] [fetchGuestBattleInfo] failed ");
        sb.append(e);
        ALogger.e("[GuestBattle]GuestBattleWidget", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS77S0110000_6 aLambdaS77S0110000_6, Object obj) {
        String str;
        String str2;
        PluginProperty<Boolean> pluginProperty = C0C07.LJLLJ;
        Boolean boolValueOf = Boolean.valueOf(aLambdaS77S0110000_6.z1);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        PluginProperty<Boolean> pluginProperty2 = C0C07.LJLLL;
        Boolean bool = Boolean.TRUE;
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, bool);
        ((AudioTalkSettingFragment) aLambdaS77S0110000_6.l0).c.dismiss();
        if (aLambdaS77S0110000_6.z1) {
            str = "stage_enlarge";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        HashMap map = new HashMap();
        AudioTalkSettingFragment audioTalkSettingFragment = (AudioTalkSettingFragment) aLambdaS77S0110000_6.l0;
        if (!LinkMicPlayMode.isEqualOnVoice(audioTalkSettingFragment.getRoom())) {
            str2 = "radio";
        } else {
            str2 = "party";
        }
        audioTalkSettingFragment.CV(str2, "radio", map);
        map.put("layout_type", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_layout_change", map, IRoom.class, C274780Aj3.class);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS77S0110000_6 aLambdaS77S0110000_6, Object obj) {
        C289760BHf value;
        C288390BBy response = (C288390BBy) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ArrayList arrayList = new ArrayList();
        if (!Lists.isEmpty(response.LIZIZ)) {
            if (aLambdaS77S0110000_6.z1 && (value = InterfaceC1448280ngN.LIZ.getValue()) != null) {
                C289770BHg c289770BHg = (C289770BHg) aLambdaS77S0110000_6.l0;
                long jLIZ = value.LIZ();
                C289860BHp<Long> c289860BHp = c289770BHg.y;
                c289860BHp.getClass();
                if (jLIZ > ((Number) C289870BHq.LIZIZ(c289860BHp)).longValue()) {
                    arrayList.add(value);
                }
            }
            arrayList.addAll(response.LIZIZ);
        }
        R r = response.LIZJ;
        ((FeedExtra) r).g = r.now;
        ((C289770BHg) aLambdaS77S0110000_6.l0).x.postValue(Integer.valueOf(((FeedExtra) r).k));
        return Pair.create(arrayList, response.LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS77S0110000_6 aLambdaS77S0110000_6, Object obj) {
        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119465));
        Switch r2 = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((AudioTalkSettingFragment) aLambdaS77S0110000_6.l0).EV(), R.id.zm2);
        Boolean boolLIZ = LiveInfraPluginProperties.VIDEO_TALK_ROOM_PRE_LINKMIC.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        r2.setChecked(boolLIZ.booleanValue());
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((AudioTalkSettingFragment) aLambdaS77S0110000_6.l0).EV(), R.id.zm2)).setEnabled(true);
        ALogger.e("err api", ((Throwable) obj).toString());
        if (aLambdaS77S0110000_6.z1) {
            ((AudioTalkSettingFragment) aLambdaS77S0110000_6.l0).c.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS77S0110000_6 aLambdaS77S0110000_6, Object obj) {
        String str;
        String str2;
        ((Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((VideoTalkSettingFragment) aLambdaS77S0110000_6.l0).JV(), R.id.zrh)).setChecked(aLambdaS77S0110000_6.z1);
        PluginProperty<Boolean> pluginProperty = C0C07.LLJJJ;
        Boolean boolValueOf = Boolean.valueOf(aLambdaS77S0110000_6.z1);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        HashMap map = new HashMap();
        map.put("anchor_id", ((VideoTalkSettingFragment) aLambdaS77S0110000_6.l0).getRoom().getAnchorId());
        map.put("room_id", String.valueOf(((VideoTalkSettingFragment) aLambdaS77S0110000_6.l0).getRoom().getId()));
        if (((VideoTalkSettingFragment) aLambdaS77S0110000_6.l0).l) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("room_orientation", str);
        if (aLambdaS77S0110000_6.z1) {
            str2 = "on";
        } else {
            str2 = "off";
        }
        map.put("gift_guest_switch_type", str2);
        map.put("send_gift_scene", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).changeMode2String(32));
        MiddlewareLiveLogger.inst().sendLog("gift_guest_switch", map, C274780Aj3.class, IRoom.class);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS77S0110000_6 aLambdaS77S0110000_6, Object obj) {
        C12M5 response = (C12M5) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        ((LinkUserInfoCenterV2) aLambdaS77S0110000_6.l0).f5927m = false;
        List<ILinkPlayerInfoBridge> playerInfo = ((PlayerInfoListData) response.LIZJ).getPlayerInfo();
        long totalCount = ((PlayerInfoListData) response.LIZJ).getTotalCount();
        if (Lists.isEmpty(playerInfo)) {
            ((LinkUserInfoCenterV2) aLambdaS77S0110000_6.l0).h.clear();
        } else {
            ((LinkUserInfoCenterV2) aLambdaS77S0110000_6.l0).h.clear();
            CopyOnWriteArrayList<ILinkPlayerInfoBridge> copyOnWriteArrayList = ((LinkUserInfoCenterV2) aLambdaS77S0110000_6.l0).h;
            Intrinsics.checkNotNull(playerInfo);
            copyOnWriteArrayList.addAll(playerInfo);
        }
        C0CB7.LJJJJZ(totalCount, aLambdaS77S0110000_6.z1, false);
        if (aLambdaS77S0110000_6.z1) {
            LinkUserInfoCenterV2 linkUserInfoCenterV2 = (LinkUserInfoCenterV2) aLambdaS77S0110000_6.l0;
            linkUserInfoCenterV2.LJJIIJ(linkUserInfoCenterV2.h);
        }
        ((LinkUserInfoCenterV2) aLambdaS77S0110000_6.l0).LJJIL();
        C0C58.LJIIL().getClass();
        Iterator it = ((ArrayList) ((LinkUserInfoCenterV2) aLambdaS77S0110000_6.l0).p).iterator();
        while (it.hasNext()) {
            ((C0CAI) it.next()).LJIIZILJ(((LinkUserInfoCenterV2) aLambdaS77S0110000_6.l0).h, totalCount, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS77S0110000_6 aLambdaS77S0110000_6, Object obj) {
        String str;
        String str2;
        ((Switch) ((PkWithAudienceSettingDialog) aLambdaS77S0110000_6.l0).findViewById(R.id.tf1)).setChecked(aLambdaS77S0110000_6.z1);
        PluginProperty<Boolean> pluginProperty = C0C07.LLJJJ;
        Boolean boolValueOf = Boolean.valueOf(aLambdaS77S0110000_6.z1);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        HashMap map = new HashMap();
        map.put("anchor_id", ((PkWithAudienceSettingDialog) aLambdaS77S0110000_6.l0).getRoom().getOwnerUserIdString());
        map.put("room_id", String.valueOf(((PkWithAudienceSettingDialog) aLambdaS77S0110000_6.l0).getRoom().getId()));
        if (((PkWithAudienceSettingDialog) aLambdaS77S0110000_6.l0).isVertical()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("room_orientation", str);
        if (aLambdaS77S0110000_6.z1) {
            str2 = "on";
        } else {
            str2 = "off";
        }
        map.put("gift_guest_switch_type", str2);
        map.put("send_gift_scene", "video_anchor_pk");
        C297250BeC.LJIILIIL(Integer.valueOf(C267220ASn.LIZ()), map);
        C2359291HGy.LIZLLL().sendLog("gift_guest_switch", map, C274780Aj3.class, Room.class);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS77S0110000_6 aLambdaS77S0110000_6, Object obj) {
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> playing;
        LifecycleOwner it = (LifecycleOwner) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LiveLiteCoverView liveLiteCoverView = (LiveLiteCoverView) aLambdaS77S0110000_6.l0;
        boolean z = aLambdaS77S0110000_6.z1;
        LivePlayerView livePlayerView = liveLiteCoverView.l;
        if (livePlayerView != null) {
            IRoomEventHub eventHub2 = livePlayerView.getClient().getEventHub();
            C280800Asl.LIZ(eventHub2.getVideoSizeChanged(), z, it, liveLiteCoverView.H);
            C280800Asl.LIZ(eventHub2.getPlayComplete(), z, it, liveLiteCoverView.I);
            C280800Asl.LIZ(eventHub2.getPlayResume(), z, it, liveLiteCoverView.f6221J);
            C280800Asl.LIZ(eventHub2.getSeiUpdate(), z, it, liveLiteCoverView.K);
            C280800Asl.LIZ(eventHub2.getPlayPrepared(), z, it, new AObjectS67S0200000_6(liveLiteCoverView, livePlayerView, 3));
            C280800Asl.LIZ(eventHub2.getPlayerMediaError(), z, it, new AObjectS67S0200000_6(liveLiteCoverView, livePlayerView, 4));
            C280800Asl.LIZ(eventHub2.getReleased(), z, it, new AObjectS67S0200000_6(liveLiteCoverView, livePlayerView, 5));
            C280800Asl.LIZ(eventHub2.getFirstFrame(), z, it, new AObjectS67S0200000_6(liveLiteCoverView, livePlayerView, 6));
            ILivePlayerClient iLivePlayerClient = liveLiteCoverView.f6223m;
            if (iLivePlayerClient == null || (eventHub = iLivePlayerClient.getEventHub()) == null || (playing = eventHub.getPlaying()) == null || !Intrinsics.areEqual(playing.getValue(), Boolean.TRUE)) {
                TimonTransmit.android_view_View_postDelayed(liveLiteCoverView, liveLiteCoverView.G, 1000L);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS77S0110000_6 aLambdaS77S0110000_6, Object obj) {
        int rotation;
        String str;
        String str2;
        ((Switch) ((AudioTalkSettingFragment) aLambdaS77S0110000_6.l0)._$_findCachedViewById(R.id.zrh)).setChecked(aLambdaS77S0110000_6.z1);
        PluginProperty<Boolean> pluginProperty = C0C07.LL;
        Boolean boolValueOf = Boolean.valueOf(aLambdaS77S0110000_6.z1);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        HashMap map = new HashMap();
        map.put("anchor_id", ((AudioTalkSettingFragment) aLambdaS77S0110000_6.l0).getRoom().getOwnerUserIdString());
        map.put("room_id", String.valueOf(((AudioTalkSettingFragment) aLambdaS77S0110000_6.l0).getRoom().getId()));
        Object systemService = ((AudioTalkSettingFragment) aLambdaS77S0110000_6.l0).requireContext().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            rotation = defaultDisplay.getRotation();
        } else {
            rotation = 0;
        }
        if (rotation != 0 && rotation != 2) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("room_orientation", str);
        if (aLambdaS77S0110000_6.z1) {
            str2 = "on";
        } else {
            str2 = "off";
        }
        map.put("gift_guest_switch_type", str2);
        map.put("send_gift_scene", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).changeMode2String(8));
        MiddlewareLiveLogger.inst().sendLog("gift_guest_switch", map, C274780Aj3.class, IRoom.class);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS77S0110000_6 aLambdaS77S0110000_6, Object obj) {
        int rotation;
        String str;
        String str2;
        ((Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((AudioTalkSettingFragment) aLambdaS77S0110000_6.l0).EV(), R.id.a9x)).setChecked(aLambdaS77S0110000_6.z1);
        PluginProperty<Boolean> pluginProperty = C0C07.LLJJIJI;
        Boolean boolValueOf = Boolean.valueOf(aLambdaS77S0110000_6.z1);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        HashMap map = new HashMap();
        map.put("anchor_id", ((AudioTalkSettingFragment) aLambdaS77S0110000_6.l0).getRoom().getOwnerUserIdString());
        map.put("room_id", String.valueOf(((AudioTalkSettingFragment) aLambdaS77S0110000_6.l0).getRoom().getId()));
        Object systemService = ((AudioTalkSettingFragment) aLambdaS77S0110000_6.l0).requireContext().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            rotation = defaultDisplay.getRotation();
        } else {
            rotation = 0;
        }
        if (rotation != 0 && rotation != 2) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("room_orientation", str);
        if (aLambdaS77S0110000_6.z1) {
            str2 = "on";
        } else {
            str2 = "off";
        }
        map.put("action_type", str2);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_guest_gift_setting_click", map, C274780Aj3.class, IRoom.class);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS77S0110000_6 aLambdaS77S0110000_6, Object obj) {
        int rotation;
        String str;
        String str2;
        ((Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((VideoTalkSettingFragment) aLambdaS77S0110000_6.l0).JV(), R.id._4jk_res_0x7f0ac62b)).setChecked(aLambdaS77S0110000_6.z1);
        PluginProperty<Boolean> pluginProperty = C0C07.LLJJIJI;
        Boolean boolValueOf = Boolean.valueOf(aLambdaS77S0110000_6.z1);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        HashMap map = new HashMap();
        map.put("anchor_id", ((VideoTalkSettingFragment) aLambdaS77S0110000_6.l0).getRoom().getAnchorId());
        map.put("room_id", String.valueOf(((VideoTalkSettingFragment) aLambdaS77S0110000_6.l0).getRoom().getId()));
        Object systemService = ((VideoTalkSettingFragment) aLambdaS77S0110000_6.l0).requireContext().getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            rotation = defaultDisplay.getRotation();
        } else {
            rotation = 0;
        }
        if (rotation != 0 && rotation != 2) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("room_orientation", str);
        if (aLambdaS77S0110000_6.z1) {
            str2 = "on";
        } else {
            str2 = "off";
        }
        map.put("action_type", str2);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_guest_gift_setting_click", map, C274780Aj3.class, IRoom.class);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS77S0110000_6 aLambdaS77S0110000_6, Object obj) throws JSONException {
        String totoalCount;
        int i;
        boolean zBooleanValue;
        IBaseUser currentUser;
        String str;
        IInteractService iInteractService;
        IInteractService iInteractService2;
        IInteractService iInteractService3;
        InterfaceC271210AdI interactAudienceService;
        C0C3I audioTalkService;
        C0C3F videoTalkService;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        GetHighScoreSungSongsResponse getHighScoreSungSongsResponse;
        C12M5 c12m5 = (C12M5) obj;
        if (c12m5 == null || (getHighScoreSungSongsResponse = (GetHighScoreSungSongsResponse) c12m5.LIZJ) == null || (totoalCount = getHighScoreSungSongsResponse.getTotoalCount()) == null) {
            totoalCount = "";
        }
        String ownerUserIdString = null;
        if (aLambdaS77S0110000_6.z1) {
            String str2 = (String) ((Map) C668970Q5s.LJLJL.getValue(null, C668970Q5s.LIZ[84])).get("personal_card_url");
            if (str2 == null) {
                str2 = "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/social_ktv_lynx_douyin/pages/personal_card/template.js?initialProps=%5B%22current_user%22%2C%22current_room%22%5D";
            }
            boolean zIsInKtvState = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isInKtvState(1);
            boolean zIsInKtvState2 = ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isInKtvState(8);
            if (zIsInKtvState) {
                i = 0;
            } else if (zIsInKtvState2) {
                i = 1;
            } else {
                i = 2;
            }
            Boolean boolIsAnchor = C309360Bxj.LJIIJ().isAnchor();
            if (boolIsAnchor != null) {
                zBooleanValue = boolIsAnchor.booleanValue();
                if (zBooleanValue) {
                    str = "anchor";
                }
                interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
                if (interfaceC1591810rPsLJIIJ != null && (room = interfaceC1591810rPsLJIIJ.getRoom()) != null && (value = room.getValue()) != null) {
                    ownerUserIdString = value.getOwnerUserIdString();
                }
                String strLIZ = C295200Bat.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append("&high_score_count_str=");
                sb.append(totoalCount);
                sb.append("&ktv_midi_record_scene=");
                sb.append(i);
                sb.append("&user_type=");
                sb.append(str);
                sb.append("&anchor_id=");
                sb.append(ownerUserIdString);
                sb.append("&play_mode=");
                sb.append(strLIZ);
                C307640Bux.LIZIZ(((BaseOrderSongViewModel) aLambdaS77S0110000_6.l0).r, new ALambdaS66S1000000_15(StringBuilderCache.release(sb), 5));
            } else {
                zBooleanValue = false;
            }
            ((BaseOrderSongViewModel) aLambdaS77S0110000_6.l0).getClass();
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
                currentUser = iMiddlewareUserCenterUser.getCurrentUser();
            } else {
                currentUser = null;
            }
            if ((currentUser instanceof IBaseUser) && currentUser != null && (((iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (videoTalkService = iInteractService.getVideoTalkService()) != null && videoTalkService.LJJIII(currentUser.getIdString(), zBooleanValue)) || (((iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (audioTalkService = iInteractService2.getAudioTalkService()) != null && audioTalkService.T(currentUser.getIdString(), zBooleanValue)) || ((iInteractService3 = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (interactAudienceService = iInteractService3.getInteractAudienceService()) != null && ((C307070Bu2) interactAudienceService).LJJIJLIJ(currentUser, zBooleanValue))))) {
                str = "guest";
            } else {
                str = "user";
            }
            interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
            if (interfaceC1591810rPsLJIIJ != null) {
                ownerUserIdString = value.getOwnerUserIdString();
            }
            String strLIZ2 = C295200Bat.LIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str2);
            sb2.append("&high_score_count_str=");
            sb2.append(totoalCount);
            sb2.append("&ktv_midi_record_scene=");
            sb2.append(i);
            sb2.append("&user_type=");
            sb2.append(str);
            sb2.append("&anchor_id=");
            sb2.append(ownerUserIdString);
            sb2.append("&play_mode=");
            sb2.append(strLIZ2);
            C307640Bux.LIZIZ(((BaseOrderSongViewModel) aLambdaS77S0110000_6.l0).r, new ALambdaS66S1000000_15(StringBuilderCache.release(sb2), 5));
        } else {
            C271010Acy value2 = ((BaseOrderSongViewModel) aLambdaS77S0110000_6.l0).r.getValue();
            if (value2 != null) {
                ownerUserIdString = value2.LJII;
            }
            if (!Intrinsics.areEqual(totoalCount, ownerUserIdString)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("eventName", "event_ktv_high_score_count_update");
                jSONObject.put("high_score_count_str", totoalCount);
                ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).sendEventToAllJsBridges("H5_webcastNotification", jSONObject);
            }
        }
        C307640Bux.LIZIZ(((BaseOrderSongViewModel) aLambdaS77S0110000_6.l0).r, new ALambdaS66S1000000_15(totoalCount, 6));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$23(kotlin.jvm.internal.ALambdaS77S0110000_6 r14, java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 683
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS77S0110000_6.invoke$23(kotlin.jvm.internal.ALambdaS77S0110000_6, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S0110000_6(C0BBM c0bbm, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0bbm;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S0110000_6(AudioTalkSettingFragment audioTalkSettingFragment, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = audioTalkSettingFragment;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S0110000_6(PreviewLiveInfoLocationWidget previewLiveInfoLocationWidget, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = previewLiveInfoLocationWidget;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S0110000_6(GuestBattleWidget guestBattleWidget, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = guestBattleWidget;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S0110000_6(LiveLiteCoverView liveLiteCoverView, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = liveLiteCoverView;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S0110000_6(LinkUserInfoCenterV2 linkUserInfoCenterV2, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = linkUserInfoCenterV2;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S0110000_6(VideoTalkSettingFragment videoTalkSettingFragment, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = videoTalkSettingFragment;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS77S0110000_6(MicRoomAudienceTimeControlWidget micRoomAudienceTimeControlWidget, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = micRoomAudienceTimeControlWidget;
        this.z1 = z;
    }
}
