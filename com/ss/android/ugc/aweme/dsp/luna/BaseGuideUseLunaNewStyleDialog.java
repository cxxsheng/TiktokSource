package com.ss.android.ugc.aweme.dsp.luna;

import X.C12OC;
import X.C12X8;
import X.C12XE;
import X.C12Y1;
import X.C1362110lRO;
import X.C1362130lRQ;
import X.C1900440zRf;
import X.C19518511Hw;
import X.C19814912Xw;
import X.C2193291Alw;
import X.C2196101AqT;
import X.C2196311Aqo;
import X.C2196321Aqp;
import X.C2196331Aqq;
import X.C2196351Aqs;
import X.C2196411Aqy;
import X.C2196661ArN;
import X.C2197541Asn;
import X.C2197561Asp;
import X.C2197721At5;
import X.C2197831AtG;
import X.C2199171AvQ;
import X.C564520LyJ;
import X.InterfaceC19814112Xo;
import Y.ACListenerS41S0200000_29;
import Y.AConsumerS133S0100000_46;
import Y.ADListenerS725S0100000_46;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.abtest.bean.DiversionSongEmphasizePopup;
import com.ss.android.ugc.aweme.dsp.DspApiHelper;
import com.ss.android.ugc.aweme.dsp.IDspApiHelper;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.abtest.MusicABTest;
import com.ss.android.ugc.aweme.dsp.common.utils.DialogTouchArea;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.entrance.DspHelper;
import com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.external.DiversionEntranceParam;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.external.MobParam;
import com.ss.android.ugc.aweme.external.RequestParam;
import com.ss.android.ugc.aweme.external.RequestType;
import com.ss.android.ugc.aweme.miniluna.idl.media.MediaResourceType;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS126S1200000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes42.dex */
public abstract class BaseGuideUseLunaNewStyleDialog<T> extends BottomSheetDialog implements LifecycleOwner {
    public static final C2197831AtG Companion = new Object() { // from class: X.1AtG
    };
    public String autoInstallClickType;
    public final Lazy backgroundListener$delegate;
    public final DebounceOnClickListener clickListener;
    public String clickType;
    public final C2197541Asn config;
    public final List<String> confirmTypes;
    public C2196101AqT curDiversionSongData;
    public C2196101AqT defaultDiversionSongData;
    public long dialogCreatTime;
    public Lifecycle dialogLifecycle;
    public DirectlyGuideState directlyGuideState;
    public final DialogInterface.OnDismissListener dismissListener;
    public Integer diversionSongStrategy;
    public final ILunaDownloadButton.GuideSceneStyle downLoadBtnType;
    public Disposable getInfoTask;
    public final InterfaceC19814112Xo guideExecutor;
    public boolean isOutPage;
    public View ivClose;
    public ImageView ivDirectlyGuide;
    public SmartImageView ivTrackCover;
    public LifecycleRegistry lifecycleRegistry;
    public LinearLayout llDirectlyGuideRadioButton;
    public LunaComplianceView mComplianceView;
    public LunaDownloadButton mDownloadButton;
    public ProgressLayout mProgressLayout;
    public TextView musicNameView;
    public TextView tvDirectlyGuide;
    public TextView tvRelativeMusicTag;

    private final String getRecSongTypeString(int i) {
        if (i == 0) {
            return ProfileManager.VERSION;
        }
        if (i != 1) {
            return null;
        }
        return "2";
    }

    public abstract int getLayoutId();

    public abstract void onGuideUseDialogInfoLoadFail();

    public abstract void onGuideUseDialogInfoLoadSuccess(T t2);

    public Integer showSongSize(Integer num) {
        return null;
    }

    public final String getAutoInstallClickType() {
        return this.autoInstallClickType;
    }

    public DebounceOnClickListener getClickListener() {
        return this.clickListener;
    }

    public final String getClickType() {
        return this.clickType;
    }

    public final C2197541Asn getConfig() {
        return this.config;
    }

    public final List<String> getConfirmTypes() {
        return this.confirmTypes;
    }

    public final C2196101AqT getCurDiversionSongData() {
        return this.curDiversionSongData;
    }

    public final C2196101AqT getDefaultDiversionSongData() {
        return this.defaultDiversionSongData;
    }

    public final long getDialogCreatTime() {
        return this.dialogCreatTime;
    }

    public final Lifecycle getDialogLifecycle() {
        return this.dialogLifecycle;
    }

    public final DirectlyGuideState getDirectlyGuideState() {
        return this.directlyGuideState;
    }

    public final DialogInterface.OnDismissListener getDismissListener() {
        return this.dismissListener;
    }

    public final Integer getDiversionSongStrategy() {
        return this.diversionSongStrategy;
    }

    public ILunaDownloadButton.GuideSceneStyle getDownLoadBtnType() {
        return this.downLoadBtnType;
    }

    public final Disposable getGetInfoTask() {
        return this.getInfoTask;
    }

    public final InterfaceC19814112Xo getGuideExecutor() {
        return this.guideExecutor;
    }

    public final View getIvClose() {
        return this.ivClose;
    }

    public final ImageView getIvDirectlyGuide() {
        return this.ivDirectlyGuide;
    }

    public final SmartImageView getIvTrackCover() {
        return this.ivTrackCover;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return this.dialogLifecycle;
    }

    public final LifecycleRegistry getLifecycleRegistry() {
        return this.lifecycleRegistry;
    }

    public final LinearLayout getLlDirectlyGuideRadioButton() {
        return this.llDirectlyGuideRadioButton;
    }

    public final LunaComplianceView getMComplianceView() {
        return this.mComplianceView;
    }

    public final LunaDownloadButton getMDownloadButton() {
        return this.mDownloadButton;
    }

    public final ProgressLayout getMProgressLayout() {
        return this.mProgressLayout;
    }

    public final TextView getMusicNameView() {
        return this.musicNameView;
    }

    public final TextView getTvDirectlyGuide() {
        return this.tvDirectlyGuide;
    }

    public final TextView getTvRelativeMusicTag() {
        return this.tvRelativeMusicTag;
    }

    public final String getFromAction() {
        return MusicLoggerUtil.LJIIIZ(this.clickType);
    }

    public final C2197721At5 getBackgroundListener() {
        return (C2197721At5) this.backgroundListener$delegate.getValue();
    }

    public final C2196101AqT getDiversionSongData() {
        if (Intrinsics.areEqual(this.curDiversionSongData, this.defaultDiversionSongData)) {
            return null;
        }
        return this.curDiversionSongData;
    }

    public void onDismiss() {
        Disposable disposable = this.getInfoTask;
        if (disposable != null) {
            disposable.dispose();
            this.getInfoTask = null;
        }
    }

    public final void updateDialogLaunchLogInfo() {
        GuideUseLunaUtils.LIZIZ.LIZ = getFromAction();
    }

    public final Pair<String, String> getPopSongInfo() {
        Pair<String, String> pair;
        C2196101AqT diversionSongData = getDiversionSongData();
        if (diversionSongData == null || (pair = TuplesKt.to(getRecSongTypeString(), diversionSongData.LIZ)) == null) {
            return TuplesKt.to(null, null);
        }
        return pair;
    }

    private final void enterMiniLuna() {
        C2196661ArN c2196661ArN = this.config.LJIL;
        if (c2196661ArN != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            startNativeMiniLunaActivity(context, this.config.LJIILJJIL, c2196661ArN.LIZ, c2196661ArN.LIZIZ);
        }
        updateLogDownloadParams("listen_in_aweme");
        C2197541Asn c2197541Asn = this.config;
        MusicLoggerUtil.LJJLIIIJLLLLLLLZ(c2197541Asn.LJIIIZ, this.clickType, 0, null, null, c2197541Asn.LJIJJ);
    }

    private final void setDialogStyle() {
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        boolean z;
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.transparent));
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
            bottomSheetBehaviorFrom.setState(3);
            C2196351Aqs c2196351Aqs = this.config.LIZ;
            if (c2196351Aqs != null) {
                z = c2196351Aqs.LIZJ;
            } else {
                z = false;
            }
            bottomSheetBehaviorFrom.setHideable(z);
        }
    }

    public final String getRecSongTypeString() {
        Integer num = this.diversionSongStrategy;
        if (num != null) {
            int iIntValue = num.intValue();
            if ((iIntValue & 1) == 1) {
                return ProfileManager.VERSION;
            }
            if ((iIntValue & 16) == 16) {
                return "2";
            }
        }
        return getRecSongTypeString(this.config.LJIJJLI.LIZIZ);
    }

    public final void onMiniLunaEntranceClick() {
        C2196331Aqq c2196331Aqq = this.config.LJIILJJIL;
        if (c2196331Aqq != null && c2196331Aqq.LIZ()) {
            try {
                enterMiniLuna();
                dismiss();
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.lun.bas82", "omilunentcl", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    private final void initRadioButton() {
        C2196331Aqq c2196331Aqq = this.config.LJIILJJIL;
        if (c2196331Aqq != null && (!GuideUseLunaUtils.LJIL(false) || c2196331Aqq.LIZ())) {
            this.directlyGuideState = DirectlyGuideState.UNUSED;
            LinearLayout linearLayout = this.llDirectlyGuideRadioButton;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            LinearLayout linearLayout2 = this.llDirectlyGuideRadioButton;
            if (linearLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, null);
                return;
            }
            return;
        }
        LinearLayout linearLayout3 = this.llDirectlyGuideRadioButton;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(0);
        }
        Lazy lazy = MusicKVUtils.LIZ;
        DirectlyGuideState directlyGuideState = DirectlyGuideState.DEFAULT;
        DirectlyGuideState directlyGuideState2 = DirectlyGuideState.values()[((Number) MusicKVUtils.LIZLLL("guide_use_luna_dialog_v2_directly_guide", Integer.valueOf(directlyGuideState.ordinal()))).intValue()];
        this.directlyGuideState = directlyGuideState2;
        if (directlyGuideState2 == directlyGuideState || directlyGuideState2 == DirectlyGuideState.UNUSED) {
            this.directlyGuideState = DirectlyGuideState.DISABLE_AND_UNCHECKED;
        }
        ALambdaS860S0100000_29 aLambdaS860S0100000_29 = new ALambdaS860S0100000_29((BaseGuideUseLunaNewStyleDialog) this, 248);
        aLambdaS860S0100000_29.invoke();
        LinearLayout linearLayout4 = this.llDirectlyGuideRadioButton;
        if (linearLayout4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout4, new ACListenerS41S0200000_29(this, aLambdaS860S0100000_29, 8));
        }
    }

    public final void getGuideUseLunaData() {
        String str;
        C2197541Asn c2197541Asn = this.config;
        C2196331Aqq c2196331Aqq = c2197541Asn.LJIILJJIL;
        if (c2196331Aqq != null && c2197541Asn.LJIIL != 0 && (str = c2196331Aqq.LIZJ) != null) {
            IDspApiHelper iDspApiHelperCreateIDspApiHelperbyMonsterPlugin = DspApiHelper.createIDspApiHelperbyMonsterPlugin(false);
            String str2 = c2196331Aqq.LIZLLL;
            String str3 = c2196331Aqq.LJ;
            C2197541Asn c2197541Asn2 = this.config;
            this.getInfoTask = iDspApiHelperCreateIDspApiHelperbyMonsterPlugin.LJIIIZ(str, str2, str3, c2197541Asn2.LJIIL, c2197541Asn2.LJIILIIL, new ALambdaS518S0200000_46((BaseGuideUseLunaNewStyleDialog) this, c2196331Aqq, (C2196331Aqq) 49)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS126S1200000_46((BaseGuideUseLunaNewStyleDialog) this, c2196331Aqq, (C2196331Aqq) str, (String) 0), 42), new AConsumerS133S0100000_46((Function1) new ALambdaS126S1200000_46((BaseGuideUseLunaNewStyleDialog) this, c2196331Aqq, (C2196331Aqq) str, (String) 1), 42));
        }
    }

    public void initView() {
        boolean z;
        View viewFindViewById = findViewById(R.id.iv_close);
        this.ivClose = viewFindViewById;
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, getClickListener());
        }
        this.ivTrackCover = (SmartImageView) findViewById(R.id.nrr);
        this.musicNameView = (TextView) findViewById(R.id.xok);
        this.llDirectlyGuideRadioButton = (LinearLayout) findViewById(R.id.pgw);
        this.tvDirectlyGuide = (TextView) findViewById(R.id._15o_res_0x7f0ab6bb);
        this.ivDirectlyGuide = (ImageView) findViewById(R.id.mqi);
        TextView textView = (TextView) findViewById(R.id._25j_res_0x7f0abd04);
        this.tvRelativeMusicTag = textView;
        if (textView != null) {
            if (((Number) DiversionSongEmphasizePopup.LIZ.getValue()).longValue() != 0) {
                z = true;
            } else {
                z = false;
            }
            C1900440zRf.LJIIIIZZ(textView, z);
        }
    }

    private final void setupDownloadViews() {
        C2196411Aqy c2196411Aqy;
        C12X8 c12x8LIZLLL;
        C2196331Aqq c2196331Aqq;
        C2196411Aqy c2196411Aqy2;
        LunaComplianceView lunaComplianceView;
        C2196411Aqy c2196411Aqy3;
        C12X8 c12x8LIZLLL2;
        C2196411Aqy c2196411Aqy4;
        LunaDownloadButton lunaDownloadButton;
        C2196331Aqq c2196331Aqq2;
        boolean z = false;
        LunaDownloadUtils.LJII().LIZIZ = Integer.valueOf(GuideUseLunaUtils.LJIL(false) ? 1 : 0);
        View viewFindViewById = findViewById(R.id.dp__res_0x7f0a1c61);
        this.mProgressLayout = (ProgressLayout) findViewById(R.id.i15);
        this.mDownloadButton = (LunaDownloadButton) findViewById(R.id.pl2);
        this.mComplianceView = (LunaComplianceView) findViewById(R.id.f29);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        if (!GuideUseLunaUtils.LJIL(false) && MusicABTest.createIMusicABTestbyMonsterPlugin(false).getMusicGuideLunaAfterInstallAbTestValue() != 0) {
            C564520LyJ.LIZ(this.mDownloadButton);
            ProgressLayout progressLayout = this.mProgressLayout;
            if (progressLayout != null) {
                progressLayout.setLifecycleOwner(this);
            }
            LunaDownloadButton lunaDownloadButton2 = this.mDownloadButton;
            if (lunaDownloadButton2 != null) {
                lunaDownloadButton2.setLifecycleOwner(this);
            }
            LunaComplianceView lunaComplianceView2 = this.mComplianceView;
            if (lunaComplianceView2 != null) {
                lunaComplianceView2.setLifecycleOwner(this);
            }
            C2196331Aqq c2196331Aqq3 = this.config.LJIILJJIL;
            if (c2196331Aqq3 != null && c2196331Aqq3.LIZ() && (c2196331Aqq2 = this.config.LJIILJJIL) != null && c2196331Aqq2.LJIIIZ == 3 && !TextUtils.isEmpty(c2196331Aqq2.LIZJ)) {
                ViewGroup viewGroup = (ViewGroup) findViewById(R.id.i14);
                if (this.mDownloadButton != null) {
                    LunaDownloadButton.LJIIIZ(viewGroup, this.config.LJFF, new ALambdaS877S0100000_46(this, 356));
                }
            } else if (!GuideUseLunaUtils.LJIL(false)) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(R.id.i12);
                LunaDownloadButton lunaDownloadButton3 = this.mDownloadButton;
                if (lunaDownloadButton3 != null) {
                    lunaDownloadButton3.LIZIZ(viewGroup2, new ALambdaS930S0100000_46(this, 241));
                }
            }
            C2196311Aqo c2196311Aqo = this.config.LJIIIZ;
            if (c2196311Aqo != null && (lunaDownloadButton = this.mDownloadButton) != null) {
                lunaDownloadButton.setLogParams(c2196311Aqo);
            }
            LunaDownloadButton lunaDownloadButton4 = this.mDownloadButton;
            if (lunaDownloadButton4 != null) {
                ILunaDownloadButton.GuideSceneStyle downLoadBtnType = getDownLoadBtnType();
                C2197541Asn c2197541Asn = this.config;
                C12Y1 c12y1 = c2197541Asn.LIZLLL;
                C2196351Aqs c2196351Aqs = c2197541Asn.LIZ;
                if (c2196351Aqs != null) {
                    c2196411Aqy4 = c2196351Aqs.LJI;
                } else {
                    c2196411Aqy4 = null;
                }
                lunaDownloadButton4.LJII(downLoadBtnType, c12y1, c2196411Aqy4, null);
            }
            LunaDownloadButton lunaDownloadButton5 = this.mDownloadButton;
            if (lunaDownloadButton5 != null) {
                lunaDownloadButton5.LJ(ILunaDownloadButton.DownloadState.DISABLE_READY, null);
            }
            LunaDownloadButton lunaDownloadButton6 = this.mDownloadButton;
            if (lunaDownloadButton6 != null) {
                C2197541Asn c2197541Asn2 = this.config;
                GuideUseLunaScene guideUseLunaScene = c2197541Asn2.LJIIIIZZ;
                if (guideUseLunaScene != null) {
                    c12x8LIZLLL2 = C12XE.LIZLLL(guideUseLunaScene);
                } else {
                    c12x8LIZLLL2 = c2197541Asn2.LJIILL;
                }
                lunaDownloadButton6.setGuideZlinkParams(c12x8LIZLLL2);
            }
            LunaDownloadButton lunaDownloadButton7 = this.mDownloadButton;
            if (lunaDownloadButton7 != null) {
                lunaDownloadButton7.setLunaGuideExecutor(this.guideExecutor);
            }
            LunaDownloadButton lunaDownloadButton8 = this.mDownloadButton;
            if (lunaDownloadButton8 != null) {
                lunaDownloadButton8.setLunaGuideAction(new ALambdaS877S0100000_46(this, 357));
            }
            ProgressLayout progressLayout2 = this.mProgressLayout;
            if (progressLayout2 != null) {
                progressLayout2.setupGuideSceneStyle(getDownLoadBtnType());
            }
            ProgressLayout progressLayout3 = this.mProgressLayout;
            if (progressLayout3 != null) {
                progressLayout3.LIZLLL();
            }
            ProgressLayout progressLayout4 = this.mProgressLayout;
            if (progressLayout4 != null) {
                progressLayout4.LJFF(this.mDownloadButton);
            }
            C2196351Aqs c2196351Aqs2 = this.config.LIZ;
            if (c2196351Aqs2 != null && (c2196411Aqy3 = c2196351Aqs2.LJI) != null && c2196411Aqy3.LIZ && c2196411Aqy3.LIZIZ > 0) {
                ILunaDownloadButton.GuideSceneStyle downLoadBtnType2 = getDownLoadBtnType();
                Intrinsics.checkNotNullParameter(downLoadBtnType2, "<this>");
                if (C19814912Xw.LIZ[downLoadBtnType2.ordinal()] == 1) {
                    z = true;
                }
                c2196411Aqy3.LJFF = z;
                ProgressLayout progressLayout5 = this.mProgressLayout;
                if (progressLayout5 != null) {
                    progressLayout5.LJIIIIZZ(c2196411Aqy3);
                }
            }
            LunaDownloadButton lunaDownloadButton9 = this.mDownloadButton;
            if (lunaDownloadButton9 != null) {
                C12X8 c12x8 = this.config.LJIILL;
                if (c12x8 != null && (lunaComplianceView = this.mComplianceView) != null) {
                    lunaComplianceView.LIZJ(lunaDownloadButton9, c12x8, null, new BaseGuideUseLunaNewStyleDialog$setupDownloadViews$9$1$1(this));
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
                LunaComplianceView lunaComplianceView3 = this.mComplianceView;
                if (lunaComplianceView3 != null) {
                    GuideUseLunaScene guideUseLunaSceneLIZ = this.config.LJIIIIZZ;
                    if (guideUseLunaSceneLIZ == null) {
                        guideUseLunaSceneLIZ = C2199171AvQ.LIZ(GuideUseLunaScene.MUSIC_DETAIL_GUIDE_DIALOG);
                    }
                    lunaComplianceView3.LIZIZ(lunaDownloadButton9, guideUseLunaSceneLIZ, new BaseGuideUseLunaNewStyleDialog$setupDownloadViews$9$2$1(this));
                    return;
                }
                return;
            }
            return;
        }
        LunaDownloadButton lunaDownloadButton10 = this.mDownloadButton;
        if (lunaDownloadButton10 != null) {
            ILunaDownloadButton.GuideSceneStyle downLoadBtnType3 = getDownLoadBtnType();
            C2197541Asn c2197541Asn3 = this.config;
            C12Y1 c12y12 = c2197541Asn3.LIZLLL;
            C2196351Aqs c2196351Aqs3 = c2197541Asn3.LIZ;
            if (c2196351Aqs3 != null) {
                c2196411Aqy2 = c2196351Aqs3.LJI;
            } else {
                c2196411Aqy2 = null;
            }
            lunaDownloadButton10.LJII(downLoadBtnType3, c12y12, c2196411Aqy2, null);
        }
        C2196331Aqq c2196331Aqq4 = this.config.LJIILJJIL;
        if (c2196331Aqq4 != null && c2196331Aqq4.LIZ() && (c2196331Aqq = this.config.LJIILJJIL) != null && c2196331Aqq.LJIIIZ == 3 && !TextUtils.isEmpty(c2196331Aqq.LIZJ)) {
            ViewGroup viewGroup3 = (ViewGroup) findViewById(R.id.i14);
            if (this.mDownloadButton != null) {
                LunaDownloadButton.LJIIIZ(viewGroup3, this.config.LJFF, new ALambdaS877S0100000_46(this, 354));
            }
        }
        LunaDownloadButton lunaDownloadButton11 = this.mDownloadButton;
        if (lunaDownloadButton11 != null) {
            lunaDownloadButton11.LJ(ILunaDownloadButton.DownloadState.DISABLE_READY, null);
        }
        LunaDownloadButton lunaDownloadButton12 = this.mDownloadButton;
        if (lunaDownloadButton12 != null) {
            C2197541Asn c2197541Asn4 = this.config;
            GuideUseLunaScene guideUseLunaScene2 = c2197541Asn4.LJIIIIZZ;
            if (guideUseLunaScene2 != null) {
                c12x8LIZLLL = C12XE.LIZLLL(guideUseLunaScene2);
            } else {
                c12x8LIZLLL = c2197541Asn4.LJIILL;
            }
            lunaDownloadButton12.setGuideZlinkParams(c12x8LIZLLL);
        }
        ProgressLayout progressLayout6 = this.mProgressLayout;
        if (progressLayout6 != null) {
            progressLayout6.setupGuideSceneStyle(getDownLoadBtnType());
        }
        ProgressLayout progressLayout7 = this.mProgressLayout;
        if (progressLayout7 != null) {
            progressLayout7.setShowProgressInBg(false);
        }
        LunaComplianceView lunaComplianceView4 = this.mComplianceView;
        if (lunaComplianceView4 != null) {
            lunaComplianceView4.setVisibility(8);
        }
        LunaDownloadButton lunaDownloadButton13 = this.mDownloadButton;
        if (lunaDownloadButton13 != null) {
            lunaDownloadButton13.setLunaGuideAction(new ALambdaS877S0100000_46(this, 355));
        }
        C2196351Aqs c2196351Aqs4 = this.config.LIZ;
        if (c2196351Aqs4 != null && (c2196411Aqy = c2196351Aqs4.LJI) != null && c2196411Aqy.LIZ && c2196411Aqy.LIZIZ > 0) {
            ILunaDownloadButton.GuideSceneStyle downLoadBtnType4 = getDownLoadBtnType();
            Intrinsics.checkNotNullParameter(downLoadBtnType4, "<this>");
            if (C19814912Xw.LIZ[downLoadBtnType4.ordinal()] == 1) {
                z = true;
            }
            c2196411Aqy.LJFF = z;
            ProgressLayout progressLayout8 = this.mProgressLayout;
            if (progressLayout8 != null) {
                progressLayout8.LJIIIIZZ(c2196411Aqy);
            }
            startButtonBrightAnim(true);
        }
    }

    public final void setCurDiversionSongData(C2196101AqT c2196101AqT) {
        this.curDiversionSongData = c2196101AqT;
    }

    public final void setDefaultDiversionSongData(C2196101AqT c2196101AqT) {
        this.defaultDiversionSongData = c2196101AqT;
    }

    public final void setDialogCreatTime(long j) {
        this.dialogCreatTime = j;
    }

    public final void setDiversionSongStrategy(Integer num) {
        this.diversionSongStrategy = num;
    }

    public final void setGetInfoTask(Disposable disposable) {
        this.getInfoTask = disposable;
    }

    public final void setIvClose(View view) {
        this.ivClose = view;
    }

    public final void setIvDirectlyGuide(ImageView imageView) {
        this.ivDirectlyGuide = imageView;
    }

    public final void setIvTrackCover(SmartImageView smartImageView) {
        this.ivTrackCover = smartImageView;
    }

    public final void setLlDirectlyGuideRadioButton(LinearLayout linearLayout) {
        this.llDirectlyGuideRadioButton = linearLayout;
    }

    public final void setMComplianceView(LunaComplianceView lunaComplianceView) {
        this.mComplianceView = lunaComplianceView;
    }

    public final void setMDownloadButton(LunaDownloadButton lunaDownloadButton) {
        this.mDownloadButton = lunaDownloadButton;
    }

    public final void setMProgressLayout(ProgressLayout progressLayout) {
        this.mProgressLayout = progressLayout;
    }

    public final void setMusicNameView(TextView textView) {
        this.musicNameView = textView;
    }

    public final void setTvDirectlyGuide(TextView textView) {
        this.tvDirectlyGuide = textView;
    }

    public final void setTvRelativeMusicTag(TextView textView) {
        this.tvRelativeMusicTag = textView;
    }

    public final void setAutoInstallClickType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.autoInstallClickType = str;
    }

    public final void setClickType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.clickType = str;
    }

    public final void setDialogLifecycle(Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(lifecycle, "<set-?>");
        this.dialogLifecycle = lifecycle;
    }

    public final void setDirectlyGuideState(DirectlyGuideState directlyGuideState) {
        Intrinsics.checkNotNullParameter(directlyGuideState, "<set-?>");
        this.directlyGuideState = directlyGuideState;
    }

    public final void setLifecycleRegistry(LifecycleRegistry lifecycleRegistry) {
        Intrinsics.checkNotNullParameter(lifecycleRegistry, "<set-?>");
        this.lifecycleRegistry = lifecycleRegistry;
    }

    private final C2196101AqT toDiversionDialogSongData(C2197541Asn c2197541Asn) {
        String str;
        C2196331Aqq c2196331Aqq = c2197541Asn.LJIILJJIL;
        if (c2196331Aqq != null) {
            str = c2196331Aqq.LIZJ;
        } else {
            str = null;
        }
        return new C2196101AqT(str, getRecSongTypeString(), null, null, null, this.config, null, 92);
    }

    public final void onCloseButtonClick(View view) {
        updateLogDownloadParams("close_button");
        handleLogTrackLunaGuideDialogClick(this.config.LJIIIZ, this.clickType);
        updateDialogLaunchLogInfo();
        View.OnClickListener onClickListener = this.config.LJI;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        dismiss();
    }

    public final void startButtonBrightAnim(boolean z) {
        C2196351Aqs c2196351Aqs;
        final C2196411Aqy c2196411Aqy;
        ProgressLayout progressLayout;
        if (z && (c2196351Aqs = this.config.LIZ) != null && (c2196411Aqy = c2196351Aqs.LJI) != null && (progressLayout = this.mProgressLayout) != null) {
            TimonTransmit.android_view_View_post(progressLayout, new Runnable() { // from class: com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog$startButtonBrightAnim$1$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final ProgressLayout mProgressLayout;
                    final View view;
                    if (this.isShowing()) {
                        Activity ownerActivity = this.getOwnerActivity();
                        char c = 0;
                        if ((ownerActivity != null && !ownerActivity.isFinishing()) || (mProgressLayout = this.getMProgressLayout()) == null) {
                            return;
                        }
                        final AFLambdaS344S0000000_46 onAnimationStart = AFLambdaS344S0000000_46.get$arr$(217);
                        final ALambdaS571S0200000_46 aLambdaS571S0200000_46 = new ALambdaS571S0200000_46(c2196411Aqy, (C2196411Aqy) this, 36);
                        final ALambdaS571S0200000_46 aLambdaS571S0200000_462 = new ALambdaS571S0200000_46(c2196411Aqy, (C2196411Aqy) this, 37);
                        Intrinsics.checkNotNullParameter(onAnimationStart, "onAnimationStart");
                        C2196411Aqy c2196411Aqy2 = mProgressLayout.e;
                        if (c2196411Aqy2 == null || (view = mProgressLayout.g) == null) {
                            return;
                        }
                        AnimatorSet animatorSet = mProgressLayout.f;
                        if ((animatorSet != null && animatorSet.isRunning()) || c2196411Aqy2.LIZIZ <= 0 || c2196411Aqy2.LJ <= 0) {
                            return;
                        }
                        int iLIZIZ = DimensUtilKt.LIZIZ(540);
                        int iLIZIZ2 = DimensUtilKt.LIZIZ(198);
                        int width = mProgressLayout.getWidth();
                        if (iLIZIZ <= 0 || iLIZIZ2 <= 0 || width <= 0) {
                            return;
                        }
                        long jMax = (width + iLIZIZ2) / (iLIZIZ / Math.max(c2196411Aqy2.LJ, 1L));
                        int i = 2;
                        float f = -iLIZIZ2;
                        float f2 = width;
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", f, f2);
                        objectAnimatorOfFloat.setDuration(jMax);
                        objectAnimatorOfFloat.setStartDelay(c2196411Aqy2.LIZLLL);
                        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.04XE
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                view.setVisibility(8);
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                view.setVisibility(8);
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                view.setVisibility(0);
                            }
                        });
                        mProgressLayout.f = new AnimatorSet();
                        List<Animator> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(objectAnimatorOfFloat);
                        int iMax = Math.max(c2196411Aqy2.LIZIZ - 1, 0);
                        int i2 = 0;
                        while (i2 < iMax) {
                            float[] fArr = new float[i];
                            fArr[c] = f;
                            fArr[1] = f2;
                            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationX", fArr);
                            objectAnimatorOfFloat2.setDuration(jMax);
                            objectAnimatorOfFloat2.setStartDelay(c2196411Aqy2.LIZJ);
                            TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat2, new AnimatorListenerAdapter() { // from class: X.04XF
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    view.setVisibility(8);
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    view.setVisibility(8);
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    view.setVisibility(0);
                                }
                            });
                            Intrinsics.checkNotNull(objectAnimatorOfFloat2);
                            listMutableListOf.add(objectAnimatorOfFloat2);
                            i2++;
                            c = 0;
                            i = 2;
                        }
                        AnimatorSet animatorSet2 = mProgressLayout.f;
                        if (animatorSet2 != null) {
                            animatorSet2.playSequentially(listMutableListOf);
                        }
                        AnimatorSet animatorSet3 = mProgressLayout.f;
                        if (animatorSet3 != null) {
                            TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.12YD
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    mProgressLayout.f = null;
                                    aLambdaS571S0200000_462.invoke();
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    mProgressLayout.f = null;
                                    aLambdaS571S0200000_46.invoke();
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    onAnimationStart.invoke();
                                }
                            });
                        }
                        AnimatorSet animatorSet4 = mProgressLayout.f;
                        if (animatorSet4 == null) {
                            return;
                        }
                        animatorSet4.start();
                    }
                }
            });
        }
    }

    public void updateLogDownloadParams(String clickType) {
        C2196321Aqp c2196321Aqp;
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        this.clickType = clickType;
        C2196311Aqo c2196311Aqo = this.config.LJIIIZ;
        if (c2196311Aqo != null && (c2196321Aqp = c2196311Aqo.LIZ) != null) {
            c2196321Aqp.LJIIJ = getFromAction();
        }
    }

    public final void logDownloadCancelButtonClick(String str) {
        C2196311Aqo c2196311AqoLIZ;
        C2196311Aqo c2196311Aqo = this.config.LJIIIZ;
        if (c2196311Aqo != null) {
            c2196311AqoLIZ = C2196311Aqo.LIZ(c2196311Aqo);
            C2196321Aqp c2196321Aqp = c2196311AqoLIZ.LIZ;
            if (c2196321Aqp != null) {
                c2196321Aqp.LJIIJ = c2196311AqoLIZ.LJIIIIZZ;
            }
            C12OC.LIZIZ(c2196311AqoLIZ, str);
        } else {
            c2196311AqoLIZ = null;
        }
        MusicLoggerUtil.LJJLIIIJLLLLLLLZ(c2196311AqoLIZ, "confirm_cancel_download", 0, null, null, this.config.LJIJJ);
        updateTouchAreaThenLog$default(this, this.config.LJIJJ, DialogTouchArea.DownloadCancel, null, 2, null);
    }

    public final void onDownloadButtonClick(View view) {
        if (GuideUseLunaUtils.LJIL(false)) {
            updateLogDownloadParams("right_button");
            handleLogTrackLunaGuideDialogClick(this.config.LJIIIZ, this.clickType);
            updateDialogLaunchLogInfo();
        }
        this.config.LJ.LIZIZ.LIZ(getDiversionSongData());
        dismiss();
    }

    public DialogTouchArea onTouchAreaClick(View view) {
        C2196331Aqq c2196331Aqq;
        if (Intrinsics.areEqual(view, this.ivClose)) {
            return DialogTouchArea.CloseBtn;
        }
        if (Intrinsics.areEqual(view, this.mDownloadButton)) {
            return DialogTouchArea.ConfirmBtn;
        }
        if (Intrinsics.areEqual(view, this.musicNameView)) {
            C2196331Aqq c2196331Aqq2 = this.config.LJIILJJIL;
            if (c2196331Aqq2 != null && c2196331Aqq2.LIZ() && (c2196331Aqq = this.config.LJIILJJIL) != null && c2196331Aqq.LJIIIZ == 1) {
                return DialogTouchArea.ListenInAwemeTitle;
            }
            return DialogTouchArea.Title;
        }
        return null;
    }

    public void initData(C2197541Asn config) {
        String str;
        TextView textView;
        String str2;
        SmartImageView smartImageView;
        Intrinsics.checkNotNullParameter(config, "config");
        this.dialogCreatTime = System.currentTimeMillis();
        C2196351Aqs c2196351Aqs = config.LIZ;
        if (c2196351Aqs != null && (str2 = c2196351Aqs.LIZ) != null && (smartImageView = this.ivTrackCover) != null) {
            smartImageView.setImageURI(str2);
        }
        String str3 = config.LJIIJ;
        if (str3 != null && (textView = this.tvDirectlyGuide) != null) {
            textView.setText(str3);
        }
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, new DialogInterface.OnCancelListener(this) { // from class: X.1AtB
            public final /* synthetic */ BaseGuideUseLunaNewStyleDialog<T> a;

            {
                this.a = this;
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.updateLogDownloadParams("blank");
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, this.dismissListener);
        LinearLayout linearLayout = this.llDirectlyGuideRadioButton;
        if (linearLayout != null) {
            int i = C1362110lRO.LIZ[this.directlyGuideState.ordinal()];
            if (i != 1 && i != 2) {
                str = "单选按钮未选中";
            } else {
                str = "单选按钮已选中";
            }
            linearLayout.setContentDescription(str);
        }
        C2196101AqT diversionDialogSongData = toDiversionDialogSongData(config);
        this.defaultDiversionSongData = diversionDialogSongData;
        this.curDiversionSongData = diversionDialogSongData;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        super.onCreate(bundle);
        C1362130lRQ c1362130lRQ = DirectlyGuideState.Companion;
        Boolean boolValueOf = Boolean.valueOf(GuideUseLunaUtils.LJIL(false));
        c1362130lRQ.getClass();
        DirectlyGuideState.hasShownDirectlyGuideRadioButton = boolValueOf;
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            attributes = window2.getAttributes();
        } else {
            attributes = null;
        }
        int screenWidth = DeviceUtils.getScreenWidth(getContext());
        if (attributes != null) {
            attributes.width = PadCommonServiceImpl.LIZJ().LJIL(screenWidth, getContext());
            attributes.height = -1;
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setAttributes(attributes);
        }
        setContentView(getLayoutId());
        setDialogStyle();
        initView();
        initRadioButton();
        initData(this.config);
        setupDownloadViews();
        GuideUseLunaUtils.LIZIZ = new C19518511Hw(0);
        GuideUseLunaUtils.LIZJ = System.currentTimeMillis();
        C2197541Asn c2197541Asn = this.config;
        MusicLoggerUtil.LJJIZ(c2197541Asn.LJIIIZ, c2197541Asn.LJIJJ);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C2197561Asp.LIZ(context, this.lifecycleRegistry, getLifecycle());
        this.lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_CREATE);
    }

    public final void handleLogTrackLunaGuideDialogClick(C2196311Aqo c2196311Aqo, String str) {
        Pair<String, String> popSongInfo = getPopSongInfo();
        String first = popSongInfo.getFirst();
        String second = popSongInfo.getSecond();
        C2197541Asn c2197541Asn = this.config;
        MusicLoggerUtil.LJJLIIIJLLLLLLLZ(c2196311Aqo, str, c2197541Asn.LJIILIIL, first, second, c2197541Asn.LJIJJ);
    }

    public final void doDiversionAction(String clickType, C2196101AqT c2196101AqT) {
        ILunaDownloadButton.DownloadState buttonState;
        LunaDownloadButton lunaDownloadButton;
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        if (!Intrinsics.areEqual(c2196101AqT, this.curDiversionSongData)) {
            this.curDiversionSongData = c2196101AqT;
        }
        updateLogDownloadParams(clickType);
        updateDialogLaunchLogInfo();
        LunaDownloadButton lunaDownloadButton2 = this.mDownloadButton;
        if (lunaDownloadButton2 != null) {
            buttonState = lunaDownloadButton2.getButtonState();
        } else {
            buttonState = null;
        }
        if (buttonState != ILunaDownloadButton.DownloadState.IN_PROGRESS && (lunaDownloadButton = this.mDownloadButton) != null) {
            lunaDownloadButton.callOnClick();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseGuideUseLunaNewStyleDialog(Context context, C2197541Asn config) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        this.downLoadBtnType = ILunaDownloadButton.GuideSceneStyle.DIALOG_V2;
        this.lifecycleRegistry = new LifecycleRegistry(this);
        this.clickType = "blank";
        this.autoInstallClickType = "right_button";
        this.confirmTypes = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"right_button", "similar_songs", "vip", "play", "song", "comment_info", "comment_like", "comment_slogan"});
        this.dialogLifecycle = new Lifecycle(this) { // from class: X.1At6
            public final /* synthetic */ BaseGuideUseLunaNewStyleDialog<T> a;

            @Override // androidx.lifecycle.Lifecycle
            public final Lifecycle.State getCurrentState() {
                return this.a.getLifecycleRegistry().getCurrentState();
            }

            {
                this.a = this;
            }

            @Override // androidx.lifecycle.Lifecycle
            public final void addObserver(LifecycleObserver observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                this.a.getLifecycleRegistry().addObserver(observer);
            }

            @Override // androidx.lifecycle.Lifecycle
            public final void removeObserver(LifecycleObserver observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                this.a.getLifecycleRegistry().removeObserver(observer);
            }
        };
        this.directlyGuideState = DirectlyGuideState.UNUSED;
        this.guideExecutor = new InterfaceC19814112Xo(this) { // from class: X.1Asl
            public final C2197541Asn LIZ;
            public final WeakReference<BaseGuideUseLunaNewStyleDialog<T>> LIZIZ;
            public final /* synthetic */ BaseGuideUseLunaNewStyleDialog<T> LIZJ;

            @Override // X.InterfaceC19814112Xo
            public final void LIZJ() {
            }

            @Override // X.InterfaceC19814112Xo
            public final void LJ() {
                Function2<Boolean, C2196101AqT, Unit> function2 = this.LIZ.LJIILLIIL;
                if (function2 != null) {
                    function2.invoke(Boolean.TRUE, this.LIZJ.getDiversionSongData());
                }
            }

            @Override // X.InterfaceC19814112Xo
            public final void LIZLLL() {
                Unit unit;
                if (this.LIZ.LJIJJLI.LJ && !GuideUseLunaUtils.LJIJJLI()) {
                    try {
                        BaseGuideUseLunaNewStyleDialog baseGuideUseLunaNewStyleDialog = (BaseGuideUseLunaNewStyleDialog) this.LIZIZ.get();
                        if (baseGuideUseLunaNewStyleDialog != null) {
                            baseGuideUseLunaNewStyleDialog.dismiss();
                            unit = Unit.INSTANCE;
                        } else {
                            unit = null;
                        }
                        Result.m1866constructorimpl(unit);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.lun.BaseGuideUseLunaNewStyleDialog$guideExecutor$1", "afterClicked", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }

            {
                this.LIZJ = this;
                this.LIZ = this.getConfig();
                this.LIZIZ = new WeakReference<>(this);
            }

            @Override // X.InterfaceC19814112Xo
            public final void LIZIZ(ILunaDownloadButton.DownloadState curState) {
                C2196311Aqo c2196311Aqo;
                Intrinsics.checkNotNullParameter(curState, "curState");
                if (C12Y3.LIZ(curState) && (c2196311Aqo = this.LIZJ.getConfig().LJIIIZ) != null) {
                    String fromAction = this.LIZJ.getFromAction();
                    if (fromAction == null) {
                        fromAction = "btn";
                    }
                    c2196311Aqo.LJIIIIZZ = fromAction;
                }
            }

            @Override // X.InterfaceC19814112Xo
            public final void LIZ(Function0<Unit> function0) {
                if (!this.LIZJ.getConfirmTypes().contains(this.LIZJ.getClickType())) {
                    BaseGuideUseLunaNewStyleDialog<T> baseGuideUseLunaNewStyleDialog = this.LIZJ;
                    baseGuideUseLunaNewStyleDialog.updateLogDownloadParams(baseGuideUseLunaNewStyleDialog.getAutoInstallClickType());
                    this.LIZJ.setAutoInstallClickType("right_button");
                }
                function0.invoke();
                BaseGuideUseLunaNewStyleDialog<T> baseGuideUseLunaNewStyleDialog2 = this.LIZJ;
                baseGuideUseLunaNewStyleDialog2.handleLogTrackLunaGuideDialogClick(baseGuideUseLunaNewStyleDialog2.getConfig().LJIIIZ, "install");
                BaseGuideUseLunaNewStyleDialog<T> baseGuideUseLunaNewStyleDialog3 = this.LIZJ;
                BaseGuideUseLunaNewStyleDialog.updateTouchAreaThenLog$default(baseGuideUseLunaNewStyleDialog3, baseGuideUseLunaNewStyleDialog3.getConfig().LJIJJ, DialogTouchArea.InstallBtn, null, 2, null);
                this.LIZJ.updateLogDownloadParams("blank");
            }

            @Override // X.InterfaceC19814112Xo
            public final void LJFF(Function0 function0, boolean z) {
                if (!this.LIZJ.getConfirmTypes().contains(this.LIZJ.getClickType())) {
                    this.LIZJ.updateLogDownloadParams("right_button");
                }
                if (z) {
                    LunaDownloadUtils.LJII().LIZJ = MusicLoggerUtil.LJIIIZ(this.LIZJ.getClickType());
                }
                BaseGuideUseLunaNewStyleDialog<T> baseGuideUseLunaNewStyleDialog = this.LIZJ;
                baseGuideUseLunaNewStyleDialog.setAutoInstallClickType(baseGuideUseLunaNewStyleDialog.getClickType());
                function0.invoke();
                BaseGuideUseLunaNewStyleDialog<T> baseGuideUseLunaNewStyleDialog2 = this.LIZJ;
                baseGuideUseLunaNewStyleDialog2.handleLogTrackLunaGuideDialogClick(baseGuideUseLunaNewStyleDialog2.getConfig().LJIIIZ, "download");
                BaseGuideUseLunaNewStyleDialog<T> baseGuideUseLunaNewStyleDialog3 = this.LIZJ;
                BaseGuideUseLunaNewStyleDialog.updateTouchAreaThenLog$default(baseGuideUseLunaNewStyleDialog3, baseGuideUseLunaNewStyleDialog3.getConfig().LJIJJ, DialogTouchArea.DownloadBtn, null, 2, null);
                this.LIZJ.updateLogDownloadParams("blank");
            }
        };
        this.clickListener = new DebounceOnClickListener(this) { // from class: X.1Asy
            public final /* synthetic */ BaseGuideUseLunaNewStyleDialog<T> a;

            {
                this.a = this;
            }

            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                if (Intrinsics.areEqual(view, this.a.getIvClose())) {
                    this.a.onCloseButtonClick(view);
                } else if (Intrinsics.areEqual(view, this.a.getMDownloadButton())) {
                    this.a.onDownloadButtonClick(view);
                }
                DialogTouchArea dialogTouchAreaOnTouchAreaClick = this.a.onTouchAreaClick(view);
                if (dialogTouchAreaOnTouchAreaClick != null) {
                    BaseGuideUseLunaNewStyleDialog<T> baseGuideUseLunaNewStyleDialog = this.a;
                    BaseGuideUseLunaNewStyleDialog.updateTouchAreaThenLog$default(baseGuideUseLunaNewStyleDialog, baseGuideUseLunaNewStyleDialog.getConfig().LJIJJ, dialogTouchAreaOnTouchAreaClick, null, 2, null);
                }
            }
        };
        this.backgroundListener$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 353));
        this.dismissListener = new ADListenerS725S0100000_46(this, 1);
    }

    public final void updateTouchAreaThenLog(DiversionDialogTechData diversionDialogTechData, DialogTouchArea dialogTouchArea, HashMap<String, String> map) {
        String value;
        if (diversionDialogTechData != null) {
            if (dialogTouchArea != null) {
                value = dialogTouchArea.getValue();
            } else {
                value = null;
            }
            diversionDialogTechData.b = value;
        }
        MusicLoggerUtil.LJJJ(this.config.LJIIIZ, diversionDialogTechData, map);
    }

    private final void startNativeMiniLunaActivity(Context context, C2196331Aqq c2196331Aqq, MiniLunaEnterData miniLunaEnterData, DiversionEntranceParam diversionEntranceParam) {
        String str;
        if (c2196331Aqq != null && (str = c2196331Aqq.LIZJ) != null) {
            RequestParam requestParam = new RequestParam();
            requestParam.buildMusicId(c2196331Aqq.LJIIJ);
            requestParam.buildRequestType(RequestType.LunaDetail);
            MobParam mobParam = new MobParam();
            mobParam.buildMiniLunaEnterData(miniLunaEnterData);
            DspParam.CREATOR.getClass();
            C2193291Alw c2193291Alw = new C2193291Alw();
            c2193291Alw.LIZ(mobParam);
            c2193291Alw.LIZJ(requestParam);
            Intrinsics.checkNotNullParameter(diversionEntranceParam, "diversionEntranceParam");
            c2193291Alw.LIZJ = diversionEntranceParam;
            DspHelper.LJIIJ().LIZLLL(context, null, null, null, TabInfo.DSP_GUESS_LIKE, null, new DspParam(c2193291Alw), true, str, MediaResourceType.TRACK, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void updateTouchAreaThenLog$default(BaseGuideUseLunaNewStyleDialog baseGuideUseLunaNewStyleDialog, DiversionDialogTechData diversionDialogTechData, DialogTouchArea dialogTouchArea, HashMap map, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                map = null;
            }
            baseGuideUseLunaNewStyleDialog.updateTouchAreaThenLog(diversionDialogTechData, dialogTouchArea, map);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateTouchAreaThenLog");
    }
}
