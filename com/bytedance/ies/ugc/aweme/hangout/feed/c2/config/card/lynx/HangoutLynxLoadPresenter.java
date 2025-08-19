package com.bytedance.ies.ugc.aweme.hangout.feed.c2.config.card.lynx;

import X.AbstractC2204171B8i;
import X.C16EP;
import X.C1B63;
import X.C1B84;
import X.C1B9P;
import X.C1BG1;
import X.C1BG2;
import X.C1EH0;
import X.C2322741FpF;
import X.C2322951Fpa;
import X.C569080MDn;
import X.C788220UpF;
import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.device.BulletDeviceUtils;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.hunter_api.IHunterPreserveData;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.HangoutCardStruct;
import com.ss.ugc.aweme.HangoutCommonLynxCard;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class HangoutLynxLoadPresenter extends AbstractC2204171B8i {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 39));
    public final Lazy b = CommonUtilsKt.LJJIIZ(new ALambdaS871S0100000_40(this, 20));
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;

    public final HunterContainerView LIZ() {
        return (HunterContainerView) this.a.getValue();
    }

    public HangoutLynxLoadPresenter() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 41));
        this.d = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 40));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 42));
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 43));
    }

    public final void LIZIZ() {
        Aweme aweme = getAweme();
        if (aweme == null) {
            return;
        }
        Iterator<Aweme> it = getPageContext().getDataContext().iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next() == aweme) {
                if (i >= 0) {
                    getPageContext().getDataContext().remove(i);
                    C1B63 c1b63 = getPageContext().getViewContext().LIZ;
                    if (c1b63 != null) {
                        c1b63.LJ();
                        return;
                    }
                    return;
                }
                return;
            }
            i++;
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onViewRecycled() {
        HunterContainerView hunterContainerViewLIZ = LIZ();
        if (hunterContainerViewLIZ != null) {
            hunterContainerViewLIZ.unregisterListener("closeHangoutLynxCard", (C1B9P) this.d.getValue());
        }
        if (HangoutUtilsKt.LJIIIIZZ(getAweme())) {
            HunterContainerView hunterContainerViewLIZ2 = LIZ();
            if (hunterContainerViewLIZ2 != null) {
                hunterContainerViewLIZ2.unregisterListener("moveHangoutToTwoTab", (C1BG2) this.e.getValue());
            }
            HunterContainerView hunterContainerViewLIZ3 = LIZ();
            if (hunterContainerViewLIZ3 != null) {
                hunterContainerViewLIZ3.unregisterListener("refuseMoveHangoutTab", (C1BG1) this.f.getValue());
            }
        }
        if (C788220UpF.LIZ[getPageContext().getFragment().getLifecycle().getCurrentState().ordinal()] == 1) {
            HunterContainerView hunterContainerViewLIZ4 = LIZ();
            if (hunterContainerViewLIZ4 != null) {
                hunterContainerViewLIZ4.destroy();
                return;
            }
            return;
        }
        HunterContainerView hunterContainerViewLIZ5 = LIZ();
        if (hunterContainerViewLIZ5 == null) {
            return;
        }
        hunterContainerViewLIZ5.LJIJ();
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        HangoutCommonLynxCard commonLynxCard;
        int iRoundToInt;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        HangoutCardStruct hangoutCardStruct = aweme.hangoutCardStruct;
        if (hangoutCardStruct != null && (commonLynxCard = hangoutCardStruct.getCommonLynxCard()) != null) {
            float cardRatio = commonLynxCard.getCardRatio();
            String serverData = commonLynxCard.getServerData();
            String schema = commonLynxCard.getSchema();
            if (serverData != null && schema != null) {
                int iLIZ = C1B84.LIZ(this);
                if (cardRatio > 0.0f) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(iLIZ * cardRatio);
                } else {
                    iRoundToInt = -2;
                }
                HunterContainerView hunterContainerViewLIZ = LIZ();
                if (hunterContainerViewLIZ != null) {
                    ViewGroup.LayoutParams layoutParams = hunterContainerViewLIZ.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = iRoundToInt;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hunterContainerViewLIZ, layoutParams);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    String nickname = AccountProxyService.userService().getCurUser().getNickname();
                    if (nickname == null) {
                        nickname = "";
                    }
                    jSONObject.put("user_name", nickname);
                    jSONObject.put("position", getCardContext().LIZ());
                    jSONObject.put("border_radius", Float.valueOf(4.0f));
                    BulletDeviceUtils bulletDeviceUtils = BulletDeviceUtils.INSTANCE;
                    double d = iLIZ;
                    Context context = getPageContext().getContext();
                    if (context == null) {
                        context = AppContextManager.INSTANCE.getApplicationContext();
                    }
                    bulletDeviceUtils.getClass();
                    jSONObject.put("width", BulletDeviceUtils.LJIIIZ(context, d));
                    Result.m1866constructorimpl(jSONObject.put("channel_id", C16EP.LIZ(C569080MDn.LIZ(getPageContext()))));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.han.f.c2.con1.car.ly.han10", "obid", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                IHunterPreserveData preserveData = aweme.getPreserveData();
                if (!(preserveData instanceof C2322951Fpa) || preserveData == null) {
                    preserveData = new C2322951Fpa();
                    aweme.setPreserveData(preserveData);
                }
                HunterDynamicData hunterDynamicData = new HunterDynamicData(serverData, jSONObject, preserveData, null, null, null, null, null, 1016);
                try {
                    Uri uri = Uri.parse(schema);
                    HunterContainerView hunterContainerViewLIZ2 = LIZ();
                    if (hunterContainerViewLIZ2 != null) {
                        Intrinsics.checkNotNull(uri);
                        hunterContainerViewLIZ2.LIZ(uri, hunterDynamicData, new HunterConfig(null, new C1EH0(uri), null, null, false, null, null, 125), (C2322741FpF) this.c.getValue());
                    }
                    HunterContainerView hunterContainerViewLIZ3 = LIZ();
                    if (hunterContainerViewLIZ3 != null) {
                        hunterContainerViewLIZ3.registerListener("closeHangoutLynxCard", (C1B9P) this.d.getValue());
                    }
                    if (HangoutUtilsKt.LJIIIIZZ(aweme)) {
                        HunterContainerView hunterContainerViewLIZ4 = LIZ();
                        if (hunterContainerViewLIZ4 != null) {
                            hunterContainerViewLIZ4.registerListener("moveHangoutToTwoTab", (C1BG2) this.e.getValue());
                        }
                        HunterContainerView hunterContainerViewLIZ5 = LIZ();
                        if (hunterContainerViewLIZ5 != null) {
                            hunterContainerViewLIZ5.registerListener("refuseMoveHangoutTab", (C1BG1) this.f.getValue());
                        }
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.han.f.c2.con1.car.ly.han10", "obid", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    LIZIZ();
                    return;
                }
                return;
            }
        }
        LIZIZ();
    }
}
