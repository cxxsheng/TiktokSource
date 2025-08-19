package com.minigame.merge.miniapp.chooser;

import X.C0JHA;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import Y.ACListenerS25S0200000_12;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.ImageUtil;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.minigame.merge.miniapphost.entity.MediaEntity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public class PreviewActivity extends C0JHA implements View.OnClickListener, ViewPager.OnPageChangeListener {
    public Button f;
    public ImageView g;
    public ViewPager h;
    public TextView i;
    public ArrayList<MediaEntity> j;
    public ArrayList<MediaEntity> k;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // X.C0JHA, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        X3(1990, this.k);
        finish();
    }

    @Override // X.C0JHA, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.C0JHA, X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.cho3.PreviewActivity", "com_minigame_merge_miniapp_chooser_PreviewActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.mi.me.m.cho3.PreviewActivity", "com_minigame_merge_miniapp_chooser_PreviewActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            W3(this, view);
        } else {
            OperateMonitor.onClick(view, getClass().getName());
            W3(this, view);
        }
    }

    public final void Z3(int i) {
        Button button = this.f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getString(R.string.__res_0x7f11598f));
        sb.append("(");
        sb.append(i);
        sb.append("/");
        sb.append(getIntent().getIntExtra("max_select_count", 40));
        sb.append(")");
        button.setText(StringBuilderCache.release(sb));
    }

    public void com_minigame_merge_miniapp_chooser_PreviewActivity__onClick$___twin___(View view) {
        int id = view.getId();
        if (id == R.id.q2a) {
            X3(1990, this.k);
            return;
        }
        if (id == R.id.q2t) {
            X3(19901026, this.k);
            return;
        }
        if (id != R.id.q2e) {
            return;
        }
        MediaEntity mediaEntity = this.j.get(this.h.getCurrentItem());
        int iY3 = Y3(mediaEntity, this.k);
        if (iY3 < 0) {
            this.g.setImageDrawable(ResUtils.getDrawable(this, R.drawable.__res_0x7f0847f8));
            this.k.add(mediaEntity);
        } else {
            this.g.setImageDrawable(ResUtils.getDrawable(this, R.drawable.__res_0x7f0847f9));
            this.k.remove(iY3);
        }
        Z3(this.k.size());
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        int i2;
        TextView textView = this.i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i + 1);
        sb.append("/");
        sb.append(this.j.size());
        textView.setText(StringBuilderCache.release(sb));
        ImageView imageView = this.g;
        if (Y3(this.j.get(i), this.k) < 0) {
            i2 = R.drawable.__res_0x7f0847f9;
        } else {
            i2 = R.drawable.__res_0x7f0847f8;
        }
        imageView.setImageDrawable(ResUtils.getDrawable(this, i2));
    }

    @Override // X.C0JHA, X.AbstractActivityC494880JMd, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d25a7);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.q2a), this);
        this.g = (ImageView) findViewById(R.id.q2d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.q2e), this);
        this.i = (TextView) findViewById(R.id.q17);
        Button button = (Button) findViewById(R.id.q2t);
        this.f = button;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, this);
        this.h = (ViewPager) findViewById(R.id.qx__res_0x7f0a7025);
        ArrayList<MediaEntity> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("pre_raw_List");
        this.j = parcelableArrayListExtra;
        if (parcelableArrayListExtra == null) {
            BdpLogger.logOrThrow("PreviewActivity", "PreviewActivity onCreate preRawList == null");
            finish();
            return;
        }
        ArrayList<MediaEntity> arrayList = new ArrayList<>();
        this.k = arrayList;
        arrayList.addAll(this.j);
        ArrayList<MediaEntity> arrayList2 = this.j;
        Z3(arrayList2.size());
        TextView textView = this.i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("1/");
        sb.append(this.j.size());
        textView.setText(StringBuilderCache.release(sb));
        final ArrayList arrayList3 = new ArrayList();
        Iterator<MediaEntity> it = arrayList2.iterator();
        while (it.hasNext()) {
            MediaEntity next = it.next();
            Fragment fragment = new Fragment() { // from class: X.0wMg
                public ImageView c;
                public ImageView d;

                @Override // androidx.fragment.app.Fragment
                public final void onDestroyView() {
                    super.onDestroyView();
                }

                @Override // androidx.fragment.app.Fragment
                public final void onCreate(Bundle bundle2) {
                    setRetainInstance(true);
                    super.onCreate(bundle2);
                }

                @Override // androidx.fragment.app.Fragment
                public final void onViewCreated(View view, Bundle bundle2) throws Throwable {
                    super.onViewCreated(view, bundle2);
                    MediaEntity mediaEntity = (MediaEntity) getArguments().getParcelable("media");
                    this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q6a);
                    this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q5_);
                    if (mediaEntity.d == 3) {
                        String videoThumbPath = ImageUtil.getVideoThumbPath(getContext(), mediaEntity.f);
                        if (videoThumbPath != null && new File(videoThumbPath).exists() && getActivity() != null) {
                            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(new File(videoThumbPath));
                            bdpLoadImageOptions.centerCrop();
                            bdpLoadImageOptions.resize(DevicesUtil.getScreenWidth(getActivity()), DevicesUtil.getScreenHeight(getActivity()));
                            bdpLoadImageOptions.into(this.c);
                            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getActivity(), bdpLoadImageOptions);
                        } else {
                            new C1782060wMj();
                            C1782060wMj.LIZ(mediaEntity.a, this.c);
                        }
                        this.d.setVisibility(0);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, new ACListenerS25S0200000_12(mediaEntity, this, 37));
                        return;
                    }
                    if (getActivity() == null) {
                        return;
                    }
                    BdpLoadImageOptions bdpLoadImageOptions2 = new BdpLoadImageOptions(new File(mediaEntity.a));
                    bdpLoadImageOptions2.centerCrop();
                    bdpLoadImageOptions2.resize(DevicesUtil.getScreenWidth(getActivity()), DevicesUtil.getScreenHeight(getActivity()));
                    bdpLoadImageOptions2.into(this.c);
                    ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getActivity(), bdpLoadImageOptions2);
                }

                @Override // androidx.fragment.app.Fragment
                public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle2) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d25a6, viewGroup, false);
                }
            };
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("media", next);
            fragment.setArguments(bundle2);
            arrayList3.add(fragment);
        }
        final FragmentManager supportFragmentManager = getSupportFragmentManager();
        this.h.setAdapter(new FragmentStatePagerAdapter(supportFragmentManager, arrayList3) { // from class: X.0Wcq
            public final List<Fragment> a;

            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                return this.a.size();
            }

            @Override // androidx.fragment.app.FragmentStatePagerAdapter
            public final Fragment getItem(int i) {
                return this.a.get(i);
            }

            {
                this.a = arrayList3;
            }
        });
        this.h.addOnPageChangeListener(this);
    }

    public final void X3(int i, ArrayList arrayList) {
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("select_result", arrayList);
        setResult(i, intent);
        finish();
    }

    public static int Y3(MediaEntity mediaEntity, ArrayList arrayList) {
        if (arrayList.size() <= 0) {
            return -1;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            if (((MediaEntity) arrayList.get(i)).a.equals(mediaEntity.a)) {
                return i;
            }
        }
        return -1;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void W3(PreviewActivity previewActivity, View view) {
        String simpleName;
        previewActivity.com_minigame_merge_miniapp_chooser_PreviewActivity__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(previewActivity.toString());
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
            CatcherTrace.reportThrowable(e, "c.mi.me.m.cho3.PreviewActivity", "com_minigame_merge_miniapp_chooser_PreviewActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
