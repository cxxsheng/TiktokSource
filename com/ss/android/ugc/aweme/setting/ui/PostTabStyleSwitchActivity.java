package com.ss.android.ugc.aweme.setting.ui;

import X.C0XE4;
import X.C0XNL;
import X.C1214150hak;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1315004yX;
import X.C19512111Fk;
import X.C711402jN;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.PostSerialType;
import com.ss.android.ugc.aweme.profile.util.ProfileDynamicTextHelper;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class PostTabStyleSwitchActivity extends C0XE4 implements View.OnClickListener {
    public Map<Integer, View> a = new LinkedHashMap();
    public int b = 1;
    public final MutableLiveData<Integer> c = new MutableLiveData<>(0);
    public RecyclerView d;

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d3275;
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
        StatusBarUtil.setStatusBarColor(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.BGPrimary));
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.PostTabStyleSwitchActivity", "com_ss_android_ugc_aweme_setting_ui_PostTabStyleSwitchActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.set.ui.PostTabStyleSwitchActivity", "com_ss_android_ugc_aweme_setting_ui_PostTabStyleSwitchActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Z3() {
        final int iIntValue;
        Context context;
        RecyclerView.LayoutManager layoutManager;
        ArrayList arrayList = (ArrayList) C711402jN.LIZ;
        int size = arrayList.size();
        Integer value = this.c.getValue();
        if (value != null) {
            iIntValue = value.intValue();
        } else {
            iIntValue = this.b;
        }
        BaseAdapter<Aweme> baseAdapter = new BaseAdapter<Aweme>(iIntValue) { // from class: X.0Ljg
            public final int x;

            {
                this.x = iIntValue;
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
                Context context2 = null;
                if (this.x == 1) {
                    if (viewGroup != null) {
                        context2 = viewGroup.getContext();
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context2), R.layout.__res_0x7f0d3274, viewGroup, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new C555460Ljh(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
                if (viewGroup != null) {
                    context2 = viewGroup.getContext();
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context2), R.layout.__res_0x7f0d3273, viewGroup, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                return new C555470Lji(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                UrlModel cover;
                UrlModel cover2 = null;
                if (viewHolder instanceof C555460Ljh) {
                    final C555460Ljh c555460Ljh = (C555460Ljh) viewHolder;
                    List<T> list = this.mItems;
                    Intrinsics.checkNotNullExpressionValue(list, "getData(...)");
                    c555460Ljh.getClass();
                    final Aweme aweme = (Aweme) list.get(i);
                    Video video = aweme.getVideo();
                    if (video != null) {
                        cover = video.getCover();
                    } else {
                        cover = null;
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
                    Intrinsics.checkNotNullExpressionValue(lightenImageRequestBuilderLoad, "load(...)");
                    lightenImageRequestBuilderLoad.into(c555460Ljh.a);
                    lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0Ljv
                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onFailed(Uri uri, View view, Throwable th) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                        public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                            if (imageInfo != null && imageInfo.getWidth() > 0 && imageInfo.getHeight() > 0) {
                                c555460Ljh.a.setAspectRatio(C555610Ljw.LIZ(imageInfo.getWidth(), imageInfo.getHeight(), aweme));
                            }
                        }
                    });
                    String desc = aweme.getDesc();
                    if (C1020003s3.LIZIZ(desc)) {
                        c555460Ljh.b.setVisibility(8);
                    } else {
                        c555460Ljh.b.setVisibility(0);
                        c555460Ljh.b.setText(desc);
                    }
                }
                if (viewHolder instanceof C555470Lji) {
                    C555470Lji c555470Lji = (C555470Lji) viewHolder;
                    List<T> list2 = this.mItems;
                    Intrinsics.checkNotNullExpressionValue(list2, "getData(...)");
                    c555470Lji.getClass();
                    Aweme aweme2 = (Aweme) list2.get(i);
                    RemoteImageView remoteImageView = c555470Lji.a;
                    Video video2 = aweme2.getVideo();
                    if (video2 != null) {
                        cover2 = video2.getCover();
                    }
                    FrescoHelper.LJIIJJI(cover2, remoteImageView);
                }
            }
        };
        if (size >= 10) {
            baseAdapter.setData(arrayList);
        } else {
            RecyclerView recyclerView = this.d;
            if (recyclerView != null) {
                context = recyclerView.getContext();
            } else {
                context = null;
            }
            baseAdapter.setData(C711402jN.LIZ(context));
        }
        RecyclerView recyclerView2 = this.d;
        if (recyclerView2 != null) {
            Integer value2 = this.c.getValue();
            if (value2 != null && value2.intValue() == 2) {
                layoutManager = new WrapGridLayoutManager(this) { // from class: com.ss.android.ugc.aweme.setting.ui.PostTabStyleSwitchActivity$getLayoutManager$1
                    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                    public final boolean canScrollVertically() {
                        return false;
                    }

                    {
                        super(this, 3, 0);
                    }
                };
            } else {
                layoutManager = new StaggeredGridLayoutManager() { // from class: com.ss.android.ugc.aweme.setting.ui.PostTabStyleSwitchActivity$getLayoutManager$2
                    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                    public final boolean canScrollVertically() {
                        return false;
                    }
                };
            }
            recyclerView2.setLayoutManager(layoutManager);
        }
        RecyclerView recyclerView3 = this.d;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(baseAdapter);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            X3(this, view);
        } else {
            OperateMonitor.onClick(view, PostTabStyleSwitchActivity.class.getName());
            X3(this, view);
        }
    }

    public final void Y3(boolean z) {
        _$_findCachedViewById(R.id.c89).setEnabled(z);
        ((TextView) _$_findCachedViewById(R.id.tv_left)).setEnabled(z);
        _$_findCachedViewById(R.id.c9j).setEnabled(z);
        ((TextView) _$_findCachedViewById(R.id.tv_right)).setEnabled(z);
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

    public void com_ss_android_ugc_aweme_setting_ui_PostTabStyleSwitchActivity__onClick$___twin___(View view) {
        Integer numValueOf;
        if (!NoDoubleClickUtils.isDoubleClick(view) && view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.wcb) {
                Integer value = this.c.getValue();
                if (value == null || value.intValue() != 2) {
                    this.c.setValue(2);
                    return;
                }
                return;
            }
            if (numValueOf.intValue() != R.id.wdf) {
                return;
            }
            Integer value2 = this.c.getValue();
            if (value2 != null && value2.intValue() == 1) {
                return;
            }
            this.c.setValue(1);
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i;
        String name = PostTabStyleSwitchActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        View viewFindViewById = findViewById(R.id.title);
        if (viewFindViewById != null) {
            C1214150hak.LJIIIIZZ(viewFindViewById, StatusBarUtil.getStatusBarHeight());
        }
        TextView textView = (TextView) findViewById(R.id.uun);
        if (textView != null) {
            textView.setText(ProfileDynamicTextHelper.LIZ(ProfileDynamicTextHelper.ProfileDynamicText.SETTING_SERIAL_TIP));
        }
        if (TiktokSkinHelper.isNightMode()) {
            ((DuxCheckBox) _$_findCachedViewById(R.id.c89)).setButtonDrawable(ContextCompat.getDrawable(this, R.drawable.__res_0x7f08587a));
            ((DuxCheckBox) _$_findCachedViewById(R.id.c9j)).setButtonDrawable(ContextCompat.getDrawable(this, R.drawable.__res_0x7f08587a));
        } else {
            ((DuxCheckBox) _$_findCachedViewById(R.id.c89)).setButtonDrawable(ContextCompat.getDrawable(this, R.drawable.__res_0x7f085878));
            ((DuxCheckBox) _$_findCachedViewById(R.id.c9j)).setButtonDrawable(ContextCompat.getDrawable(this, R.drawable.__res_0x7f085878));
        }
        int i2 = 2;
        if (C19512111Fk.LIZIZ.getPostCacheSerialType() == PostSerialType.STAGGER_LAYOUT) {
            i = 1;
        } else {
            i = 2;
        }
        int intExtra = getIntent().getIntExtra("init_serial_style", i);
        if (intExtra != 0) {
            i2 = intExtra;
        }
        this.b = i2;
        this.c.setValue(Integer.valueOf(i2));
        this.d = (RecyclerView) findViewById(R.id.fvt);
        View viewFindViewById2 = findViewById(R.id.fvs);
        final float fDip2Px = UIUtils.dip2Px(this, 20.0f);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOutlineProvider(new ViewOutlineProvider() { // from class: X.046d
                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view, Outline outline) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(outline, "outline");
                    outline.setRoundRect(new Rect(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight()), fDip2Px);
                }
            });
            viewFindViewById2.setClipToOutline(true);
        }
        Z3();
        this.c.observeForever(new C1315004yX(new ALambdaS886S0100000_2(this, 344)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.co9), new ACListenerS40S0100000_2(this, 3841));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.back_btn), new ACListenerS40S0100000_2(this, 3843));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.wdf), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.wcb), this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), PostTabStyleSwitchActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void X3(PostTabStyleSwitchActivity postTabStyleSwitchActivity, View view) {
        String simpleName;
        postTabStyleSwitchActivity.com_ss_android_ugc_aweme_setting_ui_PostTabStyleSwitchActivity__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(postTabStyleSwitchActivity.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.PostTabStyleSwitchActivity", "com_ss_android_ugc_aweme_setting_ui_PostTabStyleSwitchActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
