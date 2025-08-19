package com.ss.android.ugc.aweme.closefriends.moment.dialog;

import O.O;
import X.AnonymousClass0213;
import X.C08Y1;
import X.C1121080fAd;
import X.C1248904ns;
import X.C1401280mSZ;
import X.C1748690vUu;
import X.C194933118e;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS125S0100000_38;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MomentPartSeeDialog extends BottomSheetDialogFragment {
    public static final C1401280mSZ Companion = new C1401280mSZ();
    public ImageView closeIcon;
    public String curMomentId;
    public AnonymousClass0213 momentPartSeeParams;
    public C194933118e momentPartSeeViewModel;
    public final Lazy partSeeUserList$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 144));
    public RecyclerView recyclerView;
    public DmtStatusView statusView;
    public TextView txtTitle;
    public C08Y1 userListAdapter;

    @JvmStatic
    public static final MomentPartSeeDialog show(FragmentManager fragmentManager, String str) {
        Companion.getClass();
        return C1401280mSZ.LIZ(fragmentManager, str);
    }

    private final List<User> getPartSeeUserList() {
        return (List) this.partSeeUserList$delegate.getValue();
    }

    private final void initViewModel() {
        this.momentPartSeeViewModel = (C194933118e) ViewModelProviders.of(this).get(C194933118e.class);
        onRefresh();
    }

    private final void observePageStatus() {
        MutableLiveData<Integer> mutableLiveData;
        C194933118e c194933118e = this.momentPartSeeViewModel;
        if (c194933118e != null && (mutableLiveData = c194933118e.b) != null) {
            mutableLiveData.observe(this, new C1248904ns(new ALambdaS922S0100000_38(this, 191)));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Window window;
        super.onStop();
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                Dialog dialog = getDialog();
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    window.setWindowAnimations(R.style.__res_0x7f120920);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom.di.mom24", "osto", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    private final void initViews() throws Resources.NotFoundException {
        initStatusView();
        ImageView imageView = this.closeIcon;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 1572));
        }
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
            C08Y1 c08y1 = this.userListAdapter;
            if (c08y1 != null) {
                c08y1.setShowFooter(false);
                List<User> partSeeUserList = getPartSeeUserList();
                if (partSeeUserList != null && C1748690vUu.LIZIZ(partSeeUserList)) {
                    c08y1.setData(getPartSeeUserList());
                }
            } else {
                c08y1 = null;
            }
            recyclerView.setAdapter(c08y1);
        }
    }

    public final void onRefresh() {
        C194933118e c194933118e = this.momentPartSeeViewModel;
        if (c194933118e != null) {
            String str = this.curMomentId;
            c194933118e.b.setValue(0);
            c194933118e.a = PrivacyPermissionService.LIZIZ.LJJJLL(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(c194933118e, 192), 30), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(c194933118e, 193), 30));
        }
    }

    private final void initStatusView() throws Resources.NotFoundException {
        Context context = getContext();
        if (context == null) {
            return;
        }
        DuxVacantView duxVacantView = new DuxVacantView(context, null, null, 14);
        ViewExtensionsKt.makeGone(duxVacantView.getSolutionEntranceView());
        TextView titleView = duxVacantView.getTitleView();
        titleView.setText(getString(R.string.__res_0x7f112d65));
        titleView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse));
        titleView.setTypeface(Typeface.DEFAULT_BOLD);
        TextView descView = duxVacantView.getDescView();
        descView.setText(getString(R.string.__res_0x7f11133f));
        descView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse3));
        DuxButton btnView = duxVacantView.getBtnView();
        btnView.LIZ(R.style.__res_0x7f120994);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(btnView, new ACListenerS40S0100000_2(this, 1571));
        btnView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse));
        btnView.setTextSpec(DuxTextView.TextSpec.H4);
        btnView.setTypeface(Typeface.DEFAULT_BOLD);
        btnView.setText(getString(R.string.__res_0x7f112d7a));
        LayoutParamExtensionsKt.LJII(DimensUtilKt.LIZIZ(40), btnView);
        ImageView statusImageView = duxVacantView.getStatusImageView();
        duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.STANDARD);
        statusImageView.setImageDrawable(ResUtilKt.getDrawable(R.drawable.__res_0x7f083489));
        if (statusImageView.getDrawable() != null) {
            DrawableCompat.setTint(statusImageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060bcf));
        }
        duxVacantView.setAlignment(DuxVacantView.Alignment.CENTER);
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        duxTextView.setText(R.string.__res_0x7f112d56);
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse));
        duxTextView.setTextSpec(DuxTextView.TextSpec.H3);
        duxTextView.setTypeface(Typeface.DEFAULT_BOLD);
        duxTextView.setGravity(17);
        DmtStatusView dmtStatusView = this.statusView;
        if (dmtStatusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
            builderCreateDefaultBuilder.useDefaultLoadingView();
            builderCreateDefaultBuilder.setEmptyView(duxTextView);
            builderCreateDefaultBuilder.setErrorView(duxVacantView);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f12077b);
        if (bundle != null) {
            dismissAllowingStateLoss();
        }
        initViewModel();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        EventBusWrapper.post(new C1121080fAd(false, "type_cf_part_see_window"));
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setSoftInputMode(32);
        }
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        EventBusWrapper.post(new C1121080fAd(true, "type_cf_part_see_window"));
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViews();
        observePageStatus();
    }

    @JvmStatic
    public static final MomentPartSeeDialog show(FragmentManager fragmentManager, AnonymousClass0213 momentPartSeeParams) {
        MomentPartSeeDialog momentPartSeeDialog;
        Intrinsics.checkNotNullParameter(momentPartSeeParams, "momentPartSeeParams");
        Fragment fragmentFindFragmentByTag = null;
        if (fragmentManager != null) {
            fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("MomentPartSeeDialog");
        }
        if (!(fragmentFindFragmentByTag instanceof MomentPartSeeDialog) || (momentPartSeeDialog = (MomentPartSeeDialog) fragmentFindFragmentByTag) == null) {
            momentPartSeeDialog = new MomentPartSeeDialog();
        }
        momentPartSeeDialog.momentPartSeeParams = momentPartSeeParams;
        try {
            if (!momentPartSeeDialog.isAdded() && fragmentManager != null) {
                momentPartSeeDialog.show(fragmentManager, "MomentPartSeeDialog");
                return momentPartSeeDialog;
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom.di.mom15", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
            ALog.i("MomentPartSeeDialog", O.C("e: ", e.getMessage()));
        }
        return momentPartSeeDialog;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.08Y1] */
    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1018, viewGroup, false);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title);
        if (textView != null) {
            BrandService brandService = BrandService.INSTANCE;
            brandService.getClass();
            textView.setText(brandService.getString(R.string.__res_0x7f112cbd, BrandService.LIZIZ));
        } else {
            textView = null;
        }
        this.txtTitle = textView;
        this.closeIcon = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iv_close);
        this.recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rou);
        this.statusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.uje);
        this.userListAdapter = new BaseAdapter<User>() { // from class: X.08Y1
            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                int i2 = C08Y0.c;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1019, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                return new C08Y0(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                C08Y0 c08y0;
                User user = (User) this.mItems.get(i);
                if ((viewHolder instanceof C08Y0) && (c08y0 = (C08Y0) viewHolder) != null && user != null) {
                    FrescoHelper.LJIIJJI(user.getAvatarThumb(), c08y0.a);
                    TextView textView2 = c08y0.b;
                    if (textView2 != null) {
                        textView2.setText(UserNameUtils.LIZIZ(user, ""));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c08y0.itemView, new ACListenerS18S0200000_4(c08y0, user, 99));
                }
            }
        };
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
