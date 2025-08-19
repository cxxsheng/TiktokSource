package com.bytedance.bdp.app.interactgame.biz.ime;

import X.C496450JSe;
import X.C840920Ws3;
import X.InterfaceC841300Wsf;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.interactgame.biz.render.InteractViewService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.ime.ImeService;
import com.bytedance.bdp.appbase.service.protocol.ime.ResultCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS149S1200000_20;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ImeServiceImpl extends ImeService {
    public static final C496450JSe Companion = new Object() { // from class: X.0JSe
    };

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    public final KeyboardDialog getKeyboardDialog() {
        return ((InteractViewService) getAppContext().getService(InteractViewService.class)).getKeyboardDialog();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImeServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ime.ImeService
    public void hideGameIme(ResultCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.onFailed("Not supported");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ime.ImeService
    public void hideIme(ResultCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getAppContext().getCurrentActivity() == null) {
            callback.onFailed("Can't get activity.");
        } else {
            BdpPool.runOnMain(new ALambdaS536S0200000_11(this, callback, 4));
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ime.ImeService
    public void updateGameKeyboardValue(String value, ResultCallback callback) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.onFailed("Not supported");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ime.ImeService
    public void updateKeyboardValue(String value, ResultCallback callback) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getAppContext().getCurrentActivity() == null) {
            callback.onFailed("Can't get activity.");
        } else {
            BdpPool.runOnMain(new ALambdaS149S1200000_20(this, value, callback, 0));
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ime.ImeService
    public void showGameIme(boolean z, String confirmType, String defaultValue, int i, boolean z2, ResultCallback callback) {
        Intrinsics.checkNotNullParameter(confirmType, "confirmType");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.onFailed("Not supported");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.ime.ImeService
    public void showIme(final boolean z, final String confirmType, final String defaultValue, final int i, final boolean z2, final ResultCallback callback) {
        Intrinsics.checkNotNullParameter(confirmType, "confirmType");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getAppContext().getCurrentActivity() == null) {
            callback.onFailed("Can't get activity.");
        } else {
            BdpPool.runOnMain(new Function0<Unit>() { // from class: com.bytedance.bdp.app.interactgame.biz.ime.ImeServiceImpl.showIme.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Type inference failed for: r8v0, types: [X.0Wsj] */
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    final KeyboardDialog keyboardDialog = ImeServiceImpl.this.getKeyboardDialog();
                    final boolean z3 = z;
                    final String confirmType2 = confirmType;
                    final String defaultValue2 = defaultValue;
                    final int i2 = i;
                    final boolean z4 = z2;
                    final ResultCallback resultCallback = callback;
                    final ?? r8 = new InterfaceC841300Wsf() { // from class: X.0Wsj
                        @Override // X.InterfaceC841300Wsf
                        public final void onSucceed() {
                            resultCallback.onSucceed();
                        }

                        @Override // X.InterfaceC841300Wsf
                        public final void onFailure(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            resultCallback.onFailed(msg);
                        }
                    };
                    keyboardDialog.getClass();
                    Intrinsics.checkNotNullParameter(confirmType2, "confirmType");
                    Intrinsics.checkNotNullParameter(defaultValue2, "defaultValue");
                    C840920Ws3 c840920Ws3 = keyboardDialog.LIZLLL;
                    if (c840920Ws3.a != null && c840920Ws3.b != null) {
                        BdpPool.runOnMain(new Runnable() { // from class: X.0Wsg
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    keyboardDialog.LJ(z3, confirmType2);
                                    keyboardDialog.LJFF(defaultValue2, i2, z4, z3, confirmType2);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(keyboardDialog.LIZJ);
                                    InterfaceC841300Wsf interfaceC841300Wsf = r8;
                                    if (interfaceC841300Wsf != null) {
                                        interfaceC841300Wsf.onSucceed();
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.ime1.KeyboardDialog$showKeyboard$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    InterfaceC841300Wsf interfaceC841300Wsf2 = r8;
                                    if (interfaceC841300Wsf2 != null) {
                                        interfaceC841300Wsf2.onFailure("Failed to show ime.");
                                    }
                                }
                            }
                        });
                    } else {
                        r8.onFailure("KeyboardInputView is invalid.");
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
