package com.ss.android.ugc.aweme.closefriends.moment.view;

import X.C1044620dBJ;
import X.C1072340du1;
import X.C10784043n;
import X.C117W;
import X.C1404750mYA;
import X.C1404770mYC;
import X.C1405120mYl;
import X.C19362310iI;
import X.C1DCZ;
import X.C2219308g0;
import X.C382230Ery;
import X.InterfaceC1406370mam;
import X.InterfaceC675100QTh;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS142S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.closefriends.CloseFriendsDataService;
import com.ss.android.ugc.aweme.closefriends.experiment.MomentPublishMateDowngradeSetting;
import com.ss.android.ugc.aweme.closefriends.moment.view.MomentPublishPermissionDialogV2;
import com.ss.android.ugc.aweme.closefriends.relation.CloseFriendsDataCompactService;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsManageParams;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.aweme.views.RoundedLinearLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.closefriends.camera.bean.MomentPublishPermissionDialogResult;
import com.ss.ttm.player.MediaPlayer;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MomentPublishPermissionDialogV2 extends BottomSheetDialogFragment implements InterfaceC1406370mam {
    public static final C1404770mYC Companion = new Object() { // from class: X.0mYC
    };
    public static final List<Integer> availablePermissionList = CollectionsKt__CollectionsKt.arrayListOf(5, Integer.valueOf(C1405120mYl.LIZIZ.LIZJ()));
    public Integer lastSelectedPermission;
    public Function0<Unit> mobForShow;
    public Function1<? super MomentPublishPermissionDialogResult, Unit> onPermissionSetListener;
    public Function1<? super String, Unit> onPublishListener;
    public String publishBtnText;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public boolean showFriendsPermission = true;
    public final Lazy firstItemView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 146));
    public final Lazy secondItemView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 148));
    public List<Integer> showPermissionList = availablePermissionList;
    public int initialPermission = 5;
    public final Lazy selectedPermissionLiveData$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS833S0100000_2(this, 191));

    public static /* synthetic */ void getInitialPermission$annotations() {
    }

    public static /* synthetic */ void getLastSelectedPermission$annotations() {
    }

    public static /* synthetic */ void getShowPermissionList$annotations() {
    }

    /* renamed from: com.ss.android.ugc.aweme.closefriends.moment.view.MomentPublishPermissionDialogV2$showCloseFriendRelationDialogWithPublication$1, reason: invalid class name */
    /* loaded from: classes23.dex */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass1(Object obj) {
            super(0, obj, MomentPublishPermissionDialogV2.class, "dismiss", "dismiss()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((DialogFragment) this.receiver).dismiss();
        }
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final MomentPublishPermissionPanelItemV2 getFirstItemView() {
        return (MomentPublishPermissionPanelItemV2) this.firstItemView$delegate.getValue();
    }

    public final MomentPublishPermissionPanelItemV2 getSecondItemView() {
        return (MomentPublishPermissionPanelItemV2) this.secondItemView$delegate.getValue();
    }

    public final MutableLiveData<Integer> getSelectedPermissionLiveData() {
        return (MutableLiveData) this.selectedPermissionLiveData$delegate.getValue();
    }

    private final void initActionListeners() {
        getSelectedPermissionLiveData().observe(this, new AObjectS142S0100000_2(this, 67));
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.u6s);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS16S0200000_2(view_$_findCachedViewById, this, 356));
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        try {
            super.dismiss();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom.v.mom16", "dis", "java/lang/IllegalStateException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    private final void initPublishText() {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.u6s);
        if (view_$_findCachedViewById != null) {
            C1044620dBJ.LJJJLL(view_$_findCachedViewById, MomentService.INSTANCE.LJJJJLL().LIZ(44));
        }
        refreshPublishText(C1404750mYA.LIZ(this.publishBtnText, null, AppContextManager.INSTANCE.getApplicationContext()));
    }

    private final void initViews() {
        ((RoundedLinearLayout) _$_findCachedViewById(R.id.s___res_0x7f0a7ed9)).setRadius(UnitUtils.dp2px(12.0d));
        initPermissionItems();
        initPublishText();
        initObservers();
        initActionListeners();
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.04rU
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    int iIntValue;
                    if (i == 4) {
                        MomentPublishPermissionDialogV2 momentPublishPermissionDialogV2 = this.a;
                        Integer value = momentPublishPermissionDialogV2.getSelectedPermissionLiveData().getValue();
                        if (value != null) {
                            iIntValue = value.intValue();
                        } else {
                            iIntValue = this.a.initialPermission;
                        }
                        momentPublishPermissionDialogV2.handleSelection(iIntValue, "back_pressed", "");
                        return false;
                    }
                    return false;
                }
            });
        }
    }

    public final void showCloseFriendRelationDialogWithPublication() {
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager == null) {
            return;
        }
        CloseFriendsRelationService.LIZIZ.showCloseFriendRelationDialogWithPublication(fragmentManager, new CloseFriendsManageParams("", "privacy_status_settings", "", "moment_camera_post_page", null, this.publishBtnText, null), new AnonymousClass1(this), new ALambdaS833S0100000_2(this, 192));
    }

    private final void initObservers() {
        final ALambdaS869S0100000_38 aLambdaS869S0100000_38 = new ALambdaS869S0100000_38(this, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO);
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0Jaq
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                aLambdaS869S0100000_38.invoke();
            }
        });
        CloseFriendsDataService.INSTANCE.LIZJ(C382230Ery.LIZ(new ALambdaS922S0100000_38(this, 195)), new ALambdaS922S0100000_38(aLambdaS869S0100000_38, (Function0<Unit>) 194));
        if (MomentPublishMateDowngradeSetting.LIZ()) {
            C1DCZ.LIZIZ.LIZLLL().LJ("MomentPublishPermissionDialog").LIZ(this, new ALambdaS885S0100000_1(aLambdaS869S0100000_38, (Function0<Unit>) 74));
        }
    }

    private final void initPermissionItems() {
        MomentPublishPermissionPanelItemV2 momentPublishPermissionPanelItemV2;
        MomentPublishPermissionPanelItemV2 momentPublishPermissionPanelItemV22;
        if (MomentService.INSTANCE.LJFF()) {
            initPermissionItem(getFirstItemView(), C1405120mYl.LIZIZ.LIZJ());
            initPermissionItem(getSecondItemView(), 5);
            return;
        }
        View view = getView();
        if (view != null && (momentPublishPermissionPanelItemV22 = (MomentPublishPermissionPanelItemV2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n___res_0x7f0a5fcb)) != null) {
            initPermissionItem(momentPublishPermissionPanelItemV22, 5);
        }
        View view2 = getView();
        if (view2 != null && (momentPublishPermissionPanelItemV2 = (MomentPublishPermissionPanelItemV2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.oco)) != null) {
            initPermissionItem(momentPublishPermissionPanelItemV2, C1405120mYl.LIZIZ.LIZJ());
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f1204e0);
    }

    public final void setShowPermissionList(List<Integer> list) {
        List<Integer> list2 = availablePermissionList;
        if (!(!CollectionsKt___CollectionsKt.intersect(list2, CollectionsKt___CollectionsKt.toSet(list)).isEmpty())) {
            list = list2;
        }
        this.showPermissionList = list;
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.InterfaceC1406370mam
    public DialogFragment show(FragmentManager fragmentManager) {
        try {
            if (!isAdded() && fragmentManager != null) {
                show(fragmentManager, "MomentPublishPermissionDialogV2");
                Function0<Unit> function0 = this.mobForShow;
                if (function0 != null) {
                    function0.invoke();
                    return this;
                }
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom.v.mom16", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
        }
        return this;
    }

    private final void refreshPublishRoot(int i) {
        Context context;
        if (!FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL() || (context = getContext()) == null) {
            return;
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.u6s);
        if (i == 5) {
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f0848f5));
            }
        } else if (i == C1405120mYl.LIZIZ.LIZJ()) {
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f0848f7));
            }
        } else if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f085c26));
        }
        refreshPublishText(C1404750mYA.LIZ(this.publishBtnText, Integer.valueOf(i), context));
    }

    private final void refreshPublishText(CharSequence charSequence) {
        TextView textView = (TextView) _$_findCachedViewById(R.id._21z_res_0x7f0abc73);
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("  ");
            BrandService brandService = BrandService.INSTANCE;
            String string = charSequence.toString();
            brandService.getClass();
            sb.append(brandService.getString(string, BrandService.LIZIZ));
            SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C2219308g0(textView.getContext(), R.drawable.__res_0x7f081da0), 0, 1, 33);
            textView.setText(spannableString);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        View viewFindViewById;
        BottomSheetBehavior bottomSheetBehaviorFrom;
        View viewFindViewById2;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        String string = null;
        if (dialog != null && (viewFindViewById2 = dialog.findViewById(R.id.v9__res_0x7f0a9185)) != null) {
            Context context = viewFindViewById2.getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f1114ac);
            }
            viewFindViewById2.setContentDescription(string);
            viewFindViewById2.setImportantForAccessibility(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS16S0200000_2(viewFindViewById2, this, 357));
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (viewFindViewById = dialog2.findViewById(R.id.ehu)) != null && (bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById)) != null) {
            bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.04rT
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View p0, float f) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View p0, int i) {
                    int iIntValue;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    if (i == 5) {
                        MomentPublishPermissionDialogV2 momentPublishPermissionDialogV2 = this.LIZ;
                        Integer value = momentPublishPermissionDialogV2.getSelectedPermissionLiveData().getValue();
                        if (value != null) {
                            iIntValue = value.intValue();
                        } else {
                            iIntValue = this.LIZ.initialPermission;
                        }
                        momentPublishPermissionDialogV2.handleSelection(iIntValue, "slide_down", "");
                        this.LIZ.dismissAllowingStateLoss();
                    }
                }
            });
        }
    }

    private final C117W generatePermissionItemConfig(int i) {
        int i2;
        String string;
        String string2;
        boolean z;
        ACListenerS40S0100000_2 aCListenerS40S0100000_2;
        boolean z2;
        if (i == 5) {
            i2 = R.drawable.__res_0x7f081d73;
        } else if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIL()) {
            i2 = R.drawable.__res_0x7f0848fc;
        } else {
            i2 = R.drawable.__res_0x7f081d79;
        }
        if (i == 5) {
            string = getString(R.string.__res_0x7f115e0a);
        } else {
            string = getString(R.string.__res_0x7f115e0d);
        }
        Intrinsics.checkNotNull(string);
        if (i == 5) {
            string2 = getString(R.string.__res_0x7f115e0b, Integer.valueOf(CloseFriendsDataCompactService.INSTANCE.getMyCfCount()));
        } else if (MomentPublishMateDowngradeSetting.LIZ()) {
            string2 = getString(R.string.__res_0x7f115e0e, C1DCZ.LIZIZ.LIZLLL().LJ("moment manager dialog query").value());
        } else {
            string2 = getString(R.string.__res_0x7f115e0c);
        }
        Intrinsics.checkNotNull(string2);
        if (i == 5 && (C19362310iI.LIZIZ.LJIIIIZZ() || !CloseFriendsRelationService.LIZIZ.LIZLLL())) {
            z = true;
            aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 1578);
        } else {
            z = false;
            aCListenerS40S0100000_2 = null;
        }
        MutableLiveData<Integer> selectedPermissionLiveData = getSelectedPermissionLiveData();
        if (((Number) CollectionsKt___CollectionsKt.last((List) this.showPermissionList)).intValue() != i) {
            z2 = true;
        } else {
            z2 = false;
        }
        return new C117W(i, this, selectedPermissionLiveData, i2, string, string2, z, z2, aCListenerS40S0100000_2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViews();
    }

    private final void initPermissionItem(final MomentPublishPermissionPanelItemV2 momentPublishPermissionPanelItemV2, int i) {
        int i2;
        int i3;
        if (momentPublishPermissionPanelItemV2 == null) {
            return;
        }
        int i4 = 8;
        if (this.showPermissionList.contains(5)) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        momentPublishPermissionPanelItemV2.setVisibility(i2);
        if (i == C1405120mYl.LIZIZ.LIZJ() && !this.showFriendsPermission) {
            momentPublishPermissionPanelItemV2.setVisibility(8);
            return;
        }
        final C117W config = generatePermissionItemConfig(i);
        Intrinsics.checkNotNullParameter(config, "config");
        momentPublishPermissionPanelItemV2.b = config.LIZ;
        config.LIZJ.observe(config.LIZIZ, new C10784043n(new ALambdaS885S0100000_1(momentPublishPermissionPanelItemV2, 75)));
        ((DuxCheckBox) momentPublishPermissionPanelItemV2.LIZ(R.id.b8a)).setOnCheckedChangeListener(null);
        ((DuxCheckBox) momentPublishPermissionPanelItemV2.LIZ(R.id.b8a)).setOnCheckedChangeListener(new InterfaceC675100QTh() { // from class: X.117X
            @Override // X.InterfaceC675100QTh
            public final void LIZ(DuxCheckBox buttonView, boolean z) {
                Intrinsics.checkNotNullParameter(buttonView, "buttonView");
                if (z) {
                    config.LIZJ.setValue(Integer.valueOf(momentPublishPermissionPanelItemV2.b));
                }
            }
        });
        View viewLIZ = momentPublishPermissionPanelItemV2.LIZ(R.id.nar);
        if (viewLIZ != null) {
            int iLIZ = MomentService.INSTANCE.LJJJJLL().LIZ(config.LJIIJJI);
            C1072340du1.LJFF(iLIZ, iLIZ, viewLIZ);
        }
        AppCompatImageView appCompatImageView = (AppCompatImageView) momentPublishPermissionPanelItemV2.LIZ(R.id.nao);
        if (appCompatImageView != null) {
            int iLIZ2 = MomentService.INSTANCE.LJJJJLL().LIZ(config.LJIIJ);
            C1044620dBJ.LJJJLZIJ(iLIZ2, iLIZ2, appCompatImageView);
            appCompatImageView.setImageResource(config.LIZLLL);
        }
        ((TextView) momentPublishPermissionPanelItemV2.LIZ(R.id._2v4_res_0x7f0abb85)).setText(config.LJ);
        ((TextView) momentPublishPermissionPanelItemV2.LIZ(R.id._2vx_res_0x7f0abb7e)).setText(config.LJFF);
        ImageView imageView = (ImageView) momentPublishPermissionPanelItemV2.LIZ(R.id.j4j);
        if (config.LJI) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        imageView.setVisibility(i3);
        View viewLIZ2 = momentPublishPermissionPanelItemV2.LIZ(R.id.divider);
        if (config.LJII) {
            i4 = 0;
        }
        viewLIZ2.setVisibility(i4);
        View.OnClickListener onClickListener = config.LJIIIIZZ;
        if (onClickListener != null) {
            View viewLIZ3 = momentPublishPermissionPanelItemV2.LIZ(R.id.oaw);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ3, new ACListenerS16S0200000_2(viewLIZ3, onClickListener, 359));
        }
        View viewLIZ4 = momentPublishPermissionPanelItemV2.LIZ(R.id.root);
        View.OnClickListener aCListenerS40S0100000_2 = config.LJIIIZ;
        if (aCListenerS40S0100000_2 == null) {
            aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(momentPublishPermissionPanelItemV2, 1579);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ4, aCListenerS40S0100000_2);
        momentPublishPermissionPanelItemV2.LIZ(R.id.b8a).setClickable(false);
    }

    public final void handleSelection(int i, String str, String str2) {
        refreshPublishRoot(i);
        Function1<? super MomentPublishPermissionDialogResult, Unit> function1 = this.onPermissionSetListener;
        if (function1 != null) {
            function1.invoke(new MomentPublishPermissionDialogResult(str, i, str2));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d101b, viewGroup, false);
    }
}
