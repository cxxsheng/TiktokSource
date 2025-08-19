package com.ss.android.ugc.aweme.minigame.merge.cloudgame;

import X.C0JFA;
import X.C0JFL;
import X.C473250IaO;
import X.C473260IaP;
import X.C481550Inm;
import X.C482310Ip0;
import X.C489900J2z;
import Y.ACListenerS40S0100000_2;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.cloudplay.common.api.CloudPlayer;
import com.bytedance.cloudplay.common.model.VideoFrame;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.cloudgame.CloudMiniGameUIService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.cloudminigame.base.XPlayState;
import com.minigame.merge.miniapp.cloudminigame.view.CloudMiniGameTipDialog;
import com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class XGroundPlayerListener implements PlayerListener {
    public final BdpAppContext LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final C0JFL LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public long LJI;
    public long LJII;

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onInitReqSuccess() {
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onVideoFrame(VideoFrame videoFrame) {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes35.dex */
    public static final class NetworkQuality {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ NetworkQuality[] $VALUES;
        public static final NetworkQuality BAD;
        public static final NetworkQuality GOOD;
        public static final NetworkQuality GREAT;
        public static final NetworkQuality MEDIUM;
        public static final NetworkQuality TERRIBLE;
        public final String desc;

        public static EnumEntries<NetworkQuality> getEntries() {
            return $ENTRIES;
        }

        public final String getDesc() {
            return this.desc;
        }

        public static NetworkQuality[] values() {
            return (NetworkQuality[]) $VALUES.clone();
        }

        static {
            NetworkQuality networkQuality = new NetworkQuality("GREAT", 0, "网络极佳");
            GREAT = networkQuality;
            NetworkQuality networkQuality2 = new NetworkQuality("GOOD", 1, "网络良好");
            GOOD = networkQuality2;
            NetworkQuality networkQuality3 = new NetworkQuality("MEDIUM", 2, "网络一般");
            MEDIUM = networkQuality3;
            NetworkQuality networkQuality4 = new NetworkQuality("BAD", 3, "网络差");
            BAD = networkQuality4;
            NetworkQuality networkQuality5 = new NetworkQuality("TERRIBLE", 4, "网络极差");
            TERRIBLE = networkQuality5;
            NetworkQuality[] networkQualityArr = {networkQuality, networkQuality2, networkQuality3, networkQuality4, networkQuality5};
            $VALUES = networkQualityArr;
            $ENTRIES = EnumEntriesKt.enumEntries(networkQualityArr);
        }

        public static NetworkQuality valueOf(String str) {
            return (NetworkQuality) Enum.valueOf(NetworkQuality.class, str);
        }

        public NetworkQuality(String str, int i, String str2) {
            this.desc = str2;
        }
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onInitSuccess() {
        C489900J2z.LIZ().LJIIJ(XPlayState.INIT_SUCCESS);
        BdpLogger.i("XGroundPlayerListener", "onInitSuccess");
        C489900J2z.LIZ().play();
        this.LJI = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current onInitSuccess ");
        sb.append(this.LJI);
        BdpLogger.i("XGroundPlayerListener", StringBuilderCache.release(sb));
        BdpAppContext bdpAppContext = this.LIZ;
        int i = this.LIZIZ;
        Long lValueOf = Long.valueOf(this.LJI - this.LIZJ);
        int i2 = C482310Ip0.LIZIZ;
        C473260IaP c473260IaP = new C473260IaP("mp_init_xplay_success", bdpAppContext, null, null);
        c473260IaP.LIZ.kv("minigame_type", Integer.valueOf(i));
        c473260IaP.LIZ.kv("duration", lValueOf);
        c473260IaP.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onPlaySuccess() {
        this.LJFF = true;
        C489900J2z.LIZ().LJIIJ(XPlayState.PLAY_SUCCESS);
        BdpLogger.i("XGroundPlayerListener", "onPlaySuccess");
        C489900J2z.LIZ().LJIILIIL(this.LIZ);
        this.LIZLLL.onPlaySuccess();
        C473250IaO.LIZIZ(this.LIZ, true, "success", "cloud");
        this.LJII = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current onPlaySuccess ");
        sb.append(this.LJII);
        BdpLogger.i("XGroundPlayerListener", StringBuilderCache.release(sb));
        BdpAppContext bdpAppContext = this.LIZ;
        int i = this.LIZIZ;
        Long lValueOf = Long.valueOf(this.LJII - this.LJI);
        int i2 = C482310Ip0.LIZIZ;
        C473260IaP c473260IaP = new C473260IaP("mp_xplay_play_success", bdpAppContext, null, null);
        c473260IaP.LIZ.kv("minigame_type", Integer.valueOf(i));
        c473260IaP.LIZ.kv("duration", lValueOf);
        c473260IaP.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onCloudPlayerList(List<? extends CloudPlayer> players) {
        Intrinsics.checkNotNullParameter(players, "players");
    }

    public final void LIZIZ(C0JFA c0jfa) {
        C481550Inm.LIZJ(this.LIZ, GeckoXAdapter.INVALID_BUCKET_ID, "load fail");
        CloudMiniGameTipDialog cloudMiniGameTipDialogCreateTipDialog = ((CloudMiniGameUIService) this.LIZ.getService(CloudMiniGameUIService.class)).createTipDialog(c0jfa);
        if (cloudMiniGameTipDialogCreateTipDialog != null) {
            cloudMiniGameTipDialogCreateTipDialog.setNegativeBtnClickListener(new ACListenerS40S0100000_2(cloudMiniGameTipDialogCreateTipDialog, 3147));
            cloudMiniGameTipDialogCreateTipDialog.show();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02a3  */
    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onPlayEvent(com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerEvent r12) {
        /*
            Method dump skipped, instructions count: 857
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.minigame.merge.cloudgame.XGroundPlayerListener.onPlayEvent(com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerEvent):void");
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onSwitchResolution(Integer num, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSwitchResolution code = ");
        sb.append(num);
        sb.append(", id = ");
        sb.append(str);
        BdpLogger.i("XGroundPlayerListener", StringBuilderCache.release(sb));
        ((CloudMiniGameUIService) this.LIZ.getService(CloudMiniGameUIService.class)).onResolutionSwitchResult(num, str);
    }

    public final synchronized void LIZ(String str, boolean z) {
        if (!this.LJ && !this.LJFF) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("call back fail isInit: ");
            sb.append(z);
            sb.append(", errorMsg = ");
            sb.append(str);
            BdpLogger.e("XGroundPlayerListener", StringBuilderCache.release(sb));
            this.LJ = true;
            if (z) {
                this.LIZLLL.LIZ(str);
            } else {
                this.LIZLLL.LIZIZ(str);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onError(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError, error-->");
        sb.append(str);
        sb.append(",message-->");
        sb.append(str2);
        sb.append(", play success ");
        sb.append(this.LJFF);
        BdpLogger.e("XGroundPlayerListener", StringBuilderCache.release(sb));
        if (!this.LJFF) {
            LIZ(str2, false);
        } else {
            if (str == null || !Intrinsics.areEqual(str, "-1011")) {
                return;
            }
            LIZIZ(new C0JFA("提示", "服务器异常", "", "退出游戏"));
        }
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onPlayFail(int i, String str) {
        C489900J2z.LIZ().LJIIJ(XPlayState.PLAY_FAIL);
        C473250IaO.LIZ = -1L;
        C473250IaO.LIZIZ(this.LIZ, false, "play_fail", "");
        LIZ(str, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayFail,errCode-->");
        sb.append(i);
        sb.append(",errMsg-->");
        sb.append(str);
        BdpLogger.i("XGroundPlayerListener", StringBuilderCache.release(sb));
        BdpPool.postMain(AFLambdaS307S0000000_11.get$arr$(439));
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("current onPlayFail ");
        sb2.append(jCurrentTimeMillis);
        BdpLogger.i("XGroundPlayerListener", StringBuilderCache.release(sb2));
        BdpAppContext bdpAppContext = this.LIZ;
        int i2 = this.LIZIZ;
        Long lValueOf = Long.valueOf(jCurrentTimeMillis - this.LJI);
        int i3 = C482310Ip0.LIZIZ;
        C473260IaP c473260IaP = new C473260IaP("mp_xplay_play_fail", bdpAppContext, null, null);
        c473260IaP.LIZ.kv("minigame_type", Integer.valueOf(i2));
        c473260IaP.LIZ.kv("errCode", Integer.valueOf(i));
        c473260IaP.LIZ.kv(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        c473260IaP.LIZ.kv("duration", lValueOf);
        c473260IaP.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.PlayerListener
    public final void onInitFail(int i, String str) {
        String strOptString;
        String strOptString2;
        Object objCreateFailure;
        C489900J2z.LIZ().LJIIJ(XPlayState.INIT_FAIL);
        C473250IaO.LIZIZ(this.LIZ, false, "init_fail", "");
        C473250IaO.LIZ = -1L;
        LIZ(str, true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInitFail,errCode-->");
        sb.append(i);
        sb.append(",errMsg-->");
        sb.append(str);
        BdpLogger.i("XGroundPlayerListener", StringBuilderCache.release(sb));
        BdpPool.postMain(AFLambdaS307S0000000_11.get$arr$(438));
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("current onInitFail ");
        sb2.append(jCurrentTimeMillis);
        BdpLogger.i("XGroundPlayerListener", StringBuilderCache.release(sb2));
        BdpAppContext bdpAppContext = this.LIZ;
        int i2 = this.LIZIZ;
        Long lValueOf = Long.valueOf(jCurrentTimeMillis - this.LIZJ);
        int i3 = C482310Ip0.LIZIZ;
        C473260IaP c473260IaP = new C473260IaP("mp_init_xplay_fail", bdpAppContext, null, null);
        c473260IaP.LIZ.kv("minigame_type", Integer.valueOf(i2));
        c473260IaP.LIZ.kv("errCode", Integer.valueOf(i));
        c473260IaP.LIZ.kv(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        c473260IaP.LIZ.kv("duration", lValueOf);
        c473260IaP.LIZ();
        if (i != 2001) {
            if (i != 2005) {
                if (i != 2007) {
                    if (i != 2011) {
                        if (i != 2099) {
                            switch (i) {
                                case 2016:
                                    try {
                                        if (str == null) {
                                            str = "";
                                        }
                                        objCreateFailure = new JSONObject(str);
                                        Result.m1866constructorimpl(objCreateFailure);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mi.me.clo1.XGroundPlayerListener", "oinfa", "java/lang/Throwable", ProfileManager.VERSION);
                                        objCreateFailure = ResultKt.createFailure(th);
                                        Result.m1866constructorimpl(objCreateFailure);
                                    }
                                    JSONObject jSONObject = new JSONObject();
                                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                                        objCreateFailure = jSONObject;
                                    }
                                    JSONObject jSONObject2 = (JSONObject) objCreateFailure;
                                    strOptString = jSONObject2.optString("Title", "停服测试");
                                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                                    strOptString2 = jSONObject2.optString("Content", "请耐心等待");
                                    Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                                    break;
                                case 2017:
                                    strOptString = "当前抖音版本过低";
                                    strOptString2 = "需要升级抖音至最新版本才能开始游戏";
                                    break;
                                case 2018:
                                    strOptString = "你的账号已被封禁";
                                    strOptString2 = "本账号曾有未成年人误操作，已封号";
                                    break;
                                default:
                                    strOptString2 = "小游戏启动失败，请稍后再试";
                                    break;
                            }
                        } else {
                            strOptString = "游戏人数已满";
                            strOptString2 = "当前服务器过于火爆，玩家已达上限，请稍后再来";
                        }
                    } else {
                        strOptString2 = "暂不支持海外及港澳台地区体验云游戏，请在抖音内下载游戏客户端游玩";
                    }
                } else {
                    strOptString2 = "功能太过火爆了，请稍后再试";
                }
            } else {
                strOptString2 = "暂不支持该手机型号，情更换设备后重新尝试";
            }
            strOptString = "启动失败";
        } else {
            strOptString = "游戏已下架";
            strOptString2 = "如有问题可提交抖音小游戏意见反馈";
        }
        CloudMiniGameTipDialog cloudMiniGameTipDialogCreateTipDialog = ((CloudMiniGameUIService) this.LIZ.getService(CloudMiniGameUIService.class)).createTipDialog(new C0JFA(strOptString, strOptString2, "退出游戏"));
        if (cloudMiniGameTipDialogCreateTipDialog != null) {
            cloudMiniGameTipDialogCreateTipDialog.setNegativeBtnClickListener(new ACListenerS40S0100000_2(cloudMiniGameTipDialogCreateTipDialog, 3146));
            cloudMiniGameTipDialogCreateTipDialog.show();
        }
    }

    public XGroundPlayerListener(BdpAppContext appContext, int i, long j, C0JFL playFailCallback) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(playFailCallback, "playFailCallback");
        this.LIZ = appContext;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = playFailCallback;
    }
}
