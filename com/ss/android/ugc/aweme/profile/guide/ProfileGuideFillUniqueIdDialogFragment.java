package com.ss.android.ugc.aweme.profile.guide;

import X.C0L1H;
import X.C108Q;
import X.C10TK;
import X.C10TL;
import X.C1147660frV;
import X.C19400710oU;
import X.C19400810oV;
import X.C19401210oZ;
import X.C19402110oi;
import X.C819590Vyk;
import Y.ACListenerS259S0200000_38;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS560S0100000_38;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.cert.TwiceVerifyManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.api.UniqueIdApi;
import com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment;
import com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillUniqueIdDialogFragment;
import com.ss.android.ugc.aweme.profile.guide.UniqueIdPage;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.ExecutionException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class ProfileGuideFillUniqueIdDialogFragment extends ProfileGuideBottomSheetDialogFragment implements C108Q, TextWatcher, ViewTreeObserver.OnGlobalLayoutListener {
    public static final C19400710oU Companion = new C19400710oU();
    public static String recId = "";
    public DmtTextView mAction;
    public ImageView mClear;
    public final String mCurrentUniqueId;
    public boolean mHasTouchEdit;
    public View mRootLayout;
    public DmtStatusView mStatusView;
    public TextView mSubTitle;
    public DmtTextView mTips;
    public TextView mTitle;
    public C19402110oi mTwiceCheck;
    public EditText mUniqueId;
    public final UserPresenter mUserPresenter;
    public final Rect mRawRect = new Rect();
    public final int mKeyboardThresholdHeight = UnitUtils.dp2px(80.0d);

    @JvmStatic
    public static final DialogFragment show(FragmentManager fragmentManager, Bundle bundle) {
        Companion.getClass();
        return C19400710oU.LIZ(fragmentManager, bundle);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public String getEventName() {
        return "guide_profile_awemeid";
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public String getFlowType() {
        return "id";
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/guide/ProfileGuideFillUniqueIdDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ProfileGuideFillUniqueIdDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public void setPeekHeight() {
    }

    @JvmStatic
    public static final ProfileGuideFillUniqueIdDialogFragment newInstance() {
        Companion.getClass();
        return new ProfileGuideFillUniqueIdDialogFragment();
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public int getPeekHeight() {
        return UnitUtils.dp2px(267.0d);
    }

    private final String getMobContent() {
        EditText editText = this.mUniqueId;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUniqueId");
            editText = null;
        }
        if (Intrinsics.areEqual(editText.getText().toString(), recId)) {
            return "default";
        }
        return "not_default";
    }

    public final void actionSave() {
        mobSave();
        EditText editText = this.mUniqueId;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUniqueId");
            editText = null;
        }
        saveUserId(editText.getText().toString());
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public void onDialogShow() {
        super.onDialogShow();
        String str = C10TL.LIZIZ;
        C10TL c10tlLIZ = C10TK.LIZ();
        c10tlLIZ.LIZ.storeInt("profile_guide_fill_unique_id_times_v2", c10tlLIZ.LIZ.getInt("profile_guide_fill_unique_id_times_v2", 0) + 1);
    }

    public ProfileGuideFillUniqueIdDialogFragment() {
        UserPresenter userPresenter = new UserPresenter(4);
        userPresenter.bindView(this);
        this.mUserPresenter = userPresenter;
        this.mCurrentUniqueId = AccountProxyService.userService().getCurUser().getUniqueId();
    }

    private final void mobSave() {
        String string;
        String eventName = getEventName();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", "save");
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("enter_from");
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", string);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillUniqueIdDialogFragment", "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillUniqueIdDialogFragment", "mobSave", "()V", "0");
    }

    private final void mobUploadSuccess() {
        String string;
        String eventName = getEventName();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", "upload_success");
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("enter_from");
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", string);
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, getMobContent());
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillUniqueIdDialogFragment", "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillUniqueIdDialogFragment", "mobUploadSuccess", "()V", "0");
    }

    public final void mobAbandon() {
        String string;
        String eventName = getEventName();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", "abandon");
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("enter_from");
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", string);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillUniqueIdDialogFragment", "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillUniqueIdDialogFragment", "mobAbandon", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public void mobExit() {
        String string;
        String eventName = getEventName();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", "exit");
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("enter_from");
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", string);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillUniqueIdDialogFragment", "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillUniqueIdDialogFragment", "mobExit", "()V", "0");
    }

    public final void mobFinish() {
        String string;
        String eventName = getEventName();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", "finish");
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("enter_from");
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", string);
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, getMobContent());
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillUniqueIdDialogFragment", "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillUniqueIdDialogFragment", "mobFinish", "()V", "0");
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        boolean z;
        Rect rect = new Rect();
        View view = this.mRootLayout;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootLayout");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(view, rect);
        if (this.mRawRect.bottom - rect.bottom > this.mKeyboardThresholdHeight) {
            z = true;
        } else {
            z = false;
        }
        setCanDrag(!z);
    }

    public final void onFirstTouchEditText() {
        this.mHasTouchEdit = true;
        EditText editText = this.mUniqueId;
        DmtTextView dmtTextView = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUniqueId");
            editText = null;
        }
        editText.setCursorVisible(true);
        ImageView imageView = this.mClear;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mClear");
            imageView = null;
        }
        imageView.setImageResource(R.drawable.__res_0x7f0850a1);
        EditText editText2 = this.mUniqueId;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUniqueId");
            editText2 = null;
        }
        editText2.setGravity(8388627);
        DmtTextView dmtTextView2 = this.mTips;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTips");
            dmtTextView2 = null;
        }
        dmtTextView2.setVisibility(0);
        EditText editText3 = this.mUniqueId;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUniqueId");
            editText3 = null;
        }
        Editable text = editText3.getText();
        EditText editText4 = this.mUniqueId;
        if (editText4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUniqueId");
            editText4 = null;
        }
        Selection.setSelection(text, editText4.getText().length());
        DmtTextView dmtTextView3 = this.mTips;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTips");
        } else {
            dmtTextView = dmtTextView3;
        }
        TimonTransmit.android_view_View_post(dmtTextView, new Runnable() { // from class: X.04qb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                EditText editText5 = this.a.mUniqueId;
                if (editText5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mUniqueId");
                    editText5 = null;
                }
                KeyboardUtils.openKeyboardImplicit(editText5);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        int i;
        ProfileGuideBottomSheetDialogFragment.QuitToastType currentQuitType = getCurrentQuitType();
        EditText editText = this.mUniqueId;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUniqueId");
            editText = null;
        }
        KeyboardUtils.dismissKeyboard(editText);
        DmtTextView dmtTextView = this.mAction;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAction");
            dmtTextView = null;
        }
        if (dmtTextView.isEnabled() && currentQuitType != ProfileGuideBottomSheetDialogFragment.QuitToastType.SLIDE_DOWN_TYPE) {
            EditText editText3 = this.mUniqueId;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUniqueId");
            } else {
                editText2 = editText3;
            }
            Editable text = editText2.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            if (text.length() != 0) {
                int i2 = C19401210oZ.LIZ[currentQuitType.ordinal()];
                if (i2 != 1) {
                    i = R.string.__res_0x7f110cca;
                    if (i2 != 2 && i2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    i = R.string.__res_0x7f113616;
                }
                DmtDialog.Builder builder = new DmtDialog.Builder(getContext());
                builder.setPositiveButton(R.string.__res_0x7f11772f, new ACListenerS560S0100000_38(this, 3));
                builder.setNegativeButton(i, new ACListenerS259S0200000_38(currentQuitType, this, 5));
                builder.setMessage(R.string.__res_0x7f117768);
                builder.setEnableClose(false);
                Dialog dialogShowDefaultDialog = builder.create().showDefaultDialog();
                dialogShowDefaultDialog.setCancelable(false);
                dialogShowDefaultDialog.setCanceledOnTouchOutside(false);
                return;
            }
        }
        dismiss(true);
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment
    public void dismiss(boolean z) {
        EditText editText = this.mUniqueId;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUniqueId");
            editText = null;
        }
        KeyboardUtils.dismissKeyboard(editText);
        super.dismiss(z);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setSoftInputMode(19);
        }
    }

    @Override // X.C108Q
    public void onAllUpdateFinish(boolean z) {
        if (isViewValid()) {
            DmtStatusView dmtStatusView = this.mStatusView;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
                dmtStatusView = null;
            }
            dmtStatusView.reset();
        }
    }

    private final void getRecommendUniqueId(View view) throws Throwable {
        UniqueIdApi.LIZ.getClass();
        Object objCreate = RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(C19400810oV.LIZIZ).create(UniqueIdApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        ((UniqueIdApi) objCreate).getRecommendUniqueId().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<UniqueIdPage>() { // from class: X.05PI
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C819590Vyk.LJFF(this.a.getActivity(), e, R.string.__res_0x7f116154);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(UniqueIdPage uniqueIdPage) {
                UniqueIdPage t2 = uniqueIdPage;
                Intrinsics.checkNotNullParameter(t2, "t");
                if (t2.LJJLIIIJLJLI() != null) {
                    ProfileGuideFillUniqueIdDialogFragment.recId = String.valueOf(t2.LJJLIIIJLJLI());
                    EditText editText = this.a.mUniqueId;
                    ImageView imageView = null;
                    if (editText == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mUniqueId");
                        editText = null;
                    }
                    editText.setGravity(17);
                    EditText editText2 = this.a.mUniqueId;
                    if (editText2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mUniqueId");
                        editText2 = null;
                    }
                    editText2.setText(String.valueOf(t2.LJJLIIIJLJLI()));
                    EditText editText3 = this.a.mUniqueId;
                    if (editText3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mUniqueId");
                        editText3 = null;
                    }
                    editText3.setCursorVisible(false);
                    DmtTextView dmtTextView = this.a.mAction;
                    if (dmtTextView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAction");
                        dmtTextView = null;
                    }
                    dmtTextView.setEnabled(true);
                    ImageView imageView2 = this.a.mClear;
                    if (imageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mClear");
                    } else {
                        imageView = imageView2;
                    }
                    imageView.setVisibility(0);
                }
            }
        });
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        boolean z;
        int i = 0;
        boolean z2 = true;
        if (editable != null && editable.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        boolean z3 = !Intrinsics.areEqual(this.mCurrentUniqueId, String.valueOf(editable));
        DmtTextView dmtTextView = this.mAction;
        ImageView imageView = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAction");
            dmtTextView = null;
        }
        if (z || !z3) {
            z2 = false;
        }
        dmtTextView.setEnabled(z2);
        ImageView imageView2 = this.mClear;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mClear");
        } else {
            imageView = imageView2;
        }
        if (z) {
            i = 4;
        }
        imageView.setVisibility(i);
    }

    private final void mobUploadFail(Exception exc) {
        String message;
        String strValueOf;
        String string = null;
        if (exc instanceof ApiServerException) {
            strValueOf = ((ApiServerException) exc).getErrorMsg();
        } else {
            if (exc != null) {
                message = exc.getMessage();
            } else {
                message = null;
            }
            strValueOf = String.valueOf(message);
        }
        String eventName = getEventName();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", "upload_fail");
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("enter_from");
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", string);
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, getMobContent());
        eventMapBuilderNewBuilder.appendParam("failed_reason", strValueOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillUniqueIdDialogFragment", "com.ss.android.ugc.aweme.profile.guide.ProfileGuideFillUniqueIdDialogFragment", "mobUploadFail", "(Ljava/lang/Exception;)V", "0");
    }

    public final int saveUserId(String str) {
        if (getContext() == null) {
            return 0;
        }
        EditText editText = this.mUniqueId;
        EditText editText2 = null;
        DmtStatusView dmtStatusView = null;
        EditText editText3 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUniqueId");
            editText = null;
        }
        if (!Intrinsics.areEqual(editText.getText().toString(), this.mCurrentUniqueId)) {
            if (C1147660frV.LIZ(getContext(), str)) {
                this.mUserPresenter.updateUserId(str);
                DmtStatusView dmtStatusView2 = this.mStatusView;
                if (dmtStatusView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
                } else {
                    dmtStatusView = dmtStatusView2;
                }
                dmtStatusView.showLoading();
                return 1;
            }
            DmtStatusView dmtStatusView3 = this.mStatusView;
            if (dmtStatusView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
                dmtStatusView3 = null;
            }
            dmtStatusView3.setVisibility(8);
            EditText editText4 = this.mUniqueId;
            if (editText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUniqueId");
            } else {
                editText3 = editText4;
            }
            editText3.setText("");
            return 2;
        }
        EditText editText5 = this.mUniqueId;
        if (editText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUniqueId");
        } else {
            editText2 = editText5;
        }
        editText2.setText("");
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v30, types: [T, kotlin.Unit] */
    private final void initView(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k46);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.mRootLayout = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.action);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.mAction = dmtTextView;
        DmtStatusView dmtStatusView = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAction");
            dmtTextView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 3479));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.mTitle = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uvg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.mSubTitle = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            TextView textView = this.mTitle;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTitle");
                textView = null;
            }
            textView.setText(R.string.__res_0x7f117b0c);
            TextView textView2 = this.mSubTitle;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSubTitle");
                textView2 = null;
            }
            textView2.setText(R.string.__res_0x7f115dd5);
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zot);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        DmtTextView dmtTextView2 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.mTips = dmtTextView2;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTips");
            dmtTextView2 = null;
        }
        dmtTextView2.setVisibility(8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dur);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.mClear = imageView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mClear");
            imageView = null;
        }
        imageView.setImageResource(R.drawable.__res_0x7f08500f);
        ImageView imageView2 = this.mClear;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mClear");
            imageView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS40S0100000_2(this, 3480));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._30__res_0x7f0ac2aa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        EditText editText = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.mUniqueId = editText;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUniqueId");
            editText = null;
        }
        editText.addTextChangedListener(this);
        EditText editText2 = this.mUniqueId;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUniqueId");
            editText2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(editText2, new ACListenerS40S0100000_2(this, 3481));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lal);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, new ACListenerS40S0100000_2(this, 3482));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        DmtStatusView dmtStatusView2 = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.mStatusView = dmtStatusView2;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
        } else {
            dmtStatusView = dmtStatusView2;
        }
        dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(getContext()));
    }

    @Override // com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
        getRecommendUniqueId(view);
    }

    @Override // X.C108Q
    public void onUserUpdateFailed(Exception exc, int i) {
        mobUploadFail(exc);
        if (isViewValid()) {
            DmtStatusView dmtStatusView = this.mStatusView;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
                dmtStatusView = null;
            }
            dmtStatusView.reset();
        }
        Intrinsics.checkNotNull(exc);
        userUpdateFailed(exc, i);
    }

    @Override // X.C108Q
    public void onHitIllegalMsg(String str, boolean z) {
        mobUploadUserResult(false);
        if (isViewValid()) {
            DmtStatusView dmtStatusView = this.mStatusView;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
                dmtStatusView = null;
            }
            dmtStatusView.reset();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Context context = getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        DmtToast.makeNegativeToast(context, str).show();
        if (z) {
            dismiss(false);
        }
    }

    private final void userUpdateFailed(Exception exc, int i) {
        boolean zLIZ = false;
        if (i == 116) {
            if ((exc instanceof ExecutionException) && (exc.getCause() instanceof ApiServerException)) {
                exc = (Exception) exc.getCause();
                Intrinsics.checkNotNull(exc);
            }
            if (exc instanceof ApiServerException) {
                if (getActivity() != null) {
                    zLIZ = TwiceVerifyManager.LIZIZ().LIZ(getActivity(), exc, new SingleObserver<String>() { // from class: X.05PG
                        @Override // io.reactivex.SingleObserver
                        public final void onSubscribe(Disposable d) {
                            Intrinsics.checkNotNullParameter(d, "d");
                        }

                        @Override // io.reactivex.SingleObserver
                        public final void onSuccess(String t2) {
                            Intrinsics.checkNotNullParameter(t2, "t");
                            this.a.getClass();
                        }

                        @Override // io.reactivex.SingleObserver
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            C819590Vyk.LJFF(this.a.getContext(), e, R.string.__res_0x7f1170f7);
                        }
                    });
                }
                DmtStatusView dmtStatusView = null;
                if (!zLIZ) {
                    ApiServerException apiServerException = (ApiServerException) exc;
                    String strValueOf = String.valueOf(apiServerException.getErrorCode());
                    String errorMsg = apiServerException.getErrorMsg();
                    EditText editText = this.mUniqueId;
                    if (editText == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mUniqueId");
                        editText = null;
                    }
                    C1147660frV.LIZIZ(getContext(), strValueOf, errorMsg, editText.getText().toString());
                }
                DmtStatusView dmtStatusView2 = this.mStatusView;
                if (dmtStatusView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
                } else {
                    dmtStatusView = dmtStatusView2;
                }
                dmtStatusView.setVisibility(8);
                if (zLIZ) {
                    return;
                }
            } else {
                return;
            }
        }
        if (i != 116) {
            C819590Vyk.LJFF(getActivity(), exc, R.string.__res_0x7f1170f7);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2a65, viewGroup, false);
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        EditText editText = this.mUniqueId;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mUniqueId");
            editText = null;
        }
        Editable text = editText.getText();
        if (text.length() > 16) {
            DmtToast.makeNegativeToast(getActivity(), getString(R.string.__res_0x7f1156d5, "16")).show();
            int selectionEnd = Selection.getSelectionEnd(text);
            String strSubstring = text.toString().substring(0, 16);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            EditText editText3 = this.mUniqueId;
            if (editText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUniqueId");
                editText3 = null;
            }
            editText3.setText(strSubstring);
            EditText editText4 = this.mUniqueId;
            if (editText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mUniqueId");
            } else {
                editText2 = editText4;
            }
            Editable text2 = editText2.getText();
            if (selectionEnd > text2.length()) {
                selectionEnd = text2.length();
            }
            Selection.setSelection(text2, selectionEnd);
        }
    }

    @Override // X.C108Q
    public void onUserInfoReviewResult(int i, User user, String toast, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        if (i == 2) {
            onHitIllegalMsg(toast, z);
            return;
        }
        if (i == 1) {
            onHitIllegalMsg(toast, z);
        }
        mobUploadSuccess();
        if (isViewValid()) {
            DmtStatusView dmtStatusView = this.mStatusView;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
                dmtStatusView = null;
            }
            dmtStatusView.reset();
        }
        dismiss(false);
        if (i2 == 116) {
            EventBusWrapper.post(new C0L1H());
        }
    }
}
