package com.ss.android.ugc.aweme.im.sdk.chat.input.live;

import X.AnonymousClass1890;
import X.C1831510xeU;
import X.C1854550yFe;
import X.C1865790yXm;
import X.C1866710yZG;
import X.C1EWD;
import X.C205166159t;
import X.C20841416aH;
import X.C20841816aL;
import X.C409430Fuk;
import X.InterfaceC205164159r;
import X.InterfaceC20844216aj;
import Y.ACListenerS50S0100000_13;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceSettingConfig;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.LiveAdvanceNoticeBottomSheetDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.api.LiveAdvancedNoticeApi;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.AnnouncementSettingStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.ImAdvancedNoticeSettingModel;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.LiveAnnouncementRecordHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.view.LiveAdvanceNoticeDialogEditPan;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.view.LiveAdvanceNoticeDialogIntroducePan;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes38.dex */
public final class LiveAdvanceNoticeBottomSheetDialog extends BaseBottomShareDialog {
    public static final C20841416aH Companion = new C20841416aH();
    public final String TAG;
    public final FragmentActivity fragmentActivity;
    public final long groupId;
    public final ImAdvancedNoticeSettingModel initSetting;
    public ImAdvancedNoticeSettingModel settingModel;
    public final String source;

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public int getContentResId() {
        return R.layout.__res_0x7f0d16b1;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final FragmentActivity getFragmentActivity() {
        return this.fragmentActivity;
    }

    public final ImAdvancedNoticeSettingModel getInitSetting() {
        return this.initSetting;
    }

    public final String getSource() {
        return this.source;
    }

    public final void onSendCallback() {
        dismiss();
    }

    /* renamed from: com.ss.android.ugc.aweme.im.sdk.chat.input.live.LiveAdvanceNoticeBottomSheetDialog$initView$5, reason: invalid class name */
    public /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass5(Object obj) {
            super(0, obj, LiveAdvanceNoticeBottomSheetDialog.class, "onSendCallback", "onSendCallback()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((LiveAdvanceNoticeBottomSheetDialog) this.receiver).onSendCallback();
        }
    }

    public final void refreshSummaryData() {
        LiveAdvancedNoticeApi.LIZ.getClass();
        C1831510xeU.LIZJ(LiveAdvancedNoticeApi.Companion.LIZ().getImAdvancedNoticeSetting(this.groupId, ((Number) new C409430Fuk(Boolean.valueOf(LiveAdvancedNoticeApi.Companion.LIZIZ()), 1).LIZ(0)).intValue()), new ApiObserver<ImAdvancedNoticeSettingModel>() { // from class: X.16MW
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(ImAdvancedNoticeSettingModel imAdvancedNoticeSettingModel) {
                Integer numValueOf;
                ImAdvancedNoticeSettingModel imAdvancedNoticeSettingModel2 = imAdvancedNoticeSettingModel;
                if (imAdvancedNoticeSettingModel2 != null && (numValueOf = Integer.valueOf(imAdvancedNoticeSettingModel2.status_code)) != null) {
                    if (numValueOf.intValue() == 0) {
                        LiveAdvancedNoticeApi.LIZ.getClass();
                        if (LiveAdvancedNoticeApi.Companion.LIZIZ()) {
                            imAdvancedNoticeSettingModel2.LJJZZI();
                        }
                        LiveAdvanceNoticeBottomSheetDialog liveAdvanceNoticeBottomSheetDialog = this.d;
                        liveAdvanceNoticeBottomSheetDialog.settingModel = imAdvancedNoticeSettingModel2;
                        liveAdvanceNoticeBottomSheetDialog.updatePanUI();
                        return;
                    }
                    if (numValueOf.intValue() == 7604) {
                        DmtToast.makeNeutralToast(this.d.getContext(), imAdvancedNoticeSettingModel2.status_msg).show();
                        return;
                    }
                }
                DmtToast.makeNeutralToast(this.d.getContext(), R.string.__res_0x7f114a73).show();
            }

            /* JADX WARN: Removed duplicated region for block: B:9:0x0044  */
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onError(java.lang.Throwable r4) {
                /*
                    r3 = this;
                    java.lang.String r0 = "e"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    super.onError(r4)
                    boolean r0 = r4 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
                    if (r0 == 0) goto L44
                    r2 = r4
                    com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r2 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r2
                    int r1 = r2.getErrorCode()
                    r0 = 7604(0x1db4, float:1.0655E-41)
                    if (r1 != r0) goto L44
                    com.ss.android.ugc.aweme.im.sdk.chat.input.live.LiveAdvanceNoticeBottomSheetDialog r0 = r3.d
                    android.content.Context r1 = r0.getContext()
                    java.lang.String r0 = r2.getErrorMsg()
                    com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r1, r0)
                    r0.show()
                L28:
                    com.ss.android.ugc.aweme.im.sdk.chat.input.live.LiveAdvanceNoticeBottomSheetDialog r0 = r3.d
                    java.lang.String r2 = r0.TAG
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "get summary error!!!:"
                    r1.append(r0)
                    java.lang.String r0 = r4.getMessage()
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    com.ss.android.ugc.aweme.im.service.utils.IMLog.e(r2, r0)
                    return
                L44:
                    com.ss.android.ugc.aweme.im.sdk.chat.input.live.LiveAdvanceNoticeBottomSheetDialog r0 = r3.d
                    android.content.Context r1 = r0.getContext()
                    r0 = 2131839603(0x7f114a73, float:1.9312462E38)
                    com.bytedance.ies.dmt.ui.toast.DmtToast r0 = com.bytedance.ies.dmt.ui.toast.DmtToast.makeNeutralToast(r1, r0)
                    r0.show()
                    goto L28
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C16MW.onError(java.lang.Throwable):void");
            }
        }, null);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        if (findViewById(R.id.ufj).getVisibility() == 0 && Intrinsics.areEqual(((LiveAdvanceNoticeDialogEditPan) findViewById(R.id.ufj)).D1(R.id.a_p_res_0x7f0a0cd1).getTag(), "open")) {
            boolean zIsSelected = ((LiveAdvanceNoticeDialogEditPan) findViewById(R.id.ufj)).D1(R.id.a_p_res_0x7f0a0cd1).isSelected();
            HashMap map = new HashMap();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(zIsSelected ? 1 : 0);
            map.put("alert_status", StringBuilderCache.release(sb));
            C1866710yZG.LJFF("livesdk_imannouncepanel_close", map);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public void initView() {
        Function1<? super Long, Unit> anonymousClass3;
        int i;
        this.settingModel = this.initSetting;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.hex), new ACListenerS50S0100000_13(this, 180));
        LiveAdvanceNoticeDialogEditPan liveAdvanceNoticeDialogEditPan = (LiveAdvanceNoticeDialogEditPan) findViewById(R.id.ufj);
        LiveAdvancedNoticeApi.LIZ.getClass();
        if (LiveAdvancedNoticeApi.Companion.LIZIZ()) {
            anonymousClass3 = new AnonymousClass2(this);
        } else {
            anonymousClass3 = new AnonymousClass3(this);
        }
        liveAdvanceNoticeDialogEditPan.setGoSettingCallback(anonymousClass3);
        ((LiveAdvanceNoticeDialogIntroducePan) findViewById(R.id.ufg)).setGoSettingCallback(new AnonymousClass4(this));
        ((LiveAdvanceNoticeDialogEditPan) findViewById(R.id.ufj)).setOnSendCallback(new AnonymousClass5(this));
        ((TextView) findViewById(R.id._0mf_res_0x7f0aad5b)).setText("直播预告");
        updatePanUI();
        ImAdvancedNoticeSettingModel imAdvancedNoticeSettingModel = this.settingModel;
        if (imAdvancedNoticeSettingModel == null) {
            return;
        }
        Intrinsics.checkNotNull(imAdvancedNoticeSettingModel);
        if (imAdvancedNoticeSettingModel.LJJLIIIJLJLI() == AnnouncementSettingStatus.Close) {
            i = 0;
        } else {
            i = 1;
        }
        C1854550yFe.LJLJI(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x01aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updatePanUI() {
        /*
            Method dump skipped, instructions count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.input.live.LiveAdvanceNoticeBottomSheetDialog.updatePanUI():void");
    }

    /* renamed from: com.ss.android.ugc.aweme.im.sdk.chat.input.live.LiveAdvanceNoticeBottomSheetDialog$initView$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<Long, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, LiveAdvanceNoticeBottomSheetDialog.class, "goEdit", "goEdit(Ljava/lang/Long;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l) {
            invoke2(l);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Long l) {
            ((LiveAdvanceNoticeBottomSheetDialog) this.receiver).goEdit(l);
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.im.sdk.chat.input.live.LiveAdvanceNoticeBottomSheetDialog$initView$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<Long, Unit> {
        public AnonymousClass3(Object obj) {
            super(1, obj, LiveAdvanceNoticeBottomSheetDialog.class, "goSetting", "goSetting(Ljava/lang/Long;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l) {
            invoke2(l);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Long l) {
            ((LiveAdvanceNoticeBottomSheetDialog) this.receiver).goSetting(l);
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.im.sdk.chat.input.live.LiveAdvanceNoticeBottomSheetDialog$initView$4, reason: invalid class name */
    public /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<Long, Unit> {
        public AnonymousClass4(Object obj) {
            super(1, obj, LiveAdvanceNoticeBottomSheetDialog.class, "goSetting", "goSetting(Ljava/lang/Long;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l) {
            invoke2(l);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Long l) {
            ((LiveAdvanceNoticeBottomSheetDialog) this.receiver).goSetting(l);
        }
    }

    public final void goEdit(Long l) {
        int i;
        C20841816aL c20841816aLLLD = LiveOuterService.LLLLLLIL().LLD();
        FragmentActivity context = this.fragmentActivity;
        String str = this.source;
        final ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(this, 329);
        c20841816aLLLD.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = ServiceCache.LIZ;
        IAnnouncementService iAnnouncementService = (IAnnouncementService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IAnnouncementService.class);
        if (iAnnouncementService == null) {
            C1EWD.LIZJ(6, c20841816aLLLD.LIZ, "null inner announcementService,skip open!!");
            return;
        }
        if (StringsKt__StringsJVMKt.equals$default(str, "acb", false, 2, null)) {
            i = 14;
        } else if (StringsKt__StringsJVMKt.equals$default(str, "plus_panel", false, 2, null)) {
            i = 13;
        } else {
            i = 4;
        }
        iAnnouncementService.openAnnouncementUpdateDialogOpt(new OpenAnnounceSettingConfig(context, i, new AnonymousClass1890() { // from class: X.0o0T
            @Override // X.AnonymousClass1890
            public final void LIZ() {
            }

            @Override // X.AnonymousClass1890
            public final void LIZIZ() {
            }

            @Override // X.AnonymousClass1890
            public final void LIZLLL(Map<String, String> returnsInfo) {
                Intrinsics.checkNotNullParameter(returnsInfo, "returnsInfo");
            }

            @Override // X.AnonymousClass1890
            public final void LJ(IAnnouncementService.CloseAction closeAction) {
                Intrinsics.checkNotNullParameter(closeAction, "closeAction");
            }

            @Override // X.AnonymousClass1890
            public final void LJFF(IAnnouncementService.CloseAction closeAction) {
                Intrinsics.checkNotNullParameter(closeAction, "closeAction");
            }

            @Override // X.AnonymousClass1890
            public final void LJI(IAnnouncementService.CloseAction closeAction) {
                Intrinsics.checkNotNullParameter(closeAction, "closeAction");
            }

            @Override // X.AnonymousClass1890
            public final void LIZJ(IAnnouncementService.CloseAction closeAction) {
                Intrinsics.checkNotNullParameter(closeAction, "closeAction");
                if (closeAction == IAnnouncementService.CloseAction.ANNOUNCE_CHANGED) {
                    aLambdaS873S0100000_42.invoke();
                }
            }
        }, null, l, false, true, null, 168));
    }

    public final void goSetting(Long l) {
        int i;
        LiveAdvancedNoticeApi.LIZ.getClass();
        if (LiveAdvancedNoticeApi.Companion.LIZIZ()) {
            if (StringsKt__StringsJVMKt.equals$default(this.source, "plus_panel", false, 2, null)) {
                i = 13;
            } else if (StringsKt__StringsJVMKt.equals$default(this.source, "acb", false, 2, null)) {
                i = 14;
            } else {
                i = 4;
            }
            LiveOuterService.LLLLLLIL().LLD().LIZLLL(this.fragmentActivity, l, new InterfaceC20844216aj() { // from class: X.16aI
                @Override // X.InterfaceC20844216aj
                public final void LIZ() {
                }

                @Override // X.InterfaceC20844216aj
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC20844216aj
                public final void LIZLLL(Map<String, String> map) {
                    Intrinsics.checkNotNullParameter(map, "map");
                }

                @Override // X.InterfaceC20844216aj
                public final void LIZJ(Long l2) {
                    if (l2 != null) {
                        LiveAdvanceNoticeBottomSheetDialog liveAdvanceNoticeBottomSheetDialog = this.LIZ;
                        ((Keva) LiveAnnouncementRecordHelper.LIZ.getValue()).storeLong("last_appointment_id", l2.longValue());
                        liveAdvanceNoticeBottomSheetDialog.refreshSummaryData();
                    }
                }
            }, null, i, null, null);
            return;
        }
        C205166159t.LIZIZ(LiveOuterService.LLLLLLIL().LLD(), this.fragmentActivity, !C1865790yXm.LJIILJJIL(), true, new InterfaceC205164159r() { // from class: X.16aJ
            @Override // X.InterfaceC205164159r
            public final void onDialogDismiss(boolean z) {
                if (z) {
                    this.LIZ.refreshSummaryData();
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveAdvanceNoticeBottomSheetDialog(FragmentActivity fragmentActivity, long j, ImAdvancedNoticeSettingModel initSetting, String str) {
        super(fragmentActivity, R.style.__res_0x7f1208c9);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        Intrinsics.checkNotNullParameter(initSetting, "initSetting");
        this.fragmentActivity = fragmentActivity;
        this.groupId = j;
        this.initSetting = initSetting;
        this.source = str;
        this.TAG = "LiveAdvanceNoticeBottomSheetDialog";
    }
}
