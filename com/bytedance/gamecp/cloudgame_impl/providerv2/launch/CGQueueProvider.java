package com.bytedance.gamecp.cloudgame_impl.providerv2.launch;

import X.AnonymousClass1285;
import X.AnonymousClass1291;
import X.C0X5S;
import X.C122J;
import X.C122K;
import X.C123Y;
import X.C124N;
import X.C124V;
import X.C127K;
import X.C127L;
import X.C127V;
import X.C129P;
import X.C197347123a;
import X.C197352123f;
import X.C197358123l;
import X.C197407125i;
import X.C197412125n;
import X.C197422125x;
import X.C197528129z;
import X.C19756012Bf;
import X.C19758012Bz;
import X.C847040X4p;
import X.InterfaceC197468127r;
import Y.ACListenerS561S0100000_39;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.gamecp.cloudgame_impl.activity.CGMidShellCMD;
import com.bytedance.gamecp.cloudgame_impl.dialog.CGBaseLifecycleDialog;
import com.bytedance.gamecp.cloudgame_impl.instance.CGInstanceManagerV2;
import com.bytedance.gamecp.cloudgame_impl.model.LiveCloudGameState;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGCoreProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGLoadingProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContextProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.CloudGameRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.QueueEventType;
import com.bytedance.gamecp.cloudgame_impl.providerv2.dispatcher.CGRuntimeProviderDispatcher;
import com.bytedance.gamecp.cloudgame_impl.providerv2.monitor.CGCoreMonitor;
import com.bytedance.gamecp.cloudgame_impl.providerv2.monitor.CGQueueMonitor;
import com.bytedance.gamecp.cloudgame_impl.xplaylistener.CGXPlayWrapperListener;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

@CloudGameRuntimeProvider(isLazyInit = false)
/* loaded from: classes35.dex */
public final class CGQueueProvider extends C123Y implements C129P, InterfaceC197468127r, C0X5S {
    public static final /* synthetic */ int f = 0;
    public boolean b;
    public boolean d;
    public AnonymousClass1285 c = C197528129z.LIZ;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 353));

    @Override // X.C0X5S
    public final void LIZJ() {
    }

    @Override // X.C0X5S
    public final void LJ() {
        this.d = true;
    }

    @Override // X.InterfaceC197468127r
    public final void LJI(int i, String str, IXPlayApiForLive.CloudGameState cloudGameState) {
    }

    @Override // X.C0X5S
    public final void LJIIL() {
    }

    @Override // X.C0X5S
    public final void LJJI(Bundle bundle) {
    }

    @Override // X.InterfaceC197468127r
    public final void LJJIIJ(IXPlayApiForLive.CloudGameState cloudGameState) {
    }

    @Override // X.C0X5S
    public final void LJJIIZI() {
    }

    @Override // X.InterfaceC197468127r
    public final void LJJIJIIJIL() {
    }

    @Override // X.InterfaceC197468127r
    public final void LJJIJIL(int i, String str) {
    }

    @Override // X.C0X5S
    public final void LJJJJLL() {
    }

    @Override // X.C0X5S
    public final void LJJJJZ() {
        this.d = false;
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onCommonNotify(Map<String, ? extends Object> map) {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitFail(int i, String str) {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitReqSuccess() {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitSuccess() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onInitSuccess(this);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onLogin() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onLogin(this);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onPlaySuccess() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onPlaySuccess(this);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveExitGameRequest() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveExitGameRequest(this);
    }

    public final C197422125x LJJJJZI() {
        C127K c127k;
        AnonymousClass1285 anonymousClass1285 = this.c;
        if (!(anonymousClass1285 instanceof C127K) || (c127k = (C127K) anonymousClass1285) == null) {
            return null;
        }
        return c127k.LIZ;
    }

    public final void LJJJLL() {
        CGRuntimeContextProvider cGRuntimeContextProvider;
        String strLJJJJZI;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (strLJJJJZI = cGRuntimeContextProvider.LJJJJZI()) != null) {
            CGInstanceManagerV2.LJFF(strLJJJJZI);
        }
    }

    @Override // X.C123Y, com.bytedance.gamecp.cloudgame_impl.providerv2.base.ICloudGameRuntimeProvider
    public final void onRemove() {
        C127K c127k;
        C197422125x c197422125x;
        this.a = null;
        AnonymousClass1285 anonymousClass1285 = this.c;
        if ((anonymousClass1285 instanceof C127K) && (c127k = (C127K) anonymousClass1285) != null && (c197422125x = c127k.LIZ) != null) {
            c197422125x.LIZ();
            this.c = C197528129z.LIZ;
        }
    }

    public final void LJJJLIIL() {
        CGRuntimeProviderDispatcher cGRuntimeProviderDispatcher;
        C127V c127vLIZ;
        CGCoreProvider cGCoreProvider;
        AnonymousClass1291 anonymousClass1291;
        CGLoadingProvider cGLoadingProvider;
        C19756012Bf c19756012Bf;
        CGLoadingProvider cGLoadingProvider2;
        C19756012Bf c19756012Bf2;
        CGEnjoyPlayProvider cGEnjoyPlayProvider;
        C197407125i c197407125iLIZ = C124N.LIZ(this);
        if (c197407125iLIZ != null) {
            c197407125iLIZ.LJJJLL(CGQueueMonitor.QueueAction.SUCCESS_QUEUE);
        }
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGEnjoyPlayProvider = (CGEnjoyPlayProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGEnjoyPlayProvider.class))) != null) {
            cGEnjoyPlayProvider.LJJLI(PlayCardShowEvent.HIDE);
        }
        C19758012Bz c19758012Bz2 = this.a;
        if (c19758012Bz2 != null && (cGLoadingProvider2 = (CGLoadingProvider) c19758012Bz2.LIZIZ(Reflection.getOrCreateKotlinClass(CGLoadingProvider.class))) != null && (c19756012Bf2 = cGLoadingProvider2.d) != null) {
            c19756012Bf2.showLoading();
        }
        C19758012Bz c19758012Bz3 = this.a;
        if (c19758012Bz3 != null && (cGLoadingProvider = (CGLoadingProvider) c19758012Bz3.LIZIZ(Reflection.getOrCreateKotlinClass(CGLoadingProvider.class))) != null && (c19756012Bf = cGLoadingProvider.d) != null) {
            c19756012Bf.H1();
        }
        C19758012Bz c19758012Bz4 = this.a;
        if (c19758012Bz4 != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz4.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null && (anonymousClass1291 = (AnonymousClass1291) cGCoreProvider.f.getValue()) != null) {
            LJJJZ(anonymousClass1291);
        }
        C19758012Bz c19758012Bz5 = this.a;
        if (c19758012Bz5 != null && (cGRuntimeProviderDispatcher = c19758012Bz5.LIZJ) != null && (c127vLIZ = cGRuntimeProviderDispatcher.LIZ()) != null) {
            c127vLIZ.onQueueEvent(QueueEventType.FINISH_QUEUE, null);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public void onPlayEvent(IXPlayApiForLive.PlayerEvent playerEvent) {
        C122K.onPlayEvent(this, playerEvent);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveCustomMsg(String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveCustomMsg(this, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceivePodInfo(JSONObject jSONObject) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceivePodInfo(this, jSONObject);
    }

    @Override // X.C0X5S
    public final void LJIILLIIL(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.C129P
    public final void LJJJIL(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // X.C0X5S
    public final void LJJJJ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.C0X5S
    public final void dg(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
    }

    @Override // X.C129P
    public final void onGameClose(CloudGameCloseReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // X.C129P
    public final void LJJIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.b = false;
        this.c = C197528129z.LIZ;
    }

    public final void LJJJZ(AnonymousClass1291 initListener) {
        C127L c127l;
        IXPlayApiForLive.IQueueToken iQueueToken;
        CGInitProvider cGInitProvider;
        CGCoreProvider cGCoreProvider;
        CGRuntimeContextProvider cGRuntimeContextProvider;
        C124V c124vLJJJLIIL;
        CGQueueProvider cGQueueProvider;
        Intrinsics.checkNotNullParameter(initListener, "initListener");
        AnonymousClass1285 anonymousClass1285 = this.c;
        if ((anonymousClass1285 instanceof C127L) && (c127l = (C127L) anonymousClass1285) != null && (iQueueToken = c127l.LIZ) != null) {
            this.c = C197528129z.LIZ;
            C19758012Bz c19758012Bz = this.a;
            if (c19758012Bz != null && (cGInitProvider = (CGInitProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGInitProvider.class))) != null) {
                cGInitProvider.h = initListener;
                initListener.LIZ();
                cGInitProvider.LJJJLIIL(RequestType.INIT_WITH_QUEUE);
                C19758012Bz c19758012Bz2 = cGInitProvider.a;
                if (c19758012Bz2 != null && (cGQueueProvider = (CGQueueProvider) c19758012Bz2.LIZIZ(Reflection.getOrCreateKotlinClass(CGQueueProvider.class))) != null) {
                    cGQueueProvider.b = true;
                }
                C19758012Bz c19758012Bz3 = cGInitProvider.a;
                if (c19758012Bz3 != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz3.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (c124vLJJJLIIL = cGRuntimeContextProvider.LJJJLIIL()) != null) {
                    c124vLJJJLIIL.LIZJ(LiveCloudGameState.INIT);
                }
                C197407125i c197407125iLIZ = C124N.LIZ(cGInitProvider);
                if (c197407125iLIZ != null) {
                    c197407125iLIZ.LJJLIIIJLLLLLLLZ(CGCoreMonitor.LaunchStage.START_INIT_WITH_QUEUE);
                }
                C19758012Bz c19758012Bz4 = cGInitProvider.a;
                if (c19758012Bz4 != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz4.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null) {
                    CGXPlayWrapperListener cGXPlayWrapperListenerLIZ = ((C197412125n) cGInitProvider.i.getValue()).LIZ();
                    IXPlayApiForLive iXPlayApiForLive = cGCoreProvider.c;
                    if (iXPlayApiForLive != null) {
                        iXPlayApiForLive.initWithQueue(iQueueToken, cGXPlayWrapperListenerLIZ);
                    }
                }
            }
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public void onCommonBizEvent(int i, Map<String, String> map) {
        C122K.onCommonBizEvent(this, i, map);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onError(String str, String str2) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onError(this, str, str2);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onPlayFail(int i, String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onPlayFail(this, i, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveLoginResult(int i, String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveLoginResult(this, i, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onSwitchResolution(Integer num, String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onSwitchResolution(this, num, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void LJJIFFI(String action, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(action, "action");
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onFirstFrameCancel(int i, String error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void showShareImageDialog(String imagePath, boolean z) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJLZIJ(boolean z, boolean z2) {
        String str;
        C127L c127l;
        IXPlayApiForLive.IQueueToken iQueueToken;
        Long lValueOf;
        Activity activityLIZIZ = C847040X4p.LIZIZ();
        if (activityLIZIZ == null) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ACListenerS561S0100000_39 aCListenerS561S0100000_39 = new ACListenerS561S0100000_39(objectRef, 7);
        if (z) {
            str = "点击右上角关闭广告后可进入游戏。";
        } else if (z2) {
            str = "点击页面左上角返回可进入游戏。";
        } else {
            str = "";
        }
        AnonymousClass1285 anonymousClass1285 = this.c;
        T t2 = 0;
        if ((anonymousClass1285 instanceof C127L) && (c127l = (C127L) anonymousClass1285) != null && (iQueueToken = c127l.LIZ) != null && (lValueOf = Long.valueOf(iQueueToken.getExpireTime())) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((long) Math.ceil(lValueOf.longValue() / 60.0d));
            sb.append("分钟");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(strRelease);
            sb2.append("后需重新排队。");
            SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb2));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(-65536), str.length(), str.length() + strRelease.length(), 33);
            str = spannableString;
        }
        Dialog dialogLJIIJJI = HostProxy.getHostService().getHostBusiness().LJIIJJI(activityLIZIZ, "排队成功", str, "我知道了", aCListenerS561S0100000_39, null, null);
        if (dialogLJIIJJI != null) {
            C122J.LIZJ(dialogLJIIJJI);
            t2 = dialogLJIIJJI;
        }
        objectRef.element = t2;
    }

    public static final class Companion {
        public static void LIZ(Context context, String gameId, Function0 newInit) {
            C197422125x c197422125xLJJJJZI;
            C19758012Bz c19758012Bz;
            CGQueueProvider cGQueueProvider;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(gameId, "gameId");
            Intrinsics.checkNotNullParameter(newInit, "newInit");
            Collection<C197352123f> collectionValues = CGInstanceManagerV2.LIZJ.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            Iterator<T> it = collectionValues.iterator();
            while (true) {
                c197422125xLJJJJZI = null;
                if (!it.hasNext() || ((cGQueueProvider = (CGQueueProvider) ((C197352123f) it.next()).LIZ.LIZ.LIZIZ(Reflection.getOrCreateKotlinClass(CGQueueProvider.class))) != null && (c197422125xLJJJJZI = cGQueueProvider.LJJJJZI()) != null)) {
                    break;
                }
            }
            if (c197422125xLJJJJZI == null) {
                C197347123a.LIZLLL("CGQueueProviderV2", "launchCheckAnotherGameQueue, lastQueueInstance null");
                newInit.invoke();
                return;
            }
            C197358123l c197358123lLIZJ = CGInstanceManagerV2.LIZJ(c197422125xLJJJJZI.LIZ);
            if (c197358123lLIZJ != null && (c19758012Bz = c197358123lLIZJ.LIZ) != null && c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGQueueProvider.class)) != null) {
                if (Intrinsics.areEqual(c197422125xLJJJJZI.LIZ, gameId)) {
                    C197347123a.LIZLLL("CGQueueProviderV2", "launchCheckAnotherGameQueue, gameId not equal");
                    newInit.invoke();
                    return;
                }
                ALambdaS564S0200000_39 aLambdaS564S0200000_39 = new ALambdaS564S0200000_39(c197422125xLJJJJZI, (C197422125x) newInit, (Function0<Unit>) 77);
                CGCoreProvider cGCoreProvider = (CGCoreProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class));
                if (cGCoreProvider != null && cGCoreProvider.LJJLI()) {
                    C197347123a.LIZLLL("CGQueueProviderV2", "launchCheckAnotherGameQueue, check another queue in container");
                    aLambdaS564S0200000_39.invoke();
                    return;
                }
                ALambdaS870S0100000_39 aLambdaS870S0100000_39 = new ALambdaS870S0100000_39((Function0) aLambdaS564S0200000_39, (Function0<Unit>) 350);
                AFLambdaS337S0000000_39 aFLambdaS337S0000000_39 = AFLambdaS337S0000000_39.get$arr$(256);
                CGBaseLifecycleDialog.Companion companion = CGBaseLifecycleDialog.Companion;
                CGMidShellCMD cGMidShellCMD = CGMidShellCMD.CMD_ASK_END_QUEUE;
                ALambdaS475S0200000_2 aLambdaS475S0200000_2 = new ALambdaS475S0200000_2(aLambdaS870S0100000_39, (Function0<Unit>) aFLambdaS337S0000000_39, (Function0<Unit>) 15);
                companion.getClass();
                CGBaseLifecycleDialog.Companion.LIZ(context, cGMidShellCMD, aLambdaS475S0200000_2);
                return;
            }
            C197347123a.LIZLLL("CGQueueProviderV2", "launchCheckAnotherGameQueue, lastQueueProvider null");
            newInit.invoke();
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onAudioFrame(this, byteBuffer, i, i2, i3);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onVideoFrame(ByteBuffer byteBuffer, String str, int i, int i2, long j) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onVideoFrame(this, byteBuffer, str, i, i2, j);
    }
}
