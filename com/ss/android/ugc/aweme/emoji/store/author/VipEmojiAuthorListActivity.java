package com.ss.android.ugc.aweme.emoji.store.author;

import X.AbstractActivityC1297010jkO;
import X.AbstractC817160Vup;
import X.C1040770d56;
import X.C1261510ip8;
import X.C1261570ipE;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.emoji.model.Author;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class VipEmojiAuthorListActivity extends AbstractActivityC1297010jkO {
    public static final /* synthetic */ int i = 0;
    public Map<Integer, View> a = new LinkedHashMap();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 244));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 242));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 243));
    public C1040770d56 e;
    public String[] f;
    public String[] g;
    public String[] h;

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        super.setStatusBarColor();
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.em.sto.aut17.vip9", "com_ss_android_ugc_aweme_emoji_store_author_VipEmojiAuthorListActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.em.sto.aut17.vip9", "com_ss_android_ugc_aweme_emoji_store_author_VipEmojiAuthorListActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final View _$_findCachedViewById(int i2) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = (View) ((LinkedHashMap) this.a).get(Integer.valueOf(i2));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i2);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i2), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    /* JADX WARN: Type inference failed for: r0v33, types: [X.0d56] */
    @Override // X.AbstractActivityC1297010jkO, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String[] stringArray;
        String[] stringArray2;
        String[] stringArray3;
        String str;
        String str2;
        String str3;
        String name = VipEmojiAuthorListActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0f9d);
        ((TextTitleBar) this.b.getValue()).getBackBtn().setImageResource(R.drawable.__res_0x7f0873d2);
        ((TextTitleBar) this.b.getValue()).getEndText().setVisibility(8);
        ((AbstractC817160Vup) this.b.getValue()).getTitleView().setText(getResources().getString(R.string.__res_0x7f112b21));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(((TextTitleBar) this.b.getValue()).getBackBtn(), new ACListenerS40S0100000_2(this, 1953));
        int i2 = 0;
        getIntent().getIntExtra("call_type", 0);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            extras.getString("chat_type");
        }
        Bundle extras2 = getIntent().getExtras();
        if (extras2 != null) {
            stringArray = extras2.getStringArray("author_name_list");
        } else {
            stringArray = null;
        }
        this.g = stringArray;
        Bundle extras3 = getIntent().getExtras();
        if (extras3 != null) {
            stringArray2 = extras3.getStringArray("author_url_list");
        } else {
            stringArray2 = null;
        }
        this.f = stringArray2;
        Bundle extras4 = getIntent().getExtras();
        if (extras4 != null) {
            stringArray3 = extras4.getStringArray("author_uid_list");
        } else {
            stringArray3 = null;
        }
        this.h = stringArray3;
        ((RecyclerView) this.c.getValue()).setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.e = new BaseAdapter<Author>() { // from class: X.0d56
            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i3) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                int i4 = C2167508Uk.f;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0f9c, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C2167508Uk(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i3) {
                if (viewHolder instanceof C2167508Uk) {
                    C2167508Uk c2167508Uk = (C2167508Uk) viewHolder;
                    Object obj = this.mItems.get(i3);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    Author model = (Author) obj;
                    c2167508Uk.getClass();
                    Intrinsics.checkNotNullParameter(model, "model");
                    c2167508Uk.e = model;
                    c2167508Uk.c.setText(model.getName());
                    LoadParams.Builder builder = new LoadParams.Builder(c2167508Uk.b);
                    String avatarUrl = model.getAvatarUrl();
                    LoadParams loadParams = builder.LIZIZ;
                    loadParams.LIZJ = avatarUrl;
                    loadParams.LJI = true;
                    C1883590z0U.LIZIZ(builder.LIZ());
                }
            }
        };
        ((RecyclerView) this.c.getValue()).setAdapter(this.e);
        ArrayList arrayList = new ArrayList();
        String[] strArr = this.h;
        if (strArr != null) {
            int length = strArr.length;
            int i3 = 0;
            while (i2 < length) {
                int i4 = i3 + 1;
                Author author = new Author();
                String[] strArr2 = this.h;
                if (strArr2 != null) {
                    str = strArr2[i3];
                } else {
                    str = null;
                }
                author.setSecUid(str);
                String[] strArr3 = this.g;
                if (strArr3 != null) {
                    str2 = strArr3[i3];
                } else {
                    str2 = null;
                }
                author.setName(str2);
                String[] strArr4 = this.f;
                if (strArr4 != null) {
                    str3 = strArr4[i3];
                } else {
                    str3 = null;
                }
                author.setAvatarUrl(str3);
                arrayList.add(author);
                i2++;
                i3 = i4;
            }
        }
        C1040770d56 c1040770d56 = this.e;
        if (c1040770d56 != null) {
            c1040770d56.setData(arrayList);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i2);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), VipEmojiAuthorListActivity.class.getName(), null);
        }
        return super.onKeyDown(i2, keyEvent);
    }
}
