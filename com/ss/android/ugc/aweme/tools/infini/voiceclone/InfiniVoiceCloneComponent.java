package com.ss.android.ugc.aweme.tools.infini.voiceclone;

import X.AbstractC2274651Dts;
import X.C1339120kqJ;
import X.C1382910lyw;
import X.C1765070vvK;
import X.C1898770zOy;
import X.C1DRD;
import X.C1DSG;
import X.C1G59;
import X.C2237931Cbk;
import X.C2237941Cbl;
import X.C382470EsM;
import X.C676260QXt;
import X.C677850Qbc;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C702360Ra3;
import X.C738060SqX;
import X.C765500Tth;
import X.InterfaceC1765060vvJ;
import X.InterfaceC1882870yzK;
import X.InterfaceC428000Gjb;
import X.InterfaceC429780GmT;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import X.InterfaceC731270Sfa;
import Y.ACListenerS256S0200000_29;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS554S0100000_30;
import Y.ACListenerS66S0100000_29;
import Y.AConsumerS135S0100000_48;
import Y.AFunctionS479S0100000_48;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Vibrator;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelSingleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.setting.VoiceCloneReadSampleTextList;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.voiceclone.InfiniVoiceCloneComponent;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEAudioCaptureSettings;
import com.ss.android.vesdk.VEAudioEncodeSettings;
import com.ss.android.vesdk.VEAudioRecorder;
import com.ss.android.vesdk.VEInfo;
import com.ss.android.vesdk.VERTAudioWaveformMgr;
import com.ss.android.vesdk.VEUtils;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.ALambdaS1030S0100000_48;
import kotlin.jvm.internal.ALambdaS128S1200000_48;
import kotlin.jvm.internal.ALambdaS61S0100100_37;
import kotlin.jvm.internal.ALambdaS69S0100100_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes44.dex */
public final class InfiniVoiceCloneComponent extends UISlotComponent<InterfaceC731270Sfa, InfiniVoiceCloneScene, C2237941Cbl, C2237931Cbk> implements InterfaceC680210QfQ, InterfaceC731270Sfa, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] B;
    public final String A;
    public final ObjectContainer a;
    public final CreationData b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C738060SqX f;
    public DuxBasicPanel g;
    public boolean h;
    public int i;
    public VEAudioRecorder j;
    public final VoiceCloneHelper k;
    public Disposable l;

    /* renamed from: m, reason: collision with root package name */
    public String f13601m;
    public String n;
    public String o;
    public Long p;
    public Effect q;
    public int r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public final List<Float> f13602t;
    public boolean u;
    public VoiceClonePreviewMusicPlayer v;
    public final C1765070vvK w;
    public final Lazy x;
    public final Function0<C2237941Cbl> y;
    public final Function0<C2237931Cbk> z;

    @Override // com.bytedance.als.ui.UISlotComponent
    public final int getHideAnimationRes() {
        return R.anim.__res_0x7f010458;
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final int getShowAnimationRes() {
        return R.anim.__res_0x7f010457;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C2237941Cbl> getDefaultStates() {
        return this.y;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return this.A;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C2237931Cbk> getSceneActions() {
        return this.z;
    }

    @Override // com.bytedance.als.ui.UISlotComponent, com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
    }

    public final FragmentActivity getActivity() {
        return (FragmentActivity) this.c.getValue(this, B[0]);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onDestroy() {
        super.onDestroy();
        VEAudioRecorder vEAudioRecorder = this.j;
        if (vEAudioRecorder != null) {
            vEAudioRecorder.destory();
        }
    }

    public final void z0() {
        String strU0 = u0();
        if (strU0 != null) {
            File fileLIZ = C1898770zOy.LIZ(strU0, false);
            if (fileLIZ.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZ);
            }
        }
        this.f13601m = null;
        this.i = 0;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniVoiceCloneComponent.class, "activity", "getActivity()Landroidx/fragment/app/FragmentActivity;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniVoiceCloneComponent.class, "activityEventApi", "getActivityEventApi()Lcom/ss/android/ugc/aweme/tools/infini/core/eventdispatch/ActivityEventApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniVoiceCloneComponent.class, "editStickerApiV2", "getEditStickerApiV2()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl3);
        B = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final void A0() {
        if (((Boolean) getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.voiceclone.InfiniVoiceCloneComponent$startRecord$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C2237941Cbl) obj).LIZ);
            }
        }).getValue()).booleanValue()) {
            return;
        }
        setState(AFLambdaS407S0000000_48.get$arr$(176));
        VEAudioRecorder vEAudioRecorder = this.j;
        if (vEAudioRecorder != null) {
            vEAudioRecorder.startRecord(1.0f, -1, -1);
        }
        Object systemService = C765500Tth.LIZIZ().getSystemService("vibrator");
        if (systemService != null) {
            ((Vibrator) systemService).vibrate(20L);
        }
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final void hide() {
        VEAudioRecorder vEAudioRecorder = this.j;
        if (vEAudioRecorder != null) {
            vEAudioRecorder.destory();
        }
        VoiceClonePreviewMusicPlayer voiceClonePreviewMusicPlayer = this.v;
        if (voiceClonePreviewMusicPlayer != null) {
            voiceClonePreviewMusicPlayer.LIZIZ();
        }
        setState(AFLambdaS407S0000000_48.get$arr$(172));
        ((InterfaceC429780GmT) this.d.getValue(this, B[1])).zo0().LIZJ((InfiniVoiceCloneComponent$onKeyDownListener$2$1) this.x.getValue());
        super.hide();
    }

    public final void s0() {
        Lazy lazy = VoiceCloneMobUtils.LIZ;
        VoiceCloneMobUtils.LIZLLL("record");
        if (!CreativePermissionManager.LIZLLL(57, getActivity())) {
            CreativePermissionManager.LJJI(getActivity(), new String[]{"android.permission.RECORD_AUDIO"}, 57, new PermissionResultListener() { // from class: com.ss.android.ugc.aweme.tools.infini.voiceclone.InfiniVoiceCloneComponent$checkPermissionBeforeRecord$1
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public final void onResult(boolean z, List<String> list, List<String> list2) {
                    Intrinsics.checkNotNullParameter(list, "<unused var>");
                    Intrinsics.checkNotNullParameter(list2, "<unused var>");
                    if (!z) {
                        FragmentActivity context = this.a.getActivity();
                        AFLambdaS346S0000000_48 onCancel = AFLambdaS346S0000000_48.get$arr$(672);
                        AFLambdaS346S0000000_48 onConfirm = AFLambdaS346S0000000_48.get$arr$(673);
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
                        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
                        if (C1DSG.LIZ == null) {
                            C1DRD c1drd = new C1DRD();
                            String string = context.getApplicationContext().getString(R.string.__res_0x7f1166b9);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            String string2 = context.getApplicationContext().getString(R.string.__res_0x7f110cca);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            String string3 = context.getApplicationContext().getString(R.string.__res_0x7f111e64);
                            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                            c1drd.LIZ.LIZ = string;
                            c1drd.LIZ(string2, new ACListenerS554S0100000_30(onCancel, 86));
                            c1drd.LIZIZ(string3, new ACListenerS256S0200000_29((Object) context, (Context) onConfirm, (Function0<Unit>) 12));
                            c1drd.LIZ.LJIJJ = new DialogInterface.OnDismissListener() { // from class: X.1DSF
                                @Override // android.content.DialogInterface.OnDismissListener
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    C1DSG.LIZ = null;
                                }
                            };
                            C1DSG.LIZ = CreativeStyleDialogFactory.LIZ(context, 1601, c1drd);
                        }
                        InterfaceC428000Gjb interfaceC428000Gjb = C1DSG.LIZ;
                        if (interfaceC428000Gjb != null && (context instanceof Activity) && !context.isFinishing() && !interfaceC428000Gjb.isShowing()) {
                            try {
                                interfaceC428000Gjb.show();
                                C702360Ra3.LIZ(interfaceC428000Gjb.LIZIZ());
                                return;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.voi4.voi15", "schpemic2", "java/lang/Exception", ProfileManager.VERSION);
                                C1G59.LJI(C1339120kqJ.LIZIZ, e.toString());
                                return;
                            }
                        }
                        return;
                    }
                    this.a.x0();
                    this.a.A0();
                }
            });
        } else {
            A0();
        }
    }

    @Override // com.bytedance.als.ui.UISlotComponent
    public final void show() {
        super.show();
        Lazy lazy = VoiceCloneMobUtils.LIZ;
        IAVMobService iAVMobServiceLIZ = VoiceCloneMobUtils.LIZ();
        if (iAVMobServiceLIZ != null) {
            iAVMobServiceLIZ.onEventV3("show_self_tone_record_page", EventMapBuilder.newBuilder().builder());
        }
        this.s = C382470EsM.LIZIZ(VoiceCloneReadSampleTextList.getList());
        setState(new ALambdaS932S0100000_48(this, 485));
        this.h = false;
    }

    public final String t0() {
        String strValueOf;
        FragmentActivity activity = getActivity();
        Object[] objArr = new Object[1];
        int i = this.r;
        if (i == 0) {
            strValueOf = "";
        } else {
            strValueOf = String.valueOf(i);
        }
        objArr[0] = strValueOf;
        String string = activity.getString(R.string.__res_0x7f1106b3, objArr);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String u0() {
        boolean z;
        String wavFilePath;
        String str = this.f13601m;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            try {
                VEAudioRecorder vEAudioRecorder = this.j;
                if (vEAudioRecorder == null || (wavFilePath = vEAudioRecorder.getWavFilePath()) == null) {
                    wavFilePath = "";
                }
                this.f13601m = wavFilePath;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.voi4.inf83", "grec9wav1fipat", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return this.f13601m;
    }

    public final void x0() {
        VEAudioRecorder vEAudioRecorder = this.j;
        if (vEAudioRecorder != null) {
            vEAudioRecorder.destory();
        }
        VEAudioRecorder vEAudioRecorder2 = new VEAudioRecorder(this);
        VEAudioEncodeSettings.Builder builder = new VEAudioEncodeSettings.Builder();
        builder.setSampleRate(16000);
        builder.setChannelCount(2);
        builder.setBps(128000);
        VEAudioEncodeSettings vEAudioEncodeSettingsBuild = builder.Build();
        vEAudioRecorder2.setRecorderListener(this.w);
        vEAudioRecorder2.init(vEAudioEncodeSettingsBuild, 0);
        this.j = vEAudioRecorder2;
    }

    @Override // X.InterfaceC731270Sfa
    public final void w8(int i) {
        this.r = i;
    }

    public final void B0(boolean z) {
        int i;
        int i2;
        if (!((Boolean) getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.voiceclone.InfiniVoiceCloneComponent$stopRecord$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C2237941Cbl) obj).LIZ);
            }
        }).getValue()).booleanValue()) {
            return;
        }
        Lazy lazy = VoiceCloneMobUtils.LIZ;
        VoiceCloneMobUtils.LIZLLL("finish_record");
        VEAudioRecorder vEAudioRecorder = this.j;
        if (vEAudioRecorder != null) {
            vEAudioRecorder.stopRecord();
        }
        setState(AFLambdaS407S0000000_48.get$arr$(177));
        if (FileUtils.LIZJ(u0()) && 3 <= (i2 = this.i) && i2 < 31 && !z) {
            setState(AFLambdaS407S0000000_48.get$arr$(169));
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.k.getClass();
            Single singleSubscribeOn = Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.infini.voiceclone.VoiceCloneHelper$createAuthKeySingle$1
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<UploadAuthKeyConfig> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    C1382910lyw.LJI(new ALambdaS61S0100100_37(emitter, (SingleEmitter<UploadAuthKeyConfig>) jCurrentTimeMillis2, 7), new ALambdaS61S0100100_37(emitter, (SingleEmitter<UploadAuthKeyConfig>) jCurrentTimeMillis2, 8), false);
                }
            }).subscribeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "subscribeOn(...)");
            this.l = singleSubscribeOn.flatMap(new AFunctionS479S0100000_48((Function1) new ALambdaS913S0100000_29(this, 1121), 32)).flatMap(new AFunctionS479S0100000_48((Function1) new ALambdaS913S0100000_29(this, 1122), 32)).doOnSuccess(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 481), 104)).flatMap(new AFunctionS479S0100000_48((Function1) new ALambdaS932S0100000_48(this, 482), 32)).doOnSuccess(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, 483), 104)).flatMap(new AFunctionS479S0100000_48((Function1) new ALambdaS913S0100000_29(this, 1123), 32)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS69S0100100_48(this, jCurrentTimeMillis, 8), 104), new AConsumerS135S0100000_48((Function1) new ALambdaS69S0100100_48(this, jCurrentTimeMillis, 9), 104));
        } else {
            int i3 = this.i;
            if (i3 < 3) {
                i = R.string.__res_0x7f11b7da;
            } else if (i3 > 30) {
                i = R.string.__res_0x7f11b7d9;
            } else {
                i = R.string.__res_0x7f11b7cc;
            }
            VoiceCloneMobUtils.LJII(i3, this.s, getActivity().getString(i), false);
            FragmentActivity activity = getActivity();
            C677850Qbc c677850Qbc = new C677850Qbc();
            c677850Qbc.LIZ.LIZ = getActivity().getString(i);
            c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
            CreativeStyleToastFactory.LIZ(activity, c677850Qbc).show();
            z0();
        }
        Object systemService = C765500Tth.LIZIZ().getSystemService("vibrator");
        if (systemService != null) {
            ((Vibrator) systemService).vibrate(20L);
        }
    }

    @Override // X.InterfaceC731270Sfa
    public final void d5(boolean z) {
        Lazy lazy = VoiceCloneMobUtils.LIZ;
        IAVMobService iAVMobServiceLIZ = VoiceCloneMobUtils.LIZ();
        if (iAVMobServiceLIZ != null) {
            iAVMobServiceLIZ.onEventV3("click_create_self_tone", EventMapBuilder.newBuilder().builder());
        }
        x0();
        ((InterfaceC429780GmT) this.d.getValue(this, B[1])).zo0().LIZIZ((InfiniVoiceCloneComponent$onKeyDownListener$2$1) this.x.getValue());
        if (z) {
            this.h = true;
            FragmentActivity activity = getActivity();
            if ((activity instanceof FragmentActivity) && activity != null) {
                DuxInfoPanelSingleBtnActionView duxInfoPanelSingleBtnActionView = new DuxInfoPanelSingleBtnActionView(activity, DuxInfoPanelSingleBtnActionView.Style.PRIMARY);
                String string = duxInfoPanelSingleBtnActionView.getContext().getString(R.string.__res_0x7f11b7db);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                duxInfoPanelSingleBtnActionView.setBtnText(string);
                duxInfoPanelSingleBtnActionView.setBtnOnClickListener(new ACListenerS66S0100000_29(this, 65));
                DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(activity, 0);
                String string2 = duxInfoPanelView.getContext().getString(R.string.__res_0x7f11b7ca);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                duxInfoPanelView.setTitle(string2);
                duxInfoPanelView.setDesc(duxInfoPanelView.getContext().getString(R.string.__res_0x7f11b7c8));
                duxInfoPanelView.setBackgroundColorRes(R.color.__res_0x7f0624ca);
                duxInfoPanelView.setTitleColor(R.color.ConstTextInverse);
                duxInfoPanelView.setDescColor(R.color.__res_0x7f060096);
                duxInfoPanelView.setBottomActionView(duxInfoPanelSingleBtnActionView, true);
                duxInfoPanelView.setTitleLineHeight(duxInfoPanelView.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07012b));
                duxInfoPanelView.setContentContainerHorizontalPadding(duxInfoPanelView.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07012a));
                BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(activity, null, null, false, false, 30, null);
                basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(this, 4323));
                basicPanelDefaultHeader.LJIIIZ();
                DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                builder.content(duxInfoPanelView);
                builder.backgroundDimEnable(true);
                builder.useToneBg(false);
                builder.allowHeaderFloating(true);
                builder.LJIILL = true;
                builder.header(basicPanelDefaultHeader);
                builder.LJJIIJZLJL = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f060399));
                builder.adaptNavBarColor(true, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f0624ca)));
                DuxBasicPanel duxBasicPanelBuild = builder.build();
                this.g = duxBasicPanelBuild;
                if (duxBasicPanelBuild != null) {
                    duxBasicPanelBuild.show(activity.getSupportFragmentManager(), "VOICE_CLONE");
                }
                IAVMobService iAVMobServiceLIZ2 = VoiceCloneMobUtils.LIZ();
                if (iAVMobServiceLIZ2 != null) {
                    iAVMobServiceLIZ2.onEventV3("show_self_tone_permission", EventMapBuilder.newBuilder().builder());
                    return;
                }
                return;
            }
            return;
        }
        show();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0vvK] */
    public InfiniVoiceCloneComponent(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.a = diContainer;
        this.b = (CreationData) diContainer.LJII(null, CreationData.class);
        this.c = C680170QfM.LIZ(diContainer, FragmentActivity.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC429780GmT.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.f = new C738060SqX();
        this.k = new VoiceCloneHelper(getActivity());
        this.s = "";
        this.f13602t = new ArrayList();
        this.w = new InterfaceC1765060vvJ() { // from class: X.0vvK
            public VERTAudioWaveformMgr LIZ;

            @Override // X.InterfaceC1765060vvJ
            public final void onError() {
            }

            @Override // X.InterfaceC1765060vvJ
            public final void LIZ(byte[] bArr) {
                VERTAudioWaveformMgr vERTAudioWaveformMgr = this.LIZ;
                if (vERTAudioWaveformMgr != null) {
                    InfiniVoiceCloneComponent infiniVoiceCloneComponent = this.LIZIZ;
                    ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                    Intrinsics.checkNotNullExpressionValue(byteBufferWrap, "wrap(...)");
                    int iRemaining = byteBufferWrap.remaining() / 2;
                    short[] sArr = new short[iRemaining];
                    for (int i = 0; i < iRemaining; i++) {
                        sArr[i] = byteBufferWrap.getShort(i);
                    }
                    int iProcess = vERTAudioWaveformMgr.process(sArr, 0, iRemaining / 2);
                    C1901220zSv c1901220zSv = C1901220zSv.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("audio wave ret = ");
                    sb.append(iProcess);
                    C1G59.LJIILIIL(c1901220zSv, StringBuilderCache.release(sb));
                    if (iProcess >= 1) {
                        float[] fArr = new float[1];
                        vERTAudioWaveformMgr.getRemainedPoints(fArr, 0, 1);
                        ((ArrayList) infiniVoiceCloneComponent.f13602t).add(Float.valueOf(fArr[0]));
                    }
                }
            }

            @Override // X.InterfaceC1765060vvJ
            public final void LIZIZ(int i, Object obj) {
                VEAudioCaptureSettings vEAudioCaptureSettings;
                if (i == VEInfo.TE_INFO_RECORD_AUDIO_CAPTURE_INIT && (obj instanceof VEAudioCaptureSettings) && (vEAudioCaptureSettings = (VEAudioCaptureSettings) obj) != null) {
                    this.LIZ = VEUtils.createRTAudioWaveformMgr(2, vEAudioCaptureSettings.getChannel(), vEAudioCaptureSettings.getSampleRate(), 10.0f, C1765080vvL.LIZ);
                }
            }
        };
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 601));
        this.y = AFLambdaS346S0000000_48.get$arr$(674);
        this.z = new ALambdaS879S0100000_48(this, 602);
        this.A = "InfiniVoiceCloneComponent";
    }

    @Override // X.InterfaceC731270Sfa
    public final void U3(String speakerId, List<String> effectIds, Function0<Unit> onSuccess, Function0<Unit> onFail) {
        Intrinsics.checkNotNullParameter(speakerId, "speakerId");
        Intrinsics.checkNotNullParameter(effectIds, "effectIds");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        this.k.LIZ(effectIds, new ALambdaS128S1200000_48((Function0) onSuccess, (Function0<Unit>) this, (InfiniVoiceCloneComponent) speakerId, (String) 5), new ALambdaS1030S0100000_48(onFail, (Function0<Unit>) 34));
    }
}
