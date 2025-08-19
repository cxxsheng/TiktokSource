package com.ss.android.ugc.aweme.dsp.luna;

import X.C08HE;
import X.C0XNL;
import X.C12OC;
import X.C12OM;
import X.C12P2;
import X.C12PE;
import X.C12PF;
import X.C12X8;
import X.C12Y1;
import X.C12Y4;
import X.C12YE;
import X.C1766660vxt;
import X.C1900440zRf;
import X.C19814212Xp;
import X.C19814512Xs;
import X.C19814712Xu;
import X.C19814912Xw;
import X.C2191391Ais;
import X.C2196061AqP;
import X.C2196301Aqn;
import X.C2196311Aqo;
import X.C2196321Aqp;
import X.C2196411Aqy;
import X.C2197771AtA;
import X.InterfaceC19791812Oz;
import X.InterfaceC19814112Xo;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS247S0200000_12;
import Y.ACListenerS260S0200000_39;
import Y.ACListenerS37S0300000_39;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.abtest.bean.DownloadComplianceKeysButtonTextChange;
import com.ss.android.ugc.aweme.abtest.bean.LunaDownloadCancelOptimazationAB;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.abtest.MusicABTest;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.download.DownloadFallbackReason;
import com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.luna.LunaDownloadButton;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaBannerType;
import com.ss.android.ugc.aweme.dsp.luna.event.DirectToLunaType;
import com.ss.android.ugc.aweme.dsp.luna.event.DownLoadBtnClickArea;
import com.ss.android.ugc.aweme.dsp.settings.DspMusicSettings;
import com.ss.android.ugc.aweme.external.ShowFeedDiversionBottomBarScene;
import com.ss.android.ugc.aweme.luckytimer.MusicLuckyTimerServiceWrapperImpl;
import com.ss.android.ugc.aweme.settings.MiniOptConfig;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class LunaDownloadButton extends LinearLayout implements ILunaDownloadButton {
    public InterfaceC19814112Xo A;
    public LunaDownloadPauseDialog B;
    public boolean C;
    public Function1<? super View, Unit> D;
    public String E;
    public final MusicLuckyTimerServiceWrapperImpl F;
    public boolean G;
    public LunaApkInfo H;
    public int a;
    public int b;
    public TextView c;
    public String d;
    public String e;
    public String f;
    public String g;
    public ImageView h;
    public LottieAnimationView i;
    public ILunaDownloadButton.GuideSceneStyle j;
    public C12X8 k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public Drawable f9592m;
    public ILunaDownloadButton.DownloadState n;
    public LifecycleOwner o;
    public C08HE p;
    public C2196311Aqo q;
    public ViewGroup r;
    public ValueAnimator s;

    /* renamed from: t, reason: collision with root package name */
    public volatile float f9593t;
    public final int u;
    public View v;
    public final Set<View> w;
    public boolean x;
    public final C19814512Xs y;
    public Function0<Unit> z;

    @Override // com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton
    public final LunaDownloadButton LIZ() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton
    public ILunaDownloadButton.DownloadState getButtonState() {
        return this.n;
    }

    public LifecycleOwner getLifecycleOwner() {
        return this.o;
    }

    public C2196311Aqo getLogParams() {
        return this.q;
    }

    public Function0<Unit> getLunaGuideAction() {
        return this.z;
    }

    private final Drawable getBottomBarBGDrawable() {
        return ResourcesCompat.getDrawable(getResources(), R.drawable.__res_0x7f084527, null);
    }

    public final int getDownloadRetryMax() {
        return C1766660vxt.LIZ().LIZ();
    }

    public final int getInstallRetryMax() {
        return C1766660vxt.LIZ().LJI();
    }

    @Override // com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton
    public Function0<Unit> getOnDestroyAction() {
        return AFLambdaS337S0000000_39.get$arr$(463);
    }

    @Override // X.InterfaceC19862312gk
    public final void LIZLLL() {
        String str = C12P2.LIZ;
        C12P2.LIZ(this, new InterfaceC19791812Oz() { // from class: X.12Xq
            public final LifecycleOwner a;

            @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final String getNotifyProcessName() {
                return "";
            }

            @Override // X.InterfaceC19791812Oz, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final boolean installIntercept(boolean z) {
                return false;
            }

            @Override // X.InterfaceC19791812Oz, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final void onAppDownloadCancel(DownloadInfo downloadInfo) {
            }

            @Override // X.InterfaceC19791812Oz
            public final LifecycleOwner getLifecycleOwner() {
                return this.a;
            }

            {
                this.a = this.b.getLifecycleOwner();
            }

            @Override // X.InterfaceC19791812Oz, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final void onAppInstalled(Context context, String str2) {
                if (GuideUseLunaUtils.LJIL(false)) {
                    this.b.LJ(ILunaDownloadButton.DownloadState.GUIDE_TO_LUNA, null);
                } else {
                    this.b.LJ(ILunaDownloadButton.DownloadState.PERFORM_INSTALL, null);
                }
            }

            @Override // X.InterfaceC19791812Oz, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public void onAppDownloadEvent(int i, String str2, int i2, long j) {
                C12PI.onAppDownloadEvent(this, i, str2, i2, j);
            }

            @Override // X.InterfaceC19791812Oz, com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventListener
            public final void onAppInstallError(int i, String str2, String str3, String str4) {
                this.b.LJ(ILunaDownloadButton.DownloadState.PERFORM_INSTALL, null);
            }
        });
        C12P2.LIZIZ(this, new C12OM() { // from class: X.12Xr
            public final LifecycleOwner a;

            @Override // X.C12OM
            public final void dr(int i) {
            }

            @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFirstStart(DownloadInfo downloadInfo) {
            }

            @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFirstSuccess(DownloadInfo downloadInfo) {
            }

            @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPrepare(DownloadInfo downloadInfo) {
            }

            @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
            }

            @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
            }

            @Override // X.C12OM
            public final LifecycleOwner getLifecycleOwner() {
                return this.a;
            }

            {
                this.a = this.b.getLifecycleOwner();
            }

            @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPause(DownloadInfo downloadInfo) {
                this.b.LJ(ILunaDownloadButton.DownloadState.PAUSE, null);
            }

            @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onStart(DownloadInfo downloadInfo) {
                this.b.LJ(ILunaDownloadButton.DownloadState.IN_PROGRESS, C12P2.LJ(null, 1));
            }

            @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) {
                if (this.b.getButtonState() == ILunaDownloadButton.DownloadState.RETRY_DOWNLOAD) {
                    this.b.LJ(ILunaDownloadButton.DownloadState.IN_PROGRESS, C12P2.LJ(null, 3));
                }
            }

            @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) {
                if (!GuideUseLunaUtils.LJIL(false)) {
                    this.b.LJ(ILunaDownloadButton.DownloadState.INSTALLING, null);
                } else {
                    this.b.LJ(ILunaDownloadButton.DownloadState.READY, null);
                }
            }

            @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onCanceled(DownloadInfo downloadInfo) {
                String str2;
                String str3;
                this.b.LJ(ILunaDownloadButton.DownloadState.READY, null);
                if (this.b.LJIIZILJ()) {
                    C2196311Aqo c2196311Aqo = this.b.q;
                    boolean zLJIL = GuideUseLunaUtils.LJIL(false);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    if (c2196311Aqo != null) {
                        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) C2196301Aqn.LIZIZ(c2196311Aqo));
                    }
                    eventMapBuilderNewBuilder.appendParam("download_pct", LunaDownloadUtils.LJII().LJII);
                    eventMapBuilderNewBuilder.appendParam("download_duration", LunaDownloadUtils.LJII().LJIIIIZZ);
                    if (zLJIL) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    eventMapBuilderNewBuilder.appendParam("is_install_luna", str2);
                    if (zLJIL) {
                        str3 = "full_version";
                    } else {
                        str3 = "download";
                    }
                    eventMapBuilderNewBuilder.appendParam("banner_type", str3);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("luna_download_cancel_task", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logDownloadCancelTask", "(Lcom/ss/android/ugc/aweme/dsp/luna/event/LogDownloadPageParams;)V", "0");
                }
            }

            @Override // X.C12OM, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                this.b.LJ(ILunaDownloadButton.DownloadState.RETRY_DOWNLOAD, null);
            }
        });
    }

    public final boolean LJIIZILJ() {
        if (((Number) LunaDownloadCancelOptimazationAB.LIZ.getValue()).intValue() != 1 && !this.x) {
            return false;
        }
        return true;
    }

    private final Map<String, String> getTaskLogExtra() {
        String str;
        String str2;
        String str3;
        C2196321Aqp c2196321Aqp;
        HashMap map = new HashMap();
        C2196311Aqo c2196311Aqo = this.q;
        if (c2196311Aqo == null || (c2196321Aqp = c2196311Aqo.LIZ) == null || (str = c2196321Aqp.LIZJ) == null) {
            str = "";
        }
        map.put("page", str);
        C12X8 c12x8 = this.k;
        if (c12x8 != null && (str3 = c12x8.LIZLLL) != null) {
            map.put("position_cert_id", str3);
        }
        C12X8 c12x82 = this.k;
        if (c12x82 == null || (str2 = c12x82.LJ) == null) {
            str2 = "63606786";
        }
        map.put("cert_id", str2);
        return map;
    }

    public final ILunaDownloadButton.DownloadState LJIILIIL() {
        String str = C12P2.LIZ;
        DownloadInfo downloadInfoLIZLLL = C12P2.LIZLLL();
        if (downloadInfoLIZLLL != null) {
            int status = downloadInfoLIZLLL.getStatus();
            if (status != -3) {
                if (status != -2) {
                    if (status != -1) {
                        if (status != 4) {
                            return ILunaDownloadButton.DownloadState.RESUME_AND_NEW_DIALOG;
                        }
                        return ILunaDownloadButton.DownloadState.RESUME_AND_NEW_DIALOG;
                    }
                    return ILunaDownloadButton.DownloadState.RETRY_DOWNLOAD;
                }
                return ILunaDownloadButton.DownloadState.PAUSE;
            }
            return ILunaDownloadButton.DownloadState.PERFORM_INSTALL;
        }
        return LJ(ILunaDownloadButton.DownloadState.READY, null);
    }

    public final void LJIIJJI() {
        boolean z;
        C2196311Aqo c2196311Aqo;
        C2196321Aqp c2196321Aqp;
        String str = C12P2.LIZ;
        if (C12P2.LIZLLL() != null) {
            LIZLLL();
            C12P2.LJI();
            if (LJ(ILunaDownloadButton.DownloadState.IN_PROGRESS, C12P2.LJ(null, 3)) != null) {
                return;
            }
        }
        LIZLLL();
        LunaDownloadUtils.LJII().LIZ = this.q;
        String str2 = LunaDownloadUtils.LJII().LIZJ;
        if (str2 != null && (c2196311Aqo = LunaDownloadUtils.LJII().LIZ) != null && (c2196321Aqp = c2196311Aqo.LIZ) != null) {
            c2196321Aqp.LJIIJ = str2;
        }
        String strLJIILLIIL = GuideUseLunaUtils.LIZ.LJIILLIIL();
        if (ABManager.getInstance().getIntValue(true, "download_progress_opt", 31744, 0) != 0) {
            z = true;
        } else {
            z = false;
        }
        if (C12P2.LIZJ(null, strLJIILLIIL, z, getTaskLogExtra(), this.H, 17)) {
            DmtToast.makeNeutralToast(getContext(), getResources().getString(R.string.__res_0x7f112638)).show();
            C2196311Aqo c2196311Aqo2 = this.q;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (c2196311Aqo2 != null) {
                eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) C2196301Aqn.LIZIZ(c2196311Aqo2));
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("direct_to_luna_toast", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logDirectToLunaToast", "(Lcom/ss/android/ugc/aweme/dsp/luna/event/LogDownloadPageParams;)V", "0");
            return;
        }
        DmtToast.makeNeutralToast(getContext(), getResources().getString(R.string.__res_0x7f112622)).show();
        LJIILJJIL(true, DownloadFallbackReason.INVALID_DOWNLOAD_INFO, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIILL() {
        DownLoadBtnClickArea downLoadBtnClickArea;
        DirectToLunaBannerType bannerType;
        HashMap<String, String> map;
        ILunaDownloadButton.DownloadState downloadState = this.n;
        int[] iArr = C19814712Xu.LIZ;
        int i = iArr[downloadState.ordinal()];
        String str = null;
        if (i != 11) {
            switch (i) {
                case 4:
                    downLoadBtnClickArea = DownLoadBtnClickArea.DOWNLOAD;
                    break;
                case 5:
                case 7:
                    downLoadBtnClickArea = DownLoadBtnClickArea.DURATION_DOWNLOAD;
                    break;
                case 6:
                    downLoadBtnClickArea = DownLoadBtnClickArea.RETRY_DOWNLOAD;
                    break;
                case 8:
                    if (LJIIZILJ()) {
                        downLoadBtnClickArea = DownLoadBtnClickArea.DOWNLOAD_ADJUST;
                        break;
                    } else {
                        downLoadBtnClickArea = DownLoadBtnClickArea.DOWNLOAD_PAUSE;
                        break;
                    }
                default:
                    downLoadBtnClickArea = null;
                    break;
            }
        } else {
            downLoadBtnClickArea = DownLoadBtnClickArea.INSTALLING;
        }
        if (iArr[this.n.ordinal()] == 12) {
            bannerType = DirectToLunaBannerType.GUIDE_LUNA;
        } else {
            bannerType = DirectToLunaBannerType.DOWNLOAD;
        }
        if (downLoadBtnClickArea != null) {
            C2196311Aqo c2196311Aqo = this.q;
            C12X8 c12x8 = this.k;
            Intrinsics.checkNotNullParameter(bannerType, "bannerType");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (c2196311Aqo != null) {
                eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) C2196301Aqn.LIZIZ(c2196311Aqo));
            }
            eventMapBuilderNewBuilder.appendParam("direct_type", DirectToLunaType.POPUP.getValue());
            eventMapBuilderNewBuilder.appendParam("click_area", downLoadBtnClickArea.getValue());
            eventMapBuilderNewBuilder.appendParam("banner_type", bannerType.getValue());
            int i2 = C2191391Ais.LIZJ[downLoadBtnClickArea.ordinal()];
            int downloadProcess = 0;
            int iAreEqual = 0;
            if (i2 != 1) {
                if (i2 == 2) {
                    if (c12x8 != null) {
                        String str2 = c12x8.LIZ;
                        LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
                        LunaApkInfo lunaApkInfo = LunaDownloadUtils.LJIIIZ;
                        if (lunaApkInfo != null) {
                            str = lunaApkInfo.d;
                        }
                        iAreEqual = Intrinsics.areEqual(str2, str);
                    }
                    eventMapBuilderNewBuilder.appendParam("is_same_page_download", iAreEqual);
                }
            } else {
                String str3 = C12P2.LIZ;
                DownloadInfo downloadInfoLIZLLL = C12P2.LIZLLL();
                if (downloadInfoLIZLLL != null) {
                    downloadProcess = downloadInfoLIZLLL.getDownloadProcess();
                }
                eventMapBuilderNewBuilder.appendParam("download_pause_pct", downloadProcess);
            }
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            MusicLoggerUtil.LIZIZ(eventMapBuilderNewBuilder);
            MusicLoggerUtil.LIZ(eventMapBuilderNewBuilder);
            if (c2196311Aqo != null && (map = c2196311Aqo.LJIIIZ) != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("direct_to_luna_btn_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logDownLoadBtnClick", "(Lcom/ss/android/ugc/aweme/dsp/luna/event/LogDownloadPageParams;Lcom/ss/android/ugc/aweme/dsp/luna/event/DownLoadBtnClickArea;Lcom/ss/android/ugc/aweme/dsp/luna/event/DirectToLunaBannerType;Lcom/ss/android/ugc/aweme/dsp/luna/ZLinkParams;)V", "0");
        }
    }

    public void setArtistName(String str) {
        this.l = str;
    }

    public void setButtonVisibility(int i) {
        setVisibility(i);
    }

    @Override // com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton
    public void setGuideZlinkParams(C12X8 c12x8) {
        this.k = c12x8;
    }

    @Override // com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton
    public void setLunaGuideAction(Function0<Unit> function0) {
        this.z = function0;
    }

    @Override // com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton
    public void setLunaGuideExecutor(InterfaceC19814112Xo interfaceC19814112Xo) {
        this.A = interfaceC19814112Xo;
    }

    @Override // com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton
    public void setResponseRealLunaApkInfo(LunaApkInfo lunaApkInfo) {
        this.H = lunaApkInfo;
    }

    @Override // com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton
    public void setLogParams(C2196311Aqo logParams) {
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        this.q = logParams;
    }

    @Override // com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton
    public void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        LifecycleOwner lifecycleOwner2 = this.o;
        if (lifecycleOwner2 != null && (lifecycle = lifecycleOwner2.getLifecycle()) != null) {
            lifecycle.removeObserver(this.y);
        }
        this.o = lifecycleOwner;
        lifecycleOwner.getLifecycle().addObserver(this.y);
    }

    @Override // com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton
    public final void LIZJ(Function1<? super Boolean, Unit> function1) {
        ILunaDownloadButton.DownloadState downloadState = this.n;
        Intrinsics.checkNotNullParameter(downloadState, "<this>");
        int i = C19814912Xw.LIZIZ[downloadState.ordinal()];
        if (i != 1 && i != 2 && i != 3 && i != 4) {
            function1.invoke(Boolean.TRUE);
            callOnClick();
        } else {
            function1.invoke(Boolean.FALSE);
        }
    }

    public final void LJIIIIZZ(Function0<Unit> function0) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        DmtDialog.Builder builder = new DmtDialog.Builder(getContext());
        builder.setMessage(getResources().getString(R.string.__res_0x7f112614));
        builder.setPositiveButton(R.string.__res_0x7f112616, new ACListenerS260S0200000_39(booleanRef, this, 5));
        builder.setNegativeButton(R.string.__res_0x7f112615, new ACListenerS247S0200000_12(function0, booleanRef, 3));
        builder.create().showDmtDialog();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.lun.LunaDownloadButton", "com_ss_android_ugc_aweme_dsp_luna_LunaDownloadButton_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIL(boolean z) {
        ILunaDownloadButton.GuideSceneStyle guideSceneStyle = this.j;
        if (guideSceneStyle != null && C19814712Xu.LIZIZ[guideSceneStyle.ordinal()] == 6) {
            this.f9592m = getBottomBarBGDrawable();
            if (z) {
                ValueAnimator valueAnimator = this.s;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (getBackground() != null) {
                    setBackground(this.f9592m);
                    return;
                }
                return;
            }
            ValueAnimator valueAnimator2 = this.s;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                return;
            }
            ValueAnimator valueAnimatorOfInt = ObjectAnimator.ofInt(ResourcesCompat.getColor(getContext().getResources(), R.color.__res_0x7f061292, null), ResourcesCompat.getColor(getContext().getResources(), R.color.__res_0x7f061293, null));
            this.s = valueAnimatorOfInt;
            if (valueAnimatorOfInt == null) {
                return;
            }
            valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, 78));
            valueAnimatorOfInt.setDuration(500L);
            valueAnimatorOfInt.setEvaluator(new ArgbEvaluator());
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.12Y0
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.s = null;
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    LunaDownloadButton lunaDownloadButton = this.a;
                    lunaDownloadButton.s = null;
                    if (lunaDownloadButton.getBackground() != null) {
                        LunaDownloadButton lunaDownloadButton2 = this.a;
                        lunaDownloadButton2.setBackground(lunaDownloadButton2.f9592m);
                    }
                }
            });
            ValueAnimator valueAnimator3 = this.s;
            if (valueAnimator3 == null) {
                return;
            }
            valueAnimator3.start();
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton
    public final void LIZIZ(ViewGroup viewGroup, Function1<? super String, Unit> function1) {
        if (LJIIZILJ()) {
            return;
        }
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS37S0300000_39(viewGroup, this, function1, 1));
        }
        this.r = viewGroup;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.08HE] */
    public final void LJIJI(final String str, boolean z) {
        TextView textView;
        ViewTreeObserver viewTreeObserver;
        ViewTreeObserver viewTreeObserver2;
        if (!z) {
            TextView textView2 = this.c;
            if (textView2 != null && (viewTreeObserver2 = textView2.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this.p);
            }
            this.p = null;
            return;
        }
        if (this.p == null && str != null) {
            this.p = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.08HE
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    ViewTreeObserver viewTreeObserver3;
                    int measuredWidth;
                    LunaDownloadButton lunaDownloadButton = this.a;
                    String str2 = lunaDownloadButton.l;
                    if (str2 != null) {
                        String str3 = str;
                        TextView textView3 = lunaDownloadButton.c;
                        if (textView3 != null) {
                            String str4 = String.format(str3, Arrays.copyOf(new Object[]{str2}, 1));
                            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                            int measuredWidth2 = lunaDownloadButton.getMeasuredWidth() - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                            ImageView imageView = lunaDownloadButton.h;
                            if (imageView != null) {
                                measuredWidth = imageView.getMeasuredWidth();
                            } else {
                                measuredWidth = 0;
                            }
                            if (measuredWidth2 - measuredWidth < textView3.getPaint().measureText(str4)) {
                                if (StringsKt__StringsKt.getLastIndex(str2) < 6) {
                                    String strSubstring = str2.substring(0, StringsKt__StringsKt.getLastIndex(str2));
                                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                    str4 = String.format(str3, Arrays.copyOf(new Object[]{strSubstring}, 1));
                                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                                } else {
                                    StringBuilder sb = StringBuilderCache.get();
                                    String strSubstring2 = str2.substring(0, 6);
                                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                    sb.append(strSubstring2);
                                    sb.append("...");
                                    str4 = String.format(str3, Arrays.copyOf(new Object[]{StringBuilderCache.release(sb)}, 1));
                                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                                }
                            }
                            textView3.setText(str4);
                        }
                    }
                    TextView textView4 = this.a.c;
                    if (textView4 != null && (viewTreeObserver3 = textView4.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver3, this.a.p);
                    }
                    this.a.p = null;
                }
            };
            C08HE c08he = this.p;
            if (c08he != null && (textView = this.c) != null && (viewTreeObserver = textView.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, c08he);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.12Xs] */
    public LunaDownloadButton(Context context, AttributeSet attributeSet) throws Resources.NotFoundException {
        String str;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getResources().getString(R.string.__res_0x7f112605);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.d = string;
        String string2 = context.getResources().getString(R.string.__res_0x7f112608);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.e = string2;
        if (DownloadComplianceKeysButtonTextChange.LIZ()) {
            str = "下载听完整版";
        } else {
            str = "去听完整版";
        }
        this.f = str;
        this.g = DownloadComplianceKeysButtonTextChange.LIZ() ? "下载听完整版" : "去听完整版";
        this.f9592m = new ColorDrawable(0);
        this.n = ILunaDownloadButton.DownloadState.DISABLE_READY;
        this.u = C1766660vxt.LIZ().LIZIZ();
        this.w = new HashSet();
        this.y = new ByteXGenericLifecycleObserver() { // from class: X.12Xs
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                } else if (event == Lifecycle.Event.ON_CREATE) {
                    onCreate();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
            public final void onCreate() {
                LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
                LunaDownloadUtils.LJIJI(true);
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                LunaDownloadButton lunaDownloadButton = this.a;
                ILunaDownloadButton.DownloadState downloadState = lunaDownloadButton.n;
                if (downloadState == ILunaDownloadButton.DownloadState.INSTALLING) {
                    lunaDownloadButton.LJ(ILunaDownloadButton.DownloadState.PERFORM_INSTALL, null);
                } else {
                    lunaDownloadButton.LJIIJ(downloadState, true);
                }
            }
        };
        this.E = "";
        Lazy<MusicLuckyTimerServiceWrapperImpl> lazy = MusicLuckyTimerServiceWrapperImpl.LIZIZ;
        this.F = C12Y4.LIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new DebounceOnClickListener() { // from class: com.ss.android.ugc.aweme.dsp.luna.LunaDownloadButton.2
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                LunaDownloadButton lunaDownloadButton = LunaDownloadButton.this;
                if (lunaDownloadButton.G) {
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(lunaDownloadButton, R.id._1tw_res_0x7f0ab4e3)).setText(LunaDownloadButton.this.E);
                }
                LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
                boolean z = true;
                LunaDownloadUtils.LJIJI(true);
                LunaDownloadButton lunaDownloadButton2 = LunaDownloadButton.this;
                InterfaceC19814112Xo interfaceC19814112Xo = lunaDownloadButton2.A;
                if (interfaceC19814112Xo != null) {
                    interfaceC19814112Xo.LIZIZ(lunaDownloadButton2.n);
                }
                int i = C19814212Xp.LIZ[LunaDownloadButton.this.n.ordinal()];
                if (i != 1 && i != 2 && i != 3) {
                    if (i != 4) {
                        LunaDownloadButton lunaDownloadButton3 = LunaDownloadButton.this;
                        if (lunaDownloadButton3.C) {
                            lunaDownloadButton3.LJIILL();
                        }
                    } else {
                        InterfaceC19814112Xo interfaceC19814112Xo2 = LunaDownloadButton.this.A;
                        if (interfaceC19814112Xo2 != null) {
                            interfaceC19814112Xo2.LIZJ();
                        }
                    }
                } else {
                    LunaDownloadButton lunaDownloadButton4 = LunaDownloadButton.this;
                    InterfaceC19814112Xo interfaceC19814112Xo3 = lunaDownloadButton4.A;
                    if (interfaceC19814112Xo3 != null) {
                        if (lunaDownloadButton4.n != ILunaDownloadButton.DownloadState.READY) {
                            z = false;
                        }
                        interfaceC19814112Xo3.LJFF(new ALambdaS870S0100000_39(lunaDownloadButton4, 491), z);
                    }
                }
                Function1<? super View, Unit> function1 = LunaDownloadButton.this.D;
                if (function1 != null) {
                    function1.invoke(view);
                }
                InterfaceC19814112Xo interfaceC19814112Xo4 = LunaDownloadButton.this.A;
                if (interfaceC19814112Xo4 != null) {
                    interfaceC19814112Xo4.LIZLLL();
                }
            }
        });
    }

    public final ILunaDownloadButton.DownloadState LJIIJ(ILunaDownloadButton.DownloadState downloadState, boolean z) {
        boolean z2 = false;
        if (LJIIZILJ() && !z) {
            ILunaDownloadButton.DownloadState downloadState2 = this.n;
            Intrinsics.checkNotNullParameter(downloadState2, "<this>");
            int i = C19814912Xw.LIZIZ[downloadState2.ordinal()];
            if (i != 4 && i != 9 && i != 10) {
                z2 = true;
            }
        }
        if (GuideUseLunaUtils.LJIL(z2)) {
            int i2 = C19814712Xu.LIZ[downloadState.ordinal()];
            if (i2 != 1 && i2 != 4 && i2 != 6 && i2 != 7) {
                if (i2 != 10 && i2 != 11) {
                    return null;
                }
                return LJ(ILunaDownloadButton.DownloadState.GUIDE_TO_LUNA, null);
            }
            return LJ(ILunaDownloadButton.DownloadState.GUIDE_TO_LUNA, null);
        }
        switch (C19814712Xu.LIZ[downloadState.ordinal()]) {
            case 10:
            case 11:
                String str = C12P2.LIZ;
                if (C12P2.LIZLLL() != null) {
                    return null;
                }
                return LJ(ILunaDownloadButton.DownloadState.READY, null);
            case 12:
                return LJ(LJIILIIL(), null);
            default:
                return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton
    public final ILunaDownloadButton.DownloadState LJ(ILunaDownloadButton.DownloadState downloadState, C12PF c12pf) {
        String str;
        Integer num;
        Pair pair;
        Float f;
        String strRelease;
        String str2;
        HashMap<String, String> map;
        ILunaDownloadButton.DownloadState state = downloadState;
        Intrinsics.checkNotNullParameter(state, "state");
        LunaDownloadButton lunaDownloadButton = this;
        C2196311Aqo c2196311Aqo = lunaDownloadButton.q;
        String str3 = "";
        if (c2196311Aqo == null || (map = c2196311Aqo.LJIIIZ) == null || (str = map.get("scene_name")) == null) {
            str = "";
        }
        lunaDownloadButton.G = Intrinsics.areEqual(str, ShowFeedDiversionBottomBarScene.EXCITATION.getValue());
        int i = 0;
        ILunaDownloadButton.DownloadState downloadStateLJIIJ = lunaDownloadButton.LJIIJ(state, false);
        if (downloadStateLJIIJ != null) {
            return downloadStateLJIIJ;
        }
        int[] iArr = C19814712Xu.LIZ;
        float fFloatValue = 0.0f;
        switch (iArr[state.ordinal()]) {
            case 1:
                lunaDownloadButton.LJIJ(state, true, false, !GuideUseLunaUtils.LJIL(false), lunaDownloadButton.d, null);
                break;
            case 2:
                lunaDownloadButton.LJIJ(state, true, false, !GuideUseLunaUtils.LJIL(false), lunaDownloadButton.d, new ALambdaS923S0100000_39(lunaDownloadButton, 466));
                break;
            case 3:
                if (GuideUseLunaUtils.LJIL(false)) {
                    str2 = lunaDownloadButton.e;
                } else {
                    str2 = lunaDownloadButton.d;
                }
                ALambdaS923S0100000_39 aLambdaS923S0100000_39 = new ALambdaS923S0100000_39(lunaDownloadButton, 467);
                lunaDownloadButton = lunaDownloadButton;
                state = state;
                i = 0;
                lunaDownloadButton.LJIJ(state, true, false, false, str2, aLambdaS923S0100000_39);
                break;
            case 4:
                lunaDownloadButton.LJIJ(state, true, false, !GuideUseLunaUtils.LJIL(false), lunaDownloadButton.d, new ALambdaS923S0100000_39(lunaDownloadButton, 468));
                break;
            case 5:
                if (lunaDownloadButton.LJIIZILJ()) {
                    LunaDownloadPauseDialog lunaDownloadPauseDialog = lunaDownloadButton.B;
                    if (lunaDownloadPauseDialog != null) {
                        lunaDownloadPauseDialog.updateProgress(lunaDownloadButton.f9593t, C12P2.LJ(null, 3).LIZIZ);
                    }
                    float f2 = lunaDownloadButton.f9593t;
                    String strLIZLLL = C1766660vxt.LIZ().LIZLLL();
                    if (f2 > lunaDownloadButton.u) {
                        strRelease = "点击继续安装";
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strLIZLLL);
                        sb.append(' ');
                        Lazy lazy = FakeProgressHandler.LIZ;
                        sb.append(FakeProgressHandler.LIZ(lunaDownloadButton.f9593t));
                        sb.append('%');
                        strRelease = StringBuilderCache.release(sb);
                    }
                } else {
                    strRelease = "继续下载";
                }
                lunaDownloadButton.LJIJ(state, C1766660vxt.LIZ().LIZJ(), false, !GuideUseLunaUtils.LJIL(false), strRelease, new ALambdaS923S0100000_39(lunaDownloadButton, 469));
                break;
            case 6:
                lunaDownloadButton.LJIJ(state, true, false, !GuideUseLunaUtils.LJIL(false), "下载失败，请重试", new ALambdaS923S0100000_39(lunaDownloadButton, 470));
                break;
            case 7:
                ILunaDownloadButton.DownloadState downloadStateLJIILIIL = lunaDownloadButton.LJIILIIL();
                if (downloadStateLJIILIIL == ILunaDownloadButton.DownloadState.RESUME_AND_NEW_DIALOG) {
                    lunaDownloadButton.LJIJ(state, true, false, !GuideUseLunaUtils.LJIL(false), lunaDownloadButton.d, new ALambdaS923S0100000_39(lunaDownloadButton, 471));
                    break;
                } else {
                    lunaDownloadButton.LIZLLL();
                    if (downloadStateLJIILIIL == ILunaDownloadButton.DownloadState.PAUSE) {
                        Lazy lazy2 = FakeProgressHandler.LIZ;
                        String str4 = C12P2.LIZ;
                        DownloadInfo downloadInfoLIZLLL = C12P2.LIZLLL();
                        if (downloadInfoLIZLLL != null) {
                            fFloatValue = downloadInfoLIZLLL.getDownloadProcess();
                        }
                        lunaDownloadButton.f9593t = FakeProgressHandler.LIZIZ(fFloatValue);
                    }
                    return lunaDownloadButton.LJ(downloadStateLJIILIIL, null);
                }
            case 8:
                if (c12pf != null && (f = c12pf.LIZ) != null) {
                    fFloatValue = f.floatValue();
                }
                lunaDownloadButton.f9593t = fFloatValue;
                if (c12pf != null) {
                    num = c12pf.LIZIZ;
                } else {
                    num = null;
                }
                LunaDownloadPauseDialog lunaDownloadPauseDialog2 = lunaDownloadButton.B;
                if (lunaDownloadPauseDialog2 != null) {
                    lunaDownloadPauseDialog2.updateProgress(lunaDownloadButton.f9593t, num);
                }
                float f3 = lunaDownloadButton.f9593t;
                String strLJ = C1766660vxt.LIZ().LJ();
                if (f3 > lunaDownloadButton.u) {
                    pair = new Pair(Boolean.FALSE, "下载完成，安装准备中");
                } else {
                    Boolean bool = Boolean.FALSE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strLJ);
                    sb2.append(' ');
                    Lazy lazy3 = FakeProgressHandler.LIZ;
                    sb2.append(FakeProgressHandler.LIZ(lunaDownloadButton.f9593t));
                    sb2.append('%');
                    pair = new Pair(bool, StringBuilderCache.release(sb2));
                }
                lunaDownloadButton.LJIJ(state, false, ((Boolean) pair.getFirst()).booleanValue(), !GuideUseLunaUtils.LJIL(false), (String) pair.getSecond(), new ALambdaS512S0200000_39(lunaDownloadButton, num, 175));
                break;
            case 9:
                lunaDownloadButton.setVisibility(8);
                break;
            case 10:
                lunaDownloadButton.LJIJ(state, false, false, !GuideUseLunaUtils.LJIL(false), "正在安装中", null);
                InterfaceC19814112Xo interfaceC19814112Xo = lunaDownloadButton.A;
                if (interfaceC19814112Xo != null) {
                    interfaceC19814112Xo.LJ();
                }
                InterfaceC19814112Xo interfaceC19814112Xo2 = lunaDownloadButton.A;
                if (interfaceC19814112Xo2 != null) {
                    interfaceC19814112Xo2.LIZ(new ALambdaS870S0100000_39(lunaDownloadButton, 496));
                    break;
                }
                break;
            case 11:
                boolean z = !GuideUseLunaUtils.LJIL(false);
                String strLIZIZ = C12PE.LIZ().LIZIZ();
                if (strLIZIZ != null) {
                    str3 = strLIZIZ;
                }
                lunaDownloadButton.LJIJ(state, true, false, z, str3, new ALambdaS923S0100000_39(lunaDownloadButton, 464));
                break;
            case 12:
                lunaDownloadButton.LJIJ(state, true, false, !GuideUseLunaUtils.LJIL(false), lunaDownloadButton.e, new ALambdaS923S0100000_39(lunaDownloadButton, 465));
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (state == ILunaDownloadButton.DownloadState.IN_PROGRESS) {
            lunaDownloadButton.setBackground(null);
        } else {
            lunaDownloadButton.setBackground(lunaDownloadButton.f9592m);
        }
        if (new MusicABTest().getWillUpdateDownloadCompliance() && lunaDownloadButton.n != state) {
            int i2 = iArr[state.ordinal()];
            if (i2 != 5 && i2 != 6 && i2 != 8) {
                ViewGroup viewGroup = lunaDownloadButton.r;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
            } else {
                ViewGroup viewGroup2 = lunaDownloadButton.r;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(i);
                }
            }
        }
        lunaDownloadButton.invalidate();
        lunaDownloadButton.n = state;
        return state;
    }

    public final void LJIILLIIL(String str, String str2, String str3) {
        C2196311Aqo c2196311AqoLIZ;
        C2196311Aqo c2196311Aqo = this.q;
        if (c2196311Aqo != null) {
            c2196311AqoLIZ = C2196311Aqo.LIZ(c2196311Aqo);
            C2196321Aqp c2196321Aqp = c2196311AqoLIZ.LIZ;
            if (c2196321Aqp != null) {
                c2196321Aqp.LJIIJ = str3;
            }
        } else {
            c2196311AqoLIZ = null;
        }
        MusicLoggerUtil.LJIJJ(c2196311AqoLIZ, str, str2);
    }

    public static void LJIIIZ(ViewGroup viewGroup, C2197771AtA c2197771AtA, Function0 function0) {
        String str;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2oe_res_0x7f0aba52);
            if (textView != null) {
                if (c2197771AtA == null || (str = c2197771AtA.LIZ) == null) {
                    str = "抖音内听";
                }
                textView.setText(str);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS16S0200000_2(viewGroup, function0, 451));
        }
    }

    public final void LJIILJJIL(boolean z, DownloadFallbackReason reason, DownloadInfo downloadInfo) {
        LunaDownloadUtils.LIZ.LJIILJJIL(this.k);
        Function0<Unit> function0 = this.z;
        if (function0 != null) {
            function0.invoke();
        }
        Intrinsics.checkNotNullParameter(reason, "reason");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("issue_name", "jump_market");
        eventMapBuilderNewBuilder.appendParam("market_result", String.valueOf(z ? 1 : 0));
        eventMapBuilderNewBuilder.appendParam("market_reason", reason.getValue());
        if (downloadInfo != null) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            C12OC.LIZLLL(downloadInfo, eventMapBuilderNewBuilder);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("custom_download_issue", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.download.DownloadLogUtils", "com.ss.android.ugc.aweme.dsp.download.DownloadLogUtils", "logOnJumpToMarket", "(ZLcom/ss/android/ugc/aweme/dsp/download/DownloadFallbackReason;Lcom/ss/android/socialbase/downloader/model/DownloadInfo;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton
    public final void LJII(ILunaDownloadButton.GuideSceneStyle style, C12Y1 c12y1, C2196411Aqy c2196411Aqy, Boolean bool) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(style, "style");
        View view = null;
        switch (C19814712Xu.LIZIZ[style.ordinal()]) {
            case 1:
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d23fe, this, false);
                this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._16p_res_0x7f0ab6e4);
                this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mv9);
                this.i = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.p84);
                this.f9592m = ResourcesCompat.getDrawable(getResources(), R.drawable.__res_0x7f084504, null);
                view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                break;
            case 2:
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d23fb, this, false);
                this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._16m_res_0x7f0ab6e1);
                this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mv6);
                this.i = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.p81);
                this.f9592m = ResourcesCompat.getDrawable(getResources(), R.color.__res_0x7f060535, null);
                TextView textView = this.c;
                if (textView != null) {
                    textView.setTextColor(C1900440zRf.LIZ(R.color.__res_0x7f0601ae, null));
                }
                LottieAnimationView lottieAnimationView = this.i;
                if (lottieAnimationView != null) {
                    lottieAnimationView.setAnimation("download_btn_loading_black.json");
                }
                view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                break;
            case 3:
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d23fb, this, false);
                this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._16m_res_0x7f0ab6e1);
                this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mv6);
                this.i = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.p81);
                this.f9592m = ResourcesCompat.getDrawable(getResources(), R.drawable.__res_0x7f084513, null);
                view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                break;
            case 4:
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d23fc, this, false);
                this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._16n_res_0x7f0ab6e2);
                this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mv7);
                this.i = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.p82);
                this.f9592m = ResourcesCompat.getDrawable(getResources(), R.drawable.__res_0x7f080b8e, null);
                view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                break;
            case 5:
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d23fd, this, false);
                this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._16o_res_0x7f0ab6e3);
                this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mv8);
                this.i = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.p83);
                this.f9592m = ResourcesCompat.getDrawable(getResources(), R.drawable.__res_0x7f084518, null);
                view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                break;
            case 6:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d23ff, this, false);
                this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id._16q_res_0x7f0ab6e5);
                this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.mv__res_0x7f0a56ac);
                this.i = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.p85);
                if (c2196411Aqy != null && c2196411Aqy.LIZ) {
                    this.f9592m = new ColorDrawable(ResourcesCompat.getColor(getContext().getResources(), R.color.__res_0x7f061292, null));
                } else {
                    this.f9592m = getBottomBarBGDrawable();
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2400, this, true);
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id.yb6);
                if (textView2 != null) {
                    String strLIZ = ((C12YE) MiniOptConfig.LIZIZ.getValue()).LIZ();
                    if (strLIZ == null) {
                        strLIZ = "抖音官方音乐APP";
                    }
                    textView2.setText(strLIZ);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id.j_n_res_0x7f0a45e0);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id.j_m_res_0x7f0a45df);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                C1900440zRf.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, R.id.dol);
                TextView textView3 = this.c;
                if (textView3 != null) {
                    ((HashSet) this.w).add(textView3);
                    textView3.addTextChangedListener(new TextWatcher() { // from class: X.12Xv
                        @Override // android.text.TextWatcher
                        public final void afterTextChanged(Editable editable) {
                        }

                        @Override // android.text.TextWatcher
                        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                        }

                        @Override // android.text.TextWatcher
                        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                            String strValueOf;
                            String str;
                            HashMap<String, String> map;
                            LunaDownloadButton lunaDownloadButton = this.a;
                            View view2 = lunaDownloadButton.v;
                            if (view2 != null) {
                                String strValueOf2 = String.valueOf(charSequence);
                                if (Intrinsics.areEqual(strValueOf2, lunaDownloadButton.d)) {
                                    strValueOf = lunaDownloadButton.f;
                                } else if (Intrinsics.areEqual(strValueOf2, lunaDownloadButton.e)) {
                                    strValueOf = lunaDownloadButton.g;
                                } else {
                                    strValueOf = String.valueOf(charSequence);
                                }
                                lunaDownloadButton.E = strValueOf;
                                if (lunaDownloadButton.G) {
                                    C2196311Aqo c2196311Aqo = lunaDownloadButton.q;
                                    if (c2196311Aqo == null || (map = c2196311Aqo.LJIIIZ) == null || (str = map.get("scene_name")) == null) {
                                        str = "";
                                    }
                                    if (C12YL.LIZ(str)) {
                                        if (!C12YL.LIZ) {
                                            Context context = lunaDownloadButton.getContext();
                                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                            SpannableString spannableStringLIZIZ = C12YL.LIZIZ(context);
                                            if (!Intrinsics.areEqual(spannableStringLIZIZ.toString(), String.valueOf(strValueOf))) {
                                                TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(lunaDownloadButton, R.id.tv_button);
                                                if (textView4 != null) {
                                                    textView4.setText(spannableStringLIZIZ);
                                                }
                                                C12YL.LIZIZ = true;
                                                MusicLoggerUtil.LJJIJL(lunaDownloadButton.q);
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                    TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(lunaDownloadButton, R.id.tv_button);
                                    if (textView5 != null) {
                                        textView5.setText(strValueOf);
                                    }
                                    TextView textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(lunaDownloadButton, R.id.tv_button_2);
                                    if (textView6 == null) {
                                        return;
                                    }
                                    textView6.setText(strValueOf);
                                    return;
                                }
                                TextView textView7 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.tv_button);
                                if (textView7 != null) {
                                    textView7.setText(lunaDownloadButton.E);
                                }
                                TextView textView8 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.tv_button_2);
                                if (textView8 == null) {
                                    return;
                                }
                                textView8.setText(lunaDownloadButton.E);
                            }
                        }
                    });
                }
                ImageView imageView = this.h;
                if (imageView != null) {
                    ((HashSet) this.w).add(imageView);
                }
                LottieAnimationView lottieAnimationView2 = this.i;
                if (lottieAnimationView2 != null) {
                    ((HashSet) this.w).add(lottieAnimationView2);
                }
                view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
                break;
        }
        if (c12y1 != null) {
            this.d = c12y1.LIZIZ;
            this.e = c12y1.LIZ;
            String str = c12y1.LIZLLL;
            if (str != null) {
                this.f = str;
            }
            String str2 = c12y1.LIZJ;
            if (str2 != null) {
                this.g = str2;
            }
        }
        if (bool != null) {
            this.x = bool.booleanValue();
        }
        if (view != null) {
            setGravity(17);
            ViewExtensionsKt.LJIIIZ(view);
        }
        ImageView imageView2 = this.h;
        if (imageView2 != null) {
            ViewExtensionsKt.LJIIIZ(imageView2);
        }
        TextView textView4 = this.c;
        if (textView4 != null) {
            ViewExtensionsKt.LJIIIZ(textView4);
        }
        LottieAnimationView lottieAnimationView3 = this.i;
        if (lottieAnimationView3 != null) {
            ViewExtensionsKt.LJIIIZ(lottieAnimationView3);
        }
        ImageView imageView3 = this.h;
        if (imageView3 != null) {
            addView(imageView3);
        }
        TextView textView5 = this.c;
        if (textView5 != null) {
            addView(textView5);
        }
        LottieAnimationView lottieAnimationView4 = this.i;
        if (lottieAnimationView4 != null) {
            addView(lottieAnimationView4);
        }
        this.j = style;
    }

    public final void LJIJ(ILunaDownloadButton.DownloadState downloadState, boolean z, boolean z2, boolean z3, String str, Function1<? super View, Unit> function1) {
        boolean z4;
        if (z && this.j != ILunaDownloadButton.GuideSceneStyle.ANCHOR_PLAYLIST_WITH_UPLOAD) {
            ImageView imageView = this.h;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
        } else {
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
        if (z2) {
            LottieAnimationView lottieAnimationView = this.i;
            if (lottieAnimationView != null && lottieAnimationView.getVisibility() == 8) {
                LottieAnimationView lottieAnimationView2 = this.i;
                if (lottieAnimationView2 != null) {
                    lottieAnimationView2.setVisibility(0);
                }
                LottieAnimationView lottieAnimationView3 = this.i;
                if (lottieAnimationView3 != null) {
                    lottieAnimationView3.playAnimation();
                }
            }
        } else {
            LottieAnimationView lottieAnimationView4 = this.i;
            if (lottieAnimationView4 != null) {
                lottieAnimationView4.setVisibility(8);
            }
            LottieAnimationView lottieAnimationView5 = this.i;
            if (lottieAnimationView5 != null) {
                lottieAnimationView5.pauseAnimation();
            }
        }
        if (this.j == ILunaDownloadButton.GuideSceneStyle.ARTIST_DIALOG) {
            C2196061AqP c2196061AqPLJFF = DspMusicSettings.LJIIJ().LJFF();
            if (Intrinsics.areEqual(str, this.d)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("%s");
                sb.append(c2196061AqPLJFF.LJIIL());
                LJIJI(StringBuilderCache.release(sb), true);
            } else if (Intrinsics.areEqual(str, this.e)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("%s");
                sb2.append(c2196061AqPLJFF.LJIILIIL());
                LJIJI(StringBuilderCache.release(sb2), true);
            } else {
                TextView textView = this.c;
                if (textView != null) {
                    textView.setText(str);
                }
                LJIJI(null, false);
            }
        } else {
            TextView textView2 = this.c;
            if (textView2 != null) {
                textView2.setText(str);
            }
            LJIJI(null, false);
        }
        this.C = z3;
        this.D = function1;
        TextView textView3 = this.c;
        if (textView3 != null) {
            if (textView3.getText() != null) {
                z4 = true;
            } else {
                z4 = false;
            }
            C1900440zRf.LJIIIIZZ(textView3, z4);
        }
        if (this.j == ILunaDownloadButton.GuideSceneStyle.MINI_BOTTOM_BAR) {
            int i = C19814712Xu.LIZ[downloadState.ordinal()];
            if (i != 1 && i != 2 && i != 3 && i != 4 && i != 7 && i != 11 && i != 12) {
                View view = this.v;
                if (view != null) {
                    view.setVisibility(8);
                    return;
                }
                return;
            }
            View view2 = this.v;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            Iterator it = ((HashSet) this.w).iterator();
            while (it.hasNext()) {
                ((View) it.next()).setVisibility(8);
            }
        }
    }
}
