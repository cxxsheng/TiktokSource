package com.ss.android.ugc.aweme.profile.ui.widget;

import X.C05P4;
import X.C108Q;
import X.C819590Vyk;
import X.InterfaceC539680KzL;
import Y.ACListenerS40S0100000_2;
import Y.AContinuationS658S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes23.dex */
public final class RemindUserCompleteProfileDialog extends AppCompatDialog implements C108Q, InterfaceC539680KzL {
    public static final C05P4 Companion = new Object() { // from class: X.05P4
    };
    public final Bundle argument;
    public final AvatarPresenter avatarPresent;
    public final boolean completeAvatar;
    public final boolean completeNickname;
    public String localAvatarPath;
    public final Context myContext;
    public UserPresenter userPresent;

    @Override // X.C108Q
    public void onAllUpdateFinish(boolean z) {
    }

    public void onChooseAvatarFailed() {
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        KeyboardUtils.dismissKeyboard(findViewById(R.id.jcf));
        super.cancel();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        KeyboardUtils.dismissKeyboard(findViewById(R.id.jcf));
        super.dismiss();
    }

    @Override // X.InterfaceC539680KzL
    public void onAvatarUploadFailed(Exception exc) {
        ((DmtStatusView) findViewById(R.id.uje)).reset();
    }

    @Override // X.InterfaceC539680KzL
    public void onAvatarUploadSuccess(AvatarUri avatarUri) {
        if (avatarUri == null) {
            DmtToast.makeNegativeToast(getContext(), R.string.__res_0x7f1101c1).show();
            return;
        }
        UserPresenter userPresenter = this.userPresent;
        if (userPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userPresent");
            userPresenter = null;
        }
        userPresenter.updateAvatar(avatarUri.getUri());
    }

    @Override // X.InterfaceC539680KzL
    public void onChooseAvatarSuccess(String str) {
        if (str == null) {
            return;
        }
        this.localAvatarPath = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file://");
        sb.append(str);
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        Fresco.getImagePipeline().evictFromCache(uri);
        FrescoHelper.LJIILIIL((RemoteImageView) findViewById(R.id.avatar), uri.toString(), (int) UIUtils.dip2Px(getContext(), 84.0f), (int) UIUtils.dip2Px(getContext(), 84.0f));
        ((TextView) findViewById(R.id.right_btn)).setEnabled(true);
        ((TextView) findViewById(R.id.right_btn)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060156));
        ((TextView) findViewById(R.id.euz)).setText(R.string.__res_0x7f116723);
    }

    private final void updateUI(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    findViewById(R.id.jc__res_0x7f0a404f).setVisibility(8);
                    findViewById(R.id.lwv).setVisibility(8);
                    ((TextView) findViewById(R.id.title)).setText(R.string.__res_0x7f11635f);
                    updateUI(1);
                    return;
                }
                return;
            }
            ((GenericDraweeHierarchy) ((DraweeView) findViewById(R.id.avatar)).getHierarchy()).setPlaceholderImage(R.drawable.__res_0x7f085152, ScalingUtils.ScaleType.CENTER_CROP);
            ((ImageView) findViewById(R.id.avatar)).setVisibility(0);
            findViewById(R.id.euz).setVisibility(0);
            ((TextView) findViewById(R.id.right_btn)).setText(R.string.__res_0x7f11635c);
            ((TextView) findViewById(R.id.right_btn)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.TextReverse3));
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.argument.getString("enter_from"));
            eventMapBuilderNewBuilder.appendParam("enter_method", this.argument.getString("enter_method"));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("add_head_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.widget.RemindUserCompleteProfileDialog", "com.ss.android.ugc.aweme.profile.ui.widget.RemindUserCompleteProfileDialog", "updateUI", "(I)V", "0");
            return;
        }
        findViewById(R.id.jc__res_0x7f0a404f).setVisibility(0);
        findViewById(R.id.lwv).setVisibility(0);
        if (this.completeNickname && this.completeAvatar) {
            ((TextView) findViewById(R.id.right_btn)).setText(R.string.__res_0x7f11635e);
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", this.argument.getString("enter_from"));
        eventMapBuilderNewBuilder2.appendParam("enter_method", this.argument.getString("enter_method"));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_nickname_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.ui.widget.RemindUserCompleteProfileDialog", "com.ss.android.ugc.aweme.profile.ui.widget.RemindUserCompleteProfileDialog", "updateUI", "(I)V", "0");
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        Activity activity;
        super.onCreate(bundle);
        requestWindowFeature(1);
        Window window = getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
        }
        setContentView(LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2a6a, (ViewGroup) null));
        String string = this.argument.getString("enter_method");
        if (string != null) {
            int iHashCode = string.hashCode();
            if (iHashCode != -1268958287) {
                if (iHashCode == 950398559 && string.equals(UGCMonitor.EVENT_COMMENT)) {
                    this.userPresent = new UserPresenter(3);
                    ((TextView) findViewById(R.id.title)).setText(R.string.__res_0x7f111677);
                    if (this.completeNickname) {
                        if (this.completeAvatar) {
                            ((TextView) findViewById(R.id.uvg)).setText(R.string.__res_0x7f111678);
                        } else {
                            ((TextView) findViewById(R.id.uvg)).setText(R.string.__res_0x7f111679);
                        }
                    } else if (this.completeAvatar) {
                        ((TextView) findViewById(R.id.uvg)).setText(R.string.__res_0x7f11167a);
                    }
                }
            } else if (string.equals("follow")) {
                this.userPresent = new UserPresenter(2);
                ((TextView) findViewById(R.id.title)).setText(R.string.__res_0x7f1131f4);
                if (this.completeNickname) {
                    if (this.completeAvatar) {
                        ((TextView) findViewById(R.id.uvg)).setText(R.string.__res_0x7f1131f5);
                    } else {
                        ((TextView) findViewById(R.id.uvg)).setText(R.string.__res_0x7f1131f6);
                    }
                } else if (this.completeAvatar) {
                    ((TextView) findViewById(R.id.uvg)).setText(R.string.__res_0x7f1131f7);
                }
            }
        }
        if (this.completeNickname) {
            updateUI(0);
        } else if (this.completeAvatar) {
            updateUI(1);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.avatar), new ACListenerS40S0100000_2(this, 3588));
        ((TextView) findViewById(R.id.jcf)).addTextChangedListener(new SimpleTextWatcher() { // from class: X.05Ld
            @Override // com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher, android.text.TextWatcher
            public final void afterTextChanged(Editable s) {
                boolean z;
                String string2;
                Intrinsics.checkNotNullParameter(s, "s");
                if (Character.codePointCount(s, 0, s.length()) > 20) {
                    int selectionEnd = Selection.getSelectionEnd(s);
                    String string3 = "";
                    if (selectionEnd == 0) {
                        string2 = "";
                    } else {
                        string2 = s.subSequence(0, selectionEnd).toString();
                    }
                    if (selectionEnd != s.length()) {
                        string3 = s.subSequence(selectionEnd, s.length()).toString();
                    }
                    int iCodePointCount = Character.codePointCount(string3, 0, string3.length());
                    StringBuilder sb = new StringBuilder();
                    int i = 20 - iCodePointCount;
                    for (int i2 = 0; i2 < i; i2++) {
                        sb.append(Character.toChars(Character.codePointAt(string2, sb.length())));
                    }
                    sb.append(string3);
                    Selection.setSelection(s, RangesKt___RangesKt.coerceAtMost(s.length() - string3.length(), s.length()));
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    DmtToast.makeNegativeToast(appContextManager.getApplicationContext(), appContextManager.getApplicationContext().getString(R.string.__res_0x7f110d33)).show();
                }
                if (s.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ((ImageView) this.a.findViewById(R.id.btn_clear)).setVisibility(4);
                    ((TextView) this.a.findViewById(R.id.right_btn)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getContext().getResources(), R.color.TextReverse3));
                    ((TextView) this.a.findViewById(R.id.right_btn)).setEnabled(false);
                } else {
                    ((ImageView) this.a.findViewById(R.id.btn_clear)).setVisibility(0);
                    ((TextView) this.a.findViewById(R.id.right_btn)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getContext().getResources(), R.color.__res_0x7f060156));
                    ((TextView) this.a.findViewById(R.id.right_btn)).setEnabled(true);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.btn_clear), new ACListenerS40S0100000_2(this, 3589));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.os6), new ACListenerS40S0100000_2(this, 3590));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.right_btn), new ACListenerS40S0100000_2(this, 3591));
        ((DmtStatusView) findViewById(R.id.uje)).setBuilder(DmtStatusView.Builder.createDefaultBuilder(this.myContext));
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.05k9
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                if (this.a.findViewById(R.id.jc__res_0x7f0a404f).getVisibility() == 0) {
                    Task.delay(100L).continueWith(new AContinuationS658S0100000_2(this.a, 13), Task.UI_THREAD_EXECUTOR);
                }
            }
        });
        ((TextView) findViewById(R.id.right_btn)).setEnabled(false);
        UserPresenter userPresenter = this.userPresent;
        if (userPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("userPresent");
            userPresenter = null;
        }
        userPresenter.bindView(this);
        this.avatarPresent.bindView(this);
        AvatarPresenter avatarPresenter = this.avatarPresent;
        Context context = this.myContext;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        avatarPresenter.initHeadUploadHelper(activity, null);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
    }

    @Override // X.C108Q
    public void onHitIllegalMsg(String str, boolean z) {
        ((DmtStatusView) findViewById(R.id.uje)).reset();
    }

    @Override // X.C108Q
    public void onUserUpdateFailed(Exception exc, int i) {
        ((DmtStatusView) findViewById(R.id.uje)).reset();
        C819590Vyk.LJFF(this.myContext, exc, R.string.__res_0x7f1170f7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemindUserCompleteProfileDialog(Context myContext, Bundle argument) {
        super(myContext);
        Intrinsics.checkNotNullParameter(myContext, "myContext");
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.myContext = myContext;
        this.argument = argument;
        this.avatarPresent = new AvatarPresenter();
        this.completeAvatar = argument.getBoolean("complete_avatar");
        this.completeNickname = argument.getBoolean("complete_nickname");
    }

    public final void onActivityResult(int i, int i2, Intent intent) {
        this.avatarPresent.onActivityResult(i, i2, intent);
    }

    @Override // X.C108Q
    public void onUserInfoReviewResult(int i, User data, String toast, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(toast, "toast");
        if (i == 2) {
            onHitIllegalMsg(toast, z);
            return;
        }
        if (i == 1) {
            onHitIllegalMsg(toast, z);
        }
        if (i2 != 0) {
            if (i2 == 4) {
                FrescoHelper.LJIIJJI(data.getAvatarMedium(), (RemoteImageView) findViewById(R.id.avatar));
                if (i == 0) {
                    DmtToast.makePositiveToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f117086).show();
                }
                dismiss();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", this.argument.getString("enter_from"));
                eventMapBuilderNewBuilder.appendParam("enter_method", this.argument.getString("enter_method"));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("add_head_success", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.widget.RemindUserCompleteProfileDialog", "com.ss.android.ugc.aweme.profile.ui.widget.RemindUserCompleteProfileDialog", "onUserInfoReviewResult", "(ILcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;ZI)V", "0");
                ((DmtStatusView) findViewById(R.id.uje)).reset();
                return;
            }
            return;
        }
        if (this.completeAvatar) {
            updateUI(2);
        } else {
            dismiss();
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", this.argument.getString("enter_from"));
        eventMapBuilderNewBuilder2.appendParam("enter_method", this.argument.getString("enter_method"));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_nickname_success", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.ui.widget.RemindUserCompleteProfileDialog", "com.ss.android.ugc.aweme.profile.ui.widget.RemindUserCompleteProfileDialog", "onUserInfoReviewResult", "(ILcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;ZI)V", "0");
        ((DmtStatusView) findViewById(R.id.uje)).reset();
    }
}
