package com.ss.android.ugc.incentive_social.sendgold.ui;

import X.C1157360g79;
import X.C1311400k7b;
import X.C1AWD;
import X.C2184901AWf;
import X.C2184911AWg;
import X.C2184921AWh;
import X.C2184931AWi;
import X.C2184941AWj;
import X.C2184971AWm;
import X.C788130Up6;
import X.InterfaceC1659480tB1;
import X.InterfaceC2184951AWk;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS133S0100000_46;
import Y.ATListenerS613S0100000_2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.downgradeimpl.GoldInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SendGoldFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final int LOW_CHOOSE = 0;
    public static final int TYPE_BALANCE = 0;
    public RotateAnimation animation;
    public TextView authorName;
    public int choiceAmount1;
    public int choiceAmount2;
    public int choiceAmount3;
    public TextView choiceCount1;
    public TextView choiceCount2;
    public TextView choiceCount3;
    public TextView choiceText1;
    public TextView choiceText2;
    public TextView choiceText3;
    public ImageView closeBtn;
    public int curChooseAmount;
    public int curChooseIndex;
    public FrameLayout customSendGoldBtn;
    public Disposable disposable;
    public ImageView freeTag;
    public TextView goldTotalCount;
    public SmartImageView highIcon;
    public boolean isChooseFree;
    public boolean isSuccess;
    public int lastChooseAmount;
    public ImageView loadingView;
    public SmartImageView lowIcon;
    public int mAccountBalance;
    public SmartAvatarBorderView mAvatar;
    public Aweme mAweme;
    public String mEventType;
    public InterfaceC2184951AWk mGiftPanelCallback;
    public C2184901AWf mGiftPanelData;
    public String mReceiveUid;
    public String mSendButtonContent;
    public Function0<Unit> mSendGoldCallback;
    public String mSendType;
    public SmartImageView middleIcon;
    public View root;
    public ConstraintLayout sendGoldBtn;
    public TextView sendGoldBtnText;
    public ConstraintLayout sendGoldHighChoice;
    public ConstraintLayout sendGoldLowChoice;
    public ConstraintLayout sendGoldMediumChoice;
    public static final C2184911AWg Companion = new C2184911AWg();
    public static final String TAG = "SendGoldFragment";
    public static final int MEDIUM_CHOOSE = 1;
    public static final int HIGH_CHOOSE = 2;
    public static final String LOCATION_CHOICE = "amount_button";
    public static final String LOCATION_SEND_BUTTON = "send_button";
    public static final String LOCATION_CUSTOM_SEND_BUTTON = "custom_button";
    public static final int TYPE_FREE = 1;
    public int mEffectId = -1;
    public boolean mHasDiyChance = true;
    public final Lazy mViewModel$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS344S0000000_46.get$arr$(571));

    @JvmStatic
    public static final SendGoldFragment newInstance(Aweme aweme, C2184901AWf c2184901AWf, String str, String str2, String str3, Function0<Unit> function0, InterfaceC2184951AWk interfaceC2184951AWk) {
        Companion.getClass();
        return C2184911AWg.LIZ(aweme, c2184901AWf, str, str2, str3, function0, interfaceC2184951AWk);
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/incentive_social/sendgold/ui/SendGoldFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SendGoldFragment";
    }

    @Override // androidx.fragment.app.DialogFragment
    public int getTheme() {
        return R.style.__res_0x7f120835;
    }

    private final C1311400k7b getMViewModel() {
        return (C1311400k7b) this.mViewModel$delegate.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final String getCurrentUserId() {
        IAccountUserService iAccountUserServiceUserService = AccountService.LIZLLL().userService();
        if (iAccountUserServiceUserService.isLogin() && !TextUtils.isEmpty(iAccountUserServiceUserService.getCurUserId())) {
            String curUserId = iAccountUserServiceUserService.getCurUserId();
            Intrinsics.checkNotNull(curUserId);
            return curUserId;
        }
        return "";
    }

    public final boolean isFromTaskPage() {
        boolean z;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return false;
        }
        C788130Up6.LIZ.getClass();
        InterfaceC1659480tB1 interfaceC1659480tB1 = (InterfaceC1659480tB1) C788130Up6.LJFF(InterfaceC1659480tB1.class, activity);
        if (interfaceC1659480tB1 != null && interfaceC1659480tB1.LLIIL(activity)) {
            z = true;
        } else {
            z = false;
        }
        if (!GoldInteractionDowngradeImpl.LIZ().getFamiliarFromTaskPage() || !z) {
            return false;
        }
        return true;
    }

    public final void showLoadingButton() {
        ConstraintLayout constraintLayout = this.sendGoldBtn;
        if (constraintLayout != null) {
            constraintLayout.setClickable(false);
        }
        FrameLayout frameLayout = this.customSendGoldBtn;
        if (frameLayout != null) {
            frameLayout.setClickable(false);
        }
        TextView textView = this.sendGoldBtnText;
        if (textView != null) {
            textView.setText("赠送中");
        }
        ImageView imageView = this.loadingView;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = this.loadingView;
        if (imageView2 != null) {
            imageView2.startAnimation(this.animation);
        }
    }

    public final void showNormalButton() {
        ConstraintLayout constraintLayout = this.sendGoldBtn;
        if (constraintLayout != null) {
            constraintLayout.setClickable(true);
        }
        FrameLayout frameLayout = this.customSendGoldBtn;
        if (frameLayout != null) {
            frameLayout.setClickable(true);
        }
        if (this.isChooseFree) {
            TextView textView = this.sendGoldBtnText;
            if (textView != null) {
                textView.setText(R.string.__res_0x7f11367e);
            }
        } else {
            TextView textView2 = this.sendGoldBtnText;
            if (textView2 != null) {
                textView2.setText(R.string.__res_0x7f113651);
            }
        }
        ImageView imageView = this.loadingView;
        if (imageView != null) {
            imageView.clearAnimation();
        }
        ImageView imageView2 = this.loadingView;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
    }

    public final void checkSendButton() {
        int i = this.curChooseAmount;
        if (i == 0) {
            ConstraintLayout constraintLayout = this.sendGoldBtn;
            if (constraintLayout != null) {
                constraintLayout.setEnabled(false);
            }
            TextView textView = this.sendGoldBtnText;
            if (textView != null) {
                textView.setText("不可赠送");
                return;
            }
            return;
        }
        if (this.isChooseFree) {
            TextView textView2 = this.sendGoldBtnText;
            if (textView2 != null) {
                textView2.setText(R.string.__res_0x7f11367e);
            }
            ConstraintLayout constraintLayout2 = this.sendGoldBtn;
            if (constraintLayout2 != null) {
                constraintLayout2.setEnabled(true);
            }
            this.mSendButtonContent = "send_free";
            return;
        }
        if (!this.mHasDiyChance) {
            ConstraintLayout constraintLayout3 = this.sendGoldBtn;
            if (constraintLayout3 != null) {
                constraintLayout3.setEnabled(false);
            }
            TextView textView3 = this.sendGoldBtnText;
            if (textView3 != null) {
                textView3.setText("今天送很多啦，明天试试");
            }
            this.mSendButtonContent = "insufficient_balance";
            return;
        }
        if (i > this.mAccountBalance) {
            ConstraintLayout constraintLayout4 = this.sendGoldBtn;
            if (constraintLayout4 != null) {
                constraintLayout4.setEnabled(false);
            }
            TextView textView4 = this.sendGoldBtnText;
            if (textView4 != null) {
                textView4.setText("金币余额不足");
            }
            this.mSendButtonContent = "insufficient_balance";
            return;
        }
        ConstraintLayout constraintLayout5 = this.sendGoldBtn;
        if (constraintLayout5 != null) {
            constraintLayout5.setEnabled(true);
        }
        TextView textView5 = this.sendGoldBtnText;
        if (textView5 != null) {
            textView5.setText(R.string.__res_0x7f113651);
        }
        this.mSendButtonContent = "send_now";
    }

    private final void initView() {
        Observable<Unit> observableThrottleClick;
        Observable<Unit> observableThrottleClick2;
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setDimAmount(0.0f);
        }
        View view = this.root;
        if (view != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ATListenerS613S0100000_2(this, 14));
        }
        loadIcon();
        ImageView imageView = this.closeBtn;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 4454));
        }
        ConstraintLayout constraintLayout = this.sendGoldLowChoice;
        if (constraintLayout != null) {
            constraintLayout.setBackgroundResource(R.drawable.__res_0x7f0822c7);
        }
        ConstraintLayout constraintLayout2 = this.sendGoldMediumChoice;
        if (constraintLayout2 != null) {
            constraintLayout2.setBackgroundResource(R.drawable.__res_0x7f0822fc);
        }
        ConstraintLayout constraintLayout3 = this.sendGoldHighChoice;
        if (constraintLayout3 != null) {
            constraintLayout3.setBackgroundResource(R.drawable.__res_0x7f0822fc);
        }
        ConstraintLayout constraintLayout4 = this.sendGoldLowChoice;
        if (constraintLayout4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout4, new ACListenerS40S0100000_2(this, 4455));
        }
        ConstraintLayout constraintLayout5 = this.sendGoldMediumChoice;
        if (constraintLayout5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout5, new ACListenerS40S0100000_2(this, 4456));
        }
        ConstraintLayout constraintLayout6 = this.sendGoldHighChoice;
        if (constraintLayout6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout6, new ACListenerS40S0100000_2(this, 4457));
        }
        ConstraintLayout constraintLayout7 = this.sendGoldBtn;
        if (constraintLayout7 != null && (observableThrottleClick2 = ViewKt.throttleClick(constraintLayout7, 1024L)) != null) {
            observableThrottleClick2.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 816), 133));
        }
        FrameLayout frameLayout = this.customSendGoldBtn;
        if (frameLayout != null && (observableThrottleClick = ViewKt.throttleClick(frameLayout, 1024L)) != null) {
            observableThrottleClick.subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS930S0100000_46(this, 817), 133));
        }
    }

    private final void loadIcon() {
        String str;
        Object settingsByKey;
        String str2;
        Object settingsByKey2;
        String str3;
        Object settingsByKey3;
        SmartImageView smartImageView = this.lowIcon;
        if (smartImageView != null) {
            ILuckyDogCommonSettingsService settingsService = C1157360g79.LIZ().getSettingsService();
            if (settingsService != null && (settingsByKey3 = settingsService.getSettingsByKey(ILuckyDogCommonSettingsService.Channel.STATIC, "data.common_info.extra.send_gold_conf.android.panel_config.low_coin")) != null && (settingsByKey3 instanceof String)) {
                str3 = (String) settingsByKey3;
            } else {
                str3 = "https://lf3-static.bytednsdoc.com/obj/eden-cn/laps_ltldh/ljhwZthlaukjlkulzlp/video_interaction/android/panel_effect_low_coin.png";
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str3);
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
        }
        SmartImageView smartImageView2 = this.middleIcon;
        if (smartImageView2 != null) {
            ILuckyDogCommonSettingsService settingsService2 = C1157360g79.LIZ().getSettingsService();
            if (settingsService2 != null && (settingsByKey2 = settingsService2.getSettingsByKey(ILuckyDogCommonSettingsService.Channel.STATIC, "data.common_info.extra.send_gold_conf.android.panel_config.middle_coin")) != null && (settingsByKey2 instanceof String)) {
                str2 = (String) settingsByKey2;
            } else {
                str2 = "https://lf3-static.bytednsdoc.com/obj/eden-cn/laps_ltldh/ljhwZthlaukjlkulzlp/video_interaction/android/panel_effect_middle_coin.png";
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(str2);
            lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad2.into(smartImageView2);
            lightenImageRequestBuilderLoad2.display();
        }
        SmartImageView smartImageView3 = this.highIcon;
        if (smartImageView3 != null) {
            ILuckyDogCommonSettingsService settingsService3 = C1157360g79.LIZ().getSettingsService();
            if (settingsService3 != null && (settingsByKey = settingsService3.getSettingsByKey(ILuckyDogCommonSettingsService.Channel.STATIC, "data.common_info.extra.send_gold_conf.android.panel_config.high_coin")) != null && (settingsByKey instanceof String)) {
                str = (String) settingsByKey;
            } else {
                str = "https://lf3-static.bytednsdoc.com/obj/eden-cn/laps_ltldh/ljhwZthlaukjlkulzlp/video_interaction/android/panel_effect_high_coin.png";
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(str);
            lightenImageRequestBuilderLoad3.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad3.into(smartImageView3);
            lightenImageRequestBuilderLoad3.display();
        }
    }

    private final void bindData() {
        int iLIZIZ;
        FrameLayout frameLayout;
        ArrayList<C2184921AWh> arrayListLIZLLL;
        C2184941AWj c2184941AWjLIZ;
        String strLIZ;
        String nickname;
        User author;
        User author2;
        SmartAvatarBorderView smartAvatarBorderView = this.mAvatar;
        UrlModel avatarThumb = null;
        if (smartAvatarBorderView != null) {
            Aweme aweme = this.mAweme;
            if (aweme != null && (author2 = aweme.getAuthor()) != null) {
                avatarThumb = author2.getAvatarThumb();
            }
            smartAvatarBorderView.LJI(avatarThumb, smartAvatarBorderView.getMeasuredWidth(), smartAvatarBorderView.getMeasuredHeight(), TAG, true);
        }
        TextView textView = this.authorName;
        String str = "";
        if (textView != null) {
            Aweme aweme2 = this.mAweme;
            if (aweme2 == null || (author = aweme2.getAuthor()) == null || (nickname = author.getNickname()) == null) {
                nickname = "";
            }
            textView.setText(nickname);
        }
        C2184901AWf c2184901AWf = this.mGiftPanelData;
        if (c2184901AWf != null) {
            TextView textView2 = this.goldTotalCount;
            if (textView2 != null) {
                C2184931AWi c2184931AWiLIZJ = c2184901AWf.LIZJ();
                if (c2184931AWiLIZJ == null || (strLIZ = c2184931AWiLIZJ.LIZ()) == null) {
                    strLIZ = "";
                }
                textView2.setText(strLIZ);
            }
            C2184931AWi c2184931AWiLIZJ2 = c2184901AWf.LIZJ();
            if (c2184931AWiLIZJ2 != null) {
                iLIZIZ = c2184931AWiLIZJ2.LIZIZ();
            } else {
                iLIZIZ = 0;
            }
            this.mAccountBalance = iLIZIZ;
            boolean zLIZIZ = c2184901AWf.LIZIZ();
            this.mHasDiyChance = zLIZIZ;
            if ((!zLIZIZ || (c2184941AWjLIZ = c2184901AWf.LIZ()) == null || !c2184941AWjLIZ.LIZ()) && (frameLayout = this.customSendGoldBtn) != null) {
                frameLayout.setVisibility(8);
            }
            C2184901AWf c2184901AWf2 = this.mGiftPanelData;
            if (c2184901AWf2 != null && (arrayListLIZLLL = c2184901AWf2.LIZLLL()) != null && arrayListLIZLLL.size() >= 3) {
                if (arrayListLIZLLL.get(0).LIZJ() == 0) {
                    ImageView imageView = this.freeTag;
                    if (imageView != null) {
                        imageView.setVisibility(0);
                    }
                    this.isChooseFree = true;
                } else {
                    ImageView imageView2 = this.freeTag;
                    if (imageView2 != null) {
                        imageView2.setVisibility(8);
                    }
                    this.isChooseFree = false;
                }
                TextView textView3 = this.choiceText1;
                if (textView3 != null) {
                    String strLIZLLL = arrayListLIZLLL.get(0).LIZLLL();
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    textView3.setText(strLIZLLL);
                }
                TextView textView4 = this.choiceText2;
                if (textView4 != null) {
                    String strLIZLLL2 = arrayListLIZLLL.get(1).LIZLLL();
                    if (strLIZLLL2 == null) {
                        strLIZLLL2 = "";
                    }
                    textView4.setText(strLIZLLL2);
                }
                TextView textView5 = this.choiceText3;
                if (textView5 != null) {
                    String strLIZLLL3 = arrayListLIZLLL.get(2).LIZLLL();
                    if (strLIZLLL3 == null) {
                        strLIZLLL3 = "";
                    }
                    textView5.setText(strLIZLLL3);
                }
                TextView textView6 = this.choiceCount1;
                if (textView6 != null) {
                    String strLIZIZ = arrayListLIZLLL.get(0).LIZIZ();
                    if (strLIZIZ == null) {
                        strLIZIZ = "";
                    }
                    textView6.setText(strLIZIZ);
                }
                TextView textView7 = this.choiceCount2;
                if (textView7 != null) {
                    String strLIZIZ2 = arrayListLIZLLL.get(1).LIZIZ();
                    if (strLIZIZ2 == null) {
                        strLIZIZ2 = "";
                    }
                    textView7.setText(strLIZIZ2);
                }
                TextView textView8 = this.choiceCount3;
                if (textView8 != null) {
                    String strLIZIZ3 = arrayListLIZLLL.get(2).LIZIZ();
                    if (strLIZIZ3 != null) {
                        str = strLIZIZ3;
                    }
                    textView8.setText(str);
                }
                this.choiceAmount1 = arrayListLIZLLL.get(0).LIZ();
                this.choiceAmount2 = arrayListLIZLLL.get(1).LIZ();
                this.choiceAmount3 = arrayListLIZLLL.get(2).LIZ();
                int iLIZ = arrayListLIZLLL.get(0).LIZ();
                this.curChooseAmount = iLIZ;
                this.lastChooseAmount = iLIZ;
            } else {
                ALog.e(TAG, "rewardList is null or size < 3");
            }
            checkSendButton();
        }
    }

    public final int parseEffectId(String str) {
        if (str == null) {
            return -1;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1074341483) {
            if (iHashCode != 107348) {
                if (iHashCode != 3202466 || !str.equals("high")) {
                    return -1;
                }
                return 2;
            }
            if (!str.equals("low")) {
                return -1;
            }
            return 0;
        }
        if (!str.equals("middle")) {
            return -1;
        }
        return 1;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        String aid;
        String authorUid;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (this.isSuccess && this.mReceiveUid == null) {
            C1311400k7b mViewModel = getMViewModel();
            if (mViewModel != null) {
                Aweme aweme = this.mAweme;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                boolean z = this.isSuccess;
                boolean z2 = this.isChooseFree;
                int i = this.mEffectId;
                int i2 = this.curChooseAmount;
                Aweme aweme2 = this.mAweme;
                if (aweme2 == null || (authorUid = aweme2.getAuthorUid()) == null) {
                    authorUid = "";
                }
                mViewModel.a.postValue(new C2184971AWm(aid, i, z, z2, authorUid, i2));
            }
            this.isSuccess = false;
            this.mEffectId = -1;
        }
    }

    public final void onChooseSendGold(int i) {
        ConstraintLayout constraintLayout;
        String authorUid;
        int i2;
        ArrayList<C2184921AWh> arrayListLIZLLL;
        C2184921AWh c2184921AWh;
        int i3 = this.curChooseIndex;
        if (i == i3) {
            return;
        }
        int i4 = LOW_CHOOSE;
        if (i3 == i4) {
            ConstraintLayout constraintLayout2 = this.sendGoldLowChoice;
            if (constraintLayout2 != null) {
                constraintLayout2.setBackgroundResource(R.drawable.__res_0x7f0822fc);
            }
        } else if (i3 == MEDIUM_CHOOSE) {
            ConstraintLayout constraintLayout3 = this.sendGoldMediumChoice;
            if (constraintLayout3 != null) {
                constraintLayout3.setBackgroundResource(R.drawable.__res_0x7f0822fc);
            }
        } else if (i3 == HIGH_CHOOSE && (constraintLayout = this.sendGoldHighChoice) != null) {
            constraintLayout.setBackgroundResource(R.drawable.__res_0x7f0822fc);
        }
        this.curChooseIndex = i;
        boolean z = false;
        if (i == i4) {
            C2184901AWf c2184901AWf = this.mGiftPanelData;
            if (c2184901AWf != null && (arrayListLIZLLL = c2184901AWf.LIZLLL()) != null && (c2184921AWh = arrayListLIZLLL.get(0)) != null && c2184921AWh.LIZJ() == 0) {
                z = true;
            }
            this.isChooseFree = z;
            this.lastChooseAmount = this.curChooseAmount;
            this.curChooseAmount = this.choiceAmount1;
            ConstraintLayout constraintLayout4 = this.sendGoldLowChoice;
            if (constraintLayout4 != null) {
                constraintLayout4.setBackgroundResource(R.drawable.__res_0x7f0822c7);
            }
        } else if (i == MEDIUM_CHOOSE) {
            this.isChooseFree = false;
            this.lastChooseAmount = this.curChooseAmount;
            this.curChooseAmount = this.choiceAmount2;
            ConstraintLayout constraintLayout5 = this.sendGoldMediumChoice;
            if (constraintLayout5 != null) {
                constraintLayout5.setBackgroundResource(R.drawable.__res_0x7f0822c7);
            }
        } else if (i == HIGH_CHOOSE) {
            this.isChooseFree = false;
            this.lastChooseAmount = this.curChooseAmount;
            this.curChooseAmount = this.choiceAmount3;
            ConstraintLayout constraintLayout6 = this.sendGoldHighChoice;
            if (constraintLayout6 != null) {
                constraintLayout6.setBackgroundResource(R.drawable.__res_0x7f0822c7);
            }
        }
        checkSendButton();
        String str = this.mEventType;
        Aweme aweme = this.mAweme;
        String aid = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        Aweme aweme2 = this.mAweme;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        int i5 = this.curChooseAmount;
        int i6 = this.lastChooseAmount;
        if (this.isChooseFree) {
            i2 = TYPE_FREE;
        } else {
            i2 = TYPE_BALANCE;
        }
        C1AWD.LIZLLL(str, i5, authorUid, aid, LOCATION_CHOICE, i6, i2, this.mSendButtonContent, this.mSendType);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String authorUid;
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.mAvatar = (SmartAvatarBorderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xsj);
        this.closeBtn = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xs3);
        this.sendGoldLowChoice = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xso);
        this.sendGoldMediumChoice = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xsp);
        this.sendGoldHighChoice = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xsq);
        this.sendGoldBtn = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xsl);
        this.sendGoldBtnText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xsn);
        this.customSendGoldBtn = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fjy);
        this.freeTag = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xs4);
        this.authorName = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xsk);
        this.goldTotalCount = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j6i);
        this.choiceText1 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xs0);
        this.choiceCount1 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xsr);
        this.choiceText2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xs1);
        this.choiceCount2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xss);
        this.choiceText3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xs2);
        this.choiceCount3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xst);
        this.loadingView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xsm);
        this.lowIcon = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xsu);
        this.middleIcon = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xsv);
        this.highIcon = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xsw);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        this.animation = rotateAnimation;
        rotateAnimation.setDuration(800L);
        rotateAnimation.setFillAfter(true);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        rotateAnimation.setRepeatMode(1);
        rotateAnimation.setRepeatCount(-1);
        initView();
        bindData();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        String str = this.mEventType;
        Aweme aweme = this.mAweme;
        String aid = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        Aweme aweme2 = this.mAweme;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        int i2 = this.curChooseAmount;
        if (this.isChooseFree) {
            i = TYPE_FREE;
        } else {
            i = TYPE_BALANCE;
        }
        String str2 = this.mSendButtonContent;
        String str3 = this.mSendType;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        if (authorUid == null) {
            authorUid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        if (aid == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("item_id", aid);
        eventMapBuilderNewBuilder.appendParam("amount", i2);
        eventMapBuilderNewBuilder.appendParam("is_free", i);
        if (str2 == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("send_button_content", str2);
        if (str3 == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("send_type", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("send_gold_coins_board_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "com.ss.android.ugc.incentive_social.sendgold.SendGoldEvent", "sendGoldCoinsBoardShowEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d148c, viewGroup, false);
        this.root = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
