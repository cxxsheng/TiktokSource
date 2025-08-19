package com.bytedance.bdp.bdpplatform.service.image;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1799410woi;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.bdpplatform.service.image.PreviewImageActivity;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes53.dex */
public class PreviewImageActivity extends AppCompatActivity {
    public ViewPager a;
    public int b;
    public ArrayList<String> c;
    public final C1799410woi d = new C1799410woi();
    public int e = 0;

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.bdp1.se.ima.PreviewImageActivity", "com_bytedance_bdp_bdpplatform_service_image_PreviewImageActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.bd.bdp1.se.ima.PreviewImageActivity", "com_bytedance_bdp_bdpplatform_service_image_PreviewImageActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0568);
        Intent intent = getIntent();
        intent.getStringExtra("params");
        this.b = intent.getIntExtra("selectedIndex", 0);
        this.c = intent.getStringArrayListExtra("images");
        ViewPager viewPager = (ViewPager) findViewById(R.id.bs__res_0x7f0a0ff1);
        this.a = viewPager;
        viewPager.setAdapter(new PagerAdapter() { // from class: X.0DYV
            @Override // androidx.viewpager.widget.PagerAdapter
            public final boolean isViewFromObject(View view, Object obj) {
                return view == obj;
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                ArrayList<String> arrayList = this.a.c;
                if (arrayList == null) {
                    return 0;
                }
                return arrayList.size();
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final Object instantiateItem(ViewGroup viewGroup, int i) {
                BdpLoadImageOptions bdpLoadImageOptions;
                C2183041APb c2183041APb = new C2183041APb(viewGroup.getContext());
                ArrayList<String> arrayList = this.a.c;
                if (arrayList != null && arrayList.size() > i) {
                    String str = this.a.c.get(i);
                    if (str != null) {
                        Uri uri = Uri.parse(str);
                        if ("file".equalsIgnoreCase(uri.getScheme())) {
                            bdpLoadImageOptions = new BdpLoadImageOptions(uri);
                            bdpLoadImageOptions.targetView = c2183041APb;
                        } else {
                            bdpLoadImageOptions = new BdpLoadImageOptions(str, c2183041APb);
                        }
                        PreviewImageActivity previewImageActivity = this.a;
                        previewImageActivity.d.loadImage(previewImageActivity, bdpLoadImageOptions);
                    }
                    viewGroup.addView(c2183041APb);
                }
                return c2183041APb;
            }

            @Override // androidx.viewpager.widget.PagerAdapter
            public final void destroyItem(ViewGroup viewGroup, int i, Object obj) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, (View) obj);
            }
        });
        this.a.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0DYW
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                PreviewImageActivity previewImageActivity = this.a;
                int i2 = previewImageActivity.e;
                if (i2 != i) {
                    C2183041APb c2183041APb = (C2183041APb) previewImageActivity.a.getChildAt(i2);
                    if (c2183041APb != null) {
                        c2183041APb.c.reset();
                        c2183041APb.LJ();
                        c2183041APb.d = 0;
                        c2183041APb.g.set(0.0f, 0.0f);
                        c2183041APb.h.set(0.0f, 0.0f);
                        c2183041APb.i = 0.0f;
                        c2183041APb.LIZJ();
                        c2183041APb.invalidate();
                    }
                    this.a.e = i;
                }
            }
        });
        this.a.setCurrentItem(Math.max(this.b, 0));
        this.e = Math.max(this.b, 0);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
