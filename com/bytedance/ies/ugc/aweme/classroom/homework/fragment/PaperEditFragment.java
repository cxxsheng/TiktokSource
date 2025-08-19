package com.bytedance.ies.ugc.aweme.classroom.homework.fragment;

import X.C0X0O;
import X.C0XNL;
import X.C1828770xa4;
import X.C1831660xej;
import X.C1831690xem;
import X.C1831700xen;
import X.C1831740xer;
import X.C1831760xet;
import X.C1831950xfC;
import X.C1832000xfH;
import X.C506290Jma;
import X.C845580WzZ;
import X.InterfaceC1831990xfG;
import Y.ACListenerS558S0100000_36;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.classroom.classroom_base.router.AbsContainerFragment;
import com.bytedance.classroom.classroom_base.router.model.PaperEditRouterParam;
import com.bytedance.classroom.hostapi.business.IHostAccount;
import com.bytedance.classroom.hostapi.business.IHostHomework;
import com.bytedance.classroom.hostapi.business.base.IBaseHostAccount;
import com.bytedance.classroom.hostapi.dependency.filepicker.CameraParam;
import com.bytedance.classroom.hostapi.dependency.filepicker.ImagePickParam;
import com.bytedance.classroom.hostapi.dependency.user.UserProfile;
import com.bytedance.classroom.hostapi.foundation.IHostUI;
import com.bytedance.classroom.hostapi.platform.IHostFilePicker;
import com.bytedance.classroom.hostapi.platform.base.IBaseHostFilePicker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.classroom.homework.CommonLogParams;
import com.bytedance.ies.ugc.aweme.classroom.homework.fragment.PaperEditFragment;
import com.bytedance.ies.ugc.aweme.classroom.homework.model.HomeworkDraft;
import com.bytedance.ies.ugc.aweme.classroom.homework.viewmodel.PaperEditVM;
import com.bytedance.ies.ugc.aweme.classroom.utils.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class PaperEditFragment extends AbsContainerFragment<PaperEditRouterParam> implements View.OnClickListener {
    public DuxAlertDialog j;
    public Map<Integer, View> c = new LinkedHashMap();
    public final ViewModelLazy d = C845580WzZ.LIZ(this, Reflection.getOrCreateKotlinClass(PaperEditVM.class), new ALambdaS851S0100000_20(new ALambdaS851S0100000_20((Fragment) this, 203), (Function0<? extends ViewModelStoreOwner>) 204), null);
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 232));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 231));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 230));
    public String h = "";
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 130));

    @Override // com.bytedance.classroom.classroom_base.router.AbsContainerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/classroom/homework/fragment/PaperEditFragment";
    }

    @Override // com.bytedance.classroom.classroom_base.router.AbsContainerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PaperEditFragment";
    }

    public final C1831950xfC AV() {
        return (C1831950xfC) this.e.getValue();
    }

    public final PaperEditVM BV() {
        return (PaperEditVM) this.d.getValue();
    }

    public final C1828770xa4 zV() {
        return (C1828770xa4) this.f.getValue();
    }

    public final boolean CV() {
        if (this.h.length() == 0 && zV().getItemCount() == 0) {
            return true;
        }
        return false;
    }

    public final boolean EV() {
        if (zV().getItemCount() >= 9) {
            DuxToast.showText(requireContext(), R.string.__res_0x7f111447);
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C1831950xfC c1831950xfCAV = AV();
        ((ValueAnimator) c1831950xfCAV.LJJIII.getValue()).cancel();
        c1831950xfCAV.LIZ().cancel();
        c1831950xfCAV.LIZIZ().cancel();
        ((LinkedHashMap) this.c).clear();
    }

    public final void HV() {
        int iXV;
        if (AV().LIZLLL()) {
            iXV = wV();
        } else {
            iXV = xV();
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.hw2);
        ViewGroup.LayoutParams layoutParams = view_$_findCachedViewById.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = iXV;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById, marginLayoutParams);
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.hw3);
            ViewGroup.LayoutParams layoutParams2 = view_$_findCachedViewById2.getLayoutParams();
            if (layoutParams2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.bottomMargin = iXV;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById2, marginLayoutParams2);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }

    public final void GV() {
        if (AV().LIZLLL()) {
            return;
        }
        C1831950xfC c1831950xfCAV = AV();
        if (c1831950xfCAV.LIZIZ().isRunning()) {
            c1831950xfCAV.LIZIZ().end();
        }
        boolean z = true;
        ViewGroup.LayoutParams layoutParams = null;
        if (CV()) {
            C1831950xfC c1831950xfCAV2 = AV();
            if (c1831950xfCAV2.LIZIZ().isRunning()) {
                c1831950xfCAV2.LIZIZ().end();
            }
            c1831950xfCAV2.LJJII.LIZ = true;
            C1832000xfH c1832000xfHLIZ = c1831950xfCAV2.LIZ();
            ViewGroup.LayoutParams layoutParams2 = c1831950xfCAV2.LIZLLL.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                layoutParams = layoutParams2;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (marginLayoutParams == null || marginLayoutParams.rightMargin != c1831950xfCAV2.LJIILIIL + c1831950xfCAV2.LJIILJJIL) {
                z = false;
            }
            C1831950xfC.LJ(c1832000xfHLIZ, z);
            return;
        }
        C1831950xfC c1831950xfCAV3 = AV();
        if (c1831950xfCAV3.LIZIZ().isRunning()) {
            c1831950xfCAV3.LIZIZ().end();
        }
        c1831950xfCAV3.LJJII.LIZ = false;
        C1832000xfH c1832000xfHLIZ2 = c1831950xfCAV3.LIZ();
        ViewGroup.LayoutParams layoutParams3 = c1831950xfCAV3.LIZLLL.getLayoutParams();
        if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
            layoutParams = layoutParams3;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
        if (marginLayoutParams2 == null || marginLayoutParams2.rightMargin != c1831950xfCAV3.LJIILIIL) {
            z = false;
        }
        C1831950xfC.LJI(c1832000xfHLIZ2, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void IV() {
        /*
            r10 = this;
            r0 = 70
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            r4 = 1
            float r0 = android.util.TypedValue.applyDimension(r4, r1, r0)
            int r9 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r0 = 157(0x9d, float:2.2E-43)
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r4, r1, r0)
            int r2 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            X.0xfC r0 = r10.AV()
            boolean r8 = r0.LIZLLL()
            if (r8 == 0) goto Lce
            int r7 = r10.wV()
        L35:
            r6 = 2131404062(0x7f0aa51e, float:1.842908E38)
            android.view.View r0 = r10._$_findCachedViewById(r6)
            int r0 = r0.getVisibility()
            r3 = 0
            if (r0 != 0) goto Lcb
            r0 = 1
        L44:
            r5 = 60
            r1 = 2131399789(0x7f0a946d, float:1.8420413E38)
            if (r0 == 0) goto L8e
            android.view.View r0 = r10._$_findCachedViewById(r1)
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L8e
            float r1 = (float) r5
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r4, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
        L66:
            int r0 = r0 + r7
            int r2 = r2 - r0
        L68:
            r0 = 2131375846(0x7f0a36e6, float:1.8371851E38)
            android.view.View r1 = r10._$_findCachedViewById(r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            r1.setMinHeight(r3)
            if (r8 == 0) goto L8c
            r0 = 2147483647(0x7fffffff, float:NaN)
        L79:
            r1.setMaxHeight(r0)
            r0 = 2131375847(0x7f0a36e7, float:1.8371853E38)
            android.view.View r0 = r10._$_findCachedViewById(r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r0.setMinHeight(r3)
            r0.setMaxHeight(r2)
            return
        L8c:
            r0 = r2
            goto L79
        L8e:
            android.view.View r0 = r10._$_findCachedViewById(r6)
            int r0 = r0.getVisibility()
            if (r0 == 0) goto Lc7
            android.view.View r0 = r10._$_findCachedViewById(r1)
            int r0 = r0.getVisibility()
            if (r0 != 0) goto Lc7
            float r1 = (float) r5
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r4, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            int r0 = r0 + r7
            int r3 = r9 - r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r4, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            goto L66
        Lc7:
            int r3 = r9 - r7
            int r2 = r2 - r7
            goto L68
        Lcb:
            r0 = 0
            goto L44
        Lce:
            int r7 = r10.xV()
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.homework.fragment.PaperEditFragment.IV():void");
    }

    public final int wV() {
        boolean z;
        if (_$_findCachedViewById(R.id.y_7_res_0x7f0aa51e).getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && _$_findCachedViewById(R.id.woq).getVisibility() == 0) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if (_$_findCachedViewById(R.id.y_7_res_0x7f0aa51e).getVisibility() == 0) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + _$_findCachedViewById(R.id.z5w).getHeight() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if (_$_findCachedViewById(R.id.woq).getVisibility() == 0) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final int xV() {
        boolean z;
        if (_$_findCachedViewById(R.id.y_7_res_0x7f0aa51e).getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && _$_findCachedViewById(R.id.woq).getVisibility() == 0) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 22, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if (_$_findCachedViewById(R.id.y_7_res_0x7f0aa51e).getVisibility() == 0) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        if (_$_findCachedViewById(R.id.woq).getVisibility() == 0) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final void FV(boolean z) {
        _$_findCachedViewById(R.id.nuo).setEnabled(z);
        ((TextView) _$_findCachedViewById(R.id.z5w)).setEnabled(z);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            vV(this, view);
        } else {
            OperateMonitor.onClick(view, PaperEditFragment.class.getName());
            vV(this, view);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intent intent;
        String userId;
        Object objCreateFailure;
        Intent intent2;
        OnBackPressedDispatcher onBackPressedDispatcher;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FV(false);
        IV();
        HV();
        ((RecyclerView) _$_findCachedViewById(R.id.woq)).setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        ((RecyclerView) _$_findCachedViewById(R.id.woq)).setAdapter(zV());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.cm__res_0x7f0a15a5), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.nuo), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.z5w), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.kpy), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.k___res_0x7f0a4c63), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.mk9), this);
        _$_findCachedViewById(R.id.cm__res_0x7f0a15a5).setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: X.14Jw
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View v, WindowInsets insets) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(insets, "insets");
                v.onApplyWindowInsets(insets.replaceSystemWindowInsets(0, 0, 0, insets.getSystemWindowInsetBottom()));
                return insets;
            }
        });
        ((TextView) _$_findCachedViewById(R.id.hw2)).addTextChangedListener(new TextWatcher() { // from class: X.0xf7
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable s) {
                Object objCreateFailure2;
                boolean z;
                Intrinsics.checkNotNullParameter(s, "s");
                ((TextView) this.a._$_findCachedViewById(R.id.hw3)).setText(s);
                PaperEditFragment paperEditFragment = this.a;
                Lazy lazy = StringUtils.LIZ;
                String string = s.toString();
                Intrinsics.checkNotNullParameter(string, "<this>");
                StringBuilder sb = new StringBuilder();
                int i = 0;
                int i2 = 0;
                do {
                    sb.append('\n');
                    i2++;
                } while (i2 < 2);
                String string2 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                try {
                    objCreateFailure2 = ((Pattern) StringUtils.LIZ.getValue()).matcher(string).replaceAll(string2);
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.ut.StringUtils", "keepMultipleLineBreaks", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                    objCreateFailure2 = null;
                }
                String str = (String) objCreateFailure2;
                if (str == null) {
                    str = "";
                }
                paperEditFragment.h = str;
                boolean z2 = true;
                if (this.a.h.length() > 500) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    ((TextView) this.a._$_findCachedViewById(R.id.y_7_res_0x7f0aa51e)).setText(String.valueOf(LivePhotoEditExperiments.DEFAULT - this.a.h.length()));
                }
                if (this.a._$_findCachedViewById(R.id.y_7_res_0x7f0aa51e).getVisibility() != 0) {
                    z2 = false;
                }
                if (z2 != z) {
                    View view_$_findCachedViewById = this.a._$_findCachedViewById(R.id.y_7_res_0x7f0aa51e);
                    if (!z) {
                        i = 8;
                    }
                    view_$_findCachedViewById.setVisibility(i);
                    this.a.IV();
                    this.a.HV();
                }
                this.a.GV();
            }
        });
        zV().registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0xf6
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                View view_$_findCachedViewById = this.LIZ._$_findCachedViewById(R.id.woq);
                int i = 0;
                if (this.LIZ.zV().getItemCount() == 0) {
                    i = 8;
                }
                view_$_findCachedViewById.setVisibility(i);
                this.LIZ.IV();
                this.LIZ.HV();
                this.LIZ.GV();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                onChanged();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                onChanged();
            }
        });
        C1831950xfC c1831950xfCAV = AV();
        InterfaceC1831990xfG interfaceC1831990xfG = new InterfaceC1831990xfG() { // from class: X.0xf4
            @Override // X.InterfaceC1831990xfG
            public final void LJ() {
            }

            @Override // X.InterfaceC1831990xfG
            public final void LJII() {
            }

            @Override // X.InterfaceC1831990xfG
            public final void LJIIIIZZ() {
            }

            @Override // X.InterfaceC1831990xfG
            public final void LJIIIZ() {
            }

            @Override // X.InterfaceC1831990xfG
            public final void LIZIZ() {
                this.LIZ.FV(true);
            }

            @Override // X.InterfaceC1831990xfG
            public final void LIZLLL() {
                this.LIZ.FV(false);
            }

            @Override // X.InterfaceC1831990xfG
            public final void LJIIJ() {
                this.LIZ.FV(false);
                this.LIZ.IV();
            }

            @Override // X.InterfaceC1831990xfG
            public final void LIZ() {
                C398400Fcx.LIZ(this.LIZ._$_findCachedViewById(R.id.hw2));
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }

            @Override // X.InterfaceC1831990xfG
            public final void LIZJ() {
                this.LIZ.FV(true);
                this.LIZ.HV();
                IHostUI iHostUI = (IHostUI) C0X0O.LIZJ(IHostUI.class);
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity == null) {
                    return;
                }
                iHostUI.setStatusBarLightMode(activity, true);
            }

            @Override // X.InterfaceC1831990xfG
            public final void LJFF() {
                this.LIZ.FV(false);
                IHostUI iHostUI = (IHostUI) C0X0O.LIZJ(IHostUI.class);
                FragmentActivity activity = this.LIZ.getActivity();
                if (activity == null) {
                    return;
                }
                iHostUI.setStatusBarLightMode(activity, false);
            }

            @Override // X.InterfaceC1831990xfG
            public final void LJI() {
                if (!this.LIZ.CV()) {
                    this.LIZ.FV(true);
                }
                this.LIZ.IV();
                this.LIZ.HV();
            }

            @Override // X.InterfaceC1831990xfG
            public final void LJIIJJI() {
                this.LIZ._$_findCachedViewById(R.id.hw2).requestFocus();
                ((EditText) this.LIZ._$_findCachedViewById(R.id.hw2)).setSelection(((TextView) this.LIZ._$_findCachedViewById(R.id.hw2)).length());
            }
        };
        c1831950xfCAV.getClass();
        c1831950xfCAV.LJJIFFI.add(interfaceC1831990xfG);
        FragmentActivity activity = getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            onBackPressedDispatcher.addCallback(getViewLifecycleOwner(), new OnBackPressedCallback() { // from class: X.0XZJ
                @Override // androidx.activity.OnBackPressedCallback
                public final void handleOnBackPressed() {
                    DuxAlertDialog duxAlertDialog = this.LIZ.j;
                    if (duxAlertDialog == null || !duxAlertDialog.isShowing()) {
                        if (this.LIZ._$_findCachedViewById(R.id.cm__res_0x7f0a15a5).getPaddingBottom() > 0) {
                            C398400Fcx.LIZ(this.LIZ._$_findCachedViewById(R.id.hw2));
                        } else {
                            PaperEditFragment paperEditFragment = this.LIZ;
                            paperEditFragment.onClick(paperEditFragment._$_findCachedViewById(R.id.cm__res_0x7f0a15a5));
                        }
                    }
                    try {
                        C0XNK.LJII.LJIILIIL("onBackPressed", false, null);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.hom52.fra.PaperEditFragment$setBackPressedCallback$1", "com_bytedance_ies_ugc_aweme_classroom_homework_fragment_PaperEditFragment$setBackPressedCallback$1_com_bytedance_android_replay_business_viewinfo_ViewActionLancet_handleOnBackPressed", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }

                {
                    super(true);
                }
            });
        }
        BV().e.observe(getViewLifecycleOwner(), new C506290Jma(new ALambdaS920S0100000_36(this, 70)));
        BV().f.observe(getViewLifecycleOwner(), new C506290Jma(new ALambdaS920S0100000_36(this, 71)));
        BV().g.observe(getViewLifecycleOwner(), new C506290Jma(new ALambdaS920S0100000_36(this, 72)));
        BV().h.observe(getViewLifecycleOwner(), new C506290Jma(new ALambdaS920S0100000_36(this, 73)));
        PaperEditVM paperEditVMBV = BV();
        PaperEditRouterParam paperEditRouterParamUV = uV();
        if (paperEditRouterParamUV == null) {
            FragmentActivity activity2 = getActivity();
            if (activity2 != null) {
                intent2 = activity2.getIntent();
            } else {
                intent2 = null;
            }
            paperEditRouterParamUV = new PaperEditRouterParam(intent2);
        }
        CommonLogParams commonLogParams = new CommonLogParams();
        FragmentActivity activity3 = getActivity();
        if (activity3 != null) {
            intent = activity3.getIntent();
        } else {
            intent = null;
        }
        commonLogParams.initParam(intent, "homework_answer");
        paperEditVMBV.getClass();
        UserProfile userProfileUser = ((IBaseHostAccount) C0X0O.LIZJ(IHostAccount.class)).user();
        if (userProfileUser == null || (userId = userProfileUser.getUserId()) == null) {
            userId = "";
        }
        paperEditVMBV.a = userId;
        paperEditVMBV.b = paperEditRouterParamUV;
        paperEditVMBV.c = commonLogParams;
        String draft = ((IHostHomework) C0X0O.LIZLLL(Reflection.getOrCreateKotlinClass(IHostHomework.class))).getDraft((String) paperEditVMBV.d.getValue());
        if (draft != null) {
            try {
                objCreateFailure = C1831760xet.LIZ(new JSONObject(draft));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cla.hom52.vie1.pap", "in", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            HomeworkDraft homeworkDraft = (HomeworkDraft) objCreateFailure;
            if (homeworkDraft != null) {
                homeworkDraft.LIZ = HomeworkDraft.From.READ;
                paperEditVMBV.g.setValue(homeworkDraft);
                ArrayList arrayList = new ArrayList();
                List<C1831660xej> list = homeworkDraft.LIZLLL;
                if (list != null) {
                    arrayList.addAll(list);
                }
                List<C1831660xej> list2 = homeworkDraft.LJ;
                if (list2 != null) {
                    arrayList.addAll(list2);
                }
                List<C1831660xej> list3 = homeworkDraft.LJFF;
                if (list3 != null) {
                    arrayList.addAll(list3);
                }
                paperEditVMBV.e.setValue(new C1831700xen(arrayList, C1831740xer.LIZ));
            }
        }
        final C1831950xfC c1831950xfCAV2 = AV();
        TimonTransmit.android_view_View_post(c1831950xfCAV2.LIZIZ, new Runnable() { // from class: X.0xf5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1831950xfC c1831950xfC = c1831950xfCAV2;
                c1831950xfC.LJJII.LIZ = false;
                C1831950xfC.LJI((C1832000xfH) c1831950xfC.LJJIII.getValue(), Intrinsics.areEqual(((ValueAnimator) c1831950xfCAV2.LJJIII.getValue()).getAnimatedValue(), Float.valueOf(0.0f)));
            }
        });
    }

    public static void vV(PaperEditFragment paperEditFragment, View view) {
        IBaseHostFilePicker iBaseHostFilePicker;
        FragmentActivity activity;
        IBaseHostFilePicker iBaseHostFilePicker2;
        FragmentActivity activity2;
        String simpleName;
        Window window;
        if (Intrinsics.areEqual(view, paperEditFragment._$_findCachedViewById(R.id.cm__res_0x7f0a15a5))) {
            if (paperEditFragment.BV().Yk1()) {
                DuxAlertDialog duxAlertDialogBuild = paperEditFragment.j;
                if (duxAlertDialogBuild == null) {
                    Context contextRequireContext = paperEditFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(contextRequireContext);
                    duxAlertDialogBuilder.message(R.string.__res_0x7f111426);
                    duxAlertDialogBuilder.title(R.string.__res_0x7f111425);
                    DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, R.string.__res_0x7f111407, new ACListenerS558S0100000_36(paperEditFragment, 2), (ButtonStyleController.TextColorType) null, 4, (Object) null);
                    DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, R.string.__res_0x7f11140e, new DialogInterface.OnClickListener() { // from class: X.0xf9
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            dialogInterface.dismiss();
                        }
                    }, (ButtonStyleController.TextColorType) null, 4, (Object) null);
                    duxAlertDialogBuild = duxAlertDialogBuilder.build();
                }
                paperEditFragment.j = duxAlertDialogBuild;
                if (duxAlertDialogBuild == null || !duxAlertDialogBuild.isShowing()) {
                    DuxAlertDialog duxAlertDialog = paperEditFragment.j;
                    if (duxAlertDialog != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialog);
                    }
                    DuxAlertDialog duxAlertDialog2 = paperEditFragment.j;
                    if (duxAlertDialog2 != null && (window = duxAlertDialog2.getWindow()) != null) {
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        attributes.flags |= 8;
                        window.setAttributes(attributes);
                    }
                }
            } else {
                paperEditFragment.BV().al1(paperEditFragment.h, false);
            }
        } else if (Intrinsics.areEqual(view, paperEditFragment._$_findCachedViewById(R.id.nuo))) {
            if (paperEditFragment.AV().LIZLLL()) {
                C1831950xfC c1831950xfCAV = paperEditFragment.AV();
                c1831950xfCAV.LJJIJIIJI = paperEditFragment.CV();
                if (c1831950xfCAV.LIZ().isRunning()) {
                    c1831950xfCAV.LIZ().end();
                }
                c1831950xfCAV.LJJII.LIZ = true;
                C1831950xfC.LJ(c1831950xfCAV.LIZIZ(), Intrinsics.areEqual(c1831950xfCAV.LIZIZ().getAnimatedValue(), Float.valueOf(1.0f)));
            } else {
                C1831950xfC c1831950xfCAV2 = paperEditFragment.AV();
                if (c1831950xfCAV2.LIZ().isRunning()) {
                    c1831950xfCAV2.LIZ().end();
                }
                c1831950xfCAV2.LJJII.LIZ = false;
                C1831950xfC.LJI(c1831950xfCAV2.LIZIZ(), Intrinsics.areEqual(c1831950xfCAV2.LIZIZ().getAnimatedValue(), Float.valueOf(0.0f)));
            }
        } else if (Intrinsics.areEqual(view, paperEditFragment._$_findCachedViewById(R.id.z5w))) {
            paperEditFragment.BV().bl1(paperEditFragment.h);
        } else if (Intrinsics.areEqual(view, paperEditFragment._$_findCachedViewById(R.id.kpy))) {
            if (!paperEditFragment.EV()) {
                IBaseHostFilePicker iBaseHostFilePicker3 = (IBaseHostFilePicker) C0X0O.LIZJ(IHostFilePicker.class);
                FragmentActivity activity3 = paperEditFragment.getActivity();
                if (activity3 != null) {
                    CameraParam cameraParam = new CameraParam();
                    cameraParam.LIZLLL = (String) paperEditFragment.k.getValue();
                    cameraParam.setCallback((C1831690xem) paperEditFragment.g.getValue());
                    iBaseHostFilePicker3.openCamera(activity3, cameraParam);
                }
            }
        } else if (Intrinsics.areEqual(view, paperEditFragment._$_findCachedViewById(R.id.k___res_0x7f0a4c63))) {
            if (!paperEditFragment.EV() && (iBaseHostFilePicker2 = (IBaseHostFilePicker) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostFilePicker.class))) != null && (activity2 = paperEditFragment.getActivity()) != null) {
                ImagePickParam imagePickParam = new ImagePickParam();
                imagePickParam.LIZIZ = 0;
                imagePickParam.LIZJ = 9 - paperEditFragment.zV().getItemCount();
                imagePickParam.setCallback((C1831690xem) paperEditFragment.g.getValue());
                iBaseHostFilePicker2.pickPhoto(activity2, imagePickParam);
            }
        } else if (Intrinsics.areEqual(view, paperEditFragment._$_findCachedViewById(R.id.mk9)) && !paperEditFragment.EV() && (iBaseHostFilePicker = (IBaseHostFilePicker) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostFilePicker.class))) != null && (activity = paperEditFragment.getActivity()) != null) {
            iBaseHostFilePicker.pickAudio(activity, (C1831690xem) paperEditFragment.g.getValue());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(paperEditFragment.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.hom52.fra.PaperEditFragment", "com_bytedance_ies_ugc_aweme_classroom_homework_fragment_PaperEditFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d068b, viewGroup, false);
    }
}
