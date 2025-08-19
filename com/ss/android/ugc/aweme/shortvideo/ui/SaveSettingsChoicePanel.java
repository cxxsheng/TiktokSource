package com.ss.android.ugc.aweme.shortvideo.ui;

import X.AbstractViewOnClickListenerC693200R0x;
import X.C05RM;
import X.C0GHI;
import X.C1264904qS;
import X.C1265004qT;
import X.C1273204rn;
import X.C1D8O;
import X.C1G59;
import X.C2256591DDy;
import X.C2268221DjV;
import X.C758170Ths;
import X.C758190Thu;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.download.SaveSettingsKevaService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.SaveSettingsChoicePanel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS143S1100000_18;
import kotlin.jvm.internal.ALambdaS594S0200000_18;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SaveSettingsChoicePanel extends BottomSheetDialogFragment implements C1D8O {
    public static final C758190Thu Companion = new Object() { // from class: X.0Thu
    };
    public Function1<? super Boolean, Unit> dismissAction;
    public String enterFrom;
    public boolean mCallDismiss;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public boolean needDismissPrePanel = true;
    public int height = 800;
    public int dividerColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000");
    public int dividerHeight = 3;
    public String originalChosenPath = "";

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    @Override // X.C1D8O
    public float getPadAdaptContentPaddingTop() {
        return 6.0f;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        setPeekHeight(this.height);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Window window;
        super.onStop();
        if (!this.mCallDismiss) {
            try {
                Dialog dialog = getDialog();
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    window.setWindowAnimations(0);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.sav14", "osto", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJIIIZ(C0GHI.LIZIZ, e);
            }
        }
    }

    public final List<C1265004qT> queryListData() {
        boolean z;
        ArrayList arrayList = new ArrayList();
        String string = getString(R.string.__res_0x7f115439);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Lazy<SaveSettingsKevaService> lazy = SaveSettingsKevaService.LIZIZ;
        SaveSettingsKevaService saveSettingsKevaServiceLIZ = C758170Ths.LIZ();
        synchronized (saveSettingsKevaServiceLIZ) {
            Keva kevaLIZ = saveSettingsKevaServiceLIZ.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("save_settings_key_");
            sb.append(C2268221DjV.LIZ().getAccountService().getCurrentUserID());
            z = false;
            if (kevaLIZ.getInt(StringBuilderCache.release(sb), 0) == 1) {
                z = true;
            }
        }
        if (z) {
            this.originalChosenPath = "local";
        }
        arrayList.add(new C1265004qT(R.drawable.__res_0x7f08066e, string, z));
        String string2 = getString(R.string.__res_0x7f1125eb);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        boolean zLIZIZ = C758170Ths.LIZ().LIZIZ();
        if (zLIZIZ) {
            this.originalChosenPath = "cloud";
        }
        arrayList.add(new C1265004qT(R.drawable.__res_0x7f08063c, string2, zLIZIZ));
        String string3 = getString(R.string.__res_0x7f11542d);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        boolean zLIZJ = C758170Ths.LIZ().LIZJ();
        if (zLIZJ) {
            this.originalChosenPath = "both";
        }
        arrayList.add(new C1265004qT(R.drawable.__res_0x7f08066d, string3, zLIZJ));
        return arrayList;
    }

    public final void mobChooseDownloadPath(String str) {
        CreativeMonitorExperiment.LJII("choose_download_path_setting", new ALambdaS143S1100000_18(this, str, 26));
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        this.mCallDismiss = true;
        Function1<? super Boolean, Unit> function1 = this.dismissAction;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(this.needDismissPrePanel));
        }
    }

    private final void setPeekHeight(int i) {
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.LayoutParams layoutParams2;
        BottomSheetBehavior bottomSheetBehavior;
        View view;
        View view2 = getView();
        CoordinatorLayout.Behavior behavior = null;
        if (view2 != null) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
            if (layoutParams2 != null) {
                behavior = layoutParams2.getBehavior();
            }
        } else {
            layoutParams2 = null;
        }
        if ((behavior instanceof BottomSheetBehavior) && (bottomSheetBehavior = (BottomSheetBehavior) behavior) != null) {
            bottomSheetBehavior.setPeekHeight(i);
        }
        if (layoutParams2 != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = i;
        }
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

    public final void checkCloudAlbumPermission(Function0<Unit> function0) {
        if (getActivity() == null) {
            return;
        }
        ICloudAlbumService iCloudAlbumServiceCloudAlbumService = IExternalService.Companion.ensureReady().cloudAlbumService();
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        String str = this.enterFrom;
        if (str == null) {
            str = "";
        }
        iCloudAlbumServiceCloudAlbumService.ensureAuthorizedToUpload(activity, str, new ALambdaS888S0100000_4(function0, (Function0<Unit>) 699));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        View viewFindViewById;
        String string;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.v9__res_0x7f0a9185)) != null) {
            Context context = viewFindViewById.getContext();
            if (context != null) {
                string = context.getString(R.string.__res_0x7f110109);
            } else {
                string = null;
            }
            viewFindViewById.setContentDescription(string);
            viewFindViewById.setImportantForAccessibility(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 3958));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f12051b);
        Context context = getContext();
        if (context != null) {
            this.dividerColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.LineReverse2);
            this.dividerHeight = (int) UIUtils.dip2Px(getContext(), 0.5f);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1264904qS c1264904qS = new C1264904qS();
        List<C1265004qT> list = queryListData();
        Intrinsics.checkNotNullParameter(list, "list");
        c1264904qS.a = list;
        c1264904qS.notifyDataSetChanged();
        c1264904qS.b = new ALambdaS594S0200000_18(this, c1264904qS, 2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.mmi), new AbstractViewOnClickListenerC693200R0x() { // from class: X.0Tht
            @Override // X.AbstractViewOnClickListenerC693200R0x
            public final void LIZ(View view2) {
                SaveSettingsChoicePanel saveSettingsChoicePanel = this.d;
                saveSettingsChoicePanel.needDismissPrePanel = false;
                saveSettingsChoicePanel.dismiss();
            }
        });
        ((RecyclerView) _$_findCachedViewById(R.id.wtw)).setAdapter(c1264904qS);
        ((RecyclerView) _$_findCachedViewById(R.id.wtw)).setLayoutManager(new LinearLayoutManager(getContext()));
        ((RecyclerView) _$_findCachedViewById(R.id.wtw)).addItemDecoration(new C05RM(0.0f, this.dividerColor, this.dividerHeight, 1));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0bb1, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @JvmStatic
    public static final SaveSettingsChoicePanel show(FragmentManager fragmentManager, int i, String str, Function1<? super Boolean, Unit> function1) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("SaveSettingChoiceDialog");
        if (fragmentFindFragmentByTag != null) {
            fragmentManager.getFragments().remove(fragmentFindFragmentByTag);
        }
        SaveSettingsChoicePanel saveSettingsChoicePanel = new SaveSettingsChoicePanel();
        saveSettingsChoicePanel.dismissAction = function1;
        saveSettingsChoicePanel.height = i;
        saveSettingsChoicePanel.enterFrom = str;
        saveSettingsChoicePanel.show(fragmentManager, "SaveSettingChoiceDialog");
        return saveSettingsChoicePanel;
    }
}
