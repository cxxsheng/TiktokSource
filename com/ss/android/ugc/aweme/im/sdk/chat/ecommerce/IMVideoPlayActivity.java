package com.ss.android.ugc.aweme.im.sdk.chat.ecommerce;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1752300vaj;
import Y.ACListenerS40S0100000_2;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.chat.ecommerce.IMVideoPlayViewHolder;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.ALambdaS559S0200000_34;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class IMVideoPlayActivity extends AmeSSActivity {
    public static final /* synthetic */ int c = 0;
    public RecyclerView a;
    public View b;

    static {
        BtmSDK.INSTANCE.registerPageClass(IMVideoPlayActivity.class, "a1128.b2884", true);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.cha.eco1.IMVideoPlayActivity", "com_ss_android_ugc_aweme_im_sdk_chat_ecommerce_IMVideoPlayActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.sd.cha.eco1.IMVideoPlayActivity", "com_ss_android_ugc_aweme_im_sdk_chat_ecommerce_IMVideoPlayActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        int intExtra;
        int intExtra2;
        String stringExtra2;
        String stringExtra3;
        String name = IMVideoPlayActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d1672);
        this.a = (RecyclerView) findViewById(R.id.ler);
        Intent intent = getIntent();
        String str = "";
        if (intent == null || (stringExtra = intent.getStringExtra("video_url")) == null) {
            stringExtra = "";
        }
        Intent intent2 = getIntent();
        if (intent2 != null) {
            intExtra = intent2.getIntExtra("video_width", 0);
        } else {
            intExtra = 0;
        }
        Intent intent3 = getIntent();
        if (intent3 != null) {
            intExtra2 = intent3.getIntExtra("video_height", 0);
        } else {
            intExtra2 = 0;
        }
        Intent intent4 = getIntent();
        if (intent4 == null || (stringExtra2 = intent4.getStringExtra("image_url")) == null) {
            stringExtra2 = "";
        }
        Intent intent5 = getIntent();
        if (intent5 != null && (stringExtra3 = intent5.getStringExtra("vid")) != null) {
            str = stringExtra3;
        }
        final C1752300vaj c1752300vaj = new C1752300vaj(intExtra, intExtra2, getIntent().getIntExtra("is_giver", -1), stringExtra, stringExtra2, str);
        RecyclerView.Adapter<IMVideoPlayViewHolder> adapter = new RecyclerView.Adapter<IMVideoPlayViewHolder>(c1752300vaj) { // from class: X.0vac
            public final C1752300vaj a;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return 1;
            }

            {
                Intrinsics.checkNotNullParameter(c1752300vaj, "data");
                this.a = c1752300vaj;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
                IMVideoPlayViewHolder holder = (IMVideoPlayViewHolder) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onViewDetachedFromWindow(holder);
                holder.i2().d = null;
                holder.i2().LJIILJJIL();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d17e1, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new IMVideoPlayViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                final IMVideoPlayViewHolder holder = (IMVideoPlayViewHolder) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                C1752300vaj content = this.a;
                holder.getClass();
                Intrinsics.checkNotNullParameter(content, "content");
                holder.f10648m = false;
                holder.j = new C1752030vaI(0);
                RemoteImageView remoteImageView = null;
                holder.k = null;
                holder.l = true;
                holder.i = null;
                holder.h = null;
                RemoteImageView remoteImageView2 = holder.d;
                if (remoteImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoCoverIv");
                    remoteImageView2 = null;
                }
                remoteImageView2.setAlpha(1.0f);
                ImageView imageView = holder.f;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playControlButton");
                    imageView = null;
                }
                imageView.setAlpha(0.0f);
                ImageView imageView2 = holder.g;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pauseControlButton");
                    imageView2 = null;
                }
                imageView2.setAlpha(0.0f);
                ImageView imageView3 = holder.f;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playControlButton");
                    imageView3 = null;
                }
                imageView3.setVisibility(8);
                ImageView imageView4 = holder.g;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pauseControlButton");
                    imageView4 = null;
                }
                imageView4.setVisibility(8);
                holder.r = content;
                holder.i = String.valueOf(content.hashCode());
                final int i2 = content.LIZIZ;
                final int i3 = content.LIZJ;
                FrameLayout frameLayout = holder.b;
                if (frameLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("playVideoLayout");
                    frameLayout = null;
                }
                TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0vaf
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        IMVideoPlayViewHolder iMVideoPlayViewHolder = holder;
                        iMVideoPlayViewHolder.k2(((Number) iMVideoPlayViewHolder.n.getValue()).floatValue(), ((Number) holder.o.getValue()).floatValue(), i2, i3);
                    }
                });
                holder.h = content.LIZ;
                RemoteImageView remoteImageView3 = holder.d;
                if (remoteImageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoCoverIv");
                } else {
                    remoteImageView = remoteImageView3;
                }
                FrescoLoadParams frescoLoadParams = new FrescoLoadParams(remoteImageView);
                frescoLoadParams.LIZLLL = content.LIZLLL;
                frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
                frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
                frescoLoadParams.setCallerId("IMPictureDetail");
                ImFrescoHelper.loadFresco(frescoLoadParams);
                holder.i2().d = holder;
                if (holder.i2().k) {
                    holder.k = Boolean.TRUE;
                    holder.f10648m = true;
                    if (holder.l) {
                        holder.j2();
                        return;
                    }
                    return;
                }
                ALambdaS559S0200000_34 aLambdaS559S0200000_34 = new ALambdaS559S0200000_34(holder, content, 74);
                holder.j.LJ = holder.i;
                if (IMExtensionsKt.isNonNullOrEmpty(holder.h)) {
                    holder.f10648m = false;
                    holder.j.LIZLLL = holder.h;
                    aLambdaS559S0200000_34.invoke();
                    return;
                }
                aLambdaS559S0200000_34.invoke();
            }
        };
        RecyclerView recyclerView = this.a;
        if (recyclerView != null) {
            recyclerView.setAdapter(adapter);
        }
        RecyclerView recyclerView2 = this.a;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(this));
        }
        View viewFindViewById = findViewById(R.id.back_btn);
        this.b = viewFindViewById;
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 2648));
        }
        PageFinder pageFinderVia = PageFinder.via(this);
        BcmParams bcmParams = new BcmParams();
        bcmParams.put("vid", c1752300vaj.LJ);
        bcmParams.put("is_giver", c1752300vaj.LJFF);
        BcmSDK.setPageParams(pageFinderVia, "page_show", bcmParams);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), IMVideoPlayActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
