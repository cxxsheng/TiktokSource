package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui;

import X.AbstractC1316980kGb;
import X.C020P;
import X.C0BNK;
import X.C1315910kEs;
import X.C1316930kGW;
import X.C1317010kGe;
import X.C1317020kGf;
import X.C1317080kGl;
import X.C1317190kGw;
import X.C1317600kHb;
import X.C18BD;
import X.C411950Fyo;
import X.C509080Jr5;
import X.C807920Vfv;
import X.C819790Vz4;
import X.C858660XfZ;
import X.InterfaceC1315890kEq;
import Y.AConsumerS115S0100000_28;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindEvent;
import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.RemindType;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.api.GetGuardianStatusApi;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.CertificationFragment;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.TeenAntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.utils.Platform;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.AddictionBlockLogEvent;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.AddictionBlockStrategy;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.AddictionBlockText;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.Certification;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.ComplianceSetting;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.text.SimpleDateFormat;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS54S0100100_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public final class CertificationFragment extends AbstractC1316980kGb {
    public static final /* synthetic */ int v = 0;
    public SmartImageView d;
    public DmtTextView e;
    public DmtTextView f;
    public DmtTextView g;
    public boolean h;
    public DmtTextView j;
    public RemindEvent l;

    /* renamed from: m, reason: collision with root package name */
    public C0BNK f9240m;
    public long n;
    public boolean p;
    public ComplianceSetting r;
    public AddictionBlockStrategy s;

    /* renamed from: t, reason: collision with root package name */
    public final CompositeDisposable f9241t;
    public final int u;
    public Map<Integer, View> c = new LinkedHashMap();
    public String k = "";
    public final long o = TimeUnit.MILLISECONDS.toMillis(1000);
    public final long q = vV();

    @Override // X.AbstractC1316980kGb, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/antiaddiction/ui/CertificationFragment";
    }

    @Override // X.AbstractC1316980kGb, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CertificationFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C0BNK c0bnk = this.f9240m;
        if (c0bnk != null) {
            c0bnk.cancel();
        }
        this.f9241t.dispose();
        EventBusWrapper.unregister(this);
    }

    public final long vV() {
        TeenAntiAddictionNoticeComponent.a.getClass();
        ITeenModeService iTeenModeService = (ITeenModeService) TeenAntiAddictionNoticeComponent.l.getValue();
        if (iTeenModeService != null) {
            return iTeenModeService.getServerTime();
        }
        return SystemClock.elapsedRealtime();
    }

    @Override // X.AbstractC1316980kGb, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        long jConvert = TimeUnit.SECONDS.convert(vV() - this.q, TimeUnit.MILLISECONDS);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("duration", String.valueOf(jConvert));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("verify_layer_stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.CertificationFragment", "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.CertificationFragment", "onPause", "()V", "0");
    }

    public CertificationFragment() {
        AddictionBlockStrategy addictionBlockStrategyLIZ;
        String curUserId;
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        ComplianceManager.LIZJ.getClass();
        this.r = C819790Vz4.LIZ();
        TeenAntiAddictionNoticeComponent.a.getClass();
        IAccountUserService iAccountUserServiceLIZIZ = TeenAntiAddictionNoticeComponent.LIZIZ();
        if (iAccountUserServiceLIZIZ != null && (curUserId = iAccountUserServiceLIZIZ.getCurUserId()) != null) {
            addictionBlockStrategyLIZ = new C1317080kGl(curUserId).LIZ();
        } else {
            addictionBlockStrategyLIZ = null;
        }
        this.s = addictionBlockStrategyLIZ;
        this.f9241t = new CompositeDisposable();
        this.u = R.string.__res_0x7f11b5b5;
    }

    public final void AV() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.LayoutParams layoutParams4;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        ViewGroup.MarginLayoutParams marginLayoutParams4;
        ViewGroup.MarginLayoutParams marginLayoutParams5;
        int fullScreenHeight = ScreenUtils.getFullScreenHeight(getActivity());
        DmtTextView dmtTextView = this.j;
        ViewGroup.LayoutParams layoutParams5 = null;
        if (dmtTextView != null) {
            layoutParams = dmtTextView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams5 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams5.topMargin = (int) (fullScreenHeight * 0.04d);
        }
        DmtTextView dmtTextView2 = this.e;
        if (dmtTextView2 != null) {
            layoutParams2 = dmtTextView2.getLayoutParams();
        } else {
            layoutParams2 = null;
        }
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = (int) (fullScreenHeight * 0.02d);
        }
        DmtTextView dmtTextView3 = this.g;
        if (dmtTextView3 != null) {
            layoutParams3 = dmtTextView3.getLayoutParams();
        } else {
            layoutParams3 = null;
        }
        if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3;
        } else {
            marginLayoutParams2 = null;
        }
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.bottomMargin = (int) (fullScreenHeight * 0.08d);
        }
        DmtTextView dmtTextView4 = this.f;
        if (dmtTextView4 != null) {
            layoutParams4 = dmtTextView4.getLayoutParams();
        } else {
            layoutParams4 = null;
        }
        if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
            marginLayoutParams4.bottomMargin = (int) (fullScreenHeight * 0.02d);
        }
        SmartImageView smartImageView = this.d;
        if (smartImageView != null) {
            layoutParams5 = smartImageView.getLayoutParams();
        }
        if ((layoutParams5 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams5) != null) {
            marginLayoutParams3.topMargin = (int) (fullScreenHeight * 0.08d);
            if (marginLayoutParams3 != null) {
                marginLayoutParams3.height = (int) (fullScreenHeight * 0.36d);
                marginLayoutParams3.width = (int) (fullScreenHeight * 0.36d);
            }
        }
        View view = getView();
        if (view != null) {
            view.requestLayout();
        }
    }

    @Override // X.AbstractC1316980kGb, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        TeenAntiAddictionNoticeComponent.a.getClass();
        TeenAntiAddictionNoticeComponent.j = false;
        RemindEvent remindEvent = this.l;
        if (remindEvent != null && remindEvent.LJIIIZ() == 7) {
            return;
        }
        if (this.h) {
            C020P.LIZ("CertificationFragment onResume");
            C020P.LIZ("CertificationFragment requestVerifiedAge");
            ComplianceManager complianceManager = ComplianceManager.LIZ;
            ComplianceManager.LIZJ(new C858660XfZ(TokenEnum.CERTIFICATION_PAGE_VERIFY_AGE).LIZJ(), new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.CertificationFragment$requestVerifiedAge$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            }, new InterfaceC1315890kEq() { // from class: X.0kGa
                @Override // X.InterfaceC1315890kEq
                public final void onFinished() {
                    boolean z;
                    String imprId;
                    Certification certification;
                    Integer numValueOf;
                    LogPbBean logPb;
                    Certification certification2;
                    CertificationFragment certificationFragment = this.LIZ;
                    ComplianceManager complianceManager2 = ComplianceManager.LIZ;
                    ComplianceManager.LIZJ.getClass();
                    certificationFragment.r = C819790Vz4.LIZ();
                    ComplianceSetting complianceSetting = this.LIZ.r;
                    if (complianceSetting != null && (certification2 = complianceSetting.getCertification()) != null && certification2.isVerified()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        DmtToast.makeNeutralToast(this.LIZ.getContext(), "认证未完成/失败", 0);
                        ALog.i("CertificationFragment", "verification failed");
                        return;
                    }
                    ALog.i("CertificationFragment", "request success: get latest data");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("request success, log_pb:");
                    ComplianceSetting complianceSetting2 = this.LIZ.r;
                    if (complianceSetting2 != null && (logPb = complianceSetting2.getLogPb()) != null) {
                        imprId = logPb.getImprId();
                    } else {
                        imprId = null;
                    }
                    sb.append(imprId);
                    ALog.i("CertificationFragment", StringBuilderCache.release(sb));
                    C1317600kHb c1317600kHb = new C1317600kHb(this.LIZ.k);
                    ComplianceSetting complianceSetting3 = this.LIZ.r;
                    if (complianceSetting3 != null && (certification = complianceSetting3.getCertification()) != null && (numValueOf = Integer.valueOf(certification.getAgeBracket())) != null) {
                        if (numValueOf.intValue() == 1) {
                            ALog.i("CertificationFragment", "cert type is KID");
                            RemindEvent remindEvent2 = this.LIZ.l;
                            if (remindEvent2 != null) {
                                c1317600kHb.LJIIJ(remindEvent2);
                                c1317600kHb.LJIIL(null);
                            }
                            this.LIZ.xV(0);
                            return;
                        }
                        if (numValueOf != null) {
                            if (numValueOf.intValue() == 2) {
                                ALog.i("CertificationFragment", "cert type is Teen");
                                AddictionBlockStrategy addictionBlockStrategy = this.LIZ.s;
                                if (addictionBlockStrategy != null) {
                                    addictionBlockStrategy.setBlockStatus(false);
                                }
                                this.LIZ.xV(1);
                                this.LIZ.Ud1(false);
                                return;
                            }
                            if (numValueOf.intValue() == 3) {
                                ALog.i("CertificationFragment", "cert type is ADULT");
                                AddictionBlockStrategy addictionBlockStrategy2 = this.LIZ.s;
                                if (addictionBlockStrategy2 != null) {
                                    addictionBlockStrategy2.setBlockStatus(false);
                                }
                                this.LIZ.xV(2);
                                this.LIZ.Ud1(false);
                                return;
                            }
                        }
                    }
                    ALog.i("CertificationFragment", "undefined");
                }
            });
            this.h = false;
            return;
        }
        if (!this.p) {
            return;
        }
        String webcastCertId = C807920Vfv.LIZ.LIZ("webcast_cert_id", "");
        ALog.i("CertificationFragment", "start guard verify");
        GetGuardianStatusApi getGuardianStatusApi = C411950Fyo.LIZ;
        Intrinsics.checkNotNull(webcastCertId);
        Intrinsics.checkNotNullParameter(webcastCertId, "webcastCertId");
        Observable<BaseResponse> observableObserveOn = C411950Fyo.LIZ.getGuardianStatus(webcastCertId).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        this.f9241t.add(observableObserveOn.subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 67), 26), new AConsumerS115S0100000_28((Function1) new ALambdaS912S0100000_28(this, 68), 26)));
        this.p = false;
    }

    public final void BV() {
        String imageUrl;
        boolean z;
        AddictionBlockText text;
        String blockTitle;
        AddictionBlockText text2;
        AddictionBlockText text3;
        String blockContent;
        String blockContent2;
        AddictionBlockText text4;
        AddictionBlockText text5;
        String imageUrl2;
        AddictionBlockText text6;
        RemindEvent remindEvent = this.l;
        if (remindEvent != null) {
            AddictionBlockStrategy addictionBlockStrategy = this.s;
            String blockTitle2 = null;
            if (addictionBlockStrategy != null && (text6 = addictionBlockStrategy.getText()) != null) {
                imageUrl = text6.getImageUrl();
            } else {
                imageUrl = null;
            }
            if (imageUrl != null && imageUrl.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                AddictionBlockStrategy addictionBlockStrategy2 = this.s;
                if (addictionBlockStrategy2 != null && (text5 = addictionBlockStrategy2.getText()) != null && (imageUrl2 = text5.getImageUrl()) != null) {
                    Platform platform = Platform.LIZ;
                    long jVV = vV();
                    platform.getClass();
                    if (Platform.LIZJ(jVV, remindEvent)) {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(imageUrl2);
                        lightenImageRequestBuilderLoad.into(this.d);
                        lightenImageRequestBuilderLoad.LJIJI = R.drawable.__res_0x7f081628;
                        lightenImageRequestBuilderLoad.display();
                    } else {
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(imageUrl2);
                        lightenImageRequestBuilderLoad2.into(this.d);
                        lightenImageRequestBuilderLoad2.LJIJI = R.drawable.__res_0x7f081623;
                        lightenImageRequestBuilderLoad2.display();
                    }
                }
            } else {
                Platform platform2 = Platform.LIZ;
                long jVV2 = vV();
                platform2.getClass();
                if (Platform.LIZJ(jVV2, remindEvent)) {
                    SmartImageView smartImageView = this.d;
                    if (smartImageView != null) {
                        smartImageView.setImageResource(R.drawable.__res_0x7f081628);
                    }
                } else {
                    SmartImageView smartImageView2 = this.d;
                    if (smartImageView2 != null) {
                        smartImageView2.setImageResource(R.drawable.__res_0x7f081623);
                    }
                }
            }
            AddictionBlockStrategy addictionBlockStrategy3 = this.s;
            if (addictionBlockStrategy3 != null && (text3 = addictionBlockStrategy3.getText()) != null && (blockContent = text3.getBlockContent()) != null && blockContent.length() != 0) {
                DmtTextView dmtTextView = this.e;
                if (dmtTextView != null) {
                    AddictionBlockStrategy addictionBlockStrategy4 = this.s;
                    if (addictionBlockStrategy4 != null && (text4 = addictionBlockStrategy4.getText()) != null) {
                        blockContent2 = text4.getBlockContent();
                    } else {
                        blockContent2 = null;
                    }
                    dmtTextView.setText(blockContent2);
                }
            } else {
                DmtTextView dmtTextView2 = this.e;
                if (dmtTextView2 != null) {
                    dmtTextView2.setText(getString(R.string.__res_0x7f111e42));
                }
            }
            AddictionBlockStrategy addictionBlockStrategy5 = this.s;
            if (addictionBlockStrategy5 != null && (text = addictionBlockStrategy5.getText()) != null && (blockTitle = text.getBlockTitle()) != null && blockTitle.length() != 0) {
                DmtTextView dmtTextView3 = this.j;
                if (dmtTextView3 != null) {
                    AddictionBlockStrategy addictionBlockStrategy6 = this.s;
                    if (addictionBlockStrategy6 != null && (text2 = addictionBlockStrategy6.getText()) != null) {
                        blockTitle2 = text2.getBlockTitle();
                    }
                    dmtTextView3.setText(blockTitle2);
                }
            } else {
                DmtTextView dmtTextView4 = this.j;
                if (dmtTextView4 != null) {
                    dmtTextView4.setText(getString(R.string.__res_0x7f111e20));
                }
            }
            DmtTextView dmtTextView5 = this.j;
            if (dmtTextView5 != null) {
                dmtTextView5.setGravity(17);
            }
            DmtTextView dmtTextView6 = this.e;
            if (dmtTextView6 != null) {
                dmtTextView6.setGravity(17);
            }
        }
    }

    @Subscribe
    public final void onGuardianVerified(C18BD guardianVerifyEvent) {
        Intrinsics.checkNotNullParameter(guardianVerifyEvent, "guardianVerifyEvent");
        ALog.i("CertificationFragment", "receive guardian event");
        this.p = true;
    }

    public static String wV(long j) {
        if (j <= 0) {
            return "00:00";
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("H:mm:ss", Locale.CHINESE);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
        String str = simpleDateFormat.format(Long.valueOf(j));
        Intrinsics.checkNotNull(str);
        if (StringsKt__StringsJVMKt.startsWith$default(str, "0:", false, 2, null)) {
            String strSubstring = str.substring(2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return str;
    }

    @Subscribe
    public final void onBlockIsShowing(C1317020kGf blockIsShowingEvent) {
        Intrinsics.checkNotNullParameter(blockIsShowingEvent, "blockIsShowingEvent");
        C020P.LIZ("CertificationFragment onBlockIsShowing");
        C1315910kEs c1315910kEsLIZJ = new C858660XfZ(TokenEnum.CERTIFICATION_PAGE_CHECK_BLOCK_STATE_AT_WARM_START).LIZJ();
        C020P.LIZ("CertificationFragment checkCertificateState");
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        ComplianceManager.LIZ(c1315910kEsLIZJ, new CertificationFragment$checkCertificateState$1());
        AddictionBlockStrategy addictionBlockStrategy = this.s;
        if (addictionBlockStrategy != null && addictionBlockStrategy.getBlockEndTime() * 1000 <= vV()) {
            Ud1(true);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onReceiveBlockStrategy(C1317010kGe receiveBlockStrategyEvent) {
        Intrinsics.checkNotNullParameter(receiveBlockStrategyEvent, "receiveBlockStrategyEvent");
        AddictionBlockStrategy addictionBlockStrategy = receiveBlockStrategyEvent.LIZ;
        this.s = addictionBlockStrategy;
        if (addictionBlockStrategy != null && addictionBlockStrategy.getBlockStatus()) {
            if (this.s != null) {
                zV(r0.getRemainBlockDuration() * 1000);
            }
            BV();
            return;
        }
        Ud1(false);
    }

    public final void zV(long j) {
        C0BNK c0bnk = this.f9240m;
        if (c0bnk != null) {
            c0bnk.cancel();
        }
        C0BNK c0bnk2 = new C0BNK(j, this.o, new ALambdaS859S0100000_28(this, 139));
        this.f9240m = c0bnk2;
        MutableLiveData mutableLiveData = c0bnk2.LIZJ;
        if (mutableLiveData != null) {
            mutableLiveData.observe(this, new C509080Jr5(new ALambdaS54S0100100_28(this, j, 0)));
        }
        C0BNK c0bnk3 = this.f9240m;
        if (c0bnk3 != null) {
            CallbackContextCarrier.captureAndSet(c0bnk3);
            c0bnk3.start();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        RemindEvent remindEvent;
        RelaxReminderConfig relaxReminderConfig;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && (relaxReminderConfig = (RelaxReminderConfig) arguments.getParcelable("key_config")) != null) {
            remindEvent = relaxReminderConfig.b;
        } else {
            remindEvent = null;
        }
        this.l = remindEvent;
        synchronized (this) {
            this.k = C1316930kGW.LIZJ();
        }
        long jVV = vV();
        RemindEvent remindEvent2 = this.l;
        if (remindEvent2 != null) {
            long jLJIIJJI = remindEvent2.LJIIJJI();
            if (1 <= jLJIIJJI && jLJIIJJI <= jVV) {
                C020P.LIZ("CertificationFragment onCreate timeToAlive");
                C1315910kEs c1315910kEsLIZJ = new C858660XfZ(TokenEnum.CERTIFICATION_PAGE_CHECK_BLOCK_TIME_EXPIRE_AT_START).LIZJ();
                C020P.LIZ("CertificationFragment checkCertificateState");
                ComplianceManager complianceManager = ComplianceManager.LIZ;
                ComplianceManager.LIZ(c1315910kEsLIZJ, new CertificationFragment$checkCertificateState$1());
            }
        }
        EventBusWrapper.register(this);
    }

    public final void xV(int i) {
        String scene;
        AddictionBlockLogEvent addictionBlockLogEventLJI;
        AddictionBlockLogEvent addictionBlockLogEventLJI2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        RemindEvent remindEvent = this.l;
        String scene2 = null;
        if (remindEvent != null && (addictionBlockLogEventLJI2 = remindEvent.LJI()) != null) {
            scene = addictionBlockLogEventLJI2.getScene();
        } else {
            scene = null;
        }
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, scene);
        eventMapBuilderNewBuilder.appendParam("disable_method", "verified");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("verify_layer_exit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.CertificationFragment", "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.CertificationFragment", "mobWhenVerified", "(I)V", "0");
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        RemindEvent remindEvent2 = this.l;
        if (remindEvent2 != null && (addictionBlockLogEventLJI = remindEvent2.LJI()) != null) {
            scene2 = addictionBlockLogEventLJI.getScene();
        }
        eventMapBuilderNewBuilder2.appendParam(Scene.SCENE_SERVICE, scene2);
        eventMapBuilderNewBuilder2.appendParam("verified_age_group", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("verify_layer_exit", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.CertificationFragment", "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.CertificationFragment", "mobWhenVerified", "(I)V", "0");
    }

    public final void Ud1(boolean z) {
        String str;
        String scene;
        AddictionBlockLogEvent addictionBlockLogEventLJI;
        if (z) {
            RemindEvent remindEvent = this.l;
            if (remindEvent != null && Integer.valueOf(remindEvent.LJIIIZ()).equals(6)) {
                str = "verify_layer_exit";
            } else {
                str = "guardian_verify_layer_exit";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            RemindEvent remindEvent2 = this.l;
            if (remindEvent2 != null && (addictionBlockLogEventLJI = remindEvent2.LJI()) != null) {
                scene = addictionBlockLogEventLJI.getScene();
            } else {
                scene = null;
            }
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, scene);
            eventMapBuilderNewBuilder.appendParam("action", "break");
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.CertificationFragment", "com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.CertificationFragment", "tryDismiss", "(Z)V", "0");
            ALog.i("CertificationFragment", "Block window dismisses due to count down time. Server time is " + vV() + " ms.");
        }
        ALog.i("CertificationFragment", "this remind event is invalid and replaceEvent is null: cert finish. Server time is " + vV() + " ms.");
        C1317600kHb c1317600kHb = new C1317600kHb(this.k);
        RemindEvent remindEvent3 = this.l;
        if (remindEvent3 != null) {
            c1317600kHb.LJIIJ(remindEvent3);
        }
        c1317600kHb.LJIIL(null);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x017c  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r9, android.os.Bundle r10) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.CertificationFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        StringBuilder sb = StringBuilderCache.get();
        RemindEvent remindEvent = this.l;
        if (remindEvent != null) {
            int iLJIIIZ = remindEvent.LJIIIZ();
            RemindType.Companion.getClass();
            strLIZ = C1317190kGw.LIZ(iLJIIIZ);
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        sb.append(" is created");
        ALog.i("CertificationFragment", StringBuilderCache.release(sb));
        RemindEvent remindEvent2 = this.l;
        if (remindEvent2 != null && remindEvent2.LJIIIZ() == 6) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a5c, viewGroup, false);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0a64, viewGroup, false);
    }
}
