package com.ss.android.ugc.aweme.lab.ui;

import X.AbstractC1830530xcu;
import X.AbstractC1830570xcy;
import X.C0XE4;
import X.C1102804Cx;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1289004uL;
import X.C1830540xcv;
import X.C1830590xd0;
import X.C1830600xd1;
import X.C1830670xd8;
import X.C1830810xdM;
import X.C1830820xdN;
import X.C2244551CmQ;
import X.InterfaceC1830830xdO;
import X.InterfaceC817150Vuo;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS73S0100000_36;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeView;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lab.model.DouLabType;
import com.ss.android.ugc.aweme.lab.model.data.Idea;
import com.ss.android.ugc.aweme.lab.ui.DouLabDetailActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.poi.widget.RatingBar;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class DouLabDetailActivity extends C0XE4 implements InterfaceC1830830xdO, CompoundButton.OnCheckedChangeListener {
    public static final /* synthetic */ int d = 0;
    public Idea b;
    public Map<Integer, View> a = new LinkedHashMap();
    public final C1830810xdM c = new C2244551CmQ<C1830820xdN, InterfaceC1830830xdO>() { // from class: X.0xdM
        @Override // X.C2244551CmQ
        public final void showLoading() {
            ((InterfaceC1830830xdO) this.mView).showLoading();
        }

        {
            bindModel(new C1830820xdN());
        }

        @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
        public final void onSuccess() {
            T t2;
            K k = this.mView;
            if (k != 0 && (t2 = this.mModel) != 0) {
                ((InterfaceC1830830xdO) k).HX(((C1830820xdN) t2).a);
            }
        }

        @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
        public final void onFailed(Exception exc) {
            K k = this.mView;
            if (k != 0 && this.mModel != 0 && exc != null) {
                ((InterfaceC1830830xdO) k).mm(exc);
            }
        }
    };

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d326d;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtil.setStatusBarColor(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGPrimary));
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lab4.ui.DouLabDetailActivity", "com_ss_android_ugc_aweme_lab_ui_DouLabDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.lab4.ui.DouLabDetailActivity", "com_ss_android_ugc_aweme_lab_ui_DouLabDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1830830xdO
    public final void showLoading() {
        if (((CompoundButton) _$_findCachedViewById(R.id.n58)).isChecked()) {
            ((TextView) _$_findCachedViewById(R.id.pwv)).setText(R.string.__res_0x7f117c5a);
        } else {
            ((TextView) _$_findCachedViewById(R.id.pwv)).setText(R.string.__res_0x7f117c57);
        }
        _$_findCachedViewById(R.id.pwz).setVisibility(0);
    }

    public final void X3() {
        C1830590xd0 c1830590xd0 = C1830590xd0.LIZLLL;
        Idea idea = this.b;
        Idea idea2 = null;
        if (idea == null) {
            Intrinsics.throwUninitializedPropertyAccessException("idea");
            idea = null;
        }
        String ideaId = idea.getIdeaId();
        Intrinsics.checkNotNull(ideaId);
        if (c1830590xd0.LIZLLL(ideaId)) {
            Map<String, ? extends AbstractC1830530xcu> map = C1830670xd8.LIZ;
            Map mapLIZ = C1830540xcv.LIZ();
            Idea idea3 = this.b;
            if (idea3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("idea");
            } else {
                idea2 = idea3;
            }
            String ideaId2 = idea2.getIdeaId();
            Intrinsics.checkNotNull(ideaId2);
            AbstractC1830530xcu abstractC1830530xcu = (AbstractC1830530xcu) mapLIZ.get(ideaId2);
            if (abstractC1830530xcu != null && (abstractC1830530xcu instanceof AbstractC1830570xcy) && !TextUtils.isEmpty("")) {
                ((TextTitleBar) _$_findCachedViewById(R.id.vv7)).setEndText("");
                return;
            }
            return;
        }
        ((TextTitleBar) _$_findCachedViewById(R.id.vv7)).setEndText("");
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // X.InterfaceC1830830xdO
    public final void mm(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        _$_findCachedViewById(R.id.pwz).setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener((CompoundButton) _$_findCachedViewById(R.id.n58), null);
        ((SwitchCompat) _$_findCachedViewById(R.id.n58)).setChecked(!((CompoundButton) _$_findCachedViewById(R.id.n58)).isChecked());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener((CompoundButton) _$_findCachedViewById(R.id.n58), this);
        DmtToast.makeNegativeToast(this, R.string.__res_0x7f117ee8).show();
    }

    @Override // X.InterfaceC1830830xdO
    public final void HX(boolean z) {
        String str;
        String str2;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        Idea idea = this.b;
        Idea idea2 = null;
        if (idea == null) {
            Intrinsics.throwUninitializedPropertyAccessException("idea");
            idea = null;
        }
        eventMapBuilder.appendParam("function_id", idea.getIdeaId());
        Idea idea3 = this.b;
        if (idea3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("idea");
            idea3 = null;
        }
        eventMapBuilder.appendParam("function_name", idea3.getTitle());
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        eventMapBuilder.appendParam("to_status", str);
        Idea idea4 = this.b;
        if (idea4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("idea");
            idea4 = null;
        }
        if (idea4.getLabType() == DouLabType.OUTER) {
            str2 = "outer";
        } else {
            str2 = "inner";
        }
        eventMapBuilder.appendParam("function_type", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("switch_lab_function", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.lab.ui.DouLabDetailActivity", "com.ss.android.ugc.aweme.lab.ui.DouLabDetailActivity", "onSwitchSuccess", "(Z)V", "0");
        _$_findCachedViewById(R.id.pwz).setVisibility(8);
        C1830590xd0 c1830590xd0 = C1830590xd0.LIZLLL;
        Idea idea5 = this.b;
        if (idea5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("idea");
            idea5 = null;
        }
        String ideaId = idea5.getIdeaId();
        Intrinsics.checkNotNull(ideaId);
        c1830590xd0.getClass();
        Intrinsics.checkNotNullParameter(ideaId, "ideaId");
        C1830600xd1 c1830600xd1 = c1830590xd0.LIZ;
        c1830600xd1.getClass();
        Keva keva = c1830600xd1.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ideaId);
        sb.append("_&is_open");
        keva.storeBoolean(StringBuilderCache.release(sb), z);
        Map<String, ? extends AbstractC1830530xcu> map = C1830670xd8.LIZ;
        AbstractC1830530xcu abstractC1830530xcu = (AbstractC1830530xcu) C1830540xcv.LIZ().get(ideaId);
        if (abstractC1830530xcu != null) {
            abstractC1830530xcu.LJ(this, z);
        }
        if (z) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.zmh);
            String string = getString(R.string.__res_0x7f117cd1);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Object[] objArr = new Object[1];
            Idea idea6 = this.b;
            if (idea6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("idea");
            } else {
                idea2 = idea6;
            }
            objArr[0] = idea2.getTitle();
            String str3 = String.format(string, Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            textView.setText(str3);
        } else {
            TextView textView2 = (TextView) _$_findCachedViewById(R.id.zmh);
            String string2 = getString(R.string.__res_0x7f117d92);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            Object[] objArr2 = new Object[1];
            Idea idea7 = this.b;
            if (idea7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("idea");
            } else {
                idea2 = idea7;
            }
            objArr2[0] = idea2.getTitle();
            String str4 = String.format(string2, Arrays.copyOf(objArr2, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            textView2.setText(str4);
        }
        X3();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String str;
        String name = DouLabDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Idea idea = (Idea) getIntent().getSerializableExtra("idea");
        if (idea == null) {
            finish();
            return;
        }
        this.b = idea;
        LJJ(this);
        _$_findCachedViewById(R.id.n56).setVisibility(8);
        float fLIZ = C1102804Cx.LIZ(getBaseContext(), 17.0f);
        GenericDraweeHierarchy genericDraweeHierarchy = (GenericDraweeHierarchy) ((DraweeView) _$_findCachedViewById(R.id.kyx)).getHierarchy();
        RoundingParams roundingParams = new RoundingParams();
        float[] fArr = new float[8];
        int i = 0;
        do {
            fArr[i] = fLIZ;
            i++;
        } while (i < 8);
        roundingParams.setCornersRadii(fArr);
        genericDraweeHierarchy.setRoundingParams(roundingParams);
        _$_findCachedViewById(R.id.status_bar).getLayoutParams().height = StatusBarUtil.getStatusBarHeight();
        X3();
        RemoteImageView remoteImageView = (RemoteImageView) _$_findCachedViewById(R.id.kyx);
        Idea idea2 = this.b;
        Idea idea3 = null;
        if (idea2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("idea");
            idea2 = null;
        }
        FrescoHelper.LJIIJJI(idea2.getIcon(), remoteImageView);
        TextView textView = (TextView) _$_findCachedViewById(R.id.n5__res_0x7f0a5e88);
        Idea idea4 = this.b;
        if (idea4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("idea");
            idea4 = null;
        }
        textView.setText(idea4.getTitle());
        ((TextView) _$_findCachedViewById(R.id.n5__res_0x7f0a5e88)).setTextSize(20.0f);
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.n51);
        Idea idea5 = this.b;
        if (idea5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("idea");
            idea5 = null;
        }
        textView2.setText(idea5.getAbstract());
        _$_findCachedViewById(R.id.n54).setBackground(null);
        TextView textView3 = (TextView) _$_findCachedViewById(R.id.fv3);
        Idea idea6 = this.b;
        if (idea6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("idea");
            idea6 = null;
        }
        textView3.setText(idea6.getDesc());
        ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.n51).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).rightMargin = 0;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(0);
        ((RecyclerView) _$_findCachedViewById(R.id.hzq)).setLayoutManager(linearLayoutManager);
        Idea idea7 = this.b;
        if (idea7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("idea");
            idea7 = null;
        }
        C1289004uL c1289004uL = new C1289004uL(idea7.getSnapshots());
        ((RecyclerView) _$_findCachedViewById(R.id.hzq)).setAdapter(c1289004uL);
        c1289004uL.b = new ALambdaS920S0100000_36(this, 448);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.n52), new ACListenerS73S0100000_36(this, 70));
        ((TextTitleBar) _$_findCachedViewById(R.id.vv7)).setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0xct
            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                this.a.finish();
            }

            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view) {
                Map<String, ? extends AbstractC1830530xcu> map = C1830670xd8.LIZ;
                Map mapLIZ = C1830540xcv.LIZ();
                Idea idea8 = this.a.b;
                Idea idea9 = null;
                if (idea8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("idea");
                    idea8 = null;
                }
                AbstractC1830530xcu abstractC1830530xcu = (AbstractC1830530xcu) mapLIZ.get(idea8.getIdeaId());
                if (abstractC1830530xcu != null && (abstractC1830530xcu instanceof AbstractC1830570xcy)) {
                    C1830590xd0 c1830590xd0 = C1830590xd0.LIZLLL;
                    Idea idea10 = this.a.b;
                    if (idea10 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("idea");
                    } else {
                        idea9 = idea10;
                    }
                    String ideaId = idea9.getIdeaId();
                    Intrinsics.checkNotNull(ideaId);
                    if (c1830590xd0.LIZLLL(ideaId)) {
                        DouLabDetailActivity context = this.a;
                        Intrinsics.checkNotNullParameter(context, "context");
                    }
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.dwu), new ACListenerS40S0100000_2(this, 3012));
        Idea idea8 = this.b;
        if (idea8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("idea");
            idea8 = null;
        }
        if (idea8.getLabType() == DouLabType.INNER) {
            _$_findCachedViewById(R.id.yxo).setVisibility(0);
            Idea idea9 = this.b;
            if (idea9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("idea");
                idea9 = null;
            }
            if (idea9.getRating() != null) {
                RatingBar ratingBar = (RatingBar) _$_findCachedViewById(R.id.yxo);
                Idea idea10 = this.b;
                if (idea10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("idea");
                    idea10 = null;
                }
                Double rating = idea10.getRating();
                Intrinsics.checkNotNull(rating);
                ratingBar.setStar((float) rating.doubleValue());
            }
            _$_findCachedViewById(R.id.n5_).setVisibility(0);
            TextView textView4 = (TextView) _$_findCachedViewById(R.id.n5_);
            String string = getString(R.string.__res_0x7f117d90);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Object[] objArr = new Object[1];
            Idea idea11 = this.b;
            if (idea11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("idea");
                idea11 = null;
            }
            objArr[0] = idea11.getUserCount();
            String str2 = String.format(string, Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            textView4.setText(str2);
            Idea idea12 = this.b;
            if (idea12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("idea");
                idea12 = null;
            }
            if (idea12.getPublishTime() != null) {
                Idea idea13 = this.b;
                if (idea13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("idea");
                    idea13 = null;
                }
                Long publishTime = idea13.getPublishTime();
                if (publishTime == null || publishTime.longValue() != 0) {
                    TextView textView5 = (TextView) _$_findCachedViewById(R.id.u5i);
                    String string2 = getString(R.string.__res_0x7f117eb8);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    Object[] objArr2 = new Object[1];
                    Idea idea14 = this.b;
                    if (idea14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("idea");
                        idea14 = null;
                    }
                    Long publishTime2 = idea14.getPublishTime();
                    Intrinsics.checkNotNull(publishTime2);
                    String str3 = new SimpleDateFormat("yyyy年MM月dd日").format(new Date(publishTime2.longValue() * 1000));
                    Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                    objArr2[0] = str3;
                    String str4 = String.format(string2, Arrays.copyOf(objArr2, 1));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    textView5.setText(str4);
                }
            }
        } else {
            _$_findCachedViewById(R.id.n5_).setVisibility(8);
            _$_findCachedViewById(R.id.yxo).setVisibility(8);
        }
        C1830590xd0 c1830590xd0 = C1830590xd0.LIZLLL;
        Idea idea15 = this.b;
        if (idea15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("idea");
            idea15 = null;
        }
        String ideaId = idea15.getIdeaId();
        Intrinsics.checkNotNull(ideaId);
        if (c1830590xd0.LIZLLL(ideaId)) {
            TextView textView6 = (TextView) _$_findCachedViewById(R.id.zmh);
            String string3 = getString(R.string.__res_0x7f117cd1);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            Object[] objArr3 = new Object[1];
            Idea idea16 = this.b;
            if (idea16 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("idea");
                idea16 = null;
            }
            objArr3[0] = idea16.getTitle();
            String str5 = String.format(string3, Arrays.copyOf(objArr3, 1));
            Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
            textView6.setText(str5);
            ((SwitchCompat) _$_findCachedViewById(R.id.n58)).setChecked(true);
        } else {
            TextView textView7 = (TextView) _$_findCachedViewById(R.id.zmh);
            String string4 = getString(R.string.__res_0x7f117d92);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            Object[] objArr4 = new Object[1];
            Idea idea17 = this.b;
            if (idea17 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("idea");
                idea17 = null;
            }
            objArr4[0] = idea17.getTitle();
            String str6 = String.format(string4, Arrays.copyOf(objArr4, 1));
            Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
            textView7.setText(str6);
            ((SwitchCompat) _$_findCachedViewById(R.id.n58)).setChecked(false);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener((CompoundButton) _$_findCachedViewById(R.id.n58), this);
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        Idea idea18 = this.b;
        if (idea18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("idea");
            idea18 = null;
        }
        eventMapBuilder.appendParam("function_id", idea18.getIdeaId());
        Idea idea19 = this.b;
        if (idea19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("idea");
            idea19 = null;
        }
        eventMapBuilder.appendParam("function_name", idea19.getTitle());
        Idea idea20 = this.b;
        if (idea20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("idea");
        } else {
            idea3 = idea20;
        }
        if (idea3.getLabType() == DouLabType.OUTER) {
            str = "outer";
        } else {
            str = "inner";
        }
        eventMapBuilder.appendParam("function_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_lab_detail", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.lab.ui.DouLabDetailActivity", "com.ss.android.ugc.aweme.lab.ui.DouLabDetailActivity", "com_ss_android_ugc_aweme_lab_ui_DouLabDetailActivity__onCreate$___twin___", "(Landroid/os/Bundle;)V", "0");
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        C1830810xdM c1830810xdM = this.c;
        Object[] objArr = new Object[3];
        Idea idea = this.b;
        Idea idea2 = null;
        if (idea == null) {
            Intrinsics.throwUninitializedPropertyAccessException("idea");
            idea = null;
        }
        objArr[0] = idea.getIdeaId();
        objArr[1] = Boolean.valueOf(z);
        Idea idea3 = this.b;
        if (idea3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("idea");
        } else {
            idea2 = idea3;
        }
        objArr[2] = idea2.getLabType();
        c1830810xdM.sendRequest(objArr);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), DouLabDetailActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
