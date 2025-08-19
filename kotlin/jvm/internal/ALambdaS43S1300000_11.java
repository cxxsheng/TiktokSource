package kotlin.jvm.internal;

import X.C0IX7;
import android.app.Application;
import android.util.Log;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.PuppetValue;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.api.IBdpLiveConst;
import com.bytedance.minigame.merge.app.minigame.live.module.bi.GLiveEventUtil;
import com.bytedance.minigame.merge.app.minigame.live.module.bi.GLiveMonitorUtil;
import com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveMenuItem;
import com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveStartLiveUtil;
import com.bytedance.minigame.merge.app.minigame.live.module.tip.GLiveTipUtil;
import com.bytedance.unisus.uniservice.ErrorCodeException;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.PluginContext;
import com.tt.miniapphost.util.TimeMeter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes4.dex */
public class ALambdaS43S1300000_11 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS43S1300000_11 aLambdaS43S1300000_11, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            String string = ((GameLiveServiceImpl) aLambdaS43S1300000_11.l3).getAppContext().getApplicationContext().getString(R.string.__res_0x7f1158cb);
            Intrinsics.checkNotNullExpressionValue(string, "service.appContext.appli…pen_failed_not_certified)");
            GLiveTipUtil.INSTANCE.showTipToast(((GameLiveServiceImpl) aLambdaS43S1300000_11.l3).getAppContext().getApplicationContext(), string);
            ((Function1) aLambdaS43S1300000_11.l1).invoke(3);
        } else {
            GLiveStartLiveUtil.INSTANCE.tryOpenLive((GameLiveServiceImpl) aLambdaS43S1300000_11.l3, aLambdaS43S1300000_11.s0, true, (Runnable) aLambdaS43S1300000_11.l2, (Function1) aLambdaS43S1300000_11.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS43S1300000_11 aLambdaS43S1300000_11, Object obj) {
        String strInvoke;
        ErrorCodeException errorCodeException = (ErrorCodeException) obj;
        ((C0IX7) aLambdaS43S1300000_11.l2).LJI = System.currentTimeMillis();
        if (errorCodeException != null) {
            ((C0IX7) aLambdaS43S1300000_11.l2).LJII = Log.getStackTraceString(errorCodeException);
        }
        Function0<String> function0 = ((PluginContext) aLambdaS43S1300000_11.l3).curUniqueId;
        if (function0 != null && (strInvoke = function0.invoke()) != null && strInvoke.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strInvoke);
            sb.append('_');
            sb.append(aLambdaS43S1300000_11.s0);
            String strRelease = StringBuilderCache.release(sb);
            if (!((PluginContext) aLambdaS43S1300000_11.l3).uniqueIdFirstReadXPluginFile.containsKey(strRelease)) {
                ((PluginContext) aLambdaS43S1300000_11.l3).uniqueIdFirstReadXPluginFile.put(strRelease, (C0IX7) aLambdaS43S1300000_11.l2);
            }
        }
        ((PuppetValue) aLambdaS43S1300000_11.l1).resume(errorCodeException);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS43S1300000_11 aLambdaS43S1300000_11, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        GLiveMonitorUtil.INSTANCE.statusRate(((GameLiveServiceImpl) aLambdaS43S1300000_11.l3).getAppContext(), "mp_live_start_failed", iIntValue, null);
        if (((GameLiveServiceImpl) aLambdaS43S1300000_11.l3).isLiving()) {
            ((Function1) aLambdaS43S1300000_11.l2).invoke(0);
        } else {
            GameLiveServiceImpl gameLiveServiceImpl = (GameLiveServiceImpl) aLambdaS43S1300000_11.l3;
            Function1 function1 = (Function1) aLambdaS43S1300000_11.l2;
            String str = aLambdaS43S1300000_11.s0;
            Boolean bool = (Boolean) aLambdaS43S1300000_11.l1;
            synchronized (gameLiveServiceImpl) {
                if (gameLiveServiceImpl.isLiving()) {
                    function1.invoke(0);
                } else {
                    if (iIntValue != 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("startLive: failed ");
                        sb.append(iIntValue);
                        BdpLogger.e("GLive.client.service", StringBuilderCache.release(sb));
                        gameLiveServiceImpl.mLiveStartTs = null;
                        if (-127 != iIntValue && !IBdpLiveConst.INSTANCE.getCODE_LIVE_CR_FOR_AUTH().contains(Integer.valueOf(iIntValue))) {
                            GLiveTipUtil gLiveTipUtil = GLiveTipUtil.INSTANCE;
                            Application applicationContext = gameLiveServiceImpl.getAppContext().getApplicationContext();
                            String string = gameLiveServiceImpl.getAppContext().getApplicationContext().getString(R.string.__res_0x7f1158c7);
                            Intrinsics.checkNotNullExpressionValue(string, "appContext.applicationCo…roapp_g_live_open_failed)");
                            gLiveTipUtil.showTipToast(applicationContext, string);
                        }
                    } else {
                        BdpLogger.i("GLive.client.service", "startLive:Succeed");
                        gameLiveServiceImpl.mLiveStartTs = TimeMeter.newAndStart();
                        gameLiveServiceImpl.mLiveStartType = str;
                        gameLiveServiceImpl.getMGuideQuitHelper$minigame_ext_live_stream_release().requestGameList();
                        gameLiveServiceImpl.getMUIHelper$minigame_ext_live_stream_release().onLiveStart(str);
                        GLiveMenuItem mMenuItem$minigame_ext_live_stream_release = gameLiveServiceImpl.getMMenuItem$minigame_ext_live_stream_release();
                        if (mMenuItem$minigame_ext_live_stream_release != null) {
                            mMenuItem$minigame_ext_live_stream_release.updateMenuStatus(true);
                        }
                        gameLiveServiceImpl.getMSpHelper$minigame_ext_live_stream_release().updateAutoShowLive(true);
                        gameLiveServiceImpl.getMSpHelper$minigame_ext_live_stream_release().updateShowGuide2Live(true);
                        gameLiveServiceImpl.getMSpHelper$minigame_ext_live_stream_release().addLiveCnt();
                        GLiveEventUtil.INSTANCE.mpLiveStart(gameLiveServiceImpl.getAppContext(), str, bool);
                        gameLiveServiceImpl.getMDataHelper$minigame_ext_live_stream_release().onLiveStarted();
                        gameLiveServiceImpl.getMGameCustomHelper$minigame_ext_live_stream_release().onLiveStarted();
                    }
                    function1.invoke(Integer.valueOf(iIntValue));
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS43S1300000_11(GameLiveServiceImpl gameLiveServiceImpl, GameLiveServiceImpl gameLiveServiceImpl2, Function1<? super Integer, Unit> function1, String str, Runnable runnable) {
        super(1);
        this.$t = runnable;
        this.l3 = gameLiveServiceImpl;
        this.l1 = gameLiveServiceImpl2;
        this.s0 = function1;
        this.l2 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS43S1300000_11(C0IX7 c0ix7, C0IX7 c0ix72, PluginContext pluginContext, String str, PuppetValue<Throwable> puppetValue) {
        super(1);
        this.$t = puppetValue;
        this.l2 = c0ix7;
        this.l3 = c0ix72;
        this.s0 = pluginContext;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS43S1300000_11(GameLiveServiceImpl gameLiveServiceImpl, GameLiveServiceImpl gameLiveServiceImpl2, Function1<? super Integer, Unit> function1, String str, Boolean bool) {
        super(1);
        this.$t = bool;
        this.l3 = gameLiveServiceImpl;
        this.l2 = gameLiveServiceImpl2;
        this.s0 = function1;
        this.l1 = str;
    }
}
