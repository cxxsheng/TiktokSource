package com.ss.android.ugc.aweme.closefriends.moment.dialog;

import X.C1050820dLJ;
import X.C1121080fAd;
import X.C114A;
import X.C114B;
import X.C114G;
import X.C1401780mTN;
import X.C1402080mTr;
import X.C1HGI;
import X.C963780b4v;
import X.InterfaceC1057810dWa;
import X.InterfaceC1402070mTq;
import X.InterfaceC1402090mTs;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.browse.EnableMomentBrowseRecord;
import com.ss.android.ugc.aweme.closefriends.moment.api.VisitorListForVideo;
import com.ss.android.ugc.aweme.closefriends.moment.dialog.MomentBrowseRecordDialogFragment;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseItem;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseRecordListDialogParams;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes24.dex */
public final class MomentBrowseRecordDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C1402080mTr Companion = new Object() { // from class: X.0mTr
    };
    public boolean lastStateIsOnStop;
    public Aweme mAweme;
    public InterfaceC1402070mTq mBrowseRecordListener;
    public String mBrowseStatus;
    public String mEnterFrom;
    public String mEnterMethod;
    public String mInsertUid;
    public boolean mLastRequestError;
    public long mPlayCount;
    public long mPlayUvCount;
    public TextView mTitleTv;
    public List<BrowseItem> mVisibleVisitors;
    public boolean isFirstMobDialogShow = true;
    public final Lazy mBrowseRecordViewModel$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS860S0100000_29(this, 161));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/closefriends/moment/dialog/MomentBrowseRecordDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "MomentBrowseRecordDialogFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    private final InterfaceC1402090mTs getMBrowseRecordViewModel() {
        return (InterfaceC1402090mTs) this.mBrowseRecordViewModel$delegate.getValue();
    }

    public final void notifyBrowseRecordChange() {
        InterfaceC1402070mTq interfaceC1402070mTq = this.mBrowseRecordListener;
        if (interfaceC1402070mTq != null) {
            interfaceC1402070mTq.LIZ(this.mVisibleVisitors, this.mPlayUvCount, this.mBrowseStatus);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (this.lastStateIsOnStop) {
            mobDialogShow();
        }
    }

    public MomentBrowseRecordDialogFragment() {
        setStyle(0, R.style.__res_0x7f12077b);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        String aid;
        super.onStart();
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        EventBusWrapper.post(new C1401780mTN(false, aid, this.mPlayUvCount));
    }

    private final void mobDialogShow() {
        int browseType = getBrowseType();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "close_friends_moment");
        eventMapBuilderNewBuilder.appendParam("show_type", browseType);
        eventMapBuilderNewBuilder.appendParam("enter_method", this.mEnterMethod);
        eventMapBuilderNewBuilder.appendParam("show_cnt", this.mPlayUvCount);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_play_list_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.moment.dialog.MomentBrowseRecordDialogFragment", "com.ss.android.ugc.aweme.closefriends.moment.dialog.MomentBrowseRecordDialogFragment", "mobDialogShow", "()V", "0");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Window window;
        super.onStop();
        this.mEnterMethod = "";
        this.lastStateIsOnStop = true;
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                Dialog dialog = getDialog();
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    window.setWindowAnimations(R.style.__res_0x7f120920);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom.di.mom20", "osto", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void updateNewTitle() {
        if (this.mPlayUvCount > 0) {
            TextView textView = this.mTitleTv;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this.mTitleTv;
            if (textView2 != null) {
                textView2.setText(getPanelTitleText(this.mPlayUvCount));
                return;
            }
            return;
        }
        TextView textView3 = this.mTitleTv;
        if (textView3 == null) {
            return;
        }
        textView3.setVisibility(4);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final int getBrowseType() {
        String str;
        if (!this.mLastRequestError && (str = this.mBrowseStatus) != null) {
            switch (str.hashCode()) {
                case -1289159393:
                    if (str.equals("expire")) {
                        return 2;
                    }
                    break;
                case -1009631043:
                    if (!str.equals("no_visible_viewer")) {
                        return 0;
                    }
                    return 3;
                case 818763344:
                    if (!str.equals("no_viewer")) {
                        return 0;
                    }
                    return 3;
                case 1001272235:
                    if (str.equals("with_viewer")) {
                        return 1;
                    }
                    break;
            }
        }
        return 0;
    }

    public final MomentBrowseRecordDialogFragment setBrowseRecordListener(InterfaceC1402070mTq listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mBrowseRecordListener = listener;
        return this;
    }

    private final String getDisplayCount(long j) {
        String strLIZ = C1HGI.LIZ(j);
        if (strLIZ == null) {
            return String.valueOf(j);
        }
        return strLIZ;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            dismissAllowingStateLoss();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onBrowseRecordUpdateEvent(C963780b4v event) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.isFirstMobDialogShow) {
            Boolean bool = event.LJFF;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            this.mLastRequestError = zBooleanValue;
            this.isFirstMobDialogShow = false;
            mobDialogShow();
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        EventBusWrapper.post(new C1121080fAd(true, "type_cf_browse_record_window"));
        return dialogOnCreateDialog;
    }

    private final String getPanelTitleText(long j) {
        String displayCount = getDisplayCount(j);
        String stringValue = SettingsManager.getInstance().getStringValue("new_moment_browse_record_panel_title", "%s 位密友看过");
        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
        String str = String.format(stringValue, Arrays.copyOf(new Object[]{displayCount}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        String aid;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        Aweme aweme = this.mAweme;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        EventBusWrapper.post(new C1401780mTN(true, aid, this.mPlayUvCount));
        EventBusWrapper.post(new C1121080fAd(false, "type_cf_browse_record_window"));
    }

    private final String combineCountAndSettings(String str, long j) {
        String displayCount = getDisplayCount(j);
        if (str != null) {
            String str2 = String.format(str, Arrays.copyOf(new Object[]{displayCount}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0055, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, r6.mInsertUid) == false) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void checkShouldShowToast(java.lang.Boolean r7, java.util.List<com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseItem> r8) {
        /*
            r6 = this;
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r0 == 0) goto L9
            return
        L9:
            java.lang.String r0 = r6.mInsertUid
            r1 = 1
            r4 = 0
            if (r0 == 0) goto L16
            int r0 = r0.length()
            if (r0 != 0) goto L16
            return
        L16:
            java.lang.String r0 = r6.mInsertUid
            if (r0 == 0) goto L33
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 != r1) goto L33
            if (r8 == 0) goto L98
            boolean r0 = r8.isEmpty()
            if (r0 != r1) goto L35
        L28:
            android.content.Context r1 = r6.getContext()
            r0 = 2131832364(0x7f112e2c, float:1.929778E38)
            com.bytedance.dux.toast.DuxToast.showToast(r1, r0, r4)
            return
        L33:
            if (r8 == 0) goto L98
        L35:
            boolean r0 = X.C1748690vUu.LIZIZ(r8)
            if (r0 == r1) goto L3c
            r1 = 0
        L3c:
            r5 = 0
            if (r1 == 0) goto L5a
            java.lang.Object r0 = r8.get(r4)
            com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseItem r0 = (com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseItem) r0
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getUser()
            if (r0 == 0) goto L58
            java.lang.String r1 = r0.getUid()
        L4f:
            java.lang.String r0 = r6.mInsertUid
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L5c
            goto L28
        L58:
            r1 = r5
            goto L4f
        L5a:
            if (r8 == 0) goto L98
        L5c:
            java.util.Iterator r3 = r8.iterator()
        L60:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L98
            java.lang.Object r2 = r3.next()
            com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseItem r2 = (com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseItem) r2
            com.ss.android.ugc.aweme.profile.model.User r0 = r2.getUser()
            if (r0 == 0) goto L96
            java.lang.String r1 = r0.getUid()
        L76:
            java.lang.String r0 = r6.mInsertUid
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L60
            java.lang.Integer r0 = r2.getSourceType()
            if (r0 == 0) goto L8b
            int r1 = r0.intValue()
            r0 = 2
            if (r1 == r0) goto L60
        L8b:
            android.content.Context r1 = r6.getContext()
            r0 = 2131832363(0x7f112e2b, float:1.9297778E38)
            com.bytedance.dux.toast.DuxToast.showToast(r1, r0, r4)
            goto L60
        L96:
            r1 = r5
            goto L76
        L98:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.moment.dialog.MomentBrowseRecordDialogFragment.checkShouldShowToast(java.lang.Boolean, java.util.List):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Serializable serializable;
        Aweme aweme;
        Serializable serializable2;
        VisitorListForVideo visitorListForVideo;
        long j;
        String string;
        String string2;
        String string3;
        String string4;
        String str;
        String aid;
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        String aid2 = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("aweme");
        } else {
            serializable = null;
        }
        if (serializable instanceof Aweme) {
            aweme = (Aweme) serializable;
        } else {
            aweme = null;
        }
        this.mAweme = aweme;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            serializable2 = arguments2.getSerializable("visitor_list_for_video");
        } else {
            serializable2 = null;
        }
        if (serializable2 instanceof VisitorListForVideo) {
            visitorListForVideo = (VisitorListForVideo) serializable2;
        } else {
            visitorListForVideo = null;
        }
        long j2 = 0;
        if (visitorListForVideo != null) {
            this.mVisibleVisitors = visitorListForVideo.getVisitorList();
            this.mPlayUvCount = visitorListForVideo.getPlayUvCount();
        } else {
            Bundle arguments3 = getArguments();
            if (arguments3 != null) {
                j = arguments3.getLong("play_uv_count", 0L);
            } else {
                j = 0;
            }
            this.mPlayUvCount = j;
        }
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            j2 = arguments4.getLong("play_count", 0L);
        }
        this.mPlayCount = j2;
        Bundle arguments5 = getArguments();
        String str2 = "";
        if (arguments5 == null || (string = arguments5.getString("browse_status", "")) == null) {
            string = "";
        }
        this.mBrowseStatus = string;
        Bundle arguments6 = getArguments();
        if (arguments6 == null || (string2 = arguments6.getString("enter_method", "")) == null) {
            string2 = "";
        }
        this.mEnterMethod = string2;
        Bundle arguments7 = getArguments();
        if (arguments7 == null || (string3 = arguments7.getString("enter_from", "close_friends_activity")) == null) {
            string3 = "";
        }
        this.mEnterFrom = string3;
        Bundle arguments8 = getArguments();
        if (arguments8 == null || (string4 = arguments8.getString("insert_uid_with_digg_notice", "")) == null) {
            string4 = "";
        }
        this.mInsertUid = string4;
        this.mTitleTv = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
        updateNewTitle();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_close);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 1568));
        }
        InterfaceC1402090mTs mBrowseRecordViewModel = getMBrowseRecordViewModel();
        if (mBrowseRecordViewModel != null) {
            mBrowseRecordViewModel.Gx0();
        }
        InterfaceC1402090mTs mBrowseRecordViewModel2 = getMBrowseRecordViewModel();
        if (mBrowseRecordViewModel2 != null) {
            EnableMomentBrowseRecord.LIZ.getClass();
            if (EnableMomentBrowseRecord.LIZ()) {
                i = 2;
            } else {
                i = 1;
            }
            mBrowseRecordViewModel2.Jv(i);
        }
        InterfaceC1402090mTs mBrowseRecordViewModel3 = getMBrowseRecordViewModel();
        if (mBrowseRecordViewModel3 != null) {
            EnableMomentBrowseRecord.LIZ.getClass();
            mBrowseRecordViewModel3.NS0(EnableMomentBrowseRecord.LIZ());
        }
        InterfaceC1402090mTs mBrowseRecordViewModel4 = getMBrowseRecordViewModel();
        if (mBrowseRecordViewModel4 != null) {
            Aweme aweme2 = this.mAweme;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            mBrowseRecordViewModel4.zb1(this.mPlayUvCount, aid2);
        }
        if (Intrinsics.areEqual(this.mEnterFrom, "from_friends_tab")) {
            str = "homepage_familiar";
        } else {
            str = "close_friends_moment_video_play_list";
        }
        C114G c114g = C114G.LIZIZ;
        Aweme aweme3 = this.mAweme;
        if (aweme3 != null && (aid = aweme3.getAid()) != null) {
            str2 = aid;
        }
        long j3 = this.mPlayCount;
        String str3 = this.mBrowseStatus;
        EnableMomentBrowseRecord.LIZ.getClass();
        Fragment fragmentLIZJ = c114g.LIZJ(new BrowseRecordListDialogParams(str2, j3, str3, str, false, false, this.mInsertUid, null, "close_friends_moment_video_play_list", false, 0L, Boolean.valueOf(EnableMomentBrowseRecord.LIZ()), Boolean.valueOf(EnableMomentBrowseRecord.LIZ()), Boolean.valueOf(EnableMomentBrowseRecord.LIZ()), null));
        if (fragmentLIZJ instanceof InterfaceC1057810dWa) {
            ((InterfaceC1057810dWa) fragmentLIZJ).onCommentRootChange(C1050820dLJ.LIZ(this.mAweme));
        }
        if (fragmentLIZJ instanceof C114B) {
            ((C114B) fragmentLIZJ).setBrowseRecordListListener(new C114A() { // from class: X.0mTu
                @Override // X.C114A
                public final void LIZ(String str4) {
                    MomentBrowseRecordDialogFragment momentBrowseRecordDialogFragment = this.LIZ;
                    momentBrowseRecordDialogFragment.mBrowseStatus = str4;
                    momentBrowseRecordDialogFragment.notifyBrowseRecordChange();
                }

                @Override // X.C114A
                public final void LIZIZ(long j4, long j5) {
                    MomentBrowseRecordDialogFragment momentBrowseRecordDialogFragment = this.LIZ;
                    momentBrowseRecordDialogFragment.mPlayCount = j4;
                    momentBrowseRecordDialogFragment.mPlayUvCount = j5;
                    momentBrowseRecordDialogFragment.updateNewTitle();
                    this.LIZ.notifyBrowseRecordChange();
                }

                @Override // X.C114A
                public final void LIZJ(Boolean bool, List list) {
                    MomentBrowseRecordDialogFragment momentBrowseRecordDialogFragment = this.LIZ;
                    momentBrowseRecordDialogFragment.mVisibleVisitors = list;
                    momentBrowseRecordDialogFragment.checkShouldShowToast(bool, list);
                    this.LIZ.notifyBrowseRecordChange();
                }
            });
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.jjd, fragmentLIZJ);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        c114g.LIZLLL(this.mAweme, this.mBrowseStatus, "close_friends_moment", this.mEnterMethod, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        EventBusWrapper.register(this);
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1007, viewGroup, false);
    }
}
