package com.ss.android.ugc.aweme.following.special;

import X.C06R8;
import X.C0XNL;
import X.C1115400f1T;
import X.C19456510xU;
import X.C19456710xW;
import X.C2256591DDy;
import X.C2397761Imx;
import X.InterfaceC20176913qO;
import X.InterfaceC2256481DDn;
import Y.ACListenerS41S0100000_3;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.following.special.SpecialFollowTeachDialog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.IPadCustomViewService;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.playerkit.model.PrepareData;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class SpecialFollowTeachDialog extends BottomSheetDialogFragment implements InterfaceC2256481DDn {
    public static final C19456710xW Companion = new C19456710xW();
    public ViewGroup bottomSwitchContainer;
    public C06R8 callback;
    public DmtButton confirmBtn;
    public Disposable disposable;
    public String enterFrom;
    public final Lazy keva$delegate = LazyKt__LazyJVMKt.lazy((SpecialFollowTeachDialog$keva$2) new Function0<Keva>() { // from class: com.ss.android.ugc.aweme.following.special.SpecialFollowTeachDialog$keva$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Keva invoke() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("special_follow_keva_");
            sb.append(AccountProxyService.userService().getCurUserId());
            return Keva.getRepo(StringBuilderCache.release(sb));
        }
    });
    public ViewGroup root;
    public ISimPlayer simPlayer;
    public FrameLayout surfaceVideoView;

    /* renamed from: switch, reason: not valid java name */
    public DuxSwitch f39switch;
    public TextView title;
    public User user;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    private final void setAccessibilityDelegate() {
        ViewGroup viewGroup = this.bottomSwitchContainer;
        Intrinsics.checkNotNull(viewGroup);
        ViewCompat.setAccessibilityDelegate(viewGroup, new AccessibilityDelegateCompat() { // from class: X.10xT
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                String str;
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(info, "info");
                super.onInitializeAccessibilityNodeInfo(host, info);
                host.setClickable(true);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C1115400f1T.LIZ());
                DuxSwitch duxSwitch = this.a.f39switch;
                if (duxSwitch != null && duxSwitch.isChecked()) {
                    str = "，已勾选，开关";
                } else {
                    str = "，未勾选，开关";
                }
                sb.append(str);
                host.setContentDescription(StringBuilderCache.release(sb));
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View host, int i, Bundle bundle) {
                String str;
                Intrinsics.checkNotNullParameter(host, "host");
                if (i == 16) {
                    DuxSwitch duxSwitch = this.a.f39switch;
                    if (duxSwitch != null) {
                        duxSwitch.performClick();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C1115400f1T.LIZ());
                    DuxSwitch duxSwitch2 = this.a.f39switch;
                    if (duxSwitch2 != null && duxSwitch2.isChecked()) {
                        str = "，已勾选，开关";
                    } else {
                        str = "，未勾选，开关";
                    }
                    sb.append(str);
                    host.setContentDescription(StringBuilderCache.release(sb));
                    return true;
                }
                return super.performAccessibilityAction(host, i, bundle);
            }
        });
    }

    public final Keva getKeva() {
        return (Keva) this.keva$delegate.getValue();
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(R.color.BGReverse, true, null, null, false, false, false, false, false, false, 4092);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        Disposable disposable;
        super.onDestroy();
        ISimPlayer iSimPlayer = null;
        this.callback = null;
        Disposable disposable2 = this.disposable;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.disposable) != null) {
            disposable.dispose();
        }
        ISimPlayer iSimPlayer2 = this.simPlayer;
        if (iSimPlayer2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("simPlayer");
        } else {
            iSimPlayer = iSimPlayer2;
        }
        iSimPlayer.release();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.simPlayer = ISimPlayerService.Companion.get().createPlayer();
    }

    public final void mobDialogAction(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("actionType", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("special_follow_popup", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.special.SpecialFollowTeachDialog", "com.ss.android.ugc.aweme.following.special.SpecialFollowTeachDialog", "mobDialogAction", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        IPadCustomViewService iPadCustomViewServiceLIZIZ = PadCustomViewServiceImpl.LIZIZ();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return iPadCustomViewServiceLIZIZ.LJIIJ(this, contextRequireContext, R.style.__res_0x7f120b14);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (this.user == null && !getKeva().getBoolean("notification_check", false)) {
            Context context = getContext();
            if (context != null) {
                C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
                if (!c2397761Imx.isNotificationEnabled(context)) {
                    c2397761Imx.showNoticeSettingWhenChangeDialog(context, context.getResources().getString(R.string.__res_0x7f113234));
                }
            }
            getKeva().storeBoolean("notification_check", true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String uid;
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zd1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.surfaceVideoView = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ISimPlayer iSimPlayer = this.simPlayer;
        if (iSimPlayer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("simPlayer");
            iSimPlayer = null;
        }
        iSimPlayer.setLoop(true);
        FrameLayout frameLayout = this.surfaceVideoView;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surfaceVideoView");
            frameLayout = null;
        }
        final VideoSurfaceHolderImpl videoSurfaceHolderImplLJIIJ = VideoSurfaceHolderImpl.LJIIJ(frameLayout, false);
        videoSurfaceHolderImplLJIIJ.LJ(new InterfaceC20176913qO() { // from class: X.10xV
            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i, int i2) {
                ISimPlayer iSimPlayer2 = this.a.simPlayer;
                ISimPlayer iSimPlayer3 = null;
                if (iSimPlayer2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("simPlayer");
                    iSimPlayer2 = null;
                }
                iSimPlayer2.setSurface(videoSurfaceHolderImplLJIIJ.getSurface());
                SpecialFollowTeachDialog.Companion.getClass();
                String strLIZ = C19456710xW.LIZ();
                if (strLIZ != null) {
                    PrepareData prepareData = new PrepareData(strLIZ);
                    ISimPlayer iSimPlayer4 = this.a.simPlayer;
                    if (iSimPlayer4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("simPlayer");
                    } else {
                        iSimPlayer3 = iSimPlayer4;
                    }
                    iSimPlayer3.prepare(prepareData);
                    this.a.getKeva().storeBoolean("animation_show", true);
                    return;
                }
                this.a.getKeva().storeInt("dialog_show", this.a.getKeva().getInt("dialog_show", 0) + 1);
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceAvailable(i, i2);
            }
        });
        this.f39switch = (DuxSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_a_res_0x7f0a12f9);
        this.confirmBtn = (DmtButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_b);
        this.bottomSwitchContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b5t);
        this.title = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kep);
        this.root = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dialog_root);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hob)).setText(getString(R.string.__res_0x7f11326f, C1115400f1T.LIZ()));
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_w_res_0x7f0a130f)).setText(C1115400f1T.LIZ());
        if (this.user == null) {
            DmtButton dmtButton = this.confirmBtn;
            if (dmtButton != null) {
                dmtButton.setVisibility(0);
            }
            ViewGroup viewGroup = this.bottomSwitchContainer;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            ViewGroup viewGroup2 = this.root;
            if (viewGroup2 != null) {
                viewGroup2.setBackgroundResource(R.drawable.__res_0x7f085c28);
            }
            TextView textView = this.title;
            if (textView != null) {
                textView.setText(getString(R.string.__res_0x7f11326b, C1115400f1T.LIZ()));
            }
        } else {
            DmtButton dmtButton2 = this.confirmBtn;
            if (dmtButton2 != null) {
                dmtButton2.setVisibility(8);
            }
            ViewGroup viewGroup3 = this.bottomSwitchContainer;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(0);
            }
            ViewGroup viewGroup4 = this.root;
            if (viewGroup4 != null) {
                viewGroup4.setBackgroundResource(R.drawable.__res_0x7f082014);
            }
            DuxSwitch duxSwitch = this.f39switch;
            if (duxSwitch != null) {
                User user = this.user;
                if (user != null && user.specialFollowStatus == 1) {
                    z = true;
                } else {
                    z = false;
                }
                duxSwitch.setCheckedWithoutFeedback(z);
            }
            TextView textView2 = this.title;
            if (textView2 != null) {
                textView2.setText(getString(R.string.__res_0x7f1131fb, C1115400f1T.LIZ()));
            }
            C19456510xU c19456510xU = C19456510xU.LIZIZ;
            String str = this.enterFrom;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            User user2 = this.user;
            if (user2 != null && (uid = user2.getUid()) != null) {
                str2 = uid;
            }
            c19456510xU.LIZ(str, "special_follow_popup", null, str2);
        }
        DmtButton dmtButton3 = this.confirmBtn;
        if (dmtButton3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton3, new ACListenerS41S0100000_3(this, 338));
        }
        DuxSwitch duxSwitch2 = this.f39switch;
        if (duxSwitch2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxSwitch2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.following.special.SpecialFollowTeachDialog.onViewCreated.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, AnonymousClass3.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(AnonymousClass3 anonymousClass3, View view2) {
                    String str3;
                    String uid2;
                    String secUid;
                    int i;
                    DuxSwitch duxSwitch3 = SpecialFollowTeachDialog.this.f39switch;
                    if (duxSwitch3 != null) {
                        duxSwitch3.setEnabled(false);
                    }
                    SpecialFollowTeachDialog specialFollowTeachDialog = SpecialFollowTeachDialog.this;
                    DuxSwitch duxSwitch4 = specialFollowTeachDialog.f39switch;
                    if (duxSwitch4 != null && duxSwitch4.isChecked()) {
                        str3 = "special_follow";
                    } else {
                        str3 = "special_follow_cancel";
                    }
                    specialFollowTeachDialog.mobDialogAction(str3);
                    C19456510xU c19456510xU2 = C19456510xU.LIZIZ;
                    User user3 = SpecialFollowTeachDialog.this.user;
                    String str4 = "";
                    if (user3 == null || (uid2 = user3.getUid()) == null) {
                        uid2 = "";
                    }
                    User user4 = SpecialFollowTeachDialog.this.user;
                    String simpleName = null;
                    if (user4 != null) {
                        secUid = user4.getSecUid();
                    } else {
                        secUid = null;
                    }
                    DuxSwitch duxSwitch5 = SpecialFollowTeachDialog.this.f39switch;
                    if (duxSwitch5 != null && duxSwitch5.isChecked()) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    SpecialFollowTeachDialog specialFollowTeachDialog2 = SpecialFollowTeachDialog.this;
                    String str5 = specialFollowTeachDialog2.enterFrom;
                    if (str5 != null) {
                        str4 = str5;
                    }
                    c19456510xU2.LIZJ(uid2, secUid, i, str4, "special_follow_popup", null, null, specialFollowTeachDialog2, -1, new ALambdaS922S0100000_38(specialFollowTeachDialog2, 396));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass3.toString());
                            sb.append(',');
                            if (view2 != null) {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.special.SpecialFollowTeachDialog$onViewCreated$3", "com_ss_android_ugc_aweme_following_special_SpecialFollowTeachDialog$onViewCreated$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_x_res_0x7f0a19ab), new ACListenerS41S0100000_3(this, 339));
        C06R8 c06r8 = this.callback;
        if (c06r8 != null) {
            c06r8.LIZLLL();
        }
        mobDialogAction("show");
        setAccessibilityDelegate();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Serializable serializable;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Bundle arguments = getArguments();
        String string = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("user");
        } else {
            serializable = null;
        }
        this.user = (User) serializable;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string = arguments2.getString("enter_from");
        }
        this.enterFrom = string;
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d11fb, viewGroup, false);
    }
}
