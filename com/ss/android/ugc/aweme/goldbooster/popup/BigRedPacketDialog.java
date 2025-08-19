package com.ss.android.ugc.aweme.goldbooster.popup;

import X.AbstractC1141970fiK;
import X.C1132340fSn;
import X.C1132830fTa;
import X.C1132990fTq;
import X.C1133690fUy;
import X.C1134720fWd;
import X.C1137910fbm;
import X.C1138570fcq;
import X.C1141860fi9;
import X.C1141870fiA;
import X.C1141880fiB;
import X.C1141910fiE;
import X.C1141920fiF;
import X.C1141990fiM;
import X.C1142000fiN;
import X.C1142210fii;
import X.C1142260fin;
import X.C1142530fjE;
import X.C1150310fvm;
import X.C1155940g4r;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C296760BdP;
import X.C779860Ubl;
import X.C824140WEn;
import X.C965110b74;
import X.C997103oM;
import X.InterfaceC1131890fS4;
import X.InterfaceC1132230fSc;
import X.InterfaceC1132510fT4;
import X.InterfaceC1142040fiR;
import Y.AConsumerS112S0100000_25;
import Y.AUListenerS2S0100001_3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.util.DisplayMetrics;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.font.DuxFontHelper;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.bytedance.sdk.xbridge.cn.info.ScreenUtils;
import com.bytedance.ug.sdk.luckycat.impl.bigredpacket.model.RedPacketModel;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.BaseBinderDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ViewType;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.big_red_packet.BigRedPacketStatusCache;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.downgradeimpl.GrowthShoppingDowngradeImpl;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster.activity.RedPacketActivity;
import com.ss.android.ugc.aweme.goldbooster.activity.RedPacketActivityNewStyle;
import com.ss.android.ugc.aweme.goldbooster.api.RedPackRequest;
import com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketDialog;
import com.ss.android.ugc.aweme.goldbooster.popup.activity.manager.RedPacketLandingManager;
import com.ss.android.ugc.aweme.goldbooster.red_packet.RedPacketForLoginManager;
import com.ss.android.ugc.aweme.goldbooster.red_packet.RetryRequestDoneRedPackDialog;
import com.ss.android.ugc.aweme.goldbooster_api.taskpage.core_event.IIncentiveCoreEventService;
import com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.normalize.NormalizedExtendData;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.vibrator.ITaskPageVibratorService;
import com.ss.android.ugc.aweme.viewbinder.RedPacketWithNumberBinder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.luckybird.api.ILuckybirdService;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.android.ugc.pendant.IPendantConfig;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant_base.impl.PendantConfigImpl;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS52S0100100_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class BigRedPacketDialog extends BaseBinderDialog<C1141870fiA> {
    public static final C1141920fiF Companion = new Object() { // from class: X.0fiF
    };
    public final Activity activity;
    public C1141870fiA data;
    public final long dialogManagerStartTimeMS;
    public final String enterFrom;
    public final Lazy incentiveCoreEventService$delegate;
    public final boolean isCompensate;
    public final boolean isExternalJump;
    public boolean isReTry;
    public final long lastStageTimeMS;
    public int mViewBinderStyle;
    public final Function0<Unit> onCloseClick;
    public final Function0<Unit> onOkClick;
    public final C1141870fiA redPacketData;
    public long redPacketShowTimeMS;
    public final Function1<Boolean, Unit> resultCallback;
    public final Lazy taskPageVibratorService$delegate;
    public AbstractC1141970fiK<C1141870fiA> viewBinder;

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.ss.android.ugc.aweme.BaseBinderDialog
    public C1141870fiA getData() {
        return this.data;
    }

    public final boolean isReTry() {
        return this.isReTry;
    }

    private final IIncentiveCoreEventService getIncentiveCoreEventService() {
        Object value = this.incentiveCoreEventService$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IIncentiveCoreEventService) value;
    }

    private final ITaskPageVibratorService getTaskPageVibratorService() {
        return (ITaskPageVibratorService) this.taskPageVibratorService$delegate.getValue();
    }

    private final void onClickRedPacketWithAnim() {
        AbstractC1141970fiK<C1141870fiA> viewBinder = getViewBinder();
        if (viewBinder != null) {
            viewBinder.LJII(new C1141910fiE(this));
        }
    }

    private final void onCloseClickWithAnim() throws JSONException {
        showRedPacketCloseAnimation(new AnimatorListenerAdapter() { // from class: X.0fiC
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) throws JSONException {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.onCloseClick();
                this.a.interactPendant();
            }
        });
    }

    public final void doOnCloseClick() {
        int i = this.mViewBinderStyle;
        if (i != 2 && i != 1) {
            onCloseClick();
        } else {
            onCloseClickWithAnim();
        }
    }

    private final String getEnterFrom() {
        C1141870fiA data = getData();
        if (data != null) {
            int iLJJII = data.LJJII();
            if (iLJJII != 1) {
                if (iLJJII != 2) {
                    if (iLJJII == 6) {
                        return "flash_pop";
                    }
                    return "click_big_red_packet";
                }
                return "feed";
            }
            return "activity_page";
        }
        return "click_big_red_packet";
    }

    private final String getEnterMethod() {
        C1141870fiA data = getData();
        if (data != null) {
            int iLJIJJLI = data.LJIJJLI();
            if (iLJIJJLI != 4) {
                if (iLJIJJLI != 5) {
                    if (iLJIJJLI == 6) {
                        return "flash_pop";
                    }
                    return "red_packet_page";
                }
                return "red_pop";
            }
            return "flash_product_card_pop";
        }
        return "red_packet_page";
    }

    public final boolean canStartAlienationTask() {
        Keva keva = RedPacketForLoginManager.LIZ;
        C1137910fbm c1137910fbmLJIJJ = this.redPacketData.LJIJJ();
        if (c1137910fbmLJIJJ == null) {
            return false;
        }
        RedPacketForLoginManager.LJIIIZ = c1137910fbmLJIJJ;
        return RedPacketForLoginManager.LJFF();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        AbstractC1141970fiK<C1141870fiA> viewBinder = getViewBinder();
        if (viewBinder != null) {
            viewBinder.LIZLLL(this);
        }
        if (!Intrinsics.areEqual(this.enterFrom, "lost_user")) {
            Keva keva = BigRedPacketStatusCache.LIZ;
            BigRedPacketStatusCache.LIZIZ = false;
        }
        notifyBigRedDialogStatus(false);
        super.dismiss();
    }

    public final void showRetryDialog() {
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if (validTopActivity == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new RetryRequestDoneRedPackDialog(validTopActivity, new ALambdaS856S0100000_25(this, BuildConfig.VERSION_CODE)));
    }

    public final void mainViewClick() {
        IComplianceBusinessService iComplianceBusinessServiceLIZ = ComplianceBusinessServiceImpl.LIZ();
        Intrinsics.checkNotNullExpressionValue(iComplianceBusinessServiceLIZ, "getService(...)");
        if (iComplianceBusinessServiceLIZ.isGuestMode()) {
            iComplianceBusinessServiceLIZ.showExitGuestModeDialog(this.activity);
        } else if (this.mViewBinderStyle == 2) {
            onClickRedPacketWithAnim();
        } else {
            onClickRedPacket();
        }
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        BigRedPacketStatusCache.LIZIZ = false;
        ALog.i("BigRedPacketDialog", "onBackPressed");
        C1141860fi9.LIZJ("dialog_click_back", this.enterFrom);
        getIncentiveCoreEventService().notifyBehaviorChange("incentive_system_return");
        doOnCloseClick();
        this.onCloseClick.invoke();
        InterfaceC1131890fS4 interfaceC1131890fS4 = (InterfaceC1131890fS4) GoldPendantService.INSTANCE.query(InterfaceC1131890fS4.class);
        if (interfaceC1131890fS4 != null) {
            interfaceC1131890fS4.LLLF();
        }
    }

    private final void clickRedPacketMob() {
        C1141870fiA data;
        C1142210fii c1142210fiiLJIIIIZZ;
        String strLJFF;
        C1141870fiA data2 = getData();
        if (data2 != null && (c1142210fiiLJIIIIZZ = data2.LJIIIIZZ()) != null && (strLJFF = c1142210fiiLJIIIIZZ.LJFF()) != null && StringUtilsKt.isNonNullOrEmpty(strLJFF)) {
            C1141880fiB.LIZ(getData(), false);
        }
        C1141870fiA data3 = getData();
        if ((data3 != null && data3.LJJII() == 1) || ((data = getData()) != null && data.LJJII() == 2)) {
            C1141880fiB.LIZJ(getData(), false);
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("big_red_packet_click", getEventCommonParams((int) (System.currentTimeMillis() - this.redPacketShowTimeMS)), "com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketDialog", "com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketDialog", "clickRedPacketMob", "()V", "0");
    }

    private final void redPacketCloseMob() {
        C1141870fiA data;
        C1142210fii c1142210fiiLJIIIIZZ;
        String strLJFF;
        C1141870fiA data2 = getData();
        if (data2 != null && (c1142210fiiLJIIIIZZ = data2.LJIIIIZZ()) != null && (strLJFF = c1142210fiiLJIIIIZZ.LJFF()) != null && StringUtilsKt.isNonNullOrEmpty(strLJFF)) {
            C1141880fiB.LIZ(getData(), true);
        }
        C1141870fiA data3 = getData();
        if ((data3 != null && data3.LJJII() == 1) || ((data = getData()) != null && data.LJJII() == 2)) {
            C1141880fiB.LIZJ(getData(), true);
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("close_big_packet", getEventCommonParams((int) (System.currentTimeMillis() - this.redPacketShowTimeMS)), "com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketDialog", "com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketDialog", "redPacketCloseMob", "()V", "0");
    }

    private final void showEnterRedPacketAnim() {
        ViewType viewType = C1142530fjE.LIZ;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view(viewType), "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view(viewType), "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view(viewType), "scaleY", 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
        animatorSet.setDuration(250L);
        animatorSet.start();
    }

    public final void onCloseClick() throws JSONException {
        Map<String, String> mapLJIIJ;
        ALog.i("BigRedPacketDialog", "onCloseClick");
        if (isActivityRunning(this.activity)) {
            dismiss();
        } else {
            ALog.i("BigRedPacket", "can not dismiss, activity is not running");
        }
        this.onCloseClick.invoke();
        if (canStartAlienationTask()) {
            RedPacketForLoginManager.LJIIIZ();
        } else {
            InterfaceC1131890fS4 interfaceC1131890fS4 = (InterfaceC1131890fS4) GoldPendantService.INSTANCE.query(InterfaceC1131890fS4.class);
            if (interfaceC1131890fS4 != null) {
                interfaceC1131890fS4.LLLF();
            }
        }
        redPacketCloseMob();
        C1141870fiA data = getData();
        if (data != null) {
            mapLJIIJ = data.LJIIJ();
        } else {
            mapLJIIJ = null;
        }
        sendSDKEvent("close", mapLJIIJ);
    }

    public final void requestDoneRedpack() {
        ALog.i("BigRedPacketDialog", "requestDoneRedpack");
        long jCurrentTimeMillis = System.currentTimeMillis();
        RedPackRequest.LIZ("https://ic.snssdk.com/luckycat/aweme/v1/task/done/redpack", "new_user_red_envelope_simplified_path").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS52S0100100_25(jCurrentTimeMillis, this, 1), 64), new AConsumerS112S0100000_25((Function1) new ALambdaS52S0100100_25(jCurrentTimeMillis, this, 2), 64));
    }

    private final Bundle getLoginBundle() {
        int iIntValue;
        String strLIZ;
        C965110b74 c965110b74LJIIJJI;
        C965110b74 c965110b74LJIIJJI2;
        Integer numLIZLLL;
        Bundle bundle = new Bundle();
        int currentX = (int) PendantConfigImpl.LIZ().getCurrentX();
        int currentY = (int) PendantConfigImpl.LIZ().getCurrentY();
        C1141870fiA data = getData();
        if (data != null) {
            bundle.putInt("red_packet_login_style", data.LJIILL());
            bundle.putBoolean("intercept_back_press", true);
            bundle.putString("red_packet_enter_from", "redpacket");
            bundle.putBoolean("need_detain", true);
            C1137910fbm c1137910fbmLJIJJ = data.LJIJJ();
            if (c1137910fbmLJIJJ != null && (numLIZLLL = c1137910fbmLJIJJ.LIZLLL()) != null) {
                iIntValue = numLIZLLL.intValue();
            } else {
                iIntValue = 0;
            }
            bundle.putInt("retain_dialog_img", iIntValue);
            if (this.mViewBinderStyle != 0) {
                bundle.putParcelable("account_page_anim_position", new Rect(currentX, currentY, ((int) UIUtils.dip2Px(getContext(), 72.0f)) + currentX, ((int) UIUtils.dip2Px(getContext(), 72.0f)) + currentY));
                bundle.putBoolean("account_page_enter_alpha_anim", true);
                if (this.mViewBinderStyle == 2) {
                    C1141870fiA data2 = getData();
                    String strLIZIZ = null;
                    if (data2 != null && (c965110b74LJIIJJI2 = data2.LJIIJJI()) != null) {
                        strLIZ = c965110b74LJIIJJI2.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    bundle.putString("themeId", strLIZ);
                    C1141870fiA data3 = getData();
                    if (data3 != null && (c965110b74LJIIJJI = data3.LJIIJJI()) != null) {
                        strLIZIZ = c965110b74LJIIJJI.LIZIZ();
                    }
                    bundle.putString("loginDesc", strLIZIZ);
                }
            }
            C1141870fiA data4 = getData();
            if (data4 != null && data4.LJJII() != 0) {
                bundle.putString("ad_platform", "flash");
            }
        }
        return bundle;
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [X.0fiD] */
    @Override // com.ss.android.ugc.aweme.BaseBinderDialog
    public AbstractC1141970fiK<C1141870fiA> getViewBinder() {
        AbstractC1141970fiK<C1141870fiA> redPacketWithNumberBinder;
        Integer numLJIIIZ;
        AbstractC1141970fiK<C1141870fiA> abstractC1141970fiK = this.viewBinder;
        if (abstractC1141970fiK != null) {
            return abstractC1141970fiK;
        }
        C1141870fiA data = getData();
        if (data != null) {
            if (data.LJIJJLI() == 4) {
                redPacketWithNumberBinder = new AbstractC1141970fiK<C1141870fiA>(this) { // from class: X.0fih
                    @Override // X.AbstractC1141970fiK
                    public final void LJFF() {
                        this.LIZ.setContentView(R.layout.__res_0x7f0d14bd);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "dialog");
                    }

                    @Override // X.AbstractC1141970fiK
                    public final View LIZJ(ViewType type) {
                        View viewLIZIZ;
                        Intrinsics.checkNotNullParameter(type, "type");
                        if (type == C1142530fjE.LJ) {
                            View viewLIZIZ2 = LIZIZ();
                            if (viewLIZIZ2 == null) {
                                return null;
                            }
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ2, R.id.root);
                        }
                        if (type == C1142530fjE.LIZLLL) {
                            View viewLIZIZ3 = LIZIZ();
                            if (viewLIZIZ3 == null) {
                                return null;
                            }
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ3, R.id.b1);
                        }
                        if (type == C1142530fjE.LIZ) {
                            View viewLIZIZ4 = LIZIZ();
                            if (viewLIZIZ4 == null) {
                                return null;
                            }
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ4, R.id.oft);
                        }
                        if (type == C1142530fjE.LIZJ) {
                            View viewLIZIZ5 = LIZIZ();
                            if (viewLIZIZ5 == null) {
                                return null;
                            }
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ5, R.id.f3v);
                        }
                        if (type != C1142530fjE.LIZIZ || (viewLIZIZ = LIZIZ()) == null) {
                            return null;
                        }
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.f3z);
                    }

                    @Override // X.AbstractC1141970fiK
                    public final void LIZ(C1141870fiA c1141870fiA) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        float fMeasureText;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
                        TextPaint paint;
                        TextPaint paint2;
                        TextPaint paint3;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
                        CharSequence text;
                        C1141870fiA c1141870fiA2 = c1141870fiA;
                        if (c1141870fiA2 != null) {
                            View viewLIZIZ = LIZIZ();
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = null;
                            if (viewLIZIZ != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.f30);
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                            }
                            TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            if (textView != null) {
                                textView.setText(c1141870fiA2.LJJIFFI());
                            }
                            View viewLIZIZ2 = LIZIZ();
                            if (viewLIZIZ2 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ2, R.id._18b_res_0x7f0ab726);
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                            }
                            TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                            if (textView2 != null) {
                                textView2.setText(c1141870fiA2.LJI());
                            }
                            View viewLIZIZ3 = LIZIZ();
                            if (viewLIZIZ3 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ3, R.id.f30);
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
                            }
                            TextView textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                            float textSize = 0.0f;
                            if (textView3 != null && (paint3 = textView3.getPaint()) != null) {
                                View viewLIZIZ4 = LIZIZ();
                                if (viewLIZIZ4 != null) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ4, R.id.f30);
                                } else {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = null;
                                }
                                DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
                                if (dmtTextView != null) {
                                    text = dmtTextView.getText();
                                } else {
                                    text = null;
                                }
                                fMeasureText = paint3.measureText(String.valueOf(text));
                            } else {
                                fMeasureText = 0.0f;
                            }
                            View viewLIZIZ5 = LIZIZ();
                            if (viewLIZIZ5 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ5, R.id.f30);
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
                            }
                            TextView textView4 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                            if (textView4 != null && (paint2 = textView4.getPaint()) != null) {
                                textSize = paint2.getTextSize();
                            }
                            float f = fMeasureText / 2;
                            LinearGradient linearGradient = new LinearGradient(f, 0.0f, f, textSize, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFDEC5"), Shader.TileMode.CLAMP);
                            View viewLIZIZ6 = LIZIZ();
                            if (viewLIZIZ6 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ6, R.id.f30);
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = null;
                            }
                            TextView textView5 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                            if (textView5 != null && (paint = textView5.getPaint()) != null) {
                                paint.setShader(linearGradient);
                            }
                            View viewLIZIZ7 = LIZIZ();
                            if (viewLIZIZ7 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ7, R.id.f30)) != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.invalidate();
                            }
                            View viewLIZIZ8 = LIZIZ();
                            if (viewLIZIZ8 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ8, R.id.mw8);
                            }
                            ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
                            if (imageView != null) {
                                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) c1141870fiA2.LJII());
                                DisplayMetrics displayMetrics = C09IS.LIZ;
                                lightenImageRequestBuilderLoad.LIZLLL(C09IT.LIZIZ(imageView));
                                lightenImageRequestBuilderLoad.placeholder(R.color.white);
                                CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                                builderNewBuilder.cornersRadius(com.bytedance.bdp.bdpbase.util.UIUtils.dip2Px(imageView.getContext(), 4.0f));
                                lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                                lightenImageRequestBuilderLoad.intoImageView(imageView);
                                lightenImageRequestBuilderLoad.display();
                            }
                        }
                    }

                    @Override // X.AbstractC1141970fiK
                    public final void LJII(C1141910fiE callback) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        View viewLJIIIIZZ = LJIIIIZZ(C1142530fjE.LIZIZ);
                        if (viewLJIIIIZZ != null) {
                            viewLJIIIIZZ.setVisibility(4);
                        }
                        View viewLIZIZ = LIZIZ();
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
                        if (viewLIZIZ != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.vr5);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                        }
                        View viewLIZIZ2 = LIZIZ();
                        if (viewLIZIZ2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ2, R.id.vr4);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                        }
                        View viewLIZIZ3 = LIZIZ();
                        if (viewLIZIZ3 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ3, R.id.phb);
                        }
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "alpha", 1.0f, 0.0f);
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "alpha", 1.0f, 0.0f);
                        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "scaleX", 1.0f, 1.4f);
                        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "scaleX", 1.0f, 1.4f);
                        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "scaleY", 1.0f, 1.4f);
                        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "scaleY", 1.0f, 1.4f);
                        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "translationY", 0.0f, -814.0f);
                        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "translationY", 0.0f, 705.0f);
                        ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "translationY", 0.0f, -814.0f);
                        final AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                        animatorSet.setDuration(250L);
                        TimonTransmit.android_animation_Animator_addListener(animatorSet, callback);
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat5, objectAnimatorOfFloat7, objectAnimatorOfFloat4, objectAnimatorOfFloat6, objectAnimatorOfFloat8, objectAnimatorOfFloat9);
                        animatorSet2.setDuration(250L);
                        animatorSet2.setInterpolator(new C1383490lzs());
                        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.03ZK
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                animatorSet.start();
                            }
                        });
                        animatorSet2.start();
                    }
                };
            } else if (data.LJIJJLI() == 5) {
                redPacketWithNumberBinder = new C1142000fiN(this);
            } else if (data.LJIJJLI() == 6) {
                redPacketWithNumberBinder = new AbstractC1141970fiK<C1141870fiA>(this) { // from class: X.0fiO
                    @Override // X.AbstractC1141970fiK
                    public final void LJFF() {
                        this.LIZ.setContentView(R.layout.__res_0x7f0d14be);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "dialog");
                    }

                    /* JADX WARN: Removed duplicated region for block: B:12:0x0039  */
                    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public static void LJIIIZ(android.widget.TextView r9) {
                        /*
                            r5 = 0
                            if (r9 == 0) goto L46
                            android.text.TextPaint r1 = r9.getPaint()
                            if (r1 == 0) goto L46
                            java.lang.CharSequence r0 = r9.getText()
                            java.lang.String r0 = java.lang.String.valueOf(r0)
                            float r2 = r1.measureText(r0)
                        L15:
                            android.text.TextPaint r0 = r9.getPaint()
                            if (r0 == 0) goto L1f
                            float r5 = r0.getTextSize()
                        L1f:
                            android.graphics.LinearGradient r1 = new android.graphics.LinearGradient
                            r0 = 2
                            float r0 = (float) r0
                            float r2 = r2 / r0
                            r3 = 0
                            java.lang.String r0 = "#FFFFFF"
                            int r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
                            java.lang.String r0 = "#FFDEC5"
                            int r7 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
                            android.graphics.Shader$TileMode r8 = android.graphics.Shader.TileMode.CLAMP
                            r4 = r2
                            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
                            if (r9 == 0) goto L45
                            android.text.TextPaint r0 = r9.getPaint()
                            if (r0 == 0) goto L42
                            r0.setShader(r1)
                        L42:
                            r9.invalidate()
                        L45:
                            return
                        L46:
                            r2 = 0
                            if (r9 == 0) goto L1f
                            goto L15
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1142010fiO.LJIIIZ(android.widget.TextView):void");
                    }

                    @Override // X.AbstractC1141970fiK
                    public final void LIZ(C1141870fiA c1141870fiA) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                        C1141870fiA c1141870fiA2 = c1141870fiA;
                        if (c1141870fiA2 != null) {
                            View viewLIZIZ = LIZIZ();
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
                            if (viewLIZIZ != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.f30);
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                            }
                            TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            if (textView != null) {
                                textView.setText(c1141870fiA2.LJJIFFI());
                            }
                            View viewLIZIZ2 = LIZIZ();
                            if (viewLIZIZ2 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ2, R.id._18b_res_0x7f0ab726);
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                            }
                            TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                            if (textView2 != null) {
                                textView2.setText(c1141870fiA2.LJIIL());
                            }
                            View viewLIZIZ3 = LIZIZ();
                            if (viewLIZIZ3 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ3, R.id.f30);
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
                            }
                            LJIIIZ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                            View viewLIZIZ4 = LIZIZ();
                            if (viewLIZIZ4 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ4, R.id._18b_res_0x7f0ab726);
                            }
                            LJIIIZ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
                        }
                    }

                    @Override // X.AbstractC1141970fiK
                    public final View LIZJ(ViewType type) {
                        View viewLIZIZ;
                        Intrinsics.checkNotNullParameter(type, "type");
                        if (type == C1142530fjE.LJ) {
                            View viewLIZIZ2 = LIZIZ();
                            if (viewLIZIZ2 == null) {
                                return null;
                            }
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ2, R.id.root);
                        }
                        if (type == C1142530fjE.LIZLLL) {
                            View viewLIZIZ3 = LIZIZ();
                            if (viewLIZIZ3 == null) {
                                return null;
                            }
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ3, R.id.b1);
                        }
                        if (type == C1142530fjE.LIZ) {
                            View viewLIZIZ4 = LIZIZ();
                            if (viewLIZIZ4 == null) {
                                return null;
                            }
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ4, R.id.oft);
                        }
                        if (type == C1142530fjE.LIZJ) {
                            View viewLIZIZ5 = LIZIZ();
                            if (viewLIZIZ5 == null) {
                                return null;
                            }
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ5, R.id.f3v);
                        }
                        if (type != C1142530fjE.LIZIZ || (viewLIZIZ = LIZIZ()) == null) {
                            return null;
                        }
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.f3z);
                    }

                    @Override // X.AbstractC1141970fiK
                    public final void LJII(C1141910fiE callback) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        View viewLJIIIIZZ = LJIIIIZZ(C1142530fjE.LIZIZ);
                        if (viewLJIIIIZZ != null) {
                            viewLJIIIIZZ.setVisibility(4);
                        }
                        View viewLIZIZ = LIZIZ();
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
                        if (viewLIZIZ != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.vr5);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                        }
                        View viewLIZIZ2 = LIZIZ();
                        if (viewLIZIZ2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ2, R.id.vr4);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                        }
                        View viewLIZIZ3 = LIZIZ();
                        if (viewLIZIZ3 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ3, R.id.phb);
                        }
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "alpha", 1.0f, 0.0f);
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "alpha", 1.0f, 0.0f);
                        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "scaleX", 1.0f, 1.4f);
                        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "scaleX", 1.0f, 1.4f);
                        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "scaleY", 1.0f, 1.4f);
                        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "scaleY", 1.0f, 1.4f);
                        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "translationY", 0.0f, -814.0f);
                        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "translationY", 0.0f, 705.0f);
                        ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "translationY", 0.0f, -814.0f);
                        final AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                        animatorSet.setDuration(250L);
                        TimonTransmit.android_animation_Animator_addListener(animatorSet, callback);
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat5, objectAnimatorOfFloat7, objectAnimatorOfFloat4, objectAnimatorOfFloat6, objectAnimatorOfFloat8, objectAnimatorOfFloat9);
                        animatorSet2.setDuration(250L);
                        animatorSet2.setInterpolator(new C1383490lzs());
                        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.03ZM
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                animatorSet.start();
                            }
                        });
                        animatorSet2.start();
                    }
                };
            } else if (data.LJIJJLI() == 8) {
                redPacketWithNumberBinder = new C1142260fin(this, this.activity, new InterfaceC1142040fiR() { // from class: X.0fiD
                    @Override // X.InterfaceC1142040fiR
                    public final void LIZ() {
                        this.LIZ.mainViewClick();
                    }

                    @Override // X.InterfaceC1142040fiR
                    public final void LIZIZ() {
                        BigRedPacketStatusCache.LIZIZ = false;
                        C1141860fi9.LIZJ("dialog_click_close", this.LIZ.enterFrom);
                        this.LIZ.doOnCloseClick();
                    }
                });
            } else if (data.LJIJJLI() == 9) {
                redPacketWithNumberBinder = new AbstractC1141970fiK<C1141870fiA>(this) { // from class: X.0fiL
                    @Override // X.AbstractC1141970fiK
                    public final boolean LJI() {
                        return true;
                    }

                    @Override // X.AbstractC1141970fiK
                    public final void LJFF() {
                        this.LIZ.setContentView(R.layout.__res_0x7f0d14b8);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this);
                        Intrinsics.checkNotNullParameter(this, "dialog");
                    }

                    @Override // X.AbstractC1141970fiK
                    public final void LJII(final C1141910fiE callback) {
                        final LottieAnimationView lottieAnimationView;
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        View viewLJIIIIZZ = LJIIIIZZ(C1142530fjE.LIZIZ);
                        if (viewLJIIIIZZ != null) {
                            viewLJIIIIZZ.setVisibility(4);
                        }
                        View viewLIZIZ = LIZIZ();
                        if (viewLIZIZ != null && (lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.skw)) != null) {
                            lottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.03gO
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    lottieAnimationView.setVisibility(4);
                                    C1141980fiL c1141980fiL = this;
                                    AnimatorListenerAdapter animatorListenerAdapter = callback;
                                    View viewLIZIZ2 = c1141980fiL.LIZIZ();
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
                                    if (viewLIZIZ2 != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ2, R.id.vr5);
                                    } else {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                                    }
                                    View viewLIZIZ3 = c1141980fiL.LIZIZ();
                                    if (viewLIZIZ3 != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ3, R.id.vr4);
                                    } else {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                                    }
                                    View viewLIZIZ4 = c1141980fiL.LIZIZ();
                                    if (viewLIZIZ4 != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ4, R.id.vr__res_0x7f0a8eab);
                                    }
                                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "alpha", 1.0f, 0.0f);
                                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "alpha", 1.0f, 0.0f);
                                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "scaleX", 1.0f, 1.4f);
                                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "scaleX", 1.0f, 1.4f);
                                    ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "scaleY", 1.0f, 1.4f);
                                    ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "scaleY", 1.0f, 1.4f);
                                    ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "translationY", 0.0f, -814.0f);
                                    ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "translationY", 0.0f, 705.0f);
                                    ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "translationY", 0.0f, -814.0f);
                                    final AnimatorSet animatorSet = new AnimatorSet();
                                    animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                                    animatorSet.setDuration(250L);
                                    TimonTransmit.android_animation_Animator_addListener(animatorSet, animatorListenerAdapter);
                                    AnimatorSet animatorSet2 = new AnimatorSet();
                                    animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat5, objectAnimatorOfFloat7, objectAnimatorOfFloat4, objectAnimatorOfFloat6, objectAnimatorOfFloat8, objectAnimatorOfFloat9);
                                    animatorSet2.setDuration(250L);
                                    animatorSet2.setInterpolator(new C1383490lzs());
                                    TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.03ZJ
                                        public DelegateAnimatorListener _d_p;

                                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                        public final void onAnimationEnd(Animator animation2) {
                                            Intrinsics.checkNotNullParameter(animation2, "animation");
                                            animatorSet.start();
                                        }
                                    });
                                    animatorSet2.start();
                                }
                            });
                            lottieAnimationView.playAnimation();
                        }
                    }

                    @Override // X.AbstractC1141970fiK
                    public final void LIZ(C1141870fiA c1141870fiA) {
                        TextView textView;
                        C1141870fiA c1141870fiA2 = c1141870fiA;
                        if (c1141870fiA2 == null) {
                            C779860Ubl.LIZIZ("RedPacketForLoginBinder", "bind data null, return");
                            return;
                        }
                        View viewLIZIZ = LIZIZ();
                        if (viewLIZIZ == null || (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.f33)) == null) {
                            return;
                        }
                        String strLJJIFFI = c1141870fiA2.LJJIFFI();
                        if (strLJJIFFI == null) {
                            strLJJIFFI = "";
                        }
                        textView.setText(strLJJIFFI);
                        DuxFontHelper duxFontHelper = DuxFontHelper.INSTANCE;
                        Context context = textView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        Typeface fontSync = duxFontHelper.getFontSync(context, "DouyinSansBold.otf", "dux_typeface");
                        if (fontSync == null) {
                            fontSync = Typeface.DEFAULT_BOLD;
                        }
                        textView.setTypeface(fontSync);
                    }

                    @Override // X.AbstractC1141970fiK
                    public final View LIZJ(ViewType type) {
                        View viewLIZIZ;
                        Intrinsics.checkNotNullParameter(type, "type");
                        if (type == C1142530fjE.LJ) {
                            View viewLIZIZ2 = LIZIZ();
                            if (viewLIZIZ2 == null) {
                                return null;
                            }
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ2, R.id.root);
                        }
                        if (type == C1142530fjE.LIZLLL) {
                            View viewLIZIZ3 = LIZIZ();
                            if (viewLIZIZ3 == null) {
                                return null;
                            }
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ3, R.id.b1);
                        }
                        if (type == C1142530fjE.LIZ) {
                            View viewLIZIZ4 = LIZIZ();
                            if (viewLIZIZ4 == null) {
                                return null;
                            }
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ4, R.id.oft);
                        }
                        if (type == C1142530fjE.LIZJ) {
                            View viewLIZIZ5 = LIZIZ();
                            if (viewLIZIZ5 == null) {
                                return null;
                            }
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ5, R.id.f3w);
                        }
                        if (type != C1142530fjE.LIZIZ || (viewLIZIZ = LIZIZ()) == null) {
                            return null;
                        }
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.f3z);
                    }

                    @Override // X.AbstractC1141970fiK
                    public final void LJ(DialogInterface dialog) {
                        Intrinsics.checkNotNullParameter(dialog, "dialog");
                        View viewLJIIIIZZ = LJIIIIZZ(C1142530fjE.LIZ);
                        if (viewLJIIIIZZ == null) {
                            return;
                        }
                        IPendantConfig iPendantConfigLIZ = PendantConfigImpl.LIZ();
                        int[] iArr = {(int) iPendantConfigLIZ.getCenterX(), (int) iPendantConfigLIZ.getCenterY()};
                        float fRoundToInt = iArr[0] - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 280, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) / 2);
                        float fRoundToInt2 = iArr[1] - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 434, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) / 2);
                        viewLJIIIIZZ.setX(fRoundToInt);
                        viewLJIIIIZZ.setY(fRoundToInt2);
                        ScreenUtils screenUtils = ScreenUtils.INSTANCE;
                        float screenWidth = (screenUtils.getScreenWidth(C1740710vI2.LIZJ()) / 2) - iArr[0];
                        ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(0.0f, screenWidth);
                        valueAnimatorOfFloat.addUpdateListener(new AUListenerS2S0100001_3(viewLJIIIIZZ, fRoundToInt, 3));
                        ValueAnimator valueAnimatorOfFloat2 = ObjectAnimator.ofFloat(0.0f, (screenUtils.getScreenHeight(C1740710vI2.LIZJ()) / 2) - iArr[1]);
                        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS2S0100001_3(viewLJIIIIZZ, fRoundToInt2, 4));
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewLJIIIIZZ, (Property<View, Float>) View.SCALE_X, 0.0f, 1.0f);
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewLJIIIIZZ, (Property<View, Float>) View.SCALE_Y, 0.0f, 1.0f);
                        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewLJIIIIZZ, (Property<View, Float>) View.ALPHA, 0.0f, 1.0f);
                        objectAnimatorOfFloat3.setInterpolator(new LinearInterpolator());
                        objectAnimatorOfFloat3.setDuration(160L);
                        AnimatorSet animatorSet = new AnimatorSet();
                        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, objectAnimatorOfFloat, objectAnimatorOfFloat2);
                        animatorSet.setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f));
                        animatorSet.setDuration(320L);
                        animatorSet.start();
                        objectAnimatorOfFloat3.start();
                    }
                };
            } else {
                C1142210fii c1142210fiiLJIIIIZZ = data.LJIIIIZZ();
                if (c1142210fiiLJIIIIZZ != null && (numLJIIIZ = c1142210fiiLJIIIIZZ.LJIIIZ()) != null && numLJIIIZ.intValue() == 4) {
                    redPacketWithNumberBinder = new AbstractC1141970fiK<C1141870fiA>(this) { // from class: X.0fij
                        public final String LIZIZ;
                        public final int LIZJ;
                        public final int LIZLLL;
                        public final int LJ;

                        @Override // X.AbstractC1141970fiK
                        public final void LJFF() {
                            this.LIZ.setContentView(R.layout.__res_0x7f0d14ae);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(this);
                            Intrinsics.checkNotNullParameter(this, "dialog");
                            this.LIZIZ = "RedPacketWithEcommerce";
                            this.LIZJ = 1;
                            this.LIZLLL = 2;
                            this.LJ = 3;
                        }

                        @Override // X.AbstractC1141970fiK
                        public final View LIZJ(ViewType type) {
                            View viewLIZIZ;
                            Intrinsics.checkNotNullParameter(type, "type");
                            if (type == C1142530fjE.LJ) {
                                View viewLIZIZ2 = LIZIZ();
                                if (viewLIZIZ2 == null) {
                                    return null;
                                }
                                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ2, R.id.root);
                            }
                            if (type == C1142530fjE.LIZ) {
                                View viewLIZIZ3 = LIZIZ();
                                if (viewLIZIZ3 == null) {
                                    return null;
                                }
                                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ3, R.id._1ty_res_0x7f0ab4e5);
                            }
                            if (type == C1142530fjE.LIZJ) {
                                View viewLIZIZ4 = LIZIZ();
                                if (viewLIZIZ4 == null) {
                                    return null;
                                }
                                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ4, R.id.f3v);
                            }
                            if (type != C1142530fjE.LIZLLL || (viewLIZIZ = LIZIZ()) == null) {
                                return null;
                            }
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.b1);
                        }

                        @Override // X.AbstractC1141970fiK
                        public final void LIZ(C1141870fiA c1141870fiA) {
                            int size;
                            int size2;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            String strLIZ;
                            String strLIZJ;
                            List<C1142230fik> listLJI;
                            C1142230fik c1142230fik;
                            String strLIZIZ;
                            List<C1142230fik> listLJI2;
                            C1142230fik c1142230fik2;
                            List<C1142230fik> listLJI3;
                            C1142230fik c1142230fik3;
                            List<C1142230fik> listLJI4;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                            String strLIZ2;
                            String strLIZJ2;
                            String strLIZIZ2;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                            List<C1142230fik> listLJI5;
                            C1142230fik c1142230fik4;
                            List<C1142230fik> listLJI6;
                            C1142230fik c1142230fik5;
                            List<C1142230fik> listLJI7;
                            C1142230fik c1142230fik6;
                            List<C1142230fik> listLJI8;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                            String strLIZ3;
                            String strLIZJ3;
                            String strLIZIZ3;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                            List<C1142230fik> listLJI9;
                            C1142230fik c1142230fik7;
                            List<C1142230fik> listLJI10;
                            C1142230fik c1142230fik8;
                            List<C1142230fik> listLJI11;
                            C1142230fik c1142230fik9;
                            List<C1142230fik> listLJI12;
                            String strLJIIIIZZ;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
                            String strLJ;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
                            String strLIZLLL;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
                            String strLIZJ4;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
                            String strLJIIJJI;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
                            C964290b5k c964290b5kLJIIJ;
                            Integer numLIZ;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
                            ViewGroup.LayoutParams layoutParams;
                            C964290b5k c964290b5kLJIIJ2;
                            Integer numLIZJ;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
                            ViewGroup.LayoutParams layoutParams2;
                            C964290b5k c964290b5kLJIIJ3;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
                            String strLIZIZ4;
                            C964290b5k c964290b5kLJIIJ4;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
                            String strLIZIZ5;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
                            C1141870fiA c1141870fiA2 = c1141870fiA;
                            if (c1141870fiA2 != null) {
                                C1142210fii c1142210fiiLJIIIIZZ2 = c1141870fiA2.LJIIIIZZ();
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = null;
                                if (c1142210fiiLJIIIIZZ2 != null && (strLIZIZ5 = c1142210fiiLJIIIIZZ2.LIZIZ()) != null) {
                                    View viewLIZIZ = LIZIZ();
                                    if (viewLIZIZ != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.vr1);
                                    } else {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = null;
                                    }
                                    FrescoHelper.bindImage((RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, strLIZIZ5);
                                }
                                C1142210fii c1142210fiiLJIIIIZZ3 = c1141870fiA2.LJIIIIZZ();
                                if (c1142210fiiLJIIIIZZ3 != null && (c964290b5kLJIIJ3 = c1142210fiiLJIIIIZZ3.LJIIJ()) != null && c964290b5kLJIIJ3.LIZIZ() != null) {
                                    View viewLIZIZ2 = LIZIZ();
                                    if (viewLIZIZ2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ2, R.id._0qv_res_0x7f0aae0b)) != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14.setBackground(null);
                                    }
                                    View viewLIZIZ3 = LIZIZ();
                                    if (viewLIZIZ3 != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ3, R.id._0qv_res_0x7f0aae0b);
                                    } else {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = null;
                                    }
                                    RemoteImageView remoteImageView = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
                                    C1142210fii c1142210fiiLJIIIIZZ4 = c1141870fiA2.LJIIIIZZ();
                                    if (c1142210fiiLJIIIIZZ4 != null && (c964290b5kLJIIJ4 = c1142210fiiLJIIIIZZ4.LJIIJ()) != null) {
                                        strLIZIZ4 = c964290b5kLJIIJ4.LIZIZ();
                                    } else {
                                        strLIZIZ4 = null;
                                    }
                                    FrescoHelper.bindImage(remoteImageView, strLIZIZ4);
                                }
                                C1142210fii c1142210fiiLJIIIIZZ5 = c1141870fiA2.LJIIIIZZ();
                                if (c1142210fiiLJIIIIZZ5 != null && (c964290b5kLJIIJ2 = c1142210fiiLJIIIIZZ5.LJIIJ()) != null && (numLIZJ = c964290b5kLJIIJ2.LIZJ()) != null) {
                                    int iIntValue = numLIZJ.intValue();
                                    View viewLIZIZ4 = LIZIZ();
                                    if (viewLIZIZ4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ4, R.id._0qv_res_0x7f0aae0b)) != null && (layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12.getLayoutParams()) != null) {
                                        layoutParams2.width = UnitUtils.dp2px(iIntValue);
                                    }
                                }
                                C1142210fii c1142210fiiLJIIIIZZ6 = c1141870fiA2.LJIIIIZZ();
                                if (c1142210fiiLJIIIIZZ6 != null && (c964290b5kLJIIJ = c1142210fiiLJIIIIZZ6.LJIIJ()) != null && (numLIZ = c964290b5kLJIIJ.LIZ()) != null) {
                                    int iIntValue2 = numLIZ.intValue();
                                    View viewLIZIZ5 = LIZIZ();
                                    if (viewLIZIZ5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ5, R.id._0qv_res_0x7f0aae0b)) != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11.getLayoutParams()) != null) {
                                        layoutParams.height = UnitUtils.dp2px(iIntValue2);
                                    }
                                }
                                C1142210fii c1142210fiiLJIIIIZZ7 = c1141870fiA2.LJIIIIZZ();
                                if (c1142210fiiLJIIIIZZ7 != null && (strLJIIJJI = c1142210fiiLJIIIIZZ7.LJIIJJI()) != null) {
                                    View viewLIZIZ6 = LIZIZ();
                                    if (viewLIZIZ6 != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ6, R.id._01c_res_0x7f0aafc8);
                                    } else {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = null;
                                    }
                                    TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
                                    if (textView != null) {
                                        textView.setText(strLJIIJJI);
                                    }
                                }
                                C1142210fii c1142210fiiLJIIIIZZ8 = c1141870fiA2.LJIIIIZZ();
                                if (c1142210fiiLJIIIIZZ8 != null && (strLIZJ4 = c1142210fiiLJIIIIZZ8.LIZJ()) != null) {
                                    View viewLIZIZ7 = LIZIZ();
                                    if (viewLIZIZ7 != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ7, R.id.hd2);
                                    } else {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = null;
                                    }
                                    TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
                                    if (textView2 != null) {
                                        textView2.setText(strLIZJ4);
                                    }
                                }
                                C1142210fii c1142210fiiLJIIIIZZ9 = c1141870fiA2.LJIIIIZZ();
                                if (c1142210fiiLJIIIIZZ9 != null && (strLIZLLL = c1142210fiiLJIIIIZZ9.LIZLLL()) != null) {
                                    View viewLIZIZ8 = LIZIZ();
                                    if (viewLIZIZ8 != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ8, R.id._1ty_res_0x7f0ab4e5);
                                    } else {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = null;
                                    }
                                    TextView textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
                                    if (textView3 != null) {
                                        textView3.setText(strLIZLLL);
                                    }
                                }
                                C1142210fii c1142210fiiLJIIIIZZ10 = c1141870fiA2.LJIIIIZZ();
                                if (c1142210fiiLJIIIIZZ10 != null && (strLJ = c1142210fiiLJIIIIZZ10.LJ()) != null) {
                                    View viewLIZIZ9 = LIZIZ();
                                    if (viewLIZIZ9 != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ9, R.id.b0n);
                                    } else {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = null;
                                    }
                                    TextView textView4 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
                                    if (textView4 != null) {
                                        textView4.setText(strLJ);
                                    }
                                }
                                C1142210fii c1142210fiiLJIIIIZZ11 = c1141870fiA2.LJIIIIZZ();
                                if (c1142210fiiLJIIIIZZ11 != null && (strLJIIIIZZ = c1142210fiiLJIIIIZZ11.LJIIIIZZ()) != null) {
                                    View viewLIZIZ10 = LIZIZ();
                                    if (viewLIZIZ10 != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ10, R.id.hd1);
                                    } else {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = null;
                                    }
                                    TextView textView5 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
                                    if (textView5 != null) {
                                        textView5.setText(strLJIIIIZZ);
                                    }
                                }
                                C1142210fii c1142210fiiLJIIIIZZ12 = c1141870fiA2.LJIIIIZZ();
                                int size3 = 0;
                                if (c1142210fiiLJIIIIZZ12 != null && (listLJI12 = c1142210fiiLJIIIIZZ12.LJI()) != null) {
                                    size = listLJI12.size();
                                } else {
                                    size = 0;
                                }
                                String str = "";
                                if (size >= this.LIZJ) {
                                    View viewLIZIZ11 = LIZIZ();
                                    if (viewLIZIZ11 != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ11, R.id.ejp);
                                    } else {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
                                    }
                                    RemoteImageView remoteImageView2 = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                                    C1142210fii c1142210fiiLJIIIIZZ13 = c1141870fiA2.LJIIIIZZ();
                                    if (c1142210fiiLJIIIIZZ13 != null && (listLJI11 = c1142210fiiLJIIIIZZ13.LJI()) != null && (c1142230fik9 = listLJI11.get(0)) != null) {
                                        strLIZ3 = c1142230fik9.LIZ();
                                    } else {
                                        strLIZ3 = null;
                                    }
                                    FrescoHelper.bindImage(remoteImageView2, strLIZ3);
                                    C1142210fii c1142210fiiLJIIIIZZ14 = c1141870fiA2.LJIIIIZZ();
                                    if (c1142210fiiLJIIIIZZ14 == null || (listLJI10 = c1142210fiiLJIIIIZZ14.LJI()) == null || (c1142230fik8 = listLJI10.get(0)) == null || (strLIZJ3 = c1142230fik8.LIZJ()) == null) {
                                        strLIZJ3 = "";
                                    }
                                    C1142210fii c1142210fiiLJIIIIZZ15 = c1141870fiA2.LJIIIIZZ();
                                    if (c1142210fiiLJIIIIZZ15 == null || (listLJI9 = c1142210fiiLJIIIIZZ15.LJI()) == null || (c1142230fik7 = listLJI9.get(0)) == null || (strLIZIZ3 = c1142230fik7.LIZIZ()) == null) {
                                        strLIZIZ3 = "";
                                    }
                                    if (StringUtilsKt.isNonNullOrEmpty(strLIZJ3) && StringUtilsKt.isNonNullOrEmpty(strLIZIZ3)) {
                                        View viewLIZIZ12 = LIZIZ();
                                        if (viewLIZIZ12 != null) {
                                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ12, R.id.ejq);
                                        } else {
                                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = null;
                                        }
                                        TextView textView6 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                                        if (textView6 != null) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append(strLIZJ3);
                                            sb.append(strLIZIZ3);
                                            textView6.setText(StringBuilderCache.release(sb));
                                        }
                                    }
                                }
                                C1142210fii c1142210fiiLJIIIIZZ16 = c1141870fiA2.LJIIIIZZ();
                                if (c1142210fiiLJIIIIZZ16 != null && (listLJI8 = c1142210fiiLJIIIIZZ16.LJI()) != null) {
                                    size2 = listLJI8.size();
                                } else {
                                    size2 = 0;
                                }
                                if (size2 >= this.LIZLLL) {
                                    View viewLIZIZ13 = LIZIZ();
                                    if (viewLIZIZ13 != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ13, R.id.ejj);
                                    } else {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                                    }
                                    RemoteImageView remoteImageView3 = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                                    C1142210fii c1142210fiiLJIIIIZZ17 = c1141870fiA2.LJIIIIZZ();
                                    if (c1142210fiiLJIIIIZZ17 != null && (listLJI7 = c1142210fiiLJIIIIZZ17.LJI()) != null && (c1142230fik6 = listLJI7.get(1)) != null) {
                                        strLIZ2 = c1142230fik6.LIZ();
                                    } else {
                                        strLIZ2 = null;
                                    }
                                    FrescoHelper.bindImage(remoteImageView3, strLIZ2);
                                    C1142210fii c1142210fiiLJIIIIZZ18 = c1141870fiA2.LJIIIIZZ();
                                    if (c1142210fiiLJIIIIZZ18 == null || (listLJI6 = c1142210fiiLJIIIIZZ18.LJI()) == null || (c1142230fik5 = listLJI6.get(1)) == null || (strLIZJ2 = c1142230fik5.LIZJ()) == null) {
                                        strLIZJ2 = "";
                                    }
                                    C1142210fii c1142210fiiLJIIIIZZ19 = c1141870fiA2.LJIIIIZZ();
                                    if (c1142210fiiLJIIIIZZ19 == null || (listLJI5 = c1142210fiiLJIIIIZZ19.LJI()) == null || (c1142230fik4 = listLJI5.get(1)) == null || (strLIZIZ2 = c1142230fik4.LIZIZ()) == null) {
                                        strLIZIZ2 = "";
                                    }
                                    if (StringUtilsKt.isNonNullOrEmpty(strLIZJ2) && StringUtilsKt.isNonNullOrEmpty(strLIZIZ2)) {
                                        View viewLIZIZ14 = LIZIZ();
                                        if (viewLIZIZ14 != null) {
                                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ14, R.id.ejk);
                                        } else {
                                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
                                        }
                                        TextView textView7 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                                        if (textView7 != null) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append(strLIZJ2);
                                            sb2.append(strLIZIZ2);
                                            textView7.setText(StringBuilderCache.release(sb2));
                                        }
                                    }
                                }
                                C1142210fii c1142210fiiLJIIIIZZ20 = c1141870fiA2.LJIIIIZZ();
                                if (c1142210fiiLJIIIIZZ20 != null && (listLJI4 = c1142210fiiLJIIIIZZ20.LJI()) != null) {
                                    size3 = listLJI4.size();
                                }
                                if (size3 >= this.LJ) {
                                    View viewLIZIZ15 = LIZIZ();
                                    if (viewLIZIZ15 != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ15, R.id.ejz);
                                    } else {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                                    }
                                    RemoteImageView remoteImageView4 = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                    C1142210fii c1142210fiiLJIIIIZZ21 = c1141870fiA2.LJIIIIZZ();
                                    if (c1142210fiiLJIIIIZZ21 != null && (listLJI3 = c1142210fiiLJIIIIZZ21.LJI()) != null && (c1142230fik3 = listLJI3.get(2)) != null) {
                                        strLIZ = c1142230fik3.LIZ();
                                    } else {
                                        strLIZ = null;
                                    }
                                    FrescoHelper.bindImage(remoteImageView4, strLIZ);
                                    C1142210fii c1142210fiiLJIIIIZZ22 = c1141870fiA2.LJIIIIZZ();
                                    if (c1142210fiiLJIIIIZZ22 == null || (listLJI2 = c1142210fiiLJIIIIZZ22.LJI()) == null || (c1142230fik2 = listLJI2.get(2)) == null || (strLIZJ = c1142230fik2.LIZJ()) == null) {
                                        strLIZJ = "";
                                    }
                                    C1142210fii c1142210fiiLJIIIIZZ23 = c1141870fiA2.LJIIIIZZ();
                                    if (c1142210fiiLJIIIIZZ23 != null && (listLJI = c1142210fiiLJIIIIZZ23.LJI()) != null && (c1142230fik = listLJI.get(2)) != null && (strLIZIZ = c1142230fik.LIZIZ()) != null) {
                                        str = strLIZIZ;
                                    }
                                    if (StringUtilsKt.isNonNullOrEmpty(strLIZJ) && StringUtilsKt.isNonNullOrEmpty(str)) {
                                        View viewLIZIZ16 = LIZIZ();
                                        if (viewLIZIZ16 != null) {
                                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ16, R.id.ej0);
                                        }
                                        TextView textView8 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
                                        if (textView8 != null) {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append(strLIZJ);
                                            sb3.append(str);
                                            textView8.setText(StringBuilderCache.release(sb3));
                                        }
                                    }
                                }
                                ALog.i(this.LIZIZ, "RedPacketWithEcommerce bind is finish");
                            }
                        }
                    };
                } else if (data.LJJIIJ()) {
                    if (this.mViewBinderStyle == 1) {
                        redPacketWithNumberBinder = new AbstractC1141970fiK<C1141870fiA>(this) { // from class: X.0fiP
                            @Override // X.AbstractC1141970fiK
                            public final void LJFF() {
                                this.LIZ.setContentView(R.layout.__res_0x7f0d14bc);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(this);
                                Intrinsics.checkNotNullParameter(this, "dialog");
                            }

                            @Override // X.AbstractC1141970fiK
                            public final View LIZJ(ViewType type) {
                                View viewLIZIZ;
                                Intrinsics.checkNotNullParameter(type, "type");
                                if (type == C1142530fjE.LJ) {
                                    View viewLIZIZ2 = LIZIZ();
                                    if (viewLIZIZ2 == null) {
                                        return null;
                                    }
                                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ2, R.id.root);
                                }
                                if (type == C1142530fjE.LIZLLL) {
                                    View viewLIZIZ3 = LIZIZ();
                                    if (viewLIZIZ3 == null) {
                                        return null;
                                    }
                                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ3, R.id.b1);
                                }
                                if (type == C1142530fjE.LIZ) {
                                    View viewLIZIZ4 = LIZIZ();
                                    if (viewLIZIZ4 == null) {
                                        return null;
                                    }
                                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ4, R.id.oft);
                                }
                                if (type == C1142530fjE.LIZJ) {
                                    View viewLIZIZ5 = LIZIZ();
                                    if (viewLIZIZ5 == null) {
                                        return null;
                                    }
                                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ5, R.id.f3w);
                                }
                                if (type != C1142530fjE.LIZIZ || (viewLIZIZ = LIZIZ()) == null) {
                                    return null;
                                }
                                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.f3z);
                            }

                            @Override // X.AbstractC1141970fiK
                            public final void LIZ(C1141870fiA c1141870fiA) {
                                boolean z;
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                                String string;
                                int iLIZ;
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
                                C1141870fiA c1141870fiA2 = c1141870fiA;
                                if (c1141870fiA2 != null) {
                                    if (c1141870fiA2.LIZ() > 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = null;
                                    if (Intrinsics.areEqual(Boolean.valueOf(z), Boolean.TRUE)) {
                                        View viewLIZIZ = LIZIZ();
                                        if (viewLIZIZ != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.vr__res_0x7f0a8eac)) != null) {
                                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(0);
                                        }
                                        View viewLIZIZ2 = LIZIZ();
                                        if (viewLIZIZ2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ2, R.id.vr__res_0x7f0a8eab)) != null) {
                                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(4);
                                        }
                                        View viewLIZIZ3 = LIZIZ();
                                        if (viewLIZIZ3 != null) {
                                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ3, R.id.f31);
                                        } else {
                                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
                                        }
                                        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                                        if (textView != null) {
                                            textView.setText(c1141870fiA2.LJJIFFI());
                                        }
                                        if (TextUtils.equals(c1141870fiA2.LIZIZ(), "gold")) {
                                            string = this.LIZ.getContext().getString(R.string.__res_0x7f113738);
                                        } else {
                                            string = this.LIZ.getContext().getString(R.string.__res_0x7f113754);
                                        }
                                        Intrinsics.checkNotNull(string);
                                        if (c1141870fiA2.LIZ() <= 0) {
                                            iLIZ = 3800;
                                        } else {
                                            iLIZ = c1141870fiA2.LIZ();
                                        }
                                        String formatPrice = RedPacketModel.getFormatPrice(iLIZ);
                                        int iDip2Px = (int) UIUtils.dip2Px(this.LIZ.getContext(), 15.5f);
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                        spannableStringBuilder.append((CharSequence) formatPrice);
                                        SpannableString spannableString = new SpannableString(string);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(iDip2Px, false), 0, string.length(), 33);
                                        spannableStringBuilder.append((CharSequence) spannableString);
                                        View viewLIZIZ4 = LIZIZ();
                                        if (viewLIZIZ4 != null) {
                                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ4, R.id.f3y);
                                        }
                                        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
                                        if (textView2 != null) {
                                            textView2.setText(spannableStringBuilder);
                                            return;
                                        }
                                        return;
                                    }
                                    View viewLIZIZ5 = LIZIZ();
                                    if (viewLIZIZ5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ5, R.id.vr__res_0x7f0a8eac)) != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(4);
                                    }
                                    View viewLIZIZ6 = LIZIZ();
                                    if (viewLIZIZ6 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ6, R.id.vr__res_0x7f0a8eab)) != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                                    }
                                    View viewLIZIZ7 = LIZIZ();
                                    if (viewLIZIZ7 != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ7, R.id.f30);
                                    } else {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                                    }
                                    TextView textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                    if (textView3 != null) {
                                        textView3.setText(c1141870fiA2.LJJIFFI());
                                    }
                                    View viewLIZIZ8 = LIZIZ();
                                    if (viewLIZIZ8 != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ8, R.id.f33);
                                    }
                                    TextView textView4 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
                                    if (textView4 == null) {
                                        return;
                                    }
                                    textView4.setText(c1141870fiA2.LJIIL());
                                }
                            }
                        };
                    } else {
                        int iLJIJJLI = data.LJIJJLI();
                        if (iLJIJJLI != 0) {
                            if (iLJIJJLI != 3 && iLJIJJLI != 7) {
                                redPacketWithNumberBinder = new RedPacketWithNumberBinder(this, RedPacketWithNumberBinder.CloseStyle.CLOSE_ON_BOTTOM);
                            } else {
                                redPacketWithNumberBinder = new C1141990fiM(this);
                            }
                        } else {
                            redPacketWithNumberBinder = new AbstractC1141970fiK<C1141870fiA>(this) { // from class: X.0fiQ
                                @Override // X.AbstractC1141970fiK
                                public final void LJFF() {
                                    this.LIZ.setContentView(R.layout.__res_0x7f0d14bb);
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(this);
                                    Intrinsics.checkNotNullParameter(this, "dialog");
                                }

                                @Override // X.AbstractC1141970fiK
                                public final void LIZ(C1141870fiA c1141870fiA) {
                                    String strLJJIFFI;
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                    C1141870fiA c1141870fiA2 = c1141870fiA;
                                    String strLJJIFFI2 = null;
                                    if (c1141870fiA2 != null) {
                                        strLJJIFFI = c1141870fiA2.LJJIFFI();
                                    } else {
                                        strLJJIFFI = null;
                                    }
                                    if (!TextUtils.isEmpty(strLJJIFFI)) {
                                        View viewLJIIIIZZ = LJIIIIZZ(C1142530fjE.LJ);
                                        if (viewLJIIIIZZ != null) {
                                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLJIIIIZZ, R.id.f31);
                                        } else {
                                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                                        }
                                        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                        if (textView != null) {
                                            if (c1141870fiA2 != null) {
                                                strLJJIFFI2 = c1141870fiA2.LJJIFFI();
                                            }
                                            textView.setText(strLJJIFFI2);
                                        }
                                    }
                                }

                                @Override // X.AbstractC1141970fiK
                                public final View LIZJ(ViewType type) {
                                    View viewLIZIZ;
                                    Intrinsics.checkNotNullParameter(type, "type");
                                    if (type == C1142530fjE.LJ) {
                                        View viewLIZIZ2 = LIZIZ();
                                        if (viewLIZIZ2 == null) {
                                            return null;
                                        }
                                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ2, R.id.root);
                                    }
                                    if (type == C1142530fjE.LIZLLL) {
                                        View viewLIZIZ3 = LIZIZ();
                                        if (viewLIZIZ3 == null) {
                                            return null;
                                        }
                                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ3, R.id.b1);
                                    }
                                    if (type == C1142530fjE.LIZ) {
                                        View viewLIZIZ4 = LIZIZ();
                                        if (viewLIZIZ4 == null) {
                                            return null;
                                        }
                                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ4, R.id.oft);
                                    }
                                    if (type == C1142530fjE.LIZJ) {
                                        View viewLIZIZ5 = LIZIZ();
                                        if (viewLIZIZ5 == null) {
                                            return null;
                                        }
                                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ5, R.id.f3v);
                                    }
                                    if (type != C1142530fjE.LIZIZ || (viewLIZIZ = LIZIZ()) == null) {
                                        return null;
                                    }
                                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.f3z);
                                }
                            };
                        }
                    }
                } else {
                    int i = this.mViewBinderStyle;
                    if (i == 1) {
                        redPacketWithNumberBinder = new AbstractC1141970fiK<C1141870fiA>(this) { // from class: X.0fiP
                            @Override // X.AbstractC1141970fiK
                            public final void LJFF() {
                                this.LIZ.setContentView(R.layout.__res_0x7f0d14bc);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(this);
                                Intrinsics.checkNotNullParameter(this, "dialog");
                            }

                            @Override // X.AbstractC1141970fiK
                            public final View LIZJ(ViewType type) {
                                View viewLIZIZ;
                                Intrinsics.checkNotNullParameter(type, "type");
                                if (type == C1142530fjE.LJ) {
                                    View viewLIZIZ2 = LIZIZ();
                                    if (viewLIZIZ2 == null) {
                                        return null;
                                    }
                                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ2, R.id.root);
                                }
                                if (type == C1142530fjE.LIZLLL) {
                                    View viewLIZIZ3 = LIZIZ();
                                    if (viewLIZIZ3 == null) {
                                        return null;
                                    }
                                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ3, R.id.b1);
                                }
                                if (type == C1142530fjE.LIZ) {
                                    View viewLIZIZ4 = LIZIZ();
                                    if (viewLIZIZ4 == null) {
                                        return null;
                                    }
                                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ4, R.id.oft);
                                }
                                if (type == C1142530fjE.LIZJ) {
                                    View viewLIZIZ5 = LIZIZ();
                                    if (viewLIZIZ5 == null) {
                                        return null;
                                    }
                                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ5, R.id.f3w);
                                }
                                if (type != C1142530fjE.LIZIZ || (viewLIZIZ = LIZIZ()) == null) {
                                    return null;
                                }
                                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.f3z);
                            }

                            @Override // X.AbstractC1141970fiK
                            public final void LIZ(C1141870fiA c1141870fiA) {
                                boolean z;
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                                String string;
                                int iLIZ;
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
                                C1141870fiA c1141870fiA2 = c1141870fiA;
                                if (c1141870fiA2 != null) {
                                    if (c1141870fiA2.LIZ() > 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = null;
                                    if (Intrinsics.areEqual(Boolean.valueOf(z), Boolean.TRUE)) {
                                        View viewLIZIZ = LIZIZ();
                                        if (viewLIZIZ != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.vr__res_0x7f0a8eac)) != null) {
                                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(0);
                                        }
                                        View viewLIZIZ2 = LIZIZ();
                                        if (viewLIZIZ2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ2, R.id.vr__res_0x7f0a8eab)) != null) {
                                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(4);
                                        }
                                        View viewLIZIZ3 = LIZIZ();
                                        if (viewLIZIZ3 != null) {
                                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ3, R.id.f31);
                                        } else {
                                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = null;
                                        }
                                        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                                        if (textView != null) {
                                            textView.setText(c1141870fiA2.LJJIFFI());
                                        }
                                        if (TextUtils.equals(c1141870fiA2.LIZIZ(), "gold")) {
                                            string = this.LIZ.getContext().getString(R.string.__res_0x7f113738);
                                        } else {
                                            string = this.LIZ.getContext().getString(R.string.__res_0x7f113754);
                                        }
                                        Intrinsics.checkNotNull(string);
                                        if (c1141870fiA2.LIZ() <= 0) {
                                            iLIZ = 3800;
                                        } else {
                                            iLIZ = c1141870fiA2.LIZ();
                                        }
                                        String formatPrice = RedPacketModel.getFormatPrice(iLIZ);
                                        int iDip2Px = (int) UIUtils.dip2Px(this.LIZ.getContext(), 15.5f);
                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                                        spannableStringBuilder.append((CharSequence) formatPrice);
                                        SpannableString spannableString = new SpannableString(string);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(iDip2Px, false), 0, string.length(), 33);
                                        spannableStringBuilder.append((CharSequence) spannableString);
                                        View viewLIZIZ4 = LIZIZ();
                                        if (viewLIZIZ4 != null) {
                                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ4, R.id.f3y);
                                        }
                                        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
                                        if (textView2 != null) {
                                            textView2.setText(spannableStringBuilder);
                                            return;
                                        }
                                        return;
                                    }
                                    View viewLIZIZ5 = LIZIZ();
                                    if (viewLIZIZ5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ5, R.id.vr__res_0x7f0a8eac)) != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(4);
                                    }
                                    View viewLIZIZ6 = LIZIZ();
                                    if (viewLIZIZ6 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ6, R.id.vr__res_0x7f0a8eab)) != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                                    }
                                    View viewLIZIZ7 = LIZIZ();
                                    if (viewLIZIZ7 != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ7, R.id.f30);
                                    } else {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                                    }
                                    TextView textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                                    if (textView3 != null) {
                                        textView3.setText(c1141870fiA2.LJJIFFI());
                                    }
                                    View viewLIZIZ8 = LIZIZ();
                                    if (viewLIZIZ8 != null) {
                                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ8, R.id.f33);
                                    }
                                    TextView textView4 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
                                    if (textView4 == null) {
                                        return;
                                    }
                                    textView4.setText(c1141870fiA2.LJIIL());
                                }
                            }
                        };
                    } else if (i == 2) {
                        redPacketWithNumberBinder = new C1141990fiM(this);
                    } else {
                        redPacketWithNumberBinder = new RedPacketWithNumberBinder(this, RedPacketWithNumberBinder.CloseStyle.CLOSE_ON_BOTTOM);
                    }
                }
            }
            this.viewBinder = redPacketWithNumberBinder;
        }
        return this.viewBinder;
    }

    public final void interactPendant() {
        InterfaceC1132510fT4 interfaceC1132510fT4;
        C1132340fSn c1132340fSnLJIJ;
        C1132990fTq c1132990fTqLJIIZILJ;
        C1132990fTq c1132990fTqLJIIZILJ2;
        NormalizedExtendData normalizedExtendDataLIZIZ;
        if (canStartAlienationTask()) {
            return;
        }
        IVideoPendant iVideoPendantLIZIZ = PendantFactoryImpl.LJII().LIZIZ();
        if (iVideoPendantLIZIZ != null) {
            iVideoPendantLIZIZ.showLightAnimation();
        }
        C1141870fiA data = getData();
        if (data != null && (c1132990fTqLJIIZILJ2 = data.LJIIZILJ()) != null && (normalizedExtendDataLIZIZ = C1132830fTa.LIZIZ(c1132990fTqLJIIZILJ2, null, true)) != null) {
            InterfaceC1132230fSc interfaceC1132230fSc = (InterfaceC1132230fSc) GoldPendantService.INSTANCE.query(InterfaceC1132230fSc.class);
            if (interfaceC1132230fSc != null) {
                interfaceC1132230fSc.LLLLZLL(normalizedExtendDataLIZIZ, null);
            }
        } else {
            GoldPendantService goldPendantService = GoldPendantService.INSTANCE;
            InterfaceC1131890fS4 interfaceC1131890fS4 = (InterfaceC1131890fS4) goldPendantService.query(InterfaceC1131890fS4.class);
            if ((interfaceC1131890fS4 == null || !interfaceC1131890fS4.LLJJIJIIJIL()) && (interfaceC1132510fT4 = (InterfaceC1132510fT4) goldPendantService.query(InterfaceC1132510fT4.class)) != null) {
                C1141870fiA data2 = getData();
                if (data2 != null) {
                    c1132340fSnLJIJ = data2.LJIJ();
                } else {
                    c1132340fSnLJIJ = null;
                }
                interfaceC1132510fT4.LLJLILLLLZIIL(c1132340fSnLJIJ);
            }
        }
        ILuckybirdService iLuckybirdServiceLIZ = LuckyBirdServiceImpl.LIZ();
        if (iLuckybirdServiceLIZ != null) {
            C1141870fiA data3 = getData();
            if (data3 != null) {
                c1132990fTqLJIIZILJ = data3.LJIIZILJ();
            } else {
                c1132990fTqLJIIZILJ = null;
            }
            iLuckybirdServiceLIZ.LJIIZILJ("red_packet", new C1134720fWd((C1133690fUy) GsonUtil.fromJson(GsonUtil.toJson(c1132990fTqLJIIZILJ), C1133690fUy.class), (List) null, 6), null);
        }
    }

    @Override // com.ss.android.ugc.aweme.BaseBinderDialog, android.app.Dialog
    public void show() throws JSONException {
        Map<String, String> mapLJIIJ;
        Integer numValueOf;
        Integer numValueOf2;
        boolean z;
        INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_popup_BigRedPacketDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        this.redPacketShowTimeMS = System.currentTimeMillis();
        AbstractC1141970fiK<C1141870fiA> viewBinder = getViewBinder();
        if (viewBinder != null) {
            viewBinder.LJ(this);
        }
        int iCurrentTimeMillis = 0;
        if (!Intrinsics.areEqual(this.enterFrom, "lost_user")) {
            C1150310fvm.LIZ().LJII("key_had_try_show_big_red_packet", true);
            Keva keva = BigRedPacketStatusCache.LIZ;
            BigRedPacketStatusCache.LIZLLL = Boolean.TRUE;
            BigRedPacketStatusCache.LIZ.storeBoolean("read_packet_already_show", true);
            BigRedPacketStatusCache.LIZIZ = true;
            if (!this.isReTry && Intrinsics.areEqual(this.enterFrom, "feed")) {
                z = false;
            } else {
                z = true;
            }
            this.isReTry = z;
        }
        if (this.lastStageTimeMS > 0) {
            iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.lastStageTimeMS);
        }
        redPacketShowMob(iCurrentTimeMillis);
        C1141870fiA data = getData();
        Boolean boolValueOf = null;
        if (data != null) {
            mapLJIIJ = data.LJIIJ();
        } else {
            mapLJIIJ = null;
        }
        sendSDKEvent(null, mapLJIIJ);
        String str = this.enterFrom;
        C1141870fiA data2 = getData();
        if (data2 != null) {
            numValueOf = Integer.valueOf(data2.LJJII());
        } else {
            numValueOf = null;
        }
        C1141870fiA data3 = getData();
        if (data3 != null) {
            numValueOf2 = Integer.valueOf(data3.LJIJJLI());
        } else {
            numValueOf2 = null;
        }
        C1141870fiA data4 = getData();
        if (data4 != null) {
            boolValueOf = Boolean.valueOf(data4.LJIILJJIL());
        }
        C1141860fi9.LJII("red_packet_show", str, numValueOf, numValueOf2, boolValueOf, this.isCompensate, iCurrentTimeMillis, 0, 0, 0, "");
        IGrowthShoppingService iGrowthShoppingServiceLJIL = GrowthShoppingDowngradeImpl.LJIL();
        if (iGrowthShoppingServiceLJIL != null) {
            iGrowthShoppingServiceLJIL.LIZIZ();
        }
        getTaskPageVibratorService().tryPlayContinuousWithDuration("big_redpacket_pop", this.redPacketData.LJIL());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show enterFrom:");
        sb.append(this.enterFrom);
        C779860Ubl.LIZJ("BigRedPacketDialog", StringBuilderCache.release(sb));
        notifyBigRedDialogStatus(true);
    }

    public final void onClickRedPacket() throws JSONException {
        Map<String, String> mapLJIIJ;
        Integer numValueOf;
        final String strLJFF;
        String strLIZLLL;
        C1141870fiA data;
        String strLIZLLL2;
        Function1<Boolean, Unit> function1;
        C1142210fii c1142210fiiLJIIIIZZ;
        this.onOkClick.invoke();
        clickRedPacketMob();
        C1141870fiA data2 = getData();
        Boolean boolValueOf = null;
        if (data2 != null) {
            mapLJIIJ = data2.LJIIJ();
        } else {
            mapLJIIJ = null;
        }
        sendSDKEvent("open", mapLJIIJ);
        boolean zIsLogin = AccountProxyService.userService().isLogin();
        RedPacketLandingManager redPacketLandingManager = RedPacketLandingManager.LIZ;
        C1141870fiA data3 = getData();
        if (data3 != null) {
            numValueOf = Integer.valueOf(data3.LJIJJLI());
        } else {
            numValueOf = null;
        }
        String str = this.enterFrom;
        boolean z = this.isCompensate;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dealClickOk style:");
        sb.append(numValueOf);
        C779860Ubl.LIZJ("RedPacketLandingManager", StringBuilderCache.release(sb));
        boolean z2 = true;
        if (RedPacketLandingManager.LJII(numValueOf)) {
            RedPacketLandingManager.LIZLLL = true;
            RedPacketLandingManager.LJ = !zIsLogin;
            if (str == null) {
                str = "";
            }
            C1141860fi9.LJII("new_user_landing_click_open", str, -99, -99, Boolean.FALSE, z, 0, 0, 0, 0, "");
        }
        if (isActivityRunning(this.activity)) {
            dismiss();
        } else {
            ALog.i("BigRedPacket", "can not dismiss, activity is not running");
        }
        C1141870fiA data4 = getData();
        if (data4 != null && (c1142210fiiLJIIIIZZ = data4.LJIIIIZZ()) != null) {
            strLJFF = c1142210fiiLJIIIIZZ.LJFF();
        } else {
            strLJFF = null;
        }
        boolean zIsNonNullOrEmpty = StringUtilsKt.isNonNullOrEmpty(strLJFF);
        String str2 = this.enterFrom;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("exist_url", zIsNonNullOrEmpty ? 1 : 0);
        eventMapBuilder.appendParam("is_login", AccountProxyService.userService().isLogin() ? 1 : 0);
        eventMapBuilder.appendParam("is_assist_register", AccountProxyService.userService().isAccountAssistRegister(AccountProxyService.userService().getCurUserId()) ? 1 : 0);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilder.appendParam("enter_from", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("rd_big_red_packet_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketEventSender", "com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketEventSender", "sendBigRedPacketClick", "(ILjava/lang/String;)V", "0");
        if (!zIsLogin) {
            C1155940g4r.LJIIIZ(false);
            if (RedPacketLandingManager.LJII(Integer.valueOf(this.redPacketData.LJIJJLI()))) {
                this.redPacketData.LJIJJLI();
                RedPacketLandingManager.LJFF(Boolean.valueOf(this.redPacketData.LJJIIJ()), this.enterFrom, this.redPacketData.LIZLLL());
            }
            Activity activity = this.activity;
            String enterFrom = getEnterFrom();
            String enterMethod = getEnterMethod();
            Bundle loginBundle = getLoginBundle();
            final int i = zIsNonNullOrEmpty ? 1 : 0;
            AccountProxyService.showLogin(activity, enterFrom, enterMethod, loginBundle, new AccountProxyService.OnLoginCallback() { // from class: X.0fi8
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    boolean z3;
                    C1141870fiA data5;
                    String strLIZLLL3;
                    Function1<Boolean, Unit> function12;
                    C1142210fii c1142210fiiLJIIIIZZ2;
                    String strLIZ;
                    Integer numLJIIIZ;
                    int iIntValue;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("SmartRouter open schema, schema is ");
                    sb2.append(strLJFF);
                    ALog.i("BigRedPacket", StringBuilderCache.release(sb2));
                    C1141860fi9.LIZIZ(i, 1, this.enterFrom);
                    C1141870fiA data6 = this.getData();
                    if (data6 != null && ((c1142210fiiLJIIIIZZ2 = data6.LJIIIIZZ()) == null || (numLJIIIZ = c1142210fiiLJIIIIZZ2.LJIIIZ()) == null || (iIntValue = numLJIIIZ.intValue()) == 3 || iIntValue == 4)) {
                        EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
                        eventMapBuilder2.appendParam("enter_method", "material_ecom_pop");
                        C1142210fii c1142210fiiLJIIIIZZ3 = data6.LJIIIIZZ();
                        if (c1142210fiiLJIIIIZZ3 == null || (strLIZ = c1142210fiiLJIIIIZZ3.LIZ()) == null) {
                            strLIZ = "";
                        }
                        eventMapBuilder2.appendParam("ad_platform", strLIZ);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_success", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.goldbooster.utils.EcommerceMobHelper", "com.ss.android.ugc.aweme.goldbooster.utils.EcommerceMobHelper", "sendBigRedPacketLoginResult", "(Lcom/ss/android/ugc/aweme/model/RedPacketData;)V", "0");
                    }
                    C1141870fiA data7 = this.getData();
                    if (data7 != null && data7.LJIJJLI() == 9) {
                        Keva keva = RedPacketForLoginManager.LIZ;
                        RedPacketForLoginManager.LJII(this.enterFrom, "new_user_red_envelope_simplified_path");
                        return;
                    }
                    RedPacketLandingManager redPacketLandingManager2 = RedPacketLandingManager.LIZ;
                    Integer numValueOf2 = Integer.valueOf(this.redPacketData.LJIJJLI());
                    BigRedPacketDialog bigRedPacketDialog = this;
                    RedPacketLandingManager.LIZLLL(numValueOf2, true, bigRedPacketDialog.enterFrom, bigRedPacketDialog.isCompensate);
                    if (RedPacketLandingManager.LJII(Integer.valueOf(this.redPacketData.LJIJJLI()))) {
                        return;
                    }
                    BigRedPacketDialog bigRedPacketDialog2 = this;
                    if (bigRedPacketDialog2.isExternalJump && (function12 = bigRedPacketDialog2.resultCallback) != null) {
                        function12.invoke(Boolean.TRUE);
                        return;
                    }
                    if (StringUtilsKt.isNonNullOrEmpty(strLJFF)) {
                        SmartRouter.buildRoute(this.activity, strLJFF).open();
                        C1141860fi9.LIZJ("ecom_url", this.enterFrom);
                        return;
                    }
                    C1141870fiA data8 = this.getData();
                    if (data8 != null && (strLIZLLL3 = data8.LIZLLL()) != null && StringUtilsKt.isNonNullOrEmpty(strLIZLLL3)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    String strLIZLLL4 = null;
                    if (z3 && (data5 = this.getData()) != null && data5.LJJII() == 2) {
                        BigRedPacketDialog bigRedPacketDialog3 = this;
                        Activity activity2 = bigRedPacketDialog3.activity;
                        C1141870fiA data9 = bigRedPacketDialog3.getData();
                        if (data9 != null) {
                            strLIZLLL4 = data9.LIZLLL();
                        }
                        SmartRouter.buildRoute(activity2, strLIZLLL4).open();
                        return;
                    }
                    C1141870fiA data10 = this.getData();
                    if (data10 != null && Intrinsics.areEqual(data10.LJIIIZ(), Boolean.TRUE)) {
                        this.requestDoneRedpack();
                    } else {
                        this.goRedPacketActivity(null, null);
                    }
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle) {
                    ALog.i("BigRedPacketDialog", "login, onResultCancelled");
                    C1141860fi9.LIZIZ(i, 0, this.enterFrom);
                    C1141860fi9.LIZJ("login_cancel", this.enterFrom);
                    C1155940g4r.LJIIIZ(true);
                    RedPacketLandingManager redPacketLandingManager2 = RedPacketLandingManager.LIZ;
                    Integer numValueOf2 = Integer.valueOf(this.redPacketData.LJIJJLI());
                    BigRedPacketDialog bigRedPacketDialog = this;
                    RedPacketLandingManager.LIZLLL(numValueOf2, false, bigRedPacketDialog.enterFrom, bigRedPacketDialog.isCompensate);
                    if (this.canStartAlienationTask()) {
                        RedPacketForLoginManager.LJIIIZ();
                    } else {
                        BigRedPacketDialog bigRedPacketDialog2 = this;
                        if (bigRedPacketDialog2.mViewBinderStyle != 0) {
                            bigRedPacketDialog2.interactPendant();
                        }
                        InterfaceC1131890fS4 interfaceC1131890fS4 = (InterfaceC1131890fS4) GoldPendantService.INSTANCE.query(InterfaceC1131890fS4.class);
                        if (interfaceC1131890fS4 != null) {
                            interfaceC1131890fS4.LLLF();
                        }
                    }
                    Function1<Boolean, Unit> function12 = this.resultCallback;
                    if (function12 != null) {
                        function12.invoke(Boolean.FALSE);
                    }
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }
            });
        } else if (RedPacketLandingManager.LJII(Integer.valueOf(this.redPacketData.LJIJJLI()))) {
            this.redPacketData.LJIJJLI();
            RedPacketLandingManager.LJFF(Boolean.valueOf(this.redPacketData.LJJIIJ()), this.enterFrom, this.redPacketData.LIZLLL());
        } else {
            C1141870fiA data5 = getData();
            if (data5 != null && data5.LJJIIJ()) {
                goRedPacketActivity(null, null);
            } else if (AccountProxyService.userService().isLogin() && StringUtilsKt.isNonNullOrEmpty(strLJFF)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("click has login, open schema, schema is ");
                sb2.append(strLJFF);
                ALog.i("BigRedPacket", StringBuilderCache.release(sb2));
                C1141860fi9.LIZJ("ecom_url", this.enterFrom);
                SmartRouter.buildRoute(this.activity, strLJFF).open();
            } else if (this.isExternalJump && (function1 = this.resultCallback) != null) {
                function1.invoke(Boolean.TRUE);
            } else {
                C1141870fiA data6 = getData();
                if (data6 != null && (strLIZLLL = data6.LIZLLL()) != null && StringUtilsKt.isNonNullOrEmpty(strLIZLLL) && (data = getData()) != null && data.LJJII() == 2) {
                    Activity activity2 = this.activity;
                    C1141870fiA data7 = getData();
                    if (data7 != null) {
                        strLIZLLL2 = data7.LIZLLL();
                    } else {
                        strLIZLLL2 = null;
                    }
                    SmartRouter.buildRoute(activity2, strLIZLLL2).open();
                } else {
                    C1141870fiA data8 = getData();
                    if (data8 != null && Intrinsics.areEqual(data8.LJIIIZ(), Boolean.TRUE)) {
                        requestDoneRedpack();
                    } else {
                        goRedPacketActivity(null, null);
                    }
                }
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onClickRedPacket hadLogin:");
        sb3.append(zIsLogin);
        sb3.append(" redPacketData.style:");
        sb3.append(this.redPacketData.LJIJJLI());
        sb3.append(" data?.isFromJsb:");
        C1141870fiA data9 = getData();
        if (data9 != null) {
            boolValueOf = Boolean.valueOf(data9.LJJIIJ());
        }
        sb3.append(boolValueOf);
        sb3.append(" url:");
        sb3.append(strLJFF);
        sb3.append(" resultCallback:");
        if (this.resultCallback != null) {
            z2 = false;
        }
        sb3.append(z2);
        C779860Ubl.LIZJ("BigRedPacketDialog", StringBuilderCache.release(sb3));
    }

    @Override // com.ss.android.ugc.aweme.BaseBinderDialog
    public void setData(C1141870fiA c1141870fiA) {
        this.data = c1141870fiA;
    }

    public final void setReTry(boolean z) {
        this.isReTry = z;
    }

    @Override // com.ss.android.ugc.aweme.BaseBinderDialog
    public void setViewBinder(AbstractC1141970fiK<C1141870fiA> abstractC1141970fiK) {
        this.viewBinder = abstractC1141970fiK;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_popup_BigRedPacketDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BaseBinderDialog baseBinderDialog) {
        super.show();
        DialogLancet.injectIfEnable(baseBinderDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_popup_BigRedPacketDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BaseBinderDialog baseBinderDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_popup_BigRedPacketDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(baseBinderDialog);
        C1254790ieI.LIZ(baseBinderDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_popup_BigRedPacketDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BaseBinderDialog baseBinderDialog) {
        Intrinsics.checkNotNull(baseBinderDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(baseBinderDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(baseBinderDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_popup_BigRedPacketDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(baseBinderDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_popup_BigRedPacketDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BaseBinderDialog baseBinderDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_popup_BigRedPacketDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseBinderDialog);
        } else {
            ModalEventMonitor.record(3, baseBinderDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_popup_BigRedPacketDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseBinderDialog);
        }
    }

    private final boolean isActivityRunning(Activity activity) {
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            return true;
        }
        return false;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_popup_BigRedPacketDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BaseBinderDialog baseBinderDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_popup_BigRedPacketDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(baseBinderDialog);
        if (baseBinderDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((baseBinderDialog instanceof BottomSheetDialog) || (baseBinderDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (baseBinderDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(baseBinderDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(baseBinderDialog);
    }

    private final void notifyBigRedDialogStatus(boolean z) {
        getIncentiveCoreEventService().notifyEventChange(new C296760BdP(new Pair("feed_page", Boolean.TRUE), new Pair("big_red_packet_popup", Boolean.valueOf(z))));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_popup_BigRedPacketDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BaseBinderDialog baseBinderDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_goldbooster_popup_BigRedPacketDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(baseBinderDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((baseBinderDialog instanceof Dialog) && baseBinderDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(baseBinderDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (baseBinderDialog instanceof Dialog) && baseBinderDialog != null) {
                c2252541CzJ.LJIIIIZZ(baseBinderDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (baseBinderDialog instanceof Dialog) && baseBinderDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(baseBinderDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (baseBinderDialog instanceof Dialog) && baseBinderDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(baseBinderDialog));
        }
    }

    @Override // com.ss.android.ugc.aweme.BaseBinderDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        Observable<Unit> observableThrottleClick;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Observable<Unit> observableThrottleClick2;
        super.onCreate(bundle);
        View view = view(C1142530fjE.LIZ);
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f3z)) != null && (observableThrottleClick2 = ViewKt.throttleClick(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 1024L)) != null) {
            observableThrottleClick2.subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 109), 64), new AConsumerS112S0100000_25((Function1) AFLambdaS377S0000000_19.get$arr$(352), 64));
        }
        View view2 = view(C1142530fjE.LIZJ);
        if (view2 != null && (observableThrottleClick = ViewKt.throttleClick(view2, 1024L)) != null) {
            observableThrottleClick.subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 110), 64), new AConsumerS112S0100000_25((Function1) AFLambdaS377S0000000_19.get$arr$(353), 64));
        }
        AbstractC1141970fiK<C1141870fiA> viewBinder = getViewBinder();
        if (viewBinder != null && viewBinder.LJI()) {
            return;
        }
        showEnterRedPacketAnim();
    }

    private final JSONObject getEventCommonParams(int i) throws JSONException {
        int iLJIJJLI;
        int iLIZ;
        String strLIZIZ;
        String strLJJIFFI;
        String strLJIIL;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("red_packet_position", this.enterFrom);
        jSONObject.put("is_login", AccountProxyService.userService().isLogin() ? 1 : 0);
        jSONObject.put("pop_name", "new_install");
        jSONObject.put("if_retry", this.isReTry ? 1 : 0);
        jSONObject.put("enter_from", this.enterFrom);
        C1141870fiA data = getData();
        if (data != null) {
            iLJIJJLI = data.LJIJJLI();
        } else {
            iLJIJJLI = -1;
        }
        jSONObject.put("red_packet_style", iLJIJJLI);
        jSONObject.put("last_stage_duration", i);
        if (this.dialogManagerStartTimeMS > 0) {
            jSONObject.put("total_duration", (int) (System.currentTimeMillis() - this.dialogManagerStartTimeMS));
        }
        jSONObject.put("is_first_launch", Feed0VVManagerUtils.isFirstInstallAndFirstLaunch().booleanValue() ? 1 : 0);
        C1141870fiA data2 = getData();
        if (data2 != null) {
            iLIZ = data2.LIZ();
        } else {
            iLIZ = 0;
        }
        jSONObject.put("reward_amount", iLIZ);
        C1141870fiA data3 = getData();
        if (data3 != null) {
            strLIZIZ = data3.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        jSONObject.put("reward_type", C1141860fi9.LIZ(strLIZIZ));
        C1141870fiA data4 = getData();
        String str = "";
        if (data4 == null || (strLJJIFFI = data4.LJJIFFI()) == null) {
            strLJJIFFI = "";
        }
        jSONObject.put(MiPushMessage.KEY_TITLE, strLJJIFFI);
        C1141870fiA data5 = getData();
        if (data5 != null && (strLJIIL = data5.LJIIL()) != null) {
            str = strLJIIL;
        }
        jSONObject.put("sub_title", str);
        return jSONObject;
    }

    private final void redPacketShowMob(int i) throws JSONException {
        C1141870fiA data;
        String str;
        C1142210fii c1142210fiiLJIIIIZZ;
        String strLJFF;
        int iIntValue;
        int size;
        Map<String, String> mapEmptyMap;
        String str2;
        String strLIZ;
        C1142210fii c1142210fiiLJIIIIZZ2;
        C1142210fii c1142210fiiLJIIIIZZ3;
        C1142210fii c1142210fiiLJIIIIZZ4;
        Map<String, String> mapLJII;
        C1142210fii c1142210fiiLJIIIIZZ5;
        Integer numLJIIIZ;
        C1141870fiA data2 = getData();
        if (data2 != null && (c1142210fiiLJIIIIZZ = data2.LJIIIIZZ()) != null && (strLJFF = c1142210fiiLJIIIIZZ.LJFF()) != null && StringUtilsKt.isNonNullOrEmpty(strLJFF)) {
            C1141870fiA data3 = getData();
            if (data3 != null && (c1142210fiiLJIIIIZZ5 = data3.LJIIIIZZ()) != null && (numLJIIIZ = c1142210fiiLJIIIIZZ5.LJIIIZ()) != null) {
                iIntValue = numLJIIIZ.intValue();
            } else {
                iIntValue = 3;
            }
            if (data3 != null && (c1142210fiiLJIIIIZZ4 = data3.LJIIIIZZ()) != null && (mapLJII = c1142210fiiLJIIIIZZ4.LJII()) != null) {
                size = mapLJII.size();
            } else {
                size = 0;
            }
            HashMap<? extends String, ? extends String> map = new HashMap<>(size);
            if (data3 == null || (c1142210fiiLJIIIIZZ3 = data3.LJIIIIZZ()) == null || (mapEmptyMap = c1142210fiiLJIIIIZZ3.LJII()) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            map.putAll(mapEmptyMap);
            if (iIntValue == 4) {
                str2 = "coupon_product_list";
            } else {
                str2 = "red";
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("pop_name", "new_ec");
            eventMapBuilderNewBuilder.appendParam("pop_type", str2);
            eventMapBuilderNewBuilder.appendParam(map);
            if (data3 != null && (c1142210fiiLJIIIIZZ2 = data3.LJIIIIZZ()) != null) {
                strLIZ = c1142210fiiLJIIIIZZ2.LIZ();
            } else {
                strLIZ = null;
            }
            eventMapBuilderNewBuilder.appendParam("ad_platform", strLIZ);
            eventMapBuilderNewBuilder.appendParam("delay_time_cold", TimeUnit.MILLISECONDS.toSeconds(jCurrentTimeMillis));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("pop_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.goldbooster.utils.EcommerceMobHelper", "com.ss.android.ugc.aweme.goldbooster.utils.EcommerceMobHelper", "ecommerceDialogShowMob", "(Lcom/ss/android/ugc/aweme/model/RedPacketData;)V", "0");
        }
        C1141870fiA data4 = getData();
        if ((data4 != null && data4.LJJII() == 1) || ((data = getData()) != null && data.LJJII() == 2)) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("pop_show", C1141880fiB.LIZIZ(getData()).builder(), "com.ss.android.ugc.aweme.goldbooster.utils.EcommerceMobHelper", "com.ss.android.ugc.aweme.goldbooster.utils.EcommerceMobHelper", "saleDialogShowEvent", "(Lcom/ss/android/ugc/aweme/model/RedPacketData;)V", "0");
        }
        JSONObject eventCommonParams = getEventCommonParams(i);
        C1141870fiA data5 = getData();
        if (data5 != null && data5.LJIJJLI() == 8) {
            str = "auto";
        } else {
            str = "manual";
        }
        eventCommonParams.put("is_auto_open", str);
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("big_red_packet_show", eventCommonParams, "com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketDialog", "com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketDialog", "redPacketShowMob", "(I)V", "0");
    }

    private final void showRedPacketCloseAnimation(AnimatorListenerAdapter animatorListenerAdapter) throws JSONException {
        View viewLIZIZ;
        View view = view(C1142530fjE.LJFF);
        if (view == null) {
            AbstractC1141970fiK<C1141870fiA> viewBinder = getViewBinder();
            if (viewBinder != null && (viewLIZIZ = viewBinder.LIZIZ()) != null) {
                view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.oft);
            } else {
                view = null;
            }
        }
        IPendantConfig iPendantConfigLIZ = PendantConfigImpl.LIZ();
        if (view != null && iPendantConfigLIZ != null) {
            int[] iArr = new int[2];
            int[] iArr2 = {(int) iPendantConfigLIZ.getCenterX(), (int) iPendantConfigLIZ.getCenterY()};
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            int width = (iArr2[0] - iArr[0]) - (view.getWidth() / 2);
            int height = (iArr2[1] - iArr[1]) - (view.getHeight() / 2);
            float x = view.getX();
            float y = view.getY();
            ValueAnimator valueAnimatorOfFloat = ObjectAnimator.ofFloat(0.0f, width);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS2S0100001_3(view, x, 1));
            ValueAnimator valueAnimatorOfFloat2 = ObjectAnimator.ofFloat(0.0f, height);
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS2S0100001_3(view, y, 2));
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.11f);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.11f);
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f, 0.0f);
            objectAnimatorOfFloat3.setInterpolator(new LinearInterpolator());
            objectAnimatorOfFloat3.setDuration(160L);
            objectAnimatorOfFloat3.setStartDelay(160L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.setDuration(320L);
            animatorSet.setInterpolator(new C1138570fcq(0.42f, 0.0f, 0.58f, 1.0f));
            TimonTransmit.android_animation_Animator_addListener(animatorSet, animatorListenerAdapter);
            animatorSet.start();
            objectAnimatorOfFloat3.start();
            return;
        }
        onCloseClick();
    }

    private final void sendSDKEvent(String str, Map<String, String> map) throws JSONException {
        String str2;
        if (StringExtKt.isNotNullOrEmpty(str)) {
            str2 = "sdk_ug_resource_click";
        } else {
            str2 = "sdk_ug_resource_show";
        }
        String str3 = "feed";
        if (!Intrinsics.areEqual(this.enterFrom, "feed")) {
            str3 = "taskpage";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("page_type", str3);
        jSONObject.put("page_name", str3);
        if (map != null && map.containsKey("material_name")) {
            for (String str4 : map.keySet()) {
                jSONObject.put(str4, map.get(str4));
            }
        } else {
            jSONObject.put("source_type", "pop");
            jSONObject.put("source_name", "new_redpacket");
            jSONObject.put("is_incentive_material", "true");
            jSONObject.put("is_auto", "true");
            jSONObject.put("activity_name_lv1", "activity_resource");
            jSONObject.put("activity_name_lv2", "new_redpacket");
            jSONObject.put("material_type_lv1", "marketing_category");
            jSONObject.put("material_type_lv2", "product_functions");
            jSONObject.put("material_name", "new_redpacket");
            jSONObject.put("material_id", "");
        }
        if (StringExtKt.isNotNullOrEmpty(str)) {
            jSONObject.put("button_type", str);
            jSONObject.put("button_name", str);
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(str2, jSONObject, "com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketDialog", "com.ss.android.ugc.aweme.goldbooster.popup.BigRedPacketDialog", "sendSDKEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    public final void goRedPacketActivity(Activity activity, C824140WEn c824140WEn) {
        Intent intent;
        if (AccountProxyService.userService().isAccountAssistRegister(AccountProxyService.userService().getCurUserId())) {
            GoldBoosterDowngradeImpl.LIZ().jumpToTaskPage("click_big_red_packet", null, null);
            C1141860fi9.LIZJ("account_assist_register", this.enterFrom);
            return;
        }
        int i = this.mViewBinderStyle;
        if (i == 2) {
            intent = new Intent(getContext(), (Class<?>) RedPacketActivityNewStyle.class);
            Intrinsics.checkNotNull(intent.putExtra("theme", 2));
        } else if (i == 1) {
            intent = new Intent(getContext(), (Class<?>) RedPacketActivityNewStyle.class);
            Intrinsics.checkNotNull(intent.putExtra("theme", 1));
        } else if (c824140WEn != null && c824140WEn.LJIILIIL() == 1) {
            intent = new Intent(getContext(), (Class<?>) RedPacketActivityNewStyle.class);
        } else {
            intent = new Intent(getContext(), (Class<?>) RedPacketActivity.class);
        }
        intent.putExtra("is_from_jsb", this.redPacketData.LJJIIJ());
        intent.putExtra("from", this.enterFrom);
        intent.putExtra("url", this.redPacketData.LIZLLL());
        intent.putExtra("red_packet_style", this.redPacketData.LJIJJLI());
        if (c824140WEn != null) {
            try {
                Intrinsics.checkNotNull(intent.putExtra("ket_data_from_done_red_pack", GsonUtil.toJson(c824140WEn)));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.po.BigRedPacketDialog", "goRedPacketActivity", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("goRedPacketActivity, err msg = ");
                sb.append(e.getMessage());
                ALog.e("BigRedPacketDialog", StringBuilderCache.release(sb));
            }
        }
        if (activity != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(getContext(), intent);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BigRedPacketDialog(Activity activity, String enterFrom, C1141870fiA redPacketData, Function0<Unit> onCloseClick, Function0<Unit> onOkClick, Function1<? super Boolean, Unit> function1, boolean z, boolean z2, long j, long j2) {
        C1141870fiA data;
        C1141870fiA data2;
        C1141870fiA data3;
        C1141870fiA data4;
        C1141870fiA data5;
        C1141870fiA data6;
        C1141870fiA data7;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        super(activity, android.R.style.Theme.Translucent.NoTitleBar);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(redPacketData, "redPacketData");
        Intrinsics.checkNotNullParameter(onCloseClick, "onCloseClick");
        Intrinsics.checkNotNullParameter(onOkClick, "onOkClick");
        this.activity = activity;
        this.enterFrom = enterFrom;
        this.redPacketData = redPacketData;
        this.onCloseClick = onCloseClick;
        this.onOkClick = onOkClick;
        this.resultCallback = function1;
        this.isExternalJump = z;
        this.isCompensate = z2;
        this.lastStageTimeMS = j;
        this.dialogManagerStartTimeMS = j2;
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 512);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, 67108864);
        }
        Window window3 = getWindow();
        if (window3 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window3)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 1024);
        }
        setData(redPacketData);
        C1141870fiA data8 = getData();
        int i = 1;
        if (data8 == null || data8.LJIJJLI() != 0 || (data7 = getData()) == null || !data7.LJIILJJIL()) {
            C1141870fiA data9 = getData();
            if ((data9 != null && data9.LJIJJLI() == 3) || (((data = getData()) != null && data.LJIJJLI() == 4) || (((data2 = getData()) != null && data2.LJIJJLI() == 5) || (((data3 = getData()) != null && data3.LJIJJLI() == 6) || (((data4 = getData()) != null && data4.LJIJJLI() == 7) || (((data5 = getData()) != null && data5.LJIJJLI() == 8) || ((data6 = getData()) != null && data6.LJIJJLI() == 9))))))) {
                i = 2;
            } else {
                i = 0;
            }
        }
        this.mViewBinderStyle = i;
        this.incentiveCoreEventService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(128));
        this.taskPageVibratorService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(412));
    }
}
