package com.bytedance.minigame.merge.cpapi.impl.minigame.handler.btn;

import X.C1801430wry;
import X.C1801440wrz;
import X.C1801570wsC;
import android.text.TextUtils;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsOperateInteractiveButtonApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.component.game.GameButton;
import com.minigame.merge.miniapp.component.game.GameButtonManager;
import com.minigame.merge.miniapp.game.more.common.MGDataManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class OperateInteractiveButtonApiHandler extends AbsOperateInteractiveButtonApiHandler {
    private final C1801570wsC buildAnim(String str) {
        if (StringsKt__StringsJVMKt.equals("fade", str, true)) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.1f);
            alphaAnimation.setInterpolator(new AccelerateInterpolator());
            alphaAnimation.setDuration(220L);
            alphaAnimation.setRepeatCount(1);
            alphaAnimation.setRepeatMode(2);
            return new C1801570wsC(alphaAnimation);
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperateInteractiveButtonApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniGame.handler.AbsOperateInteractiveButtonApiHandler
    public void handleApi(AbsOperateInteractiveButtonApiHandler.ParamParser input, ApiInvokeInfo apiInvokeInfo) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        GameButtonManager gameButtonManager = (GameButtonManager) getContext().getService(GameButtonManager.class);
        if (!gameButtonManager.isRendered()) {
            callbackNoRenderFound();
            return;
        }
        try {
            int i = Integer.parseInt(String.valueOf(input.buttonId));
            if (!StringsKt__StringsJVMKt.equals("show", input.type, true) && !StringsKt__StringsJVMKt.equals("hide", input.type, true)) {
                if (StringsKt__StringsJVMKt.equals("destroy", input.type, true)) {
                    if (gameButtonManager.removeButton(i)) {
                        callbackOk();
                        return;
                    } else {
                        callbackNoButtonFound();
                        return;
                    }
                }
                if (StringsKt__StringsJVMKt.equals("update", input.type, true)) {
                    updateGameButton(gameButtonManager, i, input);
                    return;
                }
                return;
            }
            if (gameButtonManager.setVisible(i, StringsKt__StringsJVMKt.equals("show", input.type, true))) {
                callbackOk();
            } else {
                callbackNoButtonFound();
            }
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.mi.ha.btn.ope119", "hapi", "java/lang/NumberFormatException", ProfileManager.VERSION);
            callbackNoButtonFound();
        }
    }

    private final void updateGameButton(GameButtonManager gameButtonManager, int i, AbsOperateInteractiveButtonApiHandler.ParamParser paramParser) {
        String strLIZJ;
        JSONObject jSONObject = paramParser.style;
        String str = paramParser.buttonType;
        Intrinsics.checkNotNullExpressionValue(str, "input.buttonType");
        GameButton button = gameButtonManager.getButton(i);
        if (button == null) {
            callbackNoButtonFound();
            return;
        }
        if (StringsKt__StringsJVMKt.equals("image", str, true) && 1 == button.LIZIZ()) {
            strLIZJ = paramParser.image;
            if (!TextUtils.isEmpty(strLIZJ)) {
                StringBuilder sb = new StringBuilder();
                strLIZJ = C1801430wry.LIZJ(getContext(), true, strLIZJ, sb);
                if (TextUtils.isEmpty(strLIZJ) && StringsKt__StringsJVMKt.equals("more_game_define_btn", paramParser.nativeType, true)) {
                    strLIZJ = ((MGDataManager) getContext().getService(MGDataManager.class)).getSetting().LJFF;
                    if (TextUtils.isEmpty(strLIZJ)) {
                        sb.append("no button image");
                    }
                }
                if (TextUtils.isEmpty(strLIZJ)) {
                    callbackErrorImagePath(sb.toString());
                    return;
                }
            }
        } else {
            strLIZJ = paramParser.text;
        }
        if (gameButtonManager.updateButton(i, C1801440wrz.LIZJ(button.LIZIZ.clone(), getContext().getApplicationContext(), strLIZJ, jSONObject), buildAnim(paramParser.transitionType))) {
            callbackOk();
        } else {
            callbackNoButtonFound();
        }
    }
}
